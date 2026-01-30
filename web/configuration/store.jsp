<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.MasterStoreTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterStoreTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
                $('#saveForm').trigger('submit');
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function viewHistory(){
				var value=document.getElementById('storeId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Store Code&id='+value+'&tableName=master_store_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			
			function avoidSplChars(e) {
			    e = e || window.event;  
			    var bad = /[^\sa-z\d]/i,  
			        key = String.fromCharCode(e.keyCode || e.which);  
			    if (e.which !== 0 && e.charCode !== 0 && bad.test(key)) {  
			        e.returnValue = false;  
			        if (e.preventDefault) {  
			            e.preventDefault();  
			        }  
			    }  
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
	<%			if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status"); %>	
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'Store', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			 <% }  %>
				loadValues();
			});	
			
			function loadValues() {
			<%	if(request.getAttribute("formBean")!=null){
					bean =(MasterStoreTbl)request.getAttribute("formBean");
					if(bean.getCenteralStore()==1){%>
						document.getElementById("centeralStore").checked=true;
			<%		}if(bean.getIsAssign()==1){%>
						document.getElementById("isAssign").checked=true;
						document.getElementById("centeralStore").disabled=true;
			<%		}%>
					document.getElementById("storeId").value='<%=bean.getStoreId()%>';
					document.getElementById("storeCode").value='<%=bean.getStoreCode()%>';
					document.getElementById("storeCode").readOnly=true;
					document.getElementById("storeDesc").value='<%=bean.getStoreDesc()%>';
					document.getElementById("storePrefix").value='<%=bean.getStorePrefix()%>';
					document.getElementById("storePrefix").readOnly=true;
					document.getElementById("licenseNo").value='<%=bean.getLicenseNo()%>';
			<%		if(bean.getName() != null) {		%>		
						document.getElementById("name").value='<%=bean.getName()%>';
			<%		}  else{%>
						document.getElementById("name").value='';
			<%		} if(bean.getStreetNo() != null)	{	%>		
						document.getElementById("streetNo").value='<%=bean.getStreetNo()%>';
			<%		} if(bean.getPostalCode() != 0)	{	%>
						document.getElementById("postalCode").value='<%=bean.getPostalCode()%>';
			<%		} if(bean.getCity() != null)	{	%>			
						document.getElementById("city").value='<%=bean.getCity()%>';
			<%		} if(bean.getPoBox() != 0)	{	%>			
						document.getElementById("poBox").value='<%=bean.getPoBox()%>';
			<%		}  else{%>
						document.getElementById("poBox").value='';
			<%		} if(bean.getCompanyPostalCode()!=null && bean.getCompanyPostalCode() != 0)	{	%>			
						document.getElementById("companyPostalCode").value='<%=bean.getCompanyPostalCode()%>';
			<%		}  else{%>
						document.getElementById("companyPostalCode").value='';
			<%		} if(bean.getTelephone() != 0)	{	%>			
						document.getElementById("telephone").value='<%=bean.getTelephone()%>';
			<%		}  else{%>
						document.getElementById("telephone").value='';
			<%		} if(bean.getTelExtension() != 0)	{	%>			
						document.getElementById("telExtension").value='<%=bean.getTelExtension()%>';
			<%		}else{%>
						document.getElementById("telExtension").value='';
			<%      } if(bean.getMobile() != 0)	{	%>			
						document.getElementById("mobile").value='<%=bean.getMobile()%>';
			<%		}  else{%>
						document.getElementById("mobile").value='';
			<%		} if(bean.getFax() != 0)	{	%>			
						document.getElementById("fax").value='<%=bean.getFax()%>';
			<%		}  else{%>
						document.getElementById("fax").value='';
			<%		} if(bean.getFaxExtension() != 0)	{	%>			
						document.getElementById("faxExtension").value='<%=bean.getFaxExtension()%>';
			<%		}  else{%>
						document.getElementById("faxExtension").value='';
			<%		} if(bean.getEmail() != null)	{	%>			
						document.getElementById("email").value='<%=bean.getEmail()%>';
			<%		}  else{%>
						document.getElementById("email").value='';
			<%	    } if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){ %>
	                    document.getElementById("genBy").value=	'<%=bean.getGeneratedBy()%>';
            <%      }  else{ %>
						document.getElementById("genBy").value='';
            <%      }if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){   %>
						document.getElementById("genDate").value		=	'<%=sdf.format(bean.getGeneratedDate())%>';
			<%      }else{ %>
						document.getElementById("genDate").value       =  '';
			<%      }if(bean.getGeneratedTime()!=null && !bean.getGeneratedTime().equals("")){ %>
		               document.getElementById("genTime").value		=	'<%=sdft.format(bean.getGeneratedTime())%>';
			<%	    }	
			    }     %>
			}
		
			function checkCharacter(){
				var myString = document.getElementById('streetNo').value;
				if (myString.indexOf("\"") != -1 || myString.indexOf("'") != -1){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Store ', 
						message:  'Invalid Quotes', 
						timeout:   2000 
					});
					document.getElementById('streetNo').value='';
				}
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Store </h3>    
				</div>	
				<form id="saveForm" name="saveForm" method="post" action="storeAction.do" >
				 	<table width="100%" border="0">
						<tr>
							<td align="right">Store Code<span class="mandatory">*</span></td>
							<td >
								<input type="text" id="storeCode" name="storeCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[10]]"  />
							</td>
							<td align="right">Store Prefix<span class="mandatory">*</span></td>
							<td ><input type="text" id="storePrefix" name="storePrefix" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]"  /></td>
						</tr>
						<tr>
							<td  align="right">Store Description<span class="mandatory">*</span></td>
							<td ><input type="text" id="storeDesc" name="storeDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" onkeypress="avoidSplChars(event)" maxlength="40"/></td>
							<td align="right">License No.<span class="mandatory">*</span></td>
							<td ><input type="text" id="licenseNo" name="licenseNo" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[10],maxSize[20]]" maxlength="20" /></td>
						</tr>
						<tr>
							<td align="right">Central Store</td>
							<td><input type="checkbox" name="centeralStore" id="centeralStore" style="text-transform:uppercase"   /></td>
							<td align="right">Ward</td>
							<td><input type="checkbox" name="isAssign" id="isAssign" style="text-transform:uppercase"  /></td>
						</tr>
						<tr align="left">
							<td colspan="4" align="left">
								<fieldset class="step">
									<legend>Name</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right">Title</td>
							<td><select id="title" name="title" style="text-transform:uppercase" class="input_field_mdropdown validate[optional]">
								<option value="">Select</option>
							<% try{
									  Hashtable ht= util.getTitleListForWard(1);
									  ArrayList listOfIds =(ArrayList)ht.get("Ids");
									  String id=""; String desc="";String sid="";
									  if(bean.getMasterTitleTbl()!=null){
											sid=new java.lang.Integer(bean.getMasterTitleTbl().getTitleId()).toString(); 
									  }
									  if(listOfIds!=null){
										  for(int i=0;i<listOfIds.size();i++){
											 id = listOfIds.get(i).toString();
											 desc = ht.get(Integer.parseInt(id)).toString();
											if(sid.equals(id)){%>
										 <option value="<%=id%>" selected> <%=desc%></option>
										   <%} else { %>
										   <option value="<%=id%>"> <%=desc%></option>
										   <%
											}
										  } 
										}       
								} catch(Exception ex){ex.printStackTrace();} %>
								</select>
							</td>
							<td align="right">Name</td>
							<td><input type="text" id="name"  name="name" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" maxlength="40"/></td>
						</tr>	
						<tr align="left">
							<td colspan="4" align="left">
								<fieldset class="step">
									<legend>Street Address</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right">Street/House Number</td>
							<td><input type="text" id="streetNo" name="streetNo" style="text-transform:uppercase" onBlur="checkCharacter()" class="input_field_medium validate[optional,custom[onlyAddress],maxSize[40]]" maxlength="40"/></td><td></td><td></td>
						</tr>
						<tr>
							<td align="right">Postal Code</td>
							<td><input type="text" id="postalCode" name="postalCode" maxlength="6" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[6],maxSize[6]]"/></td>
							<td align="right">City</td>
							<td><input type="text" id="city" name="city" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">Country</td>
							<td><select id="countryid" name="countryid" style="text-transform:uppercase" class="input_field_mdropdown validate[optional]" onChange="getStates(this.value,'state');">
								<option value="">Select</option>
								<% try{
										Hashtable ht		=  (Hashtable) application.getAttribute("countryList");
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";String cid="";
										if(bean.getMasterCountryTbl()!=null){
											cid=new java.lang.Integer(bean.getMasterCountryTbl().getCountryId()).toString(); 
										}
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												id = listOfIds.get(i).toString();
												desc = ht.get(Integer.parseInt(id)).toString();
												if(cid.equals(id)){%>
										 <option value="<%=id%>" selected> <%=desc%></option>
											<%} else { %>
										<option value="<%=id%>"> <%=desc%></option>
									   <%
											}
										   }
										} 
									  }catch(Exception ex){ex.printStackTrace();} %> 
									</select>
							</td>
							<td align="right">State</td>
							<td><select id="state" name="state" style="text-transform:uppercase" class="input_field_mdropdown validate[optional]">
								 <option value="">Select</option>
									   <% try{
												int country=0;String stateid="";
												if(bean.getMasterStateTbl()!=null){
													stateid=new java.lang.Integer(bean.getMasterStateTbl().getStateId()).toString();
													country = bean.getMasterCountryTbl().getCountryId();
												}
												Hashtable ht= util.getStatesListByCountry(country);
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												String id=""; String desc="";
												if(listOfIds!=null){
													for(int i=0;i<listOfIds.size();i++){
														id = listOfIds.get(i).toString();
														desc = ht.get(Integer.parseInt(id)).toString();
														if(stateid.equals(id)){ %>
													 <option value="<%=id%>" selected> <%=desc%></option>
													   <%} else { %>
												   <option value="<%=id%>"> <%=desc%></option>
												   <%
														}	
													}
												} 
											}catch(Exception ex){ex.printStackTrace();} %> 
								</select>
							</td>
						</tr>
						<tr align="left">
							<td colspan="4" align="left">
								<fieldset class="step">
									<legend>Post Box Address</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right">Post Box</td>
							<td><input type="text" id="poBox" name="poBox" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[5],maxSize[10]]" maxlength="10"/></td>
							<td align="right">Company Postal Code</td>			
							<td><input type="text" id="companyPostalCode" name="companyPostalCode" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[5],maxSize[10]]" maxlength="10"/></td>
						</tr>	 
						<tr align="left">
							<td colspan="4" align="left">
								<fieldset class="step">
									<legend>Communication</legend>
								</fieldset>
							</td>
						</tr>		
						<tr>
							<td align="right">Language</td>
							<td colspan="3"><select id="language" name="language" style="text-transform:uppercase" class="input_field_mdropdown validate[optional]">
								<option value="">Select</option>
							   <% try{
										Hashtable ht		=  (Hashtable) application.getAttribute("languageList");
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";String lid="";
										if(bean.getMasterLanguageTbl()!=null){
											lid=new java.lang.Integer(bean.getMasterLanguageTbl().getLanguageId()).toString();  
										}
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												 id = listOfIds.get(i).toString();
												 desc = ht.get(Integer.parseInt(id)).toString();
												if(lid.equals(id)){ %>
												<option value="<%=id%>" selected> <%=desc%></option>
											<%} else { %>
											   <option value="<%=id%>"> <%=desc%></option>
											<%	}
											}
										} 
									} catch(Exception ex){ex.printStackTrace();}%> 
							 
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Telephone</td>				
							<td><input type="text" id="telephone" name="telephone" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[10],maxSize[15]]" maxlength="15"/></td>
							<td align="right">Extension</td>		
							<td><input type="text" id="telExtension" name="telExtension" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[2],maxSize[5]]" maxlength="15" /></td>
						</tr>
						<tr>
							<td align="right">Mobile Phone</td>		
							<td colspan="3"><input type="text" id="mobile" name="mobile" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[10],maxSize[15]]" maxlength="15"/></td>
						</tr>
						<tr>
							<td align="right">Fax</td>		
							<td><input type="text" id="fax" name="fax" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[integer],custom[onlyNumbers],minSize[10],maxSize[15]]" maxlength="15"/></td>			
							<td align="right">Extension</td>		
							<td><input type="text" id="faxExtension"  name="faxExtension" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[onlyNumbers],minSize[2],maxSize[5]]" maxlength="15"/></td>
						</tr>
						<tr>
							<td align="right">E-Mail</td>		
							<td colspan="3"><input type="text" id="email" name="email" style="text-transform:uppercase" class="input_field_medium validate[optional,custom[email]]" maxlength="50"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="button" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="button" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="storeId" id="storeId" />
							    <input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="genTime" id="genTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>
					</table>	
				</form>
			</div>
		</div>
	</body>