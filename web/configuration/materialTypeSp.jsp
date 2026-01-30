<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.MsMaterialTypeSpTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="materialTypeBean" class="com.cgsl.neura.bean.MsMaterialTypeSpTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;
			}			
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			 function viewHistory() {
				var value	=	document.getElementById('materialTypeSpId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Material Type Sp Id&id='+value+'&tbl=ms_material_type_sp_tbl','127','width=500,height=300');
				targetWin.focus();
			} 
			 
			
		    	function loadValues() {
				<%	if(request.getAttribute("materialTypeBean") != null) {
						materialTypeBean =(MsMaterialTypeSpTbl)request.getAttribute("materialTypeBean"); %>
						document.getElementById('materialTypeSpId').value='<%=materialTypeBean.getMaterialTypeSpId()%>'; 
				<%		if( materialTypeBean.getMaterialTypeSpCode()!=null ){ %> 
							document.getElementById('materialTypeSpCode').value='<%=materialTypeBean.getMaterialTypeSpCode()%>';
							document.getElementById('materialTypeSpCode').readOnly=true;
				<%		}if( materialTypeBean.getMaterialTypeSpDesc()!=null ){ %> 
							document.getElementById('materialTypeSpDesc').value='<%=materialTypeBean.getMaterialTypeSpDesc()%>';
				<%		}	%>
				       
				<%	   if(materialTypeBean.getGeneratedBy()!=null && !materialTypeBean.getGeneratedBy().equals("")){ %>
					        document.getElementById("genBy").value=	'<%=materialTypeBean.getGeneratedBy()%>';
							document.getElementById("genDate").value		=	'<%=sdf.format(materialTypeBean.getGeneratedDate())%>';
							document.getElementById("genTime").value		=	'<%=sdft.format(materialTypeBean.getGeneratedTime())%>';
		         <%    }else{ %>
							document.getElementById("genBy").value='';
							document.getElementById("genDate").value='';
							document.getElementById("genTime").value='';
		           <%  }
		          }  %>
			   }	 
		    
	 		$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%  if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Matetrial Type', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	}%>
<%		if(request.getAttribute("buttonText")!=null) {	
		if(request.getAttribute("buttonText").equals("update")) {  %>
				loadValues();<%}}%>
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
					<h3>Material Type</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="materialTypeAction.do" method="post">
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Material Type Code <span class="mandatory">*</span></td>		
							<td align="left"><input type="text" id="materialTypeSpCode" name="materialTypeSpCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Material Type Description <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="materialTypeSpDesc" name="materialTypeSpDesc" style="text-transform:uppercase" onkeypress="return checkQuote();" onkeyup="this.value = this.value.replace(/[^0-9,a-z, ,/,!,@,#,$,%,^,&,*,(,),],?,_,-,+,,,.,:,;,{,},[,]/, '')" class="input_field_medium validate[required,maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {  %>
										<input type="button" value="View History" onClick="viewHistory()" style="display:none"/>
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="materialTypeSpId" id="materialTypeSpId"/>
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