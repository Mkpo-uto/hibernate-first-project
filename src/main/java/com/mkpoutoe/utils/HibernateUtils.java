package com.mkpoutoe.utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.mkpoutoe.entity.Song;

public class HibernateUtils {
	
	private static SessionFactory sessionFactory = null;
	
	public static SessionFactory getSessionFactory() {
		
		if(sessionFactory == null) {
    	// Create configuration
    	Configuration configuration = new Configuration();
    	configuration.configure("hibernate.cfg.xml");
    	configuration.addAnnotatedClass(Song.class);
    	
    	// Create session factory
    	sessionFactory =  configuration.buildSessionFactory();
		}
    	return sessionFactory;
    }

}
