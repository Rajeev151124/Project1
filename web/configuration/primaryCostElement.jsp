<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterPriCostElementTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util=Utility.getInstance();%>
<jsp:useBean id="bean1" class="com.cgsl.neura.bean.MasterPriCostElementTbl" scope="page" />		
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>		
		<script>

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
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target){		 
				document.insertForm.dispatch.value=target;
			}
			
			function getvalues(prices) {	
				var output 											= 	prices.toString(); 	
				var prices	    									= 	output.split(",");
				document.getElementById('serviceEntityID').value 	= 	prices[0];
				document.getElementById('serviceEntityName').value 	= 	prices[1];
			}
			
			$(document).ready(function(){
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});;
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
	<%			SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
				if(request.getAttribute("formBean")!=null) {
					bean1 = (MasterPriCostElementTbl)request.getAttribute("formBean"); 
					if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){%>
						$("#priCostEltId").val('<%=bean1.getPriCostEltId()%>') ;
						$("#priCostEltDesc").val('<%=bean1.getPriCostEltDesc()%>').attr("readonly", true) ;
						$("#priCostElCode").val('<%=bean1.getMasterGlAccountTbl().getGlAccountCode()%>').attr("readonly", true) ;				
						$("#priCostGlAcId").val('<%=bean1.getMasterGlAccountTbl().getGlAccountId()%>');
						$("select[name='controlAreaID'] option[value!='<%=bean1.getMasterControlAreaTbl().getControlAreaId()%>']").attr("disabled","disabled");
						$("select[name='categoryId'] option[value='<%=bean1.getMasterCostEltCategoryTbl().getCategoryId()%>']").attr("selected", true);
						$("#fromDate").val('<%=sdf.format(bean1.getValidFrom())%>').attr("readonly", true);
						$( "#fromDate").removeClass("hasDatepicker").removeAttr('id');
						$("#toDate").val('<%=sdf.format(bean1.getValidTo())%>').attr("readonly", true);
						$( "#toDate").removeClass("hasDatepicker").removeAttr('id');
					<%	if(bean1.getMasterCostCenterTbl()!=null){%>
							$("select[name='costCenterId'] option[value='<%=bean1.getMasterCostCenterTbl().getCostCenterId()%>']").attr("selected", true);
					<%	}else{%>
							$("select[name='costCenterId'] option[value='']").attr("selected", true);
					<%	}	
					}else{%>
						$("#priCostEltId").val('<%=bean1.getPriCostEltId()%>') ;
						$("#priCostEltDesc").val('<%=bean1.getPriCostEltDesc()%>') ;
						$("#priCostElCode").val('<%=bean1.getMasterGlAccountTbl().getGlAccountCode()%>') ;				
						$("#priCostGlAcId").val('<%=bean1.getMasterGlAccountTbl().getGlAccountId()%>');
						$("select[name='controlAreaID'] option[value='<%=bean1.getMasterControlAreaTbl().getControlAreaId()%>']").attr("selected", true);
						$("select[name='categoryId'] option[value='<%=bean1.getMasterCostEltCategoryTbl().getCategoryId()%>']").attr("selected", true);
						$("#fromDate").val('<%=sdf.format(bean1.getValidFrom())%>');
						$("#toDate").val('<%=sdf.format(bean1.getValidTo())%>');
					<%	if(bean1.getMasterCostCenterTbl()!=null){%>
							$("select[name='costCenterId'] option[value='<%=bean1.getMasterCostCenterTbl().getCostCenterId()%>']").attr("selected", true);
					<%	}else{%>
							$("select[name='costCenterId'] option[value='']").attr("selected", true);
					<%	}
					}
				}%>	
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Primary Cost Element</h3>    
				</div>
				<form name="insertForm" id="insertForm" method="post" action="primaryCostElementAction.do">		  
					<table width="100%">
						<tr >
							<td width="50%" align=right>Controlling Area<span class="mandatory">*</span></td>
							<td align="left" >
								<select name="controlAreaID" id="controlAreaID" onchange="getCostCenterFromControlAreaId(this.value,'costCenterId')" class="input_field_color validate[required]">
									<option value=""></option>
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
						<tr >
							<td align=right>Primary Cost Element Code <span class="mandatory">*</span></td>
							<td align="left">							
								<input type="text" name="priCostElCode" maxlength="10" id="priCostElCode" style="text-transform:uppercase" value="" class="input_field_medium validate[required,custom[onlyNumbers],minSize[10],maxSize[10]]" onblur="getPrimaryCostElementDesc(this.value,document.getElementById('controlAreaID').value,'priCostEltDesc','priCostGlAcId')" />
								<input type="hidden" name="priCostEltId" maxlength="4" id="priCostEltId"  />
								<input type="hidden" name="priCostGlAcId" maxlength="4" id="priCostGlAcId" />
							</td>
						</tr>   
						<tr >
							<td align=right>Primary Cost Element Desc <span class="mandatory">*</span></td>
							<td><input type="text" id="priCostEltDesc" name="priCostEltDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace]]" /></td>
						</tr>
						<tr >
							<td  align=right>Valid From<span class="mandatory">*</span> </td>
							<td  align="left" >
								<input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" maxlength="10" /> 
							</td> 
						</tr>
						<tr >
							<td align="right">Valid To <span class="mandatory">*</span></td>
							<td align="left" ><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],maxSize[10]] text-input datepicker" maxlength="10" ></td>                 
						</tr>
						<tr>
							<td align="right">Category <span class="mandatory">*</span></td>
							<td><select id="categoryId" name="categoryId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
		<%	 						try {
										Hashtable ht		= 	util.getCostElementCategoryList("1");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id=""; String desc="";String currencyID = "";
										if(bean1.getMasterCostEltCategoryTbl() != null) {
											 currencyID	=	bean1.getMasterCostEltCategoryTbl().getCategoryId().toString(); 
										}
										if(listOfIds!=null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(currencyID)) {	%>
													<option value="<%=id%>" selected><%=desc%></option>
		<%										}else {     %>
													<option value="<%=id%>" ><%=desc%></option>
		<%										}
											}
										} 
									}catch(Exception ex) {
										ex.printStackTrace();
									} %>
							</select></td>
						</tr>
						<tr>
							<td align="right">Default Cost Center</td>
							<td><select id="costCenterId" name="costCenterId" class="input_field_ldropdown validate[optional]"/>            
								<option value="">Select</option>
					<% 			try {int controlId=0;
									 if(bean1.getMasterControlAreaTbl()!=null){
										controlId=bean1.getMasterControlAreaTbl().getControlAreaId();
									}
									Hashtable ht		= 	util.getCostCenterFromControlAreaId(controlId);
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int prId			=	0;
									if(bean1.getMasterCostCenterTbl()  != null) {
										prId			=	bean1.getMasterCostCenterTbl().getCostCenterId(); 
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
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input name="update" type="submit" value="Update" id="update" onclick="set('updatePrimaryCostElement');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   %>
									<input name="save" type="submit" id="save" value="Save" onclick="set('savePrimaryCostElement');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#insertForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>
					</table>	
				</form> 
			</div>
		</div>
	</body>