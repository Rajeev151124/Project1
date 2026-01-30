<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.bean.MasterSpecimenSpTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="specimenSpBean" class="com.cgsl.neura.bean.MasterSpecimenSpTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%
			TokenProcessor tp 		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			MasterSpecimenSpTbl specimenSpBean1 = null;
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			 }
			
			function viewHistory() {
	 			var value=document.getElementById('specimenSpCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=specimenSpId&id='+value+'&tbl=master_specimen_sp_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			function loadValues() {
			console.log("Inside LoadValues");
				<%	if(request.getAttribute("specimenSpBean") != null) {
					specimenSpBean1 =(MasterSpecimenSpTbl)request.getAttribute("specimenSpBean"); 
					if(specimenSpBean1.getSpecimenSpId() != null) { %>
					console.log("Inside LoadValues : specimenSpBean1.getSpecimenSpId() "+'<%=specimenSpBean1.getSpecimenSpId()%>');
					document.getElementById('specimenSpId').value='<%=specimenSpBean1.getSpecimenSpId()%>'; 
					<%	} if( specimenSpBean1.getSpecimenSpCode()!=null ){ %> 
					console.log("Inside LoadValues : specimenSpBean1.getSpecimenSpCode() "+'<%=specimenSpBean1.getSpecimenSpCode()%>');
					document.getElementById('specimenSpCode').value='<%=specimenSpBean1.getSpecimenSpCode()%>';
					document.getElementById('specimenSpCode').readOnly=true;
					<% } if( specimenSpBean1.getSpecimenSpDesc()!=null && !specimenSpBean1.getSpecimenSpDesc().equals("")){   %>
					console.log("Inside LoadValues : specimenSpBean1.getSpecimenSpDesc() "+'<%=specimenSpBean1.getSpecimenSpDesc()%>');
					document.getElementById('specimenSpDesc').value='<%=specimenSpBean1.getSpecimenSpDesc()%>';
					<% } if( specimenSpBean1.getGeneratedDate()!=null){ %>
					console.log("Inside LoadValues : specimenSpBean1.getGeneratedDate() "+'<%=specimenSpBean1.getGeneratedDate()%>');
					document.getElementById("genDate").value		=	'<%=sdf.format(specimenSpBean1.getGeneratedDate())%>';
					<% } if( specimenSpBean1.getGeneratedTime()!=null){ %>
					console.log("Inside LoadValues : specimenSpBean1.getGeneratedTime() "+'<%=specimenSpBean1.getGeneratedTime()%>');
					document.getElementById("genTime").value		=	'<%=sdft.format(specimenSpBean1.getGeneratedTime())%>';
					<% } if(specimenSpBean1.getGeneratedBy()!=null && !specimenSpBean1.getGeneratedBy().equals("")){ %>
					console.log("Inside LoadValues : specimenSpBean1.getGeneratedBy() "+'<%=specimenSpBean1.getGeneratedBy()%>');
					document.getElementById("genBy").value=	'<%=specimenSpBean1.getGeneratedBy()%>'; 
					<% } 
		          }  %>
			}	
					 		 				 	       
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Specimen', 
			            message:  '<%=status%>', 
			            timeout:   2000 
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
					<h3>Specimen</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="savespecimenspAction.do" method="post">		
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Specimen Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="specimenSpCode" name="specimenSpCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="specimenSpDesc" name="specimenSpDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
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
								<input type="hidden" id="specimenSpId" name="specimenSpId" />
								<input type="hidden" id="genDate"  name="genDate" value=""/>
								<input type="hidden" id="genTime"  name="genTime" value=""/>
								<input type="hidden" id="genBy"  name="genBy" value=""/>
								<input type="hidden" id="updatedBy" name="updatedBy" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>