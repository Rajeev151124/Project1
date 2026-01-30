<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.CssdSendSetDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterNursingStationTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>

<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<CssdSendSetDetailsTbl> sendSetList = new ArrayList<CssdSendSetDetailsTbl>();
		%>
	<head>
		<style>
		html, body {
  overflow-y: auto;
}
</style>
		<script>
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);%>
			function loadValues() {
				<% long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	sdf.format(resultdate);		
					if(request.getAttribute("sendSetList") != null && !request.getAttribute("sendSetList").equals("")) {
							sendSetList = (ArrayList<CssdSendSetDetailsTbl>)request.getAttribute("sendSetList");
							String sendsetId	=	"";
							String departmentDesc	=	"";
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
								document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
								document.getElementById("loginBy").readOnly = true;
						<%	}if(user!=null && user.getEmpDetailsTbl()!=null){ %>
							document.getElementById("rejectBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
							document.getElementById("rejectBy").readOnly = true;
						<%	}		
						for(CssdSendSetDetailsTbl sendSetBean:sendSetList){
							if(sendSetBean.getSendSetId()!=null){ %>
								document.getElementById("sendsetId").value		=	'<%=sendSetBean.getSendSetId()%>';
							<%  }if(sendSetBean.getMasterSetTbl().getSetId()!=null){ %>
								document.getElementById("setId").value	=	'<%=sendSetBean.getMasterSetTbl().getSetId()%>';
								document.getElementById("setId").readOnly = true;
							<%  }if(sendSetBean.getMasterSetTbl().getSetCode()!=null){ %>
								document.getElementById("setCode").value	=	'<%=sendSetBean.getMasterSetTbl().getSetCode()%>';
								document.getElementById("setCode").readOnly = true;
							<%  }if(sendSetBean.getMasterSetTbl()!=null){ %>
								document.getElementById("sendsetName").value	=	'<%=sendSetBean.getMasterSetTbl().getSetDesc()%>';
								document.getElementById("sendsetName").readOnly = true;
							<% 	}if(sendSetBean.getMasterNursingStationTbl()!=null){ %>
								$("#departmentName option[value='<%=sendSetBean.getMasterNursingStationTbl().getNursingStationId()%>']").attr("selected",true);
								$("#departmentName option[value!='<%=sendSetBean.getMasterNursingStationTbl().getNursingStationId()%>']").attr("disabled","disabled");
							<%  }if(sendSetBean.getRequestQty()!=null){ %>
								document.getElementById("quantity").value	=	'<%=sendSetBean.getRequestQty()%>';
								document.getElementById("quantity").readOnly = true;
							<%	}if(sendSetBean.getComments()!=null){ %>
									document.getElementById("note").value	=	'<%=sendSetBean.getComments()%>';
									//document.getElementById("comments").readOnly   = true;
							<%	}
						}%>
				<%	}%>
				
			}
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Accept/Reject Details', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();

				$('#comments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});

$('#rejectReason').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});

			});
			$(function() {
				var date = new Date();
				var currentMonth = date.getMonth();
				var currentDate = date.getDate();
				var currentYear = date.getFullYear();
			   $('#dateOfBirth').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0",
					onClose: function(dateText, inst) {
						$(this).focus();
					}
			   });
			   // $('#dateOfBirth').datepicker().change(function(){console.log('Kiran');});
			    $('#expiryDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'mm/yy',
					changeMonth: true,
					changeYear: true
				});
			});
			$(function () {
				$("#add").click(function() {
					if(document.getElementById("setId").value !="") {
						var setId	=	document.getElementById("setId").value;
						var oTable1 = $("#cssdMaterialTbl").dataTable();
						oTable1.fnDestroy();
						oTable		=	$("#cssdMaterialTbl").dataTable({
													"bServerSide": true,
													"sAjaxSource": "sendSetForSterilizationAction.do?dispatch=searchCssdMaterials&setId="+setId,
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{"sName":"Sno"},
																	{"sName":"Details"},
																	{"sName": "Reference" },
																	{"sName": "quantity" }
												
																]
													
										} );
						
					}
				});
			});
			
			function enable(val){
				if(val=='Reject'){
					document.getElementById('rejectedReasonLbl').style.display = "table-row";
					document.getElementById("accept").checked = false;
				}else{
					document.getElementById('rejectedReasonLbl').style.display = "none";
					document.getElementById("reject").checked = false;
				}
			}
			
			function set(target){
				//$('#rejectReason').hide();
				//$('#rejectedReasonLbl').hide();
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');				
			}
			
		</script>		
	</head>
	<body>	
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Accept/Reject Sets</h3> 
				</div>
				<form id="saveForm" name="saveForm" action="cssdWlAction.do" method="post" >
					<table width="100%" border="0">
						<td colspan="2"> 
							<table width="100%" border="0">
									<tr>
										<td  width="25%" align="right">Set Name </td><br></br>
										<td  width="25%" ><input type="text" id="sendsetName" name="sendsetName" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" /> 
										<input type="button" name="add" id="add" value="Fetch"></td>
										<td></td>
										<td width="25%" align="right">Ward Name<span class="mandatory">*</span></td>
										<td>
											<select name="departmentName" id="departmentName" class="input_field_mdropdown validate[required]">	
											<option  value="">Select</option>
											<% 	try {
													Hashtable ht		= 	util.getWardNames();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													String  id			=   "";
													String desc			=	"";
													for(int i=0;i<listOfIds.size();i++) {
														id 				= listOfIds.get(i).toString();
														desc 			= 	ht.get(id).toString();%>
														<option value="<%=id%>" > <%=desc%></option>			 
											<%		}
												}
											catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
											</select>			
										</td>
										<td></td>
									</tr>
									<tr>
										<td  width="25%" align="right">Set Code </td>
										<td  width="25%"> <input type="hidden" id="setId" name="setId"  /><input type="text" id="setCode" name="setCode" class="input_field_medium validate[optional,maxSize[40]]" /> </td>
										<td></td>
										<td  width="25%" align="right">Requested By</td>
										<td  width="25%"><input type="text" id="loginBy" name="loginBy" class="input_field_medium validate[optional,maxSize[40]]" /></td>
										<td></td>
									</tr>
									<tr>
										<td  width="25%" align="right">Quantity<span class="mandatory">*</span> </td>
										<td  width="25%" ><input type="text" id="quantity" name="quantity"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" /> </td>
										<td></td>
										<td align="right">Rejected By</td>
										<td><input align="left" type="text" id="rejectBy" name="rejectBy" class="input_field_medium validate[optional,maxSize[40]]" /></td>
										<td></td>
									</tr>
									<tr > 
										<td width="25%" align="right">Comments<span class="mandatory">*</span></td>
										<td width="25%" ><textarea id="comments" name="comments"  maxlength="40" style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[40]]" cols="17" rows="3"></textarea></td>
										<td></td>
										<td width="25%" align="right">Note</td>
										<td width="25%" ><textarea id="note" name="note"  maxlength="40" style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[40]]" cols="17" rows="3" readOnly ></textarea></td>
									</tr>
									
									<tr>
											<td colspan="3" align="center">
											<input type="radio" id= "accept" value="Accept" name="status" onclick="enable(this.value)" class="input_field validate[required]"/>
											<label for = "form1_no" >Accept</label>
											<input type="radio" id= "reject" value="Reject" name="status" onclick="enable(this.value)" class="input_field validate[required]" />
											<label for = "form2_yes" >Reject</label>
											</td>
											<td></td>
									</tr>
									<tr id="rejectedReasonLbl" style="display:none">
										<td   align="right">Reject Reason<span class="mandatory">*</span></td>
										<td> <textarea id="rejectReason" name="rejectReason" class="input_field validate[required]" rows="2" cols="17" ></textarea></td> 
										
										<td></td>
									</tr>
									<tr height="auto">
										<td colspan="2" valign="top">
											<table id="cssdMaterialTbl" width="100%">
													<thead>
														<tr class="hder" >
														  <th>Sno</th>
														  <th>Details</th>
														  <th>Reference</th>
														  <th>Quantity</th>
														</tr>
													</thead>
											</table>
										</td>
									</tr>
							</table> 
						</td>
					</table><br><br><br>
					<table width="100%">
						<th class="tblFooters" align="right" colSpan="4">
							<input type="submit" name="save" id="save" value="Save" onClick="set('accept');">
							<input type="hidden" name="sendsetId" id="sendsetId"/>
							<input type="hidden" name="dispatch" id="dispatch"/>
						</th>
					</table>
				</form>	
			</div>
		</div>							
	</body>