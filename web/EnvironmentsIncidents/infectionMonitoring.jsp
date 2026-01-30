<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.SwabCollectionHeaderTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); 
SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.SwabCollectionHeaderTbl" scope="page" />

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
				$('#collDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				
			});
										
			function loadValues(){
		<%		if(request.getAttribute("formBean")!=null){						
				 	bean =(SwabCollectionHeaderTbl)request.getAttribute("formBean");%>
				 	document.getElementById("swabCollectionHdrId").value=	'<%=bean.getSwabCollectionHdrId()%>';
				 	
				<%	if(bean.getSwabCollectionArea()!=null && !bean.getSwabCollectionArea().equals("")){ %>
        			document.getElementById("swabcollectionArea").value=	'<%=bean.getSwabCollectionArea()%>';
		<%      }else{ %>
					document.getElementById("swabcollectionArea").value='';
		<%      } if(bean.getCollectionDate()!=null && !bean.getCollectionDate().equals("")){ %>
				document.getElementById("collDate").value=	'<%=sdf.format(bean.getCollectionDate())%>';
		<%      }else{ %>
				document.getElementById("collDate").value='';
		<%		 } if(bean.getMasterLocationTbl()!=null){%>
						$("select[name='locationId'] option[value='<%=bean.getMasterLocationTbl().getLocationId()%>']").attr("selected", true);
						$('.sgst span').remove();				
				<%	}else{%>
						$("select[name='locationId'] option[value='']").attr("selected", true);
				<%	} if(bean.getMasterFloorTbl()!=null){%>
						$("select[name='floorId'] option[value='<%=bean.getMasterFloorTbl().getFloorId()%>']").attr("selected", true);
				<%	}else{%>
						$("select[name='floorId'] option[value='']").attr("selected", true);
				<%	} if(bean.getMasterNursingStationTbl()!=null){%>
						$("select[name='nursingStationId'] option[value='<%=bean.getMasterNursingStationTbl().getNursingStationId()%>']").attr("selected", true);
				<%	}else{%>
						$("select[name='nursingStationId'] option[value='']").attr("selected", true);
				<%	} if(bean.getContainerType()!=null && !bean.getContainerType().equals("")){ %>
                		document.getElementById("conType").value=	'<%=bean.getContainerType()%>';
				<%      }else{ %>
						document.getElementById("conType").value='';
				<%      } 
					if(bean.getInvestigationArea()!=null && !bean.getInvestigationArea().equals("")){ %>
        				document.getElementById("invArea").value=	'<%=bean.getInvestigationArea()%>';
				<%      }else{ %>
						document.getElementById("invArea").value='';
				<%      } if(bean.getCollectedBy()!=null && !bean.getCollectedBy().equals("")){ %>
						document.getElementById("collBy").value=	'<%=bean.getCollectedBy()%>';
				<%   	}else{ %>
						document.getElementById("collBy").value='';
				<%      } if(bean.getContainerType()!=null && !bean.getContainerType().equals("")){ %>
						document.getElementById("conType").value=	'<%=bean.getContainerType()%>';
				<%      }else{ %>
						document.getElementById("conType").value='';
				<%      }if(bean.getRemarks()!= null){
					String compType	=	"";
					compType = bean.getRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*"); %>
					var remarks = '<%=compType%>';
					while(remarks.indexOf('br/>') != -1 || remarks.indexOf('*-*') != -1){
					remarks = remarks.replace('<br/>', '\n');
					remarks = remarks.replace('*-*', "'");
					}
					document.getElementById("remarks").value = remarks;
				<%		}else{%>
					$('#remarks').val('');
				<%		} 
				
					}
					if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){ %>
					
		    <%		}
				}%>
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Swab Collection</h3>   
				</div>
				<form  id="saveForm" name="saveForm" action="infectionMonitoringAction.do" method="post">		
					<table width="100%">
						<table width="100%" >
					<tr>
									<td width="25%" align="right">Swab Collection Area<span class="mandatory">*</span>
									</td>
									<td width="25%"><input type="text" id="swabcollectionArea"
										name="swabcollectionArea" style="text-transform: capitalize;"
										class="input_field_medium validate[required,maxSize[40]]"
										maxlength="40" /></td>
										<td align="right"> Collection Date <span class="mandatory">*</span>
                                         <td width="25%"><input type="text" id="collDate" name="collDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" ></td>
										 
									</tr>	
									
								<tr>	
									<td align="right">Location <span class="mandatory">*</span></td>
									<td>
								<select class="input_field_mdropdown validate[required]" id="locationId" name="locationId">
									<option value="">Select</option>
					                <option value="1001">BanjaraHills</option>
									</td>
									</select>
									
									</td>
									<td align="right">Floor<span class="mandatory">*</span></td>
									<td>  
										<select id="floorId" name="floorId" onchange="getNursingName(this.value,'nursingStationId')"class="input_field_medium validate[required]">
										<option value="">Select</option>
							<% 			try {	    
											Hashtable ht		= 	util.getFloorWithOutAtidhiList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0; 
											String desc			=	"";
											int floorId			=	0;
											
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
									</td>
							</tr>
						<tr>	
							<td align=right>Ward / Room<span class="mandatory">*</span></td>
									<td>  
										<select id="nursingStationId" name="nursingStationId"  class="input_field_mdropdown validate[required]">
											<option value="">Select</option>
							<% 			try {	    
											Hashtable ht		= 	util.getNursingStationList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0; 
											String desc			=	"";
											int floorId			=	0;
											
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
									</td>
									<td align="right"> Investigation Area <span class="mandatory">*</span>
                              <td width="25%"><input type="text" id="invArea" name="invArea" class="input_field_medium validate[required]"></td> 
										 </td>
						</tr>
							 <tr>
								<td align="right"> Container type <span class="mandatory">*</span></td>
                                         <td width="25%"><input type="text" id="conType" name="conType" class="input_field_medium validate[required]" ></td>
							 
										 
									</tr>	
							<tr>
                                 <td align="right"> Collected by <span class="mandatory">*</span></td>
                                         <td width="25%"><input type="text" id="collBy" name="collBy" class="input_field_medium validate[required]"></td> 

                                     
									</tr>	 
									<tr><td align="right" class="remarks" >Remarks</td>
						<td colspan="3"><textarea style="border: outset;overflow:auto; " class="input_field_medium"   name="remarks" id="remarks" rows="3" cols="40"></textarea></td>                        									      
						</tr>
						
						<tr><td></td><td></td><td></td><td align="right" ></td>
						                       									      
						</tr>	
						<tr>
							<th class="tblFooters" align="right" colspan="2">
							<%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){%>
									
										<input type="submit" name="update" value="Update" id="update" onclick="set('update')"/>
							<%		}
								}else{%>
									<input type="submit" name="save" id="save" value="Save" onclick="set('saveSwabCollection');"/>
									<input name="reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
							<% 	}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="swabCollectionHdrId" id="swabCollectionHdrId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>		
				</form>
			</div>
		</div>
	</body> 