<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<% Utility util = Utility.getInstance();
	ArrayList list  = new ArrayList();
	String patId = "";
	String epiId = "";
	TokenProcessor tp		=	TokenProcessor.getInstance();
    tp.saveToken(request);
%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	
	<script src="js/jquery-1.js" type="text/javascript"></script>
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script type="text/javascript" src="js/jquery-ui.min.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<script>
	
	function set(target){
		$('.addPointerEvents').addClass('pointerEvents');
        setTimeout(function () {
		$('.addPointerEvents').removeClass('pointerEvents');
		}, 3000)
		document.getElementById('save').disabled=true;
		document.getElementById('saveandtransfer').disabled=true;
		document.erCheckOut.dispatch.value=target;				
	}
	$(document).ready(function () {
		$('#erCheckOut').validationEngine();
		<%	if(request.getAttribute("unConfirmedServicesList")!=null ){
				list = (ArrayList)request.getAttribute("unConfirmedServicesList");
			}
		 	if(list!=null && list.size()>0 ){
				list = (ArrayList)request.getAttribute("unConfirmedServicesList");
				String ser = "The following Services are Pending </br>";
				String ser1	=	"";
				for(int i=0;i<list.size();i++){
					ser1 = ser1+"</br>"+list.get(i).toString();
					
				}%>
				$('<div></div>').appendTo('body').html('<div><h5><%=ser%><%=ser1%></h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							Ok: function () {
								$(this).dialog("close");
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.close();
						}
					});
		<%	}else if(request.getAttribute("status")!=null){
				String status=(String)request.getAttribute("status");
				if(status.equalsIgnoreCase("CheckOut Details Saved Successfully")){%>
					if (window.opener.document.getElementById('wList').value == "doctorWL") {
							window.opener.getEmgPatients();
					}else{
						window.opener.getNurseList();
					}
					$('<div></div>').appendTo('body').html('<div><h5><%=status%></h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							Ok: function () {
								$(this).dialog("close");
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.close();
						}
					});
		
		<%		}else{%>
					$('<div></div>').appendTo('body').html('<div><h5><%=status%></h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							Ok: function () {
								$(this).dialog("close");
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.close();
						}
					});
	<%			}
			}
			if(request.getAttribute("transferEpisode")!=null){
				String transferEpisode=request.getAttribute("transferEpisode").toString();
				String transferPatient=request.getAttribute("transferPatient").toString();
				String transferTatId=request.getAttribute("transferTatId").toString();%>
					if (window.opener.document.getElementById('wList').value != "doctorWL") {
							window.opener.redirectToEpisode('<%=transferEpisode%>','<%=transferPatient%>','<%=transferTatId%>');
							self.close();
					}
	<%		}
		if(request.getAttribute("episodeBean") != null) {
			epForm 	= (EpisodeDetailsTbl) request.getAttribute("episodeBean");
			String docName = "";
			if(epForm!=null){%>
				document.getElementById("encounterType").value = '<%=util.getIDFromDesc("episodeDesc", "divisionDesc", "MasterDivisionTbl", epForm.getEpisodeType())%>';
				document.getElementById("patientId").value = '<%=epForm.getPatientDetailsTbl().getPatientId()%>';
				document.getElementById("episodeId").value = '<%=epForm.getEpisodeId()%>';
				<%patId = epForm.getPatientDetailsTbl().getPatientId();
					epiId = epForm.getEpisodeId();
			}
			if(epForm.getEmpDetailsTbl()!=null){
				docName = util.getDoctorFullName(epForm.getEmpDetailsTbl());%>
				document.getElementById("doctor").value = '<%=docName%>';
				document.getElementById("doctorId").value = '<%=epForm.getEmpDetailsTbl().getEmployeeId()%>';
	<%		}
		}%>
		var stamp = new Date();
		document.getElementById("dateAndTime").value = ( ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear())+" "+stamp.getHours()+":"+((stamp.getMinutes() < 10 ? '0' : '') + stamp.getMinutes()) );
	});
	function set(target){
		document.erCheckOut.dispatch.value=target;				
	}
</script>
<style type="text/css">
		.pointerEvents{
                pointer-events:none !important;
                }
</style>
</head>
<body>
<div id="content">            
	<div id="wrapper">
		<div style="" id="titletxt">
			<h3>ER Check Out</h3>    
		</div>
		<form name="erCheckOut"  id="erCheckOut" method="post" action="episodeErCheckOut.do">
			<table width="100%" border="0" style="display:table">
				<tr>
					<td align="right"><label>Encounter Type</label><span class="mandatory">*</span></td>
					<td><input  type="text" id="encounterType" name="encounterType" class="input_field_medium validate[required]" value=""/></td>
				</tr>
				<tr>
					<td align="right"><label>Doctor</label><span class="mandatory">*</span></td>
					<td>
						<input  type="text" id="doctor" name="doctor" class="input_field_medium validate[required]" value=""/>
					</td>
				</tr>
				<tr>
					<td align="right"><label>Date & Time</label><span class="mandatory">*</span></td>
					<td><input  type="text" id="dateAndTime" name="dateAndTime" class="input_field_medium validate[required]" value=""/></td>
				</tr>
				<tr>
					<td align="right"><label>CheckOut Type</label><span class="mandatory">*</span></td>
					<td><select class="input_field_mdropdown validate[required]" id="checkOutTypeId" name="checkOutTypeId">            
							<option value="">Select</option>
							<% try{
									Hashtable ht = util.getCheckOutTypeList();  
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; 
									String desc="";
									int checkOutTypeId=0;
									for(int i=0;i<listOfIds.size();i++){
										id 			= 	Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>
							<%  	}	
								}catch(Exception ex){
									ex.printStackTrace();
								} %>	
						</select>
					</td>
				</tr>
				<tr>
					<td colspan="4" align ="right">
					<input type="submit" class="addPointerEvents" name="save" value="ER CheckOut" onclick="set('saveErCheckOut')"/>
					<input type="submit" class="addPointerEvents" name="saveandtransfer" value="Transfer to IP" onclick="set('saveErCheckOutAndTransfer')"/></td>
					<!--<td ><input type="submit" name="transferToIp" value="Transfer to IP"/></td>-->
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input  type="hidden" id="doctorId" name="doctorId"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</tr>
			
			</table>
		</form>
	</div>
</div>

</body>
</html>