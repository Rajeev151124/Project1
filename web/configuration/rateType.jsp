<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterRateTypeTbl" scope="page" />

<html>
	<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Rate Type ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
			}
			
			function loadValues() {
			<%	  if(request.getAttribute("RateTypeCodeFormBean") != null) {
					bean =(MasterRateTypeTbl)request.getAttribute("RateTypeCodeFormBean"); %>
			<%    	if(bean.getRateTypeCode()!=null)	{%>
						document.getElementById('rateTypeCode').value='<%=bean.getRateTypeCode()%>';
						document.getElementById('rateTypeCode').readOnly=true;
			<%		}%>
			<%	  	if(bean.getRateTypeDesc()!=null)	{%>
						document.getElementById('rateTypeDesc').value='<%=bean.getRateTypeDesc()%>'; 
			<%		}if(bean.getEpisodeType()!=null)	{%>
						document.getElementById('episodeType').value='<%=bean.getEpisodeType()%>'; 
			<%		}if(bean.getPriorityZone()!=null)	{%>
						document.getElementById('priorityZone').value='<%=bean.getPriorityZone()%>'; 
			<%		}%>
					document.getElementById('rateTypeId').value='<%=bean.getRateTypeId()%>';
			<%   }	 %>					
			} 
			
			function viewHistory() { 
				var value=document.getElementById('rateTypeId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Rate Type Code ID&id='+value+'&tbl=master_rate_type_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("RateTypeCodeStatus") != null) {
						String status 	=	(String) request.getAttribute("RateTypeCodeStatus");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'RateTypeCode', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <%} %>
				loadValues();
			});
			function refresh(){
				window.location.reload();
			    return false;
			}
		</script>
	</head>
	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Rate Type Details</h3> 
				</div>
				<form  id="saveForm" name="saveForm" action="rateTypeAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Rate Type Code <span class="mandatory">*</span></td>
							<td><input type="text" id="rateTypeCode" name="rateTypeCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" /></td>
						<tr>  
							<td align="right" >Rate Type Description <span class="mandatory">*</span></td>
							<td ><input type="text" id="rateTypeDesc" name="rateTypeDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"  maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right" >Priority Zone<span class="mandatory">*</span></td>
							<td><select id="priorityZone" name="priorityZone" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option value="" selected=true style="text-transform:uppercase">Select</option>
								<option value="N" style="text-transform:uppercase">Normal</option>
								<option value="R" style="text-transform:uppercase">Red</option>
								<option value="Y" style="text-transform:uppercase">Yellow</option>
								<option value="G" style="text-transform:uppercase">Green</option>
								</select>
								<!-- &nbsp;<b>[ For Emergency ]</b> -->
							</td>
						</tr>
						<tr>
							<td align="right">Episode Type <span class="mandatory">*</span></td>
							<td>
								<select id="episodeType" name="episodeType" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		=  (Hashtable) application.getAttribute("episodeTypeList");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	""; String epType="";
										String desc			=	"";
										if(bean.getEpisodeType()!=null){
											epType	=	bean.getEpisodeType().toString();
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(epType)) {		%>
													<option value="<%=id%>" selected> <%=desc%></option>
											<%	}else{	%>
													<option value="<%=id%>"> <%=desc%></option>	
											<%	}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents"  onclick="set('update');"/>
										<input type="reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents"  onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="rateTypeId" id="rateTypeId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>
</html>