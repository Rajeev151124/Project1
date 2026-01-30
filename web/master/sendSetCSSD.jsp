<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.CssdSendSetDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterNursingStationTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% 	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<CssdSendSetDetailsTbl> itemBean = new ArrayList<CssdSendSetDetailsTbl>();
							%>
	<head>
		<style>
		html, body {
		overflow-y: auto;
		}
		.pointerEvents{
         pointer-events:none !important;
         }
	</style>
		<script>
			<%
				TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);
			%>
			function loadValues() {
					<% long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						String currentDate					=	sdf.format(resultdate);		
					if(request.getAttribute("itemBean") != null && !request.getAttribute("itemBean").equals("")) {
							itemBean = (ArrayList<CssdSendSetDetailsTbl>)request.getAttribute("itemBean");
							String setId	=	"";
							String departmentDesc	=	"";
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
								document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
								document.getElementById("loginBy").readOnly   = true;
					<%	}	
						for(CssdSendSetDetailsTbl decontaminationBean:itemBean){%>
								document.getElementById("sendSetId").value	=	'<%=decontaminationBean.getSendSetId()%>';
							<%	if(decontaminationBean.getMasterSetTbl().getSetId()!=null){ %>
									document.getElementById("setId").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetId()%>';
									document.getElementById("setId").readOnly   = true;
							<%  }if(decontaminationBean.getMasterSetTbl()!=null){ %>
									document.getElementById("setName").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetDesc()%>';
									document.getElementById("setName").readOnly   = true;
							<%  }if(decontaminationBean.getMasterSetTbl()!=null){ %>
									document.getElementById("setCode").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetCode()%>';
									document.getElementById("setCode").readOnly   = true;		
							<%  }if(decontaminationBean.getRequestQty()!=null){ %>
									document.getElementById("quantity").value	=	'<%=decontaminationBean.getRequestQty()%>';
									//document.getElementById("quantity").readOnly   = true;
							<%  }if(decontaminationBean.getMasterNursingStationTbl().getNursingStationDesc()!=null){  %>
								    $("select[name='departmentName'] option[value='<%=decontaminationBean.getMasterNursingStationTbl().getNursingStationId()%>']").attr("selected", true);
								    $("select[name='departmentName'] option[value!='<%=decontaminationBean.getMasterNursingStationTbl().getNursingStationId()%>']").attr("disabled","disabled");	
								<%	}if(decontaminationBean.getMasterSetTbl().getMasterSterilizationTbl()!=null){ %>
									//$("#typeSterilization option[value='<%=decontaminationBean.getMasterSterilizationTbl().getSterlId()%>']").attr("selected",true);
									//$("#typeSterilization option[value!='<%=decontaminationBean.getMasterSterilizationTbl().getSterlId()%>']").attr("disabled","disabled");
									document.getElementById("typeSterilizationDesc").value	=	'<%=decontaminationBean.getMasterSetTbl().getMasterSterilizationTbl().getSterlDesc()%>';
									document.getElementById("typeSterilizationDesc").readOnly   = true;	
							<%	}if(decontaminationBean.getRejectedReason()!=null){ %>
									document.getElementById("note").value	=	'<%=decontaminationBean.getRejectedReason()%>';
									document.getElementById("note").readOnly   = true;
							<%	}
						}%>
				<%	}else{
							if(user!=null && user.getEmpDetailsTbl()!=null){ %>
								document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
								document.getElementById("loginBy").readOnly   = true;
						<%  } 
						} %>
						
			}
			$(document).ready(function(){
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Send Set CSSD', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
				$('#comments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96,124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
$("#resend").click(function(){
	document.getElementById("resend").style.pointerEvents = "none";
						 setTimeout(function () {          
                         document.getElementById("resend").style.pointerEvents = "unset";
						}, 2000);
});


			});
			$(function () {
				$("#fetch").click(function() {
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
				var validOptions = ["'","|","\\","~","`"];
				previousValue = "";
				$( "#setName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchSendMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 350
						});					
						},		
					select: function( event, ui ) {
						$(" #setId ").val( ui.item.id );
						$(" #setName ").val( ui.item.name );
						$(" #setCode ").val( ui.item.code );
						$(" #quantity ").val( ui.item.qty );
						$(" #typeSterilizationDesc ").val( ui.item.ster );
						$(" #typeSterilization ").val( ui.item.sterId );
						$(" #batchNo ").val( ui.item.batchNo );
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName").value='';
							document.getElementById("setId").value='';
							document.getElementById("setCode").value='';
							document.getElementById("quantity").value='';
							document.getElementById("typeSterilization").value='';
							document.getElementById("typeSterilizationDesc").value='';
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
					.append( "<a>" + item.code + "-" + item.name + "-" +item.ster+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			function resetServiceValues(){
				document.getElementById("departmentName").value='';
				document.getElementById("departmentName").readOnly=false;
				document.getElementById("setCode").value='';
				document.getElementById("setCode").readOnly=false;
				document.getElementById("setName").value='';
				document.getElementById("setName").readOnly=false;
				document.getElementById("quantity").value='';
				document.getElementById("quantity").readOnly=false;
				document.getElementById("comments").value='';
			}
					
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000);
				document.saveForm.dispatch.value=target;
					
				$('#saveForm').trigger('submit');				
			}
			function chkQty1(){
				var quant	=	document.getElementById("quantity").value;
				if(quant<=0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'SendSet to Cssd', 
						message:  'Quantity should not be zero ', 
						timeout:   2000 
					});
					document.getElementById("save").disabled=true;
					return false;
					
				}
				else
				{
					document.getElementById("save").disabled=false;
				}
					
			}
			function resetServiceValuess(){
				location.reload();
			}
		</script>		
	</head>
	<body>	
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
              <%	if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("resend")) {	%>                                   
                            <h3>Resend Set:To CSSD</h3> 										   
			  <% 		}
					}else{%>
						<h3>Send Set:To CSSD</h3>
									
			 <% 	}%>       
				</div>
				<form id="saveForm" name="saveForm" action="sendSetForSterilizationAction.do" method="post" >
					<table width="100%" border="0">
					<tr>
						<table width="100%" border="0">
							<tr>
									<td  width="25%" align="right">Set Code<span class="mandatory">*</span> </td>
									<td  width="25%" ><input type="text" id="setName" name="setName" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40"  /> 
									<input type="button" name="fetch" id="fetch" value="Fetch" ></td>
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
									<%			}
											}
										 catch(Exception ex) {
											ex.printStackTrace();
										} 	%>
											</select>	
											<!--<input type="button" id="clear" name="clear" value="Clear" onclick="resetServiceValues()"/>-->
									</td>
							</tr>
							<tr>
								<td  width="25%" align="right">Set Name<span class="mandatory">*</span> </td>
								<td  width="25%" ><input type="hidden" id="setId" name="setId"    /><input type="text" id="setCode" name="setCode" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40"  /> </td>
								<td></td>
								<td  width="25%" align="right">Type of Sterilization<span class="mandatory">*</span> </td>
								<td  width="25%" ><input type="hidden" id="typeSterilization" name="typeSterilization"    readOnly /> <input type="text" id="typeSterilizationDesc" name="typeSterilizationDesc"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40"  style="text-transform:capitalize;" readOnly  /></td>
							</tr>
							<tr >
								<td  width="25%" align="right">Quantity<span class="mandatory">*</span> </td>
								<td  width="25%" ><input  type="text" id="quantity" name="quantity" style="text-transform:capitalize;"  class="input_field_medium validate[required,custom[onlyNumbers],maxSize[3]]" Onblur="chkQty1();" maxlength="3" oninput="this.value = this.value.replace(/[^0-9]/g, '');" /> </td>
								<td></td>
								<td  width="25%" align="right">Sent by</td>
								<td>
									<input type="text" id="loginBy" name="loginBy"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40"  />
									
								</td>
							</tr>
							<tr > 
								<td width="25%" align="right">Comments<span class="mandatory">*</span></td>
								<td width="25%" ><textarea id="comments" name="comments" cols="17" rows="3" maxlength="40" style="text-transform:capitalize;" class="input_field_medium validate[required]"></textarea>
								</td>
								<td></td>
								<%	if(request.getAttribute("buttonText") != null) {	
										if(request.getAttribute("buttonText").equals("resend")) {	%>
											<td  width="25%" align="right">Note</td>
												<td width="25%" ><textarea id="note" name="note" cols="17" rows="3"  style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[40]]"></textarea></td>
										  					
								<% 		}
								    } %>	
							</tr>
							<tr height="auto">
						            <td colspan="2" valign="top">
						            	<table id="cssdMaterialTbl" width="100%">
							            	<thead>
												<tr class="hder" valign="top">
												  <th>S.No.</th>
												  <th>Details</th>
												  <th>Reference</th>
												  <th>Quantity</th>
												</tr>
								          </thead>
										  <tbody></tbody>
										</table>
									</td>
								</tr>
								<tr>
									<th class="tblFooters" align="right" colSpan="5">
									 <%	if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("resend")){%>
											<input name="resend" type="submit" value="Resend" id="resend" onclick="set('resendSet')" />
											<script>
											document.getElementById("quantity").readOnly=true;
											</script>
									<%} else{	%>
											<input type="button" name="save" id="save" value="Save" class="addPointerEvents" onclick="set('saveSendSet')" >
											<input type="button" id="clear" name="clear" value="Reset" onclick="resetServiceValuess()"/>
									<%  }  %>			
										<input type="hidden" name="sendSetId" id="sendSetId"/>
										<input type="hidden" name="dispatch" id="dispatch"/>
										<input type="hidden" name="batchNo" id="batchNo"/>
									
									</th>
								</tr>
							
						</table>
					</table>
				</form>
            </div>
	</body>
																																	