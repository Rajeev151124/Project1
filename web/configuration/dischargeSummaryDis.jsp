<%@ page import="com.cgsl.neura.bean.MasterDischargeSummaryTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
 <jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterDischargeSummaryTbl" scope="page" />
<% Utility util = Utility.getInstance(); %>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script src="plugins/tinymce/tinymce.min.js"></script>
        <script src="plugins/tinymce/init-tinymce.js"></script>
	
		<script>
		<%
	    SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
		function set(target){
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
					document.saveForm.dispatch.value=target;
				}
		$(document).ready(function(){
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				//document.getElementById('quantitativeTable').style.display="table";			 
			<% 		if(request.getAttribute("status")!=null){
					String msg = request.getAttribute("status").toString();%>
						jQuery.blockUI( { 
						theme:     true, 
						title:    'Discharge Summary', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
			<% 		}	%>
			  loadValues();
			  //$('.jqte-test').jqte();
		});
		function loadValues(){	
				<%	if(request.getAttribute("dischSummBean")!=null){
						bean = (MasterDischargeSummaryTbl)request.getAttribute("dischSummBean");%>
						$('#disSummaryId').val('<%=bean.getDisSummaryId()%>');
						$('#discDesc').val('<%=bean.getDiscDesc()%>');
			    <% 		if (bean.getGeneratedDate()!=null){%>	
						document.getElementById("genDate").value		=	'<%=sdf.format(bean.getGeneratedDate())%>';
		        <% 		}if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){ %>
					    document.getElementById("genBy").value=	'<%=bean.getGeneratedBy()%>';
		        <%      }else{ %>
					    document.getElementById("genBy").value='';
		        <%      }
						String templeDataResult	=	"";
					    if(bean.getEditorData() != null  && !bean.getEditorData().equals("")) {	
							templeDataResult	=	bean.getEditorData().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
					    } %>
						$('#editorTable').empty();
						var mytable = $('<tr><td><textarea  class="tinymce" cols="80" rows="50" name="editorData" id="editorData"></textarea></td></tr>');
						mytable.appendTo("#editorTable");
						var templeDataResult	=	"<%=templeDataResult%>";
						document.getElementById('editorData').value =	templeDataResult;
			   <% }  %>	
				//$('.jqte-test').jqte();	
				
			}
			function resetResult(){
				document.getElementById("discDesc").value="";
				document.getElementById("editorData").value="";			
				$( ".jqte_editor" ).empty();
				
				}	
			function checkQuote() {
                    if(event.keyCode == 34) {//double quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if(event.keyCode == 39) {//single quotes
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
			<h3>Discharge Summary</h3>    
		</div>
		<form name="saveForm" id="saveForm" action="dischargeSummaryDis.do" method="post">			
			<table width="100%" border="0">
				<tr>
					<td width="100%"> 
						<table width="100%">
							<tbody>									
								<tr>
									<td width="40%" align="right">Discharge Description <span class="mandatory">*</span></td>
									<td width="60%" ><input type="text" id="discDesc"  name="discDesc" style="text-transform:uppercase" class="input_field_medium validate[required,maxSize[50]]" onkeypress="return checkQuote();" maxlength="50" /></td>
								</tr>
							</tbody>
						</table >
						 <table id="editorTable" width="100%" style="display">
							<tr>
								<td>
									<textarea name="editorData" id ="editorData" class="tinymce" rows="12" cols="80"></textarea>
								</td>
							</tr>
						</table> 
						<table width="100%">
							<tbody>
								<tr>
									<th class="tblFooters" align="right" colSpan="2">
			<%							if(request.getAttribute("update")!=null){
											if(request.getAttribute("update").equals("update")){%> 
												<input id="update" name="update" type="submit"  value="Update" class="addPointerEvents" onclick="set('updateDischargeSummary');"/>
												<!--<input type="button" id="reset" name="reset" value="Reset" onclick="resetResult();"/>-->
			<%								}
										}else{ %>
											<!-- <input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveTestParameter');checkParameterValues()"/> -->
											<input type="submit" id="save" name="save" value="Save" onclick="set('saveDischargeSummary')"/>
											<!--<input type="reset" id="reset" name="reset" value="Reset" onclick="resetResult();$('#saveForm').validationEngine('hideAll');"/>-->
			<%}%>
											<input type="hidden" name="dispatch" id="dispatch"/>
											<input type="hidden" name="disSummaryId" id="disSummaryId"/>
											<input type="hidden" id="genDate"  name="genDate" value=""/>
				                            <input type="hidden" id="genTime"  name="genTime" value=""/>
				                            <input type="hidden" id="genBy"  name="genBy" value=""/>
										</th>  
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
				</table>			
			</form>
		</div>
	</div>
</body>
