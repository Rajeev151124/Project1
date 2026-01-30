<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterBuyingGroupTbl"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterBuyingGroupTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		$(function () {
			$('input[maxlength]').on('input', function () {
				const maxLength = parseInt($(this).attr('maxlength'), 10);
				let val = $(this).val();
				if (val.length > maxLength) {
					$(this).val(val.slice(0, maxLength));
				}
			});
		});
		
			function set(target) {
				document.getElementById("buyingGroupCode").disabled = false;
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			
			function viewHistory()  {
				var value=document.getElementById('buyingGroupId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Buying Group Code&id='+value+'&tableName=master_buying_group_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			function loadValues(){
			<%	if(request.getAttribute("formBean")!= null && request.getAttribute("formBean")!= "") {
					bean =	(MasterBuyingGroupTbl)request.getAttribute("formBean");  %>  
					$("#buyingGroupCode").val('<%=bean.getBuyingGroupCode()%>');
					$("#buyingGroupId").val('<%=bean.getBuyingGroupId()%>');
			<%		if(bean.getBuyingGroupDesc() != null) {	%>	
						$("#buyingGroupDesc").val('<%=bean.getBuyingGroupDesc()%>');
			<%		} if(bean.getTelephoneNo() != 0) {	%>			
						$("#telephoneNo").val('<%=bean.getTelephoneNo()%>');
			<%		}else{%>
			            $("#telephoneNo").val('');
			<%		} if(bean.getExtension() != 0) {	%>
						$("#extension").val('<%=bean.getExtension()%>');
			<%		}else{%>
			            $("#extension").val('');
			<%		} if(bean.getFaxNo() != null) {	%>
						$("#faxNo").val('<%=bean.getFaxNo()%>');
		    <%		}else{%>
			            $("#faxNo").val('');
			<%		} if(bean.getEmailId() != null) {	%>
						$("#emailId").val('<%=bean.getEmailId()%>');
			<%		} else{%>
						  $("#emailId").val('');
			<% 	}} %>
            <% if(request.getAttribute("buttonText")!=null) {	
				if(request.getAttribute("buttonText").equals("update")) {  	%>		
				        document.getElementById("buyingGroupCode").disabled = true;
				<%   	}
						} else { %>
							document.getElementById("buyingGroupCode").disabled = false;
						<%  } %> 					
		}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'BUYING GROUP', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	}%>
				loadValues();
			});
		function validation() {
            var desc = document.getElementById("buyingGroupDesc").value.trim();
        if (desc === "") {
			document.getElementById("buyingGroupCode").disabled = true;
            return false; 
        }
            return true;
        }
		</script>
	</head>  
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Buying Group</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="buygroupAction.do" method="post">   	
					<table width="100%">           	         
						<tr>
						<td width="50%" align="right">Buying Group Code <span class="mandatory">*</span></td> 
						<td><input type="text" id="buyingGroupCode" name="buyingGroupCode"style="text-transform:uppercase"class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]"maxlength="4"/>
						<input  type="hidden" id="buyingGroupId" name="buyingGroupId"/></td>                 
						</tr>        
						<tr>
							<td align="right">Buying Group Description <span class="mandatory">*</span></td>          
							<td><input type="text" id="buyingGroupDesc" name="buyingGroupDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40] maxlength="40"/> </td>                  
						</tr>
						<tr>
							<td align="right">Telephone</td>           
							<td><input type="text" id="telephoneNo" name="telephoneNo" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[6],maxSize[15]]" maxlength="15"/></td>         
						</tr>
						<tr>
							<td align="right">Fax Number</td>           
							<td><input type="text" id="faxNo" name="faxNo" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],maxSize[15]]" maxlength="15"/></td>         
						</tr>
						<tr>
						   <td align="right">Extension</td>            
						   <td><input type="text" id="extension" name="extension"  style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[3],maxSize[6]]" maxlength="6"/></td>          
						</tr>
						<tr>
							<td align="right">Email Address</td>         
							<td><input type="text" id="emailId" name="emailId" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[email]]" maxlength="50"/></td>
						</tr>         
						<tr>
							<td class=tblFooters align="right" colspan="2"> 
							<% if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {  	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="button" value="Update" class="addPointerEvents" onclick="set('update');return validation();"> 
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
							<%   	}
								} else {    %>
									<input type="button" value="Save" class="addPointerEvents" onclick="set('save');"> 
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
							<%  } %> 
							<input type="hidden" name="dispatch" id="dispatch" /> 
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />  </td>			
						</tr>
					</table>      
				</form>
			</div>
		</div>
	</body>