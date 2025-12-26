package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.Adhar;
import com.Entity.Person;



    @Repository
	public interface PersonRepo extends JpaRepository<Person, Integer>{

		Person save(Adhar adhar);
    	
    }


