package com.cgsl.neura.login;

import org.apache.log4j.Logger;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
	 static org.apache.log4j.Logger log=Logger.getLogger(HibernateUtil.class);
	 private static final SessionFactory sessionFactory;
    static {
    	try {
    		sessionFactory = new  Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        } catch (Exception ex) {
            System.err.println("Initial SessionFactory creation failed." + ex);
            log.error(ex);
            throw new ExceptionInInitializerError(ex);
        }		
    }
    public static SessionFactory getSessionFactory() {
    	return sessionFactory;
    }
}