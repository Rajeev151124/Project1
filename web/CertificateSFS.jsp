<html>
    <head>
        <title>..:: Neura - Material Master SFS ::..</title>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
        <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/base/jquery-ui.css" media="all"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/smoothness/jquery-ui-1.7.2.custom.css" media="all"/>
		<link type="text/css" rel="stylesheet" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script type="text/javascript" src="grid/scripts/jquery.js"></script>
        <script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<%  String lno	=	"";
		if(request.getParameter("lno") != null) {
			lno		=	request.getParameter("lno").toString();
		} if(request.getAttribute("Linenos") != null) {
			lno 	=	request.getAttribute("Linenos").toString();
		}	%>		
        <script type="text/javascript"> 
		
			/*--row click event to capture row value which is invisible--*/
			
				
			$('#materialMaster tbody tr').live('click', function (event) {   
		$('#fromDate').removeClass('validate[required,custom[custdate]]');
				$('#toDate').removeClass('validate[required,custom[custdate]]');	
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			$("#visitMaster tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); 
				//alert("good====="+aData[8]);
				document.getElementById("materialId").value	=	aData[0];
				var ss4=document.getElementById("materialId").value
								
								if(ss4!=null){
									getMinStockCount(ss4);									
								}
								
				if (null != aData) {  
				
					document.getElementById("materialId").value	=	aData[0]; 
				}
				
				window.opener.getMaterialIdFromMaterialSFS(aData[0],aData[1],aData[4],aData[5],aData[6]); //patient id,patient name,gender,dob
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				var today = new Date();
				var dd = String(today.getDate()).padStart(2, '0');
				var mm = String(today.getMonth() + 1).padStart(2, '0'); //January is 0!
				var yyyy = today.getFullYear();
				today = dd + '/' + mm + '/' + yyyy;
						document.getElementById('fromDate').value=today;
						document.getElementById('toDate').value=today;

				oTable	=	$("#visitMaster").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "sickLeaveCertificateAction.do?dispatch=searchCertificateSFS&fromDate="+document.getElementById('fromDate').value+"&toDate="+document.getElementById('toDate').value+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								
							});
							
							$('#fromDate').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy'});
							$('#toDate').datepicker({ maxDate: new Date,dateFormat: 'dd/mm/yy'});
			});
		
					var startDate="";
					var EndDate="";
					var id="";
			function getMinStockCount(ss4) {
				
				
				$.ajax({
					type: "GET",
					url: "clinicalRecordAjaxAction.do?dispatch=getSickIds&patId="+ss4,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							
							$.each(data.userDetails, function(i,data){								
									startDate=data.sickLeaveFrom;		
									 EndDate=data.sickLeaveTo;
										id=data.slcId;
									 if(startDate!=null && EndDate!=null){
									vignesh(startDate,EndDate,id);
									 }
							});
							
						}else{
							window.close();
						}
						
					}
					
				});
				
			}

$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate	=	document.getElementById('fromDate').value;
						var toDate		=	document.getElementById('toDate').value;					
						var oTable1 	= 	$("#visitMaster").dataTable();
						oTable1.fnDestroy();
						
						oTable	=	$("#visitMaster").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "sickLeaveCertificateAction.do?dispatch=searchCertificateSFS&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								
							});
					}						
				});
			}); 
			var vinnu="";
				function vignesh(startDate,EndDate,id) {
									$('<div></div>').appendTo('body')
						.html('<div><font size="2"><center>The Patient Has Leave Sanctioned From  <b style="color:Blue !important;">'+ startDate+'</b> To <b style="color:Blue !important;">'+EndDate+'</b> Certificate No :- <b style="color:Blue !important;">'+id+'</b><br>  To contiue the Medical Leave Press Yes,else for preparing Fitness certificate press No and Goto Fitness Certificate</center></font></div>')
						.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 350, height: 250,overlay: { opacity: 0.3, background: "white" }, resizable: false,
							buttons: {
								Close: function () {
										$(this).dialog("close");								
								},
								No: function () {
									
									window.opener.location.reload();
									window.close();
									location.reload();
								},
								Yes: function () {
																		
									window.close();
					window.opener.getMaterialIdFromMaterialSFS2(EndDate);
								}
							},
							close: function (event, ui) {
								window.opener.location.reload();
								window.close();
								location.reload();
								
								
							}
					    });
									}
							
				$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				
					});
									
        </script>

    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Visit  SFS</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="sickLeaveCertificateAction.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate"  class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
							<div id="demo_jui">
							<table id="visitMaster" class="display" width="100%">
								<thead>
									<tr>										
										<th width="20%">Patient Id</th>
										<th width="40%">Patient Name</th>
										<th width="30%">Visit Id</th>
										<th>Visit Type</th>											
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="materialId" id="materialId"/>
						
						<input type="hidden" name="lineNo" id="lineNo" value="<%=lno%>"/>						
					</div>
				</form>
			</div>
		</div>
    </body>
</html>	