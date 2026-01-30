<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterMoleculeTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterMoleculeTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
			</style>
		<script>	
				$('#saveForm').on('keydown', function(e) {
					if (e.key === 'Enter') {
						e.preventDefault();
						return false;
					}
				});		
		<%
		    TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			MasterMoleculeTbl mbean	=   null;
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;
               $('#saveForm').submit();		 
			}	 
	
			function loadValues() {
				<%	if(request.getAttribute("moleculeBean") != null) {
						mbean =(MasterMoleculeTbl)request.getAttribute("moleculeBean"); %>
						document.getElementById('moleculeId').value='<%=mbean.getMoleculeId()%>'; 
				<%		if( mbean.getMoleculeDesc()!=null ){ %> 
							document.getElementById('moleculeDesc').value='<%=mbean.getMoleculeDesc()%>';
				<%		}if(mbean.getGeneratedTime()!=null){	%>	   
				            document.getElementById("genTime").value		=	'<%=sdft.format(mbean.getGeneratedTime())%>';
				<%	    }if(mbean.getGeneratedBy()!=null && ! mbean.getGeneratedBy().equals("")){ %>
					        document.getElementById("genBy").value=	'<%=mbean.getGeneratedBy()%>';
		         <%     }else{ %>
					        document.getElementById("genBy").value='';
		           <%   }
		           } %>
			   } 
		  
	 		$(document).ready(function() {
				 // Prevent form submission when "Enter" key is pressed
					$('#saveForm').on('keydown', function(e) {
						if (e.key === 'Enter') { 
							 if ($('#save').is(':focus')) {
									e.preventDefault(); // Prevent the default behavior to avoid multiple submissions
									set('save'); // Call your function to handle the save logic
								} else {
									e.preventDefault(); // Prevent form submission for other cases
								}
						}
					});

				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%  if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Molecule', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	} 	%>
				loadValues();
			});
	        function checkCharacterForField(){
			var myString = document.getElementById('moleculeDesc').value;
			if (myString.indexOf("\"") != -1 || myString.indexOf("'") != -1){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Molecule', 
					message:  'Invalid Quotes', 
					timeout:   2000 
				});
				document.getElementById('moleculeDesc').value="";
			}
		}
		</script>
	</head>
	<body >
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Molecule</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="moleculeAction.do" method="post">
					<table width="100%">								

						<tr>
							<td align="right">Molecule Description <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="moleculeDesc" name="moleculeDesc" style="text-transform:uppercase" class="input_field_medium validate[required,maxSize[40]]" onBlur="checkCharacterForField()" maxlength="40"/></td>
						</tr>
						
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<!-- <input type="button" value="View History" onClick="viewHistory()" /> -->
										<input name="update" type="button" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="button" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="moleculeId" id="moleculeId"/>
							    <input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genTime" id="genTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />  
							</th>  
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>
	
	