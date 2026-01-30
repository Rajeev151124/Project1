<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="java.text.DecimalFormat" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<% 
      Utility util 			= 	Utility.getInstance();
      SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	  SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
      Integer loginUserId	= 0;
  	  HttpSession userSession	=	request.getSession(false);
  	  
  	if(userSession.getAttribute("LoginDetails") != null) {
  		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
  		loginUserId = userForm.getUserId();
  	}   	
  	HttpSession	session1					=	request.getSession(false);
  	String userName		=	session1.getAttribute("LoginUser").toString();
  %>       
  	
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>

	<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		
		<script>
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
				});
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
	
	<%					Date fromDate			= null;
						Date toDate				= null;
						ArrayList list	        = null;	
						String fromStore      	= null;	
                        String  toStore		= null;				
						
					if(request.getAttribute("detailsList1")!=null && !request.getAttribute("detailsList1").equals("")){
								list	=	(ArrayList)request.getAttribute("detailsList1");								
							%>					
							stockLedgerReportTbl1("<%=userName%>");
							document.getElementById('stockLedgerReportTbl1').style.display	=	"table";
					<%  }	
					
					if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
							
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate		=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
							
							<%	}if(request.getAttribute("fromStore")!=null && !request.getAttribute("fromStore").equals("")){
								fromStore		=	request.getAttribute("fromStore").toString();%>;
								document.getElementById('fromStore').value='<%=fromStore%>';	
								
						<%	}if(request.getAttribute("toStore")!=null && !request.getAttribute("toStore").equals("")){
							toStore		=	request.getAttribute("toStore").toString();%>;
								document.getElementById('toStore').value='<%=toStore%>';	
					<%	}	%>
			
			});
			
				function dynCalendar() {
			
				$('#validFrom').datepicker({ 
					//maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#validTo').datepicker({ 
					//minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			}
				function set(target) {
					document.searchForm.dispatch.value	=	target;	
				}
				function stockLedgerReportTbl1(){
					var	str = 'Item Wise Store To Store Report';
					$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('fromDate').value +'  To : '+document.getElementById('toDate').value,'#stockLedgerReportTbl1','<%=userName%>');
				});	
					$("#stockLedgerReportTbl1").dataTable( {
						"oTableTools" : {
							"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons" : [ {
								"sExtends" : "xls",
								"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('fromDate').value
										+ "  To Date  "
										+ document.getElementById('toDate').value,
										
										
										
								"bShowAll" : false
							} ]
						},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							"aoColumns": [	
							                {  "sName": "AssetsaleId" },
											{  "sName": "CompanyCode" },
											{ "sName": "Assetclass" },
											{  "sName": "AssetName" },
											{ "sName": "Amount" },
											{ "sName": "ProfitAmount"},
											{ "sName": "SellingAmount"},
											{ "sName": "LossAmount" },
											{ "sName": "CustomerName"},
											{ "sName": "GeneratedBy"}
											
										],
					});
			 }
			 function exportToExcelFun() {
			var str="Item Wise Store To Store Report";
				if(str=="Item Wise Store To Store Report"){
						$j('#stockLedgerReportTbl1').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('fromDate').value
									+ "  To Date  "
									+ document.getElementById('toDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
			}
		
	</script>		
			
</head>
<body>
<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Item Wise Store To Store Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="itemWiseStoreToStoreAction.do" method="post">			
					<table>
					<tr>
					    <td>From Date<span class="mandatory">*</span></td>
								<td><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
									<input type="hidden" name="frDate" id="frDate"/></td>
									
								<td>To Date<span class="mandatory">*</span></td>
								<td><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
									<input type="hidden" name="tDate" id="tDate"/></td>
						
											<td>From Store <span class="mandatory">*</span></td>
											<td>
												<select name="fromStore" id="fromStore"  style="background-color: #ECF6C3;" class="input_field_mdropdown validate[required]" >
												<option value="">Select</option>
												<% try {	    
													Hashtable ht		= 	util.getFromStore();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													String  id			=   "";
													String desc			=	"";
													for(int i=0;i<listOfIds.size();i++) {
														id 				= listOfIds.get(i).toString();
														desc 			= 	ht.get(id).toString();%>
														<option value="<%=id%>" > <%=desc%></option>
									<%				}
											} catch (Exception e) {
												e.printStackTrace();
											} 	%>
												</select>
											</td>
											<td>To Store <span class="mandatory">*</span></td>
											<td>
												<select name="toStore" id="toStore"  style="background-color: #ECF6C3;" class="input_field_mdropdown validate[required]" >
												<option value="">Select</option>
												<% try {	    
													Hashtable ht		= 	util.getFromStore();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													String  id			=   "";
													String desc			=	"";
													for(int i=0;i<listOfIds.size();i++) {
														id 				= listOfIds.get(i).toString();
														desc 			= 	ht.get(id).toString();%>
														<option value="<%=id%>" > <%=desc%></option>
									<%				}
											} catch (Exception e) {
												e.printStackTrace();
											} 	%>
												</select>
											</td>
														
					</tr>
					</table>
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="Search" name="Search" value="Search" onclick="set('Reports')" /></td>
							</th>
						</tr>
					</table>
					
					<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
					<table id="stockLedgerReportTbl1" style="display:none" class="display">
						<thead>
							<tr>
								<th>Indent Id</th>
								<th>Material Id</th>
								<th>Material Desc </th>
								<th>From Store</th>
								<th>To Store</th>
								<th>Qty On Hand</th>
								<th>Raised Qty</th>
								<th>Issued Qty</th>
								<th>Raised Time</th>
								<th>Raised By</th>
							
							</tr>
						</thead>
							<tbody>
							<%if(list != null ){
								for (int i = 0; i < list.size(); i++){
									Object[] obj	=	(Object[])list.get(i);
									
									
									%>
									
									<tr>
								<%	if(obj.length>0 && obj[0]!=null){%>						
										<td ><%=obj[0].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>1 && obj[1]!=null){%>								                        												
										<td><%=obj[1].toString() %></td>
								<%  }else{%>
										<td></td>
								<%  }if(obj.length>2 && obj[2]!=null){%>						
										<td ><%=obj[2].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>3 && obj[3]!=null){%>						
										<td ><%=obj[3].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>4 && obj[4]!=null){%>						
										<td ><%=obj[4].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  } if(obj.length>5 && obj[5]!=null){%>						
										<td ><%=obj[5].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>6 && obj[6]!=null){%>						
										<td ><%=obj[6].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>7 && obj[7]!=null){%>						
										<td ><%=obj[7].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>8 && obj[8]!=null){%>						
										<td ><%=sdf1.format((Date)obj[8]) %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>9 && obj[9]!=null){%>						
										<td ><%=obj[9].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }%>
								</tr>
								<%  }%>
								
								<%	} %>
							
						</tbody>
					</table>
					
					<input type="hidden" name="dispatch" id="dispatch"/>	
					</form>
					</div>
					</div>
</body>
</html>