<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.DocumentTransactionTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
 <jsp:useBean id="bean" class="com.cgsl.neura.bean.DocumentTransactionTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
		
			function set(target){
				document.insertForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value	=	document.getElementById('documentTypeId').value;				
				targetWin = window.open('changeViewAssignHistory.jsp?name=Document Type Name&id='+value+'&tbl=TransactionTypeName','127','width=500,height=300');
				targetWin.focus();
			}
			
			function removeAssignValidations() {
				$('#transactionTypeId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#transactionTypeId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#serviceEntityId').removeClass('validate[required]');
				$('#locationId').removeClass('validate[required]');
				$('#documentTypeId').removeClass('validate[required]');
				$('#transactionTypeId').removeClass('validate[required]');
			}
			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%	   if(request.getAttribute("DivisionAssignBean")!=null){
					bean = (DocumentTransactionTbl)request.getAttribute("DivisionAssignBean");
				}
				if(request.getAttribute("Success")!=null){
					String msg = request.getAttribute("Success").toString();
					String id="";
					if(request.getAttribute("LocationID")!=null)
					id = request.getAttribute("LocationID").toString();	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'TRANSACTION TYPE DOCUMENT TYPE ASSIGNMENT', 
						message:  '<%=msg%>'+" "+'<%=id%>', 
						timeout:   2000 
					});
		<% 		}
				Vector listOfParamVec = new Vector();
				try{
					int docTypeId=0;
					int locationId=0;
					int servId=0;
					if(request.getAttribute("ListOfDivisions")!=null){
						if(bean.getMasterServiceEntityTbl()!=null){
							servId=bean.getMasterServiceEntityTbl().getServiceEntityId();
						}
						if(bean.getMasterLocationTbl()!=null){
							locationId=bean.getMasterLocationTbl().getLocationId();
						}
						if(bean.getMasterDocumentTypeTbl()!=null){
							docTypeId=bean.getMasterDocumentTypeTbl().getDocumentTypeId();
						}%>
						document.getElementById("serviceEntityId").disabled=true;
						document.getElementById("locationId").disabled=true;
						document.getElementById("documentTypeId").disabled=true;
						document.getElementById("search").disabled=true;
						document.getElementById("tempServiceEntity").value='<%=servId%>';
						document.getElementById("tempLocation").value='<%=locationId%>';
						document.getElementById("tempDocument").value='<%=docTypeId%>';
		<%				String str = request.getAttribute("ListOfDivisions").toString();
						StringTokenizer st = new StringTokenizer(str,",");
						while(st.hasMoreTokens()){
							listOfParamVec.add(st.nextToken());
						}
					} 
				}catch(Exception e){ e.printStackTrace();}%>
			});
			function resetFormAndPreventSubmit() {
                 document.getElementById('assignForm').reset();
                       removeAssignValidations();
            }
		</script>
	</head>
	<body onload="onLoadFunction()">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Transaction Types to Document Types </h3>    
				</div>
				<FORM name="insertForm" id="insertForm" action="transactionTypesAssignmentAction.do" method="post">
					<TABLE width="100%">
						<TR >
							<TD width="35%"  align="right">Service Entity  <span class="mandatory">*</span></TD>
							<TD width="65%" >
								<select name="serviceEntityId" id="serviceEntityId"  onChange="getLocationName(this.value,'locationId')" class="input_field_mdropdown validate[required]">
									<option  value=""></option>
	<%								try{
									Hashtable ht= util.getServiceEntityList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									int serviceEntityId=0;
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString(); 
										if(bean.getMasterServiceEntityTbl()!=null){
											serviceEntityId=bean.getMasterServiceEntityTbl().getServiceEntityId();
										}
										if(id==serviceEntityId){%>
											<option selected="true" value="<%=id%>"><%=desc%></option> 	
	<% 										} else { %>
											<option value="<%=id%>"><%=desc%></option>
	<% 										}
									}
								}catch(Exception e){e.printStackTrace();}%>					
								</select>
							</TD>
						</TR>  
						<TR >
							<TD align="right">Location <span class="mandatory">*</span></TD>
							<TD >
								<select name="locationId" id="locationId" class="input_field_mdropdown validate[required]">
								<%String loc="";
								int locId=0;
								if(bean.getMasterLocationTbl()!=null){
									locId=bean.getMasterLocationTbl().getLocationId();
									loc=util.getLocationNameFromLocationId(locId);
								}%>
									<option selected="selected" value="<%=locId%>"><%=loc%></option>
								</select>
							</TD>
						</TR>
						<TR >
							<TD align=right>Document Type  <span class="mandatory">*</span> </TD>
							<TD>
								<SELECT id="documentTypeId" name="documentTypeId" class="input_field_mdropdown validate[required]" >
								<OPTION value=""></OPTION>
				<%				 try{
									Hashtable ht= util.getDocumentTypesList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									int docTypeId=0;
									for(int ii=0;ii<listOfIds.size();ii++){
										id = Integer.parseInt(listOfIds.get(ii).toString());
										desc = ht.get(id).toString();
										if(bean.getMasterDocumentTypeTbl()!=null){
											docTypeId=bean.getMasterDocumentTypeTbl().getDocumentTypeId();
										}
										if(id==docTypeId){ %>
											<option selected="true" value="<%=id%>"><%=desc%></option> 	
				<% 						} else { %>
											<option value="<%=id%>"><%=desc%></option>
				<% 						}
									}
								}catch(Exception e){e.printStackTrace();}  %>					
								</select>
								<input type="submit" name="search" value="Search" id="search" onclick="removeAssignValidations();set('searchAssignment');"/>
							</TD>
						</TR>  
						<TR >
							<TD align=right>Transaction Type  <span class="mandatory">*</span> </TD>
				<% 					Hashtable ht			= util.getTransactionTypeList();
									ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
									int listSize			=	0;
									if(listOfIds != null ){
										listSize			=	listOfIds.size();
									}		%>
							<TD >
								<SELECT id="transactionTypeId" name="transactionTypeId" multiple="multiple" size='20' class="input_field_mdropdown validate[required]">
				<% 					try{
										String id=""; String desc="";
										for(int ii=0;ii<listOfIds.size();ii++){
											id = listOfIds.get(ii).toString();
											desc = ht.get(Integer.parseInt(id)).toString();
											if(listOfParamVec.contains(id)){ %>
											<option selected value="<%=id%>"><%=desc%></option> 	
				<% 							} else { %>
											<option value="<%=id%>"><%=desc%></option>
				<% 							}
										}
									}catch(Exception e){e.printStackTrace();} %>					
								</select> 
								[Use Ctrl to select multiple options]
							</TD>
						</TR>  
						<tr>
							<TH class="tblFooters" align="right" colspan="2">
	<% 							if(request.getAttribute("update")!=null){
									if(request.getAttribute("update").equals("update")){%>
									<INPUT name="update" type="submit" id="update" value="Update"  onclick="addAssignValidations();set('updateAssignment');"/>
									<input type="button" value="View History" onClick="viewHistory()" />
		<%								}}else{%>
									<INPUT name="save" type="submit" id="save" value="Save" onclick="addAssignValidations();set('saveAssignment');"/>
		<%								}%>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="resetFormAndPreventSubmit();"/>
									<input type="hidden" name="dispatch" id="dispatch"/> 
									<input type="hidden" name="tempServiceEntity" id="tempServiceEntity"/> 
									<input type="hidden" name="tempLocation" id="tempLocation"/> 
									<input type="hidden" name="tempDocument" id="tempDocument"/>
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</TH>  
						</tr>
					</table>
				</form>
			</div>
		</div>				
	</body>