package com.cgsl.neura.bioMedicalWasteManagement;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BMWDispensingTbl;
import com.cgsl.neura.bean.BMWRequestReport;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.reports.FrontOfficeReportsDAO;
import com.cgsl.neura.utility.Utility;

public class BMWRequestReportDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(FrontOfficeReportsDAO.class);
	Utility util						=	Utility.getInstance();

	@SuppressWarnings("unchecked")
	public ArrayList<BMWRequestReport> bmwReqReport(Date fromDate, Date toDate, String color) {
	    SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
	    List<BMWDispensingTbl> list = null;
	    ArrayList<BMWRequestReport> finalList = new ArrayList<BMWRequestReport>();  
	    Session session = null;
	    
	    session = HibernateUtil.getSessionFactory().openSession();
	    Date tDate = null;
	    
	    // Adjust the toDate to include the whole day
	    if (fromDate != null && toDate != null) {
	        Calendar cal2 = Calendar.getInstance();
	        cal2.setTime(toDate);
	        cal2.add(Calendar.DAY_OF_YEAR, 1);
	        tDate = cal2.getTime();
	    }
	    
	    SimpleDateFormat sdft = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	    try {    
	        session.beginTransaction();
	        boolean firstClause = true;
	        StringBuilder queryBuf = new StringBuilder(" from BMWDispensingTbl p ");
	        
	        // Add date filters if fromDate and toDate are provided
	        if (fromDate != null && toDate != null) {
	            queryBuf.append(firstClause ? " where " : " and ");
	            queryBuf.append(" p.collectedDateTime >= :fromDate and p.collectedDateTime < :toDate");
	            firstClause = false;
	        }
	        if (color != null  && !color.equals("")) {
	            queryBuf.append(firstClause ? " where " : " and ");
	            queryBuf.append("p.color ='"+color+"'");
	            firstClause = false;
	        }

	        // Create query
	        Query  query = session.createQuery(queryBuf.toString());

	        // Set parameters for the query
	        if (fromDate != null && toDate != null) {
	            query.setParameter("fromDate", fromDate);
	            query.setParameter("toDate", tDate);
	        }
	        
	        // Execute query and get the result
	        list = query.list();
	        
	        // Process each row from the query result
	        for (BMWDispensingTbl f : list) {
	            BMWRequestReport brr = new BMWRequestReport();
	            
	            // Set values for BMWRequestReport based on the retrieved entity
	            if (f.getBmwDispensingId() != null) {
	                brr.setBmwDispensingId(f.getBmwDispensingId());
	            } else {
	                brr.setBmwDispensingId(null);
	            }

	            brr.setColor(f.getColor() != null ? f.getColor() : "");
	            brr.setQuantity(f.getQuantity() != null ? f.getQuantity() : null);
	            brr.setWeight(f.getWeight() != null ? f.getWeight() : null);
	            brr.setRequestedBy(f.getCollectedFrom() != null ? f.getCollectedFrom() : "");
	            
	            // Format the collectedDateTime
	            if (f.getCollectedDateTime() != null) {
	                brr.setRequestedDateTime(sdft.format(f.getCollectedDateTime()));
	            }
	            
	            // Add to final list
	            finalList.add(brr);
	        }
	        
	        // Commit the transaction
	        session.getTransaction().commit();
	    } catch (Exception e) {
	        util.printStackTraceMessage(e);
	        log.error(e);
	        session.getTransaction().rollback();
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }
	    
	    return finalList;
	}
	
	
}
