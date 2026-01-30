<%@page import="com.cgsl.neura.bean.MasterItemTbl"%>
<%@page import="com.cgsl.neura.bean.MasterSetTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>

<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterItemTbl" scope="page" />
<jsp:useBean id="setBean" class="com.cgsl.neura.bean.MasterSetTbl" scope="page" />
	<head>
		<style>
		html, body {
		overflow-y: auto;
		}
	</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			function viewHistory() {
				var value=document.getElementById('ItemCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Item Code ID&id='+value+'&tbl=master_item_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			$(function () {
				$("#add").click(function() {
					if(document.getElementById("setId").value==""){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Item', 
							message:  "Please Select Set", 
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
													"sAjaxSource": "requestCssdAction.do?dispatch=searchCssdMaterials&setId="+setId,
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
			
			
			
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MasterItemTbl)request.getAttribute("formBean");
						} 
						if(form.getItemCode() != null) { %>
							$("#itemCode").val('<%=form.getItemCode()%>');
				<%		} if(form.getItemDesc() != null) { %>	
							var descItem = "<%=form.getItemDesc()%>".replace(/'/g, "\'"); 
							$("#itemDesc").val(descItem);
				<%		} if(form.getReferenceNo()!= null) { %>	
							$("#referenceNo").val('<%=form.getReferenceNo()%>');
				<%		} if(form.getQuantity() != null) { %>	
							$("#quantity").val('<%=form.getQuantity()%>');
				<%		}if(form.getMasterSetTbl()!= null) { %>	
							$("#setId option[value='<%=form.getMasterSetTbl().getSetId()%>']").attr("selected", true);
							$("#setId option[value!='<%=form.getMasterSetTbl().getSetId()%>']").attr("disabled","disabled");
			<%			} if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								$("#itemId").val('<%=form.getItemId()%>');
								document.getElementById("itemCode").readOnly= 	true;
				<%			}
						} %>
					}
					
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Set Materials', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();

$('#itemDesc').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
$('#referenceNo').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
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
$("#update").click(function(){
	document.getElementById("update").style.pointerEvents = "none";
						 setTimeout(function () {          
                         document.getElementById("update").style.pointerEvents = "unset";
						}, 2000);
});

			});
function chkQty1(){
				var quant	=	document.getElementById("quantity").value;
				if(quant<=0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Cssd Miscellaneous', 
						message:  'Quantity should not be zero ', 
						timeout:   2000 
					});
					document.getElementById("quantity").value='';
					return false;
				}
				else
				{
					document.getElementById("save").disabled=false;
				}
					
			}
			//Added by srikar for reset button issues
			function refresh(){
				window.location.reload();
			    return false;
			}
         //End here
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Items</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveItemAction.do" method="post">			
					<table width="100%">	
						<tr>
								<td align="right" >Set<span class="mandatory">*</span></td>
								<td ><select id="setId" name="setId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
				
				<% 					try {
										Hashtable ht		= 	util.getSetList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
									</select>
								
								<input type="button" name="add" id="add" value="Fetch"></td>
							</tr> 							
						<tr style="display:none">
							<td width="50%" align="right">Item Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="itemCode" name="itemCode" style="text-transform:uppercase" class="input_field_medium validate[required]" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="itemDesc" name="itemDesc" style="text-transform:uppercase" class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">Reference No.</td>
							<td align="left"><input type="text" id="referenceNo" name="referenceNo" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">Quantity<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="quantity" name="quantity" class="input_field_medium validate[required,custom[integer]]" maxlength="4" oninput="this.value = this.value.replace(/[^0-9]/g, '')" Onblur="chkQty1();"/></td>
						</tr>
						
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<!--<input type="button" value="View History" onclick="viewHistory()">-->
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="itemId" name="itemId" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
						<tr height="380">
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
					</table>
				</form>
			</div>
		</div>
	</body>