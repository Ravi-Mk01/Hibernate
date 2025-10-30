package Maven.Projectbeta;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    { 
       StandardServiceRegistry registory = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
       
       SessionFactory sessionfactory = new MetadataSources(registory).buildMetadata().buildSessionFactory();
       
       
       //insert data -->
       Session session = sessionfactory.openSession();
       Transaction tx = session.beginTransaction();
       Employee e = new Employee(104,"Deepika","Indore");
       Employee f = new Employee(102,"Raj","Dewas");
       Employee g = new Employee(103,"Kapil","Depalpur");
       
       session.persist(e);
       session.persist(f);
       session.persist(g);
       tx.commit();
       session.close();
       
       //Retriew data -->  
       session = sessionfactory.openSession();
       Employee ee = session.get(Employee.class ,101);
       System.out.println(ee);
       session.close();
       
       // Delete record --->
       session = sessionfactory.openSession();
       Transaction tx1 = session.beginTransaction();
       Employee obj = session.get(Employee.class ,102);
       
       if(obj!=null) {
    	   session.remove(obj);
    	   System.out.println("Record Deleted Successfully !!");
       }
       else {
    	   System.out.println("Record not found !");
       }
       
       tx1.commit();
       session.close();
       
       //Update the Data
       
       session = sessionfactory.openSession();
       Transaction tx2 = session.beginTransaction();
       Employee obj1 = session.get(Employee.class ,104);
       
       if(obj1!=null) {
    	   obj1.setAddress("Dhar");
    	   session.merge(obj1);
    	   System.out.println("Address Updated  Successfully !!");
       }
       else {
    	   System.out.println("Record not found !");
       }
       
       tx2.commit();
       session.close();
       
       
       sessionfactory.close();
       
    }
}
