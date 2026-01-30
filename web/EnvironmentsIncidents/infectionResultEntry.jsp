<%@page import="com.cgsl.neura.bean.SwabCollectionHeaderTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.SwabCollectionResultTbl"%>
<%@ page import="com.cgsl.neura.bean.SwabCollectionHeaderTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); 
SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.SwabCollectionResultTbl" scope="page" />
<jsp:useBean id="bean1" class="com.cgsl.neura.bean.SwabCollectionHeaderTbl" scope="page" />

	<head>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javaScript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script type="text/javascript">
		</script>
		<script>
			function set(target){
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			
			    $(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'Swab Collection', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
				loadValues();
			});
			
			$(function() {
				$('#actionDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#invDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				
			});
			
			function loadValues(){

				
		<%		
		  if(request.getAttribute("formBean")!=null){
			bean1 =(SwabCollectionHeaderTbl)request.getAttribute("formBean");%>
		 	document.getElementById("swabCollectionHdrId").value=	'<%=bean1.getSwabCollectionHdrId()%>';
		 	
		<%	if(bean1.getSwabCollectionArea()!=null && !bean1.getSwabCollectionArea().equals("")){ %>
			document.getElementById("swabcollectionArea").value=	'<%=bean1.getSwabCollectionArea()%>';
		<%      }else{ %>
			document.getElementById("swabcollectionArea").value='';
		<%      } 
		} %>
		
		
		<% if(request.getAttribute("resultEntryFormBean")!=null){						
				 	bean =(SwabCollectionResultTbl)request.getAttribute("resultEntryFormBean");%>
				 	document.getElementById("swabCollectionResultId").value=	'<%=bean.getSwabCollectionResultId()%>';
				 	
		<%	if(bean.getSwabCollectionHeaderTbl().getSwabCollectionArea()!=null && !bean.getSwabCollectionHeaderTbl().getSwabCollectionArea().equals("")){ %>
        			document.getElementById("swabcollectionArea").value=	'<%=bean.getSwabCollectionHeaderTbl().getSwabCollectionArea()%>';
		<%      }else{ %>
					document.getElementById("swabcollectionArea").value='';
		<%      } if(bean.getInvestDoneBy()!=null && !bean.getInvestDoneBy().equals("")){ %>  
				document.getElementById("doneBy").value=	'<%=(bean.getInvestDoneBy())%>';
		<%      }else{ %>
				document.getElementById("doneBy").value='';
		<%		 } if(bean.getInvestDate()!=null){%>
						document.getElementById("invDate").value=	'<%=sdf.format(bean.getInvestDate())%>';				
				<%	}else{%>
						document.getElementById("invDate").value='';
				<%	} if(bean.getActionTakeDate()!=null){%>     
						document.getElementById("actionDate").value=	'<%=sdf.format(bean.getActionTakeDate())%>';
				<%	}else{%>
						document.getElementById("actionDate").value='';
				<%	} if(bean.getMasterOrganisumTbl()!=null){%>    
						$("select[name='organisumId'] option[value='<%=bean.getMasterOrganisumTbl().getOrganisumId()%>']").attr("selected", true);
				<%	}else{%>
						$("select[name='organisumId'] option[value='']").attr("selected", true);
				<%	} if(bean.getDescription()!=null && !bean.getDescription().equals("")){ %> 
                		document.getElementById("desc").value=	'<%=bean.getDescription()%>';
				<%      }else{ %>
						document.getElementById("desc").value='';
				<%      } 
					if(bean.getRecomendAction()!=null && !bean.getRecomendAction().equals("")){ %>  
        				document.getElementById("rAction").value=	'<%=bean.getRecomendAction()%>';
				<%      }else{ %>
						document.getElementById("rAction").value='';
				<%      } if(bean.getActionTakenBy()!=null && !bean.getActionTakenBy().equals("")){ %>   
						document.getElementById("actionBy").value=	'<%=bean.getActionTakenBy()%>';
				<%   	}else{ %>
						document.getElementById("actionBy").value='';
				<%      } %>
				<%      if(bean.getResultRemarks()!= null){
					String compType	=	"";
					compType = bean.getResultRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*"); %>
					var remarks = '<%=compType%>';
					while(remarks.indexOf('br/>') != -1 || remarks.indexOf('*-*') != -1){
					remarks = remarks.replace('<br/>', '\n');
					remarks = remarks.replace('*-*', "'");
					}
					document.getElementById("resRemarks").value = remarks;
				<%		}else{%>
					$('#resRemarks').val('');
				<%		} 
				
					}
					if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("approveDisapprove")){ %>
					
		    <%		}
				}%>
			}
				function ResetValues(){
					location.reload();
				}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Swab Result Entry</h3>   
				</div>
				<form  id="saveForm" name="saveForm" action="infectionMonitoringAction.do" method="post">		
					<table width="100%">
						<table width="100%" >
					<tr>
									<td width="25%" align="right">Swab Collection Area<span class="mandatory">*</span>
									</td>
									<td width="25%"><input type="text" id="swabcollectionArea"
										name="swabcollectionArea" style="text-transform: capitalize;"
										class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"
										maxlength="40" /></td>
										<td align="right"> Investigation Done by <span class="mandatory">*</span></td>
                                        <td width="25%"><input type="text" id="doneBy" name="doneBy" ></td> 
										 
									</tr>	
									
								<tr>	
									<td align="right"> Investigation Date <span class="mandatory">*</span></td>
                                        <td width="25%"><input type="text" id="invDate" name="invDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" ></td>
									
									<td align="right"> Action taken Date</td>
                                          <td width="25%"><input type="text" id="actionDate" name="actionDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" ></td>
                                         
										
							</tr>
						<tr>
                                 <td align=right>Organism Found</td>
									<td> <select class="input_field_mdropdown validate[optinal]" id="organisumId" name="organisumId">            
											<option value="">Select</option>
											<%  try{
													Hashtable ht = util.getMasterOrganisumTbl();  
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; 
													String desc="";
													int treatmentId=0;
													for(int i=0;i<listOfIds.size();i++){
														id 	 = 	Integer.parseInt(listOfIds.get(i).toString());
														desc = 	ht.get(id).toString();%>
															<option value="<%=id%>"> <%=desc%></option>
											<%  	}	
												}catch(Exception ex){
													ex.printStackTrace();
												} %>	
											</select>
										</td>

                                     <td align="right"> Describition</td>
                                         <td width="25%"><input type="text" id="desc" name="desc" ></td> 
									</tr>
							 <tr>
                                 <td align="right"> Recomonded Action</td>
                                         <td width="25%"><input type="text" id="rAction" name="rAction" ></td> 

                                     <td align="right"> Action taken By </td>
                                         <td width="25%"><input type="text" id="actionBy" name="actionBy" ></td> 
									</tr>	
							<tr>
										  <td align="right" class="remarks" >Remarks</td>
						<td colspan="3"><textarea style="border: outset;overflow:auto; " class="input_field_medium"   id="resRemarks" name="resRemarks" rows="3" cols="40"></textarea></td>
										 </tr>	 
									
						
						<tr><td></td><td></td><td></td><td align="right" ></td>
						                       									      
						</tr>	
						<tr>
							<th class="tblFooters" align="right" colspan="2">
							<%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("approveDisapprove")){%>
									
										<input type="submit" name="approve" value="Approve" id="approve" onclick="set('approveOrDisApproveResultEntry')"/>
										 <input type="submit" name="disApprove" value="Dis Approve" id="disApprove" onclick="set('approveOrDisApproveResultEntry')"/> 
										<!-- <input name="disApprove" type="reset" value="Dis Approve" id="disApprove" onclick="$('#saveForm').validationEngine('hideAll');"/> -->
							<%		}else if(request.getAttribute("buttonText").equals("update")) {%>
									<input type="submit" name="save" id="save" value="Save" onclick="set('saveSwabResultEntry');"/>
									<input name="button" type="reset" value="Reset" id="reset" onclick="ResetValues();"/>
							<% 	}
							}	%>
							
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="swabCollectionHdrId" id="swabCollectionHdrId"/>
								<input type="hidden" name="swabCollectionResultId" id="swabCollectionResultId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>		
				</form>
			</div>
		</div>
	</body> 