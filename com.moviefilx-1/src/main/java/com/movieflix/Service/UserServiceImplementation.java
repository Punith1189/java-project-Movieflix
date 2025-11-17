package com.movieflix.Service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movieflix.Entity.User;
import com.movieflix.Repository.UserRepository;
@Service
public class UserServiceImplementation implements UserService
{
	@Autowired
	UserRepository urepo;

	@Override
	public String addUsers(User usr) 
	{
		urepo.save(usr);
		return "user is created";
	}
	
	

	@Override
	public boolean emailExits(String email)
	{
		if(urepo.findByEmail(email)==null)
		{
		return false;
	   }
		else {
		
			return true;
		}
	}
	@Override
	public boolean checkUser(String email, String password) {
      User usr=urepo.findByEmail(email);
      String db_password=usr.getPassword();
      if(db_password.equals(password))
      {
    	  return true;
      }
      else
      {
		
		return false;
	}
	}

	@Override
	public List<User> viewUser()
	{
		List<User>userList=urepo.findAll();
		return userList;
	}



	@Override
	public User getUser(String email) 
	{
		User usr=urepo.findByEmail(email);
		// TODO Auto-generated method stub
		return usr;
	}
	@Override
	public void updateUser(User user)
	{
		urepo.save(user);
	}
	

}
