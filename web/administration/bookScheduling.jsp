    <head>
	<style>
	#abc td{text-align:center}
	</style>
        <script type="text/javascript">
		
			$(function() {
				$('#fromDate').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
				$('#toDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
			});

				var clickEnabled = true;

	/*-- Row click event to capture row value --*/
	$('#patient tbody tr').live('click', function (event) {
		if (!clickEnabled) {
			return; // Prevent further action if click is disabled
		}
		clickEnabled = false; // Disable further clicks		

		/* Change the color of the row which is selected */
		$(oTable.fnSettings().aoData).each(function () {
			$(this.nTr).removeClass('row_selected');
		});

		$(event.target.parentNode).addClass('row_selected');
		var aData = oTable.fnGetData(this); // Get data row

		/* Ensure valid data */
		if (aData !== null) {  
			// Perform AJAX request and wait for completion
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=searchScheduleDetails&fromDate=" + aData[3] + "&toDate=" + aData[3] + "&empId=" + aData[11] + "&fromTime=" + aData[5] + "&toTime=" + aData[6],
				dataType: "json",
			}).done(function(data) {  // Ensures execution only after AJAX success
				var scheduled = true;  // Reset inside AJAX response
				if (data.Messages.length) {
					$.each(data.Messages, function(i, item) {
						if (item.status === 'scheduled') {
							scheduled = false;
						}
					});
				}

				// Convert aData[6] (12-hour format) to Date object
				var slotTime = convertTo24HourTime(aData[6]); 
				var currentTime = new Date(); // Get current time
				// If the slot is scheduled or has passed, show an alert
				if(scheduled && slotTime < currentTime) {
					alert("This slot has already passed.Please select another slot.");
					setTimeout(function() {
						clickEnabled = true;
					}, 3000);
					return; // Stop further execution
				}

				// Proceed only if the slot is available
				if (aData[4] == "0") {
					document.getElementById("rosterId").value = aData[0];
					var bookScheduled = "bookSchedule";					
					var rosName = document.getElementById("rosterId").value;
					var url = 'showcalend.do?dispatch=displayDate&rosName=' + rosName + '&slotDate=' + aData[3] + '&slotFromTime=' + aData[5] + '&slotToTime=' + aData[6] + '&bookScheduled=' + bookScheduled;
					var targetWin = window.open(url, '_abc', 'scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
				} else {
					jQuery.blockUI({ 
						theme: true, 
						title: 'Resource Scheduling', 
						message: aData[2] + ' is on Leave on ' + aData[3], 
						timeout: 2000 
					});
				}

				// Enable clicking again after processing
				setTimeout(function() {
					clickEnabled = true;
				}, 3000);
			});
		}
	});

			/* Function to Convert 12-hour Time to 24-hour Date Object */
			function convertTo24HourTime(time12h) {
				var today = new Date();
				var [time, modifier] = time12h.split(' ');
				var [hours, minutes] = time.split(':');

				if (modifier === 'PM' && hours !== '12') {
					hours = parseInt(hours) + 12;
				} else if (modifier === 'AM' && hours === '12') {
					hours = '00';
				}

				return new Date(today.getFullYear(), today.getMonth(), today.getDate(), hours, minutes);
			}

			
			/*$("#patient tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("rosterId").value	=	aData[0];		
					var rosName		  = 		document.getElementById("rosterId").value;
					MM_openBrWindow1('showcalend.do?dispatch=displaySchedule&rosName='+rosName+'','124','width=1100,height=600,scrollbars=1,toolbar=no,location=no');
				}
			});*/
		
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate=document.getElementById('fromDate').value;
						var toDate=document.getElementById('toDate').value;
						var oTable1 = $("#patient").dataTable();
						oTable1.fnDestroy();
						oTable	=	$("#patient").dataTable( {
										"fnRowCallback": function( nRow, aData, iDisplayIndex) {
											if(aData[4]=='1'){
												$('td', nRow).css("background-color", "#E77471");
											}else{
												$('td', nRow).css("color", "#000");
											}
										},
										"bServerSide": true,
										"sAjaxSource": "bookSchedule.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"aLengthMenu": [ [10,25, 50, 100,100000], [10,25, 50, 100, "ALL"]],
										"iDisplayLength": 25,
										"bJQueryUI": true,
										"aoColumns": [	
														{ "sName": "department","bVisible":false ,"bSortable": false},
														{ "sName": "resourceType","bSortable": false },
														{ "sName": "resourceName","bSortable": false },
													
														{ "sName": "rosteredDate","bSortable": false  },
													
														{  "sName": "fromTime","bSortable": false ,"bVisible":false },
														{ "sName": "toTime","bSortable": false  },
														{  "sName": "day","bSortable": false },
													    { "sName": "patients" ,"bSortable": false},
														{  "sName": "leave","bSortable": false},
												        {  "sName": "leave","bSortable": false}
													   ]
									});
								
					}
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				oTable	=	$("#patient").dataTable( {
								"fnRowCallback": function( nRow, aData, iDisplayIndex) {
									if(aData[4]=='1'){
										$('td', nRow).css("background-color", "#E77471");
									}else{
										$('td', nRow).css("color", "#000");
									}
								},
								"bServerSide": true,
								"sAjaxSource": "bookSchedule.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"aLengthMenu": [ [10,25, 50, 100,100000], [10,25, 50, 100, "ALL"]],
								"iDisplayLength": 25,
								"bJQueryUI": true,
								"aoColumns": [	
												{ "sName": "department" ,"bVisible":false,"bSortable": false},
												{ "sName": "resourceType" ,"bSortable": false},
												{ "sName": "resourceName","bSortable": false },
											
												{ "sName": "rosteredDate","bSortable": false, },
											
												{  "sName": "fromTime" ,"bSortable": false ,"bVisible":false},
												{ "sName": "toTime","bSortable": false  },
												{  "sName": "day","bSortable": false },
													{ "sName": "patients","bSortable": false},
												{  "sName": "leave","bSortable": false},
												{  "sName": "leave","bSortable": false}
											  ]
							});
                            // setTimeout(refresh, 20000);
			});

			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			function MM_openBrWindow1(theURL,winName,features) { 				
				 window.open(theURL,winName,features);				 	
		    }
			
			$(document).ready(function (){
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			$(function(){
			  var myTable=$('#patient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Book Scheduling', 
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
			
        </script>
    </head>
	<body id="dt_example">
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Book Scheduling</h3>    
            </div>
		<form id="searchForm" name="searchForm" action="bookSchedule.do" method="post">			
			<div id="container">
				<div>
					<table>
						<tr>
							<td>From Date</td>
							<td><input type="text" id="fromDate" name="fromDate" style="width:100px"; class="input_field_medium validate[required,custom[custdate],maxSize[10]] text-input datepicker" maxlength="10" readonly /></td>
							<td>To Date</td>
							<td><input type="text" id="toDate" name="toDate" style="width:100px"; class="input_field_medium validate[required,custom[custdate],future[#fromDate],maxSize[10]] text-input datepicker" maxlength="10" readonly  /></td>
							<td><input type="button" id="search" name="search" value="Search"/></td>
						</tr>
					</table>
				</div>
				<div id="demo_jui">
					<table id="patient" class="display" width="100%" border="0">

					<!--<table id="patient" class="display" width="100%">-->

						<thead>
							<tr  id="abc" align="center" style="tr>td{text-align:center}">	
							    <th width="25%"  align="center">Roster Id</th>
								<th width="25%"  align="center">Department</th>
								<th width="25%"  align="center">Resource Name</th>
								<th width="11%" align="center">Rostered Date</th>
								<th width="25%"  align="center">Leave</th>	
								<th width="10%"  align="center">From Time</th> 
								<th width="10%"  align="center">To Time</th>
								<th width="5%"  align="center">Slots Interval</th>
								<th width="5%"  align="center">Day</th>
								<th width="5%"  align="center">Room Number</th>
								
								
							</tr>
						</thead>
						<tbody> </tbody>
					</table>
				</div>
			</div>	
			<div align="right">
				<input type="hidden" name="dispatch" id="dispatch"/>
				<input type="hidden" name="rosterId" id="rosterId"/> 				
			</div>
		</form>
		</div>
		</div>
    </body>