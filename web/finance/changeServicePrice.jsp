<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.bean.MultiSurAnestOtShedulingTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="com.cgsl.neura.finance.PaymentDAO"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();
ArrayList roleList = null;int userRoleId=0;%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<style>
.amount1{
padding-right:70px;
}
.pointerEvents{
pointer-events:none !important;
                }
			   
</style>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>

	<script>
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchOpenEpisodeForModifyScreen",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					//document.getElementById("patientId").readOnly=true;
					$(" #episodeId ").val( ui.item.episode );
					document.getElementById("episodeId").readOnly=true;
					$(" #episodeType").val( ui.item.episodeType );
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
						document.getElementById("episodeId").value='';
						document.getElementById("episodeType").value='';
						return false;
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "</a>" )
				.appendTo( ul );
				
			};
			<%if(request.getAttribute("list")!=null && !request.getAttribute("list").equals("")){%>
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				source: "ajaxAction.do?dispatch=searchServicesForModifyPrice",
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#serviceId" ).val( ui.item.matId);
					$( "#matGrpId" ).val( ui.item.matGrpId);
					document.getElementById("serviceName").readOnly=true;
					//if($("#serviceId").val()=="DROP000021" || $("#serviceId").val()=="PC0026" || $("#serviceId").val()=="PC0025" || $("#serviceId").val()=="PC0008" || $("#serviceId").val()=="PC0006" || $("#serviceId").val()=="PC0022" || $("#serviceId").val()=="PC0007" || $("#serviceId").val()=="DOCFEE" || $("#serviceId").val()=="PC0001" || $("#serviceId").val()=="PC0023" || $("#serviceId").val()=="PC0024" || $("#serviceId").val()=="PC0010" || $("#serviceId").val()=="PC0009" || $("#serviceId").val()=="PC0002" || $("#serviceId").val()=="PC0003" || $("#serviceId").val()=="PC0004" || $("#serviceId").val()=="PC0019" || $("#serviceId").val()=="PC0027" || $("#serviceId").val()=="PC0028" || $("#serviceId").val()=="PC0029" || $("#serviceId").val()=="PC0030" || $("#serviceId").val()=="PC0042" || $("#serviceId").val()=="PC0031" || $("#serviceId").val()=="PC0032"){
					
					if($("#matGrpId").val()=="218" || $("#matGrpId").val()=="136" || $("#matGrpId").val()=="144" || $("#matGrpId").val()=="149" || $("#matGrpId").val()=="150" || $("#matGrpId").val()=="151" || $("#matGrpId").val()=="152" || $("#matGrpId").val()=="41"){	
					document.getElementById('docRow').style.display='table-row';
					}
					else{
						document.getElementById('docRow').style.display='none';
						document.getElementById('consultingDoctor').value="";
					}
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("serviceId").value='';
						return false;
					}else{
						document.getElementById("serviceName").readOnly=true;
					}
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.matName + "-" +item.matGrpName+ "-" +item.matDeptName+"</a>" )
				.appendTo( ul );
				
			};	
			
			$( "#drugs" ).autocomplete({
			   
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchDrugs",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#drugs" ).val( ui.item.name);
					$( "#drugsID" ).val( ui.item.id);
					addRowToDrugsTable(ui.item);
					
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("drugs").value='';
						//document.getElementById("drugsID").value='';
						return false;
					}else{
						document.getElementById("drugs").readOnly=true;
					}
				}

			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.name +"</a>" )
				.appendTo( ul );											
			};
			
			$( "#Consumables" ).autocomplete({
			   
				minLength: 3,
				//source: "ajaxAction.do?dispatch=searchOrderMaterials",  
				source: "ajaxAction.do?dispatch=searchConsumableDrugs",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#Consumables" ).val( ui.item.name);
					$( "#ConsumablesID" ).val( ui.item.id);
					addRowToConsumableTable(ui.item);
					
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("Consumables").value='';
						//document.getElementById("drugsID").value='';
						return false;
					}else{
						document.getElementById("Consumables").readOnly=true;
					}
				}

			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.name +"</a>" )
				.appendTo( ul );											
			};
			
			
				<%}%>
		});
		
		function deleteDocPrice(){
		}
		
		function set(target){ 
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 2000);
			document.saveForm.dispatch.value=target; 
			$('#saveForm').trigger('submit');
		}
		function resetPatientValue(){
			document.getElementById("patientId").value='';
			document.getElementById("episodeId").value='';
			document.getElementById("episodeType").value='';
		}
		function restValues(){
			location.reload();
			/* $('#serviceDisplay').empty();
			document.getElementById("patientId").value	=	'';
			document.getElementById("episodeId").value	=	'';
			document.getElementById("patientName").value=	'';
			document.getElementById("gender").value		=	'';
			document.getElementById("age").value		=	''; */
		}
		
		function resetServiceValue(){
			document.getElementById('serviceId').value="";
			document.getElementById('serviceName').value="";
			document.getElementById('serviceName').readOnly=false;
			document.getElementById("docRow").style.display="none";
		}

		function getServicePriceandUOM() {
			if(document.getElementById("patientId").value==""){
				alert("select Patient ID");
				resetServiceValue();
				return false;
			} 
			var str			=	document.getElementById('serviceId').value;
			var str1		= document.getElementById('matGrpId').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Modify Service Price', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			if(str1 == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Modify Service Price', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			if(str=="BEDC000001"){
				getBedDetailsForModifyPrice("","","","");
			}else if(str1=="218" || str1=="136" || str1=="144" || str1=="149" || str1=="150" || str1=="151" || str1=="152" || str1=="41"){	 
				//if(str=="DROP000021" || str=="PC0026" || str=="PC0025" || str=="PC0008" || str=="PC0006" || str=="PC0022" || str=="PC0007" || str=="DOCFEE" || str=="PC0001" || str=="PC0023" || str=="PC0024" || str=="PC0010" || str=="PC0009" || str=="PC0002" || str=="PC0003" || str=="PC0004" || str=="PC0019" || str=="PC0027" || str=="PC0028" || str=="PC0029" || str=="PC0030" || str=="PC0031" || str=="PC0042" || str=="PC0032"){
				if(document.getElementById('consultingDoctor').value!=""){
					if(str1=="41"){
						getDoctorServicePriceMatrixFromPayer("","","",document.getElementById('consultingDoctor').value,"",$('#patientId').val(),$('#episodeId').val(),"","");
					}else{
						getServicePriceMatrix(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","",document.getElementById('consultingDoctor').value);
					}
					
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Modify Service Price', 
						message:  'Select Doctor', 
						timeout:   2000 
					});
					return false;
				}
			}else{
				getServicePriceMatrix(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
			}
			
		}
		function resetDrugValue(){
			document.getElementById('drugsID').value="";
			document.getElementById('drugs').value="";
			document.getElementById('drugs').readOnly=false;
		}
		function resetConsumableValues(){
			document.getElementById('consumablesID').value="";
			document.getElementById('Consumables').value="";
			document.getElementById('Consumables').readOnly=false;
		}

		function addServiceRows(result) {
			jQuery.unblockUI();
			//var orderedItems	=	document.getElementById('previousOrders').value;
			var items			=	result.split("#");
			//var n 				= 	orderedItems.indexOf(items[4]);
			var preViousFalg	=	false;
			var currentFalg		=	false;
			/*if(parseInt(n)>=0){
				preViousFalg=true;
			}*/
			var tblLength=document.getElementById('serviceTblLength').value;
			for(var i=1;i<=tblLength;i++){
				if(document.getElementById('service'+i).value == items[4]){
					currentFalg=true;
				}
				
			}
				
			if(preViousFalg || currentFalg){
				/*$('<div></div>').appendTo('body')
					.html('<div><h6><br> Service has been ordered. Do you want to add it?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							Yes: function () {
								$(this).remove();
								placeOrder(result);
							},
							No: function () {
								$(this).dialog("close");
								resetServiceValue();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							resetServiceValue();
						}
					});*/
					//Commented logic for omega They dont want an alert while order same service twice
				placeOrder(result);
			}else{
				placeOrder(result);
			}
			 grandTotal();
		}
		document.addEventListener("keydown", function(event) {
    if (event.key === "Enter") {
        event.preventDefault(); // Stop form submission or unintended clicks
        return false;
    }
});	
		function placeOrder(result) {
			document.getElementById("serviceTbl").style.display ="table";
			var items		=	result.split("#");
			var mlastRow	=	document.getElementById('serviceTbl').rows.length;
			var tbl 		= 	document.getElementById('serviceTbl');
			var lastRow 	= 	tbl.rows.length;
			// if there's no header row in the table, then iteration = lastRow + 1
			var iteration 	= 	lastRow;
			var row 		= 	tbl.insertRow(lastRow);		
			if(lastRow==0) {
				$(row).addClass('hder'); 
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('S.No');
				cell0.appendChild(textNode);
				var cell20 = row.insertCell(1);
				var textNode = document.createTextNode('Service Group');
				cell20.appendChild(textNode);
				var cell01 = row.insertCell(2);
				var textNode = document.createTextNode('Department');
				cell01.appendChild(textNode);
				var cell212 = row.insertCell(3);
				var textNode = document.createTextNode('Doctor Name');
				cell212.appendChild(textNode);
				var cell21 = row.insertCell(4);
				var textNode = document.createTextNode('Service Name');
				cell21.appendChild(textNode);
				var cell02 = row.insertCell(5);
				var textNode = document.createTextNode('Service Code');
				cell02.appendChild(textNode);
				var cell22 = row.insertCell(6);
				var textNode = document.createTextNode('Price');
				cell22.appendChild(textNode);
				var cell03 = row.insertCell(7);
				var textNode = document.createTextNode('Quantity');
				cell03.appendChild(textNode);
				var cell23 = row.insertCell(8);
				var textNode = document.createTextNode('Order Date');
				cell23.appendChild(textNode);
				var cell24 = row.insertCell(9);
				var textNode = document.createTextNode('Order By');
				cell24.appendChild(textNode);
				var cell26 = row.insertCell(10);
				var textNode = document.createTextNode('Delete');
				cell26.appendChild(textNode);
				
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			var cell0 		= 	row.insertCell(0);
			var el0			=	document.createElement("div");
			el0.id			=	"serSno"+iteration;
			el0.name		=	"serSno"+iteration;
			var textNode 	= 	document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);										
			var el11 		= 	document.createElement('input') ;
			el11.type		=	'hidden';
			el11.name		=	'payerPlan'+iteration;
			el11.id			=	'payerPlan'+iteration;
			el11.value		=	items[9];
			cell0.appendChild(el11);
			
			var el11a 		= 	document.createElement('input') ;
			el11a.type		=	'hidden';
			el11a.name		=	'matBillHeadsCode'+iteration;
			el11a.id		=	'matBillHeadsCode'+iteration;
			el11a.value		=	items[18];
			cell0.appendChild(el11a);
			var el11b 		= 	document.createElement('input') ;
			el11b.type		=	'hidden';
			el11b.name		=	'matMtposMara'+iteration;
			el11b.id		=	'matMtposMara'+iteration;
			el11b.value		=	items[19];
			cell0.appendChild(el11b);
			
			var cell2 		= 	row.insertCell(1);
			var el2 		= 	document.createTextNode(items[1]);
			cell2.appendChild(el2);
			var el21 		= 	document.createElement('input') ;
			el21.type		=	'hidden';
			el21.name		=	'serviceGroup'+iteration;
			el21.id			=	'serviceGroup'+iteration;
			el21.value		=	items[0];
			cell2.appendChild(el21);				
			var cell3 		=	row.insertCell(2);
			var el3 		=	document.createTextNode(items[3]);
			cell3.appendChild(el3); 
			var el31 		= 	document.createElement('input') ;
			el31.type		=	'hidden';
			el31.name		=	'department'+iteration;
			el31.id			=	'department'+iteration;
			el31.value		=	items[2];
			cell3.appendChild(el31);
			var cell33 		=	row.insertCell(3);
			if(document.getElementById("consultingDoctor").value!=""){
				var el33 		=	document.createTextNode(document.getElementById("consultingDoctor").options[document.getElementById("consultingDoctor").selectedIndex].text);
				cell33.appendChild(el33); 
			}
			var el313 		= 	document.createElement('input') ;
			el313.type		=	'hidden';
			el313.name		=	'doctorName'+iteration;
			el313.id		=	'doctorName'+iteration;
			el313.value		=	items[8];
			cell33.appendChild(el313);
			var cell4 		= 	row.insertCell(4);
			var el4 	= 	document.createTextNode(items[5]);
			cell4.appendChild(el4);
			var el41 		= 	document.createElement('input') ;
			el41.type		=	'hidden';
			el41.name		=	'service'+iteration;
			el41.id			=	'service'+iteration;
			el41.value		=	items[4];
			cell4.appendChild(el41);	 
			var el45 		= 	document.createElement('input') ;
			el45.type		=	'hidden';
			el45.name		=	'serviceAlias'+iteration;
			el45.id			=	'serviceAlias'+iteration;
			el45.value		=	items[5];
			cell4.appendChild(el45);
			var cell6 		= 	row.insertCell(5);
			var el46 		= 	document.createElement('input');
			el46.type 		= 	'text';
			el46.name 		= 	'serviceCode' + iteration;
			el46.id 		= 	'serviceCode' + iteration;
			el46.value		=	items[10];
			cell6.appendChild(el46);
			var el6		 	= 	document.createElement('input');
			el6.className	=	'input_field_text';
			el6.type		=	'hidden';
			el6.name 		= 	'frequency' + iteration;
			el6.id 			= 	'frequency' + iteration;
			el6.value		=	'1';
			cell6.appendChild(el6);
			var cell7 		= 	row.insertCell(6);
			var el51 		= 	document.createElement('input');
			el51.type 		= 	'text';
			el51.name 		= 	'servicePrice' + iteration;
			el51.id 		= 	'servicePrice' + iteration;
			el51.onchange = function(){grandTotal()};
			el51.onchange = function(){ durationS(iteration)};
			el51.style.width='100px';
			el51.value		=	items[7];
			el51.setAttribute('class','input_field_medium validate[custom[amount]]');
			cell7.appendChild(el51);
			var cell8 		=	row.insertCell(7);
			var el8 		= 	document.createElement('input');
			el8.type 		= 	'text';
			el8.name 		= 	'durationS' + iteration;
			el8.id 			= 	'durationS' + iteration;
			el8.onchange = function(){durationS(iteration)};
			el8.setAttribute('class','input_field_medium validate[custom[integer]]');
			el8.style.width		=	'50px';
			el8.maxLength 	=	3;
			el8.value		=	1;
			cell8.appendChild(el8);
			var cell9 		=	row.insertCell(8);
			var el9 		= 	document.createElement('input');
			el9.type 		= 	'text';
			el9.name 		= 	'orderDate' + iteration;
			el9.id 			= 	'orderDate' + iteration;
			el9.style.width		=	'75px';
			var stamp = new Date();
			if(document.getElementById("empRoleId").value==1113 || document.getElementById("empRoleId").value==1206 || document.getElementById("empRoleId").value==1044 ){
				el9.setAttribute('value', ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear()),'text-input datepicker ');
			}else{
				el9.setAttribute('value', ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear()));
				el9.readOnly=true;
			}
			//el9.setAttribute('value', ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear()),'text-input datepicker ');
			cell9.appendChild(el9);
			
			var cell115 	= 	row.insertCell(9);
			var el115 		= 	document.createElement('SELECT');
			el115.name 		= 	'serdoctor' + iteration;
			el115.id 		= 	'serdoctor' + iteration;
			//el115.className	=	'input_field_mdropdown validate[required]' ;
			var objOption	=	document.createElement('option') ;  
			objOption.text	=	"Select"; 
			objOption.value	=	"";
			el115.style.width		=	'100px';
			el115.options.add(objOption);
		<% 	try {
				Hashtable ht= util.getDoctorList();
				ArrayList listOfIds =	(ArrayList)ht.get("Ids");
				Integer id			=	0;
				String desc			=	"";
				
				for(int i=0;i<listOfIds.size();i++) {
					id 				= 	Integer.parseInt(listOfIds.get(i).toString());
					desc 			= 	ht.get(id).toString();	  %>
					var str1		= document.getElementById('matGrpId').value;
					var objOption1 	= 	document.createElement('option') ;
					objOption1.text	=	"<%=desc%>"; 
					objOption1.value=	"<%=id%>";
					//alert("===id====="+objOption1.text);
					 if(str1=='41'){
						if("<%=id%>"==document.getElementById('consultingDoctor').value){
							//alert("===if==="+attendingDoctorId.value)
							objOption1.selected = true;
						}
					}else{
						if("<%=id%>"==document.getElementById('attendingDoctorId').value){
							//alert("===if==="+attendingDoctorId.value)
							objOption1.selected = true;
						}
					} 
					
					/* if("<%=id%>"==document.getElementById('consultingDoctor').value){
							//alert("===if==="+attendingDoctorId.value)
							objOption1.selected = true;
						}
					 else if(document.getElementById('consultingDoctor').value!=""  && str1=="41"){
						
						alert("====str1===="+str1+"===consulting doctor==="+consultingDoctor.value);
						if("<%=id%>"==document.getElementById('consultingDoctor').value){
						objOption1.selected = true;
					}	
					}  */
					
					el115.options.add(objOption1) ;	
		<% 		} 
			} catch (Exception e) {
				e.printStackTrace();
			} 	%>
			//el0.onchange=function(){distressFieldsAddRow(iteration)};
			cell115.appendChild(el115); 

			
			//<input class=" type="checkbox" name="group[group]" id="maxcheck1" value="5"/>
			//create a cell for delete
			var cell10 = row.insertCell(10);
			var el10 = document.createElement('img');
			el10.name = 'ServcDel' + iteration;
			el10.id = 'ServcDel' + iteration;
			el10.src="images/delete.png";
			el10.onclick = function(){deleteRecordFromServicesTable(iteration)};
			cell10.appendChild(el10);
			
			var el11c 		= 	document.createElement('input');
			el11c.type 		= 	'hidden';
			el11c.name 		= 	'serviceAlias' + iteration;
			el11c.id 		= 	'serviceAlias' + iteration;
			el11c.value		=	items[5];
			cell10.appendChild(el11c);
			
			var el1111c 		= 	document.createElement('input');
			el1111c.type 	= 	'hidden';
			el1111c.name 	= 	'serPackId' + iteration;
			el1111c.id 		= 	'serPackId' + iteration;
			el1111c.value	=	items[11];
			cell10.appendChild(el1111c);
			//Added Bed Components
			var el467 		= 	document.createElement('input') ;
			el467.type		=	'hidden';
			el467.name		=	'roomCharge'+iteration;
			el467.id		=	'roomCharge'+iteration;
			el467.value		=	items[12];
			cell10.appendChild(el467);
			var el468 		= 	document.createElement('input') ;
			el468.type		=	'hidden';
			el468.name		=	'nursingCare'+iteration;
			el468.id		=	'nursingCare'+iteration;
			el468.value		=	items[13];
			cell10.appendChild(el468);
			var el469 		= 	document.createElement('input') ;
			el469.type		=	'hidden';
			el469.name		=	'medicalSupportFacility'+iteration;
			el469.id		=	'medicalSupportFacility'+iteration;
			el469.value		=	items[14];
			cell10.appendChild(el469);
			var el470 		= 	document.createElement('input') ;
			el470.type		=	'hidden';
			el470.name		=	'addnlNursingCare'+iteration;
			el470.id		=	'addnlNursingCare'+iteration;
			el470.value		=	items[15];
			cell10.appendChild(el470);
			var el471 		= 	document.createElement('input') ;
			el471.type		=	'hidden';
			el471.name		=	'addnlMedicalSupportFacility'+iteration;
			el471.id		=	'addnlMedicalSupportFacility'+iteration;
			el471.value		=	items[16];
			cell10.appendChild(el471);
			var el472 		= 	document.createElement('input') ;
			el472.type		=	'hidden';
			el472.name		=	'luxuryTaxAmt'+iteration;
			el472.id		=	'luxuryTaxAmt'+iteration;
			el472.value		=	items[17];
			cell10.appendChild(el472);
			var bedId 		= 	document.createElement('input') ;
			bedId.type		=	'hidden';
			bedId.name		=	'bedId'+iteration;
			bedId.id		=	'bedId'+iteration;
			if(document.getElementById('service'+iteration).value=='BEDC000001'){
				bedId.value		=	items[18];
			}else{
				bedId.value		=	'';
			}
			cell10.appendChild(bedId);
											
			document.getElementById('serviceTblLength').value	=	iteration;
			if(document.getElementById("empRoleId").value==1113 || document.getElementById("empRoleId").value==1206 || document.getElementById("empRoleId").value==1044){
				dynamicCal(iteration);
			}

			//dynamicCal(iteration);
			resetServiceValue();
			$("#orderForm").validationEngine();
			grandTotal();
		}
		
		function dynamicCal(iteration) {
			$('#orderDate'+iteration).datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
			});
		} 
		function dynamicCals(iteration) {
			$('#date'+iteration).datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
			});
		}
        function consuumablesDynamicCals(iteration) {
			$('#cdate'+iteration).datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
			});
		} 		
		function changeAutoCompleteSource(val) {
			if(val) {
				$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchFavDrugs" );
				document.getElementById("favImage").value	=	"1";
			} else {
				$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugs" );
				document.getElementById("favImage").value	=	"0";
			}
		}	
		//Delete from Services Table
		function deleteRecordFromServicesTable(index) {
			document.getElementById('ServcDel' + index).onclick			=	"";
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
						},
						Yes: function () {
							var length  	= 	document.getElementById('serviceTblLength').value;
							document.getElementById("serviceTbl").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('serSno' + i).id			=	'serSno' + j;
									document.getElementById('serSno' + j).name			=	'serSno' + j;
									document.getElementById('payerPlan'+i).id			=	'payerPlan' + j;
									document.getElementById('payerPlan'+j).name			=	'payerPlan' + j;
									document.getElementById('payerPlan'+j).onchange 	= 	function() { document.getElementById("service"+j).value	=""};
									document.getElementById('serviceGroup'+i).id		=	'serviceGroup' + j;
									document.getElementById('serviceGroup'+j).name		=	'serviceGroup' + j;
									document.getElementById('serviceGroup'+j).onchange 	= 	function() { getRos(this.value,'department',j)  };
									document.getElementById('department' + i).id		=	'department' + j;
									document.getElementById('department' + j).name		=	'department' + j;
									document.getElementById('department' + j).onchange 	= 	function() { getRos(this.value,'service',j)  };
									document.getElementById('service' + i).id			=	'service' + j;
									document.getElementById('service' + j).name			=	'service' + j;
									document.getElementById('service' + j).onchange 	= 	function() { getClinicalSerPriceMinPriceFromSerId(this.value,'servicePrice','servicePrice',j,document.patientHistory.patientID.value,document.patientHistory.episodeID.value,'minPrice')}; 
									document.getElementById('servicePrice' + i).id		=	'servicePrice' + j;
									document.getElementById('servicePrice' + j).name	=	'servicePrice' + j;
									document.getElementById('doctorName' + i).id		=	'doctorName' + j;
									document.getElementById('doctorName' + j).name		=	'doctorName' + j;
									document.getElementById('serdoctor' + i).id			=	'serdoctor' + j;
									document.getElementById('serdoctor' + j).name		=	'serdoctor' + j;
									document.getElementById('frequency' + i).id			=	'frequency' + j;
									document.getElementById('frequency' + j).name		=	'frequency' + j;
									document.getElementById('durationS' + i).id			=	'durationS' + j;
									document.getElementById('durationS' + j).name		=	'durationS' + j;									
									document.getElementById('matBillHeadsCode' + i).id		=	'matBillHeadsCode' + j;
									document.getElementById('matBillHeadsCode' + j).name	=	'matBillHeadsCode' + j;
									document.getElementById('matMtposMara' + i).id			=	'matMtposMara' + j;
									document.getElementById('matMtposMara' + j).name		=	'matMtposMara' + j;
									
									document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
									document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
									document.getElementById('orderDate' + i).id			=	'orderDate' + j;
									document.getElementById('orderDate' + j).name		=	'orderDate' + j;
									document.getElementById('serSno' + j).innerHTML 	=	j;
									document.getElementById('serviceAlias' + i).id			=	'serviceAlias' + j;
									document.getElementById('serviceAlias' + j).name		=	'serviceAlias' + j;
									document.getElementById('serPackId' + i).id			=	'serPackId' + j;
									document.getElementById('serPackId' + j).name		=	'serPackId' + j;
									document.getElementById('roomCharge' + i).id			=	'roomCharge' + j;
									document.getElementById('roomCharge' + j).name		=	'roomCharge' + j;
									document.getElementById('nursingCare' + i).id			=	'nursingCare' + j;
									document.getElementById('nursingCare' + j).name		=	'nursingCare' + j;
									document.getElementById('medicalSupportFacility' + i).id	=	'medicalSupportFacility' + j;
									document.getElementById('medicalSupportFacility' + j).name	=	'medicalSupportFacility' + j;
									document.getElementById('addnlNursingCare' + i).id			=	'addnlNursingCare' + j;
									document.getElementById('addnlNursingCare' + j).name		=	'addnlNursingCare' + j;
									document.getElementById('addnlMedicalSupportFacility' + i).id			=	'addnlMedicalSupportFacility' + j;
									document.getElementById('addnlMedicalSupportFacility' + j).name		=	'addnlMedicalSupportFacility' + j;
									document.getElementById('luxuryTaxAmt' + i).id			=	'luxuryTaxAmt' + j;
									document.getElementById('luxuryTaxAmt' + j).name		=	'luxuryTaxAmt' + j;
									document.getElementById('bedId' + i).id			=	'bedId' + j;
									document.getElementById('bedId' + j).name		=	'bedId' + j;
									document.getElementById('ServcDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
									reArangeId(j);
									dynamicCal(j);
								}(i));	
							}
							document.getElementById('serviceTblLength').value		=	length-1;
							 grandTotal();
							if(document.getElementById('serviceTblLength').value == 0) {
								//document.getElementById("serviceTbl").deleteRow(0);
								document.getElementById("serviceTbl").style.display ="none";
							}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('serviceTblLength').value != 0){
							document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
						}
					}
				});
				
		}
		
		

	function addRowToDrugsTable(data) {
		var mlastRow=document.getElementById('tblDrugs').rows.length-1;
		//alert("============"+mlastRow);
		var aRow1 = document.getElementById('txtRow1'+mlastRow);
		var tbl = document.getElementById('tblDrugs');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder');
		var flag="flase";
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('S.No.');
			cell0.appendChild(textNode);
			var cell11 = row.insertCell(1);
			var textNode = document.createTextNode('');
			cell11.appendChild(textNode);
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode('Drugs');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(3);
			var textNode = document.createTextNode('Generic');
			cell3.appendChild(textNode);
			var cell4 = row.insertCell(4);
			var textNode = document.createTextNode('Category');
			cell4.appendChild(textNode);
			
			var cell14 = row.insertCell(5);
			var el144=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Route');												
			el144.appendChild(textNode);
			el144.appendChild(sp);
			cell14.appendChild(el144);
			
			var cell5 = row.insertCell(6);
			var el55=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Frequency');												
			el55.appendChild(textNode);
			el55.appendChild(sp);
			cell5.appendChild(el55);
			var cell10 = row.insertCell(7);
			var textNode = document.createTextNode('Dosage Quantity');
			cell10.appendChild(textNode);
			var cell6 = row.insertCell(8);
			var el66=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Duration');
			el66.appendChild(textNode);
			el66.appendChild(sp);
			cell6.appendChild(el66);
			
			var cell7 = row.insertCell(9);
			var el77=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Duration UOM');
			el77.appendChild(textNode);
			el77.appendChild(sp);
			cell7.appendChild(el77);
			
			var cell8 = row.insertCell(10);
			var textNode = document.createTextNode('Strength');
			cell8.setAttribute("style","display:none;");
			cell8.appendChild(textNode);
			
			var cell9 = row.insertCell(11);
			var textNode = document.createTextNode('I/E');
			cell9.setAttribute("style","display:none;");
			cell9.appendChild(textNode);
			
			var cell15 = row.insertCell(12);
			var el155=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Quantity');
			el155.appendChild(textNode);
			el155.appendChild(sp);
			cell15.appendChild(el155);
			
			var cell11 = row.insertCell(13);
			var el156=document.createElement("div");
			var sp1 = document.createElement("span");
			sp1.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp1.appendChild(sptxt);
			var textNode = document.createTextNode('Order Date');
			el156.appendChild(textNode);
			el156.appendChild(sp1);
			cell11.appendChild(el156);

			
			var cell13 = row.insertCell(14);
			var rs = document.createElement("span");
			rs.className="mandatory";
			var textNode = document.createTextNode('Price');
			cell13.appendChild(textNode);
			var sptxt = document.createTextNode("*");
			rs.appendChild(sptxt);
			cell13.appendChild(rs);
			
			var cell13 = row.insertCell(15);
			var rs1 = document.createElement("span");
			rs1.className="mandatory";
			var textNode = document.createTextNode('Order By');
			cell13.appendChild(textNode);
			var sptxt = document.createTextNode("*");
			rs1.appendChild(sptxt);
			cell13.appendChild(rs1);
			//cell13.appendChild(sp);
			
			var cell12 = row.insertCell(16);
			var textNode = document.createTextNode('Delete');
			cell12.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('drugstablelength').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="drugsSno"+iteration;
			el0.name="drugsSno"+iteration;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			//create a cell for Favourite
			var cell11 = row.insertCell(1);
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'isFavDrug' + iteration;
			el11h.id = 'isFavDrug' + iteration;
			cell11.appendChild(el11h);
			var el11 = document.createElement('img');
			el11.name = 'fav' + iteration;
			el11.id = document.getElementById('drugsID').value;
			cell11.appendChild(el11);												
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			
			var eldh = document.createElement('input');
			eldh.type = 'hidden';
			eldh.name = 'hDeptId' + iteration;
			eldh.id = 'hDeptId' + iteration;
			eldh.value = data.dept;
			
			var elsh = document.createElement('input');
			elsh.type = 'hidden';
			elsh.name = 'hSerGrpId' + iteration;
			elsh.id = 'hSerGrpId' + iteration;
			elsh.value = data.serviceGroup;
			
			var el2h = document.createElement('input');
			el2h.type = 'hidden';
			el2h.name = 'hdrugss' + iteration;
			el2h.id = 'hdrugss' + iteration;
			el2h.value = data.id;
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'drugss' + iteration;
			el2.id = 'drugss' + iteration;
			el2.setAttribute('class','input_field_color');
			el2.size = 15;
			el2.readonly=true;
			el2.disabled=true;
			el2.value= data.name;
			cell2.appendChild(el2);
			cell2.appendChild(el2h);
			cell2.appendChild(eldh);
			cell2.appendChild(elsh);
			// create a new cell   --3
			var cell3 = row.insertCell(3);
			var el3 = document.createElement('div');
			el3.type = 'text';
			el3.name = 'molecules' + iteration;
			el3.id = 'molecules' + iteration;
			var textNode 	= 	document.createTextNode( data.generic);
			el3.appendChild(textNode);
			cell3.appendChild(el3);
			// create a new cell   --4
			var cell4 = row.insertCell(4);
			var el4 = document.createElement('div');
			el4.type = 'text';
			el4.name = 'laboratory' + iteration;
			el4.id = 'laboratory' + iteration;
			var textNode 	= 	document.createTextNode(data.laboratory);
			el4.appendChild(textNode);
			cell4.appendChild(el4);
			
			var cell5 = row.insertCell(5);
			var el5 = document.createElement('select');
			el5.name = 'route' + iteration;
			el5.id = 'route' + iteration;
			el5.setAttribute('class','input_field_color');
			el5.className	=	"validate[required]";
			cell5.appendChild(el5);
			
			// create a new cell   --5
			var cell5 = row.insertCell(6);
			var el5 = document.createElement('select');
			el5.name = 'dosages' + iteration;
			el5.id = 'dosages' + iteration;
			el5.setAttribute('class','input_field_color');
			var objOption0 = document.createElement('option') ;
			objOption0.text=""; 
			objOption0.value="";
			el5.options.add(objOption0)
			var objOption1 = document.createElement('option') ;
			objOption1.text="OD";
			objOption1.value="OD";
			el5.options.add(objOption1)
			var objOption2 = document.createElement('option') ;
			objOption2.text="BD";
			objOption2.value="BD";
			el5.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="TID";
			objOption3.value="TD";
			el5.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="QID"; 
			objOption4.value="QD";
			el5.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="HS"; 
			objOption5.value="HS";
			el5.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="SOS"; 
			objOption6.value="SOS";
			el5.options.add(objOption6)
			var objOption7 = document.createElement('option') ;
			objOption7.text="STAT"; 
			objOption7.value="STAT";
			el5.options.add(objOption7)
			
			el5.onchange = function() { checkDosage(this.value,iteration)};
			el5.className	=	"validate[required]";
			cell5.appendChild(el5);
			
			var cell10 = row.insertCell(7);
			var el10 = document.createElement('select');
			el10.name = 'dosageQty' + iteration;
			el10.id = 'dosageQty' + iteration;
			el10.setAttribute('class','input_field_color');
			var objOption2 = document.createElement('option') ;
			objOption2.text="1";
			objOption2.value="1";
			el10.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="2";
			objOption3.value="2";
			el10.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="3";
			objOption4.value="3";
			el10.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="4";
			objOption5.value="4";
			el10.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="5";
			objOption6.value="5";
			el10.options.add(objOption6)
			var objOption9 = document.createElement('option') ;
			objOption9.text="1/2"; 
			objOption9.value="0.5";
			el10.options.add(objOption9)
			el10.className	=	"validate[required]"
			cell10.appendChild(el10);
			// create a new cell   --7
			var cell7 = row.insertCell(8);
			var el7 = document.createElement('select');
			el7.name = 'duration' + iteration;
			el7.id = 'duration' + iteration;
			el7.setAttribute('class','input_field_color');
			for(i=1;i<14;i++){
				var objOption0 = document.createElement('option') ;
				objOption0.text=i; 
				objOption0.value=i;
				el7.options.add(objOption0)
			}
			el7.onchange = function() { calQuantity(this.value,iteration)};
			el7.className	=	"validate[required]";
			cell7.appendChild(el7);
			// create a new cell   --8
			var cell6 = row.insertCell(9);
			var el6 = document.createElement('select');
			el6.name = 'durationUom' + iteration;
			el6.id = 'durationUom' + iteration;
			el6.setAttribute('class','input_field_color');
			var objOption1 = document.createElement('option') ;
			objOption1.text="Day(s)";
			objOption1.value="Day(s)";
			el6.options.add(objOption1)
			var objOption2 = document.createElement('option') ;
			objOption2.text="Week(s)";
			objOption2.value="Week(s)";
			el6.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="Month(s)";
			objOption3.value="Month(s)";
			el6.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="Year(s)";
			objOption4.value="Year(s)";
			el6.options.add(objOption4)
			el6.onchange = function() { calQuantity(this.value,iteration)};
			el6.className	=	"validate[required]";
			cell6.appendChild(el6);
			// create a new cell   --9
			var cell8 = row.insertCell(10);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'strength' + iteration;
			el8.id = 'strength' + iteration;
			el8.setAttribute('class','input_field_color');
			el8.size = 3;
			el8.value = document.getElementById('strength').value;
			el8.readOnly=true;
			cell8.setAttribute("style","display:none;");
			cell8.appendChild(el8);
			// create a new cell   --10
			var cell9 = row.insertCell(11);
			var el9 = document.createElement('input');
			el9.type = 'text';
			el9.name = 'ie' + iteration;
			el9.id = 'ie' + iteration;
			el9.setAttribute('class','input_field_color');
			el9.size = 3;
			el9.readOnly=true;
			cell9.setAttribute("style","display:none;");
			cell9.appendChild(el9);
			
			var cell15 		= 	row.insertCell(12);
			var el15 		= 	document.createElement('input');
			el15.type 		= 	'text';
			
			el15.size 		= 	5;
			el15.name 		= 	'hQuantity' + iteration;
			el15.id 		= 	'hQuantity' + iteration;
			el15.className	=	"validate[required,custom[integer]]"	
			el15.onchange = function(){hQuantity(iteration)};
			cell15.appendChild(el15);
			
			
			// create a new cell   --11
			var cell11 = row.insertCell(13);
			var el11 = document.createElement('input');
			el11.type = 'text';
			el11.name = 'date' + iteration;
			el11.id = 'date' + iteration;
			//el11.className='input_field_small validate[required] text-input datepicker';
			var stamp = new Date();
		if(document.getElementById("empRoleId").value==1113 || document.getElementById("empRoleId").value==1206 || document.getElementById("empRoleId").value==1044 ){
				el11.className='input_field_small validate[required] text-input datepicker';
				el11.setAttribute('value', ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear()));
		}else{
				el11.className='input_field_small validate[required]';
				el11.setAttribute('value', ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear()));
				el11.readOnly=true;
		}
			//el11.value=dateFormat(new Date(), "DD/MM/YYYY");
			
			var cell114 		= 	row.insertCell(14);
			var el114 		= 	document.createElement('input');
			el114.type 		= 	'text';
			el114.size		=   5;
			el114.name 		= 	'price' + iteration;
			el114.id 		= 	'price' + iteration;
			el114.value     = data.price;
			el114.className	=	"validate[required,custom[amount]]"	;
			el114.onblur = function(){grandTotal()};
			el114.readOnly=false;
			cell114.appendChild(el114);
			

			
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'hQuantity' + iteration;
			el11h.id = 'hQuantity' + iteration;
			//el11h.value = document.getElementById('drugsID').value;
			el11h.onchange = function(){hQuantity(iteration)};
			cell11.appendChild(el11);
			cell11.appendChild(el11h);
									
			var cell115 		= 	row.insertCell(15);
			var el115 		= 	document.createElement('SELECT');
			el115.name 		= 	'doctor' + iteration;
			el115.id 			= 	'doctor' + iteration;
			el115.className	=	'input_field_mdropdown validate[required]' ;
			var objOption	=	document.createElement('option') ;  
			objOption.text	=	"Select"; 
			objOption.value	=	"";
			el115.options.add(objOption);
		<% 	try {
				Hashtable ht= util.getDoctorList();
				ArrayList listOfIds =	(ArrayList)ht.get("Ids");
				Integer id			=	0;
				String desc			=	"";
				for(int i=0;i<listOfIds.size();i++) {
					id 				= 	Integer.parseInt(listOfIds.get(i).toString());
					desc 			= 	ht.get(id).toString();	  %>
					var objOption1 	= 	document.createElement('option') ;
					objOption1.text	=	"<%=desc%>"; 
					objOption1.value=	"<%=id%>";
					if("<%=id%>"==document.getElementById('attendingDoctorId').value){
						objOption1.selected = true;
					}
					el115.options.add(objOption1) ;	
		<% 		} 
			} catch (Exception e) {
				e.printStackTrace();
			} 	%>
			//el0.onchange=function(){distressFieldsAddRow(iteration)};
			cell115.appendChild(el115); 

			
			//create a cell for delete
			var cell12 = row.insertCell(16);
			var el12 = document.createElement('img');
			el12.name = 'DrugsDel' + iteration;
			el12.id = 'DrugsDel' + iteration;
			el12.src="images/delete.png";
			el12.onclick = function(){deleteRecordFromDrugsTable(iteration)};
			cell12.appendChild(el12);
			if(document.getElementById("empRoleId").value==1113 || document.getElementById("empRoleId").value==1206 || document.getElementById("empRoleId").value==1044 ){
				dynamicCals(iteration);
			}
			$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=getRouteForDrug&drugId="+data.id,
				dataType:"json",
				success: function(data){
					if(data.Routes.length){
						$.each(data.Routes, function(i,data){
							 $('#route'+iteration).append($('<option>', { 
								value: data.routeId,
								text : data.routeDesc 
							}));
						});
					}
				}
			});
			
		}
		document.getElementById('drugs').value="";
		document.getElementById('drugs').readOnly=false;
		document.getElementById('drugsID').value="";
		$("#orderForm").validationEngine();
		grandTotal();
	}
	
	function addRowToConsumableTable(data) {
		var mlastRow=document.getElementById('tblConsumables').rows.length-1;
		var aRow1 = document.getElementById('txtRow1'+mlastRow);
		var tbl = document.getElementById('tblConsumables');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder');
		var flag="flase";
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('S.No.');
			cell0.appendChild(textNode);
			var cell11 = row.insertCell(1);
			var textNode = document.createTextNode('');
			cell11.appendChild(textNode);
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode('Material');
			cell2.appendChild(textNode);

			
			var cell8 = row.insertCell(3);
			var textNode = document.createTextNode('Strength');
			cell8.setAttribute("style","display:none;");
			cell8.appendChild(textNode);
			
			var cell9 = row.insertCell(4);
			var textNode = document.createTextNode('I/E');
			cell9.setAttribute("style","display:none;");
			cell9.appendChild(textNode);
			
			var cell15 = row.insertCell(5);
			var el155=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Quantity');
			el155.appendChild(textNode);
			el155.appendChild(sp);
			cell15.appendChild(el155);
			
			var cell11 = row.insertCell(6);
			var sp1 = document.createElement("span");
			sp1.className="mandatory";
			var textNode = document.createTextNode('Date');
			cell11.appendChild(textNode);
			var sptxt = document.createTextNode("*");
			sp1.appendChild(sptxt);
			cell11.appendChild(sp1);
			
			var cell13 = row.insertCell(7);
			var rs = document.createElement("span");
			rs.className="mandatory";
			var textNode = document.createTextNode('Price');
			cell13.appendChild(textNode);
			var sptxt = document.createTextNode("*");
			rs.appendChild(sptxt);
			cell13.appendChild(rs);
			
			var cell13 = row.insertCell(8);
			var rs1 = document.createElement("span");
			rs1.className="mandatory";
			var textNode = document.createTextNode('Order By');
			cell13.appendChild(textNode);
			var sptxt = document.createTextNode("*");
			rs1.appendChild(sptxt);
			cell13.appendChild(rs1);
			
			var cell12 = row.insertCell(9);
			var textNode = document.createTextNode('Delete');
			cell12.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('consumablestablelength').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="consumableSno"+iteration;
			el0.name="consumableSno"+iteration;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			
			//create a cell for Favourite
			var cell11 = row.insertCell(1);
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'isFavDrug' + iteration;
			el11h.id = 'isFavDrug' + iteration;
			cell11.appendChild(el11h);
			
			var el11 = document.createElement('img');
			el11.name = 'fav' + iteration;
			el11.id = document.getElementById('drugsID').value;
			cell11.appendChild(el11);												
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			var eldh = document.createElement('input');
			eldh.type = 'hidden';
			eldh.name = 'hcDeptId' + iteration;
			eldh.id = 'hcDeptId' + iteration;
			eldh.value = data.dept;
			
			var elsh = document.createElement('input');
			elsh.type = 'hidden';
			elsh.name = 'hcSerGrpId' + iteration;
			elsh.id = 'hcSerGrpId' + iteration;
			elsh.value = data.serviceGroup;
			
			var el2h = document.createElement('input');
			el2h.type = 'hidden';
			el2h.name = 'hconsumables' + iteration;
			el2h.id = 'hconsumables' + iteration;
			el2h.value = data.id;
			
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'consumables' + iteration;
			el2.id = 'consumables' + iteration;
			el2.setAttribute('class','input_field_color');
			el2.size = 15;
			el2.readonly=true;
			el2.disabled=true;
			el2.value= data.name;
			cell2.appendChild(el2);
			cell2.appendChild(el2h);
			cell2.appendChild(eldh);
			cell2.appendChild(elsh);
			
			var cell8 = row.insertCell(3);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'strength' + iteration;
			el8.id = 'strength' + iteration;
			el8.setAttribute('class','input_field_color');
			el8.size = 3;
			el8.value = document.getElementById('strength').value;
			el8.readOnly=true;
			cell8.setAttribute("style","display:none;");
			cell8.appendChild(el8);
			// create a new cell   --10
			var cell9 = row.insertCell(4);
			var el9 = document.createElement('input');
			el9.type = 'text';
			el9.name = 'ie' + iteration;
			el9.id = 'ie' + iteration;
			el9.setAttribute('class','input_field_color');
			el9.size = 3;
			el9.readOnly=true;
			cell9.setAttribute("style","display:none;");
			cell9.appendChild(el9);
			
			var cell15 		= 	row.insertCell(5);
			var el15 		= 	document.createElement('input');
			el15.type 		= 	'text';
			
			el15.size 		= 	5;
			el15.name 		= 	'hCQuantity' + iteration;
			el15.id 		= 	'hCQuantity' + iteration;
			el15.className	=	"validate[required,custom[integer]]"
			el15.onchange = function(){hCQuantity(iteration)};
			cell15.appendChild(el15);
			
			
			// create a new cell   --11
			var cell11 = row.insertCell(6);
			var el11 = document.createElement('input');
			el11.type = 'text';
			el11.name = 'cdate' + iteration;
			el11.id = 'cdate' + iteration;
			//el11.className='input_field_small validate[required] text-input datepicker';
			var stamp = new Date();
			if(document.getElementById("empRoleId").value==1113 || document.getElementById("empRoleId").value==1206 || document.getElementById("empRoleId").value==1044){
				el11.className='input_field_small validate[required] text-input datepicker';
				el11.setAttribute('value', ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear()));
			}else{
				el11.className='input_field_small validate[required]';
				el11.setAttribute('value', ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear()));
				el11.readOnly=true;
			}
			//el11.value=dateFormat(new Date(), "DD/MM/YYYY");
			
			var cell114 		= 	row.insertCell(7);
			var el114 		= 	document.createElement('input');
			el114.type 		= 	'text';
			el114.size		=   5;
			el114.name 		= 	'cprice' + iteration;
			el114.id 		= 	'cprice' + iteration;
			el114.className	=	"validate[required,custom[amount]]"	;
			el114.onblur = function(){grandTotal()};
			cell114.appendChild(el114);
			

			
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'hQuantity' + iteration;
			el11h.id = 'hQuantity' + iteration;
			el11h.onchange = function(){hQuantity(iteration)};
			//el11h.value = document.getElementById('drugsID').value;
			cell11.appendChild(el11);
			cell11.appendChild(el11h);
									
			var cell115 		= 	row.insertCell(8);
			var el115 		= 	document.createElement('SELECT');
			el115.name 		= 	'cdoctor' + iteration;
			el115.id 			= 	'cdoctor' + iteration;
			el115.className	=	'input_field_mdropdown validate[required]' ;
			var objOption	=	document.createElement('option') ;  
			objOption.text	=	"Select"; 
			objOption.value	=	"";
			el115.options.add(objOption);
		<% 	try {
				Hashtable ht= util.getDoctorList();
				ArrayList listOfIds =	(ArrayList)ht.get("Ids");
				Integer id			=	0;
				String desc			=	"";
				for(int i=0;i<listOfIds.size();i++) {
					id 				= 	Integer.parseInt(listOfIds.get(i).toString());
					desc 			= 	ht.get(id).toString();	  %>
					var objOption1 	= 	document.createElement('option') ;
					objOption1.text	=	"<%=desc%>"; 
					objOption1.value=	"<%=id%>";
					if("<%=id%>"==document.getElementById('attendingDoctorId').value){
						objOption1.selected = true;
					}
					el115.options.add(objOption1) ;	
		<% 		} 
			} catch (Exception e) {
				e.printStackTrace();
			} 	%>
			//el0.onchange=function(){distressFieldsAddRow(iteration)};
			cell115.appendChild(el115); 

			
			//create a cell for delete
			var cell12 = row.insertCell(9);
			var el12 = document.createElement('img');
			el12.name = 'ConsumableDel' + iteration;
			el12.id = 'ConsumableDel' + iteration;
			el12.src="images/delete.png";
			el12.onclick = function(){deleteRecordFromConsumablesTable(iteration)};
			cell12.appendChild(el12);
			if(document.getElementById("empRoleId").value==1113 || document.getElementById("empRoleId").value==1206 || document.getElementById("empRoleId").value==1044 ){
				consuumablesDynamicCals(iteration);
			}
			$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=getRouteForDrug&drugId="+data.id,
				dataType:"json",
				success: function(data){
					if(data.Routes.length){
						$.each(data.Routes, function(i,data){
							 $('#route'+iteration).append($('<option>', { 
								value: data.routeId,
								text : data.routeDesc 
							}));
						});
					}
				}
			});
			
		}
		resetConsumableValues();
		$("#orderForm").validationEngine();
		grandTotal();
	}
	
	    function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
	function deleteRecordFromConsumablesTable(index) {
			document.getElementById('ConsumableDel' + index).onclick			=	"";
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('ConsumableDel' + index).onclick			=	function(){deleteRecordFromConsumablesTable(index)};
						},
						Yes: function () {
							var length  	= 	document.getElementById('consumablestablelength').value;
							document.getElementById("tblConsumables").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									
									document.getElementById('consumableSno' + i).id			=	'consumableSno' + j;
									document.getElementById('consumableSno' + j).name		=	'consumableSno' + j;
									document.getElementById('consumableSno' + j).innerHTML	=	j;
									document.getElementById('hcDeptId'+i).id			=	'hcDeptId' + j;
									document.getElementById('hcDeptId'+j).name			=	'hcDeptId' + j;
									document.getElementById('hcSerGrpId'+i).id				=	'hcSerGrpId' + j;
									document.getElementById('hcSerGrpId'+j).name			=	'hcSerGrpId' + j;
									document.getElementById('hconsumables'+i).id				=	'hconsumables' + j;
									document.getElementById('hconsumables'+j).name			=	'hconsumables' + j;
									document.getElementById('consumables'+i).id				=	'consumables' + j;
									document.getElementById('consumables'+j).name			=	'consumables' + j;									
									document.getElementById('hCQuantity' + i).id			=	'hCQuantity' + j;
									document.getElementById('hCQuantity' + j).name		=	'hCQuantity' + j;									
									document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
									document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;

									document.getElementById('isFavDrug' + i).id			=	'isFavDrug' + j;
									document.getElementById('isFavDrug' + j).name		=	'isFavDrug' + j;	
									document.getElementById('strength' + i).id			=	'strength' + j;
									document.getElementById('strength' + j).name		=	'strength' + j;	
									document.getElementById('ie' + i).id			    =	'ie' + j;
									document.getElementById('ie' + j).name		        =	'ie' + j;	
									document.getElementById('cdate' + i).id				=	'cdate' + j;
									document.getElementById('cdate' + j).name			=	'cdate' + j;	
									document.getElementById('cprice' + i).id			=	'cprice' + j;
									document.getElementById('cprice' + j).name			=	'cprice' + j;	
									document.getElementById('cdoctor' + i).id			=	'cdoctor' + j;
									document.getElementById('cdoctor' + j).name			=	'cdoctor' + j;	
									document.getElementById('ConsumableDel' + i).id			=	'ConsumableDel' + j;
									document.getElementById('ConsumableDel' + j).name		=	'ConsumableDel' + j;
									document.getElementById('ConsumableDel' + j).onclick		=	function(){deleteRecordFromConsumablesTable(j)};
									reArangeIdconsuumables(j);
									consuumablesDynamicCals(j);
								}(i));	
							}
							document.getElementById('consumablestablelength').value			=	length-1;
							grandTotal();
							if(document.getElementById('consumablestablelength').value == 0) {
								document.getElementById("tblConsumables").deleteRow(0);
							}										
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('consumablestablelength').value != 0){
							document.getElementById('ConsumableDel' + index).onclick			=	function(){deleteRecordFromConsumablesTable(index)};
						}
					}
				});
				 
			}
		function deleteRecordFromDrugsTable(index) {
			document.getElementById('DrugsDel' + index).onclick			=	"";
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
						},
						Yes: function () {
							var length  	= 	document.getElementById('drugstablelength').value;
							document.getElementById("tblDrugs").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('drugsSno' + i).id			=	'drugsSno' + j;
									document.getElementById('drugsSno' + j).name		=	'drugsSno' + j;
									document.getElementById('drugsSno' + j).innerHTML	=	j;
									document.getElementById('isFavDrug'+i).id			=	'isFavDrug' + j;
									document.getElementById('isFavDrug'+j).name			=	'isFavDrug' + j;
									document.getElementsByName('fav'+i)[0].name			=	'fav' + j;
									document.getElementById('hDeptId'+i).id				=	'hDeptId' + j;
									document.getElementById('hDeptId'+j).name			=	'hDeptId' + j;
									document.getElementById('hSerGrpId'+i).id				=	'hSerGrpId' + j;
									document.getElementById('hSerGrpId'+j).name			=	'hSerGrpId' + j;
									document.getElementById('hdrugss'+i).id				=	'hdrugss' + j;
									document.getElementById('hdrugss'+j).name			=	'hdrugss' + j;
									document.getElementById('drugss'+i).id				=	'drugss' + j;
									document.getElementById('drugss'+j).name			=	'drugss' + j;
									document.getElementById('molecules' + i).id			=	'molecules' + j;
									document.getElementById('molecules' + j).name		=	'molecules' + j;
									document.getElementById('laboratory' + i).id		=	'laboratory' + j;
									document.getElementById('laboratory' + j).name		=	'laboratory' + j;
									document.getElementById('route' + i).id				=	'route' + j;
									document.getElementById('route' + j).name			=	'route' + j;
									document.getElementById('durationUom' + i).id		=	'durationUom' + j;
									document.getElementById('durationUom' + j).name		=	'durationUom' + j;
									document.getElementById('dosages' + i).id			=	'dosages' + j;
									document.getElementById('dosages' + j).name			=	'dosages' + j;
									document.getElementById('dosageQty' + i).id			=	'dosageQty' + j;
									document.getElementById('dosageQty' + j).name		=	'dosageQty' + j;
									document.getElementById('dosages' + j).onchange 	= 	function() { checkDosage(this.value,j)};
									document.getElementById('duration' + i).id			=	'duration' + j;
									document.getElementById('duration' + j).name		=	'duration' + j;
									document.getElementById('duration' + j).onchange 	= 	function() { calQuantity(this.value,j)};
									document.getElementById('durationUom' + j).onchange = 	function() { calQuantity(this.value,j)};
									document.getElementById('strength' + i).id			=	'strength' + j;
									document.getElementById('strength' + j).name		=	'strength' + j;
									document.getElementById('ie' + i).id				=	'ie' + j;
									document.getElementById('ie' + j).name				=	'ie' + j;
									document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
									document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
									//document.getElementById('buildMar' + i).id			=	'buildMar' + j;
									//document.getElementById('buildMar' + j).name		=	'buildMar' + j;
									document.getElementById('date' + i).id			=	'date' + j;
									document.getElementById('date' + j).name		=	'date' + j;
									document.getElementById('price' + i).id			=	'price' + j;
									document.getElementById('price' + j).name		=	'price' + j;
									document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
									document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
									document.getElementById('doctor' + i).id			=	'doctor' + j;
									document.getElementById('doctor' + j).name		=	'doctor' + j;

									document.getElementById('DrugsDel' + i).id			=	'DrugsDel' + j;
									document.getElementById('DrugsDel' + j).name		=	'DrugsDel' + j;
									document.getElementById('DrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTable(j)};
									reArangeId1(j);
									dynamicCals(j);
								}(i));	
							}
							document.getElementById('drugstablelength').value			=	length-1;
							grandTotal();
							if(document.getElementById('drugstablelength').value == 0) {
								document.getElementById("tblDrugs").deleteRow(0);
							}										
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('drugstablelength').value != 0){
							document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
							
						}
					}
				});
				 
			}
		function checkDosage(val,i) {
			var dUom	=	'durationUom'+i;
			var uom 	= 	'duration'+i;
			var dosageQty = 'dosageQty'+i;
			var duration = 'duration'+i;
			if(val == "SOS"|| val == "STAT") {
				$("select[name='"+dUom+"'] option[value='Day(s)']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
				if(val == "STAT") {
					$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
					$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
				} else {
					$("select[name='"+uom+"'] option[value!='1']").attr("disabled", false);
					$("select[name='"+uom+"'] option[value='0']").attr("selected", true);
				}
			} else if(val == "HS") {
				$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
				$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
			} else if(val == "ADVBYDOC"){
				$("select[name='"+dosageQty+"'] option[value='1']").attr("selected", true);
				$("select[name='"+dosageQty+"'] option[value!='1']").attr("disabled", true);
				$("select[name='"+duration+"'] option[value='1']").attr("selected", true);
				$("select[name='"+duration+"'] option[value!='1']").attr("disabled", true);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
				//document.getElementById("hQuantity"+i).disabled = true;
				//$('#predescription'+i).addClass("validate[required]");
			} else {
				$("select[name='"+dosageQty+"'] option[value='1']").attr("selected", true);
				$("select[name='"+dosageQty+"'] option[value!='1']").attr("disabled", false);
				$("select[name='"+duration+"'] option[value='1']").attr("selected", true);
				$("select[name='"+duration+"'] option[value!='1']").attr("disabled", false);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
			}
			calQuantity(val,i);
		}
	    function calQuantity(val,i) {
			var dUom		=	document.getElementById('durationUom'+i).value;
			console.log("dUom------"+dUom)
			var uom 		= 	document.getElementById('duration'+i).value;
			var dosage 		=	document.getElementById('dosages'+i).value;
			var calDosage 	= 	0;
			var calDUom		=	0;
			if(dosage != "") {  
				if(dosage == "OD") {
					calDosage 	= 	1;
				} else if(dosage == "BD") {
					calDosage 	= 	2;
				} else if(dosage == "TD") {
					calDosage 	= 	3;
				} else if(dosage == "QD") {
					calDosage 	= 	4;
				} else if(dosage == "HS") {
					calDosage 	= 	1;
				} else if(dosage == "SOS") {
					calDosage 	= 	1;
				} else if(dosage == "STAT") {
					calDosage 	= 	1;
				} else if(dosage == "ADVBYDOC") {
					calDosage 	= 	1;
				}
				if(dUom != "") {
					if(dUom == "Day(s)") {
						calDUom = 	1;
					} else if(dUom == "Week(s)") {
						calDUom = 	7;
					} else if(dUom == "Month(s)") {
						calDUom = 	30;
					} else if(dUom == "Year(s)") {
						calDUom = 	365;
					}
					console.log("uom-----"+uom);
					console.log("calDosage-----"+calDosage);
					console.log("calDUom-----"+calDUom);
					if(uom != 0) {
						document.getElementById('hQuantity'+i).value= Number(calDosage) * Number(calDUom) * Number(uom);
					}
					console.log("hquty-----"+document.getElementById('hQuantity'+i).value)
				}
			}									
		}
		
		function reArangeId(num){ 
			$('#orderDate'+num).datepicker("destroy");										
		}
		// started  by anilkumar for the data
		function reArangeId1(num){ 
			$('#date'+num).datepicker("destroy");										
		}
		function reArangeIdconsuumables(num){ 
			$('#cdate'+num).datepicker("destroy");										
		}
		// ended by anilkumar 
		$(document).ready(function(){ 
		<%	HttpSession userses		=	request.getSession(false);
			UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
			if(userr != null && userr.getEmpDetailsTbl()!=null && userr.getEmpDetailsTbl().getMasterRoleTbl()!=null) {
				userRoleId = userr.getEmpDetailsTbl().getMasterRoleTbl().getRoleId();
				roleList=new ArrayList();
				roleList.add(1113);
				roleList.add(1206);
				roleList.add(1044);%>
				document.getElementById("empRoleId").value		= '<%=userr.getEmpDetailsTbl().getMasterRoleTbl().getRoleId()%>';
				//1113 - Billing Manager, 1206 - Super Admin,1044 - Cgsl Administrator
		<%	}
			String msg = "";
			if (request.getAttribute("status") != null) {
				msg = request.getAttribute("status").toString();%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Services', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
		<%	}
			if(request.getAttribute("list")!=null && !request.getAttribute("list").equals("")){
				ArrayList<EpisodeServiceRenderedTbl>	list	=	(ArrayList<EpisodeServiceRenderedTbl>)request.getAttribute("list");
				if(list.size()>0){
					String fName	=	"";
					String lName	=	"";
					form	=	(EpisodeServiceRenderedTbl)list.get(0);%>
					document.getElementById("patientId").value		=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value		=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("episodeType").value	=	'<%=form.getEpisodeDetailsTbl().getEpisodeType()%>';
					document.getElementById("attendingDoctorId").value	=	'<%=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()%>';
					//document.getElementById("consultingDoctor").value	=	'<%=form.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl().getEmployeeId()%>';
				<%	if(form.getPatientDetailsTbl().getFirstName()!=null && !form.getPatientDetailsTbl().getFirstName().equals("")){
						fName	=	form.getPatientDetailsTbl().getFirstName();
					}
					if(form.getPatientDetailsTbl().getLastName()!=null && !form.getPatientDetailsTbl().getLastName().equals("")){
						lName	=	form.getPatientDetailsTbl().getLastName();
					}%>
					document.getElementById("patientName").value		=	'<%=fName+" "+lName%>';
				<%if(form.getPatientDetailsTbl().getMasterGenderTbl()!=null && form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){%>
					document.getElementById("gender").value		=	'<%=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%}if(form.getPatientDetailsTbl().getDob()!=null){
					SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
					String age				=	util.convertDatetoAge(sdf.format(form.getPatientDetailsTbl().getDob()));%>
					document.getElementById("age").value		=	'<%=age%>';
				<%}
				}
			}%>
			$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
			var flag = false;
			getOTSheduleData(document.getElementById("patientId").value,document.getElementById("episodeId").value);
			grandTotal();
		});
		function getOTSheduleData(patientId,episodeId){
			<%if(request.getAttribute("Otlist") != null && !request.getAttribute("Otlist").equals("")) {
				  ArrayList	Otlist	=	(ArrayList)request.getAttribute("Otlist");
				  if(Otlist.size()>0){
					  Iterator itr	=	Otlist.iterator();	
					  int ep	=	1;
					  while(itr.hasNext()){
							MultiSurAnestOtShedulingTbl ot	=	(MultiSurAnestOtShedulingTbl)itr.next();%>
							document.getElementById("serviceTbl").style.display ="table";
							var mlastRow	=	document.getElementById('serviceTbl').rows.length;
							var tbl 		= 	document.getElementById('serviceTbl');
							var lastRow 	= 	tbl.rows.length;
							var iteration 	= 	lastRow;
							var row 		= 	tbl.insertRow(lastRow);		
							if(lastRow==0) {
								$(row).addClass('hder'); 
								var cell0 = row.insertCell(0);
								var textNode = document.createTextNode('S.No');
								cell0.appendChild(textNode);
								var cell20 = row.insertCell(1);
								var textNode = document.createTextNode('Service Group');
								cell20.appendChild(textNode);
								var cell01 = row.insertCell(2);
								var textNode = document.createTextNode('Department');
								cell01.appendChild(textNode);
								var cell212 = row.insertCell(3);
								var textNode = document.createTextNode('Doctor Name');
								cell212.appendChild(textNode);
								var cell21 = row.insertCell(4);
								var textNode = document.createTextNode('Service Name');
								cell21.appendChild(textNode);
								var cell02 = row.insertCell(5);
								var textNode = document.createTextNode('Service Code');
								cell02.appendChild(textNode);
								var cell22 = row.insertCell(6);
								var textNode = document.createTextNode('Price');
								cell22.appendChild(textNode);
								var cell03 = row.insertCell(7);
								var textNode = document.createTextNode('Quantity');
								cell03.appendChild(textNode);
								var cell23 = row.insertCell(8);
								var textNode = document.createTextNode('Order Date');
								cell23.appendChild(textNode);
								var cell24 = row.insertCell(9);
								var textNode = document.createTextNode('Order By');
								cell24.appendChild(textNode);
								var cell26 = row.insertCell(10);
								var textNode = document.createTextNode('Delete');
								cell26.appendChild(textNode);
								
								var iteration = 1;
								var row = tbl.insertRow(1);
								mlastRow=0;
							}
							var cell0 		= 	row.insertCell(0);
							var el0			=	document.createElement("div");
							el0.id			=	"serSno"+iteration;
							el0.name		=	"serSno"+iteration;
							var textNode 	= 	document.createTextNode(iteration);
							el0.appendChild(textNode);
							cell0.appendChild(el0);										
							var el11 		= 	document.createElement('input') ;
							el11.type		=	'hidden';
							el11.name		=	'payerPlan'+iteration;
							el11.id			=	'payerPlan'+iteration;
							el11.value		=	'<%=ot.getEpisodePayerPlanTbl().getEpisodePayerPlanId()%>';
							cell0.appendChild(el11);
							
							var el11a 		= 	document.createElement('input') ;
							el11a.type		=	'hidden';
							el11a.name		=	'matBillHeadsCode'+iteration;
							el11a.id		=	'matBillHeadsCode'+iteration;
							el11a.value		=	'<%=ot.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId()%>';
							cell0.appendChild(el11a);
							var el11b 		= 	document.createElement('input') ;
							el11b.type		=	'hidden';
							el11b.name		=	'matMtposMara'+iteration;
							el11b.id		=	'matMtposMara'+iteration;
							el11b.value		=	'<%=ot.getMsMatServiceHeaderSpTbl().getMtposMara()%>';
							cell0.appendChild(el11b);
							
							var cell2 		= 	row.insertCell(1);
							var el2 		= 	document.createTextNode('<%=ot.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>');
							cell2.appendChild(el2);
							var el21 		= 	document.createElement('input') ;
							el21.type		=	'hidden';
							el21.name		=	'serviceGroup'+iteration;
							el21.id			=	'serviceGroup'+iteration;
							<%if(ot.getMsMatServiceHeaderSpTbl()!= null) { %>
							el21.value	 	 = '<%=ot.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>' ;	
							<%}else{ %>
							el21.value		=	"";
							<% } %>
							cell2.appendChild(el21);				
							var cell3 		=	row.insertCell(2);
							var el3 		=	document.createTextNode('<%=ot.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc()%>');
							cell3.appendChild(el3); 
							var el31 		= 	document.createElement('input') ;
							el31.type		=	'hidden';
							el31.name		=	'department'+iteration;
							el31.id			=	'department'+iteration;
							//el31.value		=	"";
							<%if(ot.getMsMatServiceHeaderSpTbl()!= null) { %>
							el31.value	 	 = '<%=ot.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId()%>' ;
							<%}%>
							cell3.appendChild(el31);
							
							var cell212 		= 	row.insertCell(3);
							var el211 		= 	document.createTextNode('<%=ot.getEmpDetailsTblByAdditionalSurgeonId1().getFirstName()%> (<%=ot.getEmpDesc()%>)');
							cell212.appendChild(el211);
							var el211 		= 	document.createElement('input') ;
							el211.type		=	'hidden';
							el211.name		=	'doctorName'+iteration;
							el211.id			='doctorName'+iteration;
							el211.size		=8;
							<%if(ot.getMsMatServiceHeaderSpTbl()!= null) { %>
							el211.value	 	 = '<%=ot.getEmpDetailsTblByAdditionalSurgeonId1().getEmployeeId()%>' ;
							<%}else{ %>
							el211.value		=	"";
							<% } %>
							cell212.appendChild(el211);	
							
							var cell4 		= 	row.insertCell(4);
							var el4 	    = 	document.createTextNode('<%=ot.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>');
							cell4.appendChild(el4);
							
							var el41 		= 	document.createElement('input') ;
							el41.type		=	'hidden';
							el41.name		=	'service'+iteration;
							el41.id			=	'service'+iteration;
							el41.value		=	'<%=ot.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
							cell4.appendChild(el41);	
							
							var el5		= 	document.createElement('input') ;
							el5.type		=	'hidden';
							el5.name		=	'empId'+iteration;
							el5.id			=	'empId'+iteration;
							el5.value		=	'<%=ot.getEmpDetailsTblByAdditionalSurgeonId1().getEmployeeId()%>';
							cell4.appendChild(el5);
							
							var el45 		= 	document.createElement('input') ;
							el45.type		=	'hidden';
							el45.name		=	'serviceAlias'+iteration;
							el45.id			=	'serviceAlias'+iteration;
							el45.value		=	"";
							cell4.appendChild(el45);
							var cell6 		= 	row.insertCell(5);
							var el46 		= 	document.createElement('input');
							el46.type 		= 	'text';
							el46.name 		= 	'serviceCode' + iteration;
							el46.id 		= 	'serviceCode' + iteration;
							el46.value		=	"";
							cell6.appendChild(el46);
							var el6		 	= 	document.createElement('input');
							el6.className	=	'input_field_text';
							el6.type		=	'hidden';
							el6.name 		= 	'frequency' + iteration;
							el6.id 			= 	'frequency' + iteration;
							el6.value		=	'';
							cell6.appendChild(el6);
							var cell7 		= 	row.insertCell(6);
							var el51 		= 	document.createElement('input');
							el51.type 		= 	'text';
							el51.name 		= 	'servicePrice' + iteration;
							el51.id 		= 	'servicePrice' + iteration;
							el51.value		=	"";
							el51.style.width='100px';
							el51.setAttribute('class','input_field_medium validate[custom[amount]]');
							cell7.appendChild(el51);
							var cell8 		=	row.insertCell(7);
							var el8 		= 	document.createElement('input');
							el8.type 		= 	'text';
							el8.name 		= 	'durationS' + iteration;
							el8.id 			= 	'durationS' + iteration;
							el8.setAttribute('class','input_field_medium validate[custom[integer]]');
							//el8.size		=	2;
							el8.style.width		=	'50px';
							el8.maxLength 	=	3;
							el8.value		=	"";
							cell8.appendChild(el8);
							el8.onchange = function(){durationS(iteration)};
							var cell9 		=	row.insertCell(8);
							var el9 		= 	document.createElement('input');
							el9.type 		= 	'text';
							el9.name 		= 	'orderDate' + iteration;
							el9.id 			= 	'orderDate' + iteration;
							el9.style.width='75px';
							el9.setAttribute('class','input_field_medium validate[custom[custdate]] text-input datepicker ');
							cell9.appendChild(el9);
							
							var cell115 	= 	row.insertCell(9);
							var el115 		= 	document.createElement('SELECT');
							el115.name 		= 	'serdoctor' + iteration;
							el115.id 		= 	'serdoctor' + iteration;
							//el115.className	=	'input_field_mdropdown validate[required]' ;
							var objOption	=	document.createElement('option') ;  
							objOption.text	=	"Select"; 
							objOption.value	=	"";
							el115.style.width='100px';
							el115.options.add(objOption);
						<% 	try {
								Hashtable ht= util.getDoctorList();
								ArrayList listOfIds =	(ArrayList)ht.get("Ids");
								Integer id			=	0;
								String desc			=	"";
								for(int i=0;i<listOfIds.size();i++) {
									id 				= 	Integer.parseInt(listOfIds.get(i).toString());
									desc 			= 	ht.get(id).toString();	  %>
									var objOption1 	= 	document.createElement('option') ;
									objOption1.text	=	"<%=desc%>"; 
									objOption1.value=	"<%=id%>";
									if("<%=id%>"==document.getElementById('attendingDoctorId').value){
										objOption1.selected = true;
									}
									el115.options.add(objOption1) ;	
						<% 		} 
							} catch (Exception e) {
								e.printStackTrace();
							} 	%>
							cell115.appendChild(el115); 

							var cell10 = row.insertCell(10);
							var el10 = document.createElement('img');
							el10.name = 'ServcDel' + iteration;
							el10.id = 'ServcDel' + iteration;
							el10.src="images/delete.png";
							el10.value=iteration;
							el10.onclick = function(){deleteRecordFromServicesTable(this.value)};
							cell10.appendChild(el10);
							
							var el11c 		= 	document.createElement('input');
							el11c.type 		= 	'hidden';
							el11c.name 		= 	'serviceAlias' + iteration;
							el11c.id 		= 	'serviceAlias' + iteration;
							el11c.value		=	"";
							cell10.appendChild(el11c);
							
							var el1111c 		= 	document.createElement('input');
							el1111c.type 	= 	'hidden';
							el1111c.name 	= 	'serPackId' + iteration;
							el1111c.id 		= 	'serPackId' + iteration;
							el1111c.value	=	"";
							cell10.appendChild(el1111c);
															
							document.getElementById('serviceTblLength').value	=	iteration;		
			<%ep++;  } 
						}
	            }
			%>  
			
		}
		function durationS(iteration){
			var val1		=	document.getElementById("durationS"+iteration).value;
			if(val1==0 || val1=="" || val1<0){
			jQuery.blockUI( { 
						theme:     true, 
						title:    'Message', 
						message:  'Please Enter Above 0 Quantity', 
						timeout:   2000 
					});
					document.getElementById("durationS"+iteration).value ="";
				}
				grandTotal();
		}
		function hQuantity(iteration){
			var val9 = document.getElementById('hQuantity'+iteration).value;
			if(val9==0 || val9=="" || val9<0){
			jQuery.blockUI( { 
						theme:     true, 
						title:    'Message', 
						message:  'Please Enter Above 0 Quantity', 
						timeout:   2000 
					});
					document.getElementById("hQuantity"+iteration).value ="";
			}
			grandTotal();
		}
		function hCQuantity(iteration){
			var val3		=	document.getElementById("hCQuantity"+iteration).value;
			if(val3==0 || val3=="" || val3<0){
			jQuery.blockUI( { 
						theme:     true, 
						title:    'Message', 
						message:  'Please Enter Above 0 Quantity', 
						timeout:   2000 
					});
					document.getElementById("hCQuantity"+iteration).value	="";
			}	
			grandTotal();
		}
		
		function checkBedCharges(){
			var length = document.getElementById("noofServices").value;
			var bedCount=0 ;
			var deleteBedCount=0;
			for(i=1;i<=length;i++){
				//alert("**"+document.getElementById("matDescName"+i).value);
				var serviceName = document.getElementById("matDescName"+i).value;
				if(serviceName!=null && serviceName!="" && serviceName==="PATIENT ROOMS"){
					bedCount= bedCount+1;
				}
				var deleteFlag = document.getElementById("deleteService"+i).checked;
				if(serviceName!=null &&  serviceName!="" && serviceName==="PATIENT ROOMS" && deleteFlag==true){
					deleteBedCount=deleteBedCount+1;
				}
			}
			//alert(bedCount);
			//alert(deleteBedCount);
			if(bedCount==deleteBedCount){
				//alert("Atleast one PATIENT Room service is mandatory");
				jQuery.blockUI( { 
						theme:     true, 
						title:    'Message', 
						message:  'Atleast One PATIENT ROOM Service is Mandatory', 
						timeout:   2000 
					});
					return false;
				
			}else{
				set('updatePrice');
			}
		}
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Modify Service Price</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="modifyServicePrice.do" method="post">
					<table width="100%" border='0'>
						<tr>
							<td align=right>Patient ID<span class="mandatory">*</span></td>
							<td colspan='3'>
								<input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" />
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetPatientValue()"/>
								<input 	name="fetch" type="submit" 	value="Search" id="fetch" onclick="set('search');" />
								<input type="hidden" id="dispatch" name="dispatch">
							</td>
							<td align=right>Episode ID<span class="mandatory">*</span></td>
							<td>
								<input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="episodeId" readonly="readonly" size="20" 	name="episodeId" value=""/>
								<input type="hidden" name="episodeType" id="episodeType"/>
								<input type="hidden" name="attendingDoctorId" id="attendingDoctorId"/>
								
							</td>
						</tr>
						<tr>
							<td align=right>Patient Name</td>
							<td>
								<input type="text" 	class="input_field_medium" id="patientName" readonly="readonly" size="20" 	name="patientName" value=""/>
							</td>
							<td align=right width="120px">Gender</td>
							<td>
								<input type="text" 	class="input_field_medium" id="gender" readonly="readonly" size="20" 	name="gender" value=""/>
							</td>
							<td align=right>Age</td>
							<td>
								<input type="text" 	class="input_field_medium" id="age" readonly="readonly" size="20" 	name="age" value=""/>
							</td>
						</tr>
					</table>
					<table width="100%" border='0' cellspacing="2" cellpadding="2" id="serviceDisplay">
						<%if(request.getAttribute("list")!=null && !request.getAttribute("list").equals("")){
							ArrayList<EpisodeServiceRenderedTbl>	list	=	(ArrayList<EpisodeServiceRenderedTbl>)request.getAttribute("list");
							int i=0;
							SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
							ArrayList grpList=new ArrayList();
							grpList.add("29");
							grpList.add("38");
							grpList.add("166");%>
							<tr><td colspan="11"><fieldset class="step"><legend>Service Wise Prices</legend></fieldset></td></tr>
							<tr class="hder" width="100%"><td width="5%">S.No</td><td width="10%">Service Group</td><td width="20%">Service Name</td><td width="15%">Service Alias</td><td width="10%">Service Code</td><td width="10%">Service Price</td><td  width="5%">Qty</td><td width="10%">Total Amount</td><td  width="5%">Date</td><td width="10%">Generated By</td><td width="5%">Delete</td></tr>
							<%for(EpisodeServiceRenderedTbl bean : list){%>
								<tr>
									<td align="center"><%=++i%></td>
									<%if(bean.getMasterMaterialGroupSpTbl()!=null){%>
										<td align="center"><%=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%></td>
									<%}else{%>
										<td align="center"></td>
									<%}%>
									
									<%String matName="";
									if(bean.getMsMatServiceHeaderSpTbl()!=null){
										if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
											if(bean.getMsServicePackRateTbl()!=null){
												matName=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"("+bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+")";
											}else{
												matName=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
											}
										}else if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021") || bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("MAT16000812") || bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("MAT16000813") ){
											matName = bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"-"+util.getDoctorFullName(bean.getEmpDetailsTblOnBehalfOrderBy());
										}else{
											matName=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
										}
									}%>
									<td align="center"><%=matName%></td>
									<%String serAlais="";
									if(bean.getServiceAlias()!=null && !bean.getServiceAlias().equalsIgnoreCase("")){
										serAlais=bean.getServiceAlias();
									}
									String serviceCode="";
									if(bean.getServiceCode()!=null && !bean.getServiceCode().equalsIgnoreCase("")){
										serviceCode=bean.getServiceCode();
									}%>
									<td align="center"><input type="text" 	class="input_field_medium validate[optional]" id="modifySerAlias<%=i%>"  name="modifySerAlias<%=i%>"  value="<%=serAlais%>"/></td>
									<td align="center"><input type="text" 	class="input_field_small validate[optional]" id="modifySerCode<%=i%>" size="10" name="modifySerCode<%=i%>"  value="<%=serviceCode%>"/></td>
									<%if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().equals("PHARMACY")){%>
									<td align="center"><input type="text" 	class="input_field_small validate[optional,custom[amount]]" style="direction:RTL;" id="modifySerPrice<%=i%>" onblur="grandTotal()" onchange="grandTotal1()" size="10" name="modifySerPrice<%=i%>"  value="<%=df.format(bean.getServicePrice())%>" /></td>
									<%} else {%>
									<td align="center"><input type="text" 	class="input_field_small validate[optional,custom[amount]]" style="direction:RTL;" id="modifySerPrice<%=i%>" onblur="grandTotal()" onchange="grandTotal1()" size="10" name="modifySerPrice<%=i%>"  value="<%=df.format(bean.getServicePrice())%>" /></td>	
									<%}%>
									<td align="center"><span id="modifySerQty<%=i%>"><%=bean.getConfirmedQty() %></span></td>
									
									
									<td align="center" ><input type="text" 	class="input_field_small validate[optional,custom[amount]]" style="direction:RTL;" id="totSerQty<%=i%>" onblur="grandTotal()" onchange="grandTotal1()" size="10" name="totSerQty<%=i%>"/></td>
									
									<script>
									var totSerQty = <%=bean.getConfirmedQty()*bean.getServicePrice() %>
									document.getElementById("totSerQty<%=i%>").value = totSerQty.toFixed(2);
									document.getElementById("totSerQty<%=i%>").disabled = true;;
									</script>
									
									<!--<td align="center" ><span id="modifySerToTpric<%=i%>"></span></td> -->
									
									<td align="right" ><%=sdf1.format(bean.getGeneratedDate()) %></td>
									<%if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equalsIgnoreCase("")){%>
										<td align="center" ><%=bean.getGeneratedBy() %></td>
									<%}else{%>
										<td align="center" >N/A</td>
									<%}%>
									<%String disabled="";
									if(bean.getMasterMaterialGroupSpTbl()!=null && grpList.contains(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId())){
										disabled="disabled";
									}if(roleList!=null && roleList.size()>0 && !roleList.contains(userRoleId)){
										disabled="disabled";
									}%>
									<td align="center"><input type="checkbox"	id="deleteService<%=i%>" size="10" name="deleteService<%=i%>"/></td>
								</tr>
								<input type="hidden" id="serviceRenderId<%=i%>" name="serviceRenderId<%=i%>" value="<%=bean.getServiceRenderedId()%>" >								
								<input type="hidden" id="matDescName<%=i%>" name="matDescName<%=i%>" value="<%=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>" >	
						<%	} %>
								<input type="hidden" id="noofServices" name="noofServices" value="<%=list.size()%>" >
								<tr>
									  <td colspan="11"><fieldset class="step"><legend>Service Order</legend></fieldset></td>
									</tr>
									<tr>
									  <td width="100%" colspan="11">
										<table width="100%">
										  <tr>
									 <%if(request.getAttribute("otDuration") != null && !request.getAttribute("otDuration").equals("")){
											    ArrayList duration=(ArrayList)request.getAttribute("otDuration");
											    Iterator<ArrayList> itr      = duration.iterator();
										   %>
										  <td width="22%" align="right">Services</td>
											<td align="left" width="80%" ><input type="text" size="25" class="input_field_large" name="serviceName" id="serviceName">
											  <input type="hidden" name="serviceId"  id="serviceId">
											  <input type="hidden" name="matGrpId"  id="matGrpId">
											  <input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onClick="resetServiceValue()"/>
											  <input type="button" value="Add" onClick="getServicePriceandUOM();"/>
											</td>
											<td>
											   <table>
											<%if(duration.size()>0){%>
											      <th class="hder">Ot</th>
												  <th class="hder">Check In</th>
												  <th class="hder">Check Out</th>
												  <th class="hder">Duration(h/m)</th>
											   <%while(itr.hasNext()){
													      ArrayList inner = itr.next(); 
												  %>
											     <tr>
												  <td width="15%"><input type="text" 	class="input_field_medium" id="ot" readonly="readonly" name="ot"  value="<%=inner.get(0)%>"/></td>
											      <td width="15%"><input type="text" 	class="input_field_medium" id="checkin" readonly="readonly" name="checkin"  value="<%=inner.get(1)%>"/></td>
											      <td width="15%"><input type="text" 	class="input_field_medium" id="checkout" readonly="readonly" name="checkout" value="<%=inner.get(2)%>"/></td>
											      <td width="15%"><input type="text" 	class="input_field_medium" id="duration" readonly="readonly" name="duration" value="<%=inner.get(3)%>" /></td>
                                                </tr>
											  <%} 
											}%>
										      </table>
										  </td>
									  <%}else{%>
										     <td width="22%" align="right">Services</td>
											 <td align="left" width="80%" ><input type="text" size="25" class="input_field_large" name="serviceName" id="serviceName">
											  <input type="hidden" name="serviceId"  id="serviceId">
											  <input type="hidden" name="matGrpId"  id="matGrpId">
											  <input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onClick="resetServiceValue()"/>
											  <input type="button" value="Add" onClick="getServicePriceandUOM();"/>
											 </td>
										  <%}%>
										 </tr>
										  <tr  id="docRow" style="display:none;">
											<td align="right">Doctor</td>
											<td>
												<select id="consultingDoctor" name="consultingDoctor" class="input_field_medium validate[optional]" >
													<option value="">Select</option>
											<%		try {
														Hashtable ht		= 	util.getDoctorList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														int id				=	0; 
														String desc			=	"";
														if(listOfIds != null) {
															for(int j=0;j<listOfIds.size();j++) {
																id 			= 	Integer.parseInt(listOfIds.get(j).toString());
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
										</table></td>
									</tr>
									<tr>
									  <td colspan="11"><table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none;">
										  <tr class="hder">
											<td>S.No</td>
											<td>Service Group</td>
											<td>Department</td>
											<td>Doctor Name</td>
											<td>Service Name</td>
											<td>Service Code</td>
											<td>Charge</td>
											<td>Quantity</td>
											<td>Order Date</td>
											<td>Order By</td>
											<td>Delete</td>
										  </tr>
										</table>
										<input type="hidden" name="serviceTblLength" id="serviceTblLength" value="0"/>
									  </td>
									</tr>
									<tr>
										<td width="100%" colspan="11">
											<table width="100%">
												<tr>
													<td ><fieldset class="step"><legend>Medication Order</legend></fieldset></td>
												</tr>
												<tr>
													<td width="100%">
														<table width="100%">
															<tr id="drugsRow">
																<td width="22%" align="right">Medication</td>
																<td width="80%" align="left">
																											
																<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium"/>
																
																<input type="hidden" id="drugsID" name="drugsID"/>
																<input type="hidden" id="favUser" name="favUser" value="">
																<input type="hidden" id="favImage" name="favImage" value="">
																<input type="hidden" id="strength" name="strength"/>
																<input type="hidden" id="previousOrders" name="previousOrders"/>
																
																<!--<input type="hidden" id="medicalDiscipline" name="medicalDiscipline"/>-->
																<input type="hidden" name="drugstablelength" id="drugstablelength" />
																<input type="button" id="drugResetBtn" name="drugResetBtn" value="Clear" onclick="resetDrugValue()"/>
																<!--	<input name="button2" type="button" onclick="MM_openBrWindow('drugSFS.jsp?purpose=drugs','123','scrollbars=yes,width=835,height=650')"  value="..." />--> <!--<input type="button" name="add" value="Add" onclick="addRowToDrugsTable(); "/>-->
																<!-- <input type="checkbox" id="favCheck" name="favCheck" onclick="changeAutoCompleteSource(this.checked)"/> From Favourites -->
																</td>
															</tr>
														</table>
													</td>	
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td colspan="11"> 
											<table class="odd" id="tblDrugs" border="0" width="100%">
																		  
											</table>
											<input type="hidden" name="drugstablelength" id="drugstablelength" />
										</td>
									</tr>
									<tr>
										<td width="100%" colspan="11">
											<table width="100%">
												<tr>
													<td ><fieldset class="step"><legend>Consumables Order</legend></fieldset></td>
												</tr>
												<tr>
													<td width="100%">
														<table width="100%">
															<tr id="drugsRow">
																<td width="22%" align="right">Consumables</td>
																<td width="80%" align="left">
																														
																	<input type="text" name="Consumables" id="Consumables" size="25" class="input_field_medium"/>
																				
																	<input type="hidden" id="consumablesID" name="consumablesID"/>
																	<input type="hidden" id="favUser" name="favUser" value="">
																	<input type="hidden" id="favImage" name="favImage" value="">
																	<input type="hidden" id="strength" name="strength"/>
																	<input type="hidden" id="previousOrders" name="previousOrders"/>
																			
																	<!--<input type="hidden" id="medicalDiscipline" name="medicalDiscipline"/>-->
																	<!--<input type="hidden" name="drugstablelength" id="drugstablelength" />-->
																	<input type="button" id="consuemableResetBtn" name="consuemableResetBtn" value="Clear" onclick="resetConsumableValues()"/>
																	<!--	<input name="button2" type="button" onclick="MM_openBrWindow('drugSFS.jsp?purpose=drugs','123','scrollbars=yes,width=835,height=650')"  value="..." />--> <!--<input type="button" name="add" value="Add" onclick="addRowToDrugsTable(); "/>-->
																	<!-- <input type="checkbox" id="favCheck" name="favCheck" onclick="changeAutoCompleteSource(this.checked)"/> From Favourites -->
																</td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>		
									</tr>
									<tr>
										<td colspan="11"> 
											<table class="odd" id="tblConsumables" border="0" width="100%">
																			  
											</table>
											<input type="hidden" name="consumablestablelength" id="consumablestablelength" />
										</td>
									</tr>
									<tr >
									<td width="100%" colspan="11" style="padding-top:20px;">
											<table width="100%">
												<tbody><tr>
													<td><fieldset class="step"><legend>Grand Total :<input type="text" name="grdTotal" id="grdTotal" readonly/></legend></fieldset></td>
												</tr>
											
											</tbody></table>
										</td>
									</tr>
									<tr>
										<th class='tblFooters' align='right' colspan='11'>
											<input type="button" id="save" name="save" value="Save" class="addPointerEvents"  onclick="checkBedCharges();">
											
											<input type="button" id="reset" name="reset" onclick="restValues();" value="Reset"/>
										</th>	
									</tr>
					<%	}%>
									<tr><td><input type="hidden" id="empRoleId" name="empRoleId"/></td>
									</tr>
					</table>
				</form>				
			</div>
			<script>
				function grandTotal1(){
							var noofServices=document.getElementById('noofServices').value;
							var modifyServICePrice =0;
							for(var A=1;A<=noofServices;A++){
							var modifySerPriceText = document.getElementById('modifySerPrice'+A).value;
							var modifySerQty = document.getElementById('modifySerQty'+A).innerHTML;
							var amount=(modifySerQty)*(modifySerPriceText);
							var totSerQty = document.getElementById('totSerQty'+A).value=amount.toFixed(2); ;
					 
				}
					}
				function grandTotal2(){
							
					}
			</script>
			<script> 
			function grandTotal(){				
				var noofServices=document.getElementById('noofServices').value;
				var serviceTbl=document.getElementById('serviceTblLength').value;
				var drugstable=document.getElementById('drugstablelength').value;
				var consumablestable=document.getElementById('consumablestablelength').value;
				//For Services
				var modifyServICePrice =0;
				for(var iN=1;iN<=noofServices;iN++){
					
					/* var modifySerPriceText = document.getElementById('modifySerPrice'+iN).value;
					var modifySerQty = document.getElementById('modifySerQty'+iN).innerHTML;
					if(modifySerPriceText !="null" && modifySerPriceText !="" && modifySerPriceText !=undefined){
					
					modifySerPriceText;
					}else{
						modifySerPriceText=0;
					}
					
					modifySerPriceText = modifySerPriceText*parseInt(modifySerQty);
					
					modifyServICePrice = modifyServICePrice+parseFloat(modifySerPriceText);	 */
					 var modifySerPriceText = document.getElementById('totSerQty'+iN).value;
					 modifyServICePrice = modifyServICePrice+parseFloat(modifySerPriceText);
					
				}
				
				var servicePrice=0;
				for(var iS=1;iS<=serviceTbl;iS++){
					 var servicePriceText = document.getElementById('servicePrice'+iS).value;
					 var val1 = document.getElementById('durationS'+iS).value;
					   servicePriceText=(val1)*(servicePriceText);
					   servicePrice =servicePrice + parseFloat(servicePriceText);				
				}	
		//for medications
				var price = 0;
				 for(var iT=1;iT<=drugstable;iT++){
					 var priceText = document.getElementById('price'+iT).value;
					  var val9 = document.getElementById('hQuantity'+iT).value;
					  priceText=(val9)*(priceText);
					 price = price+parseFloat(priceText);
				}
			//for consumables
				var cprice = 0;
				for(var iU=1;iU<=consumablestable;iU++){
					var conspriceText = document.getElementById('cprice'+iU).value;
					var val3		=	document.getElementById("hCQuantity"+iU).value;
					 conspriceText=(val3)*(conspriceText);
					cprice = cprice+parseFloat(conspriceText);
				}
				var grandTotal =modifyServICePrice+servicePrice+price+cprice;
				document.getElementById('grdTotal').value = grandTotal.toFixed(2);
			}
			</script>
		</div>
	</body>	
