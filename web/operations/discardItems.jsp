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
<%@ page import="com.cgsl.neura.bean.DiscardItemsTbl"%>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<%@ page import="org.apache.struts.upload.FormFile"%>
<% 
Utility util = Utility.getInstance(); 
 TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
	DiscardItemsTbl issueBean	= null;
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<DiscardItemsTbl> discardItemsBean = new ArrayList<DiscardItemsTbl>();
							Integer locId3=0;
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				locId3=user.getMasterLocationTbl().getLocationId();
				}%>
<jsp:useBean id="discardItemBean" class="com.cgsl.neura.bean.DiscardItemsTbl" scope="page" />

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
         $('[name="discardMethod"]').change(function () { 
		console.log("Sender changed to value "+this.value+"!");
    if(this.value=="Damaged"){
       //   alert("good");
		$('[name="discardMethod"]>option').removeAttr("disabled");
		$('[name="discardMethod"]>option[value="Select one"]').attr("selected","selected");
		$('[name="discardMethod"]>option[value="Expired"]').attr("disabled","disabled");
        }else{
           $('[name="discardMethod"]>option').removeAttr("disabled");
		$('[name="discardMethod"]>option[value="Select one"]').attr("selected","selected");
		$('[name="discardMethod"]>option[value="Damaged"]').attr("disabled","disabled");
             }
	});             
			});
function clearPage(){
	window.refresh();
}
		
			function set(target){
				
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 2000);
				document.saveForm.dispatch.value				=	target;		
			}
		
			function deleteRecordFromMaterialTable(event) {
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
			
			$(function() {
				autocompleteFun();
				
			});
			function resetAutocomplete() {
				$("#material").autocomplete("destroy");
				autocompleteFun();
			}
			function autocompleteFun(){
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#material" ).autocomplete({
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
			
			function addClickEvent(discardId){
				var discardId=discardId;
				var stat="";
				//alert("document.getElementById(material).value==="+document.getElementById("bulkUpdate").value);
				if(document.getElementById("material").value=='' && document.getElementById("bulkUpdate").value=="off"){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Discard Items', 
						message:  'Please Select Material', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("fromStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Discard Items', 
						message:  'Please select From Store', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("location").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Discard Items', 
						message:  'Please select Location', 
						timeout:   2000 
					});
					return false;
					
				}else if(document.getElementById("discardMethod").value==""  && document.getElementById("bulkUpdate").value=="off"){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Discard Items', 
						message:  'Please select Discard Method', 
						timeout:   2000 
					});
					return false;
				}else{
					//alert("6534354");
					if(document.getElementById("matTblLength").value != 0){
						var length = document.getElementById('matTblLength').value;
						var matid	=	document.getElementById("material").value;
						var i;
						for(i=1;i<=parseInt(length);i++){
							var materialId	=	document.getElementById('materialName'+i).value
							if(matid==materialId){
								jQuery.blockUI( { 
								theme:     true, 
								title:    'Discard Items', 
								message:  'Items Already Exists', 
								timeout:   2000 
								});
								document.getElementById("material").value	=	"";
								document.getElementById('material').readOnly=false;
								return false;
							}
						}
					}
					$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getInventoryBatchDataCheck&matId="+document.getElementById('material').value+"&storeId="+document.getElementById('fromStore').value+"&locId="+document.getElementById('location').value+"&discardMeth="+document.getElementById("discardMethod").value+"&idDiscardItems=discardItem",
				dataType:"json",
				success: function(data){
					if(data.Allergies.length){
						$.each(data.Allergies, function(i,data){
									if(data.allergen!="" && data.status!=""){
										stat=data.status;
										
									}	
						});
					}else{
						resetServiceValues();
						jQuery.blockUI({ 
									theme:     true, 
									title:    'Discard Items', 
									message:  'Material Is Not There In Stock', 
									timeout:   2000 
								});
								return false;
				}
				}
			});
				//alert(document.getElementById("discardMethod").value);
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForScreen&material="+document.getElementById("material").value+"&store="+document.getElementById("fromStore").value+"&idDiscardItems=discardItem"+"&batchNo="+document.getElementById('itemBatchNo').value+"&discardId="+discardId+"&location="+document.getElementById('location').value+"&discardMeth="+document.getElementById("discardMethod").value,
						dataType:"json",
						success: function(data){
							
							if(data.Messages.length){
								var matTblLength = document.getElementById("matTblLength").value;
									
								  for(var j=1;j<=matTblLength;j++){
									if(document.getElementById("bulkUpdate").checked){
										document.getElementById("check"+j).checked=false;
										document.getElementById("check"+j).disabled=true;
										document.getElementById('reqdQuant'+j).value=0;
									 }else{
										document.getElementById("check"+j).checked=true;
										document.getElementById("check"+j).disabled=false;
										
									 }
								  }
								$.each(data.Messages, function(i,data){
									addRowToMaterialTable1(data,document.getElementById("materialD").value);
									resetServiceValues();
									if(document.getElementById('bulkUpdate').checked){
										document.getElementById('searchBulk').disabled = true;
										document.getElementById('add').disabled = true;
									}
								 });
								
							}else if(document.getElementById("discardMethod").value=="Damaged"){
								jQuery.blockUI( { 
											theme:     true, 
											title:    'Discard Items', 
											message:   'Material Is Not There In Stock',
											timeout:   1000 
										});
								
							}else{
								jQuery.blockUI( { 
											theme:     true, 
											title:    'Discard Items', 
											message:   'Item Not Expired',
											timeout:   1000 
										});
}
						}
					});
				}
				
			}
	

			function addRowToMaterialTable1(data,desc){
				console.log(JSON.stringify(data));
				var tbl 		= document.getElementById('materialTbl');
				var iteration	= tbl.rows.length;	
				
				var row = tbl.insertRow(iteration);
				
				var cell6		= 	row.insertCell(0);
				 var el6		= 	document.createElement('input');
				 el6.type		=	'checkbox';
				 el6.name 		= 	'check' + iteration;
				 el6.id 		= 'check'+ iteration;
				 el6.checked 	= true;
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
				var textNode = document.createTextNode(data.matName);
				el1.appendChild(textNode);
				//alert(data.desc);
				
				var el1h = document.createElement('input');
				el1h.type="hidden";
				el1h.id="materialDesc"+ iteration;
				el1h.name="materialDesc"+ iteration;
				el1h.value=data.matName;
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
				
				var cell5a = row.insertCell(4);
				var el5a=document.createElement("div");
				el5a.id="expDateH"+iteration;
				el5a.name="expDateH"+iteration;
				var textNode = document.createTextNode(data.expDate);
				el5a.appendChild(textNode);
				
				var el5ah = document.createElement('input');
				el5ah.type="hidden";
				el5ah.id="expDate"+ iteration;
				el5ah.name="expDate"+ iteration;
				el5ah.value=data.expDate;
				cell5a.appendChild(el5ah);
				cell5a.appendChild(el5a);
				
				var cell3 = row.insertCell(5);
				var el3=document.createElement("div");
				el3.id="quantOnHand1"+iteration;
				el3.name="quantOnHand1"+iteration;
				var textNode = document.createTextNode(data.exisQty);
				el3.appendChild(textNode);
				
				var el3h = document.createElement('input');
				el3h.type="hidden";
				el3h.id="quantOnHand"+ iteration;
				el3h.name="quantOnHand"+ iteration;
				el3h.value=data.exisQty;
				cell3.appendChild(el3h);
				cell3.appendChild(el3);
				
				
				
				var cell5 = row.insertCell(6);
				var el5=document.createElement("input");
				el5.type = 'text';
				el5.id="reqdQuant"+iteration;
				el5.name="reqdQuant"+iteration;
				el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
				el5.value=data.quant;
				el5.onchange= function(){reqQuntAlert(iteration)};
				cell5.appendChild(el5);
				
				var cell10 = row.insertCell(7);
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
				cell10.appendChild(el10)
								
				document.getElementById('matTblLength').value=iteration;
				
			}
		function reqQuntAlert(ite){
			var reqdQuant	=	document.getElementById("reqdQuant"+ite).value;
			var quantOnHand		=	document.getElementById("quantOnHand"+ite).value;
			
			if(parseInt(quantOnHand)>parseInt(reqdQuant)){
				document.getElementById('reqdQuant'+ite).value=document.getElementById('reqdQuant'+ite).value;
			}
			if(parseInt(quantOnHand)<parseInt(reqdQuant)){
				document.getElementById('reqdQuant'+ite).value=document.getElementById('quantOnHand'+ite).value;
			}
			
			if(document.getElementById('reqdQuant'+ite).value=="0"){
				document.getElementById('check'+ite).checked=false;
			}
			if(parseInt(reqdQuant)<0){
			    document.getElementById('reqdQuant'+ite).value=document.getElementById('quantOnHand'+ite).value;
			}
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
			Integer usernamee1			=	0;		
		HttpSession userses		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
		if(userr != null && userr.getMasterLocationTbl()!=null && userr.getMasterLocationTbl().getLocationId()!=null){
			usernamee1=userr.getMasterLocationTbl().getLocationId();
		}
		if(usernamee1!= null && usernamee1>0) { %>	
			$("#location").val('<%=usernamee1%>');
			$("#location option[value='"+document.getElementById("location").value+"']").attr("selected","selected");
			$("#location option[value!='"+document.getElementById("location").value+"']").attr("disabled","disabled");
			//$("#toStore option[value='<%=usernamee1%>']").attr("disabled","disabled");
		<%}
		if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
			usernamee 			=	userr.getMasterStoreTbl().getStoreId();
		   
		}if(usernamee!= null && usernamee>0) { %>	
			$("#fromStore").val('<%=usernamee%>');
			$("#toStore option[value='<%=usernamee%>']").attr("disabled","disabled");
			disableMenuItems1();
    <%	}%>
			
				<%
				
				if(request.getAttribute("discardItemsBean") != null && !request.getAttribute("discardItemsBean").equals("")) {
						discardItemsBean = (ArrayList<DiscardItemsTbl>)request.getAttribute("discardItemsBean");
						for(DiscardItemsTbl itemTbl : discardItemsBean) {
							 
							%>
							
						document.getElementById('material').value='<%=itemTbl.getMaterialServiceSpId()%>';
						document.getElementById('location').value='<%=itemTbl.getMasterLocationTbl().getLocationId()%>';
						document.getElementById('itemBatchNo').value='<%=itemTbl.getBatchNo()%>';
						document.getElementById('discardId').value='<%=itemTbl.getDiscardId()%>';
						document.getElementById('discardMethod').value='<%=itemTbl.getDiscardMethod()%>';
                       if(document.getElementById('discardMethod').value=='Damaged'){
						$("#discardMethod option[value='Expired']").attr("disabled","disabled");
							document.getElementById('clear').disabled=true;
						}else{
								$("#discardMethod option[value='Damaged']").attr("disabled","disabled");
								document.getElementById('clear').disabled=true;
							}
						<%}%>
						addClickEvent(document.getElementById('discardId').value);
						document.getElementById('searchBulk').disabled = true;
						document.getElementById('add').disabled = true;
						
						document.getElementById('bulkUpdate').disabled = true;
						
					<%}else{
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
							document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
					<%  } 
					}
				if(request.getAttribute("Alert")!=null && !request.getAttribute("Alert").equals("")){%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab', 
						message:  '<%=request.getAttribute("Alert")%>', 
						timeout:   5000 
					});
					return false;
			<%	}
				%>
					
	}
	function allCheckBox(){
	  var matTblLength = document.getElementById("matTblLength").value;
	  for(var i=1;i<=matTblLength;i++){
		if(document.getElementById("checkboxall").checked){
			document.getElementById("check"+i).checked=true;
			
			//calculateCheckedRowCount(i);
		 }else{
			document.getElementById("check"+i).checked=false;
			//calculateCheckedRowCount(i);
		 }
	  }
	}
		function calculateCheckedRowCount(itera){
			if(document.getElementById("check"+itera).checked){
				document.getElementById("reqdQuant"+itera).value=document.getElementById("quantOnHand"+itera).value
			}else{
				document.getElementById("reqdQuant"+itera).value=0;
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
					title:    'Lab', 
					message:  'Please Check At Least One CheckBox', 
					timeout:   3000 
				});
				return false;
	}
	function closeNoramlProcedure(){
		if(document.getElementById('bulkUpdate').checked){
			document.getElementById("add").disabled=true;
			document.getElementById('bulkUpdate').value='on';
			document.getElementById('discardMethod').value='Expired';
			 $('[name="discardMethod"]>option').removeAttr("disabled");
		$('[name="discardMethod"]>option[value="Select one"]').attr("selected","selected");
		$('[name="discardMethod"]>option[value="Damaged"]').attr("disabled","disabled");
		}else{
			document.getElementById("add").disabled=false;
			document.getElementById('bulkUpdate').value='off';
		}
	}	
function validator(){
		var fl = document.getElementById('id_excel');
		fl.onchange = function(e){ 
			var ext = this.value.match(/\.(.+)$/)[1];
			switch(ext)
			{
				case 'xls':
				case 'xlsx':
					alert('allowed');
					break;
				default:
					alert('not allowed');
					this.value='';
			}
		};
	}
function calClickAdd(){
	
	if(document.getElementById('bulkUpdate').checked){
		addClickEvent();
		}else{
			document.getElementById('bulkUpdate').checked=true;
		}
	
	
}
function resetDomAddRow(){
	document.getElementById('add').disabled=false;
	document.getElementById('searchBulk').disabled=false;
	document.getElementById('matTblLength').value=0;
	window.refresh();
}	
		</script>
		</head>
		<body>
			<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Stock Discard Items</h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="discardItemAction.do" method="post" enctype="multipart/form-data" > 
					<table width="100%" border="0">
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
						<tr>
							<td width="50%" align="right">Store<span class="mandatory">*</span></td>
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
							<td width="50%" align="right">Discard Method<span class="mandatory">*</span></td>
							<td>
								<select name="discardMethod" id="discardMethod" class=" input_field_ldropdown validate[required]" >
								<option  value="">SELECT</option>
                                <option value="Damaged">DAMAGED</option>								
								<option value="Expired">EXPIRED</option>
								</select>
								<input name="clear" type="button" id="clear" value="Clear" onclick="clearPage();"/>
							</td>	
						</tr>
						<tr>
							<td width="50%" align="right">Comments</td>
						<td><textarea id="comments" name="comments" ></textarea></td>
						</tr>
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

                           							
						</tr>
					
						<tr>
							<td width="50%" align="right" >Material<span class="mandatory">*</span></td>
							<td>
								
								<input type="text" id="material" name="material"  class="input_field_medium" value=""/>
								<input type="hidden" id="materialD" name="materialD" class="input_field_medium" value=""/>
								<input type="hidden" id="materialTypeID" name="materialTypeID" value=""/>
								<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues()"/>
								<input type="button" id="add" name="add" value="Add" onclick ="addClickEvent()" />
							</td>
							
						</tr>
						<tr id="uploadExcelTr" name="uploadExcelTr" >
								<td align="right">
									<span id="id_excel" >Click To Discard Bulk Items : </span>
									<input type="checkbox" id="bulkUpdate" name="bulkUpdate" value="off" onclick ="closeNoramlProcedure()">
								</td>
								
								<td class="fileUpload btn">
									<input type='button'  id='searchBulk' name='searchBulk' value='Search' onclick="calClickAdd()">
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
										<th width="8%">Check</th>
										<th>Material ID</th>
										<th>Description</th>
										<th>Batch No</th>
										<th>Expiry Date</th>
										<th>Existing Qty</th>
										<th>Discarded Quantity</th>
										<th style="display:none;">Matrial Doc Id</th>
										<th style="display:none;">Expiry Date</th>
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
						
							
							<%if(request.getAttribute("discardItemsBean") != null && !request.getAttribute("discardItemsBean").equals("")) {
								discardItemsBean = (ArrayList<DiscardItemsTbl>)request.getAttribute("discardItemsBean");%>
								<input name="approve" type="submit" class="addPointerEvents"  id="approve" value="Approve" onclick="set('approveDiscardedItems');return checkPrintCheckBox();"/>
							<%}else{%>
								<input name="save" type="submit" class="addPointerEvents"  id="save" value="Save" onclick="set('saveDiscardItems');return checkPrintCheckBox();"/>
								<input name="ret" type="button" id="ret" value="Reset" onclick="resetDomAddRow();"/>
							<%}%>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="plant" id="plant"/>
								<input type="hidden" id="photVal" name="photVal"/>
								<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
								<input type="hidden" name="transferHeaderId" id="transferHeaderId"/>
								<input type="hidden" name="transferItemId" id="transferItemId"/>
								<input type="hidden" name="loginBy" id="loginBy"/>
								<input type="hidden" name="uploadToExcel" id="uploadToExcel"/>
								<input type="hidden" name="saveExcel" id="saveExcel"/>
								<input type="hidden" name="itemBatchNo" id="itemBatchNo"/>
								<input type="hidden" name="discardId" id="discardId"/>
								
							</th>
						</tr>
						 <td><input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' /></td>
					</table>
				</form>
			</div>
			</div>
		</body>
	</html>
