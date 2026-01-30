<%@ page import="com.cgsl.neura.bean.MasterServiceEntityTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterServiceEntityTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
			}
			function viewHistory(){
				var value=document.getElementById('serviceEntityId').value;
				targetWin = window.open('changeViewHistory.jsp?name=ServiceEntity Code&id='+value+'&tbl=master_service_entity_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			function loadValues(){
			<% if(request.getAttribute("EnityFormBean")!=null){
					bean =(MasterServiceEntityTbl)request.getAttribute("EnityFormBean");
				}if(bean.getServiceEntityCode()!=null){ %>
					$("#serviceEntityCode").val('<%=bean.getServiceEntityCode()%>');
					$("#serviceEntityId").val('<%=bean.getServiceEntityId()%>');
					$("select[name='currencyId'] option[value='<%=bean.getMasterCurrencyTbl().getCurrencyId()%>']").attr("selected", true);
					$("select[name='countryId'] option[value='<%=bean.getMasterCountryTbl().getCountryId()%>']").attr("selected", true);
					$("select[name='stateId'] option[value='<%=bean.getMasterCountryTbl().getCountryId()%>']");
					$("select[name='languageId'] option[value='<%=bean.getMasterLanguageTbl().getLanguageId()%>']").attr("selected", true);
			<%	}if(bean.getServiceEntityDesc()!=null){ %>	
					$("#serviceEntityDesc").val('<%=bean.getServiceEntityDesc()%>');
			<%	}if(bean.getHsno()!=null){ %>	
					$("#seNo").val('<%=bean.getHsno()%>');
			<%	}if(bean.getStreet()!=null){ %>		
					$("#seStreet").val('<%=bean.getStreet()%>');
			<%	}if(bean.getCity()!=null){ %>	
					$("#seCity").val('<%=bean.getCity()%>');
			<%	}if(bean.getPincode()!=null){ %>	
					$("#pincode").val('<%=bean.getPincode()%>');
			<%	}if(bean.getPhone()!=null){ %>	
					$("#telephone").val('<%=bean.getPhone()%>');
			<%	}if(bean.getFax()!=null){ %>	
					$("#fax").val('<%=bean.getFax()%>');
			<%	}if(bean.getEmail()!=null){ %>	
					$("#email").val('<%=bean.getEmail()%>');
			<%	} if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){ %>	
						document.getElementById("serviceEntityCode").readOnly	= true;
			<%		}
				} 	%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		String locStatus = "";
				if(request.getAttribute("message")!=null){
					locStatus =(String)request.getAttribute("message"); 
					System.out.println("locasttatus"+locStatus);
				}if(!locStatus.equals("")) {%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Service Entity', 
						message:  '<%=locStatus%>', 
						timeout:   2000 
					});
			<%	} 		%>		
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
					<h3>Service Entity</h3>    
				</div>
				<FORM name="saveForm"  id="saveForm" action="serviceEntityAction.do" method="post">		
					<table width="100%" border="0">
						<tr>
							 <TD width="50%" align=right>Service Entity Code <span class="mandatory">*</span></TD>
							 <td><input type="text" id="serviceEntityCode" name="serviceEntityCode"  style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4] maxlength="4" /> </td>
						</tr>
						<tr >
							<TD align=right>Service Entity Description <span class="mandatory">*</span></TD>
							<TD><input type="text" id="serviceEntityDesc"   name="serviceEntityDesc"  style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40] maxlength="40" /></TD>
						</tr> 
						<tr >
							<td align=right><span class="odd">Currency</span><span class="mandatory"> *</span></td>
							<td><select id="currencyId" name="currencyId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]"  >
									<option value="">Select</option>
										<% try{
												 Hashtable ht= util.getCurrencyList();
												 ArrayList listOfIds =(ArrayList)ht.get("Ids");
												 Integer id=0; String desc=""; Integer currencyID = 0;
												 if(bean.getMasterCurrencyTbl() != null) {
												 currencyID=bean.getMasterCurrencyTbl().getCurrencyId(); 
												 }
												 if(listOfIds!=null){
													 for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(currencyID.equals(id)){
													  %>
														  <option value="<%=id%>" selected> <%=desc%></option>
													  <%}
														else{
													  %>
														  <option value="<%=id%>" > <%=desc%></option>
													  <%}
													  } 
													 }
											 }       
											 catch(Exception ex){ex.printStackTrace();} 	%>  
								</select>
							</td>
						</tr>
						<tr >
							<td align=right>House No.</td>
							<td><input type="text" id="seNo"  maxlength="40" name="hsno" value="" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyAddress],maxSize[40]]" /></TD>
						</tr>  
						<tr >
							<td align=right>Street </td>
							<td><input type="text" id="seStreet" maxlength="40" name="street" value="" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyAddress],maxSize[40]]" /></TD>
						</tr>  
						<tr >
						   <td align=right>City </TD>
						   <td ><input type="text" id="seCity" name="city" maxlength="40" value="" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" /></TD>
						</tr>
						<tr >
							<td align=right>Country <span class="mandatory">*</span></td>
							<td align="left"><select id="countryId" name="countryId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" onchange="getStates(this.value,'stateId')">
								 <option value="">Select</option>
								<% try{
									 Hashtable ht		=  (Hashtable) application.getAttribute("countryList");
									 ArrayList listOfIds =(ArrayList)ht.get("Ids");
									Integer id=0; String desc=""; Integer countryID=0;
									if(bean.getMasterCountryTbl()  != null) {
									  countryID=bean.getMasterCountryTbl().getCountryId(); 
									 }
									 if(listOfIds!=null){
										 for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(countryID.equals(id)){		  %>
											  <option value="<%=id%>" selected> <%=desc%></option>
										  <%} else{  %>
											  <option value="<%=id%>" > <%=desc%></option>
										  <%}
										  } 
										 }
									 } catch(Exception ex){ex.printStackTrace();}	%>  
							   </select>
							</td>
						</TR>
						<tr>
							<td align=right>State <span class="mandatory">*</span></td>
							<td><select name="stateId" id="stateId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" >
									<option value=""></option>
							  <%	try {
											int lid				=	0;											
											if(bean.getMasterCountryTbl() != null) {
												lid				=	bean.getMasterCountryTbl().getCountryId();
											}		
											Hashtable ht		= 	util.getStatesListByCountry(lid);
											ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
											Integer id=0; String desc="";Integer stateId=0;
											if(bean.getMasterStateTbl() != null) {
												stateId				=	bean.getMasterStateTbl().getStateId();
											}
											for(int i=0; i<listOfIds.size();i++) {
												id 				= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 			= 	ht.get(id).toString();
												if(id.equals(stateId)) { %>
													<option selected="true" value="<%=id%>"> <%=desc%></option>
								<% 					}else {  %>
													<option value="<%=id%>"> <%=desc%></option>
							  <%	   	 		}		
											}
									}catch(Exception ex) {
											ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr >
							<td align=right>Language <span class="mandatory">*</span></td>
							<td><select id="languageId" name="languageId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" >
								 <option value="">Select</option>
								<% try{
										 Hashtable ht		=  (Hashtable) application.getAttribute("languageList");
										 ArrayList listOfIds =(ArrayList)ht.get("Ids");
										 Integer id=0; String desc=""; Integer langID = 0;
										 if(bean.getMasterLanguageTbl() != null) {
											langID=bean.getMasterLanguageTbl().getLanguageId(); 
										 }
										 if(listOfIds!=null){
											 for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(langID.equals(id)){	  %>
												  <option value="<%=id%>" selected> <%=desc%></option>
											  <%} else{  %>
												  <option value="<%=id%>" > <%=desc%></option>
											  <%}
											  } 
											 }
										}catch(Exception ex){ex.printStackTrace();}		%>  
								</select>
							</td>
						</tr>
						<tr>
							<td align=right>Pincode </td>
							<td><input type="text" id="pincode" name="pincode" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[5],maxSize[10]]" maxlength="6"/></td>
						</tr>  
						<tr>
							<td align=right>Telephone </td>
							<td><input type="text" id="telephone" name="phone" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers]minSize[6],maxSize[15]]" maxlength="15"/></TD>
						</tr>  
						<tr>
							<td align=right>Fax </td>
							<td><input type="text" id="fax" name="fax" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers]minSize[10],maxSize[15]]" maxlength="15" /></td>
						</tr> 
						<tr>
							<td align=right>Email  </td>
							<td><input type="text" id="email" name="email" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[email]]" maxlength="50" /></td>
						</tr>         
						<tr>
							<TH class=tblFooters align=right colSpan=2>
							<%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){	%>
										<INPUT type="button" value="View History" onClick="viewHistory()">
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="Button" id="reset" name="reset" value="Reset" onclick="Resetvalues();">
					<%				}
								}else{					%>
									<INPUT name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
						<% 		}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="serviceEntityId" name="serviceEntityId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</TH>
						</tr>
					</table>
				</FORM>
			</div>
		</div>
	</body>