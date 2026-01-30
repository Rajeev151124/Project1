<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeDetailsTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %> 

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterSchemeDetailsTbl" scope="page" />

	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
			function set(target) {
				//alert(document.getElementById('schemeTblLength').value);
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000);
								
									if(document.getElementById('schemeTblLength').value != 0){
				document.saveForm.dispatch.value	=	target;	
				 $('#saveForm').trigger('submit');
								}else{
									jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Note', 
			            message:  'Please Add rate Type', 
			            timeout:   2000 
			        });
					return false;
								}
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function addConditionRows(val) {
				
				if(val!="load" && (document.getElementById("schemeId").value == "" || document.getElementById("applicabilityId").value == "" )) {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Scheme Details', 
			            message:  'Select Scheme Type and Applicability Type', 
			            timeout:   2000 
			        });
					return false;
				}
				var tbl 		= 	document.getElementById('schemeRateTypeTbl');
				var lastRow	 	= 	tbl.rows.length-1;
				var iteration	= 	lastRow+1;
				var row 		= 	tbl.insertRow(iteration); 
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'rateTypeId' + iteration;
				el0.id 			= 	'rateTypeId' + iteration;
				el0.className	=	'input_field_mdropdown validate[required]' ;
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.onchange	=	function a(){ 
					var a							=	document.getElementById('schemeTblLength').value;
					var b;
					for(b=1; b <= a;b++){
						var	aa 					=	a;
						var bb 					=	b;
						for(bb; bb<=aa;aa--) {
							if(bb != aa) {
								var	rt 		=	document.getElementById('rateTypeId'+bb).value;//prev existing rows
								var	val 	=	document.getElementById('rateTypeId'+aa).value;//newly added row 
								if(rt == val) {
									document.getElementById('rateTypeId'+aa).value='';
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Scheme', 
										message:  'Rate Type Should Not Be Same For Same Scheme Details', 
										timeout:   2000 
									});
									return false;
								}
							}
						}
					}
				}
				el0.options.add(objOption);
			<% 	try {
					Hashtable ht		=	util.getRateTypeList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					Integer id			=	0;
					String desc			=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 				= 	Integer.parseInt(listOfIds.get(i).toString());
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
				
				// var cell1 		= 	row.insertCell(1);
				// var el1 		= 	document.createElement('input');
				// el1.type		= 	'text';
				// el1.name 		= 	'fromDate' + iteration;
				// el1.id 			= 	'fromDate' + iteration;
				// el1.setAttribute('class','input_field_medium validate[custom[custdate],past[now]] text-input datepicker ');
				// cell1.appendChild(el1);
				
				// var cell2 		=	row.insertCell(2);
				// var el2 		= 	document.createElement('input');
				// el2.type 		= 	'text';
				// el2.name 		= 	'toDate' + iteration;
				// el2.id 			= 	'toDate' + iteration;
				// el2.setAttribute('class','input_field_medium validate[custom[custdate],future[#fromDate'+iteration+'],past[now]] text-input datepicker ');
				// cell2.appendChild(el2);	

				var cell3 = row.insertCell(1);
				var el3 = document.createElement('img');
				el3.name = 'del'+ iteration;
				el3.id =  iteration;
				el3.src="images/delete.png";				
				el3.onclick = function(event){deleteConditionRows(event.target.id)};
				cell3.appendChild(el3);
												
				document.saveForm.schemeTblLength.value	=	iteration;
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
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
								var tbl 		= 	document.getElementById('schemeRateTypeTbl');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("schemeRateTypeTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('rateTypeId'+i).id			=	'rateTypeId' + j;
											document.getElementById('rateTypeId'+j).name		=	'rateTypeId' + j;
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'del' + j;
											document.getElementById(j).onclick					=	function(event){deleteConditionRows(event.target.id)};
										}(i));
									}
									document.getElementById('schemeTblLength').value				=	length-2;
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('schemeTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}

			
			
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MasterSchemeDetailsTbl) request.getAttribute("formBean");
							if(form!=null){%>
								addConditionRows('load');
				<%				if(form.getMasterRateTypeTbl()!=null) { %>
										$("#rateTypeId1").val('<%=form.getMasterRateTypeTbl().getRateTypeId()%>');
										$("#rateTypeId1 option[value!='<%=form.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
				<%				  } if(form.getMasterApplicabilityTbl()!=null) { %>
										$("#applicabilityId option[value!='<%=form.getMasterApplicabilityTbl().getApplicabilityId()%>']").attr("disabled","disabled");
				<%				  } if(form.getMasterCardTbl()!=null) { %>
										$("#cardId option[value!='<%=form.getMasterCardTbl().getCardId()%>']").attr("disabled","disabled");
				<%				  } if(form.getMasterSchemeTbl()!=null) { %>
										$("#schemeId option[value!='<%=form.getMasterSchemeTbl().getSchemeId()%>']").attr("disabled","disabled");
				<%				  } if(form.getValidityFrom()!=null) { %>
										$("#fromDate").val('<%=sdf.format(form.getValidityFrom())%>');
										$('#fromDate').attr('readonly',true).datepicker("destroy");
				<%				  } if(form.getValidityTo()!=null ) { %>	
										$("#toDate").val('<%=sdf.format(form.getValidityTo())%>');
				<%				  } if(form.getSchemeDetailsId()!=null) {	%>	
										$("#schemeDetailsId").val('<%=form.getSchemeDetailsId()%>');
				<%			      }
							}
						} else{ %>
							//addConditionRows('load');
				<%		}	%>
				}
			
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Condition Records service', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				//addConditionRows('load');
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Scheme Rate Type Assignment</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="schemeRateTypeAssignmentAction.do" method="post">			
					<table width="100%">
						<tr>
							<input type="hidden" id="schemeDetailsId" name="schemeDetailsId"/>
							<td align="right">Scheme<span class="mandatory">*</span></td>
							<td align="left">
								<select id="schemeId" name="schemeId" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getSchemeList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										int schemeId 		= 	0;											
										if(form.getMasterSchemeTbl() != null) {
											schemeId		=	form.getMasterSchemeTbl().getSchemeId(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(schemeId == id) {  %>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%							} else {  %>
													<option value="<%=id%>" > <%=desc%></option>
					<%							}
											} 
										}
									} catch (Exception e) {
										e.printStackTrace();
									}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">Applicability<span class="mandatory">*</span></td>
							<td align="left">
								<select id="applicabilityId" name="applicabilityId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getApplicabilityList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										int applicabilityId	=	0;
										Integer id			=	0; 
										String desc			=	"";
										if(form.getMasterApplicabilityTbl() != null) {
											applicabilityId	=	form.getMasterApplicabilityTbl().getApplicabilityId(); 
										}
										
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == applicabilityId) {   %>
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
							<td align="right">Card</td>
							<td align="left">
								<select id="cardId" name="cardId" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCardList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										int cardId 			= 	0;											
										if(form.getMasterCardTbl() != null) {
											cardId			=	form.getMasterCardTbl().getCardId(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(cardId == id) {  %>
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
							<td align="right">From Date - To Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" maxlength="40" /> - <input type="text" id="toDate" name="toDate" class="input_field_medium validate[optional,custom[custdate],future[#fromDate]] text-input datepicker" maxlength="40" /> 
							</td>
						</tr>		
						<tr>
							<td colspan="2">
								<table width="30%" id="schemeRateTypeTbl" border="0">
									<tr class="hder">
										<td width="5%" align="center">Rate Type<span class="mandatory">*</span></td>
										<td width="5%" align="center">Delete</td>
									</tr>		 
								</table>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="center" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" id="update" class="addPointerEvents" name="update" value="Update" onclick="set('updateSchemeRateTypeAssignment')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="deleteRow();loadValues();"/>
					<%				}
								} else {	%>
									<input type="button" name="add" value="Add" onclick="addConditionRows('save');"/>
									<input type="button" id="save" name="save"  class="addPointerEvents" value="Save" onclick="set('saveSchemeRateTypeAssignment');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="schemeTblLength" name="schemeTblLength" value="0"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>