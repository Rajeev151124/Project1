<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="com.cgsl.neura.bean.MasterPayerPlanTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util=Utility.getInstance();%>
 <jsp:useBean id="form" class="com.cgsl.neura.bean.MasterPayerPlanTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			$(function() {
				$('#fromDate1').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate1').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target){
				document.saveForm.dispatch.value=target;
			}
			
			function hide(){
				document.getElementById("tab1").style.display="none";
				document.getElementById("tab2").style.display="none";
				document.getElementById("tab3").style.display="none";
			}
				
			function goto(value){
				if(value=="1001"){
				document.getElementById("tab2").style.display="none";
				document.getElementById("tab1").style.display="table";
				}else if(value=="1002"){
				document.getElementById("tab1").style.display="none";
				document.getElementById("tab2").style.display="table";
				document.getElementById("tab3").style.display="none";
				}
			}
			
			function goto1(value){
				if(document.getElementById("customerGroup").value=="1003") {
					document.getElementById("tab3").style.display="table";
				} if(document.getElementById("customerGroup").value=="1004") {
					document.getElementById("tab3").style.display="table";
				} if(document.getElementById("customerGroup").value=="1005") {
					document.getElementById("tab3").style.display="table";
				} if(document.getElementById("customerGroup").value=="1001") {
					document.getElementById("tab3").style.display="none";
				} if(document.getElementById("customerGroup").value=="1002") {
					document.getElementById("tab3").style.display="none";
				}
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
					<%	if(request.getAttribute("FormBean")!=null) {
				form	=	(MasterPayerPlanTbl)request.getAttribute("FormBean"); %>
				document.getElementById('payerPlanId').value='<%=form.getPayerPlanId()%>';
				 <%
				   String pType ="1001";
					 if(form.getMasterPricingTypeTbl()!=null && !form.getMasterPricingTypeTbl().equals("")) {
						 pType = form.getMasterPricingTypeTbl().getPricingTypeId().toString();  %>
						   goto('<%=pType%>');
					 <%}
						if(form.getMasterCustomerGroupTbl()!=null){
							int cType = form.getMasterCustomerGroupTbl().getCustomerGroupId();  %>
						   goto1('<%=cType%>');
					 <%}		  %> 
				  document.getElementById('payerPlan').value='<%=form.getPayerPlan()%>';
				  document.getElementById('pricingProcedure').value='<%=form.getPayerPlan()%>';											  
			<%	if(form.getValidFrom()!=null && !form.getValidFrom().equals("") ){
					Date db = form.getValidFrom();
					String dob=util.convertDateFormat(db);%>
					document.getElementById("fromDate1").value='<%=dob%>';
			<%		   }
				if(form.getValidTo()!=null && !form.getValidTo().equals("") ){
					Date db = form.getValidTo();
					String dob=util.convertDateFormat(db);%>
					document.getElementById("toDate1").value='<%=dob%>';
	<%		   }
			}	
			if(request.getAttribute("status")!=null) {
				String status =(String)request.getAttribute("status");   %>
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Payer Plan', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
		 <%	} %>
			});	
			
			function viewHistory(){
				var value=document.getElementById('payerPlanId').value;
				window.open('changeHistory.jsp?name=Payer Plan&id='+value+'&tableName=master_payer_plan_tbl','127','width=500,height=300')
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Payer Plan/Pricing Procedure</h3>    
				</div>
				<FORM name="saveForm" id ="saveForm" action="PayerPlaninsert.do" method="post">
				<table width="100%">					
					<tr>
						  <td width="48%" height="26" align=right >Service Entity <span class="mandatory">*</span> </td>
						  <TD colspan="4"> <select id="serviceEntityId" name="serviceEntityId" class="input_field_mdropdown validate[required]" onchange="getLocationName(this.value,'locationId')">
							<option value="">Select</option>
		<% 								try {
											Hashtable ht		= 	util.getServiceEntityList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer  glid=0;String desc=""; int sid=0;
											if(form.getMasterServiceEntityTbl()!= null) {
													sid=form.getMasterServiceEntityTbl().getServiceEntityId(); 
												}
											if(listOfIds!=null) {
												for(int i=0;i<listOfIds.size();i++) {
													glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(glid).toString();	
													if(form.getMasterServiceEntityTbl()!=null) {
														if(sid==glid) {		%>
															<option value="<%=glid%>" selected> <%=desc%></option>
		<%												}	
													}else {		%>
														<option value="<%=glid%>" > <%=desc%></option>
		<% 											}
												}
											}
										}catch(Exception ex) {
											ex.printStackTrace();
										}	%>
									</select>
					</TR>
					<tr >
						  <td align=right>Location <span class="mandatory">*</span></td>
						  <td colspan=4><select id="locationId" name="locationId" class="input_field_mdropdown validate[required]">
							<option value="">Select</option>
		<% 								try {
											Hashtable ht		= 	util.getLocationList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer  glid=0;String desc=""; int sid=0;
											if(form.getMasterLocationTbl()!= null) {
													sid=form.getMasterLocationTbl().getLocationId(); 
												}
											if(listOfIds!=null) {
												for(int i=0;i<listOfIds.size();i++) {
													glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(glid).toString();	
													if(form.getMasterLocationTbl()!=null) {
														if(sid==glid) {		%>
															<option value="<%=glid%>" selected> <%=desc%></option>
		<%												}	
													}else {		%>
														<option value="<%=glid%>" > <%=desc%></option>
		<% 											}
												}
											}
										}catch(Exception ex) {
											ex.printStackTrace();
										}	%>
									</select>
							</td>
					</tr>
					<TR >
						<td align=right>Pricing Type <span class="mandatory">*</span></TD>
						<td colspan=4><select name="pricingType" id="pricingType" class="input_field_mdropdown validate[required]" onChange="goto(this.value)">
						<option value="">Select</option>
		<% 								try {
											Hashtable ht		= 	util.getPricinTypeList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer  glid=0;String desc=""; int sid=0;
											if(form.getMasterPricingTypeTbl()!= null) {
													sid=form.getMasterPricingTypeTbl().getPricingTypeId(); 
												}
											if(listOfIds!=null) {
												for(int i=0;i<listOfIds.size();i++) {
													glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(glid).toString();	
													if(form.getMasterPricingTypeTbl()!=null) {
														if(sid==glid) {		%>
															<option value="<%=glid%>" selected> <%=desc%></option>
		<%												}	
													}else {		%>
														<option value="<%=glid%>" > <%=desc%></option>
		<% 											}
												}
											}
										}catch(Exception ex) {
											ex.printStackTrace();
										}	%>
									</select>
							</td>
					</TR>
				</table>
				<table width="100%" border="0" id="tab1" style="display:none;">
					<TR >
						<td width="48%" align=right>Customer Group <span class="mandatory">*</span></TD>
						<td colspan=4><select name="customerGroup" id="customerGroup"  class="input_field_mdropdown validate[required]"  onchange="getCustomer(this.value,'customer');goto1(this.value);" />
						<option value="">Select</option>
		<% 								try {
											Hashtable ht		= 	util.getCustomerGroupList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer  glid=0;String desc=""; int sid=0;
											if(form.getMasterCustomerGroupTbl()!= null) {
													sid=form.getMasterCustomerGroupTbl().getCustomerGroupId(); 
												}
											if(listOfIds!=null) {
												for(int i=0;i<listOfIds.size();i++) {
													glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(glid).toString();	
													if(form.getMasterCustomerGroupTbl()!=null) {
														if(sid==glid) {		%>
															<option value="<%=glid%>" selected> <%=desc%></option>
		<%												}	
													}else {		%>
														<option value="<%=glid%>" > <%=desc%></option>
		<% 											}
												}
											}
										}catch(Exception ex) {
											ex.printStackTrace();
										}	%>
									</select>
							</td>
					</TR>
					<tr >
						<td align=right>Payer Plan <span class="mandatory">*</span></td>
						<td colspan=4><input id="payerPlan" type="text"  name="payerPlan" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40"/></td>
					</tr>
					<TR >
						<TD align=right>From Date <span class="mandatory">*</span> </TD>
						<td width="52%"><input  id="fromDate1" type="text"  name="fromDate1" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" maxlength="10" /> 
					</tr>
					<TR >
						<TD align=right>To Date  <span class="mandatory">*</span></TD>
						<td width="52%"><input id="toDate1" type="text" name="toDate1" class="input_field_medium validate[required,custom[custdate],future[#fromDate1],maxSize[10]] text-input datepicker" maxlength="10" />
					</tr>
				</table>
				<table width="100%" border="0" id="tab2" style="display:none;">
					<tr  colspan=8>
						  <td width="48%" height="26" align=right >Purchase Unit <span class="mandatory">*</span></td>
						  <TD colspan="4"> <select id="purchaseUnit" name="purchaseUnit" class="input_field_mdropdown validate[required]">
							<option value="">Select</option>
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
													if(form.getMasterPurchaseUnitTbl()!=null) {
														if(sid==glid) {		%>
															<option value="<%=glid%>" selected> <%=desc%></option>
		<%												}	
													}else {		%>
														<option value="<%=glid%>" > <%=desc%></option>
		<% 											}
												}
											}
										}catch(Exception ex) {
											ex.printStackTrace();
										}	%>
									</select>
							</td>
					</TR>	
					<tr  colspan=8>
						  <td width="48%" height="26" align=right >Vendor <span class="mandatory">*</span></td>
						  <TD colspan="4"> <select id="vendor" name="vendor" class="input_field_mdropdown validate[required]">
							<option value="">Select</option>
		<% 								try {
											Hashtable ht		= 	util.getVenderList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											String  glid="";String desc=""; String sid="";
											if(form.getMasterVendorTbl()!= null) {
													sid=form.getMasterVendorTbl().getVendorId(); 
												}
											if(listOfIds!=null) {
												for(int i=0;i<listOfIds.size();i++) {
													glid 		= 	listOfIds.get(i).toString();
													desc 		= 	ht.get(glid).toString();	
													if(form.getMasterVendorTbl()!=null) {
														if(sid==glid) {		%>
															<option value="<%=glid%>" selected> <%=desc%></option>
		<%												}	
													}else {		%>
														<option value="<%=glid%>" > <%=desc%></option>
		<% 											}
												}
											}
										}catch(Exception ex) {
											ex.printStackTrace();
										}	%>
									</select>
							</td>
					</TR>	
					<tr >
						  <td align=right>Pricing Procedure <span class="mandatory">*</span></td>
						  <td colspan=4><input id="pricingProcedure" type="text"  name="pricingProcedure" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40" /></td>
					</tr>
				</table>
				<table width="100%" border="0" id="tab3" style="display:none;">
					<tr >
						<td width="48%" align=right>Customer <span class="mandatory">*</span></td>
						<td width="52%" colspan=4><select id="customer" name="customer" class="input_field_mdropdown validate[required]">
						<option value="">Select</option>
		<% 								try {
											Hashtable ht		= 	util.getCustomerList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											String  glid="";String desc=""; String sid="";
											if(form.getMasterCustomerTbl()!= null) {
													sid=form.getMasterCustomerTbl().getCustomerId(); 
												}
											if(listOfIds!=null) {
												for(int i=0;i<listOfIds.size();i++) {
													glid 		= listOfIds.get(i).toString();
													desc 		= 	ht.get(glid).toString();	
													if(form.getMasterCustomerTbl()!=null) {
														if(sid.equals(glid)) {		%>
															<option value="<%=glid%>" selected> <%=desc%></option>
		<%												}	
													}else {		%>
														<option value="<%=glid%>" > <%=desc%></option>
		<% 											}
												}
											}
										}catch(Exception ex) {
											ex.printStackTrace();
										}	%>
									</select>
							</td>
					</tr>
				</table>
				<table width="100%" border="0">
					<TH class=tblFooters align=right 
						colSpan=8> <%
							if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("update")){	%>
								<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
								<input type="button" value="View History" onClick="viewHistory()" />
						<%	}}	else{	%>
						 <INPUT name="save" type="submit" id="save" value="Save" onclick="set('save');">
						 <% }  %>
						<input name="reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/> 
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="payerPlanId" id="payerPlanId"/>
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					</TH>
				</table>
				</FORM>
			</div>
		</div>
	</body>