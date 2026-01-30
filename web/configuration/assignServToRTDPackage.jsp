<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.RtdPacServiceAssgnTbl" %>

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request);%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.RtdPacServiceAssgnTbl" scope="page" />
<jsp:useBean id="form" class="com.cgsl.neura.bean.RtdPackageHdrTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
			function set(target) {
				document.saveForm.dispatch.value = target;	
			}
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'RTD Package Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} 
				if(request.getAttribute("formBean") != null) {
					bean = (RtdPacServiceAssgnTbl) request.getAttribute("formBean");
					if(bean.getMsMatServiceHeaderSpTblByMaterialPackageSpId()!=null){ %>
						document.getElementById("package").value = '<%=bean.getMsMatServiceHeaderSpTblByMaterialPackageSpId().getMaterialServiceSpId()%>';
					<%}
					if(bean.getMsMatServiceHeaderSpTblByMaterialServiceSpId()!=null){%>
						document.getElementById("serviceId").value = '<%=bean.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialServiceSpId()%>';
						document.getElementById("service").value = '<%=bean.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialDesc()%>';
						document.getElementById("assgnServId").value = '<%=bean.getRtdPacServiceAssgnId()%>';
					<%}
				}%>
				
			});
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#service" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=getOTServicesForRTDPackage",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 400
						});					
						},
					select: function( event, ui ) {
						var skillsSelect = document.getElementById("package");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						var desc=ui.item.name;
						if(selectedText.replace(/ +/g, "")==desc.replace(/ +/g, "")){
							$( "#service" ).val( ui.item.name);
							$( "#serviceId" ).val( ui.item.id);
							document.getElementById("service").readOnly=true;
							return false;
						}else{
							$(function() {
								$( "#confirmation" ).dialog({
									resizable: false,
									height:140,
									modal: true,
									buttons: {
										"No": function() {
											$( this ).dialog( "close" );
										},
										"Yes": function() {
											$( this ).dialog( "close" );
											$( "#service" ).val( ui.item.name);
											$( "#serviceId" ).val( ui.item.id);
											document.getElementById("service").readOnly=true;
											return false;
										}
									}
								});
							});
						}
						
					},
					change: function( event, ui ) {
						if(ui.item==null){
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
			function removeValidations() {
				$('#service').removeClass('validate[required]');
			}
			function resetServiceValues(){
				document.getElementById("service").value='';
				document.getElementById("service").readOnly=false;
			}
			
		</script>
	</head>
	<body>
		<div id="confirmation" title="RTD Package Assignment" style="display:none">
			<p>Service is not matched to Package,Do you want to proceed?</p>
		</div>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign RTD Package to Service</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="rtdPackageAction.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right">RTD Package<span class="mandatory">*</span></td>
							<td align="left">
								<select id="package" name="package" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getMaterialSPListForRTDPackageOnly();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String matId		=	"";
										String id			=	""; 
										String desc			=	"";
										if(form.getMsMatServiceHeaderSpTbl() != null) {
											matId	=	form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(matId)) {   %>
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
								<input type="submit" id="search" name="search" value="Search" onClick="removeValidations(); set('searchServtoPackage')" />
							</td>
						</tr>
						<tr>
							<td align="right">OT Services<span class="mandatory">*</span></td>
							<td align="left">
								<input type="text" id="service" name="service" class="input_field_large validate[required]"/>
								<input type="button" id="clear" name="clear" value="Clear" onclick="resetServiceValues()"/>
							</td>
						</tr>
						<tr>
							<td></td>
						<%	if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){	%>
								<td align="right">
									<input type="submit" id="assign" name="assign" value="Update" onClick="set('updateServtoPackage')" />
								</td>
						<%	}else{%>
								<td align="right">
									<input type="submit" id="assign" name="assign" value="Assign" onClick="set('assignServtoPackage')" />
								</td>
						<%	}%>
						</tr>
						<tr>
							<input type="hidden" id="serviceId" name="serviceId" />
							<input type="hidden" id="dispatch" name="dispatch"/>
							<input type="hidden" id="assgnServId" name="assgnServId"/>
						</tr>
					</table>
					
				</form>
			</div>
		</div>
	</body>