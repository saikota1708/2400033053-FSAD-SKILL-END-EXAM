package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientController 
{
	public static void main(String args[]) 
	{
		ClientController controller = new ClientController();
		//controller.addTransport();
		controller.displayTransport();
	}
	
	public void addTransport()
	{
		Configuration cfg = new Configuration();
	       cfg.configure("hibernate.cfg.xml");
	            
	       SessionFactory sf = cfg.buildSessionFactory();
	            
	       Session session = sf.openSession();
	       
	       Transport tr = new Transport();
	       tr.setId(1);
	       tr.setName("car");
	       tr.setDate("1-2-2026");
	       tr.setStatus(true);
	       
	       Transaction t = session.beginTransaction();
	       session.persist(tr);
	       
	       t.commit();
	       
	       session.close();
	       sf.close();

	}
	public void displayTransport()
	{
		 Configuration cfg = new Configuration();
	       cfg.configure("hibernate.cfg.xml");      
	       SessionFactory sf = cfg.buildSessionFactory();   
	       Session session = sf.openSession();
	       
	       String hql = "from Transport"; 
	       Query<Transport> qry=session.createQuery(hql, Transport.class);  
	       List<Transport> transportlist = qry.getResultList();
	    
	       for(Transport t:transportlist) 
	       {
	         System.out.println(t.toString());
	         
	       }
	       session.close();
	       sf.close();
	}

}
