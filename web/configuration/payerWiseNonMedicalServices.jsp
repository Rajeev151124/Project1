<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.text.SimpleDateFormat"%>

<%@page import="java.util.Date"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.cgsl.neura.bean.NonMedicalServicesTbl" %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NonMedicalServicesTbl" scope="page" />
<% Utility util = Utility.getInstance(); 
DecimalFormat df     	= 	new DecimalFormat("#0.00");%>	
<%
ArrayList al=null; 
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
SimpleDateFormat sdfdate	=	new SimpleDateFormat("dd/MM/yyyy");
SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
%>
<SCRIPT LANGUAGE="JavaScript" type="text/javascript" SRC="js/timepicker.js"></SCRIPT>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>

<style>
	
	tr.break td {
		padding-top: 8px;
	}
	.padding-on-right {
	  padding-right: 15px;
	}
	 .pointerEvents{
                pointer-events:none !important;
                }

</style>
	<script>

		var drId = new Array();
		function set(target){
			$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
			document.saveForm.dispatch.value=target;
		}
		var xmlHttp;
		var fieldName;
		var stateValue				=	"";

		function GetXmlHttpObject() {
			var xmlHttp				=	null;
			try  {
				xmlHttp				=	new XMLHttpRequest();  // Firefox, Opera 8.0+, Safari
			} catch (e) { 		
				try {
					xmlHttp			=	new ActiveXObject("Msxml2.XMLHTTP");  // Internet Explorer
				} catch (e) {
					xmlHttp			=	new ActiveXObject("Microsoft.XMLHTTP");
				}
			}
			return xmlHttp;
		}
		function stateChangedGeneric() { 
			if (xmlHttp.readyState == 4) { 
				var combo					=	document.getElementById(fieldName);
				combo.options.length		=	0;
				var results					=	xmlHttp.responseText;		
				if(results != null && results !="") {
						var items			=	results.split("~");		
						var count			=	items.length;
						var i				=	0;
						var j				=	1;
						combo.options[0] 	= 	new Option('','');
						while(i < count) {
							var m 			= 	new Option(items[i+1],items[i]);
							combo.options[j]=	m;
							if(stateValue!="" && stateValue == items[i+1]){
								combo.options[j].selected 	= 	true;
							}
							i 				= 	i + 2;
							j 				= 	j + 1;
						}
					}
				jQuery.unblockUI();	
			}
		}
	
		function getPayerPlan(str,name)	{
			var customergroup			=	str;	
			fieldName	 			= 	name;					
			 xmlHttp					=	GetXmlHttpObject();
			if(xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				var url       	 	=   "ajaxAction.do?dispatch=getPayerPlan&customergroup="+customergroup;
				xmlHttp.onreadystatechange	=	stateChangedGeneric;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
				jQuery.blockUI({ css: { border: 'none', 
										padding: '10px', 
										backgroundColor: '#000', 
										'-webkit-border-radius': '10px', 
										'-moz-border-radius': '10px', 
										opacity: .5, 
										color: '#fff'
									} });
			}
		}
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchServicesForNonMedicalServices",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#serviceId" ).val( ui.item.matId);
					//document.getElementById("serviceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("serviceId").value='';
						return false;
					}else{
						//document.getElementById("serviceName").readOnly=true;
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
		function getServicedetails(){
			var str			=	document.getElementById('serviceId').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Non-Medical Services', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			document.getElementById("serviceTbl").style.display ="table";
			document.getElementById("buttonTbl").style.display ="table";
			var matId 	= 	document.getElementById("serviceId").value;
			var matName = 	document.getElementById("serviceName").value;	
			if(drId.indexOf(matId) != -1) {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Non-Medical Services', 
					message:  'This Service is already added', 
					timeout:   2000 
				});
				document.getElementById("serviceName").value='';
				document.getElementById("serviceId").value='';
				return false;
				
			}else {
				drId.push(matId);	
				getServiceNames(matId,matName);
			}
			document.getElementById("save").disabled = false;
		}
		
		function getServiceNames(matId,matName) {
			var serTab		=	document.getElementById('serviceTblLength').value;
			var tbl 		= document.getElementById('serviceTbl');				
			//var iteration	= tbl.rows.length;
			var iteration	= 0;
			if(matId==''){
				iteration	= matName;
			}else{
				iteration	= tbl.rows.length;
			}
			//var iteration	= tbl.rows.length;	
			var row 		= tbl.insertRow(iteration);												
			
			/*var cell0 = row.insertCell(0);						
			var el0	  = document.createElement("label");
			e		  = document.createTextNode(iteration);
			el0.id	  = "sno"+ iteration;
			el0.name  = "sno"+ iteration;
			el0.size  = 10 ;
			cell0.appendChild(e);				
			cell0.appendChild(el0);*/
			
			var cell0 = row.insertCell(0);
			var checkItem = document.createElement('input');
			checkItem.type='checkbox';
			checkItem.checked='true';
			checkItem.name  ='sno'+iteration;
			checkItem.id	='sno'+iteration;
			checkItem.value = "on";
			cell0.appendChild(checkItem);
			var textNode = document.createTextNode(' '+iteration);
			cell0.appendChild(textNode);
			checkItem.checked=true;
			
			
			var cell2 	= row.insertCell(1);
			var el1     = document.createElement('input');
			var el14  	= document.createElement('input');
			el14.type 	= 'hidden';
			el14.name 	= 'customerGroup' + iteration;
			el14.id   	= 'customerGroup' + iteration;
			
			var el15  = document.createElement('input');
			el15.type = 'hidden';
			el15.name = 'payerPlan' + iteration;
			el15.id   = 'payerPlan' + iteration;
			
			var el1h 	= document.createElement('input');
			el1h.type 	= 'text';
			el1h.name 	= 'materialId' + iteration;
			el1h.id   	= 'materialId' + iteration;	
			el1h.setAttribute("readOnly","true");
			el1h.size    = 30 ;
			el1h.value 	= matId;
			cell2.appendChild(el14);
			cell2.appendChild(el15);
			cell2.appendChild(el1h);
			
			var cell3 	= row.insertCell(2);
			var el1		= document.createElement("input");
			el1.type	= "text";
			el1.id		= "materialName"+iteration;
			el1.name	= "materialName"+iteration;	
			el1.setAttribute("readOnly","true");
			el1.size    = 50 ;
			el1.value	= matName;
			
			var el16  = document.createElement('input');
			el16.type = 'hidden';
			el16.name = 'genBy' + iteration;
			el16.id   = 'genBy' + iteration;
			
			var el17  = document.createElement('input');
			el17.type = 'hidden';
			el17.name = 'genTime' + iteration;
			el17.id   = 'genTime' + iteration;
			
			cell3.appendChild(el16);
			cell3.appendChild(el17);
			cell3.appendChild(el1);
			
			/*var cell4    = row.insertCell(3);
			var el11     = document.createElement('img');
			el11.name    = 'quaRowDel' + iteration;
			el11.id 	 = 'quaRowDel' + iteration;
			el11.src	 = "images/delete.png";
			el11.size    = 10 ;
			el11.onclick = function(){deleteRecordFromQualDtsTbl(iteration)};
			cell4.appendChild(el11);*/
			
			document.getElementById("serviceTblLength").value=iteration;	
			document.getElementById("serviceId").value='';
			document.getElementById("serviceName").value='';
		}
	/* 	function deleteRecordFromQualDtsTbl(index) {
				document.getElementById('quaRowDel' + index).onclick			=	"";
				$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('quaRowDel' + index).onclick			=	function(){deleteRecordFromQualDtsTbl(index)};
						},
						Yes: function () {
							var length=document.getElementById('serviceTbl').rows.length-1;
							document.getElementById("serviceTbl").deleteRow(index);
							for(var i=index+1;i<=length-1;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('sno'+i).id				 =	'sno' + j;
									document.getElementById('sno'+j).name			 =	'sno' + j;
									document.getElementById('materialId'+i).id		 =	'materialId' + j;
									document.getElementById('materialId'+j).name	 =	'materialId' + j;
									document.getElementById('materialName'+i).id	 =	'materialName' + j;
									document.getElementById('materialName'+j).name	 =	'materialName' + j;
									document.getElementById('quaRowDel' + i).id		 =	'quaRowDel' + j;
									document.getElementById('quaRowDel' + j).name	 =	'quaRowDel' + j;
									document.getElementById('quaRowDel' + j).onclick =	function(){deleteRecordFromQualDtsTbl(j)};
								}(i));	
							}
     							document.getElementById('serviceTblLength').value		=	length-1;
								if(document.getElementById('serviceTblLength').value == 0) {														
									document.getElementById("serviceTbl").style.display ="none";
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('serviceTblLength').value != 0){
								document.getElementById('quaRowDel' + index).onclick =	function(){deleteRecordFromQualDtsTbl(index)};
							}
						}
					});
			} */

		   $(document).ready(function() { 
		   $("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				<%  if(request.getAttribute("mess")!= null) {
						String status 	=	(String) request.getAttribute("mess");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Non-Medical Services', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			   <%	} 	%>
			  <% Vector payernames 		= 	new Vector();
					try {
						if(request.getAttribute("payername") != null) {
							String str 			= 	request.getAttribute("payername").toString();
							System.out.println("******str*****"+str);
							StringTokenizer st	= 	new StringTokenizer(str,",");
							while(st.hasMoreTokens()) {
								payernames.add(st.nextToken());			
							}
						} 
					} catch (Exception e) {
						e.printStackTrace();
					}	%>	
			   loadValues();
		}); 
		 
		 function loadValues() {
			 
			 <% if(request.getAttribute("custGroup")!=null && !request.getAttribute("custGroup").equals("")){%>
					document.getElementById("customerGroup").value    = 	'<%=request.getAttribute("custGroup")%>';
			 <% }ArrayList	serList	=	(ArrayList)request.getAttribute("servicesList");
				if(serList!=null && serList.size()>0){ %>
					document.getElementById("serviceTbl").style.display='table';
					document.getElementById("buttonTbl").style.display='table';
					//document.getElementById("add").disabled=true;
				<%	Iterator serListIt	=	serList.iterator();	
					int nms	=	1;
					while(serListIt.hasNext()){
						NonMedicalServicesTbl medSer		=	(NonMedicalServicesTbl)serListIt.next(); %>
						getServiceNames('','<%=nms%>');
				<%		if(medSer.getMsMatServiceHeaderSpTbl() != null && medSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) { 	%>
							document.getElementById("materialId<%=nms%>").value    = 	'<%=medSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
				<%		}if(medSer.getMsCustomerSpTbl() != null && medSer.getMsCustomerSpTbl().getCustomerSpCode() != null) { 	%>
							document.getElementById("payerPlan<%=nms%>").value    = 	'<%=medSer.getMsCustomerSpTbl().getCustomerSpCode()%>';
				<%		}if(medSer.getCustomerGroup() != null && !medSer.getCustomerGroup().equals("")) { 	%>
							document.getElementById("customerGroup<%=nms%>").value    = 	'<%= medSer.getCustomerGroup()%>';
							getPayerPlan(document.getElementById("customerGroup<%=nms%>").value,'payerPlan');
				<%		}if(medSer.getMsMatServiceHeaderSpTbl() != null && medSer.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) { 	%>
							document.getElementById("materialName<%=nms%>").value	 	    = 	'<%=medSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
				<%		}if(medSer.getGeneratedTime()!=null){	%>	   
				            document.getElementById("genTime<%=nms%>").value		=	'<%=sdft.format(medSer.getGeneratedTime())%>';
				<%	    }if(medSer.getGeneratedBy()!=null && !medSer.getGeneratedBy().equals("")){ %>
					        document.getElementById("genBy<%=nms%>").value=	'<%=medSer.getGeneratedBy()%>';
			    <%      }else{ %>
					        document.getElementById("genBy<%=nms%>").value='';
			    <%     }
						nms++; 
					}	
				} %>
		 }
		 function checkValidation(){
			    if(document.getElementById("customerGroup").value==""){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Authenticate', 
							message:  'Please select customer Group', 
							timeout:   2000 
						});
						return false;
				}else if(document.getElementById("payerPlan").value==""){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Authenticate', 
							message:  'Please select payer Plan', 
							timeout:   2000 
						});
						return false;
				}else if(document.getElementById("serviceTblLength").value==""){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Authenticate', 
							message:  'Please select service name', 
							timeout:   2000 
						});
						return false;
				} 
		 }
		 function validation(){
			 var values = $('#payerPlan').val();
			 if(parseFloat(values.length)==0){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Authenticate', 
						message:  'Please select Payer Name', 
						timeout:   2000 
					});
					return false;
			 }else if(parseFloat(values.length)>1){
				    jQuery.blockUI({ 
							theme:     true, 
							title:    'Authenticate', 
							message:  'Please select Only One Payer Name', 
							timeout:   2000 
					});
					return false;
				 
			 }else{
				 return true;
			 }
		 }
		
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Non-Medical Services</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="payerWiseNonMedicalServicesAction.do" method="post">
					<table width="80%" align="center" border="0">
								<tr class="break">
									    <td align=right class="padding-on-right" width="45%"><b>Customer Group</b><span class="mandatory">*</span></td>
										<td class="padding-on-right">
											<select name="customerGroup" id="customerGroup" class="input_field_mdropdown validate[required]" onChange="getPayerPlan(this.value,'payerPlan');">
												
											<%	try{
													Hashtable ht		= 	util.getMsCustomerAccGroupList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													String  id			=	"";
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	listOfIds.get(i).toString();
															desc 		= 	ht.get(id).toString();	
															%>
																<option  value="<%=id%>"> <%=desc%></option>
													<%  }
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select> 
										</td>
										<td class="padding-on-right"></td>
								</tr>
								
								<tr class="break">
									 <td align=right width="45%" class="padding-on-right"><b>Company/Payer Name </b><span class="mandatory">*</span></td>
									<td class="padding-on-right"> 
										<select  name="payerPlan" id="payerPlan"  style="text-transform:uppercase"
 class="input_field_ldropdown validate[required]" multiple="multiple" size="10">
												
											<%	try {
														Hashtable ht			=	 util.getCustomerListforAllTypesExceptGipsaPayer("");
														ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
														String id				=	""; 
														String desc				=	"";
														for(int i=0;i<listOfIds.size();i++) {
															id 					= 	listOfIds.get(i).toString();
															desc 				= 	ht.get(id).toString();	%>
															<% if(payernames.contains(id)) { %>					
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
															<%	} else {	%>
																	<option value="<%=id%>" > <%=desc%></option>
															<%	}
														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}	%>
											</select>        
									</td>
									<td class="padding-on-right"></td>
								</tr>
								<tr class="break">
									<td align=right width="45%" class="padding-on-right"><b>Services</b></td>
									<td width="10%"> 
										<input type="text" size="25" class="input_field_large" name="serviceName" id="serviceName" style="text-transform:uppercase"
>
										<input type="hidden" name="serviceId"  id="serviceId">
																							
									</td>
									<td width="4%" class="padding-on-right" >
										<input type="button" id="add" name="add" value="Add" onclick="getServicedetails();"/>
									</td>
									<td ><input type="submit" value="Search" id="search" name="search" onclick="set('searchNonMedicalServices');return validation()"/></a></td> 
							      
								</tr>
								<tr></tr><tr></tr><tr></tr><tr></tr>
								<tr>
								   <table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none;">
											<tr class="hder">
												<th>S.No</th>
												<th>Material Id</th>
												<th>Material Name</th>
												<th style="display:none">Delete</th>	
											</tr>
											
									</table>
									<input type="hidden" name="serviceTblLength" id="serviceTblLength" />
								   <br><br><br><br>
									<table width="98%" id="buttonTbl" name="buttonTbl" style="display:none;">
										<tr>	  
											<th align="right">
												<%if(request.getAttribute("searchButtonClicked")!=null){ %>
													  <input type="submit" value="Update" id="update" name="update" class="addPointerEvents" onclick="set('updateNonMedicalServices');"/>
												      
												<%    }else{ %>
													  <input type="submit" value="Save" id="save" name="save"  class="addPointerEvents" onclick="set('saveNonMedicalServices');return checkValidation()"/>
												<%} %>
											</th>
										</tr>
									</table>
								</tr>
								
								<input type="hidden" name="dispatch" id="dispatch" />
								<input type="hidden" name="nonMedicalId" id="nonMedicalId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />  
							   
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>	
