package com.home.security.alert.system.service;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.home.security.alert.system.dto.JwtResponse;
import com.home.security.alert.system.dto.LoginRequest;
import com.home.security.alert.system.dto.RegisterRequest;
import com.home.security.alert.system.entity.User;
import com.home.security.alert.system.repository.UserRepo;
import com.home.security.alert.system.security.JwtUtils;
@Service
@Primary
public class UserServiceImplementation implements UserService {
	
    @Autowired
    private UserRepo repo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
    }
    @Autowired private JwtUtils jwtUtils;
    @Override
	public User registerUser(RegisterRequest request) {
		// TODO Auto-generated method stub
		User user = new User.Builder()
		        .fullName(request.getFullName())
		        .email(request.getEmail())
		        .password(passwordEncoder.encode(request.getPassword()))
		        .role(request.getRole())
		        .authorities(Set.of(request.getRole()))
		        .build();
		User saved = repo.save(user);
		return saved;
	}

	@Override
	public JwtResponse login(LoginRequest request){
		// TODO Auto-generated method stub
		JwtResponse response = null;
		try {
			
			Optional<User> userop = findByEmail(request.getEmail());
			if (userop.isEmpty()) {
				return null;
			}
			User user = userop.get();
			if (passwordEncoder.matches(request.getPassword(),user.getPassword())) {
				String jwtToken = jwtUtils.generateTokenFromUsername(user);
            	response = JwtResponse.builder()
            			.id(user.getId())
            			.username(user.getUsername())
            			.role(user.getRole().getValue())
            			.jwtToken(jwtToken)
            			.build();
            	return response;
            }
		} catch (AuthenticationException e) {
			// TODO: handle exception
			return null;
		}
		return response;
	}

	@Override
	public Optional<User> findByEmail(String email) {
		// TODO Auto-generated method stub
		Optional<User> userop = repo.findByEmail(email);
		if(userop.isEmpty()) {
			return Optional.empty();
		}
		return userop;
	}

	@Override
	public Optional<User> findById(UUID id) {
		// TODO Auto-generated method stub
		Optional<User> userop = repo.findById(id);
		if(userop.isEmpty()) {
			return Optional.empty();
		}
		return userop;
	}

	@Override
	public User updateProfile(UUID id, RegisterRequest request) {
		// TODO Auto-generated method stub
		Optional<User> existing = findById(id);
		if (existing.isEmpty()) {
            return null;   // user not found, nothing to update
        }
		User user = new User.Builder()
				.id(id)
		        .fullName(request.getFullName())
		        .email(request.getEmail())
		        .password(passwordEncoder.encode(request.getPassword()))
		        .role(request.getRole())
		        .authorities(Set.of(request.getRole()))
		        .build();
		repo.save(user);
		return user;
	}

	@Override
	public void deleteUser(UUID id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

	@Override
	public boolean existsByEmail(String email) {
		// TODO Auto-generated method stub
		Optional<User> userop = findByEmail(email);
		boolean exists = userop.isPresent();
		return exists;
	}

}