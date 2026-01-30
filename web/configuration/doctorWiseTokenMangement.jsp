<%@page import="com.cgsl.neura.bean.TokenManagementDoctorsActiveTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="com.cgsl.neura.bean.TokenManagementDoctorsActiveTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDateTime	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	tp.saveToken(request);
	HttpSession	session1	=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();				
%>       
	
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		
		<script>
			var drId = new Array();
			var count = 0 ; 
			function set(target) {
				/*if(count== 0 ) {
					alert(" Select Atleast one Doctor");
				}
				
				if(count<=4 && count != 0) {
					document.tokenForm.dispatch.value	=	target;	
					document.tokenForm.submit();	
				}*/
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				if(parseInt(document.getElementById('tokenTblLength').value)>0){
					document.tokenForm.dispatch.value	=	target;	
					document.tokenForm.submit();
				}else{
					alert('Please add atleast one doctor to save.');
				}
			}
			
			$(document).ready(function () {
				$("#tokenForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				loadValues() ;
				
			<%	if(request.getAttribute("status")!=null){
		String status=(String)request.getAttribute("status");%>
		jQuery.blockUI({ 
							theme:     true, 
							title:    'Token Management Configuration', 
							message:  '<%=status%>', 
							timeout:   3000 
						});		
	<%}%>
				
				
			});	
			
			function addDoctor(){
				var patEmgId	  =		document.getElementById('speciality').value;
				var consulAttDoc	  =		document.getElementById('doctorsList').value;
				if(patEmgId == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Token Management', 
						message:  'Please Select speciality', 
						timeout:   3000 
					});
					document.getElementById('save').disabled = false;
					return false;
				} 
				if(consulAttDoc == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Token Management', 
						message:  'Please Select doctorsList', 
						timeout:   3000 
					});
					return false;
				}
				var doctorList = document.getElementById('doctorsList');
				var doctorValue = doctorList.options[doctorList.selectedIndex].value;	
				var doctorName = doctorList.options[doctorList.selectedIndex].text;	
				var specialityList = document.getElementById('speciality');
				var speciality = specialityList.options[specialityList.selectedIndex].text;	
				arrDoct(doctorName,doctorValue,speciality);
			}
			
			function arrDoct(docName,docValue,speciality) {
				var doctorName = docName;
				var doctorValue = docValue;			
				if(drId.indexOf(doctorValue) != -1) {
					jQuery.blockUI({ 
							theme:     true, 
							title:    'Token Management Configuration', 
							message:  'Doctors List Already Exist', 
							timeout:   3000 
						});	
				}else {
					drId.push(doctorValue);	
					getDoctorNames(doctorName,doctorValue,speciality);
				}
			}
			
			
			function getDoctorNames(doctName,doctorValue,speciality) {
				var tbl 		= document.getElementById('tokenTbl');				
				var iteration	= tbl.rows.length;							
				var row = tbl.insertRow(iteration);												
				
				var cell0 = row.insertCell(0);						
				var el0=document.createElement("span");
			//	el0= document.createTextNode(iteration);
				el0.id= "sno"+iteration;
				el0.name="sno"+iteration;
				el0.innerHTML = iteration;
				//cell0.appendChild(e);				
				cell0.appendChild(el0);
				
				/*var cell1 = row.insertCell(1);						
				var el=document.createElement("input");
				el.onclick= function(){calculateCheckedRowCount(iteration)};
				el.type=	"checkbox";
				el.id="checkBox"+iteration;
				el.name="checkBox"+iteration;	
				cell1.appendChild(el);*/
				
				var cell2 = row.insertCell(1);
				var el1=document.createElement("input");
				el1.type=	"text";
				el1.id="speciality"+iteration;
				el1.name="speciality"+iteration;	
				el1.setAttribute("readOnly","true");
				el1.value= speciality;
				cell2.appendChild(el1);
				
				var cell2 = row.insertCell(2);
				var el1h = document.createElement('input');
				el1h.type = 'hidden';
				el1h.name = 'drValue' + iteration;
				el1h.id   = 'drValue' + iteration;	
				el1h.value = doctorValue;
				var el1=document.createElement("input");
				el1.type=	"text";
				el1.id="drName"+iteration;
				el1.name="drName"+iteration;	
				el1.setAttribute("readOnly","true");
				el1.value= doctName;
				cell2.appendChild(el1h);
				cell2.appendChild(el1);
				
				var cell3 = row.insertCell(3);
				var el11 = document.createElement('img');
				el11.name = 'quaRowDel' + iteration;
				el11.id = 'quaRowDel' + iteration;
				el11.src="images/delete.png";
				el11.onclick = function(){deleteRecordFromQualDtsTbl(iteration)};
				cell3.appendChild(el11);
				document.getElementById("tokenTblLength").value=iteration;	
		    }
			
			function deleteRecordFromQualDtsTbl(index) {
				document.getElementById('quaRowDel' + index).onclick			=	"";
				$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('quaRowDel' + index).onclick			=	function(){deleteRecordFromQualDtsTbl(index)};
						},
						Yes: function () {
							drId.pop();
							var length=document.getElementById('tokenTblLength').value;
							document.getElementById("tokenTbl").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('sno'+i).id			=	'sno' + j;
									document.getElementById('sno'+j).name		=	'sno' + j;
									document.getElementById('sno'+j).innerHTML		=	j;
									
									//document.getElementById('checkBox'+i).id			=	'checkBox' + j;
									//document.getElementById('checkBox'+j).name		=	'checkBox' + j;
									//document.getElementById('checkBox' + j).setAttribute('class','input_field_medium validate[optional,custom[custdate]] text-input datepicker');  
									document.getElementById('speciality'+i).id		=	'speciality' + j;
									document.getElementById('speciality'+j).name	=	'speciality' + j;
									document.getElementById('drName'+i).id		=	'drName' + j;
									document.getElementById('drName'+j).name	=	'drName' + j;										
									document.getElementById('quaRowDel' + i).id			=	'quaRowDel' + j;
									document.getElementById('quaRowDel' + j).name		=	'quaRowDel' + j;
									document.getElementById('quaRowDel' + j).onclick	=	function(){deleteRecordFromQualDtsTbl(j)};
								}(i));	
							}
     							document.getElementById('tokenTblLength').value		=	length-1;
								if(document.getElementById('tokenTblLength').value == 0) {														
									//document.getElementById("tokenTbl").style.display ="none";
									//document.getElementById("add").disabled=true;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('tokenTblLength').value != 0){
								document.getElementById('quaRowDel' + index).onclick =	function(){deleteRecordFromQualDtsTbl(index)};
							}
						}
					});
			}
			
			
			function calculateCheckedRowCount(i){
				if(document.getElementById('checkBox'+i).checked){
					count = parseInt(count)+1;					
				}else {
					count = parseInt(count)-1;
				}
				 if(count > 4) {
					alert("Select Only 4 Doctors");
					document.getElementById('checkBox'+i).checked =  0; 
					count = count -1;
				}
			} 
			
			 
			function loadValues() {
				$.ajax({
					type: "get",
					url: "doctorWiseTokenMangementAction.do?dispatch=search",
					dataType:"json",
					success: function(data){
						if(data.doctorDetails.length){
							$.each(data.doctorDetails, function(i,data){	
								$("#viewInformation").val(data.viewInfo);							
								arrDoct(data.doctorName,data.doctorValue,data.speciality);								
							});
						}
					}
				});	
				
				
			}
			function validations(target){
				//alert("hello");
				/* var patEmgId	  =		document.getElementById('speciality').value;
				var consulAttDoc	  =		document.getElementById('doctorsList').value;
				if(patEmgId == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Token Management', 
						message:  'Please Select speciality', 
						timeout:   3000 
					});
					document.getElementById('save').disabled = false;
					return false;
				} 
				if(consulAttDoc == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Token Management', 
						message:  'Please Select doctorsList', 
						timeout:   3000 
					});
					return false;
				} */
				set(target);
				var formStatus = $('#tokenForm').validationEngine('validate');
				if(!formStatus) {
					return false;
				}
				return true;
			}

		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Token Management Configuration</h3>    
				</div>
				<form id="tokenForm" name="tokenForm" action="doctorWiseTokenMangementAction.do" method="post">		
					<table>
						<tr>
							<td align="right" width="3%">Speciality<span class="mandatory">*</td>
							<td width="4%"><select  name="speciality" id="speciality" class="input_field_mdropdown validate[required]" style="text-transform:uppercase" onchange="getRoasterDocotrsList('doctorsList',this.value)"> 
									<option value="">Select</option>
								<%		try {
											Hashtable ht		= 	util.getDepartmentListByCondition();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");									
											int id				=	0; 
											String desc			=	"";
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		 = 	ht.get(id).toString();	%>
													<option value="<%=id%>"> <%=desc%></option>					 
							  <%				}
											}
										}catch(Exception ex) {
											ex.printStackTrace();
										} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="3%">Doctor's List<span class="mandatory">*</span></td>
							<td width="4%"><select  name="doctorsList" id="doctorsList" style="text-transform:uppercase" class="validate[required]" > 
									<option value="">Select</option>
								<%		try {
										  Hashtable ht		= 	util.getDoctorList();
										  ArrayList listOfIds =	(ArrayList)ht.get("Ids");									
										  int id				=	0; 
										  String desc			=	"";
										  if(listOfIds != null) {
										 for(int i=0;i<listOfIds.size();i++) {
												 id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											 
												 desc 		    = 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
							  <%		}}}catch(Exception ex) {
											ex.printStackTrace();
										} 	%>
								</select>
							<input type="button" id="add" name="add" value="Add" onclick="addDoctor();"/></td>
						</tr>
						
						<tr >
							<td align="right">View Information</td>
							<td><textarea id="viewInformation" name="viewInformation"  cols="30" rows="3" textarea="" style="overflow:auto" style="text-transform:uppercase" class="input_field_medium validate[custom[onlyLetterSp]]" align="left"></textarea></td>
						</tr>
						
						<tr width="100%" >
							<td align="center" colspan="2" width="30%">
								<table id="tokenTbl" width="100%">
									<thead>
										<tr class="hder" >
											<th>S.No.</th>
											<th>Speciality</th>
											<th>Doctor Name<span class="mandatory">*</span></th>	
											<th>Delete</th>											
										</tr>
									</thead>
									<input name="tokenTblLength" id="tokenTblLength" type="hidden" value="0" />
								
								</table>
							</td>
							
						</tr>	
						<tr>
							<td align="right" colspan="2" ><input type="button" id="save" name="save" value="Save" class="addPointerEvents" onclick="return validations('saveConsultantDoctors');" /></td>
						</tr>
					</table>
										
					<input type="hidden" id="episodeType" name="episodeType" value="ipd" />
					<input type="hidden" id="dispatch" name="dispatch" />
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY%>" 
					value='<%=session.getAttribute("org.apache.struts.action.TOKEN")%>' />
			</form>
		</div>		
</body>