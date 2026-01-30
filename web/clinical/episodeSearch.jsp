    <head>
	<style>
	.small-text {
    font-size: 12px;
	}
  .input-small {
    font-size: 12px;
    height: 22px;
    padding: 2px 4px;
  }.input-small {
  width: 90px;
}
.button-small {
  width: 60px;
}
  </style>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#episode tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#episode tbody tr").live('click',function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate]]');
				$('#toDate').removeClass('validate[required,custom[custdate]]');		
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientId").value	=	aData[1];
					document.getElementById("episodeId").value	=	aData[3];
				}
				var status=aData[7];
				if(status!="close"){
					document.searchForm.dispatch.value	=	'displayEpisode';
					$('#searchForm').trigger('submit');
				}
			});
			
$(function() {
		var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
		previousValue = "";
		$( "#patientID" ).autocomplete({
			minLength: 3,
			source: "ajaxAction.do?dispatch=searchPatientForEncounter",
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 600
				});					
				},
			select: function( event, ui ) {
				$(" #patientID ").val( ui.item.id );
				document.getElementById("patientID").readOnly=true;
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("patientID").value='';
					return false;
				}
			}
		}).keyup(function() {
			var isValid = false;
			for (i in validOptions) {
				if (validOptions[i]==(this.value.slice(-1))) {
					isValid = true;
				}
			}
			if (isValid) {
				this.value = previousValue
			} else {
				previousValue = this.value;
			}
		}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
			return $( "<li>" )
			.append( "<a>" + item.id + "-" + item.name + "-" + item.mobile+"</a>" )
			.appendTo( ul );
			
		};	
		
	});
		$(function() {
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
					}
				});
				$("#search1").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
					}
				});
			});
	
					function grid_refresh() {
					var today = new Date();
					var dd = String(today.getDate()).padStart(2, '0');
					var mm = String(today.getMonth() + 1).padStart(2, '0');
					var yyyy = today.getFullYear();
					var currentDate = dd + '/' + mm + '/' + yyyy;

					var fromDate = document.getElementById('fromDate').value || currentDate;
					var toDate = document.getElementById('toDate').value || currentDate;
					var patientID = document.getElementById('patientID').value.trim();
					var patId = document.getElementById('PatientID1').value.trim();
					var MobileNumber = document.getElementById('MobileNumber').value.trim();

					var queryParts = [];

					if (patId !== "") {
						queryParts.push("patId=" + encodeURIComponent(patId));
					}
					if (MobileNumber !== "") {
						queryParts.push("MobileNumber=" + encodeURIComponent(MobileNumber));
					}
					if (fromDate !== "") {
						queryParts.push("fromDate=" + encodeURIComponent(fromDate));
					}
					if (toDate !== "") {
						queryParts.push("toDate=" + encodeURIComponent(toDate));
					}
					if (patientID !== "") {
						queryParts.push("patientID=" + encodeURIComponent(patientID));
					}
					
					var ajaxUrl = "episodeSearchAction.do?dispatch=searchEpisode&" + queryParts.join("&");
					var oTable1 = $("#episode").dataTable();
					oTable1.fnDestroy();

					oTable = $("#episode").dataTable({
						"fnRowCallback": function(nRow, aData, iDisplayIndex, iDisplayIndexFull) {
							$(nRow).children().each(function(index, td) {
								if (index == 5) {
									if ($(td).html() === "close") {
										$(td).parent().css("color", "#374A99");
									} else {
										$(td).parent().css("color", "#000");
									}
								}
							});
							return nRow;
						},
						"bServerSide": true,
						"sAjaxSource": ajaxUrl,
						"bProcessing": true,
						"sPaginationType": "full_numbers",
						"bJQueryUI": true
					});

					oTable.fnSetColumnVis(0, false, false);
					oTable.fnSetColumnVis(8, false, false);
					oTable.fnSetColumnVis(9, false, false);
					oTable.fnSetColumnVis(10, false, false);
				}

			var oTable;
			$(document).ready(function () {
			var today = new Date();
				var dd = String(today.getDate()).padStart(2, '0');
				var mm = String(today.getMonth() + 1).padStart(2, '0'); 
				var yyyy = today.getFullYear();
				var currentDate = dd + '/' + mm + '/' + yyyy;

				var fromDate = document.getElementById('fromDate').value || currentDate;
				var toDate = document.getElementById('toDate').value || currentDate;
				//var fromDate=document.getElementById('fromDate').value;
				//var toDate=document.getElementById('toDate').value;
				var patientID=document.getElementById('patientID').value;
				oTable	=	$("#episode").dataTable( {
				"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
					//alert(aData);
									$(nRow).children().each(function(index, td) {							
												if(index == 6)  {							
													if ($(td).html() === "close") {
														$(td).parent().css("color", "#374A99");
													}else {
														$(td).parent().css("color", "#000");
													}                    
												}
									});                       
									return nRow;
								},
								"bServerSide": true,
								"sAjaxSource": "episodeSearchAction.do?dispatch=searchEpisode&fromDate="+fromDate+"&toDate="+toDate+"&patientID="+patientID+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});	
							oTable.fnSetColumnVis( 0, false, false );
							oTable.fnSetColumnVis( 8, false, false );
							oTable.fnSetColumnVis( 9, false, false );
							oTable.fnSetColumnVis( 10, false, false );
							
							$('#fromDate').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy'});
							$('#toDate').datepicker({ maxDate: new Date,dateFormat: 'dd/mm/yy'});
			});
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			});
			$(function(){
				  var myTable=$('#episode').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Episode Search', 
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
				function resetServiceValues(){
		          document.getElementById("patientID").value='';
		          document.getElementById("patientID").readOnly=false;
	          }
				function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
				function clearValues(){
				document.getElementById("PatientID1").value='';
		        document.getElementById("MobileNumber").value='';
				}
				
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Encounter Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="episodeSearchAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr class="small-text">
									<td>From Date</td>
									<td><input type="text" id="fromDate" style="width: 100px;" name="fromDate" class="input_field_medium input-small validate[custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate"  style="width: 100px;" name="toDate" class="input_field_medium input-small validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td>Patient ID</td><td><input type="text" id="patientID" name="patientID"     style="width: 115px;"
									class="input-small" class="input_field_medium"></input></td>
									<td><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
									<td style="white-space: nowrap;">Patient ID</td>
									<td>
									<input type="text" id="PatientID1" name="PatientID1" maxlength="14"
									style="width: 115px;"
									class="input-small"
									oninput="this.value = this.value.replace(/[^a-zA-Z0-9]/g, '').toUpperCase();" />
									</td>
									<td style="white-space: nowrap;"><span style="color: red;">OR</span> Mobile Number</td>
									<td>
									<input type="text" id="MobileNumber" name="MobileNumber" size="12" maxlength="10"
										 class="input-small"
										 oninput="this.value = this.value.replace(/[^0-9]/g, '').slice(0, 10);" />
									</td>
									<td>
									<input type="button" id="search1" name="search1" value="Search" />
									<input type="button" id="clear" name="clear" value="Clear" onclick="clearValues();"  />
									
									<!--<span style="color: red; white-space: nowrap; font-size: 11px;">(With-Out Auto Search)</span>-->
								  </td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="episode" class="display" width="100%">
								<thead>
									<tr>
										<th>Generated Date</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Doctor Name</th>
										<th>Encounter Type</th>
										<th>Encounter Date</th>
										<th>Status</th>
										<th></th>
										<th></th>
										<th></th>
										<th>Phone Number</th>
			
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/> 
					<input type="hidden" name="PatientID1" id="PatientID1"/> 
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
    </body>