<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.bean.MasterStatustypeTbl"%>
<jsp:useBean id="statustypebean1" class="com.cgsl.neura.bean.MasterStatustypeTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000)
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function viewHistory(){
				var value=document.getElementById('statusId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Status Code&id='+value+'&tbl=master_statustype_tbl','127','width=500,height=300')
				targetWin.focus();
			 }
			<%-- function loadValues() {
			<%  if(request.getAttribute("FormBean")!=null){
					statustypebean1 =(MasterStatustypeTbl)request.getAttribute("FormBean"); %>
					document.getElementById('statusCode').value='<%=statustypebean1.getStatusCode()%>';
					document.getElementById('statusCode').readOnly=true;
					document.getElementById('statusDesc').value='<%=statustypebean1.getStatusDesc()%>'; 
					document.getElementById('statusId').value='<%=statustypebean1.getStatusId()%>';
		           $("#statusId").val('<%=statustypebean1.getStatusId()%>');
			 <%	 if(statustypebean1.getGeneratedDate() != null && !statustypebean1.getGeneratedDate().equals("")) { %>
					document.getElementById("genDate").value		=	'<%=sdf.format(statustypebean1.getGeneratedDate())%>';
			 <%	} if(statustypebean1.getGeneratedTime() != null && !statustypebean1.getGeneratedTime().equals("")) { %>
					document.getElementById("genTime").value		=	'<%=sdft.format(statustypebean1.getGeneratedTime())%>';
			 <%	} if(statustypebean1.getGeneratedBy()!=null && !statustypebean1.getGeneratedBy().equals("")){ %>
					document.getElementById("genBy").value=	'<%=statustypebean1.getGeneratedBy()%>';
			 <%	}
			 } %>
			} --%>
			function loadValues() {
				<%	if(request.getAttribute("FormBean") != null) {
					       statustypebean1 =(MasterStatustypeTbl)request.getAttribute("FormBean"); %>
						   document.getElementById('statusId').value='<%=statustypebean1.getStatusId()%>'; 
				<%	if( statustypebean1.getStatusCode()!=null ){ %> 
						   document.getElementById('statusCode').value='<%=statustypebean1.getStatusCode()%>';
						   document.getElementById('statusCode').readOnly=true;
				<% }if( statustypebean1.getStatusDesc()!=null ){ %> 
						   document.getElementById('statusDesc').value='<%=statustypebean1.getStatusDesc()%>';
			    <%		}	%>		   
				           document.getElementById("genDate").value		=	'<%=sdf.format(statustypebean1.getGeneratedDate())%>';
				           document.getElementById("genTime").value		=	'<%=sdft.format(statustypebean1.getGeneratedTime())%>';
				<% if(statustypebean1.getGeneratedBy()!=null && !statustypebean1.getGeneratedBy().equals("")){ %>
					        document.getElementById("genBy").value=	'<%=statustypebean1.getGeneratedBy()%>';
		        <% }else{ %>
			 		        document.getElementById("genBy").value='';
		        <% }
		        }  %>
			  }	 
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status"); 	   %>		
					jQuery.blockUI( { 
						theme:     true, 
						title:    'STATUS TYPES', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		   <%   }   %>	
				loadValues();
			});		  
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Status Types </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="addsatustype1.do" method=post>
					<table width="100%">
						<tr>
							<td width="50%" align="right">Status Type Code<span class="mandatory">*</span></td>
							<td><input type="text" id="statusCode" name="statusCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right" >Status Type Description<span class="mandatory">*</span></td>
							<td><input type="text" id="statusDesc" name="statusDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40" /></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update"  class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>  
								<input type="hidden" name="statusId" id="statusId"/>  
								<input type="hidden" id="genDate"  name="genDate" value=""/>
								<input type="hidden" id="genTime"  name="genTime" value=""/>
								<input type="hidden" id="genBy"  name="genBy" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
					</table>
				</form>
			</div>
		</div>
	</body>