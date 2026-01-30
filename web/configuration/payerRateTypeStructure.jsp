<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterPayerRtStrucTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterPayerRtDtlsTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="java.util.Date" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %> 

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
    SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request);
   Date 	d				=	new Date(System.currentTimeMillis());
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterPayerRtStrucTbl" scope="page" />
<jsp:useBean id="form1" class="com.cgsl.neura.bean.MasterPayerRtDtlsTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			function addConditionRows() {
				var tbl 		= 	document.getElementById('payerRateTypeStrucTable');
				var lastRow	 	= 	tbl.rows.length-1;
				var iteration	= 	lastRow+1;
				var row 		= 	tbl.insertRow(iteration); 
				var cell0 		= 	row.insertCell(0);
				var el12 		= 	document.createElement('input');
				el12.type 		= 	'hidden';
				el12.name 		= 	'payerRtDtlsId' + iteration;
				el12.id 		= 	'payerRtDtlsId' + iteration;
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
				el0.onchange=function() { checkDuplicateForBillHeads(iteration)}; 
				cell0.appendChild( el12);
				cell0.appendChild( el0); 
				
				var cell1 		= 	row.insertCell(1);
				var el1 		= 	document.createElement('SELECT');
				el1.name 		= 	'deptId' + iteration;
				el1.id 			= 	'deptId' + iteration;
				//el1.className	=	'input_field_mdropdown validate[required]' ;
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
				el2.maxLength   =    6;
				el2.setAttribute('class','input_field_medium validate[required,custom[amount],maxSize[6]]');
				cell2.appendChild(el2);
				
				var cell5 		=	row.insertCell(3);
				var el5 		= 	document.createElement('input');
				el5.type 		= 	'text';
				el5.name 		= 	'disc' + iteration;
				el5.id 			= 	'disc' + iteration;
				el5.maxLength   =    6;
				el5.setAttribute('class','input_field_medium validate[custom[amount],maxSize[6]]');
				cell5.appendChild(el5);	
				
				var cell8 		=	row.insertCell(4);
				var el8 		= 	document.createElement('input');
				el8.type 		= 	'text';
				el8.name 		= 	'serviceCharges' + iteration;
				el8.id 			= 	'serviceCharges' + iteration;
				el8.maxLength   =    6;
				el8.setAttribute('class','input_field_medium validate[custom[amount],maxSize[6]]');
				cell8.appendChild(el8);	
			
				var cell11 = row.insertCell(5);
				var el11 = document.createElement('img');
				el11.name = 'del'+ iteration;
				el11.id =  iteration;
				el11.src="images/delete.png";				
				el11.onclick = function(event){deleteConditionRows(event.target.id)};
				cell11.appendChild(el11);	
				
				document.saveForm.payerRatestrucLength.value	=	iteration;
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			}
			
			function checkDuplicateForBillHeads(it){
				var tblLen=document.saveForm.payerRatestrucLength.value;
				for(var i=1;i<=parseInt(tblLen);i++){
					if(it!=i){
						if(document.getElementById('billHeadsId'+it).value==document.getElementById('billHeadsId'+i).value){
							document.getElementById('billHeadsId'+it).value="";
							//alert("Bill Head has been already selected");
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Payer Rate Type Structure', 
								message:  'Bill Head has been already selected', 
								timeout:   2000 
							});
							return false;
						}
					}
				}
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
								var tbl 		= 	document.getElementById('payerRateTypeStrucTable');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("payerRateTypeStrucTable").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('billHeadsId'+i).id				=	'billHeadsId' + j;
											document.getElementById('billHeadsId'+j).name			=	'billHeadsId' + j;
											document.getElementById('billHeadsId' + j).onchange 	= 	function() { checkDuplicateForBillHeads(j)}; 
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
									document.getElementById('payerRatestrucLength').value			=	length-2;
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('payerRatestrucLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}

			//Detaching calender from the row.
			function reArangeId(num){
				$('#startDate'+num).datepicker("destroy");										
			}
			
			function addConditionChildRows() {
				var tbl 		= 	document.getElementById('payerRateTypeStrucChildTable');
				var lastRow	 	= 	tbl.rows.length-1;
				var iteration	= 	lastRow+1;
				var row 		= 	tbl.insertRow(iteration); 
				var cell1 		= 	row.insertCell(0);
				
				var el0 		= 	document.createElement('input');
				el0.type 		= 	'hidden';
				el0.name 		= 	'payerRtDtlsChId' + iteration;
				el0.id 			= 	'payerRtDtlsChId' + iteration;
				
				var el1 		= 	document.createElement('SELECT');
				el1.name 		= 	'subBileHead' + iteration;
				el1.id 		    = 	'subBileHead' + iteration;
				el1.className	=	'input_field_mdropdown validate[required]' ;
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el1.options.add(objOption);
			<% 	try {
					Hashtable ht		=	util.getBillHeadSubList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					String id			=	"";
					String desc			=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 				= 	listOfIds.get(i).toString();
						desc 			= 	ht.get(id).toString();	  %>
						var objOption1 	= 	document.createElement('option') ;
						objOption1.text	=	"<%=desc%>"; 
						objOption1.value=	"<%=id%>";
						el1.options.add(objOption1) ;	
			<% 		} 
				} catch (Exception e) {
					e.printStackTrace();
				} 	%>
				el1.onchange=function() { checkDuplicateForBillSubHeads(iteration)};
				cell1.appendChild(el0); 
				cell1.appendChild(el1); 
				
				var cell2 		=	row.insertCell(1);
				var el2 		= 	document.createElement('input');
				el2.type 		= 	'text';
				el2.name 		= 	'subServiceCharges' + iteration;
				el2.id 			= 	'subServiceCharges' + iteration;
				el2.maxLength   =    6;
				el2.setAttribute('class','input_field_medium validate[required,custom[amount],maxSize[6]]');
				cell2.appendChild(el2);	
				
				var cell3 = row.insertCell(2);
				var el3 = document.createElement('img');
				el3.name = 'dels'+ iteration;
				el3.id =  iteration;
				el3.src="images/delete.png";				
				el3.onclick = function(event){deleteConditionChildRows(event.target.id)};
				cell3.appendChild(el3);	
				
				document.saveForm.payerRatestrucChildLength.value	=	iteration;
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			}
			
			function checkDuplicateForBillSubHeads(it){
				console.log(it);
				var tblLen=document.saveForm.payerRatestrucChildLength.value;
				for(var i=1;i<=parseInt(tblLen);i++){
					if(it!=i){
						if(document.getElementById('subBileHead'+it).value==document.getElementById('subBileHead'+i).value){
							document.getElementById('subBileHead'+it).value="";
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Payer Rate Type Structure', 
								message:  'Bill Sub Head has been already selected', 
								timeout:   2000 
							});
							return false;
						}
					}
				}
			}
			
			function deleteConditionChildRows(event) {
				var index= event;
				//alert(index);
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
								var tbl 		= 	document.getElementById('payerRateTypeStrucChildTable');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									
									document.getElementById("payerRateTypeStrucChildTable").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('subBileHead'+i).id				=	'subBileHead' + j;
											document.getElementById('subBileHead'+j).name			=	'subBileHead' + j;
											document.getElementById('subBileHead' + j).onchange 	= 	function() { checkDuplicateForBillSubHeads(j)}; 
											document.getElementById('subServiceCharges'+i).id		=	'subServiceCharges' + j;
											document.getElementById('subServiceCharges'+j).name		=	'subServiceCharges' + j;
											document.getElementById('payerRtDtlsChId'+i).id		=	'payerRtDtlsChId' + j;
											document.getElementById('payerRtDtlsChId'+j).name		=	'payerRtDtlsChId' + j;
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'dels' + j;
											document.getElementById(j).onclick						=	function(event){deleteConditionChildRows(event.target.id)};
											
										}(i));
									}
									document.getElementById('payerRatestrucChildLength').value			=	length-2;
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('payerRatestrucChildLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionChildRows(event.target.id)};
							}
						}
					});
			}
			
			function loadValues(reset) {
		<%		if(request.getAttribute("payerBean") != null) {
					form 	=	(MasterPayerRtStrucTbl) request.getAttribute("payerBean");
					if(form!=null){						
						if(form.getPayerRtStrucId()!=null) {      %>
							document.getElementById("payerRtStrucId").value	 =	'<%=form.getPayerRtStrucId()%>';
		<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z010")) {  %>
							$("#rateId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
							$("#rateId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
							$("#tpaCorporateId").attr("disabled","disabled");
							$("#customerId").attr("disabled","disabled");
		<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003")) {  %>
							$("#customerId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
							$("#customerId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
							$("#rateId").attr("disabled","disabled");
							$("#tpaCorporateId").attr("disabled","disabled");
		<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z005")) {  %>
							$("#tpaCorporateId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
							$("#tpaCorporateId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
							$("#rateId").attr("disabled","disabled");
							$("#customerId").attr("disabled","disabled");
		<%				}if(form.getMasterRateTypeTbl()!=null) {  %>
							$("#rateTypeId option[value='<%=form.getMasterRateTypeTbl().getRateTypeId()%>']").attr("selected","selected");
							$("#rateTypeId option[value!='<%=form.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
		<%				}if(form.getServiceCharge()!=null) { 	  %>
							document.getElementById("serviceCharge").value		=	'<%=form.getServiceCharge()%>';
							document.getElementById("serviceCharge").readOnly=true;
		<%				}if(form.getValidityFrom()!=null) { 	  %>
							document.getElementById("fromDate").value		=	'<%=sdf1.format(form.getValidityFrom()) %>';
							$('#fromDate').attr('readonly',true).datepicker("destroy");
		<%				}if(form.getValidityTo()!=null) {
							if(form.getValidityTo().before(d)){ %>
								$('#toDate').attr('readonly',true).datepicker("destroy");
		<%					} 	%>
							document.getElementById("toDate").value		=	'<%=sdf1.format(form.getValidityTo()) %>';
		<%				}
						if(request.getAttribute("payerRtDetailsList")!=null){
							ArrayList mtrlist =(ArrayList)request.getAttribute("payerRtDetailsList");
							if(mtrlist!=null && mtrlist.size()>0){
								Iterator mit = mtrlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									MasterPayerRtDtlsTbl childBean	=	(MasterPayerRtDtlsTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionRows();
									}
				<%					if(childBean.getPayerRtDtlsId()!=null){  %>
										document.getElementById("payerRtDtlsId<%=k%>").value	 =	'<%=childBean.getPayerRtDtlsId()%>';
				<%					}if(childBean.getMasterBillHeadsTbl()!=null){  %>
										$("#billHeadsId<%=k%> option[value='<%=childBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("selected","selected");
										$("#billHeadsId<%=k%> option[value!='<%=childBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("disabled","disabled");
				<%					}if(childBean.getMasterDepartmentTbl()!=null){  %>
										document.getElementById("deptId<%=k%>").value	 =	'<%=childBean.getMasterDepartmentTbl().getDeptId()%>';
										$("#deptId<%=k%> option[value='<%=childBean.getMasterDepartmentTbl().getDeptId()%>']").attr("selected","selected");
										$("#deptId<%=k%> option[value!='<%=childBean.getMasterDepartmentTbl().getDeptId()%>']").attr("disabled","disabled");
				<%					}if(childBean.getIncrementPer()!=null){  %>
										document.getElementById("increment<%=k%>").value	 =	'<%=childBean.getIncrementPer()%>';
										document.getElementById("increment<%=k%>").readOnly=true;
				<%					}if(childBean.getDiscountPer()!=null){  %>
										document.getElementById("disc<%=k%>").value	 =	'<%=childBean.getDiscountPer()%>';
										document.getElementById("disc<%=k%>").readOnly=true;
				<%					}if(childBean.getBhServiceChargePer()!=null){  %>
										document.getElementById("serviceCharges<%=k%>").value	 =	'<%=childBean.getBhServiceChargePer()%>';
										document.getElementById("serviceCharges<%=k%>").readOnly=true;
				<%					} %>
										document.getElementById("<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
						
						if(request.getAttribute("payerRtDetailsChList")!=null){
							ArrayList mtrlist =(ArrayList)request.getAttribute("payerRtDetailsChList");
							if(mtrlist!=null && mtrlist.size()>0){
								Iterator mit = mtrlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									MasterPayerRtDtlsTbl childBean	=	(MasterPayerRtDtlsTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionChildRows();
									}
				<%					if(childBean.getPayerRtDtlsId()!=null){  %>
										document.getElementById("payerRtDtlsChId<%=k%>").value	 =	'<%=childBean.getPayerRtDtlsId()%>';
				<%					}if(childBean.getMasterBillHeadsTbl()!=null){  %>
										$("#subBileHead<%=k%> option[value='<%=childBean.getMasterBillHeadsTbl().getBillHeadsCode()%>']").attr("selected","selected");
										$("#subBileHead<%=k%> option[value!='<%=childBean.getMasterBillHeadsTbl().getBillHeadsCode()%>']").attr("disabled","disabled");
				<%					}if(childBean.getBhServiceChargePer()!=null){  %>
										document.getElementById("subServiceCharges<%=k%>").value	 =	'<%=childBean.getBhServiceChargePer()%>';
										document.getElementById("subServiceCharges<%=k%>").readOnly=true;
				<%					} %>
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
			            title:    'Payer Rate Type Structure', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				//addConditionRows('load');
				loadValues();
			});
			
			 function resetPayerValue(){
				 document.getElementById('payerId').value="";
				 document.getElementById('payerName').value="";
				 document.getElementById('payerName').readOnly=false;
			} 
			
			function disableOnChange(value,str){
				if(value == "" && str == 'rateId'){
					document.getElementById('customerId').disabled=false;
					document.getElementById('customerId').value="";
					disableEnable(false);
				}else if(value != "" && str == 'rateId'){
					document.getElementById('customerId').disabled=true;
					document.getElementById('customerId').value="";
					disableEnable(true);
				}
				if(value == "" && str == 'customerId'){
					document.getElementById('rateId').disabled=false;
					document.getElementById('rateId').value="";
					disableEnable(false);
				}else if(value != "" && str == 'customerId'){
					document.getElementById('rateId').disabled=true;
					document.getElementById('rateId').value="";
					disableEnable(true);
				}
				if(value == "" && str == 'tpaCorporateId'){
					toggle(false);
				}else if(value != "" && str == 'tpaCorporateId'){
					toggle(true);
				}
			}
			
			function disableEnable(strBoolean){
				document.getElementById('tpaCorporateId').disabled=strBoolean;
				document.getElementById('tpaCorporateId').value="";
			}
			
			function toggle(strBln){
				document.getElementById('rateId').disabled=strBln;
				document.getElementById('rateId').value="";
				document.getElementById('customerId').disabled=strBln;
				document.getElementById('customerId').value="";
			}
			function refreshPage(){
				$("#saveForm").validationEngine('hide');
				window.location.reload();
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Payer Rate Type Structure</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="payerRateTypeStructureAction.do" method="post">			
					<table>
						<tr>
							<input type="hidden" id="payerRtStrucId" name="payerRtStrucId"/>
							<td align="right" width="30%">Rate<span class="mandatory">*</span></td>
							<td align="left" width="70%">
								<select id="rateId" name="rateId" class="input_field_mdropdown validate[required]" style="text-transform:uppercase" onchange="disableOnChange(this.value,'rateId');">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getRateList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String rateId		=	"";
										String id			=	""; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(form.getMsCustomerSpTbl() != null) {
													rateId		=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
												} 
												if(id.equals(rateId)) {   %>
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
							<td align="right">--OR--</td>
							<td align="left"></td>
							<td align="right"></td>
							<td align="left"></td>
						</tr>	
						<tr>
							<td align="right" width="20%">Payer (Insurance)<span class="mandatory">*</span></td>
							<td align="left" width="28%">
								<select id="customerId" name="customerId" class="input_field_mdropdown validate[required]" style="text-transform:uppercase" onchange="disableOnChange(this.value,'customerId');" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCustomerList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										String id			=	"";
										String desc			=	"";
										String schemeRateTypeStructureId 		= 	"";											
										if(form.getMsCustomerSpTbl() != null) {
											schemeRateTypeStructureId		=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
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
						</tr>
						<tr>
							<td align="right">--OR--</td>
							<td align="left"></td>
							<td align="right"></td>
							<td align="left"></td>
						</tr>
						<tr>
							<td align="right">TPA Corporate<span class="mandatory">*</span></td>
							<td align="left">
								<select id="tpaCorporateId" name="tpaCorporateId" style="text-transform:uppercase" onchange="disableOnChange(this.value,'tpaCorporateId');">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getTPACorporateList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String tpaId		=	"";
										String id				=	""; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(form.getMsCustomerSpTbl()!= null) {
													tpaId	=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
												}
												if(id.equals(tpaId)) {   %>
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
							<td align="right">Rate Type</td>
							<td align="left">
								<select id="rateTypeId" name="rateTypeId" style="text-transform:uppercase" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getRateTypeList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										int payerCategoryId	=	0;
										Integer id			=	0; 
										String desc			=	"";
										if(form.getMasterRateTypeTbl() != null) {
											payerCategoryId	=	form.getMasterRateTypeTbl().getRateTypeId(); 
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
							<td align="right">Service Charges(%)</td>
							<td ><input type="text" id="serviceCharge" name="serviceCharge" maxlength="7" style="text-transform:uppercase" class="input_field_medium validate[custom[amount],maxSize[7]]" /> </td>
						</tr>
						<tr>
							<td align="right">From<span class="mandatory">*</span> -To Date</td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" maxlength="40" /> - <input type="text" id="toDate" name="toDate" class="input_field_medium validate[optional,custom[custdate],future[#fromDate]] text-input datepicker" maxlength="40" />  </td>
						</tr>	
					</table>
					<table width="100%">						
						<tr>
							<td colspan="2">
								<table width="100%" id="payerRateTypeStrucTable" border="0">
									<tr class="hder">
										<td width="18%" align="center">Bill Head<span class="mandatory">*</span></td>
										<td width="11%" align="center">Department</td>
										<td width="11%" align="center">Increment(%)<span class="mandatory">*</span></td>
										<td width="11%" align="center">Discount(%)</td>
										<td width="11%" align="center">Service Charges(%)</td>
										<td width="11%" align="center">Delete</td>
									</tr>		 
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionRows();"/>	</td>
						</tr>
						<tr>
							<td colspan="2">
								<table width="100%" id="payerRateTypeStrucChildTable" border="0">
									<tr class="hder">
										<td width="18%" align="center">Bill Sub Head<span class="mandatory">*</span></td>
										<td width="11%" align="center">Service Charges(%)<span class="mandatory">*</span></td>
										<td width="11%" align="center">Delete</td>
									</tr>		 
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionChildRows();"/>	</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null && request.getAttribute("buttonText").equals("update")) {	
									System.out.println("*******to*******----"+form.getValidityTo());
									System.out.println("*******cur*******----"+d);
									if(form.getValidityTo()!=null && ( form.getValidityTo().before(d) || sdf.format(form.getValidityTo()).equals(util.getCurrentServerDate()) ) ){ %>
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('update')"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="refreshPage();"/>
					<%				}else{ %>
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="refreshPage();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="payerRatestrucLength" name="payerRatestrucLength" value=""/>
								<input type="hidden" id="payerRatestrucChildLength" name="payerRatestrucChildLength" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>

				</form>
			</div>
		</div>
	</body>