package mypackage.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.model.ChangePasswordModel;
import mypackage.model.UserLoginModel;
import mypackage.model.UserModel;
import mypackage.model.Users;
import mypackage.repository.IUserRepository;

@Service
public class UserServices {
	
	@Autowired
	IUserRepository urepo;
	
	public Users AddUser(Users u)
	{
		urepo.save(u);
		return u;
	}
	
	public List<Users>GetAll()
	{
		List<Users> lst=urepo.findAll();
		return lst;
	}
	
	public UserModel checkUserLogin(UserLoginModel m)
	{
		UserModel u=urepo.CheckUserLogin(m.getEmail_address(), m.getPassword());
		 return u;
	}
	
//	public int changePassword(ChangePasswordModel c)
//	{		
//		int u=urepo.ChangeUserPassword(c.getUser_id(),c.getOld_password(),c.getNew_password());
//		return u;
//		
//	}
	
//	public List<Users>GetUsers()
//	{
//		List<Users> lst=new ArrayList<>();
//		for(Users s:urepo.findAll())
//		{
//			Users st=new Users(s.getUser_id(),s.getUser_name(),s.getEmail_address(),s.getMobile_number(),s.getCity(),s.getPassword(),s.getRole());
//			lst.add(st);
//		}
//		return lst;
//	}
	
	public UserModel GetUserByUserIdAndPassword(int id,String pass)
	{
		UserModel u=(UserModel)urepo.checkUserByIdAndPassword(id, pass);
		return u;
	}
	
	public void ChangePassword(int uid,String pass)
	{
		Users u=urepo.findById(uid).get();
		u.setPassword(pass);
		urepo.save(u);
	}
	

}
