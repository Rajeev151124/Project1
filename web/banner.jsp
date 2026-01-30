<%@ page language="java" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<html>
	<head>
		<title>Title</title>
		<script>
			function MM_openBrWindow2(theURL,winName,features) { 
			  targetWin = window.open(theURL,winName,features);
			  targetWin.focus();
			}
		</script>		
	</head>
	<body>
		<%	String age="";
			ArrayList list = null;
			String listAllergies="";
			javax.servlet.http.HttpSession sess = request.getSession(false);
			if(sess.getAttribute("BannerList")!=null){
				list =(ArrayList)sess.getAttribute("BannerList");
				try{
					age = util.convertDatetoAge(list.get(2).toString());
				}catch(Exception e){}
					//listAllergies = util.getListOfAllergens(list.get(0).toString());
					sess.setAttribute("BannerPatientId",list.get(0).toString());
			} %>
	  
		<tr>
			<td colspan="2">
				<TABLE width="100%">
					<TBODY>
						<TR>
							<TH height="27" colspan="7" align="left">Patient Banner </TH>
						</tr>
						<TR>
<% 							if(list!=null && list.size()>0){
								String fieldOne="";
								try{ 
									if(list.get(1)!=null){
										fieldOne = list.get(1).toString();
									}
								}catch(Exception e){}
								String field3="";
								try{
									if(list.get(3)!=null){
										field3 = list.get(3).toString();
									}
								}catch(Exception e){}
								String field4="";
								try{
									if(list.get(4)!=null){
										field4 = list.get(4).toString();
									}
								}catch(Exception e){}
								String field5="";
								try{
									if(list.get(5)!=null){
										field5 = list.get(5).toString();
									}
								}catch(Exception e){}
								String field6="";
								try{
									if(list.get(6)!=null){
										field6 = list.get(6).toString();
									}
								}catch(Exception e){}
								String field7="";
								try{ 
									if(list.get(7)!=null){
										field7 = list.get(7).toString();
									}
								}catch(Exception e){}	
								String field8="";
								try{
									if(list.get(8)!=null){
										field8 = list.get(8).toString();
									}
								}catch(Exception e){}%>
							<td width="5%"><%=fieldOne%></td>
							<td width="5%"> <%=age%></td>
							<%	if(util.getPatientAge()>=60){ %>
							<td width="5%"><font color="red"><b>Gegeatric </b> </font> <%}%></td>
							<td width="5%"> <%=field3%></td><td width="5%"><%=field4%></td>
							<td rowspan="4" width="5%">   <%
							String p1=list.get(0).toString();
							if(p1!=null){
								String patid=list.get(0).toString();
								String path="PatientImages/"+patid+".jpg";
								 %>
								<img border="0" src="<%=path%>" width='80' height=80/>
<%								}%>
							</TD>
						</TR>
						<TR>
							<TD><%=field8%></td><td><%=field5%></td><td><%=field6%></td><td><%=field7%>
								<input type="button" onClick="MM_openBrWindow2('bannerRisks.jsp','123','width=400,height=400');" name="allergy" value="Risks" /> </TD> 
								<!-- <td><input type="button" onClick="MM_openBrWindow2('searchPatientAllergy.jsp','123','width=800,height=300');" name="allergy" value="Allergy" /> </TD> -->
						</tr> 
						<TR >
							<TD width="20%" align=left colspan="5">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Allergies  : <%=listAllergies%></td>
						</tr> 
	<%								}%>
					</tbody>
				</table>
			</td>
		</tr>
	</body>
</html>

