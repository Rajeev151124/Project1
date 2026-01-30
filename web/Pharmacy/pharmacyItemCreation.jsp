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
<%@ page import="com.cgsl.neura.bean.MasterStoreTbl"%> 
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
	        	if(target=='pharmacyItemCreationSave'){
					var formStatus=$('#saveForm').validationEngine('validate');	
					if(formStatus) {
						handleButtonClick();
					}
				}
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value							=	target;
				
			}
		
	        function Validate(event) {
                var regex = new RegExp("[a-z 0-9-+\/|.,()@#&=:;]");
                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                if (!regex.test(key)) {
                        event.preventDefault();
                        return false;
                }
        }
	        
	        var buttonClicked = false;
			function handleButtonClick() {
			  if (!buttonClicked) {
				buttonClicked = true; // Set flag to indicate button click
				// Perform your function or action here
				console.log('Button clicked!');
				// Reset the buttonClicked flag after a certain time (ex: 4 seconds)
				setTimeout(function() {
				  buttonClicked = false; // Reset flag after 4 seconds
				}, 4000);
			  }
			}
			
			// Delete row on delete button click start here
	$(document).on("click", ".delete", function(){

        $(this).parents(".rackRol tr").remove();
		
    });
			
			function getSelectedSubStores(selectCount,optionList) {
				//alert(selectCount);
			//	alert("optionList==="+optionList);
				var matGroup	= 	document.getElementById("materialGroup").value;
			//	alert(matGroup);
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
				//alert("coun---"+obj.options.length);
				//alert("coun---"+JSON.stringify(obj));
				//deleteRowFromSubStoreTable();
				
				var flag 		= 	true;
				
				if(obj.options.length == 0) {
					//alert("coun---"+obj)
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
			//	alert("This list -== "+list);
				if(list == "") {
					document.getElementById("subStoreTable").style.display 		= 	"none";
				} else {
					if( matGroup == 1003 || matGroup == 1005 || matGroup == 1006 || matGroup == 1008 || matGroup == 1009) {
						document.getElementById("subStoreTable").style.display 	= 	"table";
					}	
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
			}

			function displayData(val,flag,updateFlag) {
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
				if(val == 38 || val == 20 || val==216) {		// radiology & cardiology &Nuclear Medicine
					if(updateFlag != "") {
					
					}else{
						document.getElementById("mtposMaraAll").value  = "LEIS";
					}
				    
					//document.getElementById("generalTable").style.display 	= 	"none";
				//	document.getElementById("labTable").style.display 		= 	"none";
					//document.getElementById("radTable").style.display 		= 	"table";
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
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
				} else if(val == 1003) {	// Banking Services
					//document.getElementById("generalTable").style.display 	= 	"table";
				//	document.getElementById("labTable").style.display 		= 	"none";
					document.getElementById("radTable").style.display 		= 	"none";
					//document.getElementById("purchaseTable").style.display 	= 	"table";
					document.getElementById("pharmacyTable").style.display 	= 	"table";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					getSelectedSubStores('listOfSubStores','subStores'); // to display central store
				} else if(val == 29 || val == 19 ) {		// laboratory / Blood Bank / Cardiology
					if(updateFlag != "") {
						
					}else{
						document.getElementById("mtposMaraAll").value  = "LEIS";
					}
				//	document.getElementById("generalTable").style.display 	= 	"none";
					//document.getElementById("labTable").style.display 		= 	"table";
				//	document.getElementById("radTable").style.display 		= 	"none";
					document.getElementById("purchaseTable").style.display 	= 	"none";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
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
					//document.getElementById("generalTable").style.display 	= 	"table";
					//document.getElementById("labTable").style.display 		= 	"none";
					//document.getElementById("radTable").style.display 		= 	"none";
					//document.getElementById("purchaseTable").style.display 	= 	"table";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					if(val == 1008) {		// Dietary
						document.getElementById("calory1").style.display 	= 	"table-cell";
						document.getElementById("calory2").style.display 	= 	"table-cell";
					} else {
						document.getElementById("calory1").style.display 	= 	"none";
						document.getElementById("calory2").style.display 	= 	"none";
					}
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					getSelectedSubStores('listOfSubStores','subStores'); // to display central store
				} else if(val == 1006) {	// CSSD
					//document.getElementById("generalTable").style.display 	= 	"table";
				//	document.getElementById("labTable").style.display 		= 	"none";
					//document.getElementById("radTable").style.display 		= 	"none";
					//document.getElementById("purchaseTable").style.display 	= 	"table";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					getSelectedSubStores('listOfSubStores','subStores'); // to display central store
				} else if(val == 1011 || val == 1012 || val == 1013) {	// Procedures / Surgical Procedures / Package
					//document.getElementById("generalTable").style.display 	= 	"none";
				//	document.getElementById("labTable").style.display 		= 	"none";  
					
				//	document.getElementById("radTable").style.display 		= 	"none";
					document.getElementById("purchaseTable").style.display 	= 	"none";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"table-cell";
					document.getElementById("bom2").style.display 			= 	"table-cell";
					document.getElementById("subStoreTable").style.display 	= 	"none";
				} else if(val == 166){//Pharmacy
					//MaterialType=ZPHA
					if(updateFlag != "") {
						
					} else {
						document.getElementById("mtposMaraAll").value  = "NORM";
					}
					//document.getElementById("generalTable").style.display 	= 	"none";
					//document.getElementById("labTable").style.display 		= 	"none";
				//	document.getElementById("radTable").style.display 		= 	"none";
					//document.getElementById("purchaseTable").style.display 	= 	"table";
					document.getElementById("pharmacyTable").style.display 	= 	"table";
					//document.getElementById("pharmacyTable1").style.display = 	"table";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
				} else if(val == 217){ //HealthCheckPackages
					
					if(updateFlag != "") {
						document.getElementById("mtposMaraAll").value  = "ERLA";
					} else {
						document.getElementById("mtposMaraAll").value  = "ERLA";
					}
					//document.getElementById("generalTable").style.display 	= 	"none";
					//document.getElementById("labTable").style.display 		= 	"none";
				//	document.getElementById("radTable").style.display 		= 	"none";
					document.getElementById("purchaseTable").style.display 	= 	"none";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
					document.getElementById("billHead").value	            = 	"8";
				}else {
					//document.getElementById("generalTable").style.display 	= 	"none";
					//document.getElementById("labTable").style.display 		= 	"none";
					//document.getElementById("radTable").style.display 		= 	"none";
					document.getElementById("purchaseTable").style.display 	= 	"none";
					document.getElementById("pharmacyTable").style.display 	= 	"none";
					document.getElementById("calory1").style.display 		= 	"none";
					document.getElementById("calory2").style.display 		= 	"none";
					document.getElementById("bom1").style.display 			= 	"none";
					document.getElementById("bom2").style.display 			= 	"none";
					document.getElementById("subStoreTable").style.display 	= 	"none";
				}
				// making store selction after selecting material group
				if(flag == 0) {  // 0 in save , 1 in update
					document.getElementById("subStores").selectedIndex 		= 	-1;
				}
			}
			//Rahiman code end here
			
	   function loadValues(val) { 
		document.getElementById('centralStore').value="MAIN STORE";
		document.getElementById('centralStoreId').value="1001";
        
		// Added options values "1014" and "1002" to the materialType dropdown by srikar
		var dropdown = $('#materialType');
        var filteredOptions = dropdown.find('option').filter(function() {
        return $(this).val() === "1002" || $(this).val() === "1014" || $(this).val() === "1005";
        });
        dropdown.empty();
        dropdown.append(filteredOptions);
        dropdown.prepend(dropdown.find('option[value="1002"]'));
		//End here
	$('#serviceEntity,#locationId,#materialGroup,#deptId,#packGrpCode,#isStockable,#baseUnit,#billHead').attr("style", "pointer-events: none;");
	
	document.getElementById('centralStoreId').value="1001";
	
	    <%		if(request.getAttribute("formBean") != null) { System.out.println("--------------");
		            form 		=	(MsMatServiceHeaderSpTbl)request.getAttribute("formBean"); %>
		            document.getElementById("materialId").value='<%=form.getMaterialServiceSpId()%>';
					// alert("dsjhsavd="+document.getElementById('materialId').value);
					if(val!='Reset'){
						getRackLocation();
					}
					
					document.getElementById("materialServiceDesc").value='<%=form.getMaterialDesc()%>';
					
		<%           if(form.getHsnCode()!=null){ %>
					 		document.getElementById("hsnCode").value='<%=form.getHsnCode()%>';
		<% 			}if(form.getMasterDepartmentTbl() != null) {%>		
						$("select[name='deptId'] option[value='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("selected", true);
		<%			}if(form.getMsMaterialPackGroupSpTbl() != null) { %>		
						$("select[name='packGrpCode'] option[value='<%=form.getMsMaterialPackGroupSpTbl().getMaterialPackGroupSpCode()%>']").attr("selected", true);
		<%			}if(form.getMasterBaseUnitTbl() != null) { %>		
						$("select[name='baseUnit'] option[value='<%=form.getMasterBaseUnitTbl().getBaseUnitId()%>']").attr("selected", true);
		<%			}if(form.getMsFormOfDosageSpTbl() != null) { %>			
						$("select[name='formOfDosage'] option[value='<%=form.getMsFormOfDosageSpTbl().getFormOfDosageSpId()%>']").attr("selected", true);
		<%			}if(form.getMasterDrugCategoryTbl() != null) { %>
						$("select[name='drugCategory'] option[value='<%=form.getMasterDrugCategoryTbl().getDrugCategoryId()%>']").attr("selected", true);
		<%			}if(form.getNarcoticsDrugs() != null) { %>			
						$("select[name='narcoticsDrugs'] option[value='<%=form.getNarcoticsDrugs()%>']").attr("selected", true);
		<%			}if(form.getMasterMoleculeTbl() != null) { %>			
						$("select[name='molecule'] option[value='<%=form.getMasterMoleculeTbl().getMoleculeId()%>']").attr("selected", true);
		<%			}
		          if(form.getPackQty()!=null){ %>
	 		document.getElementById("packQty").value='<%=form.getPackQty()%>';
     <% 			} if(form.getCentralStore()!=null){ %>
	 		document.getElementById("centralStore").value='<%=form.getCentralStore()%>';
     <% 			}
		 if(form.getStorageConditions()!=null){ %>
	 		document.getElementById("storageConditions").value=`<%=form.getStorageConditions()%>`;
     <% 			}
         if(form.getSchedule() !=null){%>
						$("select[name='Schedule'] option[value='<%=form.getSchedule()%>']").attr("selected", true);
     <%}if(form.getHighlyRiskyDrugs() != null) { %>			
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
		
		<%			}if(form.getMasterHsnGroupTbl() !=null){%>
						$("select[name='hsnGrpId'] option[value='<%=form.getMasterHsnGroupTbl().getHsnGrpId()%>']").attr("selected", true);
        <%			}if(form.getMasterManufactureTbl() != null) { %>			
						$("select[name='manufacture'] option[value='<%=form.getMasterManufactureTbl().getManufactureId()%>']").attr("selected", true);
		<%			}if(form.getDeleteFlag()!=null && form.getDeleteFlag().equals("0")){%>
						$("select[name='matStatus'] option[value='Active']").attr("selected", true);
		<%			}else{%>
						$("select[name='matStatus'] option[value='Inactive']").attr("selected", true);
		<%			}

		if(form.getMtposMara()!=null){ %>
							document.getElementById("mtposMaraAll").value='<%=form.getMtposMara()%>';
		<% 			}if(form.getMsMaterialTypeSpTbl() !=null){%>
						$("select[name='materialType'] option[value='<%=form.getMsMaterialTypeSpTbl().getMaterialTypeSpId()%>']").attr("selected", true);
		<%			}if(form.getMasterServiceEntityTbl() !=null){%>
						$("select[name='serviceEntity'] option[value='<%=form.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("selected", true);
		<%			}if(form.getMasterLocationTbl() !=null){%>
						$("select[name='locationId'] option[value='<%=form.getMasterLocationTbl().getLocationId()%>']").attr("selected", true);
		<%			}if(form.getMasterMaterialGroupSpTbl() !=null){%>
						$("select[name='materialGroup'] option[value='<%=form.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>']").attr("selected", true);
		<%			}if(form.getMasterBillHeadsTbl() !=null){%>
						$("select[name='billHead'] option[value='<%=form.getMasterBillHeadsTbl().getBillHeadsId()%>']").attr("selected", true);
		<%			}if(form.getIsStockable() !=null){%>			
						$("select[name='isStockable'] option[value='<%=form.getIsStockable()%>']").attr("selected", true);
						checkInventoryType('<%=form.getIsStockable()%>');
		<%			}if(form.getMasterStoreTbl()!=null){%>
						document.getElementById('centralStore').value='<%=form.getMasterStoreTbl().getStoreDesc()%>';
						document.getElementById('centralStoreId').value='<%=form.getMasterStoreTbl().getStoreId()%>';
		<%			}
					if(form.getMsLaboratorySpTbl() != null) { %>			
						$("select[name='labName'] option[value='<%=form.getMsLaboratorySpTbl().getLaboratorySpId()%>']").attr("selected", true);
		<%			}
					
					if(form.getMasterOrderUnitTbl() != null) { %>		
						$("select[name='orderUnit'] option[value='<%=form.getMasterOrderUnitTbl().getOrderUnitId()%>']").attr("selected", true);
		<%			}if(form.getMasterValuationClassTbl() !=null){	%>			
						$("select[name='valuationClass'] option[value='<%=form.getMasterValuationClassTbl().getValuationClassId()%>']").attr("selected", true);
		<%			}if(form.getMasterProfitCenterTbl() != null) { %>			
						$("select[name='profitCenter'] option[value='<%=form.getMasterProfitCenterTbl().getProfitCenterId()%>']").attr("selected", true);
		<%			}if(form.getMasterCostCenterTbl() != null) { %>			
						$("select[name='costCenterId'] option[value='<%=form.getMasterCostCenterTbl().getCostCenterId()%>']").attr("selected", true);
		<%			}if(form.getBasicMaterialDesc() != null) { %>			
						document.getElementById('moleculeDesc').value='<%=form.getBasicMaterialDesc()%>';
		<%			}if(form.getMasterBuyingGroupTbl() != null) { %>			
						$("select[name='buyingGroup'] option[value='<%=form.getMasterBuyingGroupTbl().getBuyingGroupId()%>']").attr("selected", true);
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
		<%          } %>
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
		<%		}
		
		
		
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
		<%		}%>
			// conversion units display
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
				
	    }
		    function checkInventoryType(id){
				if(id=='1'){
					//document.getElementById("purchaseTable").style.display 	= 	"table";
				}else{
					//document.getElementById("purchaseTable").style.display 	= 	"none";
				}
			}
			function getRackLocation(){
				//alert("data===="+document.getElementById("materialId").value)
			$.ajax({
				type: "POST",
				url: "searchUpdatePharmacyItemAction.do?dispatch=getRackLocation&materialId="+document.getElementById("materialId").value,
				dataType:"json",
				success: function(data){
					//console.log(JSON.stringify(data));
					//alert("data.Referral.length====="+data.Referral.length);
					if(data.Referral.length){
						$.each(data.Referral, function(i,data){
							addConditionRows(data);
						
						var IdCout = parseInt(i)+parseInt(1);
						//alert(IdCout);
							var idSet = "storeTab"+IdCout+" option[value="+JSON.stringify(data.stores)+"]";
							var storeData = JSON.stringify(data.stores);
							$('#'+idSet).attr('selected','selected');
							$(".deleteBtn").prop('disabled', true);
						//	alert(data.id);
						});
					}
				}
			});
			
		}	
		
		
		$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Material Master', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
					alert('<%=status%>');
		<%		}	%>		
		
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
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Pharmacy Item Creation</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="pharmacyItemCreationAction.do" method="post">
					<table width="100%">
						<tr align="center">
							<td colspan="6" align="left"><fieldset class="step"><legend>Header Data</legend></fieldset></td>
						</tr>
						<tr>
							
							<td align="right">Material Type <span class="mandatory">*</span></td>
							<td > 
								<select class="input_field_mdropdown validate[required]" id="materialType" name="materialType">
    <option value="">Select</option>

    <% 
    try {
        Hashtable ht = util.getServiceMaterialTypeList();
        ArrayList listOfIds = (ArrayList) ht.get("Ids");
        int id = 0; 
        String desc = "";
        int materialTypeId = 0;

        if (listOfIds != null) {
            for (int i = 0; i < listOfIds.size(); i++) {
                id = Integer.parseInt(listOfIds.get(i).toString());
                desc = ht.get(id).toString();
                
                // Replace 'HIDDEN_ID' with the actual ID you want to hide
                if (id != 1005) { 
                    %>
                    <option value="<%=id%>"><%=desc%></option>
                    <%
                }
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    } 
    %>
</select>

							</td>
						
							<td align="right">Service Entity <span class="mandatory">*</span></td>
							<td>
								<select id="serviceEntity" name="serviceEntity" class="input_field_mdropdown validate[required]" >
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
								<select class="input_field_mdropdown " id="locationId" name="locationId" onchange="getSubStores(this.value,'subStores');getCentralStore(this.value,'centralStore','centralStoreId');">
									<option value="">Select</option>
									
					<% 				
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
										}  %>
								</select>
								
							</td>
						</tr>
						<tr>
							<td align="right">Item Store <span class="mandatory">*</span></td>
							<td>
								<select id="materialGroup" name="materialGroup" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="166" >PHARMACY</option>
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
									<option value="1078" >PHARMACY PROCUREMENT</option>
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
						
							<td align="right">Package Group Type <span class="mandatory">*</span></td>
							<td>
								<select id="packGrpCode" name="packGrpCode" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
									<option value="0" >Chargeable</option>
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
							</tr>
						<tr>
							<td align="right">Inventory Type <span class="mandatory">*</span></td>
							<td><select id="isStockable" name="isStockable" class="input_field_mdropdown validate[required]" onchange="checkInventoryType(this.value)" >
								<option value="">Select</option>
								<option value="1" >Stockable</option>
								<option value="0">Non Stockable</option>
								</select></td>
						
							<td align="right">Base Unit of measure <span class="mandatory">*</span></td>
							<td>
								<select id="baseUnit" name="baseUnit" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="1037" >each</option>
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
							    <select id="billHead" name="billHead" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="1" >PHARMACY</option>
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
							<td align="right" id="calory1" style="display:none;">Calories</td>
							<td id="calory2" style="display:none;"><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[4]]" id="calories" name="calories"/></td>
							<td align="right" id="bom1" style="display:none;">Create BOM</td>
							<td id="bom2" style="display:none;"><input type="button" id="Assign" name="Assign" value="Assign" onClick="MM_openBrWindow2('materialBOM.jsp?str=0','123','width=650,height=450');"/></td>
						</tr>
						<tr align="center">
							<td colspan="6" align="left"><fieldset class="step"><legend>Pharmacy Data</legend></fieldset></td>
						</tr>
						<tr>
						<td  align="right">Material Name <span class="mandatory">*</span></td>
							<td ><input type="text" id="materialServiceDesc" name="materialDesc"  style="text-transform:uppercase" class="input_field_mlarge validate[required,maxSize[100]]" /></td>
							<td align="right">HSN Code </td>
							<td><input type="text" id="hsnCode" name="hsnCode" maxlength="10" class="input_field_medium validate[custom[integer]]" /></td>
							<td rowspan="3" align="right">Stores</td>
							<td rowspan="3">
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
						</tr>
						<tr>
						<td  class="ms" align="right">HSN Group (GST)</td>
							<td > 
								<select id="hsnGrpId" name="hsnGrpId">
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
							<td  class="ms" align="right">Manufacturer</td>
							<td > 
								<select id="manufacture" name="manufacture" class="input_field_mdropdown ">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getManufactureList();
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
							
							<td align="right">Central Store</td>
							<td><input id="centralStore" name="centralStore" class="input_field_medium" readonly="" type="text"></td>
					
							<td align="right">Material Status <span class="mandatory">*</span></td>
							<td>
								<select id="matStatus" name="matStatus" class="input_field_medium validate[required]">
									<option value="">Select</option>
									<option value="Active" selected="true" >Active</option>
									<option value="Inactive">Inactive</option>
								</select>
							</td>
						</tr>
						
					</table>
					
					<table width="100%" border="0" id="pharmacyTable" >
						<tr > 
							<td colspan="6" style="padding: 20px; !important;" align="center">High Risk Drugs <input type="checkbox" id="highlyRiskyDrugs" name="highlyRiskyDrugs" />&nbsp;&nbsp;&nbsp;&nbsp;
							LASA Drug <input type="checkbox" id="laslDrug" name="laslDrug" />&nbsp;&nbsp;&nbsp;&nbsp;
							<Span style="display:none">Restricted Antibiotics <input type="checkbox" id="restrictedAntibiotics" name="restrictedAntibiotics" /></span>
					&nbsp;&nbsp;&nbsp;&nbsp; Chemo <input type="checkbox" id="chemo" name="chemo" />&nbsp;&nbsp;&nbsp;&nbsp;
							<Span style="display:none">Formulary <input type="checkbox" id="formulary" name="formulary" />&nbsp;&nbsp;&nbsp;&nbsp;
							ScheduleH1<input type="checkbox" id="scheduleH1" name="scheduleH1" /> &nbsp;&nbsp;&nbsp;&nbsp;
							Item Strength<input type="checkbox" id="itemstrength" name="itemstrength" /></td></span>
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
							<td align="right">Narcotic Drugs</td>
							<td align="left">
								<select id="narcoticsDrugs" name="narcoticsDrugs" class="input_field_mdropdown">
									<option value="">Select</option>
									<option value="0">Yes</option>
									<option value="1">No</option>
								</select>
							</td>
						
							
							
							<td align="right">Generic <span class="mandatory">*</span> </td>
							<td align="left"><select id="molecule" name="molecule"  class="input_field_ldropdown validate[required]">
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
							<td align="right">Pack Qty</td>
							<td align="left"><input id="packQty" name="packQty" style="text-transform:uppercase" class="input_field_mlarge validate[optional,custom[onlyNumbers]]" type="text">
							</td>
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
							</tr>
							<tr>
							<td align="right">Schedule </td>
							<td align="left"><select id="Schedule" name="Schedule" class="input_field_mdropdown validate[optional] ">
									<option value="">Select</option>
									<option value="G">G</option>
									<option value="H">H</option>
									<option value="H1">H1</option>
									<option value="C">C</option>
									<option value="D">D</option>
									<option value="E">E</option>
									<option value="F">F</option>
									<option value="F1">F1</option>
									<option value="F2">F2</option>
									<option value="F3">F3</option>
									<option value="F_F">F-F</option>
									<option value="O">O</option>
									<option value="Q">Q</option>
									<option value="R">R</option>
									<option value="S">S</option>
									<option value="T">T</option>
									<option value="X">X</option>
								</select>
							</td>
							
							<td><td align="right">Storage Conditions</td></td>
							<td><input id="storageConditions" name="storageConditions" style="text-transform:uppercase" class="input_field_mlarge " type="text"></td>
							<td></td>
							<td></td>
							</tr>
					</table>
					<!-- rack and rol start here -->
					
					<div class="rackRol">
					<table id="rackLocationTbl"  style="margin-top:20px;" >
			
					<tr class="hder">
					<th>Stores</th>
					<th>ROL</th>
					<th>Location</th>
					<th>Action</th>
					</tr>
					
					<tbody>
					   
								
					</tbody>
					
					
					</table>
					<div style="text-align: right;">
						<input type="button" name="add" value="Add" onclick="addConditionRows('val');" style="width: auto !important;"/>
								<input type="hidden" id="serviceTblLength" name="serviceTblLength" value="0"/>
					</div>	
					</div>
					<!-- rack and rol End here -->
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
								
					<table width="100%" border="0">
						
						<tr>
							<th align="right" colspan="5">
					<%			if(request.getAttribute("buttonText") != null && request.getAttribute("buttonText").equals("update")) {	%>
									<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updatePharmacyItem')"/>
									<input type="button" value="Reset" name="reset" id="reset" onclick="loadValues(this.value)">
					<%			} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('pharmacyItemCreationSave');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
									
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="materialId" name="materialId"/>
								<input type="hidden" id="listOfMolecules" name="listOfMolecules"/>
								<input type="hidden" id="listOfTests" name="listOfTests" value=""/>
								<input type="hidden" id="listOfSubStores" name="listOfSubStores" value=""/>
								<input type="hidden" id="listOfFilmTypes" name="listOfFilmTypes" value=""/>
								<input type="hidden" id="centralStoreId" name="centralStoreId"/>
								<input type="hidden" id="mtposMaraAll" name="mtposMaraAll" value ="LEIS" />
								<input type="hidden" id="machineID" name="machineID"/>
								<input type="hidden" id="machineServiceCode" name="machineServiceCode"/>
								<input type="hidden" id="machineServiceName" name="machineServiceName"/>
								<input type="hidden" id="machineID2" name="machineID2"/>
								<input type="hidden" id="machineServiceCode2" name="machineServiceCode2"/>
								<input type="hidden" id="machineServiceName2" name="machineServiceName2"/>
								<input type="hidden" id="hsnGrpId" name="hsnGrpId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
		<style>
		.rackRol {
  width: 50%;
  margin:0 auto;
  border-collapse: collapse;
}
			.rackRol table,.rackRol table td,.rackRol table th {
  border: 1px solid;
  text-align:center;
}
.rackRol table th{
	background:#babaf1;
}
.rackRol table{
  width: 100%;
  margin:0 auto;
  border-collapse: collapse;
}
.rackRol td input,.rackRol td select{
	width:95%;
	margin:0 auto;
}
		tr td{
			padding:3px 0;
		}
		</style>
		<script>
		function addConditionRows(val) {
				var tbl 		= 	document.getElementById('rackLocationTbl').querySelector('tbody');
				var lastRow 	= 	document.getElementById('serviceTblLength').value;
				var iteration	= 	parseInt(lastRow)+1;
				//alert("wqtywqfety====="+iteration);
				var row 		= 	tbl.insertRow();
					row.className	=	'deleteRow' ;
				/* var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createTextNode(iteration);
				cell0.appendChild(el0); */ 
				var cell1 		=	row.insertCell(0);
				var el1 		= 	document.createElement('SELECT');
				el1.name 		= 	'storeTab' + iteration;
				el1.id 		    = 	'storeTab' + iteration;
				//el1.className	=	'input_field_mdropdown validate[required]' ;
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el1.onchange=function(){checkDuplicate(this.value,iteration)};	
                el1.options.add(objOption);
				
				
			<% 	try {
					Hashtable ht		=	util.getConditionTypeList2();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					int id			=	0;
					String desc			=	"";
					
					for(int i=0;i<listOfIds.size();i++) {
						
						id 				= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 			= 	ht.get(id).toString();	
					%>
					//alert("<%=ht.get(id)%>");
					//alert("<%=ht.get(id).toString()%>");
						var objOption1 	= 	document.createElement('option') ;
						objOption1.text	=	"<%=desc%>"; 
						objOption1.value=	"<%=id%>";
						el1.options.add(objOption1) ;	
						
			<% 		} 
				} catch (Exception e) {
					e.printStackTrace();
				} 	%>
				//el1.onchange=function() { checkDuplicateForBillSubHeads(iteration)};
				//cell1.appendChild(el0); 
				cell1.appendChild(el1); 

					//option values add end here
				
				
				cell1.appendChild(el1);	
				
				var cell5 		= 	row.insertCell(1);
				var el5 		= 	document.createElement('input');
				el5.type		= 	'text';
				el5.name 		= 	'ROL' + iteration;
				el5.id 			= 	'ROL' + iteration;
				 if(val.roll!="null" && val.roll!="" && val.roll!=undefined){
					el5.value 		=  val.roll;
				} 
				cell5.appendChild(el5);
				
				var cell6 		=	row.insertCell(2);
				var el6 		= 	document.createElement('input');
				el6.type 		= 	'text';
				el6.name 		= 	'Location' + iteration;
				el6.id 			= 	'Location' + iteration;
			 	if(val.location!="null" && val.location!="" && val.location!=undefined){
					el6.value 		=  val.location;
				} 
				cell6.appendChild(el6);	
				
				var cell8 		=	row.insertCell(3);
				var el8 		= 	document.createElement('input');
				el8.type 		= 	'button';
				el8.name 		= 	'delete' + iteration;
				el8.id 			= 	'delete' + iteration;
				el8.value 			= 	'Delete' ;
				el8.className	=	'deleteBtn' ;
				el8.setAttribute("onclick", "removeInputField(this);")
				cell8.appendChild(el8);	

				var cell7 		=	row.insertCell(4);
				var el7 		= 	document.createElement('input');
				el7.type 		= 	'hidden';
				el7.name 		= 	'treatmentHistoryId' + iteration;
				el7.id 			= 	'treatmentHistoryId' + iteration;
				 if(val.id!="null" && val.id!="" && val.id!=undefined){
					el7.value 		=  val.id;
				} 
				cell7.appendChild(el7);	
					
				document.saveForm.serviceTblLength.value	=	iteration;
				document.getElementById('serviceTblLength').value=iteration;
			}
			
	function checkDuplicate(tranValue,iteration){
				var tl = document.getElementById('serviceTblLength').value;
				for(var i=1; i<=tl; i++){
					if(i!=iteration){
						var transaction1 ="";
						transaction1 = document.getElementById('storeTab'+i).value;
						if(transaction1!=""){
							if(transaction1==tranValue){
								document.getElementById('storeTab'+iteration).value="";
								alert(" Duplicate Store is at line"+i);
								return false;
							}
						}  
					}
					
				}
				return true;
			}
					
  $("#rackLocationTbl").on('click','.deleteBtn',function(){
       $(this).closest('tr.deleteRow').remove();
	   var lastRow 	= 	document.getElementById('serviceTblLength').value;
	   var iteration	= 	parseInt(lastRow)-1;
	  // alert("iteration===="+iteration);
	  document.getElementById('serviceTblLength').value = iteration;
	 //   alert("lastRow===="+lastRow);
	    return false;
     }); 
	/* $("#rackLocationTbl").on('click', '.deleteBtn', function () {
    $(this).closest('.deleteRow').remove();
}); */
		
			$(document).ready(function() {
			
			// Added options values "1014" and "1002" to the materialType dropdown by srikar
           var dropdown = $('#materialType');
           var filteredOptions = dropdown.find('option').filter(function() {
           return $(this).val() === "1002" || $(this).val() === "1014" || $(this).val() === "1005";
           });
           dropdown.empty();
           dropdown.append(filteredOptions);
           dropdown.prepend(dropdown.find('option[value="1002"]'));
			//End here
			$('#serviceEntity option[value="1001"]').attr("selected",true);
			$('#locationId option[value="1001"]').attr("selected",true);
			$('#materialGroup option[value="166"]').attr("selected",true);
			$('#deptId option[value="1078"]').attr("selected",true);
			$('#packGrpCode option[value="0"]').attr("selected",true);
			$('#isStockable option[value="1"]').attr("selected",true);
			$('#baseUnit option[value="1037"]').attr("selected",true);
			$('#billHead option[value="1"]').attr("selected",true);
			$('#drugCategory option[value="1025"]').attr("selected",true);
			$('#formOfDosage option[value="NA"]').attr("selected",true);
			getCentralStore(1001,'centralStore','1001');
			getSubStores(1001,'subStores');
		
		document.getElementById('centralStore').value="MAIN STORE";
		document.getElementById('centralStoreId').value="1001";
			$('#serviceEntity,#locationId,#materialGroup,#deptId,#packGrpCode,#isStockable,#baseUnit,#billHead').attr("style", "pointer-events: none;");
			$('#route option[value="N/A"]').attr("selected",true);
			
		//	getCentralStore(1001,'MAIN STORE','1001');
			//getSubStores1('1001','subStores1');
			displayData('166',0,'');
			
		});
		
			</script>
	</body>
