<html>
    <head>
        <title>..:: Neura - Material Master SFS ::..</title>
		
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		
		<script src="webcam_files/default.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<style>
			.ui-autocomplete-loading {
				background: white url('images/waitloader.gif') right center no-repeat;
			}
		</style>
		
        <script type="text/javascript"> 
		
			
			function resetServiceValues(){
				document.getElementById("material").value='';
				document.getElementById("material").readOnly=false;
			}
			
			$('#add').live('click', function (event){
				if(document.getElementById("matTblLength").value>0){
					var len	=	document.getElementById("matTblLength").value;
					for(var i=1;parseInt(i)<=parseInt(len);i++){
						document.getElementById("materialTbl").deleteRow(1);
					}
					document.getElementById("matTblLength").value=0;
				}
				if(document.getElementById("material").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Drugs Change', 
						message:  'Please Select Drug', 
						timeout:   2000 
					});
				}else{
					var flag	=	0;
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getSpPharmacyStockIPD&id="+document.getElementById("materialID").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,small){
									$.each(small, function(property, cheif) {
										if(property=="drugsArray"){
											if(cheif.length){
												$.each(cheif, function(s,data){
												//console.log("property----"+property);
													flag	=	1;
													addRowToMaterialTable1(data);
												});	
											}
										}
									});	
								});
							}
							if(flag==0){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Drugs Change', 
									message:  'No such Drug in Storage Location', 
									timeout:   2000 
								});
							}
						}
					});
				}
				document.getElementById("material").value=='';
			});
			
			function addRowToMaterialTable1(data){
				var tbl 		= document.getElementById('materialTbl');
				var iteration	= tbl.rows.length;	
				
				var row = tbl.insertRow(iteration);
				
				/*var e = document.getElementById("dietItem");
				var str = e.options[e.selectedIndex].text;*/
						
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="materialName"+iteration;
				el0.name="materialName"+iteration;
				var textNode = document.createTextNode(data.product);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="materialDesc"+iteration;
				el1.name="materialDesc"+iteration;
				var textNode = document.createTextNode(data.drugName);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="batch"+iteration;
				el2.name="batch"+iteration;
				var textNode = document.createTextNode(data.batchNo);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="expDate"+iteration;
				el3.name="expDate"+iteration;
				var textNode = document.createTextNode(data.expDate);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('div');
				el4.name = 'quantOnHand' + iteration;
				el4.id 	= 'quantOnHand' + iteration;
				var textNode = document.createTextNode(data.stock);
				el4.appendChild(textNode);
				cell4.appendChild(el4);
				
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('div');
				el5.name = 'price' + iteration;
				el5.id 	= 'price' + iteration;
				var textNode = document.createTextNode(data.mrp);
				el5.appendChild(textNode);
				
				var el5h = document.createElement('input');
				el5h.type="hidden";
				el5h.name = 'vatP' + iteration;
				el5h.id 	= 'vatP' + iteration;
				el5h.value	=	data.vatPer;
				
				var el51h = document.createElement('input');
				el51h.type="hidden";
				el51h.name = 'plant' + iteration;
				el51h.id 	= 'plant' + iteration;
				el51h.value	=	data.plant;
				
				var el52h = document.createElement('input');
				el52h.type="hidden";
				el52h.name = 'store' + iteration;
				el52h.id 	= 'store' + iteration;
				el52h.value	=	data.storageLoc;
				
				cell5.appendChild(el5h);
				cell5.appendChild(el51h);
				cell5.appendChild(el52h);
				cell5.appendChild(el5);
				
				var cell7 = row.insertCell(6);
				var el7 = document.createElement('img');
				el7.id = iteration;
				el7.name = 'del'+iteration;
				el7.src="images/addRow.png";
				el7.onclick = function(event){addRecordToParentTable(event.target.id)};
				cell7.appendChild(el7);
				
				document.getElementById("matTblLength").value=iteration;	
			}
			//added by balu
			var totStockAdded	=	0;
			function addRecordToParentTable (index){
				
				totHits		=	totHits+1;
				var val1	=	document.getElementById("materialName"+index).innerHTML;
				var val2	=	document.getElementById("materialDesc"+index).innerHTML;
				var val3	=	document.getElementById("batch"+index).innerHTML;
				var val4	=	document.getElementById("expDate"+index).innerHTML;
				var val5	=	document.getElementById("quantOnHand"+index).innerHTML;
				var val6	=	document.getElementById("price"+index).innerHTML;
				var val7	=	document.getElementById("vatP"+index).value;
				var val8	=	document.getElementById("plant"+index).value;
				var val9	=	document.getElementById("store"+index).value;
				document.getElementById(index).onclick=false;
				//alert("balubatch"+val2);
				//alert("balumatname"+val1);
				window.opener.updatePharmacyRowsFromPopup(val1,val2,val3,val4,val5,val6,k,prevMatId);
				self.close();
				
				
				/* if((parseInt(val5)>=parseInt(window.opener.document.getElementById("drugQty"+k).value)) && totHits==1){
					window.opener.document.getElementById("modifyDrug"+k).disabled	=	true;
					window.opener.updatePharmacyRowsFromPopup(val1,val2,val3,val4,val5,val6,val7,val8,val9,k);
					self.close();
				}else{
					totStockAdded	=	parseInt(totStockAdded)	+	parseInt(val5);
					document.getElementById("matClear").disabled	=	true;
					document.getElementById("add").disabled	=	true;
					if(totHits==1){
						//update
						window.opener.document.getElementById("modifyDrug"+k).disabled	=	true;
						window.opener.updatePharmacyRowsFromPopup(val1,val2,val3,val4,val5,val6,val7,val8,val9,k);
					}else{
						//add
						window.opener.addPharmacyRowsFromPopup(val1,val2,val3,val4,val5,val6,val7,val8,val9,k);
					}
					if(parseInt(totStockAdded)>=parseInt(window.opener.document.getElementById("drugQty"+k).value)){
						self.close();
					}
				} */
				//deleteRecordFromMaterialTable(index);
			}
			
			function deleteRecordFromMaterialTable(event) {
				var index= event;
				//alert(index);
				var tbl 		= 	document.getElementById('materialTbl');
				var length  	= 	tbl.rows.length;
				if(length>1){
					document.getElementById("materialTbl").deleteRow(index);
					for(var i=parseInt(index)+1;i<length;i++) {
						(function(i) {
							var j	=	i-1;
							document.getElementById('materialName' + i).id				=	'materialName' + j;
							document.getElementById('materialName' + j).name			=	'materialName' + j;
							document.getElementById('materialDesc' + i).id				=	'materialDesc' + j;
							document.getElementById('materialDesc' + j).name			=	'materialDesc' + j;
							
							document.getElementById('expDate' + i).id					=	'expDate' + j;
							document.getElementById('expDate' + j).name					=	'expDate' + j;
							
							document.getElementById('batch' + i).id						=	'batch' + j;
							document.getElementById('batch' + j).name					=	'batch' + j;
							
							document.getElementById('price' + i).id						=	'price' + j;
							document.getElementById('price' + j).name					=	'price' + j;
							document.getElementById('vatP' + i).id						=	'vatP' + j;
							document.getElementById('vatP' + j).name					=	'vatP' + j;
							document.getElementById('quantOnHand' + i).id				=	'quantOnHand' + j;
							document.getElementById('quantOnHand' + j).name				=	'quantOnHand' + j;
							document.getElementById('plant' + i).id						=	'plant' + j;
							document.getElementById('plant' + j).name					=	'plant' + j;
							document.getElementById('store' + i).id						=	'store' + j;
							document.getElementById('store' + j).name					=	'store' + j;
							document.getElementById(i).id								=	j;
							document.getElementById(j).name								=	'del' + j;
							document.getElementById(j).onclick							=	function(event){addRecordToParentTable(event.target.id)};
						}(i));
					}
					document.getElementById('matTblLength').value					=	length-2;
				}
							
			}
			var totHits=0;
			var k,l,prevMatId;
			$(document).ready(function(){
				totHits=0;
				$("#saveForm").validationEngine();
				k	=	'<%=request.getParameter("iteration")%>'
				prevMatId ='<%=request.getParameter("prevmatId")%>'
				//l=      '<%=request.getParameter("basicMaterialDesc")%>'
				//alert("prevMatId"+prevMatId);
				//document.getElementById("genericName1").value=	window.opener.document.getElementById("genericName"+k).value;
				document.getElementById("basicMaterialDesc1").value=	window.opener.document.getElementById("basicMaterialDesc"+k).value;
				//document.getElementById("materialID").value=	window.opener.document.getElementById("materialID").value;
				
				
			  //alert("hi");
			  //alert("hione"+document.getElementById("basicMaterialDesc1").value);
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#material" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchTempIpdOpdPharmacyOne&basicMaterialDesc="+encodeURIComponent(document.getElementById("basicMaterialDesc1").value),
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
						},		
					select: function( event, ui ) {
						$(" #materialID").val( ui.item.drugsId );
						$(" #material").val( ui.item.drugs );
						document.getElementById("material").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("material").value='';
							document.getElementById("materialID").value='';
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
					.append( "<a>" + item.drugs + "-" + item.genericName +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Drugs Search</h3>    
				</div>
				<form id="searchForm" name="searchForm">
					<table>
						<tr>
							<td width="50%" align="right">
								Drugs
							</td>
							<td>
								<input type="text" id="material" name="material" class="input_field_medium validate[required]" value=""/>
								<input type="hidden" id="materialID" name="materialID" class="input_field_medium validate[required]" value=""/>
								<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues()"/>
								<input type="button" id="add" name="add" value="Add" />
							</td>
						</tr>
					</table>
					<table id="materialTbl" width="100%">
						<thead>
							<tr class="hder" >
								<th>Material ID</th>
								<th>Description</th>
								<th>Batch</th>
								<th>Expiry Date</th>
								<th>Stock</th>
								<th>Price</th>
								<th>Add</th>
							</tr>
						</thead>
						<input name="matTblLength" id="matTblLength" type="hidden" value="0" />
					</table>
					<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="materialId" id="materialId"/>
						<input type="hidden" name="basicMaterialDesc1" id="basicMaterialDesc1" />						
					</div>
				</form>
			</div>
		</div>
    </body>
</html>	