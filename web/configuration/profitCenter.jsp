<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.*"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%Utility util=Utility.getInstance();%>
<jsp:useBean id="bean1" class="com.cgsl.neura.bean.MasterProfitCenterTbl" scope="page" />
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
				var value=document.getElementById('profitCenterId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Profit Center ID&id='+value,'127','width=500,height=300')		
				targetWin.focus();
			}
			
			function getvalues(prices) {	
				var output 												= 	prices.toString(); 	
				var prices	    										= 	output.split(",");
				document.getElementById('serviceEntityID').value 				= 	prices[0];
				document.getElementById('serviceEntityName').value 				= 	prices[1];
			}
			
			$(document).ready(function(){
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});;
				<% if(request.getAttribute("status")!=null) {
					String message 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Profit Center', 
						message:  '<%=message%>', 
						timeout:   2000 
					});
				<%	} 	%>
				loadValues();
			});
			
			function loadValues(){
	<%			SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
				if(request.getAttribute("formBean")!=null) {
					bean1 = (MasterProfitCenterTbl)request.getAttribute("formBean"); %>
					$("#profitCenterId").val('<%=bean1.getProfitCenterId()%>') ;
					$("#profitCenterCode").val('<%=bean1.getProfitCenterCode()%>') ;				
					$("#profitCenterShortDesc").val('<%=bean1.getProfitCenterShortDesc()%>');
	<%				if(bean1.getProfitCenterLongDesc() != null) { %>		
						$("#profitCenterLongDesc").val('<%=bean1.getProfitCenterLongDesc()%>');
	<%				} if(bean1.getPersonResponse() != null) { %>				
						$("#personResponse").val('<%=bean1.getPersonResponse()%>');
	<%				} 	%>
					$("select[name='serviceEntityId'] option[value='<%=bean1.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("selected", true);
					$("select[name='profitCenterGroupID'] option[value='<%=bean1.getMasterProfitCenterGroupTbl().getProfitCenterGroupId()%>']").attr("selected", true);
					$("select[name='controlAreaID'] option[value='<%=bean1.getMasterControlAreaTbl().getControlAreaId()%>']").attr("selected", true);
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
					<h3>Profit Center</h3>    
				</div>
				<form name="insertForm" id="insertForm" method="post" action="profitCenternAction.do">		  
					<TABLE width="100%">
						<% if(request.getAttribute("ProfitCenterBean")!=null){
							bean1=(MasterProfitCenterTbl)request.getAttribute("ProfitCenterBean");
						}%>   
					<TR >
						<TD align=right>Profit Center Code <span class="mandatory">*</span></TD>
						<td align="left">							
							<input type="text" name="profitCenterCode" maxlength="4" id="profitCenterCode" value="" style="text-transform:uppercase" class="input_field_medium validate[required, custom[onlyLetterNumber]]"  />
							<input type="hidden" name="profitCenterId"maxlength="4" id="profitCenterId" value=""/>
							</td>
						
					</tr>   
					<TR >
						<TD align=right>Profit Center Short Description <span class="mandatory">*</span></TD>
						<TD><input type="text" id="profitCenterShortDesc" name="profitCenterShortDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace]" /></TD>
					</TR>
					<TR >
						<TD align=right>Profit Center Long Description</TD>
						<TD><input type="text" class="input_field_large validate[option]" id="profitCenterLongDesc" name="profitCenterLongDesc" style="text-transform:uppercase"  /></TD>
					</TR>
					<TR >
						<TD align=right>Person Response</TD>
						<TD><input type="text" class="input_field_medium validate[option,custom[onlyLetterSp]]" id="personResponse" name="personResponse" style="text-transform:uppercase"   /></TD>
					</TR>
					<TR >
						<TD align=right>Profit Center Group <span class="mandatory">*</span></TD>
						<TD align="left" >
							<select name="profitCenterGroupID" id="profitCenterGroupID" style="text-transform:uppercase" style="text-transform:uppercase" class="input_field_color validate[required]" >
								<option value="">select</option>
								<% try{
								 Hashtable ht= util.getProfitCenterGroupList();
								 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 int id=0; String desc="";int profitgroupId=0;
										 if(bean1.getMasterProfitCenterGroupTbl()!=null){
											profitgroupId=bean1.getMasterProfitCenterGroupTbl().getProfitCenterGroupId();
										 }
										if(listOfIds!=null){
										 for(int i=0;i< listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString(); 
											if(profitgroupId==id){%>
											 <option value="<%=id%>" selected> <%=desc%></option>
										 <%}
										   else{ %>
							 <option value="<%=id%>"><%=desc%></option>
							<% } }}}catch(Exception ex){}%>
							</select>
						</TD>
					</TR> 
					<TR >
						<TD align=right>Controlling Area <span class="mandatory">*</span></TD>
						<TD align="left" >
							<select name="controlAreaID" id="controlAreaID" onchange="getServiceEntityFromControlAreaID(this.value,'serviceEntityID')" class="input_field_color validate[required]" style="text-transform:uppercase">
								<option value="">select</option>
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
						</TD>
					</TR>
					<TR >
						<TD align=right>Service Entity <span class="mandatory">*</span></TD>
						<TD align="left" >
						<select name="serviceEntityID" id="serviceEntityID"  class="input_field_color validate[required]" style="text-transform:uppercase">
								<option value="">select</option>
								<% try{
								 Hashtable ht= util.getServiceEntityList();
								 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 int id=0; String desc="";int servID=0;
										 if(bean1.getMasterServiceEntityTbl()!=null){
											servID=bean1.getMasterServiceEntityTbl().getServiceEntityId();
										 }
										if(listOfIds!=null){
										 for(int i=0;i< listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString(); 
											if(servID==id){%>
											 <option value="<%=id%>" selected> <%=desc%></option>
										 <%}
										   else{ %>
							 <option value="<%=id%>"><%=desc%></option>
							<% } }}}catch(Exception ex){}%>
							</select>
						</td> 
					</TR> 
					<TR >
						<TD  align=right>Valid From <span class="mandatory">*</span> </TD>
						<TD  align="left" >
						<input type="text"  class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" id="fromDate" maxlength="10" name="fromDate"> 
						</td> 
					</TR>
					<TR >
						<TD align="right">Valid To <span class="mandatory">*</span></TD>
						<TD align="left" ><input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate],maxSize[10]] text-input datepicker" id="toDate" maxlength="10" name="toDate"></td>                 
					</TR> 
					<tr>
						<th class="tblFooters" align="right" colSpan="2">
	<%						if(request.getAttribute("buttonText")!=null) {	
								if(request.getAttribute("buttonText").equals("update")) {   	%>
									<input type="button" value="View History" onClick="viewHistory()" />
									<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('updateProfitCenter');"/>
									<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
	<%							}
							}else {   	%>
								<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('saveProfitCenter');"/>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
	<% 						}  %>
							<input type="hidden" name="dispatch" id="dispatch"/> 
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						</th>  
					</tr>
				</TBODY>
			</TABLE>
		</form> 
		</div>
		</div>
	</body>