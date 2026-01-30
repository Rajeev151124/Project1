<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="com.cgsl.neura.bean.UserProfileRolesTbl"%>
<%@page import="com.cgsl.neura.login.StringEncrypter"%>
<%@ page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.Date"%>
<%Utility util= Utility.getInstance();%>
<%SimpleDateFormat sdf 		= 	new SimpleDateFormat("dd/MM/yyyy");%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />	
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	
	Date d = new Date();
	String currDate=sdf.format(d);%>
	<head>
    <style>
            .pointerEvents{
            pointer-events:none !important;
            }
		</style>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
		
			$(function() {
				$('#validFrom1').datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#validTo1').datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
	
			function dynCalendar(num) {
				$('#validFrom'+num).datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#validTo'+num).datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			}
		
			function addRowToPTable(){
				var mlastRow=document.getElementById('mainTable').rows.length;  
				var tbl = document.getElementById('mainTable');
				var lastRow = tbl.rows.length; 
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);  
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('SELECT') ;
				el0.name = 'role' + iteration;
				el0.id = 'role' + iteration;
                el0.className	=	'input_field_mdropdown validate[required]';
				var objOption = document.createElement('option');
				objOption.text="Select";
				objOption.value="";
				el0.options.add(objOption);
				<%  try {
					    Hashtable ht= util.getRolesList();
					    ArrayList listOfIds =(ArrayList)ht.get("Ids");
					    Integer id=0; String desc="";
					    if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++){
								id =Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString(); %>
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el0.options.add(objOption1)
				<% 			}	
						} 
					}catch(Exception ex){ex.printStackTrace();} %>
				el0.onchange=function(){checkDuplicate(this.value,iteration)};
				cell0.appendChild(el0);   
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
				el1.type = 'text';
				el1.name = 'validFrom' + iteration;
				el1.id = 'validFrom' + iteration;
				el1.className ="input_field_small validate[required,custom[custdate],future[now]] text-input datepicker";
				cell1.appendChild(el1);
				var cell2 = row.insertCell(2);
				var el3 = document.createElement('input');
				el3.type = 'text';
				el3.name = 'validTo' + iteration;
				el3.id = 'validTo' + iteration;
				el3.className ="input_field_small validate[optional,custom[custdate],future[#validFrom"+iteration+"]] text-input datepicker";
				cell2.appendChild(el3);	
				var cell3 = row.insertCell(3);
				var el5 = document.createElement('input');
				el5.type = 'text';
				el5.name = 'name' + iteration;
				el5.id = 'name' + iteration;
				el5.class="input_field_medium validate[optional]"
				cell3.appendChild(el5);
				dynCalendar(iteration);
				//Added by srikar
				/*var cell4 = row.insertCell(4);
			    var el7 = document.createElement('img');
			    el7.name = 'rowDel' + iteration;
			    el7.id = 'rowDel' + iteration;
			    el7.src="images/delete.png";
				el7.onclick = function(event){deleteRecord(iteration)};
			    cell4.appendChild(el7);
			    cell4.align='center';
                //End here		*/		
				document.getElementById('tablelength').value = iteration;
			}
			
			function set(target){
                $('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.userForm.dispatch.value=target;
			}
			
			function checkDuplicate(tranValue,iteration){
				var tl = document.getElementById('tablelength').value;
				for(var i=1; i<=tl; i++){
					if(i!=iteration){
						var transaction1 ="";
						transaction1 = document.getElementById('role'+i).value;
						if(transaction1!=""){
							if(transaction1==tranValue){
								document.getElementById('role'+iteration).value="";
								alert(" Duplicate role is at line"+i);
								return false;
							}
						}
					}
					
				}
				return true;
			}
			
			function validateRole(){
				var transaction ="";
				var transaction1 ="";
				var validFrom = "";
				var tl = document.getElementById('tablelength').value;
				for(var i=1; i<=tl; i++){
					transaction1 = document.getElementById('role'+i).value;
					if(transaction1==""){  
						alert(" role is Required at line"+i);
						return false;
					} 
					validFrom = document.getElementById('validFrom'+i).value;
					if(validFrom==""){  
						alert(" validFrom is Required at line"+i);
						return false;
					} 
				}
				return true;
			}
			
			<% String str	=	"";	%>
			$(document).ready(function(){
				$("#userForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");  %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'User Profile', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	}	%>
				loadValues();
			});
			
			function loadValues(){
			<% 	String passPhrase   		= 	"My Pass Phrase";
				StringEncrypter encrypter	= 	new StringEncrypter(passPhrase);
				if(request.getAttribute("formBean")!=null){
					form 	=	(UserProfilesTbl)request.getAttribute("formBean");%>
					document.getElementById("userId").value='<%=form.getUserId()%>';
			<%		if(form.getUserName()!=null){%>
						document.getElementById("userName").value='<%=form.getUserName()%>'
			<%		} if(form.getStatus() != null) { %>
					//	$("select[name='userStatus'] option[value='<%=form.getStatus()%>']").attr("selected", true);
                        var statusValue = "<%= form.getStatus() %>";
						var statusv = '';
                       if(statusValue=='Inactive'){
                         statusv   = 'Inactive';
                       }else{
                         statusv   = 'Active';
                        }
                       $("#userStatus").val(statusv); 
			<%		} if(form.getAnswer()!=null){%>
						document.getElementById("answer").value='<%=form.getAnswer()%>';
			<%		} if(form.getIntialPassword()!=null){%>
						document.getElementById("initial").value='<%=encrypter.decrypt(form.getIntialPassword())%>';
			<%		} if(form.getRepeatPassword()!=null){%>
						document.getElementById("repeat").value='<%=encrypter.decrypt(form.getRepeatPassword())%>';
			<%		}if(form.getHrEmpId()!=null){%>
			            document.getElementById("needToHide").style.display="";
						document.getElementById("hrEmpId").value='<%=form.getHrEmpId()%>';
			<%		} 
				} 
				if(request.getAttribute("buttonText")!= null) {
					if(request.getAttribute("buttonText").equals("update")) { %>
						document.getElementById("userName").readOnly	= false;
						document.getElementById("save").disabled		= true;
						document.getElementById("update").disabled		= false;
						update
					
			<%		}
				}	%>
			}
			/*function verifyHrId(id){
				//alert(id);
				if(id!=null && id!=""){
					
					var d11 ="";
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getPrevHrIds&id="+id,dataType:"json",							success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									if(data!=""){
										if(data.description!=""){
									document.getElementById("needToHide").style.display="";
									document.getElementById("hrEmpId").value=data.description;
									}else{
										document.getElementById("hrEmpId").value="";
										document.getElementById("needToHide").style.display="none";
									}}
								});
								
							}
						}
					}); 
					
				}else{
					document.getElementById("needToHide").style.display="none";
				}
			}*/
			function resetValidation(){
				$('#userForm')[0].submit();
			}
			function refresh(){
				window.location.reload();
			    return false;
			}
			function matchPassword() {
			var initial = document.userForm.initial.value;
		var repeat = document.userForm.repeat.value;
			if (repeat !== "") {
        if (repeat !== initial) {
            alert("Repeat password is not matching with initial password");
            document.userForm.repeat.value = "";
            return false;
			}
		}

		return true;
	}

			function removeDateValidation() {
				var length=document.getElementById('tablelength').value;
				for(var i=1;i<=length;i++){
					var id='#validFrom'+i
					$(id).removeClass("validate[optional,custom[custdate],future[now],maxSize[10]] text-input datepicker");
					$(id).addClass("validate[optional,custom[custdate],maxSize[10]] text-input datepicker");
				}
			}
			
			//Added by srikar for delete functionality
		 function deleteRecord(event) {
            var index= event;
			//document.getElementById('rowDel' + index).onclick			=	"";
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('rowDel' + index).onclick			=	function(){deleteRecord(index)};
						},
						Yes: function () {
							var length=document.getElementById('mainTable').rows.length-1;
							document.getElementById("mainTable").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								var j	=	i-1;
								document.getElementById('role'+i).id			=	'role' + j;
								document.getElementById('role'+j).name		    =	'role' + j;
								document.getElementById('validFrom'+i).id	    =	'validFrom' + j;
								document.getElementById('validFrom'+j).name		=	'validFrom' + j;
								document.getElementById('validTo'+i).id			=	'validTo' + j;
								document.getElementById('validTo'+j).name		=	'validTo' + j;
								document.getElementById('name'+i).id			=	'name' + j;
								document.getElementById('name'+j).name			=	'name' + j;
                                document.getElementById('rowDel'+i).id			=	'rowDel'+j;
								document.getElementById('rowDel'+j).name		=	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=	function(event){deleteRecord(index)};
							}
							document.getElementById('tablelength').value		=	length-1;
							if(document.getElementById('tablelength').value == 0) {
								//document.getElementById("serviceTbl").deleteRow(0);
								document.getElementById("mainTable").style.display ="none";
							}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('mainTable').value != 0){
							document.getElementById('rowDel' + index).onclick			=	function(event){deleteRecord(index)};
						}
					}
				});
		} 
			//End here

    /* function validate() {
    if (document.myForm.name.value == "") {
        alert("Enter a name");
        document.myForm.name.focus();
        return false;
    }
    if (!/^[a-zA-Z]*$/g.test(document.myForm.name.value)) {
        alert("Invalid characters");
        document.myForm.name.focus();
        return false;
    }
}
 */function getRoleIds(){
	 var ss=document.getElementById('employeeId').value;

				$.ajax({
					type: "GET",
					url: "clinicalRecordAjaxAction.do?dispatch=getEmplyeeRole&empId="+ss,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							$.each(data.userDetails, function(i,data){
							var id=data.roleId;
							document.getElementById('role1').value=id;		
							});
						}
					}
				});
 }
       function getStoreByLocation(str,name){
		var location=str;
		fieldName = name;
		//alert(name);
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
			alert ("Your browser does not support AJAX!");
			return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getStoresListByLocationId&locId="+location;
			xmlHttp.onreadystatechange=stateChanged;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { 
				border: 'none', 
				padding: '10px', 
				backgroundColor: '#000', 
				'-webkit-border-radius': '10px', 
				'-moz-border-radius': '10px', 
				opacity: .5, 
				color: '#fff'
			} });
		}
	}
	function stateChanged() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results = null;
			if(xmlHttp.responseXML!=null)
			results = xmlHttp.responseXML.getElementsByTagName("tag")[0];
			//var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			//console.log("====="+results);
			if(results != null) {
				if(results.childNodes[0] != null) {
					var items			=	results.childNodes[0].nodeValue.split(",");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('','');
					//combo.options[0] 	= 	new Option('Select','Select');
					while(i < count) {
						//var options	=	items[i];			
						var m 			= 	new Option(items[i+1],items[i]);

						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							
							combo.options[j].selected 	= 	true;
						}
					
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			}
			jQuery.unblockUI();	
		}
	}
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>User Profile</h3>
				</div>
				<form id="userForm" name="userForm"  method="post"  action="userProfileAction.do">
					<table width="100%" align="center" >
						<tr>
							<td width="50%" align="right">User Name <span class="mandatory">*</span></td>
							<td><input type="text" id="userName" minlength="0" maxlength="15" name="userName"  class="input_field_medium validate[required,custom[onlyLetterNumber]]"/></td>
						</tr>
						<tr>
							<td align="right">Service Entity <span class="mandatory">*</span></td>
							<td>
								<select id="serviceEntity" name="serviceEntity" onchange="getLocation(this.value,'location')" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
		<%							try{
										Hashtable ht= util.getServiceEntityList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";
										int serviceEntityId=0;
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												id =Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(form.getMasterServiceEntityTbl()!=null){
													serviceEntityId=form.getMasterServiceEntityTbl().getServiceEntityId();
												}
												if(id==serviceEntityId){%>
													<option  selected="true" value="<%=id%>" > <%=desc%></option>
	<% 											}else {%>
													<option value="<%=id%>" > <%=desc%></option>
	<%											}
											} 
										}
									} catch(Exception e){ e.printStackTrace();}	%>
								</select>
							</td> 
						</tr>
						<tr>
							<td align="right">Location <span class="mandatory">*</span></td>
							<td>
								<select id="location" name="location"  class="input_field_mdropdown validate[required]" onchange="getStoreByLocation(this.value,'store');">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	null;
										ArrayList listOfIds = 	null;
										int serviceEntityId = 	0;
										if(form.getMasterServiceEntityTbl() != null) {
											serviceEntityId	=	form.getMasterServiceEntityTbl().getServiceEntityId(); 
											ht				=	util.getLocationsListByServiceEntity(serviceEntityId);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}
										Integer id			=	0; 
										String desc			=	"";
										int locId			=	0;
										if(form.getMasterLocationTbl() != null) {
											locId			=	form.getMasterLocationTbl().getLocationId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == locId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Store </td>
							<td>
								<select id="store" name="store"  class="input_field_mdropdown validate[optional]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	null;
										ArrayList listOfIds = 	null;
										int locId = 	0;
										if(form.getMasterLocationTbl() != null) {
											locId			=	form.getMasterLocationTbl().getLocationId();
											ht				=	util.getStroesByLocation(locId);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}
										Integer id			=	0; 
										String desc			=	"";
										int storeId			=	0;
										if(form.getMasterStoreTbl() != null) {
											storeId			=	form.getMasterStoreTbl().getStoreId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr style="display: none;">
							<td width="25%" align="right">File Location<span></span></td>
							<td>
									
									<select id="fileLocation" name="fileLocation" class="input_field_mdropdown validate[optional]" >
										<option value="">Select</option>
								<%		try {
											Hashtable ht		= 	util.getMasterFileLocationsList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											int id				=	0; 
											String desc			=	"";
											int fileLocationId	=	0;
											if(form.getMasterFileLocationTbl() != null) {
												fileLocationId			=	form.getMasterFileLocationTbl().getFileLocationId(); 
											}
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();	
													if(id == fileLocationId) {   %>
														<option value="<%=id%>" selected><%=desc%></option>
						<%							} else {   			%>
														<option value="<%=id%>"><%=desc%></option>
						<%					  		}													
												}
											 }
										} catch(Exception ex) {
											ex.printStackTrace();
										} 	%>
									</select>
							</td>
						</tr>						
						<tr>
							<td align="right"> Initial Password <span class="mandatory">*</span></td>
							<td><input type="text" name="initial" id="initial" style="-webkit-text-security: disc;" autocomplete="new-password"
 class="input_field_medium validate[required]" maxlength="20" /></td>
						</tr>
						<tr>
							<td align="right"> Repeat Password <span class="mandatory">*</span></td>
							<td><input type="text" name="repeat" id="repeat" maxlength="20"  style="-webkit-text-security: disc;" autocomplete="new-password" class="input_field_medium validate[required]" onBlur=" return matchPassword()"/></td>
						</tr>
						<tr>
							<td align="right"> User Status <span class="mandatory">*</span></td>
							<td>
								<select id="userStatus" name="userStatus" class="input_field_medium validate[required]">
									 <option value="">Select</option> 
									<option value="Active" selected>Active</option>
									<option value="Inactive">Inactive</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Security Question <span class="mandatory">*</span></td>
							<td>
								<select id="secuQues" name="secuQues" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
		<%							try{
										Hashtable ht= util.getSecurityQuestionList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";
										int seId=0;
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												id =Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(form.getMasterSecurityQuestionTbl()!=null){
													seId=form.getMasterSecurityQuestionTbl().getQuestionId();
												}
												if(id==seId){%>
													<option  selected="true" value="<%=id%>" > <%=desc%></option>
	<% 											}else {%>
													<option value="<%=id%>" > <%=desc%></option>
	<%											}
											} 
										}
									} catch(Exception e){ e.printStackTrace();}		%>
								</select>		
							</td> 
						</tr>
						<tr>
							<td align="right"> Answer <span class="mandatory">*</span></td>
							<td><input type="text" name="answer" id="answer" class="input_field_medium validate[required]" maxlength="20"/></td>
						</tr>
						<tr>
							<td align="right">Employee <span class="mandatory">*</span></td>
							<td style="width: 50;">
								<select class="input_field_mdropdown validate[required]" id="employeeId" name="employeeId" onchange="getRoleIds(this.value);verifyHrId(this.value);" >
									<option value="">Select</option>
						<% 			try {
										Hashtable ht		= 	util.getEmployeeList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										Long empId			=	0L;
										if(form.getEmpDetailsTbl()  != null) {
											empId			=	form.getEmpDetailsTbl().getEmployeeId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(empId == id) {	 %>
													<option value="<%=id%>"  selected="selected"> <%=desc%></option>
						<% 						} else {	%>
													<option value="<%=id%>"> <%=desc%></option>
						<%						}
											} 
										}
									} catch(Exception e) {
										e.printStackTrace();
									}    %>
								</select>
							</td>
					<!--		<td id="needToHide" style="display:none"  >HR Emp Id<span class="mandatory">*</span><input type="text" id="hrEmpId" maxlength='15' class="input_field_medium" name="hrEmpId" readonly />
							</td> -->
						</tr>
					</table>
					<div style="width:100%;">
						<table name="mainTable" id="mainTable" width="100%" border="0">
							<tr class="hder">
								<th>Role</th>
								<th>Valid From<span class="mandatory">*</span></th>
								<th>Valid To</th>
								<th>Name</th>
								<!--<th>Delete</th> -->
							</tr>
					<%		int k=1;
							if(request.getAttribute("buttonText")!= null) { 
								if(request.getAttribute("buttonText").equals("update")) { 
									ArrayList userRoleList  = new ArrayList();
									if(request.getAttribute("userRoleList")!=null){
										userRoleList =(ArrayList)request.getAttribute("userRoleList");
									}
									Iterator roleIt =  userRoleList.iterator();
									while(roleIt.hasNext()){
										UserProfileRolesTbl roleVo = (UserProfileRolesTbl)roleIt.next();		%>
										<tr>
											<td>
												<select id="role<%=k%>" name="role<%=k%>" class="input_field_mdropdown validate[required]" onchange="checkDuplicate(this.value,'<%=k%>');">
													<option value="">Select</option>
													<% try{
															Hashtable ht= util.getRolesList();
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															Integer id=0; String desc="";
															int roleId=0;
															if(roleVo.getMasterRoleTbl()  != null) {
																roleId			=	roleVo.getMasterRoleTbl().getRoleId(); 
															}
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(roleId == id) {	 %>
																	<option value="<%=id%>"  selected="selected"> <%=desc%></option>
						<% 										} else {	%>
																	<option value="<%=id%>"> <%=desc%></option>
						<%										}
															}
														}catch(Exception ex){ex.printStackTrace();} %>
												</select>
											</td>
											<%	String validFromm="";
												String validTo="";
												String name="";
												if(roleVo.getValidFrom()!=null){
													validFromm=sdf.format(roleVo.getValidFrom());
												}
												if(roleVo.getValidTo()!=null){
													validTo=sdf.format(roleVo.getValidTo());
												}if(roleVo.getName()!=null && !roleVo.getName().equals("")){
													name=roleVo.getName();
												}
											%>
											<td><input type="text" class="input_field_medium validate[required,custom[custdate],maxSize[10]] text-input datepicker" name="validFrom<%=k%>" maxlength=10 id="validFrom<%=k%>" value="<%=validFromm%>" /></td>
											<td><input type="text" class="input_field_medium validate[optional,custom[custdate],future[#validFrom<%=k%>],maxSize[10]] text-input datepicker" name="validTo<%=k%>" maxlength=10 id="validTo<%=k%>" value="<%=validTo%>" /></td>
											<script>
												$('#validFrom'+<%=k%>).datepicker({ 
													minDate: new Date,
													dateFormat: 'dd/mm/yy',
												});
												$('#validTo'+<%=k%>).datepicker({ 
													minDate: new Date,
													dateFormat: 'dd/mm/yy',
												});	
											</script>
											<td>
												
												<input type="text" name="name<%=k%>" id="name<%=k%>" value="<%=name%>"/>
												<input type="hidden" name="itemId<%=k%>" id="itemId<%=k%>" value="<%=roleVo.getUserProfileRolesId()%>"/></td>
										</tr>
							<%			if(k < userRoleList.size()) {
											k++;
										}	
									}
								}
							} else { %>
								<tr>
									<td>
										<select id="role1" name="role1" onchange="checkDuplicate(this.value,1);">
											<option value="">Select</option>
											<% try{
													Hashtable ht= util.getRolesList();
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													Integer id=0; String desc="";	 
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();%>
														<option value="<%=id%>"> <%=desc%></option>
											<%	 	}
												}catch(Exception ex){ex.printStackTrace();} %>
										</select>
									</td>
									<td><input type="text" class="input_field_medium validate[optional,custom[custdate],future[now],maxSize[10]] text-input datepicker" name="validFrom1" maxlength=10 id="validFrom1" value='<%=currDate%>' /></td>
									<td><input type="text" class="input_field_medium validate[optional,custom[custdate],future[#validFrom1],maxSize[10]] text-input datepicker" name="validTo1" maxlength=10 id="validTo1" value="" /></td>
									<td><input type="text" name="name1" id="name1" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" maxlength="40" value=""/></td>
								</tr>
						<%	} %>
						</table>
					</div>
					<table width="100%" border="0">
						<tr>
							<td align="right" colspan="2">
								<input type="button" name="add" value="Add Row" onclick="addRowToPTable()" />
								<input type="submit" name="save" id="save" value="Save" class="addPointerEvents" onclick="set('saveUserProfile');return validateRole();" />
								<input type="submit" name="update" id="update" value="Update" disabled="true" class="addPointerEvents" onclick="removeDateValidation();set('updateUserProfile');"/>
								<input type="reset" name="Reset"  value="Reset" onclick="refresh();" />
							</td>
						</tr>
					</table>
					<input type="hidden" name="tablelength" id="tablelength" value="<%=k%>"/>
					<input type="hidden" name="dispatch" id="dispatch" />
					<input type="hidden" name="row" id="row" value=""/>
					<input type="hidden" name="userId" id="userId" value=""/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>" value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</form>
			</div> 
		</div>
	</body>