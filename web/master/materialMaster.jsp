<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialGeneralTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialMrpTbl"%>
<%@ page import="com.cgsl.neura.bean.ConversionFactorTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialServiceRadiologyTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterTestTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterTestgroupTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialPharmacyTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterMaterialStoreTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl" scope="page"/>
<jsp:useBean id="genForm" class="com.cgsl.neura.bean.MasterMaterialGeneralTbl" scope="page"/>
<jsp:useBean id="mrpForm" class="com.cgsl.neura.bean.MasterMaterialMrpTbl" scope="page"/>
<jsp:useBean id="conForm" class="com.cgsl.neura.bean.ConversionFactorTbl" scope="page"/>
<jsp:useBean id="radForm" class="com.cgsl.neura.bean.MasterMaterialServiceRadiologyTbl" scope="page"/>
<jsp:useBean id="labTestForm" class="com.cgsl.neura.bean.MasterTestTbl" scope="page"/>
<jsp:useBean id="labTestGrpForm" class="com.cgsl.neura.bean.MasterTestgroupTbl" scope="page"/>
<jsp:useBean id="pharmacyForm" class="com.cgsl.neura.bean.MasterMaterialPharmacyTbl" scope="page"/>
<jsp:useBean id="storeForm" class="com.cgsl.neura.bean.MasterMaterialStoreTbl" scope="page"/>
	<head>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script>
		
		<%	TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);	%>
			
			function set(target) {
				document.saveForm.dispatch.value							=	target;
			}

			function displayData(val,flag) {
				$('#saveForm').validationEngine('hideAll');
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
				if(val == 1002) {		// radiology
					document.getElementById("generalTable").style.display 	= 	"none";
					document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"table";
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
					document.getElementById("purchaseTable").style.display 	= 	"table";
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
				} else if(val == 1004 || val == 1007) {		// laboratory / Blood Bank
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
				} else if(val == 1005 || val == 1008 || val == 1009) {		// Consumables / Dietary / House Keeping
					document.getElementById("generalTable").style.display 	= 	"table";
					document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"none";
					document.getElementById("purchaseTable").style.display 	= 	"table";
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
					document.getElementById("purchaseTable").style.display 	= 	"table";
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
				} else {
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
			}
			
			function reorderPointFunction(value) {
				if(value == 1001) {
					var val 	= 	document.getElementById("reorderPoint").value;
					if(val == "0") {
						document.saveForm.reorderPoint.disabled				=	false;
						document.getElementById("reorderPoint").value 		=	"";
						document.getElementById("reorderPoint").focus();
					}  
				} else {
					document.getElementById("reorderPoint").value 			=	"0";
					document.saveForm.reorderPoint.disabled					=	true;
				}
			}
			
			function lotSizeFunction(value) {
				if(value == 1002) {
					var val 	= 	document.getElementById("maxStockLevel").value;
					if(val == "0") {
						document.saveForm.maxStockLevel.disabled			=	false;
						document.getElementById("maxStockLevel").value 		=	"";
						document.getElementById("maxStockLevel").focus();
					}  
				} else {
					document.getElementById("maxStockLevel").value 			=	"0";
					document.saveForm.maxStockLevel.disabled				=	true;
				}
			}
			
			function showPriceFields(value) {
				if(value == "Standard Price") {
					document.getElementById("sp1").style.display 			= 	"table-cell";
					document.getElementById("sp2").style.display 			= 	"table-cell";
					document.getElementById("mp1").style.display 			= 	"none";
					document.getElementById("mp2").style.display 			= 	"none";
					document.getElementById("movingPrice").value			=	"";
				} else {
					document.getElementById("standardPrice").value			=	"";
					document.getElementById("sp1").style.display 			= 	"none";
					document.getElementById("sp2").style.display 			= 	"none";
					document.getElementById("mp1").style.display 			= 	"table-cell";
					document.getElementById("mp2").style.display 			= 	"table-cell";
				}
			}
			
			function checkFixedLotSize() {
				var val 		= 	document.getElementById("maxStockLevel").value;
				var lotSize 	= 	document.getElementById("lotSize").value;
				if(val == "" && lotSize == 1002) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Material Master', 
						message:  'Please Enter Max Stock level', 
						timeout:   2000 
					});
					document.getElementById("maxStockLevel").focus();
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
			
			function cssdSetsFun(value) {
				if(value == "cssdSets") {
					document.getElementById("cssdItem1").style.display 		= 	"table-cell";
					document.getElementById("cssdItem2").style.display 		= 	"table-cell";
				} else {
					document.getElementById("cssdItem1").style.display 		= 	"none";
					document.getElementById("cssdItem2").style.display 		= 	"none";
				}
			}
			
			function displayTestRow(value) {
				if(value == "TestGroup") {
					document.getElementById("testRow").style.display 		= 	"table-row";
				} else {
					document.getElementById("testRow").style.display 		= 	"none";
				}
			}
			
			function getSelectedValues(selectCount,optionList) {
				document.getElementById(selectCount).value	=	"";
				var count 		= 	0;
				var list 		=	 new Array();
				var obj 		= 	document.getElementById(optionList);
				for(var i=0;i< obj.options.length;i++) {
					if(obj.options[i].selected) {
						if(obj.options[i].value!="") {
							list[count]		= 	obj.options[i].value;
							count++;
						}
					}
				}
				document.getElementById(selectCount).value	=	list;
			}
			
			function getSelectedSubStores(selectCount,optionList) {
				var matGroup	= 	document.getElementById("materialGroup").value;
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
			
			function fetchFilmSizesFromFilmTypes(optionList,fVal) {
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
							count++;
						}
					}
				}
				var ftype 		= 	document.getElementById('filmType').value;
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
			
			window.onload 		= 	function() {
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Material Master', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		} 	%>
			}
			
			function loadValues() { 
		<%		if(request.getAttribute("formBean") != null) {
					form 		=	(MasterMaterialServiceHeaderTbl)request.getAttribute("formBean"); %>
					document.getElementById("materialId").value='<%=form.getMaterialServiceId()%>';
					document.getElementById("materialServiceDesc").value='<%=form.getMaterialServiceDesc()%>';
					$("select[name='materialType'] option[value='<%=form.getMasterServiceMaterialTypeTbl().getServiceMaterialTypeId()%>']").attr("selected", true);
					$("select[name='serviceEntity'] option[value='<%=form.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("selected", true);
					$("select[name='locationId'] option[value='<%=form.getMasterLocationTbl().getLocationId()%>']").attr("selected", true);
					$("select[name='materialGroup'] option[value='<%=form.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()%>']").attr("selected", true);
					document.getElementById('centralStore').value='<%=form.getMasterStoreTbl().getStoreDesc()%>';
					document.getElementById('centralStoreId').value='<%=form.getMasterStoreTbl().getStoreId()%>';
		<%			if(form.getMasterDepartmentTbl() != null) { %>		
						$("select[name='deptId'] option[value='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("selected", true);
		<%			}	%>		
					$("select[name='baseUnit'] option[value='<%=form.getMasterBaseUnitTbl().getBaseUnitId()%>']").attr("selected", true);
		<%			if(form.getMasterOrderUnitTbl() != null) { %>		
						$("select[name='orderUnit'] option[value='<%=form.getMasterOrderUnitTbl().getOrderUnitId()%>']").attr("selected", true);
		<%			}	%>			
					$("select[name='valuationClass'] option[value='<%=form.getMasterValuationClassTbl().getValuationClassId()%>']").attr("selected", true);
		<%			if(form.getMasterProfitCenterTbl() != null) { %>			
						$("select[name='profitCenter'] option[value='<%=form.getMasterProfitCenterTbl().getProfitCenterId()%>']").attr("selected", true);
		<%			}	%>
					displayData('<%=form.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()%>',1);
					// price control
					var obj 	= 	document.getElementById("priceControl")
					for(var i=0;i< obj.options.length;i++) {
						if(obj.options[i].text == '<%=form.getPriceControl()%>') {
							obj.options[i].selected 	= 	true;
							showPriceFields(obj.options[i].text);
		<% 					if(form.getPriceControl().equals("Standard Price")) { %>
								document.getElementById("standardPrice").value	=	'<%=form.getStandaredPrice()%>';
		<%					} else if(form.getPriceControl().equals("Moving Average Price")) {	%>
								document.getElementById("movingPrice").value	=	'<%=form.getMovingPrice()%>';
		<%					}	%>					
						}
					} // end of price Control
		<%		} if(request.getAttribute("generalBean") != null) {
					genForm 	=	(MasterMaterialGeneralTbl)request.getAttribute("generalBean"); %>
		<%			if(genForm.getWeight() != null) { 			%>
						document.getElementById("weight").value					=	'<%=genForm.getWeight()%>';
		<%			} if(genForm.getVolume() != null) {			%>			
						document.getElementById("volume").value					=	'<%=genForm.getVolume()%>';
		<%			} if(genForm.getDimension() != null) {		%>			
						document.getElementById("dimension").value				=	'<%=genForm.getDimension()%>';
		<%			} if(genForm.getMinSelfLife() != null) {	%>			
						document.getElementById("minRemainingSelfLife").value	=	'<%=genForm.getMinSelfLife()%>';
		<%			} if(genForm.getTotalSelfLife() != null) {	%>			
						document.getElementById("totSelfLife").value			=	'<%=genForm.getTotalSelfLife()%>';
		<%			} if(genForm.getCalories() != null) {		%>			
						document.getElementById("calories").value				=	'<%=genForm.getCalories()%>';
		<%			}
					if(form.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId() == 1006) { 
						if(genForm.getCssdMaterialType().equals("cssdSets")) { 	%>
							document.getElementById("cssdType1").click();
		<%				}
					} if(genForm.getMasterWeightUnitTbl() != null) { %>			
						$("select[name='weightUnits'] option[value='<%=genForm.getMasterWeightUnitTbl().getWeightUnitId()%>']").attr("selected", true);
		<%			} if(genForm.getMasterExternalMaterialGroupTbl() != null) { %>			
						$("select[name='externalMaterialGroup'] option[value='<%=genForm.getMasterExternalMaterialGroupTbl().getExternalMaterialGroupId()%>']").attr("selected", true);
		<%			} if(genForm.getMasterVolumeUnitTbl() != null) { %>			
						$("select[name='volumeUnits'] option[value='<%=genForm.getMasterVolumeUnitTbl().getVolumeUnitId()%>']").attr("selected", true);
		<%			} if(genForm.getMasterMaterialGroupPackingTbl() != null) { %>			
						$("select[name='materialGroupPacking'] option[value='<%=genForm.getMasterMaterialGroupPackingTbl().getMaterialGroupPackingId()%>']").attr("selected", true);
		<%			} if(genForm.getMasterBuyingGroupTbl() != null) { %>			
						$("select[name='buyingGroup'] option[value='<%=genForm.getMasterBuyingGroupTbl().getBuyingGroupId()%>']").attr("selected", true);
		<%			}
				} if(request.getAttribute("mrpBean") != null) {
					mrpForm 	=	(MasterMaterialMrpTbl)request.getAttribute("mrpBean"); %>
		<%			if(mrpForm.getRecorderPoint() != null) {	%>			
						document.getElementById("reorderPoint").value			=	'<%=mrpForm.getRecorderPoint()%>';
		<%			} if(mrpForm.getMaxStockLevel() != null) {	%>			
						document.getElementById("maxStockLevel").value			=	'<%=mrpForm.getMaxStockLevel()%>';
		<%			} if(mrpForm.getMinLotSize() != null) {		%>						
						document.getElementById("minLotSize").value				=	'<%=mrpForm.getMinLotSize()%>';
		<%			} if(mrpForm.getMaxLotSize() != null) {		%>						
						document.getElementById("maxLotSize").value				=	'<%=mrpForm.getMaxLotSize()%>';
		<%			} if(mrpForm.getRoundingValue() != null) {	%>						
						document.getElementById("roundValue").value				=	'<%=mrpForm.getRoundingValue()%>';
		<%			} if(mrpForm.getPurchaseProcessingTime() != null) {	%>						
						document.getElementById("purchaseProcessTime").value	=	'<%=mrpForm.getPurchaseProcessingTime()%>';
		<%			} if(mrpForm.getGrProcessingTime() != null) {		%>						
						document.getElementById("grProcessingTime").value		=	'<%=mrpForm.getGrProcessingTime()%>';
		<%			} if(mrpForm.getPlannedDeliveryTime() != null) {	%>						
						document.getElementById("planDeliveryTime").value		=	'<%=mrpForm.getPlannedDeliveryTime()%>';
		<%			} if(mrpForm.getMasterAbcIndicatorTbl() != null) { %>			
						$("select[name='abcIndicator'] option[value='<%=mrpForm.getMasterAbcIndicatorTbl().getAbcIndicatorId()%>']").attr("selected", true);
		<%			} if(mrpForm.getEmpDetailsTbl() != null) { %>			
						$("select[name='mrpController'] option[value='<%=mrpForm.getEmpDetailsTbl().getEmployeeId()%>']").attr("selected", true);
		<%			} if(mrpForm.getMasterMrpTypeTbl() != null) { %>			
						$("select[name='mrpType'] option[value='<%=mrpForm.getMasterMrpTypeTbl().getMrpTypeId()%>']").attr("selected", true);
						reorderPointFunction(<%=mrpForm.getMasterMrpTypeTbl().getMrpTypeId()%>);
		<%			} if(mrpForm.getMasterLotsizeTbl() != null) { %>			
						$("select[name='lotSize'] option[value='<%=mrpForm.getMasterLotsizeTbl().getLotSizeId()%>']").attr("selected", true);
						lotSizeFunction(<%=mrpForm.getMasterLotsizeTbl().getLotSizeId()%>);
		<%			}
				}  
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
						document.getElementById("showFilmsizes").style.display 	= 	"table-cell";
						document.getElementById("listOfFilmTypes").value		=	list;
		<%			} 
				} catch (Exception e) {
					e.printStackTrace();
				}
				if(request.getAttribute("radBean") != null) {
					radForm 	= 	(MasterMaterialServiceRadiologyTbl)request.getAttribute("radBean");
					if(radForm.getInstructions() != null) {		%>			
						document.getElementById("radioInstructions").value		=	'<%=radForm.getInstructions()%>';
		<%			} if(radForm.getMasterRadiologyTestTypeTbl() != null) { %>			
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
		<%		}				
				Vector listOfMolecules 		= 	new Vector();  // pharmacy molecules display
				try {
					if(request.getAttribute("listOfMolecules") != null) {
						String str 			= 	request.getAttribute("listOfMolecules").toString();
						StringTokenizer st	= 	new StringTokenizer(str,","); %>
						var list 			=	 new Array();
						var count 			= 	0;
		<%				while(st.hasMoreTokens()) {
							int molecule 	= 	Integer.parseInt(st.nextToken());
							listOfMolecules.add(molecule);	 %>
							list[count]		=	'<%=molecule%>';
							count++;
		<%				}  	%>
						document.getElementById("listOfMolecules").value		=	list;
		<%			} 
				} catch (Exception e) {
					e.printStackTrace();
				}
				Vector listOfSubStores 		= 	new Vector();  // SubStores display
				try {
					if(request.getAttribute("listOfSubStores") != null) {
						String str 			= 	request.getAttribute("listOfSubStores").toString();
						StringTokenizer st	= 	new StringTokenizer(str,","); %>
						var list 			=	 new Array();
						var count 			= 	0;
		<%				while(st.hasMoreTokens()) {
							int store 	 	= 	Integer.parseInt(st.nextToken());
							listOfSubStores.add(store);	 %>
							list[count]		=	'<%=store%>';
							count++;
		<%				}  	%>
						document.getElementById("listOfSubStores").value		=	list;
		<%			} 
				} catch (Exception e) {
					e.printStackTrace();
				}
				ArrayList storeList 		= 	new ArrayList();
				if(request.getAttribute("storeList") != null) {	%>
					var subStores 			= 	document.getElementById("listOfSubStores").value;   // selecting multiple values for stores
					$('#subStores').find('option').prop("selected", false);
					if(subStores != "") {
						splitText 			= 	subStores.split(",");
						$.each(splitText, function(k,v) {
							$("#subStores").children("option[value="+v+"]").attr("selected","selected");
						});
					}
					deleteRowFromSubStoreTable();
		<%			storeList 				=	(ArrayList)request.getAttribute("storeList");
					Iterator storeItr		=	storeList.iterator();
					int i 					= 	1;
					while(storeItr.hasNext()) {
						MasterMaterialStoreTbl storeTbl	=	(MasterMaterialStoreTbl) storeItr.next(); %>
						document.getElementById("subStoreTable").style.display 		= 	"table";
						addRowToSubStoreTable('<%=storeTbl.getMasterStoreTbl().getStoreDesc()%>');
						document.getElementById("storeReorderLevel"+'<%=i%>').value	=	<%=storeTbl.getStoreReorderLevel()%>;	
						document.getElementById("replishmentQuality"+'<%=i%>').value=	<%=storeTbl.getReplenishmentQuality()%>;	
						document.getElementById("periodIndicator"+'<%=i%>').value	=	<%=storeTbl.getPeriodIndicator()%>;	
						document.getElementById("totalStock"+'<%=i%>').value	=	<%=storeTbl.getTotalStock()%>;		
		<%				i++;
					}
				}
				if(request.getAttribute("pharmacyBean") != null) {
					pharmacyForm 			=	(MasterMaterialPharmacyTbl)request.getAttribute("pharmacyBean");
					if(pharmacyForm.getDosage() != null) {	%>			
						document.getElementById("dosage").value					=	'<%=pharmacyForm.getDosage()%>';
		<%			} if(pharmacyForm.isAdult()) {			%>			
						document.getElementById("adult").checked				=	true;
		<%			} if(pharmacyForm.isPaediatric()) {		%>			
						document.getElementById("pediatric").checked			=	true;
		<%			} if(pharmacyForm.getMasterDrugCategoryTbl() != null) { %>			
						$("select[name='drugCategory'] option[value='<%=pharmacyForm.getMasterDrugCategoryTbl().getDrugCategoryId()%>']").attr("selected", true);
		<%			} if(pharmacyForm.getManufacturerName() != null) {	%>			
						document.getElementById("manufacturerName").value		=	'<%=pharmacyForm.getManufacturerName()%>';
		<%			} if(pharmacyForm.getManufacturerPrefix() != null) {	%>			
						document.getElementById("manufacturerPrefix").value		=	'<%=pharmacyForm.getManufacturerPrefix()%>';
		<%			} if(pharmacyForm.getScheduled() != null) { %>			
						$("select[name='scheduled'] option[value='<%=pharmacyForm.getScheduled()%>']").attr("selected", true);
		<%			} if(pharmacyForm.getBrandId() != null) { %>			
						document.getElementById("brandId").value				=	'<%=pharmacyForm.getBrandId()%>';	
		<%			} if(pharmacyForm.getGenericId() != null) { %>			
						document.getElementById("genericId").value				=	'<%=pharmacyForm.getGenericId()%>';
		<%			}	%>
					var molecules 			= 	document.getElementById("listOfMolecules").value;   // selecting multiple values for molecules
					$('#molecule').find('option').prop("selected", false);
					if(molecules != "") {
						splitText 			= 	molecules.split(",");
						$.each(splitText, function(k,v) {
							$("#molecule").children("option[value="+v+"]").attr("selected","selected");
						});
					}
		<%		}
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
				}				
				if(request.getAttribute("labTestBean") != null) {
					labTestForm 			=	(MasterTestTbl)request.getAttribute("labTestBean"); %>
					document.getElementById("test1").click();
		<%			if(labTestForm.getVolumeRequired() != null) {		%>			
						document.getElementById("volumeRequired").value			=	'<%=labTestForm.getVolumeRequired()%>';
		<%			} if(labTestForm.getExpectedTimeDays() != null) {	%>			
						document.getElementById("expectedTime").value			=	'<%=labTestForm.getExpectedTimeDays()%>';
		<%			} if(labTestForm.getSampleCollectionRequried()) {	%>			
						document.getElementById("sampleCollection").checked		=	true;
		<%			} if(labTestForm.getOutSourceSampled()) {			%>			
						document.getElementById("outSourceSampled").checked		=	true;
		<%			} if(labTestForm.getMsLaboratorySpTbl() != null) { %>			
						$("select[name='labName'] option[value='<%=labTestForm.getMsLaboratorySpTbl().getLaboratorySpId()%>']").attr("selected", true);
		<%			} if(labTestForm.getMasterSampleTypeTbl() != null) { %>			
						$("select[name='sampleType'] option[value='<%=labTestForm.getMasterSampleTypeTbl().getSampleTypeId()%>']").attr("selected", true);
		<%			} if(labTestForm.getMasterContainerTypeTbl() != null) { %>			
						$("select[name='containerType'] option[value='<%=labTestForm.getMasterContainerTypeTbl().getContainerTypeId()%>']").attr("selected", true);
		<%			} if(labTestForm.getMasterTestMethodTbl() != null) { %>			
						$("select[name='testMethod'] option[value='<%=labTestForm.getMasterTestMethodTbl().getTestMethodId()%>']").attr("selected", true);
		<%			} 
				} if(request.getAttribute("labTestGroupBean") != null) {
					labTestGrpForm 			=	(MasterTestgroupTbl)request.getAttribute("labTestGroupBean"); %>
					document.getElementById("test2").click();
		<%			if(labTestGrpForm.getVolumeRequired() != null) {	%>			
						document.getElementById("volumeRequired").value			=	'<%=labTestGrpForm.getVolumeRequired()%>';
		<%			} if(labTestGrpForm.getExceptedTimeDays() != null) {%>			
						document.getElementById("expectedTime").value			=	'<%=labTestGrpForm.getExceptedTimeDays()%>';
		<%			} if(labTestGrpForm.getSampleCollectionRequired()) {	%>			
						document.getElementById("sampleCollection").checked		=	true;
		<%			} if(labTestGrpForm.getOutSourceSampled()) {			%>			
						document.getElementById("outSourceSampled").checked		=	true;
		<%			} if(labTestGrpForm.getMsLaboratorySpTbl() != null) { %>			
						$("select[name='labName'] option[value='<%=labTestGrpForm.getMsLaboratorySpTbl().getLaboratorySpId()%>']").attr("selected", true);
		<%			} if(labTestGrpForm.getMasterSampleTypeTbl() != null) { %>			
						$("select[name='sampleType'] option[value='<%=labTestGrpForm.getMasterSampleTypeTbl().getSampleTypeId()%>']").attr("selected", true);
		<%			} if(labTestGrpForm.getMasterContainerTypeTbl() != null) { %>			
						$("select[name='containerType'] option[value='<%=labTestGrpForm.getMasterContainerTypeTbl().getContainerTypeId()%>']").attr("selected", true);
		<%			} if(labTestGrpForm.getMasterTestMethodTbl() != null) { %>			
						$("select[name='testMethod'] option[value='<%=labTestGrpForm.getMasterTestMethodTbl().getTestMethodId()%>']").attr("selected", true);
		<%			} 	%>
					var tests = document.getElementById("listOfTests").value;   // selecting multiple values for tests
					$('#selectTest').find('option').prop("selected", false);
					if(tests != "") {
						splitText = tests.split(",");
						$.each(splitText, function(k,v) {
							$("#selectTest").children("option[value="+v+"]").attr("selected","selected");
						});
					}
		<%		}		%>
				conversionUnits(); // conversion units display
		<%		if(request.getAttribute("conBean") != null) {
					conForm 				=	(ConversionFactorTbl)request.getAttribute("conBean"); %>
		<%			if(conForm.getBaseUnitQuantity() != null) {			%>		
						document.getElementById("baseUnitQty").value			=	'<%=conForm.getBaseUnitQuantity()%>';
		<%			} if(conForm.getOrderUnitQuantity() != null) {		%>					
						document.getElementById("orderUnitQty").value			=	'<%=conForm.getOrderUnitQuantity()%>';
		<%			} 
				}		%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				loadValues();
			});
			
			function viewHistory(){
				var value=document.getElementById('materialId').value;
				targetWin = window.open('changeHistory.jsp?name=Material ID&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material Master</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="materialMasterAction.do" method="post">
					<table width="100%">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Header Data</legend></fieldset></td>
						</tr>
						<tr>
							<td width="24%" align="right">Material Name <span class="mandatory">*</span></td>
							<td width="26%"><input type="text" id="materialServiceDesc" name="materialServiceDesc" class="input_field_mlarge validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"/></td>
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
										if(form.getMasterServiceMaterialTypeTbl() != null) {
											materialTypeId	=	form.getMasterServiceMaterialTypeTbl().getServiceMaterialTypeId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); 
												if(id == materialTypeId) {	%>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {					%>
													<option value="<%=id%>"><%=desc%></option>
					<%	  						}
											}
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
										if(form.getMasterServiceEntityTbl() != null) {
											serviceEntityId	=	form.getMasterServiceEntityTbl().getServiceEntityId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 	 		= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	
												if(id == serviceEntityId) {	%>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   					%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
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
					<% 				try {
										Hashtable ht		= 	null;
										ArrayList listOfIds = 	null;
										int serviceEntityId = 	0;
										if(form.getMasterServiceEntityTbl() != null) {
											serviceEntityId	=	form.getMasterServiceEntityTbl().getServiceEntityId(); 
											ht				=	util.getLocationsListByServiceEntity(serviceEntityId);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}
										Integer id			=	0; 
										String desc			=	"";
										int locId			=	0;
										if(form.getMasterLocationTbl() != null) {
											locId			=	form.getMasterLocationTbl().getLocationId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == locId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Material Group <span class="mandatory">*</span></td>
							<td>
								<select id="materialGroup" name="materialGroup" class="input_field_mdropdown validate[required]" onChange="displayData(this.value,0)">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		=	util.getMasterServiceMaterialGroupList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int mgId			=	0;
										if(form.getMasterServiceMaterialGroupTbl() != null) {
											mgId			=	form.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == mgId) {    %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td align="right">Department <span class="mandatory">*</span></td>
							<td>
								<select class="input_field_mdropdown validate[required]" id="deptId" name="deptId">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		=	util.getDepartmentList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int deptId			=	0;
										if(form.getMasterDepartmentTbl() != null) {
											deptId			=	form.getMasterDepartmentTbl().getDeptId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	
												if(id == deptId) {  %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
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
										if(form.getMasterBaseUnitTbl() != null) {
											uomId			=	form.getMasterBaseUnitTbl().getBaseUnitId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= ht.get(id).toString();
												if(id == uomId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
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
												if(listOfSubStores.contains(id)) { 	%>					
													<option value="<%=id%>" selected="selected"><%=desc%></option>
					<%							} else {							%>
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
										if(genForm.getMasterWeightUnitTbl() != null) {
											weightId		=	genForm.getMasterWeightUnitTbl().getWeightUnitId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == weightId) {    %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   %>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
										if(genForm.getMasterExternalMaterialGroupTbl() != null) {
											extMgId			=	genForm.getMasterExternalMaterialGroupTbl().getExternalMaterialGroupId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == extMgId) {   	%>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   				%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
										if(genForm.getMasterVolumeUnitTbl() != null) {
											volumeId		=	genForm.getMasterVolumeUnitTbl().getVolumeUnitId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == volumeId) {    %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   				%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
										if(genForm.getMasterMaterialGroupPackingTbl() != null) {
											mgPackId		=	genForm.getMasterMaterialGroupPackingTbl().getMaterialGroupPackingId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == mgPackId) {    %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   %>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
							<td width="24%" align="right">Lab Name <span class="mandatory">*</span></td>
							<td width="26%">
								<select id="labName" name="labName" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getLabsList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int labNameId		=	0;
										if(labTestForm.getMsLaboratorySpTbl() != null) {  		// lab test is single
											labNameId		=	Integer.parseInt(labTestForm.getMsLaboratorySpTbl().getLaboratorySpId()); 
										}
										if(labTestGrpForm.getMsLaboratorySpTbl() != null) {  	// lab test is group
											labNameId		=	Integer.parseInt(labTestForm.getMsLaboratorySpTbl().getLaboratorySpId()); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == labNameId) {	%>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   				%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td width="25%" align="right">Sample type <span class="mandatory">*</span></td>
							<td width="25%"> 
								<select id="sampleType" name="sampleType" class="input_field_mdropdown validate[required]" onChange="getTestsList(this.value,'selectTest')">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getSampleTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int sampleTypeId	=	0;
										if(labTestForm.getMasterSampleTypeTbl() != null) {  	// lab test is single
											sampleTypeId	=	labTestForm.getMasterSampleTypeTbl().getSampleTypeId(); 
										}
										if(labTestGrpForm.getMasterSampleTypeTbl() != null) { 	// lab test is group
											sampleTypeId	=	labTestGrpForm.getMasterSampleTypeTbl().getSampleTypeId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == sampleTypeId) {    %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   %>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Test Type</td>
							<td>
								<input type="radio" name="test" id="test1" value="Test" onClick="displayTestRow(this.value)"/> Test
								<input type="radio" name="test" id="test2" value="TestGroup" onClick="displayTestRow(this.value)" checked="true"/> TestGroup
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
										if(labTestForm.getMasterContainerTypeTbl() != null) {		// lab test is single
											containerTypeId	=	labTestForm.getMasterContainerTypeTbl().getContainerTypeId(); 
										}
										if(labTestGrpForm.getMasterContainerTypeTbl() != null) {	// lab test is group
											containerTypeId	=	labTestGrpForm.getMasterContainerTypeTbl().getContainerTypeId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == containerTypeId) {    	%>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   						%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
						</tr>
						<tr id="testRow">
							<td align="right">Select Test <span class="mandatory">*</span></td>
							<td> 
								<select id="selectTest" name="selectTest" multiple="multiple" size="4" class="input_field_mdropdown validate[required]" onChange="getSelectedValues('listOfTests','selectTest')">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	null;
										ArrayList listOfIds = 	null;
										int sampleTypeId 	= 	0;
										if(labTestGrpForm.getMasterSampleTypeTbl() != null) {
											sampleTypeId	=	labTestGrpForm.getMasterSampleTypeTbl().getSampleTypeId(); 
											ht				=	util.getTestListFromSampleType(sampleTypeId);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}					
										Integer id			=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(listOfTests.contains(id)) { 	%>					
													<option value="<%=id%>" selected="selected"><%=desc%></option>
					<%							} else {						%>
													<option value="<%=id%>"><%=desc%></option>
					<%							}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
							<td>&nbsp;</td>
							<td>&nbsp;</td>
						</tr>
						<tr>
							<td align="right">Volume required <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[5]]" id="volumeRequired" name="volumeRequired"/>(ml)</td>
							<td align="right">Test Method</td>
							<td> 
								<select id="testMethod" name="testMethod" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getTestMethodList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int testMethodId	=	0;
										if(labTestForm.getMasterTestMethodTbl() != null) {		// lab test is single
											testMethodId	=	labTestForm.getMasterTestMethodTbl().getTestMethodId(); 
										}
										if(labTestGrpForm.getMasterTestMethodTbl() != null) {	// lab test is group
											testMethodId	=	labTestGrpForm.getMasterTestMethodTbl().getTestMethodId();
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == testMethodId) {    %>
													<option value="<%=id%>" selected> <%=desc%></option>
					<%							} else {   					%>
													<option value="<%=id%>"> <%=desc%></option>
					<%					  		}
								  			}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Expected Time</td>
							<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id="expectedTime" name="expectedTime"/>(days)</td>
							<td align="right">Sensitive result</td>
							<td><input type="checkbox" name="sensitiveResult" id="sensitiveResult" value="true"/></td>
						</tr>
						<tr>
							<td align="right">Out Source Sampled</td>
							<td><input type="checkbox" id="outSourceSampled" name="outSourceSampled" value="true"/></td>
							<td align="right">Sample Collection Required</td>
							<td><input type="checkbox" name="sampleCollection" id="sampleCollection" value="true"/></td>
						</tr>
					</table>
					<table width="100%" border="0" id="radTable" style="display:none;">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Radiology Data</legend></fieldset></td>
						</tr>
						<tr>
							<td width="24%" align="right">Test Type <span class="mandatory">*</span></td>
							<td width="26%">
								<select id="radiologyTestType" name="radiologyTestType" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getTestTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int testTypeId		=	0;
										if(radForm.getMasterRadiologyTestTypeTbl() != null) {
											testTypeId		=	radForm.getMasterRadiologyTestTypeTbl().getTestTypeId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == testTypeId) {    	%>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   					%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  	%>
								</select>
							</td>
							<td width="25%" align="right">Film Type</td>
							<td width="25%"> 
								<select id="filmType" name="filmType" multiple="multiple" size="5" class="input_field_mdropdown" onChange="fetchFilmSizesFromFilmTypes('filmType',0)">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getFilmTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString(); 
												if(filmTypeList.contains(id)) { %>					
													<option value="<%=id%>" selected="selected"><%=desc%></option>
					<%							} else {						%>
													<option value="<%=id%>"><%=desc%></option>
					<%							}
											}
										}	
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
								<input type="button" id="showFilmsizes" name="showFilmsizes" value="Show" style="display:none;" onClick="fetchFilmSizesFromFilmTypes('filmType','<%=form.getMaterialServiceId()%>')"/> 
							</td>
						</tr>
						<tr>
							<td align="right">Instructions <span class="mandatory">*</span></td>
							<td><textarea style="border: outset;overflow:auto;" class="input_textarea validate[required]" cols="26" rows="6" name="radioInstructions" id="radioInstructions"></textarea></td>
							<td>&nbsp;</td>
							<td>&nbsp;</td>					
						</tr> 
					</table>
					<table width="100%" border="0" id="pharmacyTable" style="display:none;">
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Pharmacy Data</legend></fieldset></td>
						</tr>
						<tr>
							<td width="24%" align="right">Molecule <span class="mandatory">*</span></td>
							<td width="26%">
								<select id="molecule" name="molecule" multiple="multiple" size="16" class="input_field_ldropdown validate[required]" onChange="getSelectedValues('listOfMolecules','molecule')">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getMoleculeDetailList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();   
												if(listOfMolecules.contains(id)) { 	%>					
													<option value="<%=id%>" selected="selected"><%=desc%></option>
					<%							} else {							%>
													<option value="<%=id%>"><%=desc%></option>
					<%							}
											}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td width="50%">
								<table width="100%">
									<tr>
										<td width="50%" align="right">Dosage</td>
										<td width="50%"><input type="text" class="input_field_medium validate[custom[onlyLettersNumbersSpace],maxSize[30]]" id="dosage" name="dosage"/></td>
									</tr>
									<tr>
										<td align="right">Category</td>
										<td>
											<select id="drugCategory" name="drugCategory" class="input_field_mdropdown">
												<option value="">Select</option>
					<% 							try{
													Hashtable ht		= 	util.getDrugCategoryList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0;
													String desc			=	"";
													int drugCategoryId 	= 	0;
													if(pharmacyForm.getMasterDrugCategoryTbl() != null) {
														drugCategoryId	=	pharmacyForm.getMasterDrugCategoryTbl().getDrugCategoryId(); 
													}
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString(); 
															if(id == drugCategoryId) { 	%>
																<option value="<%=id%>" selected><%=desc%></option>
					<%										} else {					%>
																<option value="<%=id%>"><%=desc%></option>
					<%	  									}
														}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
									</tr>
									<tr align="left">
										<td align="right">Adult</td>
										<td><input type="checkbox" name="adult" id="adult" value="true"/></td>
									</tr>
									<tr align="left">
										<td align="right">Pediatric</td>
										<td><input type="checkbox" name="pediatric" id="pediatric" value="true"/></td>
									</tr>
									<tr align="left">
										<td align="right">Manufacturer <span class="mandatory">*</span></td>
										<td><input type="text" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[200]]" id="manufacturerName" name="manufacturerName"/></td>
									</tr>
									<tr align="left">
										<td align="right">Manufacturer Prefix <span class="mandatory">*</span></td>
										<td><input type="text" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],minSize[3],maxSize[3]]" id="manufacturerPrefix" name="manufacturerPrefix"/></td>
									</tr>
									<tr align="left">
										<td align="right">Scheduled <span class="mandatory">*</span></td>
										<td>
											<select id="scheduled" name="scheduled" class="input_field_mdropdown validate[required]">
												<option value="">Select</option>
												<option value="C">C</option>
												<option value="X">X</option>
												<option value="H">H</option>
											</select>
										</td>
									</tr>
									<tr>
										<td width="50%" align="right">Brand Id</td>
										<td width="50%"><input type="text" class="input_field_medium validate[custom[number],maxSize[15]]" id="brandId" name="brandId"/></td>
									</tr>
									<tr>
										<td width="50%" align="right">Generic Id</td>
										<td width="50%"><input type="text" class="input_field_medium validate[custom[number],maxSize[15]]" id="genericId" name="genericId"/></td>
									</tr>
								</table>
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
										if(genForm.getMasterBuyingGroupTbl() != null) {
											bgId			=	genForm.getMasterBuyingGroupTbl().getBuyingGroupId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == bgId) {    %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
										if(form.getMasterOrderUnitTbl() != null) {
											orderUnitId		=	form.getMasterOrderUnitTbl().getOrderUnitId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == orderUnitId) {    	%>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   					%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
							</td>
						</tr>
						<tr id="conversionRow" style="display:none;">
							<th colspan="2" align="right">Conversion Factor</th>
							<td colspan="2" align="center">
								<input type="text" class="input_field_small validate[custom[onlyNumbers],maxSize[5]]" name="baseUnitQty" id="baseUnitQty"/> <span id="unit1"></span> =
								<input type="text" class="input_field_small validate[custom[onlyNumbers],maxSize[5]]" name="orderUnitQty" id="orderUnitQty"/> <span id="unit2"></span>
							</td>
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
										if(mrpForm.getMasterAbcIndicatorTbl() != null) {
											abcId			=	mrpForm.getMasterAbcIndicatorTbl().getAbcIndicatorId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == abcId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
										if(mrpForm.getEmpDetailsTbl() != null) {
											mrpControllerId	=	mrpForm.getEmpDetailsTbl().getEmployeeId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == mrpControllerId) {    	%>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   						%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
										if(mrpForm.getMasterMrpTypeTbl() != null) {
											mrpTypeId		=	mrpForm.getMasterMrpTypeTbl().getMrpTypeId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == mrpTypeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {  				%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
										if(mrpForm.getMasterLotsizeTbl() != null) {
											lotSizeId		=	mrpForm.getMasterLotsizeTbl().getLotSizeId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == lotSizeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   				%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
										if(form.getMasterValuationClassTbl() != null) {
											valId			=	form.getMasterValuationClassTbl().getValuationClassId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == valId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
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
										Hashtable ht		= 	util.getProfitCenterList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0;
										String desc			=	"";
										int profitCenterId	=	0;
										if(form.getMasterProfitCenterTbl() != null) {
											profitCenterId	=	form.getMasterProfitCenterTbl().getProfitCenterId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == profitCenterId) {  %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   					%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
								  			}
										}
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Price Control <span class="mandatory">*</span></td>
							<td>
								<select id="priceControl" name="priceControl" class="input_field_mdropdown validate[required]" onChange="showPriceFields(this.value)">
									<option value="">Select</option>
									<option value="Moving Average Price">Moving Average Price</option>
									<option value="Standard Price">Standard Price</option>
								</select>
							</td>
							<td align="right" id="sp1">Standard Price <span class="mandatory">*</span></td>
							<td id="sp2"><input type="text" class="input_field_medium validate[required,custom[number],maxSize[10]]" id="standardPrice" name="standardPrice"/></td>
							<td align="right" id="mp1" style="display:none;">Moving Price <span class="mandatory">*</span></td>
							<td id="mp2" style="display:none;"><input type="text" class="input_field_medium validate[required,custom[number],maxSize[10]]" id="movingPrice" name="movingPrice"/></td>
						</tr>
						<tr><td colspan="4">&nbsp;</td></tr>
						<tr>
							<th align="right" colspan="5">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateMaterialMaster')"/>
										<input type="button" value="Reset" name="reset" id="reset" onclick="loadValues();">
										<input type="button" value="View History" onClick="viewHistory()" >
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('createMaterialMaster');"/>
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
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>