package com.dev.save.dto;

import jakarta.validation.constraints.NotBlank;

public record UserDTO(
	Long id,
	@NotBlank(message = "O nome não deve ficar em branco")
	String name,
	@NotBlank(message = "O email não deve ficar em branco")
	String email,
	@NotBlank(message = "O path da imagem não deve ficar em branco")
	String path) {

}
