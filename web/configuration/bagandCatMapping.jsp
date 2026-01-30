<%@ page import="com.cgsl.neura.bean.BagCategoryMappingTbl" %>
<%@ page import="com.cgsl.neura.bean.BagCategoryMappingItemTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="java.util.Iterator"%>
<%
			Utility util = Utility.getInstance();	
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		
%>
<head>
		<script>
		
			function set(target){
				document.saveForm.dispatch.value=target;
					}
				
				function validateBeforeSave() {
  		 		 var fileTableLength = document.getElementById('fileTableLength').value;   
   				 if (fileTableLength == 0) {
       				 alert("Please add at least one row before saving.");
       				 return false;  
    					}
   					 return true;  
						}
			
				function addFileRows() {
					var dropData = document.getElementById('bcc').value;
					var weight = document.getElementById('Weight').value;					
					var mlastRow	=	document.getElementById('fileTable').rows.length;
					var tbl 		= 	document.getElementById('fileTable');
					var lastRow 	= 	tbl.rows.length;
					var iteration 	= 	lastRow-1;
				
					var row 		= 	tbl.insertRow(lastRow);
					if(lastRow ==0)
						$(row).addClass('hder');
					if(mlastRow==0) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No.');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Bag Color Code');
					cell1.appendChild(textNode);
				
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Waste Categories');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Delete');
					cell3.appendChild(textNode);
					
					var iteration = 0;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('fileTableLength').value=iteration+1;
				if(mlastRow>=0) {
					var cell0 = row.insertCell(0);
					var el0=document.createElement("div");
					el0.style.width='10px';
					el0.id="sno"+iteration;
					el0.name="sno"+iteration;
					var textNode = document.createTextNode(iteration+1);
					el0.appendChild(textNode);
					cell0.appendChild(el0);
					
					var cell1 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'bcc' + iteration;
					el2.id = 'bcc' + iteration;
					if(dropData != '' ){
						el2.value =  dropData;
					}else{
					el2.value	= '';
						
					}
					cell1.appendChild(el2);
					
					var cell2 = row.insertCell(2);
					var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'Weight' + iteration;
					el3.id = 'Weight' + iteration;
					if(weight != '' ){
						el3.value =  weight;
					}else{
					el3.value	= '';
						
					}
					cell2.appendChild(el3);
				
					var cell3 = row.insertCell(3);
					var el6 = document.createElement('img');
					el6.name = 'del' + iteration;
					el6.id = 'del' + iteration;
					el6.src="images/delete.png";
					el6.onclick = function(){deleteRecordFromTable(iteration+1)};
					cell3.appendChild(el6);
					
					var el71 = document.createElement('input') ;
					el71.type="hidden";
					el71.name = 'bcmItemId' + iteration;
					el71.id = 'bcmItemId' + iteration;
					cell3.appendChild(el71);
					
					
				}	
				
				$("#saveForm").validationEngine();	
			}
			
			function deleteRecordFromTable(index) {
					if (typeof bmwItemId !== 'undefined' && bmwItemId !== "") {
					document.getElementById('del' + ind).disabled = true; // Disable the delete button
					return; 
				}
				var ind=parseInt(index)-1;
				document.getElementById('del' + ind).onclick			=	"";
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
								document.getElementById('del' + ind).onclick			=	function(){deleteRecordFromTable(index)};
							},
							Yes: function () {
								var length  	= 	document.getElementById('fileTableLength').value;
								document.getElementById("fileTable").deleteRow(index);
								for(var i=index;i< length; i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('bcc'+i).id		=	'bcc' + j;
										document.getElementById('bcc'+j).name	=	'bcc' + j;
										document.getElementById('Weight'+i).id		=	'Weight' + j;
										document.getElementById('Weight'+j).name	=	'Weight' + j;
										document.getElementById('del' + i).id				=	'del' + j;
										document.getElementById('del' + j).name				=	'del' + j;
										document.getElementById('sno' + i).id				=	'sno' + j;
										document.getElementById('sno' + j).name				=	'sno' + j;
										document.getElementById('sno' + j).innerHTML 		=	j+1;
										document.getElementById('del' + j).onclick			=	function(){deleteRecordFromTable(j+1)};
										
									}(i));
								}
								document.getElementById('fileTableLength').value				=	length-1;
								if(document.getElementById('fileTableLength').value == -1) {
									document.getElementById("fileTable").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('fileTableLength').value != 0){
								document.getElementById('del' + ind).onclick			=	function(){deleteRecordFromTable(index)};
							}
						}
					});
			}
			function loadValues(){
			<%	if(request.getAttribute("RoleItmes")!=null){
						ArrayList al=null;
						al=(ArrayList)request.getAttribute("RoleItmes");
						BagCategoryMappingItemTbl acit = null;
						
						Iterator listIt = al.iterator();
						int k=0;
						while(listIt.hasNext()){%>
						addFileRows();
							<%acit = (BagCategoryMappingItemTbl)listIt.next();
							
							if(acit.getBagCategoryMappingTbl()!=null){%>
								document.getElementById('bcmId').value='<%=acit.getBagCategoryMappingTbl().getBcmId()%>';
							<%}
							if(acit.getBagCategoryMappingTbl()!=null){%>
								document.getElementById('bcc').value='<%=acit.getBagCategoryMappingTbl().getBagColorCode()%>';
								$('#bcc').attr("disabled", 'disabled');
							<%}
							if(acit.getBagColorCode()!=null){%>
								document.getElementById('bcc'+'<%=k%>').value='<%=acit.getBagColorCode()%>';
								//alert('<%=acit.getBagColorCode()%>');
								document.getElementById('bcc'+'<%=k%>').readOnly = true;
							<%}
							if(acit.getWasteQty()!=null){%>
							
								document.getElementById('Weight'+'<%=k%>').value='<%=acit.getWasteQty()%>';
								
							<%}
							if(acit.getBcmItemId()!=null){%>
							
								document.getElementById('bcmItemId'+'<%=k%>').value='<%=acit.getBcmItemId()%>';
								
							<%}
							k++;%>
							
				
						<%}%>
					<%}%>
			}
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				loadValues();
					
				<%if(request.getAttribute("status")!=null){
					String msg = request.getAttribute("status").toString();%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Bag and Category Mapping Successfully', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
					
				<%}%>				
			});			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>BMW Waste Management</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="bagandCatMappingAction.do" method="post">
					<table width="100%">			
						<tr width="100%">
							<td width="35%" align="right">Bag Color Code<span class="mandatory">*</span> </td>
							<td width="65%">
								<select id="bcc" name="bcc" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
								<option value="RED">RED</option>
								<option value="YELLOW">YELLOW</option>
								<option value="BLUE">BLUE</option>
								<option value="WHITE">WHITE</option>
								</select>
							</td>
							<td width="">
							<input type="submit" name="search" value="Fetch" id="search" onclick="set('searchBagCategoryMapping');"/>
							</td>							
						</tr>						
					<tr>
							<td width="49%" align="right">Waste Categories </td>
							<td ><input type="text" id="Weight" name="Weight" class="input_field_medium"/>
							</td>
						</tr>   
						<tr>
						<td width="35%"></td>
						<td width="65%">
						
						<input type="button" name="addrow" value="Add Row" id="addrow" onclick="addFileRows()"/> </td>						</td>
						
						</tr>									
						<tr id="tfile">
					<td colspan="2">
						<table id="fileTable" name="fileTable" width="100%" border="0">	
						<input type="hidden" id="fileTableLength" name="fileTableLength" value="0"/>
						</table>
						
					</td>
				</tr>	
			<tr>
								<TH class=tblFooters align=right  colSpan=2>
									<%	if(request.getAttribute("buttonText") != null) {
										if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" name="update" id="update" value="Update" onClick="set('updateBagCategoryMapping');">
									<%	}
									} else {	%>
									<input name="save" type="submit" id="save" value="Save" onclick="return validateBeforeSave() && set('saveBagCategoryMapping');"/>
									<%	}%>
								<input name="reset" type="submit" style="display:none" value="Reset" id="reset" onclick="resetAssignValidations();set('reset');"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="bcmId" id="bcmId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</TH>  
						</tr>
					</table>
				</form>			
			</div>
		</div>
	</body>