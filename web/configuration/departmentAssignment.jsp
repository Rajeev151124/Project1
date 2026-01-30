<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.DepartmentDivisionAssignmentTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="java.util.Date" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.DepartmentDivisionAssignmentTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>

			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000)
				document.insertForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#departmentId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#departmentId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#serviceEntity').removeClass('validate[required]');
				$('#locationId').removeClass('validate[required]');
				$('#divisionID').removeClass('validate[required]');
				$('#departmentId').removeClass('validate[required]');
			}
			
			function viewHistory() {
				var val		=	document.getElementById('divisionID').value;
				/*var column	=	document.getElementById('divisionID');
				var stateValue ="";
				for(var i=0;i< column.options.length;i++) {
					if(column.options[i].selected) {
						coulmnValue 	= 	column.options[i].text;
					}
				}*/
				targetWin = window.open('changeViewAssignHistory.jsp?name=Division Name&id='+val+'&tbl=DepartmentName','127','width=500,height=300');
				targetWin.focus();
				// here tbl value is from Java Action class  statement : assign.setAssigmentDesc("DepartmentName");
			}
			$(document).ready(function () {
					// Validation engine init
					$("#insertForm").validationEngine({
						autoHidePrompt: true,
						autoHideDelay: 3000,
						fadeDuration: 0.3
					});

					// Prevent submission until all mandatory fields are selected
					$("#search").on("click", function (e) {
						if (!validateBeforeSearch()) {
							e.preventDefault(); // Block form submission
							return false;
						}

						// If validation passed, allow submission
						removeAssignValidations(); // if modifying form before submit
						set('divisionDepartmentSearch');
					});
				});

			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%	    if(request.getAttribute("departmentAssignBean") != null) {
					bean = (DepartmentDivisionAssignmentTbl)request.getAttribute("departmentAssignBean");
				}
				if(request.getAttribute("Success")!=null){
					String msg = request.getAttribute("Success").toString();
					String id="";
					if(request.getAttribute("divName")!=null)
						id = request.getAttribute("divName").toString();	%>
						jQuery.blockUI({ 
			            theme:     true, 
			            title:    'Department', 
			            message:  '<%=msg%>'+" "+'<%=id%>', 
			            timeout:   2000 
			        });
		<% 		}	
				Vector listOfParamVec = new Vector();
				try{
					int divisionId=0;
					int locationId=0;
					int servId=0;
					if(request.getAttribute("ListOfDepartments")!=null){
						if(bean.getMasterServiceEntityTbl()!=null){
							servId=bean.getMasterServiceEntityTbl().getServiceEntityId();
						}
						if(bean.getMasterLocationTbl()!=null){
							locationId=bean.getMasterLocationTbl().getLocationId();
						}
						if(bean.getMasterDivisionTbl()!=null){
							divisionId=bean.getMasterDivisionTbl().getDivisionId();
						}%>
						document.getElementById("serviceEntity").disabled=true;
						document.getElementById("locationId").disabled=true;
						document.getElementById("divisionID").disabled=true;
						document.getElementById("search").disabled=true;
						document.getElementById("tempServiceEntity").value='<%=servId%>';
						document.getElementById("tempLocation").value='<%=locationId%>';
						document.getElementById("tempDivision").value='<%=divisionId%>';
		<%				String str = request.getAttribute("ListOfDepartments").toString();
						StringTokenizer st = new StringTokenizer(str,",");
							while(st.hasMoreTokens()){
								listOfParamVec.add(st.nextToken());
							}
						} 
					}catch(Exception e){ e.printStackTrace();}%>
			});
            
                 function Resetvalues(){
				location.reload();
			}
			

			function getLocationSelection(str,name)
			{
				if(str=='') {
					return false;
				}
				else{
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
			}


function LocationSelection() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('Select','Select');
					while(i < count) {	
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							
							combo.options[j].selected 	= 	true;
						}
					
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			}
			jQuery.unblockUI();	

if(fieldName == 'nursingStationId'){
$("select[name='nursingStationId'] option[value='"+document.getElementById('nursingStationIdText').value+"']").attr("selected", true);
//alert(document.getElementById('nursingStationIdText').value);
}
		}
	}	
	
				function validateBeforeSearch() {
				var serviceEntity = document.getElementById('serviceEntity').value;
				var locationId = document.getElementById('locationId').value;
				var divisionId = document.getElementById('divisionID').value;
				var departmentSelect = document.getElementById('departmentId');
				var departmentSelected = false;

				// Check fields one by one
				if (serviceEntity === "" || serviceEntity === "Select") {
					alert("Please select a Service Entity.");
					return false;
				}

				if (locationId === "" || locationId === "Select") {
					alert("Please select a Location.");
					return false;
				}

				if (divisionId === "" || divisionId === "Select") {
					alert("Please select a Division.");
					return false;
				}

				// Check department (multi-select)
				for (var i = 0; i < departmentSelect.options.length; i++) {
					if (departmentSelect.options[i].selected) {
						departmentSelected = true;
						break;
					}
				}

				if (!departmentSelected) {
					alert("Please select at least one Department.");
					return false;
				}

				return true; // All validations passed
			}

		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Departments to Divisions</h3>    
				</div>			
				<FORM name="insertForm" id="insertForm" action="assignmentdepartmentAction.do" method="post">
					<TABLE width="100%">
						<TR >
							<TD align=right width="35%">Service Entity <span class="mandatory">*</span></TD>
							<TD><select id="serviceEntity" name="serviceEntity" onchange="getLocationSelection(this.value,'locationId')" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
<%								 try{
									Hashtable ht= util.getServiceEntityList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									int serviceEntityId=0;
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
											id =Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(bean.getMasterServiceEntityTbl()!=null){
												serviceEntityId=bean.getMasterServiceEntityTbl().getServiceEntityId();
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
							</td>
						</TR>  
						<TR >
							<td align=right>Location<span class="mandatory">*</span></td>
							<td>  
								<select id="locationId" name="locationId" onchange="getDivisionName(this.value,'divisionID')" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
<%									String locationdes="";
									int locId=0;
									if(bean.getMasterLocationTbl()!=null){
										locId=bean.getMasterLocationTbl().getLocationId();
										locationdes=util.getLocationNameFromLocationId(locId);
									}%>
									<option selected="true" value="<%=locId%>" > <%=locationdes%></option>
								</select>
							</td>
						</TR>
						<TR >
							<td align="right">Division<span class="mandatory">*</span></td>
							<td>
								<select id="divisionID" name="divisionID" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
	<%							String divisiondes="";
								int divId=0;
								if(bean.getMasterDivisionTbl()!=null){
									divId=bean.getMasterDivisionTbl().getDivisionId();
									divisiondes=util.getDivisionNameFromDivisionId(divId);
								}%>
									<option  selected="true" value="<%=divId%>" > <%=divisiondes%></option>
								</select>
								<input type="submit" name="search" value="Search" id="search" style="text-transform:uppercase" onclick="removeAssignValidations();set('divisionDepartmentSearch');"/> 
							</td>
						</TR>
						<TR >
							<td align="right">Department <span class="mandatory">*</span></td>
	<% 							Hashtable ht			= util.getDepartmentList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null ){
									listSize			=	listOfIds.size();
								}		%>
							<td>
								<select id="departmentId" name="departmentId" multiple="multiple" size='25' style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
	<%								 try{
										String id=""; String desc="";
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												id =listOfIds.get(i).toString();
												desc = ht.get(Integer.parseInt(id)).toString();
												if(listOfParamVec.contains(id)){%>
													<option  selected="true" value="<%=id%>" > <%=desc%></option>
	<% 											}else {%>
													<option value="<%=id%>" > <%=desc%></option>
	<%											}
											} 
										}
									} catch(Exception e){ e.printStackTrace();}  %>  
								</select> [use Ctrl to select multiple Options]
							</td>
						</TR>
						<TR>
							<TH class=tblFooters align=right colSpan=2>
		<% 					if(request.getAttribute("update")!=null){								
								if(request.getAttribute("update").equals("update")){  %>
									<input type="button" value="View History" onClick="viewHistory()" />
									<INPUT name="update" type="submit" id="update" value="Update"  class="addPointerEvents" onclick="addAssignValidations();set('divisionDepartmentUpdate');"/>
		<%						}}else{%>
									<INPUT name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('divisionDepartmentSave');"/>
		<%						}%>
									<input type="Button" id="reset" name="reset" value="Reset" onclick="Resetvalues();">
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="tempServiceEntity" id="tempServiceEntity"/> 
								<input type="hidden" name="tempLocation" id="tempLocation"/> 
								<input type="hidden" name="tempDivision" id="tempDivision"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</TH>  
						</TR>
					</table>
				</FORM>
			</div>
		</div>
	</body>