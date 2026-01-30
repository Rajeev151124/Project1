<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" %>
    <%@page import="net.sf.jasperreports.engine.export.*"%>
    <%@page import="net.sf.jasperreports.engine.query.JRHibernateQueryExecuterFactory"%>
    <%@page import="net.sf.jasperreports.engine.JREmptyDataSource"%>
    <%@page import="net.sf.jasperreports.engine.JRException"%>
    <%@page import="net.sf.jasperreports.engine.JRExporter"%>
    <%@page import="net.sf.jasperreports.engine.JRExporterParameter"%>
    <%@page import="net.sf.jasperreports.engine.JasperFillManager"%>
    <%@page import="net.sf.jasperreports.engine.JasperCompileManager"%>
    <%@page import="net.sf.jasperreports.engine.JasperPrint"%>
    <%@page import="net.sf.jasperreports.engine.JasperPrintManager"%>
    <%@page import="net.sf.jasperreports.engine.JasperReport"%>
    <%@page import="net.sf.jasperreports.engine.JasperExportManager"%>
    <%@page import="net.sf.jasperreports.view.JasperViewer"%>
    <%@page import="net.sf.jasperreports.view.JRViewer" %>
    <%@page import="java.util.HashMap" %>
    <%@page import="java.sql.Connection" %>
    <%@page import="java.sql.DriverManager" %>
   
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
	try{
	    JasperPrint p;   
	    String patId	=	null;
	    if(request.getParameter("printPatientId")!=null){
			patId=request.getParameter("printPatientId");
		}
		HashMap param	=	new HashMap();
		param.put("patId", patId);
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@10.10.15.10:1521:HMIS", "neura_chl", "neura_chl");
					
		response.setContentType("application/pdf");//added
		String path = request.getSession().getServletContext().getRealPath("/Prints");
		p	=	JasperFillManager.fillReport(path+"/rptPharmacyStockIssuePayment_sql.jasper", param, con);//coments
		JasperExportManager.exportReportToPdfFile(p, "rptPharmacyStockIssuePayment_sql.pdf");//coment
		JasperViewer.viewReport(p,false);//coments
		
	}catch(Exception e){
		e.printStackTrace();
	}
%>
</body>
</html>