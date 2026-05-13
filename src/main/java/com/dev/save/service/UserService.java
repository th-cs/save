package com.dev.save.service;

import com.dev.save.entity.User;
import com.dev.save.repository.UserRepository;
import com.dev.save.mapper.UserMapper;
import com.dev.save.dto.UserDTO;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final UserMapper userMapper;

	public List<UserDTO> listALlUsers() {
		return userRepository.findAll()
			.stream()
			.map(user -> userMapper.toDTO(user))
			.collect(Collectors.toList());
	}

	public UserDTO createUser(String name, String email, String path) {
		User user = new User();
			user.setName(name);
			user.setEmail(email);
			user.setPhoto(path);
		userRepository.save(user);
		return userMapper.toDTO(user);
	}
}
