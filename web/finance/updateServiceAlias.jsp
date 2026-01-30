<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import	=	"java.util.Date" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<jsp:useBean id="form2" class="com.cgsl.neura.bean.PatientPaymentApportionmentTbl" scope="page" />
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
%>
<script>
	function set(target){
				document.UpdateServiceAliasActionForm.dispatch.value=target;
			}
	$(document).ready(function(){
		
		<%  if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Update Alias Name', 
						message:  '<%=status%>', 
						timeout:   2000 
							});
			<%	} 	%>	
			<%if(request.getAttribute("patientId")!=null){
				String paId=(String)request.getAttribute("patientId");%>
				document.getElementById("patientId").value='<%=paId%>';
			<%	}%>
			<%if(request.getAttribute("episodeId")!=null){
				String epid=(String)request.getAttribute("episodeId");%>
				document.getElementById("episodeId").value='<%=epid%>';
			<%	}%>
			<%if(request.getAttribute("patientName")!=null){
				String pname=(String)request.getAttribute("patientName");%>
				document.getElementById("patientName").value='<%=pname%>';
			<%	}%>
			<%if(request.getAttribute("payerName")!=null){
				String pname=(String)request.getAttribute("payerName");%>
				document.getElementById("payerName").value='<%=pname%>';
			<%	}%>
			
			
		
});		
	


	
	
	$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchUpdateserviceAlias",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						$(" #episodeId ").val( ui.item.episode );
						document.getElementById("episodeId").readOnly=true;
						$(" #patientName ").val( ui.item.name );
						document.getElementById("patientName").readOnly=true;
						$(" #payerName ").val( ui.item.payername );
						document.getElementById("payerName").readOnly=true;
						$(" #customerspCode ").val( ui.item.payercode );
						document.getElementById("customerspCode").readOnly=true;
						
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("episodeId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("payerName").value='';
							document.getElementById("customerspCode").value='';
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name +"-" +item.episode+ "</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetPatientValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("episodeId").value='';
				document.getElementById("episodeId").readOnly=false;
				document.getElementById("patientName").value='';
				document.getElementById("patientName").readOnly=false;
				document.getElementById("payerId").value='';
				document.getElementById("payerId").readOnly=false;
			}
			
			function checkValidation() {
				var patientId=document.getElementById("patientId").value;
					if(patientId==""){
						jQuery.blockUI({
							theme : true,
							title : 'Mandatory',
							message : 'Please Enter PatientId',
							timeout : 2000
						});
						
						return false;
					}
					
				}
			
			 function checkValidationUpdate() {
				var patientId=document.getElementById("patientId").value;
					if(patientId==""){
						jQuery.blockUI({
							theme : true,
							title : 'Mandatory',
							message : 'Please Enter PatientId',
							timeout : 2000
						});
						
						return false;
					} 
				
			}
			
			
				
						
</script>
		<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Update Service Alias</h3>    
				</div>
				<form name="UpdateServiceAliasActionForm" action="UpdateServiceAliasAction.do" method="post">
				
				<table width="100%" border="0">
					<tr>
						<td colspan="2">
								<table width="100%">
									<tbody>										
										<tr >
											<td width="50%" align=right>Patient ID<span class="mandatory">*</span></td>
											<td width="50%" >
												<input type="text" id="patientId"  size="15" name="patientId" maxlength="14" /> 
												<input type="reset" id="patClear" name="patClear" value="Clear" onclick="resetPatientValues();"/>
												<input type="submit" name="search" value="Search"  id="search" onclick="set('search');return checkValidation()"/>
											</td>
										</tr>
										<tr >
											<td width="21%" align=right>Episode ID</td>
											<td width="15%" ><input type="text" id="episodeId" readonly="readonly"  name="episodeId"  size="15" />
											</td>
										</tr>
										<tr >
											<td align=right width="15%">Patient Name </td>
											<td width="15%"><input type="text" id="patientName" readonly="readonly"   size="20" name="patientName" /></td>
										</tr>
										<tr >
											<td align=right width="15%">Current Payer </td>
											<td width="15%"><input type="text" id="payerName" readonly="readonly"   size="20" name="payerName" /></td>
											<td align=right><input type="submit" name="update" value="update"  id="update" onclick="set('update');return checkValidationUpdate()"/></td>
										</tr>
									</tbody>
								</table>
								<div style="width:100%; height:350px; overflow:scroll; border:1px solid">
									<table width="100%" border="0" id="tblSample" >
									
									
									    <tr class="hder">
											<td width="10%">service Name</td>
											<td width="10%">Service Code</td>
											<td width="10%">Order Date</td>
											<td width="10%">Alias ServiceName</td>
											<td width="10%">Alias Service Code </td>
										</tr>
							<%
										String sId="";
										String serviceName="";
										String serviceCode="";
										String date="";
										String serviceAliasName="";
										String serviceAliasCode="";
										Date newDate=null;
										ArrayList servicesValueList	=	null;
										int k=1;
										SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy/MM/dd");
										
										if(request.getAttribute("servicesList")!=null){
											servicesValueList	=	(ArrayList)request.getAttribute("servicesList");
										}
										if(  servicesValueList!=null && servicesValueList.size()>0){ 
											int size=servicesValueList.size();
												 
												for (int i = 0; i <size; i++){
														Object[] obj	=	(Object[])servicesValueList.get(i);
														if(obj.length>0 && obj[0]!=null){
															sId=obj[0].toString();
														}
														if(obj.length>1 && obj[1]!=null && !obj[1].toString().equals("")){
															serviceName=obj[1].toString();
															
														}else if(obj.length>2 && obj[2]!=null){
															serviceName=obj[2].toString();
															
														}else{
															serviceName="";
														}
														if(obj.length>3 && obj[3]!=null){
															serviceCode=obj[3].toString();
														}else{
															serviceCode="";
														}
														
														if(obj.length>5 && obj[5]!=null){
															serviceAliasCode=obj[5].toString();
														}else{
															serviceAliasCode="";
														}
														if(obj.length>6 && obj[6]!=null){
															serviceAliasName=obj[6].toString();
														}
														else{
															serviceAliasName="";
														}
														%>
									<TR id="row<%=k%>">
											<td><input type="text" id="serviceAlias<%=k%>"  name="serviceAlias<%=k%>" readOnly value="<%=serviceName%>"></td>
											<td><input type="text" id="serviceCode<%=k%>"  name="serviceCode<%=k%>" readOnly value="<%=serviceCode%>" ></td>
											<td><input type="text" id="serviceDate<%=k%>"  name="serviceDate<%=k%>" readOnly value="<%=sdf.format((Date)obj[4])%>" ></td>
											<td><input type="text" id="serviceAliasName<%=k%>"  name="serviceAliasName<%=k%>"  value="<%=serviceAliasName%>" ></td>
											<td><input type="text" id="serviceAliasCode<%=k%>"  name="serviceAliasCode<%=k%>"  value="<%=serviceAliasCode%>" >
											<input type="hidden" name="servicerenderedId<%=k%>" id="servicerenderedId<%=k%>" value="<%=sId%>"></td>
											
											
									</TR>
									<%k=k+1;}%>
									
									<%}%>
									
									</table>
								</div>
						</td>
						
					</tr>
					<input type="hidden" id="TotalRows" name="TotalRows" value=<%=k%> />  
					<input type="hidden" name="dispatch" id="dispatch"/> 
					<input type="hidden" name="customerspCode" id="customerspCode"/> 
					
				</table>
				
				
				</form>
			</div>
		</div>
	</body>