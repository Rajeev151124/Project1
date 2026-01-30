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
<%@ page import="com.cgsl.neura.bean.AssetAcquisitionTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.AssetAcquisitionTbl" scope="page" />
<% Utility util = Utility.getInstance();
HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<IndentIssueItemTbl> issueItemList = null;
	ArrayList<IndentItemTbl> itemList = null;	
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
 %>

    <head>	
    	 <script type="text/javaScript" src="js/ajax.js"></script>
        <script type="text/javascript" src="js/validations.js"></script>    
		<script src="autocompleteManager/cgslJquery.js"></script> 		
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>		
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script language ="JavaScript" SRC="js/timepicker.js"></script>
        <script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script>

$(function() {
				$('#documentDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#postingDate').datepicker({
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#expiryDate').datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			});
		
				$(document).ready(function() {
					// binds form submission and fields to the validation engine
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%		if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Asset Acquisition', 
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
			  //	alert("Welcome...");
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
		function getAssetNameList(ccName,companyCodeId) {
			//alert(companyCodeId);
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
	var test = $('#test').val();		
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
					//alert(test+"---"+items[i+1]+"----"+items[i]);
					if(test!="" && test == items[i]){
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
	function resetFun(){
		document.getElementById('compayCode').value='';
		document.getElementById('partyName').value='';
		document.getElementById('documentDate').value='';
		document.getElementById('postingDate').value='';
		document.getElementById('expiryDate').value='';
		document.getElementById('assetName').value='';
		
	}
	window.onload = function() {
			loadValues();
		}
		function loadValues(){
			
			<%if(request.getAttribute("Bean")!=null){
			
			form =(AssetAcquisitionTbl)request.getAttribute("Bean");
			
			%>
			<%if(form.getAssetAcquisitionId()!=null ){%>
			$("#assetAcquisitionId").val('<%=form.getAssetAcquisitionId()%>');
			<%	}%>
			<%if(form.getAmount()!=null ){%>
						$("#amount").val('<%=form.getAmount()%>');
			<%	}%>
			<%if(form.getDocumentDate()!=null ){%>
						$("#documentDate").val('<%=sdf.format(form.getDocumentDate())%>');
			<%	}%>
			<%if(form.getPostingDate()!=null ){%>
						$("#postingDate").val('<%=sdf.format(form.getPostingDate())%>');
			<%	}%>
			<%if(form.getExpiryDate()!=null ){%>
						$("#expiryDate").val('<%=sdf.format(form.getExpiryDate())%>');
			<%	}%>
			<%	if(form.getMasterAssetCompanyCodeTbl()!=null){%>
						$("select[name='compayCode'] option[value='<%=form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()%>']").attr("selected", true);
						getAssetNameList('assetName','<%=form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()%>');
						
				<%	}else{%>
						$("select[name='compayCode'] option[value='']").attr("selected", false);
				<%	}%>
				
			<%	if(form.getMasterAssetPartyNameTbl()!=null){%>
						$("select[name='partyName'] option[value='<%=form.getMasterAssetPartyNameTbl().getAssetPartyId()%>']").attr("selected", true);
						
				<%	}else{%>
						$("select[name='partyName'] option[value='']").attr("selected", false);
				<%	}%>
			<%	if(form.getAssetAcquisitionDesc()!=null){%>
				document.getElementById('test').value='<%=form.getAssetAcquisitionDesc()%>';
						
				<%	}%>
						
				
			
		<%}%>
		}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Asset Acquistion</h3> 
				</div>
				<form name="saveForm"  id="saveForm" action="createAssetMasterAction.do" method="post">
					<table width="100%" border="0">
						
						<tr>
							<td width="50%" align="right"> Company Code<span class="mandatory">*</span></td>
							<td>
								<select name="compayCode" id="compayCode"   class="input_field_mdropdown validate[required]" onchange="getAssetNameList('assetName',this.value)" >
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
							<td width="50%" align="right">Vendor Name<span class="mandatory">*</span></td>
							<td>
								<select name="partyName" id="partyName" class="input_field_mdropdown validate[required]"  >
									<option value="">Select</option>
									<% try {	    
											Hashtable ht		= 	util.getPartyNAme();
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
								<select name="assetName" id="assetName" class="input_field_mdropdown validate[required]"  >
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
												}%>
												<option value="<%=id%>" > <%=desc%></option>
							<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
									
								</select>
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right" >Amount<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="amount" name="amount" class="input_field_medium validate[required]" value=""/>
							
							</td>		
						</tr>
						<tr>
							<td align="right" >Document Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="documentDate" name="documentDate" class="input_field_medium datepicker validate[required]" value=""/>
							
							</td>
							<td align="left" >Posting Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="postingDate" name="postingDate" class="input_field_medium datepicker  validate[required]" value=""/>
							
							</td>		
						</tr>
												<tr>
							<td align="right" >Asset End Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="expiryDate" name="expiryDate" class="input_field_medium datepicker  validate[required]" value=""/>
							</td>
						</tr>
					</table>
					<table width="100%">
						<tr>
							<th class="tblFooters" align="right"  colSpan="5">
						    <%if(request.getAttribute("buttonText")!=null){%>
								<input type="submit" value="Update" onClick="set('update');" /> 
									<input type="button" id="reset" name="reset" value="Reset" onClick="loadValues();"/>
										
							<%	} else {%>  
								<input type="submit" value="Save" onclick="set('saveAssetAquisition');" /> 
								<input type="reset" id="reset" name="reset" value="Reset" />
							<% 	} 	%>
									
									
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
								<input type="hidden" name="test" id="test"/>
								<input type="hidden" name="assetAcquisitionId" id="assetAcquisitionId" /> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>
