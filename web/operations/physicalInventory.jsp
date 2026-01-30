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
				  $('#docDate').datepicker({ 
					 	//minDate: 0,
						dateFormat: 'dd/mm/yy',
						
				   });
				   $('#planDate').datepicker({ 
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
						title:    'Physical Inventory', 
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
			function getmaterial(val,location,store) {
				if(location != "") {
					if(store != "") {
					var url="physicalInvSFS.jsp?lno="+val+","+location+","+store;
					window.open(url,'123','width=850,height=650')
					}else {
						var url="physicalInvSFS.jsp?lno="+val+","+location+","+"NoStore";
						window.open(url,'123','width=850,height=650')
					}
				}
				else {
					alert("Select Location");
				}
			} 			
			function getMaterialIdFromMaterialSFS(id,loc,store,lineNo) {
				//alert("jayasree");
			    var tbl = document.getElementById('tblPosting');
			    getMaterialDetails(id,loc,store,lineNo);
				/* var i = tbl.rows.length-1;
				addRowToTable();
				document.getElementById("itemId"+i).value  = i;
				document.getElementById("materialId"+i).value  =id;
				document.getElementById("materialName"+i).value=name;
				document.getElementById("batchNo"+i).value=batch; */
			}
			function addMaterialItems(items) {
			  var result=items.split("#");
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
				var cell2 = row.insertCell(1);
				var el2 = document.createTextNode(result[1]);
				var el21 = document.createElement('input');
				el21.type = 'hidden';
				el21.name = 'materialId' + iteration;
				el21.id = 'materialId' + iteration;
				el21.value = result[1];
				el21.className =	"input_field_text";
				cell2.appendChild(el2); 
				cell2.appendChild(el21); 
				var el22 = document.createElement('input');
				el22.type = 'hidden';
				el22.name = 'quantity' + iteration;
				el22.id   = 'quantity' + iteration;
				el22.value = result[4];
				el22.className =	"input_field_text";
				cell2.appendChild(el22); 
				//var cell3 = row.insertCell(2);
				/*var el1_2 = document.createElement('input');
				el1_2.type = 'button';
				el1_2.value="....";
				el1_2.onclick= function(event){getmaterial(iteration,document.getElementById('locationId').value,document.getElementById('stores').value)}; 
				cell3.appendChild(el1_2);*/ 
				// create a new cell  --2
				var cell4 = row.insertCell(2);
				var el4   = document.createTextNode(result[2]);								
				cell4.appendChild(el4); 
				// create a new cell  --3
				var cell5 = row.insertCell(3);
				var batch = "";
				if(result[3] != "null") {
					batch  = result[3];
				}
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
				var el6 = document.createElement('Select');
				el6.name = 'stockType' + iteration;
				el6.id = 'stockType' + iteration;
				el6.className	=	'input_field_mdropdown' ;
				el6.disabled  = true;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el6.options.add(objOption) 
				<%try {		
					Hashtable ht			=	util.getStockTypeList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					Integer id = 0; String desc	=	"";
					for(int i=0;i<listOfIds.size();i++)	{
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString();	%>
							var objOption1 = document.createElement('option');  
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el6.options.add(objOption1) 							
							if(objOption1.value == 1)  {
								objOption1.selected=true;
							}
				 	<% }					
				}catch(Exception ex){ex.printStackTrace();} %>	
				cell6.appendChild(el6); 
				// create a new cell  --5
				var cell7 = row.insertCell(5);
				var el7 = document.createElement('input');
				el7.type = 'checkbox';
				el7.name = 'aun' + iteration;
				el7.id = 'aun' + iteration;
			//	el7.checked="true";
				cell7.appendChild(el7); 
				// create a new cell  --6
				var cell8 = row.insertCell(6);
				var el8 = document.createElement('input');
				el8.type = 'checkbox';
				el8.name = 'bd' + iteration;
				el8.id = 'bd' + iteration;
				//el8.checked="true";
				cell8.appendChild(el8); 				
				document.saveForm.tablelength.value	=	iteration;				
				$("#saveForm").validationEngine();
			}
			<%-- function addRowToTable() {
			//alert("0000");
				var tbl = document.getElementById('tblPosting');				
				var lastRow = tbl.rows.length;
				//alert(lastRow+"lastRow***");
				iteration = lastRow; 
				//alert("iteration"+iteration);
				var row = tbl.insertRow(lastRow); 
				// create a new cell  --0
				var cell1 = row.insertCell(0);
				var el1 = document.createElement('input');
				el1.type = 'text';
				el1.name = 'itemId' + iteration;
				el1.id = 'itemId' + iteration;
				el1.className	=	"input_field_text";					
				cell1.appendChild(el1); 
				// create a new cell  --1
				var cell2 = row.insertCell(1);
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'materialId' + iteration;
				el2.id = 'materialId' + iteration;
				el2.className =	"input_field_text";
				cell2.appendChild(el2); 
				var cell3 = row.insertCell(2);
				var el1_2 = document.createElement('input');
				el1_2.type = 'button';
				el1_2.value="....";
				el1_2.onclick= function(event){getmaterial(iteration,document.getElementById('locationId').value,document.getElementById('stores').value)}; 
				cell3.appendChild(el1_2); 
				// create a new cell  --2
				var cell4 = row.insertCell(3);
				var el4   = document.createElement('input');
				el4.type  = 'text';
				el4.name  = 'materialName' + iteration;
				el4.id    = 'materialName' + iteration;
				el4.className	=	"input_field_text";					
				cell4.appendChild(el4); 
				// create a new cell  --3
				var cell5 = row.insertCell(4);
				var el5   = document.createElement('input');
				el5.type  = 'text';
				el5.name  = 'batchNo' + iteration;
				el5.id    = 'batchNo' + iteration;
				el5.className	=	"input_field_text";					
				cell5.appendChild(el5); 
				// create a new cell  --4
				var cell6 = row.insertCell(5);
				var el6 = document.createElement('Select');
				el6.name = 'stockType' + iteration;
				el6.id = 'stockType' + iteration;
				el6.className	=	'input_field_mdropdown' ;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el6.options.add(objOption) 
				<%try {		
					Hashtable ht			=	util.getStockTypeList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					Integer id = 0; String desc	=	"";
					for(int i=0;i<listOfIds.size();i++)	{
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString();	%>
							var objOption1 = document.createElement('option');  
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el6.options.add(objOption1) 
				 	<% }					
				}catch(Exception ex){ex.printStackTrace();} %>					
				cell6.appendChild(el6); 
				// create a new cell  --5
				var cell7 = row.insertCell(6);
				var el7 = document.createElement('input');
				el7.type = 'checkbox';
				el7.name = 'aun' + iteration;
				el7.id = 'aun' + iteration;
			//	el7.checked="true";
				cell7.appendChild(el7); 
				// create a new cell  --6
				var cell8 = row.insertCell(7);
				var el8 = document.createElement('input');
				el8.type = 'checkbox';
				el8.name = 'bd' + iteration;
				el8.id = 'bd' + iteration;
				//el8.checked="true";
				cell8.appendChild(el8); 				
				document.saveForm.tablelength.value	=	iteration;				
				$("#saveForm").validationEngine();
			}			 --%>
		</script>	
	</head>	
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Physical Inventory</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="phyInventoryAction.do" method="post">
					<table width="100%">
						<tr>
							<td colspan="2" align="left">
								<fieldset class="step">
									<legend>Physical Inventory</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Document Date<span class="mandatory">*</span></td>
							<td>									
							   <input type="text" id="docDate" name="docDate" value="" class="input_field_small validate[required,custom[custdate]] text-input datepicker" size="10" maxlength="10"/>
							</td>
						</tr>	
						<tr>
							<td align="right">Planned Count Date <span class="mandatory">*</span></td>
							<td>
							   <input type="text" id="planDate" name="planDate"  value="" class="input_field_small validate[required,custom[custdate]] text-input datepicker" size="10" maxLength="10" />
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
							<td><select class="input_field_mdropdown validate[required]"  id="locationId" name="locationId" onchange="getStores(this.value,'stores');" />            
								<option value="">Select</option>
					<% 			try {	
									
									Hashtable ht		= 	util.getLocationList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int serviceEntityId	=	0;
									/* if(bean.getInvoiceHeaderTbl()  != null) {
										serviceEntityId	=	form.getInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityId(); 
									} */
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(serviceEntityId == id) {	%>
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
						</tr>  
						<tr>
							<td align="right" >Store</td>
							<td>
								<select class="input_field_mdropdown" id="stores" name="stores" />            
								<option value="">Select</option>
						<% 			try {	    
										Hashtable ht		= 	util.getStoreList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int serviceEntityId	=	0;
										/* if(bean.getInvoiceHeaderTbl()  != null) {
											serviceEntityId	=	form.getInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityId(); 
										} */
										for(int i=0;i<listOfIds.size();i++) {
											id 				= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 			= 	ht.get(id).toString();
											if(serviceEntityId == id) {	%>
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
						</tr> 						
						<tr>
							<td align="right">Posting Block<span class="mandatory">*</span> </td>
							<td><input type="checkbox" name="postingBlock" id="postingBlock" value="1"  /></td>
						</tr>  						
						<tr align="left">
							<td colspan="7"  align="left">
								<fieldset class="step">
									<legend>Line Item</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td> <input name="material" type="button" value="Material Search" id="material" onclick="getmaterial(iteration,document.getElementById('locationId').value,document.getElementById('stores').value)"/>  </td>
							<td> </td>
						</tr>
					</table>	
					<table width="100%" id="tblPosting" border="0">	  						
						<tr class="hder">
							<td width="5%">Item Id<span class="mandatory">*</span></td>
							<td width="15%">Material Id<span class="mandatory">*</span></td>							
							<td width="20%">Material Description<span class="mandatory">*</span></td>
							<td width="17%">Batch<span class="mandatory">*</span></td>
							<td width="17%">Stock Type<span class="mandatory">*</span></td>
							<td width="5%">AUN<span class="mandatory">*</span></td>	
							<td width="5%">BD<span class="mandatory">*</span></td>		
							<td width="8%">Delete</td>								
						</tr>
					</table>
					<table class="odd" width="100%">
					<tr>
					    <td align="right"><input type="hidden" name="add" value="Add" onclick="addRowToTable();" Style="display:none"/></td>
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
									<input name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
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