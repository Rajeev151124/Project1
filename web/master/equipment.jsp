<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.EquipmentDetailsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility ut=Utility.getInstance();%>
<jsp:useBean id="eqmp" class="com.cgsl.neura.bean.EquipmentDetailsTbl" scope="page" />
	<head>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			$(function() {
				$('#acquisitionDate1').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true
				});
				$('#fromDate1').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true
				});
				$('#toDate1').datepicker({ 
					minDate:0,
					dateFormat: 'dd/mm/yy',
					constrainInput: true
				});
			});
			
			function set(target) {
				document.saveForm.dispatch.value=target;
			}
			
			function viewHistory() {
				var value	=	document.getElementById('equipmentId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Equipment ID&id='+value+'&tbl=equipment_details_tbl','127','width=500,height=300')
				targetWin.focus();
			}
		
			function getClosed() {
				window.close();
			} 
		
	   		function loadValues() {
			<%	if(request.getAttribute("equipmentBean")!=null) {
					eqmp	=	(EquipmentDetailsTbl)request.getAttribute("equipmentBean");	%>
					$('#equipmentDesc').val('<%=eqmp.getEquipmentDesc()%>');
					$('#manufacturerBy').val('<%=eqmp.getManufacturerBy()%>');
					$('#weight').val('<%=eqmp.getWeight()%>');
					$('#size').val('<%=eqmp.getSize()%>');
					$('#acquisitionValue').val('<%=eqmp.getAcquisitionValue()%>');
					$('#modelNo').val('<%=eqmp.getModelNo()%>');
					$('#inventoryNo').val('<%=eqmp.getInventoryNo()%>');
					$('#equipmentId').val('<%=eqmp.getEquipmentId()%>');
					$("select[name='equipCategory'] option[value='<%=eqmp.getMasterEquipmentTypeTbl().getEquipmentTypeId()%>']").attr("selected", true);
					$("select[name='serviceEntity'] option[value='<%=eqmp.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("selected", true);
					$("select[name='abcInd'] option[value='<%=eqmp.getMasterAbcIndicatorTbl().getAbcIndicatorId()%>']").attr("selected", true);
					$("select[name='location'] option[value='<%=eqmp.getMasterLocationTbl().getLocationId()%>']").attr("selected", true);
					$("select[name='unitOfMeas'] option[value='<%=eqmp.getMasterUomTbl().getUomId()%>']").attr("selected", true);
					$("select[name='department'] option[value='<%=eqmp.getMasterDepartmentTbl().getDeptId()%>']").attr("selected", true);
					$("select[name='depreciationRates'] option[value='<%=eqmp.getDepreciationRates()%>']").attr("selected", true);
				<%	if(eqmp.getMasterCostCenterTbl() !=null) {%>
						$("select[name='costCentre'] option[value='<%=eqmp.getMasterCostCenterTbl().getCostCenterId()%>']").attr("selected", true);
				<%	}else {%>
						$("select[name='costCentre'] option[value='']").attr("selected", true);
				<%	}	%>
					$("select[name='actiArea'] option[value='<%=eqmp.getMasterActivityAreaTbl().getActivityAreaId()%>']").attr("selected", true);
					$("select[name='warranty'] option[value='<%=eqmp.getWarranty()%>']").attr("selected", true);
				<%	if(eqmp.getAcquisitionDate()!=null && !eqmp.getAcquisitionDate().equals("") ){
						Date db = eqmp.getAcquisitionDate();
						Utility util = Utility.getInstance();
						String dob=util.convertDateFormat(db);%>
						document.getElementById("acquisitionDate1").value='<%=dob%>';
				<%	} if(eqmp.getWarranty()==1){%>
						document.getElementById("warranty").checked=true;
						document.getElementById('fromDate1').style.display="inline";
						document.getElementById('toDate1').style.display="inline";
				<% 		if(eqmp.getFromDate()!=null && !eqmp.getFromDate().equals("") ){
							Date db = eqmp.getFromDate();
							Utility util = Utility.getInstance();
							String dob=util.convertDateFormat(db);%>
							document.getElementById("fromDate1").value='<%=dob%>';
			     <%	   	} if(eqmp.getToDate()!=null && !eqmp.getToDate().equals("") ){
							Date db = eqmp.getToDate();
							Utility util = Utility.getInstance();
							String dob=util.convertDateFormat(db);%>
							document.getElementById("toDate1").value='<%=dob%>';
				<%	    }
		            }
				}	%>	
			}
			
			function abc(val){
				$("#warrantytr").hide();
				if (val){
					$("#warrantytr").show();
				}else{
					$("#warrantytr").hide();
				}
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				$("#warrantytr").hide(); // default hide the warranty date fields
			<% 	if(request.getAttribute("status")!=null) {
					String status =(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Asset Master', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			 <%	}  	%>
				loadValues(); 
			});
			
		</script>
	</head>
    <body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Asset Master</h3>
				</div>
				<form name="saveForm" id="saveForm" method="post" action="saveEquipment.do">
					<table border="0" width="100%">
						<tr>
							<td>
								<table width="100%">
									<tr >
										<td width="10%" align="right">Asset Name<span class="mandatory">*</span></td>
										<td width="10%" align="left">
										<input type="text" id="equipmentDesc" name="equipmentDesc" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" value=""/></td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td>
								<table width="100%">
									<tr >
										<td width="10%" align="right">Asset Class<span class="mandatory">*</span></td>
										<td width="10%" align="left">
										   <select id="equipCategory" name="equipCategory" class="input_field_mdropdown validate[required]"/>
										   <option value="">Select</option>
										<% 	try{
												Hashtable ht= ut.getEquipTypeList();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												Integer id=0;
												String desc="";
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();		%>
													 <option value="<%=id%>" > <%=desc%></option>
										<%  	}
											}catch(Exception e){
												e.printStackTrace();
											}	%>
										 </select>
										</td>
									</tr>
									<tr >
										<td width="10%" align="right">Depreciation rates<span class="mandatory">*</span></td>
										<td width="10%" align="left">
											<select id="depreciationRates" name="depreciationRates" class="input_field_mdropdown validate[required]"/>
												<option value="">Select</option>
												<option value="5" > 5%</option>
												<option value="10" >10%</option>
												<option value="15" >15%</option>
												<option value="20" >20%</option>
												<option value="25" >25%</option>
											</select>
										</td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td>
								<table width="100%" border="0">
									<tr >
										<td width="15%" align="right">Service Entity<span class="mandatory">*</span> </td>
										<td width="15%" align="left">
											<select id="serviceEntity" name="serviceEntity" class="input_field_mdropdown validate[required]" />
												<option value="">Select</option>
					<% 								try {
														Hashtable ht		= 	ut.getServiceEntityList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;
														String desc="";
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();	%>
																<option value="<%=glid%>" > <%=desc%></option>
					<% 										}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
											</select>
										</td>
										<td width="15%" align="right">Manufacturer <span class="mandatory">*</span></td>
										<td width="15%" align="left">
											<input type="text" id="manufacturerBy" name="manufacturerBy" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"/></td>
										<td width="15%" align="right">Abc Indicator <span class="mandatory">*</span></td>
										<td width="25%" align="left">
											<select id="abcInd" name="abcInd" class="input_field_mdropdown validate[required]">	
												<option value="">Select</option>
					<% 								try {
														Hashtable ht		= 	ut.getABCIndicatorList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;String desc="";
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();%>
																<option value="<%=glid%>" > <%=desc%></option>
					<% 										}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right">Location <span class="mandatory">*</span></td>
										<td align="left" >
											<select id="location" name="location" class="input_field_mdropdown validate[required]">
												<option value="">Select</option>
					<% 								try {
														Hashtable ht		= 	ut.getLocationList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;String desc=""; 
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();	%>
																<option value="<%=glid%>" > <%=desc%></option>
					<% 										}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
											</select>
										</td>
										<td align="right">Weight <span class="mandatory">*</span></td>
										<td align="left">
											<input type="text" id="weight" name="weight" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[5]]"/>						</td>
										<td align="right">UOM <span class="mandatory">*</span></td>
										<td align="left">
											<select id="unitOfMeas" name="unitOfMeas" class="input_field_mdropdown validate[required]">
											<option value="">Select</option>
					<% 								try {
														Hashtable ht		= 	ut.getUOMList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;String desc="";
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();	%>
																<option value="<%=glid%>" > <%=desc%></option>
					<% 										}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right">Department <span class="mandatory">*</span></td>
										<td align="left">
											   <select id="department" name="department" class="input_field_mdropdown validate[required]">	
												<option value="">Select</option>
					<% 								try {
														Hashtable ht		= 	ut.getDepartmentList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;String desc="";
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();	%>
																<option value="<%=glid%>" > <%=desc%></option>
					<% 										}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
										  </select>
										</td>
										<td align="right">Acquisition Value <span class="mandatory">*</span></td>
										<td align="left">
											<input type="text" id="acquisitionValue" name="acquisitionValue" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[30]]"/>
										</td>
										<td align="right">Acquisition Date <span class="mandatory">*</span></td>
										<td align="left">
											<input type="text" name="acquisitionDate1" id="acquisitionDate1" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" maxlength="10"> [DD/MM/YYYY]     
										</td>
									</tr>
									<tr>
										<td align="right">Cost Center</td>
										<td align="left">
											<select id="costCentre" name="costCentre" class="input_field_mdropdown">
												<option value="">Select</option>
					<% 								try {
														Hashtable ht		= 	ut.getCostCenterList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;String desc=""; 
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();	%>
																<option value="<%=glid%>" > <%=desc%></option>
					<% 										}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
											</select>
										</td>
										<td align="right">Size </td>
										<td align="left">
											<input type="text" id="size" name="size" class="input_field_medium validate[custom[onlyLettersNumbersSpace],maxSize[25]]"/>
										</td>
										<td align="right">Model No <span class="mandatory">*</span></td>
										<td align="left">
											<input type="text" id="modelNo" name="modelNo" class="input_field_medium validate[required,custom[onlyLetterNumber],maxSize[30]]"/>
										</td>
									</tr>
									<tr>
										<td align="right">Warranty </td>
										<td align="left" colspan="5">
											<input type="checkbox" name="warranty" id="warranty" onclick="abc(this.checked);"/>
										</td>
									</tr>
									<tr id="warrantytr">
										<td align="right">From Date <span class="mandatory">*</span></td>
										<td align="left">
											<input type="text" id="fromDate1" name="fromDate1" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" maxlength="10"/> dd/mm/yyyy 
										</td>
										<td align="right">To Date <span class="mandatory">*</span></td>
										<td align="left">
											<input type="text" id="toDate1" name="toDate1" class="input_field_medium validate[required,custom[custdate],future[#fromDate1],maxSize[10]] text-input datepicker" maxlength="10" /> dd/mm/yyyy 
										</td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Inventory No <span class="mandatory">*</span></td>
										<td align="left">
											<input type="text" id="inventoryNo" name="inventoryNo" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[30]]"/>
										</td>
										<td align="right">Activity Area <span class="mandatory">*</span></td>
										<td><select id="actiArea" name="actiArea" class="input_field_mdropdown validate[required]">	
												<option value="">Select</option>
					<% 								try {
														Hashtable ht		= 	ut.getActivityAreaList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;String desc="";
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();	%>
																<option value="<%=glid%>" > <%=desc%></option>
					<% 										}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
											</select>
										</td>
										<td>&nbsp;</td>
										<td>&nbsp;</td>
									</tr>
									<tr>
										<td colspan="6" align="right">
										  <% String display="";
											 if(request.getAttribute("buttonText")!=null){
												display=request.getAttribute("buttonText").toString();
												if(display.equals("update")){			 %>
													<input type="button" value="View History" onClick="viewHistory()">
													<INPUT name="update" type="submit" id="update" value="Update" onclick="set('update') ;"> 
													<input name="reset" type="Button" value="Reset" id="reset" onclick="loadValues();"/>
										<%		} 
											}else{%>
												<input type="submit" name="save" id="save" value="Save" onclick="set('saveEquipment');"/>
										<%		if(request.getAttribute("exist") != null ){ %>	
													<input name="reset" type="submit" value="Reset" id="reset" onclick="set('reset');"/>
										<%		} else {	%>
													<input name="reset" type="Reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
										<%		}
											}	%>
											<input type="hidden" name="dispatch" id="dispatch"/>
											<input type="hidden" name="equipmentId" id="equipmentId"/> 
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>