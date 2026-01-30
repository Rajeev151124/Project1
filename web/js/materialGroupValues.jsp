<%@ page import="org.hibernate.Session" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Iterator" %> 
<%@ page import="com.cgsl.neura.login.HibernateUtil" %>
<%@ page import="org.hibernate.Query" %>
<%@ page import="java.util.Hashtable" %>
<%	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache"); 
	try{
	    ArrayList list  		=	new ArrayList();		
		Session session1		=	HibernateUtil.getSessionFactory().getCurrentSession();
	  	session1.beginTransaction();
	  	String description		= 	(String)session1.createQuery("select g.masterMaterialgroupTypeTbl.masterMaterialgroupDesc from MasterServiceMaterialGroupTbl g where serviceMaterialGroupId='"+request.getParameter("materialGroup")+"'").uniqueResult();	
	  	System.out.println("material Group are :- "+description);
	  	session1.getTransaction().commit();
		response.getWriter().write("<tag>"+description+"</tag>");
	} catch (Exception e) {
		e.printStackTrace();
	} %>