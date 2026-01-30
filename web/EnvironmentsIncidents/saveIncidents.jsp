<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.IncidentDetailsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="java.util.Hashtable"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<% Utility util = Utility.getInstance();
Hashtable employeeListHt		 = 	util.getIncidentList(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.IncidentDetailsTbl" scope="page" />
	<head>
		<script>
	var xmlHttp;
	var fieldName;
	var stateValue		=	"";
		function getList(ccName,deptId) {
		//alert(ccName+"--"+deptId);
		fieldName 			= 	ccName;
		var dept			=	deptId;
		//var episodeType		=	document.getElementById("episodeType").value;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			
				var url        =   "ajaxAction.do?dispatch=getIncidentList&id="+dept;
			
			
			xmlHttp.onreadystatechange	=	stateChangedDoc;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
			
		}
	}
	function stateChangedDoc() { 
	var test = $('#test').val();
	//alert(fieldName);
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			//alert(combo);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");
				var count			=	items.length;
				var i				=	0;
				var j				=	1;
				combo.options[0] 	= 	new Option('','');
				while(i < count) {	
				//alert(items[i+1]+"--ii-"+items[i]);			
					var m 			= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					//alert(items[i+1]+"-----"+combo);
					 if(results!="" && results != null  && test == items[i+1]){
						//document.getElementById('IncidentCategory').value = 
						combo.options[j].selected 	= 	true;
					}else{
						//alert("else");
					}
					i 				= 	i + 2;
					j 				= 	j + 1;
				}
				
				jQuery.unblockUI();
			}
			//jQuery.unblockUI();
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
	$(function() {
				$('#IndcidentDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#incRepDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			});
			function set(target){
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			
			
			function loadValues(){
		<%		if(request.getAttribute("Bean")!=null){
				System.out.println("-----insde-------");
					bean =(IncidentDetailsTbl)request.getAttribute("Bean");%>
					 $("#resForInc").val('<%=bean.getPersonResponcible()%>');
					 $("#remarks").val('<%=bean.getDescriptionOfIncident()%>');
					 $("#mes_taken").val('<%=bean.getPrecasionaryMeasuresTaken()%>');
					 $("#takenBy").val('<%=bean.getPrecasionaryMeasuresTakenBy()%>');
					 $("#incidentId").val('<%=bean.getIncidentDetailsId()%>');
					 
					 
					 
					 
				
				<%	if(bean.getMasterIncidentTypeTbl()!=null){%>
						$("select[name='IncidentType'] option[value='<%=bean.getMasterIncidentTypeTbl().getIncidentTypeId()%>']").attr("selected", true);
						getList('IncidentCategory',<%=bean.getMasterIncidentTypeTbl().getIncidentTypeId()%>);
				<%	}else{%>
						$("select[name='IncidentType'] option[value='']").attr("selected", false);
				<%	}%>
				<%	if(bean.getIncidentTypeCatagoryTbl()!=null){%>
						//$("select[name='IncidentCategory'] option[value='<%=bean.getIncidentTypeCatagoryTbl().getIncidentTypeCatagoryId()%>']").attr("selected", true);
						document.getElementById('test').value = '<%=bean.getIncidentTypeCatagoryTbl().getIncidentTypeCatagoryDesc()%>';
						//alert("if");
				<%	}else{%>
						$("select[name='IncidentCategory'] option[value='']").attr("selected", true);
						//alert("else");
				<%	}%>
					<%	if(bean.getIncidentReportedBy()!=null){ %>
						document.getElementById("ReportedBy").value		=	'<%=bean.getIncidentReportedBy()%>';
	            <%  }else{ %>
			            document.getElementById("ReportedBy").value='';
	            <%  }
					if(bean.getDateOfIncident()!=null){ %>
						document.getElementById("IndcidentDate").value		=	'<%=sdf.format(bean.getDateOfIncident())%>'; 
	            <%  }else{ %>
			            document.getElementById("IndcidentDate").value='';
	            <%  }
					if(bean.getIncidentReportedDate()!=null && !bean.getIncidentReportedDate().equals("")){ %>
						document.getElementById("incRepDate").value='<%=sdf.format(bean.getIncidentReportedDate())%>'; 
	            <%  }else{ %>
			            document.getElementById("incRepDate").value='';
	            <%  } 
				}%>
			}
			
	
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'IncidentCategory', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
				loadValues();
				//testFun();
			});
			//by sagar
			//$("input[type=clinicalDeptY]:nth-child(1)").trigger("click")
			function ResetValues(){
				location.reload();
			}
		</script>
		<style>
		.formErrorArrow{
			float:left !important;
		}
		</style>
	</head>
	<body>
	 <div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Save Incidents</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveIncidentsAction.do" method="post">
					<table width="100%" border="0">
						<tr colspan="4">
							<td width="25%" align="right">Incident Type<span class="mandatory">*</span><select name="IncidentType" id="IncidentType" onChange="getList('IncidentCategory',this.value)" class="input_field_mdropdown validate[required]">
													<option  value="" >Select</option>
														<% try{
															 Hashtable ht			=	util.getMasterIncidentList() ;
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
												</select></td>
							<td width="25%" align="right">Incident Category<select name="IncidentCategory" id="IncidentCategory"  class="input_field_mdropdown validate[required]">
													<option  value="" >Select</option>
																
												</select></td>
							<td></td>
							<td></td>
						</tr>
						<tr colspan="4">
							<td width="25%" align="right">Incident Reported By<input type="text" id="ReportedBy" name="ReportedBy"></td>
							<td width="25%" align="right">Date of Incident<input type="text" style="text-transform:capitalize;" id="IndcidentDate" name="IndcidentDate"></td>
							
							<td></td>
						</tr>
						
						
						<tr align="center">
							<td colspan="8" align="left"><fieldset class="step"><legend>Incident Details</legend></fieldset></td>
						</tr>
						<tr colspan="4">
							<td width="35%" align="right"><label id="nodsLbl"> Incident Reported Date</label><span class="mandatory">*</span><input type="text" id="incRepDate" name="incRepDate" class="input_field_medium validate[required]"  ></td>
							<td width="35%" align="right"> Person Responsible for Incident<span class="mandatory">*</span><input type="text" id="resForInc" name="resForInc"  class="input_field_medium validate[required]"></td> 
						</tr>
						<tr>
							<td  align="right" width="25%" >Description of Incident<span class="mandatory">*</span><textarea  id="remarks" name="remarks" class="input_field_medium validate[required]" size="50" style="text-transform:capitalize;" ></textarea></td> 
							<td width="25%" align="right">Precausionary Measures Taken<span class="mandatory">*</span><textarea  id="mes_taken" name="mes_taken" class="input_field_medium validate[required]" size="50" style="text-transform:capitalize;" ></textarea></td>
							<!-- <td width="35%" align="right"> Number of Days Stay<span class="mandatory">*</span><input type="text" id="nods" name="nods" class="input_field_medium validate[required,custom[onlyNumbers]]" onblur="getTotalAmount(this.value);"></td>-->
							<td></td>
							<td></td>
						</tr>
						<tr colspan="4">					
							<td width="35%" align="right"></td>
                            <td width="25%" align="right">Precausionary Measures Taken By<span class="mandatory">*</span><input type="text" id="takenBy" name="takenBy" class="input_field_medium validate[required]" ></td>							
							<td></td>
						</tr>
						<tr>
						<%	if(request.getAttribute("buttonText")!=null){%>
								<td align="right"  colspan="3"><input type="submit" id="update" name="update" value="Update" onclick="set('save');" /></td>
								<td align="right" colspan="2"><input type="button" name="rst" id="rst" value="Reset" onclick="ResetValues();"/></td>
						<%	}else{%>
								<td align="right" colspan="2"><input type="button" name="rst" id="rst" value="Reset" onclick="ResetValues();"/></td>
								<td align="left" colspan="2"><input type="submit" id="save" name="save" value="Save" onclick="set('save');"/></td>
						<%	}%>
						</tr>
						<tr>
								<!-- <input type="button" id="update" name="update" value="Update" />
							  <input type="submit" id="cancel" name="cancel" value="Cancel" onclick="set('cancel');return checkCancel();"/>-->
							<td>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="incidentId" id="incidentId"/>
								<input type="hidden" name="test" id="test"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
					</table>
			    </form>
	</body>