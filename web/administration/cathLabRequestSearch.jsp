    <head>
        <script type="text/javascript">
		
			$(function() {
				$('#fromDate').datepicker({ 
					//minDate: new Date,
					changeMonth: true,
					changeYear: true,
					//yearRange: "-0:+100",
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					//minDate: new Date,
					changeMonth: true,
					changeYear: true,
					//yearRange: "-0:+100",
					dateFormat: 'dd/mm/yy',
				});
			});
			
		
			$(document).ready(function () {
				//$("#materialMaster").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#searchForm").validationEngine(); // for non ajax calls
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				gridRefresh();
			});
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 	= $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable({
											"bServerSide": true,
											"sAjaxSource": "searchCathSchedule.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [
													{  "sName": "cathid",bVisible:true },
													{ "sName": "pname"},
													{ "sName": "age"},
													{ "sName": "pid"},
													{ "sName": "eid"},
													{ "sName": "docid"},
													{ "sName": "prodname"},
													{ "sName": "rdate"},
													{ "sName": "rtime"},
													{ "sName": "diag"},
													{ "sName": "remarks"},
													{ "sName": "status"}
													],
								"fnDrawCallback": function () {
											$('#patient tr').on('click', function (e) {
												var data = "";
												if ( typeof oTable != 'undefined' ) {
													data=oTable.fnGetData(this);
												}
												if(data!=null){
													if(data[11]=="Booked"){
														$('#myMenu').disableContextMenuItems('#Booked');
														$('#myMenu').enableContextMenuItems('#Update');
														$('#myMenu').enableContextMenuItems('#Completed');
														$('#myMenu').enableContextMenuItems('#Cancel');
													}
													if(data[11]=="Cancel"){
														$('#myMenu').disableContextMenuItems('#Booked');
														$('#myMenu').disableContextMenuItems('#Update');
														$('#myMenu').disableContextMenuItems('#Completed');
														$('#myMenu').disableContextMenuItems('#Cancel');
													} 
													if(data[11]=="Completed"){
														$('#myMenu').disableContextMenuItems('#Booked');
														$('#myMenu').disableContextMenuItems('#Update');
														$('#myMenu').disableContextMenuItems('#Cancel');
														$('#myMenu').disableContextMenuItems('#Completed');
													}
													$(this).contextMenu({
														menu: 'myMenu',
														data:data															
													},
													function (action, el, pos, data) {
														if (action== 'Update') {
															document.getElementById("otreqId").value	=	data[0];
															document.searchForm.dispatch.value	=	'display';
															$('#searchForm').trigger('submit');
														}else{
																var jqxhr = $.post("searchCathSchedule.do?dispatch=statusUpdate", {type: "data", id:data[0],value:action,success: function (data){
																			 // window.location.reload(true);
																} }).done(function(responseText) { 
																		if(responseText == "success") {
																			oTable.fnDraw();
																		} 
																	})	
														}		
													});
												}
											});	
								}
					} );
					}						
				});
			}); 
			function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
			$(function(){			  
			  var myTable=$('#patient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'CathLab Search', 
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
			
			var oTable;
			function gridRefresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 	= $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable({
											"bServerSide": true,
											"sAjaxSource": "searchCathSchedule.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [
													{  "sName": "cathid",bVisible:true },
													{ "sName": "pname"},
													{ "sName": "age"},
													{ "sName": "pid"},
													{ "sName": "eid"},
													{ "sName": "docid"},
													{ "sName": "prodname"},
													{ "sName": "rdate"},
													{ "sName": "rtime"},
													{ "sName": "diag"},
													{ "sName": "remarks"},
													{ "sName": "status"}
													],
								"fnDrawCallback": function () {
											$('#patient tr').on('click', function (e) {
												var data = "";
												if ( typeof oTable != 'undefined' ) {
													data=oTable.fnGetData(this);
												}
												if(data!=null){
													if(data[11]=="Booked"){
														$('#myMenu').disableContextMenuItems('#Booked');
														$('#myMenu').enableContextMenuItems('#Update');
														$('#myMenu').enableContextMenuItems('#Completed');
														$('#myMenu').enableContextMenuItems('#Cancel');
													}
													if(data[11]=="Cancel"){
														$('#myMenu').disableContextMenuItems('#Booked');
														$('#myMenu').disableContextMenuItems('#Update');
														$('#myMenu').disableContextMenuItems('#Completed');
														$('#myMenu').disableContextMenuItems('#Cancel');
													} 
													if(data[11]=="Completed"){
														$('#myMenu').disableContextMenuItems('#Booked');
														$('#myMenu').disableContextMenuItems('#Update');
														$('#myMenu').disableContextMenuItems('#Cancel');
														$('#myMenu').disableContextMenuItems('#Completed');
													}
													$(this).contextMenu({
														menu: 'myMenu',
														data:data															
													},
													function (action, el, pos, data) {
														if (action== 'Update') {
															document.getElementById("otreqId").value	=	data[0];
															document.searchForm.dispatch.value	=	'display';
															$('#searchForm').trigger('submit');
														}else{
																var jqxhr = $.post("searchCathSchedule.do?dispatch=statusUpdate", {type: "data", id:data[0],value:action,success: function (data){
																			 // window.location.reload(true);
																} }).done(function(responseText) { 
																		if(responseText == "success") {
																			oTable.fnDraw();
																		} 
																	})	
														}		
													});
												}
											});	
								}
					} );
			}
						
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Cath Lab schedule Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchCathSchedule.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="patient" class="display">
								<thead>
									<tr>
										<th width="25%">CathLab ReqId</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Age</th>
										<th width="25%">Patient Id</th>
										<th width="25%">Episode Id</th>
										<th width="25%">Physician Name</th>
										<th width="25%">Procedure</th>
										<th width="25%">Request Date</th>
										<th width="25%">Time</th>								
										<th width="25%">Diagnosis</th>
										<th width="25%">Remarks</th>
										<th width="25%">status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="otreqId" id="otreqId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li ><a href="#Booked">Booked</a></li>
			<li ><a href="#Update">Update</a></li>
			<li ><a href="#Cancel">Cancel</a></li>
			<li ><a href="#Completed">Completed</a></li>
		</ul>
    </body>