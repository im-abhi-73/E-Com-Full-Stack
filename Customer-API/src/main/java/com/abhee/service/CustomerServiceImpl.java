package com.abhee.service;

import java.util.Collections;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.abhee.dto.CustomerDto;
import com.abhee.dto.ResetPasswordDto;
import com.abhee.entity.Customer;
import com.abhee.mapper.CustomerMapper;
import com.abhee.repo.CustomerRepo;
import com.abhee.response.AuthResponse;

@Service
public class CustomerServiceImpl implements CustomerService {

	
	@Autowired
	private CustomerRepo customerRepo;
	
	@Autowired
	private BCryptPasswordEncoder pwdEncoder;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private AuthenticationManager manager;
	
	 Random rnd = new Random();
	
		/*
		 * @Override public UserDetails loadUserByUsername(String email) throws
		 * UsernameNotFoundException {
		 * 
		 * Customer byEmail = customerRepo.findByEmail(email); return new
		 * User(byEmail.getEmail(), byEmail.getPassword(), Collections.emptyList()); }
		 */

	@Override
	public Boolean isEmailUnique(String email) {
		
		Customer c = customerRepo.findByEmail(email);
		return c == null ? true : false;
	}

	@Override
	public Boolean register(CustomerDto customerDto) {
		
		String randomPassword = getRandomPassword();
		String encodePassword = pwdEncoder.encode(randomPassword);
		
		Customer entity = CustomerMapper.convertToEntity(customerDto);
		entity.setPassword(encodePassword);
		entity.setPasswordUpdated("NO");
		
		Customer save = customerRepo.save(entity);
		
        if(save.getCustomerId() != null) {
        	
    		// logic : for send email password.
    		String subject = "Registration Success.";
    		String body = "Dear User,\n\n" +
    	                  "Your account has been successfully created. You can now log in using the credentials below:\n\n" +
    	                  "Password: " + randomPassword + "\n\n" +
    	                  "For security reasons, we recommend changing your password after your first login.\n\n" +
    	                  "If you face any issues, feel free to contact our support team.\n\n" +
    	                  "Best Regards,\n" +
    	                  "The Support Team";
    		return emailService.sendEmail(customerDto.getEmail(), subject, body);	
        }
		return false;
	}

	@Override
	public CustomerDto getCustomerByEmail(String Email) {

		Customer c = customerRepo.findByEmail(Email);
		
        if(c != null){
    		return CustomerMapper.convertToDto(c);
        }  
        return null;
	}

	@Override
	public Boolean resetPassword(ResetPasswordDto resetPasswordDto) {
		
		Customer c = customerRepo.findByEmail(resetPasswordDto.getEmail());
		
        if(c != null) {
        	
    		String newPassword = resetPasswordDto.getNewPassword();
    		String encodePwd = pwdEncoder.encode(newPassword);
    		c.setPassword(encodePwd);
    		c.setPasswordUpdated("YES");
    		customerRepo.save(c);
    		return true;
        }
		return false;
	}

	@Override
	public AuthResponse login(CustomerDto customerDto) {
		
		AuthResponse response = new AuthResponse();
		
		UsernamePasswordAuthenticationToken token =
				 new UsernamePasswordAuthenticationToken(customerDto.getEmail(), customerDto.getPassword());
		
		Authentication authenticate = manager.authenticate(token);
		
		if(authenticate.isAuthenticated()) {
			Customer c = customerRepo.findByEmail(customerDto.getEmail());
			response.setCustomer(CustomerMapper.convertToDto(c));
			response.setToken(""); // TODO
		}
		return response; 
	}
	
	@Override
	public Boolean forgotPassword(String email) {
		
         Customer c = customerRepo.findByEmail(email);
		
        if(c != null){
    		
            String subject = "Password Reset Request LUX";
            
            String body = "Hello "+c.getCustomerName()+"\n\n"
                    + "We received a request to reset your password for your account. "
                    + "If you made this request, please click the link below to reset your password:\n\n"
                    + "http://your-domain.com/reset-password?email=" + email + "\n\n"
                    + "If you did not request a password reset, please ignore this email. "
                    + "Your account is safe and no changes have been made.\n\n"
                    + "Best Regards,\n"
                    + "The LUX Team";
        	
        	emailService.sendEmail(email, subject, body);
        	
        	return true;
        }  
		
		return false;
	}
	
	
	//Generate Random Password

	private String getRandomPassword() {
		
	    String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890@#";

	   
	        StringBuilder pwd = new StringBuilder();
	     
	        while (pwd.length() < 6) {
	            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
	            pwd.append(SALTCHARS.charAt(index));
	       
	        }
	        return pwd.toString();
	    }
	}


