<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterValuationClassTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterValuationClassTbl" scope="page" />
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
				var value	=	document.getElementById('valuationClassCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=valuation Class Code&id='+value+'&tbl=master_valuation_class_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("aaBean")!=null) {
					bean	=	(MasterValuationClassTbl)request.getAttribute("aaBean");%>
					document.getElementById("valuationClassCode").value='<%=bean.getValuationClassCode()%>';
					document.getElementById('valuationClassCode').readOnly=true;
					document.getElementById("valuationClassDesc").value='<%=bean.getValuationClassDesc()%>';
					document.getElementById('valuationClassId').value='<%=bean.getValuationClassId()%>';
      <%	    if(bean.getGeneratedDate() != null && !bean.getGeneratedDate().equals("")) { %>
			        document.getElementById("genDate").value		=	'<%=sdf.format(bean.getGeneratedDate())%>';
	  <%	}   if(bean.getGeneratedTime() != null && !bean.getGeneratedTime().equals("")) { %>
			        document.getElementById("genTime").value		=	'<%=sdft.format(bean.getGeneratedTime())%>';
	  <%	}   if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){ %>
			        document.getElementById("genBy").value=	'<%=bean.getGeneratedBy()%>';
	  <%    } 
       }   %>			
			}
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status")!=null) {
					String status =(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'VALUATION CLASS', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		 <%		} 	%>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Valuation Class </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="valuationClass1.do" method="post">
					<table width="100%">							
						<tr>
							<td width="50%" align="right">Valuation Class Code <span class="mandatory">*</span></td>
							<td><input type="text" name="valuationClassCode" id="valuationClassCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Valuation Class Description <span class="mandatory">*</span></td>
							<td><input type="text" name="valuationClassDesc" id="valuationClassDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"  maxlength="40"/></td>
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
								<input type="hidden" id="valuationClassId" name="valuationClassId" />
								<input type="hidden" id="genDate"  name="genDate" value=""/>
								<input type="hidden" id="genTime"  name="genTime" value=""/>
								<input type="hidden" id="genBy"  name="genBy" value=""/>
								//<input type="hidden" id="updatedBy" name="updatedBy" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>