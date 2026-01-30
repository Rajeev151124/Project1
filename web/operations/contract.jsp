<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<% Utility ut=Utility.getInstance();%>
<%	ArrayList contractItemList=new ArrayList();
	if(request.getAttribute("contractItemList")!=null){
		contractItemList =(ArrayList)request.getAttribute("contractItemList");
	}
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
	%>
<jsp:useBean id="contractBean" class="com.cgsl.neura.bean.VendorContractHeaderTbl" scope="page" />
<jsp:useBean id="searchBean" class="com.cgsl.neura.bean.VendorContractHeaderTbl" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Contract ::..</title>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script language="javascript" type="text/javascript">
			//<![CDATA[ 
			$(function(){
				$(function() {
				   $('#validityEnd').datepicker({ 
					  minDate: 0,
						dateFormat: 'dd/mm/yy',
						
				   });
				});
			});//]]>
			function addConditionTable(lineItem) {
				var mlastRow=document.getElementById('conditionTable'+lineItem).rows.length-1;
				var tbl = document.getElementById('conditionTable'+lineItem);
				var lastRow = tbl.rows.length-1;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow-1;
				var row = tbl.insertRow(lastRow);
				// create a new cell   --0
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('input');
				el0.type = 'text';
				el0.name = 'conditionQuantity' + iteration+lineItem;
				el0.id = 'conditionQuantity' + iteration+lineItem;
				el0.size = 5;
				el0.onkeypress=function (){return validateIntegerFields(event)};
				cell0.appendChild(el0);
				// create a new cell   --1
				var cell1 = row.insertCell(1);
				var el1 = document.createTextNode(' ');
				cell1.appendChild(el1);
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'conditionAmount' + iteration+lineItem;
				el2.id = 'conditionAmount' + iteration+lineItem;
				el2.size = 8;
				el2.onkeypress=function (){return validateIntegerFields(event)};
				cell2.appendChild(el2); 
				// create a new cell   --2
				// create a new cell   --3
				var cell3 = row.insertCell(3);
				var el3= document.createTextNode(' ');
				cell3.appendChild(el3);
				var cell4 = row.insertCell(4);
				var el4 = document.createTextNode(' ');
				cell4.appendChild(el4);
				var cell5 = row.insertCell(5);
				var el5 = document.createTextNode(' ');
				cell5.appendChild(el5);
				document.getElementById('conditionTblLength'+lineItem).value=iteration;  
			}
			function targetEnabled(){
				if (document.getElementById('contractTypeID').value=="Value Based"){
					document.getElementById('targetValue').value="";
					document.getElementById('targetVal').style.display="table-row";
				}
				if (document.getElementById('contractTypeID').value==""){
					document.getElementById('targetValue').value="0";
					document.getElementById('targetVal').style.display="none";
				}
				if (document.getElementById('contractTypeID').value=="Quantity Based"){
					document.getElementById('targetValue').value="0";
					document.getElementById('targetVal').style.display="none";
				}
			}
			function validityDateCheck(){
				var date1=document.getElementById('validityStart').value;
				var date2=document.getElementById('validityEnd').value;
				if(date1!="" && date2==""){
					alert("Enter Validity End Date");
					document.getElementById('validityEnd').focus();
					return false;
				}
				if(date2!="" && date1==""){
					alert("Enter Validity Start Date");
					document.getElementById('validityStart').focus();
					return false;
				}
				var day1;
				var day2;
				var month1;
				var month2;
				var year1;
				var year2;
				var date1array=new Array();
				date1array=date1.split('/');
				day1=date1array[0];
				month1=date1array[1];
				year1=date1array[2];
				var date2array=new Array();
				date2array=date2.split('/');
				day2=date2array[0];
				month2=date2array[1];
				year2=date2array[2];
				var date11=new Date(year1,month1-1,day1);
				var date22=new Date(year2,month2-1,day2);
				var today=new Date();
				if (date11.getTime()>date22.getTime()){
					alert("Validity End Date should be greater than Validity Start Date");
					return false;
				}else
					return true;
			}
			$(document).ready(function () {
				displayPrRfq()
				$('#contractForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String msg=(String)request.getAttribute("status");%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'CONTRACT FORM', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		}
				String documentId="";
				if(request.getAttribute("contractBean")!=null){
					contractBean = (VendorContractHeaderTbl)request.getAttribute("contractBean");		
				}
				if(request.getAttribute("searchItem")!=null){
					searchBean = (VendorContractHeaderTbl)request.getAttribute("searchItem");
					documentId= searchBean.getDocumentId();
					if(searchBean.getRadio().equals("pr")){%>
						document.getElementById('pr').checked=true;
						document.getElementById('rfq').disabled=true;
						document.getElementById('direct').disabled=true;
						document.getElementById('prId').value='<%=documentId%>';
						document.getElementById('prId').readOnly=true;
						document.getElementById('prsearch').style.display='none';
		<%			}else  if(searchBean.getRadio().equals("rfq")){%>
						document.getElementById('rfq').checked=true;
						document.getElementById('pr').disabled=true;
						document.getElementById('direct').disabled=true;
						document.getElementById('rfqId').value='<%=documentId%>';
						document.getElementById('rfqId').readOnly=true;
						document.getElementById('rfqsearch').style.display='none';
						document.getElementById('prDisplay').style.display='none';
						document.getElementById('rfqDisplay').style.display='table-row';
		<%			}else{%>
						document.getElementById('direct').checked=true;
		<%			}
				}%>
			});
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			function refreshData(){
				document.getElementById('prId').value="";
				document.getElementById('rfqId').value="";
			}
			function displayPrRfq(){
				refreshData();
				$("#validityStart").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#agreDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				if(document.getElementById('pr').checked){
					document.getElementById('prDisplay').style.display="table-row";
					document.getElementById('rfqDisplay').style.display="none";
					document.getElementById('prRFQListDisplay').style.display="inline";
					document.getElementById('directTable').style.display="none";
				}
				if(document.getElementById('rfq').checked){
					document.getElementById('prDisplay').style.display="none";
					document.getElementById('rfqDisplay').style.display="table-row";
					document.getElementById('prRFQListDisplay').style.display="inline";
					document.getElementById('directTable').style.display="none";
				}
				if(document.getElementById('direct').checked){
					document.getElementById('prDisplay').style.display="none";
					document.getElementById('rfqDisplay').style.display="none";
					document.getElementById('prRFQListDisplay').style.display="none";
					document.getElementById('directTable').style.display="inline";
					if(document.getElementById('tablelength').value <1){
						document.getElementById('addDirectBt').click();
					}
				}
			}
			function set(target, id){
				if(document.getElementById(id).value==""){
					if(id=='prId')
						alert('Enter PR ID');
					if(id=='rfqId')
						alert('Enter RFQ ID');			
					return false;
				}
				document.contractForm.dispatch.value=target;
			}
			function set1(target){	
				document.contractForm.dispatch.value=target;
			}
			function check(target){
				if(document.getElementById('tablelength').value!=""){
					prDirectListSize=document.getElementById('tablelength').value;
				}else{
					prDirectListSize=document.getElementById('prTableLength').value;
				}
				var flag=false;
				if(document.getElementById("vendor").value==""){
					alert(" Select Vendor");
					document.getElementById("vendor").focus();
					return false;
				}
				if(document.getElementById("contractTypeID").value==""){
					alert("Select Contract Type");
					document.getElementById("contractTypeID").focus();
					return false;
				}
				if(document.getElementById("validityStart").value==""){
					alert(" Enter Validity Start Date");
					document.getElementById("validityStart").focus();
					return false;
				}
				if(document.getElementById("validityEnd").value==""){
					alert(" Enter Validity End Date");
					document.getElementById("validityEnd").focus();
					return false;
				}
				if(document.getElementById("serviceEntity").value==""){
					alert("Select Service Entity");
					document.getElementById("serviceEntity").focus();
					return false;
				}
				if(document.getElementById("purUnit").value==""){
					alert("Select Purchase Unit");
					document.getElementById("purUnit").focus();
					return false;
				}
				if(document.getElementById("buyingGroupID").value==""){
					alert("Select Buying Group");
					document.getElementById("buyingGroupID").focus();
					return false;
				}
				if(document.getElementById("agreDate").value==""){
					alert("Select Agreement Date");
					document.getElementById("agreDate").focus();
					return false;
				}
				if(document.getElementById("contractTypeID").value=="Value Based"){
					if(document.getElementById("targetValue").value==""){
						alert("Enter Target Value");
						document.getElementById("targetValue").focus();
						return false;
					}
				}
				for(var i=1;i<=prDirectListSize;i++){
					if(document.getElementById("line"+i).checked==true){
						flag=true;
						if(document.getElementById("matId"+i).value==""){
							alert("Select Material at line-"+i);
							return false;
						}
						if(document.getElementById("quantity"+i).value==""){
							alert(" Enter Quantity at line-"+i);
							return false;
						}
						if(document.getElementById("unitOfMeas"+i).value==""){
							alert("Select Order Unit at line-"+i);
							return false;
						}
						if(document.getElementById("price"+i).value=="" || document.getElementById("price"+i).value=="0"){
							alert("Enter Price at line-"+i);
							document.getElementById("price"+i).value=="";
							document.getElementById("price"+i).focus();
							return false;
						}
						if(document.getElementById("per"+i).value==""){
							alert("Enter Per at line-"+i);
							return false;
						}
						if(document.getElementById("perUomID"+i).value==""){
							alert("Select Order Unit at line-"+i);
							return false;
						}
						if(document.getElementById("matGrp"+i).value==""){
							alert("Select Material Groupt at line-"+i);
							return false;
						}
						if(document.getElementById("location"+i).value==""){
							alert("Select Location at line-"+i);
							return false;
						}
						if(document.getElementById("store"+i).value==""){
							alert("Select Store at line-"+i);
							return false;
						}
					}
					
				}
				if(document.getElementById("validityEnd").value!=""){
					if(!validityDateCheck())
						return false;
				}
				if(flag==false){
					alert("Please select one row to save");
					return false;
				}
				document.contractForm.dispatch.value=target;
			}
			function accountItemValidation(line){
				var accountID=document.getElementById('acctAssgn'+line).value;
				var itemCatID=document.getElementById('itemCat'+line).value;
				if(itemCatID=="" || accountID==""){
					document.getElementById('itemCat'+line).disabled=false;
					document.getElementById('acctAssgn'+line).disabled=false;
				}
				if(itemCatID==1001){
					document.getElementById('acctAssgn'+line).value="";
					document.getElementById('acctAssgn'+line).disabled=true;
					document.getElementById('itemCat'+line).disabled=false;
				}
				if(accountID==1002){
					document.getElementById('itemCat'+line).value="";
					document.getElementById('acctAssgn'+line).disabled=false;
					document.getElementById('itemCat'+line).disabled=true;
				}
			}
			function validateIntegerFields(e){
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				numcheck=/\d/;
				return numcheck.test(keychar);
			}
			function mandatory(){
				return true;		
			}
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function getMaterialIdFromMaterialSFS(id,lineNo,name) {
				document.getElementById('matId'+lineNo).value 	=	id;
				document.getElementById('matDesc'+lineNo).value=name;
				document.getElementById('matId'+lineNo).focus();
			}
			function addDirectRow(desc){
				if(desc=='direct'){
					document.getElementById('directTable').style.display="inline";
					document.getElementById('prRFQListDisplay').style.display="none";
					var mlastRow=document.getElementById('directTable').rows.length-2;
					var tbl = document.getElementById('directTable');
					var lastRow = tbl.rows.length-1;
				}
				if(desc=='pr'){
					var mlastRow=document.getElementById('prRFQTable').rows.length-1;
					var tbl = document.getElementById('prRFQTable');
					var lastRow = tbl.rows.length-1;
					document.getElementById('prTableLength').value=lastRow;
				}
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode(iteration+' ');
				cell0.appendChild(textNode); 
				var cell01 = row.insertCell(1);
				var checkItem = document.createElement('input');
				checkItem.type='checkbox';
				checkItem.name='line'+iteration;
				checkItem.id='line'+iteration;
				cell01.appendChild(checkItem);
				checkItem.checked=true;
				var cell1 = row.insertCell(2);
				var radioItem = document.createElement('input');
				radioItem.type='button';
				radioItem.name='Condition'+iteration;
				radioItem.value='..';
				radioItem.id='Condition'+iteration;
				radioItem.onclick=function(){conditionDisplay(iteration,iteration,document.getElementById("perUomID"+iteration).value)};
				cell1.appendChild(radioItem);
				// create a new cell  --2
				var cell2 = row.insertCell(3);
				var el2 = document.createElement('SELECT') ;
				el2.name = 'acctAssgn' + iteration;
				el2.id = 'acctAssgn' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el2.options.add(objOption) 
			<% 	try{
					Hashtable ht= ut.getAccountAssingmentList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el2.options.add(objOption1)
			<% } }catch(Exception ex){ex.printStackTrace();} %>
				el2.onchange=function(){accountItemValidation(iteration)};
				cell2.appendChild(el2); 
				// create a new cell   --3
				var cell3 = row.insertCell(4);
				var el3 = document.createElement('SELECT') ;
				el3.name = 'itemCat' + iteration;
				el3.id = 'itemCat' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el3.options.add(objOption) 
			<% 	try{
					Hashtable ht= ut.getItemCatgList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el3.options.add(objOption1)
			<% } }catch(Exception ex){ex.printStackTrace();} %>
				el3.onchange=function(){accountItemValidation(iteration);};
				cell3.appendChild(el3); 
				// create a new cell   --3
				var cell4 = row.insertCell(5);
				var el4 = document.createElement('input') ;
				el4.type="text";
				el4.name = 'matId' + iteration;
				el4.id = 'matId' + iteration;
				el4.size="10";
				el4.maxLength=10;
				//el4.onkeypress=function (){return validateIntegerFields(event)};
				el4.onblur=function(){getMaterialStoreCheck(this.value,iteration, 'matGrp'+iteration);getUOM(this.value, iteration, 'matGrp'+iteration,'contract')};
				var el41 = document.createElement('input') ;
				el41.type="button";
				el41.name = 'materialSearch' + iteration;
				el41.id = 'materialSearch' + iteration;
				el41.value="...";
				el41.onclick=function(){MM_openBrWindow('materialSFS.jsp?lno='+iteration,'123','width=800,height=400')};
				cell4.appendChild(el4); 
				cell4.appendChild(el41);
				var cell4 = row.insertCell(6);
				var el42 = document.createElement('input') ;
				el42.type="text";
				el42.name = 'matDesc' + iteration;
				el42.id = 'matDesc' + iteration;
				el42.size="10";
				cell4.appendChild(el42); 
				// create a new cell   --5
				// create a new cell   --6
				var cell5 = row.insertCell(7);
				var el5 = document.createElement('input');
				el5.type = 'text';
				el5.name = 'quantity' + iteration;
				el5.id = 'quantity' + iteration;
				el5.size = 5;
				el5.maxLength=5;
				//el5.onkeypress=function (){return validateIntegerFields(event)};
				cell5.appendChild(el5);
				var cell6 = row.insertCell(8);
				var el6 = document.createElement('input') ;
				el6.type='hidden';
				el6.name = 'unitOfMeas' + iteration;
				el6.id = 'unitOfMeas' + iteration;
				cell6.appendChild(el6);  
				var el61 = document.createElement('input') ;
				el61.type='text';
				el61.name = 'quantityUomDesc' + iteration;
				el61.id = 'quantityUomDesc' + iteration;
				el61.size=5;
				cell6.appendChild(el61);  
				var cell7 = row.insertCell(9);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'price' + iteration;
				el7.id = 'price' + iteration;
				el7.size = 8;
				el7.maxLength=8;
				//el7.onblur=function (){getPrice(iteration)};
				//el7.onkeypress=function (){return validateIntegerFields(event)};
				cell7.appendChild(el7);
				var cell8 = row.insertCell(10);
				var el8 = document.createElement('input');
				el8.type = 'text';
				el8.name = 'per' + iteration;
				el8.id = 'per' + iteration;
				el8.size = 3;
				el8.value='1';
				//el8.onkeypress=function (){return validateIntegerFields(event)};  
				el8.onblur=function(){perValue(iteration,'listItem')}; 
				cell8.appendChild(el8);
				var cell9 = row.insertCell(11);
				var el9 = document.createElement('input') ;
				el9.type='hidden';
				el9.name = 'perUomID' + iteration;
				el9.id = 'perUomID' + iteration;  
				cell9.appendChild(el9);  
				var el91 = document.createElement('input') ;
				el91.type='text';
				el91.name = 'perUomDesc' + iteration;
				el91.id = 'perUomDesc' + iteration;  
				el91.size=5;
				cell9.appendChild(el91);  
				// create a new cell   --7
				var cell10 = row.insertCell(12);
				var e10 = document.createElement('SELECT') ;
				e10.name = 'matGrp' + iteration;
				e10.id = 'matGrp' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e10.options.add(objOption) 
			<% 	try{
					Hashtable ht= ut.getServiceMaterialGroupList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				e10.options.add(objOption1)
			<% } }catch(Exception ex){ex.printStackTrace();} %>
				cell10.appendChild(e10); 
				var cell15 = row.insertCell(13);
				var e25 = document.createElement('SELECT') ;
				e25.name = 'location' + iteration;
				e25.id = 'location' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e25.options.add(objOption) 
			<% 	try{
					Hashtable ht= ut.getLocationList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				e25.options.add(objOption1)
			<% } }catch(Exception ex){ex.printStackTrace();} %>
				e25.onchange=function(){getServiceWithLocation(this.value,'location',iteration,document.getElementById('purUnit').value);};
				cell15.appendChild(e25);
				// create a new cell   --6
				var cell16 = row.insertCell(14);
				var e26 = document.createElement('SELECT') ;
				e26.name = 'store' + iteration;
				e26.id = 'store' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e26.options.add(objOption) 
			<% 	try{
					Hashtable ht= ut.getStoresList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				e26.options.add(objOption1)
			<% } }catch(Exception ex){ex.printStackTrace();} %>
				e26.onchange=function(){getStoreCheck(el4.value, iteration,'matGrp'+iteration)};
				cell16.appendChild(e26); 
				document.getElementById('tablelength').value=iteration;
				var startTable='<table id=conditionTable'+iteration+' width=50% border=1 style=display:none;>'+
							'<tr><th colspan=6  align=left>Condition table for Line Item '+iteration+'</th></tr>'+
							'<tr class=hder><th>Quantity</th><th>UOM</th><th>Amount</th><th>Unit</th><th>Per</th><th>UOM</th></tr>'+
							'<input type=hidden id=condQtyUOM1'+iteration+' name=condQtyUOM1'+iteration+' />'+
							'<tr><td><input type=text onkeypress=return validateIntegerFields(event) name=conditionQuantity1'+iteration+' id=conditionQuantity1'+iteration+' size=5 maxlength=5 onkeypress=> </td><td><input type=text name=condQtyUOMDesc'+iteration+' size=6 readonly id=condQtyUOMDesc'+iteration+'  /></td><td><input type=text name=conditionAmount1'+iteration+' id=conditionAmount1'+iteration+' size=8 maxlength=8 onkeypress=return validateIntegerFields(event) ></td><td><input type=text name=conditionUnit1'+iteration+' id=conditionUnit1'+iteration+' size=5 readonly value=INR></td><td><input type=text name=conditionPer1'+iteration+' id=conditionPer1'+iteration+' size=3 maxlength=3 value=1 onblur=perValue('+iteration+',"condition")></td><td id=pUom'+iteration +' name=pUom'+iteration+'><select name=condPerUOM1'+iteration+' id=condPerUOM1'+iteration+' onchange=changePerUOM('+iteration+')><option value="0">Select...</option>'+
			<% 	try{
					Hashtable ht= ut.getUOMList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
						'<option value="<%=id%>,<%=desc%>"><%=desc%></option>'+
				<%}}catch(Exception e){}%>
						'</select></td></tr>'+
						'<tr><th colspan=6 align=right><input type=button  value=Add onclick=addConditionTable('+iteration+') /></th></tr>	</table><input type=hidden name=conditionTblLength'+iteration+' id=conditionTblLength'+iteration+' value=1>';
				document.getElementById('displayCondition1').innerHTML=document.getElementById('displayCondition1').innerHTML+startTable;
			}
			function addDirectTable(lineItem){
				var mlastRow=document.getElementById('mainTble').rows.length-1;
				var tbl = document.getElementById('mainTble');
				var lastRow = tbl.rows.length-1;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow-1;
				var row = tbl.insertRow(lastRow);
				// create a new cell   --0
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('input');
				el0.type = 'text';
				el0.name = 'conditionQuantity' + iteration+lineItem;
				el0.id = 'conditionQuantity' + iteration+lineItem;
				el0.size = 5;
				cell0.appendChild(el0);
			}
			function conditionDisplay(lineItem,listSize,name){
				var a=  document.getElementById('tablelength').value;
				if(a>listSize)
					listSize=a;
				for(var i=1;i<=listSize;i++){
					if(lineItem!=i){
						document.getElementById('conditionTable'+i).style.display="none";
					}else{
						document.getElementById('conditionTable'+i).style.display="inline";
						document.getElementById('conditionPer1'+i).value=document.getElementById('per'+i).value;	
						document.getElementById('condQtyUOMDesc'+i).value=document.getElementById('quantityUomDesc'+i).value;
						document.getElementById('condQtyUOM1'+i).value=document.getElementById('unitOfMeas'+i).value;	
						var data='<select name=condPerUOM1'+i+' id=condPerUOM1'+i+' onchange=changePerUOM('+i+')><option value="0">Select...</option>';
					<% 	try{
							Hashtable ht= ut.getUOMList();
							ArrayList listOfIds =(ArrayList)ht.get("Ids");
							int id=0; String desc="";
							for(int i=0;i<listOfIds.size();i++){
								id = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString(); %>
							if(name==<%=id%>){
								data+='<option selected value="<%=id%>,<%=desc%>"><%=desc%></option>';
							}else{
								data+='<option value="<%=id%>,<%=desc%>"><%=desc%></option>';
							}
					<%}}catch(Exception e){}%>
							data+='</select>';
						document.getElementById('pUom'+i).innerHTML=data;
					}
				}
			}
			function perValue(lineNo,desc){
				if(desc=='condition')
					document.getElementById('per'+lineNo).value=document.getElementById('conditionPer1'+lineNo).value;	
				if(desc=='listItem')
					document.getElementById('conditionPer1'+lineNo).value=document.getElementById('per'+lineNo).value;	
			}
			function displayErrorMessage(msg){
				alert(msg);
			}

			function changePerUOM(lineNo){
				var perUOM=(document.getElementById('condPerUOM1'+lineNo).value).split(",");
				document.getElementById('perUomDesc'+lineNo).value=perUOM[1];
				document.getElementById('perUomID'+lineNo).value=perUOM[0];
			}
			function checkVendor(detail){
				if(detail=='serviceEntity'){
					if(document.getElementById('vendor').value==""){
						alert("First select Vendor");
						document.getElementById('serviceEntity').value="";
					}else{
						//alert(getServiceWithLocation(document.getElementById('serviceEntity').value,'service',''));
						if(document.getElementById('serviceEntity').value!="")
							//	alert(document.getElementById('purUnit').value);
							getServiceWithLocation(document.getElementById('serviceEntity').value,'service','',document.getElementById('purUnit').value);
					}
				}
				if(detail=='purUnit'){
					if(document.getElementById('vendor').value==""){
						alert("First select Vendor");
						document.getElementById('purUnit').value="";
						return false;
					}
					if(document.getElementById('serviceEntity').value==""){
						alert("First select Service Entity");
						document.getElementById('purUnit').value="";
						return false;
					}
					if(document.getElementById('purUnit').value!="")
						getLocFromPUandSE(document.getElementById('serviceEntity').value, document.getElementById('purUnit').value,'');
				}
			}
			var detail="";
			function MM_openBrWindow2(theURL,winName,features,det) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
				detail=det;
			}
			function GetValueFromChild21(myValue,v,v2){
				if(detail=='pr'){
					document.getElementById('prId').value = myValue;
					document.getElementById('prId').focus();
				}
			}
			function GetValueFromChild2(myValue,v,v2){
				if(detail=='rfq'){
					document.getElementById('rfqId').value = myValue;
					document.getElementById('rfqId').focus();
				}
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3> Contract Form</h3>    
            </div>
				<form name="contractForm" id="contractForm" method="post" action="contractAction.do" >
					<table width="100%" >
						<tbody>
							<tr>
								<td colspan="4" >Contract
								<input type="radio"  id="pr" checked name="Ref_to_PR" value="pr" onclick="displayPrRfq()"/>
								Ref.to PR
								<input type="radio"  id="rfq" name="Ref_to_PR" value="rfq" onclick="displayPrRfq()" />
								Ref.to RFQ
								<input type="radio"  id="direct" name="Ref_to_PR" value="direct" onclick="displayPrRfq()" />
								Direct
								</td> 	
							</tr>
							<tr id="prDisplay" >
								<td colspan="2" align="right" >PR No
									<input type="text" id="prId" name="prId" value="<%=documentId %>" maxLength="20" class="input_field_medium"/>&nbsp;<input type="button" id="prsearch" name="prsearch" value="...." onclick="MM_openBrWindow2('purchaseRequisitionSearch.jsp?lno=0','123','width=850,height=650','pr')"/>
								</td>
								<td colspan="2">
									<input type="submit" id="search" name="search"  value="Fetch Data" onkeypress="return validateIntegerFields(event);" onclick="return set('fetchwithPR','prId');"/>		
								</td>
							</tr>
							<tr id="rfqDisplay"  style="display:none;">
								<td colspan="2" align=right >RFQ No.
									<input type="text" id="rfqId" name="rfqId"  value="<%= documentId %>" maxLength="20" class="input_field_medium"/>&nbsp;<input type="button" id="rfqsearch" name="rfqsearch" value="...." onclick="MM_openBrWindow2('rfqSearch.jsp?lno=0','123','width=850,height=650','rfq')"/> 
								</td>
								<td colspan="2">
									<input type="submit" id="search" name="search"  value="Fetch Data" onclick=" return set('fetchwithRFQ','rfqId');"/>
								</td>
							</tr>
							<tr >
								<td align=right>Vendor<span class="mandatory">*</span></td>
								<td ><select id="vendor" name="vendor" class="input_field_mdropdown" onchange="getServiceEntityFromVendor(this.value,'serviceEntity')">	
										<option  value="">Select...</option>		
				<% 						try{
											Hashtable ht= ut.getVenderList();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											String id=""; String desc="";String vendId="";
											if(contractBean.getMasterVendorTbl()!=null){
												vendId=contractBean.getMasterVendorTbl().getVendorId();
											}
											for(int i=0;i<listOfIds.size();i++){
												id = listOfIds.get(i).toString();
												desc = ht.get(id).toString();
												if(id.equals(vendId)){%>
													<option value="<%=id%>"  selected> <%=desc%></option>
				<%										}else{%>
													<option value="<%=id%>"  > <%=desc%></option>
				<% 										}
											}}catch(Exception ex){ex.printStackTrace();} %>	
									</select>
								</td>
								<td width="13%" align="right" >Contract Type<span class="mandatory">*</span></td>
								<td width="45%">
									<select id="contractTypeID" name="contractTypeID" value="" class="input_field_mdropdown" onChange="targetEnabled()">	
										<option  value=""></option>
										<option value="Value Based"> Value Based</option>
										<option value="Quantity Based">Quantity Based</option>
									</select>
								</td>
							</tr>
							<tr >
								<td align=right >Validity Start<span class="mandatory">*</span></td>
								<td>
									<input type="text" name="validityStart" size="10" id="validityStart" readonly class="input_field_small">
								</td>
								<td align="right" >Validity End<span class="mandatory">*</span></td>
								<td>
									<input type="text" name="validityEnd" size="10" readonly id="validityEnd" class="input_field_small">
								</td>
							</tr>
							<tr >
								<td align=right >Service Entity<span class="mandatory">*</span></td>
								<td>
								<select id="serviceEntity" name="serviceEntity" class="input_field_mdropdown" onchange="checkVendor('serviceEntity');" >
									<option  value="">Select...</option>			
						<% 			try{
										Hashtable ht= ut.getServiceEntityList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";int serId=0;
										if(contractBean.getMasterServiceEntityTbl()!=null){
											serId=contractBean.getMasterServiceEntityTbl().getServiceEntityId();
										}
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==serId){%>
												<option value="<%=id%>"  selected> <%=desc%></option>
						<%					}else{%>
												<option value="<%=id%>"  > <%=desc%></option>
						<% 					}
										}}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
								</td>
								<td align=right >Purchasing Unit<span class="mandatory">*</span></td>
								<td>
									<select id="purUnit" name="purUnit" class="input_field_mdropdown" onchange="checkVendor('purUnit');">	
									<option  value="">Select...</option>			
						<% 			try{
										Hashtable ht= ut.getPurchaseUnitList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";int purId=0;
										if(contractBean.getMasterPurchaseUnitTbl()!=null){
											purId=contractBean.getMasterPurchaseUnitTbl().getPurchaseUnitId();
										}
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==purId){%>
												<option value="<%=id%>"  selected> <%=desc%></option>
						<%					}else{%>
												<option value="<%=id%>"  > <%=desc%></option>
						<% 					}
									}}catch(Exception ex){ex.printStackTrace();} %>	
									</select>
								</td>
							</tr> 
							<tr >
								<td align=right >Buying Group<span class="mandatory">*</span></td>
								<td ><select id="buyingGroupID" name="buyingGroupID" class="input_field_mdropdown">	
									<option  value="">Select...</option>		
					<% 				try{
										Hashtable ht= ut.getBuyingGroupList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";int buyGroupId=0;
										if(contractBean.getMasterBuyingGroupTbl()!=null){
											buyGroupId=contractBean.getMasterBuyingGroupTbl().getBuyingGroupId();
										}
										for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==buyGroupId){%>
											<option value="<%=id%>"  selected> <%=desc%></option>
					<%					}else{%>
											<option value="<%=id%>"  > <%=desc%></option>
					<% 					}
									}}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td>
							<td align=right >Agreement Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" name="agreDate" size="10" readonly id="agreDate" class="input_field_small">
							</td>
						</tr>		              
						<tr id="targetVal"  style="display:none">
							<td align=right >Target Value<span class="mandatory">*</span></td>
							<td colspan="3">
							<input type="text" size="10" maxlength="10" id="targetValue" name="targetValue" class="input_field_small"/></td>	
						</tr> 
						<tr> <th colspan="4"> <th width="1%">   </tr>
					</table>
					<span id="prRFQListDisplay">
						<input type="hidden" name="prTableLength" id="prTableLength" value="<%=contractItemList.size()%>">
					<%	if(request.getAttribute("searchItem")!=null){%>
						<table  width="100%" border="1" id="prRFQTable">
							<tbody>
								<tr class="hder">
									<th colspan=2>S.No</th>
									<th>Cond.</th>
									<th>Account Assignment</th>
									<th>Item Category</th>
									<th>Material ID<span class="mandatory">*</span></th>
									<th>Material Description</th>	
									<th>Quantity<span class="mandatory">*</span></th>
									<th>Order Unit<span class="mandatory">*</span></th>
									<th>Price<span class="mandatory">*</span></th>
									<th>Per<span class="mandatory">*</span></th>
									<th>Order Unit<span class="mandatory">*</span></th>
									<th>Material Group<span class="mandatory">*</span></th>
									<th>Location<span class="mandatory">*</span></th>
									<th>Store<span class="mandatory">*</span></th>
								</tr>
					<%	
							if(request.getAttribute("empty")==null){
								int lineItem=0;
								if(contractItemList.size()>0 ){
									Iterator it = contractItemList.iterator();
									while(it.hasNext()){
										VendorContractItemTbl bean= (VendorContractItemTbl)it.next();
										lineItem++;	
										int accassignId=0;
										String accassignDesc="";
										String itemDesc="";
										String qUomDesc="";
										String pUomDesc="";
										if(bean.getMasterAccountAssignmentTbl()!=null){
											accassignDesc=bean.getMasterAccountAssignmentTbl().getAccountAssignmentDesc();
										}
										if(bean.getMasterItemCategoryTbl()!=null){
											itemDesc=bean.getMasterItemCategoryTbl().getItemCategoryDesc();
										}
										if(bean.getMasterUomTblByQuantityUomId()!=null){
											qUomDesc=bean.getMasterUomTblByQuantityUomId().getUomDesc();
										}
										if(bean.getMasterUomTblByPerUomId()!=null){
											pUomDesc=bean.getMasterUomTblByPerUomId().getUomDesc();
										}%>
								<tr>
								<%	if(bean.getMasterAccountAssignmentTbl()!=null){%>
										<input type="hidden" id="acctAssgn<%=lineItem%>" name="acctAssgn<%=lineItem%>" value="<%=bean.getMasterAccountAssignmentTbl().getAccountAssignmentId()%>">
								<%	}else{%>
										<input type="hidden" id="acctAssgn<%=lineItem%>" name="acctAssgn<%=lineItem%>" value="">
								<%	}%>
								<%	if(bean.getMasterItemCategoryTbl()!=null){%>
										<input type="hidden" id="itemCat<%=lineItem%>" name="itemCat<%=lineItem%>" value="<%=bean.getMasterItemCategoryTbl().getItemCategoryId()%>">
								<%	}else{%>
										<input type="hidden" id="itemCat<%=lineItem%>" name="itemCat<%=lineItem%>" value="">
								<%	}%>
									<input type="hidden" id="matId<%=lineItem%>" name="matId<%=lineItem%>" value="<%=bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>">
									<input type="hidden" id="matDesc<%=lineItem%>" name="matDesc<%=lineItem%>" value="<%=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>">
									<input type="hidden" id="matGrp<%=lineItem%>" name="matGrp<%=lineItem%>" value="<%=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>">
									<input type="hidden" id="location<%=lineItem%>" name="location<%=lineItem%>" value="<%=bean.getMasterLocationTbl().getLocationId()%>">
								<%	if(bean.getMasterUomTblByQuantityUomId()!=null){%>
										<input type="hidden" id="unitOfMeas<%=lineItem%>" name="unitOfMeas<%=lineItem%>" value="<%=bean.getMasterUomTblByQuantityUomId().getUomId()%>">
								<%	}else{%>
										<input type="hidden" id="unitOfMeas<%=lineItem%>" name="unitOfMeas<%=lineItem%>" value="">
								<%	}%>	
								<%	if(bean.getMasterUomTblByPerUomId()!=null){%>
										<input type="hidden" id="perUomID<%=lineItem%>" name="perUomID<%=lineItem%>" id="perUomID<%=lineItem%>" value="<%=bean.getMasterUomTblByPerUomId().getUomId()%>">
								<%	}else{%>
										<input type="hidden" id="perUomID<%=lineItem%>" name="perUomID<%=lineItem%>" id="perUomID<%=lineItem%>" value="">
								<%	}%>
									<input type="hidden" id="quantityUomDesc<%=lineItem%>" name="quantityUomDesc<%=lineItem%>" value="<%=qUomDesc%>">
									<input type="hidden" id="prdesc<%=lineItem%>" name="prdesc<%=lineItem%>" value="<%=pUomDesc%>">
									<td><%=lineItem%></td>
									<td><input type="checkbox" checked name="line<%=lineItem%>" id="line<%=lineItem%>" /></td>
									<td><input type="button" value=".." name="Condition" id="Condition<%=bean.getLineItemNo() %>" onClick="conditionDisplay(<%=lineItem%>,<%=contractItemList.size()%>,document.getElementById('perUomID<%=lineItem%>').value);" /></td>
									<td><%=accassignDesc%></td>
									<td><%=itemDesc%></td>
									<td><%=bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%></td>
									<td><%=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()%></td>
									<td><input type="text" id="quantity<%=lineItem%>"  name="quantity<%=lineItem%>" value="<%=bean.getQuantity() %>"  maxlength="5" size="5"/></td>
									<td><input type="text" name="quantityUomDesc<%=lineItem%>" readonly id="quantityUomDesc<%=lineItem%>" size="6" value="<%=qUomDesc%>" /></td>
									<td><input type="text" name="price<%=lineItem%>" id="price<%=lineItem%>" value="<%=bean.getPrice() %>"  maxlength="5" size="5"/></td>
									<td><input type="text" name="per<%=lineItem%>" id="per<%=lineItem%>"  value="1" size="3" maxlength="4" onblur="perValue(<%=lineItem%>,'listItem')" /></td>
									<td><input type="text" name="perUomDesc<%=lineItem%>" readonly id="perUomDesc<%=lineItem%>" size="6" value="<%=pUomDesc%>" /></td>
									<td><%=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%></td>
									<td><%=bean.getMasterLocationTbl().getLocationDesc()%> </td>
									<td>
										<select name="store<%=lineItem%>" id="store<%=lineItem%>" class="input_field_mdropdown" onchange="getStoreCheck(document.getElementById('matId<%=lineItem%>').value, <%=lineItem%>, 'materialGrp<%=lineItem%>')" >
											<option  value="">Select...</option>		
									<% 		try{
												int locationId=0;
												if(bean.getMasterLocationTbl()!=null){
													locationId=bean.getMasterLocationTbl().getLocationId();
												}
												Hashtable ht= ut.getStroesByLocation(locationId);
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";int storeId=0;
												if(bean.getMasterStoreTbl()!=null){
													storeId=bean.getMasterStoreTbl().getStoreId();
												}
												for(int i6=0;i6<listOfIds.size();i6++){
													id = Integer.parseInt(listOfIds.get(i6).toString());
													desc = ht.get(id).toString();
													if(id==storeId){%>
														<option value="<%=id%>"  selected> <%=desc%></option>
										<%			}else{%>
														<option value="<%=id%>"  > <%=desc%></option>
										<% 			}
												}
											}catch(Exception ex){ex.printStackTrace();} %>	
										</select>
									</td>
								</tr>
						<%			}
								}
							}else{%>
								<tr><td colspan="12"> No Match found</td></tr>
						<%	} %>
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								<tr>
									<th class="tblFooters" align="right" colSpan="17">
										<input type="button" id="search" name="search"  value="Add" onclick="addDirectRow('pr')"/>
										<input type="submit" name="save" value="Save" onClick="return check('savewithPR');">
										<input type="submit" name="reset" id="reset" value="Reset" onclick="set1('reset')";/>
									</th>
								</tr>
							</tbody>
						</table>
				<%		}%>
					</span>
					<table id="directTable" width="100%" style="display:none" border="1">
						<tr class="hder">
							<th colspan=2>S.No</th>
							<th>Condition</th>
							<th>Account Assignment</th>
							<th>Item Category</th>
							<th>Material ID<span class="mandatory">*</span></th>
							<th>Material Desc</th>
							<th>Quantity<span class="mandatory">*</span></th>
							<th>Order Unit<span class="mandatory">*</span></th>
							<th>Price<span class="mandatory">*</span></th>
							<th>Per<span class="mandatory">*</span></th>
							<th>Order Unit<span class="mandatory">*</span></th>
							<th>Material Group<span class="mandatory">*</span></th>
							<th>Location<span class="mandatory">*</span></th>
							<th>Store<span class="mandatory">*</span></th>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="15">
								<input type="button" id="addDirectBt" name="addDirectBt"  value="Add" onclick="addDirectRow('direct')"/>
								<input type="submit" name="save" value="Save" onClick="return check('saveDirect');">
								<input type="submit" name="reset" id="reset" value="Reset" onclick="set1('reset')";/>
							</th>
						</tr>
					</table>
					<br />
					<br />
					<input type="hidden" name="dispatch" value="error"/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					<input type="hidden" name="tablelength" id="tablelength" />
					<span id="displayCondition1" >
					</span>
					<span id="displayCondition" >
				<%	int lineItem=0;
					if(contractItemList.size()>0 ){
						Iterator it = contractItemList.iterator();
						while(it.hasNext()){
							VendorContractItemTbl bean= (VendorContractItemTbl)it.next();
							lineItem++;	%>
						<table id="conditionTable<%=lineItem%>" border="1" width="50%" style="display:none">
							<tbody>
								<tr><th colspan="6" align="left"> Condition Table for Line Item&nbsp;<%=lineItem%> </th>
								</tr>
								<tr class="odd">
									<th>Quantity</th>
									<th>UOM</th>
									<th>Amount </th>
									<th>Unit</th>
									<th>Per</th>
									<th>UOM</th>
								</tr>
								<input type="hidden" name="condQtyUOM1<%=lineItem%>" id="condQtyUOM1<%=lineItem%>" value="" />
								<tr>
									<td><input type="text" name="conditionQuantity1<%=lineItem%>" id="conditionQuantity1<%=lineItem%>" size="5" maxlength="5" class="input_field_small validate[optional,custom[onlyNumbers]]" > </td>
									<td><input type="text" name="condQtyUOMDesc<%=lineItem%>" size="6" readonly id="condQtyUOMDesc<%=lineItem%>"  /></td>
									<td><input type="text" name="conditionAmount1<%=lineItem%>" id="conditionAmount1<%=lineItem%>" size="8" maxlength="8" class="input_field_small validate[optional,custom[amount]]"></td>
									<td><input type="text" name="conditionUnit1<%=lineItem%>" id="conditionUnit1<%=lineItem%>" size="5" readonly value="INR"></td>
									<td><input type="text"  name="conditionPer1<%=lineItem%>" id="conditionPer1<%=lineItem%>" size="3" maxlength="3" value="1" onblur="perValue(<%=lineItem%>,'condition')"></td>
									<td id="pUom<%=lineItem%>">
										<select name="condPerUOM1<%=lineItem%>" id="condPerUOM1<%=lineItem%>" onchange="changePerUOM(<%=lineItem%>)">
											<option value="">Select...</option>
										<%	try{
											Hashtable ht= ut.getUOMList();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											int id=0; String desc="";int uomId=0;
											if(bean.getMasterUomTblByPerUomId()!=null){
												uomId=bean.getMasterUomTblByPerUomId().getUomId();
											}
											for(int i3=0;i3<listOfIds.size();i3++){
												id = Integer.parseInt(listOfIds.get(i3).toString());
												desc = ht.get(id).toString();
											if(id==uomId){%>
												<option value="<%=id%>"  selected> <%=desc%></option>
									<%		}}}catch(Exception ex){ex.printStackTrace();} %>
										</select>
									</td>
								</tr>
								<th colspan="6" align="right"> <input type="button"  value="Add" onclick="addConditionTable(<%=lineItem%>)" /></th>
								<input type="hidden" name="conditionTblLength<%=lineItem%>" id="conditionTblLength<%=lineItem%>" value="1"/>
							</tbody>
						</table> 
				<%		}
					}%>
					</span>
				</form>
			</div>	
		</div>	
	</body>
</html>