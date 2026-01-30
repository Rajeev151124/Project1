	function addServiceRows(result) {
		jQuery.unblockUI();
		var orderedItems	=	document.getElementById('previousOrders').value;
	//	alert("orderedItems"+orderedItems);
		var items			=	result.split("#");
		var n 				= 	orderedItems.indexOf(items[4]);
	//	alert("orderItemsIndex"+n);
		var preViousFalg	=	false;
		var currentFalg		=	false;
		if(parseInt(n)>=0){
			preViousFalg=true;
		}
		var tblLength=document.getElementById('serviceTblLength').value;
		//alert("tblLength"+tblLength);
		for(var i=1;i<=tblLength;i++){
			if(document.getElementById('service'+i).value == items[4]){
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
							adjustServiceTable(result);
						},
						No: function () {
							$(this).dialog("close");
							resetServiceValue();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						resetServiceValue();
					}
				});
		}else{
			adjustServiceTable(result);
		}
	}
	function getDrugMaterialIdFromMaterialSFS(val){
		document.getElementById('molecule').value=val;
		$("select[name='molecule'] option[value='"+val+"']").attr("selected", true);
		getDrugsBasedOnGeneric(val,'allergenID')
	}
	function addRadiotheraphyServiceRows(result) {
	//	alert("Add Row");
		jQuery.unblockUI();
		var orderedItems	=	document.getElementById('previousOrdersr').value;
		//alert("orderedItems"+orderedItems);
		var items			=	result.split("#");
		var n 				= 	orderedItems.indexOf(items[4]);
		//alert("orderItemsIndex"+n);
		var preViousFalg	=	false;
		var currentFalg		=	false;
		if(parseInt(n)>=0){
			preViousFalg=true;
		}
		var tblLength=document.getElementById('radioTheraphyserviceTblLength').value;
		//alert("tblLength"+tblLength);
		for(var i=1;i<=tblLength;i++){
			if(document.getElementById('rservice'+i).value == items[4]){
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
							adjustRadiotheraphyServiceTable(result);
						},
						No: function () {
							$(this).dialog("close");
							resetRadioTheraphyServiceValue();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						resetRadioTheraphyServiceValue();
					}
				});
		}else{
			adjustRadiotheraphyServiceTable(result);
		}
	}
	
	function placRadioTheraphyeOrder(result,rowNo){
		//alert("Callin PlaceOreder");
		document.getElementById("radioTheraphyserviceTbl").style.display ="table";
		var items		=	result.split("#");
		var mlastRow	=	document.getElementById('radioTheraphyserviceTbl').rows.length;
		var tbl 		= 	document.getElementById('radioTheraphyserviceTbl');
		console.log('---in add---'+rowNo);
		var lastRow		=	rowNo;
		var iteration 	= 	lastRow;
		var row 		= 	tbl.insertRow(lastRow);		
		if(lastRow==0) {
			$(row).addClass('rhder'); 
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('S.No');
			cell0.appendChild(textNode);
			var cell20 = row.insertCell(1);
			var textNode = document.createTextNode('Service Group');
			cell20.appendChild(textNode);
			var cell01 = row.insertCell(2);
			var textNode = document.createTextNode('Department');
			cell01.appendChild(textNode);
			var cell21 = row.insertCell(3);
			var textNode = document.createTextNode('Service');
			cell21.appendChild(textNode);
			var cell21h = row.insertCell(4);
			if(document.getElementById("encounterDeptId").value!="1074"){
				cell21h.style =	'display:none';
			}
			var textNode = document.createTextNode('Price');
			cell21h.appendChild(textNode);
			var cell02 = row.insertCell(5);				
			var textNode = document.createTextNode('No of Fraction');
			cell02.appendChild(textNode);
			var cell23 = row.insertCell(6);
			var textNode = document.createTextNode('Description');
			cell23.appendChild(textNode);
			var cell26 = row.insertCell(7);
			var textNode = document.createTextNode('Remove');
			cell26.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		var cell0 		= 	row.insertCell(0);
		var el0			=	document.createElement("div");
		el0.id			=	"rserSno"+iteration;
		el0.name		=	"rserSno"+iteration;
		var textNode 	= 	document.createTextNode(iteration);
		el0.appendChild(textNode);
		cell0.appendChild(el0);										
		var el11 		= 	document.createElement('input') ;
		el11.type		=	'hidden';
		el11.name		=	'rpayerPlan'+iteration;
		el11.id			=	'rpayerPlan'+iteration;
		el11.value		=	items[9];
		cell0.appendChild(el11);
		
		var el11a 		= 	document.createElement('input') ;
		el11a.type		=	'hidden';
		el11a.name		=	'rmatBillHeadsCode'+iteration;
		el11a.id		=	'rmatBillHeadsCode'+iteration;
		el11a.value		=	items[18];
		cell0.appendChild(el11a);
		var el11b 		= 	document.createElement('input') ;
		el11b.type		=	'hidden';
		el11b.name		=	'rmatMtposMara'+iteration;
		el11b.id		=	'rmatMtposMara'+iteration;
		el11b.value		=	items[19];
		cell0.appendChild(el11b);
		
		var cell2 		= 	row.insertCell(1);
		var el2 		= 	document.createTextNode(items[1]);
		cell2.appendChild(el2);
		var el21 		= 	document.createElement('input') ;
		el21.type		=	'hidden';
		el21.name		=	'rserviceGroup'+iteration;
		el21.id			=	'rserviceGroup'+iteration;
		el21.value		=	items[0];
		cell2.appendChild(el21);
		var el21h 		= 	document.createElement('input') ;
		el21h.type		=	'hidden';
		el21h.name		=	'rcapturedFrom'+iteration;
		el21h.id		=	'rcapturedFrom'+iteration;
		el21h.value		=	'ClinicalDashboard';
		cell2.appendChild(el21h);	
		
		var cell3 		=	row.insertCell(2);
		var el3 		=	document.createTextNode(items[3]);
		cell3.appendChild(el3); 
		var el31 		= 	document.createElement('input') ;
		el31.type		=	'hidden';
		el31.name		=	'rdepartment'+iteration;
		el31.id			=	'rdepartment'+iteration;
		el31.value		=	items[2];
		cell3.appendChild(el31);
		
		var cell4 		= 	row.insertCell(3);
		var el4 		= 	document.createTextNode(items[5]+"("+items[7]+")");
		cell4.appendChild(el4);
		var el41 		= 	document.createElement('input') ;
		el41.type		=	'hidden';
		el41.name		=	'rservice'+iteration;
		el41.id			=	'rservice'+iteration;
		el41.value		=	items[4];
		cell4.appendChild(el41);	 
		var el51 		= 	document.createElement('input');
		el51.type 		= 	'hidden';
		el51.name 		= 	'rservicePrice' + iteration;
		el51.id 		= 	'rservicePrice' + iteration;
		el51.value		=	items[7];
		cell4.appendChild(el51);
		
		var cell3 		=	row.insertCell(4);
		if(document.getElementById("encounterDeptId").value=="1074"){
			var el3 		=	document.createTextNode("Rs. "+items[7]);
			cell3.appendChild(el3);
		}else{
			cell3.style =	'display:none';
		}		
		
		
		var cell6 		= 	row.insertCell(5);	
		
		  var el6		= 	document.createElement('input');
			el6.type 		= 	'text';
			el6.name 		= 	'rquantity' + iteration;
			el6.id 			= 	'rquantity' + iteration;
			el6.setAttribute('class','input_field_medium validate[required,custom[integer]]');
			el6.size		=	5;
			el6.maxLength 	=	10;
			el6.value		=	1;
			cell6.appendChild(el6);
		  
		
		var cell9 		= 	row.insertCell(6);					
		var el91 		= 	document.createElement('textarea');
			el91.type 		= 	'text';
			el91.name 		= 	'rserReasons' + iteration;
			el91.id 		= 	'rserReasons' + iteration;
			cell9.appendChild(el91);
			
		var cell10 = row.insertCell(7);
		var el10 = document.createElement('img');
		el10.name = 'rServcDel' + iteration;
		el10.id = 'rServcDel' + iteration;
		el10.src="images/delete.png";
		el10.onclick = function(){deleteRecordFromRadioTheraphyServicesTable(iteration)};
		cell10.appendChild(el10);
		
		var el11c 		= 	document.createElement('input');
		el11c.type 		= 	'hidden';
		el11c.name 		= 	'rserviceAlias' + iteration;
		el11c.id 		= 	'rserviceAlias' + iteration;
		el11c.value		=	items[5];
		cell10.appendChild(el11c);
		
		var el111c 		= 	document.createElement('input');
		el111c.type 	= 	'hidden';
		el111c.name 	= 	'rserviceCode' + iteration;
		el111c.id 		= 	'rserviceCode' + iteration;
		el111c.value	=	items[10];
		cell10.appendChild(el111c);
		
		var el1111c 		= 	document.createElement('input');
		el1111c.type 	= 	'hidden';
		el1111c.name 	= 	'rserPackId' + iteration;
		el1111c.id 		= 	'rserPackId' + iteration;
		el1111c.value	=	items[11];
		cell10.appendChild(el1111c);
		resetRadioTheraphyServiceValue();
		$("#radioTheraphyForm").validationEngine();
	}
	
	
	
	
	
	function placeOrder(result,rowNo){
		//alert("Callin PlaceOreder");
		document.getElementById("serviceTbl").style.display ="table";
		var items		=	result.split("#");
		var mlastRow	=	document.getElementById('serviceTbl').rows.length;
		var tbl 		= 	document.getElementById('serviceTbl');
		//var lastRow 	= 	tbl.rows.length;
		// if there's no header row in the table, then iteration = lastRow + 1
		console.log('---in add---'+rowNo);
		var lastRow		=	rowNo;
		var iteration 	= 	lastRow;
		var row 		= 	tbl.insertRow(lastRow);		
		if(lastRow==0) {
			$(row).addClass('hder'); 
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('S.No');
			cell0.appendChild(textNode);
			var cell20 = row.insertCell(1);
			var textNode = document.createTextNode('Service Group');
			cell20.appendChild(textNode);
			var cell01 = row.insertCell(2);
			var textNode = document.createTextNode('Department');
			cell01.appendChild(textNode);
			var cell21 = row.insertCell(3);
			var textNode = document.createTextNode('Service');
			cell21.appendChild(textNode);
			var cell21h = row.insertCell(4);
			if(document.getElementById("encounterDeptId").value!="1074" ){
				cell21h.style =	'display:none';
			}
			var textNode = document.createTextNode('Price');
			cell21h.appendChild(textNode);
			var cell02 = row.insertCell(5);				
			var textNode = document.createTextNode('Quantity');
			cell02.appendChild(textNode);
			var cell22 = row.insertCell(6);
			cell22.style =	'display:none';
			var textNode = document.createTextNode('UOM');
			cell22.appendChild(textNode);
			var cell03 = row.insertCell(7);
			cell03.style =	'display:none';
			var textNode = document.createTextNode('Duration');
			cell03.appendChild(textNode);
			var cell23 = row.insertCell(8);
			var textNode = document.createTextNode('Reason For Procedure');
			cell23.appendChild(textNode);
			var cell24 = row.insertCell(9);
			var textNode = document.createTextNode('Remarks');
			cell24.appendChild(textNode);
			var cell04 = row.insertCell(10);
			var textNode = document.createTextNode('Priority');
			cell04.appendChild(textNode);
			var cell25 = row.insertCell(11);
			var textNode = document.createTextNode('Calc');
			cell25.appendChild(textNode);
			var cell26 = row.insertCell(12);
			var textNode = document.createTextNode('Remove');
			cell26.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		var cell0 		= 	row.insertCell(0);
		var el0			=	document.createElement("div");
		el0.id			=	"serSno"+iteration;
		el0.name		=	"serSno"+iteration;
		var textNode 	= 	document.createTextNode(iteration);
		el0.appendChild(textNode);
		cell0.appendChild(el0);										
		var el11 		= 	document.createElement('input') ;
		el11.type		=	'hidden';
		el11.name		=	'payerPlan'+iteration;
		el11.id			=	'payerPlan'+iteration;
		el11.value		=	items[9];
		cell0.appendChild(el11);
		
		var el11a 		= 	document.createElement('input') ;
		el11a.type		=	'hidden';
		el11a.name		=	'matBillHeadsCode'+iteration;
		el11a.id		=	'matBillHeadsCode'+iteration;
		el11a.value		=	items[18];
		cell0.appendChild(el11a);
		var el11b 		= 	document.createElement('input') ;
		el11b.type		=	'hidden';
		el11b.name		=	'matMtposMara'+iteration;
		el11b.id		=	'matMtposMara'+iteration;
		el11b.value		=	items[19];
		cell0.appendChild(el11b);
		
		var cell2 		= 	row.insertCell(1);
		var el2 		= 	document.createTextNode(items[1]);
		cell2.appendChild(el2);
		var el21 		= 	document.createElement('input') ;
		el21.type		=	'hidden';
		el21.name		=	'serviceGroup'+iteration;
		el21.id			=	'serviceGroup'+iteration;
		el21.value		=	items[0];
		cell2.appendChild(el21);
		var el21h 		= 	document.createElement('input') ;
		el21h.type		=	'hidden';
		el21h.name		=	'capturedFrom'+iteration;
		el21h.id		=	'capturedFrom'+iteration;
		el21h.value		=	'ClinicalDashboard';
		cell2.appendChild(el21h);	
		
		var cell3 		=	row.insertCell(2);
		var el3 		=	document.createTextNode(items[3]);
		cell3.appendChild(el3); 
		var el31 		= 	document.createElement('input') ;
		el31.type		=	'hidden';
		el31.name		=	'department'+iteration;
		el31.id			=	'department'+iteration;
		el31.value		=	items[2];
		cell3.appendChild(el31);
		var cell4 		= 	row.insertCell(3);
		if(items[19] != "ZER1" && items[19] != "ZLEI") {
			//var el4 	= 	document.createTextNode(items[5]);
			var el4 	= 	document.createTextNode(items[5]+"("+items[7]+")");
			cell4.appendChild(el4);
		} else {  
			var el4=document.createElement("div");
			var alink = document.createElement("a");
			alink.id="link"+iteration;
			alink.href = "javascript:void(0)";
			//alink.href = "javascript:getTestDetails('"+items[4]+"','"+iteration+"')";
			alink.text = items[5]+"("+items[7]+")";
			el4.appendChild(alink);
			
			var el5=document.createElement("div");
			el5.id="large"+iteration;
			el5.className	=	'large';
			var innerDiv=document.createElement("div");
			innerDiv.id="tip"+iteration;
			innerDiv.className	=	'ttip';
			el5.appendChild(innerDiv);
			el4.appendChild(el5);
			cell4.appendChild(el4);
			
			$('#link'+iteration).click(function() {
				$(".ttip").fadeOut("fast");
				$(".large").fadeOut("fast");
				var $this = $(this);
				$.ajax({
					type: "POST",
					url: "episodeAction.do?dispatch=getTestDetails&materialId="+items[4],
					dataType:"json",
					success: function(data){
						if(data.test.length){
							var testsList = "<table><tr><td><b>'"+items[5]+"'</b></td></tr>"
							$.each(data.test, function(key,val){
								testsList += '<tr><td>'+val.testDesc+'</td></tr>';
							});
							testsList += "</table>";
							$this.parent().children('#large'+iteration).html(function() {
								$('#tip'+iteration).css({
									left: $this.position() + '20px',
									top: $this.position() + '50px'
								}).show().html(testsList);
							}).fadeIn("fast");
						}else{
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Lab Details', 
								message:  'No Test Under This Panel', 
								timeout:   2000 
							});
						
						}
					}
				});
			});
			$('.ttip').mouseleave(function() {
				$(this).hide();
				$(".large").fadeOut("fast");
			});
		}
		var el41 		= 	document.createElement('input') ;
		el41.type		=	'hidden';
		el41.name		=	'service'+iteration;
		el41.id			=	'service'+iteration;
		el41.value		=	items[4];
		cell4.appendChild(el41);	 
		var el51 		= 	document.createElement('input');
		el51.type 		= 	'hidden';
		el51.name 		= 	'servicePrice' + iteration;
		el51.id 		= 	'servicePrice' + iteration;
		el51.value		=	items[7];
		cell4.appendChild(el51);
		
		var cell3 		=	row.insertCell(4);
		if(document.getElementById("encounterDeptId").value=="1074"){
			var el3 		=	document.createTextNode("Rs. "+items[7]);
			cell3.appendChild(el3);
		}else{
			cell3.style =	'display:none';
		}
		var cell6 		= 	row.insertCell(5);
		if(items[0]!='172'){
		  cell6.style =	'display:table';
		}		
		if(items[19]!='ZSUR'){
			var el6		 	= 	document.createElement('input');
			el6.className	=	'input_field_text';
			el6.type		=	'hidden';
			el6.style		=   'width:40px';
			el6.name 		= 	'frequency' + iteration;
			el6.id 			= 	'frequency' + iteration;			
			if(items[0] == "1014") {
				el6.readOnly=	true;
			}
			el6.value		=	'1';
			el6.size 		= 	2;
			el6.maxLength 	= 	2;
			el6.className	=	"input_field_mdropdown validate[required,custom[onlyNumbers]]";	
			cell6.appendChild(el6);
		}if(items[18]=='Z11'){
			var el3		 	= 	document.createElement('input');
			el3.type		=	'text';
			el3.style		=   'width:40px';
			el3.name 		= 	'quantity' + iteration;
			el3.id 			= 	'quantity' + iteration;			
			el3.value		=	'1';
			el3.size 		= 	2;
			el3.maxLength 	= 	2;
			el3.className	=	"input_field_text validate[required,custom[onlyNumbers]]";	
			cell6.appendChild(el3);
		}
		var cell7 		= 	row.insertCell(6);
		cell7.style =	'display:none';
		if(items[19]!='ZSUR'){
			var el7 		= 	document.createElement('select');
			el7.name 		= 	'uom' + iteration;
			el7.id 			= 	'uom' + iteration;
			el7.setAttribute('class','input_field_color');
			var objOption1 	=	document.createElement('option') ;
			objOption1.text	=	"Days"; 
			objOption1.value=	"Days";
			el7.options.add(objOption1)
			var objOption2 	=	document.createElement('option') ;
			objOption2.text	=	"Weeks"; 
			objOption2.value=	"Weeks";
			el7.options.add(objOption2)
			var objOption3 	=	document.createElement('option') ;
			objOption3.text	=	"Months";
			objOption3.value=	"Months";
			el7.options.add(objOption3)
			var objOption4 	=	document.createElement('option') ;
			objOption4.text	=	"Years"; 
			objOption4.value=	"Years";
			el7.options.add(objOption4)
			cell7.appendChild(el7);										
		}
		var cell8 		=	row.insertCell(7);
		cell8.style =	'display:none';
		if(items[19]!='ZSUR'){
			var el8 		= 	document.createElement('input');
			el8.type 		= 	'text';
			el8.name 		= 	'durationS' + iteration;
			el8.id 			= 	'durationS' + iteration;
			el8.setAttribute('class','input_field_medium validate[custom[integer]]');
			el8.size		=	5;
			el8.maxLength 	=	2;
			el8.value		=	1;
			cell8.appendChild(el8);
		}
		var cell9 		= 	row.insertCell(8);
		if(items[19]!='ZSUR'){
			
			var el91 		= 	document.createElement('textarea');
			el91.type 		= 	'text';
			el91.name 		= 	'serReasons' + iteration;
			el91.id 		= 	'serReasons' + iteration;
			if(items[0]==38){
				el91.className='validate[optional]';
			}
			cell9.appendChild(el91);
		}	
		var cell9 		= 	row.insertCell(9);
		if(items[19]!='ZSUR'){
				
			var el91 		= 	document.createElement('textarea');
			el91.type 		= 	'text';
			el91.name 		= 	'serComments' + iteration;
			el91.id 		= 	'serComments' + iteration;
			cell9.appendChild(el91);
		}	
		var cell11 		= 	row.insertCell(10);
		if(items[19]!='ZSUR'){
				
			var el11 		= 	document.createElement('input');
			el11.type 		= 	'checkbox';
			el11.name 		= 	'serPriority' + iteration;
			el11.id 		= 	'serPriority' + iteration;
			cell11.appendChild(el11);
		}
		var cell12 		= 	row.insertCell(11);
		if(items[19]=='ZSUR'){
				
			var el121 		= 	document.createElement('input');
			el121.type 		= 	'checkbox';
			el121.name 		= 	'calcFee' ;
			el121.id 		= 	'calcFee' + iteration;
			el121.value		=	iteration;
			el121.setAttribute('class','validate[minCheckbox[1],maxCheckbox[1]] checkbox');
			cell12.appendChild(el121);
		}
		//<input class=" type="checkbox" name="group[group]" id="maxcheck1" value="5"/>
		//create a cell for delete
		var cell10 = row.insertCell(12);
		var el10 = document.createElement('img');
		el10.name = 'ServcDel' + iteration;
		el10.id = 'ServcDel' + iteration;
		el10.src="images/delete.png";
		el10.onclick = function(){deleteRecordFromServicesTable(iteration)};
		cell10.appendChild(el10);
		
		var el11c 		= 	document.createElement('input');
		el11c.type 		= 	'hidden';
		el11c.name 		= 	'serviceAlias' + iteration;
		el11c.id 		= 	'serviceAlias' + iteration;
		el11c.value		=	items[5];
		cell10.appendChild(el11c);
		
		var el111c 		= 	document.createElement('input');
		el111c.type 	= 	'hidden';
		el111c.name 	= 	'serviceCode' + iteration;
		el111c.id 		= 	'serviceCode' + iteration;
		el111c.value	=	items[10];
		cell10.appendChild(el111c);
		
		var el1111c 		= 	document.createElement('input');
		el1111c.type 	= 	'hidden';
		el1111c.name 	= 	'serPackId' + iteration;
		el1111c.id 		= 	'serPackId' + iteration;
		el1111c.value	=	items[11];
		cell10.appendChild(el1111c);
										
		//document.getElementById('serviceTblLength').value	=	iteration;
		resetServiceValue();
		$("#orderForm").validationEngine();
	}
	
	function adjustRadiotheraphyServiceTable(result) {
	//	("Calling Row");
		var tbl 		= 	document.getElementById('radioTheraphyserviceTbl');
		var length  	= 	tbl.rows.length;
		if(parseInt(length)==0){
			placRadioTheraphyeOrder(result,0);
			document.getElementById('radioTheraphyserviceTblLength').value	=	1;
		}else if(parseInt(length)==1){
			placRadioTheraphyeOrder(result,1);
			document.getElementById('radioTheraphyserviceTblLength').value	=	1;
		}else{
			var items		=	result.split("#");
			var groupId		=	items[0];
			var rowNo=0,rowNo1=0;
			if(parseInt(groupId) ==	29){
				for(var j=1;j<parseInt(length);j++){
					if(document.getElementById("rserviceGroup"+j).value=="29"){
						rowNo	=	j;
					}
				}
				if(rowNo==0){
					rowNo	=	1;
				}else{
					rowNo	=	rowNo+1;
				}
			}else if(parseInt(groupId) ==	38){
				for(var j=1;j<parseInt(length);j++){
					if(document.getElementById("rserviceGroup"+j).value=="38"){
						rowNo	=	j;
					}else if(document.getElementById("rserviceGroup"+j).value=="29"){
						rowNo1	=	j;
					}
				}
				if(rowNo==0){
					if(parseInt(rowNo1)>0){
						rowNo	=	parseInt(rowNo1)+1;
					}else{
						rowNo	=	1;
					}
				}else{
					rowNo	=	rowNo+1;
				}
			}else{
				rowNo	=	length;
			}
			if(parseInt(rowNo)<parseInt(length)){
				for(var i=parseInt(length)-1;i>=parseInt(rowNo);i--) {
					(function(i) {
						var j	=	i+1;
						document.getElementById('rpayerPlan'+i).id			=	'rpayerPlan' + j;
						document.getElementById('rpayerPlan'+j).name			=	'rpayerPlan' + j;
						document.getElementById('rpayerPlan'+j).onchange 	= 	function() { document.getElementById("rservice"+j).value	=""};
						document.getElementById('rserviceGroup'+i).id		=	'rserviceGroup' + j;
						document.getElementById('rserviceGroup'+j).name		=	'rserviceGroup' + j;
						document.getElementById('rserviceGroup'+j).onchange 	= 	function() { getRos(this.value,'rdepartment',j)  };
						document.getElementById('rdepartment' + i).id		=	'rdepartment' + j;
						document.getElementById('rdepartment' + j).name		=	'rdepartment' + j;
						document.getElementById('rdepartment' + j).onchange 	= 	function() { getRos(this.value,'rservice',j)  };
						document.getElementById('rservice' + i).id			=	'rservice' + j;
						document.getElementById('rservice' + j).name			=	'rservice' + j;
						document.getElementById('rservice' + j).onchange 	= 	function() { getClinicalSerPriceMinPriceFromSerId(this.value,'rservicePrice','rservicePrice',j,document.patientHistory.patientID.value,document.patientHistory.episodeID.value,'minPrice')}; 
						document.getElementById('rserviceCode' + i).id		=	'rserviceCode' + j;
						document.getElementById('rserviceCode' + j).name		=	'rserviceCode' + j;
						document.getElementById('rserviceAlias' + i).id		=	'rserviceAlias' + j;
						document.getElementById('rserviceAlias' + j).name	=	'rserviceAlias' + j;
						document.getElementById('rserPackId' + i).id			=	'rserPackId' + j;
						document.getElementById('rserPackId' + j).name		=	'rserPackId' + j;
						document.getElementById('rservicePrice' + i).id		=	'rservicePrice' + j;
						document.getElementById('rservicePrice' + j).name	=	'rservicePrice' + j;
						document.getElementById('rquantity' + i).id		=	'rquantity' + j;
						document.getElementById('rquantity' + j).name	=	'rquantity' + j;
						document.getElementById('rserReasons' + i).id		=	'rserReasons' + j;
						document.getElementById('rserReasons' + j).name		=	'rserReasons' + j;
						
						
						if(document.getElementById("rmatMtposMara"+i).value!="ZSUR"){
							document.getElementById('rfrequency' + i).id			=	'rfrequency' + j;
							document.getElementById('rfrequency' + j).name		=	'rfrequency' + j;
							document.getElementById('ruom' + i).id				=	'ruom' + j;
							document.getElementById('ruom' + j).name				=	'ruom' + j;
							document.getElementById('rdurationS' + i).id			=	'rdurationS' + j;
							document.getElementById('rdurationS' + j).name		=	'rdurationS' + j;
							document.getElementById('rserReasons' + i).id		=	'rserReasons' + j;
							document.getElementById('rserReasons' + j).name		=	'rserReasons' + j;
							document.getElementById('rserComments' + i).id		=	'rserComments' + j;
							document.getElementById('rserComments' + j).name		=	'rserComments' + j;
							document.getElementById('rserPriority' + i).id		=	'rserPriority' + j;
							document.getElementById('rserPriority' + j).name		=	'rserPriority' + j;
						}else{
							document.getElementById('rcalcFee' + i).id			=	'rcalcFee' + j;
							document.getElementById('rcalcFee' + j).name			=	'rcalcFee' ;
						}
						document.getElementById('rmatBillHeadsCode' + i).id		=	'rmatBillHeadsCode' + j;
						document.getElementById('rmatBillHeadsCode' + j).name	=	'rmatBillHeadsCode' + j;
						document.getElementById('rmatMtposMara' + i).id			=	'rmatMtposMara' + j;
						document.getElementById('rmatMtposMara' + j).name		=	'rmatMtposMara' + j;
						
						document.getElementById('rServcDel' + i).id			=	'rServcDel' + j;
						document.getElementById('rServcDel' + j).name		=	'rServcDel' + j;
						document.getElementById('rserSno' + i).id			=	'rserSno' + j;
						document.getElementById('rserSno' + j).name			=	'rserSno' + j;
						document.getElementById('rserSno' + j).innerHTML 	=	j;
						document.getElementById('rServcDel' + j).onclick		=	function(){deleteRecordFromRadioTheraphyServicesTable(j)};
					}(i));
				}
			}
			placRadioTheraphyeOrder(result,parseInt(rowNo));
			document.getElementById('radioTheraphyserviceTblLength').value	=	length;
		}
		
	}
	
	function adjustServiceTable(result) {
		//alert("Calling Row");
		var tbl 		= 	document.getElementById('serviceTbl');
		var length  	= 	tbl.rows.length;
		if(parseInt(length)==0){
			placeOrder(result,0);
			document.getElementById('serviceTblLength').value	=	1;
		}else if(parseInt(length)==1){
			placeOrder(result,1);
			document.getElementById('serviceTblLength').value	=	1;
		}else{
			var items		=	result.split("#");
			var groupId		=	items[0];
			var rowNo=0,rowNo1=0;
			if(parseInt(groupId) ==	29){
				for(var j=1;j<parseInt(length);j++){
					if(document.getElementById("serviceGroup"+j).value=="29"){
						rowNo	=	j;
					}
				}
				if(rowNo==0){
					rowNo	=	1;
				}else{
					rowNo	=	rowNo+1;
				}
			}else if(parseInt(groupId) ==	38){
				for(var j=1;j<parseInt(length);j++){
					if(document.getElementById("serviceGroup"+j).value=="38"){
						rowNo	=	j;
					}else if(document.getElementById("serviceGroup"+j).value=="29"){
						rowNo1	=	j;
					}
				}
				if(rowNo==0){
					if(parseInt(rowNo1)>0){
						rowNo	=	parseInt(rowNo1)+1;
					}else{
						rowNo	=	1;
					}
				}else{
					rowNo	=	rowNo+1;
				}
			}else{
				rowNo	=	length;
			}
			if(parseInt(rowNo)<parseInt(length)){
				for(var i=parseInt(length)-1;i>=parseInt(rowNo);i--) {
					(function(i) {
						var j	=	i+1;
						document.getElementById('payerPlan'+i).id			=	'payerPlan' + j;
						document.getElementById('payerPlan'+j).name			=	'payerPlan' + j;
						document.getElementById('payerPlan'+j).onchange 	= 	function() { document.getElementById("service"+j).value	=""};
						document.getElementById('serviceGroup'+i).id		=	'serviceGroup' + j;
						document.getElementById('serviceGroup'+j).name		=	'serviceGroup' + j;
						document.getElementById('serviceGroup'+j).onchange 	= 	function() { getRos(this.value,'department',j)  };
						document.getElementById('department' + i).id		=	'department' + j;
						document.getElementById('department' + j).name		=	'department' + j;
						document.getElementById('department' + j).onchange 	= 	function() { getRos(this.value,'service',j)  };
						document.getElementById('service' + i).id			=	'service' + j;
						document.getElementById('service' + j).name			=	'service' + j;
						document.getElementById('service' + j).onchange 	= 	function() { getClinicalSerPriceMinPriceFromSerId(this.value,'servicePrice','servicePrice',j,document.patientHistory.patientID.value,document.patientHistory.episodeID.value,'minPrice')}; 
						document.getElementById('serviceCode' + i).id		=	'serviceCode' + j;
						document.getElementById('serviceCode' + j).name		=	'serviceCode' + j;
						document.getElementById('serviceAlias' + i).id		=	'serviceAlias' + j;
						document.getElementById('serviceAlias' + j).name	=	'serviceAlias' + j;
						document.getElementById('serPackId' + i).id			=	'serPackId' + j;
						document.getElementById('serPackId' + j).name		=	'serPackId' + j;
						document.getElementById('servicePrice' + i).id		=	'servicePrice' + j;
						document.getElementById('servicePrice' + j).name	=	'servicePrice' + j;
						if(document.getElementById("matMtposMara"+i).value!="ZSUR"){
							document.getElementById('frequency' + i).id			=	'frequency' + j;
							document.getElementById('frequency' + j).name		=	'frequency' + j;
							document.getElementById('uom' + i).id				=	'uom' + j;
							document.getElementById('uom' + j).name				=	'uom' + j;
							document.getElementById('durationS' + i).id			=	'durationS' + j;
							document.getElementById('durationS' + j).name		=	'durationS' + j;
							document.getElementById('serReasons' + i).id		=	'serReasons' + j;
							document.getElementById('serReasons' + j).name		=	'serReasons' + j;
							document.getElementById('serComments' + i).id		=	'serComments' + j;
							document.getElementById('serComments' + j).name		=	'serComments' + j;
							document.getElementById('serPriority' + i).id		=	'serPriority' + j;
							document.getElementById('serPriority' + j).name		=	'serPriority' + j;
							if(document.getElementById("matBillHeadsCode"+i).value=="Z11"){
								document.getElementById('quantity' + i).id		=	'quantity' + j;
								document.getElementById('quantity' + j).name	=	'quantity' + j;
							}
						}else{
							document.getElementById('calcFee' + i).id			=	'calcFee' + j;
							document.getElementById('calcFee' + j).name			=	'calcFee' ;
						}
						document.getElementById('matBillHeadsCode' + i).id		=	'matBillHeadsCode' + j;
						document.getElementById('matBillHeadsCode' + j).name	=	'matBillHeadsCode' + j;
						document.getElementById('matMtposMara' + i).id			=	'matMtposMara' + j;
						document.getElementById('matMtposMara' + j).name		=	'matMtposMara' + j;
						
						document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
						document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
						document.getElementById('serSno' + i).id			=	'serSno' + j;
						document.getElementById('serSno' + j).name			=	'serSno' + j;
						document.getElementById('serSno' + j).innerHTML 	=	j;
						document.getElementById('ServcDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
					}(i));
				}
			}
			placeOrder(result,parseInt(rowNo));
			document.getElementById('serviceTblLength').value	=	length;
		}
		
	}
	
	
	//Delete from Radiotheraphy Service Table
	
	function deleteRecordFromRadioTheraphyServicesTable(index) {
		document.getElementById('rServcDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Remove?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('rServcDel' + index).onclick			=	function(){deleteRecordFromRadioTheraphyServicesTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('radioTheraphyserviceTblLength').value;
						document.getElementById("radioTheraphyserviceTbl").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								
								/*document.getElementById('rpayerPlan'+i).id			=	'rpayerPlan' + j;
								document.getElementById('rpayerPlan'+j).name			=	'rpayerPlan' + j;
								document.getElementById('rpayerPlan'+j).onchange 	= 	function() { document.getElementById("rservice"+j).value	=""}; */
								document.getElementById('rserviceGroup'+i).id		=	'rserviceGroup' + j;
								document.getElementById('rserviceGroup'+j).name		=	'rserviceGroup' + j;
								document.getElementById('rserviceGroup'+j).onchange 	= 	function() { getRos(this.value,'rdepartment',j)  };
								document.getElementById('rdepartment' + i).id		=	'rdepartment' + j;
								document.getElementById('rdepartment' + j).name		=	'rdepartment' + j;
								document.getElementById('rdepartment' + j).onchange 	= 	function() { getRos(this.value,'rservice',j)  };
								document.getElementById('rservice' + i).id			=	'rservice' + j;
								document.getElementById('rservice' + j).name			=	'rservice' + j;
								document.getElementById('rservice' + j).onchange 	= 	function() { getClinicalSerPriceMinPriceFromSerId(this.value,'rservicePrice','rservicePrice',j,document.patientHistory.patientID.value,document.patientHistory.episodeID.value,'minPrice')}; 
								document.getElementById('rservicePrice' + i).id		=	'rservicePrice' + j;
								document.getElementById('rservicePrice' + j).name	=	'rservicePrice' + j;
								document.getElementById('rserviceCode' + i).id		=	'rserviceCode' + j;
								document.getElementById('rserviceCode' + j).name		=	'rserviceCode' + j;
								document.getElementById('rserviceAlias' + i).id		=	'rserviceAlias' + j;
								document.getElementById('rrserviceAlias' + j).name	=	'rserviceAlias' + j;
								document.getElementById('rserPackId' + i).id			=	'rserPackId' + j;
								document.getElementById('rserPackId' + j).name		=	'rserPackId' + j;
								document.getElementById('rquantity' + i).id		=	'rquantity' + j;
								document.getElementById('rquantity' + j).name	=	'rquantity' + j;
								document.getElementById('rserReasons' + i).id		=	'rserReasons' + j;
								document.getElementById('rserReasons' + j).name		=	'rserReasons' + j;
								
								
						/*		if(document.getElementById("rmatMtposMara"+i).value!="ZSUR"){
									document.getElementById('rfrequency' + i).id			=	'rfrequency' + j;
									document.getElementById('rfrequency' + j).name		=	'rfrequency' + j;
									document.getElementById('rfrequency' + j).name		=	'rfrequency' + j;
									document.getElementById('ruom' + i).id				=	'ruom' + j;
									document.getElementById('ruom' + j).name				=	'ruom' + j;
									document.getElementById('rdurationS' + i).id			=	'rdurationS' + j;
									document.getElementById('rdurationS' + j).name		=	'rdurationS' + j;
									document.getElementById('rserReasons' + i).id		=	'rserReasons' + j;
									document.getElementById('rserReasons' + j).name		=	'rserReasons' + j;
									document.getElementById('rserComments' + i).id		=	'rserComments' + j;
									document.getElementById('rserComments' + j).name		=	'rserComments' + j;
									document.getElementById('rserPriority' + i).id		=	'rserPriority' + j;
									document.getElementById('rserPriority' + j).name		=	'rserPriority' + j;
								}else{
									document.getElementById('rcalcFee' + i).id			=	'rcalcFee' + j;
									document.getElementById('rcalcFee' + j).name			=	'rcalcFee' ;
								}
								document.getElementById('rmatBillHeadsCode' + i).id		=	'rmatBillHeadsCode' + j;
								document.getElementById('rmatBillHeadsCode' + j).name	=	'rmatBillHeadsCode' + j;
								document.getElementById('rmatMtposMara' + i).id			=	'rmatMtposMara' + j;
								document.getElementById('rmatMtposMara' + j).name		=	'rmatMtposMara' + j; */
								
								document.getElementById('rServcDel' + i).id			=	'rServcDel' + j;
								document.getElementById('rServcDel' + j).name		=	'rServcDel' + j;
								document.getElementById('rserSno' + i).id			=	'rserSno' + j;
								document.getElementById('rserSno' + j).name			=	'rserSno' + j;
								document.getElementById('rserSno' + j).innerHTML 	=	j;
								document.getElementById('rServcDel' + j).onclick		=	function(){deleteRecordFromRadioTheraphyServicesTable(j)};
							}(i));	
						}
						document.getElementById('radioTheraphyserviceTblLength').value		=	length-1;
						if(document.getElementById('radioTheraphyserviceTblLength').value == 0) {
							document.getElementById("serviceTbl").deleteRow(0);
							//document.getElementById("radioTheraphyserviceTbl").style.display ="none";
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('radioTheraphyserviceTblLength').value != 0){
						document.getElementById('rServcDel' + index).onclick			=	function(){deleteRecordFromRadioTheraphyServicesTable(index)};
					}
				}
			});
	}	
	
	
	
	
	
	
	//Delete from Services Table
	function deleteRecordFromServicesTable(index) {
		document.getElementById('ServcDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Remove?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('serviceTblLength').value;
						document.getElementById("serviceTbl").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								
								document.getElementById('payerPlan'+i).id			=	'payerPlan' + j;
								document.getElementById('payerPlan'+j).name			=	'payerPlan' + j;
								document.getElementById('payerPlan'+j).onchange 	= 	function() { document.getElementById("service"+j).value	=""};
								document.getElementById('serviceGroup'+i).id		=	'serviceGroup' + j;
								document.getElementById('serviceGroup'+j).name		=	'serviceGroup' + j;
								document.getElementById('serviceGroup'+j).onchange 	= 	function() { getRos(this.value,'department',j)  };
								document.getElementById('department' + i).id		=	'department' + j;
								document.getElementById('department' + j).name		=	'department' + j;
								document.getElementById('department' + j).onchange 	= 	function() { getRos(this.value,'service',j)  };
								document.getElementById('service' + i).id			=	'service' + j;
								document.getElementById('service' + j).name			=	'service' + j;
								document.getElementById('service' + j).onchange 	= 	function() { getClinicalSerPriceMinPriceFromSerId(this.value,'servicePrice','servicePrice',j,document.patientHistory.patientID.value,document.patientHistory.episodeID.value,'minPrice')}; 
								document.getElementById('servicePrice' + i).id		=	'servicePrice' + j;
								document.getElementById('servicePrice' + j).name	=	'servicePrice' + j;
								document.getElementById('serviceCode' + i).id		=	'serviceCode' + j;
								document.getElementById('serviceCode' + j).name		=	'serviceCode' + j;
								document.getElementById('serviceAlias' + i).id		=	'serviceAlias' + j;
								document.getElementById('serviceAlias' + j).name	=	'serviceAlias' + j;
								document.getElementById('serPackId' + i).id			=	'serPackId' + j;
								document.getElementById('serPackId' + j).name		=	'serPackId' + j;
								if(document.getElementById("matMtposMara"+i).value!="ZSUR"){
									document.getElementById('frequency' + i).id			=	'frequency' + j;
									document.getElementById('frequency' + j).name		=	'frequency' + j;
									document.getElementById('uom' + i).id				=	'uom' + j;
									document.getElementById('uom' + j).name				=	'uom' + j;
									document.getElementById('durationS' + i).id			=	'durationS' + j;
									document.getElementById('durationS' + j).name		=	'durationS' + j;
									document.getElementById('serReasons' + i).id		=	'serReasons' + j;
									document.getElementById('serReasons' + j).name		=	'serReasons' + j;
									document.getElementById('serComments' + i).id		=	'serComments' + j;
									document.getElementById('serComments' + j).name		=	'serComments' + j;
									document.getElementById('serPriority' + i).id		=	'serPriority' + j;
									document.getElementById('serPriority' + j).name		=	'serPriority' + j;
									if(document.getElementById("matBillHeadsCode"+i).value=="Z11"){
										document.getElementById('quantity' + i).id		=	'quantity' + j;
										document.getElementById('quantity' + j).name	=	'quantity' + j;
									}
								}else{
									document.getElementById('calcFee' + i).id			=	'calcFee' + j;
									document.getElementById('calcFee' + j).name			=	'calcFee' ;
								}
								document.getElementById('matBillHeadsCode' + i).id		=	'matBillHeadsCode' + j;
								document.getElementById('matBillHeadsCode' + j).name	=	'matBillHeadsCode' + j;
								document.getElementById('matMtposMara' + i).id			=	'matMtposMara' + j;
								document.getElementById('matMtposMara' + j).name		=	'matMtposMara' + j;
								
								document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
								document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
								document.getElementById('serSno' + i).id			=	'serSno' + j;
								document.getElementById('serSno' + j).name			=	'serSno' + j;
								document.getElementById('serSno' + j).innerHTML 	=	j;
								document.getElementById('ServcDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
							}(i));	
						}
						document.getElementById('serviceTblLength').value		=	length-1;
						if(document.getElementById('serviceTblLength').value == 0) {
							//document.getElementById("serviceTbl").deleteRow(0);
							document.getElementById("serviceTbl").style.display ="none";
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('serviceTblLength').value != 0){
						document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
					}
				}
			});
	}	
	var global=0;
	function checkDrugForOrder(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp) {
		console.log(JSON.stringify(data1));
		var orderedItems	=	document.getElementById('previousOrders').value;
		var n 				= 	orderedItems.indexOf(data1.id);
		var preViousFalg	=	false;
		var currentFalg		=	false;
		if(parseInt(n)>=0){
			preViousFalg=true;
		}
		if (document.getElementById('drugstablelength').value>=1) {
			var a=document.getElementById('drugstablelength').value;
			var b;
			for(b=1;b<=a;b++) {
				if( document.getElementById('hdrugss'+b).value == data1.id ) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Cinical Note', 
						message:  'Record Already there, Update that Record', 
						timeout:   2000 
					});
					document.getElementById('drugs').value="";
					document.getElementById('drugs').readOnly=false;
					document.getElementById('drugsID').value="";	
					return false;
				}
			}
		}
		var leng;
		$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=getDrugAllergyIsThereForPatient&drugId="+data1.id+"&patientId="+document.getElementById('patientId').value+"&moleculeDesc="+data1.genericDesc,
				dataType:"json",
				success: function(data){
					if(data.Routes.length){
						$.each(data.Routes, function(i,data){
							if(data.routeId!='null' && data.routeId!='' && data.routeDesc!='null' && data.routeDesc!=''){
								if(preViousFalg){
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Drug has been ordered. Do you want to add it?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													Yes: function () {
														$(this).remove();
														addRowToDrugsTable(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,
																									monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
													},
													No: function () {
														$(this).dialog("close");
														resetDrugValue();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													resetDrugValue();
												}
											});
									}else{
										addRowToDrugsTable(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,
																									monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
									}
							}else {
								var alertMess='';
								if(data.moleculeDesc!="null" &&data.moleculeDesc!=""){
									alertMess='<td style="color:red;"><b>Patient Is Having Allergy With Medicine:"'+data.moleculeDesc+'"</b></td>';
								}else if(data.matIdToDelete!="null" &&data.matIdToDelete!=""){
									alertMess='<td style="color:red;"><b>Patient Is Having Allergy With Medicine:"'+data.matIdDescDelete+'"</b></td>';
								}else{
									alertMess='<td style="color:red;"><b>Patient Is Having Allergy With Medicine</b></td>';
								}
								jQuery.blockUI( { 
									theme:     true, 
									title:    '<b>Allergies Note</b>', 
									message:  alertMess,
									timeout:   2000 
								}); 
								document.getElementById('drugs').value="";
								document.getElementById('drugs').readOnly=false;
								document.getElementById('drugsID').value="";
								if(data.matIdToDelete!=""){
									var lengthVal=parseInt(document.getElementById('drugstablelength').value);
									for(var ci=1;ci<=lengthVal;ci++){
										if(document.getElementById('hdrugss'+ci)!=null && document.getElementById('hdrugss'+ci)!=""){
											if(document.getElementById('hdrugss'+ci).value==data.matIdToDelete){
												deleteRecordFromDrugsTableWithOutYesNo(ci);
											}
										}	
									}
								}else if(data.moleculeDesc!=""){
									var lengthVal=parseInt(document.getElementById('drugstablelength').value);
									for(var ci=1;ci<=lengthVal;ci++){
										deleteRecordFromDrugsTableWithOutYesNo(ci);
									}
								}else{
									deleteRecordFromDrugsTableWithOutYesNo(global);	
								}								
								return false;
							}
						});
					}else{
						if(preViousFalg){
							$('<div></div>').appendTo('body')
								.html('<div><h6><br> Drug has been ordered. Do you want to add it?</h6></div>')
								.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								Yes: function () {
									$(this).remove();
									addRowToDrugsTable(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,
																									monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
								},
								No: function () {
									$(this).dialog("close");
									resetDrugValue();
								}
							},
							close: function (event, ui) {
								$(this).remove();
								resetDrugValue();
							}
						});
					}else{
						addRowToDrugsTable(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,
																									monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
					}
				}
			}
		});
	}
	
	function addRowToDrugsTable(data,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,ttt,addedNew,anewdataIp) {
		var epdType=document.getElementById('episodeType').value;
		var mlastRow=document.getElementById('tblDrugs').rows.length-1;
		var aRow1 = document.getElementById('txtRow1'+mlastRow);
		//alert("Row"+aRow1);
		var tbl = document.getElementById('tblDrugs');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		if(mlastRow >=0){
			const pharmIds = new Map();
			for(var counter=1; counter<=mlastRow; counter++){
				const pharmId = document.getElementById("hdrugss"+counter).value;
				if(pharmIds.has(pharmId)){
					pharmIds.set(pharmId, pharmIds.get(pharmId)+1);
				}else{
					pharmIds.set(pharmId, 1);
				}
			}
			
			if(pharmIds.get(data.id)>=1){
				 jQuery.blockUI( { 
					  theme:     true, 
					  title:    'Order Medication', 
					  message:  'Drug Added Already', 
					 timeout:   2000 
					 });
				document.getElementById("drugs").value="";
				return;
			}
		}
		
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder');
		var flag="flase";
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('S.No.');
			cell0.appendChild(textNode);
			var cell11 = row.insertCell(1);
			var textNode = document.createTextNode('');
			cell11.appendChild(textNode);
			//New Node For Monthly Medicine
			var cell11M = row.insertCell(2);
			var textNodeM = document.createTextNode('Repeat Medicine(Check All)');
			var checkAllElement=document.createElement('input');
			checkAllElement.type='checkbox';
			//checkAllElement.disabled='true';
			//checkAllElement.checked='false';
			checkAllElement.id='checkAllMed';
			checkAllElement.name='checkAllMed';
			checkAllElement.onclick=function() {checkAllMed()};
			cell11M.appendChild(textNodeM);
			cell11M.appendChild(checkAllElement);
			var cell2 = row.insertCell(3);
			var textNode = document.createTextNode('Drugs');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(4);
			var textNode = document.createTextNode('Generic');
			cell3.appendChild(textNode);
			var cell4 = row.insertCell(5);
			var textNode = document.createTextNode('Category');
			cell4.appendChild(textNode);
			
			var cell5 = row.insertCell(6);
			var el55=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Frequency');												
			el55.appendChild(textNode);
			el55.appendChild(sp);
			cell5.appendChild(el55);
			var cell10 = row.insertCell(7);
			var textNode = document.createTextNode('Dosage Quantity');
			cell10.appendChild(textNode);
			var cell6 = row.insertCell(8);
			var el66=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Duration(Days) ');
			el66.appendChild(textNode);
			el66.appendChild(sp);
			cell6.appendChild(el66);
			
			var cell7TQ = row.insertCell(9);
			var el77TQ=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNodeTQ = document.createTextNode('Total Quantity');
			el77TQ.appendChild(textNodeTQ);
			el77TQ.appendChild(sp);
			cell7TQ.appendChild(el77TQ);
			
			
			var cell8 = row.insertCell(10);
			var textNode = document.createTextNode('Strength');
			cell8.setAttribute("style","display:none;");
			cell8.appendChild(textNode);
			
			var cell9 = row.insertCell(11);
			var textNode = document.createTextNode('I/E');
			cell9.setAttribute("style","display:none;");
			cell9.appendChild(textNode);
			
			var cell11 = row.insertCell(12);
			//var textNode = document.createTextNode('Dosage Period');
			//cell11.setAttribute("style","min-width: 250px;");
			


var newRow1 = row.parentNode.insertRow(row.rowIndex + 1);
var newRow2 = row.parentNode.insertRow(row.rowIndex + 2);

// Create and append cells to the first new row
var cell1 = newRow1.insertCell(0);
cell1.colSpan = 4; // Span across four columns if you want to combine into one large cell
var textNode1 = document.createTextNode('Dosage Period');
			cell1.setAttribute("style","min-width: 150px;");
cell1.appendChild(textNode1);

var cellMorning = newRow2.insertCell(0);
var textNode = document.createTextNode('M');
cellMorning.style.fontWeight = 'bold';
cellMorning.appendChild(textNode);
		var cellAfterNoon = newRow2.insertCell(1);
var textNode = document.createTextNode('A');
cellAfterNoon.style.fontWeight = 'bold';
cellAfterNoon.appendChild(textNode);
		var cellEven = newRow2.insertCell(2);
var textNode = document.createTextNode('E');
cellEven.style.fontWeight = 'bold';
cellEven.appendChild(textNode);
		var cellNign = newRow2.insertCell(3);
var textNode = document.createTextNode('N');
cellNign.style.fontWeight = 'bold';
cellNign.appendChild(textNode);
cell11.appendChild(newRow1);
		cell11.appendChild(newRow2);		
			var cell11D = row.insertCell(13);
			var textNodeD = document.createTextNode('Remarks');
			cell11D.appendChild(textNodeD);
			
			var cell11 = row.insertCell(14);
			var textNode = document.createTextNode('');//Medical Instructions
			cell11.appendChild(textNode);
			
			var cell15 = row.insertCell(15);
			var el155=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Start Time');
			el155.appendChild(textNode);
			if(epdType=="ipd" || epdType=="dac" || epdType=="emg"){
				el155.appendChild(sp);
			}
			cell15.appendChild(el155);
			
			var cell13 = row.insertCell(16);
			var textNode = document.createTextNode('Build MAR');
			cell13.appendChild(textNode);
			
			var cell12 = row.insertCell(17);
			var textNode = document.createTextNode('Remove');
			cell12.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('drugstablelength').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="drugsSno"+iteration;
			el0.name="drugsSno"+iteration;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			//create a cell for Favourite
			//checkFavDrug(document.getElementById('drugsID').value,document.getElementById("favUser").value,iteration);
			var cell11 = row.insertCell(1);
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'isFavDrug' + iteration;
			el11h.id = 'isFavDrug' + iteration;
			cell11.appendChild(el11h);
			/*var el11 = document.createElement('input');
			el11.type = 'hidden';
			el11.name = 'fav' + iteration;
			el11.id = document.getElementById('drugsID').value;
			
			cell11.appendChild(el11);*/												
			// create a new cell  --2
			
			var cell11M = row.insertCell(2);
											var el11hM = document.createElement('input');
											el11hM.type = 'hidden';
											el11hM.name = 'isMontlyMedicine' + iteration;
											el11hM.id = 'isMontlyMedicine' + iteration;
											cell11M.appendChild(el11hM);
											var el11M = document.createElement('input');
											el11M.type = 'checkbox';
											//el11M.disabled='true';
											el11M.name = 'monthMedicine' + iteration;
											el11M.id =  'monthMedicine' + iteration;
			if(epdType =='ipd'){
				el11M.onclick = function(event){saveUpdateMonthlyMedicine(data.id,document.getElementById("patientId").value,document.getElementById('dosagePerid'+iteration).value,
											document.getElementById('dsgQtyIP'+iteration).value,document.getElementById('dosages'+iteration).value,document.getElementById('duration'+iteration).value,document.getElementById('durationUom'+iteration).value,
											document.getElementById('medInsts'+iteration).value)};
			}else{
				el11M.onclick = function(event){saveUpdateMonthlyMedicine(data.id,document.getElementById("patientId").value,document.getElementById('dosagePerid'+iteration).value,
											document.getElementById('dsgQty'+iteration).value,document.getElementById('dosages'+iteration).value,document.getElementById('duration'+iteration).value,document.getElementById('durationUom'+iteration).value,
											document.getElementById('medInsts'+iteration).value)};
			}
											
											cell11M.appendChild(el11M);
											//--New Node For Monthly Medication--End
			
			
			var cell2 = row.insertCell(3);
			
			var eldh = document.createElement('input');
			eldh.type = 'hidden';
			eldh.name = 'hDeptId' + iteration;
			eldh.id = 'hDeptId' + iteration;
			eldh.value = data.dept;
			
			var elsh = document.createElement('input');
			elsh.type = 'hidden';
			elsh.name = 'hSerGrpId' + iteration;
			elsh.id = 'hSerGrpId' + iteration;
			elsh.value = data.serviceGroup;
			
			var el2h = document.createElement('input');
			el2h.type = 'hidden';
			el2h.name = 'hdrugss' + iteration;
			el2h.id = 'hdrugss' + iteration;
			el2h.value = data.id;
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'drugss' + iteration;
			el2.id = 'drugss' + iteration;
			el2.setAttribute('class','input_field_color');
			el2.style="color:black";
			el2.size = 15;
			el2.readonly=true;
			el2.disabled=true;
			el2.value= data.name;
			cell2.appendChild(el2);
			cell2.appendChild(el2h);
			cell2.appendChild(eldh);
			cell2.appendChild(elsh);
			// create a new cell   --3
			var cell3 = row.insertCell(4);
			var el3 = document.createElement('div');
			el3.type = 'text';
			el3.name = 'molecules' + iteration;
			el3.id = 'molecules' + iteration;
			var gene;
			if(data.generic.length>10){
				el3.value = data.generic.substring(0, 10) + '...'; 
				el3.title = data.generic;
			}else{
				el3.value = data.generic;
				el3.title = data.generic;
			}
			var textNode 	= 	document.createTextNode(el3.value);
			el3.appendChild(textNode);
			cell3.appendChild(el3);
			var el3h 		= 	document.createElement('input') ;
			el3h.type		=	'hidden';
			el3h.name		=	'drugCapturedFrom'+iteration;
			el3h.id			=	'drugCapturedFrom'+iteration;
			el3h.value		=	'ClinicalDashboard';
			cell3.appendChild(el3h);
			// create a new cell   --4
			
			var cell4 = row.insertCell(5);
			var el4 = document.createElement('div');
			el4.type = 'text';
			el4.name = 'laboratory' + iteration;
			el4.id = 'laboratory' + iteration;
			var textNode 	= 	document.createTextNode(data.laboratory);
			el4.appendChild(textNode);
			
			var el2hF = document.createElement('input');
			el2hF.type = 'hidden';
			el2hF.name = 'formOfDosage' + iteration;
			el2hF.id = 'formOfDosage' + iteration;
			el2hF.value = data.formOfDosage;
			
			var el5i = document.createElement('input');
			el5i.name = 'route' + iteration;
			el5i.id = 'route' + iteration;
			el5i.type = 'hidden';
			var el11hh = document.createElement('input');
			el11hh.type = 'hidden';
			el11hh.name = 'hQuantity' + iteration;
			el11hh.id = 'hQuantity' + iteration;
			
			cell4.appendChild(el2hF);
			cell4.appendChild(el5i);
			cell4.appendChild(el11hh);
			cell4.appendChild(el4);
			
			// create a new cell   --5
			var cell5 = row.insertCell(6);
			var el5 = document.createElement('select');
			el5.name = 'dosages' + iteration;
			el5.id = 'dosages' + iteration;
			el5.setAttribute('class','input_field_color');
			
			var objOption0 = document.createElement('option') ;
			objOption0.text="Select"; 
			objOption0.value="";
			el5.options.add(objOption0)
			
			var objOption1 = document.createElement('option') ;
			objOption1.text="OD";
			objOption1.value="OD";
			el5.options.add(objOption1)
			
			var objOption2 = document.createElement('option') ;
			objOption2.text="BD";
			objOption2.value="BD";
			el5.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="TID";
			objOption3.value="TD";
			el5.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="QID"; 
			objOption4.value="QD";
			el5.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="HS"; 
			objOption5.value="HS";
			el5.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="SOS"; 
			objOption6.value="SOS";
			el5.options.add(objOption6)
			var objOption7 = document.createElement('option') ;
			objOption7.text="STAT"; 
			objOption7.value="STAT";
			el5.options.add(objOption7)
			if(!(epdType =='ipd' || epdType=='dac' || epdType=='emg')){
				var objOption8 = document.createElement('option') ;
				objOption8.text="As Advised by Dr"; 
				objOption8.value="ADVBYDOC";
				el5.options.add(objOption8)
			}
			if(epdType =='ipd'){
				el5.onchange = function() {getTotalQuantityDynamicallyIPD(iteration,document.getElementById('dsgQtyIP' + iteration).value),checkDosage(this.value,iteration)};
			}else{
				el5.onchange = function() {getTotalQuantityDynamically(iteration),checkDosage(this.value,iteration)};
			}
			el5.className	=	"validate[required]";
			cell5.appendChild(el5);
			if(epdType =='ipd'){
			var cell10 = row.insertCell(7);
			var el10 = document.createElement('select');
			el10.name = 'dsgQtyIP' + iteration;
			el10.id = 'dsgQtyIP' + iteration;
			el10.setAttribute('class','input_field_color');
			/* var objOption2 = document.createElement('option') ;
			objOption2.text="1/2";
			objOption2.value="0.5";
			el10.options.add(objOption2) */
			var objOption3 = document.createElement('option') ;
			objOption3.text="1";
			objOption3.value="1";
			el10.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="2";
			objOption4.value="2";
			el10.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="3";
			objOption5.value="3";
			el10.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="4";
			objOption6.value="4";
			el10.options.add(objOption6)
			var objOption7 = document.createElement('option') ;
			objOption7.text="5"; 
			objOption7.value="5";
			el10.options.add(objOption7)
			var objOption8 = document.createElement('option') ;
			objOption8.text="6";
			objOption8.value="6";
			el10.options.add(objOption8)
			var objOption9 = document.createElement('option') ;
			objOption9.text="7";
			objOption9.value="7";
			el10.options.add(objOption9)
			var objOption10 = document.createElement('option') ;
			objOption10.text="8";
			objOption10.value="8";
			el10.options.add(objOption10)
			var objOption11 = document.createElement('option') ;
			objOption11.text="9";
			objOption11.value="9";
			el10.options.add(objOption11)
			var objOption12 = document.createElement('option') ;
			objOption12.text="10";
			objOption12.value="10";
			el10.options.add(objOption12)
			if(epdType =='ipd'){
			el10.onchange = function() {getTotalQuantityDynamicallyIPD(iteration,document.getElementById('dsgQtyIP' + iteration).value),checkDosage(this.value,iteration)};
			}else{
			el10.onchange = function() {getTotalQuantityDynamically(iteration),checkDosage(this.value,iteration)};
			}
			
											el10.className	=	"validate[required]";
											cell10.appendChild(el10);
			}else{
var cell10 = row.insertCell(7);
			var el10 = document.createElement('select');
			el10.name = 'dsgQty' + iteration;
			el10.id = 'dsgQty' + iteration;
			el10.setAttribute('class','input_field_color');
			/* var objOption2 = document.createElement('option') ;
			objOption2.text="1/2";
			objOption2.value="0.5";
			el10.options.add(objOption2) */
			var objOption3 = document.createElement('option') ;
			objOption3.text="1";
			objOption3.value="1";
			el10.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="2";
			objOption4.value="2";
			el10.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="3";
			objOption5.value="3";
			el10.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="4";
			objOption6.value="4";
			el10.options.add(objOption6)
			var objOption7 = document.createElement('option') ;
			objOption7.text="5"; 
			objOption7.value="5";
			el10.options.add(objOption7)
			var objOption8 = document.createElement('option') ;
			objOption8.text="6";
			objOption8.value="6";
			el10.options.add(objOption8)
			var objOption9 = document.createElement('option') ;
			objOption9.text="7";
			objOption9.value="7";
			el10.options.add(objOption9)
			var objOption10 = document.createElement('option') ;
			objOption10.text="8";
			objOption10.value="8";
			el10.options.add(objOption10)
			var objOption11 = document.createElement('option') ;
			objOption11.text="9";
			objOption11.value="9";
			el10.options.add(objOption11)
			var objOption12 = document.createElement('option') ;
			objOption12.text="10";
			objOption12.value="10";
			el10.options.add(objOption12)
			if(epdType =='ipd'){
			el10.onchange = function() {getTotalQuantityDynamicallyIPD(iteration,document.getElementById('dsgQtyIP' + iteration).value),checkDosage(this.value,iteration)};
			}else{
			el10.onchange = function() {getTotalQuantityDynamically(iteration),checkDosage(this.value,iteration)};
			}
			
											el10.className	=	"validate[required]";
											cell10.appendChild(el10);
				
			}
			// create a new cell   --7
			var cell7 = row.insertCell(8);
											var el7 = document.createElement('select');
											el7.name = 'duration' + iteration;
											el7.id = 'duration' + iteration;
											el7.setAttribute('class','input_field_color');
											for(i=1;i<=31;i++){
												var objOption0 = document.createElement('option') ;
												objOption0.text=i; 
												objOption0.value=i;
												el7.options.add(objOption0)
											}
											var objOption0 = document.createElement('option') ;
											objOption0.text=35; 
											objOption0.value=35;
											el7.options.add(objOption0)
										var objOption0 = document.createElement('option') ;
											objOption0.text=40; 
											objOption0.value=40;
											el7.options.add(objOption0)
										 var objOption0 = document.createElement('option') ;
											objOption0.text=45; 
											objOption0.value=45;
											el7.options.add(objOption0)
										var objOption0 = document.createElement('option') ;
											objOption0.text=50; 
											objOption0.value=50;
											el7.options.add(objOption0)	
											var objOption0 = document.createElement('option') ;
											objOption0.text=55; 
											objOption0.value=55;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=60; 
											objOption0.value=60;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=65; 
											objOption0.value=65;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=70; 
											objOption0.value=70;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=75; 
											objOption0.value=75;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=80; 
											objOption0.value=80;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=85; 
											objOption0.value=85;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=90; 
											objOption0.value=90;
											el7.options.add(objOption0)
											if(epdType =='ipd'){
												el7.onchange = function() {calQuantity(this.value,iteration),getTotalQuantityDynamicallyIPD(iteration,document.getElementById('dsgQtyIP' + iteration).value)};
											}else{
												el7.onchange = function() { calQuantity(this.value,iteration),getTotalQuantityDynamically(iteration)};
											}
											el7.className	=	"validate[required]";
											cell7.appendChild(el7);
			
			var el6 = document.createElement('input');
			el6.name = 'durationUom' + iteration;
			el6.id = 'durationUom' + iteration;
			el6.setAttribute('class','input_field_color');
			el6.setAttribute("style","display:none;");
			el6.value="Day(s)";
			cell7.appendChild(el6);
			
			var cell8tq = row.insertCell(9);
			var el8tq = document.createElement('input');
			el8tq.type = 'text';
			el8tq.name = 'totalQuantity' + iteration;
			el8tq.id = 'totalQuantity' + iteration;
			el8tq.setAttribute('class','input_field_color');
			if(epdType =='ipd'){
				el8tq.onblur = function() { getTotalQuantityDynamicallyIPD(iteration,document.getElementById('dsgQtyIP' + iteration).value)};
			}else{
				el8tq.onblur = function() { getTotalQuantityDynamically(iteration)};
			}
			el8tq.size = 3;
			el8tq.readOnly=true;
			el8tq.className	=	"validate[required]";
			el8tq.addEventListener('input', function(event) {
				var regex = /[^0-9\s]/g;
					this.value = this.value.replace(regex, '');
					if(this.value.length>2){
						this.value=this.value.slice(0, 2);
					}
				});
			
			cell8tq.appendChild(el8tq);
			
			// create a new cell   --9
			var cell8 = row.insertCell(10);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'strength' + iteration;
			el8.id = 'strength' + iteration;
			el8.setAttribute('class','input_field_color');
			el8.size = 3;
			el8.value = document.getElementById('strength').value;
			el8.readOnly=true;
			cell8.setAttribute("style","display:none;");
			cell8.appendChild(el8);
			// create a new cell   --10
			var cell9 = row.insertCell(11);
			var el9 = document.createElement('input');
			el9.type = 'text';
			el9.name = 'ie' + iteration;
			el9.id = 'ie' + iteration;
			el9.setAttribute('class','input_field_color');
			el9.size = 3;
			el9.readOnly=true;
			cell9.setAttribute("style","display:none;");
			cell9.appendChild(el9);
			
			var cell10Period = row.insertCell(12);
			
			var fDosage = document.createElement('input');
			fDosage.name = 'fDosage' + iteration;
			fDosage.id = 'fDosage' + iteration;
		    fDosage.maxLength  = '5';
			fDosage.setAttribute('class','input_field_color  filedDesign');
			fDosage.onblur  =  function() {getTotQty(iteration)};
			fDosage.addEventListener('input', function(event) {
				var regex = /[^0-9.\s]/g;
					this.value = this.value.replace(regex, '');
				});
			
			var hyphen1  = document.createTextNode('-');
			var hyphen2  = document.createTextNode('-');
			var hyphen3  = document.createTextNode('-');
			var hyphen4  = document.createTextNode('-');
		
			
			
			var sDosage = document.createElement('input');
			sDosage.name = 'sDosage' + iteration;
			sDosage.id = 'sDosage' + iteration;
			sDosage.maxLength  = '5';
			sDosage.setAttribute('class','input_field_color filedDesign');
			sDosage.onblur = function() {getTotQty(iteration)};
			sDosage.addEventListener('input', function(event) {
				var regex = /[^0-9.\s]/g;
					this.value = this.value.replace(regex, '');
				});
			
			var tDosage = document.createElement('input');
			tDosage.name = 'tDosage' + iteration;
			tDosage.id = 'tDosage' + iteration;
			tDosage.maxLength  = '5';
			tDosage.setAttribute('class','input_field_color  filedDesign');
			tDosage.onblur = function() {getTotQty(iteration)};
			tDosage.addEventListener('input', function(event) {
				var regex = /[^0-9.\s]/g;
					this.value = this.value.replace(regex, '');
				});
			
			var foDosage = document.createElement('input');
			foDosage.name = 'foDosage' + iteration;
			foDosage.id = 'foDosage' + iteration;
			foDosage.maxLength  = '5';
			foDosage.setAttribute('class','input_field_color  filedDesign');
			foDosage.onblur = function() { getTotQty(iteration)};
			foDosage.addEventListener('input', function(event) {
				var regex = /[^0-9.\s]/g;
					this.value = this.value.replace(regex, '');
				});
			
			var fiDosage = document.createElement('input');
			fiDosage.name = 'fiDosage' + iteration;
			fiDosage.maxLength  = '5';
			fiDosage.id = 'fiDosage' + iteration;
			fiDosage.type='hidden';
			fiDosage.setAttribute('class','input_field_color  filedDesign');
			fiDosage.onblur = function() { getTotQty(iteration)};
			fiDosage.addEventListener('input', function(event) {
				var regex = /[^0-9.\s]/g;
					this.value = this.value.replace(regex, '');
				});
			
			//hideData start here
			var hideData = document.createElement('input');
			hideData.type = 'text';
			hideData.name = 'dosagePerid' + iteration;
			hideData.id = 'dosagePerid' + iteration;
			hideData.setAttribute('class','input_field_color');
			hideData.readOnly=true;
			hideData.setAttribute("style","display:none;");

			var errorMsg = document.createElement('input');
			errorMsg.type = 'text';
			errorMsg.value = 'Value should be less than 100';
			errorMsg.name = 'errorMsg' + iteration;
			errorMsg.id = 'errorMsg' + iteration;
			errorMsg.setAttribute('class','input_field_color errorMsg');
			errorMsg.readOnly=true;
			errorMsg.setAttribute("style","display:none;");
			
			
			cell10Period.appendChild(fDosage);
			cell10Period.appendChild(hyphen1);
			cell10Period.appendChild(sDosage);
			cell10Period.appendChild(hyphen2);
			cell10Period.appendChild(tDosage);
			cell10Period.appendChild(hyphen3);
			cell10Period.appendChild(foDosage);
			//cell10Period.appendChild(hyphen4);
			cell10Period.appendChild(fiDosage);
			cell10Period.appendChild(errorMsg);
			
			cell10Period.appendChild(hideData);
			
			var cell11 = row.insertCell(13);
			var el11 = document.createElement('textarea');
			el11.name = 'predescription' + iteration;
			el11.id = 'predescription' + iteration;
			el11.maxlength='10';
			el11.style.width ='200px';
			el11.style.height= '27px';
			el11.style.overflow="auto";
			el11.setAttribute('class','input_field_color');
			el11.cols= 8;
			el11.style.overflow="auto";
			el11.onkeyup 	= 	function(){mycharcount(this.value,iteration)};
			el11.addEventListener('input', function(event) {
			var regex = /[^a-zA-Z0-9.,@#$&*()>_:-\s]/g;
				this.value = this.value.replace(regex, '');
			});
			
			cell11.appendChild(el11);

			
			var cell10medInst		= 	row.insertCell(14);
			var el10m 		= 	document.createElement('input');
			el10m.name 		= 	'medInsts' + iteration;
		    el10m.id 			= 	'medInsts' + iteration;
			el10m.type      = 'hidden';
			el10m.setAttribute("style","width:150px");
			el10m.setAttribute('class','input_field_color');
			el10m.className	=	'input_field_mdropdown validate[optional]' ;
			var objOption	=	document.createElement('option') ;  
			$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=getDataFromTableObjectAjaxDropdown&tableName=MasterMedicalInstructionTbl",
				dataType:"json",
				success: function(data){
					if(data.Routes.length){
						$.each(data.Routes, function(i,data){
							if(monthlyMedMedInsts!="null" && monthlyMedMedInsts!="" && monthlyMedMedInsts==data.Desc){
								$('#medInsts'+iteration).append($('<option selected value="'+data.Desc+'">'+data.Desc+'</option>'));
							}else{
							 $('#medInsts'+iteration).append($('<option>', { 
								value: data.Desc,
								text : data.Desc 
							}));
							}
						});
					}
				}
			});
			
			cell10medInst.appendChild(el10m);

			var cell15 		= 	row.insertCell(15);
			var el15 		= 	document.createElement('input');
			el15.type 		= 	'text';
			el15.size 		= 	5;
			el15.name 		= 	'startTime' + iteration;
			el15.id 		= 	'startTime' + iteration;
			if(epdType=='ipd' || epdType=='emg' || epdType=='dac' || epdType=='opd' ){
				var d = new Date();// alert(d.getMinutes());
				el15.className	=	"validate[required]";
				el15.value      =   d.getHours()+":"+d.getMinutes();
				el15.readOnly	=	true;
			}
			cell15.appendChild(el15);
			
			
			var cell13 		= 	row.insertCell(16);
			var el13 		= 	document.createElement('input');
			el13.type 		= 	'checkbox';
			el13.name 		= 	'buildMar' + iteration;
			el13.id 		= 	'buildMar' + iteration;
			if(epdType=='ipd' || epdType=='emg' || epdType=='dac' ){
				el13.checked	=	true;
			}
			el13.onclick 	= 	function(){removeTimeValidation(iteration)};
			cell13.appendChild(el13);
			
			//create a cell for delete
			var cell12 = row.insertCell(17);
			var el12 = document.createElement('img');
			el12.name = 'DrugsDel' + iteration;
			el12.id = 'DrugsDel' + iteration;
			el12.src="images/delete.png";
			el12.onclick = function(){deleteRecordFromDrugsTable(iteration)};
			cell12.appendChild(el12);
			
			dynamicTimeForDrug(iteration);
		}
		document.getElementById('drugs').value="";
		document.getElementById('drugs').readOnly=false;
		document.getElementById('drugsID').value="";
		var j=iteration;
		
												if(monthlyMedicine!="null" && monthlyMedicine!="" &&  monthlyMedicine!=undefined){
										
											document.getElementById('monthMedicine'+j).checked='true';
											if(monthlyMedDosagePerid!="null" && monthlyMedDosagePerid!=""){
												document.getElementById('dosagePerid'+j).value=monthlyMedDosagePerid;
											}else{
												document.getElementById('dosagePerid'+j).value='';
											}
											if(epdType =='ipd'){
												if(monthlyMedDosageQty!="null" && monthlyMedDosageQty!=""){											
													document.getElementById('dsgQtyIP'+j).value=monthlyMedDosageQty; 
												}else{
													document.getElementById('dsgQtyIP'+j).value='';
												}
											}else{
												if(monthlyMedDosageQty!="null" && monthlyMedDosageQty!=""){											
													document.getElementById('dsgQty'+j).value=monthlyMedDosageQty; 
												}else{
													document.getElementById('dsgQty'+j).value='';
												}
											}
											
											if(monthlyMedDosages!='null' && monthlyMedDosages!=""){
												
												document.getElementById('dosages'+j).value=monthlyMedDosages;
											}else{
												
												document.getElementById('dosages'+j).value='';
											}
											if(monthlyMedDuration!="null" && monthlyMedDuration!=""){
												document.getElementById('duration'+j).value=monthlyMedDuration;
											}else{
												document.getElementById('duration'+j).value='';
											}
											if(monthlyMedDurationUom!="null" && monthlyMedDurationUom!=""){
												document.getElementById('durationUom'+j).value=monthlyMedDurationUom;
											}else{
												document.getElementById('durationUom'+j).value='';
											}
											if(monthlyMedMedInsts!="null" && monthlyMedMedInsts!=""){
												document.getElementById('medInsts'+j).value=monthlyMedMedInsts;
											}else{
												document.getElementById('medInsts'+j).value='';
											}
											if(monthlyMedDosagePerid!="null" && monthlyMedDosagePerid!=""){
												let  perd=monthlyMedDosagePerid;
                                                const 	perd2=perd.split("-");
												var hyphen1  = document.createTextNode('-');
												var hyphen2  = document.createTextNode('-');
												var hyphen3  = document.createTextNode('-');
												var hyphen4  = document.createTextNode('-');
												if(perd2[0]!=null && perd2[0]!=""){
																$( "#fDosage"+j ).val(perd2[0]);	
																document.getElementById('dosagePerid'+j).value=perd2[0];
														}else{
																$( "#sDosage"+j ).val("");	
													}
												if(perd2[1]!=null && perd2[1]!=""){
															$( "#sDosage"+j ).val(perd2[1]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1];
													}else{
															$( "#sDosage"+j ).val("");	
												}
												if(perd2[2]!=null && perd2[2]!=""){
															$( "#tDosage"+j ).val(perd2[2]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1]+"-"+perd2[2];
													}else{
															$( "#tDosage"+j ).val("");	
												}
												if(perd2[3]!=null && perd2[3]!=""){
															$( "#foDosage"+j ).val(perd2[3]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1]+"-"+perd2[2]+"-"+perd2[3];
													}else{
															$( "#foDosage"+j ).val("");	
												}
												if(perd2[4]!=null && perd2[4]!=""){
															$( "#fiDosage"+j ).val(perd2[4]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1]+"-"+perd2[2]+"-"+perd2[3]+"-"+perd2[4];
													}else{
															$( "#fiDosage"+j ).val("");	
												}
											}
										}else{
											
											document.getElementById('durationUom'+j).value='Day(s)';
										}
		
										
									/*if(addedNew!="" && addedNew!="undefined"){
									

										$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=medicationGridAuto&term="+addedNew,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							
							$.each(data.userDetails, function(i,data){
								
								if(epdType =='ipd'){	
									$( "#dsgQtyIP"+j ).val(data.dosQuan);	
								}else{
									$( "#dsgQty"+j ).val(data.dosQuan);
								}
									$( "#duration"+j ).val(data.duration);	
									$( "#totalQuantity"+j ).val(data.confQty);	
									$( "#medInsts"+j ).val(data.medInst);	

								let  per=data.dosperiod;

									const 	per2=per.split("-");
									var hyphen1  = document.createTextNode('-');
							var hyphen2  = document.createTextNode('-');
							var hyphen3  = document.createTextNode('-');
							var hyphen4  = document.createTextNode('-');
								if(per2[0]!=null && per2[0]!=""){
												$( "#fDosage"+j ).val(per2[0]);	
												document.getElementById('dosagePerid'+j).value=per2[0];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[1]!=null && per2[1]!=""){
												$( "#sDosage"+j ).val(per2[1]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[2]!=null && per2[2]!=""){
												$( "#tDosage"+j ).val(per2[2]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2];
										}else{
												$( "#tDosage"+j ).val("");	
									}
									if(per2[3]!=null && per2[3]!=""){
												$( "#foDosage"+j ).val(per2[3]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3];
										}else{
												$( "#foDosage"+j ).val("");	
									}
									if(per2[4]!=null && per2[4]!=""){
												$( "#fiDosage"+j ).val(per2[4]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3]+"-"+per2[4];
										}else{
												$( "#fiDosage"+j ).val("");	
									}
									
								

						});}}});

}*/
/*if(anewdataIp!="" && anewdataIp!="undefined"){		
										$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=medicationGridAutoIp&term="+anewdataIp,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							
							$.each(data.userDetails, function(i,data){
								console.log(data.frequency);	
								console.log(data.dosQuan);	
								console.log(data.duration);	

								console.log(data.medInst);	
								console.log(data.dosperiod);	
								if(epdType =='ipd'){
									$( "#dsgQtyIP"+j ).val(data.dosQuan);	
								}else{
									$( "#dsgQty"+j ).val(data.dosQuan);	
								}
									$( "#duration"+j ).val(data.duration);	
									$( "#totalQuantity"+j ).val(data.confQty);	
									$( "#medInsts"+j ).val(data.medInst);	

								let  per=data.dosperiod;

									const 	per2=per.split("-");
									var hyphen1  = document.createTextNode('-');
							var hyphen2  = document.createTextNode('-');
							var hyphen3  = document.createTextNode('-');
							var hyphen4  = document.createTextNode('-');
								if(per2[0]!=null && per2[0]!=""){
												$( "#fDosage"+j ).val(per2[0]);	
												document.getElementById('dosagePerid'+j).value=per2[0];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[1]!=null && per2[1]!=""){
												$( "#sDosage"+j ).val(per2[1]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[2]!=null && per2[2]!=""){
												$( "#tDosage"+j ).val(per2[2]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2];
										}else{
												$( "#tDosage"+j ).val("");	
									}
									if(per2[3]!=null && per2[3]!=""){
												$( "#foDosage"+j ).val(per2[3]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3];
										}else{
												$( "#foDosage"+j ).val("");	
									}
									if(per2[4]!=null && per2[4]!=""){
												$( "#fiDosage"+j ).val(per2[4]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3]+"-"+per2[4];
										}else{
												$( "#fiDosage"+j ).val("");	
									}
										
						});}}});
										
									if(!document.getElementById('monthMedicine'+j).checked){
										$.ajax({
											type: "GET",
											url: "ajaxAction.do?dispatch=getDataFromTableObjectAjaxDropdown&tableName=MonthlyMedicineForPatientTbl&patientId="+document.getElementById('patientId').value+"&drugId="+document.getElementById('hdrugss'+j).value+" ",
											dataType:"json",
											success: function(data){
												if(data.Routes.length){
													$.each(data.Routes, function(i,data){
														if(data!="null" && data!=""){
															$('#monthMedicine'+j).checked=true;
															document.getElementById('monthMedicine'+j).checked=true;
														}
													});
												}
											}
										});
									}

}*/
												if(!document.getElementById('monthMedicine'+j).checked){
													$.ajax({
														type: "GET",
														url: "ajaxAction.do?dispatch=getDataFromTableObjectAjaxDropdown&tableName=MonthlyMedicineForPatientTbl&patientId="+document.getElementById('patientId').value+"&drugId="+document.getElementById('hdrugss'+j).value+" ",
														dataType:"json",
														success: function(data){
															if(data.Routes.length){
																$.each(data.Routes, function(i,data){
																	if(data!="null" && data!=""){
																		$('#monthMedicine'+j).checked=true;
																		document.getElementById('monthMedicine'+j).checked=true;
																	}
																});
															}
														}
													});
												}
		$("#orderForm").validationEngine();
		if(epdType=='ipd'){
			getTotalQuantityDynamicallyIPD(j,document.getElementById('dsgQtyIP'+j).value);
		}else{
			getTotalQuantityDynamically(j);
			
		}
	}
	
	//sagar add
	function checkDrugForOrder1(data) {
		var orderedItems	=	document.getElementById('previousOrders').value;
		var n 				= 	orderedItems.indexOf(data.id);
		var preViousFalg	=	false;
		var currentFalg		=	false;
		if(parseInt(n)>=0){
			preViousFalg=true;
		}
		if (document.getElementById('drugstablelength1').value>=1) {
			var a=document.getElementById('drugstablelength1').value;
			var b;
			for(b=1;b<=a;b++) {
				if( document.getElementById('chdrugss'+b).value == data.id ) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Cinical Note', 
						message:  'Record Already there, Update that Record', 
						timeout:   2000 
					});
					document.getElementById('Consumabledrugs').value="";
					document.getElementById('Consumabledrugs').readOnly=false;
					document.getElementById('drugsID1').value="";	
					return false;
				}
			}
		}
		if(preViousFalg){
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Item has been ordered. Do you want to add it?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						Yes: function () {
							$(this).remove();
							addRowToDrugsTable1(data);
						},
						No: function () {
							$(this).dialog("close");
							resetDrugValue();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						resetDrugValue();
					}
				});
		}else{
			addRowToDrugsTable1(data);
		}
	}
	function addRowToDrugsTable1(data) {
		var epdType=document.getElementById('episodeType').value;
		var mlastRow=document.getElementById('tblDrugs1').rows.length-1;
		var aRow1 = document.getElementById('txtRow1'+mlastRow);
		//alert("Row"+aRow1);
		var tbl = document.getElementById('tblDrugs1');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder');
		var flag="flase";
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('S.No.');
			cell0.appendChild(textNode);
			var cell11 = row.insertCell(1);
			var textNode = document.createTextNode('Drugs');
			cell11.appendChild(textNode);
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode('Req. Qty');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(3);
			var textNode = document.createTextNode('Remarks');
			cell3.appendChild(textNode);
			
			var cell12 = row.insertCell(4);
			var textNode = document.createTextNode('Remove');
			cell12.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('drugstablelength1').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="cdrugsSno"+iteration;
			el0.name="cdrugsSno"+iteration;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
															
			// create a new cell  --2
			var cell2 = row.insertCell(1);
			
			var eldh = document.createElement('input');
			eldh.type = 'hidden';
			eldh.name = 'chDeptId' + iteration;
			eldh.id = 'chDeptId' + iteration;
			eldh.value = data.dept;
			
			var elsh = document.createElement('input');
			elsh.type = 'hidden';
			elsh.name = 'chSerGrpId' + iteration;
			elsh.id = 'chSerGrpId' + iteration;
			elsh.value = data.serviceGroup;
			
			var el2h = document.createElement('input');
			el2h.type = 'hidden';
			el2h.name = 'chdrugss' + iteration;
			el2h.id = 'chdrugss' + iteration;
			el2h.value = data.id;
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'cdrugss' + iteration;
			el2.id = 'cdrugss' + iteration;
			el2.setAttribute('class','input_field_color');
			el2.size = 25;
			el2.readonly=true;
			el2.disabled=true;
			el2.value= data.name;
			cell2.appendChild(el2);
			cell2.appendChild(el2h);
			cell2.appendChild(eldh);
			cell2.appendChild(elsh);
			
			
			var cell10 = row.insertCell(2);
			var el10 = document.createElement('select');
			el10.name = 'cdosageQty' + iteration;
			el10.id = 'cdosageQty' + iteration;
			el10.setAttribute('class','input_field_color');
			var objOption3 = document.createElement('option') ;
			objOption3.text="1";
			objOption3.value="1";
			el10.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="2";
			objOption4.value="2";
			el10.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="3";
			objOption5.value="3";
			el10.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="4";
			objOption6.value="4";
			el10.options.add(objOption6)
			var objOption7 = document.createElement('option') ;
			objOption7.text="5"; 
			objOption7.value="5";
			el10.options.add(objOption7)
			var objOption8 = document.createElement('option') ;
			objOption8.text="6";
			objOption8.value="6";
			el10.options.add(objOption8)
			var objOption9 = document.createElement('option') ;
			objOption9.text="7";
			objOption9.value="7";
			el10.options.add(objOption9)
			var objOption10 = document.createElement('option') ;
			objOption10.text="8";
			objOption10.value="8";
			el10.options.add(objOption10)
			var objOption11 = document.createElement('option') ;
			objOption11.text="9";
			objOption11.value="9";
			el10.options.add(objOption11)
			var objOption12 = document.createElement('option') ;
			objOption12.text="10";
			objOption12.value="10";
			el10.options.add(objOption12)
			var objOption13 = document.createElement('option') ;
			objOption13.text="11";
			objOption13.value="11";
			el10.options.add(objOption13)
			var objOption14 = document.createElement('option') ;
			objOption14.text="12";
			objOption14.value="12";
			el10.options.add(objOption14)
			var objOption15 = document.createElement('option') ;
			objOption15.text="13";
			objOption15.value="13";
			el10.options.add(objOption15)
			var objOption16 = document.createElement('option') ;
			objOption16.text="14";
			objOption16.value="14";
			el10.options.add(objOption16)
			
			var objOption17 = document.createElement('option') ;
			objOption17.text="15";
			objOption17.value="15";
			el10.options.add(objOption17)
			
			var objOption18 = document.createElement('option') ;
			objOption18.text="16";
			objOption18.value="16";
			el10.options.add(objOption18)
			
			var objOption19 = document.createElement('option') ;
			objOption19.text="17";
			objOption19.value="17";
			el10.options.add(objOption19)
			
			var objOption20 = document.createElement('option') ;
			objOption20.text="18";
			objOption20.value="18";
			el10.options.add(objOption20)
			var objOption21 = document.createElement('option') ;
			objOption21.text="19";
			objOption21.value="19";
			el10.options.add(objOption21)
			var objOption22 = document.createElement('option') ;
			objOption22.text="20";
			objOption22.value="20";
			el10.options.add(objOption22)
			
			
			el10.className	=	"validate[required]"
			cell10.appendChild(el10);
			
			
			// create a new cell   --11
			var cell11 = row.insertCell(3);
			var el11 = document.createElement('textarea');
			el11.name = 'cpredescription' + iteration;
			el11.id = 'cpredescription' + iteration;
			el11.style.width ='200px';
			el11.style.height= '27px';
			el11.style.overflow="auto";
			el11.setAttribute('class','input_field_color');
			el11.cols= 8;
			el11.style.overflow="auto";
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'chQuantity' + iteration;
			el11h.id = 'chQuantity' + iteration;
			
			var el3h 		= 	document.createElement('input') ;
			el3h.type		=	'hidden';
			el3h.name		=	'cdrugCapturedFrom'+iteration;
			el3h.id			=	'cdrugCapturedFrom'+iteration;
			el3h.value		=	'ClinicalDashboard';
			cell11.appendChild(el3h);
			//el11h.value = document.getElementById('drugsID').value;
			cell11.appendChild(el11);
			cell11.appendChild(el11h);
			//create a cell for delete
			var cell12 = row.insertCell(4);
			var el12 = document.createElement('img');
			el12.name = 'cDrugsDel' + iteration;
			el12.id = 'cDrugsDel' + iteration;
			el12.src="images/delete.png";
			el12.onclick = function(){deleteRecordFromDrugsTable1(iteration)};
			cell12.appendChild(el12);
			
			dynamicTimeForDrug(iteration);
		}
		document.getElementById('Consumabledrugs').value="";
		document.getElementById('Consumabledrugs').readOnly=false;
		document.getElementById('drugsID1').value="";
		$("#orderForm").validationEngine();
			
	}
	
	//Add Table in drugs RadioThearphy
	
	function checkRadioDrugForOrder(data) {
		//alert("Radiodrugs");
		var orderedItems	=	document.getElementById('previousOrdersr').value;
		//alert("orderedItems"+orderedItems);
		var n 				= 	orderedItems.indexOf(data.id);
		var preViousFalg	=	false;
		var currentFalg		=	false;
		if(parseInt(n)>=0){
			preViousFalg=true;
		}
		if (document.getElementById('drugstablelengthr').value>=1) {
			var a=document.getElementById('drugstablelengthr').value;
			var b;
			for(b=1;b<=a;b++) {
				if( document.getElementById('hdrugss'+b).value == data.id ) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Cinical Note', 
						message:  'Record Already there, Update that Record', 
						timeout:   2000 
					});
					document.getElementById('drugsr').value="";
					document.getElementById('drugsr').readOnly=false;
					document.getElementById('drugsIDr').value="";	
					return false;
				}
			}
		}
		if(preViousFalg){
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Drug has been ordered. Do you want to add it?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						Yes: function () {
							$(this).remove();
							addRowToRadioDrugsTable(data);
						},
						No: function () {
							$(this).dialog("close");
							resetRadioDrugValue();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						resetRadioDrugValue();
					}
				});
		}else{
			addRowToRadioDrugsTable(data);
		}
	}
	
	function addRowToRadioDrugsTable(data) {
	//	alert("RadioaddRow")
		var epdType=document.getElementById('episodeType').value;
		var mlastRow=document.getElementById('tblDrugsr').rows.length-1;
		var aRow1 = document.getElementById('txtRow1'+mlastRow);
		var tbl = document.getElementById('tblDrugsr');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder');
		var flag="flase";
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('S.No.');
			cell0.appendChild(textNode);
			var cell11 = row.insertCell(1);
			var textNode = document.createTextNode('');
			cell11.appendChild(textNode);
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode('Drugs');
			cell2.appendChild(textNode);
			/*var cell3 = row.insertCell(3);
			var textNode = document.createTextNode('Generic');
			cell3.appendChild(textNode);*/
			var cell4 = row.insertCell(3);
			var textNode = document.createTextNode('Category');
			cell4.appendChild(textNode);
			
			/*var cell14 = row.insertCell(4);
			var el144=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Route');												
			el144.appendChild(textNode);
			el144.appendChild(sp);
			cell14.appendChild(el144);*/
			
		/*	var cell5 = row.insertCell(4);
			var el55=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Frequency');												
			el55.appendChild(textNode);
			el55.appendChild(sp);
			cell5.appendChild(el55);*/
			var cell10 = row.insertCell(4);
			var textNode = document.createTextNode('No of Fractions');
			cell10.appendChild(textNode);
			/*var cell6 = row.insertCell(7);
			var el66=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Duration');
			el66.appendChild(textNode);
			el66.appendChild(sp);
			cell6.appendChild(el66);*/
			
			/*var cell7 = row.insertCell(8);
			var el77=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Duration UOM');
			el77.appendChild(textNode);
			el77.appendChild(sp);
			cell7.appendChild(el77);*/
			
			/*var cell8 = row.insertCell(9);
			var textNode = document.createTextNode('Strength');
			cell8.setAttribute("style","display:none;");
			cell8.appendChild(textNode);*/
			
			/*var cell9 = row.insertCell(10);
			var textNode = document.createTextNode('I/E');
			cell9.setAttribute("style","display:none;");
			cell9.appendChild(textNode);*/
			
			var cell15 = row.insertCell(5);
			var el155=document.createElement("div");
			var sp = document.createElement("span");
			sp.className="mandatory";
			var sptxt = document.createTextNode("*");
			sp.appendChild(sptxt);
			var textNode = document.createTextNode('Start Time');
			el155.appendChild(textNode);
			el155.appendChild(sp);
			cell15.appendChild(el155);
			
			var cell11 = row.insertCell(6);
			var textNode = document.createTextNode('Description');
			cell11.appendChild(textNode);
			
			/*var cell13 = row.insertCell(13);
			var textNode = document.createTextNode('Build MAR');
			cell13.appendChild(textNode);*/
			
			var cell12 = row.insertCell(7);
			var textNode = document.createTextNode('Remove');
			cell12.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('drugstablelengthr').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="drugsSno"+iteration;
			el0.name="drugsSno"+iteration;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			//create a cell for Favourite
			//checkFavDrug(document.getElementById('drugsIDr').value,document.getElementById("favUserr").value,iteration);
			var cell11 = row.insertCell(1);
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'isFavDrug' + iteration;
			el11h.id = 'isFavDrug' + iteration;
			cell11.appendChild(el11h);
			var el11 = document.createElement('img');
			el11.name = 'fav' + iteration;
			el11.id = document.getElementById('drugsIDr').value;
			if(document.getElementById("favImager").value == "1" ) {
				el11.src="images/favourite_icon.png";
				//el11.onclick = function(event){makeUnFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
			} else {
				el11.src="images/unfavourite_icon.png";
				//el11.onclick = function(event){makeFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
			}
			cell11.appendChild(el11);												
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			
			var eldh = document.createElement('input');
			eldh.type = 'hidden';
			eldh.name = 'hDeptId' + iteration;
			eldh.id = 'hDeptId' + iteration;
			eldh.value = data.dept;
			//alert("data.dept"+data.dept);
			
			var elsh = document.createElement('input');
			elsh.type = 'hidden';
			elsh.name = 'hSerGrpId' + iteration;
			elsh.id = 'hSerGrpId' + iteration;
			elsh.value = data.serviceGroup;
			
			var el2h = document.createElement('input');
			el2h.type = 'hidden';
			el2h.name = 'hdrugss' + iteration;
			el2h.id = 'hdrugss' + iteration;
			el2h.value = data.id;
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'drugss' + iteration;
			el2.id = 'drugss' + iteration;
			el2.setAttribute('class','input_field_color');
			el2.size = 15;
			el2.readonly=true;
			el2.disabled=true;
			el2.value= data.name;
			cell2.appendChild(el2);
			cell2.appendChild(el2h);
			cell2.appendChild(eldh);
			cell2.appendChild(elsh);
			// create a new cell   --3
			/*var cell3 = row.insertCell(3);
			var el3 = document.createElement('div');
			el3.type = 'text';
			el3.name = 'molecules' + iteration;
			el3.id = 'molecules' + iteration;
			var textNode 	= 	document.createTextNode( data.generic);
			el3.appendChild(textNode);
			cell3.appendChild(el3);
			var el3h 		= 	document.createElement('input') ;
			el3h.type		=	'hidden';
			el3h.name		=	'drugCapturedFrom'+iteration;
			el3h.id			=	'drugCapturedFrom'+iteration;
			el3h.value		=	'ClinicalDashboard';
			cell3.appendChild(el3h);*/
			// create a new cell   --4
			var cell4 = row.insertCell(3);
			var el4 = document.createElement('div');
			el4.type = 'text';
			el4.name = 'laboratory' + iteration;
			el4.id = 'laboratory' + iteration;
			var textNode 	= 	document.createTextNode(data.laboratory);
			el4.appendChild(textNode);
			cell4.appendChild(el4);
			
		/*	var cell5 = row.insertCell(4);
			var el5 = document.createElement('select');
			el5.name = 'route' + iteration;
			el5.id = 'route' + iteration;
			el5.setAttribute('class','input_field_color');
			el5.className	=	"validate[required]";
			cell5.appendChild(el5);*/
			
			// create a new cell   --5
			/*var cell5 = row.insertCell(5);
			var el5 = document.createElement('select');
			el5.name = 'dosages' + iteration;
			el5.id = 'dosages' + iteration;
			el5.setAttribute('class','input_field_color');
			var objOption0 = document.createElement('option') ;
			objOption0.text=""; 
			objOption0.value="";
			el5.options.add(objOption0)
			var objOption1 = document.createElement('option') ;
			objOption1.text="OD";
			objOption1.value="OD";
			el5.options.add(objOption1)
			var objOption2 = document.createElement('option') ;
			objOption2.text="BD";
			objOption2.value="BD";
			el5.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="TID";
			objOption3.value="TD";
			el5.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="QID"; 
			objOption4.value="QD";
			el5.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="HS"; 
			objOption5.value="HS";
			el5.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="SOS"; 
			objOption6.value="SOS";
			el5.options.add(objOption6)
			var objOption7 = document.createElement('option') ;
			objOption7.text="STAT"; 
			objOption7.value="STAT";
			el5.options.add(objOption7)
			if(!(epdType =='ipd' || epdType=='dac' || epdType=='emg')){
				var objOption8 = document.createElement('option') ;
				objOption8.text="As Advised by Dr"; 
				objOption8.value="ADVBYDOC";
				el5.options.add(objOption8)
			}
			el5.onchange = function() { checkDosage(this.value,iteration)};
			el5.className	=	"validate[required]";
			cell5.appendChild(el5);*/
			
			var cell10 = row.insertCell(4);
			var el10 = document.createElement('select');
			el10.name = 'dsgQty' + iteration;
			el10.id = 'dsgQty' + iteration;
			el10.setAttribute('class','input_field_color');
			var objOption2 = document.createElement('option') ;
			objOption2.text="1/2";
			objOption2.value="0.5";
			el10.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="1";
			objOption3.value="1";
			el10.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="2";
			objOption4.value="2";
			el10.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="3";
			objOption5.value="3";
			el10.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="4";
			objOption6.value="4";
			el10.options.add(objOption6)
			var objOption7 = document.createElement('option') ;
			objOption7.text="5"; 
			objOption7.value="5";
			el10.options.add(objOption7)
		 	var objOption8 = document.createElement('option') ;
			objOption8.text="6";
			objOption8.value="6";
			el10.options.add(objOption8)
			var objOption9 = document.createElement('option') ;
			objOption9.text="7";
			objOption9.value="7";
			el10.options.add(objOption9)
			var objOption10 = document.createElement('option') ;
			objOption10.text="8";
			objOption10.value="8";
			el10.options.add(objOption10)
			var objOption11 = document.createElement('option') ;
			objOption11.text="9";
			objOption11.value="9";
			el10.options.add(objOption11)
			var objOption12 = document.createElement('option') ;
			objOption12.text="10";
			objOption12.value="10";
			el10.options.add(objOption12)
			el10.className	=	"validate[required]"
			cell10.appendChild(el10);
			// create a new cell   --7
		/*	var cell7 = row.insertCell(7);
			var el7 = document.createElement('select');
			el7.name = 'duration' + iteration;
			el7.id = 'duration' + iteration;
			el7.setAttribute('class','input_field_color');
			for(i=1;i<14;i++){
				var objOption0 = document.createElement('option') ;
				objOption0.text=i; 
				objOption0.value=i;
				el7.options.add(objOption0)
			}
			el7.onchange = function() { calQuantity(this.value,iteration)};
			el7.className	=	"validate[required]";
			cell7.appendChild(el7);*/
			// create a new cell   --8
/*			var cell6 = row.insertCell(8);
			var el6 = document.createElement('select');
			el6.name = 'durationUom' + iteration;
			el6.id = 'durationUom' + iteration;
			el6.setAttribute('class','input_field_color');
			var objOption1 = document.createElement('option') ;
			objOption1.text="Day(s)";
			objOption1.value="Day(s)";
			el6.options.add(objOption1)
			var objOption2 = document.createElement('option') ;
			objOption2.text="Week(s)";
			objOption2.value="Week(s)";
			el6.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="Month(s)";
			objOption3.value="Month(s)";
			el6.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="Year(s)";
			objOption4.value="Year(s)";
			el6.options.add(objOption4)
			el6.onchange = function() { calQuantity(this.value,iteration)};
			el6.className	=	"validate[required]";
			cell6.appendChild(el6);*/
			// create a new cell   --9
		/*	var cell8 = row.insertCell(9);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'strength' + iteration;
			el8.id = 'strength' + iteration;
			el8.setAttribute('class','input_field_color');
			el8.size = 3;
			el8.value = document.getElementById('strength').value;
			el8.readOnly=true;
			cell8.setAttribute("style","display:none;");
			cell8.appendChild(el8);*/
			// create a new cell   --10
		/*	var cell9 = row.insertCell(10);
			var el9 = document.createElement('input');
			el9.type = 'text';
			el9.name = 'ie' + iteration;
			el9.id = 'ie' + iteration;
			el9.setAttribute('class','input_field_color');
			el9.size = 3;
			el9.readOnly=true;
			cell9.setAttribute("style","display:none;");
			cell9.appendChild(el9);*/
			
			var cell15 		= 	row.insertCell(5);
			var el15 		= 	document.createElement('input');
			el15.type 		= 	'text';
			if(epdType=='ipd' || epdType=='emg' || epdType=='dac' ){
				el15.className	=	"validate[required]";
			}
			el15.size 		= 	5;
			el15.name 		= 	'startTime' + iteration;
			el15.id 		= 	'startTime' + iteration;
			el15.readOnly	=	true;
			cell15.appendChild(el15);
			
			// create a new cell   --11
			var cell11 = row.insertCell(6);
			var el11 = document.createElement('textarea');
			el11.name = 'predescription' + iteration;
			el11.id = 'predescription' + iteration;
			el11.style.width ='200px';
			el11.style.height= '27px';
			el11.style.overflow="auto";
			el11.setAttribute('class','input_field_color');
			el11.cols= 8;
			el11.style.overflow="auto";
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'hQuantity' + iteration;
			el11h.id = 'hQuantity' + iteration;
			//el11h.value = document.getElementById('drugsID').value;
			cell11.appendChild(el11);
			cell11.appendChild(el11h);
			
			/*var cell13 		= 	row.insertCell(13);
			var el13 		= 	document.createElement('input');
			el13.type 		= 	'checkbox';
			el13.name 		= 	'buildMar' + iteration;
			el13.id 		= 	'buildMar' + iteration;
			if(epdType=='ipd' || epdType=='emg' || epdType=='dac' ){
				el13.checked	=	true;
			}
			el13.onclick 	= 	function(){removeRadioTimeValidation(iteration)};
			cell13.appendChild(el13);*/
			
			//create a cell for delete
			var cell12 = row.insertCell(7);
			var el12 = document.createElement('img');
			el12.name = 'DrugsDel' + iteration;
			el12.id = 'DrugsDel' + iteration;
			el12.src="images/delete.png";
			el12.onclick = function(){deleteRecordFromRadioDrugsTable(iteration)};
			cell12.appendChild(el12);
		/*	$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=getRouteForDrug&drugId="+data.id,
				dataType:"json",
				success: function(data){
					if(data.Routes.length){
						$.each(data.Routes, function(i,data){
							 $('#route'+iteration).append($('<option>', { 
								value: data.routeId,
								text : data.routeDesc 
							}));
						});
					}
				}
			});*/
			dynamicTimeForDrug(iteration);
		}
		document.getElementById('drugsr').value="";
		document.getElementById('drugsr').readOnly=false;
		document.getElementById('drugsIDr').value="";
		$("#radioTheraphyForm").validationEngine();
	}
	//Delete from Radiotheraphy Drug table
	
	//Delete from Drugs Table
		function deleteRecordFromDrugsTable(index) {
			var epdType=document.getElementById('episodeType').value;
			document.getElementById('DrugsDel' + index).onclick			=	"";
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Remove?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
						},
						Yes: function () {
							var length  	= 	document.getElementById('drugstablelength').value;
							document.getElementById("tblDrugs").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('drugsSno' + i).id			=	'drugsSno' + j;
									document.getElementById('drugsSno' + j).name		=	'drugsSno' + j;
									document.getElementById('drugsSno' + j).innerHTML	=	j;
									document.getElementById('isFavDrug'+i).id			=	'isFavDrug' + j;
									document.getElementById('isFavDrug'+j).name			=	'isFavDrug' + j;
									//document.getElementsByName('fav'+i)[0].name			=	'fav' + j;
									document.getElementById('hDeptId'+i).id				=	'hDeptId' + j;
									document.getElementById('hDeptId'+j).name			=	'hDeptId' + j;
									document.getElementById('hSerGrpId'+i).id				=	'hSerGrpId' + j;
									document.getElementById('hSerGrpId'+j).name			=	'hSerGrpId' + j;
									document.getElementById('hdrugss'+i).id				=	'hdrugss' + j;
									document.getElementById('hdrugss'+j).name			=	'hdrugss' + j;
									document.getElementById('drugss'+i).id				=	'drugss' + j;
									document.getElementById('drugss'+j).name			=	'drugss' + j;
									document.getElementById('molecules' + i).id			=	'molecules' + j;
									document.getElementById('molecules' + j).name		=	'molecules' + j;
									document.getElementById('laboratory' + i).id		=	'laboratory' + j;
									document.getElementById('laboratory' + j).name		=	'laboratory' + j;
									document.getElementById('route' + i).id				=	'route' + j;
									document.getElementById('route' + j).name			=	'route' + j;
									document.getElementById('durationUom' + i).id		=	'durationUom' + j;
									document.getElementById('durationUom' + j).name		=	'durationUom' + j;
									
									if(epdType=='ipd'){
									document.getElementById('dsgQtyIP' + i).id			=	'dsgQtyIP' + j;
									document.getElementById('dsgQtyIP' + j).name		=	'dsgQtyIP' + j;
									document.getElementById('dsgQtyIP' + j).onchange 	= 	function() {getTotalQuantityDynamicallyIPD(j,document.getElementById('dsgQtyIP' + j).value),checkDosage(this.value,j)};
									document.getElementById('startTime' + i).id			=	'startTime' + j;
									document.getElementById('startTime' + j).name		=	'startTime' + j;
									document.getElementById('startTime' + j).onclick		=	function(){dynamicTimeForDrug(j)};																
									}else{
										document.getElementById('dsgQty' + i).id			=	'dsgQty' + j;
									document.getElementById('dsgQty' + j).name		=	'dsgQty' + j;
									document.getElementById('dsgQty' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
									}
									document.getElementById('duration' + i).id			=	'duration' + j;
									document.getElementById('duration' + j).name		=	'duration' + j;
									if(epdType=='ipd'){
									document.getElementById('duration' + j).onchange 	= 	function() {calQuantity(this.value,j),getTotalQuantityDynamicallyIPD(j,document.getElementById('dsgQtyIP' + j).value)};
									}else{
									document.getElementById('duration' + j).onchange 	= 	function() {calQuantity(this.value,j),getTotalQuantityDynamically(j)};
									}
									document.getElementById('dosages' + i).id			=	'dosages' + j;
									document.getElementById('dosages' + j).name			=	'dosages' + j;
									if(epdType=='ipd'){
									document.getElementById('dosages' + j).onchange 	= 	function() {getTotalQuantityDynamicallyIPD(j,document.getElementById('dsgQtyIP' + j).value),checkDosage(this.value,j)};
									}else{
									document.getElementById('dosages' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};	
									}
									document.getElementById('strength' + i).id			=	'strength' + j;
									document.getElementById('strength' + j).name		=	'strength' + j;
									document.getElementById('ie' + i).id				=	'ie' + j;
									document.getElementById('ie' + j).name				=	'ie' + j;
									document.getElementById('buildMar' + i).id			=	'buildMar' + j;
									document.getElementById('buildMar' + j).name		=	'buildMar' + j;
									document.getElementById('buildMar' + j).onclick 	= 	function() {removeTimeValidation(this.value,j)};
									document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
									document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
									document.getElementById('totalQuantity' + i).id			=	'totalQuantity' + j;
									document.getElementById('totalQuantity' + j).name		=	'totalQuantity' + j;
									if(epdType=='ipd'){
										document.getElementById('totalQuantity' + j).onblur 	= 	function() {getTotalQuantityDynamicallyIPD(j,document.getElementById('dsgQtyIP' + j).value)};
									}else{
										document.getElementById('totalQuantity' + j).onblur 	= 	function() {getTotalQuantityDynamically(j)};
									}
									document.getElementById('fDosage' + i).id			=	'fDosage' + j;
									document.getElementById('fDosage' + j).name		=	'fDosage' + j;
									document.getElementById('fDosage' + j).onblur 	= 	function() {getTotQty(j)};
									document.getElementById('sDosage' + i).id			=	'sDosage' + j;
									document.getElementById('sDosage' + j).name		=	'sDosage' + j;
									document.getElementById('sDosage' + j).onblur 	= 	function() {getTotQty(j)};
									document.getElementById('tDosage' + i).id			=	'tDosage' + j;
									document.getElementById('tDosage' + j).name		=	'tDosage' + j;
									document.getElementById('tDosage' + j).onblur 	= 	function() {getTotQty(j)};
									document.getElementById('fiDosage' + i).id			=	'fiDosage' + j;
									document.getElementById('fiDosage' + j).name		=	'fiDosage' + j;
									document.getElementById('fiDosage' + j).onblur 	= 	function() {getTotQty(j)};
									document.getElementById('foDosage' + i).id			=	'foDosage' + j;
									document.getElementById('foDosage' + j).name		=	'foDosage' + j;
									document.getElementById('foDosage' + j).onblur 	= 	function() {getTotQty(j)};
									document.getElementById('errorMsg' + i).id			=	'errorMsg' + j;
									document.getElementById('errorMsg' + j).name		=	'errorMsg' + j;
									document.getElementById('predescription' + i).id	=	'predescription' + j;
									document.getElementById('predescription' + j).name	=	'predescription' + j;
									document.getElementById('medInsts' + i).id			=	'medInsts' + j;
									document.getElementById('medInsts' + j).name		=	'medInsts' + j;
									document.getElementById('dosagePerid' + i).id			=	'dosagePerid' + j;
									document.getElementById('dosagePerid' + j).name		=	'dosagePerid' + j;
									document.getElementById('formOfDosage' + i).id			=	'formOfDosage' + j;
									document.getElementById('formOfDosage' + j).name		=	'formOfDosage' + j;
									document.getElementById('monthMedicine' + i).id			=	'monthMedicine' + j;
									document.getElementById('monthMedicine' + j).name		=	'monthMedicine' + j;
									if(epdType=='ipd'){
										document.getElementById('monthMedicine' + j).onclick 	= 	function() { saveUpdateMonthlyMedicine(document.getElementById('hdrugss'+j).value,document.getElementById("patientId").value,document.getElementById('dosagePerid'+j).value,document.getElementById('dsgQtyIP'+j).value,document.getElementById('dosages'+j).value,document.getElementById('duration'+j).value,document.getElementById('durationUom'+j).value,document.getElementById('medInsts'+j).value)};
									}else{
										document.getElementById('monthMedicine' + j).onclick 	= 	function() { saveUpdateMonthlyMedicine(document.getElementById('hdrugss'+j).value,document.getElementById("patientId").value,document.getElementById('dosagePerid'+j).value,document.getElementById('dsgQty'+j).value,document.getElementById('dosages'+j).value,document.getElementById('duration'+j).value,document.getElementById('durationUom'+j).value,document.getElementById('medInsts'+j).value)};
									}
									
									document.getElementById('isMontlyMedicine' + i).id			=	'isMontlyMedicine' + j;
									document.getElementById('isMontlyMedicine' + j).name		=	'isMontlyMedicine' + j;
									document.getElementById('DrugsDel' + i).id			=	'DrugsDel' + j;
									document.getElementById('DrugsDel' + j).name		=	'DrugsDel' + j;
									document.getElementById('DrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTable(j)};
								}(i));	
							}
							document.getElementById('drugstablelength').value			=	length-1;
							if(document.getElementById('drugstablelength').value == 0) {
								document.getElementById("tblDrugs").deleteRow(0);
							}										
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('drugstablelength').value != 0){
							document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
						}
					}
				});
			}
			
	//Delete from consumable Drugs Table
		function deleteRecordFromDrugsTable1(index) {
			document.getElementById('cDrugsDel' + index).onclick			=	"";
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Remove?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('cDrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable1(index)};
						},
						Yes: function () {
							var length  	= 	document.getElementById('drugstablelength1').value;
							document.getElementById("tblDrugs1").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('cdrugsSno' + i).id			=	'cdrugsSno' + j;
									document.getElementById('cdrugsSno' + j).name		=	'cdrugsSno' + j;
									document.getElementById('cdrugsSno' + j).innerHTML	=	j;
									document.getElementById('cpredescription' + i).id	=	'cpredescription' + j;
									document.getElementById('cpredescription' + j).name	=	'cpredescription' + j;
									document.getElementById('chDeptId'+i).id				=	'chDeptId' + j;
									document.getElementById('chDeptId'+j).name			=	'chDeptId' + j;
									document.getElementById('chSerGrpId'+i).id				=	'chSerGrpId' + j;
									document.getElementById('chSerGrpId'+j).name			=	'chSerGrpId' + j;
									document.getElementById('chdrugss'+i).id				=	'chdrugss' + j;
									document.getElementById('chdrugss'+j).name			=	'chdrugss' + j;
									document.getElementById('cdrugss'+i).id				=	'cdrugss' + j;
									document.getElementById('cdrugss'+j).name			=	'cdrugss' + j;
									document.getElementById('cdosageQty' + i).id			=	'cdosageQty' + j;
									document.getElementById('cdosageQty' + j).name		=	'cdosageQty' + j;
									document.getElementById('cDrugsDel' + i).id			=	'cDrugsDel' + j;
									document.getElementById('cDrugsDel' + j).name		=	'cDrugsDel' + j;
									document.getElementById('cDrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTable1(j)};
								}(i));	
							}
							document.getElementById('drugstablelength1').value			=	length-1;
							if(document.getElementById('drugstablelength1').value == 0) {
								document.getElementById("tblDrugs1").deleteRow(0);
							}										
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('drugstablelength1').value != 0){
							document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable1(index)};
						}
					}
				});
			}
	
	function getActiveProblems(){
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getActiveProblems&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
			dataType:"json",
			success: function(data){
				$("#activeProblemsTbl").find("tr:gt(0)").remove();
				if(data.Diagnosis.length){
					document.getElementById('activeProblemsTblLength').value = data.Diagnosis.length;
					$.each(data.Diagnosis, function(i,data){
						//addRowToMedAdmRecTable(data);
						var mlastRow=document.getElementById('activeProblemsTbl').rows.length-1;
						var tbl = document.getElementById('activeProblemsTbl');
						var lastRow = tbl.rows.length;
						var iteration = lastRow;
						var row = tbl.insertRow(lastRow);
						
						/*var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('');
						cell0.appendChild(textNode);
						
						var cell11 = row.insertCell(1);
						var textNode = document.createTextNode('');
						cell11.appendChild(textNode);*/
						
						var cell2 = row.insertCell(0);
						var el9 = document.createElement('img');
						el9.src="images/Problems.gif";
						el9.class="gridData"
						var textNode = document.createTextNode(data.id);
						cell2.appendChild(el9);
						cell2.appendChild(textNode);
						
						//hidden variable
						var el0h = document.createElement('input');
						el0h.type = 'hidden';
						el0h.name = 'activeId' + iteration;
						el0h.id = 'activeId' + iteration;
						el0h.setAttribute('value',data.id);
						cell2.appendChild(el0h);
						
						var cell3 = row.insertCell(1);
						cell3.id = "activeDesc"+iteration;
						var textNode = document.createTextNode(data.description);
						cell3.appendChild(textNode);
						
						var cell4 = row.insertCell(2);
						cell4.id = "activeFreq"+iteration;
						var textNode = document.createTextNode('Frequency');
						
					});
				}
			}
		});
	}
	
	function getCurrentMedication(){
		
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getCurrentMedication&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&episodeType="+document.getElementById('episodeType').value,
			dataType:"json",
			success: function(data){
				$('#currentMedicationTbl').empty()
				if(data.Medication.length){
					document.getElementById('currentMedicationTblLength').value=data.Medication.length;
					$.each(data.Medication, function(i,data){
						//addRowToMedAdmRecTable(data);
						var mlastRow=document.getElementById('currentMedicationTbl').rows.length-1;
						var tbl = document.getElementById('currentMedicationTbl');
						var lastRow = tbl.rows.length;
						var iteration = lastRow;
						var row = tbl.insertRow(lastRow);
						
						cell0 = row.insertCell(0);
						cell0.className="drugsClass";
						//var el0=document.createElement("div");
						cell0.id="drugName"+iteration;
						//el0.name="drugName"+iteration;
						var textNode = document.createTextNode(data.drugName);
						//el0.appendChild(textNode);
						cell0.appendChild(textNode);
						
						var cell01 = row.insertCell(1);
						cell01.className="drugsDoseClass";
						cell01.setAttribute('width','14%');
						cell01.id="dsgQty"+iteration;
						var textNode = document.createTextNode(data.dosageQuant+" Dose(s) ");
						cell01.appendChild(textNode);
						
						var cell02 = row.insertCell(2);
						cell02.className="drugsDurationClass";
						cell02.setAttribute('width','30%');
						cell02.id="dosage"+iteration;
						var textNode = document.createTextNode(data.dosage+" time(s) * "+data.pharDur+" "+data.durationUOM);
						cell02.appendChild(textNode);
						
						var cell03 = row.insertCell(3);
						cell03.className="drugsDateClass";
						cell03.setAttribute('width','16%');
						cell03.id="dosageDate"+iteration;
						//var textNode = document.createTextNode(data.frmDate+" "+data.toDate); Commented this line for issue fix(by anil)
						var textNode = document.createTextNode(data.frmDate);
						cell03.appendChild(textNode);
						
					});
				}
			}
		});
	}
	//commented by varshini for omega
/*	function getNotes(){
		var epType	=	document.getElementById("episodeType").value;
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var tatId=document.getElementById('tatId').value;
		var length = 0;
		$('#notesTbl').empty();
		function sortByProperty(property) {
			return function (a, b) {
				var valA 		= a[property].split("/");
				var finalValA	=	valA[1]+'/'+valA[0]+'/'+valA[2];
				var valB 		= b[property].split("/");
				var finalValB	=	valB[1]+'/'+valB[0]+'/'+valB[2];
				var sortStatus = 0;
				if (new Date(finalValA).getTime() > new Date(finalValB).getTime()) {
					sortStatus = -1;
				} else if (new Date(finalValA).getTime() < new Date(finalValB).getTime()) {
					sortStatus = 1;
				}
				return sortStatus;
			};
		}
		 ==========For OT Notes============= 
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=searchOTSurgeryDetails&patientId="+patId+"&episodeId="+epdId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					document.getElementById('otNotesTbl').style.display	=	"table";
					$.each(data.Messages, function(i,data){
						var tbl = document.getElementById('notesTbl');
						if(i==0){
							var lastRow = tbl.rows.length;
							var row = tbl.insertRow(lastRow);
							var cell0 = row.insertCell(0);
							var textNode = document.createTextNode('OT Notes');
							cell0.appendChild(textNode);
							cell0.setAttribute('class','COLUMNHEADERCENTER16');
							cell0.setAttribute('colspan',3);
						}
						//Creating name of notes
						var lastRow = tbl.rows.length;
						var row = tbl.insertRow(lastRow);
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode(data.otProc);
						cell0.appendChild(textNode);
						
						var cell1 = row.insertCell(1);
						cell1.setAttribute('colspan',2);
						var a = document.createElement('a');
						var el1 = document.createElement('img');
						el1.src="images/flow_text.gif";
						a.appendChild(el1);
						a.href = "javascript:clinicalOTNotesSFS("+data.otId+");";
						cell1.appendChild(a);
						//addRowToOtNotesTbl(data);
					});
				}
				
				 ==========For Rest of Dynamic Notes============= 
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getNotes&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						//$("#notesTbl").find("tr:gt(0)").remove();
						var clinicalFag	=	0;
						//Start of header
						//Creating name of notes
						var i = 0;
						var s = "";
						var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=checkIsAdmissionNote&episodeId="+document.getElementById('episodeId').value+"&episodeType="+epType,{type: "data", success: function (data){} })
							.done(function(responseText) { 
								var	n = responseText.indexOf("success"); 
								if(n==0){
									//if(responseText == "success") {
										clinicalFag=1;
										length++;
										i++;
										var tbl = document.getElementById('notesTbl');
										var lastRow = tbl.rows.length;
										var row = tbl.insertRow(lastRow);
										var cell0 = row.insertCell(0);
										
										var textNode = document.createTextNode('Clinical Notes');
										cell0.appendChild(textNode);
										cell0.id = "tempType"+i;
										cell0.setAttribute('class','COLUMNHEADERCENTER16');
										cell0.setAttribute('colspan',3);
										
										var str			=	responseText.split("@");
										for(var k =0;k<str.length;k++){
											var tatStr	=	str[k].split("#");
											console.log("=====================:"+tatStr[1]+":====");
											var lastRow = tbl.rows.length;
											var row = tbl.insertRow(lastRow);
											var cell0 = row.insertCell(0);
											
											if(epType=='ipd' || epType=='emg' || epType=='dac' ){
												var textNode = document.createTextNode('Admission Notes');
												cell0.appendChild(textNode);
											}else{
												var textNode = document.createTextNode('OP Consult Notes');
												cell0.appendChild(textNode);
											}
											i++;
											cell0.id = "tempDesc"+i;
											s = i;
											length++;
											var cell1 = row.insertCell(1);
											cell1.id = "icon"+i;
											var a = document.createElement('a');
											var el1 = document.createElement('img');
											el1.src="images/flow_text.gif";
											a.appendChild(el1);
											if(epType=='ipd' || epType=='emg' || epType=='dac' ){
												a.href = "javascript:clinicalNotesSFS('');";
											}else{
											    a.href = "javascript:clinicalNotesSFS(document.getElementById('patientId').value,document.getElementById('episodeId').value,"+tatStr[1]+");";
												
											}
											cell1.appendChild(a);
											
											if(epType=='ipd' || epType=='emg' || epType=='dac' ){
												if(document.getElementById("signOftime")!=null && document.getElementById("signOftime").value !=""){
													var signOfDate	=	document.getElementById("signOftime").value;
													var cell3 = row.insertCell(2);
													var bold = document.createElement("b");
													bold.appendChild(document.createTextNode(signOfDate));
													cell3.id = "tempDate"+i;
													cell3.appendChild(bold);
												}else{
													$.ajax({
														type: "get",
														url: "clinicalRecordAjaxAction.do?dispatch=getSignOffTime&episodeId="+document.getElementById('episodeId').value+"&tatId="+tatId,
														dataType:"json",
														success: function(data){
															if(data.doctorDetails.length){
																$.each(data.doctorDetails, function(i,data){
																	var cell3 = row.insertCell(2);
																	var bold = document.createElement("b");
																	bold.appendChild(document.createTextNode(data.signOffDate));
																	cell3.id = "tempDate"+s;
																	cell3.appendChild(bold);
																	document.getElementById("signOftime").value	=	data.signOffDate;
																	document.getElementById("signOfUser").value	=	data.userName+"-"+data.doctorFullName;
																});
															}	
														}
													});
												}
											}else{
												var cell3 = row.insertCell(2);
												var bold = document.createElement("b");
												bold.appendChild(document.createTextNode(tatStr[2]));
												cell3.id = "tempDate"+s;
												cell3.appendChild(bold);
											}	
										}
									//}
								}
								
								if(data.Notes.length){
									$.each(data.Notes, function(key,val){
										length = length+val["array"].length;
										var tbl = document.getElementById('notesTbl');
										var lastRow = tbl.rows.length;
										if(clinicalFag==0 || val.tempType!="Clinical Notes"){
											length++;
											var row = tbl.insertRow(lastRow);
											var cell0 = row.insertCell(0);
											i++;
											cell0.id = "tempType"+i;
											var textNode = document.createTextNode(val.tempType);
											cell0.appendChild(textNode);
											cell0.setAttribute('class','COLUMNHEADERCENTER16');
											cell0.setAttribute('colspan',3);
										}									
										//Desending rows in array by date wise
										val["array"].sort(sortByProperty('date'));
										$.each(val["array"], function(ke, va){
											var mlastRow=document.getElementById('notesTbl').rows.length-1;
											var tbl = document.getElementById('notesTbl');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											i++;
											var cell0 = row.insertCell(0);
											cell0.id = "tempDesc"+i;
											var textNode = document.createTextNode(va.tempDesc);
											cell0.appendChild(textNode);
											
											var cell1 = row.insertCell(1);
											cell1.id = "icon"+i;
											var a = document.createElement('a');
											var el1 = document.createElement('img');
											el1.src="images/flow_text.gif";
											a.appendChild(el1);
											a.id = va.id;
											if(va.otFlag!="1" && va.tempDesc!="Discharge Note" && va.tempDesc!="OP Follow UP Note" && va.tempDesc!="Meal Plan Note" && va.tempDesc!="Ryles Tube Feed Note" && va.tempDesc!="Physiotherapy Note"){
												a.href = "javascript:openNotesSFS('"+va.id+"','"+va.count+"','"+va.patientId+"','"+va.tempDesc+"',document.getElementById('episodeId').value);";
											}else if(va.tempDesc=="Discharge Note"){
												a.href = "javascript:openDischargeNoteSFS('"+va.id+"');";
											}else if(va.tempDesc=="Meal Plan Note"){
												a.href = "javascript:openMealPlanNoteSFS('"+va.id+"');";
											}else if(va.tempDesc=="Ryles Tube Feed Note"){
												a.href = "javascript:openRylesTubeFeedNoteSFS('"+va.id+"');";
											}else if(va.tempDesc=="Physiotherapy Note"){
												a.href = "javascript:openPhysiotherapyNoteSFS('"+va.id+"');";
											}else if(va.tempDesc=="OP Follow UP Note"){
												a.href = "javascript:openOPFollowUpNoteSFS('"+va.id+"','"+va.tatId+"');";
											}else if(va.tempDesc=="Pre Operative Notes" && va.otFlag=="1"){
												a.href = "javascript:openPreOpNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Post Operative Notes" && va.otFlag=="1"){
												a.href = "javascript:openPostOpNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Operation Notes" && va.otFlag=="1"){
												a.href = "javascript:openSurgeonNotesSFS('"+va.id+"','"+va.generatedBy+"');";
											}else if(va.tempDesc=="Post Anesthesia Notes" && va.otFlag=="1"){
												a.href = "javascript:openPostAnesthesiaNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Pre Anesthesia Notes" && va.otFlag=="1"){
												a.href = "javascript:openPreAnesthesiaNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Intra OP Anesthesia Notes" && va.otFlag=="1"){
												a.href = "javascript:openIntraOpAnesthesiaNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Pre Operative Nurse Notes" && va.otFlag=="1"){
												a.href = "javascript:openPreOPNurseNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Post Operative Nurse Notes" && va.otFlag=="1"){
												a.href = "javascript:openPostOPNurseNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Intra Operative Nurse Notes" && va.otFlag=="1"){
												a.href = "javascript:openIntraOpNurseNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Surgical Safety CheckList" && va.otFlag=="1"){
												a.href = "javascript:openSurgerySafetyNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Post OP CheckList" && va.otFlag=="1"){
												a.href = "javascript:openPostOPCheckListNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Aldrete Score" && va.otFlag=="1"){
												a.href = "javascript:openAldreteScoreNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Pre OP CheckList" && va.otFlag=="1"){
												a.href = "javascript:openPreOPCheckListSFS('"+va.id+"');";
											}else if(va.tempDesc=="Swab Count Form" && va.otFlag=="1"){
												a.href = "javascript:openSwabCountFormSFS('"+va.id+"');";
											}
											cell1.appendChild(a);
											
											var cell2 = row.insertCell(2);
											var bold = document.createElement("b");
											bold.appendChild(document.createTextNode(va.date));
											cell2.id="tempDate"+i;
											cell2.appendChild(bold);
											
											
										});
									});
								}
								document.getElementById('notesTblLength').value = length;
							});
					}
				});
			}
		});
		
	}
	*/
	//added by varshini for omega
	function getServiceNotes(){
		var epType	=	document.getElementById("episodeType").value;
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var tatId=document.getElementById('tatId').value;
		var length = 0;
		$('#serviceNotesTbl').empty();
		function sortByProperty(property) {
			return function (a, b) {
				var valA 		= a[property].split("/");
				var finalValA	=	valA[1]+'/'+valA[0]+'/'+valA[2];
				var valB 		= b[property].split("/");
				var finalValB	=	valB[1]+'/'+valB[0]+'/'+valB[2];
				var sortStatus = 0;
				if (new Date(finalValA).getTime() > new Date(finalValB).getTime()) {
					sortStatus = -1;
				} else if (new Date(finalValA).getTime() < new Date(finalValB).getTime()) {
					sortStatus = 1;
				}
				return sortStatus;
			};
		}
			/*	 ==========For Rest of Dynamic Notes============= */
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getServiceNotes&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						var i = 0;
						var s = "";
						if(data.Notes.length){
									$.each(data.Notes, function(key,val){
										length = length+val["array"].length;
										var tbl = document.getElementById('serviceNotesTbl');
										var lastRow = tbl.rows.length;
																	
										//Desending rows in array by date wise
										val["array"].sort(sortByProperty('date'));
										$.each(val["array"], function(ke, va){
											var mlastRow=document.getElementById('serviceNotesTbl').rows.length-1;
											var tbl = document.getElementById('serviceNotesTbl');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											i++;
											var cell0 = row.insertCell(0);
											cell0.id = "servTempDesc"+i;
											var textNode = document.createTextNode(va.tempDesc);
											cell0.appendChild(textNode);
											
											var cell1 = row.insertCell(1);
											cell1.id = "servTempIcon"+i;
											var a = document.createElement('a');
											var el1 = document.createElement('img');
											el1.src="images/flow_text.gif";
											a.appendChild(el1);
											a.id = va.id;
											if(va.otFlag!="1" && va.tempDesc!="Meal Plan Note" && va.tempDesc!="Ryles Tube Feed Note" && va.tempDesc!="Physiotherapy Note"){
												a.href = "javascript:openNotesSFS('"+va.id+"','"+va.count+"','"+va.patientId+"','"+va.tempDesc+"',document.getElementById('episodeId').value);";
											}else if(va.tempDesc=="Meal Plan Note"){
												a.href = "javascript:openMealPlanNoteSFS('"+va.id+"');";
											}else if(va.tempDesc=="Ryles Tube Feed Note"){
												a.href = "javascript:openRylesTubeFeedNoteSFS('"+va.id+"');";
											}else if(va.tempDesc=="Physiotherapy Note"){
												a.href = "javascript:openPhysiotherapyNoteSFS('"+va.id+"');";
											}
											cell1.appendChild(a);
											
											var cell2 = row.insertCell(2);
											var bold = document.createElement("b");
											bold.appendChild(document.createTextNode(va.date));
											cell2.id="servTempDate"+i;
											cell2.appendChild(bold);
										});
									});
								}
								document.getElementById('servicenotesTblLength').value = length;
					}
				});
		
	}
	//modified by anilkumar for image
	function getOutSideReports() {
	    var patientId = encodeURIComponent($('#patientId').val());
	    var episodeId = encodeURIComponent($('#episodeId').val());
		$.post(
	        "clinicalRecordAjaxAction.do?dispatch=getTheImagedataToFrontend",
	        { patientId: patientId, episodeId: episodeId },
	        function (response) {
	            var responseData;
	            if (typeof response === 'string') {
	                try {
	                    responseData = JSON.parse(response);
	                } catch (e) {
	                    console.error("Error parsing JSON response:", e);
	                    return;
	                }
	            } else {
	                responseData = response;
	            }
	                
	            if (responseData.imageFetch && responseData.imageFetch.length > 0) {
	                var specialtyGroups = {};
					responseData.imageFetch.forEach(item => {
	                    let patientId1 = item.PatientId;
	                    let episodeId2 = item.EpisodeID;
	                    let imageName = item.ClinicalImages;
	                    let departmentID = item.departmentID;
	                    let generatedDate = item.generatedDate;
	                    let JbossIP= item.JbossIP;
	                    let spacilityFromDb = '';
	                     if (departmentID == 1104) {
	                        spacilityFromDb = 'Cardiology';
	                    } else if (departmentID == 1561) {
	                        spacilityFromDb = 'Others';
	                    } else if(departmentID==1046){
							spacilityFromDb ='LABORATORY';
						}else if(departmentID=1088){
							spacilityFromDb='RADIOLOGY';
						}

	                    // Log the fetched data
	                    console.log("PatientId:", patientId1);
	                    console.log("EpisodeID:", episodeId2);
	                    console.log("Clinical Image Name:", imageName);
	                    console.log("Department ID:", departmentID);
	                    console.log("Department ID:", JbossIP);
	                    // Step 2: Prepare data for display
	                    var filePath = 'https://' + JbossIP + '/PatientClinicalImages/' + encodeURIComponent(imageName);
	                    // Create an object for the fetched image
	                    let report = {
	                        specility: spacilityFromDb,
	                        imageDesc: imageName,
	                        filePath: filePath,
	                        imageDate: generatedDate // Adjust date if dynamic date needed
	                    };

	                    // Group images by specialty
	                    if (!specialtyGroups[spacilityFromDb]) {
	                        specialtyGroups[spacilityFromDb] = [];
	                    }
	                    specialtyGroups[spacilityFromDb].push(report);
	                });

	                // Clear previous data in the table
	                $("#outsideReportTbl").empty();

	                // Step 3: Iterate over the grouped specialties and create rows
	                $.each(specialtyGroups, function (specility, reports) {
	                    // Add specialty header
	                    var headerRow = "<tr class='specility-header' style='font-size: 15px; text-align: auto;'><th colspan='2'>" + specility + "</th></tr>";
	                    $("#outsideReportTbl").append(headerRow);

	                    // Add each report in the group
	                    $.each(reports, function (i, report) {
	                        var fileExt = report.imageDesc.split(".").pop().toLowerCase(); // Get the file extension
	                        var rowContent = "<tr class='gallery'>" +
	                            "<td width='10%'></td>" +
	                            "<td width='20%'>" + report.imageDesc + "</td>" +
	                            "<td width='50%' class='uploaddisp2'>";

	                        // Check file extension and set the correct path
	                        if (fileExt === "pdf") {
	                            // Display PDF with a thumbnail icon
	                            rowContent += "<div class='dynDiv' style='height: auto; overflow: unset;'>" +
	                                "<a class='thumbnail fancybox' rel='ligthbox' data-fancybox-type='iframe' href='" + report.filePath + "'>" +
	                                "<img class='img-responsive' alt='PDF Icon' src='images/pdf-Icon.png'>" +
	                                "</a>" +
	                                "</div>";
	                        } else {
	                            // Display actual image
	                            rowContent += "<div class='dynDiv' style='height: auto; overflow: unset;'>" +
	                                "<a class='thumbnail fancybox' rel='ligthbox' href='" + report.filePath + "'>" +
	                                "<img class='img-responsive' alt='" + report.imageDesc + "' src='" + report.filePath + "'>" +
	                                "</a>" +
	                                "</div>";
	                        }

	                        rowContent += "</td>" +
	                            "<td width='20%'>" + report.imageDate + "</td>" +
	                            "</tr>";
	                        $("#outsideReportTbl").append(rowContent);
	                    });
	                });

	                // Add click event to dynamically loaded .thumbnail elements for styling
	                $(document).on('click', '.thumbnail', function (e) {
	                    e.preventDefault();
	                    // Apply styling when the thumbnail is clicked
	                    $(this).css({
	                        'padding': '15px',
	                        'width': 'auto',
	                        'height': 'auto'
	                    });
	                });

	            } else {
	                console.error("No data found");
	            }
	        },
	        "json" // Tell jQuery to expect JSON
	    ).fail(function (jqXHR, textStatus, errorThrown) {
	        console.error("Request failed: " + textStatus + ", " + errorThrown);
	    });
	}

	function getNursingNotes1(){
		var epType	=	document.getElementById("episodeType").value;
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var tatId=document.getElementById('tatId').value;
		var length = 0;
		$('#nursingNoteOneTbl').empty();
		function sortByProperty(property) {
			return function (a, b) {
				var valA 		= a[property].split("/");
				var finalValA	=	valA[1]+'/'+valA[0]+'/'+valA[2];
				var valB 		= b[property].split("/");
				var finalValB	=	valB[1]+'/'+valB[0]+'/'+valB[2];
				var sortStatus = 0;
				if (new Date(finalValA).getTime() > new Date(finalValB).getTime()) {
					sortStatus = -1;
				} else if (new Date(finalValA).getTime() < new Date(finalValB).getTime()) {
					sortStatus = 1;
				}
				return sortStatus;
			};
		}
			/* ==========For Rest of Dynamic Notes============= */
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getNursingNotes1&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						var i = 0;
						var s = "";
						if(data.Notes.length){
									$.each(data.Notes, function(key,val){
										length = length+val["array"].length;
										var tbl = document.getElementById('nursingNoteOneTbl');
										var lastRow = tbl.rows.length;
																			
										//Desending rows in array by date wise
										val["array"].sort(sortByProperty('date'));
										$.each(val["array"], function(ke, va){
											var mlastRow=document.getElementById('nursingNoteOneTbl').rows.length-1;
											var tbl = document.getElementById('nursingNoteOneTbl');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											i++;
											var cell0 = row.insertCell(0);
											cell0.id = "nursingOneTempDesc"+i;
											var textNode = document.createTextNode(va.tempDesc);
											cell0.appendChild(textNode);
											
											var cell1 = row.insertCell(1);
											cell1.id = "nursingOneIcon"+i;
											var a = document.createElement('a');
											var el1 = document.createElement('img');
											el1.src="images/flow_text.gif";
											a.appendChild(el1);
											a.id = va.id;
											if(va.otFlag!="1"){
											   //alert("epsidoe"+document.getElementById('episodeId').value);
												a.href = "javascript:openNotesSFS('"+va.id+"','"+va.count+"','"+va.patientId+"','"+va.tempDesc+"',document.getElementById('episodeId').value);";
											}else if(va.tempDesc=="Pre Operative Nurse Notes" && va.otFlag=="1"){
												a.href = "javascript:openPreOPNurseNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Post Operative Nurse Notes" && va.otFlag=="1"){
												a.href = "javascript:openPostOPNurseNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Intra Operative Nurse Notes" && va.otFlag=="1"){
												a.href = "javascript:openIntraOpNurseNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Swab Count Form" && va.otFlag=="1"){
												a.href = "javascript:openSwabCountFormSFS('"+va.id+"');";
											}
											cell1.appendChild(a);
											
											var cell2 = row.insertCell(2);
											var bold = document.createElement("b");
											bold.appendChild(document.createTextNode(va.date));
											cell2.id="nursingOneTempDate"+i;
											cell2.appendChild(bold);
											
											
										});
									});
								}
								document.getElementById('nursingNoteOneTblLength').value = length;
							
					}
				});
			
	}
	//added by varshini for omega
	function getNursingNotes2(){
		var epType	=	document.getElementById("episodeType").value;
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var tatId=document.getElementById('tatId').value;
		var length = 0;
		$('#nursingNoteTwoTbl').empty();
		function sortByProperty(property) {
			return function (a, b) {
				var valA 		= a[property].split("/");
				var finalValA	=	valA[1]+'/'+valA[0]+'/'+valA[2];
				var valB 		= b[property].split("/");
				var finalValB	=	valB[1]+'/'+valB[0]+'/'+valB[2];
				var sortStatus = 0;
				if (new Date(finalValA).getTime() > new Date(finalValB).getTime()) {
					sortStatus = -1;
				} else if (new Date(finalValA).getTime() < new Date(finalValB).getTime()) {
					sortStatus = 1;
				}
				return sortStatus;
			};
		}
			/* ==========For Rest of Dynamic Notes============= */
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getNursingNotes2&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						var i = 0;
						var s = "";
						if(data.Notes.length){
									$.each(data.Notes, function(key,val){
										length = length+val["array"].length;
										var tbl = document.getElementById('nursingNoteTwoTbl');
										var lastRow = tbl.rows.length;
																			
										//Desending rows in array by date wise
										val["array"].sort(sortByProperty('date'));
										$.each(val["array"], function(ke, va){
											var mlastRow=document.getElementById('nursingNoteTwoTbl').rows.length-1;
											var tbl = document.getElementById('nursingNoteTwoTbl');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											i++;
											var cell0 = row.insertCell(0);
											cell0.id = "nursingTwoTempDesc"+i;
											var textNode = document.createTextNode(va.tempDesc);
											cell0.appendChild(textNode);
											
											var cell1 = row.insertCell(1);
											cell1.id = "nursingTwoIcon"+i;
											var a = document.createElement('a');
											var el1 = document.createElement('img');
											el1.src="images/flow_text.gif";
											a.appendChild(el1);
											a.id = va.id;
											if(va.otFlag!="1"){
												a.href = "javascript:openNotesSFS('"+va.id+"','"+va.count+"','"+va.patientId+"','"+va.tempDesc+"',document.getElementById('episodeId').value);";
											}else if(va.tempDesc=="Surgical Safety CheckList" && va.otFlag=="1"){
												a.href = "javascript:openSurgerySafetyNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Post OP CheckList" && va.otFlag=="1"){
												a.href = "javascript:openPostOPCheckListNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Aldrete Score" && va.otFlag=="1"){
												a.href = "javascript:openAldreteScoreNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Pre OP CheckList" && va.otFlag=="1"){
												a.href = "javascript:openPreOPCheckListSFS('"+va.id+"');";
											}
											cell1.appendChild(a);
											
											var cell2 = row.insertCell(2);
											var bold = document.createElement("b");
											bold.appendChild(document.createTextNode(va.date));
											cell2.id="nursingTwoTempDate"+i;
											cell2.appendChild(bold);
											
											
										});
									});
								}
								document.getElementById('nursingNoteTwoTblLength').value = length;
							
					}
				});
			
	}
	
	//Added by varshini for omega
	function getNotes(){
		var epType	=	document.getElementById("episodeType").value;
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var tatId=document.getElementById('tatId').value;
		var length = 0;
		$('#notesTbl').empty();
		function sortByProperty(property) {
			return function (a, b) {
				var valA 		= a[property].split("/");
				var finalValA	=	valA[1]+'/'+valA[0]+'/'+valA[2];
				var valB 		= b[property].split("/");
				var finalValB	=	valB[1]+'/'+valB[0]+'/'+valB[2];
				var sortStatus = 0;
				if (new Date(finalValA).getTime() > new Date(finalValB).getTime()) {
					sortStatus = -1;
				} else if (new Date(finalValA).getTime() < new Date(finalValB).getTime()) {
					sortStatus = 1;
				}
				return sortStatus;
			};
		}
	
			/* ==========For Rest of Dynamic Notes============= */
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getNotes&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						//$("#notesTbl").find("tr:gt(0)").remove();
						var clinicalFag	=	0;
						//Start of header
						//Creating name of notes
						var i = 0;
						var s = "";
						var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=checkIsAdmissionNote&episodeId="+document.getElementById('episodeId').value+"&episodeType="+epType,{type: "data", success: function (data){} })
							.done(function(responseText) { 
								var	n = responseText.indexOf("success"); 
								if(n==0){
									//if(responseText == "success") {
										clinicalFag=1;
										length++;
										i++;
										var tbl = document.getElementById('notesTbl');
										var lastRow = tbl.rows.length;
										var row = tbl.insertRow(lastRow);
										var cell0 = row.insertCell(0);
										
										/*var textNode = document.createTextNode('Physician Notes');
										cell0.appendChild(textNode);
										cell0.id = "tempType"+i;
										cell0.setAttribute('class','COLUMNHEADERCENTER16');
										cell0.setAttribute('colspan',3);*/
										
										var str			=	responseText.split("@");
										for(var k =0;k<str.length;k++){
											var tatStr	=	str[k].split("#");
											
											var lastRow = tbl.rows.length;
											var row = tbl.insertRow(lastRow);
											var cell0 = row.insertCell(0);
											
											if(epType=='ipd' || epType=='emg' || epType=='dac' ){
												var textNode = document.createTextNode('Admission Notes');
												cell0.appendChild(textNode);
											}else{
												var textNode = document.createTextNode('OP Consult Notes');
												cell0.appendChild(textNode);
											}
											i++;
											cell0.id = "tempDesc"+i;
											s = i;
											length++;
											var cell1 = row.insertCell(1);
											cell1.id = "icon"+i;
											var a = document.createElement('a');
											var el1 = document.createElement('img');
											el1.src="images/flow_text.gif";
											a.appendChild(el1);
											if(epType=='ipd' || epType=='emg' || epType=='dac' ){
												a.href = "javascript:clinicalNotesSFS('');";
											}else{
												a.href = "javascript:clinicalNotesSFS("+tatStr[1]+");";
											}
											cell1.appendChild(a);
											
											if(epType=='ipd' || epType=='emg' || epType=='dac' ){
												if(document.getElementById("signOftime")!=null && document.getElementById("signOftime").value !=""){
													var signOfDate	=	document.getElementById("signOftime").value;
													var cell3 = row.insertCell(2);
													var bold = document.createElement("b");
													bold.appendChild(document.createTextNode(signOfDate));
													cell3.id = "tempDate"+i;
													cell3.appendChild(bold);
												}else{
													$.ajax({
														type: "get",
														url: "clinicalRecordAjaxAction.do?dispatch=getSignOffTime&episodeId="+document.getElementById('episodeId').value+"&tatId="+tatId,
														dataType:"json",
														success: function(data){
															if(data.doctorDetails.length){
																$.each(data.doctorDetails, function(i,data){
																	var cell3 = row.insertCell(2);
																	var bold = document.createElement("b");
																	bold.appendChild(document.createTextNode(data.signOffDate));
																	cell3.id = "tempDate"+s;
																	cell3.appendChild(bold);
																	document.getElementById("signOftime").value	=	data.signOffDate;
																	document.getElementById("signOfUser").value	=	data.userName+"-"+data.doctorFullName;
																});
															}	
														}
													});
												}
											}else{
												var cell3 = row.insertCell(2);
												var bold = document.createElement("b");
												bold.appendChild(document.createTextNode(tatStr[2]));
												cell3.id = "tempDate"+s;
												cell3.appendChild(bold);
											}	
										}
									//}
								}
								
								if(data.Notes.length){
									$.each(data.Notes, function(key,val){
										length = length+val["array"].length;
										var tbl = document.getElementById('notesTbl');
										var lastRow = tbl.rows.length;
										/*if(clinicalFag==0 || val.tempType!="Physician Notes"){
											length++;
											var row = tbl.insertRow(lastRow);
											var cell0 = row.insertCell(0);
											i++;
											cell0.id = "tempType"+i;
											var textNode = document.createTextNode(val.tempType);
											cell0.appendChild(textNode);
											cell0.setAttribute('class','COLUMNHEADERCENTER16');
											cell0.setAttribute('colspan',3);
										}*/									
										//Desending rows in array by date wise
										val["array"].sort(sortByProperty('date'));
										$.each(val["array"], function(ke, va){
											var mlastRow=document.getElementById('notesTbl').rows.length-1;
											var tbl = document.getElementById('notesTbl');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											i++;
											var cell0 = row.insertCell(0);
											cell0.id = "tempDesc"+i;
											var textNode = document.createTextNode(va.tempDesc);
											cell0.appendChild(textNode);
											
											var cell1 = row.insertCell(1);
											cell1.id = "icon"+i;
											var a = document.createElement('a');
											var el1 = document.createElement('img');
											el1.src="images/flow_text.gif";
											a.appendChild(el1);
											a.id = va.id;   //alert(va.tempDesc);
											if(va.otFlag!="1" && va.tempDesc!="Discharge Note" && va.tempDesc!="OP FollowUP note" && va.tempDesc!="Covid Screen Checklist" && va.tempDesc!="ANC Note"){
												a.href = "javascript:openNotesSFS('"+va.id+"','"+va.count+"','"+va.patientId+"','"+va.tempDesc+"',document.getElementById('episodeId').value);";
											}else if(va.tempDesc=="Discharge Note"){
												a.href = "javascript:openDischargeNoteSFS('"+va.id+"');";
											}else if(va.tempDesc=="OP FollowUP note"){//OP Prescription Note
												a.href = "javascript:openOPFollowUpNoteSFS('"+va.id+"','"+va.tatId+"');";
											}else if(va.tempDesc=="Pre Operative Notes" && va.otFlag=="1"){
												a.href = "javascript:openPreOpNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Post Operative Notes" && va.otFlag=="1"){
												a.href = "javascript:openPostOpNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Operation Notes" && va.otFlag=="1"){
												a.href = "javascript:openSurgeonNotesSFS('"+va.id+"','"+va.generatedBy+"');";
											}else if(va.tempDesc=="Post Anesthesia Notes" && va.otFlag=="1"){
												a.href = "javascript:openPostAnesthesiaNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Pre Anesthesia Notes" && va.otFlag=="1"){
												a.href = "javascript:openPreAnesthesiaNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Intra OP Anesthesia Notes" && va.otFlag=="1"){
												a.href = "javascript:openIntraOpAnesthesiaNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Covid Screen Checklist"){
												a.href = "javascript:openCovidCheckListNote('"+va.id+"','"+va.count+"','"+va.patientId+"','"+va.tempDesc+"');";
											}else if(va.tempDesc=="ANC Note"){
											a.href = "javascript:openAncNote('"+va.id+"','"+va.count+"','"+va.patientId+"','"+va.tempDesc+"');";
											}
											cell1.appendChild(a);
											
											var cell2 = row.insertCell(2);
											var bold = document.createElement("b");
											bold.appendChild(document.createTextNode(va.date));
											cell2.id="tempDate"+i;
											cell2.appendChild(bold);
											
											
										});
									});
								}
								document.getElementById('notesTblLength').value = length;
							});
					}
				});
		
	}
	function getOtProcedureForDashboard() {
		
	}
	
	function clinicalOTNotesSFS(otId){
		var url='otNotesView.jsp?otWorklistId='+otId;
		var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
	}
	
	function getAllergies(){
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getAllergies&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
			dataType:"json",
			success: function(data){
				$("#allergiesTbl").find("tr:gt(0)").remove();
				if(data.Allergies.length){
					document.getElementById('allergiesTblLength').value = data.Allergies.length;
					$.each(data.Allergies, function(i,data){
						if(data.noAllergy==""){
							var mlastRow=document.getElementById('allergiesTbl').rows.length-1;
							var tbl = document.getElementById('allergiesTbl');
							var lastRow = tbl.rows.length;
							var iteration = lastRow;
							var row = tbl.insertRow(lastRow);
							
							var cell0 = row.insertCell(0);
							var textNode = document.createTextNode(data.event);
							cell0.id = 'allergy'+iteration;
							cell0.appendChild(textNode);
							
							var cell11 = row.insertCell(1);
							var textNode = document.createTextNode(data.allergen);
							cell11.id = 'allergen'+iteration;
							cell11.appendChild(textNode);
							
							var cell2 = row.insertCell(2);
							var textNode = document.createTextNode(data.date);
							cell2.id = 'allergyDate'+iteration;
							cell2.appendChild(textNode);
							
							var cell3 = row.insertCell(3);
							var textNode = document.createTextNode(data.status);
							cell3.id = 'allergyStatus'+iteration;
							cell3.appendChild(textNode);
						}else{
							var mlastRow=document.getElementById('allergiesTbl').rows.length-1;
							var tbl = document.getElementById('allergiesTbl');
							var lastRow = tbl.rows.length;
							var iteration = lastRow;
							var row = tbl.insertRow(lastRow);
							
							var cell0 = row.insertCell(0);
							var textNode = document.createTextNode("No Known Allergy");
							cell0.appendChild(textNode);
						}
						
					});
				}
			}
		});
	}
	
	function getPendingOrders(){
		var length = 0;
		var j = 1;
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getPendingOrders&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
			dataType:"json",
			success: function(data){
				//$("#pendingOrdersTbl").find("tr:gt(0)").remove();
				$('#pendingOrdersTbl').empty();
				if(data.PendingOrders.length){
					$.each(data.PendingOrders, function(key,val){
						length++;
						var tbl = document.getElementById('pendingOrdersTbl');
						var lastRow = tbl.rows.length;
						var row = tbl.insertRow(lastRow);
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode(val.servGroupName);
						cell0.appendChild(textNode);
						cell0.id="grpName"+j;
						j++;
						cell0.setAttribute('class','COLUMNHEADERCENTER4');
						cell0.setAttribute('colspan',2);
						length = length+val["servArray"].length;
						$.each(val["servArray"], function(ke, va){
							var mlastRow=document.getElementById('pendingOrdersTbl').rows.length-1;
							var tbl = document.getElementById('pendingOrdersTbl');
							var lastRow = tbl.rows.length;
							var iteration = lastRow;
							var row = tbl.insertRow(lastRow);
							
							var cell0 = row.insertCell(0);
							var textNode = document.createTextNode(va.serviceName);
							cell0.id = "servName"+j;
							cell0.appendChild(textNode);
							
							var cell1 = row.insertCell(1);
							var bold = document.createElement("b");
							bold.appendChild(document.createTextNode(va.orderDate));
							cell1.id = "servDate"+j;
							cell1.appendChild(bold);
							
							var cell2 = row.insertCell(2);
							var textNode = document.createTextNode(va.icon);
							cell2.appendChild(textNode);
							j++;
						});
					});
					document.getElementById('pendingOrdersTblLength').value = length;
				}
			}
		});
	}
	function getProcedureDetails(){
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getProcedureData&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&episodeType="+document.getElementById('episodeType').value,
			dataType:"json",
			success: function(data){
				$('#currentProcedureTbl').empty();
				document.getElementById('currentProcedureTblLength').value = data.Procedure.length;
				if(data.Procedure.length){
					$.each(data.Procedure, function(i,data){
						var mlastRow=document.getElementById('currentProcedureTbl').rows.length-1;
						var tbl = document.getElementById('currentProcedureTbl');
						var lastRow = tbl.rows.length;
						var iteration = lastRow;
						var row = tbl.insertRow(lastRow);
						
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode(data.procDesc);
						cell0.id = "procDesc"+iteration;
						cell0.appendChild(textNode);
						
						var cell1 = row.insertCell(1);
						var textNode = document.createTextNode(data.orderBy);
						cell1.id = "orderBy"+iteration;
						cell1.appendChild(textNode);
						
						var cell2 = row.insertCell(2);
						var textNode = document.createTextNode(data.orderDate);
						cell2.id = "orderDate"+iteration;
						cell2.appendChild(textNode);
					});
				}
			}
		});
	}
	
	function getPreviousEncountersDetails(){
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getPreviousEncounters&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&episodeType="+document.getElementById('episodeType').value,
			dataType:"json",
			success: function(data){
				$('#prevEncountersTbl').empty();
				if(data.Epsiode.length){
					document.getElementById('prevEncountersTblLength').value = data.Epsiode.length;
					$.each(data.Epsiode, function(i,data){
						var mlastRow=document.getElementById('prevEncountersTbl').rows.length-1;
						var tbl = document.getElementById('prevEncountersTbl');
						var lastRow = tbl.rows.length;
						var iteration = lastRow;
						var row = tbl.insertRow(lastRow);
						
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode(data.episodeDate);
						cell0.id = "episodeDate"+iteration;
						cell0.appendChild(textNode);
						
						var cell1 = row.insertCell(1);
						var textNode = document.createTextNode(data.orderBy);
						var el0h = document.createElement('input');
						el0h.type="hidden";
						el0h.id="prevEpisodeType"+ iteration;
						el0h.name="prevEpisodeType"+ iteration;
						el0h.value=data.episodeType;
						cell1.appendChild(el0h);
						var el1h = document.createElement('input');
						el1h.type="hidden";
						el1h.id="epiOrderBy"+ iteration;
						el1h.value=data.orderBy;
						cell1.appendChild(el1h);
						cell1.appendChild(textNode);
						
						var cell2 = row.insertCell(2);
						var el2	= document.createElement('a');
						el2.href = "#";
						el2.onclick	=	function(){openEncounterDetails(data.episodeId,data.episodeType,data.orderBy)};
						var textNode = document.createTextNode(data.episodeId);
						el2.appendChild(textNode);
						cell2.appendChild(el2);
						var el2h = document.createElement('input');
						el2h.type="hidden";
						el2h.id="prevEncounterId"+iteration;
						el2h.value=data.episodeId;
						cell2.appendChild(el2h);
						
					});
				}
			}
		});
	}
	
	function openEncounterDetails(epID,epType,docName){
		var pid				= 	document.getElementById("patientId").value;
		var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+pid+'&episodeId='+epID+'&encounterStatus=close';
		var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1080; dialogHeight:680; dialogLeft:30px;dialogRight:30px; dialogTop:35px;');
	}
	function getReferralData(){
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getReferralData&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
			dataType:"json",
			success: function(data){
				$("#referralDataTbl").find("tr:gt(0)").remove();
				if(data.Referral.length){
					document.getElementById('referralDataTblLength').value = data.Referral.length;
					$.each(data.Referral, function(i,data){
						var mlastRow=document.getElementById('referralDataTbl').rows.length-1;
						var tbl = document.getElementById('referralDataTbl');
						var lastRow = tbl.rows.length;
						var iteration = lastRow;
						var row = tbl.insertRow(lastRow);
						
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode(data.fromRefer);
						cell0.id = "fromRefer"+iteration;
						cell0.appendChild(textNode);
						
						var cell11 = row.insertCell(1);
						var textNode = document.createTextNode(data.toRefer);
						cell11.id = "toRefer"+iteration;
						cell11.appendChild(textNode);
						
						var cell2 = row.insertCell(2);
						var textNode = document.createTextNode(data.referDate);
						cell2.id = "referDate"+iteration;
						cell2.appendChild(textNode);
					});
				}
			}
		});
	}
	
	function addRowToMedAdmRecTable(data) {
		var mlastRow=document.getElementById('tblMedAdmRec').rows.length-1;
		var tbl = document.getElementById('tblMedAdmRec');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder');
		var flag="flase";
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('S.No.');
			cell0.appendChild(textNode);
			var cell11 = row.insertCell(1);
			var textNode = document.createTextNode('Drug Name');
			cell11.appendChild(textNode);
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode('Start Date');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(3);
			var textNode = document.createTextNode('Days');
			cell3.appendChild(textNode);
			var cell4 = row.insertCell(4);
			var textNode = document.createTextNode('Duration');
			cell4.appendChild(textNode);
			var cell5 = row.insertCell(5);
			var textNode = document.createTextNode('Dosage Quantity');												
			cell5.appendChild(textNode);
			var cell10 = row.insertCell(6);
			var textNode = document.createTextNode('Frequency');
			cell10.appendChild(textNode);
			var cell6 = row.insertCell(7);
			var textNode = document.createTextNode('Dilution');
			cell6.appendChild(textNode);
			var cell7 = row.insertCell(8);
			var textNode = document.createTextNode('Route');
			cell7.appendChild(textNode);
			var cell9 = row.insertCell(9);
			var textNode = document.createTextNode('Time Slot');
			cell9.appendChild(textNode);
			var cell11 = row.insertCell(10);
			var textNode = document.createTextNode('Total Qty');
			cell11.appendChild(textNode);
			var cell12 = row.insertCell(11);
			var textNode = document.createTextNode('Issue Qty');
			cell12.appendChild(textNode);
			var cell13 = row.insertCell(12);
			var textNode = document.createTextNode('Drug Actions');
			cell13.appendChild(textNode);
			var cell14 = row.insertCell(13);
			var textNode = document.createTextNode('Verified By');
			cell14.appendChild(textNode);
			var cell15 = row.insertCell(14);
			var textNode = document.createTextNode('Ordered By');
			cell15.appendChild(textNode);
			var cell16 = row.insertCell(15);
			var textNode = document.createTextNode('Time ');
			cell16.appendChild(textNode);
			var cell17 = row.insertCell(16);
			var textNode = document.createTextNode('Remarks');
			cell17.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('medAdmRectablelength').value=iteration;
		if(mlastRow>=0) {
			
			if(data.marStatus == 'withhold'){
				$(row).addClass('withHoldCss');
			}else if(data.marStatus == 'stop'){
				$(row).addClass('stop');
			}else if(data.marStatus == 'deactivate'){
				$(row).addClass('deactivateCss');
			}else if(data.hishRisk != '0'){
				$(row).addClass('highRisk');
			}else if(data.narcotic != '1'){
				$(row).addClass('narcoticCss');
			}	
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id='medDrugsSno'+iteration;
			el0.name='medDrugsSno'+iteration;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.id='medDrugName'+iteration;
			el1.name='medDrugName'+iteration;
			var textNode = document.createTextNode(data.drugName);
			el1.appendChild(textNode);
			var ell1=document.createElement('input');
			ell1.type='hidden';
			ell1.id='medDrugId'+iteration;
			ell1.name='medDrugId'+iteration;
			ell1.value=data.drugId;
			var ell2=document.createElement('input');
			ell2.type='hidden';
			ell2.id='medSerRenId'+iteration;
			ell2.name='medSerRenId'+iteration;
			ell2.value=data.serviceRenderedId;
			cell1.appendChild(ell2);
			cell1.appendChild(ell1);
			cell1.appendChild(el1);
			
			var cell2 = row.insertCell(2);
			var el2=document.createElement("div");
			el2.id='medDrugsStartDate'+iteration;
			el2.name='medDrugsStartDate'+iteration;
			var textNode = document.createTextNode(data.startDate);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell3 = row.insertCell(3);
			var el3=document.createElement("div");
			el3.id='medNoOfDay'+iteration;
			el3.name='medNoOfDay'+iteration;
			var textNode = document.createTextNode(data.noOfDays);
			el3.appendChild(textNode);
			cell3.appendChild(el3);
			
			var cell4 = row.insertCell(4);
			var el4=document.createElement("div");
			el4.id='medFrequency'+iteration;
			el4.name='medFrequency'+iteration;
			var textNode = document.createTextNode(data.frequency);
			el4.appendChild(textNode);
			cell4.appendChild(el4);
			
			var cell5 = row.insertCell(5);
			var el5=document.createElement("div");
			el5.id='medDosageQty'+iteration;
			el5.name='medDosageQty'+iteration;
			var textNode = document.createTextNode(data.dosageQty);
			el5.appendChild(textNode);
			cell5.appendChild(el5);
			
			var cell6 = row.insertCell(6);
			var el6=document.createElement("div");
			el6.id='medDosage'+iteration;
			el6.name='medDosage'+iteration;
			var textNode = document.createTextNode(data.dosage);
			el6.appendChild(textNode);
			cell6.appendChild(el6);
			
			var cell7 = row.insertCell(7);
			var el7=document.createElement("input");
			el7.type='text';
			el7.id='medDilute'+iteration;
			el7.name='medDilute'+iteration;
			cell7.appendChild(el7);
			
			var cell8 = row.insertCell(8);
			var el8=document.createElement("div");
			el8.id='medRoute'+iteration;
			el8.name='medRoute'+iteration;
			var textNode = document.createTextNode(data.route);
			el8.appendChild(textNode);
			cell8.appendChild(el8);
			var actualSlData=data.actualSlots;
			var actTblLen=actualSlData.split('@');
			var slData=data.slotTime;
			//console.log("slData---"+slData);
			var tbLen=slData.split('@');
			//console.log(tbLen.length);
			var cell10 = row.insertCell(9);
			var elt10=document.createElement("input");
			elt10.type="hidden"
			elt10.id="drugTblLen"+iteration;
			elt10.name="drugTblLen"+iteration;
			elt10.value=tbLen.length;
			var el10 = document.createElement("table")
			el10.border=1;
			var tblBody = document.createElement("tbody");
			// cells creation
			for (var j = 0; j < parseInt(tbLen.length); j++) {
				// table row creation
				var row1 = document.createElement("tr");
				for (var i = 0; i <3 ; i++) {
					if(i==0){
						var cell = document.createElement("td");    
						var cellText = document.createTextNode(tbLen[j]); 
						cell.appendChild(cellText);
						row1.appendChild(cell);
					}if(i==1){
						var cell = document.createElement("td"); 
						var ecC=	document.createElement('input');
						ecC.type='checkbox';
						var gtT=''+iteration+j;
						var tval=tbLen[j];
						ecC.onclick=function (){return checkTime(this.value,this.id, tbLen.length, iteration, data.dosageQty, data.frequency)};
						ecC.id='mcheck'+iteration+j;
						ecC.name='mcheck'+iteration+j;
						ecC.value=tbLen[j];
						if(data.marStatus=='stop' || data.marStatus=='withhold' || data.marStatus=='deactivate'){
							ecC.disabled=true;
						}
						if(actTblLen[j]!='' && actTblLen[j]!=undefined){
							ecC.disabled=true;
						}
						cell.appendChild(ecC);
						row1.appendChild(cell);
					}if(i==2){
						var cell = document.createElement("td"); 
						var ecC=	document.createElement('input');
						ecC.type='text';
						ecC.id='mtext'+iteration+j;
						ecC.name='mtext'+iteration+j;
						if(actTblLen[j]!='' && actTblLen[j]!=undefined){
							ecC.value=actTblLen[j];
							ecC.disabled=true;
						}
						
						ecC.size=3;
						cell.appendChild(ecC);
						var ecT=	document.createElement('input');
						ecT.type='hidden';
						ecT.id='mActualtext'+iteration+j;
						ecT.name='mActualtext'+iteration+j;
						ecT.value=tbLen[j];
						cell.appendChild(ecT);
						row1.appendChild(cell);
						
					}
					// create element <td> and text node 
					//Make text node the contents of <td> element
					// put <td> at end of the table row
				}
				//row added to end of table body
				kk('mtext'+iteration+j);
				tblBody.appendChild(row1);
				
			}
			el10.appendChild(tblBody);
			cell10.appendChild(elt10);
			cell10.appendChild(el10);
			
			var cell11 = row.insertCell(10);
			var el11=document.createElement("div");
			el11.id='medTotalQuantity'+iteration;
			el11.name='medTotalQuantity'+iteration;
			var textNode = document.createTextNode(data.totalQuantity);
			el11.appendChild(textNode);
			cell11.appendChild(el11);
			
			var cell12 = row.insertCell(11);
			var el12=document.createElement("input");
			el12.type='text';
			el12.readOnly=	true;
			el12.setAttribute('class','input_field_text');
			el12.id='medIssueQuantity'+iteration;
			el12.name='medIssueQuantity'+iteration;
			
			var cal = 0;
			for (var j = 0; j < parseInt(tbLen.length); j++){
				if(document.getElementById('mtext'+iteration+j).value != null && document.getElementById('mtext'+iteration+j).value != ""){
					cal = cal + 1;
				}
			}
			var noOfDays = data.frequency.substring(0, 1);
			var calculatedMedIssueQuantity = data.dosageQty * cal * noOfDays;
			el12.value=calculatedMedIssueQuantity;
			var textNode = document.createTextNode(data.dosageQty);
			el12.appendChild(textNode);
			cell12.appendChild(el12);
			
			var cell13 = row.insertCell(12);
			var el13 = document.createElement('select');
			el13.name = 'medStatus' + iteration;
			el13.id = 'medStatus' + iteration;
			if(data.marStatus=='stop'){
				el13.disabled=true;
			}
			el13.setAttribute('class','input_field_color');
			var objOption0 = document.createElement('option') ;
			objOption0.text=""; 
			objOption0.value="";
			el13.options.add(objOption0)
			var objOption1 = document.createElement('option') ;
			objOption1.text="Stop";
			objOption1.value="stop";
			el13.options.add(objOption1)
			var objOption2 = document.createElement('option') ;
			objOption2.text="Withhold";
			objOption2.value="withhold";
			el13.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="Continue"; 
			objOption3.value="continue";
			el13.options.add(objOption3)
			/*var objOption3 = document.createElement('option') ;
			objOption3.text="Deactivate"; 
			objOption3.value="deactivate";
			el13.options.add(objOption3)*/
			el13.onchange = function() { enableTimeForRemarks(this.id,this.value,iteration, tbLen.length)  };
			cell13.appendChild(el13);
			
			var cell14 = row.insertCell(13);
			var el14=document.createTextNode(data.verifiedBy);
			el14.type='text';
			el14.id='medVerifiedBy'+iteration;
			el14.name='medVerifiedBy'+iteration;
			console.log("narcotic---"+data.verifiedBy)
			//console.log("highRisk---"+data.hishRisk)
			/*if(data.narcotic ==0 && data.hishRisk==0){
				el14.disabled=true;
			}
			if(data.marStatus=='stop' || data.marStatus=='withhold' || data.marStatus=='deactivate'){
				el14.disabled=true;
			}
			if(data.hishRisk == "X"){
				el14.disabled=false;
			}*/
			el14.readOnly=	true;
			cell14.appendChild(el14);
			var cell15 = row.insertCell(14);
			var textNode=document.createTextNode(data.orderedBy);
			cell15.appendChild(textNode);
			
			var cell16 = row.insertCell(15);
			var el16=document.createElement("input");
			el16.type='text';
			el16.size=3;
			el16.id='medRemarkTiming'+iteration;
			el16.name='medRemarkTiming'+iteration;
			el16.disabled=true;
			cell16.appendChild(el16);
			
			var cell17 = row.insertCell(16);
			var el17=document.createElement("textarea");
			el17.type='text';
			el17.id='medRemarks'+iteration;
			el17.name='medRemarks'+iteration;
			el17.style.width ='178px';
			el17.style.height= '27px';
			el17.style.overflow="auto";
			el17.setAttribute('class','input_field_color');
			el17.cols = 8;
			cell17.appendChild(el17);
			dynamicTime(iteration);
			var staId='medStatus'+iteration;
			if(data.marStatus!='continue'){
				$("select[name='"+staId+"'] option[value='"+data.marStatus+"']").attr("selected", true);
			}else{
				$("select[name='"+staId+"'] option[value='']").attr("selected", true);
			}
		}
	}
	
	//Delete rows from  IP Inst table
	function deleteRecordFromIPInstTable(index) {
		document.getElementById('ipInstDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Remove?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('ipInstDel' + index).onclick			=	function(){deleteRecordFromIPInstTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('ipinsttablelength').value;
						document.getElementById("tblIPInst").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('ipSno' + i).id				=	'ipSno' + j;
								document.getElementById('ipSno' + j).name			=	'ipSno' + j;
								document.getElementById('ipSno' + j).innerHTML 		=	j;
								document.getElementById('hipInstructions'+i).id		=	'hipInstructions' + j;
								document.getElementById('hipInstructions'+j).name	=	'hipInstructions' + j;
								document.getElementById('ipInstructions'+i).id		=	'ipInstructions' + j;
								document.getElementById('ipInstructions'+j).name	=	'ipInstructions' + j;
								//document.getElementById('itemName'+i).id			=	'itemName' + j;
								//document.getElementById('itemName'+j).name			=	'itemName' + j;
								//document.getElementById('itemNamee'+i).id			=	'itemNamee' + j;
								//document.getElementById('itemNamee'+j).name			=	'itemNamee' + j;
								//document.getElementById('itemId'+i).id				=	'itemId' + j;
								//document.getElementById('itemId'+j).name			=	'itemId' + j;
								document.getElementById('genInstructions'+i).id		=	'genInstructions' + j;
								document.getElementById('genInstructions'+j).name	=	'genInstructions' + j;
								document.getElementById('routeOfAdmin'+i).id		=	'routeOfAdmin' + j;
								document.getElementById('routeOfAdmin'+j).name		=	'routeOfAdmin' + j;
								document.getElementById('instDosage'+i).id			=	'instDosage' + j;
								document.getElementById('instDosage' + j).name		=	'instDosage' + j;
								document.getElementById('interval' + i).id			=	'interval' + j;
								document.getElementById('interval' + j).name		=	'interval' + j;
								document.getElementById('ipstartDate' + i).id		=	'ipstartDate' + j;
								document.getElementById('ipstartDate' + j).name		=	'ipstartDate' + j;
								document.getElementById('ipendDate' + i).id			=	'ipendDate' + j;
								document.getElementById('ipendDate' + j).name		=	'ipendDate' + j;
								document.getElementById('ipdescription' + i).id		=	'ipdescription' + j;
								document.getElementById('ipdescription' + j).name	=	'ipdescription' + j;
								document.getElementById('ipInstDel' + i).id			=	'ipInstDel' + j;
								document.getElementById('ipInstDel' + j).name		=	'ipInstDel' + j;
								//document.getElementById('ipuom' + i).id				=	'ipuom' + j;
								//document.getElementById('ipuom' + j).name			=	'uom' + j;
								//document.getElementById('ipstartDate' + j).setAttribute('class','input_field_medium validate[required,custom[custdate],future[now],past[#ipendDate'+j+'],maxSize[10]] text-input datepicker ');
								document.getElementById('ipInstDel' + j).onclick	=	function(){deleteRecordFromIPInstTable(j)};
								ipInstReArangeId(j);
								ipInstDynCalendar(j);
							}(i));
								
						}
						document.getElementById('ipinsttablelength').value			=	length-1;
						if(document.getElementById('ipinsttablelength').value == 0) {
							document.getElementById("tblIPInst").deleteRow(0);
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('ipinsttablelength').value != 0){
						document.getElementById('ipInstDel' + index).onclick			=	function(){deleteRecordFromIPInstTable(index)};
					}
				}
			});
	}
	
	
	function addRowToProvisionalTable(ids,text,desc){
		var flag="false";
		if (document.getElementById('provisionaltablelength').value>=1)	{
			var a=document.getElementById('provisionaltablelength').value;
			var b;
			for(b=1;b<=a;b++) {
				if(ids!=""){
					if( (document.getElementById('hprovisionalDiagnosiss'+b).value) == ids ) {
						//alert('Record Already there, Update that Record');
						flag="true";
					}
				}
			}
		}
		if (flag!="true") {
			var mlastRow=document.getElementById('tblProvisional').rows.length-1;
			var tbl = document.getElementById('tblProvisional');
			var lastRow = tbl.rows.length;
			var iteration = lastRow+1;
			var row = tbl.insertRow(lastRow);
			
			//create a cell for Favourite
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="pdSno"+iteration;
			el0.name="pdSno"+iteration;
			var textNode = document.createTextNode(iteration+")");
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			
			var el01h = document.createElement('input');
			el01h.type = 'hidden';
			el01h.name = 'pdDiagPkId' + iteration;
			el01h.id = 'pdDiagPkId' + iteration;
			el01h.value =	"";
			cell0.appendChild(el01h);
					
			var cell11 = row.insertCell(1);
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'idFavPDICD' + iteration;
			el11h.id = 'idFavPDICD' + iteration;
			cell11.appendChild(el11h);
			var el11 = document.createElement('img');
			el11.name = 'pdICDFav' + iteration;
			el11.id = 'pd'+ids;
			if(ids!='others'){
				$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=checkFavICDCode&icdId="+ids+"&userId="+document.getElementById("favUser").value,
					dataType:"json",
					success: function(data){
						if(data){
							document.getElementById('pd'+ids).src="images/favourite_icon.png";
							document.getElementById('pd'+ids).onclick = function(event){makeUnFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
						}else{
							document.getElementById('pd'+ids).src="images/unfavourite_icon.png";
							document.getElementById('pd'+ids).onclick = function(event){makeFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
						}
					}
				});
			}
			cell11.appendChild(el11);
				
			var cell2 = row.insertCell(2);
			cell2.style.width="21%";
			var el2h = document.createElement('input');
			el2h.type = 'hidden';
			el2h.name = 'hprovisionalDiagnosiss' + iteration;
			el2h.id = 'hprovisionalDiagnosiss' + iteration;
			el2h.value = ids;
			var el2=document.createElement("div");
			el2.id="provisionalDiagnosiss"+iteration;
			el2.name="provisionalDiagnosiss"+iteration;
			var textNode = document.createTextNode(text);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			cell2.appendChild(el2h);
			
			// create a new cell   --3
			var cell3 = row.insertCell(3);
			//var el3 = document.createElement('input');
			var el3 = document.createElement('textarea');
			//el3.type = 'text';
			el3.name = 'pddescriptionn' + iteration;
			el3.id = 'pddescriptionn' + iteration;
			el3.value=desc;
			el3.setAttribute('class','underLineTA');
			cell3.appendChild(el3);
			
			var el3h 	= document.createElement('input');
			el3h.type	= 'hidden';
			el3h.name 	= 'pDiagCapturedFrom' + iteration;
			el3h.id 	= 'pDiagCapturedFrom' + iteration;
			el3h.value	=  'ClinicalDashboard';
			cell3.appendChild(el3h);
			
			// create a new cell for delete
			var cell5 = row.insertCell(4);
			var el5 = document.createElement('img');
			el5.name = 'proDel' + iteration;
			el5.id = 'proDel' + iteration;
			el5.src="images/delete.png";
			el5.onclick = function(){deleteRecordFromProvisionalTable(iteration)};
			cell5.appendChild(el5);
			document.getElementById('provisionaltablelength').value=iteration;
		}
	}
	
	//Delete record from Provisional Table
	function deleteRecordFromProvisionalTable(event) {
		var index= event;
		document.getElementById('proDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Remove?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						document.getElementById('proDel' + index).onclick			=	function(){deleteRecordFromProvisionalTable(index)};
						$(this).dialog("close");
					},
					Yes: function () {
						var tbl 		= 	document.getElementById('tblProvisional');
						var length  	= 	tbl.rows.length;
						if(length>0){
							var cpID		=	document.getElementById('pdDiagPkId'+index).value;
							document.getElementById("tblProvisional").deleteRow(index-1);
							if(cpID!=""){
								$.ajax({
									type: "GET",
									url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatientDiagnosisTbl&column=id&id="+cpID,
									success: function(data){ 
										diagnosisSearch();
									}
								});
							}
							for(var i=parseInt(index)+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('pdSno'+i).id						=	'pdSno' + j;
									document.getElementById('pdSno'+j).name						=	'pdSno' + j;
									document.getElementById('pdDiagPkId'+i).id					=	'pdDiagPkId' + j;
									document.getElementById('pdDiagPkId'+j).name				=	'pdDiagPkId' + j;
									document.getElementById('idFavPDICD'+i).id					=	'idFavPDICD' + j;
									document.getElementById('idFavPDICD'+j).name				=	'idFavPDICD' + j;
									document.getElementsByName('pdICDFav'+i)[0].name			=	'pdICDFav' + j;
									document.getElementById('hprovisionalDiagnosiss'+i).id		=	'hprovisionalDiagnosiss' + j;
									document.getElementById('hprovisionalDiagnosiss'+j).name	=	'hprovisionalDiagnosiss' + j;
									document.getElementById('provisionalDiagnosiss'+i).id		=	'provisionalDiagnosiss' + j;
									document.getElementById('provisionalDiagnosiss'+j).name		=	'provisionalDiagnosiss' + j;
									document.getElementById('pddescriptionn' + i).id			=	'pddescriptionn' + j;
									document.getElementById('pddescriptionn' + j).name			=	'pddescriptionn' + j;
									document.getElementById('proDel'+i).id						=	'proDel'+j;
									document.getElementById('proDel'+j).name					=	'proDel' + j;
									document.getElementById('proDel'+j).onclick					=	function(event){deleteRecordFromProvisionalTable(j)};
								}(i));
							}
							document.getElementById('provisionaltablelength').value				=	length-1;
						}										
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('provisionaltablelength').value != 0){
						document.getElementById('proDel' + index).onclick			=	function(){deleteRecordFromProvisionalTable(index)};
					}
				}
			});
	}
	
	function addRowToFinalTable(ids,text,desc) {
		var flag="false";
		/*if(ids=='others'){
			flag	=	"true";
			return;
		}*/
		if (document.getElementById('finaltablelength').value>=1)	{
			var a=document.getElementById('finaltablelength').value;
			var b;
			for(b=1;b<=a;b++) {
				if(ids!=""){
					if( (document.getElementById('hfinalDiagnosiss'+b).value) == ids ) {
						//alert('Record Already there, Update that Record');
						flag="true";
					}
				}
			}
		}
		if (flag!="true") {
			var mlastRow=document.getElementById('tblFinal').rows.length-1;
			var tbl = document.getElementById('tblFinal');
			var lastRow = tbl.rows.length;
			var iteration = lastRow+1;
			var row = tbl.insertRow(lastRow);
			
			//create a cell for Favourite
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="fdSno"+iteration;
			el0.name="fdSno"+iteration;
			var textNode = document.createTextNode(iteration+")");
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			var el01h = document.createElement('input');
			el01h.type = 'hidden';
			el01h.name = 'fdDiagPkId' + iteration;
			el01h.id = 'fdDiagPkId' + iteration;
			el01h.value =	"";
			cell0.appendChild(el01h);
			
			var cell11 = row.insertCell(1);
			var el11h = document.createElement('input');
			el11h.type = 'hidden';
			el11h.name = 'idFavFDICD' + iteration;
			el11h.id = 'idFavFDICD' + iteration;
			cell11.appendChild(el11h);
			var el11 = document.createElement('img');
			el11.name = 'fdICDFav' + iteration;
			el11.id = 'fd'+ids;
			if(ids!='others'){
				$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=checkFavICDCode&icdId="+ids+"&userId="+document.getElementById("favUser").value,
					dataType:"json",
					success: function(data){
						if(data){
							document.getElementById('fd'+ids).src="images/favourite_icon.png";
							document.getElementById('fd'+ids).onclick = function(event){makeUnFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
						}else{
							document.getElementById('fd'+ids).src="images/unfavourite_icon.png";
							document.getElementById('fd'+ids).onclick = function(event){makeFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
						}
					}
				});
			}
			cell11.appendChild(el11);
			
			var cell2 = row.insertCell(2);
			cell2.style.width="21%";
			var el2h = document.createElement('input');
			el2h.type = 'hidden';
			el2h.name = 'hfinalDiagnosiss' + iteration;
			el2h.id = 'hfinalDiagnosiss' + iteration;
			el2h.value = ids;
			var el2=document.createElement("div");
			el2.id="finalDiagnosiss"+iteration;
			el2.name="finalDiagnosiss"+iteration;
			var textNode = document.createTextNode(text);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			cell2.appendChild(el2h);
			// create a new cell   --3
			var cell3 = row.insertCell(3);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'fddescriptionn' + iteration;
			el3.id = 'fddescriptionn' + iteration;
			el3.value=desc;
			el3.setAttribute('class','underLineTA');
			cell3.appendChild(el3);
			var el3h 	= document.createElement('input');
			el3h.type	= 'hidden';
			el3h.name 	= 'fDiagCapturedFrom' + iteration;
			el3h.id 	= 'fDiagCapturedFrom' + iteration;
			el3h.value	=  'ClinicalDashboard';
			cell3.appendChild(el3h);
			// create a new cell for delete
			var cell5 = row.insertCell(4);
			var el5 = document.createElement('img');
			el5.name = 'finDel' + iteration;
			el5.id = 'finDel' + iteration;
			el5.src="images/delete.png";
			el5.onclick = function(){deleteRecordFromFinalTable(iteration)};
			cell5.appendChild(el5);
			
			document.getElementById('finaltablelength').value=iteration;
		}
	}
	
	//Delete record from Final Table
	function deleteRecordFromFinalTable(event) {
		var index= event;
		document.getElementById('finDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Remove?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						document.getElementById('finDel' + index).onclick			=	function(){deleteRecordFromFinalTable(index)};
						$(this).dialog("close");
					},
					Yes: function () {
						var tbl 		= 	document.getElementById('tblFinal');
						var length  	= 	tbl.rows.length;
						if(length>0){
							var cpID		=	document.getElementById('fdDiagPkId'+index).value;
							document.getElementById("tblFinal").deleteRow(index-1);
							if(cpID!=""){
								$.ajax({
									type: "GET",
									url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatientDiagnosisTbl&column=id&id="+cpID,
									success: function(data){ 
										diagnosisSearch();
									}
								});
							}
							for(var i=parseInt(index)+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('fdSno'+i).id						=	'fdSno' + j;
									document.getElementById('fdSno'+j).name						=	'fdSno' + j;
									document.getElementById('fdDiagPkId'+i).id					=	'fdDiagPkId' + j;
									document.getElementById('fdDiagPkId'+j).name				=	'fdDiagPkId' + j;
									document.getElementById('idFavFDICD'+i).id					=	'idFavFDICD' + j;
									document.getElementById('idFavFDICD'+j).name				=	'idFavFDICD' + j;
									document.getElementsByName('fdICDFav'+i)[0].name			=	'fdICDFav' + j;
									document.getElementById('hfinalDiagnosiss'+i).id			=	'hfinalDiagnosiss' + j;
									document.getElementById('hfinalDiagnosiss'+j).name			=	'hfinalDiagnosiss' + j;
									document.getElementById('finalDiagnosiss'+i).id				=	'finalDiagnosiss' + j;
									document.getElementById('finalDiagnosiss'+j).name			=	'finalDiagnosiss' + j;
									document.getElementById('fddescriptionn' + i).id			=	'fddescriptionn' + j;
									document.getElementById('fddescriptionn' + j).name			=	'fddescriptionn' + j;
									document.getElementById('finDel'+i).id						=	'finDel'+j;
									document.getElementById('finDel'+j).name					=	'finDel' + j;
									document.getElementById('finDel'+j).onclick					=	function(event){deleteRecordFromFinalTable(j)};
								}(i));
							}
							document.getElementById('finaltablelength').value				=	length-1;
						}										
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('finaltablelength').value != 0){
						document.getElementById('finDel' + index).onclick			=	function(){deleteRecordFromFinalTable(index)};
					}
				}
			});
	}
	
	function addRowToProcedureTable(val) {
		var flag="false";
		if(val!="1" && document.getElementById('procedure').value == "" && document.getElementById('procedureTextDesc').value == ""){
			alert("Select Procedure");
			flag = "true";
		}
		if (val!="1" && document.getElementById('proceduretablelength').value>=1) {
			var a=document.getElementById('proceduretablelength').value;
			var b;
			for(b=1;b<=a;b++) {
				if(document.getElementById('procedureId').value!=""){
					if( (document.getElementById('cpProcedure'+b).value) == (document.getElementById('procedureId').value) ) {
						alert('Record Already there, Update that Record');
						flag="true";
					}
				}
			}
		}
		if (flag!="true") {
			var mlastRow=document.getElementById('tblProcedure').rows.length-1;
			var aRow1 = document.getElementById('txtRow1'+mlastRow);
			var tbl = document.getElementById('tblProcedure');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder');
			var flag="flase";
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				cell0.style.width="1%";
				var textNode = document.createTextNode('S.No.');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				cell2.style.width="7%";
				var textNode = document.createTextNode('CPT Code');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				cell3.style.width="30%";
				var textNode = document.createTextNode('CPT Description');
				cell3.appendChild(textNode);
				var cell31 = row.insertCell(3);
				cell31.style.width="50%";
				var textNode = document.createTextNode('Remarks');
				cell31.appendChild(textNode);
				var cell32 = row.insertCell(4);
				cell32.style.width="12%";
				var textNode = document.createTextNode('Date of Procedure');
				cell32.appendChild(textNode);
				var cell4 = row.insertCell(5);
				var textNode = document.createTextNode('Remove');
				cell4.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('proceduretablelength').value=iteration;
			if(mlastRow>=0) {
				var pDesc="";
				var pId="";
				var cpPId="";
				var pRemarks="";
				if(document.getElementById('procedure').value!=""){
					cpPId=document.getElementById('procedure').value;
					pId=document.getElementById('procedureId').value;
					pDesc=document.getElementById('procedureDesc').value;
				}
				if(document.getElementById('procedureTextDesc').value!=""){
					pRemarks=document.getElementById('procedureTextDesc').value;
				}
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="prSno"+iteration;
				el0.name="prSno"+iteration;
				var textNode = document.createTextNode(iteration);
				el0.appendChild(textNode);
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'cpId' + iteration;
				el0h.id = 'cpId' + iteration;
				el0h.value = "";
				cell0.appendChild(el0h);
				cell0.appendChild(el0);
				
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				var el2h = document.createElement('input');
				el2h.type = 'hidden';
				el2h.name = 'cpProcedure' + iteration;
				el2h.id = 'cpProcedure' + iteration;
				el2h.value = pId;
				var el2 = document.createElement('label');
				el2.name = 'cpHProcedure' + iteration;
				el2.id = 'cpHProcedure' + iteration;
				el2.innerHTML= cpPId;
				cell2.appendChild(el2);
				cell2.appendChild(el2h);
				
				// create a new cell   --3
				var cell3 = row.insertCell(2);
				var el3h = document.createElement('input');
				el3h.type = 'hidden';
				el3h.name = 'pDescription' + iteration;
				el3h.id = 'pDescription' + iteration;
				el3h.value = pDesc;
				//el3h.size = 140;
				var el3 = document.createElement('label');
				el3.name = 'cpDescn' + iteration;
				el3.id = 'cpDescn' + iteration;
				el3.innerHTML= pDesc;
				cell3.appendChild(el3);
				cell2.appendChild(el3h); 
				
				var cell4 = row.insertCell(3);
				var el22 = document.createElement('textarea');
				el22.type = 'text';
				el22.name = 'cptRemarks' + iteration;
				el22.id = 'cptRemarks' + iteration;
				el22.setAttribute('class','input_field_color');
				el22.cols=80;
				el22.value= pRemarks;
				cell4.appendChild(el22);
				
				var cell5 		= 	row.insertCell(4);
				var el5 		= 	document.createElement('input');
				el5.type		= 	'text';
				el5.name 		= 	'dateOfProc' + iteration;
				el5.id 			= 	'dateOfProc' + iteration;
				var stamp = new Date();
				el5.setAttribute('value', ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear()) );
				//el5.setAttribute('class','input_field_medium validate[custom[custdate],required] text-input datepicker ');
				//el5.onblur     = function(){checkingValidations(iteration)};
				cell5.appendChild(el5);
				
				// create a new cell for delete
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('img');
				el5.name = 'cpDel' + iteration;
				el5.id = 'cpDel' + iteration;
				el5.src="images/delete.png";
				el5.onclick = function(){deleteRecordFromProcedureTable(iteration)};
				cell5.appendChild(el5);
				//dynamicCal(iteration);
				document.getElementById('procedure').value="";
				document.getElementById('procedureId').value="";
				document.getElementById('procedureDesc').value="";
				document.getElementById('procedureTextDesc').value="";
			}
		}
	}

	//Delete record from Procedure Table
	function deleteRecordFromProcedureTable(index) {
		document.getElementById('cpDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Remove?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						document.getElementById('cpDel' + index).onclick			=	function(){deleteRecordFromProcedureTable(index)};
						$(this).dialog("close");
					},
					Yes: function () {
						var length  	= 	document.getElementById('proceduretablelength').value;
						var cpID		=	document.getElementById('cpId'+index).value;
						document.getElementById("tblProcedure").deleteRow(index);
						if(cpID!=""){
							$.ajax({
								type: "GET",
								url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatientProceduresTbl&column=patientProceduresId&id="+cpID,
								success: function(data){ }
							});
						}
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('cpId'+i).id				=	'cpId' + j;
								document.getElementById('cpId'+j).name				=	'cpId' + j;
								document.getElementById('cpProcedure'+i).id			=	'cpProcedure' + j;
								document.getElementById('cpProcedure'+j).name		=	'cpProcedure' + j;
								document.getElementById('cpHProcedure'+i).id		=	'cpHProcedure' + j;
								document.getElementById('cpHProcedure'+j).name		=	'cpHProcedure' + j;
								document.getElementById('pDescription' + i).id		=	'pDescription' + j;
								document.getElementById('pDescription' + j).name	=	'pDescription' + j;
								document.getElementById('cpDescn' + i).id			=	'cpDescn' + j;
								document.getElementById('cpDescn' + j).name			=	'cpDescn' + j;
								document.getElementById('cptRemarks' + i).id		=	'cptRemarks' + j;
								document.getElementById('cptRemarks' + j).name		=	'cptRemarks' + j;
								document.getElementById('dateOfProc' + i).id		=	'dateOfProc' + j;
								document.getElementById('dateOfProc' + j).name		=	'dateOfProc' + j;
								document.getElementById('cpDel' + i).id				=	'cpDel' + j;
								document.getElementById('cpDel' + j).name			=	'cpDel' + j;
								document.getElementById('prSno' + i).id				=	'prSno' + j;
								document.getElementById('prSno' + j).name			=	'prSno' + j;
								document.getElementById('prSno' + j).innerHTML		=	j;
								document.getElementById('cpDel' + j).onclick		=	function(){deleteRecordFromProcedureTable(j)};
								//dynamicCal(j);
							}(i));	
						}
						document.getElementById('proceduretablelength').value					=	length-1;
						if(document.getElementById('proceduretablelength').value == 0) {
							document.getElementById("tblProcedure").deleteRow(0);
						}										
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('proceduretablelength').value != 0){
						document.getElementById('cpDel' + index).onclick			=	function(){deleteRecordFromProcedureTable(index)};
					}
				}
			});
	}
	function dynamicCal(iteration) {
		$('#dateOfProc'+iteration).datepicker({
			maxDate: new Date,
			dateFormat: 'dd/mm/yy',
		});
		
	}
	function getPatientAllergies(){
		var flag="false";
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=searchPatAllergy&patientId="+document.getElementById('patientId').value,
			dataType:"json",
			success: function(data){
				if(data.Allergies.length){
					$.each(data.Allergies, function(i,data){
							if(data.noAllergy==""){
								flag="true";
								addRowToPTable(data);
							}else{
								document.getElementById("noAllergy").checked	=	true;
								disableAllergyFields();
							}
					});
					if(flag=="true")
						document.getElementById("noAllergy").disabled	=	true;
				}
			}
		});
	}
	function addRowToPTable(data){
		var flag=false;
		var flag1= true;
		if(data==undefined){
			flag=validations();
			//flag=$('allergyForm').validationEngine('validate');
			flag1= false;
		}
		
		if(flag==true) {
			flag1= true;
			var a=document.getElementById('allergyTableLength').value;
			for(b=1;b <=a;b++){			
				var allergy5=document.getElementById('allergyCategoryID').value;
				var abc = document.getElementById("allergyCategoryID");
				var cateValue = abc.options[abc.selectedIndex].value;
				var allergen5=document.getElementById("allergenID").value;
				var allergy= document.getElementById("allergenID");
				var cateValue1 = allergy.options[allergy.selectedIndex].value;
				var reaction5=document.getElementById("reactionID").value;
				var reaction= document.getElementById("reactionID");
				var cateValue2 = reaction.options[reaction.selectedIndex].value;
				if(!(cateValue=="others" && cateValue1=="others" && cateValue2=="others")){
					if((document.getElementById('allergycategoryId'+b).value) == (cateValue) && (document.getElementById('allergenId'+b).value) == (cateValue1) && (document.getElementById('reactionId'+b).value) == (cateValue2)){				
						alert('Record Already there, Update that Record');
						flag1=false;	
						break;			
					}
				}
			}
		}
		 if(flag1){
			var mlastRow = document.getElementById('allergyTableLength').value ;
			var lastRow=0;
			lastRow =  parseInt(mlastRow) + 1 ;
			var tbl = document.getElementById('allergyTable');
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			//create cell0 for index------0
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode(iteration);
			var el0=document.createElement("div");
			el0.id="alSno"+iteration;
			el0.name="alSno"+iteration;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			var el1 = document.createElement('input');
			el1.type = 'hidden';
			el1.name = 'itemId' + iteration;
			el1.id = 'itemId' + iteration;
			if(data!=null && data.itemId!=""){
				el1.value=data.itemId;
			}else{
				el1.value=iteration;
			}
			
			var el11 = document.createElement('input');
			el11.type = 'hidden';
			el11.name = 'allergyEpisodeId' + iteration;
			el11.id = 'allergyEpisodeId' + iteration;
			if(data!=undefined && data.episodeId!=""){
				el11.value=data.episodeId;
			}else{
				el11.value=document.getElementById('episodeId').value;
			}
			cell0.appendChild(el0);
			cell0.appendChild(el1);
			cell0.appendChild(el11);
			//create cell--------------------1 
			var abc = document.getElementById("allergyCategoryID");
			var cateValue ="";
			var cateId ="";
			var catFlag	=	"false";
			if(data!=undefined && data.allergyCategaryId!=""){
				cateId=data.allergyCategaryId;
				catFlag	=	"true";
			}else{
				cateId = abc.options[abc.selectedIndex].value;
			}
			if(data!=undefined && data.allergyCategaryDesc!=""){
				cateValue=data.allergyCategaryDesc;
			}else{
				cateValue = abc.options[abc.selectedIndex].text;
			}
			//create cell---------2
			var cell2 = row.insertCell(1);
			var el2;
			if(cateId=='others'){
				el2=document.createElement("input");
				el2.type="text";
				//el2.setAttribute('class','input_field_large');
				el2.className	=	"input_field_large validate[required]";
				if(catFlag=="true"){
					el2.value=cateValue;
					el2.readOnly=true;
				}
			}else{
				el2=document.createElement("div");
				var textNode = document.createTextNode(cateValue);
				el2.appendChild(textNode);
			}
			el2.id="allergycategoryDesc"+iteration;
			el2.name="allergycategoryDesc"+iteration;
			var el21 = document.createElement('input');
			el21.type = 'hidden';
			el21.name = 'allergycategoryId' + iteration;
			el21.id = 'allergycategoryId' + iteration;
			el21.value=cateId;
			cell2.appendChild(el21);
			cell2.appendChild(el2);
			var allergy= document.getElementById("allergenID");
			var allValue = "";
			var allId = "";
			var allergyFlag="false";
			if(data!=undefined && data.allergyId!=""){
				allId=data.allergyId;
				allergyFlag="true";
			}else{
				allId = allergy.options[allergy.selectedIndex].value;
			}
			if(data!=undefined && data.allergyDesc!=""){
				allValue=data.allergyDesc;
			}else{
				allValue = allergy.options[allergy.selectedIndex].text;
			}
			
			var cell3 = row.insertCell(2);
			var el31;
			if(allId=='others'){
				el31=document.createElement("input");
				el31.type="text";
				//el31.setAttribute('class','input_field_large');
				el31.className	=	"input_field_large validate[required]";
				if(allergyFlag=="true"){
					el31.value=allValue;
					el31.readOnly=true;
				}
			}else{
				el31=document.createElement("div");
				var textNode = document.createTextNode(allValue);
				el31.appendChild(textNode);
			}
			el31.id="allergenDesc"+iteration;
			el31.name="allergenDesc"+iteration;
			var el3 = document.createElement('input');
			el3.type = 'hidden';
			el3.name = 'allergenId' + iteration;
			el3.id = 'allergenId' + iteration;
			el3.value=allId;
			cell3.appendChild(el31);
			cell3.appendChild(el3);
			var reaction= document.getElementById("reactionID");
			var reactionDesc = "";
			var reactionId = "";
			var allergyReactionFlag="false";
			if(data!=undefined && data.allergyReactionId!=""){
				reactionId=data.allergyReactionId;
				allergyReactionFlag	=	"true";
			}else{
				reactionId = reaction.options[reaction.selectedIndex].value;
			}
			if(data!=undefined && data.allergyReactionDesc!=""){
				reactionDesc=data.allergyReactionDesc;
			}else{
				reactionDesc = reaction.options[reaction.selectedIndex].text;
			}
			
			//create cell---------4
			var cell4 = row.insertCell(3);
			var el41;
			if(reactionId=="others"){
				el41=document.createElement("input");
				el41.type="text";
				//el41.setAttribute('class','input_field_large');
				el41.className	=	"input_field_large validate[required]";
				if(allergyReactionFlag=="true"){
					el41.value=reactionDesc;
					el41.readOnly=true;
				}
			}else{
				el41=document.createElement("div");
				var textNode = document.createTextNode(reactionDesc);
				el41.appendChild(textNode);
			}
			el41.id="reactionDesc"+iteration;
			el41.name="reactionDesc"+iteration;
			var el4 = document.createElement('input');
			el4.type = 'hidden';
			el4.name = 'reactionId' + iteration;
			el4.id = 'reactionId' + iteration;
			el4.value=reactionId;
			cell4.appendChild(el41);
			cell4.appendChild(el4);
			
			var remarks="";
			if(data!=undefined && data.remarks!=""){
				remarks = data.remarks;
			}
			var cell29 = row.insertCell(4);
			var el19 = document.createElement('input');
			el19.type = 'text';
			el19.name = 'remarkss' + iteration;
			el19.id = 'remarkss' + iteration;
			el19.maxLength = 100;
			el19.value = remarks;
			el19.onkeypress = function(){return checkQuote(iteration)};
			cell29.appendChild(el19);
			
			//create cell-------------------------5
			var cell5 = row.insertCell(5);
			var el5 = document.createElement('SELECT') ;
			el5.name = 'allergyStatus' + iteration;
			el5.id = 'allergyStatus' + iteration;
			var objOption = document.createElement('option') ;  
			var objOption1 = document.createElement('option') ; 
			var objOption2 = document.createElement('option') ; 
			objOption.text="Open"; 
			objOption.value="Open";
			objOption1.text="Close"; 
			objOption1.value="Close";
			objOption2.text="Reopen"; 
			objOption2.value="Reopen";
			el5.options.add(objOption) 
			el5.options.add(objOption1) 
			el5.options.add(objOption2) 
			cell5.appendChild(el5);
			if(data!=undefined && data.alStatus!=""){
				var alStatus="allergyStatus"+iteration;
				$("select[name='"+alStatus+"'] option[value='"+data.alStatus+"']").attr("selected", true);
			}
			
			var rdate = "";
			if(data!=undefined && data.recordedDate!=""){
				rdate=data.recordedDate;
			}else{
				rdate = new Date().getDate()+"/"+(new Date().getMonth()+1) +"/"+new Date().getFullYear();
			}
			
			//create cell---------6
			var cell6 = row.insertCell(6);
			var el6 = document.createElement('input');
			el6.type = 'text';
			el6.readOnly=true;
			el6.name = 'datee' + iteration;
			el6.id = 'datee' + iteration;
			el6.value=rdate;
			cell6.appendChild(el6);
			var time="";
			if(data!=undefined && data.recordedTime!=""){
				time=data.recordedTime;
			}else{
				time = new Date().getHours()+":"+ new Date().getMinutes()+":"+ new Date().getSeconds();
			}
			//create cell---------7
			var cell7 = row.insertCell(7);
			var el7 = document.createElement('input');
			el7.type = 'text';
			el7.readOnly=true;
			el7.name = 'timee' + iteration;
			el7.id = 'timee' + iteration;
			el7.value=time;
			var recBy="";
			if(data!=undefined && data.recordedBy!=""){
				recBy=data.recordedBy;
			}else{
				recBy = "";
			}
			var el71 = document.createElement('input');
			el71.type = 'hidden';
			el71.name = 'allergyRecordBy' + iteration;
			el71.id = 'allergyRecordBy' + iteration;
			el71.value=recBy;
			cell7.appendChild(el7);
			cell7.appendChild(el71);
			var cell8 = row.insertCell(8);
			var el8 = document.createElement('img');
			el8.name = 'alDel' + iteration;
			el8.id = 'alDel' + iteration;
			el8.src="images/delete.png";
			
			var el9 = document.createElement('input');
			el9.type = 'hidden';
			el9.name = 'recStatus' + iteration;
			el9.id = 'recStatus' + iteration;
			if(data==undefined){
				el8.onclick = function(){deleteRecordFromAllergyTable(iteration)};
				el9.value="New"	
			}else{
				el9.value="Update"
			}
			cell8.appendChild(el8);
			cell8.appendChild(el9);										
			document.allergyForm.allergyTableLength.value=parseInt(lastRow); 
			$("#allergyForm").validationEngine();
		}
	}
	function externalReferenceValidation(){
		if(document.getElementById('forAdmission').checked == false 
				&& document.getElementById('splAdvice').checked == false
				&& document.getElementById('investigation').checked == false){
			jQuery.blockUI( { 
				theme:     true, 
				title:    'External Referral', 
				message:  'Please Select Form Type', 
				timeout:   2000 
			});
			return false;
		}else if(document.getElementById('toInfo').value == ""){
			jQuery.blockUI( { 
				theme:     true, 
				title:    'External Referral', 
				message:  'Please Enter Referral To', 
				timeout:   2000 
			});
			return false;
		}else if(document.getElementById('hospitalName').value == ""){
			jQuery.blockUI( { 
				theme:     true, 
				title:    'External Referral', 
				message:  'Please Enter Hospital', 
				timeout:   2000 
			});
			return false;
		}
	}
	function deleterExtRef(len) {
			$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Remove?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
					},
					Yes: function () {
						var externalReferralId = document.getElementById("externalReferralId"+len).value;
						var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=deleteExternalReferral&externalReferralId="+externalReferralId, $( "#InvetigationDetSave" ).serialize(), {type: "data",success: function (data) {	}	})
						.done(function(responseText) { 
						$('#investigationDetailsForm')[0].reset();
						investigationDetailsSearch();
						jQuery.blockUI( { 
							theme:     true, 
							title:    'External Referral', 
							message:  responseText, 
							timeout:   2000 
						});
						document.getElementById("InvetigationDetSave").disabled = false;
					})
					$(this).dialog("close");
				}
			},
			close: function (event, ui) {
				$(this).dialog("close");
			}
		});
	}
	function externalReferralPrint(len){
		var externalReferralId = document.getElementById("externalReferralId"+len).value;
		var url		=	'externalReferralPrint.jsp?uniqueID='+externalReferralId+'&speciality='+document.getElementById("speciality").innerHTML
		+'&doctor='+document.getElementById("doctor").innerHTML+'&phoneNo='+document.getElementById('phoneNo').value
		+'&payrCategory='+document.getElementById("payrCategory").innerHTML+'&admissionDateTime='+document.getElementById("admissionDateTime").value;
		window.open(url,'_blank','scrollbars=yes,width:1300height:650;');
	}
	function editExternalReferral(len){
		document.getElementById("extRefId").value = document.getElementById("externalReferralId"+len).value;
		document.getElementById('toInfo').value = document.getElementById("refTo"+len).value;
		document.getElementById('hospitalName').value = document.getElementById("refHospital"+len).value;
		document.getElementById('referralReason').value = document.getElementById("refReason"+len).value;
		document.getElementById('notesForInvetigation').value = document.getElementById("refNotes"+len).value;
		document.getElementById("formTypeCheckedVal").value = document.getElementById("refFormType"+len).value;
		if(document.getElementById("refFormType"+len).value == "forAdmission"){
			document.getElementById('forAdmission').checked = true;
			document.getElementById('splAdvice').checked = false;
			document.getElementById('investigation').checked = false;
		}else if(document.getElementById("refFormType"+len).value == "splAdvice"){
			document.getElementById('forAdmission').checked = false;
			document.getElementById('splAdvice').checked = true;
			document.getElementById('investigation').checked = false;
		}else if(document.getElementById("refFormType"+len).value == "investigation"){
			document.getElementById('forAdmission').checked = false;
			document.getElementById('splAdvice').checked = false;
			document.getElementById('investigation').checked = true;
		}
		$('#extRefSave').hide();//document.getElementById('extRefSave').style.display="none";
		$('#extRefUpdate').show();//document.getElementById('extRefUpdate').style.display="table-row";
		$('#toInfo').focus();
	}
	var invTable;
	function investigationDetailsSearch(){
		$('#extRefSave').show();$('#extRefUpdate').hide();$('#extRefSaveReset').show();
		var patId=document.getElementById('patientId').value;
		var episodeId = document.getElementById('episodeId').value;
		var invTable1 = $("#investigationDetails").dataTable();invTable1.fnDestroy();
		invTable	=	$("#investigationDetails").dataTable( {
			"bServerSide":true,
			"sAjaxSource":"clinicalSearchAction.do?dispatch=searchExternalRefferals&patientId="+patId+"&episodeId="+episodeId,
			"bProcessing":true,
			"sPaginationType":"full_numbers",
			"bJQueryUI":true,
			"aLengthMenu":[[5,10, 25, 50, 100],[5,10,25, 50, 100]],
			"iDisplayLength":5,
			aoColumnDefs:[{"bUseRendered":false,
					"fnRender":function(oObj){
						var len=invTable.fnGetData().length;
						if(oObj.aData[2]!=null&&oObj.aData[2]==episodeId&&
								oObj.aData[9]!=null&&oObj.aData[9]!=undefined&&oObj.aData[9]!="undefined"){
							return '<table><tr><td><input id="printbtn'+len+'" type="button" value="Print" onClick="externalReferralPrint('+len+');"></td><input type="hidden" name="externalReferralId'+len+'"  id="externalReferralId'+len+'" value="'+oObj.aData[9]+'">'
							+'<td><input id="editbtn'+len+'" type="button" value="Edit" onClick="editExternalReferral('+len+');"></td>'
							+'<input type="hidden" name="refTo'+len+'"  id="refTo'+len+'" value="'+oObj.aData[3]+'">'
							+'<input type="hidden" name="refHospital'+len+'"  id="refHospital'+len+'" value="'+oObj.aData[4]+'">'
							+'<input type="hidden" name="refReason'+len+'"  id="refReason'+len+'" value="'+oObj.aData[5]+'">'
							+'<input type="hidden" name="refNotes'+len+'"  id="refNotes'+len+'" value="'+oObj.aData[6]+'">'
							+'<input type="hidden" name="refFormType'+len+'"  id="refFormType'+len+'" value="'+oObj.aData[10]+'">'
							+'<td><input id="delettetn'+len+'" type="button" value="Remove" onClick="deleterExtRef('+len+');"></td></tr><table>';
						}else if(oObj.aData[9]!=null&&oObj.aData[9]!=undefined&&oObj.aData[9]!="undefined"){
							return '<table align="center"><tr align="center"><td align="center"><input id="printbtn'+len+'" type="button" value="Print" onClick="externalReferralPrint('+len+');"></td><td><input type="hidden" name="externalReferralId'+len+'"  id="externalReferralId'+len+'" value="'+oObj.aData[9]+'"></td></tr><table>';
						}},sClass:'center',"aTargets":[9],bVisible:true
				},{"aTargets":[3],"fnCreatedCell":function(nTd,sData,oData,iRow,iCol){
				        var fullText=oData[3];var truncatedText=fullText.length>20?fullText.substring(0, 20)+'.....':fullText;
				        var link=$('<a>'+truncatedText+'</a>');var fullTextShown=false;
				        link.on('click', function(e){
				            if(!fullTextShown){
				                link.text(fullText);fullTextShown=true;
				            }else{
				                link.text(truncatedText);fullTextShown=false;
				            }});$(nTd).empty().append(link);}
				},{"aTargets":[4],"fnCreatedCell":function(nTd,sData,oData,iRow,iCol){
			        var fullText=oData[4];var truncatedText=fullText.length>20?fullText.substring(0, 20)+'.....':fullText;
			        var link=$('<a>'+truncatedText+'</a>');var fullTextShown=false;
			        link.on('click', function(e){
			            if(!fullTextShown){
			                link.text(fullText);fullTextShown=true;
			            }else{
			                link.text(truncatedText);fullTextShown=false;
			            }});$(nTd).empty().append(link);}
				},{"aTargets":[5],"fnCreatedCell":function(nTd,sData,oData,iRow,iCol){
			        var fullText=oData[5];var truncatedText=fullText.length>20?fullText.substring(0, 20)+'.....':fullText;
			        var link=$('<a>'+truncatedText+'</a>');var fullTextShown=false;
			        link.on('click', function(e){
			            if(!fullTextShown){
			                link.text(fullText);fullTextShown=true;
			            }else{
			                link.text(truncatedText);fullTextShown=false;
			            }});$(nTd).empty().append(link);}
				},{"aTargets":[6],"fnCreatedCell":function (nTd,sData,oData,iRow,iCol){
			        var fullText=oData[6];var truncatedText=fullText.length>20?fullText.substring(0, 20)+'.....':fullText;
			        var link=$('<a>'+truncatedText+'</a>');var fullTextShown=false;
			        link.on('click',function(e){
			            if(!fullTextShown){
			                link.text(fullText);fullTextShown=true;
			            }else{
			                link.text(truncatedText);fullTextShown=false;
			            }});$(nTd).empty().append(link);}}]
		});
		invTable1.fnSetColumnVis( 0, false,false );
	}
	function formTypeChecked(val){
		document.getElementById("formTypeCheckedVal").value = val;
	}
	function extRefReset(){
		document.getElementById("extRefId").value = "";
		document.getElementById('toInfo').value = "";
		document.getElementById('hospitalName').value = "";
		document.getElementById('referralReason').value = "";
		document.getElementById('notesForInvetigation').value = "";
		$('#extRefSave').show();
		$('#extRefUpdate').hide();
	}
	function checkQuote(it) {
		if(event.keyCode == 13) {//Enter
            event.keyCode = 0;
            return false;
        }
        if(event.keyCode == 34) {//double quotes
            event.keyCode = 0;
            return false;
        }
        if(event.keyCode == 39) {//single quotes
            event.keyCode = 0;
            return false;
        }
        if(event.keyCode === 92) {//back slash
            event.keyCode = 0;
            return false;
        }
        var remarksLen = document.getElementById("remarkss"+it).value.length;
        if(remarksLen >= 100){
        	event.keyCode = 0;
            return false;
        }
    }
	function checkQuote1(i) {
		if(event.keyCode == 13) {//Enter
            event.keyCode = 0;
            return false;
        }
        if(event.keyCode == 34) {//double quotes
            event.keyCode = 0;
            return false;
        }
        if(event.keyCode == 39) {//single quotes
            event.keyCode = 0;
            return false;
        }
        if(event.keyCode === 92) {//back slash
            event.keyCode = 0;
            return false;
        }
        if(document.getElementById("ipdescription"+i).value != null){
        	var ipdescription = document.getElementById("ipdescription"+i).value.length;
	        if(ipdescription >= 100){
	            $('#ipdescription'+i).addClass("validate[maxSize[100]]");
	        	event.keyCode = 0;
	            return false;
	        }
        }
    }

	function deleteRecordFromAllergyTable(index) {
		document.getElementById('alDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('alDel' + index).onclick			=	function(){deleteRecordFromAllergyTable(index)};
					},
					Yes: function () {
						var length  	= 	document.getElementById('allergyTableLength').value;
						document.getElementById("allergyTable").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('alSno' + i).id					=	'alSno' + j;
								document.getElementById('alSno' + j).name				=	'alSno' + j;
								document.getElementById('alSno' + j).innerHTML			=	j;
								document.getElementById('itemId'+i).id					=	'itemId' + j;
								document.getElementById('itemId'+j).name				=	'itemId' + j;
								document.getElementById('itemId'+j).value				=	j;
								document.getElementById('allergyEpisodeId'+i).id		=	'allergyEpisodeId' + j;
								document.getElementById('allergyEpisodeId'+j).name		=	'allergyEpisodeId' + j;
								document.getElementById('allergycategoryDesc'+i).id		=	'allergycategoryDesc' + j;
								document.getElementById('allergycategoryDesc'+j).name	=	'allergycategoryDesc' + j;
								document.getElementById('allergycategoryId'+i).id		=	'allergycategoryId' + j;
								document.getElementById('allergycategoryId'+j).name		=	'allergycategoryId' + j;
								document.getElementById('allergenDesc'+i).id			=	'allergenDesc' + j;
								document.getElementById('allergenDesc'+j).name			=	'allergenDesc' + j;
								document.getElementById('allergenId' + i).id			=	'allergenId' + j;
								document.getElementById('allergenId' + j).name			=	'allergenId' + j;
								document.getElementById('reactionDesc' + i).id			=	'reactionDesc' + j;
								document.getElementById('reactionDesc' + j).name		=	'reactionDesc' + j;
								document.getElementById('reactionId' + i).id			=	'reactionId' + j;
								document.getElementById('reactionId' + j).name			=	'reactionId' + j;
								document.getElementById('recStatus' + i).id					=	'recStatus' + j;
								document.getElementById('recStatus' + j).name				=	'recStatus' + j;
								document.getElementById('allergyStatus' + i).id			=	'allergyStatus' + j;
								document.getElementById('allergyStatus' + j).name		=	'allergyStatus' + j;
								document.getElementById('datee' + i).id					=	'datee' + j;
								document.getElementById('datee' + j).name				=	'datee' + j;
								document.getElementById('timee' + i).id					=	'timee' + j;
								document.getElementById('timee' + j).name				=	'timee' + j;
								document.getElementById('remarkss' + i).id					=	'remarkss' + j;
								document.getElementById('remarkss' + j).name				=	'remarkss' + j;
								document.getElementById('allergyRecordBy' + i).id		=	'allergyRecordBy' + j;
								document.getElementById('allergyRecordBy' + j).name		=	'allergyRecordBy' + j;
								document.getElementById('alDel' + i).id			=	'alDel' + j;
								document.getElementById('alDel' + j).name		=	'alDel' + j;
								document.getElementById('alDel' + j).onclick		=	function(){deleteRecordFromAllergyTable(j)};
							}(i));	
						}
						document.getElementById('allergyTableLength').value			=	length-1;
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('allergyTableLength').value != 0){
						document.getElementById('alDel' + index).onclick			=	function(){deleteRecordFromAllergyTable(index)};
					}
				}
			});
	}
	function addRowToOtNotesTbl(data) {
		var mlastRow=document.getElementById('otNotesTbl').rows.length-1;
		var tbl = document.getElementById('otNotesTbl');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
		$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell11 = row.insertCell(0);
			var textNode11 = document.createTextNode('Surgery Name');
			cell11.appendChild(textNode11);
			var cell1 = row.insertCell(1);
			var textNode1 = document.createTextNode('Surgeon');
			cell1.appendChild(textNode1);
			var cell2 = row.insertCell(2);
			var textNode2 = document.createTextNode('Anesthetist');
			cell2.appendChild(textNode2);
			var cell3 = row.insertCell(3);
			var textNode3 = document.createTextNode('Operation Date');
			cell3.appendChild(textNode3);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		//document.getElementById('appointmentTableLengthPP').value=iteration;
		if(mlastRow>=0){
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell01 	= 	row.insertCell(0);
			var el01 	= 	document.createElement('div');
			var aTag = document.createElement('a');
			aTag.setAttribute('href',"#otNotes");
			aTag.innerHTML = data.otProc;
			aTag.onclick=	function(){
								var url='otNotesView.jsp?otWorklistId='+data.otId;
								var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
							};
			el01.appendChild(aTag);
			cell01.appendChild(el01);
			
			var cell0 = row.insertCell(1);
			var el0=document.createElement("div");
			el0.id="surgeonOT"+iteration;
			el0.name="surgeonOT"+iteration;
			var textNode = document.createTextNode(data.otSurgeon);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			
			var cell10 = row.insertCell(2);
			var el10=document.createElement("div");
			el10.id="anesOT"+iteration;
			el10.name="anesOT"+iteration;
			var textNode = document.createTextNode(data.otAnes);
			el10.appendChild(textNode);
			cell10.appendChild(el10);
			
			var cell30 = row.insertCell(3);
			var el30=document.createElement("div");
			el30.id="otDate"+iteration;
			el30.name="otDate"+iteration;
			var textNode = document.createTextNode(data.otDate);
			el30.appendChild(textNode);
			cell30.appendChild(el30);
			
		}
	}
	
	$(function() {
		$('#RTD1').click(function() {
			console.log('----Govind-------');
			$(".ttip").fadeOut("fast");
			$(".large").fadeOut("fast");
			var $this = $(this);
			var patientId = document.getElementById("patientId").value;
			var episodeId = document.getElementById("episodeId").value;
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getRTDPackDetails&episodeId="+episodeId+"&patientId="+patientId,
				dataType:"json",
				success: function(data){
					if(data.services.length){
						var servicesList = "<table><tr><th>Services</th></tr>";
						$.each(data.services, function(key,val){
							$.each(val.servArray, function(ke,va){
								servicesList += '<tr><td><a href=javascript:rtServiceOrder("'+va.serviceId+'")>'+va.serviceDesc+'</a></td></tr>';
							});

						});
						servicesList += "</table>";
						$this.parent().children('#large0').html(function() {
							$('#tip0').css({
								left: $this.position() + '20px',
								top: $this.position() + '50px'
							}).show().html(servicesList);
						}).fadeIn("fast");
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'RTD Package', 
							message:  'Package is not assigned to patient', 
							timeout:   2000 
						});
					}
				}
			});
		});
		
		$('.ttip').mouseleave(function() {
			$(this).hide();
			$(".large").fadeOut("fast");
		});
		
	});
	
	function rtServiceOrder(id){
		getRadioServicePrice(id,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
	}// added by  Anil Kumar for upload image.. in EMR.
	function getMinData() {
	    var patientId = encodeURIComponent($('#patientId').val());
	    var episodeId = encodeURIComponent($('#episodeId').val());
		$.post(
	        "clinicalRecordAjaxAction.do?dispatch=getTheImagedataToFrontend",
	        { patientId: patientId, episodeId: episodeId },
	        function (response) {
	            var responseData;
	            if (typeof response === 'string') {
	                try {
	                    responseData = JSON.parse(response);
	                } catch (e) {
	                    console.error("Error parsing JSON response:", e);
	                    return;
	                }
	            } else {
	                responseData = response;
	            }
	                
	            if (responseData.imageFetch && responseData.imageFetch.length > 0) {
	                var specialtyGroups = {};
					responseData.imageFetch.forEach(item => {
	                    let patientId1 = item.PatientId;
	                    let episodeId2 = item.EpisodeID;
	                    let imageName = item.ClinicalImages;
	                    let departmentID = item.departmentID;
	                    let generatedDate = item.generatedDate;
	                    let spacilityFromDb = '';
	                     if (departmentID == 1104) {
	                        spacilityFromDb = 'Cardiology';
	                    } else if (departmentID == 1561) {
	                        spacilityFromDb = 'Others';
	                    } else if(departmentID==1046){
							spacilityFromDb ='LABORATORY';
						}else if(departmentID=1088){
							spacilityFromDb='RADIOLOGY';
						}

	                    // Log the fetched data
	                    console.log("PatientId:", patientId1);
	                    console.log("EpisodeID:", episodeId2);
	                    console.log("Clinical Image Name:", imageName);
	                    console.log("Department ID:", departmentID);

	                    // Step 2: Prepare data for display
	                    var filePath = 'https://<%=ipaddress%>:<%=port%>/Patientclinical/' + imageName; 

	                    // Create an object for the fetched image
	                    let report = {
	                        specility: spacilityFromDb,
	                        imageDesc: imageName,
	                        filePath: filePath,
	                        imageDate: generatedDate // Adjust date if dynamic date needed
	                    };

	                    // Group images by specialty
	                    if (!specialtyGroups[spacilityFromDb]) {
	                        specialtyGroups[spacilityFromDb] = [];
	                    }
	                    specialtyGroups[spacilityFromDb].push(report);
	                });

	                // Clear previous data in the table
	                $("#outsideReportTbl").empty();

	                // Step 3: Iterate over the grouped specialties and create rows
	                $.each(specialtyGroups, function (specility, reports) {
	                    // Add specialty header
	                    var headerRow = "<tr class='specility-header' style='font-size: 20px; text-align: auto;'><th colspan='2'>" + specility + "</th></tr>";
	                    $("#outsideReportTbl").append(headerRow);

	                    // Add each report in the group
	                    $.each(reports, function (i, report) {
	                        var fileExt = report.imageDesc.split(".").pop().toLowerCase(); // Get the file extension
	                        var rowContent = "<tr class='gallery'>" +
	                            "<td width='10%'></td>" +
	                            "<td width='20%'>" + report.imageDesc + "</td>" +
	                            "<td width='50%' class='uploaddisp2'>";

	                        // Check file extension and set the correct path
	                        if (fileExt === "pdf") {
	                            // Display PDF with a thumbnail icon
	                            rowContent += "<div class='dynDiv' style='height: auto; overflow: unset;'>" +
	                                "<a class='thumbnail fancybox' rel='ligthbox' data-fancybox-type='iframe' href='" + report.filePath + "'>" +
	                                "<img class='img-responsive' alt='PDF Icon' src='images/pdf-Icon.png'>" +
	                                "</a>" +
	                                "</div>";
	                        } else {
	                            // Display actual image
	                            rowContent += "<div class='dynDiv' style='height: auto; overflow: unset;'>" +
	                                "<a class='thumbnail fancybox' rel='ligthbox' href='" + report.filePath + "'>" +
	                                "<img class='img-responsive' alt='" + report.imageDesc + "' src='" + report.filePath + "'>" +
	                                "</a>" +
	                                "</div>";
	                        }

	                        rowContent += "</td>" +
	                            "<td width='20%'>" + report.imageDate + "</td>" +
	                            "</tr>";
	                        $("#outsideReportTbl").append(rowContent);
	                    });
	                });

	                // Add click event to dynamically loaded .thumbnail elements for styling
	                $(document).on('click', '.thumbnail', function (e) {
	                    e.preventDefault();
	                    // Apply styling when the thumbnail is clicked
	                    $(this).css({
	                        'padding': '15px',
	                        'width': 'auto',
	                        'height': 'auto'
	                    });
	                });

	            } else {
	                console.error("No data found");
	            }
	        },
	        "json" // Tell jQuery to expect JSON
	    ).fail(function (jqXHR, textStatus, errorThrown) {
	        console.error("Request failed: " + textStatus + ", " + errorThrown);
	    });
	}

			function getTotQty(j){
				
				var quantity1="";var quantity2="";var quantity3="";var quantity4="";
		          if(document.getElementById('fDosage'+j).value!=null && document.getElementById('fDosage'+j).value!=""){
				     quantity1 =  document.getElementById('fDosage'+j).value;
		          }
		          if(document.getElementById('sDosage'+j).value!=null && document.getElementById('sDosage'+j).value!=""){
				     quantity2 =  document.getElementById('sDosage'+j).value;
		          }	
		          if(document.getElementById('tDosage'+j).value!=null && document.getElementById('tDosage'+j).value!=""){	
				     quantity3 =  document.getElementById('tDosage'+j).value;	
		          }	
		          if(document.getElementById('foDosage'+j).value!=null && document.getElementById('foDosage'+j).value!=""){	
				     quantity4 =  document.getElementById('foDosage'+j).value;	
		          }
		          /*if(document.getElementById('fiDosage'+j).value!=null && document.getElementById('fiDosage'+j).value!=""){	 
				     quantity5 =  document.getElementById('fiDosage'+j).value;
		          }*/	
				
				//quantity1						
				if(quantity1 != "" ) {
				
				if(quantity1 <=99.99){
				var FirstFiled1 = quantity1;	
				document.getElementById('errorMsg'+j).style.display="none";
				
				}else{
				
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('fDosage'+j).value = "";	
				
				
				}	
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled1 = "0";
				}else{
				FirstFiled1 = "";
				}
				}				
				
				//quantity2
				if(quantity2 != ""  ) {
				if(quantity2 <=99.99){
				var FirstFiled2 = "-"+quantity2;
				
				document.getElementById('errorMsg'+j).style.display="none";	
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('sDosage'+j).value =""
				}
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled2 ="-0";
				}else{
				FirstFiled2 = "";
				}
				}
				//quantity3
				if(quantity3 != "" ) {
				if(quantity3 <=99.99 ){
				var FirstFiled3 = "-"+quantity3;
				document.getElementById('errorMsg'+j).style.display="none";	
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('tDosage'+j).value = "";
				}
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled3 = "-0";
				}else{
				FirstFiled3 = "";
				}
				}
				//quantity4
				if(quantity4 != "") {
				if(quantity4 <=99.99 ){
				var FirstFiled4 = "-"+quantity4;	
				document.getElementById('errorMsg'+j).style.display="none";
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('foDosage'+j).value = "";
				}
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled4 = "-0";
				}else{
				FirstFiled4 = "";
				}
				}
				//quantity5
				if(FirstFiled1==undefined){
					FirstFiled1="0";
				}
				if(FirstFiled2==undefined){
					FirstFiled2="-0";
				}
				if(FirstFiled3==undefined){
					FirstFiled3="-0";
				}
				if(FirstFiled4==undefined){
					FirstFiled4="-0";
				}					
			var n = FirstFiled1 + FirstFiled2  + FirstFiled3 + FirstFiled4;
			if(n=="undefined"){
				n="";
			}
			document.getElementById('dosagePerid'+j).value=n;
			return false; 
		}
			function getTotalQuantityDynamically(iterValue){
	    var storeId;
		var dosages=0;
		var dsgQty;
		var duration;
		var durationUom;
		var quantityOnHand;
		var totQty;
		var totalQty= document.getElementById("totalQuantity"+iterValue).value;
		console.log("===DQ="+document.getElementById('dsgQty'+iterValue).value);
		if(document.getElementById("episodeType").value=="opd"){
			    storeId = 0;
        }else if(document.getElementById("episodeType").value=="ipd"){
		        
		}
		if(document.getElementById('dosages'+iterValue).value!="null" && document.getElementById('dosages'+iterValue).value!="" ){
			
			if(document.getElementById('dosages'+iterValue).value!="ADVBYDOC"){
				$('#predescription'+iterValue).removeClass("input_field_color validate[required]");
				$('#predescription'+iterValue).addClass("input_field_color validate[optional]");
			}else{
				$('#predescription'+iterValue).removeClass("input_field_color validate[optional]");
				$('#predescription'+iterValue).addClass("input_field_color validate[required]");
			}
			
			if(document.getElementById('dosages'+iterValue).value=="OD"){
				document.getElementById('fDosage'+iterValue).value="";
				document.getElementById('sDosage'+iterValue).value="";
				document.getElementById('tDosage'+iterValue).value="";
				document.getElementById('foDosage'+iterValue).value="";
				document.getElementById('dosagePerid'+iterValue).value="";
				dosages=1;
			}else if(document.getElementById('dosages'+iterValue).value=="BD"){
				dosages=2;
				document.getElementById('fDosage'+iterValue).value="1";
				document.getElementById('sDosage'+iterValue).value="0";
				document.getElementById('tDosage'+iterValue).value="0";
				document.getElementById('foDosage'+iterValue).value="1";
				document.getElementById('dosagePerid'+iterValue).value="1-0-0-1";
			}else if(document.getElementById('dosages'+iterValue).value=="TD"){
				dosages=3;
				document.getElementById('fDosage'+iterValue).value="1";
				document.getElementById('sDosage'+iterValue).value="1";
				document.getElementById('tDosage'+iterValue).value="0";
				document.getElementById('foDosage'+iterValue).value="1";
				document.getElementById('dosagePerid'+iterValue).value="1-1-0-1";
			}else if(document.getElementById('dosages'+iterValue).value=="QD"){
				document.getElementById('fDosage'+iterValue).value="1";
				document.getElementById('sDosage'+iterValue).value="1";
				document.getElementById('tDosage'+iterValue).value="1";
				document.getElementById('foDosage'+iterValue).value="1";
				document.getElementById('dosagePerid'+iterValue).value="1-1-1-1";
				dosages=4;
			}else if(document.getElementById('dosages'+iterValue).value=="HS"){
				
				document.getElementById('fDosage'+iterValue).value="0";
				document.getElementById('sDosage'+iterValue).value="0";
				document.getElementById('tDosage'+iterValue).value="0";
				document.getElementById('foDosage'+iterValue).value="1";
				document.getElementById('dosagePerid'+iterValue).value="0-0-0-1";
				dosages=1;
			}else{
				document.getElementById('fDosage'+iterValue).value="";
				document.getElementById('sDosage'+iterValue).value="";
				document.getElementById('tDosage'+iterValue).value="";
				document.getElementById('foDosage'+iterValue).value="";
				document.getElementById('dosagePerid'+iterValue).value="";
				dosages=1;
			}
		}else{
			document.getElementById('fDosage'+iterValue).value="";
			document.getElementById('sDosage'+iterValue).value="";
			document.getElementById('tDosage'+iterValue).value="";
			document.getElementById('foDosage'+iterValue).value="";
			document.getElementById('dosagePerid'+iterValue).value="";
		}
		if(document.getElementById('episodeType').value =='ipd'){
		  dsgQty=document.getElementById('dsgQtyIP'+iterValue).value;
		}else{
			dsgQty=document.getElementById('dsgQty'+iterValue).value;
		}
		duration=document.getElementById('duration'+iterValue).value;
		if(document.getElementById('durationUom'+iterValue).value=="Day(s)"){
			durationUom=1;
		}else if(document.getElementById('durationUom'+iterValue).value=="Week(s)"){
			durationUom=7;
		}else if(document.getElementById('durationUom'+iterValue).value=="Month(s)"){
			durationUom=30;
		}else if(document.getElementById('durationUom'+iterValue).value=="Year(s)"){
			durationUom=365;
		}
		
		if(document.getElementById('formOfDosage'+iterValue).value!="null" && document.getElementById('formOfDosage'+iterValue).value!="" && 
		document.getElementById('dosages'+iterValue).value!="null" && document.getElementById('dosages'+iterValue).value!="" && dosages>0  &&
				(document.getElementById('formOfDosage'+iterValue).value=="Capsule" || document.getElementById('formOfDosage'+iterValue).value=="Tablet"
				|| document.getElementById('formOfDosage'+iterValue).value=="Not Applicable")){
				
				if(dosages>0){
			console.log(dosages+"***"+dsgQty+"***"+duration+"***"+durationUom);
					totQty=dosages*dsgQty*duration*durationUom;
					document.getElementById('totalQuantity'+iterValue).value=Math.round(totQty);
				}
		}else{
			//AKT-3 TAB	
			//document.getElementById('totalQuantity'+iterValue).value=1;
			if(document.getElementById('formOfDosage'+iterValue).value!="null" && document.getElementById('formOfDosage'+iterValue).value!="" ){
				//$('#totalQuantity'+iterValue).removeClass("validate[required]");
				//$('#totalQuantity'+iterValue).addClass("validate[optional]");
				if(document.getElementById('formOfDosage'+iterValue).value!="Capsule" && document.getElementById('formOfDosage'+iterValue).value!="Tablet" && document.getElementById('formOfDosage'+iterValue).value!="Not Applicable"){
					
					document.getElementById('totalQuantity'+iterValue).value=1;
					document.getElementById('totalQuantity'+iterValue).readOnly=false;
					//console.log("Hissi"+totalQty);
					if(totalQty!=""){
					}else{
						totalQty = 1;
					}
					document.getElementById('totalQuantity'+iterValue).value=Math.round(totalQty);
				
				}
			}else{
				if(dosages>0){
			console.log(dosages+"***"+dsgQty+"***"+duration+"***"+durationUom);
					totQty=dosages*dsgQty*duration*durationUom;
					document.getElementById('totalQuantity'+iterValue).value=Math.round(totQty);
				}
			}
		}
	}
function getTotalQuantityDynamicallyIPD(iterValue,dsgValue){
	    var storeId;
		var dosages=0;
		var dsgQty;
		var duration;
		var durationUom;
		var quantityOnHand;
		var totQty;
		var totalQty= document.getElementById("totalQuantity"+iterValue).value;
		console.log("===DQ dsgValue IP="+dsgValue);
		if(document.getElementById("episodeType").value=="opd"){
			    storeId = 0;
        }else if(document.getElementById("episodeType").value=="ipd"){
		        
		}
		if(document.getElementById('dosages'+iterValue).value!="null" && document.getElementById('dosages'+iterValue).value!="" ){
			
			if(document.getElementById('dosages'+iterValue).value!="ADVBYDOC"){
				$('#predescription'+iterValue).removeClass("input_field_color validate[required]");
				$('#predescription'+iterValue).addClass("input_field_color validate[optional]");
			}else{
				$('#predescription'+iterValue).removeClass("input_field_color validate[optional]");
				$('#predescription'+iterValue).addClass("input_field_color validate[required]");
			}
			
			if(document.getElementById('dosages'+iterValue).value=="OD"){
				document.getElementById('fDosage'+iterValue).value="";
				document.getElementById('sDosage'+iterValue).value="";
				document.getElementById('tDosage'+iterValue).value="";
				document.getElementById('foDosage'+iterValue).value="";
				document.getElementById('dosagePerid'+iterValue).value="";
				dosages=1;
			}else if(document.getElementById('dosages'+iterValue).value=="BD"){
				dosages=2;
				document.getElementById('fDosage'+iterValue).value="1";
				document.getElementById('sDosage'+iterValue).value="0";
				document.getElementById('tDosage'+iterValue).value="0";
				document.getElementById('foDosage'+iterValue).value="1";
				document.getElementById('dosagePerid'+iterValue).value="1-0-0-1";
			}else if(document.getElementById('dosages'+iterValue).value=="TD"){
				dosages=3;
				document.getElementById('fDosage'+iterValue).value="1";
				document.getElementById('sDosage'+iterValue).value="1";
				document.getElementById('tDosage'+iterValue).value="0";
				document.getElementById('foDosage'+iterValue).value="1";
				document.getElementById('dosagePerid'+iterValue).value="1-1-0-1";
			}else if(document.getElementById('dosages'+iterValue).value=="QD"){
				document.getElementById('fDosage'+iterValue).value="1";
				document.getElementById('sDosage'+iterValue).value="1";
				document.getElementById('tDosage'+iterValue).value="1";
				document.getElementById('foDosage'+iterValue).value="1";
				document.getElementById('dosagePerid'+iterValue).value="1-1-1-1";
				dosages=4;
			}else if(document.getElementById('dosages'+iterValue).value=="HS"){
				
				document.getElementById('fDosage'+iterValue).value="0";
				document.getElementById('sDosage'+iterValue).value="0";
				document.getElementById('tDosage'+iterValue).value="0";
				document.getElementById('foDosage'+iterValue).value="1";
				document.getElementById('dosagePerid'+iterValue).value="0-0-0-1";
				dosages=1;
			}else{
				document.getElementById('fDosage'+iterValue).value="";
				document.getElementById('sDosage'+iterValue).value="";
				document.getElementById('tDosage'+iterValue).value="";
				document.getElementById('foDosage'+iterValue).value="";
				document.getElementById('dosagePerid'+iterValue).value="";
				dosages=1;
			}
		}else{
			document.getElementById('fDosage'+iterValue).value="";
			document.getElementById('sDosage'+iterValue).value="";
			document.getElementById('tDosage'+iterValue).value="";
			document.getElementById('foDosage'+iterValue).value="";
			document.getElementById('dosagePerid'+iterValue).value="";
		}
		  dsgQty=document.getElementById('dsgQtyIP'+iterValue).value;
	           
		duration=document.getElementById('duration'+iterValue).value;
		if(document.getElementById('durationUom'+iterValue).value=="Day(s)"){
			durationUom=1;
		}else if(document.getElementById('durationUom'+iterValue).value=="Week(s)"){
			durationUom=7;
		}else if(document.getElementById('durationUom'+iterValue).value=="Month(s)"){
			durationUom=30;
		}else if(document.getElementById('durationUom'+iterValue).value=="Year(s)"){
			durationUom=365;
		}
		
		if(document.getElementById('formOfDosage'+iterValue).value!="null" && document.getElementById('formOfDosage'+iterValue).value!="" && 
		document.getElementById('dosages'+iterValue).value!="null" && document.getElementById('dosages'+iterValue).value!="" && dosages>0  &&
				(document.getElementById('formOfDosage'+iterValue).value=="Capsule" || document.getElementById('formOfDosage'+iterValue).value=="Tablet"
				|| document.getElementById('formOfDosage'+iterValue).value=="Not Applicable")){
				
				if(dosages>0){
			console.log(dosages+"***"+dsgQty+"***"+duration+"***"+durationUom);
					totQty=dosages*dsgQty*duration*durationUom;
					document.getElementById('totalQuantity'+iterValue).value=Math.round(totQty);
				}
		}else{
			//AKT-3 TAB	
			//document.getElementById('totalQuantity'+iterValue).value=1;
			if(document.getElementById('formOfDosage'+iterValue).value!="null" && document.getElementById('formOfDosage'+iterValue).value!="" ){
				//$('#totalQuantity'+iterValue).removeClass("validate[required]");
				//$('#totalQuantity'+iterValue).addClass("validate[optional]");
				if(document.getElementById('formOfDosage'+iterValue).value!="Capsule" && document.getElementById('formOfDosage'+iterValue).value!="Tablet" && document.getElementById('formOfDosage'+iterValue).value!="Not Applicable"){
					
					document.getElementById('totalQuantity'+iterValue).value=1;
					document.getElementById('totalQuantity'+iterValue).readOnly=false;
					//console.log("Hissi"+totalQty);
					if(totalQty!=""){
					}else{
						totalQty = 1;
					}
					document.getElementById('totalQuantity'+iterValue).value=Math.round(totalQty);
				
				}
			}else{
				if(dosages>0){
			console.log(dosages+"***"+dsgQty+"***"+duration+"***"+durationUom);
					totQty=dosages*dsgQty*duration*durationUom;
					document.getElementById('totalQuantity'+iterValue).value=Math.round(totQty);
				}
			}
		}
	}
	function addMonthlyMedicine(val) {//alert("=========");
									if(val) {
										var patId = document.getElementById('patientId').value;
										if(patId.length !=0  && patId!='undefined'){
											$.ajax({
												type: "POST",
												url: "ajaxAction.do?dispatch=getMonthlyMedicineList&patientId="+patId,
												dataType:"json",
												success: function(data){
													if(data.Messages.length){
														$.each(data.Messages, function(i,data){
															//patIdFromAjax=data.pcId;
															//alert("Employee Id Already Exists! ");
															
															
															if(data.dosagePerid!="null" && data.dosagePerid!=""){
																//document.getElementById('dosagePerid'+i).value=data.dosagePerid;
																monthlyMedDosagePerid=data.dosagePerid;
															}else{
																monthlyMedDosagePerid='';
															}
															if(data.dosageQty!="null" && data.dosageQty!=""){
																//document.getElementById('dosageQty'+i).value=data.dosageQty;
																monthlyMedDosageQty=data.dosageQty;
															}else{
																monthlyMedDosageQty='';
															}
															//alert(data.dosages);
															if(data.dosages!="null" && data.dosages!=""){
																//document.getElementById('dosages'+i).value=data.dosages;
																monthlyMedDosages=data.dosages;
															}else{
																monthlyMedDosages='';
															}
															if(data.duration!="null" && data.duration!=""){
																//document.getElementById('duration'+i).value=data.duration;
																monthlyMedDuration=data.duration;
															}else{
																monthlyMedDuration='';
															}
															if(data.durationUom!="null" && data.durationUom!=""){
																//document.getElementById('durationUom'+i).value=data.durationUom;
																monthlyMedDurationUom=data.durationUom;
															}else{
																monthlyMedDurationUom='';
															}
															if(data.medInsts!="null" && data.medInsts!=""){
																//document.getElementById('medInsts'+i).value=data.medInsts;
																monthlyMedMedInsts=data.medInsts;
															}else{
																monthlyMedMedInsts='';
															}
															//alert(data.route);
															if(data.route!="null" && data.route!=""){
																//document.getElementById('route'+i).value=data.route;
																monthlyMedMedRoute=data.route;
															}else{
																monthlyMedMedRoute='';
															}
															addElementsFromSearchGrid(data.materialServiceSpId,'MonthlyMedicine',monthlyMedDosagePerid,monthlyMedDosageQty,
															monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,'','');
														});
													}else{
														document.getElementById('monthlyMedAdd').checked=false;
														alert("Repeat Medicine Not Saved For This Patient");
													}
												}
											});
										}
									}else{
										if(!val){
											var i;	
											var	drugstablelength =document.getElementById('drugstablelength').value;
											for(i=drugstablelength;i>=1;i--){
												if(document.getElementById('monthMedicine'+i).checked){
													//alert("Hii");
													deleteRecordFromDrugsTableWithOutYesNo(i);
												}
											}
										}
									}
								}
								function addElementsFromSearchGrid(elementId,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp){
								
											//document.getElementById('drugId').value=elementId;
										 				$.ajax({
														type: "GET",
														url: "ajaxAction.do?dispatch=searchDrugs&term="+elementId+"&episodeId=opd",
														dataType:"json",
														 //success:function( event, ui ) {
														success: function(data){
															if(data[0]!="null"){
																
															//alert("--"+data[0].id);	
															//const txt= JSON.stringify(data[0]);
															//const obj = JSON.parse(txt);
															//alert(obj.id);
															document.getElementById('drugsID').value=data[0].id;
																checkDrugForOrder(data[0],monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,
													monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
																
															}
														}
													});
									}
									function saveUpdateMonthlyMedicine(drug,user,dosagePerid,dosageQty,dosages,duration,durationUom,medInsts,route) {
										//alert(drug);
										var drugId			=	drug;
										var userId			=	user;
										fieldName2			= 	drug;
										xmlHttp				=	GetXmlHttpObject();
										if (xmlHttp == null) {
											alert ("Your browser does not support AJAX!");
											return;
										} else {
											var url			=	"ajaxAction.do?dispatch=saveUpdateMonthlyMedicine&drugId="+drugId+"&patientId="+userId+"&dosagePerid="+dosagePerid
											+"&dosageQty="+dosageQty+"&dosages="+dosages+"&duration="+duration+"&durationUom="+durationUom+"&medInsts="+medInsts+"&route="+route;
											xmlHttp.onreadystatechange	=	matChangedForMontlyMedicine;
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
	function matChangedForMontlyMedicine() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1=="Drug Removed From Repeat Medicine"){
				document.getElementById('checkAllMed').checked=false;
			}
			if(results1 != null && results1 != "") {$('<div></div>').appendTo('body')
			    .html('<div><h6>' + results1 + '</h6></div>')
			    .dialog({
			        modal: true, // Ensures modal behavior (blocks background interaction)
			        title: 'Message',
			        zIndex: 10000, // Dialog stays on top
			        autoOpen: true,
			        width: 'auto',
			        resizable: false,
			        closeOnEscape: false, // Prevents closing with Esc key
			        draggable: false, // Prevent dragging
			        open: function(event, ui) {
			            // Add overlay to block background interaction, but allow modal interaction
			            $("body").append('<div id="dialog-overlay"></div>');
			            $("#dialog-overlay").css({
			                position: "fixed",
			                top: 0,
			                left: 0,
			                width: "100%",
			                height: "100%",
			                background: "rgba(0, 0, 0, 0.5)", // Semi-transparent background
			                zIndex: 9998 // Below the dialog
			            });

			            // Ensure dialog remains interactive (above the overlay)
			            $(".ui-dialog").css("z-index", 10000);

			            // Optionally hide the close button on the dialog (optional)
			            $(".ui-dialog-titlebar-close").hide();
			        },
			        buttons: {
			            OK: function () {
			                $(this).dialog("close"); // Close dialog on OK
			            }
			        },
			        close: function (event, ui) {
			            // Remove overlay and dialog when closing
			            $("#dialog-overlay").remove(); // Remove overlay
			            $(this).remove(); // Remove the dialog itself
			        }
			    });
}
			//document.getElementById(fieldName2).src		=	"images/unfavourite_icon.png";
			//	document.getElementById(fieldName2).onclick	=	function(event){saveUpdateMonthlyMedicine(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	
	var countEquals='';
	function saveUpdateMonthlyMedicineForCheckAll(drug,user,dosagePerid,dosageQty,dosages,duration,durationUom,medInsts,countEs) {

		var drugId			=	drug;
		var userId			=	user;
		fieldName2			= 	drug;
		countEquals			=	countEs;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=saveUpdateMonthlyMedicine&drugId="+drugId+"&patientId="+userId+"&dosagePerid="+dosagePerid
			+"&dosageQty="+dosageQty+"&dosages="+dosages+"&duration="+duration+"&durationUom="+durationUom+"&medInsts="+medInsts;
		xmlHttp.onreadystatechange	=	matChangedForMontlyMedicineForCheckAll;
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
	function matChangedForMontlyMedicineForCheckAll() {
		if (xmlHttp.readyState == 4) {

			var results1		=	xmlHttp.responseText;

			if(countEquals=='End' && results1 != null && results1 != "") {
				$('<div></div>').appendTo('body')
					.html('<div><h6>'+results1+'</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							ok: function () {
								$(this).dialog("close");
							}
						},
						close: function (event, ui) {
							$(this).remove();
						}
					});
			}
			countEquals='';
			//document.getElementById(fieldName2).src		=	"images/unfavourite_icon.png";
			//	document.getElementById(fieldName2).onclick	=	function(event){saveUpdateMonthlyMedicine(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	function checkAllMed(){
							//alert('Hi'+document.getElementById('checkAllMed').checked);
							
								var tbllen 		= 	document.orderForm.drugstablelength.value;
								var countEquals='';
								var falseRet='false';
								var alertVar=1;
									for (i1=1;i1<=tbllen;i1++){
										if(!document.getElementById('monthMedicine'+i1).checked){
											falseRet='true';
											alertVar=i1;
										}
									}	
								
									for (i=1;i<=tbllen;i++){
										if(i==tbllen || !document.getElementById('monthMedicine'+1).checked  || i==alertVar){
											countEquals='End';
										}
										if(document.getElementById('episodeType').value =='ipd'){
											if(document.getElementById('checkAllMed').checked){
												if(!document.getElementById('monthMedicine'+i).checked){
													saveUpdateMonthlyMedicineForCheckAll(document.getElementById('hdrugss'+i).value,document.getElementById("patientId").value,document.getElementById('dosagePerid'+i).value,
																document.getElementById('dsgQtyIP'+i).value,document.getElementById('dosages'+i).value,document.getElementById('duration'+i).value,document.getElementById('durationUom'+i).value,
																document.getElementById('medInsts'+i).value,countEquals);
												}
												document.getElementById('monthMedicine'+i).checked=true;
											}else{
												document.getElementById('monthMedicine'+i).checked=false;
												//alert(falseRet);
												if(falseRet=='false'){
													saveUpdateMonthlyMedicineForCheckAll(document.getElementById('hdrugss'+i).value,document.getElementById("patientId").value,document.getElementById('dosagePerid'+i).value,
																document.getElementById('dsgQtyIP'+i).value,document.getElementById('dosages'+i).value,document.getElementById('duration'+i).value,document.getElementById('durationUom'+i).value,
																document.getElementById('medInsts'+i).value,countEquals);
												}
											}
									}else{
										if(document.getElementById('checkAllMed').checked){
											if(!document.getElementById('monthMedicine'+i).checked){
												saveUpdateMonthlyMedicineForCheckAll(document.getElementById('hdrugss'+i).value,document.getElementById("patientId").value,document.getElementById('dosagePerid'+i).value,
															document.getElementById('dsgQty'+i).value,document.getElementById('dosages'+i).value,document.getElementById('duration'+i).value,document.getElementById('durationUom'+i).value,
															document.getElementById('medInsts'+i).value,countEquals);
											}
											document.getElementById('monthMedicine'+i).checked=true;
										}else{
											document.getElementById('monthMedicine'+i).checked=false;
											//alert(falseRet);
											if(falseRet=='false'){
												saveUpdateMonthlyMedicineForCheckAll(document.getElementById('hdrugss'+i).value,document.getElementById("patientId").value,document.getElementById('dosagePerid'+i).value,
															document.getElementById('dsgQty'+i).value,document.getElementById('dosages'+i).value,document.getElementById('duration'+i).value,document.getElementById('durationUom'+i).value,
															document.getElementById('medInsts'+i).value,countEquals);
											}
										}
									}
										
										
									}
								
							}
							var patOpdDrugsTable;
							function patOPDDrugsSearch(){
								var patId=document.getElementById('patientId').value;
								var patOpdDrugsTable1 = $("#patOpdDrugsDetails").dataTable();
								patOpdDrugsTable1.fnDestroy();
								patOpdDrugsTable	=	$("#patOpdDrugsDetails").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatOpdDrugs&patientId="+patId,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"oTableTools" : {
													"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
													"aButtons": [
															"xls",
															{
																"sExtends": "pdf",
																"sPdfOrientation": "landscape",
																"sPdfMessage": "Sales Material List"
															},
														]
												},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
									"iDisplayLength": 5,
									aoColumnDefs  : [
									{
												aTargets: [0],    // Column number which needs to be modified
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol) {
														//alert(oData[8]);
														// o, v contains the object and value for the column
													var b = $('<input style="margin:0" disabled name="enter'+oData[8]+oData[3]+'" id="enter'+oData[8]+oData[3]+'"  type="checkbox">');
																//inc++;
																b.on('click',function(){
																	//alert(oData[3]);
																addElementsFromSearchGrid(oData[8],'','','','','','','','',oData[1],'');
																document.getElementById('enter'+oData[8]+oData[3]).checked=false;
																	});
																$(nTd).empty();
																$(nTd).prepend(b);
												},
												sClass: 'tableCell'    // Optional - class to be applied to this table cell
											}],
									"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patOpdDrugsTable.fnGetNodes()).attr('checked',this.checked);});}
								});
								patOpdDrugsTable.fnSetColumnVis( 4, false,false );
								patOpdDrugsTable.fnSetColumnVis( 5, false,false );
								patOpdDrugsTable.fnSetColumnVis( 6, false,false );
								patOpdDrugsTable.fnSetColumnVis( 7, false,false );
								patOpdDrugsTable.fnSetColumnVis( 9, false,false );
								//patOpdDrugsTable.fnSetColumnVis( 0, false,false );
							}
							function deleteRecordFromDrugsTableWithOutYesNo(index) {
								var epdType=document.getElementById('episodeType').value;
								document.getElementById('DrugsDel' + index).onclick			=	"";
								var length  = 	document.getElementById('drugstablelength').value;
								document.getElementById("tblDrugs").deleteRow(index);
								for(var i=index+1;i<=length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('drugsSno' + i).id			=	'drugsSno' + j;
										document.getElementById('drugsSno' + j).name		=	'drugsSno' + j;
										document.getElementById('drugsSno' + j).innerHTML	=	j;
										document.getElementById('isFavDrug'+i).id			=	'isFavDrug' + j;
										document.getElementById('isFavDrug'+j).name			=	'isFavDrug' + j;
										//document.getElementsByName('fav'+i)[0].name			=	'fav' + j;
										document.getElementById('hDeptId'+i).id				=	'hDeptId' + j;
										document.getElementById('hDeptId'+j).name			=	'hDeptId' + j;
										document.getElementById('hSerGrpId'+i).id				=	'hSerGrpId' + j;
										document.getElementById('hSerGrpId'+j).name			=	'hSerGrpId' + j;
										document.getElementById('hdrugss'+i).id				=	'hdrugss' + j;
										document.getElementById('hdrugss'+j).name			=	'hdrugss' + j;
										document.getElementById('drugss'+i).id				=	'drugss' + j;
										document.getElementById('drugss'+j).name			=	'drugss' + j;
										document.getElementById('molecules' + i).id			=	'molecules' + j;
										document.getElementById('molecules' + j).name		=	'molecules' + j;
										document.getElementById('laboratory' + i).id		=	'laboratory' + j;
										document.getElementById('laboratory' + j).name		=	'laboratory' + j;
										document.getElementById('route' + i).id				=	'route' + j;
										document.getElementById('route' + j).name			=	'route' + j;
										document.getElementById('durationUom' + i).id		=	'durationUom' + j;
										document.getElementById('durationUom' + j).name		=	'durationUom' + j;
										
										var dsgValue='';
										if(epdType=='ipd'){
										dsgValue=document.getElementById('dsgQtyIP' + i).value;
										document.getElementById('dsgQtyIP' + i).id			=	'dsgQtyIP' + j;
										document.getElementById('dsgQtyIP' + j).name		=	'dsgQtyIP' + j;
										document.getElementById('dsgQtyIP' + j).onchange 	= 	function() {getTotalQuantityDynamicallyIPD(j,dsgValue),checkDosage(this.value,j)};
										document.getElementById('startTime' + i).id			=	'startTime' + j;
										document.getElementById('startTime' + j).name		=	'startTime' + j;
										}else{
											document.getElementById('dsgQty' + i).id			=	'dsgQty' + j;
										document.getElementById('dsgQty' + j).name		=	'dsgQty' + j;
										document.getElementById('dsgQty' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
										}
										document.getElementById('duration' + i).id			=	'duration' + j;
										document.getElementById('duration' + j).name		=	'duration' + j;
										if(epdType=='ipd'){
											document.getElementById('duration' + j).onchange 	= 	function() {calQuantity(this.value,j),getTotalQuantityDynamicallyIPD(j,dsgValue)};
										}else{
											document.getElementById('duration' + j).onchange 	= 	function() {calQuantity(this.value,j),getTotalQuantityDynamically(j)};
										}
										document.getElementById('dosages' + i).id			=	'dosages' + j;
										document.getElementById('dosages' + j).name			=	'dosages' + j;
										if(epdType=='ipd'){
										document.getElementById('dosages' + j).onchange 	= 	function() {getTotalQuantityDynamicallyIPD(j,dsgValue),checkDosage(this.value,j)};
										}else{
											document.getElementById('dosages' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
										}
										document.getElementById('strength' + i).id			=	'strength' + j;
										document.getElementById('strength' + j).name		=	'strength' + j;
										document.getElementById('ie' + i).id				=	'ie' + j;
										document.getElementById('ie' + j).name				=	'ie' + j;
										document.getElementById('buildMar' + i).id			=	'buildMar' + j;
										document.getElementById('buildMar' + j).name		=	'buildMar' + j;
										document.getElementById('buildMar' + j).onclick 	= 	function() {removeTimeValidation(this.value,j)};
										document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
										document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
										document.getElementById('totalQuantity' + i).id			=	'totalQuantity' + j;
										document.getElementById('totalQuantity' + j).name		=	'totalQuantity' + j;
										if(epdType=='ipd'){
										document.getElementById('totalQuantity' + j).onblur 	= 	function() {getTotalQuantityDynamicallyIPD(j,dsgValue)};
										}else{
											document.getElementById('totalQuantity' + j).onblur 	= 	function() {getTotalQuantityDynamically(j)};
										}
										document.getElementById('fDosage' + i).id			=	'fDosage' + j;
										document.getElementById('fDosage' + j).name		=	'fDosage' + j;
										document.getElementById('fDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('sDosage' + i).id			=	'sDosage' + j;
										document.getElementById('sDosage' + j).name		=	'sDosage' + j;
										document.getElementById('sDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('tDosage' + i).id			=	'tDosage' + j;
										document.getElementById('tDosage' + j).name		=	'tDosage' + j;
										document.getElementById('tDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('fiDosage' + i).id			=	'fiDosage' + j;
										document.getElementById('fiDosage' + j).name		=	'fiDosage' + j;
										document.getElementById('fiDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('foDosage' + i).id			=	'foDosage' + j;
										document.getElementById('foDosage' + j).name		=	'foDosage' + j;
										document.getElementById('foDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('errorMsg' + i).id			=	'errorMsg' + j;
										document.getElementById('errorMsg' + j).name		=	'errorMsg' + j;
										document.getElementById('predescription' + i).id	=	'predescription' + j;
										document.getElementById('predescription' + j).name	=	'predescription' + j;
										document.getElementById('medInsts' + i).id			=	'medInsts' + j;
										document.getElementById('medInsts' + j).name		=	'medInsts' + j;
										document.getElementById('dosagePerid' + i).id			=	'dosagePerid' + j;
										document.getElementById('dosagePerid' + j).name		=	'dosagePerid' + j;
										document.getElementById('formOfDosage' + i).id			=	'formOfDosage' + j;
										document.getElementById('formOfDosage' + j).name		=	'formOfDosage' + j;
										document.getElementById('monthMedicine' + i).id			=	'monthMedicine' + j;
										document.getElementById('monthMedicine' + j).name		=	'monthMedicine' + j;
										if(epdType=='ipd'){
											document.getElementById('monthMedicine' + j).onclick 	= 	function() { saveUpdateMonthlyMedicine(document.getElementById('hdrugss'+j).value,document.getElementById("patientId").value,document.getElementById('dosagePerid'+j).value,document.getElementById('dsgQtyIP'+j).value,document.getElementById('dosages'+j).value,document.getElementById('duration'+j).value,document.getElementById('durationUom'+j).value,document.getElementById('medInsts'+j).value)};
										}else{
											document.getElementById('monthMedicine' + j).onclick 	= 	function() { saveUpdateMonthlyMedicine(document.getElementById('hdrugss'+j).value,document.getElementById("patientId").value,document.getElementById('dosagePerid'+j).value,document.getElementById('dsgQty'+j).value,document.getElementById('dosages'+j).value,document.getElementById('duration'+j).value,document.getElementById('durationUom'+j).value,document.getElementById('medInsts'+j).value)};
										}document.getElementById('isMontlyMedicine' + i).id			=	'isMontlyMedicine' + j;
										document.getElementById('isMontlyMedicine' + j).name		=	'isMontlyMedicine' + j;
										document.getElementById('DrugsDel' + i).id			=	'DrugsDel' + j;
										document.getElementById('DrugsDel' + j).name		=	'DrugsDel' + j;
										document.getElementById('DrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTable(j)};
									}(i));	
								}
								document.getElementById('drugstablelength').value			=	length-1;
								if(document.getElementById('drugstablelength').value == 0) {
									document.getElementById("tblDrugs").deleteRow(0);
								}
							}
							function mycharcount(value,i){
								var maxLength=1000;
								var chrlen=value.length;
								if(chrlen>maxLength){
									 document.getElementById('predescription'+i).value = document.getElementById('predescription'+i).value.substring(0, maxLength);
								}
							}
	//Added By Srikar for mental health notes
	function getPsychiatricNotes(){
		var epType	=document.getElementById("episodeType").value;
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var tatId=document.getElementById('tatId').value;
		var length = 0;
		$('#psychiatricNoteTbl').empty();
		function sortByProperty(property) {
			return function (a, b) {
				var valA 		= a[property].split("/");
				var finalValA	=	valA[1]+'/'+valA[0]+'/'+valA[2];
				var valB 		= b[property].split("/");
				var finalValB	=	valB[1]+'/'+valB[0]+'/'+valB[2];
				var sortStatus = 0;
				if (new Date(finalValA).getTime() > new Date(finalValB).getTime()) {
					sortStatus = -1;
				} else if (new Date(finalValA).getTime() < new Date(finalValB).getTime()) {
					sortStatus = 1;
				}
				return sortStatus;
			};
		}
			/* ==========For Rest of Dynamic Notes============= */
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getPsychiatricNotes&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						var i = 0;
						var s = "";
						if(data.Notes.length){
									$.each(data.Notes, function(key,val){
										length = length+val["array"].length;
										var tbl = document.getElementById('psychiatricNoteTbl');
										var lastRow = tbl.rows.length;
																			
										//Desending rows in array by date wise
										val["array"].sort(sortByProperty('date'));
										$.each(val["array"], function(ke, va){
											var mlastRow=document.getElementById('psychiatricNoteTbl').rows.length-1;
											var tbl = document.getElementById('psychiatricNoteTbl');
											var lastRow = tbl.rows.length;
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											i++;
											var cell0 = row.insertCell(0);
											cell0.id = "psychiatricTempDesc"+i;
											var textNode = document.createTextNode(va.tempDesc);
											cell0.appendChild(textNode);
											
											var cell1 = row.insertCell(1);
											cell1.id = "psychiatricIcon"+i;
											var a = document.createElement('a');
											var el1 = document.createElement('img');
											el1.src="images/flow_text.gif";
											a.appendChild(el1);
											a.id = va.id;
											if(va.otFlag!="1" && va.tempDesc!="Hamilton Anxiety Note" && va.tempDesc!="Ageing Male's Symptoms (AMS) Questionnaire" && va.tempDesc!="Adult ADHD Self-Report(ASRS-V1.1)Sympton Checklist" && va.tempDesc!="Zung Self Rating Depression Scale" && va.tempDesc!="Hamilton Depression Rating Scale"
												&&va.tempDesc!="The Alcohol Use Disorders Identification Test: Self-Report Version"
													&&va.tempDesc!="Clinical Opiate Withdrawal Scale"
														&&va.tempDesc!="Barnes Akathisia Rating Scale (BAS)"
															&&va.tempDesc!="Liebowitz Social Phobia Symptom Scale"
															&&va.tempDesc!="Clinical Global Impression (CGI)"
																&&va.tempDesc!="Folstein Mini-Mental State Examination(MMSE)"
																	&&va.tempDesc!="Young Mania Rating Scale(YMRS)"
																		&&va.tempDesc!="Montgomery Asberg Depression Rating Scale(MADRS)"
																			&&va.tempDesc!="Brief Psychiatric Rating Scale(BPRS)"
																				&&va.tempDesc!="Yale Brown Obsessive Compulsive Scale (Y-BOCS)"
																					&&va.tempDesc!="Cognitive Fab A Frontal Assessment Battery at Bedside"
																						&&va.tempDesc!="Simpson Angus Extrapyramidal Side Effects Scale"
																							&&va.tempDesc!="BIS BAS scales Behavioral Approach System"
																								&&va.tempDesc!="Abnormal Involuntary Movement Scale(AIMS)"
																									&&va.tempDesc!="Montreal Cognitive Assessment (MOCA)"
																										&&va.tempDesc!="International HIV Dementia Scale (IHDS)"
												&& va.tempDesc!="Post OP CheckList" && va.tempDesc!="Pre OP CheckList"){
												a.href = "javascript:openNotesSFS('"+va.id+"','"+va.count+"','"+va.patientId+"','"+va.tempDesc+"');";
											}else if(va.tempDesc=="Hamilton Anxiety Note" ){
												a.href = "javascript:psychiatricHamiltonAnxietyNote('"+va.id+"');";
											}else if(va.tempDesc=="Post OP CheckList" && va.otFlag=="1"){
												a.href = "javascript:openPostOPCheckListNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Aldrete Score" && va.otFlag=="1"){
												a.href = "javascript:openAldreteScoreNotesSFS('"+va.id+"');";
											}else if(va.tempDesc=="Pre OP CheckList" && va.otFlag=="1"){
												a.href = "javascript:openPreOPCheckListSFS('"+va.id+"');";
											}else if(va.tempDesc=="Adult ADHD Self-Report(ASRS-V1.1)Sympton Checklist"){
												a.href = "javascript:adultSelfReportsNote('"+va.id+"');";
											}else if(va.tempDesc=="Ageing Male's Symptoms (AMS) Questionnaire"){
												a.href = "javascript:ageingMaleNote('"+va.id+"');";
											}else if(va.tempDesc=="Zung Self Rating Depression Scale"){
												a.href = "javascript:zungSelfNote('"+va.id+"');";
											}else if(va.tempDesc=="Hamilton Depression Rating Scale"){
												a.href = "javascript:hamiltonDepressionRatingNote('"+va.id+"');";
											}else if(va.tempDesc=="The Alcohol Use Disorders Identification Test: Self-Report Version"){
												a.href = "javascript:alcoholTestNote('"+va.id+"');";
											}else if(va.tempDesc=="Clinical Opiate Withdrawal Scale"){
												a.href = "javascript:clinicalOpiateNote('"+va.id+"');";
											}else if(va.tempDesc=="Barnes Akathisia Rating Scale (BAS)"){
												a.href = "javascript:barnessNote('"+va.id+"');";
											}else if(va.tempDesc=="Clinical Global Impression (CGI)"){
												a.href = "javascript:clinicalGlobalNote('"+va.id+"');";
											}else if(va.tempDesc=="Liebowitz Social Phobia Symptom Scale"){
												a.href = "javascript:liebowitzNote('"+va.id+"');";
											}else if(va.tempDesc=="Folstein Mini-Mental State Examination(MMSE)"){
												a.href = "javascript:folsteinNote('"+va.id+"');";
											}else if(va.tempDesc=="Young Mania Rating Scale(YMRS)"){
												a.href = "javascript:youngManiaNote('"+va.id+"');";
											}else if(va.tempDesc=="Montgomery Asberg Depression Rating Scale(MADRS)"){
												a.href = "javascript:montgomeryNote('"+va.id+"');";
											}else if(va.tempDesc=="Brief Psychiatric Rating Scale(BPRS)"){
												a.href = "javascript:briefPsychiatricNote('"+va.id+"');";
											}else if(va.tempDesc=="Yale Brown Obsessive Compulsive Scale (Y-BOCS)"){
												a.href = "javascript:yaleBrownNote('"+va.id+"');";
											}else if(va.tempDesc=="Cognitive Fab A Frontal Assessment Battery at Bedside"){
												a.href = "javascript:cognitiveFabNote('"+va.id+"');";
											}else if(va.tempDesc=="Simpson Angus Extrapyramidal Side Effects Scale"){
												a.href = "javascript:simpsonAngusNote('"+va.id+"');";
											}else if(va.tempDesc=="BIS BAS scales Behavioral Approach System"){
												a.href = "javascript:bISBASScalesNote('"+va.id+"');";
											}else if(va.tempDesc=="Abnormal Involuntary Movement Scale(AIMS)"){
												a.href = "javascript:abnormalInvoluntaryNote('"+va.id+"');";
											}else if(va.tempDesc=="Montreal Cognitive Assessment (MOCA)"){
												a.href = "javascript:montrealCognitiveNote('"+va.id+"');";
											}else if(va.tempDesc=="International HIV Dementia Scale (IHDS)"){
												a.href = "javascript:internationalHIVNote('"+va.id+"');";
											}
											
											
											
											cell1.appendChild(a);
											
											var cell2 = row.insertCell(2);
											var bold = document.createElement("b");
											bold.appendChild(document.createTextNode(va.date));
											cell2.id="psychiatricTempDate"+i;
											cell2.appendChild(bold);
											
											
										});
									});
								}
								document.getElementById('psychiatricNoteTblLength').value = length;
							
					}
				});
			
	}
	var genInsTable;
	function genInstructionsSearch(){
		var patId=document.getElementById('patientId').value;
		var genInsTable1 = $("#genInstructionDetails").dataTable();
		genInsTable1.fnDestroy();
		genInsTable	=	$("#genInstructionDetails").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchGeneralInstruction&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
			"bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
		
		aoColumnDefs  : [
				{
						"aTargets": [13],
						"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
							if(oData[13]=='delete_provision_enable'){
								var b = $('<button style="margin:0;height:25px;font-size:8pt;">Remove</button>');
								b.button();
								b.on('click',function(){
									$('#generalInstructionDynamicDiv').remove();
									$('<div id="generalInstructionDynamicDiv"></div>').appendTo('body')
										.html('<div><h6>Do you want to Remove?</h6></div>')
										.dialog({
											modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
											width: 'auto', resizable: false,
											buttons: {
												Close: function () {
													$(this).dialog("close");
												},
												Remove: function () {
													var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=deleteGeneralInstructionData", {type: "data", patientId:patId,careId:oData[12],materialServiceSpId:oData[14],success: function (data) {	}	})
													.done(function(responseText) { 
														jQuery.blockUI( { 
															theme:     true, 
															title:    'General Instruction', 
															message:  responseText, 
															timeout:   3000 
														});
														document.getElementById('instructionSave').disabled	=	false;
														genInsTable.fnDraw();
													})
													$(this).dialog("close");
												}
											},
											close: function (event, ui) {
												//$(this).remove();
											}
									});
									return false;
								});
								$(nTd).empty();
								$(nTd).prepend(b);
							} else{
								$(nTd).empty();
								$(nTd).prepend(b);
							}
						},
						
				}
			]
		
	}); //data table close
		genInsTable.fnSetColumnVis( 12, false,false );
		//genInsTable.fnSetColumnVis( 14, false,false );
	}
	var diagnosisTable;
	function diagnosisSearch(){
		var patId=document.getElementById('patientId').value;
		var diagnosisTable1 = $("#diagnosisDetails").dataTable();
		diagnosisTable1.fnDestroy();
		diagnosisTable	=	$("#diagnosisDetails").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchDiagnosis&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
			"bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
			aoColumnDefs  : [
				{
					"bUseRendered": false,
					"fnRender" : function ( oObj ) {
						return '<input type="checkbox" id=sd'+oObj.aData[1]+' onchange="addRow(this.id)"> ';
					},
					sClass: 'center', 
					"aTargets": [ 0 ],
					
				}]
		});
		diagnosisTable.fnSetColumnVis( 1, false,false );
		diagnosisTable.fnSetColumnVis( 6, false,false );
	}
	function addRow(ids){
		if(document.getElementById(ids).checked){
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Add To</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						Final: function () {
							$.ajax({
								type: "GET",
								url: "ajaxAction.do?dispatch=searchDiagnosisForClinical&id="+ids.substring(2),
								dataType:"json",
								success: function(data){
									if(data.Messages.length){
										$.each(data.Messages, function(i,data){
											if(data.code=="Others"){
												addRowToFinalTable(data.id,data.code,data.desc);
											}else{
												addRowToFinalTable(data.id,data.code+":"+data.longDesc,data.desc);
											}
										});
									}
								}
							});
							$(this).remove();
						}
					},
				
					close: function (event, ui) {
						document.getElementById(ids).checked=false;
						$(this).remove();
					}
				});
		}
	}
	function addICDLOAD(deptIdVal){
		$('#icdTable').empty();
		addRowToICDTable('others','Others');
		jQuery.blockUI({ css: { border: 'none', 
			padding: '10px', 
			backgroundColor: '#000', 
			'-webkit-border-radius': '10px', 
			'-moz-border-radius': '10px', 
			opacity: .5, 
			color: '#fff'
		} });
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getICDCodeFromAjax&searchString="+""+"&deptId="+deptIdVal,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						addRowToICDTable(data.icdID,data.icdCode+":"+data.icdDesc);
					});
				}
				jQuery.unblockUI();
			}
		});
	}
	var reffTable;
	function refferalSearch(){
		var patId=document.getElementById('patientId').value;
		var reffTable1 = $("#referralDetails").dataTable();
		reffTable1.fnDestroy();
		reffTable	=	$("#referralDetails").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchRefferals&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
			"bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
			aoColumnDefs  : [
			{
				"bUseRendered": false,
				"fnRender" : function ( oObj ) {
					return '<input type="checkbox" value='+ oObj.aData +'> ';
				},
				sClass: 'center', 
				"aTargets": [ 0 ],
				bVisible:false
				
			}],
			"fnInitComplete"  : function () {$('#check_all_ref').click( function() {$('input', reffTable.fnGetNodes()).attr('checked',this.checked);});}
		});
		reffTable.fnSetColumnVis( 7, false,false );
		reffTable.fnSetColumnVis( 8, false,false );
		reffTable.fnSetColumnVis( 9, false,false );
		reffTable.fnSetColumnVis( 10, false,false );
		reffTable.fnSetColumnVis( 11, false,false );
	}
	function bedViewSearch(){
		$('#floor').empty();
		var floorView = '';
		var patientId=document.getElementById('patientId').value;
		var episodeId = document.getElementById('episodeId').value;
		$.ajax({
				type: "GET",
				url: "clinicalSearchAction.do?dispatch=searchBedView&patientId="+patientId+"&episodeId="+episodeId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(k, v){
							nursingstation = '<div class="nursingStation"><span class="nursingTitle">'+v["nuractivityDesc"]+'</span>';
							$.each(v["catArray"], function(ke, va){
								rumRow = '<div class="category"> <fieldset>'+va["catDesc"]+'<ul>';
								$.each(va["bedArray"], function(key,val){
								var patId= val['patId'];
									if(document.getElementById('patientId').value==patId.substring(0,12)){
										bed = '<li style="height:46px"><span font size="14"  style=" font-size:9px; border: 0px solid; text-align:center; display: block; padding: 7px 0; margin: 3px 0 2px;  position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><a catid="'+va['catId']+'" bid="'+val['bedId']+'" class="I" title="'+val['patName']+""+val['patId']+'"></a></li>';
									}else{
										bed = '<li style="height:46px"><span font size="14"  style=" font-size:9px; border: 0px solid; text-align:center; display: block; padding: 7px 0; margin: 3px 0 2px;  position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><a catid="'+va['catId']+'" bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['patName']+""+val['patId']+'"></a></li>';
									}
									
									rumRow += bed;
								});
								rumRow += '</ul></fieldset></div>';
								nursingstation += rumRow
							});
							floorView += nursingstation+"</div>";
						});
						$('#floor').html(floorView);
						if(floorView != ""){
							$('#bed_status_details').css('display','table-row');
						}
					}	
				}
		});
	}
	//}
	
	
	//Prescription link start here
	window.linked = false;
async function prescriptionLinkLab() {
	if (window.linked) return false;
	window.linked = true;
				console.log("episode==="+document.getElementById("visit").innerHTML+"==="+"patId==="+document.getElementById("patId").innerHTML+"==="+"patName==="+document.getElementById("abhaName").value+"==="+"gender==="+document.getElementById("gender").innerHTML+"==="+"FullYear==="+document.getElementById("FullYear").value+"==="+"abhaAddress"+document.getElementById("abhaAddress").innerHTML+"==="+"abhaNumber==="+document.getElementById("abhaNumber").innerHTML);
	if(document.getElementById('BooleanFlag').value != "true"&& (document.getElementById("abhaAddress").innerHTML !='' ||  document.getElementById("abhaNumber").innerHTML !='')){
	if(document.getElementById("adbmM2Prescription").checked == true )
	{
		const records = [
		{
			id: "PS"+document.getElementById("visit").innerHTML,
			title: "Prescription",
		}
		]
		const patient = {
			id: document.getElementById("patId").innerHTML,
			name: document.getElementById("abhaName").value,
			gender: document.getElementById("gender").innerHTML,
			birthYear: document.getElementById("FullYear").value,
			abhaAddress: document.getElementById("abhaAddress").innerHTML,
			abhaNumber: document.getElementById("abhaNumber").innerHTML
		}

		const link = await wrapr.linkRecord('Records for '+formatDate(new Date()), patient, records, 'Prescription');
    
		if (link.status === false) {
			alert("Unable to link Record");
		}

	} else{
		const deeplink = await wrapr.deeplinkRecord(document.getElementById("phoneNo").value);
		if (deeplink.status === false) {
			alert("Unable to deep link Record");
		}
	}
}	
}
//Prescription link end here
	function updatePatientName(name,fieldName,charLength) {
        const patNameLabel = document.getElementById(fieldName);
        if (name.length > charLength) {
            patNameLabel.textContent = name.substring(0, charLength) + '...';
            patNameLabel.setAttribute('title', name);
        } else {
            patNameLabel.textContent = name;
            patNameLabel.setAttribute('title', name);
        }
    }