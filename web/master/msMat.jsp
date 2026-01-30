<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialStoreTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterTestgroupTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialGeneralTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialMrpTbl"%>
<%@ page import="com.cgsl.neura.bean.ConversionFactorTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialServiceRadiologyTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterTestTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialPharmacyTbl"%> 
<%@ page import="com.cgsl.neura.bean.MasterHsnGroupTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl" scope="page"/>
<jsp:useBean id="storeForm" class="com.cgsl.neura.bean.MasterMaterialStoreTbl" scope="page"/>
<jsp:useBean id="labTestGrpForm" class="com.cgsl.neura.bean.MasterTestgroupTbl" scope="page"/>
<jsp:useBean id="genForm" class="com.cgsl.neura.bean.MasterMaterialGeneralTbl" scope="page"/>
<jsp:useBean id="mrpForm" class="com.cgsl.neura.bean.MasterMaterialMrpTbl" scope="page"/>
<jsp:useBean id="conForm" class="com.cgsl.neura.bean.ConversionFactorTbl" scope="page"/>
<jsp:useBean id="radForm" class="com.cgsl.neura.bean.MasterMaterialServiceRadiologyTbl" scope="page"/>
<jsp:useBean id="labTestForm" class="com.cgsl.neura.bean.MasterTestTbl" scope="page"/>
<jsp:useBean id="pharmacyForm" class="com.cgsl.neura.bean.MasterMaterialPharmacyTbl" scope="page"/>
<jsp:useBean id="hsnForm" class="com.cgsl.neura.bean.MasterHsnGroupTbl" scope="page"/>

	<head>
	<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
	<script type="text/javaScript" src="js/ajax.js"></script>
    <script>
	
	        <%	TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			//Hashtable uomHt		= 	util.getUOMList();%>	
	
	        function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value							=	target;
			}
	        function checkQuote() {
	        	if(event.keyCode == 92) {//double quotes
						event.keyCode = 0;
						return false;
					}
					if(event.keyCode == 39) {//single quotes
						event.keyCode = 0;
						return false;
					}
			}
	        function checkQuoteMaterialName() {
	        	if(event.keyCode == 13 || event.keyCode == 35 || event.keyCode == 64) {//double quotes
						event.keyCode = 0;
						return false;
				}
			}
			function displayData(val,flag,updateFlag) {
				$('#saveForm').validationEngine('hideAll');
				if(val==19){
						$('#bloodGroup').addClass("validate[required]");
						$('.bloodGrpId').append("<span class='mandatory'>*</span>");
					}else{
						$('#bloodGroup').removeClass("validate[required]");
                        $('.bloodGrpId span').remove();
					}
				var location	= 	document.getElementById("locationId").value;
				if(location == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Material Master', 
						message:  'Please Select location First', 
						timeout:   2000 
					});
					document.getElementById("materialGroup").options[document.getElementById("materialGroup").selectedIndex].selected	=	false;
					return false;
				}
				if(val == 38 || val == 20 || val==216) {		// radiology & cardiology &Nuclear Medicine
					if(updateFlag != "") {
					
					}else{
						document.getElementById("mtposMaraAll").value  = "LEIS";
					}
				    
					document.getElementById("generalTable").style.display 	= 	"none";
					document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"table";
					if(val==38){
						document.getElementById("rad").style.display 			= 	"table-cell";
						document.getElementById("modalityDropDown").style.display = 'table-row';
						document.getElementById("card").style.display 			= 	"none";
						document.getElementById("nmd").style.display 			= 	"none";

					}else if(val==20){						
						document.getElementById("rad").style.display 			= 	"none";
						document.getElementById("modalityDropDown").style.display = 'none';
						document.getElementById("card").style.display 			= 	"table-cell";
						document.getElementById("nmd").style.display 			= 	"none";
					}else{						
						document.getElementById("rad").style.display 			= 	"none";
						document.getElementById("card").style.display 			= 	"none";
						document.getElementById("modalityDropDown").style.display = 'none';
						document.getElementById("nmd").style.display 			= 	"table-cell";
					}
					
					document.getElementById("purchaseTable").style.display 	= 	"none";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("MrpTable").style.display 		= 	"none";
					document.getElementById("cssdRow").style.display 		= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
				} else if(val == 1003) {	// Banking Services
					document.getElementById("generalTable").style.display 	= 	"table";
					document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"none";
					//document.getElementById("purchaseTable").style.display 	= 	"table";
					document.getElementById("pharmacyTable").style.display 	= 	"table";
					document.getElementById("MrpTable").style.display 		= 	"table";
					document.getElementById("cssdRow").style.display 		= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
					getSelectedSubStores('listOfSubStores','subStores'); // to display central store
				} else if(val == 29 || val == 19 ) {	// laboratory / Blood Bank / Cardiology
					if(updateFlag != "") {
						
					}else{
						document.getElementById("mtposMaraAll").value  = "LEIS";
					}
					
					document.getElementById("generalTable").style.display 	= 	"none";
					document.getElementById("labTable").style.display 		= 	"table";
					document.getElementById("radTable").style.display 		= 	"none";
					document.getElementById("purchaseTable").style.display 	= 	"none";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("MrpTable").style.display 		= 	"none";
					document.getElementById("cssdRow").style.display 		= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
					if(val == 29){
						if(updateFlag != "") {
							
						}else{
							document.getElementById("test2").disabled  		= 	false; 
							document.getElementById("test3").disabled  		= 	false;
						}
					}else {
						document.getElementById("test1").click();
						document.getElementById("test2").disabled  		= 	true; 
						document.getElementById("test3").disabled  		= 	true;
					}
				} else if(val == 1005 || val == 1008 || val == 1009) {		// Consumables / Dietary / House Keeping
					document.getElementById("generalTable").style.display 	= 	"table";
					document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"none";
					//document.getElementById("purchaseTable").style.display 	= 	"table";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("MrpTable").style.display 		= 	"table";
					document.getElementById("cssdRow").style.display 		= 	"none";
					if(val == 1008) {		// Dietary
						document.getElementById("calory1").style.display 	= 	"table-cell";
						document.getElementById("calory2").style.display 	= 	"table-cell";
					} else {
						document.getElementById("calory1").style.display 	= 	"none";
						document.getElementById("calory2").style.display 	= 	"none";
					}
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
					getSelectedSubStores('listOfSubStores','subStores'); // to display central store
				} else if(val == 1006) {	// CSSD
					document.getElementById("generalTable").style.display 	= 	"table";
					document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"none";
					//document.getElementById("purchaseTable").style.display 	= 	"table";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("MrpTable").style.display 		= 	"table";
					document.getElementById("cssdRow").style.display 		= 	"table-row";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
					getSelectedSubStores('listOfSubStores','subStores'); // to display central store
				} else if(val == 1011 || val == 1012 || val == 1013) {	// Procedures / Surgical Procedures / Package
					document.getElementById("generalTable").style.display 	= 	"none";
					document.getElementById("labTable").style.display 		= 	"none";  
					
					document.getElementById("radTable").style.display 		= 	"none";
					document.getElementById("purchaseTable").style.display 	= 	"none";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("MrpTable").style.display 		= 	"none";
					document.getElementById("cssdRow").style.display 		= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"table-cell";
					document.getElementById("bom2").style.display 			= 	"table-cell";
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
				} else if(val == 166){//Pharmacy
					//MaterialType=ZPHA
					if(updateFlag != "") {
						
					} else {
						document.getElementById("mtposMaraAll").value  = "NORM";
					}
					document.getElementById("generalTable").style.display 	= 	"none";
					document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"none";
					//document.getElementById("purchaseTable").style.display 	= 	"table";
					document.getElementById("pharmacyTable").style.display 	= 	"table";
					//document.getElementById("pharmacyTable1").style.display = 	"table";
					document.getElementById("MrpTable").style.display 		= 	"none";
					document.getElementById("cssdRow").style.display 		= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
				} else if(val == 217){ //HealthCheckPackages
					
					if(updateFlag != "") {
						document.getElementById("mtposMaraAll").value  = "ERLA";
					} else {
						document.getElementById("mtposMaraAll").value  = "ERLA";
					}
					document.getElementById("generalTable").style.display 	= 	"none";
					document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"none";
					document.getElementById("purchaseTable").style.display 	= 	"none";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("MrpTable").style.display 		= 	"none";
					document.getElementById("cssdRow").style.display 		= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
					document.getElementById("billHead").value	            = 	"8";
				}else {
					document.getElementById("generalTable").style.display 	= 	"none";
					document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"none";
					document.getElementById("purchaseTable").style.display 	= 	"none";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("MrpTable").style.display 		= 	"none";
					document.getElementById("cssdRow").style.display 		= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
				}
				// making store selction after selecting material group
				if(flag == 0) {  // 0 in save , 1 in update
					document.getElementById("subStores").selectedIndex 		= 	-1;
				}
				var ptype = document.getElementById("materialGroup").value;
				if(ptype==166)
				{
					$('.emd').append("<span class='mandatory'>*</span>");
					$('#hsnGrpId').removeClass("validate[optional]");
					$('#hsnGrpId').addClass("validate[required]");
				}else{
					 $('.emd span').remove();
					 $('#hsnGrpId').addClass("validate[optional]");
				}
				if(val == 29){
					$('.mand span').remove();
					$('.mand').append("<span class='mandatory'>*</span>");
					$('#laboratoryMaterialId').removeClass("validate[optional]");
					$('#laboratoryMaterialId').addClass("validate[required]");
				}else{
					$('.mand span').remove();
					$('#laboratoryMaterialId').addClass("validate[optional]");
					$('#laboratoryMaterialId').removeClass("validate[required]");
				}
			}
			
			function displayTestRow(value) {
				//alert("---displayTestRow---"+value);
				if(value == "Test Group") {
					document.getElementById("panelRowID3").style.display 		= 	"table-row";
					document.getElementById("panelRowID2").style.display 		= 	"table-row";
					document.getElementById("panelRowID1").style.display 		= 	"table-row"; 
					document.getElementById("panelRowID4").style.display 		= 	"table-row"; 
					document.getElementById("panelRowID0").style.display 		= 	"table-row";
					document.getElementById("bloodGrouprow").style.display 		= 	"none";
					document.getElementById("mtposMaraAll").value  = "ZER1";
				} else if(value == "Test Panel") {
					document.getElementById("panelRowID0").style.display 		= 	"none";
					document.getElementById("bloodGrouprow").style.display 		= 	"none";
					document.getElementById("panelRowID3").style.display 		= 	"none";
					document.getElementById("panelRowID2").style.display 		= 	"none";
					document.getElementById("panelRowID1").style.display 		= 	"none";
					document.getElementById("panelRowID4").style.display 		= 	"none";
					document.getElementById("mtposMaraAll").value  = "ZLEI";
				}else {
					document.getElementById("panelRowID3").style.display 		= 	"table-row";
					document.getElementById("panelRowID2").style.display 		= 	"table-row";
					document.getElementById("panelRowID1").style.display 		= 	"table-row";
					document.getElementById("panelRowID4").style.display 		= 	"table-row"; 
					document.getElementById("panelRowID0").style.display 		= 	"table-row";
					document.getElementById("bloodGrouprow").style.display 		= 	"table-row";					
					document.getElementById("mtposMaraAll").value  = "LEIS";
				}
			}
			
			
			function getSelectedSubStores(selectCount,optionList) {
				//alert(selectCount);
				var matGroup	= 	document.getElementById("materialGroup").value;
				//alert(matGroup);
				if(matGroup == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Material Master', 
						message:  'Please Select Material Group First', 
						timeout:   2000 
					});
					document.getElementById("subStores").options[document.getElementById("subStores").selectedIndex].selected	=	false;
					return false;
				}
				document.getElementById(selectCount).value	=	"";
				var count 		= 	1;
				var list 		=	new Array();
				var obj 		= 	document.getElementById(optionList);
				deleteRowFromSubStoreTable();
				var flag 		= 	true;
				if(obj.options.length == 0) {
					//alert("one");
					if(flag) {
						if(document.getElementById('centralStore').value != "") {
							addRowToSubStoreTable(document.getElementById('centralStore').value);
							list[0]		=	document.getElementById('centralStoreId').value;
						}
					}
					flag 	=	false;
				}
				for(var i=0;i< obj.options.length;i++) {
					if(obj.options[i].selected) {
						if(flag) {
							if(document.getElementById('centralStore').value != "") {
								addRowToSubStoreTable(document.getElementById('centralStore').value);
								list[0]		=	document.getElementById('centralStoreId').value;
							}
						}
						flag 	=	false;
					}
				}
				for(var i=0;i< obj.options.length;i++) {
					if(obj.options[i].selected) {
						if(obj.options[i].value != "") {
							list[count]		= 	obj.options[i].value;
							var stateValue 	= 	obj.options[i].text;
							addRowToSubStoreTable(stateValue);
							count++;
						}
					} else {
						if(flag) {
							if(document.getElementById('centralStore').value != "") {
								addRowToSubStoreTable(document.getElementById('centralStore').value);
								list[0]		=	document.getElementById('centralStoreId').value;
							}
							flag 			= 	false;
						}	
					}
				}
				document.getElementById(selectCount).value	=	list;
				//alert(list);
				if(list == "") {
					document.getElementById("subStoreTable").style.display 		= 	"none";
				} else {
					if( matGroup == 1003 || matGroup == 1005 || matGroup == 1006 || matGroup == 1008 || matGroup == 1009) {
						document.getElementById("subStoreTable").style.display 	= 	"table";
					}	
				}
			}
			
			function deleteRowFromSubStoreTable() {
				var mlastRow	=	document.getElementById('subStoreTable').rows.length-1;
				var tbl 		= 	document.getElementById('subStoreTable');
				while(mlastRow>1) {
					tbl.deleteRow(mlastRow);
					mlastRow--;
				}
			}
			
			function addRowToSubStoreTable(storeName) {
				var mlastRow	=	document.getElementById('subStoreTable').rows.length-1;
				var tbl 		= 	document.getElementById('subStoreTable');
				var lastRow 	= 	tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration 	= 	lastRow-1;
				var row 		= 	tbl.insertRow(lastRow);
				var cell1 		= 	row.insertCell(0);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.name 		= 	'subStoreDesc' + iteration;
				el1.id 			= 	'subStoreDesc' + iteration;
				el1.className	=	'input_field_medium';
				el1.value		=	storeName;
				el1.readOnly	=	true;
				cell1.appendChild(el1);
				var cell2 		= 	row.insertCell(1);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.className	=	'input_field_medium validate[custom[onlyNumbers],maxSize[5]]';
				el1.name 		= 	'storeReorderLevel' + iteration;
				el1.id 			= 	'storeReorderLevel' + iteration;
				cell2.appendChild(el1);
				var cell3 		= 	row.insertCell(2);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.className	=	'input_field_medium validate[custom[onlyNumbers],maxSize[5]]';
				el1.name 		= 	'replishmentQuality' + iteration;
				el1.id 			= 	'replishmentQuality' + iteration;
				cell3.appendChild(el1);
				var cell4 		= 	row.insertCell(3);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.className	=	'input_field_medium validate[custom[onlyNumbers],maxSize[5]]';
				el1.name 		= 	'periodIndicator' + iteration;
				el1.id 			= 	'periodIndicator' + iteration;
				cell4.appendChild(el1);
				var el2 		= 	document.createElement('input');
				el2.type 		= 	'hidden';
				el2.className	=	'input_field_medium validate[custom[onlyNumbers],maxSize[5]]';
				el2.name 		= 	'totalStock' + iteration;
				el2.id 			= 	'totalStock' + iteration;
				cell4.appendChild(el2);
				document.getElementById("subStoreLength").value = 	lastRow;			
			}

			
			function showPriceFields(value) {
				if(value == "Standard Price") {
					document.getElementById("sp1").style.display 			= 	"table-cell";
					document.getElementById("sp2").style.display 			= 	"table-cell";
					document.getElementById("mp1").style.display 			= 	"none";
					document.getElementById("mp2").style.display 			= 	"none";
					//document.getElementById("movingPrice").value			=	"";
				} else {
					//document.getElementById("standardPrice").value			=	"";
					document.getElementById("sp1").style.display 			= 	"none";
					document.getElementById("sp2").style.display 			= 	"none";
					document.getElementById("mp1").style.display 			= 	"table-cell";
					document.getElementById("mp2").style.display 			= 	"table-cell";
				}
			}
			
			
			function conversionUnits() {
				var baseUnit	=	document.getElementById('baseUnit').value;
				var orderUnit 	=  	document.getElementById('orderUnit').value;
				if(baseUnit != "" && orderUnit != "") {
					if(baseUnit != orderUnit) {
						document.getElementById("conversionRow").style.display 	= 	"table-row";
						document.getElementById("unit1").innerHTML 			= 	document.getElementById('baseUnit').options[document.getElementById('baseUnit').selectedIndex].text;
						document.getElementById("unit2").innerHTML 			= 	document.getElementById('orderUnit').options[document.getElementById('orderUnit').selectedIndex].text;
					} else {
						document.getElementById("conversionRow").style.display 	= 	"none";
					}
				} else {
					document.getElementById("conversionRow").style.display 	= 	"none";
				}
			}
			
			function fetchFilmSizesFromFilmTypes(optionList,fVal) {
				//alert("filmtype");
				var count 		= 	0;
				var filmTypes	=	"";
				var obj 		= 	document.getElementById(optionList);
				for(var i=0;i< obj.options.length;i++) {
					if(obj.options[i].selected) {
						if(obj.options[i].value!="") {
							if(filmTypes=="") {
								filmTypes	+= 	obj.options[i].value;
							} else {
								filmTypes	+= 	","+obj.options[i].value;
							}
							//alert(filmTypes);
							count++;
						}
					}
				}
				var ftype 		= 	document.getElementById('filmType').value;
				//alert(ftype);
				if(ftype != "") {
					MM_openBrWindow2("filmSizeList.jsp?ftypes="+filmTypes+"&matId="+fVal,'912','width=425,height=250');
				} else {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Material Master', 
						message:  'Selection is Required', 
						timeout:   2000 
					});
				}
			}
			
			function MM_openBrWindow2(theURL,winName,features) { 
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			} 


	  
	   function loadValues() { 
				
	    <%		if(request.getAttribute("formBean") != null) { 
		            form 		=	(MsMatServiceHeaderSpTbl)request.getAttribute("formBean"); %>
		            document.getElementById("materialId").value='<%=form.getMaterialServiceSpId()%>';
					document.getElementById("materialServiceDesc").value='<%=form.getMaterialDesc()%>';
		<%         if(form.getGrade()!=null && !form.getGrade().toString().equals("")){ %>
					 document.getElementById('grade').value='<%=form.getGrade().trim()%>';
					
		<%         }	if(form.getHsnCode()!=null){ %>
					 		document.getElementById("hsnCode").value='<%=form.getHsnCode()%>';
		<% 			} if(form.getMtposMara()!=null){ %>
							document.getElementById("mtposMaraAll").value='<%=form.getMtposMara()%>';
		<% 			}if(form.getMsMaterialTypeSpTbl() !=null){%>
						$("select[name='materialType'] option[value='<%=form.getMsMaterialTypeSpTbl().getMaterialTypeSpId()%>']").attr("selected", true);
		<%			}if(form.getMasterHsnGroupTbl() !=null){%>
						$("select[name='hsnGrpId'] option[value='<%=form.getMasterHsnGroupTbl().getHsnGrpId()%>']").attr("selected", true);
        <%			}if(form.getMasterServiceEntityTbl() !=null){%>
						$("select[name='serviceEntity'] option[value='<%=form.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("selected", true);
		<%			}if(form.getMasterLocationTbl() !=null){%>
						$("select[name='locationId'] option[value='<%=form.getMasterLocationTbl().getLocationId()%>']").attr("selected", true);
		<%			}if(form.getMasterMaterialGroupSpTbl() !=null){%>
						$("select[name='materialGroup'] option[value='<%=form.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>']").attr("selected", true);
		<%			}if(form.getMasterBillHeadsTbl() !=null){%>
						$("select[name='billHead'] option[value='<%=form.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("selected", true);
						validated();
		<%			}if(form.getIsStockable() !=null){%>			
						$("select[name='isStockable'] option[value='<%=form.getIsStockable()%>']").attr("selected", true);
						checkInventoryType('<%=form.getIsStockable()%>');
		<%			}if(form.getMasterStoreTbl()!=null){%>
						document.getElementById('centralStore').value='<%=form.getMasterStoreTbl().getStoreDesc()%>';
						document.getElementById('centralStoreId').value='<%=form.getMasterStoreTbl().getStoreId()%>';
		<%			}
					if(form.getDeleteFlag()!=null && form.getDeleteFlag().equals("0")){%>
						$("select[name='matStatus'] option[value='Active']").attr("selected", true);
		<%			}else{%>
						$("select[name='matStatus'] option[value='Inactive']").attr("selected", true);
		<%			}
					if(form.getMsLaboratorySpTbl() != null) { %>			
						$("select[name='labName'] option[value='<%=form.getMsLaboratorySpTbl().getLaboratorySpId()%>']").attr("selected", true);
		<%			}
					if(form.getMsMaterialPackGroupSpTbl() != null) { %>		
						$("select[name='packGrpCode'] option[value='<%=form.getMsMaterialPackGroupSpTbl().getMaterialPackGroupSpCode()%>']").attr("selected", true);
		<%			}if(form.getMasterDepartmentTbl() != null) { %>		
						$("select[name='deptId'] option[value='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("selected", true);
		<%			}if(form.getMasterBaseUnitTbl() != null) { %>		
						$("select[name='baseUnit'] option[value='<%=form.getMasterBaseUnitTbl().getBaseUnitId()%>']").attr("selected", true);
		<%			}
					if(form.getMasterOrderUnitTbl() != null) { %>		
						$("select[name='orderUnit'] option[value='<%=form.getMasterOrderUnitTbl().getOrderUnitId()%>']").attr("selected", true);
		<%			}if(form.getMasterValuationClassTbl() !=null){	%>			
						$("select[name='valuationClass'] option[value='<%=form.getMasterValuationClassTbl().getValuationClassId()%>']").attr("selected", true);
		<%			}if(form.getMasterProfitCenterTbl() != null) { %>			
						$("select[name='profitCenter'] option[value='<%=form.getMasterProfitCenterTbl().getProfitCenterId()%>']").attr("selected", true);
		<%			}if(form.getMasterCostCenterTbl() != null) { %>			
						$("select[name='costCenterId'] option[value='<%=form.getMasterCostCenterTbl().getCostCenterId()%>']").attr("selected", true);
		<%			}if(form.getHighlyRiskyDrugs() != null) { %>			
						document.getElementById('highlyRiskyDrugs').checked = true;
		<%			}if(form.getLaslDrug() != null) { %>			
						document.getElementById('laslDrug').checked = true;
		<%			}if(form.getRestrictedAntibiotics() != null) { %>			
						document.getElementById('restrictedAntibiotics').checked = true;
		<%			}if(form.getChemo() != null && !form.getChemo().equals("0")) { %>			
	                	document.getElementById('chemo').checked = true;
		<%			}if(form.getFormulary() != null && !form.getFormulary().equals("0")) { %>			
		               document.getElementById('formulary').checked = true;
		<%			}if(form.getScheduleH1() != null && !form.getScheduleH1().equals("0")) { %>			
	                	document.getElementById('scheduleH1').checked = true;
		<%			}if(form.getItemstrength() != null && !form.getItemstrength().equals("0")) { %>			
		              document.getElementById('itemstrength').checked = true;
		
		<%			}if(form.getMsFormOfDosageSpTbl() != null) { %>			
						$("select[name='formOfDosage'] option[value='<%=form.getMsFormOfDosageSpTbl().getFormOfDosageSpId()%>']").attr("selected", true);
		<%			}if(form.getMasterDrugCategoryTbl() != null) { %>
						$("select[name='drugCategory'] option[value='<%=form.getMasterDrugCategoryTbl().getDrugCategoryId()%>']").attr("selected", true);
		<%			}if(form.getNarcoticsDrugs() != null) { %>			
						$("select[name='narcoticsDrugs'] option[value='<%=form.getNarcoticsDrugs()%>']").attr("selected", true);
		<%			}if(form.getMasterMoleculeTbl() != null) { %>			
						$("select[name='molecule'] option[value='<%=form.getMasterMoleculeTbl().getMoleculeId()%>']").attr("selected", true);
		<%			}if(form.getBasicMaterialDesc() != null) { %>			
						document.getElementById('moleculeDesc').value='<%=form.getBasicMaterialDesc()%>';
		<%			}if(form.getMasterBuyingGroupTbl() != null) { %>			
						$("select[name='buyingGroup'] option[value='<%=form.getMasterBuyingGroupTbl().getBuyingGroupId()%>']").attr("selected", true);
		<%			}if(form.getMasterManufactureTbl() != null) { %>			
						$("select[name='manufacture'] option[value='<%=form.getMasterManufactureTbl().getManufactureId()%>']").attr("selected", true);
		<%			}if(form.getIsBatchMgmt() != null && form.getIsBatchMgmt()==1) { %>			
						document.getElementById('batchMgmt').checked = true;
		<%			}if(form.getMachineID()!=null){ %>
			            document.getElementById("machineID").value='<%=form.getMachineID()%>';
		<%          }if(form.getMachineServiceCode()!=null){ %>
			            document.getElementById("machineServiceCode").value='<%=form.getMachineServiceCode()%>';
		<%          }if(form.getMachineServiceName()!=null){ %>
			            document.getElementById("machineServiceName").value='<%=form.getMachineServiceName()%>';
		<%          }if(form.getMachineID2()!=null){ %>
		                document.getElementById("machineID2").value='<%=form.getMachineID2()%>';
		<%          }if(form.getMachineServiceCode2()!=null){ %>
			            document.getElementById("machineServiceCode2").value='<%=form.getMachineServiceCode2()%>';
		<%          }if(form.getMachineServiceName2()!=null){ %>
			            document.getElementById("machineServiceName2").value='<%=form.getMachineServiceName2()%>';
		<%          }if(form.getIsOpenMateral()!=null && form.getIsOpenMateral().equals("0")){ %>
						document.getElementById("isOpenmm2").click();
		<%			}else{ %>
						document.getElementById("isOpenmm1").click();
		<%			}if(form.getMasterModalityTbl()!=null && !form.getMasterModalityTbl().equals("")){%>
			            document.getElementById("modalityTestType").value='<%=form.getMasterModalityTbl().getModalityId()%>';
		<%          }if(form.getInterpretation()!=null){ %>
					 		document.getElementById("interpretation").value='<%=form.getInterpretation()%>';
		<% 			}if(form.getLaboratoryMaterialId()!=null){ %>
		 				document.getElementById("labMaterialId").value='<%=form.getLaboratoryMaterialId()%>';
		<% 			}if(form.getInterpretation()!=null){ 
			String quyRest	=	form.getInterpretation().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">");	%>
			var tempHistory2 = '<%=quyRest%>';
															
															while(tempHistory2.indexOf('<br') != -1) {
																tempHistory2 = tempHistory2.replace('<br/>', '\n');
																tempHistory2 = tempHistory2.replace('<br>', '\n');
															}
					 document.getElementById("interpretation").value=tempHistory2;
		 	<%	}if(form.getMasterAeTitleTbl()!=null && !form.getMasterAeTitleTbl().equals("")){%>
			            document.getElementById("aeTestType").value='<%=form.getMasterAeTitleTbl().getAeId()%>';
		<%          }%>
					displayData('<%=form.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>',1,'<%=form.getMtposMara()%>');
					// price control
					var obj 	= 	document.getElementById("priceControl");
					for(var i=0;i< obj.options.length;i++) {
						if(obj.options[i].text == '<%=form.getPriceControl()%>') {
							obj.options[i].selected 	= 	true;
							showPriceFields(obj.options[i].text);
		<% 					if(form.getPriceControl()!=null && form.getPriceControl().equals("Standard Price")) { %>
								document.getElementById("standardPrice").value	=	'<%=form.getStandaredPrice()%>';
		<%					} else if(form.getPriceControl()!=null && form.getPriceControl().equals("Moving Average Price")) {	%>
								document.getElementById("movingPrice").value	=	'<%=form.getMovingPrice()%>';
		<%					}	%>					
						}
					} // end of price Control
						
	<%	}
		
		
	          	Vector listOfSubStores 		= 	new Vector();
				try {
					if(request.getAttribute("listOfSubStores") != null) {
						String str 			= 	request.getAttribute("listOfSubStores").toString();
						StringTokenizer st	= 	new StringTokenizer(str,","); %>
						var list 			=	 new Array();
						var count 			= 	0;
		<%				while(st.hasMoreTokens()) {
							int store 	 	= 	Integer.parseInt(st.nextToken());
							listOfSubStores.add(store);%>
							list[count]		=	'<%=store%>';
							count++;
		<%				}  	%>
						document.getElementById("listOfSubStores").value		=	list;
		<%			} 
				} catch (Exception e) {
					e.printStackTrace();
				}
				 ArrayList listOfRoutes = new ArrayList();
				if(request.getAttribute("listOfRoutes") != null) {
					String routes 			= 	request.getAttribute("listOfRoutes").toString();
					StringTokenizer st	= 	new StringTokenizer(routes,","); %>
	<%				while(st.hasMoreTokens()) {
						String route 	 	= 	st.nextToken();
						listOfRoutes.add(route);
					}  	
						
				} 
				
				Vector listOfTests 			= 	new Vector();  // test group tests display
				try {
					if(request.getAttribute("listOfTests") != null) {
						String str 			= 	request.getAttribute("listOfTests").toString();
						StringTokenizer st	= 	new StringTokenizer(str,","); %>
						var list 			=	 new Array();
						var count 			= 	0;
		<%				while(st.hasMoreTokens()) {
							int test 	 	= 	Integer.parseInt(st.nextToken());
							listOfTests.add(test);	 %>
							list[count]		=	'<%=test%>';
							count++;
		<%				}  	%>
						document.getElementById("listOfTests").value			=	list;
		<%			} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%>	
        <%
               Vector filmTypeList 		= 	new Vector();  // pharmacy molecules display
				try {
					if(request.getAttribute("filmTypeList") != null) {
						String str 			= 	request.getAttribute("filmTypeList").toString();
						StringTokenizer st	= 	new StringTokenizer(str,","); %>
						var list 			=	 new Array();
						var count 			= 	0;
		<%				while(st.hasMoreTokens()) {
							int filmType 	= 	Integer.parseInt(st.nextToken());
							filmTypeList.add(filmType);	 %>
							list[count]		=	'<%=filmType%>';
							count++;
		<%				}  	%>
						//document.getElementById("showFilmsizes").style.display 	= 	"table-cell";
						//document.getElementById("listOfFilmTypes").value		=	list;
		<%			} 
				} catch (Exception e) {
					e.printStackTrace();
				}
				if(request.getAttribute("radBean") != null) {
					radForm 	= 	(MasterMaterialServiceRadiologyTbl)request.getAttribute("radBean");
					if(radForm.getInstructions() != null) {		
					String instructions = radForm.getInstructions().toString().replaceAll("[\r]", "").replaceAll("[\n]", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");%>									document.getElementById("radioInstructions").value		=	'<%=instructions%>';
		<%			} if(radForm.getMasterRadiologyTestTypeTbl() != null) {%>			
						$("select[name='radiologyTestType'] option[value='<%=radForm.getMasterRadiologyTestTypeTbl().getTestTypeId()%>']").attr("selected", true);
		<%			}	%>
					var filmTypes 			= 	document.getElementById("listOfFilmTypes").value;   // selecting multiple values for film Types
					$('#filmType').find('option').prop("selected", false);
					if(filmTypes != "") {
						splitText 			= 	filmTypes.split(",");
						$.each(splitText, function(k,v) {
							$("#filmType").children("option[value="+v+"]").attr("selected","selected");
						});
					}
		<%		}%>
			conversionUnits(); // conversion units display
		<%		if(request.getAttribute("conversionBean") != null) {
					conForm 				=	(ConversionFactorTbl)request.getAttribute("conversionBean"); %>
		<%			if(conForm.getBaseUnitQuantity() != null) {			%>		
						document.getElementById("baseUnitQty").value			=	'<%=conForm.getBaseUnitQuantity()%>';
		<%			} if(conForm.getOrderUnitQuantity() != null) {		%>					
						document.getElementById("orderUnitQty").value			=	'<%=conForm.getOrderUnitQuantity()%>';
		<%			} 
				}if(request.getAttribute("testGrpBean") != null) {
					labTestGrpForm = (MasterTestgroupTbl)request.getAttribute("testGrpBean");%>
					document.getElementById('test2').click();
					//$("#test2").prop("checked", true); 
		<%			if(labTestGrpForm.getMasterSampleTypeTbl() != null) { %>			
						$("select[name='sampleType'] option[value='<%=labTestGrpForm.getMasterSampleTypeTbl().getSampleTypeId()%>']").attr("selected", true);
		<%			}if(labTestGrpForm.getMasterContainerTypeTbl() != null) { %>			
						$("select[name='containerType'] option[value='<%=labTestGrpForm.getMasterContainerTypeTbl().getContainerTypeId()%>']").attr("selected", true);
		<%			}if(labTestGrpForm.getMasterMethodologySpTbl() != null) { %>			
						$("select[name='testMethod'] option[value='<%=labTestGrpForm.getMasterMethodologySpTbl().getMethodologySpId()%>']").attr("selected", true);
		<%			}if(labTestGrpForm.getVolumeRequired() != null) { %>			
						document.getElementById('volumeRequired').value = '<%=labTestGrpForm.getVolumeRequired()%>';
		<%			}if(labTestGrpForm.getExceptedTimeDays() != null) { %>			
						document.getElementById('expectedTime').value = '<%=labTestGrpForm.getExceptedTimeDays()%>';
		<%			}if(labTestGrpForm.getSampleCollectionRequired() != null) { %>			
						document.getElementById('sampleCollection').checked = true;
		<%			}if(labTestGrpForm.getSensitiveResult() != null) { %>			
						document.getElementById('sensitiveResult').checked = true;
		<%			}if(labTestGrpForm.getSampleCollectionRequired() != null) { %>			
						document.getElementById('outSourceSampled').checked = true;
		<%			}
				}else if(request.getAttribute("testBean") != null) {
					labTestForm = (MasterTestTbl)request.getAttribute("testBean"); %>
					document.getElementById('test1').click();
					//$("#test1").prop("checked", true); 
		<%          if(labTestForm.getMasterSampleTypeTbl() != null) { %>			
						$("select[name='sampleType'] option[value='<%=labTestForm.getMasterSampleTypeTbl().getSampleTypeId()%>']").attr("selected", true);
		<%			}if(labTestForm.getMasterContainerTypeTbl() != null) { %>			
						$("select[name='containerType'] option[value='<%=labTestForm.getMasterContainerTypeTbl().getContainerTypeId()%>']").attr("selected", true);
		<%			}if(labTestForm.getMasterUomSpTbl() != null) { %>			
						$("select[name='uomId'] option[value='<%=labTestForm.getMasterUomSpTbl().getUomSpId()%>']").attr("selected", true);
		<%			}if(labTestForm.getMasterMethodologySpTbl() != null) { %>			
						$("select[name='testMethod'] option[value='<%=labTestForm.getMasterMethodologySpTbl().getMethodologySpId()%>']").attr("selected", true);
		<%			}if(labTestForm.getVolumeRequired() != null) { %>			
						document.getElementById('volumeRequired').value = '<%=labTestForm.getVolumeRequired()%>';
		<%			}if(labTestForm.getExpectedTimeDays() != null) { %>			
						document.getElementById('expectedTime').value = '<%=labTestForm.getExpectedTimeDays()%>';
		<%			}if(labTestForm.getSampleCollectionRequried() != null) { %>			
						document.getElementById('sampleCollection').checked = true;
		<%			}if(labTestForm.getSensitiveResult() != null) { %>			
						document.getElementById('sensitiveResult').checked = true;
		<%			}if(labTestForm.getOutSourceSampled() != null) { %>			
						document.getElementById('outSourceSampled').checked = true;
		<%			}if(labTestForm.getMasterBloodGroupTbl() != null) { %>			
						$("select[name='bloodGroup'] option[value='<%=labTestForm.getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
		<%			}
				}else{%>
			         if(document.getElementById('materialGroup').value == 29) { 					 
                          document.getElementById('test3').click();
                     } 	
					//document.getElementById('test3').click();
					//$("#test3").prop("checked", true); 
		<%		}
				%>
				if(document.getElementById('materialGroup').value == 29) {
		        	 document.getElementById('laboratoryMaterialId').value=document.getElementById("labMaterialId").value;
                }
		}
		function getDescFromId(desc,id){
			var skillsSelect = document.getElementById(""+id+"");
			var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
			document.getElementById(""+desc+"").value=selectedText;
		}
		function checkInventoryType(id){
			if(id=='1'){
				document.getElementById("purchaseTable").style.display 	= 	"table";
			}else{
				document.getElementById("purchaseTable").style.display 	= 	"none";
			}
		}
		$(document).ready(function() {
			$("#deptId option[value='1525']").hide();
			// binds form submission and fields to the validation engine
			$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
				String status 				=	(String) request.getAttribute("status");   	%>
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Material Master ', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
		<%	}  %>
			loadValues();
	    });
		function checkCharacter(){
			var myString = document.getElementById('materialServiceDesc').value;
			if (myString.indexOf("\"") != -1 || myString.indexOf("'") != -1){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Material Master ', 
					message:  'Invalid Quotes', 
					timeout:   2000 
				});
				document.getElementById('materialServiceDesc').value='';
			}
		}
		//added by sagar for disable of yes button dynamic price if it is pharmacy
		function setBillHead(value){
			var billhead=document.getElementById("billHead").value;
			if(billhead=="1"){
				 document.getElementById("isOpenmm1").disabled = true;
				 $("#isOpenmm2").prop("checked", true);
			}
			else{
				document.getElementById("isOpenmm1").disabled = false;
			}
			validated();
			}
			function validated(){
			if(document.getElementById("billHead").value=="9"){
					$('.gradeName').append("<span class='mandatory'>*</span>");
					$('#grade').removeClass("validate[optional]");
					$('#grade').addClass("validate[required]");
				<% if(form.getGrade()!=null && !form.getGrade().toString().equals("")){ %>
					document.getElementById('grade').value='<%=form.getGrade().trim()%>';
				<%}%>
				}else{
					 $('.gradeName span').remove();
					 $('#grade').addClass("validate[optional]");
					 $('select option[value="0"]').attr("selected",true);
				}
			}
	</script>
	<script>
	function selection()
{    
 var cat = document.getElementById('materialGroup').value;    
    if (cat == "19") { 
$('#bloodGroup').addClass("validate[required]");
$('.bloodGroup').append("<span class='mandatory'>*</span>");
    } else{
		var dno=document.getElementById('bloodGroup');
		dno.removeAttribute("class");	
				

	$('.bloodGroup span').remove();
	}
    
}
	function removeQuotes(input){
		input.value = input.value.replace(/[\\"']/g,'');
	}
	function validateMaterialID(value){
		if(value!=null && value != ""){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=validateMaterialID&materialID="+value+"&materialServiceSpId="+document.getElementById("materialId").value,
				success: function(str){
					if(str!=null && str!=""){
						alert(str);
						document.getElementById('laboratoryMaterialId').value='';
					}
					
				}
			});
		}
	}
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material Master</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="materialMasterSaveAction.do" method="post">
					<table width="100%">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Header Data</legend></fieldset></td>
						</tr>
						<tr>
							<td width="24%" align="right" class="mand">Lab Service Code </td>
							<td width="26%"><input type="text" id="laboratoryMaterialId" name="laboratoryMaterialId" oninput="removeQuotes(this)" 
							style="text-transform: uppercase;" class="input_field_mlarge validate[custom[onlyLetterNumber]]" maxlength="11" onchange="validateMaterialID(this.value);" /></td>
						</tr>
						<tr>
							<td width="24%" align="right">Material Name <span class="mandatory">*</span></td>
							<td width="26%"><input type="text" id="materialServiceDesc" name="materialDesc" onBlur="checkCharacter()" onkeypress="return checkQuoteMaterialName();" style="text-transform:uppercase" class="input_field_mlarge validate[required,maxSize[100]]"/></td>
							<td width="25%" align="right">Material Type <span class="mandatory">*</span></td>
							<td width="25%"> 
								<select class="input_field_mdropdown validate[required]" id="materialType" name="materialType">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getServiceMaterialTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										int materialTypeId 	= 	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												
													<option value="<%=id%>"><%=desc%></option>
										<%	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Service Entity <span class="mandatory">*</span></td>
							<td>
								<select id="serviceEntity" name="serviceEntity" class="input_field_mdropdown validate[required]" onchange="getLocationName(this.value,'locationId')">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		=	util.getServiceEntityList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id 			= 	0; 
										String desc 		= 	"";
										int serviceEntityId = 	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 	 		= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"><%=desc%></option>
					<%					  		}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td align="right">Location <span class="mandatory">*</span></td>
							<td>
								<select class="input_field_mdropdown validate[required]" id="locationId" name="locationId" onchange="getSubStores(this.value,'subStores');getCentralStore(this.value,'centralStore','centralStoreId');">
									<option value="">Select</option>
					<% 				if(request.getAttribute("buttonText") != null){
										try {
											Hashtable ht		=	util.getLocationList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer id 			= 	0; 
											String desc 		= 	"";
											int serviceEntityId = 	0;
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 	 		= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();	%>
													<option value="<%=id%>"><%=desc%></option>
						<%					  		}
											}
										} catch(Exception ex) {
											ex.printStackTrace();
										} } %>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Super Speciality <span class="mandatory">*</span></td>
							<td>
								<select id="materialGroup" name="materialGroup" class="input_field_mdropdown validate[required]"  onChange="displayData(this.value,0,''); selection();">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		=	util.getMasterServiceMaterialGroupList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										long mgId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td align="right">Speciality <span class="mandatory">*</span></td>
							<td>
								<select class="input_field_mdropdown validate[required]" id="deptId" name="deptId">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		=	util.getDepartmentList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int deptId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Package Group Type <span class="mandatory">*</span></td>
							<td>
								<select id="packGrpCode" name="packGrpCode" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getMsMatPackGrpCodesList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	"";
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			=	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td align="right">Inventory Type <span class="mandatory">*</span></td>
							<td><select id="isStockable" name="isStockable" class="input_field_mdropdown validate[required]" onchange="checkInventoryType(this.value)" >
								<option value="">Select</option>
								<option value="1">Stockable</option>
								<option value="0">Non Stockable</option>
								</select></td>
						</tr>
						<tr>
							<td align="right">Base Unit of measure <span class="mandatory">*</span></td>
							<td>
								<select id="baseUnit" name="baseUnit" class="input_field_mdropdown validate[required]" onChange="conversionUnits()">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		=	util.getBaseUnitList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int uomId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td align="right">Bill Heads <span class="mandatory">*</span></td>
							<td>
							    <select id="billHead" name="billHead" class="input_field_mdropdown validate[required]"; >
								<!--onChange="setBillHead(this.value)removing onChange for autoselected Inventory type"-->
									<option value="">Select</option>
					<%              try {
										Hashtable ht		=	util.getAllBillHeads();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Long id			=	0l; 
										String desc			=	""; 
									if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Long.parseLong(listOfIds.get(i).toString());
												desc 		= ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>	
							</td>
							<tr>
							<td></td>
							<td></td>
							<td align="right"  id="gradeName" class="gradeName">Grade</td>
							<td>
								<select id="grade" name="grade" class="input_field_mdropdown validate[optional]">
									<option value="0">Select</option>
									<option value="A">A</option>
									<option value="B">B</option>
									<option value="C">C</option>
									<option value="D">D</option>
									<option value="E">E</option>
									<option value="F">F</option>
									<option value="SPL">SPL</option>
								</select>
							</td>
							</tr>
							<td align="right" id="calory1" style="display:none;">Calories</td>
							<td id="calory2" style="display:none;"><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[4]]" id="calories" name="calories"/></td>
							<td align="right" id="bom1" style="display:none;">Create BOM</td>
							<td id="bom2" style="display:none;"><input type="button" id="Assign" name="Assign" value="Assign" onClick="MM_openBrWindow2('materialBOM.jsp?str=0','123','width=650,height=450');"/></td>
						</tr>
						<tr>
							<td align="right">Stores</td>
							<td>
								<select id="subStores" name="subStores" multiple="multiple" size="5" class="input_field_mdropdown" onchange="getSelectedSubStores('listOfSubStores','subStores');">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	null;
										ArrayList listOfIds = 	null;
										int locationId 		= 	0;
										if(form.getMasterLocationTbl() != null) {
											locationId		=	form.getMasterLocationTbl().getLocationId(); 
											ht				=	util.getSubStoresFromLocation(locationId);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}					
										Integer id			=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(listOfSubStores.contains(id)) {%>					
													<option value="<%=id%>" selected="selected"><%=desc%></option>
					<%							} else {%>
													<option value="<%=id%>"><%=desc%></option>
					<%							}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	 %>
								</select>
							</td>
							<td align="right">Central Store</td>
							<td><input type="text" id="centralStore" name="centralStore" class="input_field_medium" readonly /></td>
						</tr>
						<tr>
							<td align="right">HSN Code</td>
							<td><input type="text" id="hsnCode" name="hsnCode" maxlength="10" class="input_field_medium validate[optional,custom[integer]]" /></td>
							
							<td width="25%" align="right" class="emd">HSN Group </td>
							<td width="25%"> 
								<select id="hsnGrpId" name="hsnGrpId" class="input_field_mdropdown validate[optional]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getHsnGroupList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id			=	0;
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			=	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							</tr>
						<tr>
							<td align="right">Material Status <span class="mandatory">*</span></td>
							<td>
								<select id="matStatus" name="matStatus" class="input_field_medium validate[required]">
									<option value="">Select</option>
									<option value="Active" selected="true" >Active</option>
									<option value="Inactive">Inactive</option>
								</select>
							</td>
							<td align="right">Is Dynamic Price</td>
							<!--<td>
								<select id="Openmm" name="Openmm" >
									<option value="">Select</option>
									<option value="Active" >Yes</option>
									<option value="Inactive" selected="true">No</option>
								</select>
							</td>-->
						<td><input type="radio" id="isOpenmm1" name="Openmm" value="Yes"/>Yes<input type="radio" id="isOpenmm2" checked="checked" name="Openmm" value="No"/>No</td>
						<td></td>
						</tr>
						<tr id="cssdRow" style="display:none;">
							<td align="right">CSSD Material Type</td>
							<td>
								<input type="radio" id="cssdType1" name="cssdType" value="cssdSets" onClick="cssdSetsFun(this.value)"/>CSSD Sets
								<input type="radio" id="cssdType2" name="cssdType" value="cssdItems" onClick="cssdSetsFun(this.value)" checked="true"/>CSSD Items
							</td>
							<td align="right" id="cssdItem1" style="display:none;">CSSD Items</td>
							<td id="cssdItem2" style="display:none;"><input type="button" id="Assign" name="Assign" value="Assign" onClick="MM_openBrWindow2('materialCSSD.jsp?str=1','123','width=350,height=450');"/></td>
						</tr>
					</table>
					<table width="100%" border="0" id="subStoreTable" style="display:none;">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Stores/SubStores Data</legend></fieldset></td>
						</tr>
						<tr class="hder">
							<th>Store</th>
							<th>Reorder Level</th>
							<th>Replish. Quantity</th>
							<th>Period Indicator</th>
						</tr>
					</table>
					<table width="100%" border="0" id="generalTable" style="display:none;">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>General Data</legend></fieldset></td>
						</tr>
						<tr>
							<td width="24%" align="right">Weight</td>
							<td width="26%"><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[3]]" id="weight" name="weight"/>
								<select id="weightUnits" name="weightUnits" class="input_field_dropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getWeightUnitList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int weightId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td width="25%" align="right">External Material Group <span class="mandatory">*</span></td>
							<td width="25%">
								<select id="externalMaterialGroup" name="externalMaterialGroup" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getExternalMaterialGroupList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int extMgId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Volume</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[3]]" id="volume" name="volume"/>
								<select id="volumeUnits" name="volumeUnits" class="input_field_dropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getVolumeUnitList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int volumeId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td align="right">Material Group Packing</td>
							<td>
								<select id="materialGroupPacking" name="materialGroupPacking" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getMaterialGroupPackingList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int mgPackId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
								  		}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Dimension</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyLetterNumber],maxSize[30]]" id="dimension" name="dimension"/></td>
							<td align="right">Min.Shelf Life <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[5]]" id="minRemainingSelfLife" name="minRemainingSelfLife"/></td>
						</tr>
						<tr>
							<td align="right">Total Shelf Life <span class="mandatory">*</span></td>
							<td colspan="3"><input type="text" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[5]]" id="totSelfLife" name="totSelfLife"/></td>
						</tr>
					</table>
					<table width="100%" border="0" id="labTable" style="display:none;">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Laboratory Data</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Test Type</td>
							<td>
								<input type="radio" name="test" id="test1" value="Test" onClick="displayTestRow(this.value)" checked="true"/> Test
								<input type="radio" name="test" id="test2" value="Test Group" onClick="displayTestRow(this.value)" /> TestGroup
								<input type="radio" name="test" id="test3" value="Test Panel" onClick="displayTestRow(this.value)" /> Panel
							</td>
							<td width="24%" align="right" style="Display:none">Lab Name <span class="mandatory">*</span></td>
							<td width="26%" style="Display:none">
								<select id="labName" name="labName" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getLabsList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int labNameId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%                       }
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							
						</tr>
						<tr id="panelRowID0">
							<td width="25%" align="right">Sample type <span class="mandatory">*</span></td>
							<td width="25%"> 
								<select id="sampleType" name="sampleType" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getSampleTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int sampleTypeId	=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
								  		}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td align="right">Container Type <span class="mandatory">*</span></td>
							<td> 
								<select id="containerType" name="containerType" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getContainerTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int containerTypeId	=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
						</tr>
						<tr id="panelRowID4">
							<td align="right">UOM</td>
							<td> 
								<select id="uomId" name="uomId" class="input_field_mdropdown">
						 			<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getMasterSpUOMList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id			=	0;
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"> <%=desc%></option>
					<%					    }
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td align="right">Test Methodology</td>
							<td> 
								<select id="testMethod" name="testMethod" class="input_field_mdropdown">
						 			<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getMethodologyList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id			=	0;
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"> <%=desc%></option>
					<%					    }
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr id="panelRowID3">
							<td align="right">Volume required <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[5]]" id="volumeRequired" name="volumeRequired"/>(ml)</td>
							<td align="right">Expected Time</td>
							<td><input type="text" style="width: 50px;"class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="expectedTime" name="expectedTime"/>(days)</td>
							
						</tr>
						<tr id="bloodGrouprow" >							
							<td  width="25%" class="bloodGrpId" align="right">Blood Group</td>

							<td  width="25%">
								<select name="bloodGroup" id="bloodGroup" class="input_field_mdropdown validate[required]">
								<option  value="">Select</option>
									<% try{
											Hashtable ht 		=   (Hashtable)application.getAttribute("bloodGroupList");
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer id  = 0;
											String desc = "";
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString(); %>
												<option value="<%=id%>" > <%=desc%></option>
									 <%     }
										}catch(Exception ex){ex.printStackTrace();} %>
								</select>
							</td>
							<td width="25%" align="right"></td>
							<td width="25%"></td>
						</tr>
						<tr id="panelRowID2">
							<td align="right">Sample Collection Required</td>
							<td><input type="checkbox" name="sampleCollection" id="sampleCollection" value="true"/></td>
							<td align="right">Sensitive result</td>
							<td><input type="checkbox" name="sensitiveResult" id="sensitiveResult" value="true"/></td>
						</tr>
						<tr id="panelRowID1">
							<td align="right">Out Source Sampled</td>
							<td><input type="checkbox" id="outSourceSampled" name="outSourceSampled" value="true"/></td>
							<td></td>
							<td></td>
						</tr>
					</table>
					<table width="100%" border="0" id="radTable" style="display:none;">
						<tr align="center">
							<td colspan="4" align="left" id="rad"><fieldset class="step"><legend>Radiology Data</legend></fieldset></td>
							<td colspan="4" align="left" id="card"><fieldset class="step"><legend>Cardiology Data</legend></fieldset></td>
							<td colspan="4" align="left" id="nmd"><fieldset class="step"><legend>Nuclear Medicine Data</legend></fieldset></td>
						</tr>
						<tr>
							<td width="30%" align="right">Test Type <span class="mandatory">*</span></td>
							<td width="20%">
								<select id="radiologyTestType" name="radiologyTestType" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getTestTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int testTypeId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  	%>
								</select>
							</td>
							
							<td width="30%" align="right">Instructions </td>
							<td width="20%" ><textarea style="border: outset;overflow:auto;" class="" cols="26" rows="6" name="radioInstructions" id="radioInstructions" onkeypress="return checkQuote();"></textarea></td>
						</tr>
						<tr id="modalityDropDown">
						<td width="30%" id="modalityTest" align="right">Modality Type <span class="mandatory">*</span></td>
							<td width="20%" >
								<select id="modalityTestType" name="modalityTestType" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getModalityTestTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int testTypeId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  	%>
								</select>
							</td>
							
								<td width="30%" id="aeTest" align="right">AE Type <span class="mandatory">*</span></td>
							<td width="20%" >
								<select id="aeTestType" name="aeTestType" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getAETestTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int testTypeId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  	%>
								</select>
							</td>
							
							</tr> 
					</table>
					<table width="100%" border="0" id="pharmacyTable" style="display:none;">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Pharmacy Data</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="4" align="center">High Risk Drugs <input type="checkbox" id="highlyRiskyDrugs" name="highlyRiskyDrugs" />&nbsp;&nbsp;&nbsp;&nbsp;
							LASA Drug <input type="checkbox" id="laslDrug" name="laslDrug" />&nbsp;&nbsp;&nbsp;&nbsp;
							Restricted Antibiotics <input type="checkbox" id="restrictedAntibiotics" name="restrictedAntibiotics" /></td>
						</tr>
						
						<tr>
							<td colspan="4" align="center">Chemo <input type="checkbox" id="chemo" name="chemo" />&nbsp;&nbsp;&nbsp;&nbsp;
							Formulary <input type="checkbox" id="formulary" name="formulary" />&nbsp;&nbsp;&nbsp;&nbsp;
							Schedule H1<input type="checkbox" id="scheduleH1" name="scheduleH1" /> &nbsp;&nbsp;&nbsp;&nbsp;
							Item Strength<input type="checkbox" id="itemstrength" name="itemstrength" /></td>
						</tr>
						
						<tr>
							<td align="right">Form of Dosage <span class="mandatory">*</span></td>
							<td align="left"><select id="formOfDosage" name="formOfDosage" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getFormOfDosageList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	"";
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td align="right">Narcotics Drugs</td>
							<td align="left">
								<select id="narcoticsDrugs" name="narcoticsDrugs" class="input_field_mdropdown">
									<option value="">Select</option>
									<option value="0">Yes</option>
									<option value="1">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td  align="right">Route <span class="mandatory">*</span></td>
							<td align="left">
								<select id="route" name="route" multiple="multiple" size="5" class="input_field_mdropdown validate[required] ">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getRouteList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	"";
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString(); 
												if(listOfRoutes.contains(id)) {%>					
													<option value="<%=id%>" selected="selected"><%=desc%></option>
					<%							} else {%>
													<option value="<%=id%>"><%=desc%></option>
					<%							}
												
										  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td align="right">Generic <span class="mandatory">*</span> </td>
							<td align="left"><select id="molecule" name="molecule"  class="input_field_ldropdown validate[required]" onChange="getDescFromId('moleculeDesc','molecule')">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getMoleculeDetailList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
										<%	}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
								<input type="hidden" id="moleculeDesc" name="moleculeDesc" />
								</td>
							
						</tr>
						<tr>
							<td align="right">Drug Category <span class="mandatory">*</span></td>
							<td align="left"><select id="drugCategory" name="drugCategory" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getDrugCategoryList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							</tr>
						
					</table>
					<table width="100%" border="0" id="purchaseTable" style="display:none;">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Purchase Data</legend></fieldset></td>
						</tr>
						<tr>
							<td width="24%" align="right">Buying Group</td>
							<td width="26%">
								<select id="buyingGroup" name="buyingGroup" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getBuyingGroupList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int bgId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td width="25%" align="right">Order Unit</td>
							<td width="25%"> 
								<select id="orderUnit" name="orderUnit" class="input_field_mdropdown" onChange="conversionUnits()">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getOrderUnitList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int orderUnitId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
						</tr>
						<!-- <tr id="conversionRow" style="display:none;">
							<th colspan="2" align="right">Conversion Factor</th>
							<td colspan="2" align="center">
								<input type="text" class="input_field_small validate[custom[onlyNumbers],maxSize[5]]" name="baseUnitQty" id="baseUnitQty"/> <span id="unit1"></span> =
								<input type="text" class="input_field_small validate[custom[onlyNumbers],maxSize[5]]" name="orderUnitQty" id="orderUnitQty"/> <span id="unit2"></span>
							</td>
						</tr>-->
						<tr id="conversionRow" style="display:none;">
							<td colspan="4" align="center"><b>Conversion Factor&nbsp;&nbsp;
								<input type="text" class="input_field_small validate[custom[onlyNumbers],maxSize[5]]" name="baseUnitQty" id="baseUnitQty"/> <span id="unit1"></span> =
								<input type="text" class="input_field_small validate[custom[onlyNumbers],maxSize[5]]" name="orderUnitQty" id="orderUnitQty"/> <span id="unit2"></span>
							</td>
						</tr>
						<tr>
							<td align="right">Manufacture</td>
							<td align="left"><select id="manufacture" name="manufacture" class="input_field_mdropdown" >
							<option value="">Select</option>
			<% 				try {
								Hashtable ht		= 	util.getManufactureList();
								ArrayList listOfIds =	(ArrayList)ht.get("Ids");
								int id				=	0;
								String desc			=	"";
								if(listOfIds != null) {
									for(int i=0;i<listOfIds.size();i++) {
										id 			= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 		= 	ht.get(id).toString(); %>
										<option value="<%=id%>"><%=desc%></option>
			<%					  	}
								}
							} catch(Exception ex) {
								ex.printStackTrace();
							}  %>
							</select></td>
							<td align="right">Batch Management</td><td align="left"><input type="checkbox" id="batchMgmt" name="batchMgmt" /></td>
							<td></td>
						</tr>
					</table>
					<table width="100%" border="0" id="MrpTable" style="display:none;">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>MRP Data</legend></fieldset></td>
						</tr>
						<tr>
							<td width="24%" align="right">ABC Indicator</td>
							<td width="26%">
								<select id="abcIndicator" name="abcIndicator" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getABCIndicatorList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int abcId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td width="25%" align="right">MRP Controller <span class="mandatory">*</span></td>
							<td width="25%"> 
								<select id="mrpController" name="mrpController" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getEmployeeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										long mrpControllerId=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">MRP Type <span class="mandatory">*</span></td>
							<td>
								<select id="mrpType" name="mrpType" class="input_field_mdropdown validate[required]" onChange="reorderPointFunction(this.value)">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getMrpTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int mrpTypeId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td align="right">Reorder Point</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="reorderPoint" name="reorderPoint" /></td>
						</tr>
						<tr>
							<td align="right">Lot size <span class="mandatory">*</span></td>
							<td>
								<select id="lotSize" name="lotSize" class="input_field_mdropdown validate[required]" onchange="lotSizeFunction(this.value)">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getLotSizeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int lotSizeId		=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td align="right">Max. stock level</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="maxStockLevel" name="maxStockLevel" onBlur="checkFixedLotSize()"/></td>
						</tr>
						<tr>
							<td align="right">min lot size</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="minLotSize" name="minLotSize"/></td>
							<td align="right">max lot size</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="maxLotSize" name="maxLotSize"/></td>
						</tr>
						<tr>
							<td align="right">Rounding Value</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="roundValue" name="roundValue"/></td>
							<td align="right">Purchase Process Time (days)</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="purchaseProcessTime" name="purchaseProcessTime"/></td>
						</tr>
						<tr>
							<td align="right">GR processing Time (in days)</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="grProcessingTime" name="grProcessingTime"/></td>
							<td align="right">Planned Delivery Time (in days)</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="planDeliveryTime" name="planDeliveryTime"/></td>
						</tr>
					</table>			
					<table width="100%" border="0">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Accounting Data</legend></fieldset></td>
						</tr>
						<tr>
							<td width="24%" align="right">Valuation Class <span class="mandatory">*</span></td>
							<td width="26%">
								<select id="valuationClass" name="valuationClass" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getValuationClassList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int valId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id==1001){%>
													<option value="<%=id%>" selected="true" ><%=desc%></option>
												<%}%>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td width="25%" align="right">Profit Center</td>
							<td width="25%"> 
								<select id="profitCenter" name="profitCenter" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										//Hashtable ht		= 	util.getProfitCenterListLatest();
										Hashtable ht		= 	util.getProfitCenterList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id			=	0;
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			=	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); %>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td width="24%" align="right">Cost Center <span class="mandatory">*</span></td>
							<td width="26%">
								<select id="costCenterId" name="costCenterId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCostCenterList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int valId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); 
												if(id==1001){%>
													<option value="<%=id%>" selected="true" ><%=desc%></option>
												<%}%>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td width="25%" align="right"></td>
							<td width="25%"> 
								
							</td>
						</tr>
						<tr>
							<td align="right">Price Control <span class="mandatory">*</span></td>
							<td>
								<select id="priceControl" name="priceControl" class="input_field_mdropdown validate[required]" onChange="showPriceFields(this.value)">
									<option value="">Select</option>
									<!-- <option value="Moving Average Price">Moving Average Price</option> -->
									<option value="Standard Price" selected="true" >Standard Price</option>
								</select>
							</td>
							<td align="right" id="sp1">Standard Price <span class="mandatory">*</span></td>
							<td id="sp2"><input type="text" class="input_field_medium validate[required,custom[number],maxSize[10]]" id="standardPrice" name="standardPrice" value="0" /></td>
							<td align="right" id="mp1" style="display:none;">Moving Price <span class="mandatory">*</span></td>
							<td id="mp2" style="display:none;"><input type="text" class="input_field_medium validate[required,custom[number],maxSize[10]]" id="movingPrice" name="movingPrice"/></td>
						</tr>
						<tr>
									    <td align="right" class="prefix">Interpretation</td>
										<td colspan="4"><textarea name="interpretation" id="interpretation" cols="100" rows="4"style="width: 150px; height: 95px;"></textarea></td>
										
									</tr>
						<tr><td colspan="4">&nbsp;</td></tr>
						<tr>
							<th align="right" colspan="5">
					<%			if(request.getAttribute("buttonText") != null && request.getAttribute("buttonText").equals("update")) {	%>
									<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateMaterialMaster')" ondblclick="set('updateMaterialMaster')"/>
									<input type="button" value="Reset" name="reset" id="reset" onclick="loadValues();">
					<%			} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveMM');" ondblclick="set('saveMM')"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
									
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="materialId" name="materialId"/>
								<input type="hidden" id="listOfMolecules" name="listOfMolecules"/>
								<input type="hidden" id="listOfTests" name="listOfTests" value=""/>
								<input type="hidden" id="listOfSubStores" name="listOfSubStores" value=""/>
								<input type="hidden" id="subStoreLength" name="subStoreLength" value=""/>
								<input type="hidden" id="listOfFilmTypes" name="listOfFilmTypes" value=""/>
								<input type="hidden" id="centralStoreId" name="centralStoreId"/>
								<input type="hidden" id="mtposMaraAll" name="mtposMaraAll" />
								<input type="hidden" id="machineID" name="machineID"/>
								<input type="hidden" id="machineServiceCode" name="machineServiceCode"/>
								<input type="hidden" id="machineServiceName" name="machineServiceName"/>
								<input type="hidden" id="machineID2" name="machineID2"/>
								<input type="hidden" id="machineServiceCode2" name="machineServiceCode2"/>
								<input type="hidden" id="machineServiceName2" name="machineServiceName2"/>
								<input type="hidden" id="hsnGrpId" name="hsnGrpId"/>
								<input type="hidden" id="labMaterialId" name="labMaterialId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
