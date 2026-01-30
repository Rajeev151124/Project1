<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterPurchaseUnitTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="purchaseUnitbean" class="com.cgsl.neura.bean.MasterPurchaseUnitTbl" scope="page" />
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
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function loadValues() {
		<%	 	if(request.getAttribute("PurchaseUnitFormBean") != null) {
					purchaseUnitbean =(MasterPurchaseUnitTbl)request.getAttribute("PurchaseUnitFormBean"); %>
					document.getElementById('purchaseUnitCode').value='<%=purchaseUnitbean.getPurchaseUnitCode()%>';
					document.getElementById('purchaseUnitCode').readOnly=true;
					document.getElementById('purchaseUnitDesc').value='<%=purchaseUnitbean.getPurchaseUnitDesc()%>'; 
					document.getElementById('purchaseUnitId').value='<%=purchaseUnitbean.getPurchaseUnitId()%>';
					document.getElementById("genDate").value		=	'<%=sdf.format(purchaseUnitbean.getGeneratedDate())%>';
				       document.getElementById("genTime").value		=	'<%=sdft.format(purchaseUnitbean.getGeneratedTime())%>';
				<%	   if(purchaseUnitbean.getGeneratedBy()!=null && !purchaseUnitbean.getGeneratedBy().equals("")){ %>
					        document.getElementById("genBy").value=	'<%=purchaseUnitbean.getGeneratedBy()%>';
		         <%    }else{ %>
					              document.getElementById("genBy").value='';
		           <%  }  %>
		 <%  	}		%>
			}
			
			function viewHistory() {
				var value=document.getElementById('purchaseUnitId').value;
				targetWin = window.open('changeViewHistory.jsp?name=purchase Unit ID&id='+value+'&tableName=master_purchase_unit_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%  if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'PurchaseUnit', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	} %>
				loadValues();
			});
			
		</script>
	</head>
	<body> 
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Purchase Unit</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="PurchaseUnit.do" method=post>
					<table width="100%">
						<tr>
							<td width="50%" align="right">Purchase Unit Code <span class="mandatory">*</span></td>
							<td><input type="text" id="purchaseUnitCode" name="purchaseUnitCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" /></td>
						</tr>
						<tr>  
							<td align="right">Purchase Unit Description <span class="mandatory">*</span></td>
							<td><input type="text" id="purchaseUnitDesc"  name="purchaseUnitDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="button" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="button" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="purchaseUnitId" id="purchaseUnitId"/> 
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