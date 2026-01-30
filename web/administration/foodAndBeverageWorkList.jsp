<%@ page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript">
		
			$(function() {
				grid_refresh();
			});
			
			function search1(){
				var floorId 		= 	$('#floorId').val();
				var patId			= 	$('#patientID').val();	
				var nursingId 		= 	$('#nursingStationId').val();
				if((floorId == 0 || floorId==""|| floorId=="null") && patId==""){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Nursing WorkList', 
						message:  'Please select Floor or Patient ID', 
						timeout:   2000 
					});
				}else{
					grid_refresh();
				}
			}
			
			function grid_refresh() {
				var oTable1 = $("#foodBeverage").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#foodBeverage").dataTable( {
									"oTableTools": {
										"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
										"aButtons": [
											
											{
												"sExtends": "print",
												"sTitle": "Dietitian Worklist",
												"bShowAll": false
											}
										]
									},
									"sDom": 'T<"clear">lfrtip',
									"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
										$(nRow).children().each(function(index, td) {							
													if(index ==14)  {							
														if ($(td).html() === "") {
															$(td).parent().css("color", "#000");
														}else {
															$(td).parent().css("color", "#FF3229");
														}                    
													}
										});                       
										return nRow;
									},
									"bServerSide": true,
									"sAjaxSource": "foodAndBeverageWorkListAction.do?dispatch=search&floorId="+document.getElementById('floorId').value+"&nursingId="+document.getElementById('nursingStationId').value+"&ipdPatientId="+document.getElementById('patientID').value,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
								});
				oTable.fnSetColumnVis( 0, false , false);
				//oTable.fnSetColumnVis( 13, false );
				//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
			}
			
			/*--row click event to capture row value which is invisible--*/
			$('#foodBeverage tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				var aData = oTable.fnGetData(this);
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientId").value			=	aData[2];
					document.getElementById("foodBeveragesId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$("#floorId").removeClass("validate[required]");
					$('#searchForm').trigger('submit');
				}
			});
			
			/*$("#patient tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientId").value	=	aData[1];
					document.getElementById("episodeId").value	=	aData[3];
					document.searchForm.dispatch.value	=	'dwlClinicalRecord';
					$('#searchForm').trigger('submit');
				}
			});*/
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status"); 
						if(request.getAttribute("foodBeverageId")!=null){
						int foodId	= Integer.parseInt(request.getAttribute("foodBeverageId").toString());%>	
						var fid	=	<%=foodId%>;
						$('<div></div>').appendTo('body')
							.html('<div><h6><%=status%> <br> Do you want to print details?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									Close: function () {
										$(this).dialog("close");
									},
									Sticker: function () {
										printPatient(fid);
										$(this).dialog("close");
									}/*,Form: function () {
										printDietDetails(fid);
										$(this).dialog("close");
									}*/
								},
								close: function (event, ui) {
									$(this).remove();
								},
								create: function() {
									var dialogElement = $(this);
									var windowWidth = $(window).width();
									var windowHeight = $(window).height();
									var dialogWidth = dialogElement.width();
									var dialogHeight = dialogElement.height();

									// Calculate the top and left positions to center the dialog
									var top = (windowHeight - dialogHeight) / 5;
									var left = (windowWidth - dialogWidth) / 3;
									// Set the dialog's position manually
									dialogElement.dialog("option", "position", [left, top]);
								}
						});
					<%}else{%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Food & Beverage WorkList', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% 	}
				}  	%>
			});
			
			function printPatient(fid) {
				var queryString 	= 	"";	 
				queryString 		= 	queryString +"foodId="+fid+"&";   
				MM_openBrWindow('dietStickerPrint.jsp?'+queryString,'','width=750,height=900');	  
			}
			function printDietDetails(fid) {
				var queryString 	= 	"";	 
				queryString 		= 	queryString +"foodId="+fid+"&";   
				MM_openBrWindow('dietDetailsPrint.jsp?'+queryString,'','width=750,height=900');	  
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			$(function(){
			  var myTable=$('#foodBeverage').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Food and beverage worklist', 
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
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientWithIPDTypeOpenEncounters",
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-"+ item.episodeId +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			function resetServiceValues(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
			}
			function refresh(){
				grid_refresh();	
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Food & Beverages Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="foodAndBeverageWorkListAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table width="100%">
								<tbody>
									<TR>
										<td align=right>Patient ID</td>
										<td>  
											<input type="text" id="patientID" name="patientID" class="input_field_medium"></input>
											<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
										</td>
									</TR>
									<TR>
										<td align=right>Floor</td>
										<td>  
											<select id="floorId" name="floorId" onchange="getNursingName(this.value,'nursingStationId')" class="input_field_mdropdown validate[required]">
											<option value="">Select</option>
								<% 			try {	    
											Hashtable ht		= 	util.getFloorWithOutAtidhiList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0; 
											String desc			=	"";
											int floorId			=	0;
											if(bean.getMasterFloorTbl() != null) {
												floorId		=	bean.getMasterFloorTbl().getFloorId(); 
											}
											for(int i=0;i<listOfIds.size();i++) {
												id 				= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 			= 	ht.get(id).toString();
												if(floorId	==	id) {	%>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%					} else {	%>
													<option value="<%=id%>" > <%=desc%></option>
							<% 					}				
											}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
											</select>
										</td>
									</TR>
									<TR>
										<td align=right>Nursing Station</td>
										<td>  
											<select id="nursingStationId" name="nursingStationId"  class="input_field_mdropdown">
												<option value="">Select</option>
									
											</select>&nbsp;
											<input type="button" id="search" name="search" value="Search" onClick="search1()">
										</td>
										<td align="right"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</TR>
								</tbody>
							</table>
							<table id="foodBeverage" class="display" width="100%">
								<thead>
									<tr>
										<th style="display:none">Id</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Admitting Doctor</th>
										<th>Diet Plan</th>
										<th>Diet Timing</th>
										<th>Diet Specification</th>
										<th>Food Items</th>
										<th>Date of Admission</th>
										<th>Nursing Station</th>
										<th>Room</th>
										<th>Bed</th>
										<th>Requested Room</th>
										<th>Remarks</th>
										<th>Reason For Change</th>
										<th>Changed By</th>
										<th>Remarks From Clinical Dashboard</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="foodBeveragesId" id="foodBeveragesId"/>
				</form>
			</div>
		</div>
	</body>