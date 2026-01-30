<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.CssdRequestDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterSetTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterFromStoreTbl"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<script>

function set(target){
	document.saveForm.dispatch.value=target;
		
	$('#saveForm').trigger('submit');				
}
$('#save').live('click', function (event) {
	var flag = $("#saveForm").validationEngine('validate');
		if(document.getElementById("itemId").value=='' || document.getElementById("itemName").value==''|| document.getElementById("departmentName").value=='' || document.getElementById("nursingStation").value=='' || document.getElementById("quantity").value=='' ){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Request Cssd', 
				message:  "Please Select Mandatory Field", 
				timeout:   2000 
				});
				return false;
		}
			if(flag){
				document.getElementById("save").disabled = true;
				var jqxhr = $.post("sendLeninfromLaundryAction.do?dispatch=saveLaundryRequest",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
							.done(function(responseText) { 
								var temp	=	responseText.split("$");
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Request Laundry', 
										message:  "Laundry Request Raised with Request Number :"+responseText, 
										timeout:   2000 
									});
									//var timer=setInterval(function () {Timer()}, 2000);
									document.getElementById("save").disabled = false;
									$('#saveForm')[0].reset();
									$("#cssdMaterialTbl").empty();
							}) 
			}else{
			document.getElementById("save").disabled = false;
			}
	
});

</script>

<div id="content">
	<div id="wrapper">
		<div style="" id="titletxt">
			<h3>Request For Linen</h3>
			<form id="saveForm" name="saveForm" action="sendLeninfromLaundryAction.do" method="post">
				<table width="100%" border="0">
					<table width="100%" border="0">
						<tr>
							<td  width="25%" align="right">Item Name<span class="mandatory">*</span> </td>
							<td  width="25%" ><input type="text" id="itemName" name="itemName" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" /> 
							<input type="button" name="add" id="add" value="Fetch"></td>
							<td width="25%" align="right">From Store/Department Name<span class="mandatory">*</span></td>
							<td  width="25%" >
								<select name="departmentName" id="departmentName" class="input_field_mdropdown validate[required]">	
									<option  value="">Select</option>
									</select>
								<input type="button" id="clear" name="clear" value="Clear" onclick="resetServiceValues()"/>
							</td>
						</tr>
						<tr>
							<td  width="25%" align="right">Item ID<span class="mandatory">*</span> </td>
							<td  width="25%" ><input type="hidden" id="setId" name="setId"  /> <input type="text" id="itemId" name="itemId" class="input_field_medium validate[required,maxSize[40]]" maxlength="40" readOnly /> </td>
							<td  width="25%" align="right">Nursing Sation<span class="mandatory">*</span> </td>
							<td  width="25%" >
								<select name="nursingStation" id="nursingStation" class="input_field_mdropdown validate[required]">	
									<option  value="">Select</option>
								</select>
								
							</td>
						</tr>
						<tr>
							<td  width="25%" align="right">Quantity<span class="mandatory">*</span> </td>
							<td  width="25%" ><input type="text" id="quantity" name="quantity" style="text-transform:capitalize;"  class="input_field_medium validate[required,custom[onlyNumbers],maxSize[3]]" maxlength="3" /> </td>
							<td  width="25%" align="right">Type Of Item<span class="mandatory">*</span> </td>
							<td  width="25%" >
								<select name="typeOfItem" id="typeOfItem" class="input_field_mdropdown validate[required]">	
									<option  value="">Select</option>
								</select>
								
							</td>
						</tr>
						<tr>
							<td  width="25%" align="right">Comments </td>
							<td width="25%"><textarea rows="3" cols="13" id="comment" name="comment"></textarea></td>
							<td  width="25%" align="right">Requested by </td>
							<td  width="25%" ><input type="text" id="requestedBy"  name="requestedBy" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" maxlength="40" readOnly /></td>
						</tr>
				           <tr height="auto">
						            <td colspan="2" valign="top">
						            	<table id="cssdMaterialTbl" width="100%">
							            	<thead>
												<tr class="hder" valign="top">
												  <th>S.No.</th>
												  <th>Details</th>
												  <th>Item ID</th>
												  <th>Quantity</th>
												 
												</tr>
								          </thead>
										  <tbody></tbody>
										</table>
									</td>
								</tr>							
								<tr>	
								<th class="tblFooters" align="right" colSpan="4">
									&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
											<input type="button" name="save" id="save" value="Save" onclick="set('saveSendSet')">
										

									<input type="hidden" name="requestId" id="requestId"/>	
									<input type="hidden" name="dispatch" id="dispatch"/>
									
								</tr>
					</table>				 
			</form>
		</div>
	</div>
</div>

</body>
</html>