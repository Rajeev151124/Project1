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
									"sAjaxSource": "praWorkListAction.do?dispatch=praSearch",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{  "sName": "Id",bVisible:false },
													{  "sName": "patientQ" },
													{ "sName": "patId" },
													{ "sName": "pat_name"},
													{ "sName": "episodeId"},
													{ "sName": "speciality"},
													{ "sName": "doctor"},
													{ "sName": "Action"},
													{ "sName": "status"},
													{ "sName": "episode_status"}
												 ]
								} ).makeEditable({
									sUpdateURL: "praWorkListAction.do?dispatch=praSearchUpdate",
									"aoColumns": [
										null,
										null,
										null,
										null,
										null,
										null,
										{
											tooltip: 'Double Click to change status of patient',
											loadtext: 'loading...',
											type: 'select',
											onblur: 'cancel',
											submit: 'Ok',
											data: '{"Pending":"Pending","Arrived":"Arrived"}',
                						}
									]
								});
				//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
			}
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'Doctor Woklist',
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
							title:    'PRA Worklist', 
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
					<h3>PRA Worklist<a class="right" href="javascript:refresh();" >Refresh</a></h3>
				</div>
				<form id="searchForm" name="searchForm" action="doctorWorkListAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>ID</th>
										<th>Patient Q</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Speciality</th>
										<th>Doctor</th>
										<th>Action</th>
										<th>Status</th>
										<th>Encounter Status</th>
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