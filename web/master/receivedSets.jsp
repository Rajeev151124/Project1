<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="com.cgsl.neura.bean.CssdRequestDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.MasterNursingStationTbl"%>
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
	ArrayList<CssdRequestDetailsTbl> sendList = null;%>
	<head>
		<style>
			#linkColor{
				color:#6A5ACD;
			}
		</style>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script>
		
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
		
		$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Received Sets', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
				
				$('#recievedComments').on('keypress', function (e) {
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
		
		
		function loadValues() {
					<% 	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						String currentDate					=	sdf.format(resultdate);		
						if(request.getAttribute("itemBean") != null && !request.getAttribute("itemBean").equals("")) {
							sendList = (ArrayList<CssdRequestDetailsTbl>)request.getAttribute("itemBean");
						for(CssdRequestDetailsTbl sendTbl:sendList){System.out.println("------sendList-----------"+sendList);
							if(sendTbl.getMasterSetTbl()!=null){ 
							System.out.println("SHRAVANI"+sendTbl.getMasterSetTbl().getSetId());
							%>
							document.getElementById("setId").value		=	'<%=sendTbl.getMasterSetTbl().getSetId()%>';
							document.getElementById("setId").readOnly   = true;
						<%  }if(sendTbl.getMasterSetTbl()!=null){System.out.println("shravani"+sendTbl.getMasterSetTbl().getSetDesc()); %>
							document.getElementById("setName").value	=	'<%=sendTbl.getMasterSetTbl().getSetDesc()%>';
							document.getElementById("setName").readOnly   = true;
						<% 	}if(sendTbl.getMasterNursingStationTbl()!=null){ System.out.println("shravani dep"+sendTbl.getMasterNursingStationTbl().getNursingStationDesc()); %>
							$("#departmentName option[value='<%=sendTbl.getMasterNursingStationTbl().getNursingStationId()%>']").attr("selected",true);
							  $("#departmentName option[value!='<%=sendTbl.getMasterNursingStationTbl().getNursingStationId()%>']").attr("disabled","disabled");
							
						<%	}if(sendTbl.getRequestQty()!=null){%>
							document.getElementById("requiredQty").value	=	'<%=sendTbl.getRequestQty()%>';
							document.getElementById("requiredQty").readOnly   = true;
						<%}
						if(sendTbl.getIssuedQty()!=null){%>
							document.getElementById("issuedQty").value	=	'<%=sendTbl.getIssuedQty()%>';
							document.getElementById("issuedQty").readOnly   = true;
						<%}
						if(sendTbl.getBatchNo()!=null){
							String batchNo	=	"";
							batchNo = sendTbl.getBatchNo().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
							var batchNo1 = '<%=batchNo%>';
						/*	while(batchNo1.contains('br/>')  || batchNo1.contains('*-*')) {
								batchNo1 = batchNo1.replace('<br/>', '\n');
								batchNo1 = batchNo1.replace('*-*', "'");
							}*/
							while(batchNo1.indexOf('<br/>') != -1) {
								batchNo1 = batchNo1.replace('<br/>', '\n');
											batchNo1 = batchNo1.replace('*-*', "'");
							}
							document.getElementById("batchNo").value = batchNo1;
							document.getElementById("batchNo").readOnly   = true;
						<%}
						if(sendTbl.getRequestBy()!=null){%>
							document.getElementById("requestedBy").value	=	'<%=sendTbl.getRequestBy()%>';
							document.getElementById("requestedBy").readOnly   = true;
						<%}
						if(sendTbl.getIssuedBy()!=null){%>
							document.getElementById("issuedBy").value	=	'<%=sendTbl.getIssuedBy()%>';
							document.getElementById("issuedBy").readOnly   = true;
						<%}
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
							document.getElementById("loginBy").value		=	'<%=user.getUserName()%> - <%=user.getEmpDetailsTbl().getFirstName()%> <%=user.getEmpDetailsTbl().getMiddleName()%> <%=user.getEmpDetailsTbl().getLastName()%>';
							document.getElementById("loginBy").readOnly   = true;
						<%}
						if(sendTbl.getRecievedComments()!=null){%>
							document.getElementById("recievedComments").value	=	'<%=sendTbl.getRecievedComments()%>';
							document.getElementById("recievedComments").readOnly   = true;
						<%}
						if(sendTbl.getIssueComments()!=null){%>
							document.getElementById("note").value	=	'<%=sendTbl.getIssueComments()%>';
							document.getElementById("note").readOnly   = true;
					<%}
						 if(sendTbl.getRequestId()!=null){%>
						   document.getElementById("requestId").value	=	'<%=sendTbl.getRequestId()%>';       
					<%   }
					  }}%>
		    }
		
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
			$(function () {
				$("#fetch").click(function() {
					if(document.getElementById("setId").value !="") {
						var setId	=	document.getElementById("setId").value;
						var oTable1 = $("#cssdMaterialTbl").dataTable();
						oTable1.fnDestroy();
						oTable		=	$("#cssdMaterialTbl").dataTable({
													"bServerSide": true,
													"sAjaxSource": "departmentNursingWLAction.do?dispatch=searchCssdMaterials&setId="+setId,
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
			
			function enable(val){
				if(val=='Reject'){
					document.getElementById('reasonRow').style.display = "table-row";
					document.getElementById("accept").checked = false;
				}else{
					document.getElementById('reasonRow').style.display = "none";
					document.getElementById("reject").checked = false;
				}
			}
			function set(target){
				//alert("=sss=");
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');				
			}
		</script>		
	</head>
	<body>	
		<div id="content">            
         <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Received sets from CSSD</h3> 
            </div>
		
            <form id="saveForm" name="saveForm" action="departmentNursingWLAction.do" method="post" >
				<table width="100%" border="0">
					<td colspan="2"> 
								<table width="100%">
									<tbody>
										<tr align="left">
										</tr>
									</tbody>
								</table>    
								<table width="100%">
									<tr >
										<td width="50%" align="right">
											<span class="mandatory"></span>
										</td>
										
									</tr>  
								</table>
						<table width="100%" border="0">
								<tr>
									<td  width="25%" align="right">Set Name</td>
									<td  width="25%" ><input type="text" id="setName" name="setName"  /> 
									<input type="button" name="fetch" id="fetch" value="Fetch" ></td>
									<td></td>
									<td width="25%" align="right">Ward Name</td>
									<td  width="25%" >
										<select name="departmentName" id="departmentName" class="input_field_mdropdown validate[required]">	
											<option  value="">Select</option>
											<% try {	    
												Hashtable ht		= 	util.getWardNames();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String  id			=   "";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
													id 				= listOfIds.get(i).toString();
													desc 			= 	ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc%></option>
											<%	}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
										</select>								
									</td>				
								</tr>
								 <tr>
									<td  width="25%" align="right">Set Id </td>
									<td  width="25%" ><input type="text" id="setId" name="setId" /> </td>
									<td></td>
									<td  width="25%" align="right">Requested By</td>
									<td  width="25%"> <input type="text" id="requestedBy" name="requestedBy"  /> </td>
									
								</tr>
								<tr>
									<td   align="right">Req.Quantity</td>
									<td  width="25%" ><input type="text" id="requiredQty" name="requiredQty" /> </td>
									<td></td>
									<td   align="right">IssuedBy</td>
									<td  width="25%" ><input type="text" id="issuedBy" name="issuedBy" /> </td>
								</tr>
								<tr>	
									<td   align="right">Issued Quantity</td>
									<td  width="25%" ><input type="text" id="issuedQty" name="issuedQty" /> </td>
									<td></td>
									<td align="right">Note</td>
										 <td  width="25%" ><input type="text" id="note" name="alias"  /></td>
								</tr>
								<tr>
										<td width="25%" align="right">Batch No.</td>
										<!-- <td  width="25%" ><input type="text" id="batchNo" name="batchNo"   /> </td>-->
										<td width="25%"><textarea id="batchNo" name="batchNo"  cols="17" readOnly ></textarea></td>
										<td></td>
										<td width="25%" align="right">Received By</td>
										<td width="25%" ><input type="text" id="loginBy" name="loginBy"   /> </td>
								</tr>
								<tr>
										<td colspan="3" align="center">
										<input type="radio" id= "accept" value="Accept" name="status" onclick="enable(this.value)" class="input_field validate[required]"  />
										<label for = "form1_no" >Accept</label>
										<input type="radio" id= "reject" value="Reject" name="status" onclick="enable(this.value)" class="input_field validate[required]"/>
										<label for = "form2_yes" >Reject</label>
										</td>
										<td></td>
								</tr>
								<tr id="reasonRow" style="display:none">
									  <td align="right">Reason<span class="mandatory">*</span></td>
									  <td> <textarea id="recievedComments" name="recievedComments" class="input_field validate[required]" rows="3" cols="17" ></textarea></td> 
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
						</table>
					</td>
				</table>
				<br><br><br>
				<table width="100%">
					<tr>
						<th class="tblFooters" align="right" colSpan="4">
						&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
						<input type="submit" name="save" id="save" value="Save" onClick="set('saveReceivedSetsFromCSSD');">
						<!-- <input id="reset" type="reset" onclick="$('#saveForm').validationEngine('hideAll');" value="Reset" name="reset"> -->
						<input type="hidden" id="dispatch" name="dispatch" />
						<input type="hidden" name="requestId" id="requestId"/>
						</th>
					</tr>
				</table>
			</form>	
		</div>
	</body>