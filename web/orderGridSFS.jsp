    <head>
        <title>..:: Neura -  Services Search ::..</title>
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
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#services tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#services tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				var i=0;
				document.getElementById("serviceCategory").value='<%=request.getParameter("serviceCat")%>';
				document.getElementById("patientId").value='<%=request.getParameter("patientID")%>';
				document.getElementById("episodeId").value='<%=request.getParameter("episodeID")%>';
				oTable	=	$("#services").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchServices.do?dispatch=searchServices&purpose="+document.getElementById("serviceCategory").value,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								aoColumnDefs  : [
											{
												"bUseRendered": false,
												"fnRender" : function ( oObj ) {
													return '<input type="checkbox" id='+ ++i +' value='+oObj.aData[1]+' > ';
												},
												sClass: 'center', 
												"aTargets": [ 0 ],
												
											}],
								"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
													i=0;
												 } 		
							});
							oTable.fnSetColumnVis( 1, false,false );
			});
			
			/*function addRow(id,val){
				console.log("===================="+id+"=================================="+val);
				var length=	oTable.fnGetData().length;
				console.log("-----------------"+length);
				if(document.getElementById(id).checked){
					getServicePrice(id,"","",$('#patientId').val(),$('#episodeId').val());
				}
			}*/
			
			function addRow(){
				var str="";
				var length=	oTable.fnGetData().length;
				for(var i=1;i<=length;i++){
					if(document.getElementById(i).checked){
						document.getElementById(i).checked	=	false;
						var matId	=	document.getElementById(i).value;
						jQuery.blockUI({ css: { border: 'none', 
							padding: '10px', 
							backgroundColor: '#000', 
							'-webkit-border-radius': '10px', 
							'-moz-border-radius': '10px', 
							opacity: .5, 
							color: '#fff'
						} });
						$.ajax({
							type: "GET",
							url: "ajaxAction.do?dispatch=getServicePriceFromPayer&service="+matId+"&payer="+"&payerPlan="+""+"&payerGroup="+""+"&patientId="+$('#patientId').val()+"&episodeId="+$('#episodeId').val()+"&rateType=",
							dataType:"text",
							success: function(data){
								//var data = $(xml).find('tag').text();
								if(data!=""){
									addServiceRows(data);
								}else{
									str	=	str	+","+matId;
								}
							}
						});
						jQuery.unblockUI();
					}
				}
				/*if(str!=""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Service not attached to Selected Payer Plan', 
						timeout:   3000 
					});
				}*/
			}	
			
			function addServiceRows(result){
				window.opener.addServiceRows(result);
			}
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Services SFS</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchServices.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="services" class="display">
								<thead>
									<tr>
										<th></th>
										<th>Service ID</th>
										<th>Service Name</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="button" name="add" id="add" value="Add" onclick="addRow()"/>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="serviceCategory" id="serviceCategory"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="serviceId" id="serviceId"/>
				</form>
			</div>
		</div>	
    </body>
</html>