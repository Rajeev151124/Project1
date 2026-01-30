package com.cgsl.neura.login;

import org.apache.log4j.Logger;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtilReports {
	 static org.apache.log4j.Logger log=Logger.getLogger(HibernateUtilReports.class);
	 private static final SessionFactory sessionFactoryForReports;
    static {
    	try {
    		sessionFactoryForReports = new  Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
//    		sessionFactoryForReports = new  Configuration().configure("hibernate.cfgreports.xml").buildSessionFactory();
        } catch (Exception ex) {
            log.error(ex);
            throw new ExceptionInInitializerError(ex);
        }		
    }
    public static SessionFactory getSessionFactory() {
        return sessionFactoryForReports;
    }
}