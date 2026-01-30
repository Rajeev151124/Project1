<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.LabResultTbl"%>
<%@ page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.clinical.LabDAO" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% String patID = request.getParameter("patientID");
   String epiID = request.getParameter("episodeID");
   String esrID = request.getParameter("esrId");
   LabDAO dao 		= 	new LabDAO();
   Utility util 	= 	Utility.getInstance();
   String samID 	= 	null;
   String grpID		=	null;
   String tesID		=	null;
    LabResultTbl lr	=	dao.labPrintResultSearchForCR(patID,epiID,esrID);
	if(lr != null) {
		if(lr.getLabSampleTbl() != null) {
			samID	=	lr.getLabSampleTbl().getSampleId().toString();
		} if(lr.getMasterTestgroupTbl() != null) {
			grpID	=	lr.getMasterTestgroupTbl().getTestgroupId().toString();
		} if(lr.getMasterTestTbl() != null) {
			tesID	=	lr.getMasterTestTbl().getTestId().toString();
		}
	}
	ArrayList list= dao.getPatientPrintDetailsForCR(patID,epiID,samID,grpID,tesID);%>
   <!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Lab Print Result Form ::..</title>
		<link href="css/style.css" type="text/css" rel="stylesheet">
		<link href="css/mainstyle.css" type="text/css" rel="stylesheet">
		<link href="css/generic.css" type="text/css" rel="stylesheet">
		<script>
			function print(){
				window.print();
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Result</h3>    
				</div>
			<form name="printresultForm"  method="post">
				<table width="100%">
		<%	String date1="";
			String date2="";
			String patId="";
			String patName="";
			String episodeId="";
			String labName="";
			int labId=0;
			String testGroupname="";
			int testGroupId=0;
			String testname="";
			int testId=0;
			String sampleId="";
			String paramName="";
			String uom="";
			String lLimit="";
			String uLimit="";
			String quResult="";
			byte isQualitative=0;
			String deptName="";
			String genderDesc="";
			String dob="";
			String sampleDate="";
			String authDate="";
			String refDr="";
			String consDr="";
			String epdType="";
			String bedName="";
			String wardName="";
			SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
			if(list.size()>0 ){
				Iterator it = list.iterator();
				if(it.hasNext()){
					LabResultTbl resultVO= (LabResultTbl)it.next();
					authDate=sdf1.format(resultVO.getGeneratedDate());
					if(resultVO.getPatientDetailsTbl()!=null){
						patId=resultVO.getPatientDetailsTbl().getPatientId();
						if(resultVO.getPatientDetailsTbl().getFirstName()!=null && resultVO.getPatientDetailsTbl().getLastName()!=null){
							patName=resultVO.getPatientDetailsTbl().getFirstName()+" "+resultVO.getPatientDetailsTbl().getLastName();
						}
						if(resultVO.getPatientDetailsTbl().getDob()!=null){
							dob=util.convertDatetoAge(sdf.format(resultVO.getPatientDetailsTbl().getDob()));
						}
						if(resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							genderDesc=resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}
					}
					if(resultVO.getEpisodeDetailsTbl()!=null){
						episodeId=resultVO.getEpisodeDetailsTbl().getEpisodeId();
						epdType=resultVO.getEpisodeDetailsTbl().getEpisodeType();
						if(resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
							consDr=resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
						}
						if(resultVO.getEpisodeDetailsTbl().getRefDoctor()!=null){
							refDr=resultVO.getEpisodeDetailsTbl().getRefDoctor();
						}
						
					}
					if(epdType.equalsIgnoreCase("ipd")){
						BookBedTbl book			=	new BookBedTbl();
						book					=	dao.getBookBedDetails(patId,episodeId);
						if(book!=null){
							bedName				=	book.getMasterBedTbl().getBedName();	
							wardName			=	book.getMasterWardTbl().getWardName();	
						}
					}
					/* if(resultVO.getMasterLabTbl()!=null){
						labId=resultVO.getMasterLabTbl().getLabId();
						labName=resultVO.getMasterLabTbl().getLabDesc();
						if(resultVO.getMasterLabTbl().getMasterDepartmentTbl()!=null){
							deptName=resultVO.getMasterLabTbl().getMasterDepartmentTbl().getDepartmentDesc();
						} */
					if(resultVO.getMsLaboratorySpTbl()!=null){
						labId=Integer.parseInt(resultVO.getMsLaboratorySpTbl().getLaboratorySpId());
						labName=resultVO.getMsLaboratorySpTbl().getLaboratorySpDesc();
						if(resultVO.getMsLaboratorySpTbl().get!=null){
							deptName=resultVO.getMasterLabTbl().getMasterDepartmentTbl().getDepartmentDesc();
						}
					}
					if(resultVO.getLabSampleTbl()!=null){
						sampleId=resultVO.getLabSampleTbl().getSampleId();
						sampleDate=sdf1.format(resultVO.getLabSampleTbl().getDateOfCollection());
					}
					if(resultVO.getMasterTestgroupTbl()!=null){
						testGroupname=resultVO.getMasterTestgroupTbl().getTestGroupDesc();
						testGroupId=resultVO.getMasterTestgroupTbl().getTestgroupId();
					}
					if(resultVO.getMasterTestTbl()!=null){
						testGroupname=resultVO.getMasterTestTbl().getTestDesc();
						testId=resultVO.getMasterTestTbl().getTestId();
					} 
					String auth = "Not Authorized";
					if(resultVO.isAuthorization()){
						auth	=	"Authorized";
					}
					%>
					<tr>
						<td>
							<table width="100%" border="0">
								<tr>
									<th colspan="3" align="center"><%=auth%></th>
								</tr>
								<tr>
									<th colspan="3" align="center"><font size="+1"><%=deptName%></font></th>
								</tr>
								<tr class=odd >
									<td  width=35% height="20" >Patient Name : <%=patName%> </td>
									<td width="34%"> Sex : <%=genderDesc%></td>
									<td width="31%"> Age : <%=dob%></td>
								</tr>
								<tr class=odd>
									<td  width=35% height="20">Patient ID : <%=patId%> </td>
									<td width="34%"> Sample ID : <%=sampleId%></td>
									<td width="31%"> Recieved On  :<%=sampleDate%> </td>
								</tr>
								<tr class=odd>
									<td  width=35% height="20">Refering Dr. : <%=refDr%> </td>
									<td width="34%"> Consultant Name : <%=consDr%> </td>
									<td width="31%"> Reported On : <%=authDate %> </td>
								</tr>
								<tr class=odd>
								<td width="35%">Episode Id : <%=episodeId%> </td>
								<%if(epdType.equalsIgnoreCase("ipd")){%>	
									<td  width="34%" height="20"> Ward Name. :  <%=wardName%></td>
									<td width="31%"> Bed Name. : <%=bedName%></td>
								<%}else{%>
									<td  width=34% height="20"></td>
									<td width="31%"></td>
								<%}%>	
									
								</tr>
								
								<tr>
								 <th height="20" colspan="3" align="left"> Investigation Name : <%=testGroupname%>
								</th>
								 <tr>
						   </table>
						</td>
					</tr>
					<tr>
						<td>
							<table border="0" width="100%">
								<tr>
									<th height="20" rowspan="2" align="left"> Parameter </th>
									<th rowspan="2" align="left"> Result </th>
									<th rowspan="2" align="left">Unit Of Measure </th>
									<th colspan="2" align="left"> Reference Range </th>
								</tr>
								<tr>
								  <th align="left">Lower Limit </th>
								  <th align="left">Upper Limit </th>
								</tr>
	 <%			}
			}
			ArrayList list1=list;
			if(list1.size()>0 ){
				Iterator it1 = list1.iterator();
				while(it1.hasNext()){
					LabResultTbl printForm1= (LabResultTbl)it1.next();
					if(printForm1.getMasterTestParametersTbl()!=null){
						paramName=printForm1.getMasterTestParametersTbl().getParameterLongDesc();
						lLimit=printForm1.getMasterTestParametersTbl().getLowerLimit();
						uLimit=printForm1.getMasterTestParametersTbl().getUpperLimit();
						quResult=printForm1.getResult();
						isQualitative=printForm1.getMasterTestParametersTbl().getIsQualitative();
						if(printForm1.getMasterTestParametersTbl().getMasterUomLabTbl()!=null){
							uom=printForm1.getMasterTestParametersTbl().getMasterUomLabTbl().getUomDesc();
						}
					}%>
								<tr>
									<td height="30" align="left"> <%=paramName%> </td>
								<%  if(isQualitative==1){%>
										<td align="left"> <%=quResult%></td>
								<%	}else{
										if(Integer.parseInt(quResult) < Integer.parseInt(lLimit) || Integer.parseInt(quResult) > Integer.parseInt(uLimit)){%>
											<td align="left"  style="font-weight:bold"> <%=quResult%></td>
								<%		}else {%>
											<td align="left"> <%=quResult%></td>
								<%  	}
									} %>
										<td align="left"> <%=uom%></td>
										<td align="left"><%=lLimit%></td>
										<td align="left"><%= uLimit%></td>
								</tr>
		 <%		}	%>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>	
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
		<%	} else {%>
								<tr>
									<td colspan="5">Lab Result is not Entered</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
								<tr>
									<td colspan="5">&nbsp;</td>
								</tr>
		<%	}	%>						
							</table>
						</td>
					</tr> 
				</table>
			</form>
		</div>
		</div>
	</body>
</html>