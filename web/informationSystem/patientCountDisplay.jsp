<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="reasoncodebean" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
	<head>
	    <script>
			$(function() {
				$('#fromDate').datepicker({ 
				 	maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			
			function set(target) {
				document.saveForm.dispatch.value=target;
			}
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Patient Type Report', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <%}
			 	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
				if(request.getAttribute("FromDate") != null && !request.getAttribute("FromDate").equals("")) {
					String fdate	=	(String)request.getAttribute("FromDate");%>	
					document.getElementById("fromDate").value= '<%=sdf.format(sdf1.parse(fdate))%>';
			<%	}if(request.getAttribute("ToDate") != null && !request.getAttribute("ToDate").equals("")) {
					String tdate	=	(String)request.getAttribute("ToDate");		%>	
					document.getElementById("toDate").value= '<%=sdf.format(sdf1.parse(tdate))%>';
			<%	} 	%>
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Patients Count Report</h3>    
				</div>
				<form  id="saveForm" name="saveForm" action="patienttypeRprtAction.do" method="post">
					<table>
						<tr>
							<td align="right">From Date<span class="mandatory">*</span></td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
							<td align="right">To Date<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker"/></td>
							
						</tr>
						<tr>
							<td align="right">Episode Type <span class="mandatory">*</span></td>
							<td>
								<select id="episodeType" name="episodeType" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEpisodeType();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	""; 
										String epType		=	"";
										String desc			=	"";
										if(request.getAttribute("episodeType") != null && !request.getAttribute("episodeType").equals("")) {
											epType			=	(String)request.getAttribute("episodeType");
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(epType)) {		%>
													<option value="<%=id%>" selected> <%=desc%></option>
									<%			}else{	%>
													<option value="<%=id%>"> <%=desc%></option>	
									<%			}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td colspan="4"><input type="submit" id="search" name="search" value="Search" onclick="set('searchPatientCount');"/><input type="submit" id="reset" name="reset" value="Reset" onclick="set('reset');"/></td>
								<input type="hidden" name="dispatch" id="dispatch"/>
						</tr>
					</table>
					<table  width="100%">
						<thead>
							<tr class="hder">
								<th>PatientID</th>
								<th>FirstName</th>
								<th>LastName</th>
								<th>EpisodeID</th>
								<th>EpisodeType</th>
								<th>ConsultingDoctor</th>
							</tr>
						</thead>
						<tbody>
					<% 	    if(request.getAttribute("episodeDetails")!=null && !request.getAttribute("episodeDetails").equals("")){
								ArrayList list= (ArrayList)request.getAttribute("episodeDetails");
								if(list!=null && list.size()>0 ){
									Iterator it = list.iterator();
									while(it.hasNext()){
										String patientid ="";
										String firstname ="";
										String lastname ="";
										String episodeid ="";
										String episodetype ="";
										String consultant ="";
										EpisodeDetailsTbl bean = (EpisodeDetailsTbl)it.next();
										if(bean.getPatientDetailsTbl()!=null){
											patientid	=	bean.getPatientDetailsTbl().getPatientId();
											firstname	=	bean.getPatientDetailsTbl().getFirstName();
											lastname	=	bean.getPatientDetailsTbl().getLastName();
										}
										episodeid		=	bean.getEpisodeId();	
										if(bean.getEpisodeType()!=null){
											episodetype	=	bean.getEpisodeType();
										}
										if(bean.getEmpDetailsTbl()!=null){
											consultant	=	bean.getEmpDetailsTbl().getFirstName();
										}
										%>
										<tr>
										    <td><%=patientid%></td>
										    <td><%=firstname%></td>
										    <td><%=lastname%></td>
											<td><%=episodeid%></td>
											<td><%=episodetype%></td>
											<td><%=consultant%></td> 
										</tr>
				  <%			    }
								}  %>
								<tr class="hder">
									<td  colspan="5" align="right">Total patients count : </td>
									<td align="left"><%=list.size()%></td>
								</tr>
						<%	} %>
						</tbody>
					</table>
				</form>
			</div>
		</div>
	</body>