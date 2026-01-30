<%@ page import="java.util.Iterator"%>
<%@page import="java.util.Hashtable"%>
<%@page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.MasterDietConfTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterDietConfTbl" scope="page" />
	<head>
	<style>
        .pointerEvents{
        pointer-events:none !important;
        }
		</style>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			Utility util = Utility.getInstance();
		%>
			function set(target) {
				 $('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				var formStatus = $('#saveForm').validationEngine('validate');
						if(formStatus) {
				document.saveForm.dispatch.value	=	target;
						document.saveForm.submit();		}		
			}
			
			/*function viewHistory() {
				var value=document.getElementById('dietTypeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Diet Type Code&id='+value+'&tbl=master_diet_type_tbl','127','width=500,height=300');
				targetWin.focus();
			}*/
			function removeAssignValidations() {
				$('#dietGroup').removeClass('validate[required]');
				$('#dietItem').removeClass('validate[required]');
				$('#default').removeClass('validate[required]');
			}
			
			function loadValues123(){
				window.location.href = "dietConfiguration.do";
			}
			function refresh(){
				window.location.reload();
			    return false;
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					ArrayList dietList =(ArrayList)request.getAttribute("formBean");
						if(dietList!=null && dietList.size()>0){
							Iterator dit = dietList.iterator();
							int k = 1;
							while(dit.hasNext()){
								MasterDietConfTbl bean	=	(MasterDietConfTbl)dit.next(); 
								if(k==1){	%>
									$("select[name='dietTypeDesc'] option[value='<%=bean.getMasterDietTypeTbl().getDietTypeId()%>']").attr("selected", true);
									$("select[name='dietTypeDesc'] option[value!='<%=bean.getMasterDietTypeTbl().getDietTypeId()%>']").attr("disabled", true);
							<%	}%>
								addRowToDietTable('load');
								document.getElementById("dietGroupName<%=k%>").value="<%=bean.getMasterItemDietTbl().getMasterDietGroupTbl().getDietGrpDesc().trim()%>";
								document.getElementById("hdietGroupName<%=k%>").value="<%=bean.getMasterItemDietTbl().getMasterDietGroupTbl().getDietGrpId()%>";
							<%	String matName	=	bean.getMasterItemDietTbl().getItemDesc();   %>	
								document.getElementById("dietItemName<%=k%>").value="<%=matName%>";
								document.getElementById("hdietItemName<%=k%>").value="<%=bean.getMasterItemDietTbl().getItemDietId()%>";
								document.getElementById("<%=k%>").onclick=false;
								document.getElementById("hdietConfigId<%=k%>").value="<%=bean.getDietConfId()%>";
							<%	if(bean.getDefaultFlag()==1){%>
									document.getElementById("default<%=k%>").checked=true;
									document.getElementById("default<%=k%>").value=1;
							<%	}else{	%>
									document.getElementById("default<%=k%>").checked=false;
									document.getElementById("default<%=k%>").value=0;
							<%	}	
								k++;
							}	%>//end of while loop
					<%	}
					if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>	
							//document.getElementById("dietTypeDesc").disabled	= 	true;
		<%				}
					} 	
				}	%>
			}//end of functtion	
		
		
		
			
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Diet Plan Configuration', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
			});
			
			function checkingValidationsFirst(){
                                
                                var len        =        document.getElementById("tablelength").value;
                                //alert(len);
                                if(len!=0){
									checkMe2();
                                }else{
                                        alert("Atlest One Row Is Mandatory.");
                                        return false;
                                }
                                
                        }
			
			function addRowToDietTable(val){
				var tbl 		= document.getElementById('dietTable');
				var iteration	= tbl.rows.length;	
				
				if (val !== 'load' && (document.getElementById("dietTypeDesc").value === "" || document.getElementById("dietItem").value === "" || document.getElementById("dietGroup").value === 'Select' || document.getElementById("dietItem").value === 'Select')) {
                    jQuery.blockUI({ 
                    theme: true, 
                    title: 'Diet Plan Configuration', 
                    message: 'Select Diet Type and Diet Item first', 
                    timeout: 2000 
                });
                     return false;
                }
				var b;
				var flag="false";
				if(iteration>1){
					for(b=1;b<iteration;b++){
						if( (document.getElementById('hdietItemName'+b).value) ==	(document.getElementById('dietItem').value))  {
							alert('Record Already there, Update that Record');
							flag="true";
						}
					}
				}
				if(flag!="true"){
					var e = document.getElementById("dietItem");
					var str = e.options[e.selectedIndex].text;
					
					var e1 = document.getElementById("dietGroup");
					var str1 = e1.options[e1.selectedIndex].text;
					
					var row = tbl.insertRow(iteration);
					var cell0 = row.insertCell(0);
					var el0h = document.createElement('input');
					el0h.type = 'hidden';
					el0h.name = 'hdietGroupName' + iteration;
					el0h.id 	= 'hdietGroupName' + iteration;
					el0h.value	= document.getElementById('dietGroup').value;
					var el0 = document.createElement('input');
					el0.type = 'text';
					el0.name = 'dietGroupName' + iteration;
					el0.id 	= 'dietGroupName' + iteration;
					el0.value = str1;
					el0.readOnly=true;
					el0.size=12;
					cell0.appendChild(el0h);
					cell0.appendChild(el0);
					
					var cell1 = row.insertCell(1);
					var el1h = document.createElement('input');
					el1h.type = 'hidden';
					el1h.name = 'hdietItemName' + iteration;
					el1h.id 	= 'hdietItemName' + iteration;
					el1h.value	=	document.getElementById('dietItem').value;
					var el1 = document.createElement('input');
					el1.type = 'text';
					el1.name = 'dietItemName' + iteration;
					el1.id 	= 'dietItemName' + iteration;
					el1.value	=	str;
					el1.readOnly=true;
					cell1.appendChild(el1h);
					cell1.appendChild(el1);
					
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('input');
					el2.type = 'checkbox';
					el2.name = 'default' + iteration;
					el2.id = 'default' + iteration;
					//el2.className	=	'input_field_mdropdown validate[required]';
					el2.value = 0;
					el2.onclick	=	function(){checkDefault(document.getElementById('dietGroupName'+iteration).value,iteration)};
					//el2.style.display='none';
					cell2.appendChild(el2);
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('img');
					el3.id = iteration;
					el3.name = 'del'+iteration;
					el3.src="images/delete.png";
					el3.onclick = function(event){deleteRecordFromDietTable(event.target.id)};
					
					var el3h = document.createElement('input');//for storing Row id while updating..
					el3h.type = 'hidden';
					el3h.name = 'hdietConfigId' + iteration;
					el3h.id   = 'hdietConfigId' + iteration;
					cell3.appendChild(el3h);
					cell3.appendChild(el3);
					
					document.getElementById("tablelength").value=iteration;
				}
				
			}
			
	
		function checkMe() {				
				var length	=	document.getElementById("tablelength").value;				
				var flag=false;		
				var dietGrpName = new Array();					
				var comp = new Array();
				var difference = new Array();	
				var i,j,k ;
				for(i=1;i<=length;i++){	
					dietGrpName.push(document.getElementById("dietGroupName"+i).value);					
					if(document.getElementById('default'+i).checked) {
						flag=true;						
					}
				}		
							
				if(!flag){
					jQuery.blockUI( { 
					  theme:     true, 
					  title:    'Diet', 
					  message:  'Please check atleast one checkbox', 
					  timeout:   2000 
					});
					return false;  
				} 
			 $.unique(dietGrpName);					
				for(j=0;j<dietGrpName.length;j++) {
					for(k=1;k<=length;k++) {
					if((dietGrpName[j]==document.getElementById("dietGroupName"+k).value) && (document.getElementById("default"+k).value==1)){
						comp.push(document.getElementById("dietGroupName"+k).value);	
					}					
				  }					
				}
				 $.unique(comp);
				//alert($(comp).not(dietGrpName).length);
				if(($(comp).not(dietGrpName).length === 0 && $(dietGrpName).not(comp).length === 0 )||( flag==true) ) {
					set('update');
				}else {
					jQuery.grep(dietGrpName, function(el) {
					if ($.inArray(el, comp) == -1) difference.push(el);
					});
					alert("Please select atleast one check box for the following Diet(s): "+difference);
				}
		}	

function checkMe2() {				
				var length	=	document.getElementById("tablelength").value;				
				var flag=false;		
				var dietGrpName = new Array();					
				var comp = new Array();
				var difference = new Array();	
				var i,j,k ;
				for(i=1;i<=length;i++){	
					dietGrpName.push(document.getElementById("dietGroupName"+i).value);					
					if(document.getElementById('default'+i).checked) {
						flag=true;						
					}
				}		
							
				if(!flag){
					jQuery.blockUI( { 
					  theme:     true, 
					  title:    'Diet', 
					  message:  'Please check atleast one checkbox', 
					  timeout:   2000 
					});
					return false;  
				} 
			 $.unique(dietGrpName);					
				for(j=0;j<dietGrpName.length;j++) {
					for(k=1;k<=length;k++) {
					if((dietGrpName[j]==document.getElementById("dietGroupName"+k).value) && (document.getElementById("default"+k).value==1)){
						comp.push(document.getElementById("dietGroupName"+k).value);	
					}					
				  }					
				}
				 $.unique(comp);
				
				if($(comp).not(dietGrpName).length === 0 && $(dietGrpName).not(comp).length === 0 ) {
					set('save');
				}else {
					jQuery.grep(dietGrpName, function(el) {
					if ($.inArray(el, comp) == -1) difference.push(el);
					});
					alert("Please select atleast one check box for the following Diet(s): "+difference);
				}
		}		
		
		
		function checkMe3() {				
				var length	=	document.getElementById("tablelength").value;				
				var flag=false;		
				var dietGrpName = new Array();					
				var comp = new Array();
				var difference = new Array();	
				var i,j,k ;
				for(i=1;i<=length;i++){	
					dietGrpName.push(document.getElementById("dietGroupName"+i).value);					
					if(document.getElementById('default'+i).checked) {
						flag=true;						
					}
				}		
							
				if(!flag){
					jQuery.blockUI( { 
					  theme:     true, 
					  title:    'Diet', 
					  message:  'Please check atleast one checkbox', 
					  timeout:   2000 
					});
					return false;  
				} 
			 $.unique(dietGrpName);					
				for(j=0;j<dietGrpName.length;j++) {
					for(k=1;k<=length;k++) {
					if((dietGrpName[j]==document.getElementById("dietGroupName"+k).value) && (document.getElementById("default"+k).value==1)){
						comp.push(document.getElementById("dietGroupName"+k).value);	
					}					
				  }					
				}
				 $.unique(comp);
				
				if($(comp).not(dietGrpName).length === 0 && $(dietGrpName).not(comp).length === 0 ) {
					set('update');
				}else {
					jQuery.grep(dietGrpName, function(el) {
					if ($.inArray(el, comp) == -1) difference.push(el);
					});
					alert("Please select atleast one check box for the following Diet(s): "+difference);
				}
		}

function deleteRecordFromDietTable(event) {
    var index = event;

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
                    var tbl = document.getElementById('dietTable');
                    var length = tbl.rows.length;
                    if (length > 1) {
                      
                        document.getElementById("dietTable").deleteRow(index);
                      
                        for (var i = parseInt(index) + 1; i < length; i++) {
                            (function(i) {
                                var j = i - 1;
								
                                document.getElementById('hdietGroupName' + i).id = 'hdietGroupName' + j;
                                document.getElementById('hdietGroupName' + j).name = 'hdietGroupName' + j;
                                document.getElementById('dietGroupName' + i).id = 'dietGroupName' + j;
                                document.getElementById('dietGroupName' + j).name = 'dietGroupName' + j;

                                document.getElementById('hdietItemName' + i).id = 'hdietItemName' + j;
                                document.getElementById('hdietItemName' + j).name = 'hdietItemName' + j;
                                document.getElementById('dietItemName' + i).id = 'dietItemName' + j;
                                document.getElementById('dietItemName' + j).name = 'dietItemName' + j;

                                document.getElementById('default' + i).id = 'default' + j;
                                document.getElementById('default' + j).name = 'default' + j;

                                document.getElementById('default' + j).onclick = function(event) {
                                    var checkbox = event.target;
                                    var groupName = document.getElementById('hdietGroupName' + j).value;
                                    checkDefault1(groupName, j);
                                };

                                document.getElementById(i).id = j;
                                document.getElementById(j).name = 'del' + j;
                                document.getElementById(j).onclick = function(event) {
                                    deleteRecordFromDietTable(event.target.id);
                                };
                            })(i);
                        }
                        document.getElementById('tablelength').value = length - 2;
                    }
                    $(this).remove();
                }
            },
            close: function (event, ui) {
                $(this).remove();
                if (document.getElementById('tablelength').value != 0) {
                    document.getElementById(index).onclick = function(event) {
                        deleteRecordFromDietTable(event.target.id);
                    };
                }
            },
            create: function() {
                var dialogElement = $(this);
                var windowWidth = $(window).width();
                var windowHeight = $(window).height();
                var dialogWidth = dialogElement.width();
                var dialogHeight = dialogElement.height();

                var top = (windowHeight - dialogHeight) / 5;
                var left = (windowWidth - dialogWidth) / 2;
                dialogElement.dialog("option", "position", [left, top]);
            }
        });
}
function checkDefault(grpName, iteration) {
    var length = document.getElementById("tablelength").value;
    var temp = 1;
	
    if (document.getElementById("default" + iteration).value == 1) {
        document.getElementById("default" + iteration).checked = false;
        document.getElementById("default" + iteration).value = 0;
    } else {
        
        var defaultCheckedFound = false;

        for (var i = 1; i <= length; i++) {
            if (i != iteration) {
                if (grpName == document.getElementById("dietGroupName" + i).value && document.getElementById("default" + i).checked) {
                    defaultCheckedFound = true;
                    break; 
                }
            }
        }

        if (defaultCheckedFound) {
            alert("Already One Item Is Selected As Default in Diet Group: " + grpName);
            document.getElementById("default" + iteration).checked = false;
            document.getElementById("default" + iteration).value = 0;
            return false; 
        }

        document.getElementById("default" + iteration).checked = true;
        document.getElementById("default" + iteration).value = 1;
    }
}
//Added By Ashok
function checkDefault1(groupName, rowIndex) {
	
	 var tbl = document.getElementById('dietTable');
    var rows = tbl.rows;
	 var so = -1;
   
  
	 var isDuplicate = false;
    if (document.getElementById("default" + rowIndex).value == 1) {
        document.getElementById("default" + rowIndex).checked = false;
        document.getElementById("default" + rowIndex).value = 0;
    }
	else{
     for (var i = 1; i < rows.length; i++) {
			 if (i !== rowIndex) {
            var currentGroupName = document.getElementById('hdietGroupName' + i).value;
            if (currentGroupName == groupName) {
                var defaultCheckbox = document.getElementById('default' + i);
                if (defaultCheckbox.checked) {
                    isDuplicate = true;
                    so = i; 
                    break;
                }
            }
        }
        
       }

        if (isDuplicate) {
            alert("Already One Item Is Selected As Default in Diet Group: " + groupName);
            document.getElementById("default" + rowIndex).checked = false;
            document.getElementById("default" + rowIndex).value = 0;
            return false; 
        }

        document.getElementById("default" + rowIndex).checked = true;
        document.getElementById("default" + rowIndex).value = 1;
	}
	
    
    
}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Diet Plan Configuration</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveDietConfigurationAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Diet Type<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dietTypeDesc" id="dietTypeDesc" class="input_field_mdropdown validate[required]">	
									<option  value="">Select</option>
									<% try{
											Hashtable ht	=	util.getDietTypeByActiveStatus();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int dietId=0;
											if(form.getMasterDietTypeTbl() != null) {
												 dietId		=	form.getMasterDietTypeTbl().getDietTypeId(); 
											}
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id==dietId){ %>
												<option selected="true" value="<%=id%>" > <%=desc%></option>
											<%  	}	else {  %>
												   <option value="<%=id%>" > <%=desc%></option>
											 <%     }	
											} 
										}catch(Exception ex){ex.printStackTrace();} %>
								</select>
								<input type="submit" id="search" name="search" value="Fetch Details" onclick="removeAssignValidations();set('search')"/>
							</td>
						</tr>
						<tr>
							<td align="right">Diet Group<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dietGroup" id="dietGroup" class="input_field_mdropdown validate[required]" onchange="getDietItems(document.getElementById('dietGroup').value,'dietItem')">	
									<option  value="">Select</option>
									<% try{
											Hashtable ht	=	util.getFoodGroup();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int foodId=0;
											 if(form.getMasterItemDietTbl() != null) {
												 foodId		=	form.getMasterItemDietTbl().getMasterDietGroupTbl().getDietGrpId(); 
											}
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id==foodId){ %>
												<option selected="true" value="<%=id%>" > <%=desc%></option>
											<%  	}	else {  %>
												   <option value="<%=id%>" > <%=desc%></option>
											 <%     }	
											} 
										}catch(Exception ex){ex.printStackTrace();} %>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Diet Items<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dietItem" id="dietItem" class="input_field_mdropdown validate[required]">	
									<option  value="">Select</option>
									<% try{
											Hashtable ht	=	util.getMasterDietItemsTbl();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int foodId=0;
											 if(form.getMasterItemDietTbl() != null) {
												 foodId		=	form.getMasterItemDietTbl().getMasterDietGroupTbl().getDietGrpId(); 
											}
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id==foodId){ %>
												<option selected="true" value="<%=id%>" > <%=desc%></option>
											<%  	}	else {  %>
												   <option value="<%=id%>" > <%=desc%></option>
											 <%     }	
											} 
										}catch(Exception ex){ex.printStackTrace();} %>
								</select>
							</td>
						</tr>
					</table>
					<table id ="dietTable" width="100%">
						<thead>
							<tr class="hder" >
								<th>Food Group</th>
								<th>Diet Item</th>
								<th>Default</th>
								<th>Delete</th>
							</tr>
						</thead>
						<input name="tablelength" id="tablelength" type="hidden" value="" />
					</table>
					<table width ="100%">
						<tr align="right">
							<td>
								<input type ="button" name="add" id="add" value="Add" onclick="addRowToDietTable('save')">
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
									<!--	<input type="button" value="View History" onclick="viewHistory()"> -->
										<input type="button" id="update" name="update" value="Update" class="addPointerEvents" onclick="removeAssignValidations(),checkMe3();" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="refresh();"/>
					<%				}
								} else {	%>
									<input type="button" id="save" name="save"  value="Save"  class="addPointerEvents" onclick="checkingValidationsFirst();" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="dietTypeId" name="dietTypeId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>