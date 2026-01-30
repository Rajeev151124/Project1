<%@page import="com.cgsl.neura.bean.MasterProductCategoryTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="form"  class="com.cgsl.neura.bean.MasterProductCategoryTbl" scope="page" />
	<head>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
		
				function loadValues() {			
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterProductCategoryTbl) request.getAttribute("formBean");
				} if(form.getProductCategoryId() != null && !form.getProductCategoryId().equals("") ) { %>
					    document.getElementById("productCategoryId").value = '<%=form.getProductCategoryId()%>';
		<%		}  if(form.getProductCategoryCode() != null && !form.getProductCategoryCode().equals("")) { %>	
					    document.getElementById("productCategoryCode").value= '<%=form.getProductCategoryCode()%>';
		<%		} if(form.getProductCategoryDesc() != null && !form.getProductCategoryDesc().equals("")) { %>	
	                    document.getElementById("productCategoryDesc").value= '<%=form.getProductCategoryDesc()%>';
<%		        } if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
	                    document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
          <%    }  else{ %>
						document.getElementById("genBy").value='';
            <%  } if(request.getAttribute("buttonText") != null) {	
				  if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("productCategoryId").readOnly	= 	true;
						  document.getElementById("productCategoryCode").readOnly	= 	true;
		  <%	}
				}if(form.getGeneratedDateTime()!=null && !form.getGeneratedDateTime().equals("")){ %>
	                    document.getElementById("genDateTime").value= '<%=form.getGeneratedDateTime()%>';
          <%    }  else{ %>
						document.getElementById("genDateTime").value='';
            <%  }  %>  
			    }
				
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Product Category', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}	%>		
				loadValues();
			});
			 
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Product Category</h3>    
				</div>                                               
				<form id="saveForm" name="saveForm" action="saveProductCategoryAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Product Category Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="productCategoryCode" name="productCategoryCode" class="input_field_medium validate[required]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Product Category Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="productCategoryDesc" name="productCategoryDesc"   class="input_field_medium validate[required,custom[onlyLetterSp]]" maxlength="50"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="productCategoryId" name="productCategoryId" />
								  <input type="hidden" name="genBy" id="genBy"/>
								  <input type="hidden" name="genDateTime" id="genDateTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>