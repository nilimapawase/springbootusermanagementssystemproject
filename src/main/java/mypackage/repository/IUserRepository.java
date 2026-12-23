package mypackage.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import mypackage.model.UserModel;
import mypackage.model.Users;

public interface IUserRepository extends JpaRepository<Users, Integer>{
	
	@Query(value = "select user_id, user_name, email_address, mobile_number, city, role from tblusers1 where email_address=:email_address and password=:password",nativeQuery = true)
	UserModel CheckUserLogin(@Param("email_address") String email_address,@Param("password") String password);
	
//	@Modifying
//	@Transactional
//	@Query(value="update tblusers1 set password=:new_password where user_id=:user_id and password=:old_password",nativeQuery = true)
//	int ChangeUserPassword(@Param("user_id") int user_id,@Param("old_password")String old_password,@Param("new_password")String new_password);
	
	@Query(value = "select user_id,user_name,email_address,mobile_number,city,role from tblusers1 where user_id=:user_id and password=:password",nativeQuery = true)
	UserModel checkUserByIdAndPassword(@Param("user_id") int user_id,@Param("password")String password);
	
	

}
