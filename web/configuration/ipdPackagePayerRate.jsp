<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.IpdPackageHdrCustTbl" %>
<%@ page import="com.cgsl.neura.bean.IpdPacBillHeadsCustTbl" %>
<%@ page import="com.cgsl.neura.bean.IpdPacBedTypeCustTbl" %>
<%@ page import="com.cgsl.neura.bean.IpdPacServicePackCustTbl" %> 
<%@ page import="com.cgsl.neura.bean.IpdPacExcludeServicesCustTbl" %>

<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		=	TokenProcessor.getInstance();
   tp.saveToken(request); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.IpdPackageHdrCustTbl" scope="page" />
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
					el2.size = 15;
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
					//hidden 
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'billHeadAmtHidden' + iteration;
					el2h.id = 'billHeadAmtHidden' + iteration;
					//el2h.setAttribute('value',data.ccId);
					cell2.appendChild(el2h);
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
										//Extra Added
										document.getElementById('billHeadAmtLbl'+i).id			=	'billHeadAmtLbl' + j;
										document.getElementById('billHeadAmtLbl'+j).name		=	'billHeadAmtLbl' + j;
										document.getElementById('increment'+i).id				=	'increment' + j;
										document.getElementById('increment'+j).name				=	'increment' + j;
										document.getElementById('billHeadAmtHidden'+i).id		=	'billHeadAmtHidden' + j;
										document.getElementById('billHeadAmtHidden'+j).name		=	'billHeadAmtHidden' + j;
										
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
					el0.setAttribute('class','input_field_mdropdown validate[required]');
					//el0.onchange	=	function(){checkDuplicate(el0.id)};
					var objOption	=	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el0.options.add(objOption);
				<% 	try {
						Hashtable ht		=	util.getMaterialSPListForInvestAndOthersOnly();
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
						Hashtable ht		=	util.getMaterialSPListForInvestAndOthersOnly();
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
							Yes: function () {;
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
										document.getElementById('excSerdel' +j).onclick				=	function(){deleteRecordFromExcServiceTable(j)};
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
							if(document.getElementById('excSerDetailsTblLength').value != 0){
								document.getElementById(index).onclick			=	function(){deleteRecordFromExcServiceTable(j)};
							}
						}
					});
			}
			
			function getIpdPkgDetails(value){
				if(value!=""){
				    if(document.getElementById("bedDetailsTblLength").value>0){
						$("#bedDetailsTbl tr").remove();
						document.getElementById("bedDetailsTblLength").value=0;
					}if(document.getElementById("serDetailsTblLength").value>0){
						$("#serDetailsTbl tr").remove();
						document.getElementById("serDetailsTblLength").value=0
					}if(document.getElementById("excSerDetailsTblLength").value>0){
						$("#excSerDetailsTbl tr").remove();
						document.getElementById("excSerDetailsTblLength").value=0
					} if(document.getElementById("billHDetailsTblLength").value>0){
						$("#billHDetailsTbl tr").remove();
						document.getElementById("billHDetailsTblLength").value=0;
					} if(document.getElementById("billSubHDetailsTblLength").value>0){
						$("#billSubHDetailsTbl tr").remove();
						document.getElementById("billSubHDetailsTblLength").value=0;
					}
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getIpdPkgDetailsForAssign&packageId="+value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,small){
									$.each(small, function(property, cheif) {
										//console.log("property----"+property);
										if(property=="ipdHdtAmtStay"){
											if(cheif.length){
												$.each(cheif, function(s,mainData){
													console.log("noStay---"+mainData.noStay);
													document.getElementById("noOfDaysStay").value	 =mainData.noStay;
													document.getElementById("packageAmount").value	 =mainData.packAmt;
													document.getElementById("fromDate").value	 =mainData.fromDate;
													document.getElementById("toDate").value	 =mainData.toDate;
												});	
											}
										}if(property=="bedTypeArray"){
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
													addConditionExcludeServicesRowsForAjax(packExcSerData);
												});	
											}
										}
									});	
								});
							}
						}
					});
				}else{
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'IPD Package Payer Rate ', 
			            message:  'Select Ipd Package', 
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
					el2.value = bedData.bqty;
					el2.setAttribute('class','input_field_medium');
					cell2.appendChild(el2); 
					var cell9 = row.insertCell(2);
					var el9 = document.createElement('img');
					//el9.type = 'image';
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
						Hashtable ht		=	util.getMaterialSPListForInvestAndOthersOnly();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	ht.get(id).toString();	  %>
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
			
			function addConditionExcludeServicesRowsForAjax(packExcSerData) {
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
					var textNode = document.createTextNode('Services');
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
						Hashtable ht		=	util.getMaterialSPListForInvestAndOthersOnly();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						String id			=	"";
						String desc			=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 				= 	listOfIds.get(i).toString();
							desc 			= 	ht.get(id).toString();	  %>
							if('<%=id%>'==packExcSerData.exclMatSerId){	
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el0.options.add(objOption1) ;	
								objOption1.selected=true;	
							}else{
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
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
							if('<%=id%>'==billSubHdrData.billSubId){	
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el0.options.add(objOption1) ;	
								objOption1.selected=true;	
							}else{
								var objOption1 = document.createElement('option') ;
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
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
					el2.name = 'billSubHeadAmt' + iteration;
					el2.id = 'billSubHeadAmt' + iteration;
					el2.size = 15;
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
			function getLimit(iteration){
				var inc  = parseFloat(document.getElementById('increment'+iteration).value);
				if(document.getElementById('increment'+iteration).value!=""){
					var basePrice = parseFloat(document.getElementById('billHeadAmtLbl'+iteration).innerHTML);
					var limit = basePrice+(basePrice*inc)/100;
					$('#billHeadAmt'+iteration).val(limit);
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
					var el11=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Bill Head');
					el11.appendChild(textNode);
					el11.appendChild(sp);
					cell2.appendChild(el11);
					//Lable
					var cell3 = row.insertCell(1);
					var el12=document.createElement("div");
					var textNode = document.createTextNode('Base Price (Rs)');
					el12.appendChild(textNode);
					cell3.appendChild(el12);
					//Increment
					var cell4 = row.insertCell(2);
					var el13=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Increment');
					el13.appendChild(textNode);
					el13.appendChild(sp);
					cell4.appendChild(el13);
					//Limit
					var cell5 = row.insertCell(3);
					var el14=document.createElement("div");
					var sp = document.createElement("span");
					sp.className="mandatory";
					var sptxt = document.createTextNode("*");
					sp.appendChild(sptxt);
					var textNode = document.createTextNode('Limit(Rs)');
					el14.appendChild(textNode);
					el14.appendChild(sp);
					cell5.appendChild(el14);
					//Delete button
					var cell9 = row.insertCell(4);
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
								el0.options.add(objOption1) ;	
							}
				<% 		} 
					} catch (Exception e) {
						e.printStackTrace();
					} 	%>
					cell0.appendChild( el0); 
					cell0.appendChild( el12);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el7=document.createElement("div");
					el7.id="billHeadAmtLbl"+iteration;
					el7.name="billHeadAmtLbl"+iteration;
					var textNode = document.createTextNode(billHdrData.bqty);
					el7.appendChild(textNode);
					cell1.appendChild(el7);
					//hidden 
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'billHeadAmtHidden' + iteration;
					el2h.id = 'billHeadAmtHidden' + iteration;
					el2h.setAttribute('value',billHdrData.bqty);
					cell1.appendChild(el2h);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'increment' + iteration;
					el2.id = 'increment' + iteration;
					el2.size = 4;
					el2.setAttribute('class','input_field_medium');
					el2.setAttribute('style','width:50px;');
					el2.onblur	=	function(){getLimit(iteration)};
					cell2.appendChild(el2); 
					
					// create a new cell  --3
					var cell3 = row.insertCell(3);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'billHeadAmt' + iteration;
					el2.id = 'billHeadAmt' + iteration;
					el2.size = 15;
					//el2.value = billHdrData.bqty;
					el2.setAttribute('class','input_field_mdropdown validate[required]');
					cell3.appendChild(el2); 
					
					//changes
					var cell9 = row.insertCell(4);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'bhdel' + iteration;
					el9.id = 'bhdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromBillHeadTable(iteration)};
					cell9.appendChild(el9);
				}
			}
			
			
			function loadValues(reset) {
		<%		if(request.getAttribute("ipdPacPayerRateHeader") != null) {
					form 	=	(IpdPackageHdrCustTbl) request.getAttribute("ipdPacPayerRateHeader");
					if(form.getIpdPackageHdrCustId()!=null){   %>
						$("#ipdPackageHdrCustId").val('<%=form.getIpdPackageHdrCustId()%>');
		<%			}if(form.getMsCustomerSpTbl()!=null){ %>
						$("#customerId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
						$("#customerId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
		<%			}
					if(form.getIpdPackageHdrTbl()!=null){ %>
						$("#service").val('<%=form.getIpdPackageHdrTbl().getIpdPackageHdrId()%>');
						$("#serviceName").val('<%=form.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()%>');
						document.getElementById('serviceName').readOnly=true;
						document.getElementById('serviceClear').disabled=true;
		<%			}
					if(form.getNoOfDaysStay()!=null){     %>
						$("#noOfDaysStay").val('<%=form.getNoOfDaysStay()%>');
						document.getElementById("noOfDaysStay").readOnly		=	true;
		<%			}if(form.getPackageAmount()!=null){    %>
						$("#packageAmount").val('<%=form.getPackageAmount()%>');
						document.getElementById("packageAmount").readOnly		=	true;
		<%			}if(form.getPackageAlias()!=null){    %>
						$("#packageAlias").val('<%=form.getPackageAlias()%>');
		<%			}if(form.getPackageCode()!=null){    %>
						$("#packageCode").val('<%=form.getPackageCode()%>');
						document.getElementById("packageAmount").readOnly		=	true;
		<%			}if(form.getValidityFrom()!=null) {    %>
						document.getElementById("fromDate").value	=	'<%=sdf.format(form.getValidityFrom()) %>';
						$('#fromDate').attr('readonly',true).datepicker("destroy");
						$('#fromDate').removeClass('validate[required,custom[custdate],future[now]] text-input datepicker');
	<%				}if(form.getValidityTo()!=null) { 	  %>
						document.getElementById("toDate").value		=	'<%=sdf.format(form.getValidityTo()) %>';
	<%				}if(form.getMasterRateTypeTbl()!=null){ %>
						$("#category option[value='<%=form.getMasterRateTypeTbl().getRateTypeId() %>']").attr("selected","selected");
						$("#category option[value!='<%=form.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
		<%			}
					if(request.getAttribute("bedTypeDetails")!=null){
							ArrayList bedlist =(ArrayList)request.getAttribute("bedTypeDetails");
							if(bedlist!=null && bedlist.size()>0){
								Iterator mit = bedlist.iterator();
								int k = 1;
								while(mit.hasNext()){
									IpdPacBedTypeCustTbl bedBean	=	(IpdPacBedTypeCustTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionBedRows();
									}
				<%					if(bedBean.getIpdPacBedTypeCustId()!=null){  %>
										document.getElementById("ipdPacBedTypeId<%=k%>").value	 =	'<%=bedBean.getIpdPacBedTypeCustId()%>';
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
									IpdPacBillHeadsCustTbl bhBean	=	(IpdPacBillHeadsCustTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionBillHeadRows();
									}
				<%					if(bhBean.getIpdPacBillHeadsCustId()!=null){  %>
										document.getElementById("ipdPacBillHeadsId<%=k%>").value	 =	'<%=bhBean.getIpdPacBillHeadsCustId()%>';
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
									IpdPacBillHeadsCustTbl bhBean	=	(IpdPacBillHeadsCustTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionBillSubHeadRows();
									}
				<%					if(bhBean.getIpdPacBillHeadsCustId()!=null){  %>
										document.getElementById("ipdPacBillSubHeadsId<%=k%>").value	 =	'<%=bhBean.getIpdPacBillHeadsCustId()%>';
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
									IpdPacServicePackCustTbl bhBean	=	(IpdPacServicePackCustTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionServicesRows();
									}
				<%					if(bhBean.getIpdPacServicePackCustId()!=null){  %>
										document.getElementById("ipdPacServicePackId<%=k%>").value	 =	'<%=bhBean.getIpdPacServicePackCustId()%>';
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
									IpdPacExcludeServicesCustTbl bhBean	=	(IpdPacExcludeServicesCustTbl)mit.next(); %>
									if(reset!='reset'){
										addConditionExcServicesRows();
									}
				<%					if(bhBean.getIpdPacExcludeServiceCustId()!=null){  %>
										document.getElementById("ipdPacExcServicePackId<%=k%>").value	 =	'<%=bhBean.getIpdPacExcludeServiceCustId()%>';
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
			            title:    'IPD Package ', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				loadValues();
			});
			
			function validation(){
				console.log("validation");
				var noOfD=$("#noOfDaysStay").val();
				console.log("noOfD----"+noOfD);
				var tbllen=document.getElementById('bedDetailsTblLength').value;
				console.log("tbllen----"+tbllen);
				if(tbllen!="" && parseInt(tbllen)!=0){
					var total=0;	
					for(var i=1;i<=tbllen;i++){
						total=total+parseInt(document.getElementById('bedQuantity'+i).value);
					}
					if(total>noOfD){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'IPD Package Payer Rate ', 
							message:  'No of days should be equal or lesser than bed Qunatity', 
							timeout:   3000 
						});
						return false;
					}
				}
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#serviceName" ).autocomplete({
					source: "ajaxAction.do?dispatch=searchIPDPackages",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						$( "#serviceName" ).val( ui.item.matName);
						$( "#service" ).val( ui.item.ipdPackHeadId);
						getIpdPkgDetails(ui.item.ipdPackHeadId);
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
					.append( "<a>" + item.matId +"==>"+item.matName+"==>"+item.fromDate+"==>"+item.toDate+"</a>" )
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
				<form id="saveForm" name="saveForm" action="ipdPackagePayerRateAction.do" method="post">			
					<input type="hidden" name="ipdPackageHdrCustId" id="ipdPackageHdrCustId"/>
					<table border="0">
						<tr >
							<td colspan="2">
								<table>
									<tr>
										<td align="right" width="29%">Payer<span class="mandatory">*</span></td>
										<td align="left" width="20%">
											<select id="customerId" name="customerId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" >
												<option value="">Select</option>
								<% 				try {
													Hashtable ht		= 	util.getCustomerListforAllTypes();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													String id			=	"";
													String desc			=	"";
													String schemeRateTypeStructureId 		= 	"";											
													if(form.getMsCustomerSpTbl() != null) {
														schemeRateTypeStructureId		=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
													} 
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	listOfIds.get(i).toString();
															desc 		= 	ht.get(id).toString();
															if(schemeRateTypeStructureId == id) {  %>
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
										<td align="right">Package Alias</td>
										<td align="left"><input type="text" style="text-transform:uppercase" class="input_field_medium" name="packageAlias" id="packageAlias"/></td>
										<td align="right">Package Code</td>
										<td align="left"><input type="text" style="text-transform:uppercase" class="input_field_medium" name="packageCode" id="packageCode"/></td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td width="15%" align="right">Rate Type <span class="mandatory">*</span></td>  
							<td width="50%">
								<select id="category" name="category" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option> 
							<%		try {
										Hashtable ht		= 	util.getRateTypeListForIpd();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
							<%				}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Package<span class="mandatory">*</span></td>
							<td align="left">
								<input type="text" name="serviceName" id="serviceName" style="text-transform:uppercase" size="40" />
								<input type="hidden" name="service" id="service"/>
								<input type="button" name="serviceClear" id="serviceClear" value="clear" onclick="resetServiceValue();"/>
								
								
							</td>
						</tr>
						<tr>
							<td align="right" width="20%">No. Of Days Stay<span class="mandatory">*</span></td>
							<td align="left" width="28%"><input type="text" name="noOfDaysStay" id="noOfDaysStay" style="text-transform:uppercase" class="input_field_medium validate[required,integer]" /></td>
						</tr>
						<tr>
							<td align="right" width="20%">Amount</td>
							<td align="left" width="28%"><input type="text" name="packageAmount" id="packageAmount" style="text-transform:uppercase" class="input_field_medium validate[optional,amount]" /></td>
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
								<table id="excSerDetailsTbl" border="0" width="100%">
									<input type="hidden" name="excSerDetailsTblLength" id="excSerDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right"><input type="button" name="add" value="Add" onclick="addConditionExcServicesRows();"/></td>
						</tr>
						<tr></tr>
						<tr></tr>
						<tr></tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
										
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateIPDPackagePayerRate');return validation();" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="refresh();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveIPDPackagePayerRate'); return validation();" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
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