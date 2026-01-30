<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.BMWFloorwiseItemTbl"%>
<%@ page import="com.cgsl.neura.bean.BMWFloorwiseHeaderTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<% Utility util = Utility.getInstance(); 
UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
int locationId = user.getMasterLocationTbl().getLocationId();%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.BMWFloorwiseHeaderTbl" scope="page" />
<jsp:useBean id="form" class="com.cgsl.neura.bean.BMWFloorwiseItemTbl" scope="page" />

	<head>
	<style>
                .pointerEvents{
                pointer-events:none !important;
                }
	</style>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
		
		document.addEventListener("DOMContentLoaded", function() {
		    document.getElementById("saveForm").addEventListener("submit", function(event) {
		      var tokenTbl = document.getElementById('tokenTbl');
		      // Check if the table has any rows (excluding the header row)
		      if (tokenTbl.rows.length <= 1) {  // No records in the table
		        alert("Please add at least one record before saving.");
		        event.preventDefault();  // Prevent the form from submitting
		      }
		    });
		  });
		
		window.onload = function() {
		    // Check if the buttontext is "update" or "save"
		    var buttonText = "<%= request.getAttribute("buttontext") %>";
		    
		    if (buttonText === "update" || buttonText === "save" ) {
		        document.getElementById("bcc").classList.remove("validate[required]");
		        document.getElementById("Qty").classList.remove("validate[required]");
		        document.getElementById("Weight").classList.remove("validate[required]");
		    }
            if (buttonText === "add" ) {
		        document.getElementById("bcc").classList.remove("validate[required]");
		        document.getElementById("Qty").classList.remove("validate[required]");
		        document.getElementById("Weight").classList.remove("validate[required]");
		    }		};
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000);
				if(target=="acknowledged"){
				$('#remarks').removeClass("validate[required]");
					$('#remarks').addClass("validate[optional]");
				}
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
		
		  		function addFileRows() {
				var formStatus = $('#saveForm').validationEngine('validate');
				if(formStatus){

				var WardId = document.getElementById('Ward');
				var WardValue = WardId.options[WardId.selectedIndex].value;	
				var WardName = WardId.options[WardId.selectedIndex].text;
				
				var floorId = document.getElementById('floorId');
				var floorIdValue = floorId.options[floorId.selectedIndex].value;				
				var floorIdName = floorId.options[floorId.selectedIndex].text;	
				
				 // Check if both Floor and Room/Ward are selected
		        if (!floorIdValue || floorIdValue === "") {
		            alert("Please select a Floor.");
		            return; // Stop the function execution if Floor is not selected
		        }
		        if (!WardValue || WardValue === "") {
		            alert("Please select a Room/Ward.");
		            return; // Stop the function execution if Room/Ward is not selected
		        }
				
				var bccId = document.getElementById('bcc');	
				var bccName = bccId.options[bccId.selectedIndex].text;
				
				var QtyId = document.getElementById('Qty');
				var QtyName =QtyId.options[QtyId.selectedIndex].text;
				
				var wht = document.getElementById('Weight').value;
				
				var FloorWardName=floorIdName+"/"+WardName;
				
				getCollectionNames(WardValue,floorIdValue,FloorWardName,bccName,QtyName,wht,"");	
					document.getElementById('floorId').disabled= true;
					document.getElementById('Ward').disabled= true;
					
				}
			} 
		  		
			function getCollectionNames(WardValue,floorIdValue,FloorWardName,bccName,QtyName,wht,bmwItemId) {
				var mlastRow	=	document.getElementById('tokenTbl').rows.length;
				var tbl 		= 	document.getElementById('tokenTbl');
				var lastRow 	= 	tbl.rows.length;
				var iteration 	= 	lastRow-1;
				var row ;
				flag="false";
				
				if(iteration>0){
					for(var b=0;b<iteration;b++){

					if( (document.getElementById('bccName'+b).value) ==	(bccName) && (document.getElementById('FloorWard'+b).value)== (FloorWardName) && (document.getElementById('Qty'+b).value)== (QtyName) &&(document.getElementById('Weight'+b).value)== (wht) )  {
							alert('Record Already there, Update that Record');
							flag="true";
							iteration--;
							b=iteration;
						}
					}
				}
				if(flag!="true"){
					row 		= 	tbl.insertRow(lastRow);
				}
				
				if(lastRow ==0)
					$(row).addClass('hder');
				if(mlastRow==0 && flag!="true") {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No.');
					cell0.appendChild(textNode);
					
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Floor/Ward');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Color Bag Code');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(3);
					var textNode = document.createTextNode('Quantity');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(4);
					var textNode = document.createTextNode('Weight');
					cell5.appendChild(textNode);
					
					var cell6= row.insertCell(5);
					var textNode = document.createTextNode('Delete');
					cell6.appendChild(textNode);
					
					var iteration = 0;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('tokenTblLength').value=iteration+1;
				
				if(mlastRow>=0 && flag!="true") {
					//alert("111");
					//alert("bmwItemId"+bmwItemId);
					//iteration=iteration+1;
					var cell0 = row.insertCell(0);
					var el0=document.createElement("div");
					el0.id="sno"+iteration;
					el0.name="sno"+iteration;
					var textNode = document.createTextNode(iteration+1);
					el0.appendChild(textNode);
					cell0.appendChild(el0);
					
					var cell2 = row.insertCell(1);
					var el1h = document.createElement('input');
					el1h.type = 'text';
					el1h.name = 'FloorWard' + iteration;
					el1h.id   = 'FloorWard' + iteration;
		            el1h.setAttribute("readOnly","true");				
					el1h.value = FloorWardName;
					cell2.appendChild(el1h);
					var el1=document.createElement("input");
					var el1 = document.createElement('input');
					el1.type = 'hidden';
					el1.name = 'WardValue' + iteration;
					el1.id   = 'WardValue' + iteration;	
					el1.value = WardValue;
					cell2.appendChild(el1);
					var elf = document.createElement('input');
					elf.type = 'hidden';
					elf.name = 'floorValue' + iteration;
					elf.id   = 'floorValue' + iteration;
	                elf.setAttribute("readOnly","true");				
					elf.value = floorIdValue;
					cell2.appendChild(elf);
					
					var cell3 = row.insertCell(2);
					var el2=document.createElement("input");
					el2.type=	"text";
					el2.id="bccName"+iteration;
					el2.name="bccName"+iteration;	
					el2.setAttribute("readOnly","true");
					el2.value= bccName;
					cell3.appendChild(el2);
					
					var cell4 = row.insertCell(3);
					var el3=document.createElement("input");
					el3.type=	"text";
					el3.id="QtyName"+iteration;
					el3.name="QtyName"+iteration;	
					el3.setAttribute("QtyName","QtyName");
					el3.setAttribute('class','input_field_medium validate[required,custom[onlyNumberSp]');
					el3.value= QtyName;
					cell4.appendChild(el3);
					
					var cell5 = row.insertCell(4);
					var el4=document.createElement("input");
					el4.type=	"text";
					el4.id="wht"+iteration;
					el4.name="wht"+iteration;	
					el4.setAttribute("wht","wht");
					el4.setAttribute('class','input_field_medium validate[required,custom[number]');
					el4.value= wht;
					cell5.appendChild(el4);
					
					//keopup code start here 
					$("#wht"+iteration).keyup(function() {
					var $this = $(this);
					$this.val($this.val().replace(/[^\d.]/g, ''));        
					});
					
					//keopup code end here 

					var cell6 = row.insertCell(5);
					var el5 = document.createElement('img');
					el5.name = 'del' + iteration;
					el5.id = 'del' + iteration;
					el5.src="images/delete.png";
					el5.onclick = function(){deleteRecordFromTable(iteration+1)};
					cell6.appendChild(el5);
					
					var el71 = document.createElement('input') ;
					el71.type="hidden";
					el71.name = 'bmwItemId' + iteration;
					el71.id = 'bmwItemId' + iteration;
					el71.value =bmwItemId;
					cell6.appendChild(el71);
				}		
			 }
			
			 function validateForm() {
		            var floor = document.getElementById("floorId").value;
		            var ward = document.getElementById("Ward").value;

		            // Check if the Floor field is empty
		            if (floor == "") {
		                alert("Please select Floor.");
		                return false;  // Prevent form submission
		            }

		            // Check if the Ward field is empty
		            if (ward == "") {
		                alert("Please select Room/Ward.");
		                return false;  // Prevent form submission
		            }

		            // If both fields are filled, allow the form submission
		            return true;
		        }
			 
			 function deleteRecordFromTable(index) {
				var ind=parseInt(index)-1;
				document.getElementById('del' + ind).onclick			=	"";
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', Index: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
								document.getElementById('del' + ind).onclick	=	function(){deleteRecordFromTable(index)};
							},
			        Yes: function () {
								var length  	= 	document.getElementById('tokenTblLength').value;
								document.getElementById("tokenTbl").deleteRow(index);
								
								for(var i=index;i< length; i++) {
									(function(i) {
										var j	=	i-1;
									document.getElementById('floorValue'+i).id			=	'floorValue' + j;
									document.getElementById('floorValue'+j).name		=	'floorValue' + j;
									document.getElementById('WardValue'+i).id			=	'WardValue' + j;
									document.getElementById('WardValue'+j).name			=	'WardValue' + j;
									document.getElementById('bccName'+i).id				=	'bccName' + j;
									document.getElementById('bccName'+j).name			=	'bccName' + j;	
                                    document.getElementById('QtyName'+i).id				=	'QtyName' + j;
									document.getElementById('QtyName'+j).name			=	'QtyName' + j;										
									document.getElementById('del' + i).id				=	'del' + j;
									document.getElementById('del' + j).name				=	'del' + j;
									document.getElementById('sno'+i).id					=	'sno' + j;
									document.getElementById('sno'+j).name				=	'sno' + j;
									document.getElementById('sno' + j).innerHTML 		=	j+1;
									document.getElementById('del' + j).onclick			=	function(){deleteRecordFromTable(j+1)};
									}(i));
								}
								
								document.getElementById('tokenTblLength').value				=	length-1;
								if(document.getElementById('tokenTblLength').value == 0) {
									document.getElementById("tokenTbl").deleteRow(0);
								}
								$(this).remove();
							}
						},
						 close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('tokenTblLength').value != 0){
								document.getElementById('del' + ind).onclick			=	function(){deleteRecordFromTable(index)};
							}
						}
					});
			}
			function resetValues(){
				location.reload();
			}
			
			function resetValue(){
				document.getElementById("floorId").value='';
				document.getElementById("floorId").readOnly=false;
				document.getElementById("Ward").value='';
				document.getElementById("Ward").readOnly=false;
				document.getElementById("bcc").value='';
				document.getElementById("bcc").readOnly=false;
				document.getElementById("Qty").value='';
				document.getElementById("Qty").readOnly=false;
				document.getElementById("Weight").value='';
				document.getElementById("Weight").readOnly=false;
			}
			
				function loadValues() {					
					<% 	
					if(request.getAttribute("list") != null) {
						ArrayList itemList =(ArrayList)request.getAttribute("list");
						if(itemList!=null && itemList.size()>0){
							
						Iterator it = itemList.iterator();
						
						int k = 0;
						while(it.hasNext()){
							BMWFloorwiseItemTbl be	=	(BMWFloorwiseItemTbl)it.next();	
							%>
							//addFileRows();
							<%
							Integer matName= null;
							String  floorDesc="";
							Integer hId=null;
							String wardDesc	="";
							Integer ward=null;
							String code ="";
							Integer qty	=null;
							String weit = "";
							Integer bmwItemId	=null;
							boolean isAcknowleged = false; 
							boolean isCancelled = false;
							
							if(be!=null){
								bmwItemId=be.getBmwItemId();
							
							}
							if(be!=null && be.getBmwFloorwiseHeaderTbl()!=null && be.getBmwFloorwiseHeaderTbl().getMasterFloorTbl()!=null){
								 matName	=	be.getBmwFloorwiseHeaderTbl().getMasterFloorTbl().getFloorId();
								 floorDesc	=	be.getBmwFloorwiseHeaderTbl().getMasterFloorTbl().getFloorDesc();
								 hId 		=	be.getBmwFloorwiseHeaderTbl().getBmwId();
							   }							
							if(be!=null && be.getBmwFloorwiseHeaderTbl()!=null && be.getBmwFloorwiseHeaderTbl().getMasterNursingStationTbl()!=null){
								wardDesc	=	be.getBmwFloorwiseHeaderTbl().getMasterNursingStationTbl().getNursingStationDesc();
							    ward 	=	be.getBmwFloorwiseHeaderTbl().getMasterNursingStationTbl().getNursingStationId();
							  }
							if(be!=null && be.getColor()!=null){
								code 	=	be.getColor();	
							   }
						    if(be!=null && be.getQuantity()!=null){
								qty		=	be.getQuantity();
							}
							if(be!=null && be.getWeight()!=null){
								weit		=	be.getWeight();
							}
							if (be.getBmwFloorwiseHeaderTbl().getCancelFlag() != null && be.getBmwFloorwiseHeaderTbl().getCancelFlag() == 1) {
                                isCancelled = true;
                                }
							if (be.getBmwFloorwiseHeaderTbl().getAcknowledgedFlag() != null && be.getBmwFloorwiseHeaderTbl().getAcknowledgedFlag() == 1) {
                                isAcknowleged = true;
                                }
							%>
							   var WardValue = "<%=wardDesc%>";	
							   var floorIdValue = "<%=floorDesc%>";
							   var bccName = "<%=code%>";
							   var QtyName ="<%=qty%>";
							   var wht ="<%=weit%>";
							  var bmwItem="<%=bmwItemId%>";
							   var FloorWardName=floorIdValue+"/"+WardValue;
							getCollectionNames(WardValue,floorIdValue,FloorWardName,bccName,QtyName,wht,bmwItem);
							document.getElementById("floorId").value="<%=matName%>";
							document.getElementById("Ward").value="<%=ward%>";
							
							//document.getElementById("bccName<%=k%>").value="<%=code%>";
							
							document.getElementById("QtyName<%=k%>").value="<%=qty%>";
							document.getElementById("wht<%=k%>").value = "<%=weit%>";
							
							//document.getElementById("FloorWard<%=k%>").value="<%=floorDesc%>"+"/"+"<%=wardDesc%>";
							document.getElementById("headerId").value="<%=hId%>";
							document.getElementById('floorId').disabled= true;
							//alert(document.getElementById("Ward").value);
							document.getElementById('Ward').disabled= true;
							document.getElementById('bcc').disabled= false;
							document.getElementById('Qty').disabled= false;
							
							<% if (isAcknowleged || isCancelled ) { %>
                               document.getElementById('cancel1').disabled = true;
							   document.getElementById('Add').disabled = true;
							   document.getElementById('bcc').disabled = true;
							   document.getElementById('Qty').disabled = true;
							   document.getElementById('Weight').disabled = true;
							   document.getElementById('update').disabled = true;
							   document.getElementById("QtyName<%=k%>").readOnly = true;
							   document.getElementById("wht<%=k%>").readOnly = true;
                             <% } %>
						<%	k++;
						}
						}
						}%>
					}
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'BMW', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}	%>		
				loadValues();
					$("#Weight").keyup(function() {
					var $this = $(this);
					$this.val($this.val().replace(/[^\d.]/g, ''));        
					});
					
					
			});
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>SEGREGATION AND REQUEST FOR COLLECTION</h3>   
				</div>
				<form  id="saveForm" name="saveForm" action="saveBMWRFCAction.do" method="post" onsubmit="return validateForm()">		
					<table width="100%">
						<tr>
							<td align="right">Floor<span class="mandatory">*</span></td>
							<td align="left">
									<select id="floorId" name="floorId" onchange="getNursingNameWard(this.value,'Ward')" class="input_field_mdropdown validate[required] ">
									<option value=""  >Select</option>
						<% 			try {	    
											Hashtable ht		= 	util.getFloorWithOutAtidhiList(locationId);
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0; 
											String desc			=	"";
											int floorId			=	0;
											if(bean.getMasterFloorTbl() != null) {
												floorId		=	bean.getMasterFloorTbl().getFloorId(); 
											}
											for(int i=0;i<listOfIds.size();i++) {
												id 				= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 			= 	ht.get(id).toString();
												if(floorId	==	id) {	%>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%					} else {	%>
													<option value="<%=id%>" > <%=desc%></option>
							<% 					}				
											}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<td  align="right">Room/Ward<span class="mandatory">*</span></td>
							<td>
								<select name="Ward" id="Ward" class="input_field_mdropdown validate[required]" >
								<option value=""  >Select</option>
									<% 					try {
										Hashtable ht		= 	util.getNursingStationList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
							</select>
							</td>
						</tr>
						<tr>
							<td  align="right">Bag Color Code<span class="mandatory">*</span></td>
							<td>
								<select name="bcc" id="bcc" class="input_field_mdropdown validate[required]">
								<option value=""  >Select</option>
								<option value="RED">RED</option>
								<option value="YELLOW">YELLOW</option>
								<option value="BLUE">BLUE</option>
								<option value="WHITE">WHITE</option>
							</select>
							</td>
					</tr>
					<tr>
					  <td  align="right">Quantity<span class="mandatory">*</span></td>
						 <td>
						   <select name="Qty" id="Qty" class="input_field_mdropdown validate[required]">
							 <option value=""disabled selected hidden>Select</option>
							 <option value="1">1</option>
							 <option value="2">2</option>
							 <option value="3">3</option>
							 <option value="4">4</option>
							 <option value="5">5</option>
							</select>
							</td>
					</tr>
					<tr>
					<td align="right">Weight<span class="mandatory">*</span> (Kgs)</td>
					<td><input type="text" id="Weight" name="Weight" class="input_field_mdropdown validate[required]"/></td>
					</tr>
					<tr>
					<%	if(request.getAttribute("buttontext")!=null){	
									if(request.getAttribute("buttontext").equals("cancel")){%>
						<td align="right">Remarks<span class="mandatory">*</span></td>
						<td colspan="3"><textarea style="border: outset;overflow:auto;" class="input_field_medium validate[required]"  name="remarks" id="remarks" rows="3" cols="40"></textarea></td>
							<%		}
								}else{%>
								
								<%}%>
					</tr>
						 <th  align="right" colspan="4">
							<%	if(request.getAttribute("buttontext")==null){%>
										<input type="button" id="Add" name="Add" value="Add" onclick="addFileRows()" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="resetValues()" />
							<%}else {%>
							<input type="button" id="Add" name="Add" value="Add" onclick="addFileRows()" />
							<%}%>
							</th> 
							<tr id="tfile">
					          <td colspan="4" valign="top">
						         <table id="tokenTbl" name="tokenTbl" width="100%" border="0"> </table>							
						         <input type="hidden" id="tokenTblLength" name="tokenTblLength" value="0"/>
					           </td>
				            </tr>
						<tr>
							<th class="tblFooters" align="right" colspan="4">
							<%	if(request.getAttribute("buttontext")!=null){	
									if(request.getAttribute("buttontext").equals("update")){%>
										<input type="submit" name="update" value="Update" id="update" onclick="set('update');" />
										<input type="submit" name="cancel1" value="Cancel" id="cancel1" onclick="set('cancelUpdate');" />
								<%}
								}else{%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save');" />
								<%}%>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="headerId" id="headerId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th> 
						</tr>
					</table>		
				</form>
			</div>
		</div>
	</body> 