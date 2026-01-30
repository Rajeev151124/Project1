<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList"%>	
<%@ page import="java.util.Iterator"%>	
<%@ page import="java.util.HashMap"%>	
<%  Utility util = Utility.getInstance();
	SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
%>	
<%@ page import="com.cgsl.neura.bean.NurseAssessmentFormTbl" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import=" java.text.DateFormat"%>
<jsp:useBean id="nurseAssessmentList" class="com.cgsl.neura.bean.NurseAssessmentFormTbl" scope="page" />
<jsp:useBean id="nurseAssessmentBean" class="com.cgsl.neura.bean.NurseAssessmentFormTbl" scope="page" />
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Nirvana - Nurse Assessment Form ::..</title>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target)
			{
				 document.insertForm.dispatch.value=target;
				//	alert(document.getElementById("dispatch").value);
			}
					
			function resetn()
			{
				insertForm.refresh();
				document.getElementById("episodeID").value="0";
			}
			
			function showbox(value)
			{
			//alert(value);
			 
				if(value=="Yes")
				{
					document.insertForm.rednessSkin.style.visibility="visible";
				}
				else
				{
					document.insertForm.rednessSkin.style.visibility="hidden";
				}		
			}	
			function onloadFunction()
			{
				 document.insertForm.red.style.visibility="visible";
				 document.getElementById("totscore").visiblility=false;
				 //document.getElementById('refreshtable').style.display="none";
	<%
			String bStatus		=	"";
			
			String bs 		=  (String)request.getAttribute("Save");
			if(bs != null)
			{
				
				if(bs.equalsIgnoreCase("Save"))
				{
    %>
					alert("Record Inserted Successfully");
	<%			}
				else
				{ 					 %>
					alert("Insertion Failed, Try again");
	<%			}  
			}
	%>	
	
			}	
	
			function mandatory()
			{
				
				if(document.getElementById("totalScore").value =="")
				{
					alert("Click on Calculate Score");
					document.insertForm.cal.focus();
					return false;
				}
				else
				{
					return true;
				}
			}
			function calculate()
			{
			   
				var pid=document.getElementById("patientID").value;
				if(pid=="")
			{
			 alert("Please Provide Patient ID");
			 document.getElementById("patientID").focus();
			 return false;
			}
			var j		=	0;
			var j1		=	0;
			var i2		=	0; 
			var j2		=	0;
			var i3		=	0; 
			var j3		=	0;
			var i4		=	0;
			var j4		=	0;
			var i5		=	0;
			var j5		=	0;
			var i6		=	0;
			var j6		=	0;
			var i7		=	0; 
			var j7		=	0;
			var i8		=	0;  
			var j8		=	0;
			var i9		=	0;
			var j9		=	0;
			var i10		=	0;
			var j10		=	0;
			var j11		=	0;
			var j12		=	0;	
		
			if(document.getElementById("religionNeed").checked)
			{
				
				i2= i2+1;
			}
			else
			{
				i2 = 0;
			}
			if(document.getElementById("internationalPatient").checked)
			{
				i3= i3+1;
			}
			else
			{
				i3 = 0;
			}
			if(document.getElementById("age").checked)
			{
				i4= i4+1;
			}
			else
			{
				i4 = 0;
			}
			if(document.getElementById("speechHearBarrier").checked)
			{
					i5= i5+1;
			}
			else
			{
				i5 = 0;
			}	
			if(document.getElementById("familySupport").checked)
			{
				i6= i6+1;
			}
			else
			{
				i6 = 0;
			}	
			if(document.getElementById("bowelNeed").checked)
			{
				i7= i7+1;
			}
			else
			{
				i7 = 0;
			}
			if(document.getElementById("bladderNeed").checked)
			{
				i8= i8+1;
			}
			else
			{
				i8 = 0;
			}
			if(document.getElementById("highRiskDrug").checked)
			{
				i9= i9+1;
			}
			else
			{
				i9 = 0;
			}
			if(document.getElementById("drug").checked)
			{
				i10= i10+1;
			}
			else
			{
				i10 = 0;
			}
			if(document.getElementById("bloodTransfussion").checked)
			{
				j = j+1;
			}
			else
			{
				j = 0;
			}
			if(document.getElementById("ventilatorBipap").checked)
			{
				j1= j1+1;
			}
			else
			{
				j1 = 0;
			}
			if(document.getElementById("syriangeInfusionPump").checked)
			{
					j2= j2+1;
			}
			else	
			{
				j2 = 0;
			}
			if(document.getElementById("tracheotomy").checked)
			{
				j3= j3+1;
			}
			else	
			{
				j3 = 0;
			}
			if(document.getElementById("nasalFaceMask").checked)
			{
				j4= j4+1;
			}
			else
			{
				j4 = 0;
			}
			 if(document.getElementById("diabetic").checked)
			{
				j5= j5+1;
			}
			else
			{
				j5 = 0;
			}
			  if(document.getElementById("hypertension").checked)
			{
				j6= j6+1;
			}
			else
			{
				j6 = 0;
			}
			  if(document.getElementById("cradiac").checked)
			{
				j7= j7+1;
			}
			else
			{
				j7 = 0;
			}
			  if(document.getElementById("highRiskNerology").checked)
			{
				j8= j8+1;
			}
			else
			{
				j8 = 0;
			}
			 if(document.getElementById("highRiskSurgery").checked)
			{
				j9= j9+1;
			}
			else
			{
				j9 = 0;
			}
		  if(document.getElementById("historyFall").checked)
			{
				j10= j10+1;
			}
			else
			{
				j10 = 0;
			}
			if(document.getElementById("gaintDependent").checked)
				{
					j11= j11+1;
				}
				else
				{
					j11 = 0;
				}
				 if(document.getElementById("gaintDependent").checked)
				{
					j12= j12+1;
				}
				else
				{
					j12 = 0;
				}
				var tot = i2+i3+i4+i5+i6+i7+i8+i9+i10+j+j1+j2+j3+j4+j5+j6+j7+j8+j9+j10+j11+j12;
				document.getElementById("totalScore").value=0;
				document.getElementById("totalScore").visible=true;
				document.getElementById("totalScore").value=tot;
				if(tot <= 7)
				{
					alert("Low Risk");
				}
				if((tot >=8) && (tot <=14))
				{
					alert("Medium Risk");
				}
				if((tot >= 15) && (tot <=20))
				{
					alert("High Risk");
				}
					return true;
			}

			function validateAlphaNumericCharacters(e)
			{
				var validchars='abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890';
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
				   keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				if(validchars.indexOf(keychar)==-1)
				{
				  return false;
				}
				else
				{
					return true;
				}
			}
			function validateIntegerFields(e)
			{
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}
				else if(e.which){
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				numcheck=/\d/;
				return numcheck.test(keychar);
			}
			function GetValueFromChild(myValue)
			{
				//alert(myValue);
				document.getElementById('patientID').value=myValue;
				document.getElementById('patientID').focus();
			}
			function MM_openBrWindow(theURL,winName,features) 
			{ //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function displayNurseAssessmentStatus(nurseAssessmentID)
			{
				alert(nurseAssessmentID);
			}

			function validateAlphaNumericCharacters1(e)
			{
				var validchars='abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890 ';
				var keynum;
				var keychar;
				var numcheck;
				if(window.event)
				{
					keynum=e.keyCode;
				}else if(e.which)
				{
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				if(validchars.indexOf(keychar)==-1)
				{
					return false;
				}
				else
				{
					return true;
				}
			}
			function getFetchValidation()
			{
				var patientid=document.getElementById("patientID").value;
				if(patientid=="")
				{
					alert("Please Provide Patient ID");
					document.getElementById("patientID").focus();
					return false;
				}
				return true;
			}
			function getSaveValidation()
			{
				var patientid=document.getElementById("patientID").value;
				var episodeid=document.getElementById("episodeID").value;
				var totalscore=document.getElementById("totalScore").value;
				/*var doctorname=document.getElementById("consultantID").value;
				var deptid=document.getElementById("deptID").value;
				var wardid=document.getElementById("wardID").value;
				var bedid=document.getElementById("bedID").value;
				var modeofaddmission=document.getElementById("modeID").value;
				var language=document.getElementById("languageID").value;
				var diet=document.getElementById("dietTypeID").value;*/
				if(patientid=="")
				{
					alert("Please Provide Patient ID");
					document.getElementById("patientID").focus();
					return false;
				}		
				else
					if(episodeid=="")
					{
						alert("Please Provide Episode ID");
						document.getElementById("episodeID").focus();
						return false;
					}
				else
				if(totalscore=="" || totalscore==0)
				{
					alert("Please provide Total Score");
					document.getElementById("totalScore").focus();
					return false;
				}
				if(document.getElementById("bedScore").checked==true)
				{
					if(document.getElementById("rednessSkin").value == "")
					{
						alert("Please Provide RedNessSkin Text");
						document.getElementById("rednessSkin").focus();
						return false;
					}
				}
				/*
				else
				if(doctorname=="")
				{
				alert("Please Provide Doctor ID");
				document.getElementById("consultantID").focus();
				return false;
				}
				else
				if(deptid=="")
				{
				alert("Please Provide Department ID");
				document.getElementById("deptID").focus();
				return false;
				}
				else
				if(wardid=="")
				{
				alert("Please Provide Ward ID");
				document.getElementById("wardID").focus();
				return false;
				}
				else
				if(bedid=="")
				{
				alert("Please Provide Bed ID");
				document.getElementById("bedID").focus();
				return false;
				}
				else
				if(modeofaddmission=="")
				{
				alert("Please Select Mode Of Admission");
				document.getElementById("modeID").focus();
				return false;
				}
				else
				if(language=="")
				{
				alert("Please Select Primary Language");
				document.getElementById("languageID").focus();
				return false;
				}
				else
				if(diet=="")
				{
				alert("Please Select Diet Preference");
				document.getElementById("dietTypeID").focus();
				return false;
				}

				*/
				return true;
			}
			function viewHistory()
			{
				var value=document.getElementById('nurseAssessmentID').value;
				targetWin = window.open('changeHistory.jsp?name=Nurse Assessment ID&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
			function getCalculateTaxValidation()
			{
				var patientid=document.getElementById("patientID").value;
				if(patientid=="")
				{
					alert("Please Provide Patient ID");
					return false;
				}
				return true;
			}

			function displayStatus()
			{
			<%
				if(request.getAttribute("NurseAssessmentStatus")!=null)
				{
						String status =(String)request.getAttribute("NurseAssessmentStatus");
						
			%>		
				displayStatusMessage('<%=status%>')
		 <% 	}   %>
				document.insertForm.rednessSkin.style.visibility="hidden";	
			} 
			function displayStatusMessage(status)
			{   
				alert(status); 
			}
		
			function loadValues() {
					 document.insertForm.rednessSkin.style.visibility="hidden";	
				<%  DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");    
					if(request.getAttribute("nurseassessform")!=null) 
					{
						nurseAssessmentBean =(NurseAssessmentFormTbl)request.getAttribute("nurseassessform");
						
					}
					String userId = "";
					HttpSession session1=request.getSession(false);
					if(session1.getAttribute("LoginUser")!=null)
						userId = session1.getAttribute("LoginUser").toString();
					String userdesc= userId;     //util.getUserDescFromUserID(userId); 
					if(nurseAssessmentBean.getPatientDetailsTbl()!=null) {  %>
							$("#patientID").val('<%=nurseAssessmentBean.getPatientDetailsTbl().getPatientId()%>') ;	
			   <%		} if(nurseAssessmentBean.getEpisodeDetailsTbl()!=null) {    %>
							$("#episodeID").val('<%=nurseAssessmentBean.getEpisodeDetailsTbl().getEpisodeId()%>') ;	
				<%	   }if(nurseAssessmentBean.getEmpDetailsTblByConsultantId()!=null) {    %>
							$("#consultantID").val('<%=nurseAssessmentBean.getEmpDetailsTblByConsultantId().getEmployeeId()%>') ;	
				<%	   } if(nurseAssessmentBean.getMasterDepartmentTbl()!=null) { 	%>
							$("#dept").val('<%=nurseAssessmentBean.getMasterDepartmentTbl().getDepartmentDesc()%>') ;	
							$("#deptID").val('<%=nurseAssessmentBean.getMasterDepartmentTbl().getDeptId()%>') ;	
				<%	   } if(nurseAssessmentBean.getMasterWardTbl()!=null) {    %>
							$("#wardID").val('<%=nurseAssessmentBean.getMasterWardTbl().getWardId()%>') ;	
				<%	   } if(nurseAssessmentBean.getMasterBedTbl()!=null) {    %>
							$("#bedID").val('<%=nurseAssessmentBean.getMasterBedTbl().getBedId()%>') ;	
				<%	   } if(nurseAssessmentBean.getTotalScore()!=null) {    %>
							$("#totalScore").val('<%=nurseAssessmentBean.getTotalScore()%>') ;	
				<%	   } if(nurseAssessmentBean.getPatientDetailsTbl()!=null) {    %>
							$("#nurseID").val('<%=userdesc%>') ;	
				<%	   }  if(nurseAssessmentBean.getCreatedTime()!=null) {    %>
							$("#createdTime").val('<%=timeFormatter.format(nurseAssessmentBean.getCreatedTime())%>') ;	
				<%	   } if(nurseAssessmentBean.getNurseAssessmentId()!=null) {    %>
							$("#nurseAssessmentID").val('<%=nurseAssessmentBean. getNurseAssessmentId()%>') ;	
				<%	   } if(nurseAssessmentBean.getCreatedDate()!=null) {    %>
							$("#createdDate").val('<%=sdf.format(nurseAssessmentBean.getCreatedDate())%>') ;	
				<%	   } if(nurseAssessmentBean.getCreatedDate()!=null) {    %>
							$("#createdBy").val('<%=nurseAssessmentBean.getCreatedDate()%>') ;	
				<%	   } if(nurseAssessmentBean.getCreatedDate()!=null) {    %>
							$("#createdBy").val('<%=userdesc%>') ;	
				<%	   } 	%>
			} 
	
			$(document).ready(function(){
				$('#insertForm').validationEngine();
				<%	if(request.getAttribute("NurseAssessmentStatus") != null) {
						String status 	=	(String) request.getAttribute("NurseAssessmentStatus");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Nurse Assessment', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
					loadValues();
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
					<h3>Nurse Assessment</h3>    
				</div>
	<center>
<table width="100%" border="0">
	<FORM name="insertForm"  action="addNurseAssessmentFormPage.do" method="post" >
	
<%
	 if(request.getAttribute("nurseassessform")!=null)
	 {
		nurseAssessmentBean =(NurseAssessmentFormTbl)request.getAttribute("nurseassessform");
		
	 }
	 %>
  <tr>
	<td colspan="2"> 
<TABLE width="100%" height="266">
  <TBODY>
  
		<TR align="">
			<td colspan=2>
				<table width="100%">
			<tr>
				<td>
	<%
		   try {
					ArrayList bannerlist = null;
					if(request.getAttribute("Banner")!=null){
					String str = request.getAttribute("Banner").toString();
					javax.servlet.http.HttpSession sess = request.getSession(false);
					if(sess.getAttribute("BannerList")!=null){
					bannerlist =(ArrayList)sess.getAttribute("BannerList");
				if(str.equalsIgnoreCase("NursingDiabeticChart")&& bannerlist.size()>0){ 
						
	%>
			
						
				
		<%	}}}
		}catch(Exception e) {  } %>
				</td>
			</tr>
				</table>
			</td>
		</TR>
		<TR>
			<TD width="50%" height="25" align=right >Patient ID <span class="mandatory">*</span></TD>
			
			<TD><input type="text" id="patientID" maxlength="14" size="20" name="patientID"  onkeypress=" return validateAlphaNumericCharacters(event)"/>
			
			 <%
			if(request.getAttribute("buttonText")==null){
			%>
			
			&nbsp;
				<a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
					<img border="0" src="images/icon_sfs.gif" class="icon">
				</a>
			
			&nbsp;<INPUT type="submit" id="fetch" name="fetch"  value="Fetch Details" onclick="set('fetch');return getFetchValidation();" /></td>
	<%	    }  %>	
		</TR>	
	
	<input type="hidden" id="nurseAssessmentID" size="14" name="nurseAssessmentID"  />
	<input type="hidden" id="checkTime" size="14" name="checkTime" />
   <input type="hidden" id="processName" size="14" name="processName"  value="Nurse Assessment Form"/>
	<input type="hidden" id="createdDate" size="14" name="createdDate1" />
	 <input type="hidden" id="bedDate" size="14" name="bedDate" />
	
	<input type="hidden" id="createdTime" size="14" name="createdTime1"  />
	<input type="hidden" id="nurseActivityId" size="14" name="nurseActivityId" />
	<input type="hidden" id="createdBy" name="createdBy1"  />
   
     
	<TR>
		<TD width="50%" height="22" align=right>Episode  ID <span class="mandatory">*</span></TD>
		<TD><input type="text"  id="episodeID" maxlength="14" size="20" name="episodeID" Readonly="true" "/>
		&nbsp;
		</TD>
	</TR>   
    <TR>
		<TD height="23" align=right>Nurse <span class="mandatory"></span></TD>
		<TD ><input type="text" id="nurseID" size="20" name="nurseID" Readonly="true" />   </TD>
	</TR>
   	<!--<TR>
	<TD align=right>Consultant <span class="mandatory">*</span></TD>-->
   <input type="hidden" id="consultantID" size="14" name="consultantID" Readonly="true" />  
	<!--</TR>-->
   	 <TR>
		<TD width="50%" height="22" align=right>Department <span class="mandatory"></span></TD>
		<TD>
		<input type="text" id="dept" size="20" name="dept" Readonly="true" />
			<input type="hidden" id="deptID" size="20" name="deptID" Readonly="true" />
			&nbsp;
		</TD>
	</TR>
	 <!-- <TR>
 <TD width="50%" align=right>Ward <span class="mandatory">*</span></TD>-->
	<input type="hidden" id="wardID" size="14" name="wardID" Readonly="true" />
	&nbsp;
	<!--</TR>-->
      
	<!--<TR>   
	<TD width="50%" align=right>Bed No. <span class="mandatory">*</span></TD>-->
	<input type="hidden" id="bedID" size="14" name="bedID" Readonly="true" />
	&nbsp;
	<!--</TR>-->   
    <TR>
	<TD width="50%" height="26" align=right>Mode Of Admission </TD> 
	 <TD >
	  <select id="modeID" name="modeID">
		<option value=""></option>
		 <% 			try{
						Hashtable ht		= 	util.getModeList();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int deptId 			= 	0;	
						if(nurseAssessmentBean. getMasterModeAdmissionTbl()!= null) {
							deptId			=	nurseAssessmentBean . getMasterModeAdmissionTbl().getModeId(); 
						}										
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();
								if(deptId == id) {  %>
									<option value="<%=id%>" selected="selected"> <%=desc%></option>
		<%						} else {  %>
									<option value="<%=id%>" > <%=desc%></option>
		<%						}
							} 
						}
					} catch (Exception e) {
						e.printStackTrace();
					}	%>
		</select></TD>
	</TR>   

   <TR>
	<TD height="26" align=right>Primary Language</TD> 
	<TD ><select id="languageID" name="languageID">
		 <option value=""></option>
  <% 			try{
						Hashtable ht		=  (Hashtable) application.getAttribute("languageList");
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int deptId 			= 	0;	
						if(nurseAssessmentBean.getMasterLanguageTbl()!= null) {
							deptId			=	nurseAssessmentBean . getMasterLanguageTbl().getLanguageId(); 
						}										
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();
								if(deptId == id) {  %>
									<option value="<%=id%>" selected="selected"> <%=desc%></option>
		<%						} else {  %>
									<option value="<%=id%>" > <%=desc%></option>
		<%						}
							} 
						}
					} catch (Exception e) {
						e.printStackTrace();
					}	%>
  
	</select></TD>
	</TR>  
<TR>
	<TD height="23" align=right>Culture / Religion Needs </TD>

	<TD >
	<% if(nurseAssessmentBean.getIsReligionNeed()==true) { %>
	<input name="religionNeed" type="radio"  id="culture" value="Yes" checked="checked" />
	  <% } else { %>
	  <input name="religionNeed" type="radio" id="culture" value="Yes" />
	   <% } %>
	  Yes&nbsp;&nbsp;
     <% if(nurseAssessmentBean.getIsReligionNeed() ==false) { %>
	  <input name="religionNeed" type="radio" id="religionNeed" value="No" checked="checked" />
	    <% } else { %>
	    <input name="religionNeed"  id="religionNeed" type="radio" value="No" /> 
	    <% } %> 
	  No
	  &nbsp;</TD>
	</TR> 
	 <TR>
	<TD width="50%" height="24" align=right>International Patient </TD>
	<TD width="50%" >
	<% if(nurseAssessmentBean.getIsInternationalPatient()==true) { %>
	<input name="internationalPatient" type="radio"   id="internationalPatient"  value="Yes" checked />
	  <% } else { %>
	  <input name="internationalPatient"   id="internationalPatient" type="radio" value="Yes" />
	  <% } %> 
	  Yes&nbsp;&nbsp;
	  <% if(nurseAssessmentBean.getIsInternationalPatient()==false) { %>
	  <input name="internationalPatient"   id="internationalPatient" type="radio" value="No" checked="checked" />
	  <% } else { %>
	  <input name="internationalPatient"  id="internationalPatient"  type="radio" value="No" />
	    <% } %> 
	  No
	  &nbsp;</TD>
	</TR>
   
	 <TR>
		<TD width="50%" height="24" align=right>Diet Preference </TD>
		<TD >
			  <select id="dietTypeID" name="dietTypeID">
				<option value=""></option>
			 <% 			try{
						Hashtable ht		= 	util.getDietPreference();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int deptId 			= 	0;		
						if(nurseAssessmentBean. getMasterDietPreferenceTbl() != null) {
							deptId			=	nurseAssessmentBean .getMasterDietPreferenceTbl().getDietPreferenceId(); 
						}									
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();
								if(deptId == id) {  %>
									<option value="<%=id%>" selected="selected"> <%=desc%></option>
		<%						} else {  %>
									<option value="<%=id%>" > <%=desc%></option>
		<%						}
							} 
						}
					} catch (Exception e) {
						e.printStackTrace();
					}	%>
			  </select>
		</TD>
			</TBODY>
		</TABLE>
		</td>
	</tr>
  <tr>
	<td width="50%" align="left"><table width="100%">
	  <tbody>
		<tr align="left">
		  <th height="27" colspan="2" align="center">High Risk Management</th>
		</tr>
		<tr>
		  <td width="40%" align=right>Age ( &lt;16 or &gt;65 )</td>
		  <td width="60%" ><% if("nurseAssessmentBean.isAge()==true".equalsIgnoreCase("")) { %>
			  <input name="age1" id="age" type="radio" value="Yes" checked/>
			  <% } else { %>
			  <input name="age1" id="age" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(!"nurseAssessmentBean.isAge()==false".equalsIgnoreCase("")) { %>
			<input name="age1"  id="age" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="age1"  id="age" type="radio" value="No"/>
			<% } %>
			No 
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" align=right>Speech Hear Barrier </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsSpeechHearBarrier()==true) { %>
			  <input name="speechHearBarrier"  id="speechHearBarrier" type="radio" value="Yes" checked />
			  <% } else { %>
			  <input name="speechHearBarrier" id="speechHearBarrier" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsSpeechHearBarrier()==false) { %>
			<input name="speechHearBarrier"  id="speechHearBarrier" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="speechHearBarrier"   id="speechHearBarrier" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" align=right>Family Support </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsFamilySupport()==true) { %>
		  <input name="familySupport" type="radio"  id="familySupport" value="Yes" checked />
			<% } else { %>
			  <input name="familySupport"  id="familySupport" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsFamilySupport()==false) { %>
			<input name="familySupport"    id="familySupport" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="familySupport"   id="familySupport"  type="radio" value="No" />
			<% } %>
			No
			&nbsp;
			</td>
		</tr>
		<tr>
		  <td width="40%" align=right>Bowel Need </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsBowelNeed()==true) { %>
			  <input name="bowelNeed"   id="bowelNeed" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="bowelNeed"   id="bowelNeed" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsBowelNeed()==false) { %>
			<input name="bowelNeed"   id="bowelNeed" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="bowelNeed"   id="bowelNeed" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" align=right>Bladder Need </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsBladderNeed()==true) { %>
			  <input name="bladderNeed"   id="bowelNeed" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="bladderNeed"  id="bowelNeed" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsBladderNeed()==false) { %>
			<input name="bladderNeed"   id="bladderNeed" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="bladderNeed"  id="bladderNeed"  type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr align="left">
		  <th height="27" colspan="2" align="center">Medication</th>
		</tr>
		<tr>
		  <td width="40%" align=right>High Risk Drug </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsHighRiskDrug()==true) { %>
			  <input name="highRiskDrug"  id="highRiskDrug" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="highRiskDrug"  id="highRiskDrug" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsHighRiskDrug()==false) { %>
			<input name="highRiskDrug"  id="highRiskDrug" type="radio" value="No" checked="checked"/>
			<%} else {%>
			<input name="highRiskDrug"   id="highRiskDrug" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" align=right>Drug (&gt;8) </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsDrug()==true) { %>
			  <input name="drug"  id="drug" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="drug"   id="drug" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsDrug()==false) { %>
			<input name="drug" type="radio"  id="drug" value="No" checked="checked" />
			<%} else {%>
			<input name="drug" type="radio"  id="drug" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" align=right>Blood Transfusion </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsBloodTransfusion()==true) { %>
			  <input name="bloodTransfussion"   id="bloodTransfussion" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="bloodTransfussion"   id="bloodTransfussion" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsBloodTransfusion()==false) { %>
			<input name="bloodTransfussion"   id="bloodTransfussion" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="bloodTransfussion"   id="bloodTransfussion"  type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" height="60" align=right></td>
		  <td width="60%" ></td>
		</tr>
		<tr>
		  <td width="43%" align=right></td>
		  <td width="57%" ></td>
		</tr>
		<tr align="left">
		  <th height="27" colspan="2" align="center">Equipment</th>
		</tr>
		<tr>
		  <td width="40%" align=right>Ventilator / Bipap </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsVentilatorBipap()==true) { %>
			  <input name="ventilatorBipap"   id="ventilatorBipap" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="ventilatorBipap"    id="ventilatorBipap" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsVentilatorBipap()==false) { %>
			<input name="ventilatorBipap"    id="ventilatorBipap" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="ventilatorBipap"    id="ventilatorBipap" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" height="48" align=right>Syringe / Infusion Pump </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsSyriangeInfusionPump()==true) { %>
			  <input name="syriangeInfusionPump"  id="syriangeInfusionPump"  type="radio" value="Yes" checked />
			  <%} else {%>			 
			  <input name="syriangeInfusionPump"   id="syriangeInfusionPump" type="radio" value="Yes" />
			   <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsSyriangeInfusionPump()==false) { %>
			<input name="syriangeInfusionPump"    id="syriangeInfusionPump" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="syriangeInfusionPump"    id="syriangeInfusionPump"  type="radio" value="No"  />
			<% } %>
			No
			&nbsp;</td>
		</tr>
	  </tbody>
	</table></td>
	<td width="50%" align="right"><table width="100%">
	  <tbody>
     
		<tr align="left">
		  <th height="27" colspan="2" align="center">High Risk Disease</th>
		</tr>
		<tr>
		   <td width="40%" align=right>Diabetes </td>
		 <td width="60%" >  <% if(nurseAssessmentBean.getIsNasalFaceMask()==true) { %>
		  <input name="diabetic"  id="diabetic" type="radio" value="Yes" checked />
		  <%} else {%>
         
		 <input name="diabetic" id="diabetic" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsNasalFaceMask()==false) { %>
			<input name="diabetic" id="diabetic" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="diabetic"  id="diabetic" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%"  align=right>Hypertension </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsHypertension()==true) { %>
			  <input name="hypertension"  id="hypertension" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="hypertension"  id="hypertension" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsHypertension()==false) { %>
			<input name="hypertension"  id="hypertension" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="hypertension"  id="hypertension" type="radio" value="No"  />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td align=right width="40%">Cardiac <span class="mandatory"></span></td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsCradiac()==true) { %>
			  <input name="cradiac" type="radio"  id="cradiac" value="Yes" checked />
			  <%} else {%>
			  <input name="cradiac" type="radio" id="cradiac" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsCradiac()==false) { %>
			<input name="cradiac" type="radio"  id="cradiac" value="No" checked="checked" />
			<%} else {%>
			<input name="cradiac" type="radio"  id="cradiac" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" align=right>Neurology </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsHighRiskNerology()==true) { %>
			  <input name="highRiskNerology"  id="highRiskNerology" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="highRiskNerology"  id="highRiskNerology" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsHighRiskNerology()==false) { %>
			<input name="highRiskNerology"  id="highRiskNerology" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="highRiskNerology"  id="highRiskNerology" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%"  align=right><strong>High Risk Surgery </strong></td>
		  <td width="60%"><% if(nurseAssessmentBean.getIsHighRiskSurgery()==true) { %>
			  <input name="highRiskSurgery"  id="highRiskSurgery" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="highRiskSurgery"  id="highRiskSurgery"  type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsHighRiskSurgery()==false) { %>
			<input name="highRiskSurgery"   id="highRiskSurgery" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="highRiskSurgery"   id="highRiskSurgery" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr align="left">
		  <th height="27" colspan="2" align="center">Fall Risk</th>
		</tr>
		<tr>
		  <td width="40%" align=right>History Of Fall ( 1 yr ) </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsHistoryFall()==true) { %>
			  <input name="historyFall"   id="historyFall" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="historyFall"    id="historyFall" type="radio" value="Yes"  />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsHistoryFall()==false) { %>
			<input name="historyFall"   id="historyFall" type="radio" value="No" checked="checked"/>
			<%} else {%>
			<input name="historyFall"   id="historyFall" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" align=right>Gait Dependent </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsGaintDependent()==true) { %>
			  <input name="gaintDependent"  id="gaintDependent" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="gaintDependent"  id="gaintDependent" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsGaintDependent()==false) { %>
			<input name="gaintDependent"  id="gaintDependent" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="gaintDependent"  id="gaintDependent"  type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" align=right>Mental Status Disoriented </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsMentalStatusDisoriented()==true) { %>
			  <input name="mentalStatusDisoriented"   id="mentalStatusDisoriented" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="mentalStatusDisoriented"  id="mentalStatusDisoriented" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsMentalStatusDisoriented()==false) { %>
			<input name="mentalStatusDisoriented"  id="mentalStatusDisoriented" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="mentalStatusDisoriented"  id="mentalStatusDisoriented" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		 <TR>
	   <TD width="40%" height="60" align=right><strong>BEDSORE / REDNESS</strong> </td>
 <TD width="56%" >
	 
			<% if(nurseAssessmentBean.getIsBedScore()==true) { %>
		<input name="bedScore" type="radio" id="bedScore" value="Yes" checked onclick="showbox(this.value);" />
		 <%} else {%>
		<input name="bedScore" id="bedScore" type="radio" value="Yes"  onclick="showbox(this.value);"/> 
		 <% } %>
	  Yes&nbsp;&nbsp;
	   <% if(nurseAssessmentBean.getIsBedScore()==false) { %>
	  <input name="bedScore" id="bedScore" type="radio" value="No" checked onclick="showbox(this.value);" />
	  <%} else {%>
	   <input name="bedScore" id="bedScore" type="radio" value="No" onclick="showbox(this.value);" />
		<% } %>	  
	  No
	  &nbsp;<!--<input type="textArea" rows="2" cols="2" id="rednessSkin" size="11" name="rednessSkin" />-->
	  <textarea style="border: outset;overflow:auto;"  cols="12" rows="2" maxlength="40" name="rednessSkin1" id="rednessSkin"></textarea></tr>
	  
		 <tr align="left">
		  <th height="27" colspan="2" align="center">Airway</th>
		</tr>
		<tr>
		  <td width="40%" align=right>Tracheotomy / ET </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsTracheotomy()==true) { %>
			  <input name="tracheotomy"   id="tracheotomy"  type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="tracheotomy"  id="tracheotomy" type="radio" value="Yes" />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsTracheotomy()==false) { %>
			<input name="tracheotomy"   id="tracheotomy" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="tracheotomy"   id="tracheotomy" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
		<tr>
		  <td width="40%" height="48" align=right>Nasal / Face Mask </td>
		  <td width="60%" ><% if(nurseAssessmentBean.getIsNasalFaceMask()==true) { %>
			  <input name="nasalFaceMask"   id="nasalFaceMask" type="radio" value="Yes" checked />
			  <%} else {%>
			  <input name="nasalFaceMask"   id="nasalFaceMask" type="radio" value="Yes"  />
			  <% } %>
			Yes&nbsp;&nbsp;
			<% if(nurseAssessmentBean.getIsNasalFaceMask()==false) { %>
			<input name="nasalFaceMask"   id="nasalFaceMask" type="radio" value="No" checked="checked" />
			<%} else {%>
			<input name="nasalFaceMask"   id="nasalFaceMask" type="radio" value="No" />
			<% } %>
			No
			&nbsp;</td>
		</tr>
	  </tbody>
	</table></td>
  </tr>
  
 <TR>
	<TD width="50%" height="32" align=right >TOTAL SCORE <span class="mandatory">*</span>
	<input type="text" class="textfield" id="totalScore" size="4" name="totalScore1" Readonly="true" />
	&nbsp;<input type="button" name="cal" id="cal" value="Calculate" onclick="return calculate();"/></td>
	<td>	  </TD>
  </TR>
  <tr>
	<td height="7" colspan="2"> 
	<TABLE width="100%">
  <TBODY>
  <TR align="left">	</tr>
	</TBODY></TABLE>	</td>
  </tr>
  <tr>
	<td colspan="2"> 
<TABLE width="100%">
  <TBODY>
  
<TR>
	<TH class=tblFooters align=right 
	  colSpan=5>
	   
	   <%
			if(request.getAttribute("buttonText")!=null){	
				if(request.getAttribute("buttonText").equals("update")){%>		
				<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
				<INPUT type="button" value="View History" onClick="viewHistory()" />
		<%	}}
			else{%>	 
				<INPUT name="add" type="submit" id="add" value="Save" onclick="set('save');return getSaveValidation();">		 
				<INPUT name="reset" type="reset" id="reset" value="Reset"/> 
		<%  }  %>
			<input type="hidden" name="dispatch" id="dispatch"/>
			<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />		</TH>
</TR>
	</TBODY></TABLE></td>
  </tr>
</table>
</form>
	</div>
		</div>
</body>
</html>
