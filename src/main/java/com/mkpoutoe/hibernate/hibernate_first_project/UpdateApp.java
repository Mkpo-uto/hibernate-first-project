package com.mkpoutoe.hibernate.hibernate_first_project;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.mkpoutoe.entity.Song;
import com.mkpoutoe.utils.HibernateUtils;

public class UpdateApp {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtils.getSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		//1 -> BETTER - UPDATED
		
		Song song = session.find(Song.class, 1);
		song.setSongName("BETTER - UPDATED");
		
		session.beginTransaction();
		session.merge(song);
		session.getTransaction().commit();

	}

}
