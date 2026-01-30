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
			
			function resetServiceValues(){
				document.getElementById("material").value='';
				document.getElementById("materialName").value='';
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
						title:    'General Order', 
						message:  'Please Select Material', 
						timeout:   2000 
					});
				}else{
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getmaterialDetailsForConsumption&material="+document.getElementById("material").value+"&store="+document.getElementById("storeId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									addRowToMaterialTable1(data);
								});
							}else{
								jQuery.blockUI( { 
									theme:     true, 
									title:    'General Order', 
									message:  'Material is Not There In This Store', 
									timeout:   2000 
								});
							}
						}
					});
				}
				document.getElementById("material").value=='';
				document.getElementById("materialName").value=='';
			});
			
			function addRowToMaterialTable1(data){
				var tbl 		= document.getElementById('materialTbl');
				var iteration	= tbl.rows.length;	
				
				var row = tbl.insertRow(iteration);
				
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="materialName"+iteration;
				el0.name="materialName"+iteration;
				var textNode = document.createTextNode(data.matId);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="materialDesc"+iteration;
				el1.name="materialDesc"+iteration;
				var textNode = document.createTextNode(document.getElementById("materialName").value);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="UOM"+iteration;
				el2.name="UOM"+iteration;
				var textNode = document.createTextNode(data.uom);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="batch"+iteration;
				el3.name="batch"+iteration;
				var textNode = document.createTextNode(data.batchNo);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('div');
				el4.name = 'quantOnHand' + iteration;
				el4.id 	= 'quantOnHand' + iteration;
				var textNode = document.createTextNode(data.quant);
				el4.appendChild(textNode);
				
				var el5 = document.createElement('input');
				el5.type="hidden";
				el5.id="matPlant"+ iteration;
				el5.name="matPlant"+ iteration;
				el5.value=data.plant;
				
				var el6 = document.createElement('input');
				el6.type="hidden";
				el6.id="matStore"+ iteration;
				el6.name="matStore"+ iteration;
				el6.value=data.store;
				
				cell4.appendChild(el4);
				cell4.appendChild(el5);
				cell4.appendChild(el6);
				
				var cell5 = row.insertCell(5);
				var el8=document.createElement("div");
				el8.id="mfgDate"+iteration;
				el8.name="mfgDate"+iteration;
				var textNode = document.createTextNode(data.mfgDate);
				el8.appendChild(textNode);
				cell5.appendChild(el8);
				
				var cell6 = row.insertCell(6);
				var el9=document.createElement("div");
				el9.id="expDate"+iteration;
				el9.name="expDate"+iteration;
				var textNode = document.createTextNode(data.expDate);
				el9.appendChild(textNode);
				cell6.appendChild(el9);
				
				var cell8 = row.insertCell(7);
				var el10=document.createElement("div");
				el10.id="mrp"+iteration;
				el10.name="mrp"+iteration;
				var textNode = document.createTextNode(data.mrp);
				el10.appendChild(textNode);
				cell8.appendChild(el10);
				
				var cell7 = row.insertCell(8);
				var el7 = document.createElement('img');
				el7.id = iteration;
				el7.name = 'del'+iteration;
				el7.src="images/addRow.png";
				el7.onclick = function(event){addRecordToParentTable(event.target.id)};
				cell7.appendChild(el7);
				
				document.getElementById("matTblLength").value=iteration;	
			}
			
			function addRecordToParentTable (index){
				var val1	=	document.getElementById("materialName"+index).innerHTML;
				var val2	=	document.getElementById("materialDesc"+index).innerHTML;
				var val3	=	document.getElementById("UOM"+index).innerHTML;
				var val4	=	document.getElementById("batch"+index).innerHTML;
				var val5	=	document.getElementById("quantOnHand"+index).innerHTML;
				var val6	=	document.getElementById("matPlant"+index).value;
				var val7	=	document.getElementById("matStore"+index).value;
				var val8	=	document.getElementById("mfgDate"+index).innerHTML;
				var val9	=	document.getElementById("expDate"+index).innerHTML;
				var val10	=	document.getElementById("mrp"+index).innerHTML;
				document.getElementById(index).onclick=false;
				window.opener.addRowToMaterialTable(val1,val2,val3,val4,val5,val6,val7,val8,val9,val10);
				deleteRecordFromMaterialTable(index);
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
							
							document.getElementById('UOM' + i).id						=	'UOM' + j;
							document.getElementById('UOM' + j).name						=	'UOM' + j;
							
							document.getElementById('batch' + i).id						=	'batch' + j;
							document.getElementById('batch' + j).name					=	'batch' + j;
							
							document.getElementById('matPlant' + i).id					=	'matPlant' + j;
							document.getElementById('matPlant' + j).name				=	'matPlant' + j;
							document.getElementById('matStore' + i).id					=	'matStore' + j;
							document.getElementById('matStore' + j).name				=	'matStore' + j;
							document.getElementById('quantOnHand' + i).id				=	'quantOnHand' + j;
							document.getElementById('quantOnHand' + j).name				=	'quantOnHand' + j;
							document.getElementById('mfgDate' + i).id					=	'mfgDate' + j;
							document.getElementById('mfgDate' + j).name					=	'mfgDate' + j;
							document.getElementById('expDate' + i).id					=	'expDate' + j;
							document.getElementById('expDate' + j).name					=	'expDate' + j;
							document.getElementById('mrp' + i).id						=	'mrp' + j;
							document.getElementById('mrp' + j).name						=	'mrp' + j;
							document.getElementById(i).id								=	j;
							document.getElementById(j).name								=	'del' + j;
							document.getElementById(j).onclick							=	function(event){addRecordToParentTable(event.target.id)};
							
						}(i));
					}
					document.getElementById('matTblLength').value					=	length-2;
				}
							
			}
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				document.getElementById("storeId").value	=	window.opener.document.getElementById('fromStore').value;
				//alert(document.getElementById("storeId").value);
			});
			
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material For Indent</h3>    
				</div>
				<form id="searchForm" name="searchForm" >
					<table>
						<tr>
							<td width="50%" align="right">
								Materials
							</td>
							<td>
								<input type="text" id="material" name="material" class="input_field_medium validate[required]" value=""/>
								<input type="hidden" name="materialName" id="materialName"/>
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
								<th>UOM</th>
								<th>Batch</th>
								<th>Quantity On Hand</th>
								<th>Mfg Date</th>
								<th>Exp Date</th>
								<th>Price</th>
								<th>Add</th>
							</tr>
						</thead>
						<input name="matTblLength" id="matTblLength" type="hidden" value="0" />
					</table>
					<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="materialId" id="materialId"/>
						<input type="hidden" name="storeId" id="storeId" />						
					</div>
				</form>
			</div>
		</div>
    </body>
</html>	