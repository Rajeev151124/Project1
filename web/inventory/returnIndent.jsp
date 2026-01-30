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
<%@ page import="com.cgsl.neura.bean.StockReturnItemTbl"%>
<%@ page import="com.cgsl.neura.bean.StockReturnHeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.StoreUserAssignTbl"%>
<% Utility util = Utility.getInstance(); HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<StockReturnItemTbl> itemList = null;
 %>

    <head>	
	      <style>
	 	.pointerEvents{
			pointer-events:none !important;
			}
	</style>
		<script>
			$(document).ready(function(){
				document.getElementById('checkedRowCount').value=0;
			// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Indent', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
			});
		
			function getSave(target){
				$('#disapproveReason').removeClass("validate[required]");
				$('#disapproveReason').addClass("validate[optional]");
				var length = document.getElementById('matTblLength').value;
				var count = document.getElementById('checkedRowCount').value;
				if(parseInt(count)>0){
					if(parseFloat(length)>0){
						var flag = $("#saveForm").validationEngine('validate');
						if(flag){
							$('.addPointerEvents').addClass('pointerEvents');
							   setTimeout(function () {
			                 $('.addPointerEvents').removeClass('pointerEvents');
					 	    }, 6000);
						   document.saveForm.dispatch.value=target;		
						   $('#saveForm').trigger('submit');
						}
					}
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Indent', 
						 message:  "Please Check At Least One CheckBox",
						timeout:   3000 
					});
					return false;
				}
					
			}
		
			function GetValueFromChild(myValue){
				document.getElementById('patientId').value=myValue;
				document.getElementById('patientId').focus(); 
			}

			function PopupCenter(pageURL, title,w,h,criteria) {
				if(document.getElementById("fromStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Indent', 
						message:  'Select From Store First', 
						timeout:   2000 
					});
				}else if(document.getElementById("toStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Indent', 
						message:  'Select To Store First', 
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
											
											document.getElementById('checkbox' + i).id			= 'checkbox' + j;
											document.getElementById('checkbox' + j).name	    ='checkbox' + j;
											
											document.getElementById('materialName1h' + i).id				=	'materialName1h' + j;
											document.getElementById('materialName1h' + j).name			=	'materialName1h' + j;
											document.getElementById('materialName' + i).id				=	'materialName' + j;
											document.getElementById('materialName' + j).name			=	'materialName' + j;
											
											document.getElementById('materialDesc1h' + i).id				=	'materialDesc1h' + j;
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
											
											document.getElementById('matPlant' + i).id					=	'matPlant' + j;
											document.getElementById('matPlant' + j).name				=	'matPlant' + j;
											document.getElementById('quantOnHand' + i).id				=	'quantOnHand' + j;
											document.getElementById('quantOnHand' + j).name				=	'quantOnHand' + j;
											
											document.getElementById('reqdQuant' + i).id					=	'reqdQuant' + j;
											document.getElementById('reqdQuant' + j).name				=	'reqdQuant' + j;
											
											//document.getElementById('remarks' + i).id					=	'remarks' + j;
											//document.getElementById('remarks' + j).name				=	'remarks' + j;
											
											document.getElementById(i).id								=	j;
											document.getElementById(j).name								=	'del' + j;
											document.getElementById(j).onclick							=	function(event){deleteRecordFromMaterialTable(event.target.id)};
										}(i));
									}
									document.getElementById('matTblLength').value					=	length-2;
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
					$("#toStore option[value!='"+document.getElementById("toStore").value+"']").attr("disabled","disabled");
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
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#material" ).autocomplete({
					//alert('in');
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchIndentMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #material ").val( ui.item.id );
						$(" #materialD ").val( ui.item.name );
						$(" #materialTypeID ").val( ui.item.matType );
						document.getElementById("material").readOnly=true;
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
				
			});
			
			function resetServiceValues(){
				document.getElementById("material").value='';
				document.getElementById("material").readOnly=false;
				document.getElementById("materialD").value='';
				document.getElementById("materialTypeID").value='';
			}
			var elIteration = 1;
			$('#add').live('click', function (event){
				if(document.getElementById("material").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Indent', 
						message:  'Please Select Material', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("fromStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Indent', 
						message:  'Please select From Store', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("toStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Indent', 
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
							var materialId	=	document.getElementById('materialName'+i).value
							if(matid==materialId){
								jQuery.blockUI( { 
								theme:     true, 
								title:    'Return Indent', 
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
								title:    'Return Indent', 
								message:  'This Material cannot be indented from This store', 
								timeout:   2000 
							});
							return false;
						}
					}else if(document.getElementById("toStore").value=="MG01"){
						if(document.getElementById("materialTypeID").value=="ZGEN"){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Return Indent', 
								message:  'This Material cannot be indented from This store', 
								timeout:   2000 
							});
							return false;
						}
					}
					var el = document.createElement('select');
					el.name = 'batchNo' + elIteration;
					el.id = 'batchNo' + elIteration;
					var objOption0 = document.createElement('option') ;
					objOption0.text="Select"; 
					objOption0.value="";
					el.options.add(objOption0);
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getBatchNoByMaterialId&id="+document.getElementById("material").value+"&toStoreId="+document.getElementById("fromStore").value,
						dataType:"json",
						success: function(data){
							var materialFound = false;
							if(data.Messages.length){
								$.each(data.Messages, function(i,small){
									$.each(small, function(property, cheif) {
										if(property=="drugsArray"){
											if(cheif.length){
												materialFound = true;
												$.each(cheif, function(s,data){
													/*alert("--data.batchNo---"+data.batchNo);
													alert("--data.stock---"+data.stock);*/
													var objOption = document.createElement('option') ;
													objOption.text=data.batchNo+","+data.expDate+","+data.stock+","+data.mrp; 
													objOption.value=data.batchNo+","+data.expDate+","+data.stock+","+data.mrp;	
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
											}
										}       
										if(property=="status"){
											if(cheif!=null && cheif.length){
												$.each(cheif, function(s,data){
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Return Issue', 
														message:  'You Can not Return Empty Stock Or Expired Stock',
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
							}
							if (!materialFound) {
                        jQuery.blockUI({
                        theme: true,
                        title: 'Return Indent',
                        message: 'Material not indented to the particular store',
                        timeout: 3000
                    });
                    document.getElementById("material").value = "";
                    document.getElementById('material').readOnly = false;
                }
            },
				error: function (xhr, status, error) {
                jQuery.blockUI({
                    theme: true,
                    title: 'Error',
                    message: 'An error occurred while processing your request. Please try again.',
                    timeout: 3000
                });
            }
        });
    }
});
	function getBatchByMaterialId(materialId,fromStore,el){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForStoS&material="+materialId+"&store="+fromStore,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.quant>0){
							addRowToMaterialTable1(data,document.getElementById("materialD").value,el);
							resetServiceValues();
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
	function addRowToMaterialTable1(data,desc,el){
		var tbl 		= document.getElementById('materialTbl');
		var iteration	= tbl.rows.length;
		var row = tbl.insertRow(iteration);
		/*var e = document.getElementById("dietItem");
		var str = e.options[e.selectedIndex].text;*/
		var cell11		= 	row.insertCell(0);
		 var sp1		= 	document.createElement('input');
		 sp1.type		=	'checkbox';
		 sp1.name 		= 	'checkbox' + iteration;
		 sp1.id 		=	'checkbox'+ iteration;
		 sp1.onclick	= function(){calculateCheckedRowCount(iteration)};
		 cell11.appendChild(sp1);
		 //cell0 needed for further requirement
		 
		/*	var cell0 = row.insertCell(1);
		var el0=document.createElement("input");
		el0.type="text";
		el0.id="materialName1h"+iteration;
		el0.name="materialName1h"+iteration;
		el0.value=data.matId;
		//var textNode = document.createTextNode(data.matId);
		//el0.appendChild(el0);
		var el0h = document.createElement('input');
		el0h.type="hidden";
		el0h.id="materialName"+ iteration;
		el0h.name="materialName"+ iteration;
		el0h.value=data.matId;
		cell0.appendChild(el0h);
		cell0.appendChild(el0);	*/
		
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
		
		var el51 = document.createElement('input');
		el51.type="hidden";
		el51.id="matPlant"+ iteration;
		el51.name="matPlant"+ iteration;
		el51.value=data.plant;

		var el4h = document.createElement('input');
		el4h.type="hidden";
		el4h.id="quantOnHand"+ iteration;
		el4h.name="quantOnHand"+ iteration;
		el4h.value=data.quant;
		
		var cell4 = row.insertCell(4);
		var el4=document.createElement("input");
		el4.type = 'text';
		el4.id="reqdQuant"+iteration;
		el4.name="reqdQuant"+iteration;
		el4.setAttribute('class', 'input_field_medium validate[required,custom[onlyNumbers]]');
        el4.onkeypress = function(event) {
        var char = String.fromCharCode(event.which);
        if (!/[\d]/.test(char) || this.value.length >= 10) {
        event.preventDefault(); 
        }
        };
		el4.onblur= function(){returnCheckCondition(iteration)};
		el4.value="";
		cell4.appendChild(el4);
		cell4.appendChild(el51);
		cell4.appendChild(el4h);
		//rajababu
		/*var cell7 = row.insertCell(6);
		var el7 = document.createElement('select');
		el7.name = 'expiryDate' + iteration;
		el7.id = 'expiryDate' + iteration;
		el7.setAttribute('class','input_field_color');
		var objOption0 = document.createElement('option') ;
		objOption0.text="Select"; 
		objOption0.value="";
		el7.options.add(objOption0)
		cell7.appendChild(el7);*/
		
		/*var cell7 = row.insertCell(6);
		var el7=document.createElement("div");
		el7.id="expiryDate"+iteration;
		el7.name="Expiry1h"+iteration;
		var textNode = document.createTextNode(data.expiry);
		el7.appendChild(textNode);
		var el7h = document.createElement('input');
		el7h.type="hidden";
		el7h.id="Expiry"+iteration;
		el7h.name="Expiry"+ iteration;
		el7h.value="";
		cell7.appendChild(el7h);
		cell7.appendChild(el7h);*/
		
		/*var cell5 = row.insertCell(4);
		var el5=document.createElement("div");
		el5.id="Name1h"+iteration;
		el5.name="Name1h"+iteration;
		var textNode = document.createTextNode(data.name);
		el5.appendChild(textNode);
		var el5h = document.createElement('input');
		el5h.type="hidden";
		el5h.id="name"+iteration;
		el5h.name="name"+ iteration;
		el5h.value="";
		cell5.appendChild(el5h);
		cell5.appendChild(el5h);*/
		//BatchNum
		var cell5 = row.insertCell(5);
		/*var el5 = document.createElement('select');
		el5.name = 'batchNo' + iteration;
		el5.id = 'batchNo' + iteration;
		el5.setAttribute('class','input_field_mdropdown validate[required]');
		var objOption0 = document.createElement('option') ;
		objOption0.text="Select"; 
		objOption0.value="";
		el5.options.add(objOption0)*/
		cell5.appendChild(el);
		
		var cell6 = row.insertCell(6);
		var el6 = document.createElement('textarea');
		el6.rows=3;
		el6.columns=18;
		el6.name = 'remarks' + iteration;
		el6.id = 'remarks' + iteration;
		el6.setAttribute('class','input_field_medium validate[required]');
		cell6.appendChild(el6);
		
		var cell7 = row.insertCell(7);
		var el7 = document.createElement('img');
		el7.id = iteration;
		el7.name = 'del'+iteration;
		el7.src="images/delete.png";
		el7.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
		cell7.appendChild(el7);
		
		document.getElementById("matTblLength").value=iteration;
		elIteration = elIteration+1;
	}
			
	function calculateCheckedRowCount(i){
		var matTblLength = document.getElementById("matTblLength").value;
		var count = document.getElementById('checkedRowCount').value;
		if(document.getElementById('checkbox'+i).checked){
			count = parseInt(count)+1;
			if(matTblLength==count){
				document.getElementById("checkboxall").checked=true;
			}
		}else{
			count = parseInt(count)-1;
			document.getElementById("checkboxall").checked=false;
		}
		document.getElementById('checkedRowCount').value = count
	}
		
			
	$('#return').live('click', function (event) {
		document.getElementById("return").disabled = true;
		var length = document.getElementById('matTblLength').value;
		var count = document.getElementById('checkedRowCount').value;
		if(parseInt(count)>0){
			if(parseFloat(length)>0){
				for(var i=1;i<=length;i++){
					if(document.getElementById('checkbox'+i).checked){						
						$('#remarks'+i).addClass("validate[required]");
						$('#batchNo'+i).addClass("validate[required]");
						$('#reqdQuant'+i).addClass("validate[required]");
						var returnQuantity	=	document.getElementById('reqdQuant'+i).value;
						var matplant		=	document.getElementById("batchNo"+i).value;
						if(returnQuantity==0){
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Indent', 
							message:  'Issued quantity should not be Zero or Empty', 
							timeout:   2000 
							});
							return false;
							document.getElementById("return").disabled = false;
						}
						var values			=	matplant.split(",");
						if(parseInt(values[2])<parseInt(returnQuantity)){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Return Indent ', 
								message:  'Return Quantity should be less than Quantity on Hand', 
								timeout:   3000 
							});
							return false;
							document.getElementById("return").disabled = false;
						}
					}else{
						$('#remarks'+i).removeClass("validate[required]");
						$('#remarks'+i).addClass("validate[optional]");
						$('#batchNo'+i).removeClass("validate[required]");
						$('#batchNo'+i).addClass("validate[optional]");
						$('#reqdQuant'+i).removeClass("validate[required,custom[onlyNumbers]]");
						$('#reqdQuant'+i).addClass("validate[optional,custom[onlyNumbers]]");
						document.getElementById("checkbox"+i).checked=false;
					}
				}
				var flag = $("#saveForm").validationEngine('validate');
				if(flag){
					var flag1	=	checkTableLength();
					if(flag1){
						var flag = $("#saveForm").validationEngine('validate');
						if(flag){
							//document.getElementById("return").disabled = true;
							var jqxhr = $.post("returnIndentAction.do?dispatch=returnIndent",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
											.done(function(responseText) { 
												var temp	=	responseText.split("$");
												
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Return Indent', 
													message:  "Indent Returned with :"+responseText, 
													timeout:   2000 
												});
												
												var timer=setInterval(function () {Timer()}, 2000);
												document.getElementById("return").disabled = false;
											}) 
						}
					}else{
						document.getElementById("return").disabled = false;
					}
				}
			}
		}else{
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Return Indent', 
				 message:  "Please Check At Least One CheckBox",
				timeout:   3000 
			});
			return false;	
			document.getElementById("return").disabled = false;
		}
		var iteration=document.getElementById("matTblLength").value;
		for(var i=1;i<=iteration;i++){
			//var matplant =  document.getElementById("quantOnHand"+i).value;
			var matplant =  document.getElementById("batchNo"+i).value;
			var  values=matplant.split(",");
			var reqdquant = document.getElementById("reqdQuant"+i).value;
			if(parseInt(values[2])<parseInt(reqdquant)){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Return Indent ', 
					message:  'Return Quantity should be less than Quantity on Hand', 
					timeout:   2000 
				});
				return false;
				document.getElementById("return").disabled = false;
			} 
		}
	});
			
	function loadValues() {
	<%	Integer usernamee			=	0;	
		HttpSession userses		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(userr.getEmpDetailsTbl()!=null){
			genBy =	genBy+util.getDoctorFullName(userr.getEmpDetailsTbl());
		}
		if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
			usernamee 			=	userr.getMasterStoreTbl().getStoreId();
		   
		}if(usernamee!= null  && usernamee>0) { %>	
			$("#fromStore").val('<%=usernamee%>');
			$("#toStore option[value='<%=usernamee%>']").attr("disabled","disabled");
			disableMenuItems1();
     <%	}else{%>disableMenuItems2();<%}%>
	<%	if(request.getAttribute("itemBean2") != null && !request.getAttribute("itemBean2").equals("")) {
			System.out.println("-----itemBean2-----"+request.getAttribute("itemBean2"));
			itemList = (ArrayList<StockReturnItemTbl>)request.getAttribute("itemBean2");
			int ep =1;
			for(StockReturnItemTbl itemTbl : itemList) {
				if(ep==1){
					if(itemTbl!=null && itemTbl.getStockReturnHeaderTbl()!=null && itemTbl.getStockReturnHeaderTbl().getMasterStoreTblforfromstore()!=null){%>						
						$("#fromStore option[value='<%=itemTbl.getStockReturnHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("selected",true);
						$("#fromStore option[value!='<%=itemTbl.getStockReturnHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("disabled","disabled");
				<%	}if(itemTbl!=null && itemTbl.getStockReturnHeaderTbl().getMasterStoreTblfortostore()!=null){%>						
						$("#toStore option[value='<%=itemTbl.getStockReturnHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("selected",true);
						$("#toStore option[value!='<%=itemTbl.getStockReturnHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("disabled","disabled");
				<%	}if(itemTbl.getStockReturnHeaderTbl().getReturnHeaderId()!=null){System.out.println("hiii------------"+itemTbl.getStockReturnHeaderTbl().getReturnHeaderId()); %>
						document.getElementById("returnHeaderId").value=	'<%=itemTbl.getStockReturnHeaderTbl().getReturnHeaderId()%>';
						document.getElementById("returnHeaderId").readOnly = true;
				<%	}if(itemTbl.getReturnItemId()!=null){%>
						document.getElementById("returnItemId").value=	'<%=itemTbl.getReturnItemId()%>';	
				<%	}if(itemTbl!=null && itemTbl.getStockReturnHeaderTbl().getLoginBy()!=null){ %>
						document.getElementById("loginBy").value		=	'<%=itemTbl.getStockReturnHeaderTbl().getLoginBy()%>';
						document.getElementById("loginBy").readOnly = true;
				<%  }if(itemTbl!=null && itemTbl.getStockReturnHeaderTbl().getRemarks()!=null){  %>
						document.getElementById("returnRemarks").value		=	`<%=itemTbl.getStockReturnHeaderTbl().getRemarks().replace("\n", "\\n").replace("\r", "\\r").replace("'", "\\'") %>`;
						//alert("***"+document.getElementById("returnRemarks").value);
						document.getElementById("returnRemarks").readOnly = true;
				<%  }if(itemTbl!=null && itemTbl.getStockReturnHeaderTbl()!=null && itemTbl.getStockReturnHeaderTbl().getApprovedBy()!=null){ %>
						document.getElementById("loginUserBy").value		=	'<%=genBy%>';
						//document.getElementById("aproID").style.display='table';
				<% }else{
						if(request.getAttribute("buttonText").equals("Approved1")){ 
							if(user!=null && user.getEmpDetailsTbl()!=null){ %>
								document.getElementById("loginUserBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
								//document.getElementById("aproID").style.display='table';
					<%  	} 
						}
					}
				} %>
				addRowToItemTbl();
				document.getElementById("returnItemId<%=ep%>").value = '<%=itemTbl.getReturnItemId()%>';
			<%	if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl()!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) { 	%>
					document.getElementById("materialID<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
					document.getElementById("materialID<%=ep%>").readOnly = true;
			<%	}if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl()!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) { 	%>
				
					document.getElementById("materialDesc<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
					document.getElementById("materialDesc<%=ep%>").readOnly = true;
			<%	}if(itemTbl!=null && itemTbl.getUom() != null) { 	%>
					document.getElementById("uom<%=ep%>").value = '<%=itemTbl.getUom()%>';
					document.getElementById("uom<%=ep%>").readOnly = true;
			<%	}if(itemTbl!=null && itemTbl.getReturnQuantity() != null) { 	%>
				
					document.getElementById("returnQuantity<%=ep%>").value = '<%=itemTbl.getReturnQuantity()%>';
					document.getElementById("returnQuantity<%=ep%>").readOnly = true;
			<%	}if(itemTbl!=null && itemTbl.getBatchNo() != null) { 
					Date expDate =itemTbl.getExpiryDate();
					SimpleDateFormat sd			=	new SimpleDateFormat("dd/MM/yyyy ");%>
					document.getElementById("expry&Batch&mrp&qoh<%=ep%>").value = '<%=itemTbl.getBatchNo()%>,<%=sd.format(expDate)%>,<%=itemTbl.getQuantityOnHand()%>,<%=itemTbl.getMrp()%>';
					document.getElementById("expry&Batch&mrp&qoh<%=ep%>").readOnly = true;
			<%  }if(itemTbl!=null && itemTbl.getRemarks()!=null){ %>
				
						document.getElementById("remarks<%=ep%>").value		=	`<%=itemTbl.getRemarks()%>`;
						document.getElementById("remarks<%=ep%>").readOnly = true;
			<%	}if(itemTbl!=null && itemTbl.getPlant() != null) { 	%>
					document.getElementById("matPlant").value = '<%=itemTbl.getPlant()%>';
					document.getElementById("matPlant").readOnly = true;
			<%	}
				ep++;
			}%>
			document.getElementById("materialRow").style.display='none';
			document.getElementById("clear").style.display	='none';
	<%	}else{
			if(user!=null && user.getEmpDetailsTbl()!=null){%>
				document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
		<%  } 
		} %>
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
			
			var cell2 = row.insertCell(0);
			var sp2 = document.createElement("span");
			sp2.className="mandatory";
			var sptxt2 = document.createTextNode("*");
			sp2.appendChild(sptxt2);
			var textNode = document.createTextNode('Material ID');
			cell2.className	=	"hder";
			cell2.appendChild(textNode);
			cell2.appendChild(sp2);
			
			var cell3 = row.insertCell(1);
			var sp3 = document.createElement("span");
			sp3.className="mandatory";
			var sptxt3 = document.createTextNode("*");
			sp3.appendChild(sptxt3);
			var textNode = document.createTextNode('materialDesc');
			cell3.className	=	"hder";
			cell3.appendChild(textNode);
			cell3.appendChild(sp3);
			
			var cell4 = row.insertCell(2);
			var sp4 = document.createElement("span");
			sp4.className="mandatory";
			var sptxt4 = document.createTextNode("*");
			sp4.appendChild(sptxt4);
			var textNode = document.createTextNode('uom');
			cell4.className	=	"hder";
			cell4.appendChild(textNode);
			cell4.appendChild(sp4);
			
			var cell5 = row.insertCell(3);
			var sp5 = document.createElement("span");
			sp5.className="mandatory";
			var sptxt5 = document.createTextNode("*");
			sp5.appendChild(sptxt5);
			var textNode = document.createTextNode('ReturnQuantity');
			cell5.className	=	"hder";
			cell5.appendChild(textNode);
			cell5.appendChild(sp5);
			
			
			var cell6 = row.insertCell(4);
			var sp6 = document.createElement("span");
			var sptxt6 = document.createTextNode("*");
			sp6.appendChild(sptxt6);
			var textNode = document.createTextNode('expry&Batch&mrp&qoh');
			cell6.className	=	"hder";
			cell6.appendChild(textNode);
			cell6.appendChild(sp6);
			
			var cell7 = row.insertCell(6);
			var el7 = document.createElement('textarea');
			el7.rows=3;
			el7.columns=18;
			el7.name = 'remarks' + iteration;
			el7.id = 'remarks' + iteration;
			//el7.setAttribute('class','input_field_medium validate[required]');
			cell7.appendChild(el7);

			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('matTblLength').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			
			var cell0		= 	row.insertCell(0);
			var el0			= 	document.createElement('input');
			el0.type		=	'checkbox';
			el0.name 		= 	'checkbox' + iteration;
			el0.id 			= 'checkbox'+ iteration;
			//el0.checked 	= true;
			el0.onclick= function(){calculateCheckedRowCount(iteration)};
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell2 = row.insertCell(1);
			
			var el0h = document.createElement('input');
			el0h.type = 'hidden';
			el0h.name = 'returnItemId' + iteration;
			el0h.id = 'returnItemId' + iteration;
			//cell0.appendChild(el1);
			cell2.appendChild(el0h);
			
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'materialID' + iteration;
			el2.id = 'materialID' + iteration;
			el2.setAttribute('class','validate[required] ');
			cell2.appendChild(el2); 
			
			// create a new cell  --2
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'materialDesc' + iteration;
			el3.id = 'materialDesc' + iteration;
			el3.setAttribute('class','validate[required] ');
			cell3.appendChild(el3); 
			
			// create a new cell  --3
			var cell4 = row.insertCell(3);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'uom' + iteration;
			el4.id = 'uom' + iteration;
			el4.setAttribute('class','validate[required] ');
			cell4.appendChild(el4);
			
			// create a new cell  --4
			var cell5 = row.insertCell(4);
			var el5 = document.createElement('input');
			el5.type = 'text';
			el5.name = 'returnQuantity' + iteration;
			el5.id = 'returnQuantity' + iteration;
			el5.setAttribute('class','validate[required]');
			//el5.onblur= function(){checkCondition(iteration)};
			cell5.appendChild(el5); 
			
			// create a new cell  --5
			var cell6 = row.insertCell(5);
			var el6 = document.createElement('input');
			el6.type = 'text';
			el6.name = 'expry&Batch&mrp&qoh' + iteration;
			el6.id = 'expry&Batch&mrp&qoh' + iteration;
			el6.size='50';
			el6.setAttribute('class','validate[required] ');
			//cell6.width='10';
			cell6.appendChild(el6); 
			
			var cell7 = row.insertCell(6);
			var el7 = document.createElement('textarea');
			el7.rows=3;
			el7.columns=18;
			el7.name = 'remarks' + iteration;
			el7.id = 'remarks' + iteration;
			el7.setAttribute('class','input_field_medium validate[required]');
			cell7.appendChild(el7);
				
			var cell8 = row.insertCell(7);
			var el8 = document.createElement('img');
			el8.id = iteration;
			el8.name = 'del'+iteration;
		//	el8.src="images/delete.png";
			el8.disabled="true";
			//el6.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
			cell8.appendChild(el8);
			
			$("#itemList").validationEngine();
		}
	}
	
			function Timer(){
			  document.getElementById("toStoreClearButton").click();
			}
			
			function allCheckBox(){
			  var matTblLength = document.getElementById("matTblLength").value
			  for(var i=1;i<=matTblLength;i++){
			    if(document.getElementById("checkboxall").checked){
			        document.getElementById("checkbox"+i).checked=true;
					calculateCheckedRowCount(i);
				 }else{
				    document.getElementById("checkbox"+i).checked=false;
					calculateCheckedRowCount(i);
				 }
			  }
			 
			}
			function checkCondition(i){
				var returnQuantity	=	document.getElementById("returnQuantity"+i).value;
				var matplant		=	document.getElementById("expry&Batch&mrp&qoh"+i).value;
				var values			=	matplant.split(",");
				if(parseInt(values[2])<parseInt(returnQuantity)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Indent ', 
							message:  'Return Quantity should be less than Quantity on Hand', 
							timeout:   3000 
						});
						return false;
				}else if(returnQuantity==0){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Indent ', 
							message:  'Return Quantity should not be Zero or Empty', 
							timeout:   3000 
						});
				}
			}
			function returnCheckCondition(i){
				var returnQuantity	=	document.getElementById("reqdQuant"+i).value;
				var matplant		=	document.getElementById("batchNo"+i).value;
				if(matplant==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Indent ', 
						message:  'Please Select Batch Number', 
						timeout:   3000 
					});
					return false;
				}else{
					var values			=	matplant.split(",");
					if(parseInt(values[2])<parseInt(returnQuantity)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Indent ', 
							message:  'Return Quantity should be less than Quantity on Hand', 
							timeout:   3000 
						});
						return false;
					}else if(returnQuantity==0){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Indent ', 
							message:  'Return Quantity should not be Zero or Empty', 
							timeout:   3000 
						});
					}
				}
				
			}
			function set(target){
				$('#disapproveReason').removeClass("validate[optional]");
				$('#disapproveReason').addClass("validate[required]");
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                 $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 6000);
				document.saveForm.dispatch.value=target;		
				$('#saveForm').trigger('submit');
			
			}
			
			
		</script>
	</head>
	<body>
		<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Return Indent</h3>    
			</div>
			<form name="saveForm"  id="saveForm"  action="returnIndentAction.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td width="50%" align="right"> From Sub-Store<span class="mandatory">*</span></td>
						<td>
							<select name="fromStore" id="fromStore" class=" input_field_ldropdown validate[required]" >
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
							<select name="toStore" id="toStore" class=" input_field_ldropdown validate[required]" onchange="disableMenuItems()">
								<option value="">Select</option>
								 <% try {	    
											Hashtable ht		= 	util.getStoresList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											int   id			=	0;
											String desc			=	"";
											for(int i=0;i<listOfIds.size();i++) {
												id 				= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 			= 	ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
							<%				}
									} catch (Exception e) {
										e.printStackTrace();
									} 	%>	
							</select>
							<a href="returnIndent.do" id='toStoreClearButton'><input type="button" id="clear" value="Clear"></a> 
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
					<tr id="materialRow">
						<td width="50%" align="right" >Material<span class="mandatory">*</span></td>
						<td>
							<!--<a id="afocus" href="javascript:PopupCenter('indentMaterialSFS.jsp','111',835,650,'search'); ">
								<img border="0" src="images/icon_sfs.gif" class="icon">
							</a>-->
							<input type="text" id="material" name="material" class="input_field_medium" value=""/>
							<input type="hidden" id="materialD" name="materialD" class="input_field_medium" value=""/>
							<input type="hidden" id="materialTypeID" name="materialTypeID" value=""/>
							<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues()"/>
							<input type="button" id="add" name="add" value="Add" />
						</td>
					</tr>
					<tr>
					   <td width="50%" align="right" >Return By<span class="mandatory">*</span></td>
					  <td><input type="text" id="loginBy" name="loginBy" class="input_field_medium validate[required]" readonly="true"/></td>
					</tr>
					<tr>
					   <td width="50%" align="right">Remarks by Sub-Store</td>
					   <td><textarea id="returnRemarks" name="returnRemarks" class="input_field_medium validate[optional]" cols="17" rows="3"  ></textarea></td> 
					</tr>
					<%	 if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("Approved1")){	%>
					<tr >
					   <td width="50%" align="right" >Approve By<span class="mandatory">*</span></td>
					   <td><input type="text" id="loginUserBy" name="loginUserBy" class="input_field_medium validate[required]" readonly="true"/></td>
					</tr>
					
						
						<tr>
						   <td width="50%" align="right">Disapprove Reason</td>
						   <td><textarea  id="disapproveReason" name="disapproveReason" class="input_field_medium validate[optional]" style="text-transform:capitalize;" cols="17" rows="3" ></textarea> </td>
						</tr>
						<%}%>
				<!--	<tr>
					  <td width="50%" align="right"><input type="checkbox" id="checkboxall" name="checkboxall" onclick='allCheckBox();'> Select All</td>
					</tr>-->
					<tr>
						<td colspan="2">
							<table id="materialTbl" width="100%">
								<thead>
									<tr class="hder" >
										<!--<th width="8%">Check All<input type="checkbox" id="checkboxall" name="checkboxall" onclick='allCheckBox();'></th>-->										
										<th width="8%">Check All<input type="checkbox" id="checkboxall" name="checkboxall" onclick='allCheckBox();'></th>
										<th>Material ID</th>
										<th>Description</th>
										<th>UOM</th>
										<th>Return Quantity</th>
										<th>Batch No./Exp. Date/Quantity On Hand/MRP</th>
										 <%	if(request.getAttribute("buttonText")!=null){	
											if(request.getAttribute("buttonText").equals("Approved1")){ %>
											<th>Remarks For HOD</th>
										<%	}
									} else{	%>
										<th>Remarks</th>
										<th>Delete</th>
									 <%  }  %>	
										<!--<th>Delete</th>-->
										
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
								if(request.getAttribute("buttonText").equals("Approved1")){ %>
									<input name="approved" type="button" value="Approve" id="approved" class="addPointerEvents" onclick="getSave('approveStockReturn')" />
									<input name="disapprove" type="submit" value="Disapprove" id="disapprove" class="addPointerEvents" onclick="set('disapproveStockReturn')" />
							<%	}
							} else{	%>
								<input name="return" type="button" id="return" value="Return" />
							 <%  }  %>
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="returnItemId" id="returnItemId"/>
							<input type="hidden" name="matPlant" id="matPlant"/>
							<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
							<input type="hidden" name="returnHeaderId" id="returnHeaderId"/>
						</th>
					</tr>
				</table>
			</form>
		</div>
		</div>
	</body>
</html>

