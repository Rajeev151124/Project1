<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterTestTbl"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterTestTbl" scope="page" />
	<head>
		<script>
		
			function set(target){
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>

			function viewHistory(){
				var value=document.getElementById('testId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Test Id&id='+value+'&tbl=master_test_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
	<%			if(request.getAttribute("formBean")!=null){
					bean =(MasterTestTbl)request.getAttribute("formBean");
					if(bean.isSampleCollectionRequried()){%>
						document.getElementById("sampleCollectionRequried").checked=true;
	<%				}else{%>
						document.getElementById("sampleCollectionRequried").checked=false;
	<%				}if(bean.isOutSourceSampled()){%>
						document.getElementById("outSourceSampled").checked=true;
	<%				}else{%>
						document.getElementById("outSourceSampled").checked=false;
	<%				}%>
					document.getElementById("testDesc").value='<%=bean.getTestDesc()%>';
					document.getElementById("testId").value='<%=bean.getTestId()%>';
					document.getElementById("expectedTimeDays").value='<%=bean.getExpectedTimeDays()%>';
					
	<%				}%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
	<%			String msg="";
				if(request.getAttribute("Message")!=null){
					msg=request.getAttribute("Message").toString();%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'TESTS', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
	<%			}%>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Test</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="testAction.do" method="post">			
					<table width="100%">					
						<tr>
							<td align="right">Test Name <span class="mandatory">*</span> </td>
							<td><input type="text" name="testDesc" id="testDesc" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40],ajax[ajaxDescCheckingCall]]" maxlength="40" /></td>
						</tr>
						<tr>
							<td align="right">Sample Collect</td>
							<td><input type="checkbox" name="sampleCollectionRequried" id="sampleCollectionRequried"/></td>
						</tr>
						<tr>
							<td align="right">Out Source Sampled</td>
							<td><input type="checkbox" name="outSourceSampled" id="outSourceSampled" /></td>
						</tr>
						<tr>
							<td align="right">Expected Time(days)<span class="mandatory">*</span> </td>
							<td><input type="text" id="expectedTimeDays" name="expectedTimeDays" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]" maxlength="3"/></td>
						</tr>
						<tr >
							<th class="tblFooters" align="right" colSpan="2">
			<%				if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("update")){%>
									<input type="button" value="View History" onclick="viewHistory()" />
									<input id="update" name="update" type="submit" value="Update"  onclick="set('updateTest');"/>
									<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
			<%					}
							}else{	%>
								<input  type="submit" id="save" name="save" value="Save" onclick="set('saveTest');"/>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
			<%				}  %>
								<input type="hidden" name="dispatch" id="dispatch" />
								<input type="hidden" name="testId" id="testId">
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						  </th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>