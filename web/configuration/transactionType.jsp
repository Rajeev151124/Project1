<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterTransactionTypesTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="vo" class="com.cgsl.neura.bean.MasterTransactionTypesTbl" scope="page" />
	<head>
		<script>
		
			function set(target){
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function viewHistory(){
				var value=document.getElementById('transactionTypeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Transaction Type Code&id='+value+'&tbl=master_transaction_types_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");
					System.out.println("The jsp search message is:"+ status);%>		
					jQuery.blockUI( { 
						theme:     true, 
						title:    'TRANSACTION TYPE', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<% 		}	%>
				loadValues();
			});
			
			function loadValues(){
				<%	if(request.getAttribute("FormBean") != null) {
					vo =(MasterTransactionTypesTbl)request.getAttribute("FormBean"); %>
					document.getElementById('transactionTypeId').value='<%=vo.getTransactionTypeId()%>'; 
		     	<%		if( vo.getTransactionTypeCode()!=null ){ %> 
						document.getElementById('transactionTypeCode').value='<%=vo.getTransactionTypeCode()%>';
						document.getElementById('transactionTypeCode').readOnly=true;
			   <%		}if( vo.getTransactionTypeDesc()!=null ){ %> 
						document.getElementById('transactionTypeDesc').value='<%=vo.getTransactionTypeDesc()%>';
			   <%		}	%>
			       document.getElementById("genDate").value		=	'<%=sdf.format(vo.getGeneratedDate())%>';
			       document.getElementById("genTime").value		=	'<%=sdft.format(vo.getGeneratedTime())%>';
			   <%	   if(vo.getGeneratedBy()!=null && !vo.getGeneratedBy().equals("")){ %>
				        document.getElementById("genBy").value=	'<%=vo.getGeneratedBy()%>';
	           <%    }else{ %>
				              document.getElementById("genBy").value='';
	           <%  }
	          }  %>
			}
			
		</script>
	</head>		
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Transaction Types </h3>    
				</div>
				<form name="saveForm" id="saveForm" action="transaction1.do" method="post">	
					<table width="100%">
						<tr>
							<td width="50%" align="right">Transaction Code <span class="mandatory">*</span></td>
							<td><input type="text" id="transactionTypeCode" name="transactionTypeCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"  /></td>
						</tr>
						<tr>
							<td align="right">Transaction Type Description <span class="mandatory">*</span></td>  
							<td><input type="text" id="transactionTypeDesc" name="transactionTypeDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40" /></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
				<% 				if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){%>	
										<input type="button" value="View History" onclick="viewHistory()" />
										<input name="update" type="submit" value="update" id="update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset"  value="Reset" onclick="loadValues();"/>
				<%					}
								} else {%>               
									<input name="save" type="submit" id="save" value="save" onclick="set('save');"/> 
									<input type="reset" id="reset" name="reset"  value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
				<% 				}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="transactionTypeId" id="transactionTypeId"/>
								<input type="hidden" name="description" id="description"/>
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