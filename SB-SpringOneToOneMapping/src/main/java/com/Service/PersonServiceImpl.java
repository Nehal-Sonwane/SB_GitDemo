package com.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.Entity.Adhar;
import com.Entity.Person;
import com.Repository.PersonRepo;

@Service
public class PersonServiceImpl implements PersonService{
	
	@Autowired
	private PersonRepo pr;

	@Override
	public boolean savePerson(Person person) {
		
		Person per = pr.save(person);
		
		if(per != null) {
			return true;
		}else {
			return false;
		}
		
	}

	@Override
	public Person getAlldetails(int id) {
		
		Person person = pr.findById(id).orElse(null);
		if(person != null) {
			person.setPid(person.getPid());
			person.setPname(person.getPname());
			person.setAdhar(person.getAdhar());
			
		}
		return person;
		
		
	}

	@Override
	public Adhar updateAdharDetailsOnly(int pid, Adhar updatedadhar) {
		Optional<Person> person= pr.findById(pid);
		Adhar adharobj = person.get().getAdhar();
		adharobj.setAid(updatedadhar.getAid());
		adharobj.setAdharNo(updatedadhar.getAdharNo());
		person.get().setAdhar(adharobj);	
		pr.save(person.get());
		return adharobj;
		
		
		
	}

	@Override
	public Adhar deletePersondetailsOnly(int pid) {
		Optional<Person> person= pr.findById(pid);
		Adhar adharobj = person.get().getAdhar();
		person.get().setAdhar(null);
		pr.save(person.get());
		pr.deleteById(pid);
		return adharobj;
	}

	@Override
	public Adhar deleteAdhardetailsOnly(int pid) {
		Optional<Person> person= pr.findById(pid);
		Adhar adharobj = person.get().getAdhar();
		person.get().setAdhar(null);
		pr.save(person.get());
		pr.deleteById(pid);
		return adharobj;
		
	}

}
