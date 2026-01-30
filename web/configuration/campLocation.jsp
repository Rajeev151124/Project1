<%@page import="com.cgsl.neura.bean.MasterCampLocationTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="form"  class="com.cgsl.neura.bean.MasterCampLocationTbl" scope="page" />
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
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
        $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 3000);
				document.saveForm.dispatch.value	=	target;	
			}
		
			function loadValues() {			
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterCampLocationTbl) request.getAttribute("formBean");
				} if(form.getCampId() != null && !form.getCampId().equals("") ) { %>
					    document.getElementById("campId").value = '<%=form.getCampId()%>';
		<%		} if(form.getCampDescription() != null && !form.getCampDescription().equals("")) { %>	
					    document.getElementById("campLocationDesc").value= '<%=form.getCampDescription()%>';
		<%		} if(form.getCampCode()!=null && !form.getCampCode().equals("")){ %>
	                    document.getElementById("campLocationCode").value=	'<%=form.getCampCode()%>';
          <%    } if(request.getAttribute("buttonText") != null) {
                   if(request.getAttribute("buttonText").equals("update")) { 			  %>  
				   document.getElementById("campLocationCode").readOnly	= 	true;
				   <%}
		  }%>
			    }
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Camp Location', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}	%>		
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
			if(event.keyCode == 92) {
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
					<h3>Camp Location</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="campLocationAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Camp Location Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="campLocationCode" name="campLocationCode"  onkeypress="return checkQuote();"style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Camp Location Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="campLocationDesc" name="campLocationDesc"   class="input_field_medium validate[required]" style="width: 250px;" onkeypress="return checkQuote();" maxlength="50"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateCampLocation')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveCampLocation');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="campId" name="campId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>