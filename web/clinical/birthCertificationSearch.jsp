<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
         <script type="text/javascript">

			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });
			});
			
			
			/*--row click event to capture row value which is invisible--*/
			$('#birthCertificate tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria+"&stage=birthCertificate";
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			$("#birthCertificate tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("babyId").value			=	aData[0];
					MM_openBrWindow('birthCertificate.jsp?babyId='+aData[0],'','width=750,height=900');
				}
				
				//document.searchForm.dispatch.value	=	'display';
				
				//$('#searchForm').trigger('submit');
			});
			
			$(function() {
				// grab the button and assign event
			  $("#search").click(function() {
					var formStatus=$("#searchForm").validationEngine('validate');
					if(!formStatus) {
						return false;
					}
					birthCertificate();
					return true;
				});
			}); 
			
			var oTable;
			function birthCertificate(){
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var patientId=document.getElementById('patientId').value;
				var oTable1 = $("#birthCertificate").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#birthCertificate").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "birthRegistration1.do?dispatch=searchBirthCertification&fromDate="+fromDate+"&toDate="+toDate+"&patientId="+patientId+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							
			}
			
			$(document).ready(function () {
				$("#searchForm").validationEngine();
				birthCertificate();
			});
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,dob) {
				document.getElementById("patientId").value=id;
			}
			function clearPatId(){
				document.getElementById("patientId").value="";
			}
        </script>
        
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Birth Certificate Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchBirthCertification.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>Patient ID </td>
									<td><input type="text" id="patientId" name="patientId"  class="input_field_medium validate[optional,maxSize[40]]" maxlength="40" readonly="readonly" /> </td>
									<td><a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
											<img border="0" src="images/icon_sfs.gif" class="icon">
									</a></td>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
									<td><input type="button" id="clear" name="clear" value="Clear" onClick="clearPatId()"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="birthCertificate" class="display" width="100%">
								<thead>
									<tr>
										<th width="25%">Baby ID</th>
										<th width="25%">Mother ID</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Episode ID</th>
										<th width="25%">Delivery Method</th>
										<th width="25%">Delivery Date</th>
										<th width="25%">Delivery Time</th>
										<th width="25%">Gender</th>
										<th width="25%">Still Birth</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="babyId" id="babyId"/> 
					<input type="hidden" name="patientId" id="patientId"/> 
					<input type="hidden" name="patientName" id="patientName"/> 
				</form>
			</div>
		</div>
    </body>
</html>