<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.NumberRangesTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.NumberRangesTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
			function viewHistory() {
				var value			=	document.getElementById('numberRangesId').value;
				targetWin = window.open('changeHistory.jsp?name=Number Ranges&id='+value+'&tbl=number_ranges_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function compare() {
				if($("#toNo").val()<$("#fromNo").val()){
					alert("To Number should be greater than From Number");
					document.getElementById("toNo").value		=	"";
					return false;
				}
				if($("#currentNo").val()<$("#fromNo").val()){
					alert("Current Number should be greater than From Number");
					document.getElementById("currentNo").value		=	"";
					return false;
				}
				if($("#toNo").val()<$("#currentNo").val()){
					alert("Current Number should be less than To Number");
					document.getElementById("currentNo").value		=	"";
					return false;
				}
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 			=	(NumberRangesTbl) request.getAttribute("formBean");
					if(form.getNumberRangesId()!= null) { %>
						$("#numberRangesId").val('<%=form.getNumberRangesId()%>') ;	
		<%			} if(form.getYear() != null) { %>	
						$("#year").val('<%=form.getYear()%>') ;	
		<%			} if(form.getPrefix() != null) { %>	
						$("#prefix").val('<%=form.getPrefix()%>') ;
		<%			} if(form.getFromNo() != null) { %>
						$("#fromNo").val('<%=form.getFromNo()%>') ;		
		<%			} if(form.getToNo() != null) { %>
						$("#toNo").val('<%=form.getToNo()%>') ;		
		<%			} if(form.getCurrentNo() != null) { %>
						$("#currentNo").val('<%=form.getCurrentNo()%>') ;	
		<%			} if(form.getExternalNoRange() != null) { %>	
						$("#externalNoRange").val('<%=form.getExternalNoRange()%>') ;	
		<%			}%>
					$("select[name='docType'] option[value='<%=form.getMasterDocumentTypeTbl().getDocumentTypeId()%>']").attr("selected", true);
					$("select[name='serEnty'] option[value='<%=form.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("selected", true);
		<%			if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {   	%>	
							document.getElementById("prefix").readOnly	= 	true;
		<%				}
					} 
				}	%>	
			}
		
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // binds form submission and fields to the validation engine
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Number Range', 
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
					<h3>Number Ranges</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="numberRangesAction.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right">Document Type <span class="mandatory">*</span></td>
							<td align="left"><select id="docType" name="docType" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {
									Hashtable ht		= 	util.getDocumentTypesList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0;
									String desc			=	"";
									int docTypeId 		= 	0;
									if(form.getMasterDocumentTypeTbl() != null) {
										docTypeId		=	form.getMasterDocumentTypeTbl().getDocumentTypeId();
									} 
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(docTypeId == id) {	  %>
												<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%						} else {  %>
												<option value="<%=id%>" > <%=desc%></option>
					<%						}
										} 
									}
								} catch (Exception e) {
									e.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">Service Entity<span class="mandatory">*</span></td>
							<td align="left"><select id="serEnty" name="serEnty" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {
									Hashtable ht		= 	util.getServiceEntityList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0;
									String desc			=	"";
									int serEntyId 		= 	0;
									if(form.getMasterServiceEntityTbl() != null) {
										serEntyId		=	form.getMasterServiceEntityTbl().getServiceEntityId();
									} 
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(serEntyId == id) {	  %>
												<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%						} else {  %>
												<option value="<%=id%>" > <%=desc%></option>
					<%						}
										} 
									}
								} catch (Exception e) {
									e.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">Year </td>
							<td align="left"><input type="text" id="year" name="year" size="10" maxlength="4" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[4]],minSize[4]"/></td>
						</tr>
						<tr>
							<td align="right">Prefix </td>
							<td align="left"><input type="text" id="prefix" name="prefix" size="10" maxlength="4" class="input_field_medium validate[required,custom[onlyLetterSp]],maxSize[4],minSize[4]"/></td>
						</tr>
						<tr>
							<td align="right">From No.</td>
							<td align="left"><input type="text" id="fromNo" name="fromNo" size="10" maxlength="10" class="input_field_medium validate[required,custom[onlyNumbers]],maxSize[10],minSize[10]"/></td>
						</tr>
						<tr>
							<td align="right">To No.</td>
							<td align="left"><input type="text" id="toNo" name="toNo" size="10" maxlength="10" class="input_field_medium validate[required,custom[onlyNumbers]],maxSize[10],minSize[10]"/></td>
						</tr>
						<tr>
							<td align="right">Current No.</td>
							<td align="left"><input type="text" id="currentNo" name="currentNo" size="10" maxlength="10" class="input_field_medium validate[required,custom[onlyNumbers]],maxSize[10],minSize[10]"/></td>
						</tr>
						<tr>
							<td align="right">External No. Range</td>
							<td align="left"><input type="text" id="externalNoRange" name="externalNoRange" size="10" maxlength="10" class="input_field_medium validate[custom[onlyNumbers],maxSize[10]]" value="0"/></td>
						</tr>
						
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onclick="viewHistory()" />
										<input type="submit" id="update" name="update" value="Update" onclick="set('update');compare()"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%		    	}
								} else {   %>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');compare()"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}	%>
							</th>
						</tr>
					</table>
					<input type="hidden" id="dispatch" name="dispatch"/> 
					<input type="hidden" id="numberRangesId" name="numberRangesId"/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</form>
			</div>
		</div>
	</body>