package com.springbootmvc;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.domain.Sort;

import com.springbootmvc.dao.UserRepository;
import com.springbootmvc.entity.User;

@SpringBootApplication
public class Application {

    private final SpringBootMvcApplication springBootMvcApplication;

    private final UserRepository userRepository;


    Application(UserRepository userRepository, SpringBootMvcApplication springBootMvcApplication) {
        this.userRepository = userRepository;
        this.springBootMvcApplication = springBootMvcApplication;
    }
	
	
	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(Application.class, args);
		UserRepository repository=context.getBean(UserRepository.class);
//		User name = new User();
//		name.setUserName("Shubham");
//		name.setCity("Nagar");
//		name.setStatus("Unmarrid");
//		User result=repository.save(name);
//		System.out.println("Saver User"+result);
//		System.out.println("Done");
		
		
		//for multiple user we can use SaveAll method of repository
//		User user1=new User();
//		user1.setUserName("Suhani");
//		user1.setCity("Kopergaon");
//		user1.setStatus("Unmarrid");
//		
//		User user2=new User();
//		user2.setUserName("Abhijit");
//		user2.setCity("Shevgaon");
//		user2.setStatus("Marrid");
//		
//		List<User> users=List.of(user1,user2);
//	 Iterable<User> result=	repository.saveAll(users);
//	 result.forEach(user->{
//		 System.err.println(user);
//	 });
//	 System.out.println("Done");

		//update the user
//		Optional<User> findUser=repository.findById(2);
//		User newuser=findUser.get();
//		newuser.setUserName("Prachi");
//		User updateuser=repository.save(newuser);
//		System.out.println("Updated User"+updateuser);
	
//		Optional<User> finduser= repository.findById(2);
//		try {
//			User user=finduser.get();
//			repository.delete(user);
//			System.out.println("deleted");
//		} catch (Exception e) {
//			System.out.println("Exp=");
//		}
//		repository.deleteAll();
//		
//		
//		repository.deleteById(1);
		
//		find all
//		Iterable<User> itr=repository.findAll();
//		Iterator<User> it=itr.iterator();
//		while(it.hasNext())
//		{
//			System.out.println(it.next());
//		}
//		itr.forEach(new Consumer<User>() {
//
//			@Override
//			public void accept(User t) {
//				System.out.println(t);
//				
//			}
//			
//		});
//		itr.forEach(user->System.out.println("User="+user));
//	}
//	
//	List<User> alluser=	repository.findByUserName("Abhijit");
//	alluser.forEach(user->System.err.println(user));
		
//		List<User> alluser=	repository.findByCity("Kopergaon");
//		alluser.forEach(user->System.err.println(user));
//		
//		Sort sort=Sort.by(Sort.Direction.ASC,"userName");
//	List<User> alluser1=repository.findByCity("Kopergaon", sort);
//		alluser1.forEach(user->System.err.println(user));
		
//		Sort sort=Sort.by(Sort.Direction.ASC,"userName");
//		List<User> alluser=repository.findByUserNameAndCity("Abhijit", "Shevgaon");
//		alluser.forEach(user->System.err.println(user));
		
		
//		List<User> alluser2=repository.findAndSort("Kopergaon", sort);
//		alluser2.forEach(user->System.err.println(user)); this is deprecated
//		List<User> alluser=repository.findByUserNameStartingWith("S");
//		alluser.forEach(user->System.err.println(user));
		
	//List<User> alluser=repository.getAllUsers();
	//alluser.forEach(user->System.err.println(user));
		
//		List<User> alluser=repository.getAllUserByName("Suhani");
//		alluser.forEach(user->System.err.println(user));
		//List<User> alluser=repository.getUserByNameAndCity("Suhani");
		//alluser.forEach(user->System.err.println(user));
		
//		List<User> alluser=repository.getAllUsers1();
//		alluser.forEach(user->System.err.println(user));
		
		List<User> alluser1=repository.getAllUsers2("Suhani");
		alluser1.forEach(user->System.err.println(user));
		
	}

}
