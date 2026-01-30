<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.LaundryRequestItemTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterSetTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterFromStoreTbl"%>
<%@page import="com.cgsl.neura.bean.MasterBedTbl" %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
<%Utility util = Utility.getInstance();
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
HttpSession session1							=	request.getSession(false);
MasterBedTbl masterBedBean						=new MasterBedTbl();
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
ArrayList<LaundryRequestItemTbl> laundryRequestItemBean			=new ArrayList< LaundryRequestItemTbl>();
ArrayList<LaundryRequestItemTbl> list=new ArrayList<LaundryRequestItemTbl>();
	
 %>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<script>
$(document).ready(function(){
	loadValues();
	<%	String usernamee			=	"";	
	HttpSession userses		=	request.getSession(false);
	UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
	if(usernamee!= null) { %>	
	$("#fromStore").val('<%=usernamee%>');
	disableMenuItems1();
<%	}%>
	$("#discardQunatity").blur(function(){  
        if(Number($("#discardQunatity").val()) > Number($("#issuedQunatity").val())) 
        { 
            alert("Obtained discardQunatity cannot greater than issuedQunatity");
            $("#discardQunatity").val('');
            $("#discardQunatity").focus();
            return false;
        }else{
            return true;    
        }
    }); 
	$("#saveForm").validationEngine();
	<%	if(request.getAttribute("status") != null) {
			String status 	=	(String) request.getAttribute("status"); %>
	
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Laundry Request Raised with Request Number', 
				message:  '<%=status%>', 
				timeout:   2000 
			});
	<%	}	%>
	
	$('#save').live('click', function (event) {
		var flag = $("#saveForm").validationEngine('validate');
			
				if(flag){
					document.getElementById("save").disabled = true;
					var jqxhr = $.post("housekeepingWorkListAction.do?dispatch=saveLaundryRequest",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									var temp	=	responseText.split("$");
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Request Laundry', 
											message:  "Laundry Request Raised with Request Number :"+responseText, 
											timeout:   2000 
										});
										//var timer=setInterval(function () {Timer()}, 2000);
										document.getElementById("save").disabled = false;
										$('#saveForm')[0].reset();
										$("#laundryMaterialTbl").empty();
								}) 
				}else{
				document.getElementById("save").disabled = false;
				}
		
	});
	$('#issue').live('click', function (event) {
		var flag = $("#saveForm").validationEngine('validate');
			
				if(flag){
					document.getElementById("issue").disabled = true;
					var jqxhr = $.post("housekeepingWorkListAction.do?dispatch=issueRequestLaundry",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									var temp	=	responseText.split("$");
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Request Laundry', 
											message:  "Issued Sucessfully",
											timeout:   2000 
										});
										//var timer=setInterval(function () {Timer()}, 2000);
										document.getElementById("save").disabled = false;
										$('#saveForm')[0].reset();
										$("#laundryMaterialTbl").empty();
								}) 
				}
		
	});

		


	
});

function PopupCenter(pageURL, title,w,h,criteria) {
	if(document.getElementById("fromStore").value==""){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Create Indent', 
			message:  'Select From Store First', 
			timeout:   2000 
		});
	}else if(document.getElementById("toStore").value==""){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Create Indent', 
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

function disableMenuItems(){
	if(document.getElementById("toStore").value!=''){
		$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("selected","selected");
		$("#toStore option[value!='"+document.getElementById("toStore").value+"']").attr("disabled","disabled");
	}else if(document.getElementById("fromStore").value!=''){
		$("#fromStore option[value='"+document.getElementById("fromStore").value+"']").attr("selected","selected");
		$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
	}
}


function loadValues(){
//alert("RequestItem");
<%	if(request.getAttribute("masterBedBean")!=null && !request.getAttribute("masterBedBean").equals("")){
		System.out.println("******************MasterBean Jsp***********");
		masterBedBean=(MasterBedTbl)request.getAttribute("masterBedBean");
		System.out.println("***********MasterBedId*****"+masterBedBean.getBedId());%>
		document.getElementById("bedId").value='<%=masterBedBean.getBedId()%>';
		document.getElementById("bedId").readOnly   = true;
		document.getElementById("bedName").value='<%=masterBedBean.getBedName()%>';
		document.getElementById("bedName").readOnly   = true;
		document.getElementById("room").value='<%=masterBedBean.getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc()%>';
		document.getElementById("room").readOnly   = true;

		document.getElementById("nursingStation").value='<%=masterBedBean.getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
		document.getElementById("nursingStation").readOnly   = true;
		document.getElementById("floor").value='<%=masterBedBean.getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc() %>';
		document.getElementById("floor").readOnly   = true;
			
<%	}if(request.getAttribute("laundryRequestItemBean")!=null ){
	System.out.println("***********LaundryRequesItemtBean Jsp***************");
	laundryRequestItemBean=(ArrayList<LaundryRequestItemTbl>)request.getAttribute("laundryRequestItemBean");%>
	document.getElementById("itemNameTd").style.display = "none";	
	document.getElementById("itemNameTd1").style.display = "none";
	document.getElementById("itemNameTd2").style.display = "none";
	document.getElementById("itemNameTd3").style.display = "none";
	document.getElementById("itemNameTd4").style.display = "none";
	document.getElementById("itemNameTd5").style.display = "none";
	document.getElementById("setNameTd").style.display = "none";
	document.getElementById("setNameTd1").style.display = "none";
	document.getElementById("setNameTd2").style.display = "none";
	document.getElementById("setNameTd3").style.display = "none";
	//document.getElementById("setNameTd4").style.display = "none";
	//document.getElementById("setNameTd5").style.display = "none";
//	document.getElementById("header1").style.display = "none";
	//document.getElementById("header2").style.display = "none";	
	document.getElementById('header1').style.display = "table-cell";	
	document.getElementById('header2').style.display = "table-cell";
	document.getElementById('header3').style.display = "table-cell";
	document.getElementById('header4').style.display = "none";
	document.getElementById('header5').style.display = "table-cell";

	
	
	<%for(LaundryRequestItemTbl laundryRequestItemBeans:laundryRequestItemBean ){%>
	document.getElementById("laundryrequestItemIdh").value='<%=laundryRequestItemBeans.getLaundryRequestItemId()%>';
	document.getElementById("requestId").value='<%=laundryRequestItemBeans.getLaundryRequestTbl().getLaundryRequestId()%>';
	

	
	
<%}}%>
}


//Autocomplete for setName
$(function() {
	var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
	previousValue = "";
		$( "#setName" ).autocomplete({
			minLength: 2,
			source: "ajaxAction.do?dispatch=searchMaterialsForLaundrySet",
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 350
				});					
			},		
			select: function( event, ui ) {
			//	$(" #itemId").val( ui.item.itemCode );
			//$(" #itemName ").val( ui.item.itemDesc );
				$(" #setName ").val( ui.item.setDesc );
				//$(" #itemIdh ").val( ui.item.itemId );
				$(" #setCode ").val( ui.item.setCode );
				$(" #setIdh ").val( ui.item.setId );
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("setName").value='';
					document.getElementById("setCode").value='';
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
			.append( "<a>" + item.setDesc +"</a>" )
			.appendTo( ul );
			
		};	
		
});
//Autocomplete for itemName
//$(function() {
	function autoComplete(x) {
	var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
	previousValue = "";
		$( "#itemName" ).autocomplete({
			minLength: 3,
		//	source: "ajaxAction.do?dispatch=searchLaundryMaterials",
				source: "ajaxAction.do?dispatch=searchLaundryMaterials&fromStore="+x,
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 350
				});					
			},		
			select: function( event, ui ) {
				$(" #itemId").val( ui.item.itemCode );
				$(" #itemName ").val( ui.item.itemDesc );
				//$(" #setName ").val( ui.item.setDesc );
				$(" #itemIdh ").val( ui.item.itemId );
				//$(" #setIdh ").val( ui.item.setId );
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("itemName").value='';
					document.getElementById("itemId").value='';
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
			.append( "<a>" + item.itemDesc +"</a>" )
			.appendTo( ul );
			
		};	
		
}




function set(target) {
	document.saveForm.dispatch.value	=	target;	
	document.getElementById('otherNameLbl').style.display = "table-cell";
	document.getElementById('otherNameText').style.display = "table-cell";

}

function chkQty(iteration){
	var quant	=	document.getElementById("quantOnHand"+iteration).value;
	var issuedQuant=	document.getElementById("reqdQuant"+iteration).value;
	if(issuedQuant==0){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Request For Set', 
			message:  'Required Quantity should not be zero ', 
			timeout:   2000 
		});
		return false;
	}else if(parseInt(issuedQuant)>parseInt(quant)){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Request For Set', 
			message:  'Requested Quantity should be less than StockQuantity ', 
			timeout:   2000 
		});
		document.getElementById("reqdQuant"+iteration).value="";
		return false;
	}
	//getBatchNo();		
}

function chkQty1(iteration){
	var issuedQuant=	document.getElementById("reqdQuant"+iteration).value;
	var discQuant=	document.getElementById("discQuant"+iteration).value;
	 if(parseInt(discQuant)>parseInt(issuedQuant)){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Request For Set', 
			message:  'Requested discQuant should be less than reqdQuant ', 
			timeout:   2000 
		});
		document.getElementById("discQuant"+iteration).value="";
		return false;
	}
	//getBatchNo();		
}



function enable(value){
	if(value=='Reject'){		
	document.getElementById('otherNameLbl').style.display = "table-cell";
	document.getElementById('otherNameText').style.display = "table-cell";
	document.getElementById('otherNameLbl1').style.display = "table-cell";
	document.getElementById('otherNameText1').style.display = "table-cell";
	document.getElementById("accept").checked = false;
	$('.md span').remove();	
	
	$('#issuedItem').removeClass(" validate[required,custom[onlyNumbers],maxSize[40]]");
	$('#issuedItem').addClass(" validate[optional,custom[onlyNumbers],maxSize[40]]");
	
	$('#comments').removeClass("validate[required]");
	$('#comments').addClass("validate[optional]");
	
					
				
	}else{
		
		document.getElementById('otherNameLbl').style.display = "none";
		document.getElementById('otherNameText').style.display = "none";
		document.getElementById('otherNameLbl1').style.display = "none";
		document.getElementById('otherNameText1').style.display = "none";
		document.getElementById("reject").checked = false;
		$('.md span').remove();
		$('.md').append("<span class='mandatory'>*</span>");		
		 $('#issuedItem').addClass(" validate[required,custom[onlyNumbers],maxSize[40]]");
		 $('#comments').addClass("validate[required]");
		
	}
	

}
//For Fetch Laundry Item
$(function () {
	$('#add').live('click', function (event){
	
		if( document.getElementById("itemName").value==''  || document.getElementById("itemName").value=='' ){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Request Laundry', 
				message:  "Please Select Mandatory Field", 
				timeout:   2000 
				});
				return false;
		} else if(document.getElementById("fromStore").value==""){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Laundry Creation', 
							message:  'Please select From Store', 
							timeout:   2000 
						});
						return false;
					} else if(document.getElementById("toStore").value==""){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Laundry Creation', 
							message:  'Please select To Store', 
							timeout:   2000 
						});
						return false;
					}else{
						if(document.getElementById("laundryMaterialTblLength").value != 0){
							var length = document.getElementById('laundryMaterialTblLength').value;
							var matid	=	document.getElementById("itemName").value;
							var i;
							for(i=1;i<=parseInt(length);i++){
								var materialId	=	document.getElementById('itemName'+i).value;
								if(matid==materialId){
									jQuery.blockUI( { 
									theme:     true, 
									title:    'Laundry Creation', 
									message:  'Record Already Exists', 
									timeout:   2000 
									});
									document.getElementById("itemName").value	=	"";
									document.getElementById('itemName').readOnly=false;
									return false;
								}
							}
						}
		}	$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=searchLaundryMaterialForItem&itemIdh="+document.getElementById("itemIdh").value+"&store="+document.getElementById("fromStore").value,
				dataType:"json",
				success: function(data){
					if(data.length){
						$.each(data, function(i,data){
							addRowToLaundryRequestItemTable1(data);
							//resetServiceValues();
						});
					}else{
						//addRowToMaterialTableIfNoStock(document.getElementById("material").value,document.getElementById("materialD").value);
						//resetServiceValues();
					}
				}
			});
	});

});

//For Laundry Set

$(function () {
	$('#add1').live('click', function (event){
		if( document.getElementById("setName").value=='' ){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Request Laundry', 
				message:  "Please Select Mandatory Field", 
				timeout:   2000 
				});
				return false;
		}	$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=searchLaundryMaterialsForSet&setIdh="+document.getElementById("setIdh").value+"&store="+document.getElementById("fromStore").value,
				dataType:"json",
				success: function(data){
					if(data.length){
						$.each(data, function(i,data){
							addRowToLaundryRequestItemTable1(data);
							//resetServiceValues();
						});
					}else{
					//	addRowToMaterialTableIfNoStock(document.getElementById("material").value,document.getElementById("materialD").value);
						//resetServiceValues();
					}
				}
			});
		
		
	});

});

function disableMenuItems1(){
	if(document.getElementById("fromStore").value!=''){
		$("#fromStore option[value='"+document.getElementById("fromStore").value+"']").attr("selected","selected");
		$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
	}else if(document.getElementById("toStore").value!=''){
		$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("selected","selected");
		$("#toStore option[value!='"+document.getElementById("toStore").value+"']").attr("disabled","disabled");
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

function addRowToLaundryRequestItemTable1(data){
	//alert("1");
	var tbl 		= document.getElementById('laundryMaterialTbl');
	var iteration	= tbl.rows.length;	
	
	var row = tbl.insertRow(iteration);
	
	
	
	var cell10 		= 	row.insertCell(0);
	var el10			=	document.createElement("div");
	el10.id			=	"serSno"+iteration;
	el10.name		=	"serSno"+iteration;
	var textNode 	= 	document.createTextNode(iteration);
	el10.appendChild(textNode);
	cell10.appendChild(el10);										
	
	var el11a  		= 	document.createElement('input') ;
	el11a.type		=	'hidden';
	el11a.name		=	'itemIdh'+iteration;
	el11a.id		=	'itemIdh'+iteration;
	el11a.value		=	data.itemId;
	cell10.appendChild(el11a);
	var el11b 		= 	document.createElement('input') ;
	el11b.type		=	'hidden';
	el11b.name		=	'setIdh'+iteration;
	el11b.id		=	'setIdh'+iteration;
	el11b.value		=	data.setId;
	cell10.appendChild(el11b);
	
	
			
	var cell0 = row.insertCell(1);
	var el0=document.createElement("div");
	el0.id="itemName1h"+iteration;
	el0.name="itemName1h"+iteration;
	var textNode = document.createTextNode(data.itemDesc);
	el0.appendChild(textNode);
	var el0h = document.createElement('input');
	el0h.type="hidden";
	el0h.id="itemName"+ iteration;
	el0h.name="itemName"+ iteration;
	el0h.value=data.itemDesc;
	cell0.appendChild(el0h);
	cell0.appendChild(el0);
	
	var cell1 = row.insertCell(2);
	var el1=document.createElement("div");
	el1.id="setDesc1h"+iteration;
	el1.name="setDesc1h"+iteration;
	var textNode = document.createTextNode(data.setDesc);
	el1.appendChild(textNode);
	var el1h = document.createElement('input');
	el1h.type="hidden";
	el1h.id="setDesc"+ iteration;
	el1h.name="setDesc"+ iteration;
	el1h.value=data.setDesc;
	cell1.appendChild(el1h);
	cell1.appendChild(el1);
	
	
	var cell4 = row.insertCell(3);
	var el4 = document.createElement('div');
	el4.name = 'quantOnHand1' + iteration;
	el4.id 	= 'quantOnHand1' + iteration;
	var textNode =	document.createTextNode(data.quant);
	el4.appendChild(textNode);
	
	
	var el4h = document.createElement('input');
	el4h.type="hidden";
	el4h.id="quantOnHand"+ iteration;
	el4h.name="quantOnHand"+ iteration;
	el4h.value=data.quant;
	cell4.appendChild(el4h);
	cell4.appendChild(el4);
	//cell4.appendChild(el51);
	
	var cell5 = row.insertCell(4);
	var el5=document.createElement("input");
	el5.type = 'text';
	el5.id="reqdQuant"+iteration;
	el5.name="reqdQuant"+iteration;
	//el5.onblur=chkQty(iteration);
	el5.onblur	=	function (){chkQty(iteration);};
	el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
	el5.value="";
	cell5.appendChild(el5);
	
	
	
	var cell51 = row.insertCell(5);
	var el51=document.createElement("input");
	el51.type = 'text';
	el51.id="discQuant"+iteration;
	el51.name="discQuant"+iteration;
	el51.onblur	=	function (){chkQty1(iteration);};
	el51.setAttribute('class','input_field_medium validate[optional,custom[onlyNumbers]]');
	el51.value="";
	cell51.appendChild(el51);
	
	
	
	
	
	var cell7 = row.insertCell(6);
	var el7 = document.createElement('img');
	el7.id = 'del'+iteration;
	el7.name = 'del'+iteration;
	el7.src="images/delete.png";
	//el7.onclick = function(event){deleteRecordFromLaundryTable(event.target.id)};
	el7.onclick = function(event){deleteRecordFromLaundryTable(iteration)};
	cell7.appendChild(el7);
	
	document.getElementById("laundryMaterialTblLength").value=iteration;
	

	
}

		/* function clinicalDashBoard(){
					
					alert("hello");
					var url='clinicalRecordDashBoard.jsp';
					var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:990; dialogHeight:680; dialogLeft:80px; dialogTop:40px;');
			} */

function deleteRecordFromLaundryTable(index) {
	document.getElementById('del' + index).onclick			=	"";
	$('<div></div>').appendTo('body')
		.html('<div><h6><br> Do you want to Delete?</h6></div>')
		.dialog({
			modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
			width: 'auto', resizable: false,
			buttons: {
				No: function () {
					$(this).dialog("close");
					document.getElementById('del' + index).onclick			=	function(){deleteRecordFromLaundryTable(index)};
				},
				Yes: function () {
					var length  	= 	document.getElementById('laundryMaterialTblLength').value;
					document.getElementById("laundryMaterialTbl").deleteRow(index);
					for(var i=index+1;i<=length;i++) {
						(function(i) {
							var j	=	i-1;
							document.getElementById('itemName1h' + i).id			=	'itemName1h' + j;
							document.getElementById('itemName1h' + j).name			=	'itemName1h' + j;
							document.getElementById('itemName' + i).id				=	'itemName' + j;
							document.getElementById('itemName' + j).name			=	'itemName' + j;
							
							document.getElementById('setDesc1h' + i).id				=	'setDesc1h' + j;
							document.getElementById('setDesc1h' + j).name			=	'setDesc1h' + j;
							document.getElementById('setDesc' + i).id				=	'setDesc' + j;
							document.getElementById('setDesc' + j).name			    =	'setDesc' + j;
							
							
							document.getElementById('quantOnHand1' + i).id				=	'quantOnHand1' + j;
							document.getElementById('quantOnHand1' + j).name			=	'quantOnHand1' + j;
							
							document.getElementById('quantOnHand' + i).id				=	'quantOnHand' + j;
							document.getElementById('quantOnHand' + j).name				=	'quantOnHand' + j;
							
							document.getElementById('reqdQuant' + i).id					=	'reqdQuant' + j;
							document.getElementById('reqdQuant' + j).name				=	'reqdQuant' + j;
							
							document.getElementById('discQuant' + i).id					=	'discQuant' + j;
							document.getElementById('discQuant' + j).name				=	'discQuant' + j;

							document.getElementById('serSno' + i).id					=	'serSno' + j;
							document.getElementById('serSno' + j).name				=	'serSno' + j;
							document.getElementById('serSno' + j).innerHTML 	=	j;
							
							document.getElementById('del' + i).id			=	'del' + j;
							document.getElementById('del' + j).name			=	'del' + j;
							document.getElementById('del' + j).onclick		=	function(){deleteRecordFromLaundryTable(j)};
						}(i));	
					}
					document.getElementById('laundryMaterialTblLength').value			=	length-1;
					if(document.getElementById('laundryMaterialTblLength').value == 0) {
						document.getElementById("laundryMaterialTbl").deleteRow(0);
					}										
					$(this).remove();
				}
			},
			close: function (event, ui) {
				$(this).remove();
				if(document.getElementById('laundryMaterialTblLength').value != 0){
					document.getElementById('del' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
				}
			}
		});
	}

			
			function myFunction() {
			    var x = document.getElementById("fromStore").value;
			    autoComplete(x);
				return x;
			}

</script>

<div id="content">
	<div id="wrapper">
		<div style="" id="titletxt">
              <h3>Request For Linen</h3>  
            </div>
			
	<!-- >	<h3>Request For Linen</h3>-->
			<form id="saveForm" name="saveForm" action="housekeepingWorkListAction.do" method="post">
				<table width="100%" border="0">
					<table width="100%" border="0">
					<tr>
							<td width="40%" align="right"> From Store<span class="mandatory">*</span></td>
							<td>
								<select name="fromStore" id="fromStore" class="input_field_mdropdown validate[required]" onchange="myFunction()">
								<option value="">Select</option>
								<option value="1034">LAUNDRY FIRST FLOOR BLOCK 3</option>
							</select>
							</td></tr><tr>
							<td  align="right"> To Store<span class="mandatory">*</span></td>
							<td>
								<select name="toStore" id="toStore" class="input_field_mdropdown validate[required]" onchange="disableMenuItems()">
								<option value="">Select</option>
									<option value="1033">LAUNDRY STORE</option>
							</select>
							</td>
					</tr>
					<tr>	
							<td align="right" id="itemNameTd" >Item Name<span class="mandatory">*</span></td>
							<td   id="itemNameTd1" ><input type="text" id="itemName" name="itemName" style="text-transform:capitalize;"   maxlength="40" /> 
							<input type="button" name="add" id="add" value="Fetch"></td>
							<!-- <td  width="25%" align="right" id="setNameTd" >Set Name</td>
							<td  width="25%" id="setNameTd1" ><input type="text" id="setName" name="setName" style="text-transform:capitalize;"  maxlength="40" /> 
							<input type="button" name="add1" id="add1" value="Fetch"></td> -->	
					</tr>
					<tr>						
							<td  align="right" id="itemNameTd2">Item Code<span class="mandatory">*</span> </td>
							<td   id="itemNameTd3"><input type="text" id="itemId" name="itemId"  maxlength="40" readOnly /> </td>
							<!-- <td  width="25%" align="right" id="setNameTd2">Set Code</td>
							<td  width="25%" id="setNameTd3"><input type="text" id="setCode" name="setCode"  maxlength="40" readOnly /> </td>
							  <td  width="25%" align="right">Quantity<span class="mandatory">*</span> </td>
							<td  width="25%" ><input type="text" id="quantity" name="quantity" style="text-transform:capitalize;"  class="input_field_medium validate[required,custom[onlyNumbers],maxSize[3]]" maxlength="3" /> </td>-->
					</tr>
				           <tr height="auto">
						            <td colspan="4" valign="top">
						            	<table id="laundryMaterialTbl" width="100%">
							            	<thead>
												<tr class="hder" valign="top">
												<th>S.No</th>
												  <th>Item Description</th>
												  <th>Set Description</th>
												  <th>Available Quantity</th>
												  <th>Requested Quantity</th>
												  <th>To be Discarded</th>
												  <th id="header4">Delete</th>
												</tr>
								          </thead>
						<%if (request.getAttribute("laundryRequestItemBean")!=null){
							list=(ArrayList<LaundryRequestItemTbl>)request.getAttribute("laundryRequestItemBean");
										  int i=0;
										//	if(list!=null ){
											for(LaundryRequestItemTbl list1:list){
												System.out.println("****************If list******");
												i++;%>
												<tr><% if(list1 !=null){%>
													<td><%=i%></td>
												<% }else{%>
													<td></td>
												<%}%>
												<% if(list1.getLaundryInventoryTbl().getMasterLaundryItemTbl().getItemDesc() !=null){%>
													<td><%=list1.getLaundryInventoryTbl().getMasterLaundryItemTbl().getItemDesc()%></td>
												<% }else{%>
													<td></td>
												<%}%>
												<% if(list1.getMasterLaundrySetTbl().getSetDesc() !=null){%>
													<td><%=list1.getMasterLaundrySetTbl().getSetDesc()%></td>
												<% }else{%>
													<td></td>
												<%}%>
												<% if(list1.getLaundryInventoryTbl().getMasterLaundryItemTbl().getQuantity() !=null){%>
													<td align="center"><%=list1.getLaundryInventoryTbl().getMasterLaundryItemTbl().getQuantity()%></td>
												<% }else{%>
													<td></td>
												<%}%>
												<% if(list1.getRequestedQuantity() !=null){%>
													<td align="center"><%=list1.getRequestedQuantity()%></td>
												<% }else{%>
													<td></td>
												<%}%>
												<td  align="center" ><input type="text" id="issuedQunatity" name="issuedQunatity" style="text-transform:capitalize;"   maxlength="40" />
												<td><textarea id="issuedRemarks" name="issuedRemarks" cols="17" rows="3"   ></textarea></td>
												<td  align="center" ><input type="text" id="discardQunatity" name="discardQunatity" style="text-transform:capitalize;"   maxlength="40" />
												<td><textarea id="discardRemarks" name="discardRemarks" cols="17" rows="3"   ></textarea></td>		
										<%	}
										  %> 
						<%}%>			  			
									<input name="laundryMaterialTblLength" id="laundryMaterialTblLength" type="hidden" value="0" />
										</table>
									</td>
							</tr>							
								<tr>
									<th class="tblFooters" align="right" colSpan="4">
									&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
									<%	if(request.getAttribute("buttonText") != null ) {	
											if(request.getAttribute("buttonText").equals("Issued")){
											
											}else{%>
											 	<input type="submit" name="discard" id="discard" value="Discard" onclick="set('disacrdRequestLaundry')"  />
											<!-- 	<input type="submit" name="issue" id="issue" value="Issue" onclick="set('issueRequestLaundry')" />-->
											<input type="button" name="issue" id="issue" value="issue">
													
										<%	}
										} else {%>
											<input type="button" name="save" id="save" value="Save">
									<%	}%>	
									<input type="hidden" name="requestId" id="requestId"/>	
									<input type="hidden" name="dispatch" id="dispatch"/>
									<input type="hidden" name="itemCode" id="itemCode"/>
									<input type="hidden" name="setName" id="setName"/>
									<input type="hidden" name="itemIdh" id="itemIdh"/>
									<input type="hidden" name="setIdh" id="setIdh"/>
									<input type="hidden" name="laundryrequestItemIdh" id="laundryrequestItemIdh"/>
									</th>
								</tr>											
					</table>				 
			</form>
		</div>
	</div>
</div>
</body>
</html>