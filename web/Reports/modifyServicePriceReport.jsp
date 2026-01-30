<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf3	=	new SimpleDateFormat("dd/MM/yyyy hh:mm");
	tp.saveToken(request);
	ArrayList list	=	null;
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();
	
	%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		
			
	
		<script>
		
		function exportToExcelFun(){
			var str ="modifyServiceTbl";
						$j('#modifyServiceTbl').table2excel({
							include: ".noExl",
							me: "Excel Document Name",
							filename: str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
						});
		       }
		
			
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			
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
					<%	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
						Date fromDate			= null;
						Date toDate			= null;
						String reportCategory	= "";
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate	=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
					<%	}
						if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();
					<%	}if(request.getAttribute("reportCategoryList")!=null){
							list	=	(ArrayList)request.getAttribute("reportCategoryList");%>
							canceledServiceReport();
							document.getElementById('modifyServiceTbl').style.display	=	"table";	
					<%	}%>
							
			});			
			
			function canceledServiceReport(){	
				str = 'Modify Service Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#modifyServiceTbl','<%=userName%>');
				});
				$("#modifyServiceTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									
									{
										"sExtends": "xls",
										"sTitle": "Modify Service Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "sNo" },
							              	{  "sName": "patientId" },
											{ "sName": "patientName" },
							              	{  "sName": "date" },							              	
							              	{ "sName": "episodeId" },
											{  "sName": "contactNo" },
											{ "sName": "InvestigationGroup"},
											{  "sName": "servicePrice" },
											{ "sName": "InvestigationsOrdered"},
											{ "sName": "referralDoctor" },
											{ "sName": "referralDoctor" }
								
											
										]
				});
			}
				
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Modify Service Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="modifyServicePriceReports.do" method="post">		
					<table>
						<tr>
							<td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
							<td><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
								<input type="hidden" name="frDate" id="frDate"/></td>
							<td id="toDateLbl">To Date<span class="mandatory">*</span></td>
							<td><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
								<input type="hidden" name="tDate" id="tDate"/>
							</td>
							<td style="display:none;">Service Category<span class="mandatory">*</span></td>
							<td style="display:none;"><select style="background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]">	
									<option value="">Select</option>
									<option value="radiology">Radiology</option>
								</select>
							</td>
						</tr>
						
					</table>	
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('displayModifyServicePriceReport')" />
								<input type="hidden" id="dispatch" name="dispatch" />
							</th>
						</tr>
					</table>
					<table>
						<tr>
							<td><h3 id="rprtText"></h3></td>
						</tr>
					</table>
					<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
					<table id="modifyServiceTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient Id</th>
								<th>Patient Name</th>
								<th>Encounter Id</th>								
								<th>Investigation Group</th>								
								<th>Added/Deleted Investigations</th>
								<th>Actual servicePrice</th>
								<th>Modified servicePrice</th>
								<th>Status</th>
								<th>Added/Deleted by</th>
								<th>Added/Deleted DateTime</th>
								
							</tr>
						</thead>
						<tbody>
							<% 	
								if(list!=null && list.size()>0){ 
									int listSize	=	list.size();
									for(int i = 0; i < listSize; i++){
										Object[] ep = (Object[])list.get(i);%>
										<tr>
											<td align="center"><%=i+1%></td>
									<%	if(ep.length>0 && ep[0]!=null){%>
											<td><%=ep[0].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}if(ep.length>1 && ep[1]!=null){%>
											<td><%=ep[1].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}if(ep.length>2 && ep[2]!=null){%>
											<td><%=ep[2].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}if(ep.length>3 && ep[3]!=null){%>
											<td><%=ep[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(ep.length>4 && ep[4]!=null){%>
											<td><%=ep[4].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}if(ep[5]==null && ep[6]!=null){%>
									<td><%=ep[6].toString()%></td>
									<%	}else if(ep.length>5 && ep[5]!=null){%>
											<td><%=ep[5].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	} 
									 if(ep.length>6 && ep[6]!=null && ep[5]!=null && !ep[5].toString().equals(ep[6].toString())){%>
											<td><%=ep[6].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}
										 if(ep.length>7 && ep[7]!=null){										
										String  status = "";
									if(ep[5]!=null && ep[6]!=null && Double.parseDouble(ep[5].toString())!=Double.parseDouble(ep[6].toString()) && ep[7].toString().equals("1")){
										status = "Price Modified";%>
							        	<td><%=status%></td>
								<%	}else if(ep[7].toString().equals("1")){
											status = "Added";%>
										<td><%=status%></td>
							        <%}else if(ep[7].toString().equals("0")){
										status = "Deleted";%>
							        	<td><%=status%></td>
							       <% }   
										}else{ %>
										<td></td>
								<%	}if(ep.length>8 && ep[8]!=null){%>
											<td><%=ep[8].toString()%></td>
									<%	}else{ %>
											<td></td>
									<%	}if(ep.length>9 && ep[9]!=null){%>
										<td><%=sdf3.format(ep[9])%></td>
										<%	}else{ %>
										<td></td>
									<%	} %>
					
									</tr>
								  <%}list.clear(); }%>
						</tbody>
					</table>
					
				</form>
				<style type="text/css">
				#modifyServiceTbl td, th {
					font-size: 10px;
				}
			</style>
			</div>
			
		</div>
	</body>