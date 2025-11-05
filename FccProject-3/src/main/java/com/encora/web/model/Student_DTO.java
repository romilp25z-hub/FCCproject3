package com.encora.web.model;


// making student dto so put only fields which is required to create student ..  add school id to link, and in controller use this dto to pass data as response of any get req...

public record Student_DTO (
		String firstName, String lastName, String email, Integer schoolId) {
}
