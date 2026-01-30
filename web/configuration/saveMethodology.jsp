<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterMethodologySpTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterMethodologySpTbl" scope="page" />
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
				var value	=	document.getElementById('methodologySpId').value;
				targetWin = window.open('changeViewHistory.jsp?name=methodologySpId&id='+value+'&tableName=master_methodology_sp_tbl','127','width=500,height=300');
				targetWin.focus();
			}  
			 
			
		  	function loadValues() {
				<%	if(request.getAttribute("MethodologySpBean") != null) {
						bean =(MasterMethodologySpTbl)request.getAttribute("MethodologySpBean"); %>
						document.getElementById('methodologySpId').value='<%=bean.getMethodologySpId()%>'; 
				<%		if( bean.getMethodologySpCode()!=null ){ %> 
							document.getElementById('methodologySpCode').value='<%=bean.getMethodologySpCode()%>';
							document.getElementById('methodologySpCode').readOnly=true;
				<%		}if( bean.getMethodologySpDesc()!=null ){ %> 
							document.getElementById('methodologySpDesc').value='<%=bean.getMethodologySpDesc()%>';
				<%		}if(bean.getGeneratedDate()!=null){	%>
				            document.getElementById("genDate").value		=	'<%=sdf.format(bean.getGeneratedDate())%>';
				<%      }if(bean.getGeneratedTime()!=null){ %>
				            document.getElementById("genTime").value		=	'<%=sdft.format(bean.getGeneratedTime())%>';
				<%	    }if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){ %>
					        document.getElementById("genBy").value=	'<%=bean.getGeneratedBy()%>';
		         <%     }else{ %>
					              document.getElementById("genBy").value='';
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
						title:    'Methodology', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	} 	%>
				loadValues();
			});
	 		function checkQuote() {
	 			if (event.keyCode === 13) {//enter button
				    event.keyCode = 0;
					return false;
                }
		    }
	 		function removeQuotes(input){
	 			input.value = input.value.replace(/[`~!@#$%^*|+=?;'".<>{}\\s]/gi,'');
	 		}
		</script>
	</head>
	<body >
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Methodology</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="SaveMethodologyAction.do" method="post">
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Methodology Code <span class="mandatory">*</span></td>		
							<td align="left"><input type="text" id="methodologySpCode" name="methodologySpCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[2],maxSize[4]]" maxlength="4" onkeypress="return checkQuote();"/></td>
						</tr>
						<tr>
							<td align="right">Methodology Description <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="methodologySpDesc" name="methodologySpDesc" style="text-transform:uppercase" class="input_field_medium validate[required,maxSize[40]]" maxlength="40" onkeypress="return checkQuote();" oninput="removeQuotes(this)"/></td>
						</tr>
						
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
								<input type="hidden" name="methodologySpId" id="methodologySpId"/>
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
	
	