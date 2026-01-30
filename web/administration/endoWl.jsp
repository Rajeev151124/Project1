<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="java.util.Calendar"%>
<%@ page import="java.text.SimpleDateFormat"%>


<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDate1=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfDate2=	new SimpleDateFormat("HH:mm");

	tp.saveToken(request);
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
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>		
		<script type="text/javascript">
		
			$(function() {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					grid_refresh();	
				}
			});
			$('#search').live('click', function (event) {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					grid_refresh();	
				}
			});
			
			$(function() {
				$('#fromDate').datepicker({ 
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+100",
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+100",
					dateFormat: 'dd/mm/yy',
				});
			});
			
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#endoWl").dataTable();
				var str='';
				oTable1.fnDestroy();
					str = 'Reports on Endoscopy';
						$("#pdf").off('click').on('click',function()
					{
						generatePDF(false,str+' ','From : '+ document.getElementById('fromDate').value +'  To : '+document.getElementById('toDate').value,'#endoWl','<%=userName%>');
					});
				oTable		=	$("#endoWl").dataTable( {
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
									"bServerSide": true,
									"sAjaxSource": "endoWlForm.do?dispatch=searchEndoWl&fromDate="+fromDate+"&toDate="+toDate,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{  "sName": "endoRequestId"},
													{ "sName": "patientname" },
													{ "sName": "Age"},
													{ "sName": "Gender"},
													{ "sName": "patientId"},
													{ "sName": "encounterId"},
													{ "sName": "doctorName"},
													{ "sName": "procedureName"},
													{ "sName": "time"},
													{ "sName": "diagnosis"},
													{ "sName": "remarks"},
													{ "sName": "status"}
												 ],
												 "fnRowCallback": function( nRow, aData, iDisplayIndex ) {
													 if(aData!=null){
														if(aData[11]=="Booked"){
																 $('td', nRow).css("background-color", "#FADA5E");
														}
														if(aData[11]=="Cancel"){
															$('td', nRow).css("background-color", "#ef8888");
														}
														if(aData[11]=="Completed"){
															$('td', nRow).css("background-color", "#50C878");
														}
													}
												 }
								} );
			}
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
					<%	Date fromDate			= null;
						Date toDate				= null;
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf1.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate		=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf1.format(toDate)%>';
							
					<%	}
						if(request.getAttribute("status")!=null){
							String status=(String)request.getAttribute("status");%>
							jQuery.blockUI( {
								theme:     true,
								title:    'Endoscopy WorkList',
								message:  '<%=status%>',
								timeout:   2000
							});
				<%		}	%>
			});
			function searchRec(){
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					grid_refresh();	
				}
			}
			
			function refresh(){
				grid_refresh();	
			}
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Endoscopy Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="endoWlForm.do" method="post">
					<table>
						<tr>
						<% 	Date d= new Date();
							Calendar cal2					=	Calendar.getInstance();
							String currDate=sdf.format(d);
				cal2.setTime(d);
				cal2.add(Calendar.DAY_OF_YEAR, -7);
				Date frDate=cal2.getTime();
				String yesDate=sdf.format(frDate);
								%>
							
							<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td>
								<input type="text" class="input_field_medium validate[required,custom[custdate],maxSize[10]] input-text datepicker]"  id="fromDate" name="fromDate" maxlength="10" size="10" value='<%=currDate%>' />&nbsp;-
									<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td>
								<input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate],maxSize[10]] input-text datepicker]"  id="toDate" name="toDate" maxlength="10" size="10" value='<%=currDate%>' />
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
							<td align="left"><input type="button" name="search" id="search" value="Search" onClick="searchRec()"/></td>
							<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
						</tr>
					</table>
					<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
					<div id="container">
						<div id="demo_jui">
							<table id="endoWl" class="display" width="100%">
								<thead>
									<tr>
										<th>Endo Request ID</th>
										<th>Patient Name</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Patient Id</th>
										<th>Encounter Id</th>
										<th>Doctor Name</th>
										<th>Procedure Name</th>
										<th>Time</th>
										<th>Diagnosis</th>
										<th>Remarks</th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="otId" id="otId"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
	</body>