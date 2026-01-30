<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.bean.MasterTestPanelTbl"%>
<%@page import="java.util.Hashtable"%>
<%@page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterTestPanelTbl" scope="page" />
<% Utility util = Utility.getInstance(); %>
	<head>
		<title>..:: Neura - Test Panel ::..</title>
		<script>
		<%
	         SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	         SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
         %>
			function set(target) {
				var formStatus = $('#saveForm').validationEngine('validate');
				document.saveForm.dispatch.value	=	target;
				var flag = changeStatus();
				if(target == 'savePanel'){
					var tbl 		= 	document.getElementById('bomTable').rows.length;
					if(tbl <= 1){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Panel Creation', 
							message:  'Please add atleast one test/test group to save test panel', 
							timeout:   2000 
						});
						return false;
					}
				}
				if(flag && formStatus)
					$('#saveForm')[0].submit();
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine(); // for non ajax calls
			});
			
			function addConditionRows(update) {
			    if(update==""){
					var packSerName = 	document.getElementById('packServiceName').value;
					var mDesc 		= 	document.getElementById('matServiceName').value;
					if(packSerName==""){
						alert("Please Select Panel ");
						return false;
					}
					if(mDesc==""){
						alert("Please Select Service ");
						return false;
					}
				}
					var mId 		= 	document.getElementById('matServiceId').value;
					var mDesc 		= 	document.getElementById('matServiceName').value;
					var tbl 		= 	document.getElementById('bomTable');
					var lastRow	 	= 	tbl.rows.length-1;
					var iteration	= 	lastRow+1;
					var row 		= 	tbl.insertRow(iteration); 
					
					var cel1		=	row.insertCell(0);
					var e11 		= 	document.createElement('input');
					e11.type 		= 	'hidden';
					e11.name 		= 	'matId' + iteration;
					e11.id 			= 	'matId' + iteration;
					e11.readOnly   	=    true;
					e11.value		=	mId;
					e11.size		=	11
					//e11.setAttribute('class','input_field_medium validate[required]');
					cel1.appendChild(e11);	
				
					//  var cel2		=	row.insertCell(1);
					var e12 		= 	document.createElement('input');
					e12.type 		= 	'text';
					e12.name 		= 	'matDesc' + iteration;
					e12.id 			= 	'matDesc' + iteration;
					e12.readOnly   =    true;
					e12.value		=	mDesc;
					e12.size		=	80;
					//e12.maxlength   = 80;
					e12.setAttribute('class','input_field_medium validate[required]');
					cel1.appendChild(e12);	
				
				
					//var cel51		=	row.insertCell(3);
					var cel51		=	row.insertCell(1);
					var e151 		= 	document.createElement('input');
					e151.type 		= 	'text';
					e151.name 		= 	'rank' + iteration;
					e151.id 		= 	'rank' + iteration;
					e151.size		=	3;
					e151.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers],maxSize[3]]');
					cel51.appendChild(e151);	
					
					var cel43 		= 	row.insertCell(2);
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
					el43.onchange=function (){changeStatus(iteration)};
					cel43.appendChild(el43);
					
				
					var cel3 = row.insertCell(3);
					var el3 = document.createElement('img');
					el3.name = 'del'+ iteration;
					el3.id =  iteration;
					el3.src="images/delete.png";				
					el3.onclick = function(event){deleteConditionRows(event.target.id)};
					cel3.appendChild(el3);	
					
					//var cel4		=	row.insertCell(4);
					var e14 		= 	document.createElement('input');
					e14.type 		= 	'hidden';
					e14.name 		= 	'bomid' + iteration;
					e14.id 			= 	'bomid' + iteration;
					cel43.appendChild(e14);	
												
					document.saveForm.bomLength.value	=	iteration;
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
					resetServiceValue();
					document.getElementById("procedureResetBtn").onclick = false;
			}
			
			function changeStatus(it){
				var tbl 		= 	document.getElementById('bomLength').value;
				var flag = false;
				for( var i=1;i<=tbl;i++){
					 if(document.getElementById('actFlag'+i)!=null && document.getElementById('actFlag'+i).value == '1')
						 flag =  true;
				}
				if(flag == false){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Panel Creation',
						message:  'Atlease one active service should be there', 
						timeout:   2000 
					});
					if(it!=null && it!="")
						document.getElementById('actFlag'+it).value = '1';
					flag = false;
				}
				return flag;
			}
		    function validatePackage(){
				var packSerName = 	document.getElementById('packServiceName').value;
				var mDesc 		= 	document.getElementById('matServiceName').value;
				if(packSerName==""){
					alert("Please Select Panel ");
					return false;
				}
				if(mDesc==""){
					alert("Please Select Service ");
					return false;
				}
			}
		
			 
			/*function deleteConditionRows(event) {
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
											document.getElementById('rank'+i).id					=	'rank' + j;
											document.getElementById('rank'+j).name					=	'rank' + j;
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'del' + j;
											document.getElementById(j).onclick						=	function(event){deleteConditionRows(event.target.id)};
										}(i));
									}
									document.getElementById('bomLength').value			=	length-2;
									if(document.getElementById('bomLength').value==0){
										document.getElementById("procedureResetBtn").onclick=function(){resetPackServiceValue()};
									}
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
			}*/
				 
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
											document.getElementById('rank'+i).id					=	'rank' + j;
											document.getElementById('rank'+j).name					=	'rank' + j;
											document.getElementById('actFlag'+i).id					=	'actFlag' + j;
											document.getElementById('actFlag'+j).name				=	'actFlag' + j;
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
					source: "ajaxAction.do?dispatch=searchPanelServices",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 400
						});					
						},
					select: function( event, ui ) {
						var jqxhr = $.post("ajaxAction.do?dispatch=checkTestPanelAvailable&packServiceId="+ui.item.matId+"&testOrPanel=panel", {type: "data",success: function (data){} })
						.done(function(responseText) { 
							if(responseText == "true") {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Panel Creation',
									message:  'Panel Already Created', 
									timeout:   2000 
								});
								$( "#packServiceName" ).val("");
								$( "#packServiceId" ).val("");
								document.getElementById("packServiceName").readOnly=false;
								return false;
							}else{
								$( "#packServiceName" ).val( ui.item.matName);
								$( "#packServiceId" ).val( ui.item.matId);
								document.getElementById("packServiceName").readOnly=true;
								return false;
							}	
						})
						
						
						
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
					}if (event.keyCode === 13) {//enter button
    				    event.keyCode = 0;
    					return false;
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
				$( "#matServiceName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchTestAndGrpServices",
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
					if (event.keyCode === 13) {//enter button
    				    event.keyCode = 0;
    					return false;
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
			            title:    'Panel Created Successfully ', 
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
			       int k =	1;
			       while(it.hasNext()){
			    	    form	=	(MasterTestPanelTbl)it.next(); 
					   		 if(form.getMsMatServiceHeaderSpTblByMaterialServiceTest()!=null){   %>
							document.getElementById("matServiceId").value	 =	'<%=form.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialServiceSpId()%>';
		<%					} %>
							addConditionRows("update");
		<%					if(form.getMsMatServiceHeaderSpTblByMaterialServicePanel()!=null){   %>
								document.getElementById("packServiceId").value	     =	'<%=form.getMsMatServiceHeaderSpTblByMaterialServicePanel().getMaterialServiceSpId()%>';
								document.getElementById("packServiceName").value	 =	'<%=form.getMsMatServiceHeaderSpTblByMaterialServicePanel().getMaterialDesc()%>';
								document.getElementById("packServiceName").readOnly	 =	true;
					    
		<%					}if(form.getMsMatServiceHeaderSpTblByMaterialServiceTest()!=null){   %>
								document.getElementById("matId<%=k%>").value	 =	'<%=form.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialServiceSpId()%>';
								document.getElementById("matDesc<%=k%>").value	 =	'<%=form.getMsMatServiceHeaderSpTblByMaterialServiceTest().getMaterialDesc()%>';
	    <%					} if(form.getRank()!=null){   %>
								document.getElementById("rank<%=k%>").value	 =	'<%=form.getRank()%>';
		<%					}if(form.getActiveFlag()!=null){   %>
								document.getElementById("actFlag<%=k%>").value	 =	'<%=form.getActiveFlag()%>';
	 	<%	  				}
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
	    <%      	          	}
    						}
						 %>
							document.getElementById("bomid<%=k%>").value	 =	'<%=form.getTestPanelId()%>';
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
					<h3>Panel Creation</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="savePanelAction.do" method="post">
					<table width="100%">
						<tr>
							<td align="right">Panel Service</td>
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
												<!--	<th align="center" width="15%">MaterialId<span class="mandatory">*</span></th> -->
													<th align="center" width="60%">Material Description</th>
													<th align="center" width="30%">Order</th>
													<th align="center" width="30%">Status</th>
													<th align="center" width="20%">Delete</th>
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
									<input type="button" name="update" id="update" value="Update" onclick="set('updatePanel');"/>
							<%  } else{ %>
									<input type="button" name="save" id="save" value="Save" onclick="set('savePanel');"/>
							<%  } %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="bomLength" name="bomLength" value=""/>
								<input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="genTime" id="genTime"/> 
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>