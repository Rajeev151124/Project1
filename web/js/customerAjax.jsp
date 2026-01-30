<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Hashtable" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache"); 
	try {
		Utility util 	= 	Utility.getInstance();
		String str		=	"";
		if(request.getParameter("custmrGp") != "") {
		System.out.println("*********** customer group id :********* :" +request.getParameter("custmrGp"));
		String group=request.getParameter("custmrGp");
			Hashtable ht= 	util.getcustomerGpTOcustomer(group);
			
			ArrayList listOfIds =	(ArrayList) ht.get("Ids");
			String id	=	""; 
			String desc	=	"";
			for(int i=0;i<listOfIds.size();i++) {
				id 		= 	listOfIds.get(i).toString();
				desc 	= 	ht.get(id).toString();
				if(!str.equals("")) {
					str	=	str+","+id;
				} else {
					str	=	id.toString();
				}	
				str 	= 	str +","+desc;  	   
			}
		}
		System.out.println("customers&&&&&&& are :- "+str);
		response.getWriter().write("<tag>"+str+"</tag>");
	} catch (Exception e) {
		e.printStackTrace();
	}	%>