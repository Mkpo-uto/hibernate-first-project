package com.mkpoutoe.hibernate.hibernate_first_project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.mkpoutoe.entity.Song;
import com.mkpoutoe.utils.HibernateUtils;

public class ReadApp {

	public static void main(String[] args) {
		
		
		
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();

		Session session = sessionFactory.openSession();
		
		Song song = session.getReference(Song.class, 3);
		
		System.out.println(song);

	}

}
