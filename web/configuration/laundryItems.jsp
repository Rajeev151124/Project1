<%@page import="com.cgsl.neura.bean.MasterLaundryItemTbl"%>
<%@page import="com.cgsl.neura.bean.MasterLaundrySetTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>

<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterLaundryItemTbl" scope="page" />

	<head>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
	/* 		function viewHistory() {
				var value=document.getElementById('ItemCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Item Code ID&id='+value+'&tbl=master_item_tbl','127','width=500,height=300');
				targetWin.focus();
			}
 */			
 		function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
 							form 	=	(MasterLaundryItemTbl)request.getAttribute("formBean");
 						}
						if(form.getMasterLaundrySetTbl() !=null){%>
							$("#setId option[value='<%=form.getMasterLaundrySetTbl().getSetId()%>']").attr("selected", true);
							$("#setId option[value!='<%=form.getMasterLaundrySetTbl().getSetId()%>']").attr("disabled","disabled");
				<%	}
						if(form.getItemCode() != null) { %>
							$("#itemCode").val('<%=form.getItemCode()%>');
				<%		} if(form.getItemDesc() != null) { %>	
							$("#itemDesc").val('<%=form.getItemDesc()%>');
				<%		}  if(form.getQuantity() != null) { %>	
							$("#quantity").val('<%=form.getQuantity()%>');
				<%		} if(request.getAttribute("buttonText") != null) {	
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
			            title:    'Laundry Materials', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
			});
         function checkQuote() {
                    if(event.keyCode == 34) {//double quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if(event.keyCode == 39) {//single quotes
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 92) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 96) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 124) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 126) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 60) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 62) {
                    event.keyCode = 0;
                    return false;
                    }
                }
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Items</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveLaundryItemAction.do" method="post">			
					<table width="100%">	
							<tr>
								<td align="right" >Set<span class="mandatory">*</span></td>
								<td ><select id="setId" name="setId"class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
				
				<% 					try {
										Hashtable ht		= 	util.getLaundrySetList();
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
								</td>
							</tr> 							
				
							<tr >
							<td width="50%" align="right">Item Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="itemCode" name="itemCode" style="text-transform: uppercase;" class="input_field_medium validate[required]" onkeypress="return checkQuote();" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="itemDesc" name="itemDesc" style="text-transform: uppercase;" onkeypress="return checkQuote();" class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						
						<tr>
							<td align="right">Quantity<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="quantity" name="quantity" class="input_field_medium validate[required,custom[onlyNumbers]]" maxlength="4"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="itemId" name="itemId" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>