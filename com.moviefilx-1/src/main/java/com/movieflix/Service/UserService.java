package com.movieflix.Service;

import java.util.List;


import com.movieflix.Entity.User;

public interface UserService
{
	public String addUsers(User usr);
	public boolean emailExits(String email);
	public boolean checkUser(String email,String password);
	public List<User>viewUser();
	public User getUser(String email);
	public void updateUser(User usr);
}
