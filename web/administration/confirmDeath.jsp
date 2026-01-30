<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.MedicalDischargeDetailsTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MedicalDischargeDetailsTbl" scope="page" />
<jsp:useBean id="bean1" class="com.cgsl.neura.bean.MedicalDischargeDetailsTbl" scope="page" />
	<head>
		<script>
		
			function set(target){
				document.insertForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function setIdValue(value){
				document.getElementById("dischargeId").value = value;
			}
			
			$(document).ready(function () {
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Confirm Death', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		}	%>
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Confirm death</h3>    
				</div>
				<form  name="insertForm"  id="insertForm"  action="confirmdeath1.do"  method="post">
					<div style="width:100%; height:180px; overflow:scroll; border:0px solid">
						<table width="100%" id="bill" name="bill" border="0" >
							<tr class="hder">
								<td>Check</td>
								<td>DeathID</td>
								<td>Patient Id</td>
								<td>Patient Name</td>
								<td>Episode Id</td>
								<td>Admission Date</td>
								<td>Death Date </td>
								<td>Death Time</td>
							</tr>
			<%				try {
								ArrayList al1=new ArrayList();
								al1 = util.getMedicalDeathList();
								if(al1.size()>0 && al1!=null){
									Iterator it = al1.iterator();
									SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
									while(it.hasNext()){
										MedicalDischargeDetailsTbl pBean=(MedicalDischargeDetailsTbl)it.next(); 
										String pId= "";
										String Pname= "";
										String eId="";
										String disId = "";
										String adate = "";
										String deathDate= "";
										String deathTime="";
										if(pBean.getDischargeId()!=null){
											disId= pBean.getDischargeId();
										} if(pBean.getPatientDetailsTbl()!=null){
											pId= pBean.getPatientDetailsTbl().getPatientId();
											Pname=pBean.getPatientDetailsTbl().getFirstName();
										} if(pBean.getEpisodeDetailsTbl()!=null){
											eId= pBean.getEpisodeDetailsTbl().getEpisodeId();
										} if(pBean.getAdmissionDate()!=null){
											adate = sdf.format(pBean.getAdmissionDate());
										} if(pBean.getDeathDate()!=null){	
											deathDate = sdf.format(pBean.getDeathDate()); 
										} if(pBean.getDeathTime()!=null){	
											deathTime = pBean.getDeathTime(); 
										} if(pBean.getDeathDate()!=null && pBean.getDeathTime()!=null) {	%>
											<tr>
												<td align="middle"><input type="radio" name="confirmradio" id="confirmradio" onClick="setIdValue('<%=pBean.getDischargeId()%>')" value="<%=pBean.getDischargeId()%>" class="input_field_medium validate[required]"/></td>
												<td><%=disId%></td>
												<td><%=pId%></td>
												<td><%=Pname%></td>
												<td><%=eId%></td>
												<td><%=adate%></td>
												<td><%=deathDate%></td>
												<td><%=deathTime%></td>
											</tr>
			<%						    }
									}
								} 
							} catch(Exception e1){}  %> 
						</table>
					</div>
					<div  style="width:100%; height:225px; overflow:scroll; border:0px solid">
						<table width="100%" align="center">
							<tr>
								<td width="50%" align="right">Death ID</td>
								<td width="50%" ><input style="width:260px" type="text" id="dischargeId"  readOnly="readOnly" name="dischargeId" value="" /></td>
							</tr>
							<tr>
								<td align="right">Confirm Death<span class="mandatory">*</span></td>
								<td ><input name="confirmDeath" type="checkbox" value="<%=bean1.getDischargeId()%>" class="input_field_medium validate[required]"></td>
							</tr>
							<tr>
								<td align="right">Death Notes<span class="mandatory">*</span></td>
								<td>
									<textarea id="deathNotes" name="deathNotes" cols="30" rows="5"  style="overflow:auto" class="validate[required,custom[onlyLettersNumbersSpace],maxSize[100]]"  maxlength="100"></textarea>
								</td>
							</tr>
							<tr>
								<th class="tblFooters" align="right"  colSpan="4">
									<input name="confirm"  id="confirm" type="submit" value="Confirm" onclick="set('confirm');"/> 
									<input name="reset" type="reset" value="Reset" onclick="$('#insertForm').validationEngine('hideAll');"/>
									<input type="hidden" name="tablelength" id="tablelength"/>
									<input type="hidden" name="dispatch" id="dispatch"/>
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								</th>
							</tr>
						</table>
					</div>	
				</form>
			</div>
		</div>
	</body>