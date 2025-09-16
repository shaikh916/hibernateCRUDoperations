package in.sp.main;
import org.hibernate.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import in.sp.entities.User;

public class App 
{
    public static void main( String[] args )
    {
 /* 	User user2 = new User();
    	user2.setName("mohd");
    	user2.setEmail("mohd12@gmail.com");
    	user2.setPassword("moh123");
    	user2.setCity("Mumbai");
    	user2.setGender("male");
    	*/
    	
      Configuration cfg = new Configuration ();
      cfg.configure("/in/sp/config/hibernate.cfg.xml");
      
      SessionFactory sessionFactory = cfg.buildSessionFactory();
      Session session = sessionFactory.openSession();
      Transaction transaction= session.beginTransaction();
      //----------------insert operation--------
 /*     try 
      {
      
      session.save(user2);
      transaction.commit();
      System.out.println("USER DETAILS SUCCESSFULLY");
      }
      catch(Exception e)
      {
    	  transaction.rollback();
    	  e.printStackTrace();
    	  System.out.println("USER DETAILS COULDNT BE ADDED BE ADDED DUE TO SOME ERROR");
      }
      */
    


//--------select operation----------------

	/*	try
		{
			User  user=   session.get(User.class,2);
			
			if (user!= null) {
			System.out.println(user.getId());
			System.out.println(user.getName());
			System.out.println(user.getEmail());
			System.out.println(user.getPassword());
			System.out.println(user.getGender());
			System.out.println(user.getCity());
			}
			else {
				System.out.println("User not found");
			}
				
		}
		catch(Exception e) 
		{
			System.out.println("The value could'nt be retrived due to some error ");
			e.printStackTrace();
		}*/
      //--------------update operation----------
     
	
   /*   try 
      {
    	 User user = session.get(User.class, 2);
    	 user.setCity("banglore");
      
      session.saveOrUpdate(user);
      transaction.commit();
      System.out.println("USER DETAILS updated SUCCESSFULLY");
      }
      catch(Exception e)
      {
    	  transaction.rollback();
    	  e.printStackTrace();
    	  System.out.println("USER DETAILS COULDNT BE could'nt BE updated DUE TO SOME ERROR");
      }
*/
      
      //-----------------delete operation---------------
      try 
      {
    	 User user = new User();
    	 user.setId(2);
      
      session.delete(user);
      transaction.commit();
      System.out.println("USER DETAILS deleted SUCCESSFULLY");
      }
      catch(Exception e)
      {
    	  transaction.rollback();
    	  e.printStackTrace();
    	  System.out.println("USER DETAILS COULDNT BE could'nt BE deleted DUE TO SOME ERROR");
      }
      
      
      
      
      }
}




















