package mypackage.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import mypackage.model.ChangePasswordModel;
import mypackage.model.EmailModel;
import mypackage.model.OTPModel;
import mypackage.model.UserLoginModel;
import mypackage.model.UserModel;
import mypackage.model.Users;
import mypackage.services.ExtraServices;
import mypackage.services.UserServices;



@Controller
public class UserApiController {
	
	@Autowired
	UserServices uservice;
	
	@Autowired
	ExtraServices es;
	
	@GetMapping("/register")
	public String getAllUsers(Model m)
	{
//		List<Users> lst=uservice.GetUsers();
//		m.addAttribute("userslist", lst);
		Users u=new Users();
		m.addAttribute("User", u);
		
		return "registration";
	}
	
	@PostMapping("/register")
	public String AddUser(@ModelAttribute("User") Users u, Model m,HttpSession session)
	{
//		uservice.AddUser(u);
		
		session.setAttribute("pendingUser", u);
		
		String otp=es.generateOTP(4);
		session.setAttribute("otp", otp);
		String subject="OTP for Email Verification";
		String message="<h2>Dear "+u.getUser_name()+",</h2><p>Your email verification otp is <h3>"+otp+"</h3></p><br/><h4>Regards,<br/> CIIT Training Instistute</h4>";
		EmailModel em=new EmailModel(u.getUser_name(), u.getEmail_address(), subject, message);
		es.sendMail(em);
		
		return "redirect:ConfirmOTP"; 
	}
	
	@GetMapping("/ConfirmOTP")
	public String ConfirmOTP(Model model) {
		
		OTPModel m=new OTPModel();
		model.addAttribute("otpform", m);
		
		return "ConfirmOTP";
	}
	
	
	@PostMapping("/ConfirmOTP")
	public String ConfirmOTP(@ModelAttribute("otp") OTPModel p, Model model, HttpSession session) {
		
		String sessionotp=session.getAttribute("otp").toString();
		
		if(sessionotp.equals(p.getUser_otp()))
		{
			Users ur=(Users)session.getAttribute("pendingUser");
			String password=es.generatePassword(8);
			ur.setPassword(password);
			uservice.AddUser(ur);
			
			String subject="Registration Confirmation";
			String message="<h2>Dear "+ur.getUser_name()+",</h2><p>Your Account has been created successfully. You can login using below credentials:<p>User Name: <b>"+ur.getEmail_address()+"</b><br/>"+"Password: <b>"+ur.getPassword()+"</b></p></p>";
			EmailModel em=new EmailModel(ur.getUser_name(),ur.getEmail_address(),subject,message);
			es.sendMail(em);
			
			model.addAttribute("successmsg", "User added successfully");
		}
		else
		{
			model.addAttribute("errormsg", "otp not matched");
		}
		
		OTPModel m=new OTPModel();
		model.addAttribute("otpform", m);
		
		return "redirect:login";
	}
	
	@GetMapping("/login")
	public String Login(Model model,HttpSession session) {
		model.addAttribute("loginform", new UserLoginModel());
		
//		if(session.getAttribute("successmsg")!=null)
//		{
//			model.addAttribute("successmsg", session.getAttribute("successmsg"));
//		}
		return "Login";
	}
	
	@GetMapping("/layout")
	public String dashboard(Model model, HttpSession session)
	{
	    if(session.getAttribute("user") == null)
	        return "redirect:/login";

//	    UserModel u = (UserModel) session.getAttribute("user");
//
//	    model.addAttribute("user", u);
//	    model.addAttribute("content", "Profile");
	   
	    return "Layout";
	}

	
	
	@PostMapping("/login")
	public String LoginPost(@ModelAttribute("ur") UserLoginModel l, Model model,HttpSession session)
	{
		
		UserModel m=uservice.checkUserLogin(l);
		if(m!=null)
		{
			session.setAttribute("user", m);
			return "redirect:/layout"; 
		}
		else
		{
			model.addAttribute("emsg", "Invalid email or password");
			model.addAttribute("loginform", new UserLoginModel());		
			return "Login";
		}
	}
	
	@GetMapping("/profile")
	public String ProfileView(Model model,HttpSession session) 
	{
		
		if(session.getAttribute("user")==null)
		{
			return "redirect:/login";
		}
//		else
//		{
//			UserModel u=(UserModel)session.getAttribute("user");
//			model.addAttribute("user",u);
//			model.addAttribute("content", "Profile");
//			return "Layout";
//		}
		
		model.addAttribute("content", "Profile :: content");
		
		return "Layout";
	}
	
//	@GetMapping("/changepassword")
//	public String ChangePassword(Model model,HttpSession session) {
////		model.addAttribute("changepassform", new ChangePasswordModel());
////		return "ChangePassword";
//		
//		if (session.getAttribute("user") == null) 
//		{
//	        return "redirect:login";
//	    }
//		
//	    UserModel u = (UserModel) session.getAttribute("user");
//
//	    ChangePasswordModel c = new ChangePasswordModel();
//	    c.setUser_id(u.getUser_id());
//	    c.setUser_name(u.getUser_name());
//
//	    model.addAttribute("changepassform", c);
//	    
//	    return "ChangePassword";
//		
//	}
//	
//
//	
//	
//	@PostMapping("/changepassword")
//	public String ChangePasswordPost(@ModelAttribute("changepassform") ChangePasswordModel c,Model model,HttpSession session) {
//
//		if (session.getAttribute("user") == null)
//		{
//	        return "redirect:login";
//	    }
//
//	    if (c.getOld_password() == null || c.getOld_password().isEmpty())
//	    {
//	        model.addAttribute("emsg", "Old Password is required");
//	        model.addAttribute("changepassform", c);
//	        return "ChangePassword";
//	    }
//
//	    if (c.getNew_password() == null || c.getNew_password().isEmpty()) {
//	        model.addAttribute("emsg", "New Password is required");
//	        model.addAttribute("changepassform", c);
//	        return "ChangePassword";
//	    }
//
//	    if (c.getConfirm_password() == null || c.getConfirm_password().isEmpty()) 
//	    {
//	        model.addAttribute("emsg", "Confirm Password is required");
//	        model.addAttribute("changepassform", c);
//	        return "ChangePassword";
//	    }
//
//	    if (!c.getNew_password().equals(c.getConfirm_password()))
//	    {
//	        model.addAttribute("emsg", "New Password and Confirm Password do not match");
//	        model.addAttribute("changepassform", c);
//	        return "ChangePassword";
//	    }
//
//	    int res = uservice.changePassword(c);
//
//	    if (res == 1) {
//	        model.addAttribute("smsg", "Password Changed Successfully");
//	        model.addAttribute("changepassform", new ChangePasswordModel());
//	    } 
//	    else
//	    {
//	        model.addAttribute("emsg", "Old Password is incorrect");
//	        model.addAttribute("changepassform", c);
//	    }
//	    
//	    return "ChangePassword";
//	}
	
	@GetMapping("/")
	public String Root() {
		return "redirect:/home";
	}
	
	@GetMapping("/home")
	public String Home(Model m) {
		return "Home";
	}
	
	@GetMapping("/about-us")
	public String AboutUs(Model m) {
		return "AboutUs";
	}
	@GetMapping("/contact-us")
	public String ContactUs(Model m) {
		return "ContactUs";
	}
	@GetMapping("/services")
	public String Services(Model m) {
		return "Services";
	}
	
	@GetMapping("/forgotpassword")
	public String FortgotPassword()
	{
		return "ForgotPassword";
	}
	
	@GetMapping("/sidebar")
	public String Sidebar(Model model)
	{
		model.addAttribute("content", "profile");
		return "Sidebar";
	}
	
	@GetMapping("/logout")
	public String LogOut(HttpSession session)
	{
		session.invalidate();
		return "redirect:/login";
	}
	
	@GetMapping("/changepassword")
	public String changePassword(Model m,HttpSession session)
	{
		if(session.getAttribute("user")==null)
		{
			return "redirect:/login";
		}
		
		UserModel u=(UserModel)session.getAttribute("user");
		
		ChangePasswordModel cp=new ChangePasswordModel();
		cp.setUser_id(u.getUser_id());
		cp.setUser_name(u.getUser_name());
		
		m.addAttribute("changepassform", cp);
		m.addAttribute("content", "ChangePassword :: content");
		return "Layout";
	}
	
	
	@PostMapping("/changepassword")
	public String PostChangePassword(@ModelAttribute("m")ChangePasswordModel cp,Model m,HttpSession session)
	{
		if(session.getAttribute("user")==null)
		{
			return "redirect:/login";
		}
		
		UserModel u=uservice.GetUserByUserIdAndPassword(((UserModel)session.getAttribute("user")).getUser_id(), cp.getOld_password());
		if(u==null)
		{
			m.addAttribute("errormsg", "Please enter correct old password");
		}
		else if(!cp.getNew_password().equals(cp.getConfirm_password()))
		{
			m.addAttribute("msg", "New Password and Confirm Password Not Matched");
		}
		else
		{
			uservice.ChangePassword(u.getUser_id(), cp.getNew_password());
			m.addAttribute("msg", "Password Changed Successfully");
		}
		
		UserModel ur=(UserModel)session.getAttribute("user");
		
		ChangePasswordModel cpd=new ChangePasswordModel();
		cpd.setUser_id(ur.getUser_id());
		cpd.setUser_name(ur.getUser_name());
		
		m.addAttribute("changepassform", cpd);
		m.addAttribute("content", "ChangePassword :: content");
		return "Layout";
	}
	
	
	
}
