function addRowForBloodBank(str,payerName,name,payerGrp,patientId,episodeId,rateType,interPatCat)	{
	var service				=	str;
	var payer				=	name;
	xmlHttp					=	GetXmlHttpObject();
	if(xmlHttp == null) {
		alert ("Your browser does not support AJAX!");
		return;
	} else {
		var url        		=   "ajaxAction.do?dispatch=getServicePriceFromPayer&service="+service+"&payer="+payerName+"&payerPlan="+payer+"&payerGroup="+payerGrp+"&patientId="+patientId+"&episodeId="+episodeId+"&rateType="+rateType+"&interPatCat="+interPatCat;
		xmlHttp.onreadystatechange	=	matChangedSerForBloodBank;
		xmlHttp.open("GET",url,true);
		xmlHttp.send(null);
		jQuery.blockUI({ css: { border: 'none', 
								padding: '10px', 
								backgroundColor: '#000', 
								'-webkit-border-radius': '10px', 
								'-moz-border-radius': '10px', 
								opacity: .5, 
								color: '#fff'
							} });
	}
}
function matChangedSerForBloodBank() {   
	if (xmlHttp.readyState == 4) { 
		var results					=	xmlHttp.responseText;		
		if(results != null && results !="") {
			var items		=	results.split("@");
			var count		=	items.length;
			var i			=	0;
			while(i<count) {
				var serviceGroup	=	items[i].split("#");
				if(serviceGroup[0] != 1003) {
					addServiceRowsForBloodBank(items[i]);
				}
				i++;
			}
			document.getElementById('bloodBankServiceId').value = "";
			jQuery.unblockUI();
		}else{
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Service not attached to Selected Payer Plan', 
				timeout:   3000 
			});
		}
	}
}
function addServiceRowsForBloodBank(result) {
	jQuery.unblockUI();
	var orderedItems	=	document.getElementById('previousOrders').value;
	var items			=	result.split("#");
	var n 				= 	orderedItems.indexOf(items[4]);
	var preViousFalg	=	false;
	var currentFalg		=	false;
	if(parseInt(n)>=0){
		preViousFalg=true;
	}
	var tblLength=document.getElementById('bloodBankServiceTblLength').value;
	for(var i=1;i<=tblLength;i++){
		if(document.getElementById('bloodBankService'+i).value == items[4]){
			currentFalg=true;
		}
	}
	if(preViousFalg || currentFalg){
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Service has been ordered. Do you want to add it?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					Yes: function () {
						$(this).remove();
						adjustServiceTableForBloodBank(result);
					},
					No: function () {
						$(this).dialog("close");
						bloodBankClear();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					bloodBankClear();
				}
			});
	}else{
		adjustServiceTableForBloodBank(result);
	}
}
function adjustServiceTableForBloodBank(result) {
		var tbl 		= 	document.getElementById('bloodBankServiceTbl');
		var length  	= 	tbl.rows.length;
		if(parseInt(length)==0){
			placeOrderForBloodBank(result,0);
			document.getElementById('bloodBankServiceTblLength').value	=	1;
		}else if(parseInt(length)==1){
			placeOrderForBloodBank(result,1);
			document.getElementById('bloodBankServiceTblLength').value	=	1;
		}else{
			var items		=	result.split("#");
			var groupId		=	items[0];
			var rowNo=0,rowNo1=0;
			rowNo	=	length;
			if(parseInt(rowNo)<parseInt(length)){
				for(var i=parseInt(length)-1;i>=parseInt(rowNo);i--) {
					(function(i) {
						var j	=	i+1;
						document.getElementById('bloodBankServiceGroup'+i).id		=	'bloodBankServiceGroup' + j;
						document.getElementById('bloodBankServiceGroup'+j).name		=	'bloodBankServiceGroup' + j;
						document.getElementById('bloodBankService' + i).id			=	'bloodBankService' + j;
						document.getElementById('bloodBankService' + j).name		=	'bloodBankService' + j;
						document.getElementById('bloodBankServiceAlias' + i).id		=	'bloodBankServiceAlias' + j;
						document.getElementById('bloodBankServiceAlias' + j).name	=	'bloodBankServiceAlias' + j;
						document.getElementById('bloodBankServicePrice' + i).id		=	'bloodBankServicePrice' + j;
						document.getElementById('bloodBankServicePrice' + j).name	=	'bloodBankServicePrice' + j;
						document.getElementById('bloodBankCapturedFrom' + i).id		=	'bloodBankCapturedFrom' + j;
						document.getElementById('bloodBankCapturedFrom' + j).name	=	'bloodBankCapturedFrom' + j;
						document.getElementById('bloodBankReqQty' + i).id			=	'bloodBankReqQty' + j;
						document.getElementById('bloodBankReqQty' + j).name			=	'bloodBankReqQty' + j;
						document.getElementById('bloodBankReqDate' + i).id			=	'bloodBankReqDate' + j;
						document.getElementById('bloodBankReqDate' + j).name		=	'bloodBankReqDate' + j;
						document.getElementById('bloodBankReqTime' + i).id			=	'bloodBankReqTime' + j;
						document.getElementById('bloodBankReqTime' + j).name		=	'bloodBankReqTime' + j;
						document.getElementById('bloodBankRemarks' + i).id			=	'bloodBankRemarks' + j;
						document.getElementById('bloodBankRemarks' + j).name		=	'bloodBankRemarks' + j;
						document.getElementById('bloodBankServcDel' + i).id			=	'bloodBankServcDel' + j;
						document.getElementById('bloodBankServcDel' + j).name		=	'bloodBankServcDel' + j;
						document.getElementById('bloodBankSerPackId' + i).id		=	'bloodBankSerPackId' + j;
						document.getElementById('bloodBankSerPackId' + j).name		=	'bloodBankSerPackId' + j;
						document.getElementById('bloodBankSerSno' + i).id			=	'bloodBankSerSno' + j;
						document.getElementById('bloodBankSerSno' + j).name			=	'bloodBankSerSno' + j;
						document.getElementById('bloodBankSerSno' + j).innerHTML 	=	j;
						document.getElementById('bloodBankServcDel' + j).onclick		=	function(){deleteRecordFromServicesTableForBloodBank(j)};
					}(i));
				}
			}
			placeOrderForBloodBank(result,parseInt(rowNo));
			document.getElementById('bloodBankServiceTblLength').value	=	length;
		}
	}
	//Delete from Services Table
	function deleteRecordFromServicesTableForBloodBank(index) {
		document.getElementById('bloodBankServcDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('bloodBankServcDel' + index).onclick			=	function(){deleteRecordFromServicesTableForBloodBank(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('bloodBankServiceTblLength').value;
						document.getElementById("bloodBankServiceTbl").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('bloodBankServiceGroup'+i).id		=	'bloodBankServiceGroup' + j;
								document.getElementById('bloodBankServiceGroup'+j).name		=	'bloodBankServiceGroup' + j;
								document.getElementById('bloodBankService' + i).id			=	'bloodBankService' + j;
								document.getElementById('bloodBankService' + j).name		=	'bloodBankService' + j;
								document.getElementById('bloodBankServicePrice' + i).id		=	'bloodBankServicePrice' + j;
								document.getElementById('bloodBankServicePrice' + j).name	=	'bloodBankServicePrice' + j;
								document.getElementById('bloodBankServiceAlias' + i).id		=	'bloodBankServiceAlias' + j;
								document.getElementById('bloodBankServiceAlias' + j).name	=	'bloodBankServiceAlias' + j;
								document.getElementById('bloodBankCapturedFrom' + i).id		=	'bloodBankCapturedFrom' + j;
								document.getElementById('bloodBankCapturedFrom' + j).name	=	'bloodBankCapturedFrom' + j;
								document.getElementById('bloodBankReqQty' + i).id			=	'bloodBankReqQty' + j;
								document.getElementById('bloodBankReqQty' + j).name			=	'bloodBankReqQty' + j;
								document.getElementById('bloodBankReqDate' + i).id			=	'bloodBankReqDate' + j;
								document.getElementById('bloodBankReqDate' + j).name		=	'bloodBankReqDate' + j;
								document.getElementById('bloodBankReqTime' + i).id			=	'bloodBankReqTime' + j;
								document.getElementById('bloodBankReqTime' + j).name		=	'bloodBankReqTime' + j;
								document.getElementById('bloodBankRemarks' + i).id			=	'bloodBankRemarks' + j;
								document.getElementById('bloodBankRemarks' + j).name		=	'bloodBankRemarks' + j;
								document.getElementById('bloodBankServcDel' + i).id			=	'bloodBankServcDel' + j;
								document.getElementById('bloodBankServcDel' + j).name		=	'bloodBankServcDel' + j;
								document.getElementById('bloodBankSerPackId' + i).id		=	'bloodBankSerPackId' + j;
								document.getElementById('bloodBankSerPackId' + j).name		=	'bloodBankSerPackId' + j;
								document.getElementById('bloodBankSerSno' + i).id			=	'bloodBankSerSno' + j;
								document.getElementById('bloodBankSerSno' + j).name			=	'bloodBankSerSno' + j;
								document.getElementById('bloodBankSerSno' + j).innerHTML 	=	j;
								document.getElementById('bloodBankServcDel' + j).onclick		=	function(){deleteRecordFromServicesTableForBloodBank(j)};
							}(i));	
						}
						document.getElementById('bloodBankServiceTblLength').value		=	length-1;
						if(document.getElementById('bloodBankServiceTblLength').value == 0) {
							document.getElementById("bloodBankServiceTbl").style.display ="none";
							document.getElementById("indicationTbl").style.display ="none";
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('bloodBankServiceTblLength').value != 0){
						document.getElementById('bloodBankServcDel' + index).onclick			=	function(){deleteRecordFromServicesTableForBloodBank(index)};
					}
				}
			});
	}
	function placeOrderForBloodBank(result,rowNo){
		document.getElementById("bloodBankServiceTbl").style.display ="table";
		var items		=	result.split("#");
		var mlastRow	=	document.getElementById('bloodBankServiceTbl').rows.length;
		var tbl 		= 	document.getElementById('bloodBankServiceTbl');
		// if there's no header row in the table, then iteration = lastRow + 1
		var lastRow		=	rowNo;
		var iteration 	= 	lastRow;
		var row 		= 	tbl.insertRow(lastRow);		
		if(lastRow==0) {
			$(row).addClass('hder'); 
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('S.No');
			cell0.appendChild(textNode);
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode('Service Group');
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(2);
			var cel2=document.createElement("div");
			var sp2 = document.createElement("span");
			sp2.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp2.appendChild(sptxt);
			var textNode = document.createTextNode('Component');
			cel2.appendChild(textNode);
			cel2.appendChild(sp2);
			cell2.appendChild(cel2);
			
			var cell3 = row.insertCell(3);
			var cel3=document.createElement("div");
			var sp3 = document.createElement("span");
			sp3.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp3.appendChild(sptxt);
			var textNode = document.createTextNode('Req.Quantity');
			cel3.appendChild(textNode);
			cel3.appendChild(sp3);
			cell3.appendChild(cel3);
			
			var cell4 = row.insertCell(4);
			var cel4=document.createElement("div");
			var sp4 = document.createElement("span");
			sp4.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp4.appendChild(sptxt);
			var textNode = document.createTextNode('Req. Date');
			cel4.appendChild(textNode);
			cel4.appendChild(sp4);
			cell4.appendChild(cel4);
			
			var cell5 = row.insertCell(5);
			var cel5=document.createElement("div");
			var sp5 = document.createElement("span");
			sp5.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp5.appendChild(sptxt);
			var textNode = document.createTextNode('Req. Time');
			cel5.appendChild(textNode);
			cel5.appendChild(sp5);
			cell5.appendChild(cel5);
			
			var cell6 = row.insertCell(6);
			var textNode = document.createTextNode('Remarks');
			cell6.appendChild(textNode);
			
			var cell7 = row.insertCell(7);
			var textNode = document.createTextNode('Delete');
			cell7.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById("indicationTbl").style.display ="table";
		//S.NO
		var cell0 		= 	row.insertCell(0);
		var el0			=	document.createElement("div");
		el0.id			=	"bloodBankSerSno"+iteration;
		el0.name		=	"bloodBankSerSno"+iteration;
		var textNode 	= 	document.createTextNode(iteration);
		el0.appendChild(textNode);
		cell0.appendChild(el0);
		//Service Group
		var cell2 		= 	row.insertCell(1);
		var el2 		= 	document.createTextNode(items[1]);
		cell2.appendChild(el2);
		//hidden Variables(serviceGroup and CapturedFrom)
		var el21 		= 	document.createElement('input') ;
		el21.type		=	'hidden';
		el21.name		=	'bloodBankServiceGroup'+iteration;
		el21.id			=	'bloodBankServiceGroup'+iteration;
		el21.value		=	items[0];
		cell2.appendChild(el21);
		//hidden for caputredFrom
		var el21h 		= 	document.createElement('input') ;
		el21h.type		=	'hidden';
		el21h.name		=	'bloodBankCapturedFrom'+iteration;
		el21h.id		=	'bloodBankCapturedFrom'+iteration;
		el21h.value		=	'ClinicalDashboard';
		cell2.appendChild(el21h);
		
		//Service Name(Component)
		var cell3 		=	row.insertCell(2);
		var el3 		=	document.createTextNode(items[5]);
		cell3.appendChild(el3); 
		//hidden for Dept
		var el31 		= 	document.createElement('input') ;
		el31.type		=	'hidden';
		el31.name		=	'bloodBankDepartment'+iteration;
		el31.id			=	'bloodBankDepartment'+iteration;
		el31.value		=	items[2];
		cell3.appendChild(el31);
		//Req.Quantity
		var cell4 		= 	row.insertCell(3);
		var el41 		= 	document.createElement('input');
		el41.type 		= 	'text';
		el41.name 		= 	'bloodBankReqQty' + iteration;
		el41.id 		= 	'bloodBankReqQty' + iteration;
		el41.className	=	"input_field validate[required,custom[onlyNumbers]]";
		cell4.appendChild(el41);
		var el41 		= 	document.createElement('input') ;
		el41.type		=	'hidden';
		el41.name		=	'bloodBankService'+iteration;
		el41.id			=	'bloodBankService'+iteration;
		el41.value		=	items[4];
		cell4.appendChild(el41);	 
		var el51 		= 	document.createElement('input');
		el51.type 		= 	'hidden';
		el51.name 		= 	'bloodBankServicePrice' + iteration;
		el51.id 		= 	'bloodBankServicePrice' + iteration;
		el51.value		=	items[7];
		cell4.appendChild(el51);
		//Req Date
		var cell13 		=	row.insertCell(4);
		var el3 		= 	document.createElement('input');
		el3.type 		= 	'text';
		el3.name 		= 	'bloodBankReqDate' + iteration;
		el3.id 			= 	'bloodBankReqDate' + iteration;
		el3.setAttribute('class','input_field_medium validate[required,custom[custdate]] text-input datepicker ');
		cell13.appendChild(el3);
		//Req Time
		var cell5 		=	row.insertCell(5);
		var el5 		= 	document.createElement('input');
		el5.type 		= 	'text';
		el5.name 		= 	'bloodBankReqTime' + iteration;
		el5.id 			= 	'bloodBankReqTime' + iteration;
		el5.setAttribute('class','input_field_medium validate[required] text-input timepicker ');
		cell5.appendChild(el5);
		//Remarks
		var cell6 		=	row.insertCell(6);
		//var el6 		= 	document.createElement('input');
		var el6 		= 	document.createElement('textarea');
		//el6.type 		= 	'text';
		el6.name 		= 	'bloodBankRemarks' + iteration;
		el6.id 			= 	'bloodBankRemarks' + iteration;
		cell6.appendChild(el6);
		//Delete
		var cell10 = row.insertCell(7);
		var el10 = document.createElement('img');
		el10.name = 'bloodBankServcDel' + iteration;
		el10.id = 'bloodBankServcDel' + iteration;
		el10.src="images/delete.png";
		el10.onclick = function(){deleteRecordFromServicesTableForBloodBank(iteration)};
		cell10.appendChild(el10);
		//hidden
		var el11c 		= 	document.createElement('input');
		el11c.type 		= 	'hidden';
		el11c.name 		= 	'bloodBankServiceAlias' + iteration;
		el11c.id 		= 	'bloodBankServiceAlias' + iteration;
		el11c.value		=	items[5];
		cell10.appendChild(el11c);
		//hidden
		var el1111c 		= 	document.createElement('input');
		el1111c.type 	= 	'hidden';
		el1111c.name 	= 	'bloodBankSerPackId' + iteration;
		el1111c.id 		= 	'bloodBankSerPackId' + iteration;
		el1111c.value	=	items[11];
		cell10.appendChild(el1111c);
		
		bloodBankClear();
		dynamicCal(iteration);
		$("#orderForm").validationEngine();
	}
	function dynamicCal(iteration) {
		$('#bloodBankReqDate'+iteration).datepicker({
			minDate: new Date,
			dateFormat: 'dd/mm/yy',
		});
		$('#bloodBankReqTime'+iteration).timepicker();
		document.getElementById('bloodBankReqDate'+iteration).readOnly=true;
	} 
	function enableIndication() {
		if(document.getElementById("indication").value=='surgery' ) {
			document.getElementById("surgeryIndicationRow").style.display="table-row";
		}else {
			document.getElementById("previousTranfusion").value="";
			document.getElementById("tranfusionReaction").value="";
			document.getElementById("surgeryIndicationRow").style.display="none";
		} 
	}
	
