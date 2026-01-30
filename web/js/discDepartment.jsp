<%@ page import="org.hibernate.Session" %>
<%@page import="com.cgsl.neura.login.HibernateUtil"%>
<%@page import="java.util.ArrayList"%>
<%@page import="org.hibernate.Query"%>
<%@page import="java.util.Iterator"%>
<%	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache"); 
	try {        
		Session hsession 	= 	HibernateUtil.getSessionFactory().getCurrentSession(); 
	  	hsession.beginTransaction(); 
 	    String serGrp 		= 	request.getParameter("serviceGroup");
 	    String patid 		= 	request.getParameter("patientId");
 	    String epiid 		= 	request.getParameter("episodeId");
		String id			=	"";
		if(serGrp!=null && !serGrp.equals("")){
			String qry			=	"select r.masterDepartmentTbl.deptId,r.masterDepartmentTbl.departmentDesc from EpisodeServiceRenderedTbl r where r.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p  where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId= '"+epiid+"')  and r.patientDetailsTbl.patientId = '"+patid+"' and r.episodeDetailsTbl.episodeId = '"+epiid+"' and r.masterMaterialGroupSpTbl.materialGroupSpId="+serGrp+" and r.servicePrice!=0 and r.deleteFlag=1 group by r.masterDepartmentTbl.deptId,r.masterDepartmentTbl.departmentDesc";
			Query query         =   hsession.createQuery(qry); 		
			ArrayList li 		= 	(ArrayList)query.list();
			Iterator it 		= 	li.iterator();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				if(id.equals("")){
					id= bean[0]+","+bean[1];
				}else{
					id=id+","+bean[0]+","+bean[1];
				}
			}
			
			System.out.println("***********************  id in jsp disc department ::::::"+id);
		} else {
			id=""+","+"";
		}
		hsession.getTransaction().commit();		
	    response.getWriter().write("<tag>"+id+"</tag>");		
	} 		
	catch(Exception e) {
		e.printStackTrace();
	}
%>
