<%@page import="java.util.ArrayList"%>
<%@page import="java.util.HashSet"%>
<%@ page import="com.cgsl.neura.bean.LabOrganResultTbl"%>
<%ArrayList<LabOrganResultTbl> labOrganList = new ArrayList<LabOrganResultTbl>();%>
<%HashSet<String> tset = new HashSet<String>();%>
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	<script>
	    window.onload = function() {
			<%
			    String resValue="";
                if(request.getAttribute("result")!=null&&!request.getAttribute("result").toString().equals("")){
					resValue = request.getAttribute("result").toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "");
				}				
			%>
			    var resVal = "<%=resValue%>";
				document.getElementById("finalLabResult").innerHTML = resVal;
		}	
	</script>
</head>
<body>
	<div id="content">            
        <div id="wrapper1">
			<div style="" id="titletxt">
				<h3>Lab Result</h3>
			</div>
			<form  name="clinicalForm" id="clinicalForm">
			    <table  style="border:0px solid #000;" width="100%" >
					<tbody align="left">
                        <tr>
						    <td width="100%" colSpan="1">
                                <table width="100%" cellpadding="0" cellspacing="12">
								    <tr>
										<td>
										    <div name="finalLabResult" id="finalLabResult"></div>
										</td>
									</tr>
								</table>
								<% if(request.getAttribute("labOrganList") != null ) {
									labOrganList	=	(ArrayList)request.getAttribute("labOrganList");
									String organismName	=	""; 
									if(labOrganList!=null && labOrganList.size()>0){%>
										<table width="100%" cellpadding="0" cellspacing="0">
										    <tr>
											    <td width="100%" colSpan="1">
												<%	for(LabOrganResultTbl labOrganH : labOrganList) {
													    if(tset.add(labOrganH.getMasterOrganismTbl().getOrganismDesc())){
															if(organismName.equals("") || (!organismName.equals("") && !organismName.equals(labOrganH.getMasterOrganismTbl().getOrganismDesc()))){
																if(labOrganH.getMasterOrganismTbl()!=null){ %>
																	<b>Susceptibility report for : </b><%=labOrganH.getMasterOrganismTbl().getOrganismDesc()%><br/>
																<%   organismName = labOrganH.getMasterOrganismTbl().getOrganismDesc();																
																} %>
															<table border="1px" cellspacing="0" cellpadding="0" width="100%"><tr><th>Antibiotics</th><th>Susceptibility</th><th>MIC Value</th></tr>
															 <% for(LabOrganResultTbl labOrgan : labOrganList) {
																	String subOrgName = labOrgan.getMasterOrganismTbl().getOrganismDesc();
																	if(subOrgName.equalsIgnoreCase(organismName)) {
																		out.print("<tr>");
																		if(labOrgan.getMasterAntibioticsTbl()!=null){
																			out.print("<td>"+labOrgan.getMasterAntibioticsTbl().getAntibioticsDesc()+"</td>");
																		}
																		if(labOrgan.getResult()!=null){
																			String str =  "";
																			if(labOrgan.getResult().equalsIgnoreCase("S")){
																				str = "<b>Sensitive</b>";
																			}else if(labOrgan.getResult().equalsIgnoreCase("MS")){
																				str = "Moderately Sensitive";
																			}else if(labOrgan.getResult().equalsIgnoreCase("R")){
																				str="Resistant";
																			}
																			out.print("<td>"+str+"</td>");
																		}
																		if(labOrgan.getMic()!=null){
																			out.print("<td>"+labOrgan.getMic()+"</td>");
																		}
																		out.print("</tr>");
																	}
																}%>
															</table>
													<%      }
												        }
													}%>
											    </td>
											</tr>
										</table>	
										<table width="100%" cellpadding="0" cellspacing="12">
											<tr>
												<td><b>Method : Aerobic culture</b></td>
											</tr>
											<tr>
												<td>Test done by <b>BD Phoenix/Kirby Bauer disc diffusion method</b></td>
											</tr>
											<!--<tr>
												<td><b>Note:</b></td>
											</tr>
											<tr>
												<td><b>Sensitive indicates (S) : </b>Effective a lowest dilution tested</td>
											</tr>
											<tr>
												<td><b>Intermediate(I) : </b>May be effective in high dosages</td>
											</tr>
											<tr>
												<td><b>Resistant(R) : </b>Unlikely to be effective</td>
											</tr>-->
										</table>
			              <%        }
				                }   %>
					        </td>
					    </tr>
					</tbody>
				</table>
			</form>
		</div>
	</div>
</body>
