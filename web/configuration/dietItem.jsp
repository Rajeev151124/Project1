<%@page import="com.cgsl.neura.bean.MasterItemDietTbl"%>
<%@page import="com.cgsl.neura.bean.MasterDietGrpTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterItemDietTbl" scope="page" />
<jsp:useBean id="form1" class="com.cgsl.neura.bean.MasterDietConfTbl" scope="page" />
<% Utility util = Utility.getInstance();%>
	<head>
	<style>
	
	 .pointerEvents{
                pointer-events:none !important;
                }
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
									$('.addPointerEvents').addClass('pointerEvents');
					                setTimeout(function () {
					$('.addPointerEvents').removeClass('pointerEvents');
					}, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			
			 function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MasterItemDietTbl)request.getAttribute("formBean");
						}if(form.getItemDietId()!= null) { %>
							$("#itemDietId").val('<%=form.getItemDietId()%>');
				<%		}
						if(form.getItemCode()!= null) { %>
							$("#itemCode").val('<%=form.getItemCode()%>');
				<%		} if(form.getItemDesc()!= null) { %>	
							$("#itemDesc").val('<%=form.getItemDesc()%>');
				<%		} if(form.getMasterDietGroupTbl()!= null) { %>	
							 $("select[name='dietGroup'] option[value='<%=form.getMasterDietGroupTbl().getDietGrpId()%>']").attr("selected", true);
				<%		}  if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("itemCode").readOnly= 	true;
								$("#itemDietId").val('<%=form.getItemDietId()%>');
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
			            title:    'Diet Items', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
				
				$('#itemDesc').on('keypress', function (e) {
				    var ingnore_key_codes = [34, 39,92,124,126,60,62];
				    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
				        e.preventDefault();
				        //$(".error").html("only valid characters are allowed").show();
				    } else {
				       // $(".error").hide();
						}
					});
			});
			
			function filterInput(input) {
			    // Remove special characters and enforce uppercase
			    input.value = input.value.replace(/[^a-zA-Z0-9]/g, '');
			}

		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Diet Item</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="createDIETItemsAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="25%" align="right">Item Code<span class="mandatory">*</span></td>
				<td align="left"><input type="text" id="itemCode" name="itemCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4]]" maxlength="4" oninput="filterInput(this)"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="itemDesc" name="itemDesc" style="text-transform:uppercase" class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">Food Group<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dietGroup" id="dietGroup" class="input_field_mdropdown validate[required]">	
									<option  value="">Select</option>
									<% try{
											Hashtable ht	=	util.getFoodGroup();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int foodId=0;
											 if(form1.getMasterItemDietTbl() != null) {
												 foodId		=	form1.getMasterItemDietTbl().getMasterDietGroupTbl().getDietGrpId(); 
											}
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id==foodId){ %>
												<option selected="true" value="<%=id%>" > <%=desc%></option>
											<%  	}	else {  %>
												   <option value="<%=id%>" > <%=desc.toUpperCase()%></option>
											 <%     }	
											} 
										}catch(Exception ex){ex.printStackTrace();} %>
								</select>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<%			if(request.getAttribute("buttonText") != null) {	
												if(request.getAttribute("buttonText").equals("update")) {	%>
													<input type="submit" id="update" name="update" class="addPointerEvents" value="Update" onclick="set('updateItem')" />
													<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
								<%				}
											} else {	%>
												<input type="submit" id="save" name="save" class="addPointerEvents" value="Save" onclick="set('saveItem');" />
												<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
								<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="itemDietId" name="itemDietId" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>