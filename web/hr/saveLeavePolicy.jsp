<%@page import="com.cgsl.neura.hrBean.MasterLeavePolicyTbl"%>
<%@page import="com.cgsl.neura.hrutility.HrUtility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="form" class="com.cgsl.neura.hrBean.MasterLeavePolicyTbl" scope="page" />
	<head>
	  <link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/hrEmployee.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script>
		<% HrUtility util = HrUtility.getInstance();%> 
						
			$(document).ready(function() {
				$("#leavePolicyForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Leave Policy', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}	%>	
		        getLeavePolicyOfEmpType();
			});

			 function set(target){
			   var flag =$("#leavePolicyForm").validationEngine('validate');
			   if(flag){
				  document.leavePolicyForm.dispatch.value=target;
				  document.leavePolicyForm.submit();
			  }else{
				  return false;
			  }
		    }
			
			
						
		 	function getLeavePolicyOfEmpType(){				
				<%	  
				if (request.getAttribute("empLevBean")!= null) { 
							form =	(MasterLeavePolicyTbl)request.getAttribute("empLevBean");
							if(form.getMasterHrEmpTypeTbl()!=null){%>
							$("select[name='emptype'] option[value='<%=form.getMasterHrEmpTypeTbl().getEmpHrId()%>']").attr("selected", true);
				<%		    }else{%>
							$("select[name='emptype'] option[value='']").attr("selected", true);
				<%		    }if(form.getMasterPositionTbl()!=null) { %>	
							$("select[name='position'] option[value='<%=form.getMasterPositionTbl().getPositionId()%>']").attr("selected", true);
				<%		    }else{%>
							$("select[name='position'] option[value='']").attr("selected", true);										
				<%      	}if(form.getAnnualLeave()!=null){%>
								document.getElementById("al").value='<%=form.getAnnualLeave()%>'
				<%			}else{%>
								document.getElementById("al").value='';
				<%			}if(form.getCasualLeave()!=null){%>
								document.getElementById("cl").value='<%=form.getCasualLeave()%>'
				<%			}else{%>
								document.getElementById("cl").value='';
				<%			}if(form.getSickLeave()!=null){%>
								document.getElementById("sl").value='<%=form.getSickLeave()%>'
				<%			}else{%>
								document.getElementById("sl").value='';
				<%			}if(form.getMaternityLeave()!=null){%>
								document.getElementById("ml").value='<%=form.getMaternityLeave()%>'
				<%			}else{%>
								document.getElementById("ml").value='';
				<%			}if(form.getPaternityLeave()!=null){%>
								document.getElementById("pl").value='<%=form.getPaternityLeave()%>'
				<%			}else{%>
								document.getElementById("pl").value='';
				<%			}if(form.getOptionalLeave()!=null){%>
								document.getElementById("ol").value='<%=form.getOptionalLeave()%>'
				<%			}else{%>
								document.getElementById("ol").value='';
				<%			}if(form.getGeneralLeave()!=null){%>
								document.getElementById("gl").value='<%=form.getGeneralLeave()%>'
				<%			}else{%>
								document.getElementById("gl").value='';
				<%			}if(form.getCompOff()!=null && form.getCompOff().equalsIgnoreCase("1")){%>			
								document.getElementById("compOffY").click();
				<%			}else{%>
								document.getElementById("compOffN").click();
				<%			}if(form.getAnnualLeaveCarry()!=null && form.getAnnualLeaveCarry().equalsIgnoreCase("1")){%>	
								document.getElementById("alCarryY").click();
								$("#annualCarryForward").show();
				<%			}else{%>
								document.getElementById("alCarryN").click();
				<%			}if(form.getCasualLeaveCarry()!=null && form.getCasualLeaveCarry().equalsIgnoreCase("1")){%>	
								document.getElementById("clCarryY").click();
								$("#causalCarryForward").show();
				<%			}else{%>
								document.getElementById("clCarryN").click();
				<%			}if(form.getSickLeaveCarry()!=null && form.getSickLeaveCarry().equalsIgnoreCase("1")){%>	
								document.getElementById("slCarryY").click();
								$("#sickCarryForward").show();
				<%			}else{%>
								document.getElementById("slCarryN").click();				
				<%			}if(form.getPolicyId()!=null){%>
								document.getElementById("policyId").value='<%=form.getPolicyId()%>'
				<%			}else{%>
								document.getElementById("policyId").value='';
				<%			} if(form.getAnnualCarryForward()!=null){%>
							
								document.getElementById("annualCarryForward").value='<%=form.getAnnualCarryForward()%>'
				<%			}else{%>
								document.getElementById("annualCarryForward").value='';
				<%			}if(form.getSickCarryForward()!=null){%>
								document.getElementById("sickCarryForward").style.display = 'true';
								document.getElementById("sickCarryForward").value='<%=form.getSickCarryForward()%>'
				<%			}else{%>
								document.getElementById("sickCarryForward").value='';
				<%			}if(form.getCausalCarryForward()!=null){%>
								document.getElementById("causalCarryForward").style.display = 'true';
								document.getElementById("causalCarryForward").value='<%=form.getCausalCarryForward()%>'
				<%			}else{%>
								document.getElementById("causalCarryForward").value='';
				<%			}%>
				               document.getElementById('save').style.display = 'none';
							   document.getElementById('reset').style.display = 'none';
				<% 		}else{ %>
				              document.getElementById('update').style.display = 'none';
							  
				<%		}%>
			} 
			
		 	function policyReset() {
				document.getElementById("al").value='';
				document.getElementById("cl").value='';
				document.getElementById("sl").value='';
				document.getElementById("ml").value='';
				document.getElementById("pl").value='';
				document.getElementById("emptype").value='';
				document.getElementById("position").value='';
			}
		 	function checkDotValue(val,name){
				var	value = val.replace(/(\..*)\./g, '$1');
		        document.getElementById(name).value=value;
				var noSpaces = val.replace(/\s+/g, '');
				document.getElementById(name).value=noSpaces;
			}
		
		
		 	 $(document).ready(function(){
				$("#clCarryN").click(function(){
				$("#causalCarryForward").hide();
				$("#causalCarryForward").val("0");
				});
				$("#clCarryY").click(function(){
				$("#causalCarryForward").show();
				});			
				$("#alCarryN").click(function(){
				$("#annualCarryForward").hide();
				$("#annualCarryForward").val("0");
				});
				$("#alCarryY").click(function(){
				$("#annualCarryForward").show();
				});
				$("#slCarryN").click(function(){
				$("#sickCarryForward").hide();			
				$("#sickCarryForward").val("0");
				});
				$("#slCarryY").click(function(){
				$("#sickCarryForward").show();
				});
			});	 
		
		/* 
		 $(document).ready(function(){
$("input[type='radio']").change(function(){
    
   if($(this).val()=="yes")
   {
	   
      $("#sickCarryForward").show();
	 $("#annualCarryForward").show();
	 $("#causalCarryForward").show();
   }
   else
   {
	    $("#annualCarryForward").hide();
	 $("#causalCarryForward").hide();
	     $("#sickCarryForward").hide(); 
   }
});
}); */
			
		</script>
		
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Leave Policy</h3>    
				</div>
				<form id="leavePolicyForm" name="leavePolicyForm" action="savePolicyAction.do" method="post">			
					<table width="100%">								
					    <tr>
					    <td><input type="hidden" id="policyId" name="policyId" /></td>
					    </tr>
						<tr>						
							<td align="right">Employee Type<span class="mandatory">*</span></td>
							<td></td>
							<td><select  id="emptype" name="emptype" class="input_field_mdropdown validate[required]" >
				              <option value="">Select</option>
		                              <%try {
					                              Hashtable ht		= 	util.getEmpType();
					                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					                              int id				=	0; 
					                              String desc			=	"";
					                              if(listOfIds != null) {
						                             for(int i=0;i<listOfIds.size();i++) {
							                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
							                             desc 		    = 	ht.get(id).toString();	%>
							                            <option value="<%=id%>"> <%=desc%></option>					 
		                              <%		}}}catch(Exception ex) {
						                          ex.printStackTrace();} 	%> </select>
						     </td>	
						</tr>
						<tr>
							<td align="right">Position/Role</td>
							<td></td>
							<td ><select  id="position" name="position" class="input_field_mdropdown validate[optional]" >
				              <option value="">Select</option>
		                              <%try {
					                              Hashtable ht		= 	util.getPositionType();
					                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					                              int id				=	0; 
					                              String desc			=	"";
					                              if(listOfIds != null) {
						                             for(int i=0;i<listOfIds.size();i++) {
							                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
							                             desc 		    = 	ht.get(id).toString();	%>
							                            <option value="<%=id%>"> <%=desc%></option>					 
		                              <%		}}}catch(Exception ex) {
						                          ex.printStackTrace();} 	%> </select>
						     </td>	
						</tr>
						
						<tr >
							<td align="right">Annual Leave  </td>
							<td></td>
							<td><input type="text" name="al" id="al" maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]" oninput="checkDotValue(this.value,this.id);"></td>
						</tr>
						<tr></tr>
						<tr>
							<td align="right">Casual Leave </td>
							<td></td>
							<td><input type="text" name="cl" id="cl"  maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]" oninput="checkDotValue(this.value,this.id);" ></td>
						</tr>
						<tr></tr>
						<tr>
							<td align="right">Sick Leave </td>
							<td></td>
							<td><input type="text" name="sl" id="sl"   maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]" oninput="checkDotValue(this.value,this.id);"></td>
						</tr>	
						<tr></tr>
						<tr>
						<td align="right">Maternity Leave </td>
						<td></td>
						<td><input type="text" name="ml" id="ml"  maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]" oninput="checkDotValue(this.value,this.id);" ></td>
						</tr>
						<tr></tr>
						<tr>
						<td align="right">Paternity Leave</td>
						<td></td>
						<td><input type="text" name="pl" id="pl"  maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]" oninput="checkDotValue(this.value,this.id);"></td>
						</tr>
						<tr></tr>
						<tr>
						<td align="right">Optional Leave</td>
						<td></td>
						<td><input type="text" name="ol" id="ol"  maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]"  oninput="checkDotValue(this.value,this.id);" ></td>
						</tr>
						<tr></tr>
						<tr>
						<td align="right">General Leave</td>
						<td></td>
						<td><input type="text" name="gl" id="gl"  maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]" oninput="checkDotValue(this.value,this.id);" ></td>
						</tr>
						<tr></tr>
						<tr>
					    	<td align="right">Comp. Off </td>
							<td></td>
						    <td>Yes<input type="radio" name="compOff" id="compOffY" value="yes">
						    No<input type="radio" name="compOff" id="compOffN" value="no" checked >
						    </td>
						</tr>
						<tr></tr>
						<tr>
							<td align="right">Annual Leave Carry Forward </td>
							<td></td>
						    <td>Yes<input type="radio" name="alCarry" id="alCarryY" value="yes" >
								No<input type="radio" name="alCarry" id="alCarryN" value="no" checked></td><td >
							 <input type="text" name="annualCarryForward" id="annualCarryForward"  maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]" oninput="checkDotValue(this.value,this.id);" style="display:none;">
						     </td>
						</tr>
						<tr></tr>
						<tr>
							<td align="right">Casual Leave Carry Forward </td>
							<td></td>
							<td>Yes<input type="radio" name="clCarry" value="yes" id="clCarryY" >
								No<input type="radio" name="clCarry" id="clCarryN" value="no" checked></td><td >
							<input type="text" name="causalCarryForward" id="causalCarryForward"  maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]" oninput="checkDotValue(this.value,this.id);" style="display:none;" >
							</td>
						</tr>
						<tr></tr>
						<tr>
							<td align="right">Sick Leave Carry Forward </td>
							<td></td>
							<td>Yes<input type="radio" name="slCarry" id="slCarryY" value="yes" >
								No<input type="radio" name="slCarry" id="slCarryN" value="no" checked></td><td>
							<input type="text" name="sickCarryForward" id="sickCarryForward"  maxLength="4" class="input_field_medium validate[optional,custom[intSpl2],minSize[1],maxSize[4]]" oninput="checkDotValue(this.value,this.id);" style="display:none;" >
							</td>
						</tr>
						<tr></tr>
						<tr>
							<th class="tblFooters" align="right" colspan="4">
									<input type="button" id="save" name="save" value="Save" onclick="set('saveLeavePolicy');" />
									<input type="button" id="update" name="update" value="Update" onclick="set('updateLeavePolicy');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#leavePolicyForm').validationEngine('hideAll');"/>									
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="leavePolicyId" name="leavePolicyId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>