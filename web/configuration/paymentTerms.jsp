<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterPaymentTermsLineitemTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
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
				document.insertForm.dispatch.value=target;		 
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value=document.getElementById('paymentTermsCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Payment Term Code&id='+value+'&tbl=master_payment_terms_lineitem_tbl','127','width=500,height=300');
				targetWin.focus();
			}	
			
			function addRowToTable() { 
				var tbl = document.getElementById('tablecssd');
				var lastRow = tbl.rows.length;	   		  
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				var cell1 = row.insertCell(0);
				var checkBtn = document.createElement('input');
				checkBtn.type = 'CheckBox';
				checkBtn.name = 'checkBtn'+ iteration;
				checkBtn.id = 'checkBtn'+ iteration;
				checkBtn.value=iteration;
				cell1.appendChild(checkBtn);
				var cell2 = row.insertCell(1);
				var el2 = document.createElement('input') ;
				el2.className	=	"input_field_small validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]";
				el2.type = 'text';
				el2.size =11;
				el2.name = 'paymentDays' + iteration;
				el2.id = 'paymentDays' + iteration;
				el2.value ="";
				el2.maxLength=6;
				cell2.appendChild(el2); 
				var cell3 = row.insertCell(2);
				var el1 = document.createElement('input');
				el1.className	=	"input_field_medium validate[required,custom[number],minSize[1],maxSize[5]]";
				el1.type = 'text';
				el1.size =11;
				el1.name = 'paymentDiscountPercentage' + iteration;
				el1.id = 'paymentDiscountPercentage' + iteration;
				el1.value ="";
				el1.maxLength=6;
				cell3.appendChild(el1);
				var cell4 = row.insertCell(3);
				var el4 = document.createElement('input');
				el4.className	=	"input_field_large validate[required,custom[onlyLetterSp],maxSize[40]]";
				el4.type = 'text';
				el4.name = 'paymentTermsDesc' + iteration;
				el4.id = 'paymentTermsDesc' + iteration;
                el4.value ="";
				el4.size =75;
				el4.maxLength=75;
				cell4.appendChild(el4);		 		
				document.insertForm.payTermsTbllength.value=lastRow; 
			}
			
			function validate() {
				var mlastRow = document.getElementById('tablecssd').rows.length-1;	
				for(var i=1 ;i<=mlastRow;i++) {		
					var flag;
					if(document.getElementById("checkBtn"+i).checked == false) {				
						flag = false;
					}else{
						flag=true;
					}
					if(flag==true){
						flag=true;
						break;
					}
				}
				if(flag == false) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'PAYMENT TERM', 
						message:  'Please Check Atleast One Check box', 
						timeout:   2000 
					});
					return false;
				}
				for(var j=1 ;j<=mlastRow;j++) {	
					if(document.getElementById("checkBtn"+j).checked == true) {
					      document.getElementById("paymentDays"+j).className = "validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]";
						  document.getElementById("paymentDiscountPercentage"+j).className ="validate[required,custom[number],minSize[1],maxSize[6]]";
						  document.getElementById("paymentTermsDesc"+j).className ="validate[required,custom[onlyLetterSp],maxSize[40]]";
					}
				}				
				return true;
	        }
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	MasterPaymentTermsLineitemTbl form = new MasterPaymentTermsLineitemTbl();
				String msg	=	"";		
					String code1	=	"";	
				     String Id1	=	"";	
				
					if(request.getAttribute("status")	!=	null) {
					msg = (String)request.getAttribute("status");%>	
					jQuery.blockUI( { 
						theme:     true, 
						title:    'PAYMENT TERM', 
						message:  '<%=msg%>', 
						timeout:   2000 
				});<%}%>
				<%if(request.getAttribute("code")!=null && request.getAttribute("Id")!=null){%>
			var ss='<%=(String)request.getAttribute("code")%>';
			var ss2=<%=request.getAttribute("Id")%>;
					document.getElementById('paymentTermsCode').value=ss;	
						document.getElementById('paymentTermsId').value=ss2;
				<%}%>
				});
			
		</script>	
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Payment Terms</h3>    
				</div>
				<form id="insertForm" name="insertForm" action="paymentTermsAction.do" method="post">	
					<table width="100%">  				
						<tr>
							<td width="50%" align=right>Payment Term Code<span class="mandatory">*</span></td>
							<td width="50%"><input name="paymentTermsCode" id="paymentTermsCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/>
							<input type="hidden" name="paymentTermsId" id="paymentTermsId" value="" />  </td>
						</tr>				
						<table border="0" width="100%" id="tablecssd">
							<tr class="hder">
								<td width="3%"></td>
								<td width="15%">Days</td>
								<td width="15%">Discount</td>
								<td width="50%">Description</td>
							</tr>		
							<%	ArrayList<MasterPaymentTermsLineitemTbl> list = null;
								int i=1;
								if(request.getAttribute("PaymentTermsList")!=null) {
									list =(ArrayList)request.getAttribute("PaymentTermsList");  
									if(list.size()>0) {
										Iterator it = list.iterator();					
										while(it.hasNext())	{
											MasterPaymentTermsLineitemTbl vo = (MasterPaymentTermsLineitemTbl)it.next();	%> 	
											<tr>
												<td width="3%" align="left"><input type="checkbox" name="checkBtn<%=i%>" id="checkBtn<%=i%>" checked /></td>  	 
												<td width="15%" align="left"><input type="text" name="paymentDays<%=i%>" id="paymentDays<%=i%>" value="<%=vo.getPaymentDays()%>" size="11" maxlength="6"/> </td> 	
												<td width="15%" align="left"><input type="text" name="paymentDiscountPercentage<%=i%>" id="paymentDiscountPercentage<%=i%>" value="<%=vo.getPaymentDiscountPercentage()%>" size="11" maxlength="6"/></td>  
												<td width="50%" align="left"><input type="text" name="paymentTermsDesc<%=i%>" id="paymentTermsDesc<%=i%>" value="<%=vo.getPaymentTermsDesc()%>" size="75" maxlength="75"/>
												<input type="hidden" name="termsLineitemId<%=i%>" id="termsLineitemId<%=i%>" value="<%=vo.getTermsLineitemId()%>" /> </td>  
												
											</tr>											
							<% 				i++;
										}
									}%>
									<input type="hidden" name="newLength" id="newLength" value="<%=i-1%>" /> </td>  
							<%	} %>			
						</table>	
						<input type="hidden" name="saveCount" id="saveCount"/>
						<table width="100%">	 
							<tr>
								<td class=tblFooters align=right colSpan=5>	
								<input type="button" name="add" value="Add" onclick="addRowToTable();"/>
								<% if(request.getAttribute("buttonText")!=null) {	
									 if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" /> 
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('update'); return validate()"/>	
										<input type="submit" id="reset" name="reset" value="Reset" onclick="$('#insertForm').validationEngine('hideAll');set('reset');"/>
								<%	 }
								   }else { 	%>
										<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save');return validate()" />
										<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#insertForm').validationEngine('hideAll');"/>										
								<% } %>
								<input type="hidden" name="dispatch" id="dispatch"/></td>
								<input type="hidden" id="payTermsTbllength" name="payTermsTbllength" value=""/>  
								 <input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="genTime" id="genTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</tr>
						</table>
					</table>  
				</form>
			</div>
		</div>
	</body>