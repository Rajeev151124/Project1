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
				var formStatus = $('#saveForm').validationEngine('validate');
						if(formStatus) {
				var mlastRow=document.getElementById('dynamicAppend').rows.length-1;
				document.getElementById('dynamicAppendLength').value = mlastRow;
				var mlastRow=document.getElementById('dynamicAppend2').rows.length-1;
				document.getElementById('dynamicAppendLength1').value = mlastRow;
				document.saveForm.dispatch.value	=	target;	
						}
				}
				
						
			 function getchargelist() {
				 var formStatus = $('#saveForm').validationEngine('validate');
				 if(formStatus) {
				          $.ajax({
						  type: "GET",
						  url: "tariffUpdatingAction.do?dispatch=chargelist&rateId="+document.getElementById('rateId').value+"&customerId="+document.getElementById('customerId').value+"&rateTypeId="+document.getElementById('rateTypeId').value,
						  dataType:"json",
						   success: function(data){
							var datCheck = data.charge;
						   if(datCheck ==null || datCheck==undefined || datCheck=="" ){
							//	alert(datCheck);
							jQuery.blockUI( { 
					theme:     true, 
					title:    'Charges', 
					message:  'No Record Found', 
					timeout:   3000 
				});
							}else{
								 jQuery.blockUI( { 
					theme:     true, 
					title:    'Total Record Count', 
					message:  data.charge.length+" Records ", 
					timeout:   1000 
				}); 
							}
					//Srikar end here		
							
							if(document.getElementById("dynamicAppendLength").value>0){
							document.getElementById("dynamicAppendLength").value=0;
							$("#dynamicAppend tr.rowDlete").remove();
							document.getElementById("dynamicAppendLength").value=0;
							}
							if(document.getElementById("dynamicAppendLength1").value>0){
							document.getElementById("dynamicAppendLength1").value=0;
							$("#dynamicAppend1 tr.rowDlete").remove();
							document.getElementById("dynamicAppendLength1").value=0;
							}
							
							if(data.charge.length){
								//getServiceslist(data);
								
								$.each(data.charge, function(rowcount,data){
							        var table = document.getElementById("dynamicAppend"); 
									document.getElementById("dynamicAppend").value="";
									var rowcount = rowcount+1; 	
									
										var dataTable=		  '<tr id="row'+rowcount+' " class="rowDlete"> <td>'+rowcount+'</td><td><input type="text" class="form-control" id="serviceName'+rowcount+'" name="serviceName'+rowcount+'" value="'+data.desc1+'"+ readOnly style="width: 100%;"/><input type="hidden" class="form-control" id="matId'+data.Id+'" name="matId'+data.Id+'" /></td><td><input type="text"class="form-control; input_field_medium validate[required,custom[intSpl2]]" id="charge'+rowcount+'" minlength="0" maxlength="8"  name="charge'+rowcount+'" style="width: 100%;" value='+data.charge+' ></td><td><input type="hidden"class="form-control" id="serviceid'+rowcount+'" name="serviceid'+rowcount+'" value='+data.serviceid+' style="width: 100%;"/></td></tr>'; 
								$("#dynamicAppend").append(dataTable); 
								
								  
								});
								$.each(data.charge, function(rowcount1,data){
							        var table = document.getElementById("dynamicAppend2"); 
									document.getElementById("dynamicAppend2").value="";
									var rowcount1 = rowcount1+1; 	
									
										var  dataTable2=		  '<tr id="row'+rowcount1+' " class="rowDlete"> <td>'+rowcount1+'</td><td><input type="text" class="form-control" id="serviceName'+rowcount1+'" name="serviceName'+rowcount1+'" value="'+data.desc1+'"+ readOnly style="width: 100%;"/><input type="hidden" class="form-control" id="matId'+data.Id+'" name="matId'+data.Id+'" /></td><td><input type="text"class="form-control; input_field_medium validate[required,custom[intSpl2]]" id="charge'+rowcount1+'" minlength="0" maxlength="8"  name="charge'+rowcount1+'" style="width: 100%;" value='+data.charge+' ></td></tr>'; 
								$("#dynamicAppend2").append(dataTable2); 
								
								  
								});
								document.getElementById('dynamicAppendLength').value =data.charge.length;
								document.getElementById('dynamicAppendLength1').value =data.charge.length;
								}
							}
			 });}
               

			} 
		
		
		
		
		
		   
			/* function getServiceslist(data) {
				
				$.ajax({
						type: "GET",
						url: "tariffUpdatingAction.do?dispatch=getServiceslist",
						dataType:"json",
						success: function(data){
		               //alert(JSON.stringify(data.Ids.length));
							if(data.Ids.length){
								$.each(data.Ids, function(i,Ids){
									//alert(Ids.desc);
									var table = document.getElementById("dynamicAppend"); 
									var i = i+1; 	
									var dataTable=		  '<tr id="row'+i+' "> <td>'+i+'</td><td><input type="text" class="form-control" id="serviceName'+i+'" name="serviceName'+i+'" value="'+Ids.desc+'"+ readOnly style="width: 100%;"/><input type="hidden" class="form-control" id="matId'+Ids.id+'" name="matId'+Ids.id+'" /></td><td><input type="text"class="form-control" id="charge'+Ids.id+'" name="charge'+i+'" value="" style="width: 100%;"/></td></tr>'; 
									$("#dynamicAppend").append(dataTable); 
							
								
								});
								}
							}
					});
					
			} */
			
		function exportToExcelFun() {
    $j('#dynamicAppend2').table2excel({
        include: ".noExl",   // Include elements with the "noExl" class if needed
        name: "Excel Document Name",
        filename: "ChargeList.xls",
        fileext: ".xls",
        exclude_img: true,    // Exclude images
        exclude_links: true,  // Exclude links
        exclude_inputs: true  // Exclude input elements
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
			<% 
			if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");
				%>
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Charge Update', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
				
					
				<%} %>
				
				<% 
			if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");
				%>
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Update successfully', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
				
					
				<%} %>
			//getServiceslist();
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
			
            function removeValidations(){
				$('#rateId').addClass('validate[required]');
				$('#customerId').addClass('validate[required]');
				$('#rateTypeId').addClass('validate[required]');
				
				var tb	=	  document.getElementById("dynamicAppend").value;
				var i
				for( i=2;i<=tb;i++){
					$('#transaction'+i).removeClass('validate[required]');
				}
			}
               
						
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Tariff Update</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="tariffUpdatingAction.do" method="post">			
					<table>
					<tr>
							<input type="hidden" id="payerRtStrucId" name="payerRtStrucId"/>
							<td align="right" width="30%">Rate<span class="mandatory">*</span></td>
							<td align="left" width="70%">
								<select id="rateId" name="rateId" class="input_field_mdropdown validate[required]" onchange="disableOnChange(this.value,'rateId');">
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
						</tr>
						<tr>
						<tr>
							<td align="right" width="20%">Payer<span class="mandatory">*</span></td>
							<td align="left" width="28%">
								<select id="customerId" name="customerId" class="input_field_mdropdown validate[required]" onchange="disableOnChange(this.value,'customerId');" >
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
							<td align="right">Rate Type <span class="mandatory">*</span></td>
							<td align="left">
								<select id="rateTypeId" name="rateTypeId" class="input_field_mdropdown validate[required]" >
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
								<td><input  type="button" id="search" name="search" value="Search" onclick='getchargelist();'/></td>
								<td><input type="submit"  id="Update" name="Update" value="Update" class="addPointerEvents" onclick="set('Updatecharge');"/> </td>
							    <td> <input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun();"/></td>
							</td>

						</tr>	
                    </table>
					<div id="dataDynamic">
					
					</div>
					<table width="50%" id="dynamicAppend" border="0">								
					<tr class="hder">
                     <td colspan="1">S No.
					<td >Services Names</td>
					<td width="15%" >Charge</td>
					</tr>
                     </td>
					</table>
					<table width="50%" id="dynamicAppend2" style="display:none;" border="0">								
					<tr class="hder">
                     <td colspan="1">S No.
					<td >Services Names</td>
					<td width="15%" >Charge</td>
					</tr>
                     </td>
					</table>
					<input type="hidden" id="dynamicAppendLength" name="dynamicAppendLength" />
					<input type="hidden" id="dynamicAppendLength1" name="dynamicAppendLength1" />
					<input type="hidden" id="dispatch" name="dispatch"/>	
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					<input type="hidden" name="transaction" id="transaction" value=""/>
					<table width="100%">
					</table>
				</form>
			</div>
		</div>
	</body>