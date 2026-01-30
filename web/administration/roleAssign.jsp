<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.RoleAssignmentHeaderTbl"%>
<%@page import="com.cgsl.neura.bean.RoleAssignmentItemsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%Utility ut= Utility.getInstance();%>
<jsp:useBean id="role" class="com.cgsl.neura.bean.RoleAssignmentHeaderTbl" scope="page" />	
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
                html, body {
                overflow-y: auto;
                }
		</style>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function addRowToPTable(){
				var mlastRow=document.getElementById('mainTable').rows.length;  
				var tbl = document.getElementById('mainTable');
				var lastRow = tbl.rows.length; 
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);  
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('SELECT') ;
				el0.name = 'transaction' + iteration;
				el0.id = 'transaction' + iteration;
				el0.className	=	'input_field_mdropdown validate[required]';
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el0.options.add(objOption);   
				<%  try {
					    Hashtable ht= ut.getTransactionTypeListFromMasterRoleAssign();
					    ArrayList listOfIds =(ArrayList)ht.get("Ids");
					    Integer id=0; String desc="";
					    if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++){
								id =Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString(); %>
								var objOption1 = document.createElement('option') ;  
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el0.options.add(objOption1)
				<% 			}	
						} 
					}catch(Exception ex){ex.printStackTrace();} %>   
				el0.onchange=function(){checkDuplicate(this.value,iteration)};	
				cell0.appendChild(el0);   
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
				el1.type = 'Checkbox';
				el1.name = 'create' + iteration;
				el1.id = 'create' + iteration;
				el1.value='create';
				el1.size = 11;
				cell1.appendChild(el1);  
				var el2 = document.createTextNode('Create');
				//el2.value='create';
				cell1.appendChild(el2);  
				var el3 = document.createElement('input');
				el3.type = 'Checkbox';
				el3.name = 'display' + iteration;
				el3.id = 'display' + iteration;
				el3.value='display';
				el3.size = 11;
				cell1.appendChild(el3);  
				var el4 = document.createTextNode('Display');
				//el4.value='display';
				cell1.appendChild(el4);  
				var el5 = document.createElement('input');
				el5.type = 'Checkbox';
				el5.name = 'update' + iteration;
				el5.id = 'update' + iteration;
				el5.value='update';
				el5.size = 11;
				cell1.appendChild(el5);  
				var el6 = document.createTextNode('Update');
				//el6.value='update';
				cell1.appendChild(el6); 
				
				/*var el7 = document.createElement('input');
				el7.type = 'Checkbox';
				el7.name = 'master' + iteration;
				el7.id = 'master' + iteration;
				el7.value='master';
				el7.size = 11;
				cell1.appendChild(el7);  
				var el8 = document.createTextNode('Master');
				//el6.value='master';
				cell1.appendChild(el8);
				
				var el9 = document.createElement('input');
				el9.type = 'Checkbox';
				el9.name = 'business' + iteration;
				el9.id = 'business' + iteration;
				el9.value='business';
				el9.size = 11;
				cell1.appendChild(el9);  
				var el10 = document.createTextNode('Business'); 
				//el6.value='matster';
				cell1.appendChild(el10);
				//Added by srikar
				var cell2 = row.insertCell(2);
			    var el7 = document.createElement('img');
			    el7.name = 'rowDel' + iteration;
			    el7.id = 'rowDel' + iteration;
			    el7.src="images/delete.png";
				el7.onclick = function(event){deleteRecord(iteration)};
			    cell2.appendChild(el7);
			    cell2.align='center';
                //End here	*/
				document.getElementById('tablelength').value = iteration;
				$('#RoleAssign').validationEngine();
			}
			
			function set(target){
				var roleid = document.getElementById('roleid').value;
				var serviceEntity = document.getElementById('serviceEntity').value;
				var location = document.getElementById('location').value;
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				
				document.RoleAssign.dispatch.value=target;
				if(roleid != null && roleid != "" && serviceEntity != null && serviceEntity != "" && location != null && location != ""){
				var formStatus = $('#RoleAssign').validationEngine('validate');
				  if(formStatus) {
				$('#RoleAssign')[0].submit();
				  }
				}
				document.getElementById('update').disabled = true;
			}
			
			function searchvalidate(){
			<%  if(request.getAttribute("save")!=null){
					if(request.getAttribute("save").equals("search")){%>
						document.RoleAssign.add.disabled=false;
						document.RoleAssign.Assign.disabled=true;
						document.RoleAssign.update.disabled=false;
			<%      }else{%>
							document.RoleAssign.update.disabled=true;
							document.RoleAssign.Assign.disabled=false;
							document.RoleAssign.add.disabled=false;   					
					<%  }
				}%>
			}
			
			function validate(){ 
				var list = document.getElementById('transactionList').value; 
				if(list !=""){
					alert("Transactions Already Assigned To This Role");
					return false;
				}else{
					var transaction ="";
					var transaction1 ="";
					var tl = document.getElementById('tablelength').value;
					for(var i=1; i<=tl; i++){
						transaction1 = document.getElementById('transaction'+i).value;
						if(transaction1==""){  
							alert(" Transaction is Required at line"+i);
							return false;
						}  
					}
				}
				return true;
			}
			
			function checkDuplicate(tranValue,iteration){
				var tl = document.getElementById('tablelength').value;
				for(var i=1; i<=tl; i++){
					if(i!=iteration){
						var transaction1 ="";
						transaction1 = document.getElementById('transaction'+i).value;
						if(transaction1!=""){
							if(transaction1==tranValue){
								document.getElementById('transaction'+iteration).value="";
								alert(" Duplicate Transaction is at line"+i);
								return false;
							}
						}  
					}
					
				}
				return true;
			}
			
			<% String str	=	"";	%>
			
			$(document).ready(function(){
				$("#RoleAssign").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");  %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Assign Role', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	}%>
				searchvalidate();
			<%	if(request.getAttribute("rolevo")!=null){
					role =(RoleAssignmentHeaderTbl)request.getAttribute("rolevo");
				}
				if(request.getAttribute("save")!=null){
					str=(String)request.getAttribute("save");
				}	%>
			});
			
			function resetValidation(){
				//$('#RoleAssign')[0].submit();
				location.reload();
			}
			
			function removeValidations(){
				$('#roleid').addClass('validate[required]');
				$('#serviceEntity').addClass('validate[required]');
				$('#location').addClass('validate[required]');
				$('#transaction1').removeClass('validate[required]');
				var tb	=	  document.getElementById("tablelength").value;
				var i
				for( i=2;i<=tb;i++){
					$('#transaction'+i).removeClass('validate[required]');
				}
			}
			
		//Added by srikar for delete functionality
		 function deleteRecord(event) {
            var index= event;
			//document.getElementById('rowDel' + index).onclick			=	"";
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('rowDel' + index).onclick			=	function(){deleteRecord(index)};
						},
						Yes: function () {
							var length=document.getElementById('mainTable').rows.length-1;
							document.getElementById("mainTable").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								var j	=	i-1;
								document.getElementById('transaction'+i).id			=	'transaction' + j;
								document.getElementById('transaction'+j).name		=	'transaction' + j;
								document.getElementById('create'+i).id			    =	'create' + j;
								document.getElementById('create'+j).name		    =	'create' + j;
								document.getElementById('display'+i).id			    =	'display' + j;
								document.getElementById('display'+j).name		    =	'display' + j;
								document.getElementById('update'+i).id			    =	'update' + j;
								document.getElementById('update'+j).name		    =	'update' + j;
								//document.getElementById('master'+i).id			    =	'master' + j;
								//document.getElementById('master'+j).name		    =	'master' + j;
								//document.getElementById('business'+i).id			=	'business' + j;
								//document.getElementById('business'+j).name		    =	'business' + j;
                                document.getElementById('rowDel'+i).id			    =	'rowDel'+j;
								document.getElementById('rowDel'+j).name		    =	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=	function(event){deleteRecord(index)};
							}
							document.getElementById('tablelength').value		=	length-1;
							if(document.getElementById('tablelength').value == 0) {
								//document.getElementById("serviceTbl").deleteRow(0);
								document.getElementById("mainTable").style.display ="none";
							}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('mainTable').value != 0){
							document.getElementById('rowDel' + index).onclick			=	function(event){deleteRecord(index)};
						}
					}
				});
		} 
function getLocationSelection(str,name)
{
	var serviceGroup=str;
	fieldName = name;
	xmlHttp=GetXmlHttpObject();
	if (xmlHttp==null)
	{
		alert ("Your browser does not support AJAX!");
		return;
	} 
	else
	{
		var url="js/location.jsp?serviceEntity="+serviceGroup;
		xmlHttp.onreadystatechange=LocationSelection;
		xmlHttp.open("GET",url,true);
		
		xmlHttp.send(null);
		jQuery.blockUI({ css: { 
            border: 'none', 
            padding: '10px', 
            backgroundColor: '#000', 
            '-webkit-border-radius': '10px', 
            '-moz-border-radius': '10px', 
            opacity: .5, 
            color: '#fff'
        } });
	}
}


		function LocationSelection() { 
			if (xmlHttp.readyState == 4) { 
				var combo = document.getElementById(fieldName);
				combo.options.length = 0;
				var selectOption = new Option("SELECT", "");
				combo.options[combo.options.length] = selectOption;
				var results = null;
				if(xmlHttp.responseXML!=null)
				results = xmlHttp.responseXML.getElementsByTagName("tag")[0];
				if (results != null) {
					if (results.childNodes[0] != null) { 
						var items = results.childNodes[0].nodeValue.split(",");        
						var count = items.length;
						var i = 0;
						var j = 1;
						while (i < count) {    
							var m = new Option(items[i + 1], items[i]);
							combo.options[j] = m;
							if (Array.isArray(stateValue)) {
								if (stateValue.includes(items[i])) {
									combo.options[j].selected = true;
								}
							} else if (stateValue != "" && stateValue == items[i]) {
								combo.options[j].selected = true;
							}
							i = i + 2;
							j = j + 1;
						}
					}
				}
				jQuery.unblockUI();
				if (fieldName == 'nursingStationId') {
					$("select[name='nursingStationId'] option[value='" + document.getElementById('nursingStationIdText').value + "']").attr("selected", true);
				}
			}
		}
	
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Role Assignment</h3>    
				</div>
				<form  id="RoleAssign" name="RoleAssign"  method="post"  action="roleAssginAction.do">
					<table width="100%" height="94" align="center" >
						<tr>
							<td width="49%" align="right">Roles <span class="mandatory">*</span></td>
							<td ><select id="roleid" name="roleid" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
		  <%								 try{
												Hashtable ht= ut.getRolesList();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";
												int roleid=0;
												if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++){
													id =Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(role.getMasterRoleTbl()!=null){
														roleid	=	role.getMasterRoleTbl().getRoleId();
													}
													if(id==roleid){%>
														<option  selected="true" value="<%=id%>" > <%=desc%></option>
		<% 											}else {%>
														<option value="<%=id%>" > <%=desc%></option>
		<%											}
												} 
											}
										} catch(Exception e){ e.printStackTrace();}    %>  
										</select>
							</td>
						</tr>  
						<tr>
							<td align="right">Service Entity <span class="mandatory">*</span></td>
							<TD ><select id="serviceEntity" id="serviceEntity" name="serviceEntity" onchange="getLocationSelection(this.value,'location')" class="input_field_mdropdown validate[required]">
									<option value="">SELECT</option>
		<%								 try{
											Hashtable ht= ut.getServiceEntityList();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											int id=0; String desc="";
											int serviceEntityId=0;
											if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++){
													id =Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(role.getMasterServiceEntityTbl()!=null){
														serviceEntityId=role.getMasterServiceEntityTbl().getServiceEntityId();
													}
													if(id==serviceEntityId){%>
														<option  selected="true" value="<%=id%>" > <%=desc%></option>
		<% 											}else {%>
														<option value="<%=id%>" > <%=desc%></option>
		<%											}
												} 
											}
										} catch(Exception e){ e.printStackTrace();}    %>  
										</select>		
							</TD> 
						</tr>
						<tr>
							<td align="right">Location <span class="mandatory">*</span></td>
							<td>
							<select name="location" id="location" class="input_field_mdropdown validate[required]" onchange="getTransactionListValue(this.value,document.getElementById('roleid').value,document.getElementById('serviceEntity').value,'transactionList')" >
							<%				String locationdes="";
											int locId=0;
											if(role.getMasterLocationTbl()!=null){
												locId=role.getMasterLocationTbl().getLocationId();
												locationdes=ut.getLocationNameFromLocationId(locId);
											}%>
											<option value=""  selected>SELECT</option>
											<% if (locId != 0) { %>
											<option value="<%= locId %>" selected="true"><%= locationdes %></option>
											<% } %>
							</select>
							</td>
							<td><input name="transactionList" id="transactionList" type="hidden" /></td>
						</tr>
						<tr>
							<td align="right" colspan="2"><input name="Search" type="submit" value="Search" onclick="set('searchRoleAssign');removeValidations();"/></td>
						</tr>
					</table>
				<% int k=1;
				if(str.equals("search")){%>
					<div style="width:100%;"> 
						<table name="mainTable" id="mainTable" width="100%" border="0">
							<tr class="hder">
								<th scope="col">Transactions</th>
								<th scope="col">Permissions</th>
								<!--<th scope="col">Delete</th> -->
							</tr>  
				<%  
					if(request.getAttribute("RoleItmes")!=null){
						Hashtable ht= ut.getTransactionTypeList();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						ArrayList rolelist=null;
						rolelist = (ArrayList)request.getAttribute("RoleItmes");
						RoleAssignmentItemsTbl roleitems = null;
						Iterator listIt = rolelist.iterator();
						while(listIt.hasNext()){
							roleitems = (RoleAssignmentItemsTbl)listIt.next();%> 
							<tr>
								<td>	
									<select id="transaction<%=k%>" name="transaction<%=k%>" class="input_field_mdropdown validate[required];" style="width: 200px;" onchange="checkDuplicate(this.value,<%=k%>);">
										<option value="">Select</option>
									<% try{
										
										int id=0; String desc="";int trid =0;
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(roleitems.getMasterTransactionTypesTbl()!=null){
												trid = roleitems.getMasterTransactionTypesTbl().getTransactionTypeId();
											}
											if(trid==id){ %>
												<option value="<%=id%>" selected> <%=desc%></option>
											<%}else{%> 
												<option value="<%=id%>" > <%=desc%></option>
									<%		  }
										}
										}catch(Exception ex){ex.printStackTrace();}  %>
									</select> 	
								</td>
								<td>
								<% if(roleitems.getCreatePremission()==1){%>
									<input name="create<%=k%>" type="checkbox" value="create" checked />Create
								<%}else{%>
									<input name="create<%=k%>" type="checkbox" value="create" />Create
								<%}%>
								<% if(roleitems.getDisplayPremission()==1){%>
									<input name="display<%=k%>" type="checkbox" value="display"  checked/>Display
								<%}else{%>	
									<input name="display<%=k%>" type="checkbox" value="display"  />Display
								<%}%>
								<% if(roleitems.getUpdatePermission()==1){ %>
									<input name="update<%=k%>" type="checkbox" value="update" checked/>Update
								<% }else{ %>	
									<input name="update<%=k%>" type="checkbox" value="update"  />Update
								<%}%>
							<!--	<% if(roleitems.getMasterPermission()==1){ %>
									<input name="master<%=k%>" type="checkbox" value="master" checked/>Master
								<% }else{ %>	
									<input name="master<%=k%>" type="checkbox" value="master"  />Master
								<%}%>
								<% if(roleitems.getBusinessMaskingPermission()==1){ %>
									<input name="business<%=k%>" type="checkbox" value="business" checked/>Business
								<% }else{ %>	
									<input name="business<%=k%>" type="checkbox" value="business"  />Business
								<%}%>	-->
								</td>
								<td>
									<input type="hidden" name="roleassignID" value="<%=roleitems.getRoleAssignmentHeaderTbl().getAssignmentRoleId()%>"/>
									<input type="hidden" name="ID<%=k%>" value="<%=roleitems.getId()%>" />
									<input type="hidden" name="transaction" id="transaction" value=""/>
								</td>
							</tr>
					<% k++; }
						}%>
						</table>
					</div>

			<%  }else{ %>
				<div style="width:100%;">
						<table name="mainTable" id="mainTable" width="100%" border="0">
							<tr class="hder">
								<th>Transactions</th>
								<th>Permissions</th>
							</tr>
							<tr>
								<td>
									<select id="transaction1" name="transaction1" class="input_field_mdropdown validate[required]" onchange="checkDuplicate(this.value,1);">
										<option value="">Select</option>
										<% try{
												Hashtable ht= ut.getTransaction();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												Integer id=0; String desc="";	 
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();%>
													<option value="<%=id%>"> <%=desc%></option>				 
										<%	 
												}
											}catch(Exception ex){ex.printStackTrace();} %>
									</select>
								</td>
								<td ><input name="create1" type="checkbox" value="create" />Create	
									<input name="display1" type="checkbox" value="display"  />Display
									<input name="update1" type="checkbox" value="update" />Update  
									<!--<input name="master1" type="checkbox" value="master" />Master  
									<input name="business1" type="checkbox" value="business" />Business  -->
								</td>    
							</tr>
						</table>
					</div>
			<%	}%>
					<table width="100%" border="0">
						<tr>
							<td align="right" colspan="2">
								<input type="button" name="add" value="Add Row" onclick="addRowToPTable()" />
		                        <input type="submit" name="Assign"  value="Save" class="addPointerEvents" onclick="if (validate()) { set('saveRoleAssign'); }" />								
								<input type="button" name="update" id="update" value="Update" disabled="true" class="addPointerEvents" onclick="if (validate()) { set('updateRoleAssign'); }"/>
								<input type="button" name="Reset"  value="Reset" onclick="resetValidation();" />
							</td>
						</tr>

					</table>
					<% if(str.equals("search")){%>
						<input type="hidden" name="tablelength" id="tablelength" value="<%=k-1%>"/>
					<%}else{%>
						<input type="hidden" name="tablelength" id="tablelength" value=""/>
					<%}%>
						<input type="hidden" name="dispatch" id="dispatch" />
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						<input type="hidden" name="row" id="row" value=""/>
				</form>
			</div> 
		</div> 		
	</body>
