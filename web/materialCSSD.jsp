<%@ page import="org.hibernate.Session" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MasterCssdsetTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
	<head>
		<title>..:: Neura - Material CSSD ::..</title>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<!-- JQuery Form Validations-->
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script>
		
			var selectValue		=	0;
			var rowValue		=	0;
			function addCSSDRows(materialName,quantity) {
				if(quantity == "null") {  // for display quantity
					quantity 	= 	"";
				}
				var mlastRow	=	document.getElementById('cssdTable').rows.length-1;
				var tbl 		= 	document.getElementById('cssdTable');	
				var lastRow 	= 	tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration 	= 	lastRow;
				var row 		= 	tbl.insertRow(lastRow);

				var cell1 		= 	row.insertCell(0);
				var checkBtn 	= 	document.createElement('input');
				checkBtn.type 	= 	'CheckBox';
				checkBtn.name 	= 	'checkBtn' + iteration;
				checkBtn.id 	= 	'checkBtn' + iteration;
				checkBtn.size 	= 	11;
				cell1.appendChild(checkBtn);
				checkBtn.onclick = function() {
											if(checkBtn.checked == true) {
												rowValue 	= 	this.parentNode.parentNode.rowIndex;    
												document.getElementById("delete").disabled	=	false;
											} else {
												document.getElementById("delete").disabled	=	true;
												rowValue 	=	0;
											}
										};
				var cell2 		= 	row.insertCell(1);
				var el2 		= 	document.createElement('input') ;
				el2.name 		= 	'materialName' + iteration;
				el2.id 			= 	'materialName' + iteration;
				el2.className	=	'input_field_medium validate[custom[onlyNumbers],maxSize[10]]';
				el2.value		=	materialName;
				var el2a 		= 	document.createElement('input');
				el2a.type 		= 	'button';
				el2a.name		= 	'matbutton'+iteration;
				el2a.id 		= 	'matbutton'+iteration;
				el2a.value		= 	'....'
				el2a.onclick	= 	function (){MM_openBrWindow('materialSFS.jsp?lno='+iteration+'','124','width=800,height=450')};
				cell2.appendChild(el2);
				cell2.appendChild(el2a); 

				/*var cell3 		= 	row.insertCell(2);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.name 		= 	'quantity' + iteration;
				el1.id 			= 	'quantity' + iteration;
				el1.onkeypress	=	function(){return validateIntegerFields(event);}
				el1.size		=	11;
				el1.value		=	quantity;
				el1.readOnly	=	"true";
				cell3.appendChild(el1);*/

				document.getElementById("ItemsCount").value 	= 	lastRow;
			}
			
			function deleteRow() {
				var tbl			=	document.getElementById("cssdTable");
				if(rowValue != 0) {
					tbl.deleteRow(rowValue);
					rowValue 	=	0;
					document.getElementById("delete").disabled=true;
				} else {
					alert("please select a row");
				}
			}
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;
			}

			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			function getMaterialIdFromMaterialSFS(id,lineNo,name) {
				if(lineNo != "0") {
					document.getElementById('materialName'+lineNo).value 	=	id;
					document.getElementById('materialName'+lineNo).focus();
				} else {
					document.getElementById('materialName').value			=	id;
					document.getElementById('materialName').focus();
				}
			}
			
			window.onload = function() {
	<%			if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");	%>
					window.close();
	<%			} 
				String name			=	"";
				String qty			= 	"";
				HttpSession sess 	= 	request.getSession(false);
				if(sess.getAttribute("ListOfCssdItems")!= null) {
					ArrayList list 	= 	(ArrayList)sess.getAttribute("ListOfCssdItems");
					for(int i=0;i<list.size();i++) {
						MasterCssdsetTbl cssd 	= 	(MasterCssdsetTbl)list.get(i);
						if(i == 0) {
							name 	= 	String.valueOf(cssd.getMasterMaterialServiceHeaderTblByCssdMaterialId().getMaterialServiceId());
							qty 	= 	String.valueOf(cssd.getQuantity());
						} else {	%>
							addBOMRows('<%=String.valueOf(cssd.getMasterMaterialServiceHeaderTblByCssdMaterialId().getMaterialServiceId())%>','<%=String.valueOf(cssd.getQuantity())%>');
	<% 		   			}
					}
				}	%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine(); // for non ajax calls
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>CSSD Items</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveCSSD.do" method="post">
					<div style="width:100%; height:400px; overflow:scroll; border:0px solid;">
						<table width="100%">
							<tr class="odd">
								<td align="right" colspan="3">
								<input type="button" name="addRow" id="addRow" value="Add Row" onclick="addCSSDRows('','')"/>
								&nbsp;&nbsp;&nbsp;
								<input type="button" name="delete" id="delete" disabled value="Delete Row" onclick="deleteRow()"/> </td>
							</tr>
							<tr>
								<td colspan="3">
									<table border="1" width="100%">
										<tr>
											<th width="10%">&nbsp;</th>
											<th width="60%">CSSD Item</th>
											<!--<th width="30%">Quantity</th>-->
										</tr>
										<tr>
											<td colspan="3">
												<table width="100%" border="1" id="cssdTable">
													<tr class="odd">
														<td align="left" width="10%"><Input type="checkbox" align="right" id="txtRow1" name="txtRow1"/></td>
														<td align="left" width="60%"><input class="input_field_medium validate[custom[onlyNumbers],maxSize[10]]" name="materialName" id="materialName" value="<%=name%>" readOnly />
															<input type="button" id="Assign1" size="11" name="Assign1" value="...." onClick="MM_openBrWindow('materialSFS.jsp?lno=0','129','scrollbars=yes,width=800,height=450');"/>
														</td> 
														<!--<td align="center" width="30%"><input type="text" name="quantity" id="quantity" value="" readOnly size="11" onkeypress="return validateIntegerFields(event)"/></td>  -->
													</tr>
												</table>
											</td>	
										</tr>
									</table>
								</td>
							</tr>
							<tr>
								<th class="tblFooters" align="right">
									<input type="hidden" name="ItemsCount" id="ItemsCount"/>
									<input type="submit" name="save" id="save" value="Save" onclick="set('saveCSSD');"/>
									<input type="hidden" name="dispatch" id="dispatch"/>
								</th>
							</tr>
						</table>
					</div>
				</form>
			</div>
		</div>
	</body>