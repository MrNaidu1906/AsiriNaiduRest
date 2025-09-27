package com.Sathya.restapi.RestApi.Project.models;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor


public class Apierrorresponse {
	
private String message;
private LocalDateTime dateTime;
private int Statuscode;

}
