<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.ArrayList"%>
<% Utility util = Utility.getInstance(); %>
<%HttpSession session1	=	request.getSession(false);
  UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");%>
	<head>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script type="text/javascript">
		
			$(function() {
				grid_refresh();
			});
			
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 4,
					source: "ajaxAction.do?dispatch=searchPatientForFileTracking",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
							return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							return false;
						}
					}
				}).focus(function(){
					  $(this).autocomplete('search');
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
					.append( "<a>" + item.id + "-" + item.name +  "</a>" )
					.appendTo( ul );
					
				};	
				
			});

			
			function grid_refresh() {
				var patId=document.getElementById('patientId').value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "secretaryWLAction.do?dispatch=searchFileTrackingForPatient&patientId="+patId,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{  "sName": "Id",bVisible:false },
													{ "sName": "patId" },
													{ "sName": "pat_name"},
													{ "sName": "toLocationId",bVisible:false},
													{ "sName": "toLocationdesc"},
													{ "sName": "fromLocationId",bVisible:false},
													{ "sName": "fromLocationdesc"},													
													{ "sName": "reason"},
													{ "sName": "toGenBy"},
													{ "sName": "toGenDate"},
													{ "sName": "acceptedBy"},
													{ "sName": "acceptedDate"}	
												 ],

								} );
				oTable.$('tr').tooltip( {
					"delay": 0,
					"track": true,
					"fade": 250
				} );							
			}
			
			
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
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
							title:    'OT Work List for nurse Search', 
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
			function resetServiceValue(){
			document.getElementById("patientId").value='';
			document.getElementById("patientId").readOnly=false;
			document.getElementById("barcodeId").value='';
			document.getElementById("barcodeId").readOnly=false;
			}
			$(document).keypress(
					function(event){
					 if (event.which == '13') {
						 if(document.getElementById("barcodeId").value!=null && document.getElementById("barcodeId").value!=""){
							 barcodeDetails();
						 }
						event.preventDefault();
					  }


			});
			function barcodeDetails(){
				var jqxhr = $.post("ajaxAction.do?dispatch=searchPatientForFileTrackingBarcode", {type: "data", barcodeId:document.getElementById("barcodeId").value,success: function (data) {	}	})
																.done(function(responseText) {
																var jsonResponse = JSON.parse(responseText);
																$(" #barcodeId ").val( jsonResponse.id );
																document.getElementById("barcodeId").readOnly=true;	
																$(" #patientId ").val( jsonResponse.id );
																document.getElementById("patientId").readOnly=true;
																
																})
			}
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
		<div id="dialog_form" title="Cancel Service"></div>
		<div id="dialog_form2" title="Tranfer Location"></div>
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>File Tracking screen</h3>
				</div>
				<form id="searchForm" name="searchForm" action="fileTrackingAction.do" method="post">
					<table>
						<tr>
							<td width="15%" align=right><b>Barcode ID</b></td>						
							<td width="15%">
								<input type="text" class="input_field_medium " id="barcodeId" size="15" name="barcodeId" autofocus="autofocus" maxlength="14" value="" /> 																		
							</td>
							<td width="15%" align=right>Patient ID<span class="mandatory">*</span></td>						
							<td width="30%">
								<input type="text" class="input_field_medium validate[required]" id="patientId" size="15" name="patientId"  maxlength="14" value="" /> 
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>
								<input type="button" name="search" id="search" value="Search" onClick="searchRec()"/>
							</td>	
							<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
						</tr>
					</table>
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>ID</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>fromLocationId</th>
										<th>From Location</th>
										<th>ToLocationId</th>
										<th>To Location</th>
										<th>Reason</th>
										<th>File Transfered by</th>
										<th>File Transfer Date</th>
										<th>File Accepted by</th>
										<th>File Accepted Date</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li class="cancel"><a href="#cancel">Cancel</a></li>
			<li class="returnToMrd"><a href="#returnToMrd">Return To Mrd</a></li>
			<li class="tranferToOtherLoc"><a href="#tranferToOtherLoc">Transfer To Other Location</a></li>
			<li class="issue"><a href="#issue">issue</a></li>
		</ul>
	</body>