<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MasterManufactureTbl" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util=Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterManufactureTbl" scope="page" />
	<head>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
				$('#saveForm').trigger('submit');
			}
			
			
		 	function loadValues() {
		<%		if(request.getAttribute("dischSummBean") != null) {
					form 	=	(MasterManufactureTbl)request.getAttribute("dischSummBean");
				} if(form.getManufactureCode() != null) { %>
					$("#ManufacturerCode").val('<%=form.getManufactureCode()%>');
		<%		} if(form.getManufactureDesc() != null) { %>	
					$("#ManufacturerDescription").val('<%=form.getManufactureDesc()%>');
		<%		}if(form.getGeneratedDate()!=null){	%>	   
				            document.getElementById("genDate").value		=	'<%=sdf.format(form.getGeneratedDate())%>';
		<%	    }if(form.getGeneratedBy()!=null && ! form.getGeneratedBy().equals("")){ %>
					document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
		<%      }else{ %>
					document.getElementById("genBy").value='';
		         
		<%		}  if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("ManufacturerCode").readOnly	= 	true;
						$("#manufactureId").val('<%=form.getManufactureId()%>');
		<%			}
				} %>
			} 
			
		 	function avoidSplChars(e) {
			    e = e || window.event;  
			    var bad = /[^\sa-z\d]/i,  
			        key = String.fromCharCode(e.keyCode || e.which);  
			    if (e.which !== 0 && e.charCode !== 0 && bad.test(key)) {  
			        e.returnValue = false;  
			        if (e.preventDefault) {  
			            e.preventDefault();  
			        }  
			    }  
			}
		 	
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Manufacturer Description', 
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
					<h3>Manufacturer Name</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="ManufacturerName.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Manufacturer Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="ManufacturerCode" name="ManufacturerCode" style="text-transform:uppercase" class="input_field_medium validate[required]" onkeypress="avoidSplChars(event)" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Manufacturer Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="ManufacturerDescription" name="ManufacturerDescription" style="text-transform:uppercase" class="input_field_medium validate[required]" onkeypress="avoidSplChars(event)" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<!-- <input type="button" value="View History" onclick="viewHistory()">-->
										<input type="button" id="update" name="update" value="Update" onclick="set('updateManufactureName')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="button" id="save" name="save" value="Save" onclick="set('saveManufactureName');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="manufactureId" name="manufactureId" />
								  <input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>