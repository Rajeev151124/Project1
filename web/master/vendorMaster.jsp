<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterVendorTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterVendorTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value=target;
			}
			
			function viewHistory() {
				var value	=	document.getElementById('vendorId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Vendor ID&id='+value+'&tbl=master_vendor_tbl','127','width=500,height=300')
				targetWin.focus();
			}
				
			function changeMandatory(value){
				$('.tinno span').remove();
				if(value==1001 || value==1003){
					$('#tinno').addClass("validate[required]");	
					$('.tinno').append("<span class='mandatory'>*</span>");
				}else{
					$('.tinno span').remove();
					$('#tinno').removeClass("validate[required]");
				 $('#tinno').removeClass("<span class='mandatory'>*</span>");
				}
				
			}
			function numValidation(field, fieldName){
				var val = field.value;
				var valLen = val.length;
				if(fieldName == "tinno"){
					if((valLen > 0 && valLen < 15) || (valLen > 0 && valLen > 15)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Vendor Master', 
							message:  'GSTIN No should be 15 digits', 
							timeout:   2000 
						});
					}
				}else if(fieldName == "panno"){
					if((valLen > 0 && valLen < 10) || (valLen > 0 && valLen > 10)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Vendor Master', 
							message:  'PAN No should be 10 digits', 
							timeout:   2000 
						});
					}
				}
			}
			function loadValues() {
				
				<%	if(request.getAttribute("vendorBean")!=null) {
					form	=	(MasterVendorTbl)request.getAttribute("vendorBean"); %>
						$('#vendorId').val('<%=form.getVendorId()%>');
				<%	if(form.getVendorDesc()!= null) { 	%>		
						$('#vendorDesc').val('<%=form.getVendorDesc()%>');
				<%	}if(form.getHsno()!= null ) { 	%>	
						$('#hsno').val('<%=form.getHsno()%>');
				<%	}if(form.getStreet()!= null) { 	%>		
						$('#street').val('<%=form.getStreet()%>');
				<%	}if(form.getCity() != null) { 	%>		
						$('#city').val('<%=form.getCity()%>');
				<%	}if(form.getPincode() != null && form.getPincode() != 0 ) { 	%>		
						$('#pincode').val('<%=form.getPincode()%>');
				<%	}else{%>
						$('#pincode').val('');
				<%	} if(form.getPhone() != null && form.getPhone()!=0 ) {	%>		
						$('#phone').val('<%=form.getPhone()%>');
				<%	}else{%>
						$('#phone').val('');
				<%	} if(form.getFax() != null) {	%>			
						$('#fax').val('<%=form.getFax()%>');
				<%	} if(form.getEmail() != null) {	%>		
						$('#email').val('<%=form.getEmail()%>');
				<%	} if(form.getContactPerson() != null) {	%>		
						$('#contactPerson').val('<%=form.getContactPerson()%>');
				<%	}if(form.getMobileNo() != null && form.getMobileNo()!=0) { 	%>	
						$('#mobileNo').val('<%=form.getMobileNo()%>');
				<%	}else{%>
						$('#mobileNo').val('');
			    <%	}	%>			
					$('#bankKey').val('<%=form.getBankKey()%>');
					$('#bankAccountNo').val('<%=form.getBankAccountNo()%>');
					$('#accountHolder').val('<%=form.getAccountHolder()%>');
					$('#accountWith').val('<%=form.getAccountWith()%>');
					$("select[name='vendorFlag'] option[value='<%=form.getVendorFlag()%>']").attr("selected", true);
					
					$("select[name='serviceEntityID'] option[value='<%=form.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("selected", true);
					$("select[name='purchaseUnit'] option[value='<%=form.getMasterPurchaseUnitTbl().getPurchaseUnitId()%>']").attr("selected", true);
					$("select[name='accountgroupID'] option[value='<%=form.getMasterVendorAccountGroupTbl().getVagId()%>']").attr("selected", true);
					$("select[name='vendorStatus'] option[value='<%=form.getVendorStatus()%>']").attr("selected", true);
				<%	if(form.getMasterReferenceTbl()!=null){%>
						$("select[name='reference'] option[value='<%=form.getMasterReferenceTbl().getReferenceId()%>']").attr("selected", true);
				<%	}
					if(form.getMasterBankTbl()!=null){%>
						$("select[name='bank'] option[value='<%=form.getMasterBankTbl().getBankId()%>']").attr("selected", true);
				<%	}
					if(form.getMasterStoreTbl()!=null){%>
						$("select[name='storeId'] option[value='<%=form.getMasterStoreTbl().getStoreId()%>']").attr("selected", true);
				<%	}if(form.getPanNo()!= null) { 	%>		
						$('#panno').val('<%=form.getPanNo()%>');
				<%	}if(form.getTinNo()!= null) { 	%>		
						$('#tinno').val('<%=form.getTinNo()%>');
				<%	}if(form.getMasterVendorTypeTbl()!=null){%>
						$("select[name='vendorType'] option[value='<%=form.getMasterVendorTypeTbl().getVendorTypeId()%>']").attr("selected", true);
				<%	}%>
				
					$("select[name='correspondenceCountry'] option[value='<%=form.getMasterCountryTblByCountryId().getCountryId()%>']").attr("selected", true);
					$("select[name='correspondenceState'] option[value='<%=form.getMasterCountryTblByCountryId().getCountryId()%>']").attr("selected", true);
					$("select[name='countrynew'] option[value='<%=form.getMasterCountryTblByBankCountryId().getCountryId()%>']").attr("selected", true);
					$("select[name='recacc'] option[value='<%=form.getMasterGlAccountTbl().getGlAccountId()%>']").attr("selected", true);
					$("select[name='curr'] option[value='<%=form.getMasterCurrencyTbl().getCurrencyId()%>']").attr("selected", true);
					$("select[name='top'] option[value='<%=form.getMasterPaymentTermsHeaderTbl().getPaymentTermsId()%>']").attr("selected", true);
					$("select[name='buy'] option[value='<%=form.getMasterBuyingGroupTbl().getBuyingGroupId()%>']").attr("selected", true);
			<%}%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				<%if(request.getAttribute("status")!=null) {
					String status =(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Vendor Master', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			 <%	} %>
				loadValues();
			});	
			function checkCharacter(){
				var myString = document.getElementById('vendorDesc').value;
				if (myString.indexOf("\"") != -1 || myString.indexOf("'") != -1){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Vendor Master ', 
						message:  'Invalid Quotes', 
						timeout:   2000 
					});
				}
			}
			function Validate(event) {
                var regex = new RegExp("[a-z 0-9 A-Z ]");
                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                    if (!regex.test(key)) {
                        event.preventDefault();
                        return false;
                    }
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
					<h3>Vendor Master</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="vendormaster.do" method="post">
					<table width="100%"  border="0">
						<tr>
							<td colspan="2"> 
								<TABLE width="100%">
									<TBODY>
										<TR align="left">
											<TD colspan="2" align="left"><fieldset class="step">
													<legend>Basic Details</legend>
													</fieldset></TD>
										</TR>
										<TR >
											<TD width="40%" align=right>Type<span class="mandatory">*</span></TD>
											<TD width="60%" ><select id="vendorFlag" name="vendorFlag"  style="text-transform:uppercase" class="input_field_mdropdown validate[required]" >
											<option value="">Select</option>
											<option value="L">Laboratory</option>
											<option value="R">Radiology</option>
											<option value="O">Others</option></select>
											</TD>
										</TR> 
										<TR >
										<TD width="40%" align=right>Vendor Type <span class="mandatory">*</span></TD>
											<TD width="60%" ><select id="vendorType" name="vendorType"  style="text-transform:uppercase" class="input_field_mdropdown validate[required]"  onChange="changeMandatory(this.value)" >
											  <option value="">Select</option> 
					<% 								try {
														Hashtable ht		= 	util.getVendorTypeList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;String desc=""; int sid=0;
														if(form.getMasterVendorTypeTbl()!= null) {
																sid=form.getMasterVendorTypeTbl().getVendorTypeId(); 
															}
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();
																	if(sid==glid) {		%>
																		<option value="<%=glid%>" selected> <%=desc%></option>
					<%												}	
																else {		%>
																	<option value="<%=glid%>" > <%=desc%></option>
					<% 											}
															}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
												</select></TD>
										</TR> 
										<TR >
											<TD width="40%" align=right>Vendor Name <span class="mandatory">*</span></TD>
											<TD width="60%" ><input type="text" id="vendorDesc" name="vendorDesc"  onBlur="checkCharacter()" style="text-transform:uppercase" onkeypress="return Validate(event)"; class="input_field_medium validate[required,maxSize[100]]" maxlength="100" /></TD>
										</TR> 
										<TR >
											<TD width="40%" align=right>Service Entity <span class="mandatory">*</span></TD>
											<TD width="60%" ><select id="serviceEntityID" name="serviceEntityID"  style="text-transform:uppercase" class="input_field_mdropdown validate[required]"  onChange="getPurchaseUnit(this.value,'purchaseUnit')" >
											<!--   <option value="">Select</option> -->
					<% 								try {
														Hashtable ht		= 	util.getServiceEntityList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;String desc=""; int sid=0;
														if(form.getMasterServiceEntityTbl()!= null) {
																sid=form.getMasterPurchaseUnitTbl().getPurchaseUnitId(); 
															}
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();
																	if(sid==glid) {		%>
																		<option value="<%=glid%>" selected> <%=desc%></option>
					<%												}	
																else {		%>
																	<option value="<%=glid%>" > <%=desc%></option>
					<% 											}
															}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
												</select></TD>
										</TR> 
										
										<TR >
											<TD align=right>Purchasing Unit <span class="mandatory">*</span></TD>
											<TD ><select id="purchaseUnit" name="purchaseUnit" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
												<!--  <option value="">Select</option> -->
					<% 								try {
														Hashtable ht		= 	util.getPurchaseUnitList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														Integer  glid=0;String desc=""; int sid=0;
														if(form.getMasterPurchaseUnitTbl()!= null) {
																sid=form.getMasterPurchaseUnitTbl().getPurchaseUnitId(); 
															}
														if(listOfIds!=null) {
															for(int i=0;i<listOfIds.size();i++) {
																glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(glid).toString();
																	if(sid==glid) {		%>
																		<option value="<%=glid%>" selected> <%=desc%></option>
					<%												}	
																else {		%>
																	<option value="<%=glid%>" > <%=desc%></option>
					<% 											}
															}
														}
													}catch(Exception ex) {
														ex.printStackTrace();
													}	%>
												</select></TD>
										</TR>
										<TR >
											<TD align=right>Account Group <span class="mandatory">*</span></TD>
											<TD ><select id="accountgroupID" name="accountgroupID" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
											  <!--  <option value="">Select</option>  -->
				<% 								try {
													Hashtable ht		= 	util.getVendorAccountGroupList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													Integer  glid=0;String desc=""; int sid=0;
													if(form.getMasterVendorAccountGroupTbl()!= null) {
															sid=form.getMasterVendorAccountGroupTbl().getVagId(); 
														}
													if(listOfIds!=null) {
														for(int i=0;i<listOfIds.size();i++) {
															glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(glid).toString();
																if(sid==glid) {		%>
																	<option value="<%=glid%>" selected> <%=desc%></option>
				<%												}	
															else {		%>
																<option value="<%=glid%>" > <%=desc%></option>
				<% 											}
														}
													}
												}catch(Exception ex) {
													ex.printStackTrace();
												}	%>
												</select></TD>
										</TR>
										<TR >
											<TD width="40%" align=right>Reference<span class="mandatory">*</span></TD>
											<TD width="60%" ><select id="reference" name="reference" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" >
											<!--   <option value="">Select</option> -->
				<% 								try {
													Hashtable ht		= 	util.getRefereceList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													String  glid="";String desc=""; String sid="";
													if(form.getMasterReferenceTbl()!= null) {
															sid=form.getMasterReferenceTbl().getReferenceId(); 
														}
														for(int i=0;i<listOfIds.size();i++) {
															glid 		= 	listOfIds.get(i).toString();
															desc 		= 	ht.get(glid).toString();
																if(sid.equalsIgnoreCase(glid)) {		%>
																	 <option selected="true" value="<%=glid%>"> <%=desc%></option>
				<%												}else {		%>
																<option value="<%=glid%>" > <%=desc%></option>
				<% 											}
														}
													
												}catch(Exception ex) {
													ex.printStackTrace();
												}	%>
												</select></TD>
										</TR>
										<TR >
											<TD width="40%" align=right>Store<span class="mandatory">*</span></TD>
											<TD width="60%" ><select id="storeId" name="storeId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" >
											 <option value="">Select</option>
				<% 								try {
													Hashtable ht		= 	util.getStoresList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													Integer  glid=0;String desc=""; int sid=0;
													if(form.getMasterStoreTbl()!= null) {
															sid=form.getMasterStoreTbl().getStoreId(); 
														}
														for(int i=0;i<listOfIds.size();i++) {
															glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(glid).toString();
																if(sid==glid) {		%>
																	 <option selected="true" value="<%=glid%>"> <%=desc%></option>
				<%												}else {		%>
																<option value="<%=glid%>" > <%=desc%></option>
				<% 											}
														}
													
												}catch(Exception ex) {
													ex.printStackTrace();
												}	%>
												</select></TD>
										</TR>					
										<tr>
											<td align=right>PAN No.</td>
											<td><input type="text" name="panno" id="panno" style="text-transform:uppercase" class="input_field_medium validate[optional],minSize[10]" maxlength="10" onChange="numValidation(this, 'panno')"></td>
										</tr>
										<tr>
											<td align=right class="tinno">GSTIN No.</td>
											<td><input type="text" name="tinno" id="tinno" style="text-transform:uppercase" class="input_field_medium validate[optional],maxSize[99]" maxlength="15" onChange="numValidation(this, 'tinno')"></td>
										</tr>
										<TR >
											<TD width="40%" align=right>Vendor Status<span class="mandatory">*</span></TD>
											<TD width="60%" ><select id="vendorStatus" name="vendorStatus"  style="text-transform:uppercase" class="input_field_mdropdown validate[required]" >
											<option value="1">Active</option>
											<option value="0">Inactive</option>
											</TD>
										</TR>						
									</TBODY>
								</TABLE>
							</td>
						</tr>
						<tr>
							<td width="40%" align="left">
							<TABLE width="100%">
							<TBODY>
								<TR align="left">
									<TD colspan="2" align="left"><fieldset style="text-transform:uppercase" class="step">
													<legend>Contact Details</legend>
													</fieldset></TD>
								</TR>
								<TR >
									<TD width="50%"  align=right>House No.</TD>
									<TD ><INPUT type="text" id="hsno" name="hsno" style="text-transform:uppercase" onkeypress="return checkQuote();" class="input_field_medium validate[custom[onlyAddress],maxSize[40]]"></TD>
								</TR>
								<TR >
									<TD  align=right>Street </TD>
									<TD ><INPUT type="text" id="street" name="street" style="text-transform:uppercase" onkeypress="return checkQuote();" class="input_field_medium validate[custom[onlyAddress],maxSize[40]]"></TD>
								</TR>
								<TR >
									<TD  align=right>Country <span class="mandatory">*</span></TD>
									<TD><SELECT id="correspondenceCountry" name="correspondenceCountry"  style="text-transform:uppercase" class="input_field_mdropdown validate[required]"  onChange="getStates(this.value,'correspondenceState')">
									  <OPTION value="">Select</OPTION>
										<% int coId=0;
										try{ 	
										 Hashtable ht		 =  (Hashtable) application.getAttribute("countryWithFlagList");
										 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 Integer id=0; String desc="";int countryId=0;
										 if(form.getMasterCountryTblByCountryId() != null) {
											countryId		=	form.getMasterCountryTblByCountryId().getCountryId(); 
										} 
										for(int i=0;i<listOfIds.size();i++){
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											String[] couAr=desc.split("@");
											int countryFlag=0;
											if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
												countryFlag=Integer.parseInt(couAr[1]);
												if(countryFlag==1){
													coId=id;
												}
											}
											if( countryId!=0 && id==countryId){ %>
											   <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
										  <%}else if(countryId==0 && countryFlag==1){  %>
											  <option  selected="true" value="<%=id%>"> <%=couAr[0]%></option>
										  <%}else{  %>
											  <option value="<%=id%>"> <%=couAr[0]%></option>
										  <%}		
									   
										} }catch(Exception ex){ex.printStackTrace();} %>	
													  </SELECT></TD>
								</TR>
								<TR >
									<TD  align=right>State <span class="mandatory">*</span></TD>
									<TD ><SELECT id="correspondenceState" name="correspondenceState" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
										<option  value="">Select</option>
									   <%int lid	=	0;
												int ssid = 0;
												try{
													lid					=	coId;
													if(form.getMasterCountryTblByCountryId() != null) {
														lid		=	form.getMasterCountryTblByCountryId().getCountryId(); 
													} 
													//Hashtable ht= util.getStatesListByCountry(lid);
													Hashtable ht = util.getStatesListForPatReg(lid+"");
													ArrayList listOfIds = (ArrayList)ht.get("Ids");
													Integer id=0;
													String desc="";
													int stateId=1002;
													if(form.getMasterStateTbl() != null) {
														stateId				=	form.getMasterStateTbl().getStateId();
													}
													for(int i=0; i<listOfIds.size();i++){
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														String[] couAr=desc.split("@");
														
														int stateFlag=0;
														if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
															stateFlag=Integer.parseInt(couAr[1]);
															if(stateFlag==1){
																ssid=id;
															}
														}																							
														if(stateId!=0 && id==stateId){ %>
														 <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
														 <% }else if(stateId==0 && stateFlag==1){  %>
														  <option  selected="true" value="<%=id%>"> <%=couAr[0]%></option>
														<%}else {  %>
															  <option value="<%=id%>"> <%=couAr[0]%></option>
														 <%    }						
													
													} 
												}catch(Exception ex){ex.printStackTrace();}%>
										</SELECT></TD>
								</TR>
								<TR >
									<TD align=right>City </TD>
									<TD ><input type="text" id="city"  name="city" style="text-transform:uppercase" onkeypress="return checkQuote();" class="input_field_medium validate[custom[onlyLetterSp],maxSize[40]]" /></TD>
								</TR>
								<TR >
									<TD align=right>Pincode </TD>
									<TD ><INPUT type="text" id="pincode" name="pincode" style="text-transform:uppercase" class="input_field_medium validate[custom[onlyNumbers],minSize[6],maxSize[6]]"/> </TD>
								</TR>
								 <TR >
									<TD align=right>Phone </TD>
									<TD ><INPUT type="text" id="phone" name="phone" style="text-transform:uppercase" class="input_field_medium validate[custom[onlyNumbers],minSize[10],maxSize[15]]"/> </TD>
								</TR>
								<TR >
									<TD align=right>Fax </TD>
									<TD ><INPUT type="text" id="fax" name="fax" style="text-transform:uppercase" class="input_field_medium validate[custom[onlyNumbers],minSize[10],maxSize[15]]"/></TD>
								</TR>
								<TR >
									<TD align=right>Email </TD>
									<TD ><INPUT type="text"  id="email" name="email" style="text-transform:uppercase" class="input_field_medium validate[custom[email],maxSize[50]]"/> </TD>
								</TR>
								<TR >
									<TD align=right>Contact Person  </TD>
									<TD ><INPUT type="text" id="contactPerson" name="contactPerson" style="text-transform:uppercase" onkeypress="return checkQuote();" class="input_field_medium validate[custom[onlyLetterSp],maxSize[40]]" /></TD>
								</TR>
								<TR >
									<TD align=right>Mobile Number</TD>
									<TD><INPUT  type="text" id="mobileNo" name="mobileNo" maxlength="10" style="text-transform:uppercase" class="input_field_medium validate[custom[onlyNumbers],minSize[10],maxSize[15]]"/> </TD>
								</TR>
							</TBODY>
							</TABLE>
							</td>
							<td width="59%" align="right">
							<TABLE width="100%">
							<TBODY>
								<TR align="left">
									<td colspan="2" align="left">
										<fieldset class="step">
											<legend>Payment Transaction Details</legend>
										</fieldset></td>
								</TR>
								<tr >
									<td width="40%" align="right">Country <span class="mandatory">*</span></td>
									<td width="60%" ><select id="countrynew" name="countrynew"  style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
										 <OPTION value="">Select</OPTION>
									<% try{ int coId1=0;	
										 Hashtable ht		 =  (Hashtable) application.getAttribute("countryWithFlagList");
										 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 Integer id=0; String desc="";int countryId=0;
										 if(form.getMasterCountryTblByCountryId() != null) {
											countryId		=	form.getMasterCountryTblByCountryId().getCountryId(); 
										} 
										for(int i=0;i<listOfIds.size();i++){
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											String[] couAr=desc.split("@");
											int countryFlag=0;
											if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
												countryFlag=Integer.parseInt(couAr[1]);
												if(countryFlag==1){
													coId1=id;
												}
											}
											if( countryId!=0 && id==countryId){ %>
											   <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
										  <%}else if(countryId==0 && countryFlag==1){  %>
											  <option  selected="true" value="<%=id%>"> <%=couAr[0]%></option>
										  <%}else{  %>
											  <option value="<%=id%>"> <%=couAr[0]%></option>
										  <%}		
									   
										} }catch(Exception ex){ex.printStackTrace();} %>	
									  </SELECT></td>
								</tr>
								<tr >
									<td align="right">Bank Name <span class="mandatory">*</span></td>
									<td ><select id="bank" name="bank"  style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								     <!-- <OPTION value="">Select</OPTION>  -->
										<% try{
										 Hashtable ht= util.getBankList();
										 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 Integer id=0; String desc="";int bankId=0;
										 if(form.getMasterBankTbl() != null) {
											bankId		=	form.getMasterBankTbl().getBankId(); 
										} 
										 for(int i=0;i<listOfIds.size();i++){
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==bankId){ %>
											   <option selected="true" value="<%=id%>"> <%=desc%></option>
											  <% }else {  %>
												  <option value="<%=id%>"> <%=desc%></option>
											  <%    }	
									   
									 } }catch(Exception ex){ex.printStackTrace();} %>	
									</SELECT></td>
								</tr>
								<tr >
									<td align="right">Bank Key </td>
									<td ><input type="text" id="bankKey"  name="bankKey" style="text-transform:uppercase" class="input_field_medium validate[custom[onlyNumbers],maxSize[15]]"/></td>
								</tr>
								<tr >
									<td align="right">Account No.<span class="mandatory">*</span></td>
									<td ><input type="text"  id="bankAccountNo" name="bankAccountNo" value="11111111111" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyNumbers],minSize[11],maxSize[18]]"/></td>
								</tr>
								<tr >
									<td align="right">Account Holder Name </td>
									<td ><input type="text" id="accountHolder" name="accountHolder" style="text-transform:uppercase" class="input_field_medium validate[custom[onlyLetterSp],maxSize[40]]" /></td>
								</tr>
								<tr align="left">
									<td colspan="2" align="left"><fieldset class="step">
													<legend>Other  Details</legend>
													</fieldset> </td>
								</tr>
								<tr >
									<td align="right">Reconciliation Account <span class="mandatory">*</span></td>
									<td ><select id="recacc" name="recacc"  style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
										 <!--  <OPTION value="">Select</OPTION> -->
										<% try{
										 Hashtable ht= util.getReconAccount();
										 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 Integer id=0; String desc="";long countryId=0;
										 if(form.getMasterGlAccountTbl() != null) {
											countryId		=form.getMasterGlAccountTbl().getGlAccountId(); 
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
									  </SELECT></td>
								</tr>
								<tr >
									<td align="right">Order Currency <span class="mandatory">*</span></td>
									<TD ><select id="curr" name="curr" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									 <OPTION value="">Select</OPTION>
										<% try{
										 Hashtable ht= util.getCurrencyList();
										 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 Integer id=0; String desc="";int countryId=0;
										 if(form.getMasterCurrencyTbl() != null) {
											countryId		=	form.getMasterCurrencyTbl().getCurrencyId(); 
										} 
										 for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id!=0){
													if(id==countryId){ %>
														<option selected="true" value="<%=id%>" > <%=desc%></option>
									        	<%  }else {
														if(id==1001) { %>
															<option value="<%=id%>" selected> <%=desc%></option>
													  <%}else { %>
															<option value="<%=id%>" > <%=desc%></option>
										       <%       	}
													}	
												} 
											
									   } }catch(Exception ex){ex.printStackTrace();} %>	
									  </SELECT></TD>
								</tr>
								<tr >
									<td align="right">Terms of Payment <span class="mandatory">*</span></td>
									<td ><select id="top" name="top" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									  <!-- <OPTION value="">Select</OPTION>  -->
									<% try{
										 Hashtable ht= util.getPayTermsLineItems();
										 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 Integer id=0; String desc="";int countryId=0;
										 if(form.getMasterPaymentTermsHeaderTbl()!= null) {
											countryId		=	form.getMasterPaymentTermsHeaderTbl().getPaymentTermsId(); 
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
													  </SELECT></td>
								</tr>
								<tr >
									<td align="right">Buying Group <span class="mandatory">*</span></td>
									<td ><select id="buy" name="buy" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									 <!-- <OPTION value="">Select</OPTION>  -->
										<% try{
										 Hashtable ht= util.getBuyingGroupList();
										 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 Integer id=0; String desc="";int countryId=0;
										 if(form.getMasterBuyingGroupTbl() != null) {
											countryId		=	form.getMasterBuyingGroupTbl().getBuyingGroupId(); 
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
									  </SELECT></td>
								</tr>
								<tr >
								  <td align="right">Account with Vendor </td>
								  <td ><input type="text" id="accountWith"  name="accountWith" style="text-transform:uppercase" class="input_field_medium"/>
								  </td>
								</tr>
							</TBODY>
							</TABLE>
							</td>
						</tr>
						<tr>
							<td colspan="2"> 
								<table width="100%" border="0">
									<TH class=tblFooters align=right colSpan=8>
									<%	if(request.getAttribute("buttonText")!=null){
											if(request.getAttribute("buttonText").equals("update")){
												%>
												<input type="button" value="View History" onClick="viewHistory()">
												<input name="update" type="submit" value="Update" id="update" class="addPointerEvents"  onclick="set('update');"/>
												<input name="Reset" type="Button" value="Reset" id="reset" onclick="loadValues();"/> 
								<%			}}else{		%>
												<INPUT name="save" type="submit" id="save" value="Save" class="addPointerEvents"  onclick="set('save');">
												<input name="Reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/> 
										 <% }  %>
										<input type="hidden" name="dispatch" id="dispatch"/>
										<input type="hidden" name="vendorId" id="vendorId"/>
										<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
									</TH>
								</table>
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>