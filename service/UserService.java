package com.vcube.sbapp05.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.sbapp05.model.User;
import com.vcube.sbapp05.repo.UserRepo;
@Service
public  class UserService {
	@Autowired
	UserRepo userrepo;
	
	public User getUserByUsernameAndPassword(String username, String password) {
	    return userrepo.findUserByUsernameAndPassword( username, password);
	}

	 public List<User>getalluser() {
		return userrepo.findAll();
	 }
	 public User getuserById(int uid) {
		 return userrepo.findById(uid).orElse(null);
	 }
	 public User insertuser(User user) {
		 return userrepo.save(user);
		 
	 }
	 public void deleteuserById(int uid) {
		  userrepo.deleteById(uid);
		 
	 }

	 
	
}
