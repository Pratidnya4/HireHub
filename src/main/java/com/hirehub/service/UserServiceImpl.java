package com.hirehub.service;

import com.hirehub.dto.UserRequestDTO;
import com.hirehub.dto.UserResponseDTO;
import com.hirehub.entity.User;
import com.hirehub.enums.Role;
import com.hirehub.exception.DuplicateResourceException;
import com.hirehub.exception.ResourceNotFoundException;
import com.hirehub.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponseDTO registerUser(UserRequestDTO userRequestDTO) {

//    	String email = userRequestDTO.getEmail();
    	
    	if (userRequestDTO.getRole() == Role.ADMIN) {
    	    throw new ResponseStatusException(
    	            HttpStatus.FORBIDDEN,
    	            "Admin registration is not allowed"
    	    );
    	}

    	if (userRepository.existsByEmail(userRequestDTO.getEmail())) {
    	    throw new DuplicateResourceException("Email already registered!");
    	}
    	
    	User user = new User();
    	
    	user.setName(userRequestDTO.getName());
    	user.setEmail(userRequestDTO.getEmail());
    	user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
    	user.setRole(userRequestDTO.getRole());
    	
    	User savedUser = userRepository.save(user);

    	return convertToResponseDTO(savedUser);
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
    	
    	User user = userRepository.findById(id).orElseThrow(()->
    			new ResourceNotFoundException("User not found with ID:" + id));
    	
    	return convertToResponseDTO(user);
    }


	@Override
    public List<UserResponseDTO> getAllUsers() {

        return userRepository.findAll().stream()
        		.map(this::convertToResponseDTO)
        		.toList();
    }
    
	  private UserResponseDTO convertToResponseDTO(User user) {
			
			return new UserResponseDTO(
					user.getId(),
					user.getName(),
					user.getEmail(),
					user.getRole()
			);
		}

	  @Override
	  public UserResponseDTO registerUserByAdmin(UserRequestDTO userRequestDTO) {
		  if (userRepository.existsByEmail(userRequestDTO.getEmail())) {
		        throw new DuplicateResourceException("Email already registered!");
		    }

		    User user = new User();

		    user.setName(userRequestDTO.getName());
		    user.setEmail(userRequestDTO.getEmail());
		    user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
		    user.setRole(userRequestDTO.getRole());

		    User savedUser = userRepository.save(user);

		    return convertToResponseDTO(savedUser);
	  }
    
}