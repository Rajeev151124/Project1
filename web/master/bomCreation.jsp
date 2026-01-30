<%@page import="java.util.Hashtable"%>
<%@page import="java.util.Iterator"%>
<%@ page import="org.hibernate.Session" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MasterCssdsetTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCssdsetTbl" scope="page" />
<% Utility util = Utility.getInstance(); %>
	<head>
		<title>..:: Neura - Material BOM ::..</title>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine(); // for non ajax calls
			});
			
			function checkExisingService(iteration,val){
				var a=document.getElementById('bomLength').value;
				for(var b=1;b<=a;b++){
					if( iteration!=b && document.getElementById('deptId'+b).value ==val) {
						alert('Record Already there, Update that Record');
						document.getElementById('deptId'+iteration).value='';
					}
				}
			}
			
			function addConditionRows(update) {
			  //   var packSerName 		= 	document.getElementById('packServiceName').value;
			    if(update==""){
					var packSerName = 	document.getElementById('packServiceName').value;
					var mDesc 		= 	document.getElementById('matServiceName').value;
					if(packSerName==""){
						alert("Please Select Package ");
						return false;
					}
					if(mDesc==""){
						alert("Please Select Service ");
						return false;
					}
				}
				var flag="false";
				if (document.getElementById('bomLength').value>=1) {
					var a=document.getElementById('bomLength').value;
					var b;
					for(b=1;b<=a;b++){
						if( (document.getElementById('matDesc'+b).value) ==	(document.getElementById('matServiceName').value) && (document.getElementById('matId'+b).value)!='DROP000021') {
								alert('Record Already there, Update that Record');
								flag="true";
						}
					}
				}
				if(flag!='true'){
					var mId 		= 	document.getElementById('matServiceId').value;
					var mDesc 		= 	document.getElementById('matServiceName').value;
					
					var tbl 		= 	document.getElementById('bomTable');
					var lastRow	 	= 	tbl.rows.length-1;
					var iteration	= 	lastRow+1;
					var row 		= 	tbl.insertRow(iteration); 
					
					var cel1		=	row.insertCell(0);
					var e11 		= 	document.createElement('input');
					e11.type 		= 	'text';
					e11.name 		= 	'matId' + iteration;
					e11.id 			= 	'matId' + iteration;
					e11.readOnly   	=    true;
					e11.value		=	mId;
					e11.size		=	11
					e11.setAttribute('class','input_field_medium validate[required]');
					cel1.appendChild(e11);	
					
					var cel2		=	row.insertCell(1);
					var e12 		= 	document.createElement('input');
					e12.type 		= 	'text';
					e12.name 		= 	'matDesc' + iteration;
					e12.id 			= 	'matDesc' + iteration;
					e12.readOnly   =    true;
					e12.value		=	mDesc;
					e12.size		=	60;
					e12.setAttribute('class','input_field_medium validate[required]');
					cel2.appendChild(e12);	
					
					var cell21 		= 	row.insertCell(2);
					if(mId=='DROP000021'){
						var el21 		= 	document.createElement('SELECT') ;
						el21.name 		= 	'deptId' + iteration;
						el21.id 		= 	'deptId' + iteration;
						el21.className	=	'input_field_sdropdown';
						el21.onchange=function(){checkExisingService(iteration,this.value)};
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el21.options.add(objOption) 
			<% 			try {
							Hashtable ht			=	 util.getDepartmentListByCondition();
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							int id				    =	0; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 				= 	ht.get(id).toString();	%>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el21.options.add(objOption1);
				<%	
			 				}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%>
						cell21.appendChild(el21); 
					}else{
						var el21 		= 	document.createElement('text');
						el21.type		=	'hidden';
						el21.name 		= 	'deptId' + iteration;
						el21.id 		= 	'deptId' + iteration;
						cell21.appendChild(el21);	
					}
					
					var cel211		=	row.insertCell(3);
					var e1211 		= 	document.createElement('input');
					e1211.type 		= 	'text';
					e1211.name 		= 	'quantity' + iteration;
					e1211.id 		= 	'quantity' + iteration;
					e1211.readOnly   =    true;
					e1211.value		=	1;
					e1211.size		=	3;
					e1211.setAttribute('class','input_field_medium validate[required]');
					cel211.appendChild(e1211);	
					//Status
					var cel43 		= 	row.insertCell(4);
					var el43 		= 	document.createElement('SELECT');
					el43.name 		= 	'actFlag' + iteration;
					el43.id 		= 	'actFlag' + iteration;
					el43.className	=	'input_field_mdropdown validate[required]' ;
					
					/* var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	""; */
					var objOption1	=	document.createElement('option') ;  
					objOption1.text	=	"Active"; 
					objOption1.value	=	"1";
					var objOption2	=	document.createElement('option') ;  
					objOption2.text	=	"InActive"; 
					objOption2.value	=	"0";
					
					//el43.options.add(objOption);
					el43.options.add(objOption1);
					el43.options.add(objOption2);
					cel43.appendChild(el43);
					
					var cel31 = row.insertCell(5);
					var el31 = document.createElement('img');
					el31.name = 'del'+ iteration;
					el31.id =  iteration;
					el31.src="images/delete.png";				
					el31.onclick = function(event){deleteConditionRows(event.target.id)};
					cel31.appendChild(el31);	
					
					var cel4		=	row.insertCell(6);
					var e14 		= 	document.createElement('input');
					e14.type 		= 	'hidden';
					e14.name 		= 	'bomid' + iteration;
					e14.id 			= 	'bomid' + iteration;
					cel4.appendChild(e14);	
					
					document.saveForm.bomLength.value	=	iteration;
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
					resetServiceValue();
					document.getElementById("procedureResetBtn").onclick = false;
				}
			}
		    function validatePackage(){
				var packSerName = 	document.getElementById('packServiceName').value;
				var mDesc 		= 	document.getElementById('matServiceName').value;
				if(packSerName==""){
					alert("Please Select Package ");
					return false;
				}
				if(mDesc==""){
					alert("Please Select Service ");
					return false;
				}
				//return true;
			}
		
			 
			function deleteConditionRows(event) {
				var index= event;
				//alert(index);
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('bomTable');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("bomTable").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('matId'+i).id					=	'matId' + j;
											document.getElementById('matId'+j).name					=	'matId' + j;
											document.getElementById('matDesc'+i).id					=	'matDesc' + j;
											document.getElementById('matDesc'+j).name				=	'matDesc' + j;
											document.getElementById('deptId'+i).id					=	'deptId' + j;
											document.getElementById('deptId'+j).name				=	'deptId' + j;
											document.getElementById('actFlag'+i).id					=	'actFlag' + j;
											document.getElementById('actFlag'+j).name				=	'actFlag' + j;
											document.getElementById('quantity'+i).id				=	'quantity' + j;
											document.getElementById('quantity'+j).name				=	'quantity' + j;
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'del' + j;
											document.getElementById(j).onclick						=	function(event){deleteConditionRows(event.target.id)};
											
										}(i));
									}
									document.getElementById('bomLength').value			=	length-2;
									if(document.getElementById('bomLength').value==0){
										document.getElementById("procedureResetBtn").onclick=function(){resetPackServiceValue()};
									}
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('bomLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}

			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#packServiceName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchHealthCheckServices",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 400
						});					
						},
					select: function( event, ui ) {
						$( "#packServiceName" ).val( ui.item.matName);
						$( "#packServiceId" ).val( ui.item.matId);
						document.getElementById("packServiceName").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("packServiceName").value='';
							document.getElementById("packServiceId").value='';
							return false;
						}else{
							document.getElementById("packServiceName").readOnly=true;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.matName +"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetPackServiceValue(){
				document.getElementById('packServiceId').value="";
				document.getElementById('packServiceName').value="";
				document.getElementById('packServiceName').readOnly=false;
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#matServiceName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchServicesForBOM",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$( "#matServiceName" ).val( ui.item.name);
						$( "#matServiceId" ).val( ui.item.id);
						document.getElementById("matServiceName").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("matServiceName").value='';
							document.getElementById("matServiceId").value='';
							return false;
						}else{
							document.getElementById("matServiceName").readOnly=true;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.name +"-"+item.matType+"-"+item.matGrp+"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetServiceValue(){
				document.getElementById('matServiceId').value="";
				document.getElementById('matServiceName').value="";
				document.getElementById('matServiceName').readOnly=false;
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'BOM Created Successfully ', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				loadValues();
			});
			
			
			function loadValues(reset) {
		<%		if(request.getAttribute("bomList") != null) {
			       ArrayList	list		=	(ArrayList)request.getAttribute("bomList");
			       Iterator it				=	list.iterator();
			       int k =1;
			       while(it.hasNext()){
			    	    form	=	(MasterCssdsetTbl)it.next(); 
					    if(form.getMatServiceHeaderSpTblByCssdMaterialId()!=null){   %>
							document.getElementById("matServiceId").value	 =	'<%=form.getMatServiceHeaderSpTblByCssdMaterialId().getMaterialServiceSpId()%>';
	  <%				} %>
			    	   addConditionRows("update");
	  <%				if(form.getMatServiceHeaderSpTblByPackage()!=null){   %>
							document.getElementById("packServiceId").value	 =	'<%=form.getMatServiceHeaderSpTblByPackage().getMaterialServiceSpId()%>';
							document.getElementById("packServiceName").value	 =	'<%=form.getMatServiceHeaderSpTblByPackage().getMaterialDesc()%>';
							document.getElementById("packServiceName").readOnly	=	true;
		<%				}
	   				    if(form.getMatServiceHeaderSpTblByCssdMaterialId()!=null){   %>
							document.getElementById("matId<%=k%>").value	 =	'<%=form.getMatServiceHeaderSpTblByCssdMaterialId().getMaterialServiceSpId()%>';
	  <%				}if(form.getMatServiceHeaderSpTblByCssdMaterialId()!=null){  %>
							document.getElementById("matDesc<%=k%>").value	 =	'<%=form.getMatServiceHeaderSpTblByCssdMaterialId().getMaterialDesc()%>';
	  <%				}if(form.getMasterDepartmentTbl()!=null){  %>
							document.getElementById("deptId<%=k%>").value	 =	'<%=form.getMasterDepartmentTbl().getDeptId()%>';
		<%				}if(form.getQuantity()!=null){  %>
							document.getElementById("quantity<%=k%>").value	 =	'<%=form.getQuantity()%>';
		<%				}if(form.getActiveFlag()!=null){   %>
								document.getElementById("actFlag<%=k%>").value	 =	'<%=form.getActiveFlag()%>';
	 	<%	  			}
						if(k==1){
								if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
									document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
		<%						}else{ %>
									document.getElementById("genBy").value='';
	    <%      	          	}if(form.getGeneratedDate()!=null){ %>
									document.getElementById("genDate").value=	'<%=form.getGeneratedDate()%>';
	    <%      	          	}else{ %>
									document.getElementById("genDate").value=''; 
	    <%     		           	}if(form.getGeneratedTime()!=null){ %>
									document.getElementById("genTime").value=	'<%=form.getGeneratedTime()%>';
	    <%      	          	}else{ %>
									document.getElementById("genTime").value=''; 
	    <%      	          	}if(form.getUpdatedBy()!=null && !form.getUpdatedBy().equals("")){ %>
									document.getElementById("updateBy").value=	'<%=form.getUpdatedBy()%>';
		<%						}else{ %>
									document.getElementById("updateBy").value='';
	    <%      	          	}if(form.getUpdatedDatetime()!=null){ %>
									document.getElementById("updatedTime").value=	'<%=form.getUpdatedDatetime()%>';
	    <%      	          	}else{ %>
									document.getElementById("updatedTime").value=''; 
	    <%      	          	}
    						}
						%>
							document.getElementById("bomid<%=k%>").value	 =	'<%=form.getId()%>';
							document.getElementById("<%=k%>").onclick=false;
	  <%			 k++;
			       }
				}   %>
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Health Check Package Creation</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveBomAction.do" method="post">
						<table width="100%">
							<tr>
								<td align="right">Package Service</td>
								<td>
									<input type="text" class="input_field_medium" name="packServiceName" id="packServiceName">
									<input type="hidden" name="packServiceId"  id="packServiceId">
									<input type="button" id="procedureResetBtn" name="procedureResetBtn" value="Clear" onclick="resetPackServiceValue()"/>
								</td>
							</tr>
							<tr>
								<td align="right">Services</td>
								<td>
									<input type="text" class="input_field_medium" name="matServiceName" id="matServiceName">
									<input type="hidden" name="matServiceId"  id="matServiceId">
									<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/>
									<input type="button" name="add" value="Add" onclick="addConditionRows('');"/>
								</td>
							</tr>
							<tr>
								<td colspan="3">
									<table width="100%">
										<tr>
											<td colspan="3">
												<table width="100%" id="bomTable">
													<tr class="hder" width="100%">
														<th align="center" width="15%">Material Id<span class="mandatory">*</span></th>
														<th align="center" width="30%">Material Description</th>
														<th align="center" width="20%">Dept.</th>
														<th align="center" width="10%">Quantity</th>
														<th align="center" width="15%">Status</th>
														<th align="center" width="10%">Delete</th>
													</tr>		 
												</table>	
											</td>	
										</tr>
									</table>
								</td>
							</tr>
							<tr>
								<td></td>
								<td align="right">
								<% if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" name="update" id="update" value="Update" onclick="set('updateBOM');"/>
								<%  } else{ %>
										<input type="submit" name="save" id="save" value="Save" onclick="set('saveBOM');"/>
							    <%  } %>
									<input type="hidden" name="dispatch" id="dispatch"/>
									<input type="hidden" id="bomLength" name="bomLength" value=""/>
									<input type="hidden" name="genBy" id="genBy"/>
									<input type="hidden" name="genDate" id="genDate"/>
									<input type="hidden" name="genTime" id="genTime"/> 
									<input type="hidden" name="updateBy" id="updateBy"/>
									<input type="hidden" name="updatedTime" id="updatedTime"/>
								</td>
							</tr>
						</table>
				</form>
			</div>
		</div>
	</body>