<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.net.InetAddress"%> 
<%@page import="com.cgsl.neura.bean.DieticianWorklistTbl"%>
<%@page import="com.cgsl.neura.bean.MasterDietConfTbl"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@page import="java.util.Iterator"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance();
String ipaddress	=	request.getServerName();
int port			=	request.getLocalPort();
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.DieticianWorklistTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/validations.js"></script>  
		<style>
             .pointerEvents{
                pointer-events:none !important;
              }
		</style>
		
<head>
        <style>
        
         .pointerEvents{
                pointer-events:none !important;
                }
                 html, body {
                overflow-y: auto;
                }
                

       </style>
		<script>
		
		function set(target){
			$('.addPointerEvents').addClass('pointerEvents');
			setTimeout(function () {$('.addPointerEvents').removeClass('pointerEvents');}, 3000)
			document.insertForm.dispatch.value=target;
		}
		function viewHistory(){
			var value=document.getElementById('dietPlanID').value;
			window.open('changeHistory.jsp?name=Diet Plan ID&id='+value,'127','width=500,height=300')
		} 
		
		function PopupCenter(pageURL, title,w,h,criteria) {
			var pageURL				=	""+pageURL+"?criteria="+criteria;
			var left 				= 	(screen.width/2)-(w/2)+85;
			var top 				= 	(screen.height/2)-(h/2)-32;
			var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
			targetWin.focus();
		}
		
		function loadValues(){
		<%	String reasonForChange="",dietModifier="";
		if(request.getAttribute("liquidDiet") == null){
				if(request.getAttribute("itemList") != null){
					ArrayList itemList =(ArrayList)request.getAttribute("itemList");
					if(itemList!=null && itemList.size()>0){
						Iterator it = itemList.iterator();
						int k = 1;
						while(it.hasNext()){
							MasterDietConfTbl bean	=	(MasterDietConfTbl)it.next();	%>
							addRowToDietTable();
							document.getElementById("dietGroupName<%=k%>").value="<%=bean.getMasterItemDietTbl().getMasterDietGroupTbl().getDietGrpDesc()%>";
						<%	
							String matName	=	bean.getMasterItemDietTbl().getItemDesc();   %>	
							document.getElementById("dietItemName<%=k%>").value="<%=matName%>";
						<%	if(bean.getDefaultFlag()==1){%>
								document.getElementById("default<%=k%>").checked=true;
								document.getElementById("default<%=k%>").value=1;
						<%	}else{	%>
								document.getElementById("default<%=k%>").checked=false;
								document.getElementById("default<%=k%>").value=0;
						<%	}	
							k++;
						}
					}	
				}
			}else if (request.getAttribute("liquidDiet").toString().equalsIgnoreCase("yes")){	
				if(request.getAttribute("itemList") != null){
					ArrayList itemList =(ArrayList)request.getAttribute("itemList");
					if(itemList!=null && itemList.size()>0){
						Iterator it = itemList.iterator();
						int k = 1;
						while(it.hasNext()){
							MasterDietConfTbl bean	=	(MasterDietConfTbl)it.next();	%>
							addRowToLiquidDietTable();
						<%	
							String matName	=	bean.getMasterItemDietTbl().getItemDesc();%>	
							document.getElementById("dietItemName<%=k%>").value="<%=matName%>";
						<%	k++;
						}
					}	
				}
			}	%>
			
		<%	if(request.getAttribute("dietChanged") !=null){
				if(request.getAttribute("dietChanged")=="true"){%>
					changeDietType();
					document.getElementById("changeType").checked=true;
		<%		}	
			}%>	
			/*-------------------------For Patient Dashborad-----------------------*/
		<%	String patientId 		=	"";
			//InetAddress ownIP		=	InetAddress.getLocalHost();
			//String ipaddress		=	ownIP.getHostAddress();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf1 	= 	new SimpleDateFormat(util.getDateFormat());
			if(request.getAttribute("formBean") != null) {
				epForm 				=	(DieticianWorklistTbl) request.getAttribute("formBean");%>
				document.getElementById("dietitianWLId").value	=	"<%=epForm.getDieticianWorklistId()%>";
				
		<%		if(epForm.getMasterDietTypeTbl() != null) {%>
					document.getElementById("dietTypeId").value	=	"<%=epForm.getMasterDietTypeTbl().getDietTypeId()%>";
		<%		}%>
		<%      if(epForm.getMasterDietModifierTbl() != null) {%>
                    document.getElementById("dietModifier").value        =        ("<%=epForm.getMasterDietModifierTbl().getDietModifierId()%>");
                <%        }%>
		<%		if(epForm.getPatientDetailsTbl()!=null) {
					String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();		%>
					document.getElementById("patientId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("hpatientId").value		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patName").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getFirstName()%>'+" "+'<%=epForm.getPatientDetailsTbl().getLastName()%>';
		<%			if(epForm.getPatientDetailsTbl().getDob() != null) { %>
						document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf1.format(epForm.getPatientDetailsTbl().getDob()))%>';
		<%			}	%>
					document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
						document.getElementById('photoCard').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							
		<%				} else {%>
							
		<%				}
					}
                          if(epForm.getExtraOrder()!=null && !epForm.getExtraOrder().equals("")){%>
								$('#extraItem').attr('checked', true);
									addExtraItems();
									var ss='<%=epForm.getExtraOrder()%>';
									var splitData=ss.split(',');
									
									for(var i=1;i<=splitData.length;i++){
										
										addRowToExtraTable2(splitData[i-1]);
									}
								<%}
					
				}	%>
				document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeDetailsTbl().getEpisodeId()%>';
				document.getElementById("hvisit").value					=	'<%=epForm.getEpisodeDetailsTbl().getEpisodeId()%>';
		
		<%		String bedDetails	=	util.getBedDetailsForDietitianWL(epForm.getPatientDetailsTbl().getPatientId(), epForm.getEpisodeDetailsTbl().getEpisodeId());	
				if(bedDetails!=null && !bedDetails.equals("")){	%>
					var bed				=	'<%=bedDetails%>';
					var temp			=	bed.split(",");
					document.getElementById("bedNo").innerHTML			=	temp[0];
					document.getElementById("nurStation").innerHTML		=	temp[1];
		<%		}	%>	
				
				
			<%	if(epForm.getReasonForChange()!=null){		%>
					document.getElementById("comment").style="table-row";
					document.getElementById("reasonForChange").value	=	'<%=epForm.getReasonForChange()%>';
			<%	}%>	
			<%	if(epForm.getClinicalId()!=null){		%>
					document.getElementById("clinicalId").value		=	'<%=epForm.getClinicalId()%>';
			<%	}%>	
			<%	if(epForm.getWardId()!=null){		%>
					document.getElementById("wardNo").value			=	'<%=epForm.getWardId()%>';
			<%	}%>	
			<%	if(epForm.getRoomNo()!=null){		%>
					document.getElementById("roomNo").value			=	'<%=epForm.getRoomNo()%>';
			<%	}%>	
			<%	if(epForm.getBedNo()!=null){		%>
					document.getElementById("bedNo").value			=	'<%=epForm.getBedNo()%>';
			<%	}%>	
			<%	if(epForm.getMealType()!=null){		%>
					document.getElementById("timing").value			    =	'<%=epForm.getMealType()%>';
			<%	}%>
			<%	if(epForm.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){		%>
					document.getElementById("doctor").innerHTML			=	'<%=epForm.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+epForm.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()%>';
			<%	}%>
			//Setting Default diet Timings
			<%	if(epForm.getDietIntakeTime()!=null){		%>
					var tym			=	'<%=epForm.getDietIntakeTime()%>';
					tym	=	tym.split(',');
					var length1	=	document.getElementById('liqTablelength').value;
					for(var i=1;i<=length1;i++)
						$("select[name='time"+i+"'] option[value='"+tym[i-1]+"']").attr("selected", true);
			<%	}%>			
			
				
		<%	} 
			if(request.getAttribute("patientId") != null) { 
				patientId												=	(String)request.getAttribute("patientId");
			}	%>
			<%if(request.getAttribute("reasonForChange") != null && !request.getAttribute("reasonForChange").equals("")){
				reasonForChange												=	(String)request.getAttribute("reasonForChange");%>
					document.getElementById('reasonForChange').value='<%=reasonForChange%>';
				<%}%>
			<%if(epForm.getRemarks()!=null){
					String remarkss												=	epForm.getRemarks();%>
				document.getElementById('remarks').value='<%=remarkss%>';
				<%}%>	
				<%if(request.getAttribute("dietModifier") != null && !request.getAttribute("dietModifier").equals("")){
				dietModifier												=	(String)request.getAttribute("dietModifier");%>
					document.getElementById('dietModifier').value='<%=dietModifier%>';
				<%}%>
		}
		
		var patientIdValue ='<%=epForm.getPatientDetailsTbl().getPatientId()%>';
		var gender1='<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('pic').style.display='block';
						document.getElementById("pic").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="75" width="80">';
				 } else {
					if(gender1=='Female'){
						photoCard.setAttribute("src", "images/femaleImage.jpeg");
					}else{
						photoCard.setAttribute("src", "images/maleImage.jpeg");
					}
				}
			  }
		
		function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		}
		
		$(document).ready(function() {
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%	if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");   	%>
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Diet Order', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
		<%	}	%>	
			loadValues();
		});
		
		function addRowToLiquidDietTable() {
			var mlastRow=document.getElementById('liqDietTable').rows.length-1;
			var tbl = document.getElementById('liqDietTable');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
			$(row).addClass('hder'); 
			var flag="false";
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Diet Items');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Time of Delivery');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('liqTablelength').value=iteration;
			if(mlastRow>=0){
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0=document.createElement("input");
				el0.type="text";
				el0.id="dietItemName"+iteration;
				el0.name="dietItemName"+iteration;
				el0.readOnly=true;
				el0.setAttribute('class','input_field_medium');
				cell0.appendChild(el0);
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				var el2 = document.createElement('select');
				el2.name = 'time' + iteration;
				el2.id = 'time' + iteration;
				el2.className	=	"input_field_mdropdown validate[required]";
				//el2.setAttribute('class','input_field_color');
				var objOption = document.createElement('option');
				objOption.text="Select"; 
				objOption.value="";
				el2.options.add(objOption);
				var time=6;
				for(var i=1;i<10;i++){
					var objOption0 = document.createElement('option');
					if(i>=4){
						objOption0.text=time+":00PM";
						objOption0.value=time+":00PM";
					}else{
						objOption0.text=time+":00AM";
						objOption0.value=time+":00AM";
					}
					el2.options.add(objOption0);
					time=time+2;
					if(time>12){
						time=2;
					}
				}
				el2.onchange=function (){checkTime(iteration)};
				cell2.appendChild(el2); 
			}
			$("#insertForm").validationEngine();
		}
		
		function checkTime(iteration){
			var length	=	document.getElementById("liqTablelength").value;
			for(var i=1;i<=length;i++){
				if(i!=iteration){
					if(document.getElementById("time"+i).value==document.getElementById("time"+iteration).value){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Diet Order', 
							message:  'Diet Item Already Assigned At That Time', 
							timeout:   2000 
						});
						$("select[name='time"+iteration+"'] option[value='']").attr("selected", true);
						break;	
					}
				}
			}	
		}
		
		function addRowToDietTable(){
			var mlastRow=document.getElementById('dietTable').rows.length-1;
			var tbl = document.getElementById('dietTable');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
			$(row).addClass('hder'); 
			var flag="false";
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Diet Group');
				cell0.appendChild(textNode);
				var cell1 = row.insertCell(1);
				var textNode = document.createTextNode('Diet Item');
				cell1.appendChild(textNode);
				var cell2 = row.insertCell(2);
				var textNode = document.createTextNode('Default');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			if(mlastRow>=0){
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('input');
				el0.type = 'text';
				el0.name = 'dietGroupName' + iteration;
				el0.id 	= 'dietGroupName' + iteration;
				el0.readOnly=true;
				cell0.appendChild(el0);
				
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
				el1.type = 'text';
				el1.name = 'dietItemName' + iteration;
				el1.id 	= 'dietItemName' + iteration;
				el1.readOnly=true;
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
				el2.type = 'checkbox';
				el2.name = 'default' + iteration;
				el2.id = 'default' + iteration;
				el2.value = 0;
				//el2.onclick	=	function(){checkDefault(document.getElementById('dietGroupName'+iteration).value,iteration)};
				el2.onclick	= function(){return false};
				cell2.appendChild(el2);
			}
			document.getElementById("tablelength").value=iteration;
		}
		
		function checkDefault(grpName,iteration){
			var length	=	document.getElementById("tablelength").value;
			var i=1;
			var temp = 1;
			if(document.getElementById("default"+iteration).value==1){
				document.getElementById("default"+iteration).checked=false;
				document.getElementById("default"+iteration).value=0;
			}else{
				for(i=1;i<=length;i++){
					if(i!=iteration){
						if((grpName==document.getElementById("dietGroupName"+i).value) && (document.getElementById("default"+i).value==1)){
							temp=0;
							alert("Already one item is selected as default in Diet Group: "+grpName);
							document.getElementById("default"+iteration).checked=false;
							return false;
						}
					}
				}
				if(temp!=0){
					document.getElementById("default"+iteration).checked=true;
					document.getElementById("default"+iteration).value=1;
				}
			}
			
		}
		
	function changeDietItems(){
			var length	=	document.getElementById("tablelength").value;
			var i=1;
			if(document.getElementById("changeItem").checked==true){
				for(i=1;i<=length;i++){
					(function(i){
						document.getElementById("default"+i).onclick	=	function(){checkDefault(document.getElementById('dietGroupName'+i).value,i)};
					}(i));
				}
				document.getElementById("comment").style="table-row";
			}else{
				for(i=1;i<=length;i++){
					document.getElementById("default"+i).onclick	=	function(){return false;};
				}
				
				if(document.getElementById("changeType").checked==true)
				{
					document.getElementById("comment").style="table-row";
				}
				else{
					document.getElementById("comment").style="display:none";
				}
			}
		}
		
		function changeDietType(){
			if(document.getElementById("dietType").disabled==true){
				document.getElementById("dietType").disabled=false;
				document.getElementById("search").style="table-row";
				document.getElementById("comment").style="table-row";
			}else{
				if(document.getElementById("changeItem").checked==true)
				{
					document.getElementById("comment").style="table-row";
				}
				else{
					document.getElementById("comment").style="display:none";
					
				}
				document.getElementById("dietType").disabled=true;	
					document.getElementById("search").style="display:none";
			}
		}
		
		function removeValidations() {
			$('#reasonForChange').removeClass('validate[required]');
			$('#dietModifier').removeClass('validate[required]');
			var length	=	document.getElementById('liqTablelength').value;
			var i=1;
			for(i=1;i<=length;i++){
				$('#time'+i).removeClass('validate[required]');
			}
		}
		
		function addExtraItems(){
			if(document.getElementById("extraItem").checked==true){
				document.getElementById("extraDietGrp").style="table-row";
				document.getElementById("extraDietItem").style="table-row";
			}else{
				document.getElementById("extraDietGrp").style="display:none";
				document.getElementById("extraDietItem").style="display:none";
			}	
		}
		function checkDuplicate(){
			var dietItem=$('#insertForm').validationEngine('validate');	
			if(dietItem){
				var tl = document.getElementById('extraTableLength').value;
				if(tl != 0){
				for(var i=1; i<=tl; i++){
					extraDietItemName = document.getElementById('extraDietItemName'+i).value;
					dietItem = $( "#dietItem option:selected" ).text();
					//alert(extraDietItemName);
					if(extraDietItemName == dietItem){
						alert(" Duplicate Transaction is at line"+i);
						return false;
					}
				}
				addRowToExtraTable();
					
				}else{
								addRowToExtraTable()
							}  
				return true;
			}
		}
			function addRowToExtraTable2(data){
			var tbl 		= document.getElementById('extraTable');
			var iteration	= tbl.rows.length;	
			
			var row = tbl.insertRow(iteration);
			
			var e = document.getElementById("dietItem");
			var str = data;
					
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="sno"+iteration;
			el0.name="sno"+iteration;
			el0.size=2;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			
			var cell1 = row.insertCell(1);
			var el1 = document.createElement('input');
			el1.type = 'text';
			el1.name = 'extraDietItemName' + iteration;
			el1.id 	= 'extraDietItemName' + iteration;
			el1.value	=	str;
			el1.size=15;
			el1.readOnly=true;
			cell1.appendChild(el1);
			
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('img');
			el3.id = iteration;
			el3.name = 'del'+iteration;
			el3.src="images/delete.png";
			el3.onclick = function(event){deleteRecordFromDietTable(event.target.id)};
			cell3.appendChild(el3);
			
			document.getElementById("extraTableLength").value=iteration;
					
		}
			function addRowToExtraTable(){
		if(document.getElementById('dietGroup').value =='' || document.getElementById('dietItem').value ==''){
				jQuery.blockUI( { 
							theme:     true, 
							title:    'Diet Order', 
							message:  'Please select Diet Group and Diet Items', 
							timeout:   2000 
						});
			}
			else if(document.getElementById('dietItem').value =='Select'){
				jQuery.blockUI( { 
							theme:     true, 
							title:    'Diet Order', 
							message:  'Please select Diet Items', 
							timeout:   2000 
						});
			}else{
				var tbl 		= document.getElementById('extraTable');
			var iteration	= tbl.rows.length;	
			
			var row = tbl.insertRow(iteration);
			
			var e = document.getElementById("dietItem");
			var str = e.options[e.selectedIndex].text;
					
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="sno"+iteration;
			el0.name="sno"+iteration;
			el0.size=2;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			
			var cell1 = row.insertCell(1);
			var el1 = document.createElement('input');
			el1.type = 'text';
			el1.name = 'extraDietItemName' + iteration;
			el1.id 	= 'extraDietItemName' + iteration;
			el1.value	=	str;
			el1.size=15;
			el1.readOnly=true;
			cell1.appendChild(el1);
			
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('img');
			el3.id = iteration;
			el3.name = 'del'+iteration;
			el3.src="images/delete.png";
			el3.onclick = function(event){deleteRecordFromDietTable(event.target.id)};
			cell3.appendChild(el3);
			
			document.getElementById("extraTableLength").value=iteration;
			}
				
		}
		function deleteRecordFromDietTable(event) {
    var index = event;
    $('<div></div>').appendTo('body')
        .html('<div><h6><br> Do you want to Delete?</h6></div>')
        .dialog({
            modal: true, 
            title: 'Message', 
            zIndex: 10000, 
            autoOpen: true,
            width: 'auto', 
            resizable: false,
            buttons: {
                No: function () {
                    $(this).dialog("close");
                },
                Yes: function () {
                    var tbl = document.getElementById('extraTable');
                    var length = tbl.rows.length;
                    //if(length>2){
                    document.getElementById("extraTable").deleteRow(index);
                    for (var i = parseInt(index) + 1; i < length; i++) {
                        (function(i) {
                            var j = i - 1;
                            document.getElementById('sno' + i).id = 'sno' + j;
                            document.getElementById('sno' + j).name = 'sno' + j;
                            document.getElementById('sno' + j).innerHTML = j;
                            document.getElementById('extraDietItemName' + i).id = 'extraDietItemName' + j;
                            document.getElementById('extraDietItemName' + j).name = 'extraDietItemName' + j;
                            document.getElementById(i).id = j;
                            document.getElementById(j).name = 'del' + j;
                            document.getElementById(j).onclick = function(event) {deleteRecordFromDietTable(event.target.id);};
                        }(i));
                    }
                    document.getElementById('extraTableLength').value = length - 2;
                    // }
                    $(this).remove();
                }
            },
            close: function (event, ui) {
                $(this).remove();
                if (document.getElementById('extraTableLength').value != 0) {
                    document.getElementById(index).onclick = function(event) {deleteRecordFromDietTable(event.target.id);};
                }
            },
            create: function() {
                var dialogElement = $(this);
                var windowWidth = $(window).width();
                var windowHeight = $(window).height();
                var dialogWidth = dialogElement.width();
                var dialogHeight = dialogElement.height();

                // Calculate the top and left positions to center the dialog
                var top = (windowHeight - dialogHeight) / 5;
                var left = (windowWidth - dialogWidth) / 2;
                // Set the dialog's position manually
                dialogElement.dialog("option", "position", [left, top]);
            }
        });
}	
		
		function putRemarks(val){
			document.getElementById("remarks").value=val+" Feed";
		}
		//Added for restriction of ",',<,> symbolas
		function checkQuote() {
                    if(event.keyCode == 34) {//double quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if(event.keyCode == 39) {//single quotes
                    event.keyCode = 0;
                    return false;
                    }
					if (event.keyCode === 60 || event.keyCode === 62) {//<,> symbols
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 92 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 96 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 124 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 126  ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 47  ) {
				    event.keyCode = 0;
					return false;
                    }
		}
		 
		function refresh(){
			window.location.reload();
		    return false;
		}
		
		function checkAllValidations() {
			if(document.getElementById("changeItem").checked==true||document.getElementById("changeType").checked==true){
				if (!checkingValidationsFirst()) {
					return false; 
				}
			}	

			
			if (!checkMe2()) {
				return false; 
			}

			
			if (!checkValidate()) {
				return false; 
			}

			
			return true;
		}

		function checkingValidationsFirst() {
			var len = document.getElementById("tablelength").value;
			if (len != 0) {
				return checkMe2(); 
			} else {
				alert("At least One Row Is Mandatory.");
				return false;
			}
		}

		function checkMe2() {
			var length = document.getElementById("tablelength").value;
			var flag = false;
			var dietGrpName = [];
			var comp = [];
			var difference = [];
			var i, j, k;

			for (i = 1; i <= length; i++) {
				dietGrpName.push(document.getElementById("dietGroupName" + i).value);
				if (document.getElementById('default' + i).checked) {
					flag = true;
				}
			}
			if(document.getElementById("changeItem").checked==true||document.getElementById("changeType").checked==true){
			if (!flag) {
				jQuery.blockUI({
					theme: true,
					title: 'Diet',
					message: 'Please Check Only One CheckBox',
					timeout: 2000
				});
				return false; 
			}
			}

			$.unique(dietGrpName);
			for (j = 0; j < dietGrpName.length; j++) {
				for (k = 1; k <= length; k++) {
					if (dietGrpName[j] == document.getElementById("dietGroupName" + k).value &&
						document.getElementById("default" + k).value == 1) {
						comp.push(document.getElementById("dietGroupName" + k).value);
					}
				}
			}
			$.unique(comp);

			if ($(comp).not(dietGrpName).length === 0 && $(dietGrpName).not(comp).length === 0) {
				set('confirmOrder'); 
			} else {
				$.grep(dietGrpName, function (el) {
					if ($.inArray(el, comp) == -1) difference.push(el);
				});
				alert("Please select atleast one checkbox of the following Diet(s) " + difference);
				return false; 
			}

			return true; 
		}

		function checkValidate() {
			if (document.getElementById("extraItem").checked == true) {
				var dietGroup = document.getElementById('dietGroup').value;
				var dietItem = document.getElementById('dietItem').value;
				if (!dietGroup && !dietItem) {
					jQuery.blockUI({
						theme: true,
						title: 'Diet Order',
						message: 'Please select both Diet Group and Diet Items',
						timeout: 2000
					});
					return false; 
				} else if (dietGroup && dietItem == 'Select') {
					jQuery.blockUI({
						theme: true,
						title: 'Diet Order',
						message: 'Please select Diet Items',
						timeout: 2000
					});
					return false; 
				}

				
				return true;
			}

			
			return true;
		}

		
		
		
		
		</script>
	</head>
	<body>	   
	   <div id="content">            
            <div id="wrapper">
				<form name="insertForm" id="insertForm" action="dietitianWorkListAction.do" method="post">
					<table width="100%">
						<tr>
							<td>
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="15%">Patient Name</td>
											<td width="25%">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
											<td width="15%">Patient ID</td>
											<td width="20%">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
											<td width="20%" rowspan="4" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
											<td>Visit ID</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Gender </td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
											<td>Consulting Doctor</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Nursing Station </td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="nurStation" name="nurStation" value=""></label></strong></td>
											<td>Bed Number</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="bedNo" name="bedNo" value=""></label></strong></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
					<div style="" id="titletxt">
					   <h3>Diet Plan</h3>    
					</div> 
				
					<table width="100%">								
						<tr>
							<td align="center" width="50%">Change In Diet Items
							<input type="checkbox" id="changeItem" name="changeItem" onclick="changeDietItems()"></td>
							<td align="center" width="50%">Change In Diet Type
							<input type="checkbox" id="changeType" name="changeType" onclick="changeDietType()"></td>
						</tr>
						<tr>
							<td align="right" width="50%">Diet Type<span class="mandatory">*</span></td>
							<td align="left" width="50%">
								<select name="dietType" id="dietType" class="input_field_mdropdown validate[required]" disabled>	
									<option  value="">Select</option>
									<% try{
											Hashtable ht	=	util.getDietTypeByActiveStatus();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int dietId=0;
											if(epForm.getMasterDietTypeTbl() != null) {
												 dietId		=	epForm.getMasterDietTypeTbl().getDietTypeId(); 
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
								<input type="submit" id="search" name="search" value="Fetch Details" onclick="removeValidations();set('display')" style="display:none"/>
							</td>
						</tr>
					</table>
					<table id ="dietTable" width="100%">
						<input name="tablelength" id="tablelength" type="hidden" value="0" />
					</table>
					<table id ="liqDietTable" width="100%">
						<input name="liqTablelength" id="liqTablelength" type="hidden" value="0" />
					</table>
					<table width="100%">
						<tr id ="comment" style="display:none">
							<td width="40%" align="right">Reason For Change<span class="mandatory"> *</span></td>
							<td>
								<textarea name="reasonForChange" id="reasonForChange"  class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" onkeypress="return checkQuote();" onkeyup="this.value = this.value.replace(/[^0-9,a-z, ,!,@,#,$,%,^,&,*,(,),],?,_,-,+,,,.,:,;,{,},[,]/, '')" rows="4" cols="30"></textarea>
							</td>
						</tr>
						<tr >
							<td width="40%" align="right">Diet Specification<span class="mandatory">*</span></td>
							<td ><select id="dietModifier"   name="dietModifier" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
				<% 				try{
									Hashtable ht= util.getDietModifier();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id =Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==0){%>
											<option selected="true" value="<%=id%>" > <%=desc%></option>
				<% 						}else{%>   
											<option value="<%=id%>" > <%=desc%></option>
				<%						}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
						</tr>
					</table>
					<table width="100%">
						<tr align="left">
							<td colspan="2">										
								<fieldset class="step">
									<legend>Order Extra Items</legend>
								</fieldset>
							</td>
						</tr>					
						<tr>
							<td align="center" colspan="2">Add Extra Items
							<input type="checkbox" id="extraItem" name="extraItem" onclick="addExtraItems()"></td>
								
						</tr>
						<tr id ="extraDietGrp" style="display:none">
							<td align="right" width="50%">Diet Group<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dietGroup" id="dietGroup" class="input_field_mdropdown validate[]" onchange="getDietItems(document.getElementById('dietGroup').value,'dietItem')">	
									<option  value="">Select</option>
									<% try{
											Hashtable ht	=	util.getFoodGroup();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int foodId=0;
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id==foodId){ %>
												<option selected="true" value="<%=id%>" > <%=desc%></option>
											<%  	}	else {  %>
												   <option value="<%=id%>" > <%=desc.toUpperCase()%></option>
											 <%     }	
											} 
										}catch(Exception ex){ex.printStackTrace();} %>
								</select>
							</td>
						</tr>
						<tr id ="extraDietItem" style="display:none">
							<td align="right" width="50%">Diet Items<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dietItem" id="dietItem" class="input_field_mdropdown validate[]">	
									<option  value="">Select</option>
								</select>
								<input type="button" id="addExtra" name="addExtra" value="Add Extra Items" onclick="checkDuplicate()"/>
							</td>
						</tr>
					</table>
					<table id ="extraTable" width="100%">
						<thead>
							<tr class="hder" >
								<th>S.No</th>
								<th>Diet Item</th>
								<th>Delete</th>
							</tr>
						</thead>
						<input name="extraTableLength" id="extraTableLength" type="hidden" value="0" />	
					</table>
					<table width ="100%">
						<tr align="left">
							<td colspan="2">										
								<fieldset class="step">
									<legend>Feeds</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="center">
								<input id="kFeed" type="radio" value="Kitchen" name="feed" checked="checked" >Kitchen Feed
								<input id="cFeed" type="radio" value="Commercial" name="feed" >Commercial Feed
								<input id="mFeed" type="radio" value="Mixed" name="feed" >Mixed Feed
							</td>	
						</tr>
						<tr id ="spclRemarks">
							<td width="40%" align="right">Remarks</td>
							<td>
								<textarea name="remarks" id="remarks"  style="overflow:auto" maxlength="1000" rows="4" onkeypress="return checkQuote();" onkeyup="this.value = this.value.replace(/[^0-9,a-z, ,!,@,#,$,%,^,&,*,(,),],?,_,-,+,,,.,:,;,{,},[,]/, '')"cols="30"></textarea>
							</td>
						</tr>
					</table>
					<table width ="100%">
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
									<!--	<input type="button" value="View History" onclick="viewHistory()"> -->
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="removeAssignValidations();set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Confirm Order" class="addPointerEvents"  onclick="return checkAllValidations();" />

									<input type="reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
									
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="dietTypeId" name="dietTypeId" />
								<input type="hidden" id="dietitianWLId" name="dietitianWLId" />
								<input type="hidden" id="admsnDate" name="admsnDate" />
								<input type="hidden" id="timing" name="timing" />
								<input type="hidden" id="hpatientId" name="hpatientId" />
								<input type="hidden" id="hvisit" name="hvisit" />
								<input type="hidden" id="clinicalId" name="clinicalId" />
								<input type="hidden" id="wardNo" name="wardNo" />
								<input type="hidden" id="roomNo" name="roomNo" />
								<input type="hidden" id="bedNo" name="bedNo	" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>