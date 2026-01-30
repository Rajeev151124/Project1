<%@ page import="java.util.Date"%>
	<head>
		<style>
			a.right {
			   display: inline-block;
			   text-align: right;
			   width: 88%;
			}
		</style>
		<script type="text/javascript">
		
			$(function() {
				grid_refresh();
			});
			
			function grid_refresh() {
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "wardNurseOtWLAction.do?dispatch=otWorklistSearchForWardNurse",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{ "sName": "Id",bVisible:false },
													{ "sName": "patId" },
													{ "sName": "pat_name"},
													{ "sName": "episodeId"},
													{ "sName": "Age"},
													{ "sName": "Gender"},
													{ "sName": "Diagnosis"},
													{ "sName": "Procedure"},
													{ "sName": "Speciality"},
													{ "sName": "Surgeon"},
													{ "sName": "Anesthesiologist"},
													{ "sName": "Anesthesia Type"},
													{ "sName": "Estimated Time"},
													{ "sName": "Action"},
													{ "sName": "status"},
													{ "sName": "Episode Status",bVisible:false},
													{ "sName": "addSurgn"},
													{ "sName": "addAnest"},
												 ]
								});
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
					var url='otNurseWorkListAction.do?dispatch=displayPreOpCheckList&otWorklistId='+aData[0];
					var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
				}
			});
			
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Woklist',
						message:  '<%=status%>',
						timeout:   2000
					});
		<%		}	%>
			   var myTable=$('#patient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Nurse Worklist', 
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
			
			function refresh(){
				grid_refresh();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Nurse Worklist<a class="right" href="javascript:refresh();" >Refresh</a></h3>
				</div>
				<form id="searchForm" name="searchForm" action="wardNurseOtWLAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>ID</th>
										<th>Patient ID</th>
										<th>Patient Name</th>
										<th>Encounter ID</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Diagnosis</th>
										<th>Procedure</th>
										<th>Speciality</th>
										<th>Surgeon</th>
										<th>Anesthesiologist</th>
										<th>Anesthesia Type</th>
										<th>Scheduled Time</th>
										<th>Action</th>
										<th>Status</th>
										<th>Encounter Status</th>
										<th>Additional Surgeon</th>
										<th>Additional Anesthesiologist</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
	</body>