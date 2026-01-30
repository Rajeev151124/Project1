<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.HousekeepingProcessTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%> 
 <jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="maintenanceVO" class="com.cgsl.neura.bean.HousekeepingProcessTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<style>
			a:link,a:visited,a:active{
				color:#000;
			}
			a:hover{
				color:#000000;
			}
		</style>
		<script>
			$(function() {
				var date 		 =	new Date();
				var currentMonth =	date.getMonth();
				var currentDate  =	date.getDate();
				var currentYear  =	date.getFullYear();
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
			$('#search').live('click', function (event) {
				grid_refresh();
			}); 
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var floorId=document.getElementById('floorId').value;
			//	alert("fromDate----toDate"+fromDate+"------"+toDate);
				var oTable1 = $("#maintenancewl").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#maintenancewl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "maintenanceWork.do?dispatch=searchPendingServices&fromDate="+fromDate+"&toDate="+toDate+"&floorId="+floorId+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	
												{  "sName": "Bed Id",bVisible:false },
												{  "sName": "Bed Name" },
												{  "sName": "Room" },
												{ "sName": "Nursing Station" },
												{ "sName": "Floor" },
												{ "sName": "Item Name" },
												{ "sName": "Remarks"},
												{ "sName": "Quantity"},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Confirm</button>');
															b.button();
													/*		b.on('click',function(){
																var jqxhr = $.post("maintenanceWork.do?dispatch=confirmService", {type: "data", maintainceProcessId:oData[9],success: function (data) {	}	})
																	.done(function(responseText) { 
																		//grid_refresh();
																		//if(responseText == "success") {
																							//getNurseList();
																							oTable.fnDraw();
																					//	}
                                                                     //oTable.fnDraw();

																	})
																return false;
															});*/
															b.on('click',function(){
																var url='maintenanceWork.do?dispatch=confirmService&maintainceProcessId='+oData[9];
																var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
																grid_refresh();
																return false;
															});
													
															$(nTd).empty();
															$(nTd).prepend(b);
															
													},
													"bSortable": false
												}
												
											]	
							});	
						//	oTable.fnSetColumnVis( 9, false );
						//	oTable.fnSetColumnVis( 0, false );
			}
				
				
			
			
			
		var  oTable;
			$(document).ready(function(){
				grid_refresh();	
				$("#maintenanceForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		String msg="";
				if(request.getAttribute("status")!=null){
					msg=request.getAttribute("status").toString();%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Maintenance Item', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		} %>
		});
		
		
	</script>			 
</head>
<body>
	<div id="content">            
        <div id="wrapper">
		<div style="" id="titletxt">
            <h3>Maintenance Work List</h3>    
        </div>
			<form name="maintenanceForm" id="maintenanceForm" action="maintenanceWork.do" method="post">
				<table  border="0" width="100%">
					<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate]] text-input datepicker" onblur="checkGreaterDate();"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate]] text-input datepicker" onblur="checkGreaterDate();"/></td>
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
									
									<td><input type="button" id="search" name="search" value="Search"/></td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
					</tr>					
				</table>
				<div id="container">
					<div id="demo_jui">
						<table id="maintenancewl" class="display">
							<thead>
									<tr>
										
										<th>Bed Id</th>
										<th>Bed Name</th>
										<th>Room</th>
										<th>Nursing Station</th>
										<th>Floor</th>
										<th>Item Name</th>
										<th>Maintenance Remarks</th>
										<th>Quantity</th>
										<th>Status</th>
									</tr>
								
							</thead>
						<tbody> </tbody>
						</table>
						<input type="hidden" name="dispatch" id="dispatch" />
						<input type="hidden" id="bedId" name="bedId"/>				
												
					</div>
				</div>
			</form>
		</div>
	</div>
</body>