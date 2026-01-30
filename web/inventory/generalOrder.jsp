<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.text.DateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterStoreTbl"%>
<%@ page import="com.cgsl.neura.bean.StoreUserAssignTbl"%>
<% Utility util = Utility.getInstance(); %>

    <head>	
		<script>
			
		<%	TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);%>
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'General Order', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
			});
		
		function loadValues(){
				<%	Integer usernamee			=	0;	
					HttpSession userses		=	request.getSession(false);
					UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
					if(userr != null && userr.getMasterStoreTbl()!=null) {
						usernamee 			=	userr.getMasterStoreTbl().getStoreId();
					   
				}if(usernamee!= null) { %>	
					$("#fromStore").val('<%=usernamee%>');
					disableMenuItems();
			<%	}else{%>
			disableMenuItems2();
			<%}%>
			}
			function set(target){
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');
			}
		
			function GetValueFromChild(myValue){
				document.getElementById('patientId').value=myValue;
				document.getElementById('patientId').focus(); 
			}

			function PopupCenter(pageURL, title,w,h,criteria) {
				if(document.getElementById("fromStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'General Order', 
						message:  'Select From Store First', 
						timeout:   2000 
					});
				}else{
					var pageURL		=	""+pageURL+"?criteria="+criteria;
					var left 		= 	(screen.width/2)-(w/2)+85;
					var top 		= 	(screen.height/2)-(h/2)-32;
					var targetWin 	= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
					targetWin.focus();
				}	
			}
			
			function closeForm(){
				window.opener.location.reload();
				self.close();
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			var elIteration = 1;
			$('#add').live('click', function (event){
				if(document.getElementById("fromStore").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'General Order', 
						message:  'Please Select From Store', 
						timeout:   2000 
					});
					return false;
				}else if( (document.getElementById("tabName").value=="PatientConsumptions" && document.getElementById("consumptionPatId").value=='') || (document.getElementById("tabName").value=="Sale" && document.getElementById("patientId").value=='') ){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'General Order', 
						message:  'Please Select Patient', 
						timeout:   2000 
					});
					return false;
				}else if(document.getElementById("material").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'General Order', 
						message:  'Please Select Material', 
						timeout:   2000 
					});
				}else{
					if(document.getElementById("matTblLength").value != 0){
						var length = document.getElementById('matTblLength').value;
						var matid	=	document.getElementById("material").value;
						var i;
						for(i=1;i<=parseInt(length);i++){
							var materialId	=	document.getElementById('materialId'+i).value;
							if(matid==materialId){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Transfer Issue', 
									message:  'Record Already Exists', 
									timeout:   2000 
								});
								document.getElementById("material").value	=	"";
								document.getElementById('material').readOnly=false;
								return false;
							}
						}
					}
					 var barchItration = parseInt(document.getElementById('matTblLength').value) +1;
					var el = document.createElement('select');
					el.name = 'batchNo' + barchItration;
					el.id = 'batchNo' + barchItration;
					var objOption0 = document.createElement('option') ;
					objOption0.text="Select"; 
					objOption0.value="";
					el.options.add(objOption0);
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getBatchNoByMaterialId&id="+document.getElementById("material").value+"&toStoreId="+document.getElementById("fromStore").value,
						dataType:"json",
						
						success: function(data){
							if(data.Messages.length>0){
								$.each(data.Messages, function(i,small){
									$.each(small, function(property, cheif) {
										if(property=="drugsArray"){
											if(cheif.length){
												$.each(cheif, function(s,data){
													/*alert("--data.batchNo---"+data.batchNo);
													alert("--data.stock---"+data.stock);*/
													var objOption = document.createElement('option') ;
													objOption.text=data.batchNo+","+data.mfgDate+","+data.expDate+","+data.mrp+","+data.stock; 
													objOption.value=data.batchNo+","+data.mfgDate+","+data.expDate+","+data.mrp+","+data.stock+","+data.cgstPer+","+data.sgstPer+","+data.igstPer+","+data.cgstId+","+data.sgstId+","+data.igstId; 		
													el.options.add(objOption);
													/*getBatchByMaterialId(document.getElementById("material").value,document.getElementById("fromStore").value);
													var matTblLength = document.getElementById("matTblLength").value;
													alert("-matTblLength--"+matTblLength);
													document.getElementById("batchNo"+matTblLength).options.add(objOption);
													*/
													
													//var el5 = document.createElement('select');
													//el5.name = 'batchNo' + iteration;
													//el5.id = 'batchNo' + iteration;
													//el5.setAttribute('class','input_field_mdropdown validate[required]');
													
													//el.options.add(objOption0)
													//cell5.appendChild(el5);
													
													
													
												});	
												getBatchByMaterialId(document.getElementById("material").value,document.getElementById("fromStore").value,el);
											}else{
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Return Indent', 
													message:  'Material is Not There In This Store', 
													timeout:   2000 
												});
											}
										}       
										if(property=="status"){
											if(cheif!=null && cheif.length){
												$.each(cheif, function(s,data){
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Return Issue', 
														message:  'You Can not Issue Empty Stock Or Expired Stock',
														timeout:   3000 
													});
													document.getElementById("material").value	=	"";
													document.getElementById('material').readOnly=false;
													return false;
												});	
											}
										}
									});	
								});
							}else{
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Return Indent', 
									message:  'Material is Not There In This Store', 
									timeout:   2000 
								});
							}
						}
						
					});
				}
				document.getElementById("procedure").value=='';
				document.getElementById("procedureName").value=='';
				document.getElementById("material").value=='';
				document.getElementById("materialName").value=='';
			});
			function getBatchByMaterialId(materialId,fromStore,el){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForStoS&material="+materialId+"&store="+fromStore,
					dataType:"json",
					success: function(data){
						if(data.Messages.length>0){
							$.each(data.Messages, function(i,data){
								if(data.quant>0){
									addRowToMaterialTable1(data,el);
									resetServiceValues1();
									resetServiceValues2();
									//var matTblLength = document.getElementById("matTblLength").value;
									//getBatchByMaterialId(document.getElementById("materialName"+matTblLength).value,document.getElementById("fromStore").value,document.getElementById("matTblLength").value);
								}else{
									jQuery.blockUI( { 
									theme:     true, 
									title:    'Return Indent', 
									message:  'There is no stock for this Material', 
									timeout:   3000 
									});
								}
							});
						}else{
							//addRowToMaterialTableIfNoStock(document.getElementById("material").value,document.getElementById("materialD").value);
							//resetServiceValues();
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Return Indent', 
								message:  'Material is Not There In This Store', 
								timeout:   2000 
							});
						}
					}
				});
			}
			function calculateAmount(iteration,value){
				var st = value.split(",");
				//alert("===ite==="+iteration+"-----"+st[5]);
				if(st[5]!=null && st[5]!="" && st[5]!="undefined"){
					document.getElementById('cgstPer'+iteration).value=st[5];
				}else{
					document.getElementById('cgstPer'+iteration).value='';
				}
				if(st[6]!=null && st[6]!="" && st[6]!="undefined"){
					document.getElementById('sgstPer'+iteration).value=st[6];
				}else{
					document.getElementById('sgstPer'+iteration).value='';
				}
				if(st[7]!=null && st[7]!="" && st[7]!="undefined"){
					document.getElementById('igstPer'+iteration).value=st[7];
				}else{
					document.getElementById('igstPer'+iteration).value='';
				}
				//id
				if(st[8]!=null && st[8]!="" && st[8]!="undefined"){
					document.getElementById('cgstId'+iteration).value=st[8];
				}else{
					document.getElementById('cgstId'+iteration).value='';
				}
				if(st[9]!=null && st[9]!="" && st[9]!="undefined"){
					document.getElementById('sgstId'+iteration).value=st[9];
				}else{
					document.getElementById('sgstId'+iteration).value='';
				}
				if(st[10]!=null && st[10]!="" && st[10]!="undefined"){
					document.getElementById('igstId'+iteration).value=st[10];
				}else{
					document.getElementById('igstId'+iteration).value='';
				}
				if(document.getElementById('reqdQuant'+iteration).value!=""){
					gstRevCal(iteration,st[3]);
				}
				
				
				/* if(document.getElementById('reqdQuant'+iteration).value!=""){
					gstRevCal(iteration,st[3]);
				} */
				
				
			}
			function gstRevCal(iteration,mrp){
				//alert("gstrev");
				var rateWithOutGst =0.0;
				var mrpp=0.0;
				var gst =0.0;
				var tp = 100.0;
				var tot = 0.0;
				var finAmt =0.0;
				var cgstPer =document.getElementById('cgstPer'+iteration).value;
				var sgstPer = document.getElementById('sgstPer'+iteration).value;
				var igstPer = document.getElementById('igstPer'+iteration).value;
				var qty 	= document.getElementById('reqdQuant'+iteration).value;
				var cgst=0.0;
				var sgst=0.0;
				var igst=0.0;
				if(!isNaN(igstPer) && igstPer != null && igstPer != ''){
					igst = parseFloat(igstPer);
				}
				if(!isNaN(sgstPer) && sgstPer != null && sgstPer != ''){
					sgst = parseFloat(sgstPer);
				}
				if(!isNaN(cgstPer) && cgstPer != null && cgstPer != ''){
					cgst = parseFloat(cgstPer);
				}
				var  gst = 100+cgst+sgst+igst;
				if(mrp!=null && mrp !=""){
					 mrpp =  mrp;
					 rateWithOutGst  =	 (mrpp/gst)*tp;
					 tot = qty*rateWithOutGst
					 //finAmt = (tot/gst)*100;
					
				}
				document.getElementById('rate'+iteration).value=rateWithOutGst;
				document.getElementById('cgstAmt'+iteration).value	=	(((tot)*document.getElementById('cgstPer'+iteration).value)/100).toFixed(2);
				document.getElementById('sgstAmt'+iteration).value	=	(((tot)*document.getElementById('sgstPer'+iteration).value)/100).toFixed(2);
				document.getElementById('igstAmt'+iteration).value	=	(((tot)*document.getElementById('igstPer'+iteration).value)/100).toFixed(2);
			}
			
			function addRowToMaterialTable1(data,el){
				var tbl 		=	document.getElementById('materialTbl');
				var iteration	=	tbl.rows.length;	
				var row 		= 	tbl.insertRow(iteration);
				var cell0 		= 	row.insertCell(0);
				var el0			=	document.createElement("div");
				el0.id			=	"dprocedureName"+iteration;
				el0.name		=	"dprocedureName"+iteration;
				var textNode 	= 	document.createTextNode(document.getElementById("procedureName").value);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				var el00h 		= 	document.createElement('input');
				el00h.type		=	"hidden";
				el00h.id		=	"procedureId"+ iteration;
				el00h.name		=	"procedureId"+ iteration;
				el00h.value		=	document.getElementById("procedure").value;
				cell0.appendChild(el00h);
				var el0h 		= 	document.createElement('input');
				el0h.type		=	"hidden";
				el0h.id			=	"procedureName"+ iteration;
				el0h.name		=	"procedureName"+ iteration;
				el0h.value		=	document.getElementById("procedureName").value;
				cell0.appendChild(el0h);
				
				var cell1 		= 	row.insertCell(1);
				var el1			=	document.createElement("div");
				el1.id			=	"dmaterialId"+iteration;
				el1.name		=	"dmaterialId"+iteration;
				var textNode 	= 	document.createTextNode(data.matId);
				el1.appendChild(textNode);
				var el1h 		= 	document.createElement('input');
				el1h.type		=	"hidden";
				el1h.id			=	"materialId"+ iteration;
				el1h.name		=	"materialId"+ iteration;
				el1h.value		=	(data.matId);
				var el12 		= 	document.createElement('input');
				el12.type		=	"hidden";
				el12.id			=	"rate"+ iteration;
				el12.name		=	"rate"+ iteration;
				//el12.value		=	(data.matId);
				cell1.appendChild(el12);
				cell1.appendChild(el1h);
				cell1.appendChild(el1h);
				cell1.appendChild(el1);
				
				var cell2 		= 	row.insertCell(2);
				var el2			=	document.createElement("div");
				el2.id			=	"dmaterialDesc"+iteration;
				el2.name		=	"dmaterialDesc"+iteration;
				var textNode	= 	document.createTextNode(document.getElementById("materialName").value);
				el2.appendChild(textNode);
				var el2h 		=	 document.createElement('input');
				el2h.type		=	"hidden";
				el2h.id			=	"materialDesc"+ iteration;
				el2h.name		=	"materialDesc"+ iteration;
				el2h.value		=	document.getElementById("materialName").value;
				cell2.appendChild(el2h);
				cell2.appendChild(el2);
				
				var cell3 		= 	row.insertCell(3);
				var el3			=	document.createElement("div");
				el3.id			=	"dUOM"+iteration;
				el3.name		=	"dUOM"+iteration;
				var textNode 	= 	document.createTextNode(data.uom);
				el3.appendChild(textNode);
				var el3h 		= 	document.createElement('input');
				el3h.type		=	"hidden";
				el3h.id			=	"UOM"+ iteration;
				el3h.name		=	"UOM"+ iteration;
				el3h.value		=	(data.uom);
				cell3.appendChild(el3h);
				
				var el6 		= 	document.createElement('input');
				el6.type		=	"hidden";
				el6.id			=	"matPlant"+ iteration;
				el6.name		=	"matPlant"+ iteration;
				el6.value		=	data.plant;
				cell3.appendChild(el6);
				
				var el7 		= 	document.createElement('input');
				el7.type		=	"hidden";
				el7.id			=	"matStore"+ iteration;
				el7.name		=	"matStore"+ iteration;
				el7.value		=	data.store;
				cell3.appendChild(el7);
				cell3.appendChild(el3);
				
				var cell4 		= 	row.insertCell(4);
				el.onchange	=	function(){calculateAmount(iteration,this.value)};
				/*var el4			=	document.createElement("div");
				el4.id			=	"dbatch"+iteration;
				el4.name		=	"dbatch"+iteration;
				var textNode 	= 	document.createTextNode(data.batchNo);
				el4.appendChild(textNode);
				var el4h 		= 	document.createElement('input');
				el4h.type		=	"hidden";
				el4h.id			=	"batch"+ iteration;
				el4h.name		=	"batch"+ iteration;
				el4h.value		=	(data.batchNo);
				cell4.appendChild(el4h);*/
				cell4.appendChild(el);
				
				/*var cell5 		= 	row.insertCell(5);
				var el5			= 	document.createElement('div');
				el5.name		= 	'dquantOnHand' + iteration;
				el5.id 			= 	'dquantOnHand' + iteration;
				el5.setAttribute("align","center");
				var textNode	= 	document.createTextNode(data.quant);
				el5.appendChild(textNode);
				cell5.appendChild(el5);
				
				//hidden
				var el5h 		= 	document.createElement('input');
				el5h.type		=	"hidden";
				el5h.id			=	"quantOnHand"+ iteration;
				el5h.name		=	"quantOnHand"+ iteration;
				el5h.value		=	(data.quant);
				cell5.appendChild(el5h);
				
				var el6 		= 	document.createElement('input');
				el6.type		=	"hidden";
				el6.id			=	"matPlant"+ iteration;
				el6.name		=	"matPlant"+ iteration;
				el6.value		=	data.plant;
				cell5.appendChild(el6);
				
				var el7 		= 	document.createElement('input');
				el7.type		=	"hidden";
				el7.id			=	"matStore"+ iteration;
				el7.name		=	"matStore"+ iteration;
				el7.value		=	data.store;
				cell5.appendChild(el7);*/
							
				/*var cell6 		= 	row.insertCell(6);
				var el9			=	document.createElement("div");
				el9.id			=	"dmrp"+iteration;
				el9.name		=	"dmrp"+iteration;
				var textNode 	= 	document.createTextNode(data.mrp);
				el9.appendChild(textNode);
				var el9h		= 	document.createElement('input');
				el9h.type		=	"hidden";
				el9h.id			=	"mrp"+ iteration;
				el9h.name		=	"mrp"+ iteration;
				el9h.value		=	(data.mrp);
				cell6.appendChild(el9h);
				cell6.appendChild(el9);
				
				var cell7 		= 	row.insertCell(7);
				var el10		=	document.createElement("div");
				el10.id			=	"dmfgDate"+iteration;
				el10.name		=	"dmfgDate"+iteration;
				var textNode 	= 	document.createTextNode(data.mfgDate);
				el10.appendChild(textNode);
				var el17h 		= 	document.createElement('input');
				el17h.type		=	"hidden";
				el17h.id		=	"mfgDate"+ iteration;
				el17h.name		=	"mfgDate"+ iteration;
				el17h.value		=	(data.mfgDate);
				cell7.appendChild(el17h);
				cell7.appendChild(el10);
				
				var cell9 		= 	row.insertCell(8);
				var el11		=	document.createElement("div");
				el11.id			=	"dexpDate"+iteration;
				el11.name		=	"dexpDate"+iteration;
				var textNode 	= 	document.createTextNode(data.expDate);
				el11.appendChild(textNode);
				var el18h 		= 	document.createElement('input');
				el18h.type		=	"hidden";
				el18h.id		=	"expDate"+ iteration;
				el18h.name		=	"expDate"+ iteration;
				el18h.value		=	(data.expDate);
				cell9.appendChild(el18h);
				cell9.appendChild(el11);*/
				
				var cell10 		= 	row.insertCell(5);
				var el12		=	document.createElement("input");
				el12.type 		= 	'text';
				el12.id			=	"reqdQuant"+iteration;
				el12.name		=	"reqdQuant"+iteration;
				el12.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
				el12.setAttribute('maxlength','3');
				el12.onblur = function(){checkQty(iteration)};
				el12.value		=	"";
				cell10.appendChild(el12);
				
				var cell8 		= 	row.insertCell(6);
				var el8 		= 	document.createElement('img');
				el8.id 			= 	iteration;
				el8.name 		= 	'del'+iteration;
				el8.src			=	"images/delete.png";
				el8.onclick 	= 	function(event){deleteRecordFromMaterialTable(event.target.id)};
				cell8.appendChild(el8);
				elIteration = elIteration+1;
				//cgst 
				var cell7 		= 	row.insertCell(7);
/* 				var el30		=	document.createElement("div");
				el30.id			=	"cgsth"+iteration;
				el30.name		=	"cgsth"+iteration;
				var textNode 	= 	document.createTextNode('');
				el30.appendChild(textNode);  */
				var el30h 		= 	document.createElement('input');
				el30h.type		=	"hidden";
				el30h.id		=	"cgstId"+ iteration;
				el30h.name		=	"cgstId"+ iteration;
				//el30h.value		=	(data.cgstId);
				var el30v 		= 	document.createElement('input');
				el30v.type		=	"hidden";
				el30v.id		=	"cgstAmt"+ iteration;
				el30v.name		=	"cgstAmt"+ iteration;
				//el30h.value		=	(data.cgstId);
				var el30hh 		= 	document.createElement('input');
				el30hh.type		=	'text';
				el30hh.id		=	"cgstPer"+ iteration;
				el30hh.name		=	"cgstPer"+ iteration;
				el30hh.style.width=	'100%';
				el30hh.readOnly=true;
				el30hh.style.display=	'none';
				//el30hh.value	=	(data.cgstPer);
				//cell7.appendChild(el30);
				cell7.appendChild(el30hh);
				cell7.appendChild(el30h);
				cell7.appendChild(el30v);
				
				//sgst
				var cell8 		= 	row.insertCell(8);
				/* var el31		=	document.createElement("div");
				el31.id			=	"sgsth"+iteration;
				el31.name		=	"sgsth"+iteration;
				var textNode 	= 	document.createTextNode('');
				el31.appendChild(textNode);  */
				var el31h 		= 	document.createElement('input');
				el31h.type		=	"hidden";
				el31h.id		=	"sgstId"+ iteration;
				el31h.name		=	"sgstId"+ iteration;
				//el31h.value		=	(data.sgstId);
				var el31v 		= 	document.createElement('input');
				el31v.type		=	"hidden";
				el31v.id		=	"sgstAmt"+ iteration;
				el31v.name		=	"sgstAmt"+ iteration;
				//el30h.value		=	(data.cgstId);
				var el31hh 		= 	document.createElement('input');
				el31hh.type		=	'text';
				el31hh.id		=	"sgstPer"+ iteration;
				el31hh.name		=	"sgstPer"+ iteration;
				el31hh.style.width=	'100%';
				el31hh.readOnly=true;
				el31hh.style.display=	'none';
				//el31hh.value	=	(data.cgstPer);
				//cell8.appendChild(el31);
				cell8.appendChild(el31h);
				cell8.appendChild(el31hh);
				cell8.appendChild(el31v);
				
				//igst
				var cell9 		= 	row.insertCell(9);
				/* var el32		=	document.createElement("div");
				el32.id			=	"igsth"+iteration;
				el32.name		=	"igsth"+iteration;
				var textNode 	= 	document.createTextNode('');
				el32.appendChild(textNode);  */
				var el32h 		= 	document.createElement('input');
				el32h.type		=	"hidden";
				el32h.id		=	"igstId"+ iteration;
				el32h.name		=	"igstId"+ iteration;
				//el32h.value		=	(data.igstId);
				var el32v 		= 	document.createElement('input');
				el32v.type		=	"hidden";
				el32v.id		=	"igstAmt"+ iteration;
				el32v.name		=	"igstAmt"+ iteration;
				//el30h.value		=	(data.cgstId);
				var el32hh 		= 	document.createElement('input');
				el32hh.type		=	'text';
				el32hh.id		=	"igstPer"+ iteration;
				el32hh.name		=	"igstPer"+ iteration;
				//el32hh.maxLength  =    4;
				el32hh.readOnly=true;
				el32hh.style.width=	'100%';
				el32hh.style.display=	'none';
				//el32hh.value	=	(data.igstPer);
				//cell9.appendChild(el32);
				cell9.appendChild(el32hh);
				cell9.appendChild(el32h);
				cell9.appendChild(el32v);
				
				document.getElementById("matTblLength").value=iteration;	
			}
			
			function checkQty(i){
				
				//document.getElementById("reqdQuant"+i).setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
				//var quant	=	document.getElementById("quantOnHand"+i).value;	
				//alert(document.getElementById("batchNo"+i).value);
				var quant		=	document.getElementById("batchNo"+i).value;
				var values			=	quant.split(",");
				var reqQuant=	document.getElementById("reqdQuant"+i).value;
				if(parseInt(reqQuant)>parseInt(values[4])){
					if(document.getElementById("tabName").value=="Sale"){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'General Order', 
							message:  'Sold Quantity should be less than or  equal to   Quantity In Hand ', 
							timeout:   2000 
						});
					
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'General Order', 
							message:  'Consumption Quantity should be less than or  equal to   Quantity In Hand ', 
							timeout:   2000 
						});
					
					}
					document.getElementById("reqdQuant"+i).value="";
					return false;
				}else if((document.getElementById("reqdQuant"+i).value == "") || reqQuant	==	0){
						if(document.getElementById("tabName").value=="Sale"){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'General Order', 
								message:  'Sold Quantity should not be zero or empty ', 
								timeout:   2000 
							});
						}else{
							jQuery.blockUI( { 
							theme:     true, 
							title:    'General Order', 
							message:  'Consumption Quantity should not be zero or empty ', 
							timeout:   2000 
							});
						}
						document.getElementById("reqdQuant"+i).value="";
				}
					if(document.getElementById('batchNo'+i).value!=""){
						gstRevCal(i,values[3]);
				}
			}
			
			
		
			
			
			function deleteRecordFromMaterialTable(event) {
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
								var tbl 		= 	document.getElementById('materialTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("materialTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('dprocedureName' + i).id			=	'dprocedureName' + j;
											document.getElementById('dprocedureName' + j).name			=	'dprocedureName' + j;
											document.getElementById('procedureName' + i).id				=	'procedureName' + j;
											document.getElementById('procedureName' + j).name			=	'procedureName' + j;
											document.getElementById('procedureId' + i).id				=	'procedureId' + j;
											document.getElementById('procedureId' + j).name				=	'procedureId' + j;
											
											document.getElementById('dmaterialId' + i).id				=	'dmaterialId' + j;
											document.getElementById('dmaterialId' + j).name				=	'dmaterialId' + j;
											document.getElementById('materialId' + i).id				=	'materialId' + j;
											document.getElementById('materialId' + j).name				=	'materialId' + j;
											
											document.getElementById('dmaterialDesc' + i).id				=	'dmaterialDesc' + j;
											document.getElementById('dmaterialDesc' + j).name			=	'dmaterialDesc' + j;
											document.getElementById('materialDesc' + i).id				=	'materialDesc' + j;
											document.getElementById('materialDesc' + j).name			=	'materialDesc' + j;
											
											document.getElementById('dUOM' + i).id						=	'dUOM' + j;
											document.getElementById('dUOM' + j).name					=	'dUOM' + j;
											document.getElementById('UOM' + i).id						=	'UOM' + j;
											document.getElementById('UOM' + j).name						=	'UOM' + j;
											
											document.getElementById('batchNo' + i).id						=	'batchNo' + j;
											document.getElementById('batchNo' + j).name					=	'batchNo' + j;
											
												
											
										/* 	document.getElementById('dbatch' + i).id					=	'dbatch' + j;
											document.getElementById('dbatch' + j).name					=	'dbatch' + j;
											document.getElementById('batch' + i).id						=	'batch' + j;
											document.getElementById('batch' + j).name					=	'batch' + j; 
											
											document.getElementById('dquantOnHand' + i).id				=	'dquantOnHand' + j;
											document.getElementById('dquantOnHand' + j).name			=	'dquantOnHand' + j;
											document.getElementById('matPlant' + i).id					=	'matPlant' + j;
											document.getElementById('matPlant' + j).name				=	'matPlant' + j;
											document.getElementById('quantOnHand' + i).id				=	'quantOnHand' + j;
											document.getElementById('quantOnHand' + j).name				=	'quantOnHand' + j;
											
											document.getElementById('dmrp' + i).id						=	'dmrp' + j;
											document.getElementById('dmrp' + j).name					=	'dmrp' + j;
											document.getElementById('mrp' + i).id						=	'mrp' + j;
											document.getElementById('mrp' + j).name						=	'mrp' + j;
											
											document.getElementById('dexpDate' + i).id					=	'dexpDate' + j;
											document.getElementById('dexpDate' + j).name				=	'dexpDate' + j;
											document.getElementById('expDate' + i).id					=	'expDate' + j;
											document.getElementById('expDate' + j).name					=	'expDate' + j;
											
											document.getElementById('dmfgDate' + i).id					=	'dmfgDate' + j;
											document.getElementById('dmfgDate' + j).name				=	'dmfgDate' + j;
											document.getElementById('mfgDate' + i).id					=	'mfgDate' + j;
											document.getElementById('mfgDate' + j).name					=	'mfgDate' + j;*/
											
											document.getElementById('reqdQuant' + i).id					=	'reqdQuant' + j;
											document.getElementById('reqdQuant' + j).name				=	'reqdQuant' + j;
											
											document.getElementById(i).id								=	j;
											document.getElementById(j).name								=	'del' + j;
											document.getElementById(j).onclick							=	function(event){deleteRecordFromMaterialTable(event.target.id)};
										}(i));
									}
									document.getElementById('matTblLength').value						=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('matTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromMaterialTable(event.target.id)};
							}
						}
					});
			}
			
			function checkTableLength(){
				$('#procedure').removeClass("validate[required]");
				var flag = $("#saveForm").validationEngine('validate');
				if(flag){
					var len	=	document.getElementById('matTblLength').value;
					for(var i=1;i<=parseInt(len);i++){
						//var quant	=	document.getElementById("quantOnHand"+i).value;
						var quant		=	document.getElementById("batchNo"+i).value;
						var values			=	quant.split(",");
						var reqQuant=	document.getElementById("reqdQuant"+i).value;
						if(parseInt(reqQuant)>parseInt(values[4])){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'General Order', 
								message:  'Required Quantity should be less than Total Quantity ', 
								timeout:   2000 
							});
							document.getElementById("reqdQuant"+i).value="";
							return false;
						}
					}
					if(document.getElementById('matTblLength').value==0){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'General Order', 
							message:  'Please Add a Material', 
							timeout:   2000 
						});
						return false;
					}else{
						$('<div></div>').appendTo('body')
						.html('<div><h6><br> Are You Sure You Want To Order?</h6></div>')
						.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								No: function () {
									$(this).dialog("close");
								},
								Yes: function () {
									//set('createGeneralOrder');
									createGeneralOrder();
									$(this).remove();
								}
							},
							close: function (event, ui) {
								$(this).remove();
							}
						});
					}
				}
				
			}
			
			function createGeneralOrder(){
				document.getElementById("save").disabled = true;
				var flag = $("#saveForm").validationEngine('validate');
				if(flag){
					var jqxhr = $.post("generalOrder.do?dispatch=createGeneralOrder&tabName="+document.getElementById("tabName").value,$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
									.done(function(responseText) { 
										var temp	=	responseText.split("&");
										
										jQuery.blockUI( { 
											theme:     true, 
											title:    'General Order', 
											message:  "Save Succesfully with OrderId :"+responseText, 
											timeout:   2000 
										});
										if(temp[0]=="Failed To Issue Stock"){
											alert("Failed To Issue Stock");
										}else if(temp[0]=="Message in Failure"){
											alert(temp[1]);
										}else{
											alert(temp[0]);
											//$('#materialTbl').empty();
											//$("#matTblLength").val("");
											//$('#saveForm')[0].reset();
											document.getElementById("fromStoreClearButton").click();
										}
										document.getElementById("save").disabled = false;
									}) 
				
				}

			}
			function resetServiceValues(){
				document.getElementById("patientId").value				=	'';
				document.getElementById("patientId").readOnly			=	false;
				document.getElementById("episodeId").value				=	'';
				document.getElementById("consumptionEpisodeId").value	=	'';
				document.getElementById("consumptionPatId").value		=	'';
				document.getElementById("consumptionPatId").readOnly	=	false;
			}
			function resetServiceValues1(){
				document.getElementById("procedure").value				=	'';
				document.getElementById("procedureName").value			=	'';
				document.getElementById("procedure").readOnly			=	false;
			}
			function resetServiceValues2(){
				document.getElementById("material").value				=	'';
				document.getElementById("materialName").value			=	'';
				document.getElementById("material").readOnly			=	false;
			}
			
			function disableMenuItems(){
				if(document.getElementById("fromStore").value!=''){
					$("#fromStore option[value='"+document.getElementById("fromStore").value+"']").attr("selected","selected");
					$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
					<%
					
		HttpSession userses2		=	request.getSession(false);
		UserProfilesTbl userr2	=	(UserProfilesTbl)userses2.getAttribute("LoginDetails");
					ArrayList adda=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",userr2.getUserId().toString()); 
					if(adda!=null && adda.size()>0){
						
						Iterator it = adda.iterator();
						while(it.hasNext()){
							StoreUserAssignTbl test = (StoreUserAssignTbl)it.next();%>
							
							$("#fromStore option[value='"+<%=test.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
				}
			}
			function disableMenuItems2(){
				$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				<%
					
		HttpSession userses4		=	request.getSession(false);
		UserProfilesTbl userr4	=	(UserProfilesTbl)userses4.getAttribute("LoginDetails");
					ArrayList adda1=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",userr4.getUserId().toString()); 
					if(adda1!=null && adda1.size()>0){
						
						Iterator it1 = adda1.iterator();
						while(it1.hasNext()){
							StoreUserAssignTbl test1 = (StoreUserAssignTbl)it1.next();%>
							
							$("#fromStore option[value='"+<%=test1.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
			}
			function refreshPage(){
				window.location.reload();
			}
			
			/*$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatient",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						var jqxhr = $.post("generalOrder.do?dispatch=checkMedicalDischargeStatus", {type: "data", patientId:ui.item.id,success: function (data){} })
						.done(function(responseText) { 
							if(responseText == "success") {
								$(" #patientId ").val( ui.item.id );
								document.getElementById("patientId").readOnly=true;
							} else{
								$("#patientId ").val('');
								$("#fromStore ").val('');
								jQuery.blockUI( { 
									theme:     true, 
									title:    'General Order', 
									message:  'Medical Discharge has been done so you cannot order for this patient', 
									timeout:   3000 
								});
							}
						})
						
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});*/
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					//source: "ajaxAction.do?dispatch=searchOpenEpisode",
					source: "ajaxAction.do?dispatch=searchOpenEpisodeForGeneralOrder",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						$(" #episodeId ").val( ui.item.episode );
						document.getElementById("patientId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("episodeId").value='';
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
						this.value = previousValue;
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-"+ item.episode +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#procedure" ).autocomplete({
					//alert('in');
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchIndentGeneralOrderProcedures",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #procedure ").val( ui.item.id );
						$(" #procedureName ").val( ui.item.name );
						document.getElementById("procedure").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("procedure").value='';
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
					.append( "<a>" + item.id + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#material" ).autocomplete({
					//alert('in');
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchIndentGeneralOrderMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #material ").val( ui.item.id );
						$(" #materialName ").val( ui.item.name );
						document.getElementById("material").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("material").value='';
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
					.append( "<a>" + item.id + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#consumptionPatId" ).autocomplete({
					minLength: 3,
					//source: "ajaxAction.do?dispatch=searchPatientWithIPDTypeOpenEncounters",
					//source: "ajaxAction.do?dispatch=searchOpenEpisode",
					source: "ajaxAction.do?dispatch=searchOpenEpisodeForGeneralOrder",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #consumptionPatId").val( ui.item.id );
						$(" #consumptionEpisodeId").val( ui.item.episode );
						document.getElementById("consumptionPatId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("consumptionPatId").value='';
							document.getElementById("consumptionEpisodeId").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-"+ item.episode +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			function hidePatient(val){
				if(val=='Sale'){
					document.getElementById("patId").style.display 			= 		"table-row";
					document.getElementById("conspatId").style.display 		= 		"none";
					document.getElementById("procId").style					=		"table-row";
					document.getElementById("sQty").style.display			=		"table-cell";
					document.getElementById("cQty").style.display 			= 		"none";
					document.getElementById("consumptionPatId").value		=		"";
					document.getElementById("consumptionEpisodeId").value	=		"";
					document.getElementById("patientId").value				=		"";
					document.getElementById("episodeId").value				=		"";
					document.getElementById("consumptionPatId").readOnly	=		false;
					document.getElementById("tabName").value				=		"Sale";
				}else if(val=='Consumption'){
					document.getElementById("patId").style.display 			= 		"none";
					document.getElementById("conspatId").style.display 		= 		"table-row";
					document.getElementById("procId").style					=		"table-row";
					document.getElementById("sQty").style.display			=		"none";
					document.getElementById("cQty").style.display 			= 		"table-cell";
					document.getElementById("consumptionPatId").value		=		"";
					document.getElementById("consumptionEpisodeId").value	=		"";
					document.getElementById("patientId").value				=		"";
					document.getElementById("episodeId").value				=		"";
					document.getElementById("consumptionPatId").readOnly	=		false;
					document.getElementById("tabName").value				=		"PatientConsumptions";	
				}else{
					document.getElementById("patId").style					=		"display:none";
					document.getElementById("conspatId").style				=		"display:none";
					document.getElementById("procId").style					=		"display:none";
					document.getElementById("sQty").style.display			=		"none";
					document.getElementById("cQty").style.display 			= 		"table-cell";
					document.getElementById("consumptionPatId").value		=		"";
					document.getElementById("consumptionEpisodeId").value	=		"";
					document.getElementById("patientId").value				=		"";
					document.getElementById("episodeId").value				=		"";
					document.getElementById("consumptionPatId").readOnly	=		false;
					document.getElementById("tabName").value				=		"DepartmentalConsumptions";
				}
			}
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
			});	
			 window.onload = function(){
				 var remarks = document.getElementById("ordRemarks");
				  remarks.onkeyup = function(evt){
					 enterEventHandler(evt);
				 };
			 };
			 
			 function enterEventHandler(evt){
				 evt = evt ||nwindow.event;
					 if(evt.keyCode == 13){
						 evt.preventDefault();
						 const textArea1 = evt.target;
						 const start = textArea1.selectionStart;
						 const end = textArea1.selectionEnd;
						 const text = textArea1.value;
						 textArea1.value = text.substring(0, start)+ "\n" + text.substring(end);
						 textArea1.selectionStart = textArea1.selectionEnd = start +1;
					 }
			 }
		</script>
	</head>
	<body>
		<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>General Order</h3>    
			</div>
			<form name="saveForm"  id="saveForm" action="generalOrder.do" method="post"> 
				<table width="100%" border="0">
					<tr>
						<td width="15%" align="right"id="sale">
							<input name="condition" type="radio" id="condition1" value="Sale" onchange="hidePatient(this.value)" checked="true"/>Sale
						</td>
						<td width="5%" align="center" id="pc">
							<input name="condition" type="radio" id="condition2" value="Consumption" onchange="hidePatient(this.value)"/>Patient Consumption
						</td>
						<td width="15%" align="left"id="dc">
							<input name="condition" type="radio" id="condition3" value="Consumption1" onchange="hidePatient(this.value)"/>Departmental Consumption
						</td>
					</tr>
				</table>
				<table width="100%" border="0">
					<tr>
					<td width="50%" align="right"> From Store <span class="mandatory">*</span></td>
						<td>
							<select name="fromStore" id="fromStore" class="input_field_mdropdown">
									<option value="">Select</option>
								 <% try {	    
												Hashtable ht		= 	util.getStoreList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												int locId1 = 	0;
                                                int storeId			=	0;
												String desc			=	"";
												 if(userr.getMasterLocationTbl() != null) {
											locId1			=	userr.getMasterLocationTbl().getLocationId();
											ht			=	util.getStroesByLocation(locId1);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}   
										
												if(listOfIds != null){for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
                                         ht.clear();
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
							</select>
							 <a href="savegeneralOrder.do" id='fromStoreClearButton'></a>
						</td>
						</tr>
						<tr style="display:none"><td width="50%" align="right"> Bill Display From Store <span class="mandatory">*</span></td>
						<td>
							<select name="fromStore1" id="fromStore1" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
								<% 	try{
										Hashtable ht= util.getFromStore();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>
								<%  	} 
									}catch(Exception ex){ex.printStackTrace();} %>
							</select>
							 <a href="savegeneralOrder.do" id='fromStoreClearButton'></a>
						</td></tr>
						
						

					<tr id="patId">
						<td width="50%" align="right">Patient Id <span class="mandatory">*</span></td>
						<td>
							<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" />
							<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
						</td>
					</tr>

					<tr id="conspatId" style="display:none;">
						<td width="50%" align="right">Patient Id <span class="mandatory">*</span></td>
						<td>
							<input type="text" id="consumptionPatId" name="consumptionPatId" class="input_field_medium validate[required]" />
							<input type="button" id="consumptionPatClear" name="consumptionPatClear" value="Clear" onclick="resetServiceValues()"/>
						</td>
					</tr>
					<tr id="procId">
						<td width="50%" align="right">Procedures</td>
						<td>
							<input type="text" id="procedure" name="procedure" class="input_field_medium validate[required]" value=""/>
							<input type="hidden" name="procedureName" id="procedureName"/>
							<input type="button" id="procClear" name="Clear" value="Clear" onclick="resetServiceValues1()"/>
						</td>
					</tr>
					<tr id="matId">
						<td width="50%" align="right">Materials <span class="mandatory">*</span></td>
						<td>
							<input type="text" id="material" name="material" class="input_field_medium validate[]" value=""/>
							<input type="hidden" name="materialName" id="materialName"/>
							<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues2()"/>
							<input type="button" id="add" name="add" value="Add"/>
						</td>
						<!--  <td width="25%" align="center">
							
						</td> -->
					</tr>
					<tr id="remarks">
						<td width="50%" align="right">Remarks</td>
						<td colspan="3"><textarea id="ordRemarks" name="ordRemarks" rows="3" cols="30" class="input_field_medium validate[maxSize[40]]"  ></textarea></td>
					</tr>
				</table>
				<table width="100%">
					<tr>
						<td colspan="2">
							<table id="materialTbl" width="100%">
								<thead>
									<tr class="hder" >
										<th>Procedure</th>
										<th>Material ID</th>
										<th>Description</th>
										<th>UOM</th>
										<th>Batch No.,Mfg. Date,Exp. Date,MRP,Stock</th>
									<!--	<th>Quantity On Hand</th>
										<th>MRP</th>
										<th>Mfg. Date</th>
										<th>Exp. Date</th>-->
										<th id="sQty">Sold Quantity</th>
										<th id="cQty" style="display:none">Consumed Quantity</th>
										<th>Delete</th>
										<th style="display:none">CGST(%)</th>
										<th style="display:none">SGST(%)</th>
										<th style="display:none">IGST(%)</th>
									</tr>
								</thead>
								<input name="matTblLength" id="matTblLength" type="hidden" value="0" />
							</table>
						</td>
					</tr>	
				</table>
			    <table width="100%">
					<tr>
						<th class="tblFooters" align="right"  colSpan="5"> 
					   <%	if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("close")){ %>
									<input name="close" type="button" value="Close" id="close" onclick="closeForm()"/>
							<%	}
							} else{	%>
								<input name="save" type="button" id="save" value="Save" onclick="checkTableLength();"/>
							 <%  }  %>
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="storeId" id="storeId" />	
							<input type="hidden" name="tabName" id="tabName" value="Sale"/>	
							<input type="hidden" name="episodeId" id="episodeId" value=""/>
							<input type="hidden" name="consumptionEpisodeId" id="consumptionEpisodeId" value=""/>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
						</th>
					</tr>
				</table>
			</form>
		</div>
		</div>
	</body>
</html>
ss