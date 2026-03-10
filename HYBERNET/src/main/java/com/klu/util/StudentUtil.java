package com.klu.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class StudentUtil {
	private static SessionFactory factory;
	static {
		try {
			factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		} catch (Throwable e) {
			e.printStackTrace();
			throw new ExceptionInInitializerError(e);
		}
	}

	public static SessionFactory getSessionFactory1() {
		return factory;
	}

	public static SessionFactory getSessionFactory() {
		// TODO Auto-generated method stub
		return null;
	}

}
