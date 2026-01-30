<%@ page import="java.util.Hashtable" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %> 
<%		Utility util = Utility.getInstance();
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache"); 
	try {		
		Integer Id = 0;		
		String ID  = "";
		String purpose = request.getParameter("purpose");
		String aID = request.getParameter("aID");
		String date = request.getParameter("date");
		String ft = request.getParameter("ft");
		String temp1[]	= ft.split(":");
		if(Integer.parseInt(temp1[0])<10){
			ft	=	"0"+temp1[0]+":"+temp1[1]+":"+temp1[2];
		}
		String tt = request.getParameter("tt");
		String temp2[]	= tt.split(":");
		if(Integer.parseInt(temp2[0])<10){
			tt	=	"0"+temp2[0]+":"+temp2[1]+":"+temp2[2];
		}
		Hashtable ht = new Hashtable();
		if(purpose.equalsIgnoreCase("surgeonName")){
			ht = util.getOtSchSurgeonList(aID,date,ft,tt);
		}
		if(purpose.equalsIgnoreCase("nurseName")){
			ht = util.getOtSchNurseList(aID,date,ft,tt);
		}
		if(purpose.equalsIgnoreCase("technicianName")){
			ht = util.getOtSchTechnicianList(aID,date,ft,tt);
		}
		if(purpose.equalsIgnoreCase("anesthetisticName")){
			ht = util.getOtSchAnesthetisticList(aID,date,ft,tt);
		}
		ArrayList listOfIds =(ArrayList)ht.get("Ids");	
		for(int i=0;i<listOfIds.size();i++) {	
			Id =   Integer.parseInt(listOfIds.get(i).toString());			
			if(!ID.equals(""))				
			    ID = ID+","+listOfIds.get(i).toString();
			else
			   	ID = listOfIds.get(i).toString();  
				ID = ID+","+ht.get(Id).toString();			
		}   
		 System.out.println("=======id String ==========="+Id);                            
		 System.out.println("=======ISSSD String ==========="+ID);
		 response.getWriter().write("<tag>"+ID+"</tag>");
		} 		
	catch(Exception e) { System.out.println("In otschsurgeon *****"+e); }
%>
