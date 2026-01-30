<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterItemCreationTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>

<%@ page import="com.cgsl.neura.canteenManagement.ItemCreationDAO"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterItemCreationTbl" scope="page" />

	<head>
		<script>
			function set(target){
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
		<% 
		ItemCreationDAO dao=new ItemCreationDAO();
		  Integer cst=dao.fetchItemCode();
		  // Long cno=0l;
	      // cno=cst+1;  
			   %>
			
			    $(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'item Creation', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
				loadValues();
			});
		
					 function loadValues() {
				
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MasterItemCreationTbl)request.getAttribute("formBean");
				  	}else {  %>
							getItemCode();
				<%		}	if(form.getItemId()!= null) { %>
							$("#itemId").val('<%=form.getItemId()%>');
				<%		}if(form.getItemCode()!= null) { %>
							$("#itemCode").val('<%=form.getItemCode()%>');
				<%		} if(form.getItemDesc()!= null) { %>	
							$("#itemDesc").val('<%=form.getItemDesc()%>');
				<%		}if(form.getHsnCode()!= null) { %>
							$("#hsnCode").val('<%=form.getHsnCode()%>');
				<%		}if(form.getMasterProductCategoryTbl()!=null){ %>
							document.getElementById("productCategoryId").value		=	'<%=form.getMasterProductCategoryTbl().getProductCategoryId()%>';
				<%		} if(form.getMasterUnitTbl()!=null){ %>
							document.getElementById("unitId").value		=	'<%=form.getMasterUnitTbl().getUnitId()%>';
				<%		}if(form.getPrice()!= null) { %>
							$("#price").val('<%=form.getPrice()%>');
				<%		}if(form.getCgstAmt()!= null) { %>
							$("#cgstAmt").val(<%=form.getCgstAmt()%>);
				<%		} if(form.getSgstAmt()!= null) { %>
							$("#sgstAmt").val(<%=form.getSgstAmt()%>);
				<%		}if(form.getIsActive()!=null && form.getIsActive()==1){%> 
	                     document.getElementById("isActive").checked = true;
	            <%      }else{%>
		               	document.getElementById("isActive").checked = false;
               <%       } if(form.getIsFavorite()!=null && form.getIsFavorite()==1){%> 
					      document.getElementById("isFavourite").checked = true; 
			   <%       }else{%>
					        document.getElementById("isFavourite").checked = false;
			   <%       } if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
		                    document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
	                      <%    }  else{ %>
							document.getElementById("genBy").value='';
                <%     } if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("itemCode").readOnly= 	true;
								document.getElementById("itemCode").readOnly	= 	true;
								$("#itemId").val('<%=form.getItemId()%>');
				<%	}
				}if(form.getGeneratedDateTime()!=null && !form.getGeneratedDateTime().equals("")){ %>
	                    document.getElementById("genDateTime").value= '<%=form.getGeneratedDateTime()%>';
          <%    }  else{ %>
						document.getElementById("genDateTime").value='';
            <%  }  %>
			} 
			/* function getItemCode()  {	
				var jqxhr = $.post("saveItemCreationAction.do?dispatch=getItemCode", {success: function (data){} })
					.done(function(responseText) { 
						if(responseText !="null" && responseText !="") {						
								$("#itemCode").val(responseText);	
								return false;	
							}
						});
				} */
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Item Creation</h3>   
				</div>
				<form  id="saveForm" name="saveForm" action="saveItemCreationAction.do" method="post">		
					<table width="100%">
					      <tr>
							<td align="right">Item Code</td>
							<td align="left"><input type="text" id="itemCode" name="itemCode"  value="<%=cst%>" class="input_field_medium validate[required]" maxlength="4" readonly /></td>
						</tr>
						<tr>
							<td align="right">Item Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="itemDesc" name="itemDesc" class="input_field_medium validate[required,custom[onlyLetterSp]]" maxlength="20"/></td>
						   
						</tr>
						<tr>
							<td align="right">HSN Code</td>
							<td align="left"><input type="text" id="hsnCode" name="hsnCode" class="input_field_medium validate[optional]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Product Category<span class="mandatory">*</span></td>
							<td align="left">
									<select id="productCategoryId" name="productCategoryId" class="input_field_mdropdown validate[required]">
												<option value="">Select</option>
								<% 	try {
									Hashtable ht		= 	util.getProdutCategoryList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									int id			=	0;
									String desc			=	"";
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			=	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString(); %>
											<option value="<%=id%>"><%=desc%></option>
								<%		  	}
									    }
									      } catch (Exception ex) {
										   ex.printStackTrace();
												}	%>
								</select>		
							</td>
						</tr>
							<tr>
							<td align="right">Units<span class="mandatory">*</span></td>
							<td align="left">
									<select id="unitId" name="unitId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
								<% 	try {
									Hashtable ht		= 	util.getUnitList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									int id			=	0;
									String desc			=	"";
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			=	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString(); %>
											<option value="<%=id%>"><%=desc%></option>
								<%		  	}
									    }
									      } catch (Exception ex) {
										   ex.printStackTrace();
												}	%>
								</select>		
							</td>
						</tr>
						<tr>
							<td align="right">Price<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="price" name="price" class="input_field_medium validate[required]" maxlength="4"/></td>
						</tr>
						<tr>
							<td  align="right">CGST<span class="mandatory">*</span></td>
							<td>
								<select name="cgstAmt" id="cgstAmt" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
								<option value="0.0">0.0</option>
								<option value="2.5">2.5</option>
							</select>
							</td>
					   </tr>
						<tr>
							<td  align="right">SGST<span class="mandatory">*</span></td>
							<td>
								<select name="sgstAmt" id="sgstAmt" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
								<option value="0.0">0.0</option>
								<option value="2.5">2.5</option>
							</select>
							</td>
					    </tr>
						<tr>
						  <td align="right">Active</td>
							<td align="left">
								<input type="checkbox" id="isActive" name="isActive" value="Checked" Checked/>
							</td>
						</tr>
						<tr>
						  <td align="right">Favourite</td>
							<td align="left">
								<input type="checkbox" id="isFavourite" name="isFavourite" value="Checked" />
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
							<%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){%>
									
										<input type="submit" name="update" value="Update" id="update" onclick="set('update')"/>
							<%		}
								}else{%>
									<input type="submit" name="save" id="save" value="Save" onclick="set('save');"/>
									<input name="reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
							<% 	}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="itemId" id="itemId"/>
								 <input type="hidden" name="genBy" id="genBy"/>
								 <input type="hidden" name="genDateTime" id="genDateTime"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>		
				</form>
			</div>
		</div>
	</body> 