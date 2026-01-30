<%@ page import="java.util.Date"%>
	<head>
		<script type="text/javascript">
		
			$(function() {
				grid_refresh();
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
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "otaWorkListAction.do?dispatch=pacSearchForAnesthetist&fromDate="+fromDate+"&toDate="+toDate,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{  "sName": "Id",bVisible:false },
													{ "sName": "patId" },
													{ "sName": "pat_name"},
													//{ "sName": "episodeId"},
													{ "sName": "Age"},
													{ "sName": "Gender"},
													{ "sName": "Diagnosis"},
													{ "sName": "Procedure"},
													{ "sName": "Speciality"},
													{ "sName": "Surgeon"},
													{ "sName": "Anesthesiologist"},
													{ "sName": "Anesthesia Type"},
													{ "sName": "Estimated Date"},
													{ "sName": "Estimated Time"}
												 ]
								} );
				document.getElementById("otId").value	=	"";				
				//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
			}
			
			
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					var url='preAnaesthesiaWLAction.do?dispatch=displayPreAnesNotes&otWorklistId='+aData[0];
					var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
				}
			});
			
			function MM_openBrWindow(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'PAC Woklist',
						message:  '<%=status%>',
						timeout:   2000
					});
		<%		}	%>
			});
			$(function(){
			  var myTable=$('#patient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Anesthesia Work List', 
							message:  'Special symbols are not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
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
					<h3>Anaesthetist PAC Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="preAnaesthesiaWLAction.do" method="post">
					<table>
						<tr>
							<td  align=right >Date [From - To]</td>
							<td  align="left">
								<input type="text" class="input_field_medium validate[custom[custdate],maxSize[10]] input-text datepicker]"  id="fromDate" name="fromDate" maxlength="10" size="10" value="" />&nbsp;-
								<input type="text" class="input_field_medium validate[custom[custdate],future[#fromDate],maxSize[10]] input-text datepicker]"  id="toDate" name="toDate" maxlength="10" size="10" value="" />
							</td>
							<td align="left"><input type="button" name="search" id="search" value="Search" onClick="searchRec()"/></td>
							<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
						</tr>
					</table>
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>ID</th>
										<th>Patient ID</th>
										<th>Patient Name</th>
										<!--<th>Encounter Id</th>-->
										<th>Age</th>
										<th>Gender</th>
										<th>Diagnosis</th>
										<th>Procedure</th>
										<th>Speciality</th>
										<th>Surgeon</th>
										<th>Anesthesiologist</th>
										<th>Anesthesia Type</th>
										<th>Requested Date</th>
										<th>Requested Time</th>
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