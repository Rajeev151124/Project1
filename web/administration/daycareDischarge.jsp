<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.FinancialDischargeOutputVO"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.FinancialDischargeOutputVO" scope="page" />
<!DOCTYPE html>
<html lang="en" dir="ltr" xml:lang="en" xmlns="http://www.w3.org/1999/xhtml">
	<HEAD>
		<TITLE>Financial Discharge</TITLE>
		<META http-equiv="Content-Type" content="text/html" charset="utf-8">
		<script>
		
			function set(target){
				document.daycaredischarge.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
		
		
		
			
			function MM_openBrWindowPatient(theURL,winName,features) {
				window.open(theURL,winName,features);
			}
			function MM_openBrWindow(theURL,winName,features) {
				window.open(theURL,winName,features);
			}
			
			$(document).ready(function(){
					$('#daycaredischarge').validationEngine();
			<%	if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");   	%>
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Financial Discharge', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
			<%	}if(request.getAttribute("patientId")!=null){
					String patientId=(String)request.getAttribute("patientId");
					String episodeId=(String)request.getAttribute("episodeId");%>
					document.getElementById("patientID").value='<%=patientId%>';
					document.getElementById("episodeID").value='<%=episodeId%>';
					document.getElementById('fetchServices').click();
					
			<%	}if(request.getAttribute("patientPdf")!=null && !request.getAttribute("patientPdf").equals("")){ %>
					MM_openBrWindow("Prints/"+'<%=request.getAttribute("patientPdf").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<%	}%>
				$("#daycaredischarge").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchOpenEpisodeForMD",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 520
						});					
						},		
					select: function( event, ui ) {
						$(" #patientID ").val( ui.item.id );
						document.getElementById("patientID").readOnly=true;
						$(" #episodeID ").val( ui.item.episode );
						document.getElementById("episodeID").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientID").value='';
							document.getElementById("episodeID").value='';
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
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-" +item.episode+ " </a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			
			
			function resetServiceValues(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
				document.getElementById("episodeID").value='';
			}
			
			
		</script>
	
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Day Care Discharge</h3>    
				</div>
				<form name="daycaredischarge" id="daycaredischarge" action="daycaredischarge.do" method="post" > 
					<table width="100%">
						<tbody>
							<tr>
								<td width="50%" align="right">Patient ID:</td>
								<td width="50%" >
									<input type="text" id="patientID" name="patientID"  class="input_field_medium"  />
										<!-- <a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
											<img border="0" src="images/icon_sfs.gif" class="icon">
										</a> -->
									<input type="submit" id="fetchServices" name="fetchServices" value="DISCHARGE" onClick="set('fetchServices')"/>
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
								</td>
							</tr>
							<tr>
								<td width="50%" align=right>Episode ID:</td>
								<td ><input type="text" id="episodeID"  size="15" name="episodeID" class="input_field_medium"  readonly="true"/></td>
							</tr>
 
						
				
						
									
							
						</tbody>
						
						
					
						<tr>
						
							<input type="hidden"  name="dispatch" id="dispatch"/>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
						</tr>
					</table>
				</form>
				
			</div>
			<div id="patientCategory-content"></div>
		</div>
	</body>
</html>
