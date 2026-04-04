package com.example.GitHub_Access_Report.DTO;

import java.util.Objects;

public class CollaboratorDTO {
	
	private String login;

	// Getter
	public String getLogin() {
		return login;
	}
	
	//Setter
	public void setLogin(String login) {
		this.login = login;
	}

	//hashcode
	@Override
	public int hashCode() {
		return Objects.hash(login);
	}

	//equals()
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CollaboratorDTO other = (CollaboratorDTO) obj;
		return Objects.equals(login, other.login);
	}

	//Constructor with fields
	public CollaboratorDTO(String login) {
		super();
		this.login = login;
	}

	//toString
	@Override
	public String toString() {
		return "CollaboratorDTO [login=" + login + "]";
	}
	
    

}
