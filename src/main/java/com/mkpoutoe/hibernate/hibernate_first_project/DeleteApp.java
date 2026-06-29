package com.mkpoutoe.hibernate.hibernate_first_project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.mkpoutoe.entity.Song;
import com.mkpoutoe.utils.HibernateUtils;

public class DeleteApp {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		//load the object that is to be deleted
		Song song = session.find(Song.class, 1);
		
		session.beginTransaction();
		session.remove(song);
		session.getTransaction().commit();
		

	}

}
