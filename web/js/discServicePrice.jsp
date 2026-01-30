<%@ page import="org.hibernate.Session" %>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@page import="com.cgsl.neura.login.HibernateUtil"%>
<%@page import="org.hibernate.Query"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.ArrayList"%>
<%
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache"); 
	try{
        System.out.println("-outside----in service---   ------");
		Session hsession = HibernateUtil.getSessionFactory().getCurrentSession(); 
	  	hsession.beginTransaction(); 	 	
		String patid 	= 	request.getParameter("patientId");
		String epiid 	= 	request.getParameter("episodeId");
		String sgpid 	= 	request.getParameter("sgpID");
		String deptid 	= 	request.getParameter("deptID"); 
		String serid 	= 	request.getParameter("serName"); 	
	   String id		=	"";
		if(sgpid!=null && !sgpid.equals("") && serid!=null && !serid.equals("")){
			//String qry 		=	" from EpisodeServiceRenderedTbl r where r.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p  where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId= '"+epiid+"')  and r.patientDetailsTbl.patientId = '"+patid+"' and r.episodeDetailsTbl.episodeId = '"+epiid+"' and r.masterMaterialGroupSpTbl.materialGroupSpId="+sgpid+" and r.masterDepartmentTbl.deptId="+deptid+" and r.msMatServiceHeaderSpTbl.materialServiceSpId="+serid+" and r.servicePrice!=0 and r.deleteFlag=1";
			String qry 		=	" from EpisodeServiceRenderedTbl r where r.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p  where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId= '"+epiid+"')  and r.patientDetailsTbl.patientId = '"+patid+"' and r.episodeDetailsTbl.episodeId = '"+epiid+"' and r.masterMaterialGroupSpTbl.materialGroupSpId='"+sgpid+"' and r.masterDepartmentTbl.deptId="+deptid+" and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+serid+"' and r.servicePrice!=0 and r.deleteFlag=1";
			Query query    =   hsession.createQuery(qry); 		
			ArrayList li   = 	(ArrayList)query.list();
			Iterator it    =	li.iterator();
				while (it.hasNext()){
					EpisodeServiceRenderedTbl bean		=	(EpisodeServiceRenderedTbl)it.next();
					double id1		=   bean.getServicePrice()*bean.getQuantity();			
							id   	=   id1+"";
				}
				
		}else{
			id=""+","+"";
		}
		System.out.println("***********************  id in jsp disc dept ::::::"+id);
		hsession.getTransaction().commit();
		 response.getWriter().write("<tag>"+id+"</tag>");	 
	} 		
	catch(Exception e)
	{
		System.out.println(""+e);
	}
%>
