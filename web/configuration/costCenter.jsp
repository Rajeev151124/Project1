<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterCostCenterTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util=Utility.getInstance();%>
<jsp:useBean id="bean1" class="com.cgsl.neura.bean.MasterCostCenterTbl" scope="page" />		
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>		
		<script>
	  <%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
      %>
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
			
			function set(target){		
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.insertForm.dispatch.value=target;
			}
			
			function viewHistory(){
				var value=document.getElementById('costCenterId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Cost Center ID&id='+value,'127','width=500,height=300')		
				targetWin.focus();
			}
			
			function getvalues(prices) {	
				var output 												= 	prices.toString(); 	
				var prices	    										= 	output.split(",");
				document.getElementById('serviceEntityID').value 				= 	prices[0];
				document.getElementById('serviceEntityName').value 				= 	prices[1];
			}
			
			$(document).ready(function(){
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<% if(request.getAttribute("status")!=null) {
						String message 	=	(String)request.getAttribute("status");   %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Cost Center', 
							message:  '<%=message%>', 
							timeout:   2000 
						});
				<%	} 	%>
				loadValues();
			});
			
			function loadValues(){
		<%		SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
				if(request.getAttribute("formBean")!=null) {
					bean1 = (MasterCostCenterTbl)request.getAttribute("formBean"); %>
					$("#costCenterId").val('<%=bean1.getCostCenterId()%>') ;
					$("#costCenterCode").val('<%=bean1.getCostCenterCode()%>') ;				
					$("#costCenterShortDesc").val('<%=bean1.getCostCenterShortDesc()%>');
					$("#costCenterLongDesc").val('<%=bean1.getCostCenterLongDesc()%>');
					$("select[name='controlAreaID'] option[value='<%=bean1.getMasterControlAreaTbl().getControlAreaId()%>']").attr("selected", true);
					$("select[name='costCenterHierarchyId'] option[value='<%=bean1.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()%>']").attr("selected", true);
					$("select[name='profitCenterId'] option[value='<%=bean1.getMasterProfitCenterTbl().getProfitCenterId()%>']").attr("selected", true);
					$("select[name='currencyId'] option[value='<%=bean1.getMasterCurrencyTbl().getCurrencyId()%>']").attr("selected", true);
					$("#fromDate").val('<%=sdf.format(bean1.getValidFrom())%>');
					$("#toDate").val('<%=sdf.format(bean1.getValidTo())%>');
				<%}%>	
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Cost Center</h3>    
				</div>
				<form name="insertForm" id="insertForm" method="post" action="costCenterAction.do">		  
					<TABLE width="100%">
						<% if(request.getAttribute("CostCenterBean")!=null){
							bean1=(MasterCostCenterTbl)request.getAttribute("CostCenterBean");
						}%>   
						<tr >
							<td align=right>Cost Center Code <span class="mandatory">*</span></td>
							<td align="left">							
								<input type="text" name="costCenterCode" maxlength="4" id="costCenterCode" value="" style="text-transform:uppercase" class="input_field_medium validate[required, custom[onlyLetterNumber],minSize[4],maxSize[4]]"  />
								<input type="hidden" name="costCenterId" id="costCenterId" value=""/>
							</td>
						</tr>   
						<tr >
							<td align=right>Cost Center Short Description <span class="mandatory">*</span></td>
							<td><input type="text" id="costCenterShortDesc"  name="costCenterShortDesc" style="text-transform:uppercase" class="input_field_large validate[required,custom[onlyLettersNumbersSpace]" /></td>
						</tr>
						<tr >
							<td align=right>Cost Center Long Description</td>
							<td><input type="text" id="costCenterLongDesc" name="costCenterLongDesc" style="text-transform:uppercase" class="input_field_large validate[custom[onlyLettersNumbersSpace]"  /></td>
						</tr>
						<tr >
							<td  align=right>Valid From<span class="mandatory">*</span> </td>
							<td  align="left" >
							<input type="text" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" id="fromDate" name="fromDate" maxlength="10" > 
							</td> 
						</tr>
						<tr >
							<td align="right">Valid To <span class="mandatory">*</span></td>
							<td align="left" ><input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate],maxSize[10]] text-input datepicker" id="toDate" name="toDate" maxlength="10" ></td>                 
						</tr>
						<tr >
							<td align=right>Controlling Area<span class="mandatory">*</span></td>
							<td align="left" >
								<select name="controlAreaID" id="controlAreaID" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
									<% try{
									 Hashtable ht= util.getContAreaList();
									 ArrayList listOfIds =(ArrayList)ht.get("Ids");
											 int id=0; String desc="";int contId=0;
											 if(bean1.getMasterControlAreaTbl()!=null){
												contId=bean1.getMasterControlAreaTbl().getControlAreaId();
											 }
											if(listOfIds!=null){
											 for(int i=0;i< listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString(); 
												if(contId==id){%>
												 <option value="<%=id%>" selected> <%=desc%></option>
											 <%}
											   else{ %>
								 <option value="<%=id%>"><%=desc%></option>
								<% } }}}catch(Exception ex){}%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Cost Center Hierarchy  <span class="mandatory">*</span></td>
							<td><select id="costCenterHierarchyId" name="costCenterHierarchyId" style="text-transform:uppercase" class="input_field_ldropdown validate[required]"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getCchList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int cchId			=	0;
									if(bean1.getMasterCostCenterHierarchyTbl()  != null) {
										cchId			=	bean1.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(cchId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
						</tr> 
						<tr>
							<td align="right">Profit Center<span class="mandatory">*</span></td>
							<td ><select id="profitCenterId" name="profitCenterId" style="text-transform:uppercase" class="input_field_ldropdown validate[required]"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getProfitCenterList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int prId			=	0;
									if(bean1.getMasterProfitCenterTbl()  != null) {
										prId			=	bean1.getMasterProfitCenterTbl().getProfitCenterId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(prId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
						</tr> 
						<tr>
							<td align="right">Currency <span class="mandatory">*</span></td>
							<td><select id="currencyId" name="currencyId" style="text-transform:uppercase" class="input_field_medium validate[required]">
									<option value="">Select</option>
	<%	 								try {
										Hashtable ht		= 	util.getCurrencyList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";Integer currencyID = 0;
										if(bean1.getMasterCurrencyTbl() != null) {
											 currencyID	=	bean1.getMasterCurrencyTbl().getCurrencyId(); 
										}
										if(listOfIds!=null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(currencyID.equals(id)) {  %>
													<option value="<%=id%>" selected><%=desc%></option>
	<%												}else {     %>
													<option value="<%=id%>" ><%=desc%></option>
	<%												}
												}
											} 	
										
									}catch(Exception ex) {
										ex.printStackTrace();
									} %>
							</select></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('updateCostCenter');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('saveCostCenter');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>
					</TABLE>
				</form> 
			</div>
		</div>
	</body>
<!--onchange="getccHierarchyControlAreaId(this.value,'costCenterHierarchyId')"
onchange="getprofitCenterControlAreaId(document.getElementById('controlAreaID').value,'profitCenterId')" -->