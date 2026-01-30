<%@ page import="org.hibernate.Session" %>
<%@page import="com.cgsl.neura.login.HibernateUtil"%>
<%@page import="org.hibernate.Query"%>
<%@page import="java.util.Iterator"%>
<%	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache");
	try {
		String id="";
		if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
			Session hsession = HibernateUtil.getSessionFactory().getCurrentSession(); 
			hsession.beginTransaction(); 
			String qry ="select  sum(r.servicePrice) from EpisodeServiceRenderedTbl r where  r.patientDetailsTbl.patientId = '"+request.getParameter("patientId")+"' and r.episodeDetailsTbl.episodeId = '"+request.getParameter("episodeId")+"' and r.masterDepartmentTbl.deptId="+request.getParameter("department")+" and r.servicePrice!=0 and r.deleteFlag=1";
			Query queryobj 			= 	hsession.createQuery(qry);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
					Double bean		=	(Double)it.next();
					id= bean.toString();
			}
			hsession.getTransaction().commit();
		}else{
			id=""+","+"";
		}
		System.out.println("**** id in jsp disc dept ::::::"+id);
		response.getWriter().write("<tag>"+id+"</tag>");	 
	} 		
	catch(Exception e) { System.out.println(""+e); } %>

