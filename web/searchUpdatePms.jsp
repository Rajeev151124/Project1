<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.complaintTrackingSystem.PMSDetailsDAO"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.PmsDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterVendorTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterDepartmentTbl"%>
<% Utility util = Utility.getInstance(); 
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
	<script src="http://code.jquery.com/jquery-1.9.1.js"></script>
<script src="http://code.jquery.com/ui/1.11.0/jquery-ui.js"></script>
<link href="http://ajax.googleapis.com/ajax/libs/jqueryui/1.8/themes/base/jquery-ui.css" rel="stylesheet" type="text/css">
		<script>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			}
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#installedDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				
			});
			function loadValues(){
			<%Integer pmsId=0;
			pmsId=Integer.parseInt(request.getParameter("pmsID"));
			Long equipmentCode=0l;
			String equipmentDesc="";
			String manufacturer="";
			String model="";
			String serialNo="";
			String dealer="";
			Double equipmentCost=0.0;
			Date installedDate=null;
			Date fromDate=null;
			Date toDate=null;
			Double contractCost=0.0;
			String equipmentLife="";
			String contract="";
			String servicedBy="";
			String serviceCompany="";
			String phoneNum="";
			String serviceEngineer="";
			String mobileNum="";
			String pmsSchedule="";
			String serviceToBeDone="";
			Integer userDept=0;
			String userDesc="";
			String maintainBy="";
			 PmsDetailsTbl eps	= (PmsDetailsTbl)util.getObject1("PmsDetailsTbl", "pmsId",pmsId,0,0l);
                       if(eps!=null){
	                    equipmentCode=eps.getEquipmentCode();
						equipmentDesc=eps.getEquipmentDesc();
						manufacturer=eps.getManufacturer();
						model=eps.getModel();
						serialNo=eps.getSerialNo();
						dealer=eps.getDealer();
						equipmentCost=eps.getEquipmentCost();
						installedDate=eps.getInstalledDate();
						fromDate=eps.getFromDate();
						toDate=eps.getToDate();
						contractCost=eps.getContractCost();
						equipmentLife=eps.getEquipmentLife();
						contract=eps.getContract();
						servicedBy=eps.getServicedBy();
						serviceCompany=eps.getServiceCompany();
						phoneNum=eps.getPhoneNum();
						serviceEngineer=eps.getServiceEngineer();
						mobileNum=eps.getMobileNum();
						pmsSchedule=eps.getPmsSchedule();
						serviceToBeDone=eps.getServiceToBeDone();
						userDept=eps.getUserDept().getDeptId();
						MasterDepartmentTbl mr=(MasterDepartmentTbl)util.getObject1("MasterDepartmentTbl","deptId",userDept,0,0l);
						if(mr!=null && !mr.equals("")){
							userDesc=mr.getDepartmentDesc();
						}
						maintainBy=eps.getMaintainBy();
              }%>
			}
			function isNumber(evt) {
    evt = (evt) ? evt : window.event;
    var charCode = (evt.which) ? evt.which : evt.keyCode;
    if (charCode > 31 && (charCode < 48 || charCode > 57)) {
        return false;
    }
    return true;
}
			$(document).ready(function() {
				
			$("select[name='pmsSchedule'] option[value='<%=pmsSchedule%>']").attr("selected", true);
			
			
				<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					alert("Pms Details Updated Successfully");
			       self.close();
			<%	}  %>
				
			loadValues();
			});
			
	function refresh(){
		location.reload(true);
	}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h4>Search/Update PMS Master</h4>     
				</div>
				<form id="saveForm" name="saveForm" action="pMSServiceReportAction.do" method="post">	
					<table width="100%">
						<tr>
								<td>
									<tr align="left">
										<td>	
                                     <legend>&nbsp;&nbsp;&nbsp;<b>Equipment Details</b></legend>										
										</td>
									</tr>
								
								<tr>
							
									<td>&nbsp;&nbsp;&nbsp;&nbsp;Equipment Code<span class="mandatory">*</span><input type="text" class="input_field_mdropdown validate[required]" name="equipmentId" id="equipmentId" value="<%=equipmentCode%>" readOnly="true" required />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Equipment Desc<input type="text" class="input_field_medium" name="equipmentDesc" id="equipmentDesc" readOnly="true" value="<%=equipmentDesc%>" required /></td>
									</tr>
									<tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Manufacturer<input type="text" class="input_field_medium" name="manufacturer" id="manufacturer" value="<%=manufacturer%>" readOnly="true" required />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Model<input type="text" class="input_field_medium" name="model" id="model" readOnly="true" value="<%=model%>" required />&nbsp;&nbsp;&nbsp;&nbsp;Serial No<input type="text" class="input_field_medium" name="serialNo" id="serialNo" required readOnly="true" value="<%=serialNo%>"/></td></tr>
										
										<tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Equipment Cost<input type="text" maxlength="17" class="input_field_medium" name="equipmentCost" id="equipmentCost" value="<%=equipmentCost%>" onkeypress="return isNumber(event)"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Installed Date<input type="text" class="input_field_medium" name="installedDate" id="installedDate" readOnly class="input_field_medium validate[optional] text-input datepicker" value="<%=sdf.format(installedDate)%>" required /></td></tr>
										<tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Equipment Life<input type="text" maxlength="40" class="input_field_medium" name="equipmentLife" id="equipmentLife" value="<%=equipmentLife%>"  />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Dealer<input type="text" id="dealer" style="width:200px;" name="dealer" class="input_field_mdropdown validate[optional]" value="<%=dealer%>"/>
										</td></tr>
										<tr><td>
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Department<span class="mandatory">*</span><input type="text" id="userDept" style="width:250px;" name="userDept" class="input_field_mdropdown validate[required]" value="<%=userDesc%>" readOnly />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Maintain By<input type="text" id="maintainBy" style="width:250px;" name="maintainBy" class="input_field_mdropdown validate[required]" value="<%=maintainBy%>" readOnly /></td></tr>
										<tr><td></td></tr><tr><td></td></tr>
									<tr align="left">
										<td>						
										<legend><b>&nbsp;&nbsp;&nbsp;Contract Details</b></legend>
										</td>
									</tr>
							
									   <tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Contract<input type="text" maxlength="100" class="input_field_medium" name="contract" id="contract" value="<%=contract%>"  />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;From Date<input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[optional] text-input datepicker" value="<%=sdf.format(fromDate)%>" required />&nbsp;&nbsp;To Date<input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[optional] text-input datepicker" value="<%=sdf.format(toDate)%>" required /></td></tr>
									   <tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Contract Cost<input type="text" maxlength="17" class="input_field_medium" name="contractCost" id="contractCost" value="<%=contractCost%>" onkeypress="return isNumber(event)" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Serviced By<input type="text" maxlength="40" class="input_field_medium" name="servicedBy" id="servicedBy" value="<%=servicedBy%>"  /></td></tr>
									   <tr>
									   <td>&nbsp;Servicing Company<input type="text" maxlength="30" class="input_field_medium" name="servicingCompany" id="servicingCompany" value="<%=serviceCompany%>" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Ph No<input type="text" maxlength="11" class="textfield" name="phNo" id="phNo" value="<%=phoneNum%>" onkeypress="return isNumber(event)" /></td></tr>
									   <tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Service Engineer<input type="text" maxlength="40" class="input_field_medium" name="serviceEngineer" id="serviceEngineer" value="<%=serviceEngineer%>" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Mobile No  <input type="text" maxlength="10" class="textfield"  name="mobileNo" id="mobileNo" value="<%=mobileNum%>"  onkeypress="return isNumber(event)"/></td></tr>
									   <tr>
                           <td align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;PMS Schedule<span class="mandatory">*</span>
						   <select name="pmsSchedule" id="pmsSchedule" class="input_field_mdropdown validate[required]" required>
									<option value="">Select</option>
							<option value="Daily">Daily</option>
							<option value="Weekly">Weekly</option>
							<option value="15 Days">15 Days</option>
							<option value="Monthly">Monthly</option>
							<option value="Quarterly">Quarterly</option>
							<option value="Half Yearly">Half Yearly</option>
							<option value="Yearly">Yearly</option>
							</select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Service to be done<input type="text" maxlength="100" class="input_field_medium" name="serviceToBeDone" id="serviceToBeDone" value="<%=serviceToBeDone%>"  /></td></tr>
							<tr>	<td><input type="hidden" name="pmsId" id="pmsId" value="<%=pmsId%>" /></td></tr>
	                                    <tr><td></td></tr><br></br>
							<th class="tblFooters" align="center" colspan="3">
				
										<input type="submit" id="update" name="update" value="Update" onclick="set('updatePmsDetails');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="refresh();"/>
									
								
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="pmsID" id="pmsID" value="<%=pmsId%>" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							    </th>
					     </td>
						   </tr>
					</table>
				</form>
			</div>
		</div>
	</body>