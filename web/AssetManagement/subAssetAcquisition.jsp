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
<%@ page import="com.cgsl.neura.bean.SubAssetAcquisitionTbl" %>
<% Utility util = Utility.getInstance();
HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<IndentIssueItemTbl> issueItemList = null;
	ArrayList<IndentItemTbl> itemList = null;
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
 %>
 

<jsp:useBean id="form" class="com.cgsl.neura.bean.SubAssetAcquisitionTbl" scope="page" />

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
   
   	function getAssetNameList(ccName,companyCodeId) {
		 fieldName 			= 	ccName;
		var dept			=	companyCodeId;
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
		function getSubAssetNameList(ccName,assetName) {
			
			 fieldName 			= 	ccName;
			var asetDesc	    =	assetName;
			var dept        =   document.getElementById("compayCode").value;
			//alert(""+asetDesc);
			//alert("dept"+dept);
	     	xmlHttp				=	GetXmlHttpObject();
			if (xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				if( dept!="")
				{
					var url        =   "ajaxAction.do?dispatch=getSubAssetIdAndDesc&companyCodeId="+dept+'&asetDesc='+asetDesc;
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
					if(stateValue!="" && stateValue == items[i+1]){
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
			            title:    'Aset', 
			            message:  'No Sub asset name', 
			            timeout:   3000 
			        });
			}
			//jQuery.unblockUI();
		}
	}
     function loadValues() {
    	<%if(request.getAttribute("formBean")!=null){
			
			form =(SubAssetAcquisitionTbl)request.getAttribute("formBean");
			
			%>
			<%if(form.getSubAssetAcquisitionId()!=null ){%>
			$("#subAssetAcquisitionId").val('<%=form.getSubAssetAcquisitionId()%>');
			<%	}%>
			<%if(form.getAmount()!=null ){%>
						$("#amount").val('<%=form.getAmount()%>').attr('readonly',true);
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
					//	getAssetNameList('assetName','<%=form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()%>');
						$("select[name='assetName'] option[value='<%=form.getAssetManagementTbl().getAssetManagementId()%>']").attr("selected", true);
					//	getSubAssetNameList('subAssetName','<%=form.getAssetManagementTbl().getAssetManagementId()%>');
						$("select[name='subAssetName'] option[value='<%=form.getSubAssetManagementTbl().getSubAssetManagementId()%>']").attr("selected", true);
				<%	}else{%>
						$("select[name='compayCode'] option[value='']").attr("selected", false);
				<%	}%>
				
			<%	if(form.getMasterAssetPartyNameTbl()!=null){%>
						$("select[name='partyName'] option[value='<%=form.getMasterAssetPartyNameTbl().getAssetPartyId()%>']").attr("selected", true);
						
				<%	}else{%>
						$("select[name='partyName'] option[value='']").attr("selected", false);
				<%	}%>
			
				
			
		<%}%>
			}
		
				$(document).ready(function() {
					//alert();
					// binds form submission and fields to the validation engine
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%		if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Sub Asset Acquisition', 
				            message:  '<%=status%>', 
				            timeout:   2000 
				        });
			<%		}	%>		
					loadValues(); 
				});
				
			
				 <%
					TokenProcessor tp		=	TokenProcessor.getInstance();
					tp.saveToken(request);
				%>
			
			function set(target){
			  //	alert("Welcome...");
				document.saveForm.dispatch.value=target;
			}
			
		
			
			
		
	
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3> Sub Asset History</h3>     
				</div>
				<form name="saveForm"  id="saveForm" action="createSubAssetMasterAction.do" method="post">
					<table width="100%" border="0">
						
						<tr>
							<td width="50%" align="right"> Company Code<span class="mandatory">*</span></td>
							<td>
								<select name="compayCode" id="compayCode" class="input_field_mdropdown validate[required]" onchange="getAssetNameList('assetName',this.value)" >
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
								<select name="partyName" id="partyName"  class="input_field_mdropdown validate[required]" >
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
								<select name="assetName" id="assetName" class="input_field_mdropdown validate[required]" onchange="getSubAssetNameList('subAssetName',this.value)" >
									<option value="">Select</option>
								<%	try {
									Hashtable ht=  (Hashtable) application.getAttribute("assetList");
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer id=0; String desc="";Integer assetManagementId = 0;											
									if(form!=null && form.getAssetManagementTbl()!=null && form.getAssetManagementTbl().getAssetManagementId()!= null) {
										assetManagementId	=	form.getAssetManagementTbl().getAssetManagementId(); 
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(assetManagementId.equals(id)) {  %>		
												<option value="<%=id%>" selected> <%=desc%></option>
		<%									} else {     %>
												<option value="<%=id%>" > <%=desc%></option>
		<%									}
										 } 
									}
								} catch(Exception ex) {
									ex.printStackTrace();
								}	%>
									
								</select>
							</td>			
						</tr>
							<tr>
							<td width="50%" align="right">Sub Asset Name<span class="mandatory">*</span></td>
							<td>
								<select name="subAssetName" id="subAssetName" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
										<%	try {
									Hashtable ht=  (Hashtable) application.getAttribute("subAssetList");
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer id=0; String desc="";Integer subAssetManagementId = 0;											
									if(form!=null && form.getSubAssetManagementTbl()!=null && form.getSubAssetManagementTbl().getSubAssetManagementId()!= null) {
										subAssetManagementId	=	form.getSubAssetManagementTbl().getSubAssetManagementId(); 
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(subAssetManagementId.equals(id)) {  %>		
												<option value="<%=id%>" selected> <%=desc%></option>
		<%									} else {     %>
												<option value="<%=id%>" > <%=desc%></option>
		<%									}
										 } 
									}
								} catch(Exception ex) {
									ex.printStackTrace();
								}	%>
									
								</select>
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right" >Amount<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="amount" name="amount" class="input_field_medium validate[custom[onlyNumbers],required]" value=""/>
							
							</td>		
						</tr>
						<tr>
							<td align="right" >Document Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="documentDate" name="documentDate" class="input_field_medium validate[required] datepicker" value=""/>
							
							</td>
							<td align="left" >Posting Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="postingDate" name="postingDate" class="input_field_medium validate[required] datepicker" value=""/>
							
							</td>		
						</tr>
												<tr>
							<td align="right" >Sub Asset End Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="expiryDate" name="expiryDate" class="input_field_medium validate[required] datepicker" value=""/>
							</td>
						</tr>
					</table>
					<table width="100%">
						<tr>
							<th class="tblFooters" align="right"  colSpan="5">
						   
							       <%if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<!-- <input type="button" value="View History" onclick="viewHistory()">-->
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateSubAssetAcquisition')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					       <%	}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveCreateSubAssetAcquisition');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					        <% 			}  	%>
									
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="subAssetAcquisitionId" id="subAssetAcquisitionId"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>
