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
<%@ page import="com.cgsl.neura.bean.MaterialTransferIssueItemTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialTransferHeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<% Utility util = Utility.getInstance(); 
	MaterialTransferIssueItemTbl issueBean	= null;
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<MaterialTransferIssueItemTbl> itemBean1 = new ArrayList<MaterialTransferIssueItemTbl>();
							%>
<jsp:useBean id="issueItemBean" class="com.cgsl.neura.bean.MaterialTransferIssueItemTbl" scope="page" />

    <head>	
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
			});
		
		
	/*function set(target){
	
		if(target=='disapproveTransferIndent'){
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Create Indent', 
				message:  'Select reason for disapprove', 
				timeout:   2000 
			});	
			return false;
		}
		document.saveForm.dispatch.value=target;		
	}*/
	function checkValidation(target){
		
		$('#disapproveReason').removeClass("validate[required]");
		$('#disapproveReason').addClass("validate[optional]");
		var length = document.getElementById('matTblLength').value;
		var count = document.getElementById('checkedRowCount').value;
		//alert(target);
		if(parseInt(count)>0){
			if(parseFloat(length)>0){
				if(target=='disapproveIndentTransfer'){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Create Indent', 
						message:  'Select reason for disapprove', 
						timeout:   2000 
					});	
					return false;
				}
				var flag = $("#saveForm").validationEngine('validate');
				if(flag){
					return true;
				  //document.saveForm.dispatch.value=target;		
				   //$('#saveForm').trigger('submit');
				}
			}
		}else{
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Indent Transfer', 
				 message:  "Please Check At Least One CheckBox",
				timeout:   3000 
			});
			return false;
		}
	}
	function set(target){
		document.saveForm.dispatch.value=target;		
		$('#saveForm').trigger('submit');
	/*	$('#disapproveReason').removeClass("validate[required]");
		$('#disapproveReason').addClass("validate[optional]");
		var length = document.getElementById('matTblLength').value;
		var count = document.getElementById('checkedRowCount').value;
		if(parseInt(count)>0){
			if(parseFloat(length)>0){
				if(target=='disapproveIndentTransfer'){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Create Indent', 
						message:  'Select reason for disapprove', 
						timeout:   2000 
					});	
					return false;
				}
				var flag = $("#saveForm").validationEngine('validate');
				if(flag){
				document.saveForm.dispatch.value=target;		
				   $('#saveForm').trigger('submit');
				}
			}
		}else{
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Indent Transfer', 
				 message:  "Please Check At Least One CheckBox",
				timeout:   3000 
			});
			return false;
		}*/
	}		
	function addRowToItemTbl(){
				//alert("ra1");
				var mlastRow=document.getElementById('materialTbl').rows.length-1;
				var tbl = document.getElementById('materialTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				//alert('----iteration------'+iteration);
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder');
				if(mlastRow==-1) {
					var cell1 = row.insertCell(0);
					var sp1 = document.createElement("span");
					sp1.className="mandatory";
					var sptxt1 = document.createTextNode("*");
					sp1.appendChild(sptxt1);
					var textNode = document.createTextNode('Material ID');
					cell1.className	=	"hder";
					cell1.appendChild(textNode);
					cell1.appendChild(sp1);
					
					var cell2 = row.insertCell(1);
					var sp2 = document.createElement("span");
					sp2.className="mandatory";
					var sptxt2 = document.createTextNode("*");
					sp2.appendChild(sptxt2);
					var textNode = document.createTextNode('materialDesc');
					cell2.className	=	"hder";
					cell2.appendChild(textNode);
					cell2.appendChild(sp2);
					
					var cell3 = row.insertCell(2);
					var sp3 = document.createElement("span");
					sp3.className="mandatory";
					var sptxt3 = document.createTextNode("*");
					sp3.appendChild(sptxt3);
					var textNode = document.createTextNode('uom');
					cell3.className	=	"hder";
					cell3.appendChild(textNode);
					cell3.appendChild(sp3);
					
					var cell4 = row.insertCell(3);
					var sp4 = document.createElement("span");
					sp4.className="mandatory";
					var sptxt4 = document.createTextNode("*");
					sp4.appendChild(sptxt4);
					var textNode = document.createTextNode('Quantity');
					cell4.className	=	"hder";
					cell4.appendChild(textNode);
					cell4.appendChild(sp4);
					
					var cell5 = row.insertCell(4);
					var sp5 = document.createElement("span");
					var sptxt5 = document.createTextNode("*");
					sp5.appendChild(sptxt5);
					var textNode = document.createTextNode('BatchNo');
					cell5.className	=	"hder";
					cell5.appendChild(textNode);
					cell5.appendChild(sp5);
					
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
		}
		document.getElementById('matTblLength').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0		= 	row.insertCell(0);
			var el0			= 	document.createElement('input');
			el0.type		=	'checkbox';
			el0.name 		= 	'checkbox' + iteration;
			el0.id 			= 'checkbox'+ iteration;
			//el0.checked 	= true;
			el0.onclick= function(){calculateCheckedRowCount(iteration)};
			cell0.appendChild(el0);
			
			var cell1 = row.insertCell(1);
			var el0h = document.createElement('input');
			el0h.type = 'hidden';
			el0h.name = 'transferItemId' + iteration;
			el0h.id = 'transferItemId' + iteration;
			var el0hh = document.createElement('input');
			el0hh.type = 'hidden';
			el0hh.name = 'transferIssueItemId' + iteration;
			el0hh.id = 'transferIssueItemId' + iteration;
			//cell0.appendChild(el1);
			cell1.appendChild(el0hh);
			cell1.appendChild(el0h);
			
			var el1 = document.createElement('input');
			el1.type = 'text';
			el1.name = 'materialID' + iteration;
			el1.id = 'materialID' + iteration;
			el1.setAttribute('class','validate[required] ');
			cell1.appendChild(el1); 
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'materialDesc' + iteration;
			el2.id = 'materialDesc' + iteration;
			el2.setAttribute('class','validate[required] ');
			cell2.appendChild(el2); 
			
			// create a new cell  --3
			var cell3 = row.insertCell(3);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'uom' + iteration;
			el3.id = 'uom' + iteration;
			el3.setAttribute('class','validate[required] ');
			cell3.appendChild(el3);
			
			// create a new cell  --4
			var cell4 = row.insertCell(4);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'Quantity' + iteration;
			el4.id = 'Quantity' + iteration;
			el4.setAttribute('class','validate[required]');
			cell4.appendChild(el4); 
			
			// create a new cell  --5
			var cell4 = row.insertCell(5);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'issueQuantity' + iteration;
			el4.id = 'issueQuantity' + iteration;
			el4.setAttribute('class','validate[required]');
			//el4.onblur= function(){checkCondition(iteration)};
			cell4.appendChild(el4); 
			
			/*var cell6 = row.insertCell(6);
			var el6 = document.createElement('img');
			el6.id = iteration;
			el6.name = 'del'+iteration;
			el6.src="images/delete.png";
			el6.disabled="true";
			//el6.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
			cell6.appendChild(el6);*/
			
			$("#itemBean1").validationEngine();
		}
    }
			
			
			function deleteRecordFromMaterialTable(event) {
				var index= event;
				//alert(index);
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
			function calculateCheckedRowCount(i){
				var matTblLength = document.getElementById("matTblLength").value;
				var count = document.getElementById('checkedRowCount').value;
				if(document.getElementById('checkbox'+i).checked){
					count = parseInt(count)+1;
					if(matTblLength==count){
						document.getElementById("checkboxall").checked=true;
					}
				}else{
					count = parseInt(count)-1;
					document.getElementById("checkboxall").checked=false;
				}
				document.getElementById('checkedRowCount').value = count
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
			
			
			function resetServiceValues(){
				document.getElementById("material").value='';
				document.getElementById("material").readOnly=false;
				document.getElementById("materialD").value='';
				document.getElementById("materialTypeID").value='';
			}
			
			
	
	
			
	function addRowToMaterialTableIfNoStock(matId,desc){
		var tbl 		= document.getElementById('materialTbl');
		var iteration	= tbl.rows.length;	
		
		var row = tbl.insertRow(iteration);
		var cell0		= 	row.insertCell(0);
		var el0			= 	document.createElement('input');
		el0.type		=	'checkbox';
		el0.name 		= 	'check' + iteration;
		el0.id 			= 'check'+ iteration;
		//el0.checked 	= true;
		el0.onclick= function(){calculateCheckedRowCount(iteration)};
		cell0.appendChild(el0);
		/*var e = document.getElementById("dietItem");
		var str = e.options[e.selectedIndex].text;*/
				
		var cell0 = row.insertCell(1);
		var el0=document.createElement("div");
		el0.id="materialName1h"+iteration;
		el0.name="materialName1h"+iteration;
		var textNode = document.createTextNode(matId);
		el0.appendChild(textNode);
		var el0h = document.createElement('input');
		el0h.type="hidden";
		el0h.id="materialName"+ iteration;
		el0h.name="materialName"+ iteration;
		el0h.value=matId;
		cell0.appendChild(el0h);
		cell0.appendChild(el0);
		
		var cell1 = row.insertCell(2);
		var el1=document.createElement("div");
		el1.id="materialDesc1h"+iteration;
		el1.name="materialDesc1h"+iteration;
		var textNode = document.createTextNode(desc);
		el1.appendChild(textNode);
		var el1h = document.createElement('input');
		el1h.type="hidden";
		el1h.id="materialDesc"+ iteration;
		el1h.name="materialDesc"+ iteration;
		el1h.value=desc;
		cell1.appendChild(el1h);
		cell1.appendChild(el1);
		
		var cell2 = row.insertCell(3);
		var el2=document.createElement("div");
		el2.id="UOM1h"+iteration;
		el2.name="UOM1h"+iteration;
		var textNode = document.createTextNode("-");
		el2.appendChild(textNode);
		var el2h = document.createElement('input');
		el2h.type="hidden";
		el2h.id="UOM"+ iteration;
		el2h.name="UOM"+ iteration;
		el2h.value="";
		cell2.appendChild(el2h);
		cell2.appendChild(el2);
		
		/*var cell3 = row.insertCell(3);
		var el3=document.createElement("div");
		el3.id="batch1"+iteration;
		el3.name="batch1"+iteration;
		var textNode = document.createTextNode(val4);
		el3.appendChild(textNode);
		var el3h = document.createElement('input');
		el3h.type="hidden";
		el3h.id="batch"+ iteration;
		el3h.name="batch"+ iteration;
		el3h.value=val4;
		cell3.appendChild(el3h);
		cell3.appendChild(el3);*/
		
		/*var cell4 = row.insertCell(3);
		var el4 = document.createElement('div');
		el4.name = 'quantOnHand1' + iteration;
		el4.id 	= 'quantOnHand1' + iteration;
		var textNode =	document.createTextNode("0");
		el4.appendChild(textNode);
		
		var el51 = document.createElement('input');
		el51.type="hidden";
		el51.id="matPlant"+ iteration;
		el51.name="matPlant"+ iteration;
		el51.value="";
		
		var el4h = document.createElement('input');
		el4h.type="hidden";
		el4h.id="quantOnHand"+ iteration;
		el4h.name="quantOnHand"+ iteration;
		el4h.value="0";
		cell4.appendChild(el4h);
		cell4.appendChild(el4);
		cell4.appendChild(el51);*/
		
		var cell5 = row.insertCell(4);
		var el5=document.createElement("input");
		el5.type = 'text';
		el5.id="reqdQuant"+iteration;
		el5.name="reqdQuant"+iteration;
		el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
		el5.value="";
		cell5.appendChild(el5);
		
		var cell6 = row.insertCell(5);
		var el6=document.createElement("input");
		el6.type = 'text';
		el6.id="remarks"+iteration;
		el6.name="remarks"+iteration;
		el6.value="";
		cell6.appendChild(el6);
		
		//added by rajababu
		var cell7 = row.insertCell(6);
		var el7=document.createElement("div");
		el7.id="Name1h"+iteration;
		el7.name="Name1h"+iteration;
		var el7h = document.createElement('input');
		el7h.type="hidden";
		el7h.id="name"+iteration;
		el7h.name="name"+ iteration;
		el7h.value="";
		cell7.appendChild(el7h);
		cell7.appendChild(el7h);
		//BatchNum
		var cell8 = row.insertCell(7);
		var el8 = document.createElement('select');
		el8.name = 'batchNo' + iteration;
		el8.id = 'batchNo' + iteration;
		el8.setAttribute('class','input_field_color');
		var objOption0 = document.createElement('option') ;
		objOption0.text="Select"; 
		objOption0.value="";
		el8.options.add(objOption0)
		cell8.appendChild(el8);
		
		//end by rajababu
		
		var cell9 = row.insertCell(8);
		var el9 = document.createElement('img');
		el9.id = iteration;
		el9.name = 'del'+iteration;
		el9.src="images/delete.png";
		el9.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
		cell9.appendChild(el9);
		
		document.getElementById("matTblLength").value=iteration;
		
	}
	function allCheckBox(){
	  var matTblLength = document.getElementById("matTblLength").value
	  for(var i=1;i<=matTblLength;i++){
		if(document.getElementById("checkboxall").checked){
			document.getElementById("checkbox"+i).checked=true;
			calculateCheckedRowCount(i);
		 }else{
			document.getElementById("checkbox"+i).checked=false;
			calculateCheckedRowCount(i);
		 }
	  }
	 
	}
			
	function loadValues() {
				<% if(request.getAttribute("itemBean1") != null && !request.getAttribute("itemBean1").equals("")) {
						itemBean1 = (ArrayList<MaterialTransferIssueItemTbl>)request.getAttribute("itemBean1");
						int ep = 1;
						for(MaterialTransferIssueItemTbl itemTbl : itemBean1) {
							if(ep==1){
								//System.out.println("-------itemBean1-----"+itemBean1);
									if(itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=null && itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreDesc()!=""){%>
										$("#fromStore option[value='<%=itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreId()%>']").attr("selected",true);
										$("#fromStore option[value!='<%=itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByFromSubStoreId().getStoreId()%>']").attr("disabled","disabled");
								<%	}if(itemTbl!=null && itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=null && itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreDesc()!=""){%>
										$("#toStore option[value='<%=itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreId()%>']").attr("selected",true);
										$("#toStore option[value!='<%=itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getMasterFromStoreTblByToSubStoreId().getStoreId()%>']").attr("disabled","disabled");
								<%	}if(itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getTransferHeaderId()!=null){ %>
										document.getElementById("transferHeaderId").value=	'<%=itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getTransferHeaderId()%>';
								<%	}if(itemTbl!=null && itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getApprovedBy()!=null){%>
										document.getElementById("loginBy").value		=	'<%=itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getApprovedBy()%>';
								<%	}else{%>
										document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
								<%	}if(itemTbl!=null && itemTbl.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getRemarks()!=null){%>
										document.getElementById("transferRemarks").value = '<%= itemTbl.getMaterialTransferItemTbl().getMaterialTransferHeaderTbl().getRemarks().replace("\n", "\\n").replace("\r", "\\r").replace("'", "\\'") %>';
							 <%	} if(itemTbl!=null && itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl()!=null && itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getApprovedBy()!=null){ %>
										document.getElementById("loginUserBy").value		=	'<%=itemTbl.getMaterialTransferIssueHeaderTbl().getMaterialTransferHeaderTbl().getApprovedBy()%>';
										document.getElementById("aproID").style.display='table';
							<% 		}
							} %>
								 addRowToItemTbl();
								document.getElementById("transferItemId<%=ep%>").value = '<%=itemTbl.getMaterialTransferItemTbl().getTransferItemId()%>';
								document.getElementById("transferIssueItemId<%=ep%>").value = '<%=itemTbl.getTransferIssueItemId()%>';
							<%	if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null ) {
								   System.out.println("-----materialID----"+itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());%>
									document.getElementById("materialID<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
									document.getElementById("materialID<%=ep%>").readOnly = true;
							<%	}if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl()!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) { 
								System.out.println("-----materialDesc----"+itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc());	%>
									document.getElementById("materialDesc<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
									document.getElementById("materialDesc<%=ep%>").readOnly = true;
							<%	}if(itemTbl!=null && itemTbl.getMasterUomTbl() != null) { 	%>
									document.getElementById("uom<%=ep%>").value = '<%=itemTbl.getMasterUomTbl().getUomDesc()%>';
									document.getElementById("uom<%=ep%>").readOnly = true;
							<%	}if(itemTbl!=null && itemTbl.getMaterialTransferItemTbl().getQty() != null) { 	%>
									document.getElementById("Quantity<%=ep%>").value = '<%=itemTbl.getMaterialTransferItemTbl().getQty()%>';
									document.getElementById("Quantity<%=ep%>").readOnly = true;
							<%	}if(itemTbl!=null && itemTbl.getIssuedQty() != null) { 	%>
									document.getElementById("issueQuantity<%=ep%>").value = '<%=itemTbl.getIssuedQty()%>';
									document.getElementById("issueQuantity<%=ep%>").readOnly = true;
							<%	}
								ep++;
						}
					}else{
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
							document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
					<%  } 
					} %>
					
	}
			
	function Timer(){
		 document.getElementById("toStoreClearButton").click();
	}
	function setDisApprove(target){
				$('#disapproveReason').removeClass("validate[optional]");
				$('#disapproveReason').addClass("validate[required]");
			var length = document.getElementById('matTblLength').value;
				var count = document.getElementById('checkedRowCount').value;
				if(parseInt(count)>0){
					if(parseFloat(length)>0){
						var flag = $("#saveForm").validationEngine('validate');
						if(flag){
							 //document.saveForm.dispatch.value=target;		
						   //$('#saveForm').trigger('submit');
						   return true;
						}
					}
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Indent Issue', 
						 message:  "Please Check At Least One CheckBox",
						timeout:   3000 
					});
					return false;
				}	
			}
		
			
		</script>
		</head>
		<body>
			<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Store Transfer Approve</h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="fromStoreToStoreAction.do" method="post" > 
					<table width="100%" border="0">
						<tr>
							<td width="50%" align="right"> From Sub Store<span class="mandatory">*</span></td>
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
							<td width="50%" align="right"> To Sub Store<span class="mandatory">*</span></td>
							<td>
								<select name="toStore" id="toStore" class=" input_field_ldropdown validate[required]" >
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
							<!-- <a href="fromStoreToStore.do" id='toStoreClearButton'><input type="button" value="Clear"></a> -->
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right"> Date - Time </td>
						<% 	Date d= new Date();
							SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
							SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm:ss");
							String currDate=sdf1.format(d);
							String currTime=sdf2.format(d);	%>
							<td>
								<input type="text" id="date" size="11" name="date" value="<%=currDate%>" class="input_field_medium" readonly="true"/> -
								<input type="text" id="time" size="11" name="time" value="<%=currTime%>" class="input_field_medium" readonly="true"/>
							</td>			
						</tr>
					<!-- <tr>
							<td width="50%" align="right" >Material<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="material" name="material" class="input_field_medium" value=""/>
								<input type="hidden" id="materialD" name="materialD" class="input_field_medium" value=""/>
								<input type="hidden" id="materialTypeID" name="materialTypeID" value=""/>
								<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues()"/>
								<input type="button" id="add" name="add" value="Add" />
							</td>
						</tr>-->
						<tr>
						   <td width="50%" align="right" >Approved By<span class="mandatory">*</span></td>
					   <td>
					   <input type="text" id="loginBy" size="11" name="loginBy" class="input_field_medium" readonly="true"/>
					   </td>
						</tr>
						<tr>
					   <td width="50%" align="right">Remarks</td>
					   <td>
					   <textarea id="transferRemarks" name="transferRemarks" rows="2" cols="30" class=" input_field_ldropdown validate[optional]" ></textarea>
					   </td>
					</tr>
					<tr>
						<td width="50%" align="right">Disapprove Reason</td>
						<td><textarea  id="disapproveReason" name="disapproveReason" class="input_field_medium validate[optional]" style="text-transform:capitalize;" cols="17" rows="3" ></textarea> </td>
					</tr>
					<tr id ="aproID" style="display:none">
						<td></td>
						<td></td>
						<td></td>
					   <td width="50%" align="right" >Acknowledge By<span class="mandatory">*</span></td>
					   <td><input type="text" id="loginUserBy" name="loginUserBy" class="input_field_medium validate[required]" readonly="true"/></td>
					</tr>
			<!--	<tr>
					  <td width="50%" align="right"><input type="checkbox" id="checkboxall" name="checkboxall" onclick='allCheckBox();'> Select All</td>
					</tr>-->
						<tr>
							<td colspan="2">
								<table id="materialTbl" width="100%">
									<thead>
										<tr class="hder" >
										<th width="8%">Check All<input type="checkbox" id="checkboxall" name="checkboxall" value="" onclick='allCheckBox();'></th>
										<th>Material ID</th>
										<th>Description</th>
										<th>UOM</th>
										<!--<th>Batch</th>-->
										<!--<th>Quantity On Hand</th>-->
										<th>Quantity</th>
										<th>Issued Quantity</th>
										
									</tr>
									</thead>
									<input name="matTblLength" id="matTblLength" type="hidden" value="0" />
								</table>
							</td>
						</tr>	
					</table>
				    <table width="100%">
						<tr>
							<th class="tblFooters" align="right"  colSpan="5">
						
								<input name="save" type="button" id="save" value="Acknowledge" 
								onclick="if(checkValidation('acknowledgeTransferIndent')){console.log('checkblance true');set('acknowledgeTransferIndent');document.getElementById('save').disabled=true}else{console.log('checkblance false');document.getElementById('save').disabled=false;return false;}"
								/>
								<input name="disapprove" type="button" value="Disapprove" id="disapprove" 
								    onclick="if(setDisApprove('disapproveIndentTransfer')){set('disapproveIndentTransfer');document.getElementById('disapprove').disabled=true}else{document.getElementById('disapprove').disabled=false;return false;}"
								/>
							
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="plant" id="plant"/>
								<input type="hidden" name="transferItemId" id="transferItemId"/>
								<input type="hidden" name="transferHeaderId" id="transferHeaderId"/>
								<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
								
							</th>
						</tr>
					</table>
				</form>
			</div>
			</div>
		</body>
	</html>
