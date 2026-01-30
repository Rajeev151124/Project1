<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.OtEquipmentDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.OtShedulingTbl"%>
<%@ page import="com.cgsl.neura.administration.OTBookingStatusDAO"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="vo" class="com.cgsl.neura.bean.OtShedulingTbl" scope="page" />
<link type="text/css" rel="stylesheet" href="css/style.css"/>
<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>	
<link type="text/css" rel="stylesheet" href="css/generic.css"/>
<script>
	window.onload=function(){
	<%	OTBookingStatusDAO dao=new OTBookingStatusDAO();
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdfDate=	new SimpleDateFormat("HH:mm");
		String patName="";
		String surgeonName="";
		String anesthiticName="";
		String techName="";
		String nurseName="";
		String eqpName="";
		Date reqTime = null;
		Date estTime = null;
		try {
			if(request.getAttribute("scheduleDetails")!=null){
				vo = (OtShedulingTbl)request.getAttribute("scheduleDetails");
				if(vo.getPatientDetailsTbl().getFirstName()!=null){
					patName=vo.getPatientDetailsTbl().getFirstName();
				}
				if(vo.getPatientDetailsTbl().getLastName()!=null){
					patName=patName+" "+vo.getPatientDetailsTbl().getLastName();
				}
				if(vo.getEmpDetailsTblBySurgeonId().getFirstName()!=null){
					surgeonName=vo.getEmpDetailsTblBySurgeonId().getMasterTitleTbl().getTitleDesc()+" "+vo.getEmpDetailsTblBySurgeonId().getFirstName()+""+vo.getEmpDetailsTblBySurgeonId().getMiddleName()+" "+vo.getEmpDetailsTblBySurgeonId().getLastName();
				}
				if(vo.getEmpDetailsTblByAnesthetisticId().getFirstName()!=null){
					anesthiticName=vo.getEmpDetailsTblByAnesthetisticId().getMasterTitleTbl().getTitleDesc()+" "+vo.getEmpDetailsTblByAnesthetisticId().getFirstName()+" "+vo.getEmpDetailsTblByAnesthetisticId().getMiddleName()+" "+vo.getEmpDetailsTblByAnesthetisticId().getLastName();	
				}
				if(vo.getEmpDetailsTblByTechnicianId().getFirstName()!=null){
					techName=vo.getEmpDetailsTblByTechnicianId().getMasterTitleTbl().getTitleDesc()+" "+vo.getEmpDetailsTblByTechnicianId().getFirstName()+" "+vo.getEmpDetailsTblByTechnicianId().getLastName() ;
				}
				if(vo.getEmpDetailsTblByNurseId().getFirstName()!=null){
					nurseName=vo.getEmpDetailsTblByNurseId().getMasterTitleTbl().getTitleDesc()+" "+vo.getEmpDetailsTblByNurseId().getFirstName()+" "+vo.getEmpDetailsTblByNurseId().getLastName();
				}
				if(vo.getStartTime()!=null){
					reqTime=sdfDate.parse(vo.getStartTime());
				}
				if(vo.getEndTime()!=null){
					estTime=sdfDate.parse(vo.getEndTime());
				}
				List list=dao.getOtEqipmentList(vo.getOtShedulingId());
				if(list!=null){
					Iterator it =list.iterator();
					while(it.hasNext()){
						OtEquipmentDetailsTbl eq=(OtEquipmentDetailsTbl)it.next();
						if(eqpName.equals("")){
							eqpName=eq.getEquipmentDetailsTbl().getEquipmentDesc();
						}else{
							eqpName=eqpName+","+eq.getEquipmentDetailsTbl();
						}
					}
				}
			}			
		}catch(Exception e){e.printStackTrace();}%>
	}
	function displayStatus() {
		self.close();
	}
</script>
<body>
	<div id="content">            
        <div id="wrapper">
			<div id="titletxt" style="">
               <h3>OT Scheduling Details</h3>    
            </div>
			<form name="displayForm" >
				<table width="100%">
					<tbody>  
						<tr >
							<td align=right>OT Request Id</td>
							<%
							  if (vo != null && vo.getOtRequestDetailsTbl() != null) {
							%>
								<input type="text" name="requestId" id="requestId" readonly="readonly"  
									   value="<%=vo.getOtRequestDetailsTbl().getOtRequestId()%>"/>
							<%
							  } else {
							%>
								<input type="text" name="requestId" id="requestId" readonly="readonly" value="N/A"/>
							<%
							  }
							%>

							</td>
						</tr>
						<tr >
							<td align=right>Patient Id</td>
							<td ><input type="text" name="patientId" id="patientId" readonly="readonly"  value="<%=vo.getPatientDetailsTbl().getPatientId()%>"/>
							</td>
						</tr>
						<tr >
							<td align=right>Patient Name</td>
							<td ><input type="text" name="patientName"  id="patientName" readonly="readonly"  value="<%=patName%>"/>
							</td>
						</tr>
						<tr >
							<td align=right>Episode Id</td>
							<td ><input type="text" name="episodeId" id="episodeId" readonly="readonly"  value="<%=vo.getEpisodeDetailsTbl().getEpisodeId()%>"/>
							</td>
						</tr>
						<tr >
							<td align=right>Service Group </td>
							<td align="left" >
								<input type="text" name="serviceGroup" id="serviceGroup" readonly="readonly" value="<%=vo.getOtRequestDetailsTbl().getMasterBillHeadsTbl().getBillHeadsDesc()%>"/>
							</td>
						</tr>
						<tr >
							<td align=right>Department </td>
							<td>
								<input type="text" name="department" id="department" readonly="readonly" value="<%=vo.getMasterDepartmentTbl().getDepartmentDesc()%>"/>
							</td>
						</tr>
						<tr >
							<td align=right>Service </td>
							<td>
								<input type="text" name="service"  id="service" readonly="readonly" value="<%=vo.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>"/>
						   </td>
						</tr>
						<tr >
							<td align=right>Surgeon </td>
							<td>
								<input type="text" name="surgeonName" id="surgeonName" readonly="readonly" value="<%=surgeonName%>"/>            
							</td>
						</tr>
						<tr >
							<td width="33%" align=right>Anesthetist</td>
							<td width="67%" ><input type="text" name="anesthetist" id="anesthetist" readonly="readonly" value="<%=anesthiticName%>"/></td>
						</tr>
						<tr >
							<td width="33%" align=right>Technician </td>
							<td width="67%" >        
								<input type="text" name="technician" id="technician" readonly="readonly"  value="<%=techName%>"/>
							</td>
						</tr>
						<tr >
							<td width="33%" align=right>Nurse </td>
							<td width="67%" >        
								<input type="text" name="nurse" id="nurse" readonly="readonly"  value="<%=nurseName%>"/>
							</td>
						</tr>
						<tr >
							<td width="33%" align=right>Equipment Name </td>
							<td width="67%" >        
								<input type="text" name="equipmentName" id="equipmentName" readonly="readonly"  value="<%=eqpName%>"/>
							</td>
						</tr>
						<tr >
							<td align=right>OT Room </td>
							<td>
								<input type="text" name="activityArea" id="activityArea" readonly="readonly" value="<%=vo.getMasterActivityAreaTbl().getActivityAreaDesc()%>"/>
							</td>
						</tr>
						<tr >
							<td align=right>Scheduled Date </td>
							<td ><input type="text" name="procedureDate" id="procedureDate" readonly="readonly" value="<%=sdf.format(vo.getOperationDate())%>"/></td>
						</tr>
						<tr >
							<td align=right>Scheduled Time Slot <span class="mandatory"></span></td>
							<td><input type="text" name="procedureTime" id="procedureTime" readonly="readonly" value="<%=sdfDate.format(reqTime)+"-"+sdfDate.format(estTime)%>"/></td>
						</tr>
						
						<th class=tblFooters align=right colspan="4"> <input type="button" name="exit" value="Close" onClick="displayStatus()"/>
					</tbody>
				</table>
			</form>
		</div>
	</div>
</body>