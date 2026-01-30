package com.cgsl.neura.login;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import com.cgsl.neura.utility.ComplaintPending;
import com.cgsl.neura.utility.DailyBedPriceBatch;
import com.cgsl.neura.utility.PmsDetailsUpdate;
import com.cgsl.neura.utility.PmsSchedule;



public class HibernateListener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent event) {
    	HibernateUtil.getSessionFactory(); // Just call the static initializer of that class 
    	//DigitalFormSave.getTransactions();//Initializing digital form transactions
    	//DailyBedPriceBatch.getTransactions();
    	//PmsDetailsUpdate.getTransactions();
    	//PmsSchedule.getTransactions();
    	//ComplaintPending.getTransactions();
    }
    public void contextDestroyed(ServletContextEvent event) {
    	//DigitalFormSave.stopTransactions();
    	//DailyBedPriceBatch.stopTransactions();
    	//PmsDetailsUpdate.stopTransactions();
    	//PmsSchedule.stopTransactions();
    	//ComplaintPending.stopTransactions();
    	HibernateUtil.getSessionFactory().close(); // Free all resources
    }
}