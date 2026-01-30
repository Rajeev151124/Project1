<%@ page import="org.hibernate.Session" %>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@page import="com.cgsl.neura.login.HibernateUtil"%>
<%@page import="org.hibernate.Query"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.ArrayList"%>
<%  response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache"); 
	try {
		String patid 		= 	request.getParameter("patientId");
		String epiid 		= 	request.getParameter("episodeId");
		String sgpid 		= 	request.getParameter("serviceGroup");   
		Session hsession 	= 	HibernateUtil.getSessionFactory().getCurrentSession(); 
		hsession.beginTransaction(); 
	  
	  	double id1			=	0.00;		
	  	String id			=	"";		
		if(sgpid!=null && !sgpid.equals("")){
			String qry 			=	" from EpisodeServiceRenderedTbl r where r.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId= '"+epiid+"')  and r.patientDetailsTbl.patientId = '"+patid+"' and r.episodeDetailsTbl.episodeId = '"+epiid+"' and r.masterMaterialGroupSpTbl.materialGroupSpId="+sgpid+" and r.servicePrice!=0 and r.deleteFlag=1";
			Query query         =  hsession.createQuery(qry); 		
			ArrayList li 		= 	(ArrayList)query.list();		
			Iterator it 		= 	li.iterator();		
			while (it.hasNext()) {		
				EpisodeServiceRenderedTbl bean	=	(EpisodeServiceRenderedTbl)it.next();				
				id1		=   bean.getServicePrice()*bean.getQuantity();			
				id   	= id1+"";
			}
		
			System.out.println("***********************  id in jsp disc price  ::::::"+id);
		} else {
			id=""+","+"";
		}
		hsession.getTransaction().commit();		
		response.getWriter().write("<tag>"+id+"</tag>");	 
	}catch(Exception e) {
		System.out.println(""+e);
	} %>

