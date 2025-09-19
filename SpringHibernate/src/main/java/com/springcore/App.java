package com.springcore;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import dao.StudentDao;
import entity.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

    	ApplicationContext context=new ClassPathXmlApplicationContext("com\\springcore\\config.xml");
    	StudentDao studentDao=context.getBean("studentDao",StudentDao.class);
    	Student student=new Student(1,"Shubham","Ahilyanagar");
    	int res=studentDao.insert(student);
    	if(res==1)
    	{
    		System.out.println("Record Insert");
    	}
    	else
    	{
    		System.out.println("Record Not Insert");
    	}
    	
    	int choice;
        Scanner sc = new Scanner(System.in);
        do
        {
      	  System.out.println("1->Add New Student");
      	  System.out.println("2->Display All Student");
      	  System.out.println("3->Get Deatails of single student");
      	  System.out.println("4->Delete Student");
      	  System.out.println("5->Update Student");
      	  System.out.println("6->Exit");
      	  System.out.println("Enter your choice");
      	  choice = sc.nextInt();
      	  try {
      		  switch (choice) {
  			case 1:
  					System.out.println("Enter student id");
  					student.setStudentId(sc.nextInt());
  					System.out.println("Enter student name");
  					student.setStudentName(sc.next());
  					System.out.println("enter student city");
  					student.setStudentCity(sc.next());
  					int res1 = studentDao.insert(student);
  					System.out.println(res1+"Student Added");
  				
  				break;
  				
  			case 2:List<Student> allstu = studentDao.getStudents();
  					for(Student vstu: allstu)
  					{
  						System.out.println(vstu);
  					}
  					break;
  					
  			case 3:System.out.println("Enter student id");
  			      int stu_id = sc.nextInt();
  			      Student stu = studentDao.getStudent(stu_id);
  			      System.out.println("single student="+stu);
  			      break;
  			      
  			case 4:System.out.println("Delete student");
  			       System.out.println("enter student id");
  			       int stu_id1 = sc.nextInt();
  			        studentDao.deleteStudent(stu_id1);
  			        System.out.println("student deleted");
  			        break;
  			        
  			case 5:System.out.println("update student");
  				Student stu2 = new Student();
  				System.out.println("enter student id");
  		       stu2.setStudentId(sc.nextInt());
  		       System.out.println("enter a student name");
  		       stu2.setStudentName(sc.next());
  		       System.out.println("enter student city");
  		       stu2.setStudentCity(sc.next());
  		       studentDao.updateStudent(stu2);
  		        System.out.println("student updated");
  		        break;
  		          
  			case 6: System.exit(0);
  			}
  			
  		} catch (Exception e) {
  			System.out.println("Exp="+e);
  		}
        }while(choice != 6);
    }
}
