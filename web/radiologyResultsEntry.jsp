<%@ page import="org.hibernate.Session" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="com.cgsl.neura.clinical.RadiologyDAO"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<!DOCTYPE html>
<%	Utility util = Utility.getInstance();	%>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
			</style>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Radiology Result Entry ::..</title>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<script>
			<%	ArrayList list1=new ArrayList();
				RadiologyDAO rDao=new RadiologyDAO();
				String uniqueID=request.getParameter("uniqueID");
				String result=request.getParameter("result");
				String readonly="";
				String disabled="";
				String resValue="";
				boolean check = false;
				String patId="";
				String patName="";
				String episodeId="";
				String testname="";
				String testType="";
				int testId=0;
				String sampleId="";
				String resultId="";
				String comment="";
				String ackID = "";
				RadiologyPatientResultTbl radioVO = null;
				HttpSession ss=request.getSession();
				ss.setAttribute("uniqueID",uniqueID);
				//String ackID=ss.getAttribute("uniqueID").toString();
				String username="";
				HttpSession userSession=request.getSession(false);
				if(userSession.getAttribute("LoginUser")!=null){
					username=userSession.getAttribute("LoginUser").toString();
				}
				if(uniqueID!=null){
					if(result.equalsIgnoreCase("Enter Result")){
						check = true;
						list1=rDao.getPatientHeaderDetails(uniqueID);
					}
					if(result.equalsIgnoreCase("Display Result")){
						list1=rDao.getPatientResultDetails(uniqueID);
						readonly="readonly";
						disabled="disabled";
					}
					if(result.equalsIgnoreCase("Edit Result")){
						list1=rDao.getPatientResultDetails(uniqueID);
					}
					if(result.equalsIgnoreCase("Edit Entered Result")){
						list1=rDao.getPatientResultDetails(uniqueID);
					}
				} %>
				    function loadValues() {
				       <% if(list1.size()>0 ){
								    Iterator it1  = list1.iterator();
									radioVO= (RadiologyPatientResultTbl)it1.next();
									if(result.equalsIgnoreCase("Enter Result")){
										radioVO.setGeneratedBy(username);
									}
									if(radioVO.getPatientDetailsTbl()!=null){
										patId=radioVO.getPatientDetailsTbl().getPatientId();
										patName=radioVO.getPatientDetailsTbl().getFirstName()+" "+radioVO.getPatientDetailsTbl().getLastName();
									}
									if(radioVO.getEpisodeDetailsTbl()!=null){
										episodeId=radioVO.getEpisodeDetailsTbl().getEpisodeId();
									}
									if(radioVO.getPatientResultId()!=null){
										resultId=radioVO.getPatientResultId();
									}
									if(radioVO.getComments()!=null){ 
										//comment=radioVO.getComments();
										comment=radioVO.getComments().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
										var radiologyComments = "<%=comment%>";
										radiologyComments = radiologyComments.replace(/<br\/>/g, '\n'); 
										document.getElementById("comments").value = radiologyComments;	
										<%
									}
									if(radioVO.getRadiologyPatientAcknowledgementTbl()!=null&&radioVO.getRadiologyPatientAcknowledgementTbl().getPatientAcknowledgementId()!=null&&!radioVO.getRadiologyPatientAcknowledgementTbl().getPatientAcknowledgementId().equals("")){
										ackID = radioVO.getRadiologyPatientAcknowledgementTbl().getPatientAcknowledgementId();
									}if(radioVO.getTestType()!=null){
										testType = radioVO.getTestType();
									}if(radioVO.getTestName()!=null){
										testname = radioVO.getTestName();
									}if(check){
										TemplateEditorTbl tet = null;
										if(radioVO.getRadiologyPatientAcknowledgementTbl()!=null&&radioVO.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl()!=null){
											String matid = radioVO.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
											tet = (TemplateEditorTbl)util.getObject("TemplateEditorTbl","msMatServiceHeaderSpTbl.materialServiceSpId",matid,0,0l);
											if(tet!=null && tet.getEditorData()!=null){
												resValue = tet.getEditorData().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
											}
										}
									}else{
										if(radioVO.getFinalRadResult()!=null&!radioVO.getFinalRadResult().equals("")){
											resValue = radioVO.getFinalRadResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
										}
									} %>
									document.getElementById('finalRadResult').value =	"<%=resValue%>";
					 <% } %>
					}
					
					function set(target){
						$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				        document.insertForm.dispatch.value=target;
			        }
					
				$(document).ready(function() { 
					<%if(request.getAttribute("Message")!=null){
						String msg=(String)request.getAttribute("Message");%>
						alert('<%=msg%>');
					<%}
					if(request.getAttribute("saved")!=null){%>
						opener.document.getElementById("searchSample").click();
						self.close();
				  <%}%>
					loadValues();
					$('.jqte-test').jqte();
				});
			
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Test Result Entry</h3>
				</div>
				<form name="insertForm" id="insertForm" action="radiologyresultsaveaction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="100%">
						        <% if(uniqueID!=null){ %>
								    <table width="100%">
										<tr>
											<td align=right>Test Name:</td>
											<td><input type="text" readonly id="testName" size="25" value="<%=radioVO.getTestName()%>" name="testName"  /></td>  
										</tr>
										<tr>
											<td align=right>Result Enter By:</td>
											<td  ><input type="text"  id="resultEnteredBy" size="18" value="<%= radioVO.getGeneratedBy()%>" readonly name="resultEnteredBy"  /></td>  
										</tr>
									</table>
									<table id="editorTable" width="100%" >
										<tr>
											<td><textarea  class="jqte-test" cols="80" rows="50" name="finalRadResult" id="finalRadResult"></textarea></td>				
										</tr>
									</table>
									<table width="100%">
										<tr>
											<td align=right>Comments:</td>
											<td>
												<textarea   id="comments" name="comments"   style="overflow:auto" <%=readonly%>></textarea>
											</td>  
										</tr>
									</table>
									<table width="100%">
									<% 	if(result.equals("Enter Result")){%>
											<tr>
												<td align=right colSpan=2>
													<input name="save" type="submit" id="save" class="addPointerEvents" onclick="set('resultSave')" value="Save" /> 
												</td>	
											</tr>
									<%	}else if(result.equals("Edit Result")){ %>
											<tr>
												<th class=tblFooters align=right colSpan=2>
													<input name="save" type="submit" id="save" class="addPointerEvents" onclick="set('resultSave')" value="Re-Authorize" /> 
													<INPUT type="button" value="View History" onClick="viewHistory()" style="display:none;">   
												</th>	
											</tr>
									<%	}else if(result.equals("Edit Entered Result")){%>
											<tr>
												<th class=tblFooters align=right colSpan=2>
													<input name="submit" type="submit" id="submit" class="addPointerEvents" value="Update" <%=disabled%> onclick="set('updateResult')" />
													<input name="button" type="button" id="button" value="Close" onclick="window.close()" />
													<INPUT type="button" value="View History" onClick="viewHistory()" style="display:none;">
												</th>	
											</tr>
									<%	}else{%>
											<tr>
												<th class=tblFooters align=right colSpan=2>
													<input name="button" type="button" id="reset" value="Close" onclick="window.close()" />
												</th>
											</tr>
									 <%	} 
								}%>
								    </table>
								<input type="hidden" name="unique_ID" id="unique_ID" value="<%=uniqueID%>">
								<input type="hidden" readonly id="resultID" value="<%=resultId%>" name="resultID" />
								<input type="hidden" readonly id="acknowledgementID" value="<%=ackID%>" name="acknowledgementID" />
								<input type="hidden" readonly id="patientID" size="15" value="<%=patId%>" name="patientID"  /> 
								<input type="hidden" readonly id="patientName" size="30" value="<%=patName%>" name="patientName" />
								<input type="hidden" readonly id="episodeID" size="15" value="<%=episodeId%>" name="episodeID" />
								<input type="hidden" readonly id="testType" size="25" value="<%=testType%>" name="testType" />
								<input type="hidden" name="dispatch" value=""/>
					
							</td>
						</tr>	
					</table>
				</form>
			</div>
		</div>
	</body>
</html>