<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.LoginRevenueDashBoardVo" %>
<%@ page import="java.text.DecimalFormat" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="com.cgsl.neura.login.ExpiryDateCheck" %>

<% ArrayList list	=	null;
   LoginRevenueDashBoardVo v	=	null;
   TokenProcessor tp		=	TokenProcessor.getInstance();
   Utility util 			= 	Utility.getInstance();
	tp.saveToken(request);
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd-MMM-yy");
	SimpleDateFormat sdf3	=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
   int size	=	0;
   DecimalFormat df     	= 	new DecimalFormat("#0.00");
   if(request.getAttribute("revenueList")!=null){
		list	=	(ArrayList)request.getAttribute("revenueList");
		size	=	list.size();
	}
	String url = request.getRequestURL().toString();
	//String baseURL = url.substring(0,url.length()-request.getRquestURI().length)+request.getContextPath()+"/";
	String basePath= request.getContextPath();
	//System.out.println("*******baseURL************"+basePath);
	
	
	%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<head>
	   <link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/beds.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
<style>
    #revenue_status_info{
	   width: 100%;
		border-collapse: collapse;
	}
	#revenue_status_info td, #revenue_status_info th{
		 border: 1px solid;
		padding:8px; 
	}
	 #revenue_status_info tr:nth-child(even){
		background-color:#f2f2f2;
	}
	/*#revenue_status_info tr:hover{
		background-color:#ddd;
	} */
	#revenue_status_info tr td:nth-child(1){
		font-weight:bold;
	}
	#revenue_status_info th{
		padding-top:12px;
		padding-bottom:12px;
		text-align:center;
		background-color: #04AA6D;
		color: white;
		font-weight:bold;
		
	}
	#wrapper1 {
		background-color: #FFFFFF;
		background-image: url("images/cgsl_logo_watermark.jpg");
		background-position: center center;
		background-repeat: no-repeat;
		border-radius: 10px;
		box-shadow: 0 0 3px #AAAAAA;
		height: 100%;
		overflow: scroll;
		width: 100%;
		
	}
	 
</style>
<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>	
		<script type="text/javascript"src="js/generic.js"></script>			
<script type="text/javascript">

<% if(list==null || list.size() ==0){ System.out.println("condition on laod");%>

 window.onload = function(){
	 //alert("oload")
	  //document.dashboardRevenueForm.action ="/VNine/loginRevenueAction.do";
	 document.dashboardRevenueForm.action=""+'<%=basePath%>'+"/loginRevenueAction.do"
	 document.dashboardRevenueForm.dispatch.value='searchLoginRevenueDashBoardValues';
     document.dashboardRevenueForm.submit();
 };
 <%} %>
	$(function() {
		$('#fromDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
		 $('#toDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
		});
			var stamp = new Date();
			document.getElementById('fromDate').value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
			document.getElementById('toDate').value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());

	});
	 
	function set(target) {
		document.dashboardRevenueForm.dispatch.value=target;	
	}

	function excelPrint() {
				alert("excelPrint");
				//if(val=="AllDoctorsWiseDailyRevenueForIpd"){
						$j('#revenue_status_info').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: "RevenueDashboard"
									+ "  From Date  "
									+ document.getElementById('fromDate').value
									+ "  To Date  "
									+ document.getElementById('toDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				//}
	    }
	
	
	
</script>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
    <div id="content">            
        <div id="wrapper1">
			<form id="dashboardRevenueForm" name="dashboardRevenueForm" action="loginRevenueAction.do" method="post"> 
				<!--<table width="100%" border="0">	-->
					<div class="center"  id="titletxt">
						<h2>Login Revenue Dashboard</h2>    
					
						<table id="date_status_info" width="100%" style="display: block;">
							<tbody>
								<tr>
									<td><b>From Date</b></td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker"/>
									<input type="hidden" name="frDate" id="frDate"/></td>
									<td><b>To Date</b></td>
								<td><input type="text" id="toDate" name="toDate" class="input_field_medium 		validate[required,custom[custdate]] text-input datepicker"/>
								<input type="hidden" name="tDate" id="tDate"/></td>
								
									<td><input type="submit" id="search" name="search" value="Search" onclick= "set('searchLoginRevenueDashBoardValues')"/></td>
									<td><input type="button" id="excel" name="excel" value="Excel" onclick="excelPrint()"/>
									 
									<input type="hidden" id="dispatch" name="dispatch"/></td>
								</tr>
							</tbody>
						</table>
					</div>
					<br><br><br>
					<div>
						<table id="revenue_status_info" >
							<tbody>
								<tr>
									<th><span>Doctor</span></th>
									<th><span>Department</span></th>
									<th><span>Gross No.</span></th>
									<th><span>Gross Revenue</span></th>									
								</tr>
								<% if(list!=null && list.size()>0){ %> 
								  
									<%Double amount=0.00;
									for (int i = 0; i <size; i++){
										LoginRevenueDashBoardVo vo	=	(LoginRevenueDashBoardVo)list.get(i);	%>	
										
										<tr>
										     <%	if(vo.getDoctorName()!=null){
												 System.out.println("===="+vo.getDoctorName());
												 %>
													 <td ><%=vo.getDoctorName()%></td>
											
											<%}%>
											<!--  <td  rowspan="6" id="doctorName">Dr. Ashish Reddy</td>  -->
										
										     <%	if(vo.getDepartment()!=null){%>
													<td><%=vo.getDepartment()%></td>

										      <%  } else{%>
												<td></td>
											<%}%>
										  <!-- 	<td id="department"><b>Andrology</b></td>  -->
										
										     <%	if(vo.getGross()!=null){%>
													<td><%=vo.getGross()%></td>
											
										   <%  } else{%>
												<td></td>
											<%}%>
										  <!-- 	<td id="department"><b>Andrology</b></td>  -->
										
										     <%	if(vo.getRevenue()!=null){%>
													<td><%=vo.getRevenue()%></td>
											
										     <%  } else{%>
												<td></td>
											<%}%>
										  <!-- 	<td id="department"><b>Andrology</b></td>  -->
										</tr>
										
							<% } } %>
						</tbody>
					</table>
						
					</div>
			<!--	</table>	-->
			</form>
		</div>	
	</div>
</body>