<%@page import="com.cgsl.neura.bean.AssetManagementTbl"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.text.DateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.IndentIssueItemTbl"%>
<%@ page import="com.cgsl.neura.bean.IndentItemTbl"%>
<%@page import="com.cgsl.neura.login.StringEncrypter"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.AssetManagementTbl" scope="page" />
<% Utility util = Utility.getInstance();
HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<IndentIssueItemTbl> issueItemList = null;
	ArrayList<IndentItemTbl> itemList = null;
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	
 %>
    <head>	
    	<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script>
				$(document).ready(function() {
					// binds form submission and fields to the validation engine
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%		if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Asset Mangement', 
				            message:  '<%=status%>', 
				            timeout:   2000 
				        });
			<%		}	%>		
					
				});
			function GetValueFromChild(myValue){
				document.getElementById('patientId').value=myValue;
				document.getElementById('patientId').focus(); 
			}
			function set(target){
				//alert("Welcome...");
				document.saveForm.dispatch.value=target;
			}
			function Timer(){
			  document.getElementById("toStoreClearButton").click();
			}
		function getQuantOnHand(materialId,iteration){
			$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForStoS&material="+materialId+"&store="+document.getElementById("fromStore").value,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								document.getElementById("quantitiOnHand"+iteration).value=data.quant;
							});
						}else{
							document.getElementById("quantitiOnHand"+iteration).value="0";
						}
					}
				});
		}
		function checkCondition(i){
			document.getElementById("reqdQuant"+i).setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
			var req= document.getElementById('reqdQuant'+i).value;
				if(req==0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Save Indent', 
						message:  'Ordered Quantity should not be zero or empty ', 
						timeout:   2000 
					});
					document.getElementById('reqdQuant'+i).value = "";
					return false;
				}
		}
			function allCheckBox(){
			  var matTblLength = document.getElementById("matTblLength").value;
			  for(var i=1;i<=matTblLength;i++){
			    if(document.getElementById("checkboxall").checked){
			        document.getElementById("check"+i).checked=true;
					calculateCheckedRowCount(i);
				 }else{ 
				    document.getElementById("check"+i).checked=false;
					calculateCheckedRowCount(i);
				 }
			  }
			}
			function enable(val){
				if(val=='Reject'){
					document.getElementById('rejectedReasonLbl').style.display = "table-row";
					//document.getElementById("accept").checked = false;
				}else{
					document.getElementById('rejectedReasonLbl').style.display = "none";
					document.getElementById("reject").checked = false;
				}
			}
			function setReject(target){
				document.saveForm.dispatch.value=target;		
				$('#saveForm').trigger('submit');
			
			}
			function setDisApprove(target){
				$('#disapproveReason').removeClass("validate[optional]");
				$('#disapproveReason').addClass("validate[required]");
				document.saveForm.dispatch.value=target;		
				$('#saveForm').trigger('submit');
			
			}
			window.onload=function(){
				loadValues();
			}
			function loadValues(){
				<% 	
					if(request.getAttribute("formBean")!=null){
						form 	=	( AssetManagementTbl )request.getAttribute("formBean");%>
				<%		} if(form.getAssetManagementId()!=null){%>
						document.getElementById("assetManagementId").value='<%=form.getAssetManagementId()%>';		
				<%		if(form.getMasterAssetClassTbl().getAssetClassId()!=null){%>
							$("select[name='assetClass'] option[value='<%=form.getMasterAssetClassTbl().getAssetClassId() %>']").attr("selected", true);
				<%		} if(form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId() != null) { %>
							$("select[name='compayCode'] option[value='<%=form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId() %>']").attr("selected", true);
				<%		} if(form.getAssetManagementDesc()!=null){%>
							document.getElementById("description").value='<%=form.getAssetManagementDesc()%>';
				<%		} if(form.getMasterdepreciationtbl().getDepreciationid()!=null){%>
				            $("select[name='assetdepreciation'] option[value='<%=form.getMasterdepreciationtbl().getDepreciationid() %>']").attr("selected", true);
				<%		} if(form.getMasterAssetLocationTbl().getAssetLocationId()!=null){%>
							$("select[name='location'] option[value='<%=form.getMasterAssetLocationTbl().getAssetLocationId() %>']").attr("selected", true);
				<%		}
					} 
					if(request.getAttribute("buttonText")!= null) {
						if(request.getAttribute("buttonText").equals("update")) { %>
							document.getElementById("save").disabled		= true;
							document.getElementById("update").disabled		= false;
				<%		}
					}	%>
				}
		
			function resetValues() {
				document.getElementById('assetClass').value="";
				document.getElementById('compayCode').value="";
				document.getElementById('description').value="";
				document.getElementById('location').value="";
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3 > Create Asset Master </h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="createAssetMasterAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="50%" align="right"> Asset Class<span class="mandatory">*</span></td>
							<td>
								<select name="assetClass" id="assetClass" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
									<% try {	    
											Hashtable ht		= 	util.getAssetClass();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											String  id			=   "";
											String desc			=	"";
											for(int i=0;i<listOfIds.size();i++) {
												id 				= listOfIds.get(i).toString();
												desc 			= 	ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
							<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
									
								</select>
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right"> Company Code<span class="mandatory">*</span></td>
							<td>
								<select name="compayCode" id="compayCode" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
								 <% try {	    
												Hashtable ht		= 	util.getCompayCode();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String   id			=	"";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
													id 				= 	listOfIds.get(i).toString();
													desc 			= 	ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc%></option>
								<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
								</select>
							</td>			
						</tr>
						
						<tr id="materialRow">
							<td width="50%" align="right" >Asset Name<span class="mandatory">*</span></td>

							<td>
								<input type="text" id="description" name="description" class="input_field_mdropdown validate[required]" value=""/>
							
							</td>
						</tr>
						<tr>
						<td width="50%" align="right" >Asset Depreciation<span class="mandatory">*</span></td>
						<td>
							<select name="assetdepreciation" id="assetdepreciation" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
								 <% try {	    
												Hashtable ht		= 	util.getassetdepreciation();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String   id			=	"";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
													id 				= 	listOfIds.get(i).toString();
													desc 			= 	ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc%></option>
								<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
								</select>
						</td>
						</tr>
						<tr>
							<td width="50%" align="right"> Location<span class="mandatory">*</span></td>
							
							<td>
								<select name="location" id="location" class="input_field_mdropdown validate[required]">
								
									<option value="">Select</option>
									<% try {	    
											Hashtable ht		= 	util.getLocation();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											String  id			=   "";
											String desc			=	"";
											for(int i=0;i<listOfIds.size();i++) {
												id 				= listOfIds.get(i).toString();
												desc 			= 	ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
							<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
									
								</select>
							</td>			
						</tr>
						
					</table>
					<table width="100%">
						<tr>
							<th class="tblFooters" align="right"  colSpan="5">
						   
									
								<%	if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateAssetMaster')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues()"/>
								<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveCreateAssetMaster');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="resetValues()"/>
								<% 			}  	%>
									
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="indentissueHeaderId" id="indentissueHeaderId"/>
								<input type="hidden" name="indentHeaderId" id="indentHeaderId"/>
								<input type="hidden" name="indentIssueItemId" id="indentIssueItemId"/>
								<input type="hidden" name="indentItemId" id="indentItemId"/>
								<input type="hidden" name="issuedQuant" id="issuedQuant"/>
								<input type="hidden" name="reqdQuant" id="reqdQuant"/>
								<input type="hidden" name="plant" id="plant"/>
								<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
								<input type="hidden" name="minqty" id="minqty"/>
								<input type="hidden" name="assetManagementId" id="assetManagementId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY%>" value='<%=session.getAttribute("org.apache.struts.action.TOKEN")%>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>
