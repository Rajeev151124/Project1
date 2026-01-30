<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterPostingPeriodVariantTbl"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterPostingPeriodVariantTbl" scope="page" />
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
	<head>
		<script>
			function set(target) {
				document.saveForm.dispatch.value		=	target;
			}
	
			function viewHistory() {
				var value=document.getElementById('postingPeriodVariantCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Posting Period Variant Code&id='+value+'&tbl=master_posting_period_variant_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("postFormBean")!=null) {
					bean 	=	(MasterPostingPeriodVariantTbl)request.getAttribute("postFormBean");
				}
				if(bean.getPostingPeriodVariantCode()!=null){     %>	
					document.getElementById("postingPeriodVariantId").value='<%=bean.getPostingPeriodVariantId()%>';
					document.getElementById("postingPeriodVariantCode").value='<%=bean.getPostingPeriodVariantCode()%>';
		<%      } if(bean.getPostingPeriodVariantCodeDesc()!=null) {    %>	
					document.getElementById("postingPeriodVariantCodeDesc").value='<%=bean.getPostingPeriodVariantCodeDesc()%>';
		<%		} if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){ %>	
						document.getElementById("postingPeriodVariantCode").readOnly	= true;
		<%   		}
				} 	%>	
			}

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
	  	<%		if(request.getAttribute("status")!=null) {
					String status =	(String)request.getAttribute("status");%>	
					jQuery.blockUI( { 
						theme:     true, 
						title:    'POSTING PERIOD VARIANT', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<% 		}	%>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Posting Period Variant</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="postingPeriodVariantAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Posting Period Variant Code <span class="mandatory">*</span></td>
							<td>
								<input type="text" id="postingPeriodVariantCode" name="postingPeriodVariantCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" />
							</td>
						</tr>
						<tr>
							<td align="right">Posting Period Variant Description <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="postingPeriodVariantCodeDesc" name="postingPeriodVariantCodeDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="postingPeriodVariantId" name="postingPeriodVariantId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>
					</table>
				</form>	
			</div>
		</div>	
	</body>