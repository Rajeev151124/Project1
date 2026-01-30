<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.MaternityStagesSearchVO"%>
<%@page import="java.util.Date"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MaternityStagesSearchVO" scope="page" />
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Maternity Search ::..</title>
		<style>
	A:link {color:black;}
	A:visited {color:black;}
	A:active {color:black;}
	A:hover {color: red;}
</style>
		<script>
		
			function set(target){
				document.searchForm.dispatch.value=target;
			}
			function set1(){
				window.location.reload(true);
			}
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria+"&stage=maternitySearch";
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status) {	
				document.getElementById("patientId").value=id;episodeId
				document.getElementById("patientId").focus();
				document.getElementById("episodeId").value=episodeId;
			}
			
			$(document).ready(function() {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			 <% if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Maternity Stages', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
			});
			
			var oTable;
			$(document).ready(function () {
				
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
				var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var oTable1 = $("#episode").dataTable();
						oTable1.fnDestroy();
						var patientId=$('#patientId').val();
						var episodeId=$('#episodeId').val();
						document.getElementById('episode').style.display='table';
						
						oTable	=	$("#episode").dataTable( {
									"bServerSide": true,
									"bLengthChange": false,
									"sAjaxSource": "maternityAllStagesAction.do?dispatch=searchStages&patientId="+patientId+"&episodeId="+episodeId+"",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
										$('td:eq(2)', nRow).html('<a href="maternityAllStagesAction.do?dispatch=displayStage1&stage1Id='+aData[2]+'">' + aData[2] + '</a>');
										$('td:eq(3)', nRow).html('<a href="maternityAllStagesAction.do?dispatch=displayStage2&stage2Id='+aData[3]+'">' + aData[3] + '</a>');
										$('td:eq(4)', nRow).html('<a href="maternityAllStagesAction.do?dispatch=displayStage3&stage3Id='+aData[4]+'">' + aData[4] + '</a>');
										return nRow;
									},
								});
					}
				});
				
			}); 
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Maternity Stages Search</h3>    
				</div>
				<form  id="searchForm" name="searchForm" action="maternityAllStagesAction.do" method="post">
					<table>
						<tr>
							<td align="right">Patient ID<span class="mandatory">*</span></td>
							<td align="right"><input type="text"  id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
										<a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
												<img border="0" src="images/icon_sfs.gif" class="icon">
										</a>
							</td>
							<td align="right">Episode ID<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="episodeId" name="episodeId" class="input_field_medium validate[required]" readOnly /></td>
							<td colspan="4"><input type="button" id="search" name="search" value="Search" /><input type="button" id="reset" name="reset" value="Reset" onclick="set1('reset');"/></td>
								<input type="hidden" name="dispatch" id="dispatch"/>
						</tr>
						<tr>
						</tr>
					</table>
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:opx solid">
					<div id="demo_jui">
					<table  width="100%" id ="episode" class="display" style="display:none;">
						<thead>
							<tr> 
								<th>Patient ID</th>
								<th>Episode ID</th>
								<th>Stage1ID</th>
								<th>Stage2ID</th>
								<th>Stage3ID</th>
							</tr>
						</thead>
						
					</table>
					</div>
				</form>
			</div>
		</div>
	</body>
</html>
