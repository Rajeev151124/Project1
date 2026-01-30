<%@page import="java.util.Iterator"%>
<%@ page import="org.hibernate.Session" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MasterTestgroupTestTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterTestgroupTestTbl" scope="page" />
<% Utility util = Utility.getInstance(); %>
	<head>
		<title>..:: Neura - Test Group ::..</title>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		 <%
	         SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	         SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
         %>
			function set(target) {
				var formStatus = $('#saveForm').validationEngine('validate');
				document.saveForm.dispatch.value	=	target;
				var flag = changeStatus();
				if(target == 'saveTestPanel'){
					var tbl 		= 	document.getElementById('testPanelTable').rows.length;
					if(tbl <= 1){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'SUB HEADING STATUS', 
							message:  'Please add atleast one test to save test group', 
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
						alert("Please Select Group ");
						return false;
					}
					if(mDesc==""){
						alert("Please Select Test ");
						return false;
					}
				}
				var flag="false";
				if (document.getElementById('testPanelLength').value>=1) {
					var a=document.getElementById('testPanelLength').value;
					var b;
					for(b=1;b<=a;b++){
						if( (document.getElementById('matDesc'+b).value) ==	(document.getElementById('matServiceName').value) ) {
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
				if(flag!='true'){
					var mId 		= 	document.getElementById('matServiceId').value;
					var mDesc 		= 	document.getElementById('matServiceName').value;
					
					var tbl 		= 	document.getElementById('testPanelTable');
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
					
					//var cel2		=	row.insertCell(1);
					var e12 		= 	document.createElement('input');
					e12.type 		= 	'text';
					e12.name 		= 	'matDesc' + iteration;
					e12.id 			= 	'matDesc' + iteration;
					e12.readOnly   =    true;
					e12.value		=	mDesc;
					e12.size		=	80;
					e12.setAttribute('class','input_field_medium validate[required]');
					cel1.appendChild(e12);	
					//sub heading
					var cel4 		= 	row.insertCell(1);
					var el4 		= 	document.createElement('SELECT');
					el4.name 		= 	'subHeadDesc' + iteration;
					el4.id 			= 	'subHeadDesc' + iteration;
					el4.className	=	'input_field_mdropdown' ;
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el4.options.add(objOption);
					el4.onfocus		=	function(){getSubPanelList(this.id)};
				<% 	try {
						Hashtable ht		=	util.getSubHeadingList();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	Integer.parseInt(listOfIds.get(i).toString());
							desc 			= 	ht.get(id).toString();	  %>
							var objOption1 	= 	document.createElement('option') ;
							objOption1.text	=	"<%=desc%>"; 
							objOption1.value=	"<%=id%>";
							el4.options.add(objOption1) ;	
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cel4.appendChild(el4);

					var cel51		=	row.insertCell(2);
					var e151 		= 	document.createElement('input');
					e151.type 		= 	'text';
					e151.name 		= 	'rank' + iteration;
					e151.id 		= 	'rank' + iteration;
					e151.size		=	3;
					
					e151.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers],maxSize[3]]');
					e151.onblur = function(event){checkConditionForValidation(iteration)};
					
					cel51.appendChild(e151);	
					
					var cel43 		= 	row.insertCell(3);
					var el43 		= 	document.createElement('SELECT');
					el43.name 		= 	'actFlag' + iteration;
					el43.id 		= 	'actFlag' + iteration;
					el43.className	=	'input_field_mdropdown validate[required]' ;
					
					/* var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	""; */
					var objOption1	=	document.createElement('option') ;  
					objOption1.text	=	"Active"; 
					objOption1.value=	"1";
					var objOption2	=	document.createElement('option') ;  
					objOption2.text	=	"InActive"; 
					objOption2.value=	"0";
					
					//el43.options.add(objOption);
					el43.options.add(objOption1);
					el43.options.add(objOption2);
					el43.onchange=function (){changeStatus(iteration)};
					cel43.appendChild(el43);
					
					var cel3 = row.insertCell(4);
					var el3 = document.createElement('img');
					el3.name = 'del'+ iteration;
					el3.id =  iteration;
					el3.src="images/delete.png";				
					el3.onclick = function(event){deleteConditionRows(event.target.id)};
					cel3.appendChild(el3);	
					
					var cel5		=	row.insertCell(5);
					var e15 		= 	document.createElement('input');
					e15.type 		= 	'hidden';
					e15.name 		= 	'bomid' + iteration;
					e15.id 			= 	'bomid' + iteration;
					cel5.appendChild(e15);	
					
					document.saveForm.testPanelLength.value	=	iteration ;
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
					resetServiceValue();
					document.getElementById("procedureResetBtn").onclick = false;
				}
			}
			function changeStatus(it){
				var tbl 		= 	document.getElementById('testPanelLength').value;
				var flag = false;
				for( var i=1;i<=tbl;i++){
					 if(document.getElementById('actFlag'+i)!=null && document.getElementById('actFlag'+i).value == '1')
						 flag =  true;
				}
				if(flag == false){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'SUB HEADING STATUS',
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
					alert("Please Select Test Group ");
					return false;
				}
				if(mDesc==""){
					alert("Please Select Test ");
					return false;
				}
			}
			function checkConditionForValidation(itration){
			var tbl 		= 	document.getElementById('testPanelLength').value;
			 for( var i=1;i<=tbl;i++){
				if(document.getElementById('rank'+i).value!="" && i!=itration){
					if(document.getElementById('rank'+itration) != null && document.getElementById('rank'+i) != null && 
							document.getElementById('rank'+i).value== document.getElementById('rank'+itration).value){
						alert("select Another order id");
						document.getElementById('rank'+itration).value='';
						return true;
					}
				 }
			  }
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
								var tbl 		= 	document.getElementById('testPanelTable');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("testPanelTable").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('matId'+i).id					=	'matId' + j;
											document.getElementById('matId'+j).name					=	'matId' + j;
											document.getElementById('matDesc'+i).id					=	'matDesc' + j;
											document.getElementById('matDesc'+j).name				=	'matDesc' + j;
											document.getElementById('subHeadDesc'+i).id				=	'subHeadDesc' + j;
											document.getElementById('subHeadDesc'+j).name			=	'subHeadDesc' + j;
											document.getElementById('rank'+i).id					=	'rank' + j;
											document.getElementById('rank'+j).name					=	'rank' + j;
											document.getElementById('rank'+j).onblur 				= 	function(event){checkConditionForValidation(j)};
											document.getElementById('actFlag'+i).id					=	'actFlag' + j;
											document.getElementById('actFlag'+j).name				=	'actFlag' + j;
											document.getElementById('actFlag'+j).onchange			=	function (){changeStatus(j)};
											document.getElementById(i).id							=	j;
											document.getElementById(j).name							=	'del' + j;
											document.getElementById(j).onclick						=	function(event){deleteConditionRows(event.target.id)};
											
										}(i));
									}
									document.getElementById('testPanelLength').value			=	length-2;
									if(document.getElementById('testPanelLength').value==0){
										document.getElementById("procedureResetBtn").onclick=function(){resetPackServiceValue()};
									}
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('testPanelLength').value != 0){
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
					source: "ajaxAction.do?dispatch=searchTestGroupServices",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 400
						});					
						},		
					select: function( event, ui ) {
						var jqxhr = $.post("ajaxAction.do?dispatch=checkTestPanelAvailable&packServiceId="+ui.item.testGrpId+"&testOrPanel=group", {type: "data",success: function (data){} })
						.done(function(responseText) { 
							if(responseText == "true") {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'TEST GROUP',
									message:  'Test Group Already Created', 
									timeout:   2000 
								});
								$( "#packServiceName" ).val("");
								$( "#packServiceId" ).val("");
								document.getElementById("packServiceName").readOnly=false;
								return false;
							}else{
								$( "#packServiceName" ).val( ui.item.testGrpDesc);
								$( "#packServiceId" ).val( ui.item.testGrpId);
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
						this.value = previousValue;
					} else {
						previousValue = this.value;
					}
					if (event.keyCode === 13) {//enter button
    				    event.keyCode = 0;
    					return false;
                    }
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.testGrpDesc +"</a>" )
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
					minLength: 2,
					source: "ajaxAction.do?dispatch=searchTestServices",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$( "#matServiceName" ).val( ui.item.testDesc);
						$( "#matServiceId" ).val( ui.item.testId);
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
					.append( "<a>" + item.testDesc +"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetServiceValue(){
				document.getElementById('matServiceId').value="";
				document.getElementById('matServiceName').value="";
				document.getElementById('matServiceName').readOnly=false;
			}
			
			//modular div
			function reasonForCanc(){
					$('#dialog-form').empty();
					var hElement = document.createElement("h3");
						hElement.innerHTML ="Sub Header";
					var divTag1 = document.createElement("div");
						divTag1.className = 'formContainer';
					var ccLabel = document.createElement("div");
						ccLabel.className = 'label';
						ccLabel.innerHTML = "Sub Heading";
					var divTag2 = document.createElement("div");
						divTag2.className = 'formContainer';
					var ccElement = document.createElement("input");
						ccElement.setAttribute("type", "text");
						ccElement.setAttribute("name", "reason");
						ccElement.setAttribute("id", "reason");
					ccLabel.appendChild(ccElement);
					divTag1.appendChild(ccLabel);
					$('#dialog-form').append(divTag1);
					$( "#dialog-form" ).dialog( "open" );
			}

			$(function() {
				$( "#dialog-form" ).dialog({
					autoOpen: false,
					height: 180,
					width: 350,
					modal: true,
					buttons: {
						Cancel: function() {
							$( this ).dialog( "close" );
						},
						"OK": function() {
							var jqxhr = $.post("searchTestPanelAction.do?dispatch=saveHeaderData", {type: "data", subHeader:document.getElementById("reason").value,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "success"){
									jQuery.blockUI({ 
										theme:     true,
										title:    'TEST GROUP',
										message:  'Test Group Already Created',
										timeout:   3000 
									});
								}else{
									jQuery.blockUI({ 
									theme:     true, 
									title:    'TEST GROUP',
									message:  'Test Group Already Created', 
									timeout:   3000 
								});
								}
							})
							$( this ).dialog( "close" );
							}	
					},
					close: function() {
					
					}
				});
			})
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'TEST GROUP ', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				loadValues();
			});
			
			function loadValues(reset) {
		    <%	   if(request.getAttribute("bomList") != null) {
			         ArrayList	list		=	(ArrayList)request.getAttribute("bomList");
			         Iterator it				=	list.iterator();
			         int k =1;
			       while(it.hasNext()){
			    	 form	=	(MasterTestgroupTestTbl)it.next(); %>
			    	 addConditionRows("update");
	        <%	   if(form.getMasterTestgroupTbl()!=null){   %>
			          document.getElementById("packServiceId").value	 =	'<%=form.getMasterTestgroupTbl().getTestgroupId()%>';
					  document.getElementById("packServiceName").value	 =	'<%=form.getMasterTestgroupTbl().getTestGroupDesc()%>';
					  document.getElementById("packServiceName").readOnly	=	true;
		    <%	   }if(form.getMasterTestTbl()!=null){   %>
					  document.getElementById("matId<%=k%>").value	 =	'<%=form.getMasterTestTbl().getTestId()%>';
					  document.getElementById("matDesc<%=k%>").value	 =	'<%=form.getMasterTestTbl().getTestDesc()%>';
	        <%	   }if(form.getMasterSubPanelTbl()!=null){   %>
					  document.getElementById("subHeadDesc<%=k%>").value	 =	'<%=form.getMasterSubPanelTbl().getSubPanelId()%>';
	        <%	   }if(form.getRank()!=null){   %>
					  document.getElementById("rank<%=k%>").value	 =	'<%=form.getRank()%>';
            <%	   }  %>
                      document.getElementById("bomid<%=k%>").value	 =	'<%=form.getTestgroupTestId()%>';
			          document.getElementById("<%=k%>").onclick=false;
	        <%    if(form.getActiveFlag()!=null){   %>
					  document.getElementById("actFlag<%=k%>").value	 =	'<%=form.getActiveFlag()%>';
            <%	   }
                if(k==1){
        		    if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
                       document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
           <%     }else{ %>
                      document.getElementById("genBy").value='';
           <%     }if(form.getGeneratedDate()!=null){ %>
                      document.getElementById("genDate").value=	'<%=form.getGeneratedDate()%>';
           <%     }else{ %>
                      document.getElementById("genDate").value=''; 
           <%     }if(form.getGeneratedTime()!=null){ %>
                      document.getElementById("genTime").value=	'<%=form.getGeneratedTime()%>';
           <%     }else{ %>
                      document.getElementById("genTime").value=''; 
           <%     }  
            	
			    }
                k++;
				}
			   }  %>
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Test Group Creation</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveTestPanelAction.do" method="post">
					<table width="100%">
						<tr>
							<td align="right">Test Group</td>
							<td>
								<input type="text" class="input_field_medium" name="packServiceName" id="packServiceName">
								<input type="hidden" name="packServiceId"  id="packServiceId">
								<input type="button" id="procedureResetBtn" name="procedureResetBtn" value="Clear" onclick="resetPackServiceValue()"/>
							</td>
						</tr>
						<tr>
							<td align="right">Tests</td>
							<td>
								<input type="text" class="input_field_medium" name="matServiceName" id="matServiceName">
								<input type="hidden" name="matServiceId"  id="matServiceId">
								<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/>
								<input type="button" name="add" value="Add" onclick="addConditionRows('');"/>
								<input type="button" name="add" value="Sub Heading" onclick="reasonForCanc();"/>
								
							</td>
						</tr>
						<tr>
							<td colspan="3">
								<table width="100%">
									<tr>
										<td colspan="3">
											<table width="100%" id="testPanelTable">
												<tr class="hder" width="100%">
									<!--				<th align="center" width="20%">TestId<span class="mandatory">*</span></th> -->
													<th align="center" width="50%">Test Name</th>
												    <th align="center" width="30%">Sub Heading</th>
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
									<input type="button" name="update" id="update" value="Update" onclick="set('updateTestPanel');"/>
							<%  } else{ %>
									<input type="button" name="save" id="save" value="Save" onclick="set('saveTestPanel');"/>
							<%  } %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="testPanelLength" name="testPanelLength" value=""/>
								<input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="genTime" id="genTime"/> 
								
							</td>
						</tr>
					</table>
					<div id="dialog-form" title="sub Heading"></div>
				</form>
			</div>
		</div>
	</body>