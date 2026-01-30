<%@ page import="java.util.Date"%>
	<head>
	<style>
		a.right {
		   display: inline-block;
		   text-align: right;
		   width: 95%;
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
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchAdmissionAdvice",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{  "sName": "date",bVisible:false},
													{  "sName": "pat_Id"},
													{  "sName": "pat_name" },
													{ "sName": "episodeId" },
													{ "sName": "age"},
													{ "sName": "gender"},
													{ "sName": "speciality"},
													{ "sName": "doctor"},
													{ "sName": "recorded_by"},
													{ "sName": "recorder_date"},
													{ "sName": "remarks"}
												 ]
								} );
								/* $('#patient tr').live('mouseover', function () {
									var data = "";
									if ( typeof oTable != 'undefined' ) {
										data=oTable.fnGetData(this);
										if(data!=null){
											var sTitle;
											sTitle= data[10];
											this.setAttribute( 'title', sTitle );
										}	
									}
								} );
								oTable.$('tr').tooltip( {
									"delay": 0,
									"track": true,
									"fade": 250
								} ); */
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
							title:    'Patient Registration Search', 
							message:  'Special symbols not allowed', 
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
					<!--<h3>Adviced Admissions<a class="right" href="javascript:refresh();" >Refresh</a></h3>-->
					<h3 style="float:left;">Adviced Admissions</h3><div style="float:right;margin: 5px 10px 5px 5px;"><a class="right" href="javascript:refresh();" ><b>Refresh</b></a></div>
				</div>
				<form id="searchForm" name="searchForm" action="doctorWorkListAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>Date</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Speciality</th>
										<th>Doctor</th>
										<th>Recorded By</th>
										<th>Recorded Date</th>
										<th>Remarks</th>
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