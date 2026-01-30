<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.Stage1HeaderTbl" %>
<%@ page import="com.cgsl.neura.bean.Stage1FhrDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.Stage1AbdominalExaminationDetailsTbl" %>
<%@page import="com.cgsl.neura.bean.Stage1VaginalExaminationDetailsTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); 
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
%>
 <jsp:useBean id="bean2" class="com.cgsl.neura.bean.Stage1FhrDetailsTbl" scope="page" />
 <jsp:useBean id="bean1" class="com.cgsl.neura.bean.Stage1VaginalExaminationDetailsTbl" scope="page" />
 <jsp:useBean id="bean3" class="com.cgsl.neura.bean.Stage1AbdominalExaminationDetailsTbl" scope="page" />
 <jsp:useBean id="bean" class="com.cgsl.neura.bean.Stage1HeaderTbl" scope="page" />
<html>
	<head>
	<style>
	
	 .pointerEvents{
                pointer-events:none !important;
                }
	</style>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Maternity Stage 1 ::..</title>
		<script language ="javaScript" src="js/timepicker.js"></script>
		<script>
			function set(target){
var formStatus =$('#insertForm').validationEngine('validate');
if(!formStatus) {
					return false;
				}
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000);
if(document.getElementById("abdominal").checked || document.getElementById("vaginal").checked || document.getElementById("foetal").checked){
				document.insertForm.dispatch.value=target;
$("#insertForm")[0].submit();
}else{
alert("Please select any one of the examination");
return false;
}
			}
		
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
			    });
			});
			
			var ControlToSet;
			var theForm = document.frm;
			var CalWidth=180;
			var StartYear = "";
			var EndYear = "";
			var FormatAs;
			var NN4 = (navigator.appName.indexOf("Netscape")>=0 && !document.getElementById)? true : false;
			var NN6 = (document.getElementById && navigator.appName.indexOf("Netscape")>=0 )? true: false;
			var TOP;
			var LEFT;

			if(NN4)document.captureEvents(Event.MOUSEMOuVE);

			document.onmousemove = LogPosition;

			function LogPosition(evt){

				if (NN4||NN6){
				LEFT=evt.screenX;
				TOP=evt.screenY-10;
				}
				else{
				LEFT=event.screenX;
				TOP=event.screenY-10;
				}

			}
			function ShowCalendar(CONTROL,START_YEAR,END_YEAR,FORMAT){
				ControlToSet = eval(CONTROL);
				StartYear = START_YEAR;
				EndYear = END_YEAR;
				FormatAs = FORMAT;
				var strFeatures = "width=" + CalWidth + ",height=140" + ",left=" + LEFT + ",top=" + TOP;
				var CalWindow = window.open("img/HTMLCalendar.htm","Calendar", strFeatures)
				CalWindow.focus();
			} //End Function

			function SetDate(DATE){
				if(ControlToSet){
					ControlToSet.value = DATE; 
				}
				ControlToSet = null;
				StartYear = null;
				EndYear = null;
				FormatAs = null;
			}
				 
			function addRowToGlTable() {
				var mlastRow=document.getElementById('tblSample').rows.length-1;
					var tbl = document.getElementById('tblSample');
					//alert("tbl.rows.length---"+tbl.rows.length);
					var lastRow = tbl.rows.length;
					var iteration = lastRow;
					var row = tbl.insertRow(lastRow);
					// create a new cell  --0 or Index
					var cell0 = row.insertCell(0);
					var el0 = document.createElement('input');
					el0.type = 'text';
					el0.name = 'checkboxss' + iteration;
					el0.id = 'checkboxss' + iteration;
					el0.value=iteration;
					el0.size=1;
					el0.readOnly=true;
					cell0.appendChild(el0);

					// create a new cell  -1
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('SELECT') ;
					el1.name = 'ucnumber' + iteration;
					el1.id = 'ucnumber' + iteration;
					el1.className	=	"input_field_small validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el1.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					var objOption2 = document.createElement('option') ;  
					objOption1.text="1"; 
					objOption1.value="1";
					el1.options.add(objOption1)
					var objOption3 = document.createElement('option') ;  
					var objOption4 = document.createElement('option') ;  
					var objOption5 = document.createElement('option') ;  
					var objOption6 = document.createElement('option') ;  
					var objOption7 = document.createElement('option') ;  
					var objOption8 = document.createElement('option') ;  
					var objOption9 = document.createElement('option') ;  
					var objOption10 = document.createElement('option');  
					  
					objOption2.text="2"; 
					objOption2.value="2";
					el1.options.add(objOption2)
					objOption3.text="3"; 
					objOption3.value="3";
					el1.options.add(objOption3)
					objOption4.text="4"; 
					objOption4.value="4";
					el1.options.add(objOption4)
					objOption5.text="5"; 
					objOption5.value="5";
					el1.options.add(objOption5)
					objOption6.text="6"; 
					objOption6.value="6";
					el1.options.add(objOption6)
					objOption7.text="7"; 
					objOption7.value="7";
					el1.options.add(objOption7)
					objOption8.text="8"; 
					objOption8.value="8";
					el1.options.add(objOption8)
					objOption9.text="9"; 
					objOption9.value="9";
					el1.options.add(objOption9)
					objOption10.text="10"; 
					objOption10.value="10";
					el1.options.add(objOption10)
			 
					cell1.appendChild(el1); 

					// create a new cell   --2
					var cell2 = row.insertCell(2);
					var el2 = document.createElement('SELECT') ;
					el2.name = 'ucduration' + iteration;
					el2.id = 'ucduration' + iteration;
					el2.className	=	"input_field_small validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					var objOption2 = document.createElement('option') ;  
					var objOption3 = document.createElement('option') ;  
					var objOption4 = document.createElement('option') ;  
					var objOption5 = document.createElement('option') ;  
					var objOption6 = document.createElement('option') ;  
					var objOption7 = document.createElement('option') ;  
					var objOption8 = document.createElement('option') ;  
					var objOption9 = document.createElement('option') ;  
					var objOption10 = document.createElement('option') ;  
					    objOption1.text="1"; 
						objOption1.value="1";
						el2.options.add(objOption1)
						objOption2.text="2"; 
						objOption2.value="2";
						el2.options.add(objOption2)
						objOption3.text="3"; 
						objOption3.value="3";
						el2.options.add(objOption3)
						objOption4.text="4"; 
						objOption4.value="4";
						el2.options.add(objOption4)
						objOption5.text="5"; 
						objOption5.value="5";
						el2.options.add(objOption5)
						objOption6.text="6"; 
						objOption6.value="6";
						el2.options.add(objOption6)
						objOption7.text="7"; 
						objOption7.value="7";
						el2.options.add(objOption7)
						objOption8.text="8"; 
						objOption8.value="8";
						el2.options.add(objOption8)
						objOption9.text="9"; 
						objOption9.value="9";
						el2.options.add(objOption9)
						objOption10.text="10"; 
						objOption10.value="10";
						el2.options.add(objOption10)
						cell2.appendChild(el2); 
			  
					// create a new cell   --3
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('SELECT') ;
					el3.name = 'ucgrip' + iteration;
					el3.id = 'ucgrip' + iteration;
					el3.className	=	"input_field_small validate[required]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el3.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Back Towards Left"; 
					objOption1.value="Back Towards Left";
					el3.options.add(objOption1)
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Foetal Parts Towards Right"; 
					objOption2.value="Foetal Parts Towards Right";
					el3.options.add(objOption2)
					var objOption3 = document.createElement('option') ;  
					objOption3.text="Foetal Parts Towards Left"; 
					objOption3.value="Foetal Parts Towards Left";
					el3.options.add(objOption3)
					var objOption4 = document.createElement('option') ;  
					objOption4.text="Transversely Placed"; 
					objOption4.value="Transversely Placed";
					el3.options.add(objOption4)
					cell3.appendChild(el3); 

					// create a new cell   --4
					var cell4= row.insertCell(4);
					var el4 = document.createElement('SELECT');
					el4.name = 'fpart' + iteration;
					el4.id = 'fpart' + iteration;
					el4.className	=	"input_field_small validate[required]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el4.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Yes"; 
					objOption1.value="Yes";
					el4.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="No"; 
					objOption2.value="No";
					el4.options.add(objOption2) 
					//el4.onkeypress=function (){return validateIntegerFields(event)};
					cell4.appendChild(el4);

					// create a new cell   --5
					var cell5 = row.insertCell(5);
					var el5 = document.createElement('SELECT');
					el5.name = 'fmovement' + iteration;
					el5.id = 'fmovement' + iteration;
					el5.className	=	"input_field_small validate[required]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Present"; 
					objOption1.value="Present";
					el5.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Absent"; 
					objOption2.value="Absent";
					el5.options.add(objOption2) 
					cell5.appendChild(el5);
	
					// create a new cell   --6
					var cell6 = row.insertCell(6);
					var el6 = document.createElement('SELECT');
					el6.name = 'fgrip' + iteration;
					el6.id = 'fgrip' + iteration;
					el6.className	=	"input_field_small validate[required]";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Vertex"; 
					objOption1.value="vertex";
					el6.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Breech"; 
					objOption2.value="breech";
					el6.options.add(objOption2) 
					var objOption3= document.createElement('option') ;  
					objOption3.text="Transverse Lie"; 
					objOption3.value="transverselie";
					el6.options.add(objOption3) 
					cell6.appendChild(el6); 
			  
					// create a new cell   --7
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('SELECT');
					el7.name = 'head' + iteration;
					el7.id = 'head' + iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el7.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Sinciput"; 
					objOption1.value="Sinciput";
					el7.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Occiput"; 
					objOption2.value="Occiput";
					el7.options.add(objOption2) 
					cell7.appendChild(el7);
				  
					// create a new cell   --8
					var cell8 = row.insertCell(8);
					var el8 = document.createElement('SELECT');
					el8.name = 'attitude' + iteration;
					el8.id = 'attitude' + iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el8.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Well Flexed Head"; 
					objOption1.value="Well Flexed Head";
					el8.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Deflexed Head"; 
					objOption2.value="Deflexed Head";
					el8.options.add(objOption2) 
					cell8.appendChild(el8);
				  
					// create a new cell   --9
					var cell9= row.insertCell(9);
					var el9 = document.createElement('SELECT');
					el9.name = 'engaged' + iteration;
					el9.id = 'engaged' + iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el9.options.add(objOption) 
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Yes"; 
					objOption1.value="Yes";
					el9.options.add(objOption1) 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="No"; 
					objOption2.value="No";
					el9.options.add(objOption2) 
					//el4.onkeypress=function (){return validateIntegerFields(event)};
					cell9.appendChild(el9);
					// create a new cell   --10
					
					
					var cell71 = row.insertCell(10);
					
					var e111   =  document.createElement("input");	
						e111.type		=	"hidden";
						e111.id    	 	= 	'abd_id' + iteration;
						e111.name   	= 	'abd_id' + iteration;	
					var el71 = document.createElement('img');
					el71.id = 'ccdel'+iteration;
					el71.name = 'ccdel'+iteration;
					el71.src="images/delete.png";
					el71.onclick = function(event){deleteRecordFromAbdominal(iteration)};
					
					
					cell71.appendChild(e111);
					
					cell71.appendChild(el71);
					
					document.insertForm.tablelength.value=lastRow;
				//alert("last");
			}
function deleteRecordFromAbdominal(event) {
										var index= event;
										document.getElementById('ccdel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('ccdel' + index).onclick			=	function(){deleteRecordFromAbdominal(index)};
													},
													Yes: function () {
														//alert(document.getElementById('tblSample').rows.length);
														var length  	= 	document.getElementById('tblSample').rows.length-1;
														
															if(document.getElementById('abd_id'+index)!=null){
															var panHospitalItemBillNo		=	document.getElementById('abd_id'+index).value;
															/* if(panHospitalItemBillNo!=""){
																$.ajax({
																	type: "GET",
																	url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=Stage1AbdominalExaminationDetailsTbl&column=id&id="+panHospitalItemBillNo,
																	success: function(data){ }
																});
														} */}
														
														if(length>0){
															//alert(index);
															document.getElementById("tblSample").deleteRow(index);
															for(var i=parseInt(index);i<length;i++) {
																i=i+1;
																	var j	=	i-1;
																	//alert("J==="+j);
																	
																	
																	document.getElementById('checkboxss'+i).id			=	'checkboxss' + j;
																	document.getElementById('checkboxss'+j).name		=	'checkboxss' + j;
																	document.getElementById('checkboxss'+j).value		=	 j;
																	document.getElementById('ucnumber'+i).id						=	'ucnumber' + j;
																	document.getElementById('ucnumber'+j).name					=	'ucnumber' + j;
																	//console.log("Gopi");
																	document.getElementById('ucduration'+i).id						=	'ucduration' + j;
																	document.getElementById('ucduration'+j).name						=	'ucduration' + j;
																	document.getElementById('ucgrip' + i).id		=	'ucgrip' + j;
																	document.getElementById('ucgrip' + j).name		=	'ucgrip' + j;
																	document.getElementById('fpart' + i).id		=	'fpart' + j;
																	document.getElementById('fpart' + j).name		=	'fpart' + j;
																	document.getElementById('fmovement' + i).id		=	'fmovement' + j;
																	document.getElementById('fmovement' + j).name		=	'fmovement' + j;
																	document.getElementById('fgrip' + i).id		=	'fgrip' + j;
																	document.getElementById('fgrip' + j).name		=	'fgrip' + j;
																	document.getElementById('attitude' + i).id		=	'attitude' + j;
																	document.getElementById('attitude' + j).name		=	'attitude' + j;
																	
																	document.getElementById('engaged' + i).id		=	'engaged' + j;
																	document.getElementById('engaged' + j).name		=	'engaged' + j;
																	document.getElementById('abd_id' + i).id		=	'abd_id' + j;
																	document.getElementById('abd_id' + j).name		=	'abd_id' + j;
																	document.getElementById('ccdel'+i).id						=	'ccdel'+j;
																	document.getElementById('ccdel'+j).name						=	'ccdel' + j;
																	document.getElementById('ccdel'+j).onclick					=	function(event){deleteRecordFromAbdominal(index)};
																
															i=i-1;
															}
															document.getElementById("tblSample").rows.length.value				=	length-1;
															if(document.insertForm.tablelength.value == 0) {
																document.getElementById("tblSample").deleteRow(0);
															}
															$(this).remove();
															document.insertForm.tablelength.value				=	length-1;
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.insertForm.tablelength.value != 0){
														document.getElementById('ccdel' + index).onclick			=	function(){deleteRecordFromAbdominal(index)};
													}
												}
											});
									}
			function addRowToVagTable()	{
				var mlastRow=document.getElementById('vagtblSample').rows.length-1;
				var tbl = document.getElementById('vagtblSample');
				var lastRow = tbl.rows.length;
				//alert(lastRow);
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
		  		// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('input');
				el0.type = 'text';
				el0.name = 'checkbox11' + iteration;
				el0.id = 'checkbox11' + iteration;
				el0.value=iteration;
				el0.size=1;
				el0.readOnly=true;
				cell0.appendChild(el0);

				// create a new cell  -1
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('SELECT') ;
				el1.name = 'cervix' + iteration;
				el1.id = 'cervix' + iteration;
				el1.className	=	"input_field_small validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el1.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				var objOption2 = document.createElement('option') ;  
				objOption1.text="1"; 
				objOption1.value="1";
				el1.options.add(objOption1)
				var objOption3 = document.createElement('option') ;  
				var objOption4 = document.createElement('option') ;  
				var objOption5 = document.createElement('option') ;  
				var objOption6 = document.createElement('option') ;  
				var objOption7 = document.createElement('option') ;  
				var objOption8 = document.createElement('option') ;  
				var objOption9 = document.createElement('option') ;  
				var objOption10 = document.createElement('option') ;  
				   objOption2.text="2"; 
				   objOption2.value="2";
				    el1.options.add(objOption2)
				    objOption3.text="3"; 
				    objOption3.value="3";
				    el1.options.add(objOption3)
				    objOption4.text="4"; 
				    objOption4.value="4";
				    el1.options.add(objOption4)
				    objOption5.text="5"; 
				    objOption5.value="5";
				    el1.options.add(objOption5)
				    objOption6.text="6"; 
				    objOption6.value="6";
				    el1.options.add(objOption6)
				    objOption7.text="7"; 
				    objOption7.value="7";
				    el1.options.add(objOption7)
				    objOption8.text="8"; 
				    objOption8.value="8";
				    el1.options.add(objOption8)
				    objOption9.text="9"; 
				    objOption9.value="9";
				    el1.options.add(objOption9)
				    objOption10.text="10"; 
				    objOption10.value="10";
				    el1.options.add(objOption10)
				    cell1.appendChild(el1); 
				   
				   // create a new cell   --2
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('SELECT') ;
				el2.name = 'station' + iteration;
				el2.id = 'station' + iteration;
				el2.className	=	"input_field_small validate[required]";
				var objOption = document.createElement('option') ;  
				   objOption.text="Select"; 
				   objOption.value="";
				   el2.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				var objOption2 = document.createElement('option') ;  
				var objOption3 = document.createElement('option') ;  
				var objOption4 = document.createElement('option') ;  
				var objOption5 = document.createElement('option') ;  
				var objOption6 = document.createElement('option') ;  
				var objOption7 = document.createElement('option') ;  
				   objOption1.text="-3"; 
				   objOption1.value="-3";
				   el2.options.add(objOption1)
				   objOption2.text="-2"; 
				   objOption2.value="-2";
				   el2.options.add(objOption2)
				   objOption3.text="-1"; 
				   objOption3.value="-1";
				   el2.options.add(objOption3)
				   objOption4.text="0"; 
				   objOption4.value="0";
				   el2.options.add(objOption4)
				   objOption5.text="1"; 
				   objOption5.value="1";
				   el2.options.add(objOption5)
				   objOption6.text="2"; 
				   objOption6.value="2";
				   el2.options.add(objOption6)
				   objOption7.text="3"; 
				   objOption7.value="3";
				   el2.options.add(objOption7)
				   cell2.appendChild(el2); 
				  
				   // create a new cell   --3
				var cell3 = row.insertCell(3);
			    var el3 = document.createElement('SELECT') ;
				    el3.name = 'degreeofcervix' + iteration;
				    el3.id = 'degreeofcervix' + iteration;
					el3.className	=	"input_field_small validate[required]";
				var objOption = document.createElement('option') ;  
				    objOption.text="Select"; 
				    objOption.value="";
				    el3.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				var objOption2 = document.createElement('option') ;  
			     	objOption1.text="10"; 
			 	    objOption1.value="10";
				    el3.options.add(objOption1)
				var objOption3 = document.createElement('option') ;  
				var objOption4 = document.createElement('option') ;  
				var objOption5 = document.createElement('option') ;  
				var objOption6 = document.createElement('option') ;  
				var objOption7 = document.createElement('option') ;  
				var objOption8 = document.createElement('option') ;  
				var objOption9 = document.createElement('option') ;  
				var objOption10 = document.createElement('option') ;  
				    objOption2.text="20"; 
				    objOption2.value="20";
				    el3.options.add(objOption2)
				    objOption3.text="30"; 
				    objOption3.value="30";
				    el3.options.add(objOption3)
				    objOption4.text="40"; 
				    objOption4.value="40";
				    el3.options.add(objOption4)
				    objOption5.text="50"; 
				    objOption5.value="50";
				    el3.options.add(objOption5)
				    objOption6.text="60"; 
				    objOption6.value="60";
				    el3.options.add(objOption6)
				    objOption7.text="70"; 
				    objOption7.value="70";
				    el3.options.add(objOption7)
				    objOption8.text="80"; 
				    objOption8.value="80";
				    el3.options.add(objOption8)
				    objOption9.text="90"; 
				    objOption9.value="90";
				    el3.options.add(objOption9)
				    objOption10.text="100"; 
				    objOption10.value="100";
				    el3.options.add(objOption10)
				    cell3.appendChild(el3);
				// create a new cell   --4
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('SELECT');
				el4.name = 'membranestatus' + iteration;
				el4.id = 'membranestatus' + iteration;
				el4.className	=	"input_field_small validate[required]";
				var objOption = document.createElement('option') ;  
				   objOption.text="Select"; 
				   objOption.value="";
				   el4.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				   objOption1.text="Intact"; 
				   objOption1.value="Intact";
				   el4.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				    objOption2.text="Ruptured"; 
				    objOption2.value="Ruptured";
				    el4.options.add(objOption2) 
				    el4.onchange=function(){membranestatusAddRow(el0.value)};
				    cell4.appendChild(el4);

				// create a new cell   --5
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('SELECT');
				el5.name = 'colour' + iteration;
				el5.id = 'colour' + iteration;
				el5.className	=	"input_field_small validate[required]";
				el5.style.display='none';
				var objOption = document.createElement('option') ;  
				   objOption.text="Select"; 
				   objOption.value="";
				   el5.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				    objOption1.text="Normal"; 
				    objOption1.value="normal";
				    el5.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				    objOption2.text="Thick Meconium Stained"; 
				    objOption2.value="Thick Meconium Stained";
				    el5.options.add(objOption2) 
			    var objOption3= document.createElement('option') ;  
				    objOption3.text="Thin Meconium Stained"; 
				    objOption3.value="Thin Meconium Stained";
				    el5.options.add(objOption3) 
				var objOption4= document.createElement('option') ;  
				    objOption4.text="Purulent"; 
				    objOption4.value="Purulent";
				    el5.options.add(objOption4) 
			    var objOption5= document.createElement('option') ;  
				    objOption5.text="Bloody"; 
				    objOption5.value="Bloody";
				    el5.options.add(objOption5) 
				    cell5.appendChild(el5); 
				    // create a new cell   --6
					
					var cell71 = row.insertCell(6);
					var e111   =  document.createElement("input");	
						e111.type		=	"hidden";
						e111.id    	 	= 	'vaginal_id' + iteration;
						e111.name   	= 	'vaginal_id' + iteration;	
					var el71 = document.createElement('img');
					el71.id = 'vegDel'+iteration;
					el71.name = 'vegDel'+iteration;
					el71.src="images/delete.png";
					el71.onclick = function(event){deleteRecordFromVeg(iteration)};
					
					
					cell71.appendChild(e111);
					
					cell71.appendChild(el71);
					document.insertForm.tablelength1.value=lastRow;
			}
			function deleteRecordFromVeg(event) {
										var index= event;
										document.getElementById('vegDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('vegDel' + index).onclick			=	function(){deleteRecordFromVeg(index)};
													},
													Yes: function () {
														//alert(document.getElementById('tblSample').rows.length);
														var length  	= 	document.getElementById('vagtblSample').rows.length-1;
														if(document.getElementById('vaginal_id'+index)!=null){
															var panHospitalItemBillNo1		=	document.getElementById('vaginal_id'+index).value;
															/* if(panHospitalItemBillNo1!=""){
																$.ajax({
																	type: "GET",
																	url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=Stage1VaginalExaminationDetailsTbl&column=id&id="+panHospitalItemBillNo1,
																	success: function(data){ }
																});
														} */}
														if(length>0){
															//alert(length);
															document.getElementById("vagtblSample").deleteRow(index);
															for(var i=parseInt(index);i<length;i++) {
																i=i+1;
																	var j	=	i-1;
																	//alert("J==="+j);
																	
																	
																	document.getElementById('checkbox11'+i).id			=	'checkbox11' + j;
																	document.getElementById('checkbox11'+j).name		=	'checkbox11' + j;
																	document.getElementById('checkbox11'+j).value		=	 j;
																	document.getElementById('cervix'+i).id						=	'cervix' + j;
																	document.getElementById('cervix'+j).name					=	'cervix' + j;
																	//console.log("Gopi");
																	document.getElementById('station'+i).id						=	'station' + j;
																	document.getElementById('station'+j).name						=	'station' + j;
																	document.getElementById('degreeofcervix' + i).id		=	'degreeofcervix' + j;
																	document.getElementById('degreeofcervix' + j).name		=	'degreeofcervix' + j;
																	document.getElementById('membranestatus' + i).id		=	'membranestatus' + j;
																	document.getElementById('membranestatus' + j).name		=	'membranestatus' + j;
																	document.getElementById('colour' + i).id		=	'colour' + j;
																	document.getElementById('colour' + j).name		=	'colour' + j;
																	document.getElementById('vaginal_id' + i).id		=	'vaginal_id' + j;
																	document.getElementById('vaginal_id' + j).name		=	'vaginal_id' + j;

																	document.getElementById('vegDel'+i).id						=	'vegDel'+j;
																	document.getElementById('vegDel'+j).name						=	'vegDel' + j;
																	document.getElementById('vegDel'+j).onclick					=	function(event){deleteRecordFromVeg(index)};
																
															i=i-1;
															}
															document.getElementById("vagtblSample").rows.length.value				=	length-1;
															if(document.insertForm.tablelength1.value == 0) {
																document.getElementById("vagtblSample").deleteRow(0);
															}
															$(this).remove();
															document.insertForm.tablelength1.value			=	length-1;
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.insertForm.tablelength1.value != 0){
														document.getElementById('vegDel' + index).onclick			=	function(){deleteRecordFromVeg(index)};
													}
												}
											});
									}


			function addRowToFoeTable()	{
				var mlastRow=document.getElementById('foetblSample').rows.length-1;
				// alert("gg");
				// set the textbox as readonly ...
				var tbl = document.getElementById('foetblSample');
				var lastRow = tbl.rows.length;
				//alert(lastRow);
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				  
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('input');
				  el0.type = 'text';
				  el0.name = 'checkbox1' + iteration;
				  el0.id = 'checkbox1' + iteration;
				  el0.value = iteration;
				  el0.size = 1;
				  el0.readOnly=true;
				  cell0.appendChild(el0);

				  // create a new cell  -1
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
				   el1.type = 'text';
				   el1.name = 'fhr' + iteration;
				   el1.id = 'fhr' + iteration;
				   el1.size = 3;
				   el1.className	=	"input_field_small validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]";
				   cell1.appendChild(el1); 
				   
				  // create a new cell   --2
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('SELECT') ;
				   el2.name = 'mould' + iteration;
				   el2.id = 'mould' + iteration;
				   el2.className	=	"input_field_small validate[required]";
				var objOption = document.createElement('option') ;  
				   objOption.text="Select"; 
				   objOption.value="";
				   el2.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				var objOption2 = document.createElement('option') ;
				   objOption1.text="Junction of Occipitoparietal"; 
				   objOption1.value="Junction of Occipitoparietal ";
				   el2.options.add(objOption1)
				   objOption2.text="Between Parietal Bones"; 
				   objOption2.value="Between Parietal Bones";
				   el2.options.add(objOption2)
				   cell2.appendChild(el2);
				  
				// create a new cell   --3
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('SELECT') ;
				   el3.name = 'caput' + iteration;
				   el3.id = 'caput' + iteration;
				   el3.className	=	"input_field_small validate[required]";
				var objOption = document.createElement('option') ;  
				   objOption.text="Select"; 
				   objOption.value="";
				   el3.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				var objOption2 = document.createElement('option') ;  
				    objOption1.text="Yes"; 
				    objOption1.value="Yes";
				    el3.options.add(objOption1)
				    objOption2.text="No"; 
				    objOption2.value="No";
				    el3.options.add(objOption2)
				 cell3.appendChild(el3);

				// create a new cell   --4
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('SELECT');
				    el4.name = 'distress' + iteration;
				    el4.id = 'distress' + iteration;
					el4.className	=	"input_field_small validate[required]";
			    var objOption = document.createElement('option') ;  
				   objOption.text="Select"; 
				   objOption.value="";
				   el4.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				   objOption1.text="Yes"; 
				   objOption1.value="Yes";
				   el4.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				    objOption2.text="No"; 
				    objOption2.value="No";
				    el4.options.add(objOption2) 
				    el4.onchange=function(){distressFieldsAddRow(el0.value)};
				    cell4.appendChild(el4);

				// create a new cell   --5
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('SELECT');
				    el5.name = 'foetalmovements' + iteration;
				    el5.id = 'foetalmovements' + iteration;
					el5.className	=	"input_field_small validate[required]";
			    var objOption = document.createElement('option') ;  
				    objOption.text="Select"; 
				    objOption.value="";
				    el5.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				   objOption1.text="Yes"; 
				   objOption1.value="Yes";
				   el5.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				   objOption2.text="No"; 
				   objOption2.value="No";
				   el5.options.add(objOption2) 
				   el5.style.display='none';
				   cell5.appendChild(el5);

				// create a new cell   --6
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('SELECT');
				   el6.name = 'meconium' + iteration;
				   el6.id = 'meconium' + iteration;
				   el6.className	=	"input_field_small validate[required]";
				var objOption = document.createElement('option') ;  
				   objOption.text="Select"; 
				   objOption.value="";
				   el6.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				    objOption1.text="Yes"; 
				    objOption1.value="Yes";
				    el6.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				    objOption2.text="No"; 
				    objOption2.value="No";
				    el6.options.add(objOption2) 
				    el6.style.display='none';
				    cell6.appendChild(el6);
				  
				// create a new cell   --7
				var cell7 = row.insertCell(7);
			    var el7 = document.createElement('input');
				   el7.type = 'text';
				   el7.name = 'foetalrate' + iteration;
				   el7.id = 'foetalrate' + iteration;
				   el7.size = 3;
				   el7.className	=	"input_field_small validate[custom[onlyNumbers],minSize[1],maxSize[3]]";  
				   el7.style.display='none';
				   cell7.appendChild(el7);

				var cell8 = row.insertCell(8);
				var el8 = document.createElement('input');
				  el8.type = 'checkbox';
				  el8.name = 'dry' + iteration;
				  el8.id = 'dry' + iteration;
				  el8.style.display='none';
				  cell8.appendChild(el8); 
				  
				var cell9 = row.insertCell(9);
				var el9 = document.createElement('input');
				  el9.type = 'checkbox';
				  el9.name = 'acetone' + iteration;
				  el9.id = 'acetone' + iteration;
				  el9.style.display='none';
				  cell9.appendChild(el9); 
				  
				var cell10 = row.insertCell(10);
				var el10 = document.createElement('input');
				  el10.type = 'checkbox';
				  el10.name = 'tachycardia' + iteration;
				  el10.id = 'tachycardia' + iteration;
				  el10.style.display='none';
				  cell10.appendChild(el10); 
				  
				var cell11 = row.insertCell(11);
				var el11 = document.createElement('input');
				  el11.type = 'checkbox';
				  el11.name = 'hotvagina' + iteration;
				  el11.id = 'hotvagina' + iteration;
				  el11.style.display='none';
				  cell11.appendChild(el11); 
				
					
					
					var cell71 = row.insertCell(12);
					var e111   =  document.createElement("input");	
						e111.type		=	"hidden";
						e111.id    	 	= 	'fhr_id' + iteration;
						e111.name   	= 	'fhr_id' + iteration;	
					var el71 = document.createElement('img');
					el71.id = 'foeDel'+iteration;
					el71.name = 'foeDel'+iteration;
					el71.src="images/delete.png";
					el71.onclick = function(event){deleteRecordFromFoe(iteration)};
					
					
					cell71.appendChild(e111);
					
					cell71.appendChild(el71);
					
					
					document.insertForm.tablelength2.value=lastRow;
			}
			function deleteRecordFromFoe(event) {
										var index= event;
										document.getElementById('foeDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('foeDel' + index).onclick			=	function(){deleteRecordFromFoe(index)};
													},
													Yes: function () {
														//alert(document.getElementById('tblSample').rows.length);
														var length  	= 	document.getElementById('foetblSample').rows.length-1;
														if(document.getElementById('fhr_id'+index)!=null){
															var panHospitalItemBillNo2		=	document.getElementById('fhr_id'+index).value;
														/* 	if(panHospitalItemBillNo2!=""){
																$.ajax({
																	type: "GET",
																	url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=Stage1FhrDetailsTbl&column=id&id="+panHospitalItemBillNo2,
																	success: function(data){ }
																});
														} */}
														if(length>0){
															//alert(index);
															document.getElementById("foetblSample").deleteRow(index);
															for(var i=parseInt(index);i<length;i++) {
																i=i+1;
																	var j	=	i-1;
																	//alert("J==="+j);
																	
																	
																	document.getElementById('checkbox1'+i).id			=	'checkbox1' + j;
																	document.getElementById('checkbox1'+j).name		=	'checkbox1' + j;
																	document.getElementById('checkbox1'+j).value		=	 j;
																	document.getElementById('fhr'+i).id						=	'fhr' + j;
																	document.getElementById('fhr'+j).name					=	'fhr' + j;
																	//console.log("Gopi");
																	document.getElementById('mould'+i).id						=	'mould' + j;
																	document.getElementById('mould'+j).name						=	'mould' + j;
																	document.getElementById('caput' + i).id		=	'caput' + j;
																	document.getElementById('caput' + j).name		=	'caput' + j;
																	document.getElementById('foetalmovements' + i).id		=	'foetalmovements' + j;
																	document.getElementById('foetalmovements' + j).name		=	'foetalmovements' + j;
																	document.getElementById('foetalrate' + i).id		=	'foetalrate' + j;
																	document.getElementById('foetalrate' + j).name		=	'foetalrate' + j;
																	document.getElementById('dry' + i).id		=	'dry' + j;
																	document.getElementById('dry' + j).name		=	'dry' + j;
																	
																	document.getElementById('acetone' + i).id		=	'acetone' + j;
																	document.getElementById('acetone' + j).name		=	'acetone' + j;
																	document.getElementById('tachycardia' + i).id		=	'tachycardia' + j;
																	document.getElementById('tachycardia' + j).name		=	'tachycardia' + j;
																	document.getElementById('fhr_id' + i).id		=	'fhr_id' + j;
																	document.getElementById('fhr_id' + j).name		=	'fhr_id' + j;
																	document.getElementById('hotvagina' + i).id		=	'hotvagina' + j;
																	document.getElementById('hotvagina' + j).name		=	'hotvagina' + j;
																	document.getElementById('distress' + i).id		=	'distress' + j;
																	document.getElementById('distress' + j).name		=	'distress' + j;
																	document.getElementById('meconium' + i).id		=	'meconium' + j;
																	document.getElementById('meconium' + j).name		=	'meconium' + j;

																	document.getElementById('foeDel'+i).id						=	'foeDel'+j;
																	document.getElementById('foeDel'+j).name						=	'foeDel' + j;
																	document.getElementById('foeDel'+j).onclick					=	function(event){deleteRecordFromFoe(index)};
																
															i=i-1;
															}
															document.getElementById("foetblSample").rows.length.value				=	length-1;
															if(document.insertForm.tablelength2.value == 0) {
																document.getElementById("foetblSample").deleteRow(0);
															}
															$(this).remove();
															document.insertForm.tablelength2.value				=	length-1;
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.insertForm.tablelength2.value != 0){
														document.getElementById('foeDel' + index).onclick			=	function(){deleteRecordFromFoe(index)};
													}
												}
											});
									}	
			function enableFields1(variable) {
				if(document.getElementById("abdominal").checked ) {
					document.getElementById("abdominal").style.display="table";
					document.getElementById("abd").style.display="table";
					document.getElementById("addabdtable").style.display="table";

					if(variable=='save' && document.getElementById('tblSample').rows.length<=1){
						addRowToGlTable();
					}
				} else {
					//document.getElementById("abdominal").style.display="none";
					document.getElementById("abd").style.display="none";
					document.getElementById("addabdtable").style.display="none";

				} 
			}
			
			function enableFieldsV(variable) {	
				if(document.getElementById("vaginal").checked ) {
					document.getElementById("vaginal").style.display="table";
					document.getElementById("vagdetails").style.display="table";
					document.getElementById("addtable").style.display="table";
					if(variable=='save' && document.getElementById('vagtblSample').rows.length<=1){addRowToVagTable()};
				} else {
					// document.getElementById("vaginal").style.display="none";
					document.getElementById("vagdetails").style.display="none";
					document.getElementById("addtable").style.display="none";
				}
			}
			
			
			function membranestatusAddRow(iteration) {
				if(document.getElementById("membranestatus"+iteration).value=='Ruptured'){
					document.getElementById("colour"+iteration).style.display="table";
				} else {
					document.getElementById("colour"+iteration).style.display="none";
					document.getElementById("colour"+iteration).value="";
				}
				
			}
			
			
			function distressFieldsAddRow(iteration) {
				
				if(document.getElementById("distress"+iteration).value=='Yes'){
					document.getElementById("foetalmovements"+iteration).style.display="table";
					document.getElementById("meconium"+iteration).style.display="table";
					document.getElementById("dry"+iteration).style.display="table";
					document.getElementById("acetone"+iteration).style.display="table";
					document.getElementById("tachycardia"+iteration).style.display="table";
					document.getElementById("hotvagina"+iteration).style.display="table";
					document.getElementById("foetalrate"+iteration).style.display="table";
				} else {
					document.getElementById("foetalmovements"+iteration).style.display="none";
					document.getElementById("meconium"+iteration).style.display="none";
					document.getElementById("dry"+iteration).style.display="none";
					document.getElementById("acetone"+iteration).style.display="none";
					document.getElementById("tachycardia"+iteration).style.display="none";
					document.getElementById("hotvagina"+iteration).style.display="none";
					document.getElementById("foetalrate"+iteration).style.display="none";
					
					document.getElementById("foetalmovements"+iteration).value="";
					document.getElementById("meconium"+iteration).value="";
					document.getElementById("dry"+iteration).value="";
					document.getElementById("acetone"+iteration).value="";
					document.getElementById("tachycardia"+iteration).value="";
					document.getElementById("hotvagina"+iteration).value="";
					document.getElementById("foetalrate"+iteration).value="";
				}
			}
			function enableFieldsF(variable) {
				if(document.getElementById("foetal").checked ) {
					document.getElementById("foetal").style.display="table";
					//document.getElementById("foetaldetails").style.display="inline";
					document.getElementById("foetaldetails").style.display="table";
					if(variable=="save" && document.getElementById('foetblSample').rows.length<=1){addRowToFoeTable()};
				} else {
					// document.getElementById("foetal").style.display="none";
					document.getElementById("foetaldetails").style.display="none";
				}
			}
				
		
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,dob) {
				document.getElementById("patientId").value=id;
				document.getElementById("patientId").focus();
				document.getElementById("episodeid").value=episodeId;
			}
			
			$(document).ready(function() {
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				<%if(request.getAttribute("epiStatus")!=null ){
					String epiStatus  = (String) request.getAttribute("epiStatus");
					if(epiStatus.equalsIgnoreCase("close")){%>
					document.getElementById("update").disabled=true;
					<%}}%>

				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Maternity Stage-1', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}
					if(request.getAttribute("stag1Bean")!=null){
						bean =(Stage1HeaderTbl)request.getAttribute("stag1Bean");
						if(bean!=null){
							if(bean.getPatientDetailsTbl()!=null){  %>
								document.getElementById("patientId").value	 =	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
				<%			} %>
							document.getElementById("stage1Id").value	 	 =	'<%=bean.getStage1Id()%>';
				<%			if(bean.getEpisodeDetailsTbl()!=null){	%>
								document.getElementById("episodeid").value	 =	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%			}if(bean.getDate()!=null){	
								String date = sdf.format(bean.getDate());  %>
								document.getElementById("fromDate").value	 =	'<%=date%>';
				<%			}if(bean.getTime()!=null){	%>
								document.getElementById("timepicker1").value =	'<%=bean.getTime()%>';
				<%			}if(bean.getIsAbdExamination()!=null && bean.getIsAbdExamination()==1){	%>
								document.getElementById("abdominal").checked=true;
								enableFields1('search');
				<%			}else{ %>
									document.getElementById("abdominal").checked=false;
				<%			}if(bean.getIsVegExamination()!=null && bean.getIsVegExamination()==1){	%>
								document.getElementById("vaginal").checked=true;
								enableFieldsV('search');
				<%			}else{ %>
									document.getElementById("vaginal").checked=false;
				<%			}if(bean.getIsFhr()!=null && bean.getIsFhr()==1){	%>
								document.getElementById("foetal").checked=true;
								enableFieldsF('search');
				<%			}else{ %>
									document.getElementById("foetal").checked=false;
				<%			}
							int j=1;
							ArrayList 	alaa	=	new ArrayList();
							if(request.getAttribute("abdominalList")!=null){
								alaa =(ArrayList)request.getAttribute("abdominalList");
								if(alaa!=null){
									Iterator it = alaa.iterator();
									while(it.hasNext()){
										Stage1AbdominalExaminationDetailsTbl mabdvo=(Stage1AbdominalExaminationDetailsTbl)it.next(); %>
											addRowToGlTable();
											document.getElementById("checkboxss<%=j%>").value='<%=j%>';
											var obj 			= 	document.getElementById("ucnumber<%=j%>");
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=mabdvo.getUterineContractionNumber()%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											var obj 			= 	document.getElementById("ucduration<%=j%>");
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=mabdvo.getUterineContractionDuration()%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											var obj 			= 	document.getElementById("ucgrip<%=j%>");
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=mabdvo.getUmbilicalLateralGrip()%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											var obj 			= 	document.getElementById("fpart<%=j%>");
											<%
											String fp	= "No";
											if(mabdvo.getFoetalPartPalpable()!=null && mabdvo.getFoetalPartPalpable()==1){
												fp	=	"Yes";
											} %>
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=fp%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											var obj 			= 	document.getElementById("fmovement<%=j%>");
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=mabdvo.getFoetalMovement()%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											var obj 			= 	document.getElementById("fgrip<%=j%>");
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=mabdvo.getFundalGrip()%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											var obj 			= 	document.getElementById("head<%=j%>");
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=mabdvo.getHead()%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											var obj 			= 	document.getElementById("attitude<%=j%>");
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=mabdvo.getAttitude()%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											var obj 			= 	document.getElementById("attitude<%=j%>");
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=mabdvo.getAttitude()%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											var obj 			= 	document.getElementById("engaged<%=j%>");
											<%
											String eng	= "";
											if(mabdvo.getEngaged()!=null && mabdvo.getEngaged()==1){
												eng	=	"Yes";
											}else if(mabdvo.getEngaged()!=null && mabdvo.getEngaged()==0){ eng	=	"No";}%>
											
											
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=eng%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											document.getElementById("abd_id<%=j%>").value	=	'<%=mabdvo.getAbdExaminationId()%>';
								<%		j++;	
							     	}
								} 
							}
							int k=1;
							ArrayList 	vagiAL	=	new ArrayList();
							if(request.getAttribute("vaginalList")!=null){
								vagiAL =(ArrayList)request.getAttribute("vaginalList");
								if(vagiAL!=null){
									Iterator itV = vagiAL.iterator();
									while(itV.hasNext()){
										Stage1VaginalExaminationDetailsTbl vaginalBean=(Stage1VaginalExaminationDetailsTbl)itV.next(); %>
										addRowToVagTable();
										document.getElementById("checkbox11<%=k%>").value =	'<%=k%>';
										var obj 			= 	document.getElementById("cervix<%=k%>");
										for(var i=0;i< obj.options.length;i++) {
											if(obj.options[i].value == '<%=vaginalBean.getDilationOfCervix()%>') {
												obj.options[i].selected 				= 	true;
											}
										}
										var obj 			= 	document.getElementById("station<%=k%>");
										for(var i=0;i< obj.options.length;i++) {
											if(obj.options[i].value == '<%=vaginalBean.getHeadStation()%>') {
												obj.options[i].selected 				= 	true;
											}
										}
										var obj 			= 	document.getElementById("degreeofcervix<%=k%>");
										for(var i=0;i< obj.options.length;i++) {
											if(obj.options[i].value == '<%=vaginalBean.getDegreeOfEffOfCervix()%>') {
												obj.options[i].selected 				= 	true;
											}
										}
										var obj 			= 	document.getElementById("membranestatus<%=k%>");
										for(var i=0;i< obj.options.length;i++) {
											if(obj.options[i].value == '<%=vaginalBean.getStatusOfMembrance()%>') {
												obj.options[i].selected 				= 	true;
											}
										}
										membranestatusAddRow(<%=k%>);
										var obj 			= 	document.getElementById("colour<%=k%>");
										for(var i=0;i< obj.options.length;i++) {
											if(obj.options[i].value == '<%=vaginalBean.getColourOfLiquor()%>') {
												obj.options[i].selected 				= 	true;
											}
										}
										document.getElementById("vaginal_id<%=k%>").value	=	'<%=vaginalBean.getVaginalExaminationId()%>';
								<%		k++;	
									}
								}
							}
							int m=1;
							ArrayList 	fhrAL	=	new ArrayList();
							if(request.getAttribute("fhrList")!=null){
								fhrAL =(ArrayList)request.getAttribute("fhrList");
								if(fhrAL!=null){
									Iterator itF = fhrAL.iterator();
									while(itF.hasNext()){
										Stage1FhrDetailsTbl fhrBean=(Stage1FhrDetailsTbl)itF.next(); %>
										addRowToFoeTable();
										document.getElementById("checkbox1<%=m%>").value =	'<%=m%>';
										document.getElementById("fhr<%=m%>").value =	'<%=fhrBean.getFhr()%>';
										
										var obj 			= 	document.getElementById("mould<%=m%>");
										for(var i=0;i< obj.options.length;i++) {
											if(obj.options[i].value == '<%=fhrBean.getDegreeOfMoulding()%>') {
												obj.options[i].selected 				= 	true;
											}
										}
										var obj 			= 	document.getElementById("caput<%=m%>");
										<%	String cp	= "No";
											if(fhrBean.getCaputFormation()!=null && fhrBean.getCaputFormation()==1){
												cp	=	"Yes";
											} %>
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=cp%>') {
													obj.options[i].selected 				= 	true;
												}
											}
										var obj 			= 	document.getElementById("distress<%=m%>");
										<%	String dtp	= "No";
										   
											if(fhrBean.getDistressEvidence()!=null && fhrBean.getDistressEvidence()==1){
												dtp	=	"Yes";
											}  %>
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=dtp%>') {
													obj.options[i].selected 				= 	true;
												}
											}
											distressFieldsAddRow(<%=m%>);
										var obj 			= 	document.getElementById("foetalmovements<%=m%>");
										<%	String fmt	= "No";
											if(fhrBean.getExcessiveFoetalMovements()!=null && fhrBean.getExcessiveFoetalMovements()==1){
												fmt	=	"Yes";
											} %>
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=fmt%>') {
													obj.options[i].selected 				= 	true;
												}
											}
										var obj 			= 	document.getElementById("meconium<%=m%>");
										<%	String mm	= "No";
											if(fhrBean.getMeconiumStainedLiquor()!=null && fhrBean.getMeconiumStainedLiquor()==1){
												mm	=	"Yes";
											} %>
											for(var i=0;i< obj.options.length;i++) {
												if(obj.options[i].value == '<%=mm%>') {
													obj.options[i].selected 	= 	true;
												}
											}
										<%  if(fhrBean.getFoetalHeartRate()!=null){%>
												document.getElementById("foetalrate<%=m%>").value =	'<%=fhrBean.getFoetalHeartRate()%>';
										<%	}
										    if(fhrBean.getDryTongue()!=null && fhrBean.getDryTongue()==1){ %>
												document.getElementById("dry<%=m%>").checked=true;
										<%	}else{  %>
												document.getElementById("dry<%=m%>").checked=false;
										<%  }
										    if(fhrBean.getAcetoneSmellInBreath()!=null && fhrBean.getAcetoneSmellInBreath()==1){ %>
												document.getElementById("acetone<%=m%>").checked=true;
										<%	}else{  %>
												document.getElementById("acetone<%=m%>").checked=false;
										<%  }
											if(fhrBean.getTachycardia()!=null && fhrBean.getTachycardia()==1){ %>
												document.getElementById("tachycardia<%=m%>").checked=true;
										<%	}else{  %>
												document.getElementById("tachycardia<%=m%>").checked=false;
										<%  }
											if(fhrBean.getHotVaginaOffensiveDischarge()!=null && fhrBean.getHotVaginaOffensiveDischarge()==1){ %>
												document.getElementById("hotvagina<%=m%>").checked=true;
										<%	}else{  %>
												document.getElementById("hotvagina<%=m%>").checked=false;
										<%  } %>
										document.getElementById("fhr_id<%=m%>").value	=	'<%=fhrBean.getFhrId()%>';
								<%		m++;	
									}
								}
							}
						}
					}  %>
			});
			
			function removeValidations() {
				$('#episodeid').removeClass('validate[required]');
				$('#fromDate').removeClass('validate[required]');
				$('#timepicker1').removeClass('validate[required]');
			}
			
			
		</script>	
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Maternity Stage-1 Details</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="matAbdominal.do" method="post">
					<table width="100%" id="prno">
						<tr align="left">
							<th height="27" colspan="2" align="left"></th>
						</tr>  
						<tr>
							<td width="50%" align="right">Patient ID<span class="mandatory"> *</span></td>
							<td>
								<% if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){	%>
										<input type="text"  id="patientId" name="patientId"  size="15" maxlength="15" class="input_field_medium validate[required]" readOnly="readOnly"/>
								<% }else { %>
										<input type="text"  id="patientId" name="patientId"  size="15" maxlength="15" class="input_field_medium validate[required]" readOnly="readOnly"/>
											<a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
													<img border="0" src="images/icon_sfs.gif" class="icon">
											</a>
											<input name="fetch" type="submit" id="fetch" value="Fetch details..." onclick="set('fetch');removeValidations();" style="display:none;"/>
								<%	}	%>		
							</td>
							<input type="hidden" name="dispatch" id="dispatch"/>
						</tr>  
						<input type="hidden" id="stage1Id"  name="stage1Id" />
						<input type="hidden" id="fhrid" size="11" name="fhrid" />
						<input type="hidden" id="abdexamid" size="11" name="abdexamid" />
						<input type="hidden" id="vagexamid" size="11" name="vagexamid" />
						<tr>
							<td width="50%" align="right">Episode ID<span class="mandatory">*</span></td>
							<td><input type="text" id="episodeid" size="15" maxlength="15"  name="episodeid" class="input_field_medium validate[required]" readOnly /></td>
						</tr> 
						<tr>
							<td align="right">Date <span class="mandatory">*</span></td>
							<td><input type="text"  id="fromDate" name="fromDate" size="11" maxlength="15" class="input_field_medium validate[required]" readOnly /></td>
						</tr>
						<tr>
							<td width="50%" align="right">Time <span class="mandatory">*</span></td>
							<td><input type="text"  id="timepicker1" name="timepicker1" class="input_field_medium validate[required]" size="15" maxlength="15" readOnly="readOnly" ONBLUR="validateDatePicker(this);" /> 
								<IMG src="images/timepicker2.gif" ALT="Pick a Time!" width="30" height="20" BORDER="0" STYLE="cursor:hand" ONCLICK="selectTime(this,document.getElementById('timepicker1'))">  
							</td>
						</tr>
					</table>
					<!--second table--> 
					<input type="hidden" name="tablelength" value=""/> 
					<input type="hidden" name="tablelength1" value="0"/> 
					<input type="hidden" name="tablelength2" value=""/> 
					<table width="100%">
						<tr width="100%" >
							<th>Abdominal Examination P / A	<input name="abdominal" id ="abdominal" type="checkbox" value="abdominal" onclick="enableFields1('save');"/></th>
							<th>Vaginal Examination P / V <input name="vaginal" type="checkbox" value="vaginal" id="vaginal" onclick="enableFieldsV('save');"/></th>
							<th>Foetal - FHR Details <input name="foetal" type="checkbox" value="foetal" id="foetal" onclick="enableFieldsF('save');"/></th>
						</tr> 
					</table>
					<table width="100%" id="abd" style="display:none">
						<tr>
							<td colspan="11" align="left"><fieldset class="step"><legend>Abdominal Examination P / A</legend></fieldset></td>
						</tr>
						<tr>
						<td>
						<table border="1" width="100%" id="tblSample">
							<tr  class="hder">
							  <td width="41">S.No</td>
							  <td width="103">Uterine Contraction Number(Per Minute) </td>
							  <td width="87">Uterine Contraction Duration(Per Minute)</td>
							  <td width="110">Umbilical / Lateral Grip </td>
							  <td width="91">Foetal Part Palpable </td>
							  <td width="205">Foetal Movement </td>
							  <td width="110">Obstetric Grip/Fundal Grip</td>
							  <td width="91" align="center" colspan="3"><table border="1" width="100%"><tr colspan="3" align="center"><td></td><td>Pelvic Grip</td></tr><tr colspan="3"><td align="left">Head</td><td align="left">Attitude</td><td align="right">Engaged</td></tr></table></td>
							<td width="23">Delete</td>
							</tr>
						</table>
						</td>
						</tr>
						<tr>
							<td>
								<table width="100%" id="addabdtable">
									<tr>
										<td align="right" colspan="6"><input name="btnAdd" type="button" id="btnAdd" onclick="addRowToGlTable();" value="Add Row" /></td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<table width="100%" id="vagdetails" style="display:none">
						<tr align="center">
							<td colspan="11" align="left"><fieldset class="step"><legend>Vaginal Examination P / V </legend></fieldset></td>
						</tr>
						<tr  width="100%">
						<td>
							<table border="1" width="100%" id="vagtblSample">
							   <tr  class="hder">
									  <td >S.No</td>
									  <td >Dilation Of Cervix (cm / hour)</td>
									  <td >Head Station</td>
									  <td >Degree of Effacement of Cervix</td>
									  <td >Status of Membrane </td>
									  <td >Colour Of Liquor  </td>
									  <td >Delete</td>
								</tr>
							</table>
						</td>
						</tr>
						<tr>
							<td>
								<table width="100%" id="addtable">
									<tr>
										<td align="right" colspan="6"><input name="btnAdd1" type="button" id="btnAdd1" onclick="addRowToVagTable();" value="Add Row" /></td>
									</tr>
								</table>   
							</td>
						</tr>
					</table>
					<table width="100%"  id="foetaldetails" style="display:none">
						<tr align="center">
							<td colspan="11" align="left"><fieldset class="step"><legend>Foetal - FHR Details</legend></fieldset></td>
						</tr>
						<tr>
							<td>
								<table border="1" width="100%" id="foetblSample">
									<tr  class="hder">
										<td width="41">S.No</td>
										<td width="103">FHR (beats / min)</td>
										<td width="187">Degree of Moulding</td>
										<td width="110">Caput Formation </td>
										<td width="191">Distress Evidence  </td>
										<td width="103">Foetal Movements</td>
										<td width="187">Meconium Stained Liquor</td>
										<td width="110">Foetal Heart Rate</td>
										<td width="191">Dry Tongue</td>
										<td width="110">Acetone Smell In Breath</td>
										<td width="191">Tachycardia</td>
										<td width="191">Hot Vagina With Offencive Discharge</td>
										<td width="23">Delete</td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td>
								<table width="100%" id="addfoetable">
									<tr>
										<td align="right" colspan="6"><input name="btnAdd2" type="button" id="btnAdd" onclick="addRowToFoeTable();" value="Add Row" /></td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<script>
					
					function refresh(){
						location.reload();
					}
					</script>
					<table width="100%">
						<tr>
							<th class="tblFooters" align="right" colSpan="5">
				<%			if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){ %>
								<input name="update" type="button" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
				<%			}else {	%>
								<input name="save" type="button" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
				<%			}  %>
				<input name="reset" id="reset"  type="button" value="Reset" onclick="refresh()" />
							&nbsp;</th>
						</tr>
					</table>
				</form>
			</div>
	    </div>
	</body>
	
</html>
