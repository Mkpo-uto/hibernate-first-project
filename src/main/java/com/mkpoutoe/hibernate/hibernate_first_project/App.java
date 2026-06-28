package com.mkpoutoe.hibernate.hibernate_first_project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	    	
    	// Create configuration
    	Configuration configuration = new Configuration();
    	configuration.configure("hibernate.cfg.xml");
    	configuration.addAnnotatedClass(Song.class);
    	
    	
    	// Create session factory
    	SessionFactory sessionFactory =  configuration.buildSessionFactory();
    	
    	//Initialize the session object
    	Session session = sessionFactory.openSession();
    	
        Song song1 = new Song();
        song1.setId(2);  
        song1.setSongName("Thunder");
        song1.setArtist("Imagine Dragons");
        
        session.beginTransaction();
        session.persist(song1);
        session.getTransaction().commit();
        
        System.out.println("Song saved . . . check DB..");
        
        session.close();
        
    }
}
