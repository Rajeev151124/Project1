<%@ page import="org.hibernate.Session" %>
<%@page import="com.cgsl.neura.login.HibernateUtil"%>
<%@page import="org.hibernate.Query"%>
<%@page import="java.util.Iterator"%>
<%	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache");
	try {
        System.out.println("-outside----in service---   ------");             
		String deptid = request.getParameter("department");
		String patid = request.getParameter("patientId");
		String epiid = request.getParameter("episodeId");
		String sgpid = request.getParameter("sergrID");		    
		String id="";
		System.out.println("deptid0000-----"+deptid+")");
		if(deptid!=null && !deptid.equals("")){
			Session hsession = HibernateUtil.getSessionFactory().getCurrentSession(); 
			hsession.beginTransaction();
			String qry ="select r.msMatServiceHeaderSpTbl.materialServiceSpId,r.msMatServiceHeaderSpTbl.materialDesc from EpisodeServiceRenderedTbl r where r.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p  where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId= '"+epiid+"')  and r.patientDetailsTbl.patientId ='"+patid+"' and r.episodeDetailsTbl.episodeId ='"+epiid+"' and r.masterMaterialGroupSpTbl.materialGroupSpId="+sgpid+" and r.masterDepartmentTbl.deptId="+deptid+" and r.servicePrice!=0 and r.deleteFlag=1";
			Query queryobj 			    = 	hsession.createQuery(qry);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					if(id.equals("")){
						id= bean[0]+","+bean[1];
					}else{
						id=id+","+bean[0]+","+bean[1];
					}
				}
				hsession.getTransaction().commit();	
		}else{
			id=""+","+"";
		}
		System.out.println("***********************  id in jsp disc dept ::::::"+id);
		response.getWriter().write("<tag>"+id+"</tag>");	 
	} 		
	catch(Exception e)
	{
		System.out.println(""+e);
	}
%>

