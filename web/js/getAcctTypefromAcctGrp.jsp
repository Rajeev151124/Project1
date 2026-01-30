<%@ page import="org.hibernate.Session" %>
<%@ page import="com.cgsl.neura.login.HibernateUtil" %>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
<%	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache"); 
	try { 
	    Session session1=HibernateUtil.getSessionFactory().getCurrentSession();
		session1.beginTransaction();
		String acctGrp     		= 	request.getParameter("acctGrp");
		String glAccountCode	=	request.getParameter("glAccountCode");
		List list=session1.createQuery("select accountType from MasterAccountGroupTbl where accountGroupId='"+acctGrp+"'").list();
		String id           ="";
		for(int i=0;i<list.size();i++){
		id= (String)list.get(i);
		System.out.println("id---"+id);
		}
		List lcount=(ArrayList)session1.createQuery("from MasterAccountGroupTbl WHERE accountGroupId='"+acctGrp+"' AND "+ glAccountCode+" BETWEEN fromNo AND toNo" ).list();
	    Integer id1=lcount.size();
		session1.beginTransaction().commit();
		id						= 	id +":"+id1;
		System.out.println("=======id String from getAcctTypefromAcctGrp.jsp ==========="+id);
		response.getWriter().write("<tag>"+id+"</tag>");
	}catch(Exception e) {
		e.printStackTrace();
	}		%>
		
        