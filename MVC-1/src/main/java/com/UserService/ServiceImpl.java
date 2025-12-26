package com.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DAO.Dao;

import com.Entity.User;

@Service
public class ServiceImpl implements UserService {

	@Autowired
	public Dao ud;

	@Override
	public void registrUserInService(User u) {

		ud.registerUseinDao(u);

	}

}
