<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.WorkOrderRequestTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>  
<%@ page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="vo" class="com.cgsl.neura.bean.WorkOrderRequestTbl" scope="page" />
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
<jsp:useBean id="l" class="com.cgsl.neura.bean.WorkOrderRequestTbl" scope="page" />
<%  SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");
	
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	%>
	<head>
	
		<script LANGUAGE="JavaScript" SRC="js/timepicker.js"></script>
		<script>
	var xmlHttp;
	var fieldName;
	var stateValue				=	"";
			$(function() {
				$('#createdDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
			   });
			   
			   $('#updateDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
			   });
			});
				
			
		function getFloorName(str,name) {
		var buildingId			=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getFloor&buildingId="+buildingId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
			
	function getNursingName(str,name) {
		var floorId			=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getNursing&floorId="+floorId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
			
	function stateChanged() {
		var test = $('#test').val();		
		if (xmlHttp.readyState == 4) { 
			var combo			=	document.getElementById(fieldName);
			combo.options.length=	0;
			var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) {
				var items		=	results.childNodes[0].nodeValue.split(",");
				var count		=	items.length;
				var i			=	0;
				var j			=	1;
				combo.options[0]= 	new Option('');
				while(i<count) {
					var options	=	items[i];
					//	combo.options[i]=new Option(items[i]);
					var m 		= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(test != "" && test == items[i+1]) {
						combo.options[j].selected 	= 	true;
					}
					i 			= 	i + 2;
					j 			= 	j + 1;
				}
			}
			jQuery.unblockUI();	
		}
	}		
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
	
			
			function getBuildingName(str,name) {
		var locationId		=	str;
		fieldName 			= 	name; 
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=getBuilding&locationId="+locationId;
			xmlHttp.onreadystatechange	=	stateChanged;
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
			function set(target) { 
				document.createRequestForm.dispatch.value=target;
			}
			
			
			
			
			
		
			$(document).ready(function (){
				$("#createRequestForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%  String msg = "";
					if(request.getAttribute("status")!=null){				 
					  msg = request.getAttribute("status").toString();%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Service Order Request', 
							message:  '<%=msg%>', 
							timeout:   2000 
						});
			<%		}%>
					loadValues();
			});
			function loadValues(){
		<%		if(request.getAttribute("Bean")!=null){
				System.out.println("-----insde-------");
					l =(WorkOrderRequestTbl)request.getAttribute("Bean");%>
					 $("#workOrderRequestId").val('<%=l.getWorkOrderRequestId()%>');
					 $("#orderName").val('<%=l.getWorkOrderName()%>');
					// $("#locationId").val('<%=l.getMasterLocationTbl().getLocationId()%>');
					<%if(l.getDescription()!=null ){%>
						$("#desc").val('<%=l.getDescription()%>');
				<%	}%>
					 
					 $("#reqBy").val('<%=l.getRequestedBy()%>');
				<%	 if(l.getCreatedDate()!=null && !l.getCreatedDate().equals("")){%>
						 $("#createdDate").val('<%=sdf.format(l.getCreatedDate())%>');
				<%	 }%>
					<%  if(l.getCostEstimation()!=null && !l.getCostEstimation().equals("")){%>
						 
						 $("#costEst").val('<%=l.getCostEstimation()%>');
				<%	 }%>
					 
					$('.phy').show();
					 
					 
					 
					 
					 $("select[name='floorLoc'] option[value='1']").attr("selected", true);
				
				<%	if(l.getMasterLocationTbl()!=null){%>
						$("select[name='locationId'] option[value='<%=l.getMasterLocationTbl().getLocationId()%>']").attr("selected", true);
						
				<%	}else{%>
						$("select[name='locationId'] option[value='']").attr("selected", false);
				<%	}%>
				<%	if(l.getMasterBuildingTbl()!=null){%>
						$("select[name='buildingId'] option[value='<%=l.getMasterBuildingTbl().getBuildingId()%>']").attr("selected", true);
						getFloorName('<%=l.getMasterBuildingTbl().getBuildingId()%>','floorId')

				<%	}else{%>
						$("select[name='buildingId'] option[value='']").attr("selected", true);
						//alert("else");
				<%	}%>
					<%	if(l.getMasterFloorTbl()!=null){ %>
						
						$("select[name='floorId'] option[value='<%=l.getMasterFloorTbl().getFloorId()%>']").attr("selected", true);
						getNursingName('<%=l.getMasterFloorTbl().getFloorId()%>','room')
	            <%  }else{ %>
			           
					   $("select[name='floorId'] option[value='']").attr("selected", false);
	            <%  }
					if(l.getMasterCompanyTbl()!=null){ %>
						
						$("select[name='company'] option[value='<%=l.getMasterCompanyTbl().getCompanyId()%>']").attr("selected", true);
	            <%  }else{ %>
			          
					   $("select[name='company'] option[value='']").attr("selected", false);
	            <%  }
					if(l.getMasterNursingStationTbl()!=null ){ %>
					
						
						$("select[name='room'] option[value='<%=l.getMasterNursingStationTbl().getNursingStationId()%>']").attr("selected", true);
						document.getElementById('test').value = '<%=l.getMasterNursingStationTbl().getNursingStationDesc()%>';
	            <%  }else{ %>
			          
					   $("select[name='room'] option[value='']").attr("selected", false);
	            <%  }
					if(l.getMasterPriorityTbl()!=null){ %>
						
						$("select[name='priority'] option[value='<%=l.getMasterPriorityTbl().getPriorityId()%>']").attr("selected", true);
	            <%  }else{ %>
			          
					   $("select[name='priority'] option[value='']").attr("selected", false);
	            <%  }
				if(l.getEmpDetailsTbl()!=null){ %>
						
						$("select[name='emp'] option[value='<%=l.getEmpDetailsTbl().getEmployeeId()%>']").attr("selected", true);
	            <%  }else{ %>
			          
					   $("select[name='emp'] option[value='']").attr("selected", false);
	            <%  }
				if(l.getMasterStatusTbl()!=null){ %>
						
						$("select[name='status'] option[value='<%=l.getMasterStatusTbl().getMasterStatusId()%>']").attr("selected", true);
	            <%  }else{ %>
			           
					   $("select[name='status'] option[value='']").attr("selected", false);
	            <%  }
				}%>
			}
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForOT",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						if(ui.item.packageName!=""){
							document.getElementById("patIPDPackage").innerHTML=ui.item.packageName;	
						}
						//alert("package-----"+ui.item.packageName);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patIPDPackage").innerHTML='-';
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
				})
				
			});
			
			function resetServiceValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patIPDPackage").innerHTML='-';
			}
			function ResetValues(){
				location.reload();
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div id="titletxt" style="">
					<h3>Submit Service Order</h3>    
				</div>
				<FORM name="createRequestForm" id="createRequestForm" action="saveIncidentsAction.do" method="post">
					<TABLE width="100%">
						<TR >
							<TD></td>
							<TD></td>
						</tr>
						<TR >
							<TD width="13%" align=left>Work Order Name<span class="mandatory">*</span></TD>
							<TD width="26%" >
							<input type="text" id="orderName" name="orderName" />	
							</TD>
							<TD width="18%" >Type<span class="mandatory">*</span></TD>
							<TD width="36%" >
									<select name="floorLoc" id="floorLoc" class="input_field_mdropdown validate[required]">
										<OPTION value="">Select</OPTION>
										<OPTION value="1">Building Facility</OPTION>
									</select>
							</TD>
						</tr>
						<TR >
							<TD width="13%" align=left>Location<span class="mandatory">*</span></TD>
							<TD width="26%" >
							<select id="locationId" name="locationId" onchange="getBuildingName(this.value,'buildingId')" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getLocationList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int locationId		=	0;
									if(bean.getMasterLocationTbl() != null) {
										locationId		=	bean.getMasterLocationTbl().getLocationId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(locationId	==	id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</TD>
							<TD width="18%" >Building<span class="mandatory">*</span></TD>
							<TD width="36%" >
									<select id="buildingId" name="buildingId" onchange="getFloorName(this.value,'floorId')" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getBuildingList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int buildingId		=	0;
									if(bean.getMasterBuildingTbl() != null) {
										buildingId		=	bean.getMasterBuildingTbl().getBuildingId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(buildingId	==	id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</TD>
						</tr>	
						<TR >
							<TD align=left>Floor <span class="mandatory">*</span></TD>
							<TD align="left" >
							<select id="floorId" name="floorId" onchange="getNursingName(this.value,'room')" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getFloorList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int floorId			=	0;
									if(bean.getMasterFloorTbl() != null) {
										floorId		=	bean.getMasterFloorTbl().getFloorId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(floorId	==	id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</TD>
							<TD align=left>Room <span class="mandatory">*</span></TD>
							<TD align="left" >							
							<select id="room" name="room"  class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
						<% 			try {	    
									Hashtable ht		= 	util.getNursingStationList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";						
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(id != null && desc != null) {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<%					}			
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							
							</TD>							
						</tr>
						<TR >
							<TD align=left>Company<span class="mandatory">*</span></TD>
							<TD >
								<select id="company" name="company"  class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
						<% 			try {	    
									Hashtable ht		= 	util.getMasterCompanyList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";						
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(id != null && desc != null) {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<%					}			
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</TD>
							<TD align=left>Priority<span class="mandatory">*</span></TD>
							<TD>
								<select id="priority" name="priority"  class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
						<% 			try {	    
									Hashtable ht		= 	util.getPriorityList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";						
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(id != null && desc != null) {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<%					}			
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</TD>
						</TR>
						<TR>	
							<TD>Internal Resourse<span class="mandatory">*</span></TD>
							<TD>
								<select id="emp" name="emp"  class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
						<% 			try {	    
									Hashtable ht		= 	util.getEmployeeList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";						
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(id != null && desc != null) {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<%					}			
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</TD>
						</TR>
	
						<TR >
						<TD align=left>Description<span class="mandatory"></span></TD>
							
							<TD ><textarea id="desc" name="desc" cols="30" rows="3" textarea style="overflow:auto" align='left'></textarea></TD>
							<td>Requested By<span class="mandatory">*</span></td>
							<td>
								<input type="text" name="reqBy" id="reqBy" />
							</td>
						</tr> 
						<tr style="display:none" class="phy">
						<td align=left>Created Date<span class="mandatory">*</span> </td>	
							<td><input type="text" class="input_field_medium validate[required , custom[custdate]] text-input datepicker" id="createdDate" size="11" name="createdDate" " readonly="readonly"/></td>
						</tr>
						<tr style="display:none" class="phy">
						<TD align=left>Status<span class="mandatory">*</span></TD>
							<TD ><select id="status" name="status"  class="input_field_mdropdown validate[required]">
									<option  value="" >Select</option>
														<% try{
															 Hashtable ht			=	util.getMasterStatusList() ;
															 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
															 Integer id				=	0;
															 String desc			=	"";
															 for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();%>
																<option value="<%=id%>" > <%=desc%></option>
														  <% }	
														}catch(Exception ex){
															ex.printStackTrace();
														} %>  	
							</select></TD>
							<td style="display:none">Updated Date</td>
							<td>
								<input style="display:none" type="text" class="datepicker" id="updateDate" size="11" name="createdDate"  readonly="readonly"/>
							</td>
						</tr>
						<tr class="phy" style="display:none">
						<TD align=left style="display:none">Created By<span class="mandatory"></span></TD>
						<TD ><input style="display:none" type="text" id="createdBy" name="createdBy"  value=""/></TD >
						</tr>
						<tr class="phy" style="display:none" >
						<TD align=left>Cost Estimation<span class="mandatory"></span></TD>
						<TD ><input type="text" id="costEst" name="costEst" /> </TD >
						</tr>
						<TH class=tblFooters align=right colSpan="4">  
		<%					String savedis="";
							if(request.getAttribute("buttonText")!=null){%>
								
								
									<input type="submit" value="Update" onClick="set('saveManagement');" /> 
									<input type="button" id="reset" name="reset" value="Reset" onClick="ResetValues();"/>
									
		<%						
							} else {%>  
								<input type="submit" value="Save" onclick="set('saveManagement');" /> 
								<input type="button" id="reset" name="reset" value="Reset" onClick="ResetValues();"/>
		<% 					} 	%>
						</TH>
						<input type="hidden" name="endTime" id="endTime" />	
						<input type="hidden" name="dispatch" id="dispatch" />
						<input type="hidden" name="workOrderRequestId" id="workOrderRequestId" />
						<input type="hidden" name="test" id="test" />
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					</TABLE>
				</FORM>
			</div>
		</div>
	</BODY>