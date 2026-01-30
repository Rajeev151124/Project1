<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Hashtable" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache"); 
	try {
		Utility util 	= 	Utility.getInstance();
		String str		=	"";
		if(request.getParameter("location") != "") {
			Hashtable ht= 	util.getDeptListByDivision(request.getParameter("division"),request.getParameter("serviceEntity"),request.getParameter("location"));
			ArrayList listOfIds =	(ArrayList) ht.get("Ids");
			Integer id	=	0;
			String desc	=	"";
			for(int i=0;i<listOfIds.size();i++) {
				id 		= 	Integer.parseInt(listOfIds.get(i).toString());
				desc 	= 	ht.get(id).toString();
				if(!str.equals("")) {
					str	=	str+","+id;
				} else {
					str	=	id.toString();
				}	
				str 	= 	str +","+desc;  	   
			}
		}
		System.out.println("Departments are :- "+str);
		response.getWriter().write("<tag>"+str+"</tag>");
	} catch (Exception e) {
		e.printStackTrace();
	}	%>