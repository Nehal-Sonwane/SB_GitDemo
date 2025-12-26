package com.Service;

import java.util.Optional;

import com.Entity.Adhar;
import com.Entity.Person;

public interface PersonService {

	boolean savePerson(Person person);

	Person getAlldetails(int id);

	Adhar updateAdharDetailsOnly(int pid, Adhar updatedadhar);

	Adhar deletePersondetailsOnly(int pid);
	
	Adhar deleteAdhardetailsOnly(int pid);

	
}
