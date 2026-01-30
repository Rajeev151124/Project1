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
<%@ page import="com.cgsl.neura.bean.SubAssetManagementTbl"%>
<%@ page import="com.cgsl.neura.bean.AssetManagementTbl"%>
<%@ page import="com.cgsl.neura.bean.AssetTransferTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterAssetLocationTbl"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.AssetTransferTbl" scope="page" />
<% Utility util = Utility.getInstance();
HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<IndentIssueItemTbl> issueItemList = null;
	ArrayList<IndentItemTbl> itemList = null;	
 %>

    <head>	
    	<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script>
		<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>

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
					loadValues();
				});
				
				function loadValues(){
					<%		if(request.getAttribute("Bean")!=null){
									bean =(AssetTransferTbl)request.getAttribute("Bean");%>
									$("#amount").val('<%=bean.getAmount()%>');
									$("#assetTransferId").val('<%=bean.getAssetTransferId()%>');
								<%	if(bean.getMasterAssetCompanyCodeTbl()!=null && bean.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()!=null){ %>
										
										document.getElementById("compayCode").value='<%=bean.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()%>'; 
										getAssetNameList('assetName',<%=bean.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()%>);
										document.getElementById("assetName").value='<%=bean.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()%>'; 
					            <%  }else{ %>
							            document.getElementById("compayCode").value='';
					            <%  }if(bean.getMasterAssetClassTbl()!=null && bean.getMasterAssetClassTbl().getAssetClassDesc()!=null){ %>
										document.getElementById("assetClass").value='<%=bean.getMasterAssetClassTbl().getAssetClassId()%>';  
					            <%  }else{ %>
							            document.getElementById("assetClass").value='';
					            <%  } %>
					            <%	if(bean.getSenderLocationId()!=null && bean.getSenderLocationId().getAssetLocationId()!=null){ %>
										document.getElementById("senderLocation").value='<%=bean.getSenderLocationId().getAssetLocationId()%>'; 
					            <%  }else{ %>
							            document.getElementById("senderLocation").value='';
					            <%  }if(bean.getAmount()!=null){ %> 
					            		document.getElementById("amount").value='<%=bean.getAmount()%>'; 
					            <% } else{  %>
					            	document.getElementById("amount").value='';
					            
					            <% }if(bean.getAssetManagementDesc()!=null){%>
								document.getElementById('assetNameTemp').value='<%=bean.getAssetManagementDesc()%>';
								
								<%	} else{  %>
				            	document.getElementById("assetNameTemp").value='';
					            
				            <% }if(bean.getReceiveLocationId()!=null && bean.getReceiveLocationId().getAssetLocationId()!=null){ %>
								document.getElementById("receivingLocation").value='<%=bean.getReceiveLocationId().getAssetLocationId()%>'; 
								<% } else{ %>
								document.getElementById("receivingLocation").value='';
					<%} }%>
						}
		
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
		function set(target){
			  //	alert("Welcome...");
				document.saveForm.dispatch.value=target;
			}
			
	
		function getAssetNameList(ccName,companyCodeId) {
		//	alert(companyCodeId);
		fieldName 			= 	ccName;
		var dept			=	companyCodeId;
     //alert(dept);
		//var episodeType		=	document.getElementById("episodeType").value;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			if( dept!="")
			{
				var url        =   "ajaxAction.do?dispatch=getAssetIdAndDesc&companyCodeId="+dept;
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
		var temp=$('#assetNameTemp').val();
		//alert("temp "+temp);
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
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
					//alert( items[i+1]+"items "+temp);
					if(temp!="" && temp == items[i]){
						//alert("Divya "+temp);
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
		
			function resetValues() {
				document.getElementById('assetClass').value="";
				document.getElementById('compayCode').value="";
				document.getElementById('assetName').value="";
				document.getElementById('senderLocation').value="";
				document.getElementById('receivingLocation').value="";
				document.getElementById('amount').value="";
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3 id="titletxt1" >Create Asset Transfer</h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="createAssetTransferAction.do" method="post">
					<table width="100%" border="0">
					<tr>
							<td width="50%" align="right"> Company Code<span class="mandatory">*</span></td>
							<td>
								<select name="compayCode" id="compayCode" class="input_field_mdropdown validate[required]" onchange="getAssetNameList('assetName',this.value)">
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
						<tr>
							<td width="50%" align="right"> Asset Class<span class="mandatory">*</span></td>
							<td>
								<select name="assetClass" id="assetClass" class="input_field_mdropdown validate[required]" >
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
							<td width="50%" align="right">Asset Name<span class="mandatory">*</span></td>
							<td>
								<select name="assetName" id="assetName"  class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<% try {	    
											Hashtable ht		= 	util.getAssetIdAndDesc(0);
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											String  id			=   "";
											String desc			=	"";
											for(int i=0;i<listOfIds.size();i++) {
												id 				= listOfIds.get(i).toString();
												if(desc!=null && !desc.equals("")){
												desc 			= 	ht.get(id).toString();
												} %>
												<option value="<%=id%>" > <%=desc%></option>
							<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
									
								</select>
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right">Sender Location<span class="mandatory">*</span></td>
							<td>
								<select name="senderLocation" id="senderLocation" class="input_field_mdropdown validate[required]">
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
						
						<tr id="materialRow">
							<td width="50%" align="right" >Amount<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="amount" name="amount" class="input_field_medium validate[required]" value=""/>
							
							</td>
						</tr>
						<tr>
							<td width="50%" align="right">Receiving Location<span class="mandatory">*</span></td>
							<td>
								<select name="receivingLocation" id="receivingLocation" class="input_field_mdropdown validate[required]">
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
						   <%	if(request.getAttribute("buttonText")!=null){%>
						   		
									<input name="update" type="submit" id="update" value="update"  onclick="set('saveUpdateAssetTransfer')"/>
							<%	}else{%>
									<input name="save" type="submit" id="save" value="Save"  onclick="set('saveUpdateAssetTransfer')"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="resetValues()"/>
							<%	}%>
						   
									<!-- <input name="save" type="submit" id="save" value="Save"  onclick="set('saveAssetAquisition')"/> -->
									<!--<input name="reset" type="button" id="reset" value="reset" /> -->
									
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="assetNameTemp" id="assetNameTemp"/>
								<input type="hidden" name="assetTransferId" id="assetTransferId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>
