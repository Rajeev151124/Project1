<%@page import="com.cgsl.neura.bean.TurnAroundOtTbl"%>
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
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat(util.getDateFormat());
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();
	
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
					<%	Date fromDate			= null;
						Date toDate			= null;
						String reportCategory	= "";
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf2.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate	=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf2.format(toDate)%>';
					<%	}
						if(request.getAttribute("reportCategoryList")!=null){
							list	=	(ArrayList)request.getAttribute("reportCategoryList");%>
							document.getElementById("rprtText").innerHTML='OT SURGERY REPORT';
							otSurgeryReport();
							document.getElementById('otSurgeryTbl').style.display	=	"table";
					
				<%		}%>
			});			
			
			function otSurgeryReport(){	
				var	str = 'OT Surgery Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#otSurgeryTbl','<%=userName%>');
			});
				$("#otSurgeryTbl").dataTable( {
					"oTableTools" : {
						"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value,
							"bShowAll" : false
						} ]
					},	
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "sNo" },
											{  "sName": "patientId" },
											{ "sName": "patientName" },
											{  "sName": "surgeon" },
											{ "sName": "department" },
											{ "sName": "bedNo"},
											{ "sName": "roomName"},
											{ "sName": "procedureName" },
											{ "sName": "typeOfSurgery"},
											{ "sName": "postedTime"},
											{ "sName": "arrivalTime"},
											{ "sName": "surgeryTime" },
											{ "sName": "durationOfSurgery"},
											{ "sName": "remarksDelay/Cancelled"},
											{ "sName": "dateofsurgery"},
											{ "sName": "dateofsurgery"}
											
										]
				});
			}
			
			
			
			function exportToExcelFun() {
			var str="OTSURGERYREPORT";
				if(str=="OTSURGERYREPORT"){
						$j('#otSurgeryTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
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
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>OT Surgery Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="canceledServiceReports.do" method="post">		
					<table>
						<tr>
							<td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="fromDate" style="background-color: #ECF6C3;" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
								<input type="hidden" name="frDate" id="frDate"/>
							</td>
							<td id="toDateLbl">To Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
								<input type="hidden" name="tDate" id="tDate"/>
							</td>	
						</tr>
						
					</table>	
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('displayOTSurgeryReport')" />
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
					<table id="otSurgeryTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient Id</th>
								<th>Patient Name</th>
								<th>Surgeon</th>
								<th>Department</th>
								<th>Bed No.</th>
								<th>Room Name</th>
								<th>Procedure Name</th>
								<th>Type Of Surgery</th>
								<th>Posted Time</th>
								<th>Arrival Time</th>
								<th>Surgery Time</th>
								<th>Duration of Surgery</th>
								<th>Remarks Delay/Cancelled</th>
								<th>Date of Surgery</th>
								<th>Payer</th>
							</tr>
						</thead>
						<tbody>
							<% 	if(list!=null && list.size()>0){ 
									String time1 = "";
									String time2 = "";
									Date date1 = null;
									Date date2 = null;
									long difference = 0l;
									long diffMinutes = 0l;
									long diffHours = 0l;
									for(int i = 0; i < list.size(); i++){
										Object[] turn = (Object[])list.get(i);%>
										<tr>
											<td align="center"><%=i+1%></td>
										<% if(turn.length>0 && turn[0]!=null){%>
												<td><%=turn[0]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>1 && turn[1]!=null){%>
												<td><%=turn[1].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>2&& turn[2]!=null){%>
												<td><%=turn[2].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>3&& turn[3]!=null){%>
												<td><%=turn[3].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>4&& turn[4]!=null){%>
												<td><%=turn[4].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>5&& turn[5]!=null){%>
												<td><%=turn[5].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>6&& turn[6]!=null){%>
												<td><%=turn[6]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>7&& turn[7]!=null){%>
												<td><%=turn[7]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>8&& turn[8]!=null){%>
												<td><%=turn[8]%></td>
										<%	}else{ %>
												<td></td>
										<%	}
											if(turn.length>9&& turn[9]!=null){%>
												<td><%=sdf.format((Date)turn[9])%></td>
										<%	}else{ %>
												<td></td>
										<%	}
											if(turn.length>10&& turn[10]!=null){%>
												<td><%=sdf.format((Date)turn[10])%></td>
										<%	}else{ %>
												<td></td>
										<%	} 
											time1 = "";
											time2 = "";
											if(turn[11]!=null && turn[12]!=null  ){
												if(turn.length>11&& turn[11]!=null){
													time1 = turn[11].toString();
												}
												if(turn.length>12&& turn[12]!=null){
													time2 = turn[12].toString();
												}
												date1 = format.parse(time1);
												date2 = format.parse(time2);
												difference = date2.getTime() - date1.getTime();
												diffMinutes = difference / (60 * 1000) % 60;
												diffHours = difference / (60 * 60 * 1000) % 24;
												if(diffMinutes>0){%>
													<td><%=diffHours%> hr <%=diffMinutes%> mins</td>
											<%  }else{%>
													<td><%=diffHours%> hr</td>
											<%	}
											}else{%>
												<td></td>
									<% 		}
										 	if(turn.length>13&& turn[13]!=null){%>
												<td><%=turn[13].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}
										if(turn.length>14&& turn[14]!=null){%>
												<td><%=sdf1.format(turn[14])%></td>
										<%	}else{ %>
												<td></td>
										<%	}
										 	if(turn.length>15&& turn[15]!=null){%>
												<td><%=turn[15]%></td>
										<%	}else{ %>
												<td></td>
											<%}%>
										</tr>
								  <%}
									
								}%>
						</tbody>




					</table>
				</form>
				<style type="text/css">
					#otSurgeryTbl td, th {
						font-size: 10px;
					}
				</style>
			</div>
		</div>
	</body>
	