<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.CssdRequestDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.InspectionAssemblyZoneTbl"%>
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
		ArrayList<InspectionAssemblyZoneTbl> sendList = new ArrayList<InspectionAssemblyZoneTbl>();	%>
	<head>
		<style>
			#linkColor{
				color:#6A5ACD;
			}
			html, body {
  overflow-y: auto;
}
		</style>
		
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script>
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);%>
				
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
				
			function loadValues() {
				<% 	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	sdf.format(resultdate);		
					if(request.getAttribute("etoBean") != null && !request.getAttribute("etoBean").equals("")) {
							sendList = (ArrayList<InspectionAssemblyZoneTbl>)request.getAttribute("etoBean");
						for(InspectionAssemblyZoneTbl sendTbl:sendList){
								if(sendTbl.getCssdRequestDetailsTbl().getMasterSetTbl()!=null){ %>
									document.getElementById("setId").value		=	'<%=sendTbl.getCssdRequestDetailsTbl().getMasterSetTbl().getSetId()%>';
									document.getElementById("setId").readOnly   = true;
							<% }if(sendTbl.getCssdRequestDetailsTbl().getMasterSetTbl()!=null){ %>
									document.getElementById("setCode").value		=	'<%=sendTbl.getCssdRequestDetailsTbl().getMasterSetTbl().getSetCode()%>';
									document.getElementById("setCode").readOnly   = true;
							<%  }if(sendTbl.getCssdRequestDetailsTbl().getMasterSetTbl()!=null){ %>
									document.getElementById("setName").value	=	'<%=sendTbl.getCssdRequestDetailsTbl().getMasterSetTbl().getSetCode()%>';
									document.getElementById("setName").readOnly   = true;
							<%	}if(sendTbl.getQty()!=null){%>
									document.getElementById("qty").value	=	'<%=sendTbl.getQty()%>';
									document.getElementById("qty").readOnly   = true;
							<%	}if(sendTbl.getPerformBy()!=null){%>
									document.getElementById("receivedBy").value	=	'<%=sendTbl.getPerformBy()%>';
									document.getElementById("receivedBy").readOnly   = true;
							<%	}if(user!=null && user.getEmpDetailsTbl()!=null){ %>
									document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
									document.getElementById("loginBy").readOnly   = true;
							<%  }if(currentDate!=null){ %>
									document.getElementById("operatedDate").value	=	'<%=currentDate%>';	
									document.getElementById("operatedDate").readOnly   = true;
							<%	}if(sendTbl.getComments()!=null){%>
									document.getElementById("note").value	=	'<%=sendTbl.getComments()%>';
									document.getElementById("note").readOnly   = true;	
							<%  }if(sendTbl.getExpiryDate()!=null){ 
									Date d	= sendTbl.getExpiryDate() ;
									SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
									String expDatee=sdf1.format(d);%>
									document.getElementById("expiryDate").value	=	'<%=expDatee%>';
									document.getElementById("expiryDate").readOnly = true;	
							<%  }if(sendTbl.getMasterIndicatorsTbl()!=null){ %>
									$("#qtyIndicator option[value='<%=sendTbl.getMasterIndicatorsTbl().getIndicatorId()%>']").attr("selected",true);
									$("#qtyIndicator option[value!='<%=sendTbl.getMasterIndicatorsTbl().getIndicatorId()%>']").attr("disabled","disabled");		
							<%  }if(sendTbl.getMasterPackagingTbl()!=null && sendTbl.getMasterPackagingTbl().getPackId()!=null){ %>
									$("#packageType option[value='<%=sendTbl.getMasterPackagingTbl().getPackId()%>']").attr("selected",true);
									$("#packageType option[value!='<%=sendTbl.getMasterPackagingTbl().getPackId()%>']").attr("disabled","disabled");
							<%	}if(sendTbl.getBatchNo()!=null){
									String batchNo	=	"";
									batchNo = sendTbl.getBatchNo().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
									var batchNo1 = '<%=batchNo%>';
									/*while(batchNo1.contains('br/>')  || batchNo1.contains('*-*')) {
										batchNo1 = batchNo1.replace('<br/>', '\n');
										batchNo1 = batchNo1.replace('*-*', "'");
									}*/
									while(batchNo1.indexOf('<br/>') != -1) {
										batchNo1 = batchNo1.replace('<br/>', '\n');
													batchNo1 = batchNo1.replace('*-*', "'");
									}
									document.getElementById("batchNo").value = batchNo1;
									document.getElementById("batchNo").readOnly   = true;
							<%	}if(sendTbl.getCssdRequestDetailsTbl().getRequestId()!=null){%>
								document.getElementById("requestId").value	=	'<%=sendTbl.getCssdRequestDetailsTbl().getRequestId()%>';       
							<%   }
						}
					}%>
		    }
			$(function() {
				var date = new Date();
				var currentMonth = date.getMonth();
				var currentDate = date.getDate();
				var currentYear = date.getFullYear();
			  
			});
			$(function () {
				$("#add").click(function() {
				 if(document.getElementById("setId").value==""){
					 jQuery.blockUI({ 
							theme:     true, 
							title:    'Request Cssd', 
							message:  "Please Select SetId", 
							timeout:   2000 
							});
						return false;
					 }		
					if(document.getElementById("setId").value !="") {
						var setId	=	document.getElementById("setId").value;
						var oTable1 = $("#cssdMaterialTbl").dataTable();
						oTable1.fnDestroy();
						oTable		=	$("#cssdMaterialTbl").dataTable({
													"bServerSide": true,
													"sAjaxSource": "cssdWlAction.do?dispatch=searchCssdMaterials&setId="+setId,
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
								<input type="button" name="add" id="add" value="Fetch "></td>
								<td></td>
								<td width="25%" align="right">Rejected By</td>
								<td  width="25%" ><input type="text" id="receivedBy" name="receivedBy" style="text-transform:capitalize;"  /></td>
							
								<td></td>
							</tr>
							<tr>
								<td  width="25%" align="right">Set Code </td>
								<td  width="25%"> <input type="text" id="setCode" name="setCode" style="text-transform:capitalize;" /><input type="hidden" id="setId" name="setId" style="text-transform:capitalize;" /> </td>
								<td></td>
								<td width="25%" align="right">Technician</td>
								<td  width="25%" ><input type="text" id="loginBy" name="loginBy"  style="text-transform:capitalize;"  /></td>
								
								<td></td>
							</tr>
							<tr>
								<td   align="right">Qty</td>
								<td  width="25%"> <input type="text" id="qty" name="qty" style="text-transform:capitalize;" /> </td>
								<td></td>
								<td  width="25%" align="right">Operated Date & Time</td>
								<td  width="25%"><input type="text" id="operatedDate" name="operatedDate"  style="text-transform:capitalize;" /></td>
									  
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td></td> 
								<td></td>
								<td align="right">Note</td>
								<td><input align="left" type="text" id="note" name="note"  style="text-transform:capitalize;"  /></td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td></td>
								<td></td>
								<td   align="right">Qty Indicator<span class="mandatory">*</span></td>
								<td  width="25%" >
								<select name="qtyIndicator" id="qtyIndicator" class="input_field_sdropdown validate[required]" >	
								<option  value="Select">Select</option>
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
								<td  width="25%" align="right">Packaging type<span class="mandatory">*</span></td>
								<td  width="25%" >
								<select name="packageType" id="packageType" onChange="getExpDate(this.value)" class="input_field_sdropdown validate[required]">	
								<option  value="Select">Select</option>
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
								<td><input align="left" type="text" id="expiryDate" name="expiryDate"  style="text-transform:capitalize;" readOnly /></td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td></td>
								<td></td>
								<td  width="25%" align="right">Batch No.<span class="mandatory">*</span></td>
								<!-- <td  width="3%"> <input type="text" id="batchNo" name="batchNo" style="text-transform:capitalize;" />
								</td>-->
								<td width="3%"><textarea id="batchNo" name="batchNo"  cols="17" readOnly ></textarea></td>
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
							<input type="submit" name="save" id="save" value="Save" onClick="set('saveETOprocessing');">
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="requestId" id="requestId"/>
							<input type="hidden" name="etoId" id="etoId"/>
						</th>
					</tr>
				</table>
			</form>
		</div>
		</div>						
	</body>