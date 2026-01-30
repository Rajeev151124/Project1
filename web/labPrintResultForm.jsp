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
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.ParametersValueTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
   Date printDateTime	=	new Date();
   String patID = request.getParameter("patientID");
   String epiID = request.getParameter("episodeID");
   String samID = request.getParameter("sampleID");
   String grpID = request.getParameter("testgrpID");
   String tesID = request.getParameter("testID");
  int age		=	0;
  Date patient_dob = null;
  String resultidre ="";
  String gender ="";
   if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
		String  ageArray[]		= 	request.getParameter("age").split(",");
		age 					=	Integer.parseInt(ageArray[0].toString());
	}
	
   if(request.getParameter("patientDOB")!=null && !request.getParameter("patientDOB").equals("")){
      
	   patient_dob                                 =   sdf.parse(request.getParameter("patientDOB"));
   }
	if(request.getParameter("gender")!=null){
		gender 					= request.getParameter("gender");
	}
	if(request.getParameter("resultid")!=null){
		resultidre 					= request.getParameter("resultid");
	}
   LabDAO dao = new LabDAO();
   dao.updateServiceConfirmation(samID);
   ArrayList list= dao.getPatientPrintDetails(patID,epiID,samID,grpID,tesID,resultidre,age,gender,patient_dob);
   %>
 
<html>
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
			function createThumbNailForPhoto(imag){
				//imag = 'data:image/png;base64,'+imag;
				//doctorSign.setAttribute("src", imag);
				
				imag = 'data:image/png;base64,'+imag;
				var divTag = document.createElement('div');												
				divTag.setAttribute("id", "imgThumb");
				divTag.setAttribute("name", "imgThumb");
				divTag.setAttribute("style", "border: 3px solid #CCCCCC;display:table;padding:4px;");
				var imgTag = document.createElement('img');
				imgTag.setAttribute("src", imag);
				imgTag.setAttribute("id", "img");
				imgTag.setAttribute("width", "104");
				imgTag.setAttribute("height", "127");
				divTag.appendChild(imgTag);
				imagePath.appendChild(divTag);
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Print Form</h3>    
				</div>
			<form name="printresultForm"  method="post">
				<table width=100%>
				
				<%		 	int i = 1;
					int ii=0; %>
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
			String uom="--";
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
			String sampleTimeCollection="";
			byte[] docSign=null;
			String authTime="";
			SimpleDateFormat sdf1		=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf2		=	new SimpleDateFormat("hh:mm");
			if(list.size()>0 ){
				Iterator it = list.iterator();
				if(it.hasNext()){
					LabResultTbl resultVO= (LabResultTbl)it.next();
					authDate=sdf1.format(resultVO.getGeneratedDate());
					authTime=sdf2.format(resultVO.getGeneratedDate());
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
					if(resultVO.getEpisodeDetailsTbl()!=null && resultVO.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl()!=null){
						
						docSign=Base64.encodeBase64(resultVO.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl().getDigitalSignature());
                    %>
						
			<%		}
					
					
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
							//wardName			=	book.getMasterWardTbl().getWardName();	
						}
					}
					if(resultVO.getLabTestTbl() != null && resultVO.getLabTestTbl().getMasterDepartmentTbl() !=null && resultVO.getLabTestTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null){
							deptName=resultVO.getLabTestTbl().getMasterDepartmentTbl().getDepartmentDesc();
					    }
					if(resultVO.getLabSampleTbl()!=null){
						sampleId=resultVO.getLabSampleTbl().getSampleId();
						sampleDate=sdf1.format(resultVO.getLabSampleTbl().getDateOfCollection());
						sampleTimeCollection=sdf2.format(resultVO.getLabSampleTbl().getTimeOfCollection());
					}
				   if(resultVO.getMasterTestgroupTbl()!=null){
						testGroupname=resultVO.getMasterTestgroupTbl().getTestGroupDesc();
						testGroupId=resultVO.getMasterTestgroupTbl().getTestgroupId();
					} 
					if(resultVO.getMasterTestTbl()!=null){
						testGroupname=resultVO.getMasterTestTbl().getTestDesc();
						testId=resultVO.getMasterTestTbl().getTestId();
					}
		  %>
					<tr>
						<td>
							<table width="100%" border="0">
								<tr>
									<th colspan="3" align="center"><font size="+1">Department of <%=deptName%></font></th>
								</tr>
								<tr class=odd >
									<td  width=35% height="20" >Patient Name : <%=patName%> </td>
									<td width="34%"> Sex : <%=genderDesc%></td>
									<!--<td width="35%">Sample collection : <%=sampleDate%>   <%=sampleTimeCollection%> </td>-->
									<td width="35%">Recieved On : <%=sampleDate%>   <%=sampleTimeCollection%> </td>
								</tr>
								<tr class=odd>
								   	<td  width=35% height="20">Patient ID : <%=patId%> </td>
									<td width="31%"> Age : <%=dob%></td>
									<td width="31%"> Reported On : <%=authDate %>   <%=authTime%></td>
								</tr>
								<tr class=odd>
								    <td width="34%"> Sample ID : <%=sampleId%></td>
									<td  width=35% height="20">Refering Dr. : <%=refDr%> </td>
									<td width="31%"> Printed On : <%=sdf1.format(printDateTime)%> <%=sdf2.format(printDateTime)%></td>
								</tr>
								<tr class=odd>
								<td width="34%"> Consultant Name : <%=consDr%> </td>
								<td width="35%">Episode Id : <%=episodeId%> </td>
								<%if(epdType.equalsIgnoreCase("ipd")){%>	
									<td  width="34%" height="20"> Ward Name. :  <%=wardName%></td>
									<td width="31%"> Bed Name. : <%=bedName%></td>
								<%}else{%>
									<td  width=34% height="20"></td>
									<td width="31%"></td>
								<%}%>	
									
								<!--</tr>
								<tr>
								 <th height="20" colspan="3" align="left"> Investigation Name : <%=testGroupname%>
								</th>
								 <tr>-->
						   </table>
						</td>
					</tr>
					<tr>
						<td>
							<table border="0" width="100%">
								<tr>
									<!--<th height="20" rowspan="2" align="left"> Parameter </th>-->
									<th height="20" rowspan="2" align="left">Test Name</th>
									<th rowspan="2" align="left"> Result </th>
									<th rowspan="2" align="left">Unit Of Measure </th>
									<th>
										<tr>
										    <th>
												<table width="200">
													<tr>Range</tr>
														<tr>
															<th>Prefix</th>
																<th>Oper</th>
																<th>Value1</th>
																<th>Oper</th>
																<th>Value2</th>
														</tr>
												</table>
											</th>
									  </tr>
								 </th>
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
						if(printForm1.getResult()!=null){
							quResult=printForm1.getResult();
						}
	
						//quResult=printForm1.getMasterTestParametersTbl().getQualitativeResult();
						//isQualitative=printForm1.getMasterTestParametersTbl().getIsQualitative();
						if(printForm1.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
							uom=printForm1.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
						}
					}
					
					%>
								<tr>
									<!--<td height="30" align="left"> <%=paramName%> </td>-->
									<td height="30" align="left"> <%=testGroupname%> </td>
									<td>
		                                <%if(printForm1.isQualitative()){ %>
											<lable id="result<%=ii%>" name="result<%=ii%>"  value="" ><%=quResult%></lable>
										<%}else{%>
											<lable id="result<%=ii%>" name="result<%=ii%>"  value="" ><%=quResult%></lable>
								        <%}%>
									</td>	
									<td align="left"><%=uom%></td>
										<%if(printForm1.isQualitative()){%>
											<td align="center">--</td>
										<%}else{%>
											<td>
												<table>
													<% 
														ArrayList<ParametersValueTbl> finalParamList	= 	printForm1.getParamValuesList();
														Iterator finalItr =	finalParamList.iterator();
														int z=0;
														while (finalItr.hasNext()) {
															ParametersValueTbl paramObj = (ParametersValueTbl) finalItr.next();%>
															<tr>
																<td><lable id="prefix<%=z%>" name="prefix<%=z%>"  value="" ><%=paramObj.getPrefix()%></lable></td>
																<td><lable id="oper1<%=z%>"  name="oper1<%=z%>"   value="" ><%=paramObj.getOperator3()%></lable></td>
																<td><lable id="value1<%=z%>" name="value1<%=z%>"  value="" ><%=paramObj.getValue1()%></lable></td>
																<td><lable id="oper2<%=z%>"  name="oper2<%=z%>"   value="" ><%=paramObj.getOperator4()%></lable></td>
																<td><lable id="value2<%=z%>" name="value2<%=z%>"  value="" ><%=paramObj.getValue2()%></lable></td>
															</tr>
															<%z=z+1;}%>
												</table>
											</td>
										      <%} %>
							    </tr>
		              <%}  
			}%>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>	
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
									<td>&nbsp;</td>
								</tr>
								<tr>
									<td align="left"> Comments :  </td>
									<td></td>
									<td></td>
									<td></td>
									<td> Signature: </td>
									<td width="25%" ><div  id="imagePath" name="imagePath" align="center"></td>	
								</tr>
								<script>
							<%if(docSign!=null){%>	
								createThumbNailForPhoto('<%=new String(docSign)%>')
							<%}%></script>
							</table>
						</td>
					</tr> 
				</table>
			</form>
		</div>
		</div>
	</body>
</html>