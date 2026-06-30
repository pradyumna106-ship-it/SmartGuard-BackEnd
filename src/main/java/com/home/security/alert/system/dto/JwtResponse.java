package com.home.security.alert.system.dto;

import java.util.UUID;

public class JwtResponse {
	private UUID id;
	private String jwtToken;
    private String username;
    private String role;
	public JwtResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	 public JwtResponse(UUID id, String jwtToken, String username, String role) {
		super();
		this.id = id;
		this.jwtToken = jwtToken;
		this.username = username;
		this.role = role;
	}
	 public static class Builder {
		 	private UUID id;
			private String jwtToken;
		    private String username;
		    private String role;
		    public Builder id(UUID id) {
		    	this.id = id;
		    	return this;
		    }
		    public Builder role(String role) {
	        	this.role = role;
	        	return this;
	        }
		    public Builder jwtToken(String jwtToken) {
	            this.jwtToken = jwtToken;
	            return this;
	        }
		    public Builder username(String username) {
	            this.username = username;
	            return this;
	        }
		    public JwtResponse build() {
		    	JwtResponse response = new JwtResponse();
		    	 response.id = this.id;
		    	 response.jwtToken = this.jwtToken;
		         response.username = this.username;
		         response.role = this.role;
		         return response;
		    }
	 }
	    public static Builder builder() {
	        return new Builder();
	    }
	
	public UUID getId() {
		return id;
	}
	public void setId(UUID id) {
		this.id = id;
	}
	public String getJwtToken() {
		return jwtToken;
	}
	public void setJwtToken(String jwtToken) {
		this.jwtToken = jwtToken;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	@Override
	public String toString() {
		return "JwtResponse [jwtToken=" + jwtToken + ", username=" + username + ", role=" + role + "]";
	}
    
}
