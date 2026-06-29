package com.mkpoutoe.hibernate.hibernate_first_project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.mkpoutoe.entity.Song;
import com.mkpoutoe.utils.HibernateUtils;

public class CreateApp 
{
    public static void main( String[] args )
    {
    	     	
    	SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
    	    	
    	//Initialize the session object
    	Session session = sessionFactory.openSession();
    	
        Song song1 = new Song();
        song1.setId(1);  
        song1.setSongName("Better");
        song1.setArtist("Khalid");
        
        session.beginTransaction();
        session.persist(song1);
        session.getTransaction().commit();
        
        System.out.println("Song saved . . . check DB..");
        
        session.close();
        
    }
    
    
}
