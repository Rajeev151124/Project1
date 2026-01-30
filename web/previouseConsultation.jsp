	<head>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/themes/base/jquery-ui.css" media="all"/>
		<link type="text/css" rel="stylesheet" href="grid/media/themes/smoothness/jquery-ui-1.7.2.custom.css" media="all"/>
		<script type="text/javascript" src="grid/scripts/jquery.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script type="text/javascript">
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				<%String patId	=	request.getParameter("patientId");%>
				var str	=	'<%=patId%>';
				//alert("patientId==="+str);
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "prevEncounters.do?dispatch=searchPreviousEncounter2&patientId="+str,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	
												{ "sName": "Episode_Id" },
												{ "sName": "Doctor_name" },
												{ "sName": "Generated_date" },
												//{ "sName": "Generated_date" },
												{ "sName": "Generated_date" },
												{ "sName": "Generated_date" },
												{ "sName": "Generated_date" },
												{ "sName": "Generated_date" }
											 ]
							});
			});
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Previous Consultation</h3>
				</div>
				<form id="searchForm" name="searchForm" action="prevEncounters.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:opx solid">
						<div id="demo_jui">
							<table id="patient" class="display">
								<thead>
									<tr>
										
										<th>Episode ID</th>
										<th>Doctor Name</th>
										<th>Speciality</th>
										<!--<th>unit</th>-->
										<th>Encounter Date</th>
										<th>Status</th>
										<th>Episode Type</th>
										<th>Payment Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="familyHistory" id="familyHistory"/>
				</form>
			</div>
		</div>
	</body>