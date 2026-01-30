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
<%@ page import="com.cgsl.neura.bean.DrugsVo"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialTransferItemTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialTransferHeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<% Utility util = Utility.getInstance(); 
	MaterialTransferItemTbl issueBean	= null;
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<MaterialTransferItemTbl> itemBean1 = new ArrayList<MaterialTransferItemTbl>();
	
	ArrayList<DrugsVo> itemsList = new ArrayList<DrugsVo>();
	 TokenProcessor tp		=	TokenProcessor.getInstance();
	 tp.saveToken(request);
							%>
<jsp:useBean id="issueItemBean" class="com.cgsl.neura.bean.MaterialTransferItemTbl" scope="page" />

    <head>	
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Transfer Indent', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
			});
		
			<%if(request.getAttribute("indentIssueId")!=null && !request.getAttribute("indentIssueId").equals("")){
				String recId	=	request.getAttribute("indentIssueId").toString();%>
				printFile('<%=recId%>');
			<%}%>
			
			function printFile(receiptId){
				wind = window.open("Prints/GoodsIssueOrder"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			} 
			//added by balu 08-09-2020
			//*start
			function PopupCenter(pageURL, title,w,h,criteria,materialDesc) {
				var pageURL		=	""+pageURL+"&criteria="+criteria+"&materialDesc="+materialDesc;
				var left 		= 	(screen.width/2)-(w/2)+85;
				var top 		= 	(screen.height/2)-(h/2)-32;
				var targetWin 	= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			
			// added by balu
			
			function updatePharmacyRowsFromPopup(v1,v2,v3,v4,v5,v6,iteration,prvMatId){
				document.getElementById('materialID'+iteration).value=v1;
				document.getElementById('materialDesc'+iteration).value=v2;
				document.getElementById('batchNo'+iteration).value = v3+","+v4+","+v5+","+v6;
				var qtyOnHand = v5;
				var orderQty =  document.getElementById('Quantity'+iteration).value;
				var pendingQty = document.getElementById('PendingIssueQuantity'+iteration).value;
				var tbl = document.getElementById('materialTbl');
				var lastRow = tbl.rows.length-1;
				
				if(parseFloat(orderQty) <= parseFloat(qtyOnHand)){
					document.getElementById('issueQuantity'+iteration).value = orderQty;
				    document.getElementById('PendingIssueQuantity'+iteration).value = 0; 
					//alert(iteration);
					for(let i=1;i<=lastRow;i++){
						if(i!=iteration && prvMatId==document.getElementById('materialID'+i).value){
							document.getElementById('issueQuantity'+i).value = 0;
							document.getElementById('PendingIssueQuantity'+i).value = 0; 
						}
						
					}
				}else if(parseFloat(pendingQty) <= parseFloat(qtyOnHand)){
					document.getElementById('issueQuantity'+iteration).value = document.getElementById('PendingIssueQuantity'+iteration).value;
				    document.getElementById('PendingIssueQuantity'+iteration).value = document.getElementById('PendingIssueQuantity'+iteration).value - document.getElementById('issueQuantity'+iteration).value; 
				}else{
					document.getElementById('issueQuantity'+iteration).value = qtyOnHand;
					pendingQty = pendingQty - qtyOnHand;
					document.getElementById('PendingIssueQuantity'+iteration).value = pendingQty;
				}
				
				//getBatchByMaterialId(v1,iteration);
				//document.getElementById('batchNo'+iteration).value=v3;
			}
			
			
			//*end
			function set(target){
				
				var length = document.getElementById('matTblLength').value;
				var count = document.getElementById('checkedRowCount').value;
				//alert(count);
				if(parseInt(count)>0){
					if(parseFloat(length)>0){
						for(var i=1;i<=length;i++){
							//alert("is checked: "+document.getElementById('check'+i).checked);
							if(document.getElementById('check'+i).checked){
								var issueQuantity=document.getElementById('issueQuantity'+i).value;		
								var pendingQty=document.getElementById('PendingIssueQuantity'+i).value;
								//alert(issueQuantity+"====="+pendingQty);	
								if(issueQuantity==0){
									jQuery.blockUI( { 
									theme:     true, 
									title:    'Issue Indent', 
									message:  'Issued quantity should not be Zero or Empty', 
									timeout:   2000 
									});
									return false;
								}
								/* if(parseInt(issueQuantity)>parseInt(pendingQty)){
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Issue Indent', 
										message:  'please enter below or equal Pending Quantity', 
										timeout:   3000 
									});
									return false;
								} */
							}else{
								$('#batchNo'+i).removeClass("validate[required]");
								$('#batchNo'+i).addClass("validate[optional]");
							}
						}
						var flag = $("#saveForm").validationEngine('validate');
						if(flag){
							$('.addPointerEvents').addClass('pointerEvents');
							   setTimeout(function () {
							 $('.addPointerEvents').removeClass('pointerEvents');
							}, 3000);	
						document.saveForm.dispatch.value=target;		
						   $('#saveForm').trigger('submit');
						}
					}
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Receive Screen', 
						 message:  "Please Check At Least One CheckBox",
						timeout:   3000 
					});
					return false;
				}
				
			}
		function getSave(target){
				var length = document.getElementById('matTblLength').value;
				var count = document.getElementById('checkedRowCount').value;
				
				if(parseInt(count)>0){
					if(parseFloat(length)>0){
						for(var i=1;i<=length;i++){
							var issueQuantity=document.getElementById('issueQuantity'+i).value;								
							if(issueQuantity==0){
								jQuery.blockUI( { 
								theme:     true, 
								title:    'Indent Creation', 
								message:  'Issued quantity should not be Zero or Empty', 
								timeout:   2000 
								});
								return false;
							}
						}
						var flag = $("#saveForm").validationEngine('validate');
						if(flag){
						document.saveForm.dispatch.value=target;		
						   $('#saveForm').trigger('submit');
						}
					}
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Receive Screen', 
						 message:  "Please Check At Least One CheckBox",
						timeout:   3000 
					});
					return false;
				}
				for(i=1;i<length;i++){
					var issueQuantity=document.getElementById('issueQuantity'+i).value;
					var PendingIssueQuantity=document.getElementById('PendingIssueQuantity'+i).value;
					
					if(parseInt(issueQuantity)>parseInt(Quantity)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Issue Indent', 
							message:  'please enter below or equal required Quantity', 
							timeout:   3000 
						});
					}else if(parseInt(issueQuantity)>parseInt(PendingIssueQuantity)){
						jQuery.blockUI( { 
						theme:     true, 
						title:    'Issue Indent', 
						message:  'please enter below or equal pending Quantity', 
						timeout:   3000 
						});
					}
				}
				
			}
			
	     function addRowToItemTbl(){
				var mlastRow=document.getElementById('materialTbl').rows.length-1;
				var tbl = document.getElementById('materialTbl');
				var lastRow = tbl.rows.length;
				//alert(lastRow);
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder');
				if(mlastRow==-1) {
					var cell1 = row.insertCell(0);
					var sp1 = document.createElement("span");
					sp1.className="mandatory";
					var sptxt1 = document.createTextNode("*");
					sp1.appendChild(sptxt1);
					var textNode = document.createTextNode('Material ID');
					cell1.className	=	"hder";
					cell1.appendChild(textNode);
					cell1.appendChild(sp1);
					
					var cell2 = row.insertCell(1);
					var sp2 = document.createElement("span");
					sp2.className="mandatory";
					var sptxt2 = document.createTextNode("*");
					sp2.appendChild(sptxt2);
					var textNode = document.createTextNode('materialDesc');
					cell2.className	=	"hder";
					cell2.appendChild(textNode);
					cell2.appendChild(sp2);
					
					var cell3 = row.insertCell(2);
					var sp3 = document.createElement("span");
					sp3.className="mandatory";
					var sptxt3 = document.createTextNode("*");
					sp3.appendChild(sptxt3);
					var textNode = document.createTextNode('uom');
					cell3.className	=	"hder";
					cell3.appendChild(textNode);
					cell3.appendChild(sp3);
					
					var cell4 = row.insertCell(3);
					var sp4 = document.createElement("span");
					sp4.className="mandatory";
					var sptxt4 = document.createTextNode("*");
					sp4.appendChild(sptxt4);
					var textNode = document.createTextNode('Quantity');
					cell4.className	=	"hder";
					cell4.appendChild(textNode);
					cell4.appendChild(sp4);
					
					var cell5 = row.insertCell(4);
					var sp5 = document.createElement("span");
					var sptxt5 = document.createTextNode("*");
					sp5.appendChild(sptxt5);
					var textNode = document.createTextNode('batchNo');
					cell5.className	=	"hder";
					cell5.appendChild(textNode);
					cell5.appendChild(sp5);
					
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
		}
		document.getElementById('matTblLength').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell11		= 	row.insertCell(0);
				 var sp1		= 	document.createElement('input');
				 sp1.type		=	'checkbox';
				 sp1.name 		= 	'check' + iteration;
				 sp1.id 		=	'check'+ iteration;
				 
				 sp1.onclick	= function(){calculateCheckedRowCount(iteration)};
				// sp1.onclick		=	function(){return false };
				 cell11.appendChild(sp1);
				 
			var cell1 = row.insertCell(1);
			var el0h = document.createElement('input');
			el0h.type = 'hidden';
			el0h.name = 'transferItemId' + iteration;
			el0h.id = 'transferItemId' + iteration;
			//cell0.appendChild(el1);
			cell1.appendChild(el0h);
			
			var el1 = document.createElement('input');
			el1.type = 'text';
			el1.name = 'materialID' + iteration;
			el1.id = 'materialID' + iteration;
			el1.setAttribute('class','validate[required] ');
			cell1.appendChild(el1); 
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'materialDesc' + iteration;
			el2.id = 'materialDesc' + iteration;
			el2.setAttribute('class','validate[required] ');
			cell2.appendChild(el2); 
			
			
			// create a new cell  --3
			var cell3 = row.insertCell(3);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'uomDesc' + iteration;
			el3.id = 'uomDesc' + iteration;
			el3.setAttribute('class','validate[required] ');
			var el3h = document.createElement('input');
			el3h.type = 'hidden';
			el3h.name = 'uom' + iteration;
			el3h.id = 'uom' + iteration;
			el3h.setAttribute('class','validate[required] ');
			cell3.appendChild(el3h);
			cell3.appendChild(el3);

            var cell9 = row.insertCell(4);
 			var el9 = document.createElement('input');
			el9.type = 'text';
			el9.name = 'FromSubStoreQty' + iteration;
			el9.id = 'FromSubStoreQty' + iteration;
			cell9.appendChild(el9); 

			var cell4 = row.insertCell(5);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'Quantity' + iteration;
			el4.id = 'Quantity' + iteration;
			el4.setAttribute('class','validate[required]');
			cell4.appendChild(el4); 
			
			var cell4 = row.insertCell(6);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'issueQuantity' + iteration;
			el4.id = 'issueQuantity' + iteration;
			el4.setAttribute('class','validate[required]');
			el4.onblur= function(){checkCondition(iteration)};
			cell4.appendChild(el4); 
			
			var cell5 = row.insertCell(7);
			var el5 = document.createElement('input');
			el5.type = 'text';
			el5.size=30;
			el5.name = 'batchNo' + iteration;
			el5.id = 'batchNo' + iteration;
			el5.setAttribute('class','validate[required] ');
			el5.onchange= function(){checkBatchNo(iteration)};
			cell5.appendChild(el5); 
			
			var cell8 = row.insertCell(8);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'PendingIssueQuantity' + iteration;
			el8.id = 'PendingIssueQuantity' + iteration;
			el8.setAttribute('class','validate[optional,custom[onlyNumbers]] ');
			el8.setAttribute('maxlength','4');
			cell8.appendChild(el8); 
			
			var cell9 = row.insertCell(9);
			var el9 = document.createElement('input');
			el9.type = 'text';
			el9.name = 'basicMaterialDesc' + iteration;
			el9.id = 'basicMaterialDesc' + iteration;
			el9.setAttribute('class','');
			cell9.appendChild(el9); 
			
			var cell10		= row.insertCell(10);
				var el10		= document.createElement('input');
				el10.type		= "button";
				el10.name 		= 'modifyDrug'+ iteration;
			    el10.id 		= 'modifyDrug'+ iteration;
				el10.value 		=  'M'; 
				el10.onclick	=  function(){ 
				b=document.getElementById('basicMaterialDesc' + iteration).value;
			   if(b=='N/A')
				{
					PopupCenter('changeDrugsMaterialIPTWO.jsp?iteration='+iteration,'111',835,650,'search',b);
				}
				else
				{
					PopupCenter('changeDrugsMaterialIPONE.jsp?iteration='+iteration+'&prevmatId='+document.getElementById("materialID"+iteration).value,'111',835,650,'search',b);
				}
		};
			cell10.appendChild(el10);   
				
     $("#issueBeanList").validationEngine();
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
											document.getElementById('materialName1h' + i).id			=	'materialName1h' + j;
											document.getElementById('materialName1h' + j).name			=	'materialName1h' + j;
											document.getElementById('materialName' + i).id				=	'materialName' + j;
											document.getElementById('materialName' + j).name			=	'materialName' + j;
											
											document.getElementById('materialDesc1h' + i).id			=	'materialDesc1h' + j;
											document.getElementById('materialDesc1h' + j).name			=	'materialDesc1h' + j;
											document.getElementById('materialDesc' + i).id				=	'materialDesc' + j;
											document.getElementById('materialDesc' + j).name			=	'materialDesc' + j;
											
											document.getElementById('UOM1h' + i).id						=	'UOM1h' + j;
											document.getElementById('UOM1h' + j).name					=	'UOM1h' + j;
											document.getElementById('UOM' + i).id						=	'UOM' + j;
											document.getElementById('UOM' + j).name						=	'UOM' + j;
											
											/*document.getElementById('batch1' + i).id					=	'batch1' + j;
											document.getElementById('batch1' + j).name					=	'batch1' + j;
											document.getElementById('batch' + i).id						=	'batch' + j;
											document.getElementById('batch' + j).name					=	'batch' + j;*/
											
											document.getElementById('quantOnHand1' + i).id				=	'quantOnHand1' + j;
											document.getElementById('quantOnHand1' + j).name			=	'quantOnHand1' + j;
											document.getElementById('matPlant' + i).id					=	'matPlant' + j;
											document.getElementById('matPlant' + j).name				=	'matPlant' + j;
											document.getElementById('quantOnHand' + i).id				=	'quantOnHand' + j;
											document.getElementById('quantOnHand' + j).name				=	'quantOnHand' + j;
											
											document.getElementById('reqdQuant' + i).id					=	'reqdQuant' + j;
											document.getElementById('reqdQuant' + j).name				=	'reqdQuant' + j;
											
											document.getElementById('remarks' + i).id					=	'remarks' + j;
											document.getElementById('remarks' + j).name					=	'remarks' + j;
											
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
				if(document.getElementById('matTblLength').value==0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Create Indent', 
						message:  'Please Add a Material For Creation of Indent', 
						timeout:   2000 
					});
					return false;
				}else{
					return true;
				}
			}
			
			function disableMenuItems(){
				if(document.getElementById("toStore").value!=''){
					$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("selected","selected");
					$("#toStore option[value!='"+document.getElementById("toStore").value+"']").attr("disabled","disabled");
				}else if(document.getElementById("fromStore").value!=''){
					$("#fromStore option[value='"+document.getElementById("fromStore").value+"']").attr("selected","selected");
					$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				}
			}
			
			function resetServiceValues(){
				document.getElementById("material").value='';
				document.getElementById("material").readOnly=false;
				document.getElementById("materialD").value='';
				document.getElementById("materialTypeID").value='';
			}
			
	
	function getBatchByMaterialId(materialId,iteration){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getBatchNoByMaterialId&id="+materialId+"&toStoreId="+document.getElementById('toStore').value,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,small){
						$.each(small, function(property, cheif) {
							if(property=="drugsArray"){
								if(cheif.length){
									$.each(cheif, function(s,data){
									    var objOption = document.createElement('option') ;

										objOption.text=data.batchNo+","+data.expDate+","+data.stock+","+data.mrp; 
										objOption.value=data.batchNo+","+data.expDate+","+data.stock+","+data.mrp;
										document.getElementById("batchNo"+iteration).options.add(objOption);
										document.getElementById("plant").value=data.plant;
										//For Exp Date
										/*var objOption1 = document.createElement('option') ;
										objOption1.text=data.expDate; 
										objOption1.value=data.expDate;
										document.getElementById("expiryDate"+iteration).options.add(objOption1);*/	
									});	
								}
							}       
							if(property=="status"){
								if(cheif!=null && cheif.length){
									$.each(cheif, function(s,data){
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Transfer Issue', 
											message:   data.status,
											timeout:   3000 
										});
									});	
								}
							}
						});		                    		
					});
				}
			}
		});
	}

			function addRowToMaterialTable1(data,desc){
			
				var tbl 		= document.getElementById('materialTbl');
				var iteration	= tbl.rows.length;	
				
				var row = tbl.insertRow(iteration);
				
				var cell6		= 	row.insertCell(0);
				 var el6		= 	document.createElement('input');
				 el6.type		=	'checkbox';
				 el6.name 		= 	'check' + iteration;
				 el6.id 		= 'check'+ iteration;
				 //el0.checked 	= true;
				 el6.onclick= function(){calculateCheckedRowCount(iteration)};
				 cell6.appendChild(el6);
				
				var cell0 = row.insertCell(1);
				var el0=document.createElement("div");
				el0.id="materialName1h"+iteration;
				el0.name="materialName1h"+iteration;
				var textNode = document.createTextNode(data.matId);
				el0.appendChild(textNode);
				var el0h = document.createElement('input');
				el0h.type="hidden";
				el0h.id="materialName"+ iteration;
				el0h.name="materialName"+ iteration;
				el0h.value=data.matId;
				cell0.appendChild(el0h);
				cell0.appendChild(el0);
				
				var cell1 = row.insertCell(2);
				var el1=document.createElement("div");
				el1.id="materialDesc1h"+iteration;
				el1.name="materialDesc1h"+iteration;
				var textNode = document.createTextNode(desc);
				el1.appendChild(textNode);
				var el1h = document.createElement('input');
				el1h.type="hidden";
				el1h.id="materialDesc"+ iteration;
				el1h.name="materialDesc"+ iteration;
				el1h.value=desc;
				cell1.appendChild(el1h);
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(3);
				var el2=document.createElement("div");
				el2.id="UOM1h"+iteration;
				el2.name="UOM1h"+iteration;
				var textNode = document.createTextNode(data.uom);
				el2.appendChild(textNode);
				
				var el2h = document.createElement('input');
				el2h.type="hidden";
				el2h.id="UOM"+ iteration;
				el2h.name="UOM"+ iteration;
				el2h.value=data.uom;
				cell2.appendChild(el2h);
				cell2.appendChild(el2);
				
				
				var cell3 = row.insertCell(4);
				var el3=document.createElement("div");
				el3.id="quantOnHand1"+iteration;
				el3.name="quantOnHand1"+iteration;
				var textNode = document.createTextNode(data.quant);
				el3.appendChild(textNode);
				
				var el3h = document.createElement('input');
				el3h.type="hidden";
				el3h.id="quantOnHand"+ iteration;
				el3h.name="quantOnHand"+ iteration;
				el3h.value=data.uom;
				cell3.appendChild(el3h);
				cell3.appendChild(el3);
				
				
				
				var cell5 = row.insertCell(5);
				var el5=document.createElement("input");
				el5.type = 'text';
				el5.id="reqdQuant"+iteration;
				el5.name="reqdQuant"+iteration;
				el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
				el5.value="";
				cell5.appendChild(el5);
				
				var cell9 = row.insertCell(6);
				var el9 = document.createElement('img');
				el9.id = iteration;
				el9.name = 'del'+iteration;
				el9.src="images/delete.png";
				el9.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
				cell9.appendChild(el9);
				document.getElementById("matTblLength").value=iteration;
				
			}
			
			function addRowToMaterialTableIfNoStock(matId,desc){
				var tbl 		= document.getElementById('materialTbl');
				var iteration	= tbl.rows.length;	
				var row = tbl.insertRow(iteration);
				
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="materialName1h"+iteration;
				el0.name="materialName1h"+iteration;
				var textNode = document.createTextNode(matId);
				el0.appendChild(textNode);
				var el0h = document.createElement('input');
				el0h.type="hidden";
				el0h.id="materialName"+ iteration;
				el0h.name="materialName"+ iteration;
				el0h.value=matId;
				cell0.appendChild(el0h);
				cell0.appendChild(el0);
				
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="materialDesc1h"+iteration;
				el1.name="materialDesc1h"+iteration;
				var textNode = document.createTextNode(desc);
				el1.appendChild(textNode);
				var el1h = document.createElement('input');
				el1h.type="hidden";
				el1h.id="materialDesc"+ iteration;
				el1h.name="materialDesc"+ iteration;
				el1h.value=desc;
				cell1.appendChild(el1h);
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="UOM1h"+iteration;
				el2.name="UOM1h"+iteration;
				var textNode = document.createTextNode("-");
				el2.appendChild(textNode);
				var el2h = document.createElement('input');
				el2h.type="hidden";
				el2h.id="UOM"+ iteration;
				el2h.name="UOM"+ iteration;
				el2h.value="";
				cell2.appendChild(el2h);
				cell2.appendChild(el2);
				
				var cell5 = row.insertCell(3);
				var el5=document.createElement("input");
				el5.type = 'text';
				el5.id="reqdQuant"+iteration;
				el5.name="reqdQuant"+iteration;
				el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
				el5.value="";
				cell5.appendChild(el5);
				
				var cell6 = row.insertCell(4);
				var el6=document.createElement("input");
				el6.type = 'text';
				el6.id="remarks"+iteration;
				el6.name="remarks"+iteration;
				el6.value="";
				cell6.appendChild(el6);
				
				//added by rajababu
				var cell7 = row.insertCell(5);
				var el7=document.createElement("div");
				el7.id="Name1h"+iteration;
				el7.name="Name1h"+iteration;
				var el7h = document.createElement('input');
				el7h.type="hidden";
				el7h.id="name"+iteration;
				el7h.name="name"+ iteration;
				el7h.value="";
				cell7.appendChild(el7h);
				cell7.appendChild(el7h);
				//BatchNum
				var cell8 = row.insertCell(6);
				var el8 = document.createElement('select');
				el8.name = 'batchNo' + iteration;
				el8.id = 'batchNo' + iteration;
				el8.setAttribute('class','input_field_color');
				var objOption0 = document.createElement('option') ;
				objOption0.text="Select"; 
				objOption0.value="";
				el8.options.add(objOption0)
				cell8.appendChild(el8);
				
				//end by rajababu
				
				var cell9 = row.insertCell(7);
				var el9 = document.createElement('img');
				el9.id = iteration;
				el9.name = 'del'+iteration;
				el9.src="images/delete.png";
				el9.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
				cell9.appendChild(el9);
				//Plant
				
				var cell10 = row.insertCell(8);
				var el10=document.createElement("input");
				el10.type = 'text';
				el10.id="plant"+iteration;
				el10.name="plant"+iteration;
				el10.value="";
				cell10.appendChild(el10);
				
				document.getElementById("matTblLength").value=iteration;
				
			}
			function calculateCheckedRowCount(i){
				//alert(i);
				var count = document.getElementById('checkedRowCount').value;
				if(document.getElementById('check'+i).checked){
					count = parseInt(count)+1;
				}else{
					count = parseInt(count)-1;
				}
				document.getElementById('checkedRowCount').value = count
			}
			$('#save').live('click', function (event) {
				var length = document.getElementById('matTblLength').value;
			//	var count = document.getElementById('checkedRowCount').value;
				//if(parseInt(count)>0){
					if(parseFloat(length)>0){
						var flag1	=	checkTableLength();
						if(flag1){
							var flag = $("#saveForm").validationEngine('validate');
								if(flag){
									document.getElementById("save").disabled = false;
									var jqxhr = $.post("fromStoreToStoreAction.do?dispatch=transferIndent",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
													.done(function(responseText) { 
														var temp	=	responseText.split("$");
														
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Indent Transfer', 
															message:  "Transfer Indent Raised with Indent Number :"+responseText, 
															timeout:   2000 
														});
														/*if(temp[0]=="Failed To Raise Indent"){
															alert("Failed To Raise Indent");
														}else if(temp[0]=="Message in Failure"){
															alert(temp[1]);
														}else{
															alert("Indent Raised with Indent Number : "+temp[0]);
															document.getElementById("toStoreClearButton").click();
														}*/
														var timer=setInterval(function () {Timer()}, 2000);
														document.getElementById("save").disabled = false;
													}) 
								}
							}else{
								document.getElementById("save").disabled = false;
							}
						}
					
					/*else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Indent Issue', 
							 message:  "please select all row",
							timeout:   3000 
						});
						return false;
				}*/
			});
			var a,b;
	        function loadValues() {
				<% if(request.getAttribute("itemBean1") != null && !request.getAttribute("itemBean1").equals("")) {
						itemBean1 = (ArrayList<MaterialTransferItemTbl>)request.getAttribute("itemBean1");
					if(itemBean1.size()>0){
						for(MaterialTransferItemTbl itemTbl : itemBean1) {
								if(itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=null && itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=""){%>
										$("#fromStore option[value='<%=itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreId()%>']").attr("selected",true);
										$("#fromStore option[value!='<%=itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreId()%>']").attr("disabled","disabled");
								<%	}if(itemTbl!=null && itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=null && itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=""){%>
										$("#toStore option[value='<%=itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreId()%>']").attr("selected",true);
										$("#toStore option[value!='<%=itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreId()%>']").attr("disabled","disabled");
								<%	}if(itemTbl.getMaterialTransferHeaderTbl().getTransferHeaderId()!=null){
										//System.out.println("hiii------------"+itemTbl.getMaterialTransferHeaderTbl().getTransferHeaderId()); %>
										document.getElementById("transferHeaderId").value=	'<%=itemTbl.getMaterialTransferHeaderTbl().getTransferHeaderId()%>';
								<%	}if(itemTbl!=null && itemTbl.getMaterialTransferHeaderTbl().getLoginBy()!=null){%>
										document.getElementById("loginBy").value		=	'<%=itemTbl.getMaterialTransferHeaderTbl().getLoginBy()%>';
								<%	}else{%>
										document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
								<%}if(itemTbl!=null && itemTbl.getMaterialTransferHeaderTbl().getRemarks()!=null){%>
										document.getElementById("transferRemarks").value		=	'<%=itemTbl.getMaterialTransferHeaderTbl().getRemarks()%>';
								<%} if(itemTbl!=null && itemTbl.getMaterialTransferHeaderTbl()!=null && itemTbl.getMaterialTransferHeaderTbl().getGeneratedBy()!=null){ %>
										document.getElementById("loginUserBy").value		=	'<%=itemTbl.getMaterialTransferHeaderTbl().getGeneratedBy()%>';
							<% 		}
							 
						}
					}
				}else{
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
							document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
					<%  } 
					} %>
					 
		      <% if(request.getAttribute("itemsList") != null && !request.getAttribute("itemsList").equals("")) {
						itemsList = (ArrayList<DrugsVo>)request.getAttribute("itemsList");
						int ep = 1;  %>
						 let pqty;let issueQty;
				<%	if(itemsList.size()>0){
						 
						 
						for(DrugsVo vo : itemsList) {	%>	
                            
                             //alert('<%=itemsList.size()%>');  						
							 addRowToItemTbl();
							 document.getElementById("transferItemId<%=ep%>").value = '<%=vo.getTransferItemId()%>';
							 //document.getElementById("check<%=ep%>").checked=true;
							   document.getElementById("checkboxall").checked=true;
							   allCheckBox();
							 <%if(vo!=null && vo.getMaterialNo()!=null ) {%>
								document.getElementById("materialID<%=ep%>").value = '<%=vo.getMaterialNo()%>';
								document.getElementById("materialID<%=ep%>").readOnly = true;
							//	getBatchByMaterialId(document.getElementById("materialID<%=ep%>").value,<%=ep%>);
						<%	}if(vo!=null && vo.getMaterialName()!=null) { 	%>
								document.getElementById("materialDesc<%=ep%>").value = '<%=vo.getMaterialName()%>';
								document.getElementById("materialDesc<%=ep%>").readOnly = true;
						<%	}if(vo!=null && vo.getUomId() != null) { 	%>
								document.getElementById("uom<%=ep%>").value = '<%=vo.getUomId()%>';
								document.getElementById("uomDesc<%=ep%>").value = '<%=vo.getUom()%>';
								document.getElementById("uomDesc<%=ep%>").readOnly = true;
						<%	}if(vo!=null && vo.getApproveQuantity() != null) { 	%>
								pqty = '<%=vo.getApproveQuantity()%>';
								document.getElementById("Quantity<%=ep%>").value = '<%=vo.getApproveQuantity()%>';
								document.getElementById("Quantity<%=ep%>").readOnly = true;
						<%	}if(vo!=null && vo.getIssueQuantity() != null) { 	%>
								issueQty = '<%=vo.getIssueQuantity()%>';
								document.getElementById("issueQuantity<%=ep%>").value = '<%=vo.getIssueQuantity()%>';
								document.getElementById("issueQuantity<%=ep%>").readOnly = true;
						<%	}if(vo!=null && vo.getPendingQuantity()!=null) { 	%>
								document.getElementById("PendingIssueQuantity<%=ep%>").value = '<%=vo.getPendingQuantity()%>';
								document.getElementById("PendingIssueQuantity<%=ep%>").readOnly = true;
						<%	}%>
						if(issueQty>0){
						       <%if(vo!=null && vo.getBatchExpMrp() != null) { 	%>
								document.getElementById("batchNo<%=ep%>").value = '<%=vo.getBatchExpMrp()%>';
								document.getElementById("batchNo<%=ep%>").readOnly = true;
							   <%}%>
						}else{ 
							 document.getElementById("batchNo<%=ep%>").value = "";
							 document.getElementById("batchNo<%=ep%>").readOnly = true;
						}
						
						<%	if(vo!=null && vo.getGenerics() != null) { 	%>
								document.getElementById("basicMaterialDesc<%=ep%>").value = '<%=vo.getGenerics()%>';
								document.getElementById("basicMaterialDesc<%=ep%>").readOnly = true;
						<%	}  %>
						     if(pqty == issueQty){
						       document.getElementById("modifyDrug<%=ep%>").disabled = true;
					    	}else{ 
								document.getElementById("modifyDrug<%=ep%>").disabled = false;
						    }
					    <%
							ep++;
						}
					}
				}else{%>
			    jQuery.blockUI( { 
					theme:     true, 
					title:    'Approval Ext Pharmacy', 
					message:  'No Records Found', 
					timeout:   2000 
				});	
<%	} %>
		addFromSubStoreQuant();			
	}
    function addFromSubStoreQuant(){
		let matTblLength = document.getElementById("matTblLength").value;

		for(let counter=1;counter<=matTblLength;counter++){
			let matId = document.getElementById("materialID"+counter).value;
			let fromStoreId = document.getElementById("fromStore").value;

				$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForStoS&material="+matId+"&store="+fromStoreId,
						
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById("FromSubStoreQty"+counter).value=data.quant;
									document.getElementById("FromSubStoreQty"+counter).readOnly=true;
									document.getElementById("FromSubStoreQty"+counter).style = "width:90px";
								});
							}else{
								document.getElementById("FromSubStoreQty"+counter).value=0;
								document.getElementById("FromSubStoreQty"+counter).readOnly=true;
								document.getElementById("FromSubStoreQty"+counter).style = "width:90px";
							}
						}
					});
		}
		
	}
	function allCheckBox(){
			  var matTblLength = document.getElementById("matTblLength").value;
			  for(var i=1;i<=matTblLength;i++){
			    if(document.getElementById("checkboxall").checked){
			        document.getElementById("check"+i).checked=true;
					calculateCheckedRowCount(i);
				 }else{
				    document.getElementById("check"+i).checked=false;
					calculateCheckedRowCount(i);
				 }
			  }
			}
	function checkCondition(i){
		var issueQuantity=document.getElementById('issueQuantity'+i).value;
		var PendingIssueQuantity=document.getElementById('PendingIssueQuantity'+i).value;
		var length=document.getElementById("matTblLength").value;
		var matplant =  document.getElementById("batchNo"+i).value;
		var values=matplant.split(",");
			for(j=0;j<=length;j++){
				if(parseInt(values[2])<parseInt(issueQuantity)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Issue Indent ', 
							message:  'Issue Quantity should be less than Quantity on Hand', 
							timeout:   3000 
						});
						document.getElementById('issueQuantity'+i).value='';
						return false;
				} /* else if(parseInt(issueQuantity)>parseInt(PendingIssueQuantity)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Issue Indent', 
							message:  'please enter below or equal pending Quantity', 
							timeout:   3000 
						});
						document.getElementById('issueQuantity'+i).value='';
					}  */
				}
	}	
	function Timer(){
		 document.getElementById("toStoreClearButton").click();
	}
	function checkBatchNo(i){
		document.getElementById('issueQuantity'+i).value='';
	}		
	
			
		</script>
		</head>
		<body>
			<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Store Trasfer Issue</h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="storeTransferWLAction.do" method="post" > 
					<table width="100%" border="0">
						<tr>
							<td width="50%" align="right"> From Sub Store<span class="mandatory">*</span></td>
							<td>
								<select name="fromStore" id="fromStore" class=" input_field_ldropdown validate[required]" >
									<option value="">Select</option>
								 <% try {	    
												Hashtable ht		= 	util.getFromStore();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String  id			=   "";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
													id 				= listOfIds.get(i).toString();
													desc 			= 	ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc%></option>
								<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
								
									
								</select>
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right"> To Sub Store<span class="mandatory">*</span></td>
							<td>
								<select name="toStore" id="toStore" class=" input_field_ldropdown validate[required]" >
									<option value="">Select</option>
									 <% try {	    
												Hashtable ht		= 	util.getFromStore();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String  id			=   "";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
													id 				= listOfIds.get(i).toString();
													desc 			= 	ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc%></option>
								<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
								 
								</select>
							<!-- 	<a href="fromStoreToStore.do" id='toStoreClearButton'><input type="button" value="Clear"></a> -->
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right"> Date - Time </td>
						<% 	Date d= new Date();
							SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
							SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm:ss");
							String currDate=sdf1.format(d);
							String currTime=sdf2.format(d);	%>
							<td>
								<input type="text" id="date" size="11" name="date" value="<%=currDate%>" class="input_field_medium" readonly="true"/> -
								<input type="text" id="time" size="11" name="time" value="<%=currTime%>" class="input_field_small" readonly="true"/>
							</td>			
						</tr>
					<!-- 	<tr>
							<td width="50%" align="right" >Material<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="material" name="material" class="input_field_medium" value=""/>
								<input type="hidden" id="materialD" name="materialD" class="input_field_medium" value=""/>
								<input type="hidden" id="materialTypeID" name="materialTypeID" value=""/>
								<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues()"/>
								<input type="button" id="add" name="add" value="Add" /> 
							</td>
						</tr>-->
						<tr>
						   <td width="50%" align="right" >Issued By<span class="mandatory">*</span></td>
					   <td>
					   <input type="text" id="loginBy" size="11" name="loginBy" class="input_field_medium" readonly="true"/>
					   </td>
						</tr>
						<tr>
					   <td width="50%" align="right">Remarks<span class="mandatory">*</span></td>
					   <td>
					   <textarea id="transferRemarks" name="transferRemarks" rows="2" cols="30" class=" input_field_ldropdown validate[required]" ></textarea>
					   </td>
					</tr>
					<!--<tr  id ="cancelReason" style="display:none">
					   <td width="50%" align="right" >Disapprove Reason<span class="mandatory">*</span></td>
					   <td><input type="text" id="disapproveReason" name="disapproveReason" class="input_field_medium validate[required]"/></td>
					</tr> -->
					<tr>
					   <td width="50%" align="right" >Indented By<span class="mandatory">*</span></td>
					   <td><input type="text" id="loginUserBy" name="loginUserBy" class="input_field_medium validate[required]" readonly="true"/></td>
					</tr>
						<tr>
							<td colspan="2">
								<table id="materialTbl" width="100%">
									<thead>
										<tr class="hder" >
										<th width="8%">Check All<input type="checkbox" id="checkboxall" name="checkboxall" value="" onclick='allCheckBox();'></th>
										<th>Material ID</th>
										<th>Description</th>
										<th>UOM</th>
                                        <th width="10%">From Sub Store (Qty on hand)</th>
										<th>Quantity</th>
										<th>Issue Quantity</th>
										<th>Batch No/Exp Date/Quantity On Hand/mrp</th>
										<th>Pending Issue Quantity</th>
										<th>Generic Name</th>
										<th>Substitute</th>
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
								if(request.getAttribute("buttonText").equals("Approved")){ %>
									<input name="issued" type="button" value="Issued " id="approved" class="addPointerEvents" onclick="getSave('issueTransferIndent')" />
							<!--		<input name="disapprove" type="button" value="Disapprove & Save" id="disapprove" onclick="set('disapproveTransferIndent')" /> -->
							<%	}
							} else{	%>
								<input name="issued" type="button" value="Issued" class="addPointerEvents" id="approved" onclick="set('issueTransferIndent')" />
							 <%  }  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="plant" id="plant"/>
								<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
								<input type="hidden" name="transferHeaderId" id="transferHeaderId"/>
								<input type="hidden" name="transferItemId" id="transferItemId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								
							</th>
						</tr>
					</table>
				</form>
			</div>
			</div>
		</body>
	</html>
