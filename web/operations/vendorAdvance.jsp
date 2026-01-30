<%@page import="com.cgsl.neura.bean.AccoutPaybleTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.VendorAdvanceLineItemsTbl"%>
<%@ page import="com.cgsl.neura.bean.MmfiTransItemPostTbl"%>
<%@ page import="com.cgsl.neura.bean.RoleAssignmentItemsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%-- <jsp:useBean id="form" class="com.cgsl.neura.bean.VendorAdvanceHeaderTbl" scope="page" /> --%>
<% Utility util 	= 	Utility.getInstance(); %>	
	<head>
	<script type="text/javascript" src="js/ajax.js"></script>
	<script type="text/javascript" src="js/mmfiDetails.js"></script>
		<script>		
			function set(target) {
				document.saveForm.dispatch.value=target;		
			}
			<%  TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request); %>
			
			$(function(){
				$(function() {
				  $('#docDate').datepicker({ 
					 	//minDate: 0,
						dateFormat: 'dd/mm/yy',
						
				   });
				   $('#postDate').datepicker({ 
						//minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#valDate').datepicker({ 
						minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#documentDateFrom').datepicker({ 
						//minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#documentDateTo').datepicker({ 
						//minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#valueDate1').datepicker({ 
						//minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				});
			})
			
			function addRowToTableFun() {
					//addRowToTable('Debit');
					addRowToTable();
			}
			function addRowToTable() {
				var tbl = document.getElementById('tblPosting');
				var lastRow = tbl.rows.length-1;
				var iteration = lastRow; 
				var row = tbl.insertRow(lastRow); 
				// create a new cell  --0
				var cell1 = row.insertCell(0);
				var el1 = document.createElement('Select');
				el1.name = 'postingKey' + iteration;
				el1.id = 'postingKey' + iteration;
				el1.className	=	"input_field_text validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el1.options.add(objOption) 
				var objOption1 = document.createElement('option') ;				
				objOption1.text="Debit"; 
				objOption1.value="Debit";
				el1.options.add(objOption1) 				
				var objOption2 = document.createElement('option') ;  
				objOption2.text="Credit"; 
				objOption2.value="Credit";
				el1.options.add(objOption2) 
				cell1.appendChild(el1); 
				
				/*var cell1 = row.insertCell(0);
				var el1  = document.createElement('input');
				el1.type = 'text';
				el1.name = 'postingKey' + iteration;
				el1.id   = 'postingKey' + iteration;
				el1.value     = val;
				el1.readOnly  = true;
				el1.className	=	"input_field_text validate[required]";
				//el3.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]";
				cell1.appendChild(el1);*/
				
				
				// create a new cell  --1
				var cell2 = row.insertCell(1);
				var el2 = document.createElement('Select');
				el2.name = 'accountType' + iteration;
				el2.id = 'accountType' + iteration;
				el2.className	=	"input_field_text validate[required]";
				//var objOption = document.createElement('option') ;  
				//objOption.text="Select"; 
				//objOption.value="";
				//el2.options.add(objOption) 
				<%try {		
					Hashtable ht			=	util.getAccountTypeList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					Integer id = 0; String desc	=	"";
					for(int i=0;i<listOfIds.size();i++)	{
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString();%>
						var objOption1 = document.createElement('option');  
					<%	if(id==1011){ %>
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el2.options.add(objOption1) 
					<% } %>	
				 <% } 
				}catch(Exception ex){ex.printStackTrace();} %>	
				//el2.onchange=function (){getGLAccount(this.value,'glAccountId',iteration)};
				cell2.appendChild(el2); 
				// create a new cell  --2
				var cell3 = row.insertCell(2);
				var el3 = document.createElement('Select');
				el3.name = 'vendorId' + iteration;
				el3.id = 'vendorId' + iteration;
				el3.className	=	"input_field_text validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el3.options.add(objOption);
				<% try {		
					Hashtable ht			=	util.getVenderList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					String id = ""; String desc	=	"";
					for(int i=0;i<listOfIds.size();i++)	{
						id = listOfIds.get(i).toString();
						//System.out.println("****add rows*****"+id);
						desc = ht.get(id).toString();%>
						var objOption1 = document.createElement('option');  
						objOption1.text="<%=desc%>"; 
						objOption1.value="<%=id%>";
						el3.options.add(objOption1);
				 <% } 
				}catch(Exception ex){ex.printStackTrace();} %>	
				cell3.appendChild(el3);
				// create a new cell  --3
				var cell4 = row.insertCell(3);
				var el4  = document.createElement('input');
				el4.type = 'text';
				el4.name = 'amount' + iteration;
				el4.id   = 'amount' + iteration;
				el4.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1]]]";
				cell4.appendChild(el4);
				// create a new cell  --4
				var cell5 = row.insertCell(4);
				var el5 = document.createElement('Select');
				el5.name = 'costCenterId' + iteration;
				el5.id = 'costCenterId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el5.options.add(objOption); 
				<% try {		
					Hashtable ht			=	util.getCostCenterList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					Integer id = 0; String desc	=	"";
					for(int i=0;i<listOfIds.size();i++)	{
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString();%>
						var objOption1 = document.createElement('option');  
						objOption1.text="<%=desc%>"; 
						objOption1.value="<%=id%>";
						el5.options.add(objOption1);
				 <% } 
				}catch(Exception ex){ex.printStackTrace();} %>	
				cell5.appendChild(el5);
				// create a new cell  --5
				var cell6 = row.insertCell(5);
				var el6 = document.createElement('Select');
				el6.name = 'profitCenterId' + iteration;
				el6.id = 'profitCenterId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el6.options.add(objOption); 
				<% try {		
					Hashtable ht			=	util.getProfitCenterList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					Integer id = 0; String desc	=	"";
					for(int i=0;i<listOfIds.size();i++)	{
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString();%>
						var objOption1 = document.createElement('option');  
						objOption1.text="<%=desc%>"; 
						objOption1.value="<%=id%>";
						el6.options.add(objOption1) 
				 <% } 
				}catch(Exception ex){ex.printStackTrace();} %>	
				cell6.appendChild(el6);
				
			/*	var cel71 = row.insertCell(6);
				var el7   = document.createElement('input');
				el7.type  = 'text';
				el7.name  = 'splglAcc' + iteration;
				el7.id    = 'splglAcc' + iteration;
				el7.value = 'A';
				el7.readOnly    =    true;
				el7.className	=	"input_field_text validate[required]";
				cel71.appendChild(el7); */
				
				var cell61 = row.insertCell(6);
				var el61 = document.createElement('img');
				el61.name = 'del'+ iteration;
				el61.id =  iteration;
				el61.src="images/delete.png";				
				el61.onclick = function(event){deleteConditionRows(event.target.id)};
				cell61.appendChild(el61);	
				document.saveForm.tablelength.value	=	iteration;
				$("#saveForm").validationEngine();
			}
			
			function deleteConditionRows(event) {
				var index= event;
				//alert(index);
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('tblPosting');
								var length  	= 	tbl.rows.length-1;
								if(length>2){
									document.getElementById("tblPosting").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('postingKey'+i).id					=	'postingKey' + j;
											document.getElementById('postingKey'+j).name				=	'postingKey' + j;
											document.getElementById('accountType'+i).id					=	'accountType' + j;
											document.getElementById('accountType'+j).name				=	'accountType' + j;
										    document.getElementById('vendorId'+i).id					=	'vendorId' + j;
											document.getElementById('vendorId'+j).name					=	'vendorId' + j;
											document.getElementById('amount'+i).id						=	'amount' + j;
											document.getElementById('amount'+j).name					=	'amount' + j;
											document.getElementById('costCenterId'+i).id				=	'costCenterId' + j;
											document.getElementById('costCenterId'+j).name				=	'costCenterId' + j;
											document.getElementById('profitCenterId'+i).id				=	'profitCenterId' + j;
											document.getElementById('profitCenterId'+j).name			=	'profitCenterId' + j;
										//	document.getElementById('splglAcc'+i).id					=	'splglAcc' + j;
										//	document.getElementById('splglAcc'+j).name					=	'splglAcc' + j;
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'del' + j;
											document.getElementById(j).onclick						=	function(event){deleteConditionRows(event.target.id)};
										}(i));
									}
									document.getElementById('tablelength').value			=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('tablelength').value > 1){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}
			
			function validation() {
				var mlastRow = document.getElementById('tblPosting').rows.length-1;	
				var flag = false;
				for(var i=1 ;i<=mlastRow;i++) {									
					if(document.getElementById("checkBtn"+i).checked == false) {										
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Posting Period', 
							message:  'Please Check Atleast One Check box', 
							timeout:   2000 
						});	
						return false;						
					}else{
						$('#checkBtn'+i).addClass("validate[optional]");
						$('#langid'+i).addClass("validate[required]");
						$('#fiscalMonth'+i).addClass("validate[required,custom[onlyLetters,minSize[1],maxSize[3]]]");
						$('#fiscalDay'+i).addClass("validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]");
						$('#period'+i).addClass("validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]");
						$('#description'+i).addClass("validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]");
						$('#yearShift'+i).addClass("validate[required,custom[integer],minSize[1],maxSize[2]]");				
						return true;
					}					
				}				
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls					   
			<%  String msg	=	"";	
				if(request.getAttribute("status")	!=	null) {
					msg = (String)request.getAttribute("status"); 
					if(request.getAttribute("DOCUMENTID") != null) {
						String receptNo=(String)request.getAttribute("DOCUMENTID").toString(); %>
					<%-- jQuery.blockUI( { 
						theme:     true, 
						title:    'Journal Voucher', 
						message:  '<%=msg%>', 
						timeout:   2000 
					}); --%>
					receipt('<%=receptNo%>');
			<%  }
				}
				VendorAdvanceLineItemsTbl form = new VendorAdvanceLineItemsTbl();
				if(request.getAttribute("vendorAdvList")	!=	null) {
					ArrayList<VendorAdvanceLineItemsTbl> list   =	(ArrayList<VendorAdvanceLineItemsTbl>)request.getAttribute("vendorAdvList");
					Iterator it    									=  	list.iterator();
					while(it.hasNext()) {
						form  = (VendorAdvanceLineItemsTbl)it.next();
					}
					String docDate  = 	"";
					String postDate =	"";
					if(form.getVendorAdvanceHeaderTbl()!=null){
						docDate  = util.convertDateFormat(form.getVendorAdvanceHeaderTbl().getDocumentDate());
						postDate = util.convertDateFormat(form.getVendorAdvanceHeaderTbl().getPostingDate()); %>
						document.getElementById("docDate").value 	= 	'<%=docDate%>';
						document.getElementById("postDate").value 	= 	'<%=postDate%>';
						document.getElementById("invoiceId").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getVendorAdvanceHeaderId()%>';
						document.getElementById("period").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getPeriod()%>';
						document.getElementById("reference").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getReference()%>';
						document.getElementById("fiscalyear").value = 	'<%=form.getVendorAdvanceHeaderTbl().getFiscalYear()%>';
					<%  if(form.getVendorAdvanceHeaderTbl()!=null && form.getVendorAdvanceHeaderTbl().getMasterGlAccountTbl()!=null){ %>
							document.getElementById("account").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getMasterGlAccountTbl().getGlAccountId()%>';
					<%	} if(form.getVendorAdvanceHeaderTbl().getSpecialGlAccountIndicator()!=null){ %>
							document.getElementById("specialGlAccountIndicator").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getSpecialGlAccountIndicator()%>';
					<%	} if(form.getVendorAdvanceHeaderTbl().getBusinessArea()!=null){ %>
							document.getElementById("businessArea").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getBusinessArea()%>';
					<%	} if(form.getVendorAdvanceHeaderTbl().getBankCharges()!=null){ %>
							document.getElementById("bankCharges").value 	= 	'<%=df.format(form.getVendorAdvanceHeaderTbl().getBankCharges())%>';
					<%	} if(form.getVendorAdvanceHeaderTbl().getLcAmount()!=null){ %>
							document.getElementById("lcAmount").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getLcAmount()%>';
					<%	} if(form.getVendorAdvanceHeaderTbl().getLcBankCharges()!=null){ %>
							document.getElementById("lcBankCharges").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getLcBankCharges()%>';
					<%	} if(form.getVendorAdvanceHeaderTbl().getValueDate()!=null){
							String valueDate = util.convertDateFormat(form.getVendorAdvanceHeaderTbl().getValueDate()); %>
							document.getElementById("valueDate1").value 	= 	'<%=valueDate%>';
					<%	} if(form.getVendorAdvanceHeaderTbl().getProfitCenter()!=null){ %>
							document.getElementById("profitCenter").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getProfitCenter()%>';
					<%	} if(form.getVendorAdvanceHeaderTbl().getText()!=null){ %>
							document.getElementById("text").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getText()%>';
					<%	}  if(form.getVendorAdvanceHeaderTbl().getAssignment()!=null){ %>
							document.getElementById("assignment").value 	= 	'<%=form.getVendorAdvanceHeaderTbl().getAssignment()%>';
					<%	}  %>
						
	
						//document.getElementById("tablelength").value= 	'<%=list.size()%>';  
				<%	}	%>   
					      
			<%	} else { %>
					//addRowToTable('Debit');
					addRowToTable();
			<%	}if(request.getAttribute("mmfiList")	!=	null) {
					ArrayList<MmfiTransItemPostTbl> list1   =	(ArrayList<MmfiTransItemPostTbl>)request.getAttribute("mmfiList");
					Iterator it    						   =  	list1.iterator();
					int ep=1; %>
					document.getElementById('glviewId').style.display	=	"table";
				<%	while(it.hasNext()) {
						MmfiTransItemPostTbl form1  = (MmfiTransItemPostTbl)it.next(); %>
						addRowOfMMFIDetails();
				<%		    if(form1.getMmfiTransHeaderPostTbl()!=null){   %>
							document.getElementById("docID<%=ep%>").innerHTML  	 = 	'<%=form1.getMmfiTransHeaderPostTbl().getDocumentId()%>';
				<%			if(form1.getMmfiTransHeaderPostTbl().getDocumentDate()!=null){   %>
								document.getElementById("docDate<%=ep%>").innerHTML  	 = 	'<%=util.convertDateFormat(form1.getMmfiTransHeaderPostTbl().getDocumentDate())%>';
				<%			} if(form1.getMmfiTransHeaderPostTbl().getPostingDate()!=null){   %>
								document.getElementById("posDate<%=ep%>").innerHTML  	 = 	'<%=util.convertDateFormat(form1.getMmfiTransHeaderPostTbl().getPostingDate())%>';
				<%			} if(form1.getPostingKey()!=null){   %>
								document.getElementById("posKey<%=ep%>").innerHTML  	 = 	'<%=form1.getPostingKey()%>';
				<%			} if(form1.getMasterGlAccountTbl()!=null){ 
								String vendDownAdvDesc	=	"";
								vendDownAdvDesc		=	util.getVendDownPayRecon(form1.getMasterGlAccountTbl().getGlAccountId().toString());
								System.out.println("______________vendDownAdvDesc__________________"+vendDownAdvDesc);
								if(vendDownAdvDesc!=null){%>
									document.getElementById("glaccType<%=ep%>").innerHTML  	 = 	'<%=vendDownAdvDesc%>';
				<%				}else{%>	
									document.getElementById("glaccType<%=ep%>").innerHTML  	 = 	"";
				<%				}
							}if(form1.getAmount()!=null){   %>
								document.getElementById("amt<%=ep%>").innerHTML  	 = 	'<%=df.format(form1.getAmount())%>';
				<%			} if(form1.getMasterGlAccountTblRecon()!=null){   %>
								document.getElementById("recConType<%=ep%>").innerHTML  	 = 	'<%=form1.getMasterGlAccountTblRecon().getGlAccountLongDesc()%>';
				<%			}
						}
						ep++;%>
										
				<%	}%>
			 <% } Hashtable per		=	null;
				if(session.getAttribute("permission")!=null){ // for button level Permission
					per				=	(Hashtable)session.getAttribute("permission");
					if(per.containsKey(2176)){
						RoleAssignmentItemsTbl r	=	(RoleAssignmentItemsTbl)per.get(2176);//transaction id
						if(request.getAttribute("buttonText") != null) {
							if(r.getUpdatePermission()==1){ %>
								document.getElementById("update").disabled=false;
		<%					}else{ %>
								document.getElementById("update").disabled=true;
						<%	} 
						}
					}
				}	%>
			});
			
			function checkingValidations(){
			/*	var len	=	document.getElementById("tablelength").value;
				var damount	=	0;
				var camount	=	0;
				var flagD	=	false;
				var flagC	=	false;
				for(var i=1;i<=len; i++) {
					if(document.getElementById("postingKey"+i).value !="" ){
						if(document.getElementById("postingKey"+i).value =='Debit'){
							if(document.getElementById("amount"+i).value !="" ){
								damount	=	damount + parseInt(document.getElementById("amount"+i).value);
							}
							flagD	=	true;
						}
						if(document.getElementById("postingKey"+i).value =='Credit'){
							if(document.getElementById("amount"+i).value !="" ){
								camount	=	camount + parseInt(document.getElementById("amount"+i).value);
							}
							flagC	=	true;
						}
					}
				}//for
				//alert("-damount--"+damount+"--camount--"+camount);
				if(flagD==true && flagC==true){
					if(camount==0 || damount==0 ){
						jQuery.blockUI( { 
								theme:     true, 
								title:    'Journal Voucher', 
								message:  'Please Enter Credit  and Debit Amounts', 
								timeout:   2000 
							});
							return false;
					}
					if(camount!=0 && damount!=0 ){
						if(camount==damount ){
						} else {
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Journal Voucher', 
								message:  'Debit And Credit Amount Should Be Equal', 
								timeout:   2000 
							});
							return false;
						}
					} else {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Journal Voucher', 
							message:  'Please Enter Amounts', 
							timeout:   2000 
						});
						return false;
					}
				} else {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Journal Voucher', 
							message:  'Please Select Debit and Credit', 
							timeout:   2000 
						});
						return false;
				} */
				return true;
			}
			
			
			function receipt(receiptNo) {
				var queryString 	= 	"";	
				// var pid				= 	document.getElementById("invoiceId").value;	 
				queryString 		= 	queryString +"receiptNo="+receiptNo;   
				MM_openBrWindow('vendoradvancereceipt.jsp?'+queryString,'','width=750,height=900');	  
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Vendor Advance</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="vendorAdvAction.do"  method="post">	  
					<table width="100%" border="0">
							<tbody>
									<tr>
										<td align="right">Document Date<span class="mandatory">*</span></td> 	
										<td>
										    <input type="hidden" id="invoiceId" value="" name="invoiceId" />
											<input type="text" id="docDate" value="" class="input_field_small validate[required,custom[custdate]] text-input datepicker" name="docDate" size="10" maxlength="10"/>
										</td>
										<td align="right">Company Code<span class="mandatory">*</span></td> 	
										<td>
											<select class="input_field_mdropdown validate[required]" id="serviceEntityId" name="serviceEntityId" onchange="getCurrency(this.value)"/>            
												<option value="">Select</option>
									<% 			try {	    
													Hashtable ht		= 	util.getServiceEntityList();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													Integer id			=	0; 
													String desc			=	"";
													int serviceEntityId	=	0;
													if(form.getVendorAdvanceHeaderTbl()  != null) {
														serviceEntityId	=	form.getVendorAdvanceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityId(); 
													}
													for(int i=0;i<listOfIds.size();i++) {
														id 				= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 			= 	ht.get(id).toString();
														if(serviceEntityId == id) {	%>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
									<%					} else {	%>
															<option value="<%=id%>" > <%=desc%></option>
									<% 					}				
													}
												} catch (Exception e) {
													e.printStackTrace();
												} 	%>
											</select>											
										</td>
										<td align="right">Transaction Type <span class="mandatory">*</span></td> 	
										<td><select class="input_field_mdropdown validate[required]" id="transactionTypeID" name="transactionTypeID" />            
												<option value="">Select</option>
									<% 			try {	    
													Hashtable ht		= 	util.getTransactionTypeList();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													Integer id			=	0; 
													String desc			=	"";
													int transId			=	0;
													if(form.getVendorAdvanceHeaderTbl() != null) {
														transId	=	form.getVendorAdvanceHeaderTbl().getMasterTransactionTypesTbl().getTransactionTypeId(); 
													}
													for(int i=0;i<listOfIds.size();i++) {
														id 				= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 			= 	ht.get(id).toString();
														if(transId == id) {	%>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
									<%					} else {	%>
															<option value="<%=id%>" > <%=desc%></option>
									<% 					}				
													}
												} catch (Exception e) {
													e.printStackTrace();
												} 	%>
											</select>	
											</td>
									</tr>
									<tr>
										<td align="right">Posting Date<span class="mandatory">*</span></td> 	
										<td><input type="text" id="postDate" name="postDate"  value="" class="input_field_small validate[required,custom[custdate]] text-input datepicker" onchange="getPeriodFiscalInvoice(document.getElementById('postDate').value,document.getElementById('serviceEntityId').value)" size="10" maxLength="10"  />
											<!--<input type="button" id="post" name="post" value="Get Fiscal Year" onclick="getPeriodFiscalInvoice(document.getElementById('postDate').value,document.getElementById('serviceEntityId').value)">--></td>
										<td align="right">Period</td> 	
										<td><input type="text" id="period" name="period" value="" maxLength="2" size="2" class="input_field_small"  /> &nbsp;&nbsp;Fiscal Year &nbsp;<input type="text" id="fiscalyear" class="input_field_small"  name="fiscalyear" maxLength="4" size="4"/>		</td>
										<td align="right">Currency<span class="mandatory">*</span></td> 	
										
									<TD ><select id="currencyId" name="currencyId" class="input_field_mdropdown validate[required]">
									 <OPTION value="">Select</OPTION>
										<% try{
										 Hashtable ht= util.getCurrencyList();
										 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 Integer id=0; String desc="";int countryId=0;
										 if(form.getVendorAdvanceHeaderTbl() != null) {
											countryId		=	form.getVendorAdvanceHeaderTbl().getMasterCurrencyTbl().getCurrencyId();
										} 
										 for(int i=0;i<listOfIds.size();i++){
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==countryId){ %>
											   <option selected="true" value="<%=id%>"> <%=desc%></option>
											  <% }else {  %>
												  <option value="<%=id%>"> <%=desc%></option>
											  <%    }	
									   
									 } }catch(Exception ex){ex.printStackTrace();} %>	
									  </SELECT></TD>
									</tr>	
									<tr>
										<td align="right">Reference</td> 	
										<td><input type="text" id="reference" name="reference" value="" class="input_field_small validate[optional]" size="10" maxLength="10"  />
										</td>
										<td align="right">Spl G/L Account Indicator</td> 	
										<td><input type="text" id="specialGlAccountIndicator" name="specialGlAccountIndicator" value="Advance received" class="input_field_small validate[optional]" size="10" maxLength="50" readonly="true"  />
										</td>
									</tr>
						
								</tbody>	
					</table>
					<table width="100%">
						<tr>
							<td colspan="7">
								<fieldset class="step">
									<legend>Bank/Cash</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right">Account </td> 
							<td align="left">
								<select class="input_field_mdropdown validate[required]" id="account" name="account" />            
									<option value="">Select</option>
						<% 			try {	    
										//Hashtable ht		= util.getGlAccountByAccountType(1011);
										Hashtable ht		= util.getGlAccountByAccountType(1013);
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										int id			=	0; 
										String desc		=	"";
										int currId	=	0;										
										for(int i=0;i<listOfIds.size();i++) {
											id 				= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 			= 	ht.get(id).toString(); %>
											<option value="<%=id%>" > <%=desc%></option>
						<% 				}
									} catch (Exception e) {
										e.printStackTrace();
									} 	%>
								</select>	
							</td>
							<td align="right">Bank Charges </td> 	
							<td><input type="text" id="bankCharges" class="input_field_small validate"  name="bankCharges"/></td>
							<td align="right">Value Date </td> 	
							<td><input type="text" id="valueDate1" class="input_field_small validate"  name="valueDate1"/></td>
						</tr>
						<tr>
							<td align="right">Text </td> 	
							<td><input type="text" id="text" class="input_field_small validate"  name="text"/></td>
							<td></td> 	
							<td></td>
							<td></td> 	
							<td></td>
						</tr>
					<!--	<tr>
							<td align="right">Account </td> 	
							<td><input type="text" id="account" class="input_field_small"  name="account"/></td>
							<td align="right">Business </td> 	
							<td><input type="text" id="businessArea" class="input_field_small validate"  name="businessArea"/></td>
							<td align="right">Amount </td> 	
							<td><input type="text" id="amount" class="input_field_small validate"  name="amount"/></td>
						</tr>
						<tr>
							<td align="right">Bank Charges </td> 	
							<td><input type="text" id="bankCharges" class="input_field_small validate"  name="bankCharges"/></td>
							<td align="right">LC Account</td> 	
							<td><input type="text" id="lcAmount" class="input_field_small validate"  name="lcAmount"/></td>
							<td align="right">LC Bank Charges </td> 	
							<td><input type="text" id="lcBankCharges" class="input_field_small validate"  name="lcBankCharges"/></td>
						</tr>
						<tr>
							<td align="right">Value Date </td> 	
							<td><input type="text" id="valueDate1" class="input_field_small validate"  name="valueDate1"/></td>
							<td align="right">Profit Center </td> 	
							<td><input type="text" id="profitCenter" class="input_field_small validate"  name="profitCenter"/></td>
							<td align="right">Text </td> 	
							<td><input type="text" id="text" class="input_field_small validate"  name="text"/></td>
						</tr>
						<tr>
							<td align="right">Assignment </td> 	
							<td><input type="text" id="assignment" class="input_field_small validate"  name="assignment"/></td>
							<td></td> 	
							<td></td>
							<td></td> 	
							<td></td>
						</tr> -->
						<tr align="left">
							<td colspan="7"  align="left">
								<fieldset class="step">
									<legend>Line Item</legend>
								</fieldset>
							</td>
						</tr>
					</table>
					<table width="100%" id="tblPosting" border="0">	 
						<tr class="hder">
							<td width="10%">Posting Key<span class="mandatory">*</span></td>
							<td width="15%">Account Type<span class="mandatory">*</span></td>
							<td width="12%">Account<span class="mandatory">*</span></td>
							<td width="11%">Amount<span class="mandatory">*</span></td>
							<td width="17%">Cost Center</td>
							<td width="17%">Profit Center</td>	
							<td width="17%">Delete</td>								
						</tr>
					<%	ArrayList<VendorAdvanceLineItemsTbl> list = null;
						int j=1;
						if(request.getAttribute("vendorAdvList")!=null) {
							list =(ArrayList)request.getAttribute("vendorAdvList");  
							if(list.size()>0) {
								Iterator it = list.iterator();					
								while(it.hasNext())	{
									VendorAdvanceLineItemsTbl vo = (VendorAdvanceLineItemsTbl)it.next();	%> 
						<tr>							
							
							<td><input type="text" id="postingKey<%=j%>" name="postingKey<%=j%>" value="<%=vo.getPostingKey()%>" class="input_field_medium validate[required]" /></td>
							<td>
								<select id="accountType<%=j%>" name="accountType<%=j%>" class="input_field_mdropdown validate[required]" onChange="getGLAccount(this.value,'glAccountId',<%=j%>)">
								<option value="">Select</option>
								<% try {
									Hashtable ht		= 	util.getAccountTypeList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									int  glid=0;String desc="";int accTypeId=0;
									 if(vo.getMasterAccountTypeTbl()!=null) {
										accTypeId=vo.getMasterAccountTypeTbl().getAccountTypeId();
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		=	ht.get(glid).toString();	 
												if(glid==accTypeId) {		%>
													<option value="<%=glid%>" selected> <%=desc%></option>
										<%		}
											else {	%>
												<option value="<%=glid%>"> <%=desc%></option>
										<% 	}
										}
									}
								}catch(Exception ex) {
									ex.printStackTrace();
								}	 %>
							 </select>
							</td>	
							<td>
								<select id="vendorId<%=j%>" name="vendorId<%=j%>" class="input_field_mdropdown validate[required]" >
								<option value="">Select</option>
								<% try {
									Hashtable ht		= 	util.getVenderList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									String aid="";String desc="";String accTypeId = "";
									if(vo.getMasterVendorTbl()!=null) {
										accTypeId= vo.getMasterVendorTbl().getVendorId();
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											aid = listOfIds.get(i).toString();
											desc 	=	ht.get(aid).toString();	 
											if(aid.equals(accTypeId)) {		%>
												<option value="<%=aid%>" selected> <%=desc%></option>
										<%	}else {	%>
												<option value="<%=aid%>"> <%=desc%></option>
										<% 	}
										}
									}
								}catch(Exception ex) {
									ex.printStackTrace();
								}	 %>
							 </select>
							</td>
							<td><input type="text" id="amount<%=j%>" name="amount<%=j%>" value="<%=df.format(vo.getAmount())%>" class="input_field_medium validate[required]" /></td>
							<td>							
								<select id="costCenterId<%=j%>" name="costCenterId<%=j%>" class="input_field_mdropdown" width="60px">
								<option value="">Select</option>    
							<% 	try{
									Hashtable ht= util.getCostCenterList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int cId=0;									
									if(vo.getMasterCostCenterTbl()!=null) {
										cId=vo.getMasterCostCenterTbl().getCostCenterId();
									}
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
											id   = Integer.parseInt(listOfIds.get(i).toString());		    			    	
											desc = ht.get(id).toString();
											if(cId == id){%>
												<option  selected="true" value="<%=id%>"> <%=desc%></option>
									 <% 	}else {%>
												<option value="<%=id%>" > <%=desc%></option>
									  <%	}
										} 
									}
								 }catch(Exception ex){}%>     
								</select> 
							</td>	
							<td>
								<select id="profitCenterId<%=j%>" name="profitCenterId<%=j%>" class="input_field_mdropdown" >
								<option value="">Select</option>    
							<% 	try{
									Hashtable ht= util.getProfitCenterList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc=""; int pId = 0;
									if(vo.getMasterProfitCenterTbl()!=null) {
										pId =vo.getMasterProfitCenterTbl().getProfitCenterId();
									}
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++) {
											id   = Integer.parseInt(listOfIds.get(i).toString());		    			    	
											desc = ht.get(id).toString();
											if(pId == id){%>
												<option  selected="true" value="<%=id%>" > <%=desc%></option>
									 <% 	}else {%>
												<option value="<%=id%>" > <%=desc%></option>
									  <%	}
										} 
									}
								 }catch(Exception ex){}%>     
								</select> 
								<input type="hidden" id="lineItem<%=j%>" name="lineItem<%=j%>" value="<%=vo.getVendorAdvanceLineItemsId()%>" />
							</td>							
						</tr>	
						<% 				j++;
										}
									}
						} %>	
						<tr width="100%" >
							<td  colSpan="7">
								<table width="100%" id="glviewId" style="display:none;" >
									<tr align="left">
										<td colspan="7"  align="left"><fieldset class="step"><legend>G/L View</legend></fieldset></td>
									</tr>
								</table>
								<table width="100%" id="mmfiDetailsTbl">
									<input type="hidden" name="mmfiDetailsTblLength" id="mmfiDetailsTblLength" value="" /> 
								</table> 
							</td>
						</tr>
					</table>
					<table width="100%" >
						<tr width="100%">	
							<%  if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update") && request.getAttribute("Enable").equals("enabled")) { %>
									<th class="tblFooters" align="right" width="100%">
										<table width ="100%">
											<tr align="left">
												<td colspan="7"  align="left"><fieldset class="step"><legend>Cancel/Revert</legend></fieldset></td>
											</tr>
											<tr>
												<td align="left" >Reason for Reverse/Cancel</td>
												<td align="left" >
													<select id="reversibleReasonId" name="reversibleReasonId">
														<option value="">Select</option>    
											<% 			try {		
															Hashtable ht		= util.getMasterReverReasonList();
															ArrayList listOfIds =	(ArrayList) ht.get("Ids");
															int id			=	0;
															int reasonId	=	0;																
															String desc		=	"";
															if(form.getVendorAdvanceHeaderTbl()!= null && form.getVendorAdvanceHeaderTbl().getMasterReversibleReasonTbl() != null) {
																reasonId	=	form.getVendorAdvanceHeaderTbl().getMasterReversibleReasonTbl().getReversibleReasonId();
															}
															for(int i=0;i<listOfIds.size();i++) {
																id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 			= 	ht.get(id).toString();
																if(reasonId == id) {	%>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
											<%					} else {	%>
																	<option value="<%=id%>" > <%=desc%></option>
											<% 					}				
															}
														} catch (Exception e) {
															e.printStackTrace();
														} 	%>  
													</select> 
												</td>
												<td width="100%" align="right">
												<% if(request.getAttribute("canVal") !=null && request.getAttribute("canVal").equals("cancel")){ %>
													<input  name="cancel" type="submit" id="cancel" value="Cancel" onclick="set('cancel');" />
												<% }else{  %>
													<input  name="revert" type="submit" id="revert" value="Revert" onclick="set('revert');" />
												<% } %>
												</td>
												<td width="100%" align="right" colSpan="7">
													<input type="submit" id="update" name="update" value="Update" onclick="set('update');"/>
												</td>
											</tr>
										</table>
										</th>
							<%      }
								} else {  %> 
								<th class="tblFooters" align="right" colSpan="7">
									<table class="odd" width="100%">
										<tr>
											<td align="left"><input type="button" name="add" value="Add" onclick="addRowToTableFun();" /></td>
											<input type="hidden" name="tablelength" id="tablelength" value="1" /> 
										</tr>
									</table> 
									<input name="savepostingperiod" type="submit" id="savepostingperiod" value="Save" onclick="set('save');return checkingValidations();" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
								</th>
							<%  }  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						
						</tr>	 
					</table>
				</form>
			</div>
		</div>
	</body>