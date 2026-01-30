<%@page import="com.cgsl.neura.bean.MasterSchemeStrucBillsTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterSchemeStructureTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %> 

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request);
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterSchemeStrucBillsTbl" scope="page" />
<jsp:useBean id="form1" class="com.cgsl.neura.bean.MasterSchemeStructureTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000);
				document.saveForm.dispatch.value	=	target;	
				$('#saveForm').trigger('submit');
			}
			function addConditionRows() {
				var tbl 		= 	document.getElementById('schemeRateTypeBillHeadTbl');
				var lastRow	 	= 	tbl.rows.length-1;
				var iteration	= 	lastRow+1;
				var row 		= 	tbl.insertRow(iteration); 
				
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'billHeadsId' + iteration;
				el0.id 			= 	'billHeadsId' + iteration;
				el0.setAttribute('class','input_field_mdropdown validate[required]');
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption);
				<% 	try {
					Hashtable ht		=	util.getBillHeadList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					String id			=	"";
					String desc			=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 				= 	listOfIds.get(i).toString();
						desc 			= 	ht.get(id).toString();	  %>
						var objOption1 	= 	document.createElement('option') ;
						objOption1.text	=	"<%=desc%>"; 
						objOption1.value=	"<%=id%>";
						el0.options.add(objOption1) ;	
			<% 		} 
				} catch (Exception e) {
					e.printStackTrace();
				} 	%>
				cell0.appendChild( el0); 
				
				
				var cell1 		= 	row.insertCell(1);
				var el1 		= 	document.createElement('SELECT');
				el1.name 		= 	'deptId' + iteration;
				el1.id 			= 	'deptId' + iteration;
				el1.className	=	'input_field_mdropdown ' ;
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el1.options.add(objOption);
			<% 	try {
					Hashtable ht		=	util.getDepartmentListByCondition();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					Integer id			=	0;
					String desc			=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 				= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 			= 	ht.get(id).toString();	  %>
						var objOption1 	= 	document.createElement('option') ;
						objOption1.text	=	"<%=desc%>"; 
						objOption1.value=	"<%=id%>";
						el1.options.add(objOption1) ;	
			<% 		} 
				} catch (Exception e) {
					e.printStackTrace();
				} 	%>
				cell1.appendChild( el1); 
				
				var cell2 		= 	row.insertCell(2);
				var el2 		= 	document.createElement('input');
				el2.type		= 	'text';
				el2.name 		= 	'increment' + iteration;
				el2.id 			= 	'increment' + iteration;
				el2.setAttribute('class','input_field_mdropdown validate[custom[amount],maxSize[7]]');
				el2.maxlength	=	7;
				cell2.appendChild(el2);
				
				// var cell3 		=	row.insertCell(3);
				// var el3 		= 	document.createElement('input');
				// el3.type 		= 	'text';
				// el3.name 		= 	'incrementRoudedTo' + iteration;
				// el3.id 			= 	'incrementRoudedTo' + iteration;
				// el3.setAttribute('class','input_field_mdropdown validate[required]');
				// el3.onblur	=	function(){roundFun(this.value ,iteration)};
				// cell3.appendChild(el3);	
				
				// var cell4 		=	row.insertCell(4);
				// var el4 		= 	document.createElement('SELECT');
				// el4.name 		= 	'incrementRoudingType' + iteration;
				// el4.id 			= 	'incrementRoudingType' + iteration;
				// el4.setAttribute('class','input_field_mdropdown validate[required]');
				// var objOption	=	document.createElement('option') ;  
				// objOption.text	=	"Select"; 
				// objOption.value	=	"";
				// el4.options.add(objOption);				
				// var objOption1 	= 	document.createElement('option') ;
				// objOption1.text	=	"Lower Limit"; 
				// objOption1.value=	"Lower Limit";
				// el4.options.add(objOption1);		
				// var objOption2 = document.createElement('option') ;  
				// objOption2.text="Normal"; 
				// objOption2.value="Normal";
				// el4.options.add(objOption2);
				// var objOption3 = document.createElement('option') ;  
				// objOption3.text="Upper Limit"; 
				// objOption3.value="Upper Limit";
				// el4.options.add(objOption3);
				// cell4.appendChild(el4);	
				
				var cell5 		=	row.insertCell(3);
				var el5 		= 	document.createElement('input');
				el5.type 		= 	'text';
				el5.name 		= 	'disc' + iteration;
				el5.id 			= 	'disc' + iteration;
				el5.setAttribute('class','input_field_mdropdown validate[required,custom[amount],maxSize[7]]');
				el5.maxlength	=	7;
				cell5.appendChild(el5);	
				
				// var cell6 		=	row.insertCell(6);
				// var el6 		= 	document.createElement('input');
				// el6.type 		= 	'text';
				// el6.name 		= 	'discRoudedTo' + iteration;
				// el6.id 			= 	'discRoudedTo' + iteration;
				// el6.setAttribute('class','input_field_mdropdown validate[required]');
				// el6.onblur	=	function(){roundFun(this.value ,iteration)};
				// cell6.appendChild(el6);	

				// var cell7 		=	row.insertCell(7);
				// var el7 		= 	document.createElement('SELECT');
				// el7.name 		= 	'discRoudingType' + iteration;
				// el7.id 			= 	'discRoudingType' + iteration;
				// el7.setAttribute('class','input_field_mdropdown ');
				// var objOption	=	document.createElement('option') ;  
				// objOption.text	=	"Select"; 
				// objOption.value	=	"";
				// el7.options.add(objOption);				
				// var objOption1 	= 	document.createElement('option') ;
				// objOption1.text	=	"Lower Limit"; 
				// objOption1.value=	"Lower Limit";
				// el7.options.add(objOption1);		
				// var objOption2 = document.createElement('option') ;  
				// objOption2.text="Normal"; 
				// objOption2.value="Normal";
				// el7.options.add(objOption2);
				// var objOption3 = document.createElement('option') ;  
				// objOption3.text="Upper Limit"; 
				// objOption3.value="Upper Limit";
				// el7.options.add(objOption3);
				// cell7.appendChild(el7);	
				
				var cell8 		=	row.insertCell(4);
				var el8 		= 	document.createElement('input');
				el8.type 		= 	'text';
				el8.name 		= 	'serviceCharges' + iteration;
				el8.id 			= 	'serviceCharges' + iteration;
				el8.setAttribute('class','input_field_mdropdown validate[required,custom[amount],maxSize[7]]');
				el8.maxlength	=	7;
				cell8.appendChild(el8);	
				
				var cell9 = row.insertCell(5);
				var el9 = document.createElement('img');
				el9.name = 'del'+ iteration;
				el9.id =  iteration;
				el9.src="images/delete.png";				
				el9.onclick = function(event){deleteConditionRows(event.target.id)};
				cell9.appendChild(el9);
					
				var cell10 		=	row.insertCell(6);
				var el10 		= 	document.createElement('input');
				el10.type 		= 	'hidden';
				el10.name 		= 	'schemeRtTypeDtlsId' + iteration;
				el10.id 		= 	'schemeRtTypeDtlsId' + iteration;
				el10.maxLength   =    6;
				el10.setAttribute('class','input_field_medium validate[required,custom[amount],maxSize[6]]');
				cell10.appendChild(el10);	
				
				document.saveForm.schemeRateTypeStructureTblLength.value	=	iteration;
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			}

			$(function() {
				$('#fromDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });
			});
			function roundFun(val1,iteration){
				if(val1!=""){
					if(val1==0 || val1==5 || val1==10){
					}else{
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Scheme Rate Type Structure', 
				            message:  'Please Enter only 0/5/10', 
				            timeout:   2000 
						});
						document.getElementById('incrementRoudedTo'+iteration).value="";
					}
				}
			}
			function checkDecimal(val2,iteration)   
			{ 
				if(!isNaN(val2)){
					if(val2!=""){
						var decimal=   /^(\d{0,3})(\.\d{0,2})$/; 
						if(val2.match(decimal)){   
							return true;  
						}else{   
							alert('Please Enter valid Percentage...!'); 
							return false;  
						}  
					}
				}else{
					alert('Please Enter Valid Number...!');
				}
			} 
			function deleteConditionRows(event) {
				var index= event;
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
								var tbl 		= 	document.getElementById('schemeRateTypeBillHeadTbl');
								var length  	= 	tbl.rows.length;
								// if(length>2){
									document.getElementById("schemeRateTypeBillHeadTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('billHeadsId'+i).id				=	'billHeadsId' + j;
											document.getElementById('billHeadsId'+j).name			=	'billHeadsId' + j;
											document.getElementById('deptId'+i).id					=	'deptId' + j;
											document.getElementById('deptId'+j).name				=	'deptId' + j;
											document.getElementById('increment'+i).id				=	'increment' + j;
											document.getElementById('increment'+j).name				=	'increment' + j;
											document.getElementById('disc'+i).id					=	'disc' + j;
											document.getElementById('disc'+j).name					=	'disc' + j;
											document.getElementById('serviceCharges'+i).id			=	'serviceCharges' + j;
											document.getElementById('serviceCharges'+j).name		=	'serviceCharges' + j;
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'del' + j;
											document.getElementById(j).onclick						=	function(event){deleteConditionRows(event.target.id)};
										}(i));
									}
									document.getElementById('schemeRateTypeStructureTblLength').value			=	length-2;
								// }
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('schemeRateTypeStructureTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}


			function loadValues(reset) {
		<%		if(request.getAttribute("formBean") != null) {
					form1 	=	(MasterSchemeStructureTbl) request.getAttribute("formBean");
					if(form1!=null){						
						if(form1.getSchemeStructureId()!=null) {      %>
								$("#schemeStructureId").val('<%=form1.getSchemeStructureId()%>');
		<%				}if(form1.getMasterSchemeDetailsTbl()!=null) {  %>
							$("#schemeDetailsId option[value='<%=form1.getMasterSchemeDetailsTbl().getSchemeDetailsId()%>']").attr("selected","selected");
							$("#schemeDetailsId option[value!='<%=form1.getMasterSchemeDetailsTbl().getSchemeDetailsId()%>']").attr("disabled","disabled");
							
		<%				}if(form1.getMasterPayerCategoryTbl()!=null) {  %>
							$("#payerCategoryId option[value='<%=form1.getMasterPayerCategoryTbl().getPayerCategoryId()%>']").attr("selected","selected");
							$("#payerCategoryId option[value!='<%=form1.getMasterPayerCategoryTbl().getPayerCategoryId()%>']").attr("disabled","disabled");
							$("#payerId option[value!='']").attr("disabled","disabled");
		<%				}if(form1.getMsCustomerSpTbl()!=null) {  %>
							$("#payerId option[value='<%=form1.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
							$("#payerId option[value!='<%=form1.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
							$("#payerCategoryId option[value!='']").attr("disabled","disabled");
		<%				}if(form1.getServiceCharge()!=null) { 	  %>
							document.getElementById("serviceCharges").value			=	'<%=form1.getServiceCharge()%>';
							document.getElementById("serviceCharges").readOnly=true;
		<%				}if(form1.getLowerLimit()!=null) { 	  %>
							document.getElementById("lowerLimit").value			=	'<%=form1.getLowerLimit()%>';
							document.getElementById("lowerLimit").readOnly=true;
		<%				}if(form1.getUpperLimit()!=null) { 	  %>
							document.getElementById("upperLimit").value			=	'<%=form1.getUpperLimit()%>';
							document.getElementById("upperLimit").readOnly=true;
		<%				}if(form1.getPoint()!=null) { 	  %>
							document.getElementById("point").value			=	'<%=form1.getPoint()%>';
							document.getElementById("point").readOnly=true;
		<%				}if(form1.getDiscPer()!=null) { 	  %>
							document.getElementById("discPer").value			=	'<%=form1.getDiscPer()%>';
							document.getElementById("discPer").readOnly=true;
		<%				}if(form1.getValidityFrom()!=null) { 	  %>
							document.getElementById("fromDate").value				=	'<%=sdf.format(form1.getValidityFrom()) %>';
							$('#fromDate').attr('readonly',true).datepicker("destroy");
		<%				}if(form1.getValidityTo()!=null) { 	  %>
							document.getElementById("toDate").value					=	'<%=sdf.format(form1.getValidityTo()) %>';
		<%				}
						if(request.getAttribute("formBeanDetails")!=null){
							ArrayList mtrlist =(ArrayList)request.getAttribute("formBeanDetails");
							if(mtrlist!=null && mtrlist.size()>0){
								Iterator mit = mtrlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									MasterSchemeStrucBillsTbl childBean	=	(MasterSchemeStrucBillsTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionRows();
									}
				<%					if(childBean.getSchemeStrucBillsId()!=null){  %>
										document.getElementById("schemeRtTypeDtlsId<%=k%>").value	 =	'<%=childBean.getSchemeStrucBillsId()%>';
				<%					}if(childBean.getMasterBillHeadsTbl()!=null){  %>
										$("#billHeadsId<%=k%> option[value='<%=childBean.getMasterBillHeadsTbl().getBillHeadsCode()%>']").attr("selected","selected");
										$("#billHeadsId<%=k%> option[value!='<%=childBean.getMasterBillHeadsTbl().getBillHeadsCode()%>']").attr("disabled","disabled");
				<%					}if(childBean.getMasterDepartmentTbl()!=null){  %>
										$("#deptId<%=k%> option[value='<%=childBean.getMasterDepartmentTbl().getDeptId()%>']").attr("selected","selected");
										$("#deptId<%=k%> option[value!='<%=childBean.getMasterDepartmentTbl().getDeptId()%>']").attr("disabled","disabled");
				<%					}if(childBean.getIncrementPer()!=null){  %>
										document.getElementById("increment<%=k%>").value	 =	'<%=childBean.getIncrementPer()%>';
										document.getElementById("increment<%=k%>").readOnly=true;
				<%					}if(childBean.getDiscountPer()!=null){  %>
										document.getElementById("disc<%=k%>").value	 =	'<%=childBean.getDiscountPer()%>';
										document.getElementById("disc<%=k%>").readOnly=true;
				<%					}if(childBean.getServiceCharge()!=null){  %>
										document.getElementById("serviceCharges<%=k%>").value	 =	'<%=childBean.getServiceCharge()%>';
										document.getElementById("serviceCharges<%=k%>").readOnly=true;
				<%					}%>
										document.getElementById("<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
					}
				}else{ %>
					//addConditionRows();
			<%	}  %>
			}
			
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Scheme Structure Service', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				//addConditionRows('load');
				loadValues();
			});
			
			function disableOnChange(value,str){
				if(value == "" && str == 'payerId'){
					document.getElementById('payerCategoryId').disabled=false;
				}else if(value != "" && str == 'payerId'){
					document.getElementById('payerCategoryId').disabled=true;
					document.getElementById('payerCategoryId').value="";
				}
				if(value == "" && str == 'payerCategoryId'){
					document.getElementById('payerId').disabled=false;
				}else if(value != "" && str == 'payerCategoryId'){
					document.getElementById('payerId').disabled=true;
					document.getElementById('payerId').value="";
				}
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Scheme Rate Type Structure</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="schemeRateTypeStructureAction.do" method="post">			
					<table width="100%">
						<tr>
							<input type="hidden" id="schemeStructureId" name="schemeStructureId"/>
							
							<td align="right" width="20%">Scheme Rate Type<span class="mandatory">*</span></td>
							<td align="left" width="28%">
								<select id="schemeDetailsId" name="schemeDetailsId" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getSchemeRateStructureList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										int schemeRateTypeStructureId 		= 	0;											
										if(form1.getMasterSchemeDetailsTbl() != null) {
											schemeRateTypeStructureId		=	form1.getMasterSchemeDetailsTbl().getSchemeDetailsId(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(schemeRateTypeStructureId == id) {  %>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%							} else {  %>
													<option value="<%=id%>" > <%=desc%></option>
					<%							}
											} 
										}
									} catch (Exception e) {
										e.printStackTrace();
									}	%>
								</select>
							</td>
						
							<td align="right">Payer Category</td>
							<td align="left">
								<select id="payerCategoryId" name="payerCategoryId" onchange="disableOnChange(this.value,'payerCategoryId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getPayerCategoryList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										int payerCategoryId	=	0;
										Integer id			=	0; 
										String desc			=	"";
										if(form1.getMasterPayerCategoryTbl()!= null) {
											payerCategoryId	=	form1.getMasterPayerCategoryTbl().getPayerCategoryId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == payerCategoryId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Payer</td>							
							<td align="left">
								<select id="payerId" name="payerId" onchange="disableOnChange(this.value,'payerId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCustomerList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String payerId		=	null;
										String id			=	null; 
										String desc			=	"";
										if(form1.getMsCustomerSpTbl()!= null) {
											payerId	=	form1.getMsCustomerSpTbl().getCustomerSpCode(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id == payerId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Lower Limit<span class="mandatory">*</span></td>
							<td><input type="text" id="lowerLimit" name="lowerLimit" class="input_field_medium validate[required,custom[amount],maxSize[11]]" maxlength="11" /> </td>
						
							<td align="right">Upper Limit</td>
							<td><input type="text" id="upperLimit" name="upperLimit" class="input_field_medium validate[custom[amount],maxSize[11]]" maxlength="11" /> </td>
						</tr>
						<tr>
							<td align="right">Points</td>
							<td><input type="text" id="point" name="point" class="input_field_medium validate[custom[amount],maxSize[6]]" maxlength="6" /> </td>
						
							<td align="right">Discount(%)<span class="mandatory">*</span></td>
							<td><input type="text" id="discPer" name="discPer" class="input_field_medium validate[required,custom[amount],maxSize[6]]" maxlength="6" /> </td>
						</tr>
						<tr>
							<td align="right">Service Charges(%)<span class="mandatory">*</span></td>
							<td><input type="text" id="serviceCharges" name="serviceCharges" class="input_field_medium validate[required,custom[amount],maxSize[7]]" maxlength="7" /> </td>
											
							<td align="right">From - To Date<span class="mandatory">*</span></td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" maxlength="40" /> - <input type="text" id="toDate" name="toDate" class="input_field_medium validate[optional,custom[custdate],future[#fromDate]] text-input datepicker" maxlength="40" /></td>
						</tr>	
				</table>
				<table width="100%">						
						<tr>
							<td colspan="2">
								<table width="100%" id="schemeRateTypeBillHeadTbl" border="0">
									<tr class="hder">
										<th width="15%" align="center">Bill Head<span class="mandatory">*</span></th>
										<th width="20%" align="center">Department</th>
										<th width="13%" align="center">Increment(%)</th>
										<th width="14%" align="center">Disc(%)<span class="mandatory">*</span></th>
										<th width="14%" align="center">Service Charges(%)<span class="mandatory">*</span></th>
										<th width="20%" align="center">Delete</th>
									</tr>		 
								</table>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" id="update" class="addPointerEvents" name="update" value="Update" onclick="set('updateSchemeRateTypeStructure')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues('reset');"/>
					<%				}
								} else {	%>
									<input type="button" name="add" value="Add" onclick="addConditionRows();"/>
									<input type="button" id="save" class="addPointerEvents" name="save" value="Save" onclick="set('saveSchemeRateTypeStructure');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="schemeRateTypeStructureTblLength" name="schemeRateTypeStructureTblLength" value="1"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>