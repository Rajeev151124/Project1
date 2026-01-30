<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="org.hibernate.Session" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.DiabeticChartTbl"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>

<!DOCTYPE html>
 <jsp:useBean id="NDiabeticBean" class="com.cgsl.neura.bean.DiabeticChartTbl" scope="page" />
 <jsp:useBean id="user" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Diabetic Chart ::..</title>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<style type="text/css">

		</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target){
				document.insertForm.dispatch.value=target;
			//	alert(document.getElementById("dispatch").value);
			}
			
			function displayDiabeticStatus(diabeticStatus1){
				alert(diabeticStatus1);
			}
			
			function fetchValidation(){
				$("#episodeId").removeClass("validate[required]");
				$("#nurseName").removeClass("validate[required]");
				$("#deptName").removeClass("validate[required]");
				$("#bloodSugar").removeClass("validate[required]");
				$("#insulinOrdered").removeClass("validate[required]");
				$("#doseOrdered").removeClass("validate[required]");
				$("#doctorOrdered").removeClass("validate[required]");				
				$("#doseGiven").removeClass("validate[required]");
				//var patientid=document.getElementById("patientID").value;
				/*if(patientid==0 || patientid==""){
					alert("Please Provide Patient ID:");
					document.getElementById("patientID").focus();
					return false;
				}
				return true;*/
			}
			
			
			function GetValueFromChild(id,firstName,alias,gender,bloodGroup,DOB,age,mobile,city,country,state,pinCode) {
				document.getElementById("patientId").value	=	id;
				document.getElementById("patientId").focus();
			}
		

			function GetValueFromChild(myValue){
			 document.getElementById('patientId').value=myValue;
			 document.getElementById('patientId').focus();
			 
			}

			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			window.onload = function(){
			<%	if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Diabetic chart', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} 
			    if(request.getAttribute("Nursinglist")!=null){
			     	DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
					NDiabeticBean =(DiabeticChartTbl)request.getAttribute("Nursinglist");
						if(NDiabeticBean.getPatientDetailsTbl() != null) { %>
							document.getElementById("patientId").value		=	'<%=NDiabeticBean.getPatientDetailsTbl().getPatientId()%>';
			<%		    } 
						if(NDiabeticBean.getEpisodeDetailsTbl()!= null) { %>
							document.getElementById("episodeId").value		=	'<%=NDiabeticBean.getEpisodeDetailsTbl().getEpisodeId()%>';
			<%		    } 
					    if(NDiabeticBean.getEmpDetailsTblByConsultantId()!= null) {  			%>
							document.getElementById("consultantID").value		=	  '<%=NDiabeticBean.getEmpDetailsTblByConsultantId().getEmployeeId()%>';
			<%		   } 
					    if(NDiabeticBean.getMasterDepartmentTbl()!= null) { %>
							document.getElementById("deptName").value		=	  '<%=NDiabeticBean.getMasterDepartmentTbl().getDepartmentDesc()%>';
							document.getElementById("deptId").value			=	  '<%=NDiabeticBean.getMasterDepartmentTbl().getDeptId()%>';
			<%		    } 
					    if(NDiabeticBean.getMasterWardTbl()!= null) { %>
							document.getElementById("wardID").value			=	  '<%=NDiabeticBean.getMasterWardTbl().getWardId()%>';
			<%		    } 
					    if(NDiabeticBean.getLabResultTbl()!= null) { %>
							document.getElementById("labreultID").value			=	  '<%=NDiabeticBean.getLabResultTbl().getResultId()%>';
		<%		  		} 
						if(NDiabeticBean.getMasterBedTbl()!= null) { %>
							document.getElementById("bedID").value		=	  '<%=NDiabeticBean.getMasterBedTbl().getBedId()%>';
			<%		    } 																					 %>
					    document.getElementById("diabeticChartId").value		=	  '<%=NDiabeticBean.getDiabeticChartId()%>';
			<%		    if(NDiabeticBean.getCreatedDate()!=null){  %>
							 document.getElementById("createdDate1").value	=	  '<%=NDiabeticBean.getCreatedDate()%>'
			<%		    }
					     if(NDiabeticBean.getCreatedTime()!=null){	%>
							 document.getElementById("createdTime1").value	=	  '<%=timeFormatter.format(NDiabeticBean.getCreatedTime())%>';
			<%		    }
						 if(NDiabeticBean.getBloodSugar()!=null){	%>
							 document.getElementById("bloodSugar").value	=	  '<%=NDiabeticBean.getBloodSugar()%>';
			<%		    }
						 if(NDiabeticBean.getDoseGiven()!=null){	%>
							 document.getElementById("doseGiven").value	=	  '<%=NDiabeticBean.getDoseGiven()%>';
			<%		    }
						if(NDiabeticBean.getDoseOrdered()!=null){	%>
							 document.getElementById("doseOrdered").value	=	  '<%=NDiabeticBean.getDoseOrdered()%>';
			<%		    }
						 
		     	}																						 %>
			}
			
			function viewHistory(){
				var value=document.getElementById('diabeticChartId').value;
				targetWin = window.open('changeHistory.jsp?name=Diabetic Chart ID&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
			function noChars(e){
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				numcheck=/\d/;
				return numcheck.test(keychar);
			}
			
			$(document).ready(function(){
				$("#insertForm").validationEngine();
			});
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Nursing Diabetic Chart</h3>    
				</div>
			<FORM name="insertForm" id="insertForm" action="addDiabetic.do" method="post">
			 <% try {
					ArrayList bannerlist = null;
					if(request.getAttribute("Banner")!=null){
						String str = request.getAttribute("Banner").toString();
						HttpSession sess = request.getSession(false);
						if(sess.getAttribute("BannerList")!=null){
							bannerlist =(ArrayList)sess.getAttribute("BannerList");
							if(str.equalsIgnoreCase("NursingDiabeticChart")&& bannerlist.size()>0){ %>
						<%	}
						}
					}
				}catch(Exception e) {  } 
				String username = "";
				HttpSession session1=request.getSession(false);
				if(session1.getAttribute("LoginDetails")!=null) {
				   	 user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
					 username  = user.getUserName();
				 }
		    %>			
				
				
					<TABLE width="100%">
						<TBODY>							 
							<TR >
								<TD width="50%" align=right >Patient ID <span class="mandatory">*</span></TD>
								<TD ><input type="text" id="patientId"  name="patientId" class="input_field_medium validate[required]" readonly="readonly"/>
								&nbsp;<a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
												<img border="0" src="images/icon_sfs.gif" class="icon">
									  </a>
									  <INPUT name="fetch" type="submit" id="fetch" value="Fetch Details" onclick="set('fetch'); fetchValidation();"/>
								</td>
							</TR>
							<input type="hidden" id="processName" name="processName"  value="Diabetic Chart"/>
							<input type="hidden" id="createdDate1" name="createdDate1" />
							<input type="hidden"   name="diabeticChartId" id="diabeticChartId"/>
							<input type="hidden" id="createdTime1" name="createdTime1" />
							<input type="hidden" id="createdBy1" name="createdBy1" />
							<input type="hidden" id="nurseActivityID" name="nurseActivityID" />
							<input type="hidden" id="labreultID" name="labreultID" />
							<TR >
								<TD width="50%" align=right>Episode ID <span class="mandatory">*</span></TD>
								<TD ><input type="text" class="input_field_medium validate[required]" id="episodeId"  name="episodeId" readonly/>
								&nbsp;</TD>
							</TR> 
							<TR >
								<TD align=right>Nurse Name <span class="mandatory">*</span></TD>
								<TD ><input type="text" class="input_field_medium validate[required]" id="nurseName"  name="nurseName"   value=<%=username%>   readonly="readonly"/> 
								<!-- <input type="hidden" id="nurseID"  name="nurseID"/> -->  </TD>
							</TR>
							<!--<TD align=right>Consultant Name <span class="mandatory">*</span></TD>-->
								<input type="hidden" id="consultantID" name="consultantID" readonly="readonly" /> 
							<TR >
								<TD width="50%" align=right>Department <span class="mandatory">*</span></TD>
								<TD><input type="text" class="input_field_medium validate[required]" id="deptName"  name="deptName"  readonly />&nbsp;
									<input type="hidden" id="deptId" size="11" name="deptId" />
								</TD>
							</TR>
								<!-- <TD width="50%" align=right>Ward <span class="mandatory">*</span></TD>-->
								<input type="hidden" id="wardID"  name="wardID" readonly/>
							  
								<!-- <TD width="50%" align=right>Bed No. <span class="mandatory">*</span></TD>-->
								<input type="hidden" id="bedID" name="bedID" readonly />
						   
							<TR >
								<TD width="50%" align=right>Blood Sugar <span class="mandatory">*</span></TD>
								<TD width="50%" ><input type="text" class="input_field_medium validate[required]"  id="bloodSugar"  name="bloodSugar"   onkeypress=" return noChars(event)"/>&nbsp <b>mg/dl</b></TD>
							</TR>
							<TR >
								<TD width="50%" align=right>Insulin Advised <span class="mandatory">*</span></TD>
								<TD width="50%" ><select id="insulinOrdered" name="insulinOrdered" onchange="getDoseOrdered(document.insertForm.bloodSugar.value,this.value,'doseOrdered')" class="input_field_medium validate[required]">
								<option value=""> </option>
								<% if(NDiabeticBean.getInsulinOrdered()!=null){ %>
								<option value="Human insulin" <%if(NDiabeticBean.getInsulinOrdered().equalsIgnoreCase("Human insulin")){out.println("selected");}%>>Human insulin</option>
								<option value="Mixtard 30/70"<%if(NDiabeticBean.getInsulinOrdered().equalsIgnoreCase("Mixtard 30/70")){out.println("selected");}%>>Mixtard 30/70</option>
								<%}else{%>
									<option>Human insulin</option>
									<option>Mixtard 30/70</option>
								<%} %>
								</select>
								</TD>
							</tr>
							<tr >
								<TD width="50%" align=right>Dose Ordered <span class="mandatory">*</span> </TD>
								<TD width="50%" ><input type="text" class="input_field_medium validate[required]" id="doseOrdered"  name="doseOrdered"  />&nbsp <b>IU</b></td>
							</tr>
							<TR >
								<TD width="50%" align=right>Doctor Ordered <span class="mandatory">*</span></TD>
								<TD width="50%" ><select id="doctorOrdered" name="doctorOrdered" class="input_field_medium validate[required]">
								<option value=""></option>
								 <% try{
									// String did=util.getWardIdFromWardName(NDiabeticBean.getMasterWardTbl().getWardId());
									 int wardid = 0;
									 if(NDiabeticBean.getMasterWardTbl()!=null){
										 wardid = NDiabeticBean.getMasterWardTbl().getWardId();
									 }
									
									 Hashtable ht= util.getDoctorsListByWard(wardid);
									 ArrayList listOfIds =(ArrayList)ht.get("Ids");
									 int id=0; String desc="";
									 int orderid = 0;
									 if(listOfIds!=null){
									 for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(NDiabeticBean.getEmpDetailsTblByDoctorOrderedId()!=null){
											  orderid =Integer.parseInt(NDiabeticBean.getEmpDetailsTblByDoctorOrderedId().getEmployeeId().toString());
											}
											if(id==orderid){
											 %>
											<option selected="true" value="<%=id%>" ><%=desc%></optin>
										  <%} else { %>
											<option value="<%=id%>"> <%=desc%></option>
										 <% }
										} 
										} 
									}catch(Exception ex){ }
									 %>
								</SELECT> </TD>  
							</TR>
							<TR >
								<TD width="50%" align=right>Dose Given <span class="mandatory">*</span></TD>
								<TD width="50%" ><input type="text" class="input_field_medium validate[required]" id="doseGiven"  name="doseGiven" /> &nbsp <b>IU</b></TD>
							</TR>
							<TR >
								<TD width="50%" align=right>&nbsp;</TD>
								<TD width="50%" ></TD>
							</TR>
							<TR>
								<TH class=tblFooters align=right   colSpan=5>
						   <%  	if(request.getAttribute("buttonText")!=null){	
										if(request.getAttribute("buttonText").equals("update")){ %>
											
											<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
											<input type="button" value="View History" onClick="viewHistory()">
							<%			}
								 }else{%>
										<input name="add" type="submit" id="add" value="Save" onclick="set('save');" />
										<input type="reset" name="reset" id="reset" value="Reset" >
								 <% }  %>
									<input type="hidden" name="dispatch" id="dispatch"/>&nbsp;
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								</TH>
							</TR>
						</TBODY>
					</TABLE>
			</FORM>
		</div>
		</div>
	</body>
</html>