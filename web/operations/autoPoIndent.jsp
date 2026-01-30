<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %> 
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.BedChargesCompPricesTbl" %>
<% Utility util				 =  Utility.getInstance(); 
   SimpleDateFormat sdf		 =	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		 =	TokenProcessor.getInstance();
   tp.saveToken(request);
   Date curDate				=	new Date();
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script>
			 
			
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
			var iteration=0;
			function addConditionRows(val) {
				var tbl 		= 	document.getElementById('servicePackageRateTbl');
				var lastRow 	= 	document.getElementById('servicePackageRateTblLength').value;
				iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				//Store
				var cell81 		= 	row.insertCell(0);
				var el181 		= 	document.createElement('input');
				el181.type 		= 	'checkbox';
				el181.name 		= 	'checkVal' + iteration;
				el181.id 		= 	'checkVal' + iteration;
				el181.checked		=	true;
				cell81.appendChild(el181);

				
				//min qty
				var cell1 		=	row.insertCell(1);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.name 		= 	'materialId' + iteration;
				el1.id 			= 	'materialId' + iteration;
				el1.value		=	val.matId;
				el1.setAttribute('class','input_field_mdropdown validate[required]');
				el1.setAttribute('readonly', 'readonly');
				cell1.appendChild(el1);
				
				var cell9		=	row.insertCell(2);
				var el9 		= 	document.createElement('input');
				el9.type 		= 	'text';
				el9.name 		= 	'materialDesc' + iteration; 
				el9.id 			= 	'materialDesc' + iteration;
				el9.value 			= 	val.matName;
				el9.setAttribute('class','input_field_mdropdown validate[required]');
				el9.setAttribute('readonly', 'readonly');
				cell9.appendChild(el9);
				
				var cell5 		= 	row.insertCell(3);
				var el5 		= 	document.createElement('input');
				el5.type		= 	'text';
				el5.name 		= 	'uom' + iteration;
				el5.id 			= 	'uom' + iteration;
				el5.value 			= 	val.uom;
				el5.setAttribute('class','input_field_medium validate[required]');
				el5.setAttribute('readonly', 'readonly');
				cell5.appendChild(el5);
				
				//To date
				var cell6 		=	row.insertCell(4);
				var el6 		= 	document.createElement('input');
				el6.type 		= 	'text';
				el6.name 		= 	'actualQty' + iteration;
				el6.id 			= 	'actualQty' + iteration;
				el6.value 			= 	val.totalQty;
				el6.setAttribute('class','input_field_medium validate[required]');
				el6.setAttribute('readonly', 'readonly');
				cell6.appendChild(el6);	
				
				var cell9 		=	row.insertCell(5);
				var el9 		= 	document.createElement('input');
				el9.type 		= 	'text';
				el9.name 		= 	'minQty' + iteration;
				el9.id 			= 	'minQty' + iteration;
				el9.value 			= 	val.minQty;
				el9.setAttribute('class','input_field_medium validate[required]');
				el9.setAttribute('readonly', 'readonly');
				cell9.appendChild(el9);	
				
				var cell10 		=	row.insertCell(6);
				var el10		= 	document.createElement('input');
				el10.type 		= 	'hidden';
				el10.name 		= 	'materialGrpSpId' + iteration;
				el10.id 		= 	'materialGrpSpId' + iteration;
				el10.value 		= 	val.matGrpSpId;
				//el9.setAttribute('class','input_field_medium validate[required]');
				//el9.setAttribute('readonly', 'readonly');
				cell10.appendChild(el10);	
				
												
				document.saveForm.servicePackageRateTblLength.value	=	iteration;
				$("#saveForm").validationEngine();
			}
		
			function loadValues() {
				
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Re Order Level', 
			            message:  '<%=status%>', 
			            timeout:   4000 
			        });
			<%	}  %>
				loadValues();
					
			});
			
			function fullDelete(){
				var len	=	document.getElementById("servicePackageRateTblLength").value;
				document.getElementById('materialName').readOnly=false;			
				for(var i=1;parseInt(i)<=parseInt(len);i++) {
					document.getElementById("servicePackageRateTbl").deleteRow(1);
				}
				document.getElementById("servicePackageRateTblLength").value=0;	
			}
			
			
			
			
			function resetProcedureValue(){
				document.getElementById('materialServiceSpId').value="";
				document.getElementById('materialName').value="";
				document.getElementById('materialName').readOnly=false;
			}
			function checkAll(){
				
			}
		var isFetching = false;  //Prevent multiple AJAX calls
		function getStoreCurrentValue() {
			var storeId = document.getElementById('store').value;
			if (!storeId || storeId === "null") return;

			if (isFetching) {
				console.log("Already fetching data, ignoring duplicate request...");
				return;
			}
			isFetching = true;  //Prevent duplicate AJAX calls
			clearTable();  
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getInvAutoPost&storeId=" + storeId,
				dataType: "json",
				success: function (data) {
					console.log("Received Data:", data);

					if (data.Messages.length) {
						$.each(data.Messages, function (i, item) {
							addConditionRows(item);
						});
					} else {
						jQuery.blockUI({
							theme: true,
							title: 'Auto PO / Indent',
							message: 'None Of the Stock Reached the Minimum Level',
							timeout: 2000
						});
					}
				},
				complete: function () {
					isFetching = false;  //Allow new requests after completion
				}
			});
		}



		function clearTable() {
			var table = document.getElementById('servicePackageRateTbl');
			if (!table) {
				console.error("Error: Table not found!");
				return;
			}
			while (table.rows.length > 1) {//Remove all rows except the header
				table.deleteRow(1);
			}
			var rowCountField = document.getElementById('servicePackageRateTblLength'); //Reset hidden field
			if (rowCountField) {
				rowCountField.value = 0;
				console.log("Table row count reset to 0.");
			}
			iteration = 0;  //Reset iteration count
		}



		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Auto Po/Indent</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="autoPoIndentAction.do" method="post">			
					<table width="100%" border="0">
						<tr style='display:none;'>
							<td align="right">Material<span class="mandatory">*</span></td>
							<td><input type="text" id="materialName" name="materialName" class="input_field_mdropdown validate[required]" value=""/>
							<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetProcedureValue()"/></td>
							<td>Material Id <input type="text" id="materialServiceSpId" name="materialServiceSpId" class="input_field_medium" value=""/>
								<input type="hidden" id="materialTypeID" name="materialTypeID" value=""/>
																
							</td>
						</tr>
						<tr>
							<td align="right">Location <span class="mandatory">*</span></td>
							<td>
								<select id="location" name="location"  class="input_field_mdropdown validate[required]" onchange="getStoreByLocation(this.value,'store');">
								<option value="">Select</option>
									<%	try {
										Hashtable ht		= 	util.getLocationList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
							<%				}
										}ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>	
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Store <span class="mandatory">*</span></td>
							<td>
								<select id="store" name="store"  class="input_field_mdropdown validate[required]" onchange="getStoreCurrentValue()">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	null;
										ArrayList listOfIds = 	null;
										int locId = 	0;
										if(form.getMasterLocationTbl() != null) {
											locId			=	form.getMasterLocationTbl().getLocationId();
											ht				=	util.getStroesByLocation(locId);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}
										Integer id			=	0; 
										String desc			=	"";
										int storeId			=	0;
										if(form.getMasterStoreTbl() != null) {
											storeId			=	form.getMasterStoreTbl().getStoreId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>									
									
						<tr>
							<td colspan="6">
								<table width="100%" id="servicePackageRateTbl" border="0">
								<thead>
									<tr class="hder">
										<td  align="center" width="5%">Check All<input type="checkbox" id="checkAll" name="checkAll" onclick="checkAll()" checked ><span class="mandatory">*</span></td>
										<td  align="center">Material Id<span class="mandatory">*</span></td>
										<td  align="center">Material Desc<span class="mandatory">*</span></td>
										<td  align="center">UOM<span class="mandatory">*</span></td>
										<td  align="center">Actual Qty<span class="mandatory">*</span></td>
										<td  align="center">Min Qty<span class="mandatory">*</span></td>
										<td  align="center" style="display:none">Material GroupSp Id</td>
									</tr>	
									</thead>
									 <tbody id="servicePackageRateTbody"></tbody>
								</table>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="6">
								<input type="button" name="add" value="Add" onclick="addConditionRows();" style="display:none;"/>
					
									<input type="submit" id="save" name="save" value="Auto Purchase Order" onclick="set('saveAutoPo');return checkingValidationsFirst();" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					
								
								<input type="hidden" id="fromStore" name="fromStore"/>
								<input type="hidden" id="material" name="material"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								
								
								<input type="hidden" id="servicePackageRateTblLength" name="servicePackageRateTblLength" value="0"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table> 
				</form>
			</div>
		</div>
	</body>