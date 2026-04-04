package com.example.GitHub_Access_Report.DTO;

import java.util.Objects;

public class RepositoryDTO {

	private String name;

	//getter
	public String getName() {
		return name;
	}

	//Setter
	public void setName(String name) {
		this.name = name;
	}

	//Constructor with fields
	public RepositoryDTO(String name) {
		super();
		this.name = name;
	}

	//hashCode()
	@Override
	public int hashCode() {
		return Objects.hash(name);
	}

	// equals()
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RepositoryDTO other = (RepositoryDTO) obj;
		return Objects.equals(name, other.name);
	}

	//toString
	@Override
	public String toString() {
		return "RepositoryDTO [name=" + name + "]";
	}
	
}
