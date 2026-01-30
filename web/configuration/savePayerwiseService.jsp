<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.PayerWiseServicesTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterBillHeadsTbl"%>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PayerWiseServicesTbl" scope="page" />

<%  Utility util = Utility.getInstance(); 
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy hh:mm a");
	long serverTime 			=	System.currentTimeMillis(); // Get current server time.
	java.util.Date resultdate 	=	new java.util.Date(serverTime);
	String currentDate			=	sdf.format(resultdate);
	
 %>

<html>
<head>
<style>
                .pointerEvents{
                pointer-events:none !important;
                }
</style>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
</head>
<script>
 
		function loadValues(){
	
	<%		int k =1;	
			if(request.getAttribute("formBean") != null) {
				
						form 	=	( PayerWiseServicesTbl)request.getAttribute("formBean");
						if(form!=null){		%>
							addConditionRows('update');
							$("#description<%=k%>").attr('checked', true); 
					<%		if(form.getPayerWiseServicesId()!=null){%>
								$("#payerservicesId<%=k%>").val('<%=form.getPayerWiseServicesId()%>');
					<%		}if(form.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()!=null){%>
								$("#customerGroup1").val('<%=form.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()%>');
								$("#customerGroupHidden").val('<%=form.getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()%>');
					<%		}if(form.getMsCustomerSpTbl().getCustomerSpCode()!=null){%>
								$("#payerplan1").val('<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>');
								$("#payerplanHidden").val('<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>');
					<%		}
							if(form.getMasterBillHeadsTbl().getBillHeadsId()!= null) { %>
								$("#billhead<%=k%>").val('<%=form.getMasterBillHeadsTbl().getBillHeadsId()%>').attr("selected","selected");
								$("#billhead<%=k%> option[value!='"+$("#billhead<%=k%>").val()+"']").attr("disabled","disabled");
				<%			}if(form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) { %>
								//$("#procedure").val('<%=form.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>').attr("selected","selected");
								$("#procedure<%=k%>").val('<%=form.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>');
								document.getElementById("procedure<%=k%>").readOnly = true;
								$("#procedureId<%=k%>").val('<%=form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>');
								document.getElementById("procedureId<%=k%>").readOnly = true;
				<%			} if(form.getServiceAliasCode() != null) { %>	
								//$("#remark1").val('<%=form.getServiceAliasCode()%>');
								$("#remark<%=k%>").val('<%=form.getServiceAliasCode()%>');
				<%			} if(form.getServiceAliasName() != null) { %>	
								//$("#remark11").val('<%=form.getServiceAliasName()%>');
								$("#remark1<%=k%>").val('<%=form.getServiceAliasName()%>');
				<%			} %>
							
				<%			k++;
						}
			}else{ %>
				//addConditionRows();
							
	<%		}%>	
			var payerservicesId=document.getElementById('payerservicesId').value='<%=form.getPayerWiseServicesId()%>';
		}

		function set(target){ 
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
					document.saveForm.dispatch.value=target; 
				}


		function selfValidate()
		{
			var val = document.getElementById("customerGroup1").value; 
			if(val=='Z003'){
				document.getElementById("payerplan1").style.display = "";
			}else if(val=='Z004'||val=='Z010'){
				document.getElementById("payerplan1").style.display = "none";
			}
		}
		$(document).ready(function(){
			$("#addSurgicalHistory").click(function(){	
				//document.getElementById("save").disabled 			= 	false;
				$("#procedure"+incrementTemp).click(function(){											
					var idPro		=		$(document.activeElement).attr("id");
					var charVal		=		idPro.substring(idPro.length-1,idPro.length);											
					x				=		charVal;	
				});
			});
			$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%  if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'change Alias name', 
						message:  '<%=status%>', 
						timeout:   2000 
							});
			<%	} 	%>	
			loadValues();
			if(document.getElementById('update')!=null && document.getElementById('update').value=="Update"){
				document.getElementById('addSurgicalHistory').disabled = true;
				document.getElementById('payerplan1').disabled = true;
				document.getElementById('customerGroup1').disabled = true;
				document.getElementById('clear1').style.visibility="hidden";
				//document.getElementById('billhead1').disabled = true;
				
			}
			
		});
		var incrementTemp=0;var x;
		function auto(x){
			$(function() {														
				//incrementTemp++;
				//x	=	incrementTemp;	
				console.log("===="+x+"=========="+document.getElementById('billhead1').value);
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#procedure"+x).autocomplete({											
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchServicesForClinicalRecordAlias&billheadId="+document.getElementById('billhead'+x).value+"&customerGroup="+document.getElementById('customerGroup1').value+"&payerplan="+document.getElementById('payerplan1').value,
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
					},
					select: function( event, ui ) {																								
						$( "#procedure"+x).val( ui.item.matName);
						$( "#procedureId"+x).val( ui.item.matId);												
						document.getElementById("procedure"+x).readOnly=true;
						return false;
					},
					change: function( event, ui ) {												
						if(ui.item==null){
							document.getElementById("procedure"+x).value='';
							document.getElementById("procedureId"+x).value='';
							return false;
						}else{
							document.getElementById("procedure"+x).readOnly=true;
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
					.append( "<a>" + item.matName +"=>"+item.matGrpName+"=>"+item.matDeptName+"</a>" )
					.appendTo( ul );
					
				};					
			});									
		}
		
		
		function resetServiceValue(){
			document.getElementById('serviceId').value="";
			document.getElementById('serviceName').value="";
			document.getElementById('serviceName').readOnly=false;
		}
		
//newly added by sagar
		function getCptValueFromChild(codeId,iteration,purpose,desc){				
			if(purpose=="medicalHis"){
				if(iteration>0){	
					document.getElementById('description'+iteration).value=desc;											
					document.getElementById('description'+iteration).focus();
					document.getElementById('payerservicesId'+iteration).value=codeId;
				}else{		
					document.getElementById('description').value=desc;											
					document.getElementById('description').focus();
					document.getElementById('payerservicesId'+iteration).value=codeId;
				}
			}
		}
									
		function setTarrif(iteration){
			var payerGrp=document.getElementById('billhead'+iteration).value;								
		}					
		function addConditionRows(val) {
				document.getElementById('pastSurgicalHistoryTblRow').style.display = "table-row";
				var tbl 		= 	document.getElementById('pastSurgicalHistoryTbl');
				var lastRow 	= 	document.getElementById('payerWiseServiceAliasLength').value;
				var iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				var cell1 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('input');
				el0.type		= 	'checkbox';
				
				el0.name 		= 	'description' + iteration;
				el0.id 			= 	'description' + iteration;
				el0.readOnly    =   true;
				el0.setAttribute('class','input_field_medium validate[required]');
				var el0h 		= 	document.createElement('input');
				el0h.type		= 	'hidden';
				el0h.name 		= 	'payerservicesId' + iteration;
				el0h.id 		= 	'payerservicesId' + iteration;
				cell1.appendChild(el0h);
				cell1.appendChild(el0);
				//sagar
				var cell2 		= 	row.insertCell(1);
				var el2 		= 	document.createElement('SELECT') ;
				el2.name 		= 	'billhead' + iteration;
				el2.id 			= 	'billhead' + iteration;
				el2.className	=	"input_field_mdropdown validate[required]";	
				
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el2.options.add(objOption) 
	<% 			try {
					Hashtable ht			=	util.getAllBillHeads();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					Long id			=	0l; 
					String desc			=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 					= 	Long.parseLong(listOfIds.get(i).toString());
						desc 				= 	ht.get(id).toString();	%>
						var objOption1 		= 	document.createElement('option') ;  
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el2.options.add(objOption1);
		<%	
	 				}
				} catch (Exception ex) {
					ex.printStackTrace();
				}	%>
				el2.onchange	=	function (){auto(iteration);};
				//el2.onchange	=	function (){setTarrif(iteration);};
				cell2.appendChild(el2); 
				//sagar end
				
				
				var cell5 		= 	row.insertCell(2);
				var el5 		= 	document.createElement('input');
				el5.type		= 	'text';
				//el5.readOnly=true;
				el5.name 		= 	'procedure'+ iteration;
				el5.id 			= 	'procedure' + iteration;
				//el5.readOnly    =   true;
				el5.setAttribute('class','input_field_medium validate[required]');				
				var el1h 		= 	document.createElement('input');
				el1h.type		= 	'hidden';
				el1h.name 		= 	'procedureId'+ iteration;
				el1h.id 		= 	'procedureId' + iteration;
				cell5.appendChild(el5);
				cell5.appendChild(el1h);
				var cell6		=	row.insertCell(3);
				var el6			=	document.createElement('input');
				el6.type		=	'button';
				el6.name		=	'clear'+iteration;
				el6.id			=	'clear'+iteration;
				el6.value		=	'clear';
				el6.onclick		=	function(event){
												var clearId		=	event.target.id;												
												var lastChar	=	clearId.substring(clearId.length-1,clearId.length);
												document.getElementById('procedure'+lastChar).value	=	'';
												document.getElementById('procedureId'+lastChar).value	=	'';
												document.getElementById('procedure'+lastChar).readOnly	=	false;												
												x=lastChar;
									}
				cell5.appendChild(el6);
				var cell3 		= 	row.insertCell(3);
				var el3 		= 	document.createElement('input');
				el3.type		=	'text';
				el3.name 		= 	'remark' + iteration;
				el3.id 			= 	'remark' + iteration;
				el3.setAttribute('class','input_field_medium validate[optional]');
				cell3.appendChild(el3);
				var cell5 		= 	row.insertCell(4);
				var el5 		= 	document.createElement('input');
				el5.type		=	'text';
				el5.name 		= 	'remark1' + iteration;
				el5.id 			= 	'remark1' + iteration;
				el5.setAttribute('class','input_field_medium validate[optional]');
				cell5.appendChild(el5);
				var cell4 = row.insertCell(5);
				var el4 = document.createElement('img');
				el4.name = 'del'+ iteration;
				el4.id =  iteration;
				el4.src="images/delete.png";				
				el4.onclick = function(event){deletePastSurgicalHistoryRow(event.target.id)};
				cell4.appendChild(el4);
				document.saveForm.payerWiseServiceAliasLength.value	=	iteration;
				
				$("#saveForm").validationEngine();
			}
			
		//delete
			function deletePastSurgicalHistoryRow(event) {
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
									incrementTemp		=	incrementTemp-1;									
								var tbl 		= 	document.getElementById('pastSurgicalHistoryTbl');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("pastSurgicalHistoryTbl").deleteRow(index);									
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;											
											document.getElementById('description'+i).id				=	'description' + j;
											document.getElementById('description'+j).name		=	'description' + j;
											document.getElementById('payerservicesId'+i).id				=	'payerservicesId' + j;
											document.getElementById('payerservicesId'+j).name			=	'payerservicesId' + j;											
											document.getElementById('billhead'+i).id			=	'billhead' + j;
											document.getElementById('billhead'+j).name			=	'billhead' + j;											
											document.getElementById('remark' + i).id			=	'remark' + j;
											document.getElementById('remark' + j).name			=	'remark' + j;
											document.getElementById('remark1' + i).id			=	'remark' + j;
											document.getElementById('remark1' + j).name			=	'remark' + j;
											document.getElementById('procedure'+i).id			=	'procedure' + j;
											document.getElementById('procedure'+j).name			=	'procedure' + j;
											document.getElementById('procedureId'+i).id			=	'procedureId' + j;
											document.getElementById('procedureId'+j).name		=	'procedureId' + j;
											document.getElementById('clear'+i).id				=	'clear' + j;
											document.getElementById('clear'+j).name				=	'clear' + j;
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'del' + j;
											document.getElementById(j).onclick					=	function(event){deletePastSurgicalHistoryRow(event.target.id)};
										});
									}
									document.getElementById('payerWiseServiceAliasLength').value				=	length-2;
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('pastMedicalHistoryTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}

	
			
</script>
<body>
<div id="content">            
 	<div id="wrapper">
		<div style="" id="titletxt">
			<h3>Payer Wise Service Alias</h3>    
		</div>
		
		<form id="saveForm" name="saveForm" action="savePayerwiseServiceAction.do" method="post">
		<table width="100%">
		<tr>
			<td align="left">
					<select name="customerGroup1" id="customerGroup1"  class="input_field_mdropdown"  style="text-transform:uppercase" onChange="selfValidate(this.value);">
											<% 			try {
														Hashtable ht				= 	util.getMsCustomerAccGroupList();
														ArrayList listOfIds 		=	(ArrayList)ht.get("Ids");
														String  id					=	""; 
														String desc					=	"";
														if(listOfIds != null) {
													int listOfIdsSize	=	listOfIds.size();
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
											<%				}
												}ht.clear();
													} catch(Exception ex) {
														ex.printStackTrace();
													} 	%>
				</select> 
				
									<select name="payerplan1" id="payerplan1" style="text-transform:uppercase" >
									<option value="0110000006" selected >SELF</option>
											<% 			try {
														Hashtable ht				= 	util.getCustomerListforAllTypesExceptGipsaPayer("");
														ArrayList listOfIds 		=	(ArrayList)ht.get("Ids");
														String  id					=	""; 
														String desc					=	"";
														if(listOfIds != null) {
													int listOfIdsSize	=	listOfIds.size();
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
											<%				}
												}ht.clear();
													} catch(Exception ex) {
														ex.printStackTrace();
													} 	%>
											</select>      
										
										<input type="button" name="addSurgicalHistory" id="addSurgicalHistory" value="Add" onclick="addConditionRows();"/>
										</td>
										
										
								</tr>
								
					<tr id="pastSurgicalHistoryTblRow" style="display:none">
						<td>
							<table width="100%" id="pastSurgicalHistoryTbl" border="0">
								<tr class="hder">
									<td align="center" width="50px">S.No</td>
									<td  align="center" width="300px">Bill Head</td>
									<td align="center" width="300px">service Name</td>
									<td align="center" width="100px">Alias service Code</td>
									<td align="center" width="70px">Alias service Name</td>
									<td align="center" width="50px">delete</td>
								</tr>						
							</table>
							<input type="hidden" id="payerWiseServiceAliasLength" name="payerWiseServiceAliasLength" value="0"/>								
						</td>
					</tr>
						<tr id="payerPlanAddButtonId" >
						<th class="tblFooters" align="right" colspan="2">
						<%			if(request.getAttribute("buttonText") != null) {	
												if(request.getAttribute("buttonText").equals("update")) {	%>
													<!--<input type="button" value="View History" onclick="viewHistory()">-->
													<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updatePayerWiseAlias')" />
													<!--<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>-->
								<%				}
											} else {	%>
												<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('savePayerWiseAlias');" />
												<!--<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>-->
								<% 			}  	%>
						
								
								<input type="hidden" id="dispatch" name="dispatch">
								<input type="hidden" id="payerservicesId" name="payerservicesId"/> 
								<input type="hidden" id="procedureId" name="procedureId" value=""/>
								<input type="hidden" id="billhead1" name="billhead1" value=""/>
								<input type="hidden" id="customerGroupHidden" name="customerGroupHidden" value=""/>
								<input type="hidden" id="payerplanHidden" name="payerplanHidden" value=""/>
						</tr>
		</table>
	</div>
 </div>
</body>
</html>