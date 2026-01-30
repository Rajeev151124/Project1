<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterDocumentTypeTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util=Utility.getInstance();%>
<jsp:useBean id="vo" class="com.cgsl.neura.bean.MasterDocumentTypeTbl" scope="page" />
	<head>	
		<script>
		
			function set(target){
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory(){
				var value=document.getElementById('documentTypeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Document Type Code&id='+value+'&tbl=master_document_type_tbl','127','width=500,height=300');
				targetWin.focus();
			}

			function loadValues(){
			<%	if(request.getAttribute("dvo")!=null){
					vo = (MasterDocumentTypeTbl)request.getAttribute("dvo");
					if(vo.getIsBlock()==1){%>
						document.getElementById("block").checked=true;
						//$("select[name='block'] option[value='1']").attr("selected", true);
			<%		}%>
					$("#documentTypeId").val('<%=vo.getDocumentTypeId()%>');
					$("#documentTypeCode").val('<%=vo.getDocumentTypeCode()%>');
					$("#documentTypeDesc").val('<%=vo.getDocumentTypeDesc()%>');
			<%		if(vo.getMasterDocumentTypeTbl()!=null){%>	
						$("select[name='reverseType'] option[value='<%=vo.getMasterDocumentTypeTbl().getDocumentTypeId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='reverseType'] option[value='']").attr("selected", true);
			<%		}
					if(vo.getDocumentTypeId()!=null && vo.getDocumentTypeId()!=0){%>
						document.getElementById("documentTypeCode").readOnly=true;
			<%	    } if(vo.getIsBlock()!=null && vo.getIsBlock()==1){ %>	
						document.getElementById("block").checked = true;
			<%		}else{%>
						document.getElementById("block").checked = false;
			<%		} 
			    }%>
			}
			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");
					String otId= "";
					if(request.getAttribute("statusId")!=null){
						otId = (String) request.getAttribute("statusId");
					}%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'DOCUMENT TYPE', 
						message:  '<%=status%>'+" "+'<%=otId%>', 
						timeout:   2000 
					});
			<%	}  %>	
				loadValues();				
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Document Type</h3>    
				</div>
				<form id="saveForm" name="saveForm" method="post" action="document.do">	
					<table width="100%">
						<tr>
							<td width="50%" align="right">Document Type Code<span class="mandatory">*</span></td>
							<td><input type="text" name="documentTypeCode" id="documentTypeCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" /></td>
						</tr>  
						<tr>
							<td align="right">Document Description  <span class="mandatory">*</span></td>
							<td><input type="text" name="documentTypeDesc" id="documentTypeDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td> 
						</tr>  
						<tr>
							<td align="right">Reverse Document Type </td>
							<td>
								<select id="reverseType" name="reverseType"  class="input_field_mdropdown validate[optional]">
									<option value="">Select</option>
<% 													try{
										Hashtable ht= util.getDocumentTypesList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";String revId="";
										for(int ii=0;ii<listOfIds.size();ii++){
											id = listOfIds.get(ii).toString();
											desc = ht.get(Integer.parseInt(id)).toString();
											if(vo.getMasterDocumentTypeTbl()!=null){
												revId=new java.lang.Integer(vo.getMasterDocumentTypeTbl().getDocumentTypeId()).toString();
											}
											if(id.equals(revId)){ %>
												<option selected="true" value="<%=id%>"><%=desc%></option> 	
<% 															} else { %>
												<option value="<%=id%>"><%=desc%></option>
<% 															}} }catch(Exception ex){} %>					
								</select>
							</td>
						</tr>
						<tr>
							<td align="right"> Block </td>
							<td><input type="checkbox" name="block" id="block" /></td>
						</tr> 
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
<%								if(request.getAttribute("buttonText")!=null){
									if(request.getAttribute("buttonText").equals("update")){%>
										<input type="button" value="View History" onClick="viewHistory()">
										<input name="update" type="submit" id="update" value="Update" onclick="set('update');"/>	
										<input type="button" id="reset" name="reset"  value="Reset" onclick="loadValues();"/>
<%									}
								} else{	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset"  value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
<%								}	%>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="documentTypeId" id="documentTypeId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' /> 
							</th>  
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>