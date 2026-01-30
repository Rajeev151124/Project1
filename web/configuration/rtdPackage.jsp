<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.RtdPackageHdrTbl" %>
<%@ page import="com.cgsl.neura.bean.RtdPacBillHeadsTbl" %>
<%@ page import="com.cgsl.neura.bean.RtdPacBedTypeTbl" %>
<%@ page import="com.cgsl.neura.bean.RtdPacServicePackageTbl" %> 

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request);%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RtdPackageHdrTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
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
			
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			
			//bill Head Script
			
			
			//Bill Sub Head
			
			
			//Services
			
			function addConditionServicesRows() {
				var mlastRow=document.getElementById('serDetailsTbl').rows.length-1;
				var tbl = document.getElementById('serDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Services');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Quantity');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					var cell9 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('serDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'rtdPacServicePackId' + iteration;
					el12.id 		= 	'rtdPacServicePackId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'servicesId' + iteration;
					el0.id 			= 	'servicesId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						Hashtable ht		=	util.getMaterialSPListForRTSOnly();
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
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'serviceQty' + iteration;
					el2.id = 'serviceQty' + iteration;
					el2.size = 15;
					el2.setAttribute('class','input_field_medium validate[required, custom[intSpl2]] ');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'serdel' + iteration;
					el9.id = 'serdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromServiceTable(iteration)};
					cell9.appendChild(el9);
				}
			}
			
			function deleteRecordFromServiceTable(event) {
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
								var tbl 		= 	document.getElementById('serDetailsTbl');
								var length  	= 	tbl.rows.length;
								document.getElementById("serDetailsTbl").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('servicesId'+i).id				=	'servicesId' + j;
										document.getElementById('servicesId'+j).name				=	'servicesId' + j;
										document.getElementById('serviceQty'+i).id				=	'serviceQty' + j;
										document.getElementById('serviceQty'+j).name			=	'serviceQty' + j;
										document.getElementById('serdel'+i).id						=	'serdel' +j;
										document.getElementById('serdel'+j).name					=	'serdel' + j;
										document.getElementById('serdel' +j).onclick				=	function(){deleteRecordFromServiceTable(j)};
									}(i));
								}
								document.getElementById('serDetailsTblLength').value			=	length-2;
								if(document.getElementById('serDetailsTblLength').value == 0){
									document.getElementById("serDetailsTbl").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('serDetailsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(){deleteRecordFromServiceTable(j)};
							}
						}
					});
			}
			
			function loadValues(reset) {
		<%		if(request.getAttribute("rtdPacHeader") != null) {
					form 	=	(RtdPackageHdrTbl) request.getAttribute("rtdPacHeader");
					if(form.getRtdPackageHdrId()!=null){%>
						$("#rtdPackageHdrId").val('<%=form.getRtdPackageHdrId()%>');
		<%			}if(form.getNoOfDaysStay()!=null){%>
						$("#noOfDaysStay").val('<%=form.getNoOfDaysStay()%>');
						$('#noOfDaysStay').attr('readonly',true);
		<%			}if(form.getPackageAmount()!=null){%>
						$("#packageAmount").val('<%=form.getPackageAmount()%>');
						$('#packageAmount').attr('readonly',true);
		<%			}if(form.getValidityFrom()!=null) { 	  %>
						document.getElementById("fromDate").value	=	'<%=sdf.format(form.getValidityFrom()) %>';
						$('#fromDate').removeClass("validate[required,custom[custdate],future[now]]");
						$('#fromDate').attr('readonly',true).datepicker("destroy");
		<%			}if(form.getValidityTo()!=null) { 	  %>
						document.getElementById("toDate").value		=	'<%=sdf.format(form.getValidityTo()) %>';
		<%			}if(form.getMsMatServiceHeaderSpTbl()!=null){%>
						//$("#service option[value!='<%=form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("disabled","disabled");
						$("#service").val('<%=form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>');
						$("#serviceName").val('<%=form.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>');
						document.getElementById('serviceName').readOnly=true;
						document.getElementById('serviceClear').disabled=true;
		<%			}
					
						
						if(request.getAttribute("serDetails")!=null){
							ArrayList serlist =(ArrayList)request.getAttribute("serDetails");
							if(serlist!=null && serlist.size()>0){
								Iterator mit = serlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									RtdPacServicePackageTbl bhBean	=	(RtdPacServicePackageTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionServicesRows();
									}
				<%					if(bhBean.getRtdPacServicePackId()!=null){  %>
										document.getElementById("rtdPacServicePackId<%=k%>").value	 =	'<%=bhBean.getRtdPacServicePackId()%>';
				<%					}if(bhBean.getMsMatServiceHeaderSpTbl()!=null){  %>
										$("#servicesId<%=k%> option[value='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("selected","selected");
										$("#servicesId<%=k%> option[value!='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("disabled","disabled");
				<%					}if(bhBean.getQuantity()!=null){  %>
										document.getElementById("serviceQty<%=k%>").value	 =	'<%=bhBean.getQuantity()%>';
										document.getElementById("serviceQty<%=k%>").readOnly	 =	true;
				<%					}%>
										document.getElementById("serdel<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
				}else{ %>
					//addConditionBedRows();
					//addConditionBillHeadRows();
					//addConditionBillSubHeadRows();
					//addConditionServicesRows();
			<%	}  %>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'RTD Package ', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				loadValues();
			});
			
			
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#serviceName" ).autocomplete({
					source: "ajaxAction.do?dispatch=searchRTDPackageServices",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						$( "#serviceName" ).val( ui.item.matName);
						$( "#service" ).val( ui.item.matId);
						document.getElementById("serviceName").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("serviceName").value='';
							document.getElementById("service").value='';
							return false;
						}else{
							document.getElementById("serviceName").readOnly=true;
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
					.append( "<a>" + item.matId +"==>"+item.matName+"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetServiceValue(){
				document.getElementById('service').value="";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>RTD Package</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="rtdPackageAction.do" method="post">			
					<input type="hidden" name="rtdPackageHdrId" id="rtdPackageHdrId"/>
					<table>
						<tr>
							<td align="right">Package<span class="mandatory">*</span></td>
							<td align="left">
								<input type="text" name="serviceName" id="serviceName" size="40" style="text-transform:uppercase" />
								<input type="hidden" name="service" id="service"/>
								<input type="button" name="serviceClear" id="serviceClear" value="Clear" onclick="resetServiceValue();"/>
							</td>
						</tr>
						
						<tr>
							<td align="right" width="20%">No. of Days Stay<span class="mandatory">*</span></td>
							<td align="left" width="28%"><input type="text" name="noOfDaysStay" id="noOfDaysStay" class="input_field_medium validate[required,custom[onlyLetterNumber],integer]"/></td>
						</tr>
						<tr>
							<td align="right" width="20%">Amount</td>
							<td align="left" width="28%"><input type="text" name="packageAmount" id="packageAmount"/></td>
						</tr>
						<tr>
							<td align="right">From<span class="mandatory">*</span> -To Date</td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" maxlength="40" /> - 
							<input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate]] text-input datepicker" maxlength="40" />  </td>
						</tr>	
					</table>
					<table width="100%">
						<!--<tr>
							<td colspan="2"><fieldset class="step"><legend>Package Bed Detail</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="bedDetailsTbl" border="0" width="100%">
									<input type="hidden" name="bedDetailsTblLength" id="bedDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionBedRows();"/></td>
						</tr>-->
						<!--Bill Head-->
						<!--<tr>
							<td colspan="2"><fieldset class="step"><legend>Package Detail</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="billHDetailsTbl" border="0" width="100%">
									<input type="hidden" name="billHDetailsTblLength" id="billHDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionBillHeadRows();"/></td>
						</tr>-->
						<!--Bill Sub Head-->
						<!--<tr>
							<td colspan="2"><fieldset class="step"><legend>Bill Sub Head Detail</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="billSubHDetailsTbl" border="0" width="100%">
									<input type="hidden" name="billSubHDetailsTblLength" id="billSubHDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionBillSubHeadRows();"/></td>
						</tr>-->
						<!--Services-->
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Service(s)</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="serDetailsTbl" border="0" width="100%">
									<input type="hidden" name="serDetailsTblLength" id="serDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionServicesRows();"/></td>
						</tr>
						<tr></tr>
						<tr></tr>
						<tr></tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
										
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateRTDPackage');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="deleteRow();loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveRTDPackage'); " />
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