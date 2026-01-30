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

<% Utility util 		= 	Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp	=	TokenProcessor.getInstance();
   tp.saveToken(request); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterSchemeServicePackTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#service" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=getServicesForIPDPackage",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 400
						});					
						},
					select: function( event, ui ) {
						$( "#service" ).val( ui.item.name);
						$( "#zServiceName" ).val( ui.item.name);
						$( "#zServiceId" ).val( ui.item.id);
						$( "#zCardiacIn" ).val( ui.item.cardiac);
						document.getElementById("service").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							$( "#service" ).val('');
							$( "#zServiceName" ).val('');
							$( "#zserviceId" ).val('');
							$( "#zCardiacIn" ).val('');
							//document.getElementById("zserviceName").value='';
							//document.getElementById("zserviceId").value='';
							//document.getElementById("zCardiacIn").value='';
							return false;
						}else{
							document.getElementById("service").readOnly=true;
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
					.append( "<a>" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function addConditionRows() {
				if(document.getElementById('zServiceId').value==""){
					jQuery.blockUI( { 
										theme:     true, 
										title:    'IPD Package', 
										message:  'Please select service', 
										timeout:   2000 
									});
									return false;
				}
				var length	=	document.getElementById("schemeServicePackLength").value;
				for(var i=1;i<=length;i++){
					if(document.getElementById('zServiceId').value==document.getElementById('serviceId'+i).value){
						jQuery.blockUI( { 
									theme:     true, 
									title:    'IPD Package', 
									message:  'Service already added', 
									timeout:   2000 
								});
						document.getElementById('service').readOnly=false;	
						return false;
					}
				}
				var tbl 		= 	document.getElementById('schemeServicePackTable');
				var lastRow	 	= 	tbl.rows.length-1;
				var iteration	= 	lastRow+1;
				var row 		= 	tbl.insertRow(iteration); 
				var cell0 		= 	row.insertCell(0);
				var el1 		= 	document.createElement('input');
				el1.type		= 	'text';
				el1.name 		= 	'serviceId' + iteration;
				el1.id 			= 	'serviceId' + iteration;
				el1.value 		= 	document.getElementById('zServiceId').value;
				el1.readOnly	=	true;
				cell0.appendChild( el1); 
				var cell1 		= 	row.insertCell(1);
				var el2 		= 	document.createElement('input');
				el2.type		= 	'text';
				el2.name 		= 	'serviceName' + iteration;
				el2.id 			= 	'serviceName' + iteration;
				el2.value		=	document.getElementById('zServiceName').value;
				el2.readOnly	=	true;
				cell1.appendChild(el2);
				
				var cell2 		=	row.insertCell(2);
				var el4 		= 	document.createElement('SELECT');
				el4.name 		= 	'cardiacIn' + iteration;
				el4.id 			= 	'cardiacIn' + iteration;
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el4.options.add(objOption);				
				var objOption1 	= 	document.createElement('option') ;
				objOption1.text	=	"Cardiac"; 
				objOption1.value=	"cardiac";
				el4.options.add(objOption1);		
				var objOption2 = document.createElement('option') ;  
				objOption2.text="Non Cardiac"; 
				objOption2.value="nonCardiac";
				el4.options.add(objOption2);
				cell2.appendChild(el4);	
				var val='cardiacIn'+iteration
				$("select[name='"+val+"'] option[value='"+document.getElementById('zCardiacIn').value+"']").attr("selected", true);
				var cell3 = row.insertCell(3);
				var el11 = document.createElement('img');
				el11.name = 'del'+ iteration;
				el11.id =  iteration;
				el11.src="images/delete.png";				
				el11.onclick = function(event){deleteConditionRows(event.target.id)};
				cell3.appendChild(el11);	
				document.saveForm.schemeServicePackLength.value	=	iteration;
				document.getElementById('service').readOnly=false;
				document.getElementById('service').value="";
				document.getElementById('zCardiacIn').value="";
				document.getElementById('zServiceName').value="";
				document.getElementById('zServiceId').value="";
				document.getElementById('update').disabled=false;
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			}
			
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
								if(length>2){
									document.getElementById("schemeServicePackTable").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('serviceId'+i).id				=	'serviceId' + j;
											document.getElementById('serviceId'+j).name				=	'serviceId' + j;
											document.getElementById('serviceName'+i).id				=	'serviceName' + j;
											document.getElementById('serviceName'+j).name			=	'serviceName' + j;
											document.getElementById('cardiacIn'+i).id				=	'cardiacIn' + j;
											document.getElementById('cardiacIn'+j).name				=	'cardiacIn' + j;
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'del' + j;
											document.getElementById(j).onclick						=	function(event){deleteConditionRows(event.target.id)};
										}(i));
									}
									document.getElementById('schemeServicePackLength').value			=	length-2;
								}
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

			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Payer Rate Type Structure', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>RTD Package</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="ipdPackageMastersAction.do" method="post">			
					<table>
						<tr >
							<td >Service<span class="mandatory">*</span></td>
							<td><input type="text" id="service" name="service" class="input_field_medium validate[optional]" style="text-transform:uppercase"/>
							<input type="button" name="add" value="Add" onclick="addConditionRows();"/></td>
						</tr>	
					</table>
					<table width="100%">						
						<tr>
							<td colspan="2">
								<table width="100%" id="schemeServicePackTable" border="0">
									<tr class="hder">
										<th width="18%" align="center">Service ID<span class="mandatory">*</span></th>
										<th width="11%" align="center">Service Name</th>
										<th width="11%" align="center">Cardiac In</th>
										<th width="11%" align="center">Delete</th>
									</tr>		 
								</table>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit"  id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateMasters')" />
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="zServiceName" name="zServiceName"/>
								<input type="hidden" id="zServiceId" name="zServiceId"/>
								<input type="hidden" id="zCardiacIn" name="zCardiacIn"/>
								<input type="hidden" id="schemeServicePackLength" name="schemeServicePackLength" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>