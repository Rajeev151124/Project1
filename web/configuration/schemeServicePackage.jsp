<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.MasterSchemeServicePackTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterSchemeSpDtlsTbl" %> 

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request);%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterSchemeServicePackTbl" scope="page" />
<jsp:useBean id="form1" class="com.cgsl.neura.bean.MasterSchemeSpDtlsTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
			function addConditionRows() {
				var tbl 		= 	document.getElementById('schemeServicePackTable');
				var lastRow	 	= 	tbl.rows.length-1;
				var iteration	= 	lastRow+1;
				var row 		= 	tbl.insertRow(iteration); 
				var cell0 		= 	row.insertCell(0);
				var el12 		= 	document.createElement('input');
				el12.type 		= 	'hidden';
				el12.name 		= 	'schemeSpDtlsId' + iteration;
				el12.id 		= 	'schemeSpDtlsId' + iteration;
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'serviceId' + iteration;
				el0.id 			= 	'serviceId' + iteration;
				el0.setAttribute('class','input_field_mdropdown validate[required]');
				el0.onchange	=	function(){checkDuplicate(el0.id)};
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption);
			<% 	try {
					Hashtable ht		=	util.getMaterialSPList();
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
				cell0.appendChild( el0); 
				cell0.appendChild( el12);
				var cell2 		= 	row.insertCell(1);
				var el2 		= 	document.createElement('input');
				el2.type		= 	'text';
				el2.name 		= 	'increment' + iteration;
				el2.id 			= 	'increment' + iteration;
				el2.maxLength   =    6;
				el2.setAttribute('class','input_field_medium validate[optional,custom[amount],maxSize[6]]');
				cell2.appendChild(el2);
				
				var cell5 		=	row.insertCell(2);
				var el5 		= 	document.createElement('input');
				el5.type 		= 	'text';
				el5.name 		= 	'disc' + iteration;
				el5.id 			= 	'disc' + iteration;
				//el5.setAttribute('class','input_field_mdropdown validate[required]');
				el5.maxLength   =    6;
				el5.setAttribute('class','input_field_medium validate[required,custom[amount],maxSize[6]]');
				cell5.appendChild(el5);	
				
				var cell11 = row.insertCell(3);
				var el11 = document.createElement('img');
				el11.name = 'del'+ iteration;
				el11.id =  iteration;
				el11.src="images/delete.png";				
				el11.onclick = function(event){deleteConditionRows(event.target.id)};
				cell11.appendChild(el11);	
			
				document.saveForm.schemeServicePackLength.value	=	iteration;
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			}
			
			function checkDuplicate(id){
				var length	=	document.getElementById("schemeServicePackLength").value;
				for(var i=1;i<length;i++){
					if(i!=iteration){
						if(document.getElementById(id).value==document.getElementById('serviceId'+i).value){
							jQuery.blockUI( { 
										theme:     true, 
										title:    'Scheme', 
										message:  'Service Should Not Be Same For Same Scheme Details', 
										timeout:   2000 
									});
							var val='serviceId'+iteration
							$("select[name='"+id+"'] option[value='']").attr("selected", true);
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
								var tbl 		= 	document.getElementById('schemeServicePackTable');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("schemeServicePackTable").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('serviceId'+i).id				=	'serviceId' + j;
											document.getElementById('serviceId'+j).name				=	'serviceId' + j;
											document.getElementById('increment'+i).id				=	'increment' + j;
											document.getElementById('increment'+j).name				=	'increment' + j;
											document.getElementById('disc'+i).id					=	'disc' + j;
											document.getElementById('disc'+j).name					=	'disc' + j;
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'del' + j;
											document.getElementById(j).onclick						=	function(event){deleteConditionRows(event.target.id)};
											//reArangeId(j);
											//dynamicCal(j);
										}(i));
									}
									document.getElementById('schemeServicePackLength').value			=	length-2;
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('schemeServicePackLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}

			//Detaching calender from the row.
			function reArangeId(num){
				$('#startDate'+num).datepicker("destroy");										
			}
			function loadValues(reset) {
		<%		if(request.getAttribute("schemeBean") != null) {
					form 	=	(MasterSchemeServicePackTbl) request.getAttribute("schemeBean");
					if(form!=null){						
						if(form.getSchemeServicePackId()!=null) {      %>
								$("#schemeServicePackId").val('<%=form.getSchemeServicePackId()%>');
		<%				}if(form.getMsCustomerSpTbl()!=null) {  %>
							$("#customerId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
							$("#customerId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
		<%				}if(form.getMasterPayerCategoryTbl()!=null) {  %>
							$("#payerCategory option[value='<%=form.getMasterPayerCategoryTbl().getPayerCategoryId()%>']").attr("selected","selected");
							$("#payerCategory option[value!='<%=form.getMasterPayerCategoryTbl().getPayerCategoryId()%>']").attr("disabled","disabled");
		<%				}if(form.getMasterSchemeDetailsTbl()!=null) {  %>
							$("#scheme option[value='<%=form.getMasterSchemeDetailsTbl().getSchemeDetailsId()%>']").attr("selected","selected");
							$("#scheme option[value!='<%=form.getMasterSchemeDetailsTbl().getSchemeDetailsId()%>']").attr("disabled","disabled");
		<%				}if(form.getValidityFrom()!=null) { 	  %>
							document.getElementById("fromDate").value		=	'<%=sdf.format(form.getValidityFrom()) %>';
							$('#fromDate').attr('readonly',true).datepicker("destroy");
		<%				}if(form.getValidityTo()!=null) { 	  %>
							document.getElementById("toDate").value		=	'<%=sdf.format(form.getValidityTo()) %>';
		<%				}
						if(request.getAttribute("schemeRtDetailsList")!=null){
							ArrayList mtrlist =(ArrayList)request.getAttribute("schemeRtDetailsList");
							if(mtrlist!=null && mtrlist.size()>0){
								Iterator mit = mtrlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									MasterSchemeSpDtlsTbl childBean	=	(MasterSchemeSpDtlsTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionRows();
									}
				<%					if(childBean.getSchemeSpDtlsId()!=null){  %>
										document.getElementById("schemeSpDtlsId<%=k%>").value	 =	'<%=childBean.getSchemeSpDtlsId()%>';
				<%					}if(childBean.getMsMatServiceHeaderSpTbl()!=null){  %>
										$("#serviceId<%=k%> option[value='<%=childBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("selected","selected");
										$("#serviceId<%=k%> option[value!='<%=childBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("disabled","disabled");
				<%					}if(childBean.getIncrementPer()!=null){  %>
										document.getElementById("increment<%=k%>").value	 =	'<%=childBean.getIncrementPer()%>';
										document.getElementById("increment<%=k%>").readOnly	 =	true;
				<%					}if(childBean.getDiscountPer()!=null){  %>
										document.getElementById("disc<%=k%>").value	 =	'<%=childBean.getDiscountPer()%>';
										document.getElementById("disc<%=k%>").readOnly	 =	true;
				<%					}%>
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
			            title:    'Scheme Service Package', 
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
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Scheme Service Package</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="schemeServicePackageAction.do" method="post">			
					<table>
						
						<tr>
							<td align="right">Scheme Rate Type</td>
							<td align="left">
								<select id="scheme" name="scheme" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getSchemeRateStructureList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										int scheRateId			=	0;
										int id			=	0; 
										String desc			=	"";
										if(form.getMasterSchemeDetailsTbl() != null) {
											scheRateId	=	form.getMasterSchemeDetailsTbl().getSchemeDetailsId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == scheRateId) {   %>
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
							<td align="right">Payer Category</td>
							<td align="left">
								<select id="payerCategory" name="payerCategory" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getPayerCategoryList  ();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										int payerCategoryId	=	0;
										Integer id			=	0; 
										String desc			=	"";
										if(form.getMasterPayerCategoryTbl() != null) {
											payerCategoryId	=	form.getMasterPayerCategoryTbl().getPayerCategoryId(); 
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
							<input type="hidden" id="payer" name="payer"/>
							<td align="right" width="20%">Payer<span class="mandatory">*</span></td>
							<td align="left" width="28%">
								<select id="customerId" name="customerId" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCustomerList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										String id			=	"";
										String desc			=	"";
										String customerId 		= 	"";											
										if(form.getMsCustomerSpTbl() != null) {
											customerId		=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(customerId == id) {  %>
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
							<td align="right">From<span class="mandatory">*</span> -To Date</td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" maxlength="40" /> - 
							<input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate]] text-input datepicker" maxlength="40" />  </td>
							
						</tr>	
					</table>
					<table width="100%">						
						<tr>
							<td colspan="2">
								<table width="100%" id="schemeServicePackTable" border="0">
									<tr class="hder">
										<th width="18%" align="center">Service<span class="mandatory">*</span></th>
										<th width="11%" align="center">Increment(%)</th>
										<th width="11%" align="center">Disc(%)<span class="mandatory">*</span></th>
										<th width="11%" align="center">Delete</th>
									</tr>		 
								</table>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
										<input type="button" name="add" value="Add" onclick="addConditionRows();"/>
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="deleteRow();loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="schemeServicePackLength" name="schemeServicePackLength" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>

				</form>
			</div>
		</div>
	</body>