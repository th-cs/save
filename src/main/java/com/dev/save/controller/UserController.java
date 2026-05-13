package com.dev.save.controller;

import com.dev.save.service.UserService;
import com.dev.save.service.PhotoService;
import com.dev.save.dto.UserDTO;
import java.io.IOException;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.multipart.MultipartFile;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	private final PhotoService photoService;

	@GetMapping
	public ResponseEntity<List<UserDTO>> listAllUsers() {
		return ResponseEntity.ok(userService.listALlUsers());
	}

	@PostMapping
	public ResponseEntity<?> createUser(@RequestParam String name,
	@RequestParam String email, @RequestParam MultipartFile photo) throws IOException {
		String photoPath = photoService.savePhoto(photo);
		return ResponseEntity
			.status(HttpStatus.CREATED)
			.body(userService.createUser(name, email, photoPath));
	}

}
