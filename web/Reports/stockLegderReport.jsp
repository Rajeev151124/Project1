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
	  SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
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
	
	<%					Date fromDate			= null;
						Date toDate				= null;
						String storeId      	= null;				
					    ArrayList list	        = null;
					    String material         = "";
						
					if(request.getAttribute("detailsList")!=null && !request.getAttribute("detailsList").equals("")){
								list	=	(ArrayList)request.getAttribute("detailsList");								
							%>					
						stockLedgerReport();
							document.getElementById('stockLedgerReportTbl').style.display	=	"table";
					<%  }	
					
					if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
							
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate		=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
							
					<%	}if(request.getAttribute("materialDesc")!=null && !request.getAttribute("materialDesc").equals("")){
							material		=	request.getAttribute("materialDesc").toString();%>;
							document.getElementById('materialDesc').value='<%=material%>';
							
					<%	}if(request.getAttribute("storeId")!=null && !request.getAttribute("storeId").equals("")){
							storeId	=	(String)request.getAttribute("storeId");%>
							$("select[name='storeId'] option[value='<%=storeId%>']").attr("selected", true);
							$("select[name='storeId'] option[value!='<%=storeId%>']").attr("disabled", true);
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
			
				$(function() {
				$( "#materialDesc" ).autocomplete({
					minLength: 2,
					source: "ajaxAction.do?dispatch=getMaterialsByGeneric&generic="+document.getElementById('genericName').value+"&isStockable=yes",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						$( "#materialDesc" ).val( ui.item.name);
						$( "#materialId" ).val( ui.item.code);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("materialDesc").value='';
							document.getElementById("materialId").value='';
							return false;
						}else{
							document.getElementById("materialDesc").readOnly=true;
						}
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			
						
			function stockLedgerReport(){
				
				str = 'Stock Report';				
					$("#stockLedgerReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": str+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "vocher no" },
						              	{ "sName": "transaction" },
						              	{ "sName": "stock" },
						              	{ "sName": "material Id" },
						              	{ "sName": "material name" },
						              	{ "sName": "expiry dt" },
						              	{ "sName": "batch no" },
						              	{ "sName": "in qty" },
										{ "sName": "out qty" },
										{ "sName": "mrp"},
										{ "sName": "purchase price" },
										{ "sName": "gen dt" },									
										{ "sName": "gen by" }
										
									]
					});
			 }
		
		function exportToExcelFun() {
		
						$j('#stockLedgerReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename:  str.toUpperCase()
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
	
		
	</script>		
			
</head>
<body>
<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Stock Ledger Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="StockLedgerReportAction.do" method="post">		
					<table>
					
					<tr>
					    <td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
						<td id="fromDateTxt"><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
						 <input type="hidden" name="frDate" id="frDate"/></td>
						<td  id="toDateLbl">To Date<span class="mandatory">*</span></td>
						<td id="toDateTxt"><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
						<input type="hidden" name="tDate" id="tDate"/>				
						
						<td>Material Name<span class="mandatory">*</span></td>
						<td><input type="text" id="materialDesc" name="materialDesc"  style="background-color: #ECF6C3;width:160px;" class="input_field_large validate[required]"/>
							<input type="hidden" id="materialId" name="materialId" /><input type="hidden" id="genericName" name="genericName" />
						</td>
					</tr>
					<tr>					
						<td>Storage Location<span class="mandatory">*</span></td>
						<td>
							<select name="storeId" id="storeId" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" >
								<option value="">Select</option>
						<%		try {
									Hashtable ht		= 	util.getStoreList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer id			=	0;
									String desc			=	"";
									if(listOfIds != null && listOfIds.size()>0){
										int listOfIdsSize	=	listOfIds.size();
										for(int i=0;i<listOfIdsSize;i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();	%>
											<option value="<%=id%>"> <%=desc%></option>				 
						<%				}
									}ht.clear();
								}catch(Exception ex) {
									ex.printStackTrace();
								} 	%>
							</select>
						</td>
						<td>
							<input type="submit" id="stockLegderSearch" name="stockLegderSearch" value="Search" onclick="set('stockLedgerReports')" /></td>
							
							<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
							
				
					</tr>
					
					</table>
					<table id="stockLedgerReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Voucher No</th>
								<th>Transaction</th>
								<th>Stock </th>
								<th>Material Id</th>
								<th>Material Name</th>
								<th>Expiry Date</th>
								<th>Batch No</th>
								<th>IN Quantity</th>
								<th>Out Quantity</th>
								<th>Mrp</th>
								<th>Purchase Price</th>
								<th>Generated Date</th>
								<th>Generated by</th>
							</tr>
						</thead>
							<tbody>
							<%if(list != null ){
								for (int i = 0; i < list.size(); i++){
									Object[] obj	=	(Object[])list.get(i);	%>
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
								<%  }if(obj.length>5 && obj[5]!=null){%>						
										<td ><%=sdf.format(obj[5]).toString() %></td>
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
										<td ><%=obj[8].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>9 && obj[9]!=null){%>						
										<td ><%=obj[9].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>10 && obj[10]!=null){%>						
										<td ><%=obj[10].toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>12 && obj[12]!=null){%>						
										<td ><%=sdf1.format(obj[12]).toString() %></td>
								<%  }else{ %>
										<td></td>
								<%  }if(obj.length>13 && obj[13]!=null){%>						
										<td ><%=obj[13].toString() %></td>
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