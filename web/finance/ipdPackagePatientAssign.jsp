<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.IpdPackageHdrPatientTbl" %>
<%@ page import="com.cgsl.neura.bean.IpdPacBillHeadsPatTbl" %>
<%@ page import="com.cgsl.neura.bean.IpdPacBedTypePatTbl" %>
<%@ page import="com.cgsl.neura.bean.IpdPacServicePackPatTbl" %> 
<%@ page import="com.cgsl.neura.bean.IpdPacExcludeServicesPatTbl" %> 

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request); 
   Hashtable rateTypeHT		=	util.getRateTypeList();
   Hashtable billHeadsHT		=	util.getBillHeadList();
   //Hashtable billHeadsSubHT	=	util.getBillHeadSubList();
   Hashtable billHeadsSubHT		=	null;
   Hashtable servicesHT		=	util.getMaterialSPListForInvestAndOthersOnly();
   Hashtable excServicesHT		=	util.getMaterialSPListForInvestAndPharmacyOnly();
   %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.IpdPackageHdrPatientTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
			
			$(function() {
				$('#fromDate').datepicker({ 
					//maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				/*$('#toDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });*/
			});
			
	function set(target, event) {
		if (event) {
			event.preventDefault();
			}
		//var $button = $('#target');
		var $button  = $('#' + target);
		if ($button.hasClass('disabled')) {
        return false;
		}
		$button.addClass('disabled pointerEvents');
		if (document.saveForm && document.saveForm.dispatch) {
        document.saveForm.dispatch.value = target;
        document.saveForm.submit();
		} else {
        console.error("Form or dispatch element not found");
        return false;
		}
		setTimeout(function () {
        $button.removeClass('disabled pointerEvents');
		}, 8000);
	}



						
			function addConditionBedRows() {
				var mlastRow=document.getElementById('bedDetailsTbl').rows.length-1;
				var tbl = document.getElementById('bedDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Bed Type');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Quantity');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					var cell9 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('bedDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacBedTypeId' + iteration;
					el12.id 		= 	'ipdPacBedTypeId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'bedTypeId' + iteration;
					el0.id 			= 	'bedTypeId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						//Hashtable ht		=	util.getRateTypeList();
						ArrayList listOfIds =	(ArrayList)rateTypeHT.get("Ids");
						int id				=	0;
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	Integer.parseInt(listOfIds.get(i).toString());
							desc 			= 	rateTypeHT.get(id).toString();	  %>
							var objOption1 	= 	document.createElement('option') ;
							objOption1.text	=	"<%=desc%>"; 
							objOption1.value=	"<%=id%>";
							el0.options.add(objOption1) ;	
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'bedQuantity' + iteration;
					el2.id = 'bedQuantity' + iteration;
					el2.size = 15;
					//el2.readOnly = true;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell3 = row.insertCell(2);
					var el3 = document.createElement('img');
					el3.type = 'image';
					el3.name = 'bdel' + iteration;
					el3.id = 'bdel' + iteration;
					el3.src="images/delete.png";
					el3.onclick = function(){deleteRecordFromBedTable(iteration)};
					cell3.appendChild(el3);
				}
			}
			
			function deleteRecordFromBedTable(event) {
				var index= event;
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
								var tbl 		= 	document.getElementById('bedDetailsTbl');
								var length  	= 	tbl.rows.length;
								document.getElementById("bedDetailsTbl").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('bedTypeId'+i).id				=	'bedTypeId' + j;
										document.getElementById('bedTypeId'+j).name				=	'bedTypeId' + j;
										document.getElementById('bedQuantity'+i).id				=	'bedQuantity' + j;
										document.getElementById('bedQuantity'+j).name			=	'bedQuantity' + j;
										document.getElementById('bdel'+i).id					=	'bdel' +j;
										document.getElementById('bdel'+j).name					=	'bdel' + j;
										document.getElementById('bdel'+j).onclick				=	function(){deleteRecordFromBedTable(j)};
									}(i));
								}
								document.getElementById('bedDetailsTblLength').value			=	length-2;
								if(document.getElementById('bedDetailsTblLength').value == 0){
									document.getElementById("bedDetailsTbl").deleteRow(0);
								}
								$(this).remove();
								
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('bedDetailsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(){deleteRecordFromBedTable(j)};
							}
						}
					});
			}
			
			//bill Head Script
			
			function addConditionBillHeadRows() {
				var mlastRow=document.getElementById('billHDetailsTbl').rows.length-1;
				var tbl = document.getElementById('billHDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Bill Head');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Limit(Rs)');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					var cell9 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('billHDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacBillHeadsId' + iteration;
					el12.id 		= 	'ipdPacBillHeadsId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'billHeadId' + iteration;
					el0.id 			= 	'billHeadId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						//Hashtable ht		=	util.getBillHeadList();
						ArrayList listOfIds =	(ArrayList)billHeadsHT.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	billHeadsHT.get(id).toString();	  %>
							var objOption1 	= 	document.createElement('option') ;
							objOption1.text	=	"<%=desc%>"; 
							objOption1.value=	"<%=id%>";
							el0.options.add(objOption1) ;	
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'billHeadAmt' + iteration;
					el2.id = 'billHeadAmt' + iteration;
					el2.size = 15;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'bhdel' + iteration;
					el9.id = 'bhdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromBillHeadTable(iteration)};
					cell9.appendChild(el9); 
				}
			}
			
			function deleteRecordFromBillHeadTable(event) {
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
								var tbl 		= 	document.getElementById('billHDetailsTbl');
								var length  	= 	tbl.rows.length;
								document.getElementById("billHDetailsTbl").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('billHeadId'+i).id				=	'billHeadId' + j;
										document.getElementById('billHeadId'+j).name			=	'billHeadId' + j;
										document.getElementById('billHeadAmt'+i).id				=	'billHeadAmt' + j;
										document.getElementById('billHeadAmt'+j).name			=	'billHeadAmt' + j;
										document.getElementById('bhdel'+i).id					=	'bhdel'+j;
										document.getElementById('bhdel'+j).name					=	'bhdel'+j;
										document.getElementById('bhdel'+j).onclick				=	function(){deleteRecordFromBillHeadTable(j)};
									}(i));
								}
								document.getElementById('billHDetailsTblLength').value			=	length-2;
								if(document.getElementById('billHDetailsTblLength').value == 0){
									document.getElementById("billHDetailsTbl").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('billHDetailsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(){deleteConditionRows(j)};
							}
						}
					});
			}
			//Bill Sub Head
			
			function addConditionBillSubHeadRows() {
				var mlastRow=document.getElementById('billSubHDetailsTbl').rows.length-1;
				var tbl = document.getElementById('billSubHDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Bill Sub Head');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Sub Limit');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					var cell9 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode); 
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('billSubHDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacBillSubHeadsId' + iteration;
					el12.id 		= 	'ipdPacBillSubHeadsId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'billSubHeadId' + iteration;
					el0.id 			= 	'billSubHeadId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						if(billHeadsSubHT!=null){
							//Hashtable ht		=	util.getBillHeadSubList();
							ArrayList listOfIds =	(ArrayList)billHeadsSubHT.get("Ids");
							String id			=	"";
							String desc			=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 				= 	listOfIds.get(i).toString();
								desc 			= 	billHeadsSubHT.get(id).toString();	  %>
								var objOption1 	= 	document.createElement('option') ;
								objOption1.text	=	"<%=desc%>"; 
								objOption1.value=	"<%=id%>";
								el0.options.add(objOption1) ;	
					<% 		} 
						}
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'billSubHeadAmt' + iteration;
					el2.id = 'billSubHeadAmt' + iteration;
					el2.size = 15;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'bshdel' + iteration;
					el9.id = 'bshdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromBillSubTable(iteration)};
					cell9.appendChild(el9);
				}
			}
			
			function deleteRecordFromBillSubTable(event) {
				var index= event;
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
								var tbl 		= 	document.getElementById('billSubHDetailsTbl');
								var length  	= 	tbl.rows.length;
								document.getElementById("billSubHDetailsTbl").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('billSubHeadId'+i).id				=	'billSubHeadId' + j;
										document.getElementById('billSubHeadId'+j).name				=	'billSubHeadId' + j;
										document.getElementById('billSubHeadAmt'+i).id				=	'billSubHeadAmt' + j;
										document.getElementById('billSubHeadAmt'+j).name			=	'billSubHeadAmt' + j;
										document.getElementById('bshdel'+i).id						=	'bshdel' +j;
										document.getElementById('bshdel'+j).name					=	'bshdel' + j;
										document.getElementById('bshdel'+j).onclick				=	function(){deleteRecordFromBillSubTable(j)};
									}(i));
								}
								document.getElementById('billSubHDetailsTblLength').value			=	length-2;
								if(document.getElementById('billSubHDetailsTblLength').value == 0){
									document.getElementById("billSubHDetailsTbl").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('billSubHDetailsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(){deleteRecordFromBillSubTable(j)};
							}
						}
					});
			}
			
			//Services
			
			function addConditionServicesRows() {
				var mlastRow=document.getElementById('serDetailsTbl').rows.length-1;
				var tbl = document.getElementById('serDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Services');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Quantity');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					var cell9 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode); 
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('serDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacServicePackId' + iteration;
					el12.id 		= 	'ipdPacServicePackId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'servicesId' + iteration;
					el0.id 			= 	'servicesId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						//Hashtable ht		=	util.getMaterialSPListForInvestAndOthersOnly();
						ArrayList listOfIds =	(ArrayList)servicesHT.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	servicesHT.get(id).toString();	  %>
							var objOption1 	= 	document.createElement('option') ;
							objOption1.text	=	"<%=desc%>"; 
							objOption1.value=	"<%=id%>";
							el0.options.add(objOption1) ;	
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'serviceQty' + iteration;
					el2.id = 'serviceQty' + iteration;
					el2.size = 15;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'serdel' + iteration;
					el9.id = 'serdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromServiceTable(iteration)};
					cell9.appendChild(el9); 
				}
			}
			
			
			function deleteRecordFromServiceTable(event) {
				var index= event;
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
								var tbl 		= 	document.getElementById('serDetailsTbl');
								var length  	= 	tbl.rows.length;
								document.getElementById("serDetailsTbl").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('servicesId'+i).id				=	'servicesId' + j;
										document.getElementById('servicesId'+j).name				=	'servicesId' + j;
										document.getElementById('serviceQty'+i).id				=	'serviceQty' + j;
										document.getElementById('serviceQty'+j).name			=	'serviceQty' + j;
										document.getElementById('serdel'+i).id						=	'serdel' +j;
										document.getElementById('serdel'+j).name					=	'serdel' + j;
										document.getElementById('serdel'+j).onclick				=	function(){deleteRecordFromServiceTable(j)};
									}(i));
								}
								document.getElementById('serDetailsTblLength').value			=	length-2;
								if(document.getElementById('serDetailsTblLength').value == 0){
									document.getElementById("serDetailsTbl").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('serDetailsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(){deleteRecordFromServiceTable(j)};
							}
						}
					});
			}
			//Exclude Services
			
			function addConditionExcServicesRows() {
				var mlastRow=document.getElementById('excSerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('excSerDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Exclude Services');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					//Delete button
					var cell9 = row.insertCell(1);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode); 
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('excSerDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacExcServicePackId' + iteration;
					el12.id 		= 	'ipdPacExcServicePackId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'excServicesId' + iteration;
					el0.id 			= 	'excServicesId' + iteration;
					el0.setAttribute('class','input_field_ldropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						//Hashtable ht		=	util.getMaterialSPListForInvestAndPharmacyOnly();
						ArrayList listOfIds =	(ArrayList)excServicesHT.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	excServicesHT.get(id).toString();	  %>
							var objOption1 	= 	document.createElement('option') ;
							objOption1.text	=	"<%=desc%>"; 
							objOption1.value=	"<%=id%>";
							el0.options.add(objOption1) ;	
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					var cell9 = row.insertCell(1);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'excSerdel' + iteration;
					el9.id = 'excSerdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromExcServiceTable(iteration)};
					cell9.appendChild(el9); 
				}
			}
			
			
			function deleteRecordFromExcServiceTable(event) {
				var index= event;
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
								var tbl 		= 	document.getElementById('excSerDetailsTbl');
								var length  	= 	tbl.rows.length;
								document.getElementById("excSerDetailsTbl").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('excServicesId'+i).id				=	'excServicesId' + j;
										document.getElementById('excServicesId'+j).name				=	'excServicesId' + j;
										document.getElementById('excSerdel'+i).id					=	'excSerdel' +j;
										document.getElementById('excSerdel'+j).name					=	'excSerdel' + j;
										document.getElementById('excSerdel'+j).onclick				=	function(){deleteRecordFromExcServiceTable(j)};
									}(i));
								}
								document.getElementById('excSerDetailsTblLength').value			=	length-2;
								if(document.getElementById('excSerDetailsTblLength').value == 0){
									document.getElementById("excSerDetailsTbl").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							/*if(document.getElementById('excSerDetailsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(){deleteRecordFromExcServiceTable(j)};
							}*/
						}
					});
			}
			function getIpdPkgDetails(value){
				if(document.getElementById("patientId").value !=""){
					if(value!=""){
						if(document.getElementById("bedDetailsTblLength").value>0){
							$("#bedDetailsTbl tr").remove();
							document.getElementById("bedDetailsTblLength").value=0;
						}if(document.getElementById("serDetailsTblLength").value>0){
							$("#serDetailsTbl tr").remove();
							document.getElementById("serDetailsTblLength").value=0
						} if(document.getElementById("billHDetailsTblLength").value>0){
							$("#billHDetailsTbl tr").remove();
							document.getElementById("billHDetailsTblLength").value=0;
						} if(document.getElementById("billSubHDetailsTblLength").value>0){
							$("#billSubHDetailsTbl tr").remove();
							document.getElementById("billSubHDetailsTblLength").value=0;
						}
						$.ajax({
							type: "POST",
							url: "ajaxAction.do?dispatch=getIpdPkgDetails&packageId="+value+"&interPatPer="+document.getElementById("interPatPer").value,
							dataType:"json",
							success: function(data){
								if(data.Messages.length){
									$.each(data.Messages, function(i,small){
										$.each(small, function(property, cheif) {
											//console.log("property----"+property);
											if(property=="ipdHdtAmtStay"){
												if(cheif.length){
													$.each(cheif, function(s,packAmtStay){
														document.getElementById("packageAmount").value=packAmtStay.packAmt;
														document.getElementById("noOfDaysStay").value=packAmtStay.noStay;
														if(packAmtStay.grpId=="Z010"){
															disableOnChange(packAmtStay.payerActive,'rateId');
														}else if(packAmtStay.grpId=="Z003"){
															disableOnChange(packAmtStay.payerActive,'payerId');
														}else if(packAmtStay.grpId=="Z005"){
															disableOnChange(packAmtStay.payerActive,'tpaCorporateId');
														}
													});	
												}
											}
											if(property=="bedTypeArray"){
												if(cheif.length){
													$.each(cheif, function(s,bedData){
													//console.log("property----"+property);
														addConditionBedRowsForAjax(bedData);
													});	
												}
											}if(property=="billHeadArray"){
												if(cheif.length){
													$.each(cheif, function(s,billHdrData){
														addConditionBillHeadRowsForAjax(billHdrData);
													});	
												}
											}if(property=="billSubHeadArray"){
												if(cheif.length){
													$.each(cheif, function(s,billSubHdrData){
														addConditionBillSubHeadRowsForAjax(billSubHdrData)
													});	
												}
											}if(property=="packServiceArray"){
												if(cheif.length){
													$.each(cheif, function(s,packSerData){
														addConditionServicesRowsForAjax(packSerData);
													});	
												}
											}if(property=="packExcServiceArray"){
												if(cheif.length){
													$.each(cheif, function(s,packExcSerData){
														addConditionExcServicesRowsForAjax(packExcSerData);
													});	
												}
											}
										});	
									});
								}
							}
						});
					}else {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'IPD Package Payer Rate ', 
							message:  'Select Ipd Package', 
							timeout:   2000 
						});
					}
				}else{
					document.getElementById('service').value = '';
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'IPD Package Payer Rate ', 
			            message:  'Please select PatientId', 
			            timeout:   2000 
			        });
				}
			}
			
			function addConditionBedRowsForAjax(bedData) {
				var mlastRow=document.getElementById('bedDetailsTbl').rows.length-1;
				var tbl = document.getElementById('bedDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					cell2.style.width="40%";
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Bed Type');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Quantity');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					var cell9 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('bedDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacBedTypeId' + iteration;
					el12.id 		= 	'ipdPacBedTypeId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'bedTypeId' + iteration;
					el0.id 			= 	'bedTypeId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					el0.onchange	=	function(){checkDuplicate(el0.id)};
					//var objOption	=	document.createElement('option') ;  
					//objOption.text	=	"Select"; 
					//objOption.value	=	"";
					//el0.options.add(objOption);
				<% 	try {
						//Hashtable ht		=	util.getRateTypeList();
						ArrayList listOfIds =	(ArrayList)rateTypeHT.get("Ids");
						int id				=	0;
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	Integer.parseInt(listOfIds.get(i).toString());
							desc 			= 	rateTypeHT.get(id).toString();	  %>
							//alert("----"+bedData.bid);
							if('<%=id%>'==bedData.bid){	
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el0.options.add(objOption1) ;	
								objOption1.selected=true;	
							}else{
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								objOption1.disabled=true;
								el0.options.add(objOption1) ;	
							}
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'bedQuantity' + iteration;
					el2.id = 'bedQuantity' + iteration;
					el2.size = 15;
					//el2.readOnly = true;
					el2.value = bedData.bqty;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					el9.type = 'image';
					el9.name = 'bdel' + iteration;
					el9.id = 'bdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromBedTable(iteration)};
					cell9.appendChild(el9);
				}
			}
			
			function addConditionServicesRowsForAjax(packSerData) {
				var mlastRow=document.getElementById('serDetailsTbl').rows.length-1;
				var tbl = document.getElementById('serDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					cell2.style.width="40%";
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Services');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Quantity');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					var cell9 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode); 
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('serDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacServicePackId' + iteration;
					el12.id 		= 	'ipdPacServicePackId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'servicesId' + iteration;
					el0.id 			= 	'servicesId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					//var objOption	=	document.createElement('option') ;  
					//objOption.text	=	"Select"; 
					//objOption.value	=	"";
					//el0.options.add(objOption);
				<% 	try {
						//Hashtable ht		=	util.getMaterialSPListForInvestAndOthersOnly();
						ArrayList listOfIds =	(ArrayList)servicesHT.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	servicesHT.get(id).toString();	  %>
							if('<%=id%>'==packSerData.matSercode){	
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el0.options.add(objOption1) ;	
								objOption1.selected=true;	
							}else{
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								objOption1.disabled=true;
								el0.options.add(objOption1) ;	
							}
							//el0.options.add(objOption1) ;	
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'serviceQty' + iteration;
					el2.id = 'serviceQty' + iteration;
					el2.size = 15;
					//el2.readOnly = true;
					el2.value = packSerData.matSerqty;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'serdel' + iteration;
					el9.id = 'serdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromServiceTable(iteration)};
					cell9.appendChild(el9); 
				}
			}
			function addConditionExcServicesRowsForAjax(packExcSerData) {
				var mlastRow=document.getElementById('excSerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('excSerDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					cell2.style.width="40%";
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Exclude Services');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					//Delete button
					var cell9 = row.insertCell(1);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode); 
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('excSerDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacExcServicePackId' + iteration;
					el12.id 		= 	'ipdPacExcServicePackId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'excServicesId' + iteration;
					el0.id 			= 	'excServicesId' + iteration;
					el0.setAttribute('class','input_field_ldropdown validate[required]');
					
				<% 	try {
						//Hashtable ht		=	util.getMaterialSPListForInvestAndPharmacyOnly();
						ArrayList listOfIds =	(ArrayList)excServicesHT.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	excServicesHT.get(id).toString();	  %>
							if('<%=id%>'==packExcSerData.excMatSerId){	
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el0.options.add(objOption1) ;	
								objOption1.selected=true;	
							}else{
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								objOption1.disabled=true;
								el0.options.add(objOption1) ;	
							}
							//el0.options.add(objOption1) ;	
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					
					var cell9 = row.insertCell(1);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'excSerdel' + iteration;
					el9.id = 'excSerdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromExcServiceTable(iteration)};
					cell9.appendChild(el9); 
				}
			}
			//Bill Sub Head
			
			function addConditionBillSubHeadRowsForAjax(billSubHdrData) {
				var mlastRow=document.getElementById('billSubHDetailsTbl').rows.length-1;
				var tbl = document.getElementById('billSubHDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					cell2.style.width="40%";
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Bill Sub Head');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Sub Limit');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					var cell9 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode); 
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('billSubHDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacBillSubHeadsId' + iteration;
					el12.id 		= 	'ipdPacBillSubHeadsId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'billSubHeadId' + iteration;
					el0.id 			= 	'billSubHeadId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					//var objOption	=	document.createElement('option') ;  
					//objOption.text	=	"Select"; 
					//objOption.value	=	"";
					//el0.options.add(objOption);
				<% 	try {
						if(billHeadsSubHT!=null){
							//Hashtable ht		=	util.getBillHeadSubList();
							ArrayList listOfIds =	(ArrayList)billHeadsSubHT.get("Ids");
							String id			=	"";
							String desc			=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 				= 	listOfIds.get(i).toString();
								desc 			= 	billHeadsSubHT.get(id).toString();	  %>
								if('<%=id%>'== billSubHdrData.billSubId){	
									var objOption1 = document.createElement('option') ;
									objOption1.text="<%=desc%>"; 
									objOption1.value="<%=id%>";
									el0.options.add(objOption1) ;	
									objOption1.selected=true;	
								}else{
									var objOption1 = document.createElement('option') ;
									objOption1.text="<%=desc%>"; 
									objOption1.value="<%=id%>";
									objOption1.disabled=true;
									el0.options.add(objOption1) ;	
								}
					<% 		}
						}
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'billSubHeadAmt' + iteration;
					el2.id = 'billSubHeadAmt' + iteration;
					el2.size = 15;
					//el2.readOnly = true;
					el2.value = billSubHdrData.billSubqty;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'bshdel' + iteration;
					el9.id = 'bshdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromBillSubTable(iteration)};
					cell9.appendChild(el9); 
				}
			}
			
			//bill Head Script
			
			function addConditionBillHeadRowsForAjax(billHdrData) {
				var mlastRow=document.getElementById('billHDetailsTbl').rows.length-1;
				var tbl = document.getElementById('billHDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell2 = row.insertCell(0);
					cell2.style.width="40%";
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Bill Head');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Limit(Rs)');
					el12.appendChild(textNode);
					el12.appendChild(sp);
					cell3.appendChild(el12);
					//Delete button
					var cell9 = row.insertCell(2);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode); 
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('billHDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacBillHeadsId' + iteration;
					el12.id 		= 	'ipdPacBillHeadsId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'billHeadId' + iteration;
					el0.id 			= 	'billHeadId' + iteration;
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					//var objOption	=	document.createElement('option') ;  
					//objOption.text	=	"Select"; 
					//objOption.value	=	"";
					//el0.options.add(objOption);
				<% 	try {
						//Hashtable ht		=	util.getBillHeadList();
						ArrayList listOfIds =	(ArrayList)billHeadsHT.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	billHeadsHT.get(id).toString();	  %>
							if('<%=id%>'==billHdrData.billId){	
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el0.options.add(objOption1) ;	
								objOption1.selected=true;	
							}else{
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								objOption1.disabled=true;
								el0.options.add(objOption1) ;	
							}
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'billHeadAmt' + iteration;
					el2.id = 'billHeadAmt' + iteration;
					el2.size = 15;
					//el2.readOnly = true;
					el2.value = billHdrData.bqty;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'bhdel' + iteration;
					el9.id = 'bhdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromBillHeadTable(iteration)};
					cell9.appendChild(el9); 
				}
			}
			// added by Anilkumar for refresh.
			 function refreshCurrentPatient(){
				 location.reload();
			 }
			function loadValues(reset) {
		<%		if(request.getAttribute("ipdPacPayerRateHeader") != null) {
					form 	=	(IpdPackageHdrPatientTbl) request.getAttribute("ipdPacPayerRateHeader");%>
					document.getElementById('packClear').disabled=true;
					document.getElementById('bedAdd').disabled=true;
					document.getElementById('billhAdd').disabled=true;
					document.getElementById('bilshAdd').disabled=true;
					document.getElementById('serAdd').disabled=true;
					document.getElementById('excSerAdd').disabled=true;
		<%			if(form.getIpdPackageHdrPatientId()!=null){   %>
						$("#ipdPackageHdrPatientId").val('<%=form.getIpdPackageHdrPatientId()%>');
		<%			}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z010")) {  %>
						$("#rateId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
						$("#rateId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
						$("#payerId").attr("disabled",true);
						$("#tpaCorporateId").attr("disabled",true);
	<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z004")) {  %>
						$("#payerId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
						$("#payerId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
						$("#rateId").attr("disabled",true);
						$("#tpaCorporateId").attr("disabled",true);
	<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003")) {  %>
						$("#tpaCorporateId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
						$("#tpaCorporateId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
						$("#rateId").attr("disabled",true);
						$("#payerId").attr("disabled",true);
	<%				}if(form.getPatientDetailsTbl()!=null){ %>
						$("#patientId").val('<%=form.getPatientDetailsTbl().getPatientId()%>');
	<%					if(form.getPatientDetailsTbl().getFirstName()!=null){			%>
							$("#patientName").val('<%=form.getPatientDetailsTbl().getFirstName()%>');
	<%					}					
					}if(form.getEpisodeDetailsTbl()!=null){ %>
						$("#episodeId").val('<%=form.getEpisodeDetailsTbl().getEpisodeId()%>');
		<%			}if(form.getMasterRateTypeTbl()!=null){ %>
						$("#rateTypeId").val('<%=form.getMasterRateTypeTbl().getRateTypeId()%>');
						$("#rateTypeDesc").val('<%=form.getMasterRateTypeTbl().getRateTypeDesc()%>');
		<%			}
					if(form.getIpdPackageHdrCustTbl()!=null){ 
						String materialDesc="";
						String materialId="";
						String payerName="";
						if(form.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl()!=null){
							materialDesc=form.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
							materialId=form.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
						}
						if(form.getIpdPackageHdrCustTbl().getMsCustomerSpTbl()!=null){
							payerName=form.getIpdPackageHdrCustTbl().getMsCustomerSpTbl().getName1();
						}
						String name=materialDesc+" => "+payerName+" => "+materialId;%>
						$("#packageName").val('<%=name%>');
						$("#service").val('<%=form.getIpdPackageHdrCustTbl().getIpdPackageHdrCustId()%>');
		<%			}
					if(form.getNoOfDaysStay()!=null){     %>
						$("#noOfDaysStay").val('<%=form.getNoOfDaysStay()%>');
						document.getElementById("noOfDaysStay").readOnly		=	true;
		<%			}if(form.getPackageAmount()!=null){    %>
						$("#packageAmount").val('<%=form.getPackageAmount()%>');
						document.getElementById("packageAmount").readOnly		=	true;
		<%			}if(form.getValidityFrom()!=null) {    %>
						document.getElementById("fromDate").value	=	'<%=sdf.format(form.getValidityFrom()) %>';
						$('#fromDate').attr('readonly',true).datepicker("destroy");
	<%				}if(form.getValidityTo()!=null) { 	  %>
						document.getElementById("toDate").value		=	'<%=sdf.format(form.getValidityTo()) %>';
	<%				}
					if(request.getAttribute("bedTypeDetails")!=null){
							ArrayList bedlist =(ArrayList)request.getAttribute("bedTypeDetails");
							if(bedlist!=null && bedlist.size()>0){
								Iterator mit = bedlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									IpdPacBedTypePatTbl bedBean	=	(IpdPacBedTypePatTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionBedRows();
									}
				<%					if(bedBean.getIpdPacBedTypePatId()!=null){  %>
										document.getElementById("ipdPacBedTypeId<%=k%>").value	 =	'<%=bedBean.getIpdPacBedTypePatId()%>';
				<%					}if(bedBean.getMasterRateTypeTbl()!=null){ %>
										$("#bedTypeId<%=k%> option[value='<%=bedBean.getMasterRateTypeTbl().getRateTypeId()%>']").attr("selected","selected");
										$("#bedTypeId<%=k%> option[value!='<%=bedBean.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
			<%						}if(bedBean.getQuantity()!=null){  %>
										document.getElementById("bedQuantity<%=k%>").value	 =	'<%=bedBean.getQuantity()%>';
										document.getElementById("bedQuantity<%=k%>").readOnly		=	true;
				<%					}%>
										document.getElementById("bdel<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
						if(request.getAttribute("billHDetails")!=null){
							ArrayList billHlist =(ArrayList)request.getAttribute("billHDetails");
							if(billHlist!=null && billHlist.size()>0){
								Iterator mit = billHlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									IpdPacBillHeadsPatTbl bhBean	=	(IpdPacBillHeadsPatTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionBillHeadRows();
									}
				<%					if(bhBean.getIpdPacBillHeadsPatId()!=null){  %>
										document.getElementById("ipdPacBillHeadsId<%=k%>").value	 =	'<%=bhBean.getIpdPacBillHeadsPatId()%>';
				<%					}if(bhBean.getMasterBillHeadsTbl()!=null){  %>
										$("#billHeadId<%=k%> option[value='<%=bhBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("selected","selected");
										$("#billHeadId<%=k%> option[value!='<%=bhBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("disabled","disabled");
				<%					}if(bhBean.getLimit()!=null){  %>
										document.getElementById("billHeadAmt<%=k%>").value	 =	'<%=bhBean.getLimit()%>';
										document.getElementById("billHeadAmt<%=k%>").readOnly		=	true;
										
				<%					}%>
										document.getElementById("bhdel<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
						
						if(request.getAttribute("billSHDetails")!=null){
							ArrayList billSHlist =(ArrayList)request.getAttribute("billSHDetails");
							if(billSHlist!=null && billSHlist.size()>0){
								Iterator mit = billSHlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									IpdPacBillHeadsPatTbl bhBean	=	(IpdPacBillHeadsPatTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionBillSubHeadRows();
									}
				<%					if(bhBean.getIpdPacBillHeadsPatId()!=null){  %>
										document.getElementById("ipdPacBillSubHeadsId<%=k%>").value	 =	'<%=bhBean.getIpdPacBillHeadsPatId()%>';
				<%					}if(bhBean.getMasterBillHeadsTbl()!=null){  %>
										$("#billSubHeadId<%=k%> option[value='<%=bhBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("selected","selected");
										$("#billSubHeadId<%=k%> option[value!='<%=bhBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("disabled","disabled");
				<%					}if(bhBean.getLimit()!=null){  %>
										document.getElementById("billSubHeadAmt<%=k%>").value	 =	'<%=bhBean.getLimit()%>';
										document.getElementById("billSubHeadAmt<%=k%>").readOnly		=	true;
				<%					}%>
										document.getElementById("bshdel<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
						
						if(request.getAttribute("serDetails")!=null){
							ArrayList serlist =(ArrayList)request.getAttribute("serDetails");
							if(serlist!=null && serlist.size()>0){
								Iterator mit = serlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									IpdPacServicePackPatTbl bhBean	=	(IpdPacServicePackPatTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionServicesRows();
									}
				<%					if(bhBean.getIpdPacServicePackPatId()!=null){  %>
										document.getElementById("ipdPacServicePackId<%=k%>").value	 =	'<%=bhBean.getIpdPacServicePackPatId()%>';
				<%					}if(bhBean.getMsMatServiceHeaderSpTbl()!=null){  %>
										$("#servicesId<%=k%> option[value='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("selected","selected");
										$("#servicesId<%=k%> option[value!='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("disabled","disabled");
				<%					}if(bhBean.getQuantity()!=null){  %>
										document.getElementById("serviceQty<%=k%>").value	 =	'<%=bhBean.getQuantity()%>';
										document.getElementById("serviceQty<%=k%>").readOnly		=	true;
				<%					}%>
										document.getElementById("serdel<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
						if(request.getAttribute("excSerDetails")!=null){
							ArrayList serlist =(ArrayList)request.getAttribute("excSerDetails");
							if(serlist!=null && serlist.size()>0){
								Iterator mit = serlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									IpdPacExcludeServicesPatTbl bhBean	=	(IpdPacExcludeServicesPatTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionExcServicesRows();
									}
				<%					if(bhBean.getIpdPacExcludeServicePatId()!=null){  %>
										document.getElementById("ipdPacExcServicePackId<%=k%>").value	 =	'<%=bhBean.getIpdPacExcludeServicePatId()%>';
				<%					}if(bhBean.getMsMatServiceHeaderSpTbl()!=null){  %>
										$("#excServicesId<%=k%> option[value='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("selected","selected");
										$("#excServicesId<%=k%> option[value!='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("disabled","disabled");
				<%					}%>
										document.getElementById("excSerdel<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
				}else{ %>
			<%	}  %>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'IPD Package Patient Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				loadValues();
			});
			
			
			function addDate(){
			    var fromFormat			=	document.getElementById("fromDate").value;
				var numberOfDaysToAdd   = document.getElementById("noOfDaysStay").value;
				if(parseInt(numberOfDaysToAdd)>0){
					numberOfDaysToAdd   = parseInt(numberOfDaysToAdd)-1;
				}
				//console.log("-fromFormat----"+fromFormat);
				var val 		= fromFormat.split("/");
				var finalVal	=	val[1]+'/'+val[0]+'/'+val[2];
				//console.log("-finalVal----"+finalVal);
				var someDate 	= new Date(finalVal);
				//console.log("-someDate----"+someDate);
				someDate.setDate(someDate.getDate() + parseInt(numberOfDaysToAdd)); 
				var dd1 = someDate.getDate();
				var mm1 = someDate.getMonth() + 1;
				var y1 = someDate.getFullYear();
				var someFormattedDate1 = dd1 + '/'+ mm1 + '/'+ y1;
				//console.log("-someFormattedDate1----"+someFormattedDate1);
			    document.getElementById("toDate").value	=	someFormattedDate1;
			}
			
			function validation(){
				//console.log("validation");
				var noOfD=$("#noOfDaysStay").val();
				//console.log("noOfD----"+noOfD);
				var tbllen=document.getElementById('bedDetailsTblLength').value;
				//console.log("tbllen----"+tbllen);
				if(tbllen!="" && parseInt(tbllen)!=0){
					var total=0;	
					for(var i=1;i<=tbllen;i++){
						total=total+parseInt(document.getElementById('bedQuantity'+i).value);
					}
					if(total>noOfD){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'IPD Package Patient Assignment ', 
							message:  'No of days should be equal or greater than bed Qunatity', 
							timeout:   3000 
						});
						return false;
					}
				}
				var rateIdVal		=	document.getElementById("rateId").value;
				var	custIdVal		=	document.getElementById("payerId").value;
				var corporateIdVal	=	document.getElementById("tpaCorporateId").value;
				if(rateIdVal=="" && custIdVal=="" && corporateIdVal==""){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'IPD Package Patient Assignment ', 
			            message:  'plz Select Rate OR Payer OR Corporate', 
			            timeout:   4000 
			        });
					return false;
				}
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPayerOFPatient",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600,
							"max-height":'200px',
							"overflow-y": 'auto',
							"overflow-x": 'hidden'
						});					
						},
					select: function( event, ui ) {
						$( "#patientId" ).val( ui.item.id );
						$( "#episodeId" ).val( ui.item.episodeID );
						$( "#patientName" ).val( ui.item.name );
						$( "#rateTypeDesc" ).val( ui.item.rateType );
						$( "#rateTypeId" ).val( ui.item.rateTypeId );
						$( "#activePayerId" ).val( ui.item.payerActive );
						$( "#activePayerTariffId" ).val( ui.item.payerTarrif );
						document.getElementById('requestService').innerHTML=ui.item.requestService;
						document.getElementById("patientId").readOnly=true;
						document.getElementById("episodeId").readOnly=true;
						document.getElementById("patientName").readOnly=true;
						//console.log(ui.item.grpId);
						document.getElementById('interPatPer').value = ui.item.interPatPercentage;
						if(ui.item.grpId=="Z010"){
							document.getElementById("rateId").value=ui.item.payerActive;
							disableOnChange(ui.item.payerActive,'rateId');
						}else if(ui.item.grpId=="Z004"){
							document.getElementById("payerId").value=ui.item.payerActive;
							disableOnChange(ui.item.payerActive,'payerId');
						}else if(ui.item.grpId=="Z003"){
							//console.log(ui.item.payerActive)
							document.getElementById("tpaCorporateId").value=ui.item.payerActive;
							//$("select[name='tpaCorporateId'] option[value='"+ui.item.payerActive+"']").attr("selected", true);
							disableOnChange(ui.item.payerActive,'tpaCorporateId');
						}
						//getIpdPackagesByPayerandRateType(ui.item.rateTypeId,ui.item.payerActive,ui.item.payerTarrif,'service');
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("episodeId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("rateTypeId").value='';
							document.getElementById("activePayerId").value='';
							document.getElementById("activePayerTariffId").value='';
							document.getElementById("rateTypeDesc").value='';
							document.getElementById("rateId").value='';
							document.getElementById("payerId").value='';
							document.getElementById("tpaCorporateId").value='';
							document.getElementById('payerId').disabled=false;
							document.getElementById('tpaCorporateId').disabled=false;
							document.getElementById('rateId').disabled=false;
							document.getElementById('requestService').innerHTML="";
							//getIpdPackagesByPayerandRateType('','','','service');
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
					 .append( "<a>" + item.id + "-" + item.name + "-" + item.episodeID + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
				};	
			});
			
			function resetServiceValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patientName").value='';
				document.getElementById("episodeId").value='';
				document.getElementById("rateTypeId").value='';
				document.getElementById("activePayerId").value='';
				document.getElementById("activePayerTariffId").value='';
				
				document.getElementById("service").value='';
				document.getElementById("packageName").value='';
				document.getElementById("requestService").innerHTML='';
				document.getElementById("rateTypeDesc").value='';
				document.getElementById("rateId").value='';
				document.getElementById("payerId").value='';
				document.getElementById("tpaCorporateId").value='';
				document.getElementById('payerId').disabled=false;
				document.getElementById('tpaCorporateId').disabled=false;
				document.getElementById('rateId').disabled=false;
				//getIpdPackagesByPayerandRateType('','','','service');
				document.getElementById("noOfDaysStay").value='';
				document.getElementById("packageAmount").value='';
				document.getElementById("fromDate").value='';
				document.getElementById("toDate").value='';
				if(document.getElementById("bedDetailsTblLength").value>0){
					$("#bedDetailsTbl tr").remove();
					document.getElementById("bedDetailsTblLength").value=0;
				}if(document.getElementById("serDetailsTblLength").value>0){
					$("#serDetailsTbl tr").remove();
					document.getElementById("serDetailsTblLength").value=0
				} if(document.getElementById("billHDetailsTblLength").value>0){
					$("#billHDetailsTbl tr").remove();
					document.getElementById("billHDetailsTblLength").value=0;
				} if(document.getElementById("billSubHDetailsTblLength").value>0){
					$("#billSubHDetailsTbl tr").remove();
					document.getElementById("billSubHDetailsTblLength").value=0;
				}
			}
			
			function resetPackageValues(){
				document.getElementById("service").value='';
				document.getElementById("packageName").value='';
				document.getElementById("noOfDaysStay").value='';
				document.getElementById("packageAmount").value='';
				document.getElementById("fromDate").value='';
				document.getElementById("toDate").value='';
				if(document.getElementById("bedDetailsTblLength").value>0){
					$("#bedDetailsTbl tr").remove();
					document.getElementById("bedDetailsTblLength").value=0;
				}if(document.getElementById("serDetailsTblLength").value>0){
					$("#serDetailsTbl tr").remove();
					document.getElementById("serDetailsTblLength").value=0
				} if(document.getElementById("billHDetailsTblLength").value>0){
					$("#billHDetailsTbl tr").remove();
					document.getElementById("billHDetailsTblLength").value=0;
				} if(document.getElementById("billSubHDetailsTblLength").value>0){
					$("#billSubHDetailsTbl tr").remove();
					document.getElementById("billSubHDetailsTblLength").value=0;
				}
			}
			
			function disableEnable(strBoolean){
				document.getElementById('tpaCorporateId').disabled=strBoolean;
				document.getElementById('tpaCorporateId').value="";
			}
			
			function toggle(strBln){
				document.getElementById('rateId').disabled=strBln;
				document.getElementById('rateId').value="";
				document.getElementById('payerId').disabled=strBln;
				document.getElementById('payerId').value="";
			}
			function disableOnChange(value,str){
				if(value == "" && str == 'rateId'){
					document.getElementById('payerId').disabled=false;
					document.getElementById('payerId').value="";
					disableEnable(false);
				}else if(value != "" && str == 'rateId'){
					document.getElementById('payerId').disabled=true;
					document.getElementById('payerId').value="";
					disableEnable(true);
				}
				if(value == "" && str == 'payerId'){
					document.getElementById('rateId').disabled=false;
					document.getElementById('rateId').value="";
					disableEnable(false);
				}else if(value != "" && str == 'payerId'){
					document.getElementById('rateId').disabled=true;
					document.getElementById('rateId').value="";
					disableEnable(true);
				}
				if(value == "" && str == 'tpaCorporateId'){
					toggle(false);
				}else if(value != "" && str == 'tpaCorporateId'){
					toggle(true);
				}
			}
			
			$(function() {
				$( "#packageName" ).focus(function() {
					var rateTypeId		=	document.getElementById("rateTypeId").value;
					var payerId			=	document.getElementById("activePayerId").value;
					var payerTariffId	=	document.getElementById("activePayerTariffId").value;
					$( "#packageName" ).autocomplete({
						source: "ajaxAction.do?dispatch=getIpdPackagesByPayerandRateTypeForAssign"+"&rateType="+rateTypeId+"&payer="+payerId+"&payerTariff="+payerTariffId,
						open: function(event, ui) {
							$(this).autocomplete("widget").css({
								"width": 600,
								"max-height":'200px',
								"overflow-y": 'auto',
								"overflow-x": 'hidden'
							});					
							},
						select: function( event, ui ) {
							$( "#service" ).val( ui.item.id );
							$( "#packageName" ).val( ui.item.name );
							getIpdPkgDetails(ui.item.id);
							return false;
						},
						
						change: function( event, ui ) {
							if(ui.item==null){
								document.getElementById('service').value="";
								document.getElementById('packageName').value="";
								return false;
							}
						}
					}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
						return $( "<li>" )
						 .append( "<a>" + item.name +"</a>" )
						.appendTo( ul );
					};
				});		
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>IPD Package Assignment To Patient</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="ipdPackagePateintAction.do" method="post">			
					<input type="hidden" name="ipdPackageHdrPatientId" id="ipdPackageHdrPatientId"/>
					<table>
						<tr>
							<td align="right">Patient Id <span class="mandatory">*</span></td>
							<td>
							<%if(request.getAttribute("buttonText") != null) { %>
								<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly/>
							<%} else{%>
								<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" />
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
								&nbsp;&nbsp;&nbsp;<b>Requested Procedure:</b>
								<label id="requestService" name="requestService"></label>
							<%  } %>
							</td>
						</tr>
						<tr>
							<td align="right">Patient Name </td>
							<td> <input  type="text" id="patientName" name="patientName" class="input_field_medium" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Episode Id</td>
							<td> <input  type="text" id="episodeId" name="episodeId" class="input_field_medium" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Rate</td>
							<td align="left">
								<select id="rateId" name="rateId"  onchange="disableOnChange(this.value,'rateId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getRateList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										String id			=	"";
										String desc			=	"";
										String rateId		= 	"";											
										if(form.getMsCustomerSpTbl() != null) {
											rateId		=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(rateId == id) {  %>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%							} else {  %>
													<option value="<%=id%>" > <%=desc%></option>
					<%							}
											} 
										}
									} catch (Exception e) {
										e.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">--OR--</td>
							<td align="left"></td>
						</tr>
						<tr>
							<td align="right">Payer (Insurance)</td>							
							<td align="left">
								<select id="payerId" name="payerId" onchange="disableOnChange(this.value,'payerId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCustomerList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String payerId		=	null;
										String id			=	null; 
										String desc			=	"";
										if(form.getMsCustomerSpTbl()!= null) {
											payerId	=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										}
										
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(payerId)) {   %>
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
							<td align="right">--OR--</td>
							<td align="left"></td>
						</tr>							
						<tr>
							<td align="right">Corporate</td>							
							<td align="left">
								<select id="tpaCorporateId" name="tpaCorporateId" onchange="disableOnChange(this.value,'tpaCorporateId');"class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getTPACorporateList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String id			=	""; 
										String desc			=	"";
										String tpaId		=	"";
										if(form.getMsCustomerSpTbl()!= null) {
											tpaId	=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										}
										
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id == tpaId) {   %>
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
							<td align="right">Rate Type<span class="mandatory">*</span></td>
							<td align="left">
								<input type="text" readOnly name="rateTypeDesc" id="rateTypeDesc" />
								<input type="hidden" readOnly name="rateTypeId" id="rateTypeId" />
								<input type="hidden" readOnly name="activePayerId" id="activePayerId" />
								<input type="hidden" readOnly name="activePayerTariffId" id="activePayerTariffId" />
							</td>
						</tr>	
						<tr>
							<td align="right">Package<span class="mandatory">*</span></td>
							<td align="left" width="28%">
								<input type="text" name="packageName" id="packageName" class="input_field_medium validate[required]" />
								<input type="button" id="packClear" name="packClear" value="Clear" onclick="resetPackageValues()"/>
								<input type="hidden" name="service" id="service" />
							</td>
							
						</tr>
						<tr>
							<td align="right" width="20%">No.of Days Stay<span class="mandatory">*</span></td>
							<td align="left" width="28%"><input type="text" name="noOfDaysStay" id="noOfDaysStay" class="input_field_medium validate[required,integer]"  readOnly /></td>
						</tr>
						<tr>
							<td align="right" width="20%">Amount</td>
							<td align="left" width="28%"><input type="text" name="packageAmount" id="packageAmount" class="input_field_medium validate[optional,amount]" readOnly /></td>
						</tr>
						<tr>
							<td align="right">From<span class="mandatory">*</span> -To Date</td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required] text-input datepicker" maxlength="40" onchange="addDate();" readOnly /> - 
							<input type="text" id="toDate" name="toDate" class="input_field_medium validate[required] text-input datepicker" maxlength="40" readOnly />  </td>
						</tr>	
					</table>
					<table width="100%">
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Package Bed Detail</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="bedDetailsTbl" border="0" width="100%">
									<input type="hidden" name="bedDetailsTblLength" id="bedDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" id='bedAdd' name="bedAdd" value="Add" onclick="addConditionBedRows();"/></td>
						</tr> 
						<!--Bill Head-->
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Package Detail</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="billHDetailsTbl" border="0" width="100%">
									<input type="hidden" name="billHDetailsTblLength" id="billHDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" id="billhAdd" name="billhAdd" value="Add" onclick="addConditionBillHeadRows();"/></td>
						</tr> 
						<!--Bill Sub Head-->
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Bill Sub-Head Detail</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="billSubHDetailsTbl" border="0" width="100%">
									<input type="hidden" name="billSubHDetailsTblLength" id="billSubHDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" id="bilshAdd" name="bilshAdd" value="Add" onclick="addConditionBillSubHeadRows();"/></td>
						</tr> 
						<!--Services-->
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Service(s)</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="serDetailsTbl" border="0" width="100%">
									<input type="hidden" name="serDetailsTblLength" id="serDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button"  id="serAdd" name="serAdd" value="Add" onclick="addConditionServicesRows();"/></td>
						</tr> 
						<!--Exclude Services-->
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Exclude Service(s)</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="excSerDetailsTbl" border="0" width="100%">
									<input type="hidden" name="excSerDetailsTblLength" id="excSerDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button"  id="excSerAdd" name="excSerAdd" value="Add" onclick="addConditionExcServicesRows();"/></td>
						</tr> 
						<tr></tr>
						<tr></tr>
						<tr></tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
										
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="cancelPackage" name="cancelPackage" value="Cancel Package" onclick="set('cancelPackage');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="refreshCurrentPatient();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save'); return validation();" />
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="interPatPer" name="interPatPer" />
								<input type="hidden" id="schemeServicePackLength" name="schemeServicePackLength" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>