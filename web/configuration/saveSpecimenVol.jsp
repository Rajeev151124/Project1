<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSpecimenVolSpTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterSpecimenVolSpTbl" scope="page" />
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
				var value	=	document.getElementById('specimenVolSpId').value;
				targetWin = window.open('changeViewHistory.jsp?name=specimenVolSpId&id='+value+'&tbl=master_specimen_vol_sp_tbl','127','width=500,height=300');
				targetWin.focus();
			}  
			 
			
		  	function loadValues() {
				<%	if(request.getAttribute("SpecimenVolSpBean") != null) {
						bean =(MasterSpecimenVolSpTbl)request.getAttribute("SpecimenVolSpBean"); %>
						document.getElementById('specimenVolSpId').value='<%=bean.getSpecimenVolSpId()%>'; 
				<%		if( bean.getSpecimanVolSpCode()!=null ){ %> 
							document.getElementById('specimanVolSpCode').value='<%=bean.getSpecimanVolSpCode()%>';
							document.getElementById('specimanVolSpCode').readOnly=true;
				<%		}if( bean.getSpecimenVolSpDesc()!=null ){ %> 
							document.getElementById('specimenVolSpDesc').value='<%=bean.getSpecimenVolSpDesc()%>';
				<%		}if(bean.getGeneratedDate()!=null ){	%>
							document.getElementById("genDate").value		=	'<%=sdf.format(bean.getGeneratedDate())%>';
				<%      }if(bean.getGeneratedTime()!=null ){ %>
							document.getElementById("genTime").value		=	'<%=sdft.format(bean.getGeneratedTime())%>';
				<%	    }if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){ %>
					        document.getElementById("genBy").value=	'<%=bean.getGeneratedBy()%>';
		        <%      }else{ %>
					        document.getElementById("genBy").value='';
		        <%      }
					}  %>
			}	 
		  
	 		$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%  if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'SpecimenVol', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	} 	%>
				loadValues();
			});
		
		</script>
	</head>
	<body >
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Specimen Volume</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="savespecimenvolAction.do" method="post">
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Specimen Vol. Code <span class="mandatory">*</span></td>		
							<td align="left"><input type="text" id="specimanVolSpCode" name="specimanVolSpCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Specimen Vol. Description <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="specimenVolSpDesc" name="specimenVolSpDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
						
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents"  onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents"  onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="specimenVolSpId" id="specimenVolSpId"/>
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
	
	