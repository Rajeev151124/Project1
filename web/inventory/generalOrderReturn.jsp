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
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterStoreTbl"%>
<%@ page import="java.text.DateFormat"%>
<%@ page import="com.cgsl.neura.bean.StoreUserAssignTbl"%>
<% Utility util = Utility.getInstance(); %>

    <head>	
		<script>
			
		<%	TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);%>
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'General Order', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
				
			});
			
			function loadValues(){
					<%	Integer fromstorename			=	0;	
						HttpSession usersess		=	request.getSession(false);
						UserProfilesTbl userr	=	(UserProfilesTbl)usersess.getAttribute("LoginDetails");
						if(userr != null && userr.getMasterStoreTbl()!=null) {
							fromstorename 			=	userr.getMasterStoreTbl().getStoreId();
						   
					}if(fromstorename!= null) { %>	
						$("#fromStore").val('<%=fromstorename%>');
						disableMenuItems();
			<%	}else{%>
			disableMenuItems2();
			<%}%>
			}
			
			$(function() {
				$('#frmDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0"
			   });
			   
			   $('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0"
			   });
		   });
			function disableMenuItems(){
				if(document.getElementById("fromStore").value!=''){
					$("#fromStore option[value='"+document.getElementById("fromStore").value+"']").attr("selected","selected");
					$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
					<%
					
		HttpSession userses2		=	request.getSession(false);
		UserProfilesTbl userr2	=	(UserProfilesTbl)userses2.getAttribute("LoginDetails");
					ArrayList adda=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",userr2.getUserId().toString()); 
					if(adda!=null && adda.size()>0){
						
						Iterator it = adda.iterator();
						while(it.hasNext()){
							StoreUserAssignTbl test = (StoreUserAssignTbl)it.next();%>
							
							$("#fromStore option[value='"+<%=test.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
				}
			}
			function disableMenuItems2(){
				$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				<%
					
		HttpSession userses4		=	request.getSession(false);
		UserProfilesTbl userr4	=	(UserProfilesTbl)userses4.getAttribute("LoginDetails");
					ArrayList adda1=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",userr4.getUserId().toString()); 
					if(adda1!=null && adda1.size()>0){
						
						Iterator it1 = adda1.iterator();
						while(it1.hasNext()){
							StoreUserAssignTbl test1 = (StoreUserAssignTbl)it1.next();%>
							
							$("#fromStore option[value='"+<%=test1.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
			}
		
			function set(target){
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');
			}
		
			function GetValueFromChild(myValue){
				document.getElementById('patientId').value=myValue;
				document.getElementById('patientId').focus(); 
			}

			function PopupCenter(pageURL, title,w,h,criteria) {
				if(document.getElementById("fromStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Order', 
						message:  'Select From Store First', 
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
			
			function closeForm(){
				window.opener.location.reload();
				self.close();
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
			$('#searchP').live('click', function (event){
				$('#retRemarks').removeClass("input_field_medium validate[required,maxSize[40]]");
				var patId= document.getElementById("patientId").value;
				var matId = document.getElementById("material").value;
				var fromStore= document.getElementById("fromStore").value;
				if(document.getElementById("fromStore").value!="" && (patId!="" || matId!="")){
					$(this).attr("disabled","disabled");
				}
			
				if(document.getElementById("saleTblLength").value>0){
					var len	=	document.getElementById("saleTblLength").value;
					for(var i=1;parseInt(i)<=parseInt(len);i++){
						document.getElementById("saleTbl").deleteRow(1);
					}
					document.getElementById("saleTblLength").value=0;
				}
				if(parseInt(document.getElementById("patconsumptionTblLength").value)>0){
					var len	=	document.getElementById("patconsumptionTblLength").value;
					for(var i=1;parseInt(i)<=parseInt(len);i++){
						document.getElementById("patconsumptionTbl").deleteRow(1);
					}
					document.getElementById("patconsumptionTblLength").value=0;
				}
				if(document.getElementById("deptconsumptionTblLength").value>0){
					var len	=	document.getElementById("deptconsumptionTblLength").value;
					for(var i=1;parseInt(i)<=parseInt(len);i++){
						document.getElementById("deptconsumptionTbl").deleteRow(1);
					}
					document.getElementById("deptconsumptionTblLength").value=0;
				}
				var validate=$("#saveForm").validationEngine('validate');
				if(validate){
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=searchReturnOrder&store="+document.getElementById("fromStore").value+"&patientId="+document.getElementById("patientId").value+"&tabName="+document.getElementById("tabName").value+"&consumptionPatId="+document.getElementById("consumptionPatId").value+"&matId="+document.getElementById("material").value+"&fromDate="+document.getElementById("frmDate").value+"&toDate="+document.getElementById("toDate").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								document.getElementById('displayReturnBtn').style.display='table-row';
								document.getElementById("patconsumptionTblLength").value=0;
								$.each(data.Messages, function(i,data){
									if(document.getElementById("tabName").value == "Sale"){
										addRowToSaleTable(data);
									}else if(document.getElementById("tabName").value == "PatientConsumptions"){
										addRowToPatConsTable(data);
									}else if(document.getElementById("tabName").value == "DepartmentalConsumptions"){
										addRowToDeptConsTable(data);
									}
								});
							}else{
								jQuery.blockUI( { 
									theme:     true, 
									title:    'General Order Return', 
									message:  'No Orders For This Search Criteria', 
									timeout:   2000 
								});
							}
							setTimeout('$("#searchP").removeAttr("disabled")',1000);
						}
					});
				}
			});
			
			function isNumberKey(evt){
				var charCode = (evt.which) ? evt.which : evt.keyCode;
				if (charCode != 46 && charCode > 31 && (charCode < 48 || charCode > 57))
				return false;
				return true;
			}
			
			function addRowToSaleTable(data) {
				var mlastRow=document.getElementById('saleTbl').rows.length-1;
				var tbl = document.getElementById('saleTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.NO');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Material ID');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Material Name');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Procedure Name');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('UOM');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('BatchNo');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Sold Qty');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Return Qty');
					cell7.appendChild(textNode);
					
					var cell9 = row.insertCell(8);
					var textNode = document.createTextNode('MRP');
					cell9.appendChild(textNode);
					
					var cell10 = row.insertCell(9);
					var textNode = document.createTextNode('ExpDate');
					cell10.appendChild(textNode);
					
					var cell11 = row.insertCell(10);
					var textNode = document.createTextNode('Return Qty');
					cell11.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('saleTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(data.sNo);
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode(data.matId);
					cell1.appendChild(textNode);
					
					//hidden
					var el1h = document.createElement('input');
					el1h.type="hidden";
					el1h.id="materialName"+ iteration;
					el1h.name="materialName"+ iteration;
					el1h.value=data.matId;
					cell1.appendChild(el1h);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode(data.matDesc);
					cell2.appendChild(textNode);
					
					//hidden
					var el2h = document.createElement('input');
					el2h.type="hidden";
					el2h.id="materialDesc"+ iteration;
					el2h.name="materialDesc"+ iteration;
					el2h.value=data.matDesc;
					cell2.appendChild(el2h);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode(data.procName);
					cell3.appendChild(textNode);
					
					//hidden
					var el3h = document.createElement('input');
					el3h.type="hidden";
					el3h.id="procedureName"+ iteration;
					el3h.name="procedureName"+ iteration;
					el3h.value=data.procName;
					cell3.appendChild(el3h);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode(data.UOM);
					cell4.appendChild(textNode);
					
					//hidden
					var el4h = document.createElement('input');
					el4h.type="hidden";
					el4h.id="UOM"+ iteration;
					el4h.name="UOM"+ iteration;
					el4h.value=data.UOM;
					cell4.appendChild(el4h);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode(data.batch);
					cell5.appendChild(textNode);
					
					//hidden
					var el5h = document.createElement('input');
					el5h.type="hidden";
					el5h.id="batch"+ iteration;
					el5h.name="batch"+ iteration;
					el5h.value=data.batch;
					cell5.appendChild(el5h);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode(data.ordQty);
					cell6.appendChild(textNode);
					
					//hidden
					var el6h = document.createElement('input');
					el6h.type="hidden";
					el6h.id="ordQtyInSale"+ iteration;
					el6h.name="ordQtyInSale"+ iteration;
					el6h.value=data.ordQty;
					cell6.appendChild(el6h);
					
					var cell66 = row.insertCell(7);
					var textNode = document.createTextNode(data.rtnQty);
					cell66.appendChild(textNode);
					
					//hidden
					var el66h 	=	document.createElement('input');
					el66h.type	=	"hidden";
					el66h.id	=	"rtnQtyInSale"+ iteration;
					el66h.name	=	"rtnQtyInSale"+ iteration;
					el66h.value	=	data.rtnQty;
					cell66.appendChild(el66h);
								
					var cell7 = row.insertCell(8);
					var textNode = document.createTextNode(data.mrp);
					cell7.appendChild(textNode);
					
					//hidden
					var el7h = document.createElement('input');
					el7h.type="hidden";
					el7h.id="mrp"+ iteration;
					el7h.name="mrp"+ iteration;
					el7h.value=data.mrp;
					cell7.appendChild(el7h);
					
					var cell8 = row.insertCell(9);
					var textNode = document.createTextNode(data.expDate);
					cell8.appendChild(textNode);
					
					//hidden
					var el8h = document.createElement('input');
					el8h.type="hidden";
					el8h.id="expDate"+ iteration;
					el8h.name="expDate"+ iteration;
					el8h.value=data.expDate;
					cell8.appendChild(el8h);
					
					var el6 = document.createElement('input');
					el6.type="hidden";
					el6.id="matPlant1"+ iteration;
					el6.name="matPlant1"+ iteration;
					el6.value=data.matPlant;
					cell8.appendChild(el6);
					
					var el7 = document.createElement('input');
					el7.type="hidden";
					el7.id="procedureId"+ iteration;
					el7.name="procedureId"+ iteration;
					el7.value=data.procId;
					cell8.appendChild(el7);
					
					var el8 = document.createElement('input');
					el8.type="hidden";
					el8.id="orderId"+ iteration;
					el8.name="orderId"+ iteration;
					el8.value=data.orderId;
					cell8.appendChild(el8);
					
					var cell9 = row.insertCell(10);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'retQuantityInSale' + iteration;
					el2.id = 'retQuantityInSale' + iteration;
					el2.length = 5;
					el2.setAttribute('maxlength','3');
					el2.setAttribute("onkeypress","return isNumberKey(event)");
					//el2.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
					el2.onblur = function(){checkQty(iteration)};
					cell9.appendChild(el2);
					//cgstAmt
					var el60 = document.createElement('input');
					el60.type="hidden";
					el60.id="cgstAmt"+ iteration;
					el60.name="cgstAmt"+ iteration;
					//el60.value=data.cgstAmt;
					cell8.appendChild(el60);
					//sgstAmt
					var el61 = document.createElement('input');
					el61.type="hidden";
					el61.id="sgstAmt"+ iteration;
					el61.name="sgstAmt"+ iteration;
					//el61.value=data.sgstAmt;
					cell8.appendChild(el61);
					//igstAmt
					var el62 = document.createElement('input');
					el62.type="hidden";
					el62.id="igstAmt"+ iteration;
					el62.name="igstAmt"+ iteration;
					//el62.value=data.igstAmt;
					cell8.appendChild(el62);
					
					//cgstper
					var el600 = document.createElement('input');
					el600.type="hidden";
					el600.id="cgstPer"+ iteration;
					el600.name="cgstPer"+ iteration;
					el600.value=data.cgstPer;
					cell8.appendChild(el600);
					//sgstPer
					var el611 = document.createElement('input');
					el611.type="hidden";
					el611.id="sgstPer"+ iteration;
					el611.name="sgstPer"+ iteration;
					el611.value=data.sgstPer;
					cell8.appendChild(el611);
					//igstper
					var el622 = document.createElement('input');
					el622.type="hidden";
					el622.id="igstPer"+ iteration;
					el622.name="igstPer"+ iteration;
					el622.value=data.igstPer;
					cell8.appendChild(el622);
					//rate
					var el12 		= 	document.createElement('input');
					el12.type		=	"hidden";
					el12.id			=	"rate"+ iteration;
					el12.name		=	"rate"+ iteration;
					//el12.value		=	(data.matId);
					cell8.appendChild(el12);
				}	
			}
			
			function addRowToPatConsTable(data) {
				var mlastRow=document.getElementById('patconsumptionTbl').rows.length-1;
				var tbl = document.getElementById('patconsumptionTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.NO');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Material ID');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Material Name');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Procedure Name');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('UOM');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('BatchNo');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Consumed Qty');
					cell6.appendChild(textNode);
					
					var cell6 = row.insertCell(7);
					var textNode = document.createTextNode('Return Qty');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(8);
					var textNode = document.createTextNode('MRP');
					cell7.appendChild(textNode);
					
					var cell8 = row.insertCell(9);
					var textNode = document.createTextNode('MfgDate');
					cell8.appendChild(textNode);
					
					var cell9 = row.insertCell(10);
					var textNode = document.createTextNode('ExpDate');
					cell9.appendChild(textNode);
					
					var cell10 = row.insertCell(11);
					var textNode = document.createTextNode('Return Qty');
					cell10.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('patconsumptionTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(data.sNo);
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode(data.matId);
					cell1.appendChild(textNode);
					
					//hidden
					var el1h = document.createElement('input');
					el1h.type="hidden";
					el1h.id="materialName"+ iteration;
					el1h.name="materialName"+ iteration;
					el1h.value=data.matId;
					cell1.appendChild(el1h);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode(data.matName);
					cell2.appendChild(textNode);
					
					//hidden
					var el2h = document.createElement('input');
					el2h.type="hidden";
					el2h.id="materialDesc"+ iteration;
					el2h.name="materialDesc"+ iteration;
					el2h.value=data.matName;
					cell2.appendChild(el2h);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode(data.procName);
					cell3.appendChild(textNode);

					//hidden
					var el3h = document.createElement('input');
					el3h.type="hidden";
					el3h.id="procedureName"+ iteration;
					el3h.name="procedureName"+ iteration;
					el3h.value=data.procName;
					cell3.appendChild(el3h);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode(data.uom);
					cell4.appendChild(textNode);
					
					//hidden
					var el4h = document.createElement('input');
					el4h.type="hidden";
					el4h.id="UOM"+ iteration;
					el4h.name="UOM"+ iteration;
					el4h.value=data.uom;
					cell4.appendChild(el4h);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode(data.batchNo);
					cell5.appendChild(textNode);
					
					//hidden
					var el5h = document.createElement('input');
					el5h.type="hidden";
					el5h.id="batch"+ iteration;
					el5h.name="batch"+ iteration;
					el5h.value=data.batchNo;
					cell5.appendChild(el5h);

					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode(data.quant);
					cell6.appendChild(textNode);
				
					//hidden
					var el6h = document.createElement('input');
					el6h.type="hidden";
					el6h.id="ordQtyInPat"+ iteration;
					el6h.name="ordQtyInPat"+ iteration;
					el6h.value=data.quant;
					cell6.appendChild(el6h);
					
					var cell6c = row.insertCell(7);
					var textNode = document.createTextNode(data.conReturnQty);
					cell6c.appendChild(textNode);
				
					//hidden
					var el6hc = document.createElement('input');
					el6hc.type="hidden";
					el6hc.id="rtnQtyInPat"+ iteration;
					el6hc.name="rtnQtyInPat"+ iteration;
					el6hc.value=data.conReturnQty;
					cell6c.appendChild(el6hc);
					
					
					var cell7 = row.insertCell(8);
					var textNode = document.createTextNode(data.mrp);
					cell7.appendChild(textNode);
					
					//hidden
					var el7h = document.createElement('input');
					el7h.type="hidden";
					el7h.id="mrp"+ iteration;
					el7h.name="mrp"+ iteration;
					el7h.value=data.mrp;
					cell7.appendChild(el7h);
					
					var cell8 = row.insertCell(9);
					var textNode = document.createTextNode(data.mfgDate);
					cell8.appendChild(textNode);
					
					//hidden
					var el8h = document.createElement('input');
					el8h.type="hidden";
					el8h.id="mfgDate"+ iteration;
					el8h.name="mfgDate"+ iteration;
					el8h.value=data.mfgDate;
					cell8.appendChild(el8h);
					
					var cell9 = row.insertCell(10);
					var textNode = document.createTextNode(data.expDate);
					cell9.appendChild(textNode);
					
					//hidden
					var el9h = document.createElement('input');
					el9h.type="hidden";
					el9h.id="expDate"+ iteration;
					el9h.name="expDate"+ iteration;
					el9h.value=data.expDate;
					cell9.appendChild(el9h);
					
					var el6 = document.createElement('input');
					el6.type="hidden";
					el6.id="matPlant"+ iteration;
					el6.name="matPlant"+ iteration;
					el6.value=data.matPlant;

					var el7 = document.createElement('input');
					el7.type="hidden";
					el7.id="procedureId"+ iteration;
					el7.name="procedureId"+ iteration;
					el7.value=data.procId;
					
					var el8 = document.createElement('input');
					el8.type="hidden";
					el8.id="orderId"+ iteration;
					el8.name="orderId"+ iteration;
					el8.value=data.orderId;
					
					cell9.appendChild(el6);
					cell9.appendChild(el7);
					cell9.appendChild(el8);
					
					
					var cell10 = row.insertCell(11);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'retQuantityInPat' + iteration;
					el2.id = 'retQuantityInPat' + iteration;
					el2.length = 5;
					el2.setAttribute("onkeypress","return isNumberKey(event)");
					//el2.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
					//el2.setAttribute('class','input_field_small');
					el2.setAttribute('maxlength','3');
					el2.onblur = function(){checkQty(iteration)};
					cell10.appendChild(el2);
//cgstAmt
					var el60 = document.createElement('input');
					el60.type="hidden";
					el60.id="cgstAmt"+ iteration;
					el60.name="cgstAmt"+ iteration;
					//el60.value=data.cgstAmt;
					cell9.appendChild(el60);
					//sgstAmt
					var el61 = document.createElement('input');
					el61.type="hidden";
					el61.id="sgstAmt"+ iteration;
					el61.name="sgstAmt"+ iteration;
					//el61.value=data.sgstAmt;
					cell9.appendChild(el61);
					//igstAmt
					var el62 = document.createElement('input');
					el62.type="hidden";
					el62.id="igstAmt"+ iteration;
					el62.name="igstAmt"+ iteration;
					//el62.value=data.igstAmt;
					cell9.appendChild(el62);
					
					//cgstper
					var el600 = document.createElement('input');
					el600.type="hidden";
					el600.id="cgstPer"+ iteration;
					el600.name="cgstPer"+ iteration;
					el600.value=data.cgstPer;
					cell9.appendChild(el600);
					//sgstPer
					var el611 = document.createElement('input');
					el611.type="hidden";
					el611.id="sgstPer"+ iteration;
					el611.name="sgstPer"+ iteration;
					el611.value=data.sgstPer;
					cell9.appendChild(el611);
					//igstper
					var el622 = document.createElement('input');
					el622.type="hidden";
					el622.id="igstPer"+ iteration;
					el622.name="igstPer"+ iteration;
					el622.value=data.igstPer;
					cell9.appendChild(el622);
					//rate
					var el12 		= 	document.createElement('input');
					el12.type		=	"hidden";
					el12.id			=	"rate"+ iteration;
					el12.name		=	"rate"+ iteration;
					//el12.value		=	(data.matId);
					cell9.appendChild(el12);					
					
				}
			}
			
			function addRowToDeptConsTable(data) {
				var mlastRow=document.getElementById('deptconsumptionTbl').rows.length-1;
				var tbl = document.getElementById('deptconsumptionTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.NO');
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Material ID');
					cell1.appendChild(textNode);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Material Description');
					cell2.appendChild(textNode);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('UOM');
					cell3.appendChild(textNode);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('BatchNo');
					cell4.appendChild(textNode);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Consumed Qty');
					cell5.appendChild(textNode);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Return Qty');
					cell6.appendChild(textNode);
					
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('ExpDate');
					cell7.appendChild(textNode);
									
					var cell8 = row.insertCell(8);
					var textNode = document.createTextNode('Return Qty');
					cell8.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('deptconsumptionTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode(data.sNo);
					cell0.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode(data.matId);
					cell1.appendChild(textNode);
					
					//hidden
					var el1h = document.createElement('input');
					el1h.type="hidden";
					el1h.id="materialName"+ iteration;
					el1h.name="materialName"+ iteration;
					el1h.value=data.matId;
					cell1.appendChild(el1h);
					
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode(data.matName);
					cell2.appendChild(textNode);
					
					//hidden
					var el2h = document.createElement('input');
					el2h.type="hidden";
					el2h.id="materialDesc"+ iteration;
					el2h.name="materialDesc"+ iteration;
					el2h.value=data.matName;
					cell2.appendChild(el2h);
					
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode(data.uom);
					cell3.appendChild(textNode);
					
					//hidden
					var el3h = document.createElement('input');
					el3h.type="hidden";
					el3h.id="UOM"+ iteration;
					el3h.name="UOM"+ iteration;
					el3h.value=data.uom;
					
					var el30h = document.createElement('input');
					el30h.type="hidden";
					el30h.id="orderId"+ iteration;
					el30h.name="orderId"+ iteration;
					el30h.value=data.orderId;
					
					cell3.appendChild(el30h);
					cell3.appendChild(el3h);
					
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode(data.batchNo);
					cell4.appendChild(textNode);
					
					//hidden
					var el4h = document.createElement('input');
					el4h.type="hidden";
					el4h.id="batch"+ iteration;
					el4h.name="batch"+ iteration;
					el4h.value=data.batchNo;
					cell4.appendChild(el4h);
					
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode(data.quant);
					cell5.appendChild(textNode);
				
					//hidden
					var el5h = document.createElement('input');
					el5h.type="hidden";
					el5h.id="ordQtyInDept"+ iteration;
					el5h.name="ordQtyInDept"+ iteration;
					el5h.value=data.quant;
					cell5.appendChild(el5h);
					
					var cell555 = row.insertCell(6);
					var textNode = document.createTextNode(data.conReturnQty);
					cell555.appendChild(textNode);
				
					//hidden
					var el55h = document.createElement('input');
					el55h.type="hidden";
					el55h.id="rtnQtyInDept"+ iteration;
					el55h.name="rtnQtyInDept"+ iteration;
					el55h.value=data.conReturnQty;
					cell555.appendChild(el55h);

					
					var cell6 = row.insertCell(7);
					var textNode = document.createTextNode(data.expDate);
					cell6.appendChild(textNode);
					
					//hidden
					var el6h = document.createElement('input');
					el6h.type="hidden";
					el6h.id="expDate"+ iteration;
					el6h.name="expDate"+ iteration;
					el6h.value=data.expDate;
					cell6.appendChild(el6h);
					
					//hidden
					var el6 = document.createElement('input');
					el6.type="hidden";
					el6.id="matPlant"+ iteration;
					el6.name="matPlant"+ iteration;
					el6.value=data.matPlant;
					cell6.appendChild(el6);
					
					//hidden
					var el7h = document.createElement('input');
					el7h.type="hidden";
					el7h.id="mrp"+ iteration;
					el7h.name="mrp"+ iteration;
					el7h.value=data.mrp;
					cell6.appendChild(el7h);
					
					var cell7 = row.insertCell(8);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'retQuantityInDept' + iteration;
					el2.id = 'retQuantityInDept' + iteration;
					el2.length = 5;
					el2.setAttribute("onkeypress","return isNumberKey(event)");
					//el2.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
					//el2.setAttribute('class','input_field_small');
					el2.setAttribute('maxlength','3');
					el2.onblur = function(){checkQty(iteration)};
					cell7.appendChild(el2);
					//cgstAmt
					var el60 = document.createElement('input');
					el60.type="hidden";
					el60.id="cgstAmt"+ iteration;
					el60.name="cgstAmt"+ iteration;
					//el60.value=data.cgstAmt;
					cell6.appendChild(el60);
					//sgstAmt
					var el61 = document.createElement('input');
					el61.type="hidden";
					el61.id="sgstAmt"+ iteration;
					el61.name="sgstAmt"+ iteration;
					//el61.value=data.sgstAmt;
					cell6.appendChild(el61);
					//igstAmt
					var el62 = document.createElement('input');
					el62.type="hidden";
					el62.id="igstAmt"+ iteration;
					el62.name="igstAmt"+ iteration;
					//el62.value=data.igstAmt;
					cell6.appendChild(el62);
					
					//cgstper
					var el600 = document.createElement('input');
					el600.type="hidden";
					el600.id="cgstPer"+ iteration;
					el600.name="cgstPer"+ iteration;
					el600.value=data.cgstPer;
					cell6.appendChild(el600);
					//sgstPer
					var el611 = document.createElement('input');
					el611.type="hidden";
					el611.id="sgstPer"+ iteration;
					el611.name="sgstPer"+ iteration;
					el611.value=data.sgstPer;
					cell6.appendChild(el611);
					//igstper
					var el622 = document.createElement('input');
					el622.type="hidden";
					el622.id="igstPer"+ iteration;
					el622.name="igstPer"+ iteration;
					el622.value=data.igstPer;
					cell6.appendChild(el622);
					//rate
					var el12 		= 	document.createElement('input');
					el12.type		=	"hidden";
					el12.id			=	"rate"+ iteration;
					el12.name		=	"rate"+ iteration;
					//el12.value		=	(data.matId);
					cell6.appendChild(el12);
					
				}
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#material" ).autocomplete({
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
			
			function gstCalculation(iteration,totalQty){
				var cgst=0.0;
				var sgst=0.0;
				var igst=0.0;
				var mrpp=0.0;
				var rateWithOutGst =0.0;
				var tp = 100.0;
				var tot = 0.0;
				var cgstPer =document.getElementById('cgstPer'+iteration).value;
				var sgstPer = document.getElementById('sgstPer'+iteration).value;
				var igstPer = document.getElementById('igstPer'+iteration).value;
				//var qty 	= document.getElementById('reqdQuant'+iteration).value;
				var mrp 	= document.getElementById('mrp'+iteration).value;
				if(!isNaN(igstPer) && igstPer != null && igstPer != ''){
					igst = parseFloat(igstPer);
				}
				if(!isNaN(sgstPer) && sgstPer != null && sgstPer != ''){
					sgst = parseFloat(sgstPer);
				}
				if(!isNaN(cgstPer) && cgstPer != null && cgstPer != ''){
					cgst = parseFloat(cgstPer);
				}
				var  gst = 100+cgst+sgst+igst;
				if(mrp!=null && mrp !=""){
					 mrpp =  mrp;
					 rateWithOutGst  =	 (mrpp/gst)*tp;
					 tot = totalQty*rateWithOutGst
					 //finAmt = (tot/gst)*100;
					
				}
				document.getElementById('rate'+iteration).value=rateWithOutGst;
				document.getElementById('cgstAmt'+iteration).value	=	(((tot)*document.getElementById('cgstPer'+iteration).value)/100).toFixed(2);
				document.getElementById('sgstAmt'+iteration).value	=	(((tot)*document.getElementById('sgstPer'+iteration).value)/100).toFixed(2);
				document.getElementById('igstAmt'+iteration).value	=	(((tot)*document.getElementById('igstPer'+iteration).value)/100).toFixed(2);
			}
			
			function checkQty(i){
				if(document.getElementById("tabName").value == "Sale"){
					document.getElementById("retQuantityInSale"+i).setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
					var quant		=	document.getElementById("ordQtyInSale"+i).value;	
					var reqQuant	=	document.getElementById("retQuantityInSale"+i).value;
					var returnedQty	=	document.getElementById("rtnQtyInSale"+i).value;
					var totalQty	=	parseInt(reqQuant)+parseInt(returnedQty);
					var finQty = parseInt(quant)- parseInt(totalQty);
					//alert("--quant----"+quant+"-----reqQuant-----"+reqQuant+"------totalQty---"+totalQty);
					gstCalculation(i,finQty);
					if(parseInt(reqQuant)>parseInt(quant)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Order', 
							message:  'Return Quantity should be less than Sold Quantity ', 
							timeout:   2000 
						});
						document.getElementById("retQuantityInSale"+i).value="";
						return false;
					}else if((document.getElementById("retQuantityInSale"+i).value == "") || reqQuant	==	0){
						    document.getElementById("retQuantityInSale"+i).setAttribute('class','input_field_medium validate[optional,custom[onlyNumbers]]');
							if(reqQuant	==	0){
								jQuery.blockUI( { 
								theme:     true, 
								title:    'Return Order', 
								message:  'Return Quantity should not be zero or empty ', 
								timeout:   2000 
								});
							}
							document.getElementById("retQuantityInSale"+i).value="";
					}else if(parseInt(totalQty)>parseInt(quant)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Order', 
							message:  'Return Quantity should not greater than Sold Qty ', 
							timeout:   2000 
						});
						document.getElementById("retQuantityInSale"+i).value="";
					}
				}else if(document.getElementById("tabName").value == "PatientConsumptions"){
					document.getElementById("retQuantityInPat"+i).setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
					var quant	=	document.getElementById("ordQtyInPat"+i).value;
					var reqQuant=	document.getElementById("retQuantityInPat"+i).value;
					
					var returnedQty	=	document.getElementById("rtnQtyInPat"+i).value;
					var totalQty	=	parseInt(reqQuant)+parseInt(returnedQty);
					var finQty = parseInt(quant)- parseInt(totalQty);
					gstCalculation(i,finQty);
					if(parseInt(reqQuant)>parseInt(quant)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Create Indent', 
							message:  'Return Quantity should be less than Consumed Quantity ', 
							timeout:   2000 
						});
						document.getElementById("retQuantityInPat"+i).value="";
						return false;
					}else if((document.getElementById("retQuantityInPat"+i).value == "") || reqQuant==0){
						document.getElementById("retQuantityInPat"+i).setAttribute('class','input_field_medium validate[optional,custom[onlyNumbers]]');
						if(reqQuant	==	0){
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Order', 
							message:  'Return Quantity should not be zero or empty ', 
							timeout:   2000 
							});
						}
						document.getElementById("retQuantityInPat"+i).value="";
					}else if(parseInt(totalQty)>parseInt(quant)){
						jQuery.blockUI( { 
								theme:     true, 
								title:    'Return Order', 
								message:  'Return Quantity should not greater than Consumed Qty ', 
								timeout:   2000 
								});
							document.getElementById("retQuantityInPat"+i).value="";
					}
					
				}else if(document.getElementById("tabName").value == "DepartmentalConsumptions"){
					document.getElementById("retQuantityInDept"+i).setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
					var quant	=	document.getElementById("ordQtyInDept"+i).value;
					var reqQuant=	document.getElementById("retQuantityInDept"+i).value;
					
					var returnedQty	=	document.getElementById("rtnQtyInDept"+i).value;
					var totalQty	=	parseInt(reqQuant)+parseInt(returnedQty);
					var finQty = parseInt(quant)- parseInt(totalQty);
					gstCalculation(i,finQty);
					if(parseInt(reqQuant)>parseInt(quant)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Create Indent', 
							message:  'Return Quantity should be less than Consumed Quantity ', 
							timeout:   2000 
						});
						document.getElementById("retQuantityInDept"+i).value="";
						return false;
					}else if((document.getElementById("retQuantityInDept"+i).value == "") || reqQuant	==	0){
						 document.getElementById("retQuantityInDept"+i).setAttribute('class','input_field_medium validate[optional,custom[onlyNumbers]]');
						if(reqQuant	==	0){
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Order', 
							message:  'Return Quantity should not be zero or empty ', 
							timeout:   2000 
							});
						}
						document.getElementById("retQuantityInDept"+i).value="";
					}else if(parseInt(totalQty)>parseInt(quant)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Order', 
							message:  'Return Quantity should not greater than Consumed Qty ', 
							timeout:   2000 
						});
						document.getElementById("retQuantityInDept"+i).value="";
					}
				}
			}
			
			function checkTableLength(){
				$('#retRemarks').addClass("input_field_medium validate[required,maxSize[40]]");
				var flag = $("#saveForm").validationEngine('validate');
				if(flag){
					if(document.getElementById("tabName").value == "Sale"){
						var tbllngth = document.getElementById('saleTblLength').value;
						var i;
						var j=0;
						for(i=1;i<=tbllngth;i++){
							if(document.getElementById('retQuantityInSale'+i)!=null && (document.getElementById('retQuantityInSale'+i).value==null
 							  || document.getElementById('retQuantityInSale'+i).value=="")){
								 j++;	
							}
						}
						if(tbllngth==j){
						
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Return Indent', 
								message:  'Please Enter a value to return', 
								timeout:   2000 
							});
							return false;
						}
						if(document.getElementById('saleTblLength').value==0 ){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Create Indent', 
								message:  'Please Add a Material', 
								timeout:   2000 
							});
							return false;
						}else{
							$('<div></div>').appendTo('body')
							.html('<div><h6><br> Are You Sure You Want To Return?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									No: function () {
										$(this).dialog("close");
									},
									Yes: function () {
										//set('createGeneralOrder');
										createReturnOrder();
										$(this).remove();
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
							});
						}
					}else if(document.getElementById("tabName").value == "PatientConsumptions"){
						//retQuantityInPat
						var tbllngth = document.getElementById('patconsumptionTblLength').value;
						var i;
						var j=0;
						for(i=1;i<=tbllngth;i++){
							if(document.getElementById('retQuantityInPat'+i)!=null && (document.getElementById('retQuantityInPat'+i).value==null
 							  || document.getElementById('retQuantityInPat'+i).value=="")){
								 j++;	
							}
						}
						if(tbllngth==j){
						
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Return Indent', 
								message:  'Please Enter a value to return', 
								timeout:   2000 
							});
							return false;
						}
						if(document.getElementById('patconsumptionTblLength').value==0 ){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Create Indent', 
								message:  'Please Add a Material', 
								timeout:   2000 
							});
							return false;
						}else{
						/*	var count = 0;
							for(var i=1; i<=document.getElementById('patconsumptionTblLength').value ;i++){
								if(document.getElementById('patCheck'+i).checked){
									count = parseInt(count)+1;
								}
							}
							if(count==0){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Create Indent', 
									message:  'Please Check At Least One CheckBox', 
									timeout:   2000 
								});
								return false;
							}*/
							$('<div></div>').appendTo('body')
							.html('<div><h6><br> Are You Sure You Want To Return?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									No: function () {
										$(this).dialog("close");
									},
									Yes: function () {
										//set('createGeneralOrder');
										createReturnOrder();
										$(this).remove();
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
							});
						}
					}else if(document.getElementById("tabName").value == "DepartmentalConsumptions"){
						var tbllngth = document.getElementById('deptconsumptionTblLength').value;
						var i;
						var j=0;
						for(i=1;i<=tbllngth;i++){
							if(document.getElementById('retQuantityInDept'+i)!=null && (document.getElementById('retQuantityInDept'+i).value==null
 							  || document.getElementById('retQuantityInDept'+i).value=="")){
								 j++;	
							}
						}
						if(tbllngth==j){
						
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Return Indent', 
								message:  'Please Enter a value to return', 
								timeout:   2000 
							});
							return false;
						}
						if(document.getElementById('deptconsumptionTblLength').value==0 ){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Create Indent', 
								message:  'Please Add a Material', 
								timeout:   2000 
							});
							return false;
						}else{
						/*	var count = 0;
							for(var i=1; i<=document.getElementById('deptconsumptionTblLength').value ;i++){
								if(document.getElementById('deptCheck'+i).checked){
									count = parseInt(count)+1;
								}
							}
							if(count==0){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Create Indent', 
									message:  'Please Check At Least One CheckBox', 
									timeout:   2000 
								});
								return false;
							}*/
							$('<div></div>').appendTo('body')
							.html('<div><h6><br> Are You Sure You Want To Return?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									No: function () {
										$(this).dialog("close");
									},
									Yes: function () {
										//set('createGeneralOrder');
										createReturnOrder();
										$(this).remove();
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
							});
						}
					}
				}
				
			}
			
			function createReturnOrder(){
				document.getElementById("save").disabled = true;
				var flag = $("#saveForm").validationEngine('validate');
				if(flag){
					var jqxhr = $.post("generalOrder.do?dispatch=createReturnOrder",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
					.done(function(responseText) { 
						var temp	=	responseText.split("&");
						
						/*jQuery.blockUI( { 
							theme:     true, 
							title:    'Indent', 
							message:  responseText, 
							timeout:   2000 
						});*/
						if(temp[0]=="Failed To Return Stock"){
							//alert("Failed To Return Stock");
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Return General Order', 
								message:  "Failed To Return Stock", 
								timeout:   3000 
							});
						}else if(temp[0]=="Message in Failure"){
							alert(temp[1]);
						}else{
							alert(temp[0]);
							document.getElementById("fromStoreClearButton").click();
						}
						document.getElementById("save").disabled = false;
					}) 
				}
			}
			
			function resetServiceValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;

				document.getElementById("consumptionPatId").value='';
				document.getElementById("consumptionPatId").readOnly=false;
			}
			
			function refreshPage(){
				window.location.reload();
			}
			
			/*$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatient",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						var jqxhr = $.post("generalOrder.do?dispatch=checkMedicalDischargeStatus", {type: "data", patientId:ui.item.id,success: function (data){} })
						.done(function(responseText) { 
							if(responseText == "success") {
								$(" #patientId ").val( ui.item.id );
								document.getElementById("patientId").readOnly=true;
							} else{
								$("#patientId ").val('');
								$("#fromStore ").val('');
								jQuery.blockUI( { 
									theme:     true, 
									title:    'General Order', 
									message:  'Medical Discharge has been done so you cannot order for this patient', 
									timeout:   3000 
								});
							}
						})
						
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});*/
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					//source: "ajaxAction.do?dispatch=searchOpenEpisode",
					source: "ajaxAction.do?dispatch=searchOpenEpisodeForGeneralOrder",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						$(" #episodeId ").val( ui.item.episode );
						document.getElementById("patientId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("episodeId").value='';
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
						this.value = previousValue;
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-"+ item.episode +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#consumptionPatId" ).autocomplete({
					minLength: 3,
					// source: "ajaxAction.do?dispatch=searchOpenEpisode",
					source: "ajaxAction.do?dispatch=searchOpenEpisodeForGeneralOrder",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #consumptionPatId ").val( ui.item.id );
						$(" #consumptionEpisodeId ").val( ui.item.id );
						document.getElementById("consumptionPatId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("consumptionPatId").value='';
							document.getElementById("consumptionEpisodeId").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-"+ item.episode +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			function hidePatient(val){
				if(val=='Sale'){
					document.getElementById("fromStore1").value					=	"";
					document.getElementById("fromStore1").readOnly				=	false;
					document.getElementById("patId").style.display 				= 	"table-row";
					document.getElementById("conspatId").style.display 			= 	"none";
					document.getElementById("matId").style.display				=	"none";
					document.getElementById("search").style.display				=	"table-row";
					document.getElementById("loginId").style.display	   		=	"table-row";
					document.getElementById("remarks").style.display	   		=	"table-row";
					document.getElementById("saleTbl").style.display	   		=	"table-row";
					document.getElementById("patconsumptionTbl").style.display	=	"none";
					document.getElementById("deptconsumptionTbl").style.display	=	"none";
					document.getElementById("consumptionPatId").value			=	"";
					document.getElementById("consumptionEpisodeId").value		=	"";
					document.getElementById("episodeId").value					=	"";
					document.getElementById("consumptionPatId").readOnly		=	false;
					document.getElementById("tabName").value					=	"Sale";
					document.getElementById('displayReturnBtn').style.display   =   "none";
					
				}else if(val=='Consumption'){
					document.getElementById("fromStore1").value					=	"";
					document.getElementById("fromStore1").readOnly				=	false;
					document.getElementById("patId").style.display 				= 	"none";
					document.getElementById("conspatId").style.display 			= 	"table-row";
					document.getElementById("matId").style.display	   			=	"none";
					document.getElementById("search").style.display				=	"table-row";
					document.getElementById("loginId").style.display	   		=	"table-row";
					document.getElementById("remarks").style.display	   		=	"table-row";
					document.getElementById("saleTbl").style.display	   		=	"none";
					//document.getElementById("patconsumptionTbl").style.display	=	"table-row";
					document.getElementById("deptconsumptionTbl").style.display	=	"none";
					document.getElementById("consumptionPatId").value			=	"";
					document.getElementById("consumptionEpisodeId").value		=	"";
					document.getElementById("episodeId").value					=	"";
					document.getElementById("consumptionPatId").readOnly		=	false;
					document.getElementById("tabName").value					=	"PatientConsumptions";
					document.getElementById('displayReturnBtn').style.display   =   "none";
				}else{
					document.getElementById("fromStore1").value					=	"";
					document.getElementById("fromStore1").readOnly				=	false;
					document.getElementById("patId").style						=	"display:none";
					document.getElementById("conspatId").style					=	"display:none";
					document.getElementById("matId").style.display				=	"table-row";
					document.getElementById("search").style.display				=	"table-row";
					document.getElementById("loginId").style.display	   		=	"table-row";
					document.getElementById("remarks").style.display	  		=	"table-row";
					document.getElementById("saleTbl").style.display	   		=	"none";
					document.getElementById("patconsumptionTbl").style.display	=	"none";
					document.getElementById("deptconsumptionTbl").style.display	=	"";
					document.getElementById("consumptionPatId").value			=	"";
					document.getElementById("consumptionEpisodeId").value		=	"";
					document.getElementById("episodeId").value					=	"";
					document.getElementById("consumptionPatId").readOnly		=	false;
					document.getElementById("tabName").value					=	"DepartmentalConsumptions";
					document.getElementById('displayReturnBtn').style.display   =   "none";
				}
			}
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				document.getElementById('saleTblLength').value=0;
				//document.getElementById("storeId").value	=	window.opener.document.getElementById('fromStore').value;
				//alert(document.getElementById("storeId").value);
			});	
			
			function resetServiceValues2(){
				document.getElementById("material").value='';
				document.getElementById("materialName").value='';
				document.getElementById("material").readOnly=false;
			}
			
			
		</script>
	</head>
	<body>
		<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Return Order</h3>    
			</div>
			<form name="saveForm"  id="saveForm" action="generalOrderReturn.do" method="post"> 
				<table width="100%" border="0">
					<tr>
						<td width="15%" align="right"id="sale">
							<input name="condition" type="radio" id="condition1" value="Sale" onchange="hidePatient(this.value)" checked="true"/>Sale Return
						</td>
						<td width="5%" align="center" id="pc">
							<input name="condition" type="radio" id="condition2" value="Consumption" onchange="hidePatient(this.value)"/>Patient Return
						</td>
						<td width="15%" align="left"id="dc">
							<input name="condition" type="radio" id="condition3" value="Consumption1" onchange="hidePatient(this.value)"/>Departmental Return
						</td>
					</tr>
				</table>
				<table width="100%" border="0">
					<tr id="fromStore1">
						<td width="50%" align="right"> From Store<span class="mandatory">*</span></td>
						<td>
							<select name="fromStore" id="fromStore" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
								 <% try {	    
												Hashtable ht		= 	util.getStoreList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												int locId1 = 	0;
                                                int storeId			=	0;
												String desc			=	"";
												 if(userr.getMasterLocationTbl() != null) {
											locId1			=	userr.getMasterLocationTbl().getLocationId();
											ht			=	util.getStroesByLocation(locId1);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}   
										
												if(listOfIds != null){for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
                                         ht.clear();
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
							</select>
							<a href="returnGeneralOrder.do" id='fromStoreClearButton'></a>
						</td>
					</tr>
					<tr id="patId">
						<td width="50%" align="right">Patient Id <span class="mandatory">*</span></td>
						<td>
							<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" />
							<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
						</td>
					</tr>

					<tr id="conspatId" style="display:none;">
						<td width="50%" align="right">Patient Id <span class="mandatory">*</span></td>
						<td>
							<input type="text" id="consumptionPatId" name="consumptionPatId" class="input_field_medium validate[required]" />
							<input type="button" id="consumptionPatClear" name="consumptionPatClear" value="Clear" onclick="resetServiceValues()"/>
						</td>
					</tr>
					<tr id="loginId">
						<td width="50%" align="right" >Return BY<span class="mandatory">*</span></td>
					    <%	String username			=	"";	
				            String name				=	"";
				            String designation		=	"";
				            HttpSession userses		=	request.getSession(false);
				            UserProfilesTbl user	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
				            if(user != null) {
					               username 			=	user.getUserName();
					              
				        }%>
					   <td>
					   <input type="text" id="username" size="11" name="username" value="<%=username%>" class="input_field_medium" readonly="true"/>
					   </td>
					</tr>
					<tr id="matId" style="display:none;">
						<td width="50%" align="right">Materials <span class="mandatory">*</span></td>
						<td>
							<input type="text" id="material" name="material" class="input_field_medium validate[required]" value=""/>
							<input type="hidden" name="materialName" id="materialName"/>
							<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues2()"/>
						</td>
					</tr>
					<tr>
						<td width="50%" align="right">Date [From - To] </td>
						<td>
							<input  class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" type="text" id="frmDate" name="frmDate"  / > - 
							<input  class="input_field_medium validate[custom[custdate],future[#frmDate]] text-input datepicker" type="text" id="toDate" name="toDate"  / >  
						</td>
					</tr>
					<tr id="remarks">
						<td width="50%" align="right">Remarks <span class="mandatory">*</span></td>
						<td colspan="3"><textarea id="retRemarks" name="retRemarks" rows="3" cols="30" class="input_field_medium validate[required,maxSize[40]]"  ></textarea></td>
					</tr>
					<tr id="search">
						<td width="50%" align="right" colspan="4">
							<input type="button"  id="searchP" name="searchP" value="Search"/>
						</td>
					</tr>
				</table>
				<table width="100%">
					<tr>
						<td>
							<table width="100%" id="saleTbl">
							</table>
							<input type="hidden" name="saleTblLength" id="saleTblLength" value="0"/>
						</td>
					</tr>	
				</table>
				<table width="100%">
					<tr>
						<td>
							<table width="100%" id="patconsumptionTbl"></table>
							<input type="hidden" name="patconsumptionTblLength" id="patconsumptionTblLength" value="0"/>
						</td>
					</tr>	
				</table>
				<table width="100%">
					<tr>
						<td >
							<table width="100%" id="deptconsumptionTbl" >
							</table>
							<input type="hidden" name="deptconsumptionTblLength" id="deptconsumptionTblLength" value="0"/>
						</td>
					</tr>	
				</table>
			    <table width="100%">
					<tr id="displayReturnBtn" style="display:none;">
						<td  align="right"  >
							<input name="save" type="button" id="save" value="Return" onclick="checkTableLength();"/>
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="storeId" id="storeId" />	
							<input type="hidden" name="requestFrom" id="requestFrom" value="generalOrderReturn" />	
							<input type="hidden" name="tabName" id="tabName" value="Sale"/>	
							<input type="hidden" name="episodeId" id="episodeId" value=""/>
							<input type="hidden" name="consumptionEpisodeId" id="consumptionEpisodeId" value=""/>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
						</td>
					</tr>
				</table>
			</form>
		</div>
		</div>
	</body>
</html>