<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.PhysicalInventoryHeaderTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>	
<%!@SuppressWarnings("unchecked")%>
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
			$(function(){
				$(function() {
				  $('#cntDate').datepicker({ 
					 	//minDate: 0,
						dateFormat: 'dd/mm/yy',
						
				   });				   
				});				
			})
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}					
			function loadValues() {
		<% 		if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {   	%> 
						document.getElementById("groupCode").readOnly	= 	true;
						$('#groupCode').removeClass('validate[required,custom[onlyLetterNumber],ajax[ajaxCodeCheckingCall],minSize[4],maxSize[4]]');
		<%   	  	}
				}	%>
			}
			
			$(document).ready(function() {
			//	addRowToTable();
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Inventory Count', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		}%>
			   loadValues();
			});			
			function setStateValue(state) {
				//$("select[name='stateId'] option[value='"+state+"']").attr("selected", true);
				setTimeout(function(){$("select[name='stateId'] option[value='"+state+"']").attr("selected", true);},1000);
			}
			function addMaterialItems(invData) {			  
		//	alert("12345678");
				var tbl = document.getElementById('tblPosting');				
				var lastRow = tbl.rows.length;
				//alert(lastRow+"lastRow***");
				iteration = lastRow; 
				//alert("iteration"+iteration);
				var row = tbl.insertRow(lastRow); 
				// create a new cell  --0
				var cell1 = row.insertCell(0);
				var el1 = document.createTextNode(iteration);
				el1.type = 'text';
				el1.name = 'itemId' + iteration;
				el1.id = 'itemId' + iteration;
				el1.value = iteration;
				el1.className	=	"input_field_text";					
				cell1.appendChild(el1); 
				// create a new cell  --1
				var cell2  = row.insertCell(1);
				var el2    = document.createTextNode(invData.matid);	
				var el2h   = document.createElement('input');
				el2h.type  = 'hidden';
				el2h.name  = 'matId' + iteration;
				el2h.id    = 'matId' + iteration;
				el2h.value = invData.matid;
				cell2.appendChild(el2); 
				cell2.appendChild(el2h); 
				// create a new cell  --2
				var cell4 = row.insertCell(2);
				var el4   = document.createTextNode(invData.matDesc);							
				cell4.appendChild(el4); 
				// create a new cell  --3				
				var batch = "";
				if(invData.batch != "" && invData.batch != "null") {
					batch = invData.batch;
				}
				var cell5 = row.insertCell(3);
				var el5   = document.createTextNode(batch);	
				var el51 = document.createElement('input');
				el51.type  = 'hidden';
				el51.name  = 'batchNo' + iteration;
				el51.id    = 'batchNo' + iteration;
				el51.value = batch;
				el51.className	=	"input_field_text";					
				cell5.appendChild(el5); 
				cell5.appendChild(el51);
				
				// create a new cell  --4
				var cell6 = row.insertCell(4);
				var el6   = document.createTextNode(invData.stockType);		
				cell6.appendChild(el6); 
				// create a new cell  --5
				var qty = "";
				if(invData.qty != "null") {
					qty = invData.qty;
				}
				var cell7 = row.insertCell(5);
				var el7   = document.createTextNode(qty);
				var e20   = document.createElement('input');
				e20.type  = 'hidden';
				e20.name  = 'qty' + iteration;
				e20.id    = 'qty' + iteration;	
				e20.value = qty;
				cell7.appendChild(el7); 
				cell7.appendChild(e20); 
				
				var el8h   = document.createElement('input');
				el8h.type  = 'hidden';
				el8h.name  = 'phyItemId' + iteration;
				el8h.id    = 'phyItemId' + iteration;
				el8h.value = invData.id;	
				cell7.appendChild(el8h); 
				// create a new cell  --6
				var cell8 = row.insertCell(6);
				var el8   = document.createElement('input');
				el8.type  = 'text';
				el8.name  = 'phyQty' + iteration;
				el8.id    = 'phyQty' + iteration;
				el8.value = "";					
				cell8.appendChild(el8); 	
				var cell9 = row.insertCell(7);
				var el9   = document.createElement('input');
				el9.type  = 'checkbox';
				el9.name  = 'zc' + iteration;
				el9.id    = 'zc' + iteration;	
				el9.value = 1;
				el9.onclick = function(){disPhyQuantity(el1.value)};
				cell9.appendChild(el9); 
				
				document.saveForm.tablelength.value	=	iteration;				
				$("#saveForm").validationEngine();
			}
			function disPhyQuantity(it) {
				//alert("****"+it);
				if(document.getElementById('zc'+it).checked) {					
					document.getElementById('phyQty'+it).disabled = true;
					document.getElementById('phyQty'+it).value    = "";
				}else {
					document.getElementById('phyQty'+it).disabled = false;
				}
			}
			$(function() {
				$( "#physicalInv" ).focus(function() {
					$( "#physicalInv" ).autocomplete({
						minLength: 0,
						source: "ajaxAction.do?dispatch=getPhysicalInventory",
						select: function( event, ui ) {   
							$( "#physicalInv" ).val( ui.item.name);		
							$( "#locName" ).val( ui.item.loc);
							$( "#locId" ).val( ui.item.locId);
							$( "#storeId" ).val( ui.item.store);	
							document.getElementById("physicalInv").readOnly=true;
							$.ajax({
								type: "POST",
								url: "ajaxAction.do?dispatch=getPhysicalInventoryItems&physicalInv="+ $( "#physicalInv" ).val(),
								dataType:"json",
								success: function(data){
									if(data.Messages.length){
										$.each(data.Messages, function(i,small){
											$.each(small, function(property, cheif) {
												//console.log("property----"+property);
												if(property=="array"){
													if(cheif.length){
														$.each(cheif, function(s,invData){
														//console.log("property----"+property);
															addMaterialItems(invData);
														});	
													}
												}
											});	
										});
									}
								}
							});
							return false;
						},
						change: function( event, ui ) {
							if(ui.item==null){
								document.getElementById("physicalInv").value='';								
								return false;
							}else{
								document.getElementById("physicalInv").readOnly=true;
							}
						}
					}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
						return $( "<li>" )
						.append( "<a>" +item.name+"</a>" )
						.appendTo( ul );
						
					};
				});
			});
			
			function resetValue(){
				document.getElementById('physicalInv').value="";	
				document.getElementById('locId').value="";	
				document.getElementById('physicalInv').readOnly=false;
				document.getElementById('storeId').value="";	
								
			}			
		</script>	
	</head>	
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Physical Inventory</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="invCountAction.do" method="post">
					<table width="100%">
						<tr>
							<td colspan="2" align="left">
								<fieldset class="step">
									<legend>Inventory Count</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Physical Inventory Document<span class="mandatory">*</span></td>
							<td>
							   <input type="text" name="physicalInv" id="physicalInv" class="input_field_medium validate[required]" /> 
							   <input type="button" id="phyInvBtn" name="phyInvBtn" value="Clear" onclick="resetValue()"/>
							</td>
						</tr>	
						<tr>
							<td align="right">Count Date <span class="mandatory">*</span></td>
							<td>
							   <input type="text" id="cntDate" name="cntDate"  value="" class="input_field_small validate[required,custom[custdate]] text-input datepicker" size="10" maxLength="10" />
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Loc.of Phys.inv.</legend>
								</fieldset>
							</td>
						</tr>
						<tr>  
							<td align="right">Location<span class="mandatory">*</span></td>
							<td> <input type="text" name="locName" id="locName" class="input_field_medium validate[required]"  readOnly /> 
							<input type="hidden" name="locId" id="locId"  />  </td>
						</tr>  
						<tr>
							<td align="right" >Store</td>
							<td> <input type="text" name="storeId" id="storeId" class="input_field_medium"  readOnly />  </td>
						</tr> 						
						  						
						<tr align="left">
							<td colspan="7"  align="left">
								<fieldset class="step">
									<legend>Line Item</legend>
								</fieldset>
							</td>
						</tr>
						
					</table>	
					<table width="100%" id="tblPosting" border="0">	 
					<thead> 						
						<tr class="hder">
							<td width="5%">Item Id<span class="mandatory">*</span></td>
							<td width="15%">Material Id<span class="mandatory">*</span></td>							
							<td width="20%">Material Description<span class="mandatory">*</span></td>
							<td width="17%">Batch<span class="mandatory">*</span></td>
							<td width="17%">Stock Type<span class="mandatory">*</span></td>
							<td width="5%">Quantity<span class="mandatory">*</span></td>	
							<td width="5%">Physical Quantity<span class="mandatory">*</span></td>	
							<td width="5%">ZC<span class="mandatory">*</span></td>														
						</tr>
					</thead>
					</table>
					<table class="odd" width="100%">
					<tr>
					    <td align="right"><input type="hidden" name="add" value="Add" onclick="addRowToTable();" /></td>
						<input type="hidden" name="tablelength" id="tablelength" value="1" /> 
					</tr>
					</table> 
					<table class="odd" width="100%">				
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveCount');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>
					</table>					 
				</form>
			</div>
		</div>
	</body>