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
<%@ page import="com.cgsl.neura.bean.MaterialTransferItemTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialTransferHeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<%@ page import="com.cgsl.neura.bean.InventoryBatchTbl"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<%@ page import="org.apache.struts.upload.FormFile"%>
<% Utility util = Utility.getInstance(); 
 TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
	MaterialTransferItemTbl issueBean	= null;
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<MaterialTransferItemTbl> itemBean1 = new ArrayList<MaterialTransferItemTbl>();
	ArrayList<InventoryBatchTbl> reconciliationItemsBean = new ArrayList<InventoryBatchTbl>();
	
	Integer locId3=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId3=user.getMasterLocationTbl().getLocationId();
				}
	%>
<jsp:useBean id="reconciliationItemBean" class="com.cgsl.neura.bean.InventoryBatchTbl" scope="page" />
<jsp:useBean id="issueItemBean" class="com.cgsl.neura.bean.MaterialTransferItemTbl" scope="page" />

    <head>	
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
			$(document).ready(function(){
				$('#saveForm').on('keydown', function(e) {
						if (e.key === 'Enter') { 
								if ($('#save').is(':focus')) {
									e.preventDefault(); 
									set('updateMrp'); 
								} else {
									e.preventDefault();
								}
						}
					});

				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Update MRP', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
			});
		
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				//alert("Gopi----"+target);
				document.saveForm.dispatch.value	=	target;	
				$('#saveForm').submit();				
			}
		 function resetTable() {
			 alert("hi");
			 var table = document.getElementById("materialTbl");
				var rows = table.getElementsByTagName("tr");
				for (var i = 1; i < rows.length; i++) { 
					var cells = rows[i].getElementsByTagName("td");
					for (var j = 0; j < cells.length; j++) {
						cells[j].innerHTML = ''; 
					}
				}
		 }
			
	function addRowToItemTbl(){
	//	alert("biki");
				var mlastRow=document.getElementById('materialTbl').rows.length-1;
				var tbl = document.getElementById('materialTbl');
				var lastRow = tbl.rows.length;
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
					var textNode = document.createTextNode('BatchNo');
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
			/*var cell11		= 	row.insertCell(0);
				 var sp1		= 	document.createElement('input');
				 sp1.type		=	'checkbox';
				 sp1.name 		= 	'check' + iteration;
				 sp1.id 		=	'check'+ iteration;
				 sp1.onclick	= function(){calculateCheckedRowCount(iteration)};
				 cell11.appendChild(sp1);*/
				 
			var cell1 = row.insertCell(0);
			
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
			var cell2 = row.insertCell(1);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'materialDesc' + iteration;
			el2.id = 'materialDesc' + iteration;
			el2.setAttribute('class','validate[required] ');
			cell2.appendChild(el2); 
			
			// create a new cell  --3
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'uom' + iteration;
			el3.id = 'uom' + iteration;
			el3.setAttribute('class','validate[required] ');
			cell3.appendChild(el3);
			
			// create a new cell  --4
			var cell4 = row.insertCell(3);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'Quantity' + iteration;
			el4.id = 'Quantity' + iteration;
			el4.setAttribute('class','validate[required]');
			cell4.appendChild(el4); 
			
			// create a new cell  --5
			var cell5 = row.insertCell(4);
			var el5 = document.createElement('input');
			el5.type = 'text';
			el5.name = 'BatchNo' + iteration;
			el5.id = 'BatchNo' + iteration;
			el5.size='50';
			el5.setAttribute('class','validate[required] ');
			
			var el5h = document.createElement('input');
			el5h.type = 'text';
			el5h.name = 'mfgDate' + iteration;
			el5h.id = 'mfgDate' + iteration;
			el5h.setAttribute('class','validate[required] ');
			cell5.appendChild(el5h);
			cell5.appendChild(el5); 
			
			var cell6 = row.insertCell(5);
			var el6 = document.createElement('img');
			el6.id = iteration;
			el6.name = 'del'+iteration;
			el6.src="images/delete.png";
			el6.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
			cell6.appendChild(el6);
		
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
											document.getElementById('check' + i).id					=	'check' + j;
											document.getElementById('check' + j).name				=	'check' + j;  
											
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
											document.getElementById('quantOnHand' + i).id				=	'quantOnHand' + j;
											document.getElementById('quantOnHand' + j).name				=	'quantOnHand' + j;
											
											document.getElementById('reqdQuant' + i).id					=	'reqdQuant' + j;
											document.getElementById('reqdQuant' + j).name				=	'reqdQuant' + j;
											
											//document.getElementById('matPlant' + i).id					=	'matPlant' + j;
											//document.getElementById('matPlant' + j).name				=	'matPlant' + j;
											
											
											document.getElementById('mDocId' + i).id					=	'mDocId' + j;
											document.getElementById('mDocId' + j).name					=	'mDocId' + j;
											
											document.getElementById('expDate' + i).id					=	'expDate' + j;
											document.getElementById('expDate' + j).name					=	'expDate' + j;
											
											document.getElementById('expDate1h' + i).id					=	'expDate1h' + j;
											document.getElementById('expDate1h' + j).name				=	'expDate1h' + j;
											
											document.getElementById('storeDesc' + i).id					=	'storeDesc' + j;
											document.getElementById('storeDesc' + j).name				=	'storeDesc' + j;
											
											document.getElementById('storeId' + i).id					=	'storeId' + j;
											document.getElementById('storeId' + j).name					=	'storeId' + j;
											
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
			
			$(function() {
				autocompleteFun();
				
			});
			function resetAutocomplete() {
				//alert("hello");
				$("#material").autocomplete("destroy");
				autocompleteFun();
			}
			function autocompleteFun(){
				//alert("hai");
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#material" ).autocomplete({
					//alert('in');
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchIndentMaterials1",
					//source: "ajaxAction.do?dispatch=searchIndentMaterialsFromToStore&toStoreId="+document.getElementById("toStore").value,
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #material ").val( ui.item.id );
						$(" #materialD ").val( ui.item.name );
						$(" #materialTypeID ").val( ui.item.matType );
						if(ui.item.quantity<=0){
							var ok=confirm("There is no stock for this Material in To Store do you want to continue?");
							if(ok){
								document.getElementById("material").readOnly=true;
								$(" #material ").val( ui.item.id );
								$(" #materialD ").val( ui.item.name );
								$(" #materialTypeID ").val( ui.item.matType );
							}
							else{
								document.getElementById("material").value="";
								document.getElementById("material").readOnly=false;
							}
						}else{
						document.getElementById("material").readOnly=true;
						}
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("material").value='';
							document.getElementById("materialD").value='';
							document.getElementById("materialTypeID").value='';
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
			}
			
			function resetServiceValues(){
				document.getElementById("material").value='';
				document.getElementById("material").readOnly=false;
				document.getElementById("materialD").value='';
				document.getElementById("materialTypeID").value='';
			}
			var stat="";
			$('#add').live('click', function (event){
				
				
				if(document.getElementById("material").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Update MRP', 
						message:  'Please Select Material', 
						timeout:   2000 
					});
					return false;
				} 
				/* if(document.getElementById("fromStore").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Update MRP', 
						message:  'Please select From Store', 
						timeout:   2000 
					});
					return false;
				} */ 
				if(document.getElementById("location").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Update MRP', 
						message:  'Please select Location', 
						timeout:   2000 
					});
					return false;
				}
				$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getInventoryBatchDataCheck1&matId="+document.getElementById('material').value+"&storeId="+document.getElementById('fromStore').value+"&locId="+document.getElementById('location').value+"&location="+document.getElementById('location').value,
				dataType:"json",
				success: function(data){
					if(data.Allergies.length){
						$.each(data.Allergies, function(i,data){
							
							
						if(document.getElementById("matTblLength").value != 0){
						var length = document.getElementById('matTblLength').value;
						var matid	=	document.getElementById("material").value;
						var i;
						for(i=1;i<=parseInt(length);i++){
							var materialId;
							if(document.getElementById('materialName'+i).value!=null ){
								materialId	=	document.getElementById('materialName'+i).value;
							}
							
							if(matid==materialId){
								jQuery.blockUI( { 
								theme:     true, 
								title:    'Update MRP', 
								message:  'Record Already Exists', 
								timeout:   2000 
								});
								document.getElementById("material").value	=	"";
								document.getElementById('material').readOnly=false;
								return false;
							}
						}
					}
									if(data.status!=""){
										stat=data.status;
										if(stat=="Active"){
											$.ajax({
												type: "POST",
												url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForScreen1&material="+document.getElementById("material").value+"&store="+document.getElementById("fromStore").value+"&stockRecon=stockRecon"+"&location="+document.getElementById('location').value,
												dataType:"json",
												success: function(data){
													//console.log(data);
													if(data.Messages.length){
														$.each(data.Messages, function(i,data){
															addRowToMaterialTable1(data,document.getElementById("materialD").value);
															resetServiceValues();
															 var matTblLength=document.getElementById("matTblLength").value;
															//getBatchByMaterialId(document.getElementById("materialName"+matTblLength).value,document.getElementById("fromStore").value,document.getElementById("matTblLength").value);
														});
													}else{
														addRowToMaterialTableIfNoStock(document.getElementById("material").value,document.getElementById("materialD").value);
														resetServiceValues();
													}
												}
											});
										}
								}	
						});
					}else{
							resetServiceValues();
							jQuery.blockUI({ 
										theme:     true, 
										title:    'Update MRP', 
										message:  'Material Is Not There In Stock', 
										timeout:   2000 
									});
									return false;
					}
				}
			});
			
				/*if(document.getElementById("material").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Transfer Issue', 
						message:  'Please Select Material', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("fromStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Transfer Issue', 
						message:  'Please select From Store', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("location").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Transfer Issue', 
						message:  'Please select Location', 
						timeout:   2000 
					});
					return false;
				}else{
					
					
				}*/
				
			});
			
			 function addClickEvent(){		
		         //alert("addClickEvent");
				$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getReconciliationItemsDetailsForScreen1&material="+document.getElementById("material").value+"&storeId="+document.getElementById('toStore').value+
						"&batchNo="+document.getElementById('itemBatchNo').value+"&reconciliationId="+document.getElementById('reconciliationId').value+"&location="+document.getElementById('location').value,
						dataType:"json",
						success: function(data){
							
							//alert("data.Messages.length"+data.Messages.length);
							if(data.Messages.length){
								var matTblLength = document.getElementById("matTblLength").value;
									//alert("matTblLength =="+matTblLength);
								  for(var j=1;j<=matTblLength;j++){
									
										document.getElementById("check"+j).checked=true;
										document.getElementById("check"+j).disabled=false;
										
								  }
								$.each(data.Messages, function(i,data){
									addRowToMaterialTable1(data,document.getElementById("materialD").value);
									resetServiceValues ();
									  document.getElementById('add').disabled = true;
									  //document.getElementById('saveExcel').disabled = true;
									  //document.getElementById('saveExcel').style.display='none';
									
								 });
								
							}/*else{
								jQuery.blockUI( { 
											theme:     true, 
											title:    'Discard Items', 
											message:   'Item Not Expired',
											timeout:   1000 
										});
								
							}*/
						} //success
					});
}//addevent click end	
			
	function getBatchByMaterialId(materialId,toStore,iteration){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getBatchNoByMaterialId&id="+materialId+"&toStoreId="+toStore,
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
										document.getElementById("mfgDate"+iteration).value=data.mfgDate;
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
	function allowOnlyFloatNumbers(id,itr,x){
		
				if(parseFloat(document.getElementById('matTblLength').value)<itr){
					itr=itr-1;
				}

		var reqtAmt=document.getElementById(id+itr).value;
		var cv=reqtAmt.substring(reqtAmt.length,reqtAmt.length-1);
		if(reqtAmt.includes('.')){
			let valDot=reqtAmt.indexOf('.');
			if(reqtAmt.substring(valDot).length>3){
				document.getElementById(id+itr).value=reqtAmt.substring(0,reqtAmt.length-1);
			}
		}
		if(cv=='-'){
			document.getElementById(id+itr).value=reqtAmt.substring(0,reqtAmt.length-1);
		}
		if(cv!='.'){
			var valid = (x.match(/^-?\d*(\.\d+)?$/));
				if(valid==null ){
						document.getElementById(id+itr).value=reqtAmt.substring(0,reqtAmt.length-1);
					
				}
			}
		}
		
		   function isNumberKey(evt){
				var charCode = (evt.which) ? evt.which : evt.keyCode;
				if (charCode != 46 && charCode > 31 && (charCode < 48 || charCode > 57))
				return false;
				return true;
			}

			function addRowToMaterialTable1(data,desc){
			    //alert("addRowToMaterialTable1-----"+JSON.stringify(data)+"@@@@@@@@---------"+desc);

				var tbl 		= document.getElementById('materialTbl');
				var iteration	= tbl.rows.length;	
				//alert("**iteration---"+iteration);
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
				var textNode = document.createTextNode(data.desc);
				el1.appendChild(textNode);
				
				var el1h = document.createElement('input');
				el1h.type="hidden";
				el1h.id="materialDesc"+ iteration;
				el1h.name="materialDesc"+ iteration;
				el1h.value=data.desc;
				cell1.appendChild(el1h);
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(3);
				var el2=document.createElement("div");
				el2.id="UOM1h"+iteration;
				el2.name="UOM1h"+iteration;
				var textNode = document.createTextNode(data.uomDesc);
				el2.appendChild(textNode);
				
				var el2h = document.createElement('input');
				el2h.type="hidden";
				el2h.id="UOM"+ iteration;
				el2h.name="UOM"+ iteration;
				el2h.value=data.uomDesc;
				cell2.appendChild(el2h);
				cell2.appendChild(el2);
				
				var cell11 = row.insertCell(4);
				var el11=document.createElement("div");
				el11.id="expDate1h"+iteration;
				el11.name="expDate1h"+iteration;
				var textNode = document.createTextNode(data.expDate);
				el11.appendChild(textNode);
				var el11h = document.createElement('input');
				el11h.type="hidden";
				el11h.id="expDate"+ iteration;
				el11h.name="expDate"+ iteration;
				el11h.value=data.expDate;
				cell11.appendChild(el11h);
				cell11.appendChild(el11);
				
				var el11sd=document.createElement('input');
				el11sd.type="hidden";
				el11sd.id="storeDesc"+iteration;
				el11sd.name="storeDesc"+iteration;
				var textNode = document.createTextNode(data.storeDesc);
				el11sd.appendChild(textNode);
				
				var el0sdh = document.createElement('input');
				el0sdh.type="hidden";
				el0sdh.id="storeId"+ iteration;
				el0sdh.name="storeId"+ iteration;
				el0sdh.value=data.storeId;
				cell2.appendChild(el0sdh);
				cell2.appendChild(el11sd);
				
				var cell3 = row.insertCell(5);
				var el3=document.createElement("div");
				el3.id="quantOnHand1"+iteration;
				el3.name="quantOnHand1"+iteration;
				var textNode = document.createTextNode(data.exisMrp);
				el3.appendChild(textNode);
				
				var el3h = document.createElement('input');
				el3h.type="hidden";
				el3h.id="quantOnHand"+ iteration;
				el3h.name="quantOnHand"+ iteration;
				//alert(data.exisMrp);
				el3h.value=data.exisMrp;
				cell3.appendChild(el3h);
				cell3.appendChild(el3);
				
	
				if(data.reqdQuant!=null){
					var cell5 = row.insertCell(6);
					var el5=document.createElement("input");
					el5.type = "text";
					el5.id="reqdQuant"+iteration;
					el5.name="reqdQuant"+iteration;
					//var textNode = document.createTextNode(data.reqdQuant);
					el5.setAttribute('class','input_field_medium validate[optional]');
					
				    el5.value=data.reqdQuant;
					//cell5.appendChild(textNode);
					cell5.appendChild(el5);
					
					var el6h = document.createElement('input');
					el6h.type="hidden";
					el6h.id="stockId"+ iteration;
					el6h.name="stockId"+ iteration;
					el6h.value=data.stockId;
					cell5.appendChild(el6h);
					var el10h = document.createElement('input');
					el10h.type="hidden";
					el10h.id="mDocId"+ iteration;
					el10h.name="mDocId"+ iteration;
					el10h.value=data.mDocId;
					cell5.appendChild(el10h);
				
				
				}
				else{
					var cell5 = row.insertCell(6);
					var el5=document.createElement("input");
					el5.type = 'text';
					el5.id="reqdQuant"+iteration;
					el5.name="reqdQuant"+iteration;
					el5.setAttribute('class','input_field_medium validate[optional]');
					el5.setAttribute("onkeypress","return isNumberKey(event)");
					//el5.onkeyup = function(event){allowOnlyFloatNumbers("reqdQuant",iteration,event.target.value)};
					el5.value="";
					cell5.appendChild(el5);
					var el10h = document.createElement('input');
					el10h.type="hidden";
					el10h.id="mDocId"+ iteration;
					el10h.name="mDocId"+ iteration;
					el10h.value=data.mDocId;
					cell5.appendChild(el10h);
				
				}
				
				
				//alert("excel===>"+document.getElementById('saveExcel').value);
			/*	var cell10 = row.insertCell(7);
				var el10=document.createElement("div");
				el10.id="mDocId1h"+iteration;
				el10.name="mDocId1h"+iteration;
				el10.style.display="none";
				var textNode = document.createTextNode(data.mDocId);
				el10.appendChild(textNode);
				var el10h = document.createElement('input');
				el10h.type="hidden";
				el10h.id="mDocId"+ iteration;
				el10h.name="mDocId"+ iteration;
				el10h.value=data.mDocId;
				cell10.appendChild(el10h);
				cell10.appendChild(el10);
				*/
				
			
				
				
				if(!data.disableDelete){
						var cell9 = row.insertCell(7);
						var el9 = document.createElement('img');
						el9.id = iteration;
						el9.name = 'del'+iteration;
						el9.src="images/delete.png";
						el9.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
						cell9.appendChild(el9);		
						
				}
				
				
				
				document.getElementById("matTblLength").value=iteration;
			}
			
			function addRowToMaterialTableIfNoStock(matId,desc){
				//alert("second addRowToMaterialTableIfNoStock");
			//	alert(desc);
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
				var textNode = document.createTextNode(matId);
				el0.appendChild(textNode);
				var el0h = document.createElement('input');
				el0h.type="hidden";
				el0h.id="materialName"+ iteration;
				el0h.name="materialName"+ iteration;
				el0h.value=matId;
				cell0.appendChild(el0h);
				cell0.appendChild(el0);
				
				var cell1 = row.insertCell(2);
				//alert("gopi");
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
				
				//alert(.mDocId);
				//alert(JSON.stringify(data));
				var el10h = document.createElement('input');
				el10h.type="hidden";
				el10h.id="mDocId"+ iteration;
				el10h.name="mDocId"+ iteration;
				//el10h.value=data.mDocId;
				cell1.appendChild(el10h);
				
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(3);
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
				
				var cell3 = row.insertCell(4);
				var el3=document.createElement("div");
				el3.id="quantOnHand1"+iteration;
				el3.name="quantOnHand1"+iteration;
				var textNode = document.createTextNode("0");
				el3.appendChild(textNode);
				
				var el3h = document.createElement('input');
				el3h.type="hidden";
				el3h.id="quantOnHand"+ iteration;
				el3h.name="quantOnHand"+ iteration;
				el3h.value="";
				cell3.appendChild(el3h);
				cell3.appendChild(el3);
				
				
				
				var cell5 = row.insertCell(5);
				var el5=document.createElement("input");
				el5.type = 'text';
				el5.id="reqdQuant"+iteration;
				el5.name="reqdQuant"+iteration;
				el5.setAttribute('class','input_field_medium validate[required]');
				el5.setAttribute("onkeypress","return isNumberKey(event)");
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
				getUOM(matId,iteration);
				
				
				/* var cell10 = row.insertCell(7);
				var el10=document.createElement("div");
				el10.id="mDocId1h"+iteration;
				el10.name="mDocId1h"+iteration;
				var textNode = document.createTextNode(data.mDocId);
				el10.appendChild(textNode);
				var el10h = document.createElement('input');
				el10h.type="hidden";
				el10h.id="mDocId"+ iteration;
				el10h.name="mDocId"+ iteration;
				el10h.value=data.mDocId;
				cell10.appendChild(el10h);
				cell10.appendChild(el10)
				 
				

				
				var cell11 = row.insertCell(8);
				var el11=document.createElement("div");
				el11.id="expDate1h"+iteration;
				el11.name="expDate1h"+iteration;
				var textNode = document.createTextNode(data.expDate);
				el11.appendChild(textNode);
				var el11h = document.createElement('input');
				el11h.type="hidden";
				el11h.id="expDate"+ iteration;
				el11h.name="expDate"+ iteration;
				el11h.value=data.expDate;
				cell11.appendChild(el11h);
				cell11.appendChild(el11) */
				
				
			}
			function getUOM(materialId,itr){
				//alert("Bimal");
				$.ajax({
						type: "POST",
						url: "indentWLAction.do?dispatch=getUOM&materialId="+materialId,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById('UOM1h'+itr).innerHTML=data.uomDesc;
									document.getElementById('UOM'+itr).value=data.uom;
								//	alert("data="+data.uomDesc+"===="+data.uom);
								});
							}
						}
					});
			}
			function calculateCheckedRowCount(i){
				var matTblLength = document.getElementById("matTblLength").value;
				var count = document.getElementById('checkedRowCount').value;
				if(document.getElementById('check'+i).checked){
					//bimal
					$('#reqdQuant'+i).addClass('input_field_medium validate[required]');
					count = parseInt(count)+1;
					if(matTblLength==count){
						document.getElementById("checkboxall").checked=true;
					}
				}else{
					//bimal
					$('#reqdQuant'+i).removeClass('input_field_medium validate[required]');
					count = parseInt(count)-1;
					document.getElementById("checkboxall").checked=false;
				}
				document.getElementById('checkedRowCount').value = count
			}
		
			function disableMenuItems1(){
				if(document.getElementById("fromStore").value!=''){
					$("#fromStore option[value='"+document.getElementById("fromStore").value+"']").attr("selected","selected");
					$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
					
				}else if(document.getElementById("toStore").value!=''){
					$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("selected","selected");
					$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("disabled","disabled");
				}
			}
	function loadValues() {
		
		<%	Integer usernamee			=	0;	
	      	Integer usernamee2			=	0;	
		HttpSession userses		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
		if(userr != null && userr.getMasterLocationTbl()!=null && userr.getMasterLocationTbl().getLocationId()!=null) {
			usernamee 			=	userr.getMasterLocationTbl().getLocationId();
		}
		if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
			usernamee2 			=	userr.getMasterStoreTbl().getStoreId(); 
		}
		if(usernamee!= null && usernamee>0) { %>	
			$("#location").val('<%=usernamee%>');
			$("#location option[value='"+document.getElementById("location").value+"']").attr("selected","selected");
			$("#location option[value!='"+document.getElementById("location").value+"']").attr("disabled","disabled");

    <%	}%>
	   <%  if(usernamee2!= null && usernamee2>0) { %>	
			<%-- $("#fromStore").val('<%=usernamee2%>'); --%>
			$("#toStore option[value='<%=usernamee2%>']").attr("disabled","disabled");
			disableMenuItems1();
    <%	}%>
	
				<% 				
				if(request.getAttribute("itemBean1") != null && !request.getAttribute("itemBean1").equals("")) {
						itemBean1 = (ArrayList<MaterialTransferItemTbl>)request.getAttribute("itemBean1");
						System.out.println("issueBeanList123-----------"+itemBean1.size());
						int ep = 1;
						for(MaterialTransferItemTbl itemTbl : itemBean1) {
							if(ep==1){
								System.out.println("-------itemBean1-----"+itemBean1);
									if(itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=null && itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=""){%>
										$("#fromStore option[value='<%=itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreId()%>']").attr("selected",true);
										$("#fromStore option[value!='<%=itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreId()%>']").attr("disabled","disabled");
								<%	}if(itemTbl!=null && itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=null && itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=""){%>
										$("#toStore option[value='<%=itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreId()%>']").attr("selected",true);
										$("#toStore option[value!='<%=itemTbl.getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreId()%>']").attr("disabled","disabled");
								<%	}if(itemTbl.getMaterialTransferHeaderTbl().getTransferHeaderId()!=null){System.out.println("hiii------------"+itemTbl.getMaterialTransferHeaderTbl().getTransferHeaderId()); %>
										document.getElementById("transferHeaderId").value=	'<%=itemTbl.getMaterialTransferHeaderTbl().getTransferHeaderId()%>';
								<%	}if(itemTbl!=null && itemTbl.getMaterialTransferHeaderTbl().getLoginBy()!=null){%>
										document.getElementById("loginBy").value		=	'<%=itemTbl.getMaterialTransferHeaderTbl().getLoginBy()%>';
										<%	}if(itemTbl!=null && itemTbl.getRemarks()!=null){%>
										document.getElementById("transferRemarks").value		=	'<%=itemTbl.getRemarks()%>';
								<%} if(itemTbl!=null && itemTbl.getMaterialTransferHeaderTbl()!=null && itemTbl.getMaterialTransferHeaderTbl().getApprovedBy()!=null){ %>
										document.getElementById("loginUserBy").value		=	'<%=itemTbl.getMaterialTransferHeaderTbl().getApprovedBy()%>';
										document.getElementById("aproID").style.display='table';
								<%} if(itemTbl!=null && itemTbl.getMaterialTransferHeaderTbl()!=null && itemTbl.getMaterialTransferHeaderTbl().getCancelReason()!=null){ %>
										//document.getElementById("cancelReason").value		=	'<%=itemTbl.getMaterialTransferHeaderTbl().getCancelReason()%>';
										//document.getElementById("aproID").style.display='table';
							<% 		}else{
										if(request.getAttribute("buttonText").equals("Approved")){ 
											if(user!=null && user.getEmpDetailsTbl()!=null){ %>
												document.getElementById("loginUserBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
												document.getElementById("aproID").style.display='table';
											    document.getElementById("cancelReason").style.display='table';
									<%  	} 
										}
									}
							} %>
							 addRowToItemTbl();
							document.getElementById("transferItemId<%=ep%>").value = '<%=itemTbl.getTransferItemId()%>';
							//alert("befoe itemTbl");
						<%	if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null ) {
						       System.out.println("-----materialID----"+itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
								
						%>
								document.getElementById("materialID<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
								document.getElementById("materialID<%=ep%>").readOnly = true;
								getBatchByMaterialId(document.getElementById("materialID<%=ep%>").innerHTML,<%=ep%>);

						<%	}if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl()!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) { System.out.println("-----materialDesc----"+itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc());	%>
							//alert('desc');
								document.getElementById("materialDesc<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
								
								document.getElementById("materialDesc<%=ep%>").readOnly = true;
						<%	}if(itemTbl!=null && itemTbl.getUom() != null) { 	%>
								document.getElementById("uom<%=ep%>").value = '<%=itemTbl.getUom()%>';
								document.getElementById("uom<%=ep%>").readOnly = true;
						
						<%	}if(itemTbl!=null && itemTbl.getQty() != null) { 	%>
							//alert('uom');
								document.getElementById("Quantity<%=ep%>").value = '<%=itemTbl.getQty()%>';
						
						<%	}
							ep++;
						}
						
					}else{
					             
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
							document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
					<%  } 
					}
				if(request.getAttribute("Alert")!=null && !request.getAttribute("Alert").equals("")){%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Update MRP', 
						message:  '<%=request.getAttribute("Alert")%>', 
						timeout:   5000 
					});
					return false;
			<%	}
				%>
			 <%        
						if(request.getAttribute("reconciliationItemsBean") != null && !request.getAttribute("reconciliationItemsBean").equals("")) {
							reconciliationItemsBean = (ArrayList<InventoryBatchTbl >)request.getAttribute("reconciliationItemsBean");
							for(InventoryBatchTbl itemTbl : reconciliationItemsBean) {
								//System.out.println("*********StockReconciliation*********"+reconciliationItemsBean.size());
								%>
								document.getElementById('material').value='<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
								document.getElementById('location').value='<%=itemTbl.getMasterLocationTbl().getLocationId()%>';
								document.getElementById('itemBatchNo').value='<%=itemTbl.getBatchNo()%>';
								document.getElementById('reconciliationId').value='<%=itemTbl.getMaterialDocumentId()%>';
								document.getElementById('stockid').value='<%=itemTbl.getMaterialDocumentId()%>';
								
								 $("#fromStore").val('<%=itemTbl.getMasterStoreTbl().getStoreId()%>');
								 $("#toStore option[value='<%=itemTbl.getMasterStoreTbl().getStoreId()%>']").attr("disabled","disabled");
								
							<%}%>
							disableMenuItems1();
							addClickEvent();
							document.getElementById('add').disabled = true;
							
			             <%}%>		
	}
	function allCheckBox(){
	  var matTblLength = document.getElementById("matTblLength").value;
	  
	  for(var i=1;i<=matTblLength;i++){
		 // alert(i);
		if(document.getElementById("checkboxall").checked){
			document.getElementById("check"+i).checked=true;
			calculateCheckedRowCount(i);
		 }else{
			document.getElementById("check"+i).checked=false;
			calculateCheckedRowCount(i);
		 }
	  }
	}
			
	function Timer(){
		 document.getElementById("toStoreClearButton").click();
	}
	
	function storefunnction(){
		var x=document.getElementById("location").value;	
		if(x==""){
			jQuery.blockUI( { 
							theme:     true, 
							title:    'TO Store', 
							 message:  "please select Location",
							timeout:   3000 
						});
		}
	}
	 function checkPrintCheckBox(){
				var a	=	document.getElementById('matTblLength').value;
				var b;
				for(b=1;b<=a;b++){
					if(document.getElementById('check'+b).checked) {
						return true;
					}
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Update MRP', 
					message:  'Please Check At Least One CheckBox', 
					timeout:   3000 
				});
				return false;
	}
	function closeNoramlProcedure(){
		//alert("closeNoramlProcedure"+document.getElementById('approveFlag').value);
		/*if(document.getElementById('approveFlag').value=="true"){
				document.getElementById('uploadToExcel').disabled=false;
			}*/
		if(document.getElementById('uploadToExcel').checked){
			
					$('#fromStore').removeClass("validate[required]");
					$('#fromStore').addClass("validate[optional]");
					$('#location').removeClass("validate[required]");
					$('#location').addClass("validate[optional]");
			document.getElementById('add').style.display='none';
			document.getElementById('uploadExcelTr').style.display='table-row';
		}else{
					$('#fromStore').removeClass("validate[optional]");
					$('#fromStore').addClass("validate[required]");
					$('#location').removeClass("validate[optional]");
					$('#location').addClass("validate[required]");
			document.getElementById('add').style.display='table-row';
			document.getElementById('uploadExcelTr').style.display='none';
			
		}
	}	
function validator(){
		var fl = document.getElementById('file');
		fl.onchange = function(e){ 
			var ext = this.value.match(/\.(.+)$/)[1];
			if(!(ext=='xls' || ext=='xlsx')){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Update MRP', 
					message:  'Please Upload a valid format', 
					timeout:   3000 
				});
				this.value='';
			}
			
		};
		document.getElementById('file').value=fl;
	}	
		</script>
		</head>
		<body>
			<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Update MRP</h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="updateMrpAction.do" method="post"  > 
					<table width="100%" border="0">
						
						<tr style="display:none">
							<td width="50%" align="right"> To Sub Store<span class="mandatory">*</span></td>
							<td>
								<select name="toStore" id="toStore" class=" input_field_ldropdown validate[required]" onchange="resetAutocomplete()">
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
								<a href="fromStoreToStore.do" id='toStoreClearButton'><input type="button" value="Clear"></a> 
							</td>	

                            <tr>
							<td align="right">Location<span class="mandatory">*</span></td>
					         <td>
								<select name="location" id="location" style="background-color: #ECF6C3;width:180px;" class=" input_field_ldropdown validate[required]" onchange="resetAutocomplete()" >
								<option value="">Select</option>
								<%	try {
										Hashtable ht		= 	util.getLocationList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
							<%				}
										}ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>	
								</select>
							</td>
                            </tr>							
						</tr>
					    <tr  style="display:none;">
							<td width="50%" align="right" >Store<span class="mandatory"></span></td>
							<td>
								<select name="fromStore" id="fromStore" class=" input_field_ldropdown validate[optional]" onchange="disableMenuItems1()">
									<option value="">Select</option>
								 <% try {	    
												Hashtable ht		= 	util.getFromStoreBasedOnLoc1(locId3);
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
							<td width="50%" align="right" >Material<span class="mandatory">*</span></td>
							<td>
								
								<input type="text" id="material" name="material"  class="input_field_medium"onkeypress="storefunnction();" value=""/>
								<input type="hidden" id="materialD" name="materialD" class="input_field_medium" value=""/>
								<input type="hidden" id="materialTypeID" name="materialTypeID" value=""/>
								<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues()"/>
								<input type="button" id="add" name="add" value="Add" />
								<%if(request.getAttribute("reconciliationItemsBean") != null && !request.getAttribute("reconciliationItemsBean").equals("")) {
									reconciliationItemsBean = (ArrayList<InventoryBatchTbl>)request.getAttribute("reconciliationItemsBean");%>
									<!-- <input type="checkbox" id="uploadToExcel" name="uploadToExcel" checked="return false">Excel -->
								<%}else{%>
								<span style="display:none;">
									<input  type="checkbox" id="uploadToExcel" name="uploadToExcel" onclick ="closeNoramlProcedure()">Excel
								</span>
								<%}%>
								
							</td>
							
						</tr>
						<tr id="uploadExcelTr" name="uploadExcelTr" style="display:none;">
								<td align="right">
									<span id="id_excel" >Excel : <span class="mandatory">*</span></span>
								</td>
								<td class="fileUpload btn">
									<input type="file" name="file" id="file" onclick='validator()'/>
									<input name="approveExcelFlag" id="approveExcelFlag" type="hidden" value="false" />
									<input type='submit' style="margin-left:-48px;" id='saveExcel' name='saveExcel' value='Export' class="addPointerEvents" onclick="set('saveFromExcelSheet')">
								</td>
						</tr>
						<tr style="display:none">
						<td align="right">Include Zero Stock</td>
							<td><input type="checkbox" id="zerostock" name="zerostock">
							</td>
						</tr>
						<tr style="display:none">
						   <td width="50%" align="right" >Indented By<span class="mandatory">*</span></td>
					   <td>
					   <input type="text" id="loginBy" size="11" name="loginBy" class="input_field_medium" readonly="true"/>
					   </td>
						</tr>
					
					
					<tr id ="aproID" style="display:none">
					   <td width="50%" align="right" >Login By<span class="mandatory">*</span></td>
					   <td><input type="text" id="loginUserBy" name="loginUserBy" class="input_field_medium validate[required]" readonly="true"/></td>
					</tr>
						<tr>
							<td colspan="2">
								<table id="materialTbl" width="100%">
									<thead>
										<tr class="hder" >
										<th width="8%">Check All<input type="checkbox" id="checkboxall" name="checkboxall" value="" onclick='allCheckBox();'></th>
										<th>Material Id</th>
										<th>Description</th>
										<th>Batch No.</th>
										<th>Expiry Date</th>
										<th width="15%" style="display:none;">Store</th>
										<th width="15%">Previous MRP</th>
										<th>Update MRP</th>
											
										<th>Delete</th>
										<th style="display:none;">Matrial Doc Id</th>
									
									</tr>
									</thead>
									<input name="matTblLength" id="matTblLength" type="hidden" value="0" />
								</table>
							</td>
						</tr>	
					</table>
				    <table width="100%">
						<tr>
						
							<th class="tblFooters" align="right"  colSpan="7">
						
											
						    <%if(request.getAttribute("reconciliationItemsBean") != null && !request.getAttribute("reconciliationItemsBean").equals("")) {
						    	reconciliationItemsBean = (ArrayList<InventoryBatchTbl>)request.getAttribute("reconciliationItemsBean");%>
								<input name="approveFlag" type="hidden" value="true" />
								<input name="approve" type="hidden" id="approve" value="Approve" onclick="set('updateMrp');return checkPrintCheckBox();"/>
							<%}else{%>
									<input name="approveFlag" type="hidden" value="false" />
									<input name="save" type="button" id="save" value="Save" onclick="set('updateMrp');return checkPrintCheckBox();"/>
									<input name="ret" type="button" id="ret" value="Reset" onclick="resetTable();"/> 
							<%}%>
							
						 
						 
						 
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="plant" id="plant"/>
								<input type="hidden" id="photVal" name="photVal"/>
								<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
								<input type="hidden" name="transferHeaderId" id="transferHeaderId"/>
								<input type="hidden" name="transferItemId" id="transferItemId"/>
                                <input type="hidden" name="stockid" id="stockid"/>
								<input type="hidden" name="reconciliationId" id="reconciliationId"/>
								<input type="hidden" name="itemBatchNo" id="itemBatchNo"/>
				
								
							</th>
						</tr>
						 <td><input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' /></td>
					</table>
				</form>
			</div>
			</div>
		</body>
	</html>
