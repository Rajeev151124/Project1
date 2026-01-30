<%@ page import="java.util.Date"%>
<%@page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
	<head>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>	
		<script type="text/javascript">
		
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					//onSelect: checkGreaterDate,
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					//onSelect: checkGreaterDate,
				});
			});	
			$('#housekeepingWl tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTableOpd.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTableOpd.fnGetData(this); // get datarow
				/*assign a value to display*/
				var popups1 = [];
				var popups2 = [];
				if(aData[6] == "RC"){
					//alert("Bed Name"+aData[2]);
					if (null != aData) {  // null if we clicked on title row
						var url='housekeepingWorkListAction.do?dispatch=getRoomCheckList&bedId='+aData[1];
						var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:800; dialogHeight:650;');					
					
					}
				}
				gridRefreshOpd();
			});
			function gridRefreshOpd() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var floorId =  document.getElementById("floorId").value;
			
				var oTable1 = $("#housekeepingWl").dataTable();
				oTable1.fnDestroy();
				oTableOpd		=	$("#housekeepingWl").dataTable({										
											"bServerSide": true,
											"sAjaxSource": "housekeepingWorkListAction.do?dispatch=searchHouseKeepingWL&fromDate="+fromDate+"&toDate="+toDate+"&floorId="+floorId+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	{  "sName": "Sn No.",bVisible:false },
															{  "sName": "Bed Id",bVisible:false},
															{ "sName" : "Bed Name"},
															{ "sName": "Nursing Station"},
															{ "sName": "Room"},
															{ "sName": "Floor"},
															{ "sName": "Status"},
				],
				
											"fnDrawCallback": function() {
												$('#housekeepingWl tr').on('mouseenter', function (e) {
													var data = "";
													if ( typeof oTableOpd != 'undefined' ) {
														data = oTableOpd.fnGetData(this);
														if(data!=null){
															$(this).contextMenu({
																menu: 'myMenu',
																data:data															
															});
															
														}
													}
												});
												$('#myMenu tr').on('mouseout', function (e) {
													$(".contextMenu").hide();
												});
									}
				} );
}
	function gridRefreshMain() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var floorId =  document.getElementById("floorId").value;
				var bedId = document.getElementById("bedId").value;
			
				var oTable2 = $("#maintainanceWl").dataTable();
				oTable2.fnDestroy();
				oTablemain		=	$("#maintainanceWl").dataTable({										
											"bServerSide": true,
											"sAjaxSource": "housekeepingWorkListAction.do?dispatch=searchMaintainanceWl&fromDate="+fromDate+"&toDate="+toDate+"&floorId="+floorId+"&bedId="+bedId+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	
															{  "sName": "Bed Id"},
															{ "sName" : "Bed Name"},
															{ "sName": "Nursing Station"},
															{ "sName": "Room"},
															{ "sName": "Floor"},
															{ "sName": "Status"},
															{ "sName": "MaintainceProcessId",bVisible:false},
															{
																"aTargets": [0],
																"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
																  document.getElementById("bedId").value = oData[1];
																		var b = $('<button style="margin:0">Confirm</button>');
																		b.button();
																		b.on('click',function(){
																			var jqxhr = $.post("housekeepingWorkListAction.do?dispatch=ConfirmHouseKeepng", {type: "data", maintainceProcessId:oData[7], success: function (data) {	}	})
																				.done(function(responseText) { 
																					//grid_refresh();
																					//if(responseText == "success") {
																										//getNurseList();
																										oTablemain.fnDraw();
																								//	}
			                                                                     //oTable.fnDraw();

																				})
																			return false;
																		});
																		$(nTd).empty();
																		$(nTd).prepend(b);
																		
																},
																"bSortable": false
															}
				],
		});
}
			 $('#search').live('click', function (event) {
				gridRefreshOpd();
				gridRefreshMain();
				
			}); 
			
			/* Ajax Data grid*/
			var oTableOpd;
			var oTable;
			var sampleTable;
			$(document).ready(function () {
				$("#houseKeepingWlForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");%>
					jQuery.blockUI( { 
			            theme:     true, 

			            title:    '', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>	
				gridRefreshOpd();
				gridRefreshMain();
				
			});
			/* function search(){
				var floorId 		= 	$('#floorId').val();	
				var nursingId 		= 	$('#nursingStationId').val();
				if((floorId == 0 || floorId==""|| floorId=="null")){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Nursing WorkList', 
						message:  'Please Select Floor', 
						timeout:   2000 
					});
				}else{
					gridRefreshOpd();
				}
			} */
			
			function refresh(){
				gridRefreshOpd();
				gridRefreshMain();
				
			}
			
			function set(target) {
				document.saveForm.dispatch.value = target;
			}
			
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>House Keeping Worklist</h3>
				</div>
				<form id="houseKeepingWlForm" name="houseKeepingWlForm" action="housekeepingWorkListAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate]] text-input datepicker" onblur="checkGreaterDate();"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate]] text-input datepicker"onblur="checkGreaterDate();"/></td>
									<td align=right>Floor</td>
									<td>  
										<select id="floorId" name="floorId"  class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try {	    
											Hashtable ht		= 	util.getFloorList();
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
									<td><input type="button" id="search" name="search" value="Search"></td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>House Keeping WorkList</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="housekeepingWl" class="display" width="100%">
								<thead>
									<tr>
										<th>Sn No</th>
										<th>Bed Id</th>
										<th>Bed Name</th>
										<th>Room</th>
										<th>Nursing Station</th>
										<th>Floor</th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>

						</div>
						<div id="demo_jui">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Maintenance WorkList</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="maintainanceWl" class="display" width="100%">
								<thead>
									<tr>
										<th>Sno</th>
										<th>Bed Id</th>
										<th>Bed Name</th>
										<th>Room</th>
										<th>Nursing Station</th>
										<th>Floor</th>										
										<th>MaintainceProcessId<th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>								
						</div>
					</div>
					<input type="hidden" id="bedName" name="bedName"/>
					<input type="hidden" id="bedId" name="bedId"/>
					<input type="hidden" id="maintainceProcessId" name="maintainceProcessId"/>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="roomId" id="roomId"/>
					
				</form>
			</div>
		</div>
		<!-- <ul id="myMenu" class="contextMenu">
			<li ><a href="#requestForItem">Request For Linen</a></li>
					 
		</ul> -->
		
		
	</body>