<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.IpdPackageHdrTbl" %>
<%@ page import="com.cgsl.neura.bean.IpdPacBillHeadsTbl" %>
<%@ page import="com.cgsl.neura.bean.IpdPacBedTypeTbl" %>
<%@ page import="com.cgsl.neura.bean.IpdPacServicePackageTbl" %> 
<%@ page import="com.cgsl.neura.bean.IpdPacExcludeServicesTbl" %>

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request);
   Hashtable servicesHt		=	util.getMaterialSPListForInvestAndOthersOnly();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.IpdPackageHdrTbl" scope="page" />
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
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });
			});
			
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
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
						Hashtable ht		=	util.getRateTypeList();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						int id				=	0;
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	Integer.parseInt(listOfIds.get(i).toString());
							desc 			= 	ht.get(id).toString();	  %>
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
					el0.setAttribute('class','input_field_small validate[required,custom[integer]]');
					el2.size = 15;
					el2.onblur=function(){validation()};
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					//changes
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'bdel' + iteration;
					el9.id = 'bdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromBedTable(iteration)};
					cell9.appendChild(el9);
					$("#saveForm").validationEngine();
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
										document.getElementById('bdel' +j).onclick				=	function(){deleteRecordFromBedTable(j)};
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
						Hashtable ht		=	util.getBillHeadList();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	ht.get(id).toString();	  %>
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
										document.getElementById('bhdel' + i).id					=	'bhdel' + j;
										document.getElementById('bhdel' + j).name				=	'bhdel' + j;
										document.getElementById('bhdel' + j).onclick			=	function(){deleteRecordFromBillHeadTable(j)};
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
						Hashtable ht		=	util.getBillHeadSubList();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	ht.get(id).toString();	  %>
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
										document.getElementById('bshdel' +j).onclick				=	function(){deleteRecordFromBillSubTable(j)};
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
					el0.setAttribute('class','input_field_ldropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						ArrayList listOfIds =	(ArrayList)servicesHt.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	servicesHt.get(id).toString();	  %>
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
										document.getElementById('serdel' +j).onclick				=	function(){deleteRecordFromServiceTable(j)};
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
			function addConditionForExcludeServicesRows() {
				var mlastRow=document.getElementById('excludeSerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('excludeSerDetailsTbl');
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
					var textNode = document.createTextNode('Exclude Service(s)');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					//Delete button
					var cell9 = row.insertCell(1);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('excludeSerDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 		= 	row.insertCell(0);
					var el12 		= 	document.createElement('input');
					el12.type 		= 	'hidden';
					el12.name 		= 	'ipdPacExcludeServicePackId' + iteration;
					el12.id 		= 	'ipdPacExcludeServicePackId' + iteration;
					var el0 		= 	document.createElement('SELECT');
					el0.name 		= 	'excludeServicesId' + iteration;
					el0.id 			= 	'excludeServicesId' + iteration;
					el0.setAttribute('class','input_field_ldropdown validate[required]');
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						ArrayList listOfIds =	(ArrayList)servicesHt.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	servicesHt.get(id).toString();	  %>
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
					
					//changes
					var cell9 = row.insertCell(1);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'excludeSerdel' + iteration;
					el9.id = 'excludeSerdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromExcludeServiceTable(iteration)};
					cell9.appendChild(el9);
				}
			}
			function deleteRecordFromExcludeServiceTable(event) {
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
								var tbl 		= 	document.getElementById('excludeSerDetailsTbl');
								var length  	= 	tbl.rows.length;
								document.getElementById("excludeSerDetailsTbl").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('excludeServicesId'+i).id		=	'excludeServicesId' + j;
										document.getElementById('excludeServicesId'+j).name		=	'excludeServicesId' + j;
										document.getElementById('excludeSerdel'+i).id			=	'excludeSerdel' +j;
										document.getElementById('excludeSerdel'+j).name			=	'excludeSerdel' + j;
										document.getElementById('excludeSerdel' +j).onclick		=	function(){deleteRecordFromExcludeServiceTable(j)};
									}(i));
								}
								document.getElementById('excludeSerDetailsTblLength').value			=	length-2;
								if(document.getElementById('excludeSerDetailsTblLength').value == 0){
									document.getElementById("excludeSerDetailsTbl").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('excludeSerDetailsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(){deleteRecordFromExcludeServiceTable(j)};
							}
						}
					});
			}
			
			function loadValues(reset) {
		<%		if(request.getAttribute("ipdPacHeader") != null) {
					form 	=	(IpdPackageHdrTbl) request.getAttribute("ipdPacHeader");
					if(form.getIpdPackageHdrId()!=null){%>
						$("#ipdPackageHdrId").val('<%=form.getIpdPackageHdrId()%>');
		<%			}if(form.getNoOfDaysStay()!=null){%>
						$("#noOfDaysStay").val('<%=form.getNoOfDaysStay()%>');
						$('#noOfDaysStay').attr('readonly',true);
		<%			}if(form.getPackageAmount()!=null){%>
						$("#packageAmount").val('<%=form.getPackageAmount()%>');
						$('#packageAmount').attr('readonly',true);
		<%			}if(form.getValidityFrom()!=null) { 	  %>
						document.getElementById("fromDate").value	=	'<%=sdf.format(form.getValidityFrom()) %>';
						$('#fromDate').removeClass("validate[required,custom[custdate],future[now]]");
						$('#fromDate').attr('readonly',true).datepicker("destroy");
		<%			}if(form.getValidityTo()!=null) { 	  %>
						document.getElementById("toDate").value		=	'<%=sdf.format(form.getValidityTo()) %>';
		<%			}if(form.getMsMatServiceHeaderSpTbl()!=null){%>
						//$("#service option[value!='<%=form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("disabled","disabled");
						$("#service").val('<%=form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>');
						$("#serviceName").val('<%=form.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>');
						document.getElementById('serviceName').readOnly=true;
						document.getElementById('serviceClear').disabled=true;
		<%			}
					if(request.getAttribute("bedTypeDetails")!=null){
							ArrayList bedlist =(ArrayList)request.getAttribute("bedTypeDetails");
							if(bedlist!=null && bedlist.size()>0){
								Iterator mit = bedlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									IpdPacBedTypeTbl bedBean	=	(IpdPacBedTypeTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionBedRows();
									}
				<%					if(bedBean.getIpdPacBedTypeId()!=null){  %>
										document.getElementById("ipdPacBedTypeId<%=k%>").value	 =	'<%=bedBean.getIpdPacBedTypeId()%>';
				<%					}if(bedBean.getMasterRateTypeTbl()!=null){  %>
										$("#bedTypeId<%=k%> option[value='<%=bedBean.getMasterRateTypeTbl().getRateTypeId()%>']").attr("selected","selected");
										$("#bedTypeId<%=k%> option[value!='<%=bedBean.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
				<%					}if(bedBean.getQuantity()!=null){  %>
										document.getElementById("bedQuantity<%=k%>").value	 =	'<%=bedBean.getQuantity()%>';
										document.getElementById("bedQuantity<%=k%>").readOnly	 =	true;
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
									IpdPacBillHeadsTbl bhBean	=	(IpdPacBillHeadsTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionBillHeadRows();
									}
				<%					if(bhBean.getIpdPacBillHeadsId()!=null){  %>
										document.getElementById("ipdPacBillHeadsId<%=k%>").value	 =	'<%=bhBean.getIpdPacBillHeadsId()%>';
				<%					}if(bhBean.getMasterBillHeadsTbl()!=null){  %>
										$("#billHeadId<%=k%> option[value='<%=bhBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("selected","selected");
										$("#billHeadId<%=k%> option[value!='<%=bhBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("disabled","disabled");
				<%					}if(bhBean.getLimit()!=null){  %>
										document.getElementById("billHeadAmt<%=k%>").value	 =	'<%=bhBean.getLimit()%>';
										document.getElementById("billHeadAmt<%=k%>").readOnly	 =	true;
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
									IpdPacBillHeadsTbl bhBean	=	(IpdPacBillHeadsTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionBillSubHeadRows();
									}
				<%					if(bhBean.getIpdPacBillHeadsId()!=null){  %>
										document.getElementById("ipdPacBillSubHeadsId<%=k%>").value	 =	'<%=bhBean.getIpdPacBillHeadsId()%>';
				<%					}if(bhBean.getMasterBillHeadsTbl()!=null){  %>
										$("#billSubHeadId<%=k%> option[value='<%=bhBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("selected","selected");
										$("#billSubHeadId<%=k%> option[value!='<%=bhBean.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("disabled","disabled");
				<%					}if(bhBean.getLimit()!=null){  %>
										document.getElementById("billSubHeadAmt<%=k%>").value	 =	'<%=bhBean.getLimit()%>';
										document.getElementById("billSubHeadAmt<%=k%>").readOnly	 =	true;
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
									IpdPacServicePackageTbl bhBean	=	(IpdPacServicePackageTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionServicesRows();
									}
				<%					if(bhBean.getIpdPacServicePackId()!=null){  %>
										document.getElementById("ipdPacServicePackId<%=k%>").value	 =	'<%=bhBean.getIpdPacServicePackId()%>';
				<%					}if(bhBean.getMsMatServiceHeaderSpTbl()!=null){  %>
										$("#servicesId<%=k%> option[value='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("selected","selected");
										$("#servicesId<%=k%> option[value!='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("disabled","disabled");
				<%					}if(bhBean.getQuantity()!=null){  %>
										document.getElementById("serviceQty<%=k%>").value	 =	'<%=bhBean.getQuantity()%>';
										document.getElementById("serviceQty<%=k%>").readOnly	 =	true;
				<%					}%>
										document.getElementById("serdel<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
						if(request.getAttribute("excludeSerDetails")!=null){
							ArrayList serlist =(ArrayList)request.getAttribute("excludeSerDetails");
							if(serlist!=null && serlist.size()>0){
								Iterator mit = serlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									IpdPacExcludeServicesTbl bhBean	=	(IpdPacExcludeServicesTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionForExcludeServicesRows();
									}
				<%					if(bhBean.getIpdPacExcludeServiceId()!=null){  %>
										document.getElementById("ipdPacExcludeServicePackId<%=k%>").value	 =	'<%=bhBean.getIpdPacExcludeServiceId()%>';
				<%					}if(bhBean.getMsMatServiceHeaderSpTbl()!=null){  %>
										$("#excludeServicesId<%=k%> option[value='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("selected","selected");
										$("#excludeServicesId<%=k%> option[value!='<%=bhBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>']").attr("disabled","disabled");
				<%					}%>
										document.getElementById("excludeSerdel<%=k%>").onclick=false;
				<%					 k++;
								}
							}
						}
				}else{ %>
					//addConditionBedRows();
					//addConditionBillHeadRows();
					//addConditionBillSubHeadRows();
					//addConditionServicesRows();
			<%	}  %>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'IPD Package ', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				loadValues();
			});
			
			function validation(){
				//console.log("validation");
				var noOfD=$("#noOfDaysStay").val();
				//console.log("noOfD----"+noOfD);
				var tbllen=document.getElementById('bedDetailsTblLength').value;
				//console.log("tbllen----"+tbllen);
				var total=0;
				if(tbllen!="" && parseInt(tbllen)!=0){
					for(var i=1;i<=tbllen;i++){
						total=total+parseInt(document.getElementById('bedQuantity'+i).value);
					}
				}
				if(noOfD!="" && parseInt(noOfD)>0 && total>noOfD){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'IPD Package ', 
						message:  'No of days should be equal or greater than bed Qunatity', 
						timeout:   3000 
					});
					$("#noOfDaysStay").val('');
					return false;
				}
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#serviceName" ).autocomplete({
					source: "ajaxAction.do?dispatch=searchIPDPackageServices",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						$( "#serviceName" ).val( ui.item.matName);
						$( "#service" ).val( ui.item.matId);
						document.getElementById("serviceName").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("serviceName").value='';
							document.getElementById("service").value='';
							return false;
						}else{
							document.getElementById("serviceName").readOnly=true;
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
					.append( "<a>" + item.matId +"==>"+item.matName+"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetServiceValue(){
				document.getElementById('service').value="";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
			}
			function refresh(){
				window.location.reload();
			    return false;
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>IPD Package</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="ipdPackageAction.do" method="post">			
					<input type="hidden" name="ipdPackageHdrId" id="ipdPackageHdrId"/>
					<table>
						<tr>
							<td align="right">Package<span class="mandatory">*</span></td>
							<td align="left">
								<input type="text" name="serviceName" id="serviceName" size="40" />
								<input type="hidden" name="service" id="service"/>
								<input type="button" name="serviceClear" id="serviceClear" value="Clear" onclick="resetServiceValue();"/>
							</td>
						</tr>
						
						<tr>
							<td align="right" width="20%">No. of Days Stay<span class="mandatory">*</span></td>
							<td align="left" width="28%"><input type="text" name="noOfDaysStay" id="noOfDaysStay" class="input_field_medium validate[required,integer]" onblur="validation();"/></td>
						</tr>
						<tr>
							<td align="right" width="20%">Amount</td>
							<td align="left" width="28%"><input type="text" name="packageAmount" id="packageAmount" class="input_field_medium validate[optional,amount]" /></td>
						</tr>
						<tr>
							<td align="right">From<span class="mandatory">*</span> -To Date</td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" maxlength="40" /> - 
							<input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate]] text-input datepicker" maxlength="40" />  </td>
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
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionBedRows();"/></td>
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
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionBillHeadRows();"/></td>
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
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionBillSubHeadRows();"/></td>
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
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionServicesRows();"/></td>
						</tr>
						<!--Exclude Services-->
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Exclude Service(s)</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="excludeSerDetailsTbl" border="0" width="100%">
									<input type="hidden" name="excludeSerDetailsTblLength" id="excludeSerDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionForExcludeServicesRows();"/></td>
						</tr>
						<tr></tr>
						<tr></tr>
						<tr></tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
										
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateIPDPackage');return validation();" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="refresh()"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveIPDPackage'); return validation();" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="refresh()"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="schemeServicePackLength" name="schemeServicePackLength" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>