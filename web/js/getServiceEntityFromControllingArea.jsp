<%@ page import="org.hibernate.Session" %>
<%@ page import="com.cgsl.neura.login.HibernateUtil" %>
<%@page import="java.util.List"%>
<%@ page import="java.util.Iterator" %>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable" %>
<%	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache"); 
	try { 
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		String str				=	"";
	    Session session1=HibernateUtil.getSessionFactory().getCurrentSession();
		session1.beginTransaction();
		//String controlAreaId     		= 	request.getParameter("controlAreaId");
		String servicehiddenid     		= 	request.getParameter("Service_Entity_ID");
		List list1=session1.createQuery("select c.chartOfAccountsTbl.chartOfAccountsId,c.chartOfAccountsTbl.chartOfAccountsDesc from MasterCoaSeAssignmentTbl c where c.masterServiceEntityTbl.serviceEntityId='"+servicehiddenid+"'").list();
		List list2= session1.createQuery("select c.masterFyVariantTbl.fyVariantId,c.masterFyVariantTbl.fyVariantDesc from MasterCompanyFyAssgnmtTbl c where c.masterServiceEntityTbl.serviceEntityId='"+servicehiddenid+"'").list();
		session1.getTransaction().commit();
		//(PreparedStatement ps=con.prepareStatement("SELECT a.Service_Entity_ID,Service_Entity_Desc FROM tbl_master_control_area a,tbl_master_service_entity b"+
			//" where Control_Area_ID='"+request.getParameter("controlAreaID")+"' and  a.Service_Entity_id=b.Service_Entity_ID");)
		Iterator it             = list1.iterator();
			String	str1="";
		if(list1.size()!=0){
				while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
			str1=  bean[0]+","+bean[1] ;

			}
		}
		String str2="";
		Iterator it1             = list2.iterator();
		if(list2.size()!=0){
			while (it1.hasNext()){
				Object[] bean		=	(Object[])it1.next();
				str2=bean[0]+"~"+bean[1];
			}
		}
		str= str1 +":"+ str2 ;
		if(str.equals(":")){
			str = "";
		}
		System.out.println("=======id String ==========="+str);
		response.getWriter().write("<tag>"+str+"</tag>");
	}catch(Exception e){
		e.printStackTrace();
	}	%>