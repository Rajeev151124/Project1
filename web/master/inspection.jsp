<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.DecontaminationZoneTbl"%>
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
	InspectionAssemblyZoneTbl inspectionBean = new InspectionAssemblyZoneTbl();
	DecontaminationZoneTbl decontaminationBean = new DecontaminationZoneTbl();	%>
	<head>
		<style>
		html, body {
  overflow-y: auto;
}
</style>
		<script>
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);%>
			function printPatient(inspectionIds) {
					System.out.println("----------printPatient--wid id-----------"+inspectionIds);
				var queryString 	= 	"";					 
					queryString 		= 	queryString +"inspectionIds="+inspectionIds+"";   
					MM_openBrWindows('inspectionBarCodeForIssue.jsp?'+queryString,'','width=750,height=900');
					//window.print();
				
			}
			function MM_openBrWindows(theURL,winName,features) { 	
					targetWin 			= 	window.open(theURL,winName,features);
					if(targetWin != null ) {
						targetWin.focus();
					}	
			}
			function loadValues() {
				<% long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	sdf.format(resultdate);
					if(request.getAttribute("requestFrom") != null && !request.getAttribute("requestFrom").equals("")) {
						String reqFrom 	=	(String) request.getAttribute("requestFrom");  %>
						document.getElementById("requestFrom").value		=	'<%=reqFrom%>';
				<%}if(request.getAttribute("batchNo") != null && !request.getAttribute("batchNo").equals("")) {
						String batchNo = (String)request.getAttribute("batchNo");%>
						document.getElementById("batchNo").value	=	'<%=batchNo%>';	
				<%	}if(user!=null && user.getEmpDetailsTbl()!=null){ %>
						document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
						document.getElementById("loginBy").readOnly   = true;
				<%	}if(request.getAttribute("inspectionBean") != null && !request.getAttribute("inspectionBean").equals("")) {
						inspectionBean = (InspectionAssemblyZoneTbl)request.getAttribute("inspectionBean");%>
						document.getElementById("inspectionId").value		=	'<%=inspectionBean.getInspId()%>';
						
						/* alert("InspectionId"+	'<%=inspectionBean.getInspId()%>'); */
					<%	if(inspectionBean.getCssdSendSetDetailsTbl().getSendSetId()!=null){ %>
							document.getElementById("setId").value		=	'<%=inspectionBean.getCssdSendSetDetailsTbl().getSendSetId()%>';
							document.getElementById("setId").readOnly   = true;
					<%  }if(inspectionBean.getCssdSendSetDetailsTbl().getMasterSetTbl()!=null){ %>
							document.getElementById("setName").value	=	'<%=inspectionBean.getCssdSendSetDetailsTbl().getMasterSetTbl().getSetDesc()%>';
							document.getElementById("setName").readOnly   = true;
					<%  }if(inspectionBean.getQty()!=null){ %>
							document.getElementById("qty").value	=	'<%=inspectionBean.getQty()%>';
							document.getElementById("qty").readOnly   = true;
					<%  }if(inspectionBean.getSentBy()!=null){ %>
							document.getElementById("sentBy").value	=	'<%=inspectionBean.getSentBy()%>';	
							document.getElementById("sentBy").readOnly   = true;
					<%  }if(inspectionBean.getPerformBy()!=null){ %>
							document.getElementById("sentBy").value	=	'<%=inspectionBean.getPerformBy()%>';	
							document.getElementById("sentBy").readOnly   = true;		
					<%  }if(currentDate!=null){ %>
							document.getElementById("operatedDate").value	=	'<%=currentDate%>';		
					<%  }if(inspectionBean.getMasterSetTbl().getSetId()!=null){ %>
							document.getElementById("msSetId").value	=	'<%=inspectionBean.getMasterSetTbl().getSetId()%>';
							document.getElementById("msSetId").readOnly   = true;
					<%  }if(inspectionBean.getMasterSetTbl()!=null){ %>
							document.getElementById("msSetCode").value	=	'<%=inspectionBean.getMasterSetTbl().getSetCode()%>';
							document.getElementById("msSetCode").readOnly   = true;		
					<%  }if(inspectionBean.getNote()!=null){ %>
							document.getElementById("note").value	=	'<%=inspectionBean.getNote()%>';
							document.getElementById("note").readOnly   = true;
					<%  }if(inspectionBean.getComments()!=null){ %>
							document.getElementById("comments").value	=	'<%=inspectionBean.getComments()%>';
							//document.getElementById("comments").readOnly   = true;
					<%	}%>	
						
				<%	}else if(request.getAttribute("decontaminationBean") != null && !request.getAttribute("decontaminationBean").equals("")){
						decontaminationBean = (DecontaminationZoneTbl)request.getAttribute("decontaminationBean");%>
						document.getElementById("decontaminationId").value		=	'<%=decontaminationBean.getDecontId()%>';
						/* alert("decontaminationId"+'<%=decontaminationBean.getDecontId()%>'); */
					<%	if(decontaminationBean.getCssdSendSetDetailsTbl().getSendSetId()!=null){ %>
							document.getElementById("setId").value		=	'<%=decontaminationBean.getCssdSendSetDetailsTbl().getSendSetId()%>';
							document.getElementById("setId").readOnly   = true;
					<%  }if(decontaminationBean.getCssdSendSetDetailsTbl().getMasterSetTbl()!=null){ %>
							document.getElementById("setName").value	=	'<%=decontaminationBean.getCssdSendSetDetailsTbl().getMasterSetTbl().getSetDesc()%>';
							document.getElementById("setName").readOnly   = true;
					<%  }if(decontaminationBean.getQty()!=null){ %>
							document.getElementById("qty").value	=	'<%=decontaminationBean.getQty()%>';
							document.getElementById("qty").readOnly   = true;
					
					<%  }if(decontaminationBean.getSentBy()!=null){ %>
							document.getElementById("sentBy").value	=	'<%=decontaminationBean.getSentBy()%>';	
							document.getElementById("sentBy").readOnly   = true;
					<%  }if(currentDate!=null){ %>
							document.getElementById("operatedDate").value	=	'<%=currentDate%>';		
					<%  }if(decontaminationBean.getMasterSetTbl().getSetId()!=null){ %>
							document.getElementById("msSetId").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetId()%>';
							document.getElementById("msSetId").readOnly   = true;
					<%  }if(decontaminationBean.getMasterSetTbl()!=null){ %>
							document.getElementById("msSetCode").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetCode()%>';
							document.getElementById("msSetCode").readOnly   = true;	
					<%  }if(decontaminationBean.getComments()!=null){ %>
							document.getElementById("note").value	=	'<%=decontaminationBean.getComments()%>';
							document.getElementById("note").readOnly   = true;
					<%  }%>
			<%	}
			%>
						
			}		
				
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status"); 
						System.out.println("**************status************"+status);
						if(request.getAttribute("inspectionIds")!= null){
							String inspectionIds=request.getAttribute("inspectionIds").toString();
							System.out.println("**************inspectionIds************"+inspectionIds);%>
							//alert("inspectionId"+inspectionId);
							printPatient(<%=inspectionIds%>);
					<%	}%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Inspection/Assembly', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
				$('#batchNo').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96,45,124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
	$('#comments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96,124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});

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
					if(document.getElementById("msSetId").value !="") {
						var setId	=	document.getElementById("msSetId").value;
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
					//	$(" #batchNo").val( ui.item.batchNo);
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
						//	document.getElementById("batchNo").value='';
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
			function getExpDate(str)	{
				var packageType	  		=	str;
				//fieldName	 		= 	expDate;		
				xmlHttp				=	GetXmlHttpObject();
				if(xmlHttp == null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
						var url1        =   "ajaxAction.do?dispatch=getExpDateFromPkgTbl&packageType="+packageType;
						xmlHttp.onreadystatechange	=	dateChanged;
						xmlHttp.open("GET",url1,true);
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
			function GetXmlHttpObject() {
				var xmlHttp			=	null;
				try {
					// Firefox, Opera 8.0+, Safari
					xmlHttp			=	new XMLHttpRequest();
				}catch(e){
					// Internet Explorer
					try{
						xmlHttp		=	new ActiveXObject("Msxml2.XMLHTTP");
					}catch(e){
						//alert("Microsoft.XMLHTTP");
						xmlHttp		=	new ActiveXObject("Microsoft.XMLHTTP");
					}
				}	
				return xmlHttp;
			}
			function dateChanged(){
				if (xmlHttp.readyState==4) { 
					var results												=	xmlHttp.responseText;	
					if(results!=null){
						document.getElementById('expiryDate').value											=	results;
						//var items											=	results.childNodes[0].nodeValue.split(":");
					}
					jQuery.unblockUI();	
				}
			}
			function enable(val){
						if(val=='No'){
							//document.getElementById('passRow').style.display = "table-row";
							document.getElementById('passRow').style.display = "none";
							document.getElementById("yes").checked = false;
						}else{
							document.getElementById('passRow').style.display = "table-row";
							//document.getElementById('passRow').style.display = "none";
							document.getElementById("no").checked = false;
						}
					}			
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
				   <h3>Inspection/Assembly Zone</h3>
				</div>
				<form id="saveForm" name="saveForm" action="cssdWlAction.do" method="post" >
					
						<table width="100%" border="0">
							<tr>
								<td  width="25%" align="right">Set Name </td>
								<td  width="25%" ><input type="text" id="setName" name="setName" style="text-transform:capitalize;"/>
								<input type="button" name="add" id="add" value="Fetch "></td>
								<td></td>
								<td width="25%" align="right">Sent By</td>
								<td  width="25%" ><input type="text" id="sentBy" name="sentBy" style="text-transform:capitalize;"  /></td>
								<td></td>
							</tr>
							<tr>
								<td  width="25%" align="right">Set Code </td>
								<td  width="25%"> <input type="text" id="msSetCode" name="msSetCode" style="text-transform:capitalize;" /><input type="hidden" id="msSetId" name="msSetId" style="text-transform:capitalize;" /> </td>
								<td></td>
								<td width="25%" align="right">Performed By</td>
								<td  width="25%" ><input type="text" id="loginBy" name="loginBy"  style="text-transform:capitalize;" /></td>
								<td></td>
							</tr>
							<tr>
								<td  align="right">Qty</td>
								<td  width="25%"> <input type="text" id="qty" name="qty" style="text-transform:capitalize;" /> </td>
								<td></td>
								<td  width="25%" align="right">Operated Date & Time</td>
							<td  width="25%"><input type="text" id="operatedDate" name="operatedDate"  style="text-transform:capitalize;" readOnly /></td>
								<td></td>
							</tr>
							<tr>
								<td align="right">Comments<span class="mandatory">*</span></td>
								<td  width="3%"> <textarea id="comments" name="comments" style="text-transform:capitalize;"class="input_field_medium validate[required,maxSize[40]]" cols="17" rows="3"></textarea> </textarea> 
								</td>
								<td></td>
								
								<td align="right">Note</td>
								<td><textarea id="note" name="note"  style="text-transform:capitalize;" cols="17" rows="3" readOnly ></textarea></td>
								<td></td>
							</tr>
							<tr>
							<!--Added by srikar(Added span class)-->
								<td colspan="4" align="right"> Quality Inspected <span class="mandatory">*</span></td> <!--end here-->
								<td colspan="2" >
								<input type="radio" id= "yes" value="Yes" name="status" onclick="enable(this.value)" class="input_field validate[required]" >
								<label for = "form1_no" >Yes</label>
								<input type="radio" id= "no" value="No" name="status" onclick="enable(this.value)" class="input_field validate[required]" >
								<label for = "form2_yes" >No</label>
								</td>
							</tr>	
							<tr id="passRow" style="display:none">
								<td colspan="6">
									<table width="100%" >
										<tr>
											<td width="76%"  align="right" >Qty Indicator<span class="mandatory">*</span></td>
											<td  width="24%" >
											<select name="qtyIndicator" id="qtyIndicator" class="input_field_mdropdown validate[required]" maxlength="40" />	
											<option  value="">Select</option>
											<% 		try {
															Hashtable ht		= 	util.getMasterIndicator();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																String  id			=   "";
																String desc			=	"";
																for(int i=0;i<listOfIds.size();i++) {
																	id 				= listOfIds.get(i).toString();
																	desc 			= 	ht.get(id).toString();%>
																	<option value="<%=id%>" > <%=desc.toUpperCase()%></option>			 
												<%				}
															}
														 catch(Exception ex) {
															ex.printStackTrace();
														} 	%>
											</select>									
											</td>
										</tr>
										<tr>
											<td  width="76%" align="right">Packaging type<span class="mandatory">*</span></td>
											<td  width="24%" >
											<select name="packageType" id="packageType" class="input_field_mdropdown validate[required]" onChange="getExpDate(this.value)">	
											<option  value="">Select</option>
										<% 		try {
												Hashtable ht		= 	util.getMasterPackaging();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String  id			=   "";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
														id 				= listOfIds.get(i).toString();
														desc 			= 	ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc.toUpperCase()%></option>			 
										<%	 	}
											}
											catch(Exception ex) {
											ex.printStackTrace();
											} 	%>
											</select>
											</td>
										</tr>
										<tr>
											<td  width="76%" align="right">Expiry Date</td>
											<td width="24%"><input align="left" type="text" id="expiryDate" name="expiryDate"  style="text-transform:capitalize;" readOnly /></td>
										</tr>
										<tr>
											<td  width="76%" align="right">Batch No.<span class="mandatory">*</span></td>
											<td  width="24%"> <input type="text" id="batchNo" name="batchNo" style="text-transform:capitalize;" class="input_field_mdropdown validate[required]" />
											</td>
										</tr>
									</table>
								</td>
							</tr>
							 <tr height="auto">
						        <td colspan="2" valign="top">
									<table id="cssdMaterialTbl" width="100%">
										<thead>
										<tr class="hder" >
										<th>S.No</th>
										<th>Details</th>
										<th>Reference</th>
										<th>Quantity</th>
										</tr>
										</thead>
									</table>
								</td>
							</tr>
							<tr >
								<th class="tblFooters" align="right" colspan="8">
								&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
									<input type="submit" name="save" id="save" value="Save" onClick="set('saveInspectionSet');">
									<input type="hidden" name="dispatch" id="dispatch"/>
									<input type="hidden" name="requestFrom" id="requestFrom"/> 
									<input type="hidden" name="setId" id="setId"/>
									<input type="hidden" name="inspectionId" id="inspectionId"/>
									<input type="hidden" name="decontaminationId" id="decontaminationId"/>
								</th>
							</tr>
						</table> 
					<br><br><br>
					
						
					
				</form>	
			</div>
		</div>
	</body>