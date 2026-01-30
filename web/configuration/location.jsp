<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.MasterLocationTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	%>
	
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterLocationTbl" scope="page" />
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
			
			function viewHistory() {
				var value			=	document.getElementById('locationId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Location Code&id='+value+'&tbl=master_location_tbl','127','width=500,height=300');
				targetWin.focus();
			}
		
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 			=	(MasterLocationTbl) request.getAttribute("formBean");
					if(form.getLocationCode() != null) { %>
						$("#locationCode").val('<%=form.getLocationCode()%>') ;	
		<%			} if(form.getLocationDesc() != null) { %>	
						$("#locationDesc").val('<%=form.getLocationDesc()%>') ;	
		<%			} if(form.getLocationNo() != null) { %>	
						$("#locationNo").val('<%=form.getLocationNo()%>') ;
		<%			} if(form.getLocationStreet() != null) { %>
						$("#locationStreet").val('<%=form.getLocationStreet()%>') ;		
		<%			} if(form.getLocationCity() != null) { %>
						$("#locationCity").val('<%=form.getLocationCity()%>') ;		
		<%			} if(form.getLocationPincode() != null) { %>
						$("#locationPincode").val('<%=form.getLocationPincode()%>') ;	
		<%			} if(form.getLocationPhone() != null) { %>	
						$("#locationPhone").val('<%=form.getLocationPhone()%>') ;	
		<%			} if(form.getLocationMobile() != null) { %>	
						$("#locationMobile").val('<%=form.getLocationMobile()%>') ;	
		<%			} if(form.getLocationFax() != null) { %>
						$("#locationFax").val('<%=form.getLocationFax()%>') ;	
		<%			} if(form.getLocationEmail() != null) { %>
						$("#locationEmail").val('<%=form.getLocationEmail()%>') ;							
		<%			} 	%>
		             $("select[name='countryId'] option[value='<%=form.getMasterCountryTbl().getCountryId()%>']").attr("selected", true);
		             $("select[name='stateId'] option[value='<%=form.getMasterStateTbl().getStateId()%>']").attr("selected", true);
		             $("select[name='languageId'] option[value='<%=form.getMasterLanguageTbl().getLanguageId()%>']").attr("selected", true);
	    <%	          if(form.getGeneratedDate()!= null) { %>
				      document.getElementById("genDate").value		=	'<%=sdf.format(form.getGeneratedDate())%>';
				      <%  }else{ %>
		              document.getElementById("genDate").value='';
		 <%	}         if(form.getGeneratedTime() != null) { %>
				      document.getElementById("genTime").value		=	'<%=sdft.format(form.getGeneratedTime())%>';
				      <%  }else{ %>
		              document.getElementById("genTime").value='';
		 <%	}         if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
				      document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
		 <%	} 
	 } %>
		<%			if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {   	%>	
							document.getElementById("locationCode").readOnly	= 	true;
							$('#locationCode').removeClass('validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4],ajax[ajaxCodeCheckingCall]]');
							document.getElementById("locationId").value	= 	'<%=form.getLocationId()%>';
		<%				}
					} 
					%>	
			}
		
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // binds form submission and fields to the validation engine
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'LOCATION', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
				loadValues();
			});
			
			
					function Resetvalues(){
						location.reload();
					}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Location</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="locationAction.do" method="post">			
					<table width="100%">
						<tr align = "left">
							<td colspan="2" align="left">
								<fieldset class="step"><legend>Location</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td width="50%" align="right">Location Code <span class="mandatory">*</span> </td>
							<td align="left"><input type="text" id="locationCode" name="locationCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]" maxlength="4" /></td>
						</tr>
						<tr>
							<td align="right">Location Description <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="locationDesc" name="locationDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]maxlength="40"/></td>
						</tr>
						<tr align="left">
							<td colspan="2" align="left">
								<fieldset class="step"><legend>Address Details</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td align="right">House No.</td>
							<td align="left"><input type="text" id="locationNo" name="locationNo" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyAddress],maxSize[40]]"/></td>
						</tr>
						<tr>
							<td align="right">Street </td>
							<td align="left"><input type="text" id="locationStreet" name="locationStreet" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyAddress],maxSize[40]]"/></td>
						</tr>
						<tr>
							<td align="right">City </td>
							<td align="left"><input type="text" id="locationCity" name="locationCity" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]"/></td>
						</tr>
						<tr>
							<td align="right">Country <span class="mandatory">*</span></td>
							<td align="left"><select id="countryId" name="countryId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" onchange="getStates(this.value,'stateId')">
								<option value="">Select</option>
					<% 			try {
									Hashtable ht		=  (Hashtable) application.getAttribute("countryList");
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0;
									String desc			=	"";
									int countryId 		= 	0;											
									if(form.getMasterCountryTbl() != null) {
										countryId		=	form.getMasterCountryTbl().getCountryId(); 
									}
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(countryId == id) {  %>
												<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%						} else {  %>
												<option value="<%=id%>" > <%=desc%></option>
					<%						}
										} 
									}
								} catch (Exception e) {
									e.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">State <span class="mandatory">*</span></td>
							<td align="left"><select id="stateId" name="stateId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {
									int lid				=	0;
									if(form.getMasterCountryTbl() != null) {
										lid				=	form.getMasterCountryTbl().getCountryId();
									}
									Hashtable ht		= 	util.getStatesListByCountry(lid);
									ArrayList listOfIds = 	(ArrayList) ht.get("Ids");
									Integer id			=	0;
									String desc			=	"";
									int stateId			=	0;
									if(form.getMasterStateTbl() != null) {
										stateId			=	form.getMasterStateTbl().getStateId();
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(stateId == id) { %>
											<option selected="selected" value="<%=id%>"> <%=desc%></option>
					<%                  } else {  %>
											<option value="<%=id%>"> <%=desc%></option>
					<%                  }	    
									} 
								} catch (Exception e) {
									e.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">Language <span class="mandatory">*</span></td>
							<td align="left"><select id="languageId" name="languageId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {
									Hashtable ht		=  (Hashtable) application.getAttribute("languageList");
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0;
									String desc			=	"";
									int languageId 		= 	0;
									if(form.getMasterLanguageTbl() != null) {
										languageId		=	form.getMasterLanguageTbl().getLanguageId();
									} 
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(languageId == id) {	  %>
												<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%						} else {  %>
												<option value="<%=id%>" > <%=desc%></option>
					<%						}
										} 
									}
								} catch (Exception e) {
									e.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">Pincode </td>
							<td align="left"><input type="text" id="locationPincode" name="locationPincode" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[5],maxSize[10]]" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Telephone </td>
							<td align="left"><input type="text" id="locationPhone" name="locationPhone" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[10],maxSize[15]]" maxlength="15"/></td>
						</tr>
						<tr>
							<td align="right">Mobile </td>
							<td align="left"><input type="text" id="locationMobile" name="locationMobile" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[10],maxSize[15]]" maxlength="15"/></td>
						</tr>
						<tr>
							<td align="right">Fax </td>
							<td align="left"><input type="text" id="locationFax" name="locationFax" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[10],maxSize[15]]" maxlength="15" /></td>
						</tr>
						<tr>
							<td align="right">Email </td>
							<td align="left"><input type="text" id="locationEmail" name="locationEmail" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[email]]" maxlength="50"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onclick="viewHistory()" />
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateLocation');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="Resetvalues();">
					<%		    	}
								} else {   %>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents"  onclick="set('saveLocation');"/>
									<input type="reset" id="reset" name="reset" value="Reset" class="addPointerEvents"  onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}	%>
							</th>
						</tr>
					</table>
					<input type="hidden" id="dispatch" name="dispatch"/> 
					<input type="hidden" id="locationId" name="locationId"/>
					<input type="hidden" id="genDate"  name="genDate" value=""/>
					<input type="hidden" id="genTime"  name="genTime" value=""/>
					<input type="hidden" id="genBy"  name="genBy" value=""/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</form>
			</div>
		</div>
	</body>