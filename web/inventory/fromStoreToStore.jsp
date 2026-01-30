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
<%@ page import="com.cgsl.neura.bean.StoreUserAssignTbl"%>
<% Utility util = Utility.getInstance(); 
	MaterialTransferItemTbl issueBean	= null;
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<MaterialTransferItemTbl> itemBean1 = new ArrayList<MaterialTransferItemTbl>();
	String url = request.getRequestURL().toString();
	String urlPath = request.getContextPath();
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
		
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
			
				if(target=='disapproveTransferIndent'){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Create Indent', 
						message:  'Select reason for disapprove', 
						timeout:   2000 
					});	
					return false;
				}
				document.saveForm.dispatch.value=target;		
			}
		
			
	function addRowToItemTbl(){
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
    var index = parseInt(event); // Ensure it's a number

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
                    var tbl = document.getElementById('materialTbl');
                    var length = tbl.rows.length;

                    if (length > 1) {
                        tbl.deleteRow(index); // Delete the row at index

                        // Update all remaining rows' indexes
                        for (var i = index; i < length - 1; i++) { // Adjust loop limit
                            var j = i;
                            
							 document.getElementById('check' + (i + 1)).id = 'check' + j;
                            document.getElementById('materialName1h' + (i + 1)).id = 'materialName1h' + j;
                            document.getElementById('materialName' + (i + 1)).id = 'materialName' + j;
                            document.getElementById('materialDesc1h' + (i + 1)).id = 'materialDesc1h' + j;
                            document.getElementById('materialDesc' + (i + 1)).id = 'materialDesc' + j;
                            document.getElementById('UOM1h' + (i + 1)).id = 'UOM1h' + j;
                            document.getElementById('UOM' + (i + 1)).id = 'UOM' + j;
							document.getElementById('quantOnHand1' + (i + 1)).id = 'quantOnHand1' + j;
                            document.getElementById('quantOnHand2' + (i + 1)).id = 'quantOnHand2' + j;
                            document.getElementById('quantOnHand' + (i + 1)).id = 'quantOnHand' + j;
                            document.getElementById('reqdQuant' + (i + 1)).id = 'reqdQuant' + j;
							
							document.getElementById('check' + j).name = 'check' + j;
							document.getElementById('materialName1h' + j).name = 'materialName1h' + j;
                            document.getElementById('materialName' + j).name = 'materialName' + j;
                            document.getElementById('materialDesc1h' + j).name = 'materialDesc1h' + j;
                            document.getElementById('materialDesc' + j).name = 'materialDesc' + j;
                            document.getElementById('UOM1h' + j).name = 'UOM1h' + j;
                            document.getElementById('UOM' + j).name = 'UOM' + j;
							 document.getElementById('quantOnHand1' + j).name = 'quantOnHand1' + j;
                            document.getElementById('quantOnHand2' + j).name = 'quantOnHand2' + j;
                            document.getElementById('quantOnHand' + j).name = 'quantOnHand' + j;
                            document.getElementById('reqdQuant' + j).name = 'reqdQuant' + j;
							
							document.getElementById((i + 1)).id = j;
							document.getElementById(j).name								=	'del' + j;
                            document.getElementById(j).onclick = function(event) {
                                deleteRecordFromMaterialTable(event.target.id);
                            };
                        }

                        document.getElementById('matTblLength').value = length - 2;
                    }
                    $(this).remove();
                }
            },
            close: function (event, ui) {
                $(this).remove();
                if (document.getElementById('matTblLength').value != 0) {
                    document.getElementById(index).onclick = function(event) {
                        deleteRecordFromMaterialTable(event.target.id);
                    };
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
			/*function resetAutocomplete() {
				$("#material").autocomplete("destroy");
				autocompleteFun();
			}*/
			function autocompleteFun(){
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#material" ).autocomplete({
					//alert('in');
					minLength: 3,
					//source: "ajaxAction.do?dispatch=searchIndentMaterials",
					source: "ajaxAction.do?dispatch=searchIndentMaterialsFromToStore&toStoreId="+document.getElementById("toStore").value,
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #material ").val( ui.item.id );
						$(" #materialD ").val( ui.item.name );
						$(" #materialTypeID ").val( ui.item.matType );
						$(" #FromSubStoreQty ").val( ui.item.quantity );
						if(ui.item.quantity<=0){
							var ok=confirm("There is no stock for this Material in To Store do you want to continue?");
							if(ok){
								document.getElementById("material").readOnly=true;
								//alert(ui.item.quantity);
								$(" #material ").val( ui.item.id );
								$(" #FromSubStoreQty ").val( ui.item.quantity );
								$(" #materialD ").val( ui.item.name );
								$(" #materialTypeID ").val( ui.item.matType );
							}
							else{
								document.getElementById("material").value="";
								document.getElementById("material").readOnly=false;
							}
						}else if (ui.item.quantity=='no material'){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Transfer Issue', 
								message:  'There is no Material in To Store', 
								timeout:   2000 
							});
							document.getElementById("material").value="";
							document.getElementById("material").readOnly=false;
							return false;
							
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
					var qty;
					if(item.quantity>=0){
						qty= item.quantity;
						return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name +"-"+qty+"</a>" )
					.appendTo( ul );
					}else{
						qty='';
						return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name +"</a>" )
					.appendTo( ul );
					}
					
					
				};
			}
			
			function resetServiceValues(){
				document.getElementById("material").value='';
				document.getElementById("material").readOnly=false;
				document.getElementById("materialD").value='';
				document.getElementById("materialTypeID").value='';
			}
			
			$('#add').live('click', function (event){
				if(document.getElementById("material").value==''){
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
				} else if(document.getElementById("toStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Transfer Issue', 
						message:  'Please select To Store', 
						timeout:   2000 
					});
					return false;
				}else{
					if(document.getElementById("matTblLength").value != 0){
						var length = document.getElementById('matTblLength').value;
						var matid	=	document.getElementById("material").value;
						var i;
						for(i=1;i<=parseInt(length);i++){
							var materialId	=	document.getElementById('materialName'+i).value;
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
					if(document.getElementById("toStore").value=="MG02"){
						if(document.getElementById("materialTypeID").value!="ZGEN"){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Transfer Issue', 
								message:  'This Material cannot be indented from This store', 
								timeout:   2000 
							});
							return false;
						}
					}else if(document.getElementById("toStore").value=="MG01"){
						if(document.getElementById("materialTypeID").value=="ZGEN"){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Transfer Issue', 
								message:  'This Material cannot be indented from This store', 
								timeout:   2000 
							});
							return false;
						}
					}
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForStoS&material="+document.getElementById("material").value+"&store="+document.getElementById("fromStore").value,
						dataType:"json",
						success: function(data){
							//alert(JSON.stringify(data.Messages.length) );
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									
									addRowToMaterialTable1(data,document.getElementById("materialD").value,document.getElementById('FromSubStoreQty').value);
									resetServiceValues();
					               // addRowToCrossMatchTbl();
								     var matTblLength=document.getElementById("matTblLength").value;
								    //getBatchByMaterialId(document.getElementById("materialName"+matTblLength).value,document.getElementById("fromStore").value,document.getElementById("matTblLength").value);
									
								});
							}else{	
							
								addRowToMaterialTableIfNoStock(document.getElementById("material").value,document.getElementById("materialD").value,document.getElementById('FromSubStoreQty').value,document.getElementById('FromSubStoreQty').value);
								resetServiceValues();
							}
						}
					});
				}
				
			});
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

			function addRowToMaterialTable1(data,desc,frmQty){
			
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
				el3h.value=data.quant;
				cell3.appendChild(el3h);
				cell3.appendChild(el3);
				
				var cellF3 = row.insertCell(5);
				var elF3=document.createElement("div");
				elF3.id="quantOnHand2"+iteration;
				elF3.name="quantOnHand2"+iteration;
				var textNode;
					if(frmQty != '' && frmQty != 0){
					textNode =  document.createTextNode(frmQty);
					}else{
						textNode =  document.createTextNode("0");
					}
				
				elF3.appendChild(textNode);
				cellF3.appendChild(elF3);
				
				
				
				var cell5 = row.insertCell(6);
                var el5 = document.createElement("input");
                el5.type = 'text';
                el5.id = "reqdQuant" + iteration;
                el5.name = "reqdQuant" + iteration;
                el5.setAttribute('class', 'input_field_medium validate[required,custom[onlyNumbers]]');
                el5.onkeypress = function(event) {
                var char = String.fromCharCode(event.which);
                if (!/[\d]/.test(char) || this.value.length >= 10) {
                event.preventDefault(); 
                }
                };
                el5.value = "";
                cell5.appendChild(el5);
				
				var cell9 = row.insertCell(7);
				var el9 = document.createElement('img');
				el9.id = iteration;
				el9.name = 'del'+iteration;
				el9.src="images/delete.png";
				el9.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
				cell9.appendChild(el9);
				document.getElementById("matTblLength").value=iteration;
				
			}
			
			function addRowToMaterialTableIfNoStock(matId,desc,frmQty){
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
				
				var cellF3 = row.insertCell(5);
				var elF3=document.createElement("div");
				elF3.id="quantOnHand2"+iteration;
				elF3.name="quantOnHand2"+iteration;
				var textNode;
					if(frmQty != '' && frmQty != 0){
					textNode =  document.createTextNode(frmQty);
					}else{
						textNode =  document.createTextNode("0");
					}
				
				elF3.appendChild(textNode);
				cellF3.appendChild(elF3);
				
				
				
				var cell5 = row.insertCell(6);
				var el5=document.createElement("input");
				el5.type = 'text';
				el5.id="reqdQuant"+iteration;
				el5.name="reqdQuant"+iteration;
				el5.setAttribute('class', 'input_field_medium validate[required,custom[onlyNumbers]]');
                el5.onkeypress = function(event) {
                var char = String.fromCharCode(event.which);
                if (!/[\d]/.test(char) || this.value.length >= 10) {
                event.preventDefault(); 
                }
                };
				el5.value="";
				cell5.appendChild(el5);
				
				var cell9 = row.insertCell(7);
				var el9 = document.createElement('img');
				el9.id = iteration;
				el9.name = 'del'+iteration;
				el9.src="images/delete.png";
				el9.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
				cell9.appendChild(el9);
				document.getElementById("matTblLength").value=iteration;
				getUOM(matId,iteration);
				
			}
			function getUOM(materialId,itr){
				$.ajax({
						type: "POST",
						url: "indentWLAction.do?dispatch=getUOM&materialId="+materialId,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById('UOM1h'+itr).innerHTML=data.uomDesc;
									document.getElementById('UOM'+itr).value=data.uom;
								});
							}
						}
					});
			}
			function calculateCheckedRowCount(i){
				var matTblLength = document.getElementById("matTblLength").value;
				var count = document.getElementById('checkedRowCount').value;
				if(document.getElementById('check'+i).checked){
					count = parseInt(count)+1;
					if(matTblLength==count){
						document.getElementById("checkboxall").checked=true;
					}
				}else{
					count = parseInt(count)-1;
					document.getElementById("checkboxall").checked=false;
				}
				document.getElementById('checkedRowCount').value = count;
			}
			$('#save').live('click', function (event) {
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
				$('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 3000);
				var length = document.getElementById('matTblLength').value;
				var count = document.getElementById('checkedRowCount').value;
				for(i=1;i<=length;i++){
					
					if(document.getElementById('check'+i).checked){
						$('#reqdQuant'+i).addClass("validate[optional,custom[onlyNumbers]]");
						$('#reqdQuant'+i).removeClass("validate[required,custom[onlyNumbers]]");
					}else{
						$('#reqdQuant'+i).removeClass("validate[required,custom[onlyNumbers]]");
						$('#reqdQuant'+i).addClass("validate[optional,custom[onlyNumbers]]");
					}
				}
				
				//checking indent acknowledged or not
				var fromStore = document.getElementById("fromStore").value;
				var toStore = document.getElementById("toStore").value
				var status;
				var toStoreStatus;
				$.ajax({
					type: "POST",
					url: "fromStoreToStoreAction.do?dispatch=searchTransferApproveStatus&fromStore="+fromStore+"&toStore="+toStore,
					dataType:"json",
					success: function(data){
						var pendingAck = false;
						if(data.Messages.length>0){
							$.each(data.Messages, function(i,data){
								status = data.status;
								toStoreStatus =data.toStoreStatus;
								console.log("status---------------"+status);
								if(status != null && (status.trim()==="Issued" || status.trim()==="Partial Issued") && toStoreStatus  != null && toStoreStatus.trim()==="intrasit"){
									pendingAck =true;
								}
							});
						}			
							//	var flag = $("#saveForm").validationEngine('validate');
						    if(pendingAck){
									//alert("in side dialog");
								$('<div></div>').appendTo('body')
								.html('<div><h6><br>Previous Indents are Pending for Acknowledge. Do You Still Want to Continue?</h6></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Yes: function () {
													if(parseInt(count)>0){
															if(parseFloat(length)>0){
																for(var i=1;i<=length;i++){
																	if(document.getElementById('check'+i).checked){
																		var returnQuantity	=	document.getElementById('reqdQuant'+i).value;
																		if(returnQuantity==0){ 
																			jQuery.blockUI( { 
																			theme:     true, 
																			title:    'Indent Transfer', 
																			message:  'Issued quantity should not be Zero or Empty', 
																			timeout:   2000 
																			});
																			return false;
																		}
																	}else{
																		$('#reqdQuant'+i).removeClass("validate[required]");
																		$('#reqdQuant'+i).addClass("validate[optional]");
																		document.getElementById("check"+i).checked=false;
																	}
																}
																
																var flag = $("#saveForm").validationEngine('validate');
																if(flag){
																	document.getElementById("save").disabled = true;
																	var jqxhr = $.post("fromStoreToStoreAction.do?dispatch=transferIndent",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
																					.done(function(responseText) { 
																						var temp	=	responseText.split("$");
																						
																						jQuery.blockUI( { 
																							theme:     true, 
																							title:    'Indent Transfer', 
																							message:  "Transfer Indent Raised with Indent Number :"+responseText, 
																							timeout:   2000 
																						});
																						var timer=setInterval(function () {Timer()}, 2000);
																						document.getElementById("save").disabled = false;
																					}) 
																}else{
																	document.getElementById("save").disabled = false;
																}
															}
													}else{
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Indent Transfer', 
															 message:  "please select atleast one row",
															timeout:   3000 
														});
														return false;
													}
											$(this).remove();
											
										},
										Cancel: function () {
											$(this).remove();
											document.saveForm.action = window.location.reload(true);
											$(this).dialog("close");
											
										},
										Acknowlege: function () {
											document.saveForm.action = ""+'<%=urlPath%>'+"/storeTransferapproveWL.do";
											document.saveForm.submit();
											$(this).remove();
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								});
							 }else{ 
								  if(parseInt(count)>0){
											if(parseFloat(length)>0){
												for(var i=1;i<=length;i++){
													if(document.getElementById('check'+i).checked){
														var returnQuantity	=	document.getElementById('reqdQuant'+i).value;
														if(returnQuantity==0){
															jQuery.blockUI( { 
															theme:     true, 
															title:    'Indent Transfer', 
															message:  'Issued quantity should not be Zero or Empty', 
															timeout:   2000 
															});
															return false;
														}
													}else{
														$('#reqdQuant'+i).removeClass("validate[required]");
														$('#reqdQuant'+i).addClass("validate[optional]");
														document.getElementById("check"+i).checked=false;
													}
												}
												
												var flag = $("#saveForm").validationEngine('validate');
												if(flag){
													document.getElementById("save").disabled = true;
													var jqxhr = $.post("fromStoreToStoreAction.do?dispatch=transferIndent",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
																	.done(function(responseText) { 
																		var temp	=	responseText.split("$");
																		
																		jQuery.blockUI( { 
																			theme:     true, 
																			title:    'Indent Transfer', 
																			message:  "Transfer Indent Raised with Indent Number :"+responseText, 
																			timeout:   2000 
																		});
																		var timer=setInterval(function () {Timer()}, 2000);
																		document.getElementById("save").disabled = false;
																	}) 
												}else{
													document.getElementById("save").disabled = false;
												}
											}
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Indent Transfer', 
											 message:  "please select atleast one row",
											timeout:   3000 
										});
										return false;
									}
							   }
								
							//});
						//}
					}
				});
			//end
				
			});
			
	function loadValues() {
		<%	Integer usernamee			=	0;	
		HttpSession userses		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
		if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
			usernamee 			=	userr.getMasterStoreTbl().getStoreId();
		   
		}if(usernamee!= null && usernamee>0) { %>	
			$("#fromStore").val('<%=usernamee%>');
			$("#toStore option[value='<%=usernamee%>']").attr("disabled","disabled");
			disableMenuItems1();
    <%	}else{%>
		disableMenuItems2();
	<%}%>
				<% if(request.getAttribute("itemBean1") != null && !request.getAttribute("itemBean1").equals("")) {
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
					} %>
					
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
	
			function disableMenuItems1(){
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
					
				}else if(document.getElementById("toStore").value!=''){
					$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("selected","selected");
					$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("disabled","disabled");
					
				}
				
			}
			function disableMenuItems2(){
				$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				<%
					
		
					ArrayList adda1=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",user.getUserId().toString()); 
					if(adda1!=null && adda1.size()>0){
						
						Iterator it1 = adda1.iterator();
						while(it1.hasNext()){
							StoreUserAssignTbl test1 = (StoreUserAssignTbl)it1.next();%>
							
							$("#fromStore option[value='"+<%=test1.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
			}
			
	function Timer(){
		 document.getElementById("toStoreClearButton").click();
	}
	
	function restrictEnter(event) {
	    if (event.key === 'Enter' || event.keyCode === 13) {
	        return false; // Prevents Enter key action
	    }
	    storefunnction(); // Call your existing function
	}
	function storefunnction(){
		var x=document.getElementById("toStore").value;	
		if(x==""){
			jQuery.blockUI( { 
							theme:     true, 
							title:    'TO Store', 
							 message:  "please select To Sub Store",
							timeout:   3000 
						});
		}
	}
	
	//Added by srikar for To Sub-Store conditions
	function combinedOnChange() {
    resetAutocomplete();
    handleSelectionChange();
    }
    function resetAutocomplete() {
	$("#material").autocomplete("destroy");
     autocompleteFun();
    }
    function handleSelectionChange() {
    var selectElement = document.getElementById('toStore');
    var selectedValue = selectElement.value;
	if(selectedValue==""){
		return false;
	}
    for (var i = 0; i < selectElement.options.length; i++) {
        var option = selectElement.options[i];
        if (option.value !== selectedValue && option.value !== "") {
            option.disabled = true; 
        } else {
            option.disabled = false; 
        }
    }
}
function dataDisabled(str1,name){
	
	$("#"+name+"  option[value='"+str1+"']").attr("disabled",true);
	$("#"+name+"  option[value!='"+str1+"']").attr("disabled",false);	
}
		</script>
		</head>
		<body>
			<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Store To Store</h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="fromStoreToStoreAction.do" method="post" > 
					<table width="100%" border="0">
						<tr>
							<td width="50%" align="right"> Requested by From Sub-Store<span class="mandatory">*</span></td>
							<td>
								<select name="fromStore" id="fromStore" class=" input_field_ldropdown validate[required]" onchange="dataDisabled(this.value,'toStore')" >
									<option value="">Select</option>
								 <% try {	    
												Hashtable ht		= 	util.getStoreList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												int locId1 = 	0;
                                                int storeId			=	0;
												String desc			=	"";
												 if(user.getMasterLocationTbl() != null) {
											locId1			=	user.getMasterLocationTbl().getLocationId();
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
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right"> To Sub-Store<span class="mandatory">*</span></td>
							<td>
								<select name="toStore" id="toStore" class=" input_field_ldropdown validate[required]" onchange="combinedOnChange()">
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
						<tr>
							<td width="50%" align="right" >Material<span class="mandatory">*</span></td>
							<td>
								<!-- <a id="afocus" href="javascript:PopupCenter('indentMaterialSFS.jsp','111',835,650,'search'); ">
								<!-- <a id="afocus" href="javascript:PopupCenter('indentMaterialSFS.jsp','111',835,650,'search'); ">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a> -->
								<input type="text" id="material" name="material"  class="input_field_medium" onkeypress="return restrictEnter(event);"  value=""/>
								<input type="hidden" id="materialD" name="materialD" class="input_field_medium" value=""/>
								<input type="hidden" id="FromSubStoreQty" name="FromSubStoreQty" class="input_field_medium" value=""/>
								<input type="hidden" id="materialTypeID" name="materialTypeID" value=""/>
								<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues()"/>
								<input type="button" id="add" name="add" value="Add" />
							</td>
						</tr>
						<tr>
						   <td width="50%" align="right" >Indented By<span class="mandatory">*</span></td>
					   <td>
					   <input type="text" id="loginBy" size="11" name="loginBy" class="input_field_medium" readonly="true"/>
					   </td>
						</tr>
						<tr>
					   <td width="50%" align="right">Remarks</td>
					   <td>
					   <textarea id="transferRemarks" name="transferRemarks" rows="2" cols="30" class=" input_field_ldropdown validate[optional]" ></textarea>
					   </td>
					</tr>
					<!--<tr  id ="cancelReason" style="display:none">
					   <td width="50%" align="right" >Disapprove Reason<span class="mandatory">*</span></td>
					   <td><input type="text" id="disapproveReason" name="disapproveReason" class="input_field_medium validate[required]"/></td>
					</tr> -->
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
										<th>Material ID</th>
										<th>Description</th>
										<th>UOM</th>
										<!--<th>Batch</th>-->
										<th width="12%">From Sub-Store</br>(Quantity On Hand)</th>
										<th width="12%">To Sub-Store</br>(Quantity On Hand)</th>
										<th>Quantity<span class="mandatory" >*</span></th>
										<!--<th>Batch No/Exp Date/Quantity On Hand/mrp</th>-->
										<th>Delete</th>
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
									<input name="issued" type="submit" value="Issued & Save" class="addPointerEvents" id="approved" onclick="set('issueTransferIndent')" />
							<!--		<input name="disapprove" type="button" value="Disapprove & Save" id="disapprove" onclick="set('disapproveTransferIndent')" /> -->
							<%	}
							} else{	%>
								<input name="save" type="button" class="addPointerEvents" id="save" value="Save" />
							 <%  }  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="plant" id="plant"/>
								<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
								<input type="hidden" name="transferHeaderId" id="transferHeaderId"/>
								<input type="hidden" name="transferItemId" id="transferItemId"/>
								
							</th>
						</tr>
					</table>
				</form>
			</div>
			</div>
		</body>
	</html>
