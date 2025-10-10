package com.encora.web.model;


// making student dto so put only fields which is required to create student ..
public record Student_DTO(
		String firstName, String lastName, String email) {

}
