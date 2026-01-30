<%@page import="com.cgsl.neura.bean.InspectionAssemblyZoneTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.InspectionAssemblyZoneTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterPackagingTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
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
	ArrayList<InspectionAssemblyZoneTbl> etoList = new ArrayList<InspectionAssemblyZoneTbl>();	%>
	<head>
		<script>
		
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);%>
				
			function loadValues() {
					<% long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	sdf.format(resultdate);	
				if(request.getAttribute("requestFrom") != null && !request.getAttribute("requestFrom").equals("")) {
							String reqFrom 	=	(String) request.getAttribute("requestFrom");  %>
							document.getElementById("requestFrom").value		=	'<%=reqFrom%>';
				<%}if(request.getAttribute("etoList") != null && !request.getAttribute("etoList").equals("")) {
					etoList = (ArrayList<InspectionAssemblyZoneTbl>)request.getAttribute("etoList");
						System.out.println("etoList"+etoList.size());
						String setId	=	"";
						String departmentDesc	=	"";
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
								document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
								document.getElementById("loginBy").readOnly = true;
				<%  }
					for(InspectionAssemblyZoneTbl decontaminationBean:etoList){
							if(decontaminationBean.getCssdSendSetDetailsTbl().getSendSetId()!=null){ %>
								document.getElementById("sendsetId").value		=	'<%=decontaminationBean.getCssdSendSetDetailsTbl().getSendSetId()%>';
								document.getElementById("sendsetId").readOnly = true;
						<%	}if(decontaminationBean.getCssdSendSetDetailsTbl().getMasterSetTbl()!=null){ %>
								document.getElementById("setName").value	=	'<%=decontaminationBean.getCssdSendSetDetailsTbl().getMasterSetTbl().getSetDesc()%>';
								document.getElementById("setName").readOnly = true;
						<%  }if(decontaminationBean.getQty()!=null){ %>
								document.getElementById("quantity").value	=	'<%=decontaminationBean.getQty()%>';
								document.getElementById("quantity").readOnly = true;
						<%  }if(decontaminationBean.getSentBy()!=null){ %>
								document.getElementById("sentBy").value	=	'<%=decontaminationBean.getSentBy()%>';	
								document.getElementById("sentBy").readOnly = true;
						<%  }if(currentDate!=null){ %>
								document.getElementById("currenttime").value	=	'<%=currentDate%>';	
								document.getElementById("currenttime").readOnly = true;
						<%  }if(decontaminationBean.getMasterSetTbl().getSetId()!=null){ %>
								document.getElementById("setId").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetId()%>';
								document.getElementById("setId").readOnly = true;
						<% }if(decontaminationBean.getMasterSetTbl()!=null){ %>
								document.getElementById("setCode").value		=	'<%=decontaminationBean.getMasterSetTbl().getSetCode()%>';
								document.getElementById("setCode").readOnly   = true;
						<%  }if(decontaminationBean.getComments()!=null){ %>
							var commentNote = "\<%=decontaminationBean.getComments()%>".replace(/'/g, "\'"); 	
							document.getElementById("note").value	=	commentNote;
								document.getElementById("note").readOnly = true;
						<%  }if(decontaminationBean.getMasterIndicatorsTbl()!=null){ %>
								document.getElementById("qtyIndicator").value	=	'<%=decontaminationBean.getMasterIndicatorsTbl().getIndicatorDesc()%>';
								document.getElementById("qtyIndicator").readOnly = true;		
						<%  }if(decontaminationBean.getBatchNo()!=null){ %>
								document.getElementById("batchNo").value	=	'<%=decontaminationBean.getBatchNo()%>';
								document.getElementById("batchNo").readOnly = true;
						<%  }if(decontaminationBean.getExpiryDate()!=null){ 
								Date d	= decontaminationBean.getExpiryDate() ;
								SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
								String expDatee=sdf1.format(d);%>
								document.getElementById("expiryDate").value	=	'<%=expDatee%>';
								document.getElementById("expiryDate").readOnly = true;	
						<%  }if(decontaminationBean.getMasterIndicatorsTbl()!=null){ %>
							$("#qtyIndicator option[value='<%=decontaminationBean.getMasterIndicatorsTbl().getIndicatorId()%>']").attr("selected",true);
							$("#qtyIndicator option[value!='<%=decontaminationBean.getMasterIndicatorsTbl().getIndicatorId()%>']").attr("disabled","disabled");		
						<%  }if(decontaminationBean.getMasterPackagingTbl()!=null && decontaminationBean.getMasterPackagingTbl().getPackId()!=null){ %>
							$("#packageType option[value='<%=decontaminationBean.getMasterPackagingTbl().getPackId()%>']").attr("selected",true);
							$("#packageType option[value!='<%=decontaminationBean.getMasterPackagingTbl().getPackId()%>']").attr("disabled","disabled");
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
							title:    'ETO Details', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
				
				$("#save").click(function(){
	document.getElementById("save").style.pointerEvents = "none";
						 setTimeout(function () {          
                         document.getElementById("save").style.pointerEvents = "unset";
						}, 2000);
});
			});
			$(function() {
				var date = new Date();
				var currentMonth = date.getMonth();
				var currentDate = date.getDate();
				var currentYear = date.getFullYear();
			  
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
													"aoColumns": [	{	"sName":"Sno"},
																	{	"sName":"Details"},
																	{  "sName": "Reference" },
																	{  "sName": "quantity" }
												
																]
													
										} );
						
					}
				});
			});
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#setName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchReceiveMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #id").val( ui.item.id);
						$(" #setName").val( ui.item.name);
						$(" #deptName").val( ui.item.deptName);
						$(" #requestedBy").val( ui.item.requestBy);
						$(" #requiredQty").val( ui.item.requiredQty);
						$(" #issuedBy").val( ui.item.issuedBy);
						$(" #issuedQty").val( ui.item.issuedQty);
						$(" #batchNo").val( ui.item.batchNo);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName").value='';
							document.getElementById("id").value='';
							document.getElementById("deptName").value='';
							document.getElementById("requestedBy").value='';
							document.getElementById("requiredQty").value='';
							document.getElementById("issuedBy").value='';
							document.getElementById("issuedQty").value='';
							document.getElementById("batchNo").value='';
						return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			function set(target){
				
					document.saveForm.dispatch.value=target;
					$('#saveForm').trigger('submit');				
				}
		</script>		
	</head>
	<body>	
		<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
               <h3>ETO Processing</h3> 
            </div>
			<form id="saveForm" name="saveForm" action="cssdWlAction.do" method="post" >
				<table width="100%" border="0">
					<td colspan="2"> 
						<table width="100%" border="0">
							<tr>
								<td  width="25%" align="right">Set Name </td>
								<td  width="25%" ><input type="text" id="setName" name="setName" style="text-transform:capitalize;"   /> 
								<input type="button" name="add" id="add" value="Fetch"></td>
								<td></td>
								<td width="25%" align="right">Sent By</td>
								<td  width="25%" ><input type="text" id="sentBy" name="sentBy" style="text-transform:capitalize;"  /></td>
								<td></td>
							</tr>
							<tr>
								<td  width="25%" align="right">Set Code </td>
								<td  width="25%"> <input type="hidden" id="setId" name="setId" style="text-transform:capitalize;" /><input type="text" id="setCode" name="setCode" style="text-transform:capitalize;" /> </td>
								<td></td>
								<td width="25%" align="right">Technician</td>
								<td  width="25%" ><input type="text" id="loginBy" name="loginBy"  style="text-transform:capitalize;"  /></td>
								<td></td>
							</tr>
							<tr>
								<td   align="right">Quantity</td>
								<td  width="25%"> <input type="text" id="quantity" name="quantity" style="text-transform:capitalize;" /> </td>
								<td></td>
								<td  width="25%" align="right">Operated Date & Time</td>
								<td  width="25%"><input type="text" id="currenttime" name="currenttime"  style="text-transform:capitalize;" /></td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td></td> 
								<td></td>
								<td align="right">Note</td>
								
								<td  width="25%" ><textarea id="note" name="note" rows="2" cols="17" readOnly ></textarea></td>
								<td></td>
							</tr>
							
							<tr>
								<td></td>
								<td></td>
								<td></td>
								<td  width="25%" align="right"> Qty Indicator <span class="mandatory">*</span> </td>
								<td  width="25%" >
									<select name="qtyIndicator" id="qtyIndicator" class="input_field_sdropdown validate[required]">	
										<option value="Select">Select</option>
										<% 		try {
														Hashtable ht		= 	util.getMasterIndicator();
															ArrayList listOfIds =	(ArrayList) ht.get("Ids");
															String  id			=   "";
															String desc			=	"";
															for(int i=0;i<listOfIds.size();i++) {
																id 				= listOfIds.get(i).toString();
																desc 			= 	ht.get(id).toString();%>
																<option value="<%=id%>" > <%=desc%></option>			 
											<%				}
													}catch(Exception ex) {
														ex.printStackTrace();
													} 	%>
									</select>
								</td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td></td>
								<td></td>
								<td  width="25%" align="right">Packaging type<span class="mandatory">*</span></td>
								<td  width="25%" >
									<select name="packageType" id="packageType" class="input_field_sdropdown validate[required]" onChange="getExpDate(this.value)">	
										<option  value="">Select</option>
										<% 		try {
												Hashtable ht		= 	util.getMasterPackaging();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String  id			=   "";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
														id 				= listOfIds.get(i).toString();
														desc 			= 	ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>			 
										<%	 	}
											}
											catch(Exception ex) {
											ex.printStackTrace();
											} 	%>
									</select>
								</td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td></td>
								<td></td>
								<td  width="25%" align="right">Expiry Date</td>
								<td><input align="left" type="text" id="expiryDate" name="expiryDate"  readOnly /></td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td></td>
								<td></td>
								<td  width="25%" align="right">Batch No.<span class="mandatory">*</span></td>
								<td  width="3%"> <input type="text" id="batchNo" name="batchNo" style="text-transform:capitalize;" />
								</td>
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
									  <input name="matTblLength" id="matTblLength" type="hidden" value="0" />
									</table>
							  </td>
							</tr>	
						</table> 
					</td>
				</table><br><br><br>
				<table width="100%">
					<tr>
						<th class="tblFooters" align="right" colspan="8">
						&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
							<input type="hidden" name="sendsetId" id="sendsetId"/>
							<input type="button" name="save" id="save" value="Save" onClick="set('saveCssdEto');">
							<!--  <input id="reset" type="reset" onclick="$('#saveForm').validationEngine('hideAll');" value="Reset" name="reset"> -->
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="etoId" id="etoId"/>
							<input type="hidden" name="requestFrom" id="requestFrom"/> 
						</th>
					</tr>
				</table>
			</form>	
		</div>
		</div>						
	</body>
