<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%	
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf3   =   new SimpleDateFormat("MMM/yyyy");
	Date date				=	new Date();
	ArrayList list	=	new ArrayList();
	
%>
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<script type="text/javascript">
		
			var oTable;
			var oTable2;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				});
			function gridRefresh1() {
				var itemName	=	document.getElementById("itemName").value;
				var oTable1 = $("#raisedSetTbl").dataTable();
				oTable1.fnDestroy();
				oTableOpd		=	$("#raisedSetTbl").dataTable({										
											"bServerSide": true,
											"sAjaxSource": "laundryStoreAction.do?dispatch=searchLaundryStore&itemName="+itemName,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											
				} );
			}
			function gridRefresh() {
				var oTable1 = $("#raisedSetTbl").dataTable();
				oTable1.fnDestroy();
				oTableOpd		=	$("#raisedSetTbl").dataTable({										
											"bServerSide": true,
											"sAjaxSource": "laundryStoreAction.do?dispatch=searchLaundryStore1",																		
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											
				} );
			}
			$(function() {
					gridRefresh(); 
			});
	$(function() {
	var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
	previousValue = "";
		$( "#itemName" ).autocomplete({
			minLength: 3,
			source: "ajaxAction.do?dispatch=searchLaundryMaterials",
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 350
				});					
			},		
			select: function( event, ui ) {
				$(" #itemId").val( ui.item.itemCode );
				$(" #itemName ").val( ui.item.itemDesc );
				//$(" #setName ").val( ui.item.setDesc );
				$(" #itemIdh ").val( ui.item.itemId );
				//$(" #setIdh ").val( ui.item.setId );
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("itemName").value='';
					document.getElementById("itemId").value='';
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
			.append( "<a>" + item.itemDesc +"</a>" )
			.appendTo( ul );
			
		};	
		
});
					
			function set(target){
					document.saveForm.dispatch.value=target;		
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
					<div style="" id="titletxt">
						<h3>Laundry Store</h3>
					</div>
				<form id="searchForm" name="searchForm"action="laundryStoreAction.do" method="post">
						<div id="demo_jui">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Master Laundry Item Data</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table>
								<tr></tr>
								<tr>
									<td>By Item</td>
									<td><input type="text" id="itemName" name="itemName" /></td>
									<td><input type="button" id="search1" name="search1" value="Search" onclick='gridRefresh1()' /></td>
								</tr>
							</table>
						<table id="raisedSetTbl" class="display" width="100%">
								<thead>
									<tr>
										<th>Item Name</th>
										<th>Item Code</th>
										<th>Quantity in Hand</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>	
						</table>
						</div>
					</div>	
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="setId1" id="setId1"/>
						<input type="hidden" name="requestFrom" id="requestFrom"/>
						<input type="hidden" name="sendsetId" id="sendsetId"/>
						<input type="hidden" name="requestId" id="requestId"/>
				</form>
					
			</div>
		</div>
		
	</body>
		