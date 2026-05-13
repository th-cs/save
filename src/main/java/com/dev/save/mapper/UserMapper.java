package com.dev.save.mapper;

import com.dev.save.entity.User;
import com.dev.save.dto.UserDTO;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

	public UserDTO toDTO(User user) {
		return new UserDTO(
			user.getId(),
			user.getName(),
			user.getEmail(),
			user.getPhoto());
	}

	public User toEntity(UserDTO requestDTO) {
		return User.builder()
			.id(requestDTO.id())
			.name(requestDTO.name())
			.email(requestDTO.email())
			.photo(requestDTO.path())
			.build();
	}
}
