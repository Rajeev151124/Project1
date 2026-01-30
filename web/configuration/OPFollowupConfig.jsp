<%@ page import="com.cgsl.neura.bean.MasterServiceEntityTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.bean.OPFollowupConfigTbl"%>
<%
	Utility util = Utility.getInstance();
%>
<%
	TokenProcessor tp = TokenProcessor.getInstance();
	tp.saveToken(request);
	Hashtable departmentByCondListHt = util.getDepartmentListByCondition();
	Hashtable employeeListHt = util.getEmployeeList();
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.OPFollowupConfigTbl" scope="page" />
<jsp:useBean id="bean"
	class="com.cgsl.neura.bean.MasterServiceEntityTbl" scope="page" />
<jsp:useBean id="bean1"
	class="com.cgsl.neura.bean.MasterProfitCenterTbl" scope="page" />

<head>
<style>
.pointerEvents {
	pointer-events: none !important;
}

.centered-container {
	text-align: center;
	margin-top: -14px;
}

.centered-heading {
	font-size: 15px; /* Adjust size as needed */
}
</style>
<script type="text/javascript" src="js/ajax.js"></script>
<script>
	function set(target) { //alert(target);
		$('.addPointerEvents').addClass('pointerEvents');
		setTimeout(function() {
			$('.addPointerEvents').removeClass('pointerEvents');
		}, 3000)
		document.saveForm.dispatch.value = target;
	}
	function followupTypeFields(value) {
		const specialityRow = document.getElementById("specialityRow");
		const practitionerRow = document.getElementById("practitionerRow");
		if (value === '1002') {
			specialityRow.style.display = "";
			practitionerRow.style.display = "none";
		} else if (value === '1003') {
			specialityRow.style.display = "";
			practitionerRow.style.display = "";
		} else if (value === '1001') {
			specialityRow.style.display = "none";
			practitionerRow.style.display = "none";
		}
	}
	   function getRoasterDocotrsList(ccName,deptId) {
			
        if(deptId==""){
           return false;
        }
		fieldName 			= 	ccName;
		var dept			=	deptId;
		var episodeType		=	'opd';
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			if(episodeType=="ipd" && dept!="" || episodeType=="emg" && dept!="")
			{
				var url        =   "ajaxAction.do?dispatch=getDoctorListForDeptIpd&id="+dept;
			}else{
				var url        	=   "ajaxAction.do?dispatch=getMultipleRoasterDocotrsList&id="+dept;
				//var url        	=   "ajaxAction.do?dispatch=getRoasterDocotrsList&id="+dept;
			}
			
			xmlHttp.onreadystatechange	=	stateChangedDoc;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { border: 'none',
									padding: '10px',
									backgroundColor: '#000',
									'-webkit-border-radius': '10px',
									'-moz-border-radius': '10px',
									opacity: .5,
									color: '#fff'
								} });
		}
	}
	  
	  function stateChangedDoc() { 
		if (xmlHttp.readyState == 4) { 
			console.log("Field Name:", fieldName);
			var combo = document.getElementById(fieldName);
			if (!combo) {
				console.error("Element with ID '" + fieldName + "' not found.");
			} else {
				combo.options.length = 0;
			}
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");
				var count			=	items.length;
				var i				=	0;
				var j				=	1;
				combo.options[0] 	= 	new Option('','');
				while(i < count) {				
					var m 			= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue!="" && stateValue == items[i+1]){
						combo.options[j].selected 	= 	true;
					}
					i 				= 	i + 2;
					j 				= 	j + 1;
				}
				jQuery.unblockUI();
			}else{
				//alert('Rostering Not Done For Doctor');
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Episode', 
			            message:  'Rostering Not Done For Doctor', 
			            timeout:   3000 
			        });
			}
			//jQuery.unblockUI();
		}
	}

		$(document).ready(function() {
			
		$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // binds form submission and fields to the validation engine
				<%		if(request.getAttribute("OPfollowupConfigurationStatus") != null) {
					String status 	=	(String) request.getAttribute("OPfollowupConfigurationStatus");   	%>
					 
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'OP FOLLOW UP CONFIGURATION ', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
			
		<% if (request.getAttribute("EnityFormBean") != null) { 
        form = (OPFollowupConfigTbl) request.getAttribute("EnityFormBean");
        if (form.getDiscountPercentage() != null) { %>
		 $("#discount").val('<%= form.getDiscountPercentage() %>');
         <% } if (form.getValidity() != null) { %>
            $("#validity").val('<%= form.getValidity() %>');
        <% } if (form.getNumberOfVisits() != null) { %>
            $("#noOfVisits").val('<%= form.getNumberOfVisits() %>');
         <% }  if (form.getStatus() != null) { %>
            $("select[name='configStatus'] option[value='<%= form.getStatus() %>']").attr("selected", true);
		 <% }if (form.getMasterDepartmentTbl() != null && form.getMasterDepartmentTbl().getDeptId()!=null) { %>
            $("select[name='speciality'] option[value='<%= form.getMasterDepartmentTbl().getDeptId() %>']").attr("selected", true);
		 <% }if (form.getMasterFollowupTypeTbl()!=null && form.getMasterFollowupTypeTbl().getOpFollowupTypeId() != null) { %>
            $("select[name='followupType'] option[value='<%= form.getMasterFollowupTypeTbl().getOpFollowupTypeId() %>']").attr("selected", true);
			followupTypeFields('<%= form.getMasterFollowupTypeTbl().getOpFollowupTypeId() %>');
		 <% }if ( form.getMasterLocationTbl()!=null && form.getMasterLocationTbl().getLocationId() != null) { %>
            $("select[name='locationId'] option[value='<%= form.getMasterLocationTbl().getLocationId() %>']").attr("selected", true);
        <% }if (form.getMasterServiceEntityTbl()!=null && form.getMasterServiceEntityTbl().getServiceEntityId() != null) { %>
            $("select[name='serviceEntityId'] option[value='<%= form.getMasterServiceEntityTbl().getServiceEntityId() %>']").attr("selected", true);
        <% }if (form.getEmpDetailsTbl()!=null && form.getEmpDetailsTbl().getEmployeeId() != null) { %>
            $("select[name='practitioner'] option[value='<%= form.getEmpDetailsTbl().getEmployeeId() %>']").attr("selected", true);
        <% }
		 
		 }%>
			});
</script>
</head>
<body>
	<div id="content">
		<div id="wrapper">
			<div style="" class="centered-container" id="titletxt">
				<h2 style="text-align: center; font-weight: 900;">Op Follow Up
					Configuration</h2>
			</div>
			<FORM name="saveForm" id="saveForm"
				action="OPFollowupConfigDBAction.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td style="font-weight: bold; font-size: 15px; padding-top: 10px;"></td>
					</tr>
					<tr>
						<td align="right">Service Entity <span class="mandatory">*</span></td>
						<td align="left"><select name="serviceEntityId"
							id="serviceEntityId"
							class="input_field_mdropdown input_field_color validate[required]"
							style="text-transform: uppercase"
							onchange="getLocationName(this.value,'locationId')">
								<option value="">select</option>
								<%
									try {
										Hashtable ht = util.getServiceEntityList();
										ArrayList listOfIds = (ArrayList) ht.get("Ids");
										int id = 0;
										String desc = "";
										int servID = 0;
										if (bean1.getMasterServiceEntityTbl() != null) {
											servID = bean1.getMasterServiceEntityTbl().getServiceEntityId();
										}
										if (listOfIds != null) {
											for (int i = 0; i < listOfIds.size(); i++) {
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if (servID == id) {
								%>
								<option value="<%=id%>" selected><%=desc%></option>
								<%
									} else {
								%>
								<option value="<%=id%>"><%=desc%></option>
								<%
									}
											}
										}
									} catch (Exception ex) {
									}
								%>
						</select></td>
					</tr>
					<tr>
						<td align="right">Location <span class="mandatory">*</span></td>
						<td><select class="input_field_mdropdown validate[required]"
							id="locationId" name="locationId"
							style="text-transform: uppercase">
								<option value="">Select</option>
								<%
									if (request.getAttribute("buttonText") != null) {
										try {
											Hashtable ht = util.getLocationList();
											ArrayList listOfIds = (ArrayList) ht.get("Ids");
											Integer id = 0;
											String desc = "";
											int serviceEntityId = 0;
											if (listOfIds != null) {
												for (int i = 0; i < listOfIds.size(); i++) {
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
								%>
								<option value="<%=id%>"><%=desc%></option>
								<%
									}
											}
										} catch (Exception ex) {
											ex.printStackTrace();
										}
									}
								%>
						</select></td>
					</tr>
					<tr>
						<td align=right><span class="odd">Follow-Up Type</span><span
							class="mandatory"> *</span></td>
						<td><select id="followupType" name="followupType"
							class="input_field_medium validate[required]"
							style="text-transform: uppercase"
							onchange="followupTypeFields(this.value,''); ">
								<option value="">Select</option>
								<%
										try {
											Hashtable ht = util.getFollowupTypeList();
											ArrayList listOfIds = (ArrayList) ht.get("Ids");
											Integer id = 0;
											String desc = "";
											if (listOfIds != null) {
												for (int i = 0; i < listOfIds.size(); i++) {
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
								%>
								<option value="<%=id%>"><%=desc%></option>
								<%
									}
											}
										} catch (Exception ex) {
											ex.printStackTrace();
										}
								%>
						</select></td>
						<!-- <td><select id="followupType" name="followupType"
							class="input_field_medium validate[required]"
							style="text-transform: uppercase"
							onchange="followupTypeFields(this.value,''); ">
								<option value="">Select</option>
								<option value="ServiceGroup">Service Group</option>
								<option value="Speciality">Speciality</option>
								<option value="Doctor">Doctor</option>
						</select></td> -->
					</tr>

					<tr id="specialityRow" style="display: none;">
						<td align="right">Speciality <span class="mandatory">*</span></td>
						<td align="left"><select id="speciality" name="speciality"
							class="input_field_mdropdown" style="text-transform: uppercase"  onchange="getRoasterDocotrsList('practitioner',this.value)" >
								<option value="">Select</option>
								<%
									try {
										//Hashtable ht		= 	util.getDepartmentListByCondition();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds = (ArrayList) departmentByCondListHt.get("Ids");
										int id = 0;
										String desc = "";
										if (listOfIds != null) {
											for (int i = 0; i < listOfIds.size(); i++) {
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = departmentByCondListHt.get(id).toString();
								%>
								<option value="<%=id%>">
									<%=desc%></option>
								<%
									}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}
								%>
						</select></td>
					</tr>

					<tr id="practitionerRow" style="display: none;">
						<td align="right">Practitioner <span class="mandatory">*</span></td>
						<td><select class="input_field_mdropdown validate[required]"
							id="practitioner" name="practitioner"
							style="text-transform: uppercase"    >
								<option value="">Select</option>
								<%
									try {
										//Hashtable ht		= 	util.getEmployeeList();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds = (ArrayList) employeeListHt.get("Ids");
										int id = 0;
										String desc = "";
										if (listOfIds != null) {
											for (int i = 0; i < listOfIds.size(); i++) {
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = employeeListHt.get(id).toString();
								%>
								<option value="<%=id%>">
									<%=desc%></option>
								<%
									}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}
								%>
						</select></td>
					</tr>

					<tr>
						<td align="right">Discount (%) <span class="mandatory">
								*</span></td>
						<td>
    <input 
        type="text" 
        id="discount" 
        name="discount" 
        maxlength="3" 
        value="" 
        style="text-transform: uppercase" 
        class="input_field_medium validate[required,custom[integer],maxSize[3]]" 
        onchange="!isNaN(this.value) && (this.value < 1 || this.value > 100) ? (alert('Please enter a value between 1 and 100'), this.value = '') : this.value = this.value"
    />
</td>

					</tr>
					<tr>
						<td align="right">No. Of Days <span class="mandatory"> *</span></td>
						<td><input type="text" id="validity" name="validity"
							maxlength="3" value="" style="text-transform: uppercase"
							class="input_field_medium validate[required,custom[integer]]" />
						</td>
					</tr>
					<tr>
						<td align="right">No. Of Visits <span class="mandatory">
								*</span></td>
						<td><input type="text" id="noOfVisits" name="noOfVisits"
							maxlength="3" value=""
							class="input_field_medium validate[required,custom[integer]]"
							title="Please enter up to 3 digits only." /></td>
					</tr>
					<tr>
						<td align=right>Status <span class="mandatory">*</span></td>
						<td align="left"><select id="configStatus"
							name="configStatus" class="input_field_medium validate[required]"
							style="text-transform: uppercase">
								<option value="">Select</option>
								<option value="1" selected>Active</option>
								<option value="0">Inactive</option>
						</select>
					</tr>

					<tr>
						<TH>
					<tr class="tblFooters" align="right" colSpan="2">
						<td>
							<%
								if (request.getAttribute("buttonText") != null) {
									if (request.getAttribute("buttonText").equals("update")) {
							%>  <input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('updateRecord');" /> 
							<input type="Button" id="reset" name="reset" value="Reset" onclick="loadValues();" /> <%
 	}
 	} else {
 %> <input name="save" type="submit" id="save" value="Save"
							class="addPointerEvents" onclick="set('save');" /> <input
							type="reset" id="reset" name="reset" value="Reset"
							onclick="$('#saveForm').validationEngine('hideAll');" /> <%
 	}
 %>
						</td>
					</tr>

					<input type="hidden" name="dispatch" id="dispatch" />
					<input type="hidden" id="serviceEntityId" name="serviceEntityId" />
					<input type="hidden"
						name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY%>"
						value='<%=session.getAttribute("org.apache.struts.action.TOKEN")%>' />
					</TH>
					</tr>
				</table>
			</FORM>
		</div>
	</div>
</body>