<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.bean.MasterContainerTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="containerTypeBean" class="com.cgsl.neura.bean.MasterContainerTypeTbl" scope="page" />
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
				document.saveForm.dispatch.value	=	target;	
			 }
			
			function viewHistory() {
	 			var value=document.getElementById('containerTypeId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Container Id&id='+value+'&tableName=master_container_type_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
				console.log("Inside Load Values.");
				<% if(request.getAttribute("containerTypeBean") != null) {
						System.out.println("------containerTypeBean---------");
						containerTypeBean 	=	(MasterContainerTypeTbl) request.getAttribute("containerTypeBean"); 
						if(containerTypeBean.getContainerSpCode() != null && !containerTypeBean.getContainerSpCode().equals("")) { %>
							document.getElementById("containerSpCode").value = '<%=containerTypeBean.getContainerSpCode()%>';
							document.getElementById('containerSpCode').readOnly=true;
					 <% } if(containerTypeBean.getContainerTypeDesc() != null) { 
						 String container = containerTypeBean.getContainerTypeDesc().replace("\\", "").replace("\"", "").replace("\'", "");%>
							document.getElementById("containerTypeDesc").value = '<%=container%>';
					 <% } %>	
						$("#containerTypeId").val('<%=containerTypeBean.getContainerTypeId()%>');
					 <%	 if(containerTypeBean.getGeneratedDate() != null && !containerTypeBean.getGeneratedDate().equals("")) { %>
							document.getElementById("genDate").value		=	'<%=sdf.format(containerTypeBean.getGeneratedDate())%>';
					 <%	} if(containerTypeBean.getGeneratedTime() != null && !containerTypeBean.getGeneratedTime().equals("")) { %>
							document.getElementById("genTime").value		=	'<%=sdft.format(containerTypeBean.getGeneratedTime())%>';
					 <%	} if(containerTypeBean.getGeneratedBy()!=null && !containerTypeBean.getGeneratedBy().equals("")){ %>
							document.getElementById("genBy").value=	'<%=containerTypeBean.getGeneratedBy()%>';
					 <%	} 
				 } %>
			
			}
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Container', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
		});
		/* function Validate(event) {
                                var regex = new RegExp("[a-z 0-9-+\/|.,_-?()%^@#&=:;]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        } */
		function removeQuotes(input){
			input.value = input.value.replace(/[\\"']/g,'');
		}
        function checkQuote() {
        	if(event.keyCode == 34) {//double quotes
            	event.keyCode = 0;
            	return false;
        	}if(event.keyCode == 39) {//single quotes
            	event.keyCode = 0;
            	return false;
            }if (event.keyCode === 92) {//\ symbols
            	event.keyCode = 0;
            	return false;
            }if (event.keyCode === 13) {//enter button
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
					<h3>Container Type</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="savecontainertypeAction.do" method="post">		
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Container Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="containerSpCode" name="containerSpCode" style="text-transform:uppercase" onkeypress="return checkQuote(event)"; maxlength="4" class="validate[required,custom[onlyLetterNumber],minSize[4]]" oninput="removeQuotes(this)"></td>
						</tr>
						<tr>
							<td align="right">Container Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="containerTypeDesc" name="containerTypeDesc" style="text-transform:uppercase" onkeypress="return checkQuote(event)"; maxlength="40" class="validate[required]" oninput="removeQuotes(this)"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="containerTypeId" name="containerTypeId" />
								<input type="hidden" id="genDate"  name="genDate" value=""/>
								<input type="hidden" id="genTime"  name="genTime" value=""/>
								<input type="hidden" id="genBy"  name="genBy" value=""/>
								<input type="hidden" id="updatedBy" name="updatedBy" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>