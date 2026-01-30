<%@page import="org.apache.struts.Globals"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialGroupSpTbl"%>
<jsp:useBean id="materialGroupSpBean" class="com.cgsl.neura.bean.MasterMaterialGroupSpTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
	   <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
			}
			
			function loadValues() {
				
			<%		if(request.getAttribute("materialGroupSpBean") != null) {
						materialGroupSpBean =(MasterMaterialGroupSpTbl)request.getAttribute("materialGroupSpBean"); %>
						document.getElementById('materialGroupSpId').value='<%=materialGroupSpBean.getMaterialGroupSpId()%>';
				<%		if( materialGroupSpBean.getMaterialGroupSpCode()!=null ){ %> 
							document.getElementById('materialGroupSpCode').value='<%=materialGroupSpBean.getMaterialGroupSpCode()%>';
							document.getElementById('materialGroupSpCode').readOnly=true;
				<%		}if( materialGroupSpBean.getMaterialGroupSpDesc()!=null ){ %> 
							document.getElementById('materialGroupSpDesc').value='<%=materialGroupSpBean.getMaterialGroupSpDesc()%>';
				<%		}if(materialGroupSpBean.getGeneratedDate()!=null && !materialGroupSpBean.getGeneratedDate().equals("")) {	%>
						document.getElementById("genDate").value		=	'<%=sdf.format(materialGroupSpBean.getGeneratedDate())%>';
			      	 	
				<%	   }if(materialGroupSpBean.getGeneratedBy()!=null && !materialGroupSpBean.getGeneratedBy().equals("")){ %>
					        document.getElementById("genBy").value=	'<%=materialGroupSpBean.getGeneratedBy()%>';
		   		 <%    }else{ %>
					              document.getElementById("genBy").value='';
		        <%     }
			     
	            } %>
			}
				
			function viewHistory() {
				var value=document.getElementById('materialGroupSpId').value;
				targetWin = window.open('changeViewHistory.jsp?name= Material Group Sp Code&id='+value+'&tbl=master_material_group_sp_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Material Group', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <%} %>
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
					if (event.keyCode === 60 || event.keyCode === 62) {//<,> symbols
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 92 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 96 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 124 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 126  ) {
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
					<h3> Material Group Sp. Code </h3>    
				</div>
				<form  id="saveForm" name="saveForm" action="saveMaterialGroupAction.do" method=post>
					<table width="100%">
						<tr>
							<td width="50%" align="right"> Material Group Sp. Code <span class="mandatory">*</span></td>
							<td><input type="text" id="materialGroupSpCode" name="materialGroupSpCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" /></td>
						</tr>  
							<tr><td align="right" > Description <span class="mandatory">*</span></td>
							<td ><input type="text" id="materialGroupSpDesc" name="materialGroupSpDesc" style="text-transform:uppercase" onkeypress="return checkQuote();" onkeyup="this.value = this.value.replace(/[^0-9,a-z, ,/,!,@,#,$,%,^,&,*,(,),],?,_,-,+,,,.,:,;,{,},[,]/, '')"class="input_field_medium validate[required,maxSize[40]]"  maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="materialGroupSpId" id="materialGroupSpId"/> 
								<input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="genTime" id="genTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>