package edu.oop.guild.notification;

import java.util.Objects;

public class LegacyOwlScroll{
	
	public String dispatchScroll(String realm, String message){
		if(realm==null || realm.isBlank())
			throw new IllegalArgumentException("realm cannot be empty");
		if(message==null || message.isBlank())
			throw new IllegalArgumentException("message cannot be empty");
		return "Owl scroll sent to " + realm + ": " + message;
	}
	
}
