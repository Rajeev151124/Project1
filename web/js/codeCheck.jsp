<%@ page import="java.io.PrintWriter" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Hashtable" %>
<%@ page import="org.hibernate.Session" %>
<%@ page import="org.hibernate.Query" %>
<%@ page import="com.cgsl.neura.login.HibernateUtil" %>
<%@ page import="com.google.gson.JsonArray" %>
<%@ page import="com.google.gson.JsonPrimitive" %>
<%	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache"); 
	try {
		String columnId = 	request.getParameter("fieldId");
		String value 	= 	request.getParameter("fieldValue");
		String uniqueId	=	request.getParameter(""+columnId.substring(0,columnId.length()-4)+"Id");
		String table	=	columnId.substring(0,columnId.length()-4).substring(0,1).toUpperCase()+columnId.substring(0,columnId.length()-4).substring(1);
		//System.out.println("uniqueId--"+uniqueId+"-columnId--"+columnId+"-fieldValue--"+value+"-table--"+table);
		ArrayList list 	= 	new ArrayList();
		Session session1=	HibernateUtil.getSessionFactory().getCurrentSession();
		session1.beginTransaction();
		if(uniqueId != null) {
			list 			=	(ArrayList) session1.createQuery("from Master"+table+"Tbl where "+columnId+"='"+value+"' and "+columnId.substring(0,columnId.length()-4)+"Id !="+uniqueId+"").list();
		} else {
			list 			=	(ArrayList) session1.createQuery("from Master"+table+"Tbl where "+columnId+"='"+value+"')").list();
		}
		JsonArray jsres = 	new JsonArray(); 		
		jsres.add(new JsonPrimitive(columnId));
		if(list.size() > 0) {
			jsres.add(new JsonPrimitive(new Boolean(false))); 	// In database ? => false in the JSON array
		} else {
			jsres.add(new JsonPrimitive(new Boolean(true))); 	// Not in database > true in the JSON array !! 
		}
		response.setContentType("application/json"); 			// The answer is in JSON content type
		response.setCharacterEncoding("UTF-8"); 				// Put the right encoding
		PrintWriter writer	=	response.getWriter(); 	 		// new answer writer
		try {
			writer.println(jsres); // WRITE !! ^_^
		} catch(Exception e) {
			//log.error("Erreur lors du transfert JSON : " + e.getMessage());
		} finally {
			writer.close(); // Don't forget to close the writer
		}
	} catch (Exception e) {
		e.printStackTrace();
	}	%>