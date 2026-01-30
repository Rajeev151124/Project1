<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PurchaseRequistionItemTbl" %>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.DecimalFormat" %>

<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%  SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
DecimalFormat decimalFrt = new DecimalFormat("#0.00");
    Date d = new Date();
	Integer usernamee2			=	0;	
	 Utility util = Utility.getInstance();
	String currDate=sdf.format(d);%>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script language="javascript" type="text/javascript">
			function test1(visibl) {
				if(visibl=="hide") {
					/*var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '34px,*'); */
					setElementVisibility(document.getElementById('main'),false,false);	
					setElementVisibility(document.getElementById('sub'),true,true);	
					$("#content_left_panel").css("width","3.5%");   
					$("#content").css("width","97.2%"); 
				}else if(visibl=="show") {
				/*	var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '178px,*'); */
					setElementVisibility(document.getElementById('sub'),false,false);	
					setElementVisibility(document.getElementById('main'),true,true);
					$("#content_left_panel").css("width","15%");
					$("#content").css("width","initial"); 
				}
			}
		$(function() {				
			$('#deliverydate1').datepicker({				  
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
			});
		});
			function viewHistory() {
				var value=document.getElementById('prno').value;
				targetWin = window.open('changeHistory.jsp?name=Purchase Requisition ID&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function checkDate(fieldName) {
				var fdate = fieldName.value;
				if(fdate!=""){
					var cDate = new Date();
					var ffDate = new Date();
					var dateArr = fdate.split("/");
					ffDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
					if(ffDate.getTime() < cDate.getTime()){
						alert("Date should not be a past date");
						fieldName.value="";
						fieldName.focus();
					}
				}
			}
			
			function txtToolTip(txtname,ccount) {
				var txtTool=document.getElementById(txtname); 
				if(txtTool.value.length>ccount) {
					txtTool.title=txtTool.value;
				}
			}
			
			function MaterialIdReadOnly(value,fieldName) {
				if(value == "") {
					document.getElementById(fieldName).readOnly = false;
				} else {
					document.getElementById(fieldName).readOnly = true;
				}
			}
			function resetTable() {
				
				document.getElementById('prno').value='';
				document.getElementById('reqName').value='';
				document.getElementById('matdesc1').value='';
				document.getElementById('matid1').value='';
				document.getElementById('quantity1').value='';
				document.getElementById('pack1').value='';
				document.getElementById('totQty1').value='';
				document.getElementById('price1').value='';
				document.getElementById('totvalue1').value='';
				document.getElementById('uom1').value='';
				document.getElementById('deliverydate1').value='';
				document.getElementById('matgrpid1').value='';
				document.getElementById('buygrp1').value='';
				document.getElementById('loc1').value='';
				document.getElementById('store1').value='';
				document.getElementById('stock1').value='';
				document.getElementById('matMrp1').value='';
				document.getElementById('soldQty1').value='';
				document.getElementById('rcApprovedPrice1').value='';
				document.getElementById('previousVendor1').value='';
				document.getElementById('purchasingUnit1').value='';
				
				var table = document.getElementById("mainTable");
				var rows = table.getElementsByTagName("tr");
				/*for (var i = 2; i < rows.length; i++) { 
					var cells = rows[i].getElementsByTagName("td");
					for (var j = 0; j < cells.length; j++) {
						cells[j].innerHTML = ''; 
					}
				}*/
				for (var i = rows.length - 1; i >= 2; i--) {
					table.deleteRow(i); // Delete each new row
				}
			}
			var rowValue=0;
			var deletedValue=0;
			function addRowToPTable() {
				var mlastRow=document.getElementById('mainTable').rows.length;
			/* 	var aRow1 = document.getElementById('txtRow1'+mlastRow);
				var aRow2 = document.getElementById('account'+mlastRow);
				var aRow3 = document.getElementById('item'+mlastRow);
				var aRow4 = document.getElementById('matid'+mlastRow);
				var aRow4 = document.getElementById('matbutton'+mlastRow);
				var aRow5 = document.getElementById('matdesc'+mlastRow);
				var aRow6 = document.getElementById('quantity'+mlastRow);
				var aRow7 = document.getElementById('price'+mlastRow);
				var aRow8 = document.getElementById('uom'+mlastRow);
				var aRow9 = document.getElementById('totvalue'+mlastRow);
				var aRow10 = document.getElementById('deliverydate'+mlastRow);
				var aRow11 = document.getElementById('matgrpid'+mlastRow);
				var aRow12 = document.getElementById('buygrp'+mlastRow);
				var aRow13 = document.getElementById('loc'+mlastRow);
				var aRow14 = document.getElementById('store'+mlastRow);
				var aRow15 = document.getElementById('mrp'+mlastRow);   */
			 //	if(aRow1.value !='') {
				  // set the textbox as readonly ...
					var tbl = document.getElementById('mainTable');
					var lastRow = tbl.rows.length;
					var iteration =0;
					var lenghtVal =0;
					lenghtVal =  document.getElementById('tablelength').value;
					//alert(lenghtVal);
					iteration = parseInt(lenghtVal)+1;
				  // if there's no header row in the table, then iteration = lastRow + 1
					//  var iteration = lastRow;
					var row = tbl.insertRow(lastRow);
					// create a new cell  --0 or Index
					// var cell0 = row.insertCell(0);
					// var textNode = document.createTextNode(iteration);
					// cell0.appendChild(textNode);
					var cell1 = row.insertCell(0);
					var el1 = document.createElement('input');
					el1.type = 'Checkbox';
					el1.checked='true';
					el1.name = 'txtRow' + iteration;
					el1.id = 'txtRow' + iteration;
					el1.disabled=true;
					//el1.value=iteration;
				//	el1.size = 11;
					cell1.appendChild(el1);
					el1.checked=true;
					el1.onclick=function(){
									if(el1.checked==true){
										deletedValue = el1.value;
										rowValue = this.parentNode.parentNode.rowIndex;    
										document.getElementById("remove").disabled = false; 
									} else {
										rowValue =0;
									}
								};
					/* var el2 = document.createElement('input') ;
					el2.name = 'account' + iteration;
					el2.id = 'account' + iteration;
					el2.type="hidden";
					cell1.appendChild(el2);
					
					var el3 = document.createElement('input') ;
					el3.name = 'item' + iteration;
					el3.id = 'item' + iteration;
					el3.type="hidden";
					cell1.appendChild(el3); */
					
					// create a new cell  --2
					//var cell2 = row.insertCell(1);
					var el2 = document.createElement('select') ;
					el2.name = 'account' + iteration;
					el2.id = 'account' + iteration;
					el2.style="display:none";
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el2.options.add(objOption);
					el2.onchange = function(){getItemCategories(this.value,'item'+iteration)};				
		<% 			try{
						Hashtable ht		= 	util.getAccountAssgmntCatgList();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int	 deptId 		= 	0;
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString(); %>
								var objOption1 = document.createElement('option') ;  
								objOption1.text="<%=desc%>"; 
								objOption1.value="<%=id%>";
								el2.options.add(objOption1)
		<% 					}
						} 
					}catch(Exception ex){ex.printStackTrace();} %> 
					//cell2.appendChild(el2); 
					cell1.appendChild(el2);					
					// create a new cell  --3
					//var cell3 = row.insertCell(2);
					var el3 = document.createElement('select') ;
					el3.name = 'item' + iteration;
					el3.id = 'item' + iteration;
					el3.style="display:none";
					var objOption2 = document.createElement('option') ;  
					objOption2.text="Select"; 
					objOption2.value="";
					el3.className="input_field_mdropdown";
					el3.options.add(objOption2) 
					el3.onchange = function(){getAssignmentCategories(this.value,'account'+iteration) };
		<% 			try{
						Hashtable ht		= 	util.getItemCatgList();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int	 deptId 		= 	0;
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString(); %>
								var objOption3 = document.createElement('option') ;  
								objOption3.text="<%=desc%>"; 
								objOption3.value="<%=id%>";
								el3.options.add(objOption3)
		<% 					}
						}
					}catch(Exception ex){ex.printStackTrace();} %>
					//cell3.appendChild(el3); 
					cell1.appendChild(el3); 
					// create a new cell   --4
					var cell4 = row.insertCell(1);
					var el4 = document.createElement('input');
					el4.type = 'text';
					el4.name = 'matid' + iteration;
					el4.id = 'matid' + iteration;
					el4.size = 21;
					el4.maxLength = 20;
					el4.readOnly=true;
					el4.onblur = function (){ getMaterialDesc(el4.value,'matdesc' + iteration,'uom' + iteration,'matgrpid' + iteration, 'price' + iteration,'loc'+ iteration);getBuyingGroupAndLocation(el4.value,'matdesc' + iteration,iteration)};
					cell4.appendChild(el4); 
					var cell4 = row.insertCell(2);
					var el41 = document.createElement('input');
					el41.type = 'button';
					el41.name	= 'matbutton'+iteration;
					el41.id = 'matbutton'+iteration;
					//el41.setAttribute();
					el41.value= '....'
					el41.onclick= function (){MM_openBrWindow('materialSFS.jsp?lno='+iteration+'','123','width=800,height=700')};
					cell4.appendChild(el41); 
					// el4.type='button';
					// el4.name='MaterialSearch';
					// el4.id='MaterialSearch';
					// el4.onclick= function (){MM_openBrWindow('materialGlobalSearch.jsp','123','width=800,height=700')};
					//cell4.appendChild(el4);
					// create a new cell   --5
					var cell5 = row.insertCell(3);
					var el51 = document.createElement('input');
					el51.type = 'text';
					el51.name = 'matdesc' + iteration;
					el51.id = 'matdesc' + iteration;
					el51.readOnly=true;
					el51.size = 11;
					el51.maxLength = 40;
					el51.onmouseover=function (){ txtToolTip('matdesc'+iteration,10)};
					cell5.appendChild(el51);
					// create a new cell   --6
					var cell6 = row.insertCell(4);
					var el6 = document.createElement('input');
					el6.type = 'text';
					el6.name = 'quantity' + iteration;
					el6.id = 'quantity' + iteration;
					
					el6.class='input_field_small validate[required,custom[integer]]';
					
					el6.onblur=function (){getTotQty(iteration)};
					cell6.appendChild(el6);
					
					var cell92 = row.insertCell(5);
				    var el92= document.createElement('input');
				    el92.type = 'text';
				    el92.name = 'pack' + iteration;
				    el92.id = 'pack' + iteration;
				    el92.className='input_field_small validate[custom[integer]]';
				    
				    el92.onblur=function (){getTotQty(iteration)};
				    cell92.appendChild(el92);
				var cell93 = row.insertCell(6);
				    var el93 = document.createElement('input');
				    el93.type = 'text';
				    el93.name = 'totQty' + iteration;
				    el93.id = 'totQty' + iteration;
				    el93.className='input_field_small';
				    el93.readOnly="true";
				    cell93.appendChild(el93);
				
					// create a new cell   --7
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('input');
					el7.type = 'text';
					el7.name = 'price' + iteration;
					el7.id = 'price' + iteration;
					el7.size = 11;
					el7.class = "textFiled";
					el7.maxLength = 10;
					el7.onblur=function (){getTotQty(iteration)};
					// el7.onkeypress=function (){return caltotvalue(iteration)};
					el7.readOnly="true";
					cell7.appendChild(el7);
					
					
					// create a new cell  --8
					var cell9 = row.insertCell(8);
					var el9 = document.createElement('input');
					el9.type = 'text';
					el9.name = 'totvalue' + iteration;
					el9.id = 'totvalue' + iteration;
					el9.size = 11;
					//el9.maxLength = 10;
					el9.readOnly = true;
					// el9.onkeypress=function (){return validateIntegerFields(event)};
					cell9.appendChild(el9);
					// create a new cell   --9
					var cell8 = row.insertCell(9);
					var el8 = document.createElement('select') ;
					el8.name = 'uom' + iteration;
					el8.id = 'uom' + iteration;
					var objOption4 = document.createElement('option') ;  
					objOption4.text="Select"; 
					objOption4.value="";
					el8.className="input_field_mdropdown";
					el8.options.add(objOption4) 
 <% 				try{
						Hashtable ht		= 	util.getUOMList();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int	 deptId 		= 	0;
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();	 %>
								var objOption5 = document.createElement('option') ;  
								objOption5.text="<%=desc%>"; 
								objOption5.value="<%=id%>";
								el8.options.add(objOption5)
	<% 		 				}
						} 
					}catch(Exception ex){ex.printStackTrace();} %>
					cell8.appendChild(el8);
					var currMonth =parseInt(new Date().getMonth())+1;
					var currYear = new Date().getFullYear();
					var currDay = new Date().getDate(); 
					if(currDay<10){
						currDay='0'+currDay;
					}
					if(currMonth<10){
						currMonth='0'+currMonth;
					}					
					// create a new cell   --10
					var cell10 = row.insertCell(10);
					var el10 = document.createElement('input');
					
					el10.value = currDay+"/"+currMonth+"/"+currYear;
					el10.type = 'text';
					el10.size = 10;
					el10.name = 'deliverydate' + iteration;
					el10.id = 'deliverydate' + iteration;
					el10.className ="input_field_small validate[optional,custom[custdate],future[now]] text-input datepicker";
					cell10.appendChild(el10);
					// create a new cell  --11
					var cell11 = row.insertCell(11);
					var el11 = document.createElement('select') ;
					el11.name = 'matgrpid' + iteration;
					el11.id = 'matgrpid' + iteration;
					var objOption6 = document.createElement('option') ;  
					objOption6.text="Select"; 
					objOption6.value="";
					el11.options.add(objOption6) 
     <%  			try{
						Hashtable ht		= 	util.getMaterialGroups();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int	 deptId 		= 	0;
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();  %>
								var objOption7 = document.createElement('option') ;  
								objOption7.text="<%=desc%>"; 
								objOption7.value="<%=id%>";
								el11.options.add(objOption7)
	<% 						 }
						} 
					}catch(Exception ex){ex.printStackTrace();} %>
					cell11.appendChild(el11);
					
					
					
					/* var el12 = document.createElement('input') ;
					el12.name = 'buygrp' + iteration;
					el12.id = 'buygrp' + iteration;
					el12.type="hidden";
					cell11.appendChild(el12);
					
					var el13 = document.createElement('input') ;
					el13.name = 'loc' + iteration;
					el13.id = 'loc' + iteration;
					el13.type="hidden";
					cell11.appendChild(el13);
				*/					
					// create a new cell  --12
					// var cell12 = row.insertCell(10);
					var el12 = document.createElement('select') ;
					el12.name = 'buygrp' + iteration;
					el12.id = 'buygrp' + iteration;
					el12.style="display:none";
					var objOption8 = document.createElement('option') ;  
					objOption8.text="Select"; 
					objOption8.value="";
					el12.options.add(objOption8) 
    <%  			try{
						Hashtable ht		= 	util.getBuyingGroupList();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int	 deptId 		= 	0;
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();					  %> 
								var objOption9 = document.createElement('option') ;  
								objOption9.text="<%=desc%>"; 
								objOption9.value="<%=id%>";
								el12.options.add(objOption9)
			<% 			 	}
						}
					} catch(Exception ex){ex.printStackTrace();} %>
					//cell12.appendChild(el12);
					cell11.appendChild(el12);
					// create a new cell  --13
					//var cell13 = row.insertCell(13);
					var el13 = document.createElement('select') ;
					el13.name = 'loc' + iteration;
					el13.id = 'loc' + iteration;
					el13.style="display:none";
					var objOption10 = document.createElement('option') ;  
					objOption10.text="Select"; 
					objOption10.value="";
					el13.options.add(objOption10) 
					el13.onchange = function (){ getStores(el13.value,el14.name) };
  <%  				try{
						Hashtable ht		= 	util.getLocationList();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int	 deptId 		= 	0;
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString(); %> 
								var objOption11 = document.createElement('option') ;  
								objOption11.text="<%=desc%>"; 
								objOption11.value="<%=id%>";
								el13.options.add(objOption11)
	<% 						}
						}
					}catch(Exception ex){ex.printStackTrace();} %>
					//cell13.appendChild(el13);
					cell11.appendChild(el13);
					// create a new cell  --14
					var cell14 = row.insertCell(12);
					var el14 = document.createElement('select') ;
					el14.name = 'store' + iteration;
					el14.id = 'store' + iteration;
					var objOption12 = document.createElement('option') ;  
					objOption12.text="Select"; 
					objOption12.value="";
					el14.options.add(objOption12) 
					el14.onchange = function(){checkMaterialRecord1(iteration,this.value,'loc'+iteration,'matid'+iteration,'store'+iteration)};
   <%  				try{
						Hashtable ht		= 	util.getStoresList();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int	 deptId 		= 	0;
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();	  %> 
								var objOption13 = document.createElement('option') ;  
								objOption13.text="<%=desc%>"; 
								objOption13.value="<%=id%>";
								el14.options.add(objOption13)
 <% 						}
						}
					}catch(Exception ex){ex.printStackTrace();} %>
					cell14.appendChild(el14);
					// create a new cell  --14
					
					var cell16 = row.insertCell(13);
					var el16 = document.createElement('input');
					el16.type = 'text';
					el16.name = 'stock' + iteration;
					el16.id = 'stock' + iteration;
					el16.class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]";
					el16.readOnly="true";
					//el6.onblur=function (){caltotvalue(iteration)};
					cell16.appendChild(el16);
					
					var cell17 = row.insertCell(14);
					var el17 = document.createElement('input');
					el17.type = 'text';
					el17.name = 'matMrp' + iteration;
					el17.id = 'matMrp' + iteration;
				//	el17.class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]";
					el17.readOnly="true";
					//el6.onblur=function (){caltotvalue(iteration)};
					cell17.appendChild(el17);
					
					
					var cell17a = row.insertCell(15);
					var el17a = document.createElement('input');
					el17a.type = 'text';
					el17a.name = 'soldQty' + iteration;
					el17a.id = 'soldQty' + iteration;
					el17a.readOnly="true";
					cell17a.appendChild(el17a);
					
					var cell17b = row.insertCell(16);
					var el17b = document.createElement('input');
					el17b.type = 'text';
					el17b.name = 'rcApprovedPrice' + iteration;
					el17b.id = 'rcApprovedPrice' + iteration;
					el17b.readOnly="true";
					cell17b.appendChild(el17b);
					
					
					var cell18 = row.insertCell(17);
					var el18 = document.createElement('input');
					el18.type = 'text';
					el18.name = 'previousVendor' + iteration;
					el18.id = 'previousVendor' + iteration;
				//	el18.class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]";
					el18.readOnly="true";
					//el6.onblur=function (){caltotvalue(iteration)};
					cell18.appendChild(el18);
					 
					var cell20 = row.insertCell(18);
					var el20 = document.createElement('select') ;
					el20.name = 'purchasingUnit' + iteration;
					el20.id = 'purchasingUnit' + iteration;
					var objOption20 = document.createElement('option') ;  
					objOption20.text="Select"; 
					objOption20.value="";
					el20.options.add(objOption20) 
					el20.onchange = function(){checkPurchaseUnitAssignment(this.value,'loc'+iteration,'matid'+iteration,'purchasingUnit'+iteration)};
		<%  		try{
						Hashtable ht		= 	util.getPurchaseUnitList();
						ArrayList listOfIds =	(ArrayList) ht.get("Ids");
						Integer id			=	0;
						String desc			=	"";
						int	 deptId 		= 	0;
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();		  %> 
								var objOption21 = document.createElement('option') ;  
								objOption21.text="<%=desc%>"; 
								objOption21.value="<%=id%>";
								el20.options.add(objOption21)
		<% 			 		}
						}
					}catch(Exception ex){ex.printStackTrace();} %>
					cell20.appendChild(el20);
					
					document.PurchaseRequisitionForm.tablelength.value=iteration;  
				
				dynCalendar(iteration);
			}
			function getTotQty(line) {//alert("======"+line);
				var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
				var integer =  /^[0-9\ ]+$/;
				
				
				if(document.getElementById('pack'+line).value!=""){//alert("===1===");
					if(document.getElementById('pack'+line).value.match(integer)){ //alert("==2====");
						var quantity = document.getElementById('quantity'+line).value;		
						var rcValue = document.getElementById('price'+line).value;			
						if(quantity != "") {
							var n = parseFloat(quantity) * document.getElementById('pack'+line).value;
							document.getElementById('totQty'+line).value=n.toFixed(0);
							var m = 0;
							//alert('rcValue'+rcValue);
							if(rcValue!='null' && rcValue!='' && parseFloat(rcValue)>0){
								m = parseFloat(rcValue) * document.getElementById('totQty'+line).value;
							}else{
								rcValue=1;
								document.getElementById('price'+line).value=1;
								//alert('Rc Approved Price'+document.getElementById('rcApprovedPrice'+line).value);
								if(document.getElementById('rcApprovedPrice'+line).value!="null" && document.getElementById('rcApprovedPrice'+line).value!="" && parseFloat(document.getElementById('rcApprovedPrice'+line).value)>0){
									m = parseFloat(rcValue) * parseFloat(document.getElementById('rcApprovedPrice'+line).value) * document.getElementById('totQty'+line).value;
								}else{
									m = parseFloat(rcValue) *  document.getElementById('totQty'+line).value;
								}
							}
							
							document.getElementById('totvalue'+line).value=m.toFixed(2);
						}
					}else{   
						alert('Wrong Format')  
						return false; 
					}
				}
			checkMaterialRecord1(line,document.getElementById('store'+line).value,'loc'+line,'matid'+line,'store'+line);
			}

			var deleteValue =0 ;
			function onClickCheck(value1,value2,value3)	{
				if(value1==true){
					rowValue =  value2;
					deleteValue = value3;
					document.getElementById("remove").disabled = false; 
				}else{
					rowValue =0;
				}
			}
			
			function deleteRow() {
				var tbl=document.getElementById('mainTable');
				var mlastRow=document.getElementById('mainTable').rows.length-1;
				if(rowValue!=0){
					if(mlastRow >=2)  {
						var r=confirm("Are you sure!To delete the row");
						if(r==true ) {
							tbl.deleteRow(rowValue);
							if(parseInt(mlastRow) == rowValue){
								var count = parseInt(document.getElementById("tablelength").value);
								count =parseInt(count) - 1;
								document.getElementById("tablelength").value = count;
							}else{ 
								if(deleteValue==0){  
									var items = document.getElementById("deleteLineItems").value ;
									if(items==""){
										items = deletedValue;
									}else{
										items = items+"/"+deletedValue;
									}
									document.getElementById("deleteLineItems").value = items;
								} 
							}
							if(deleteValue!=0){  
								var displayLength = parseInt(document.getElementById("length").value);
								if(displayLength >=deleteValue){
									var val = document.getElementById("displayDelete").value; 
									if(val==""){
										val = deleteValue;
									}else{
										val = val +"/"+deleteValue;
									}
									document.getElementById("displayDelete").value = val;
								}
								deleteValue = 0;
							}
							rowValue =0;
							
							document.getElementById("remove").disabled = true; 
						}
					}
				} else 
					alert("please select a row");
			}
	
			function CmdDel_onclick() {
				var a = document.getElementsByName("trContents.length");
				var len=a.length;
				var i;
				var val=0;
				for(i=0;i<a.length;i++)  {  
					if(a[i].checked) {
						val=val+1;
						if(len==1) {
							tbl.deleteRow(val);
						} else {
							tbl.deleteRow(i+1);
							i=i-1;
							val=val-1;
						}
					}
				}
			}
			
			function displaySuccessMessage(msg) {
				if(msg!=""){
					alert(msg);
				}
			}
			
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.PurchaseRequisitionForm.dispatch.value=target;
			}
			
			function setDispatchSave(target, val){
					if(validate2(val)){
					//document.PurchaseRequisitionForm.dispatch.value=target;
					return true;
				}else{
					return false;
				}
			}
			
			function calctotvalue() {//alert("========calctotvalue========");
				var mlastRow=document.getElementById('mainTable').rows.length-1;
				// find the textbox values in the last row
				var aRow1 = document.getElementById('totQty'+mlastRow).value;
				var aRow2 = document.getElementById('price'+mlastRow).value;
				var aRow3 =document.getElementById('totvalue'+mlastRow).value;
				if(aRow1 !="" && aRow2!="") {
					//calculating the total value  value
					var totValue=(aRow1*aRow2);
					//assigning the percetage and final amount to textboxs in the table..
					document.getElementById('totvalue'+mlastRow).value=parseFloat(totValue).toFixed(2);
					//document.getElementById('txtNetAmount'+mlastRow).value=(aRow1-aRow3);
				}
			}
			
			function setLength(val) {
				var len= document.getElementById('length').value;
				if(len!=''){
					document.PurchaseRequisitionForm.tablelength.value=len;
				}else{
					document.PurchaseRequisitionForm.tablelength.value=val;  
				}
			}
			
			function setLength1(val){
				document.PurchaseRequisitionForm.length.value=val;  
			}
			
			function validatePurchaseFields(val1) {
				for(k=1;k<=val1;k++){
				var matid=document.getElementById('matid'+k).value;
				var matdesc=document.getElementById('matdesc'+k).value;
				var qty = document.getElementById('quantity'+k).value;
				var pack = document.getElementById('pack'+k).value;
				var price = document.getElementById('price'+k).value;
				var date= document.getElementById('deliverydate'+k).value;
				var store= document.getElementById('store'+k).value;
				if(matid=="" && matdesc==""){
					alert("Material id or desc is required");
					document.getElementById('matid'+k).focus();
					return false;
				}
				if(qty=="") {
					alert("Quantity is required");
					document.getElementById('quantity'+k).focus();
					return false;
				}else if(qty=="0"){
					alert("Quantity should not be Zero.");
					document.getElementById('quantity'+k).focus();
					return false;
				}if(pack=="") {
					alert("Pack is required");
					document.getElementById('pack'+k).focus();
					return false;
				} else if(pack=="0"){
					alert("Pack should not be Zero.");
					document.getElementById('pack'+k).focus();
					return false;
				} if(price<=0.00){
					alert("RC value should not be Zero.");
					document.getElementById('price'+k).focus();
					return false;
				} if(date==""){
					alert("Date is required");
					document.getElementById('deliverydate'+k).focus();
					return false;
				}  if(store==""){
					alert("Store is required");
					document.getElementById('store'+k).focus();
					return false;
				}
				}
			
				var formStatus 		= 	$('#PurchaseRequisitionForm').validationEngine('validate');
				if(formStatus) {
					return true;
				} else {
					return false;
				}
			}
			
			function validateUpdateFields(val1) {
				var v=val1;
				//lineItemsList  displayDelete
				//deleteLineItems
				// length
				var LineItemsValues = document.getElementById("lineItemsList").value;
				if(LineItemsValues!=""){
					var ListofItems = new Array(20);
					ListofItems = LineItemsValues.split("/");
					var k=0;
					while(k < ListofItems.length){
						var flag = 0;
						var LineItemsValues1 = document.getElementById("displayDelete").value;
						if(LineItemsValues1!=""){
							var ListofItems1 = new Array(20);
							ListofItems1 = LineItemsValues1.split("/");
							var k1=0;
							while(k1 < ListofItems1.length){
								if(ListofItems1[k1]==ListofItems[k])
									flag = 1;
									k1 = k1 + 1;
								}
							} 
							if(flag==0){
								var j = parseInt(ListofItems[k]);
								var account1=document.getElementById('account'+j).value;
								var matid1=document.getElementById('matid'+j).value;
								var matdesc1=document.getElementById('matdesc'+j).value;
								var qty1 = document.getElementById('quantity'+j).value;
								var price1 = document.getElementById('price'+j).value;
								var uom1 = document.getElementById('uom'+j).value;
								var matgrpid1 = document.getElementById('matgrpid'+j).value;
								var date1= document.getElementById('deliverydate'+j).value;
								var buygrp1= document.getElementById('buygrp'+j).value;
								var loc1= document.getElementById('loc'+j).value;
								var store1= document.getElementById('store'+j).value;
								if(matid1=="" && matdesc1==""){
									alert("Material id or desc is required");
									document.getElementById('matid'+j).focus();
									return false;
								}
							/* 	if(matid1=="" && matdesc1!="" && account1==""){
									alert("Account Assignment is Required");
									document.getElementById('account'+j).focus();
									return false;
							  	} */
								if(qty1==""){
									alert("Quantity is required");
									document.getElementById('quantity'+j).focus();
									return false;
								}  if(price1==""){
									alert("Price is required");
									document.getElementById('price'+j).focus();
									return false;
								} if(uom1==""){
									alert("UOM is required");
									document.getElementById('uom'+j).focus();
									return false;
								} if(date1==""){
									alert("Date is required");
									document.getElementById('deliverydate'+j).value
									return false;
								} if(matgrpid1==""){
									alert("Material Group is required");
									document.getElementById('matgrpid'+j).value
									return false;
								}  if(loc1==""){
									alert("Location is required");
									document.getElementById('loc'+j).focus();
									return false;
								} if(store1==""){
									alert("Store is required");
									document.getElementById('store'+j).focus();
									return false;
								}
							}
						k= k + 1;
					} 
				}  
				var i= parseInt(val1);
				var j = parseInt(document.getElementById("length").value);
				while(j<=i){
					var flag=0;
					var LineItemsValues = document.getElementById("deleteLineItems").value;
					if(LineItemsValues!=""){
						var deletedItems = new Array(20);
						deletedItems = LineItemsValues.split("/");
						var k=0;
						while(k < deletedItems.length){
							if(j==deletedItems[k])
								flag = 1;
							k= k + 1;
						} 
					}  
					if(flag==0){
						var account1 = document.getElementById('account'+j).value;
						var matid1=document.getElementById('matid'+j).value;
						var matdesc1=document.getElementById('matdesc'+j).value;
						var qty1 = document.getElementById('quantity'+j).value;
						var price1 = document.getElementById('price'+j).value;
						var uom1 = document.getElementById('uom'+j).value;
						var matgrpid1 = document.getElementById('matgrpid'+j).value;
						var date1= document.getElementById('deliverydate'+j).value;
						var buygrp1= document.getElementById('buygrp'+j).value;
						var loc1= document.getElementById('loc'+j).value;
						var store1= document.getElementById('store'+j).value;
						if(matid1=="" && matdesc1==""){
							alert("Material ID or Desc is required");
							document.getElementById('matid'+j).focus();
							return false;
						}
			/*			if(matid1=="" && matdesc1!="" && account1==""){
							alert("Account Assignment is Required");
							document.getElementById('account'+j).focus();
							return false;
						} */
						if(qty1==""){
							alert("Quantity is required");
							document.getElementById('quantity'+j).focus();
							return false;
						} if(price1==""){
							alert("Price is required");
							document.getElementById('price'+j).focus();
							return false;
						} if(uom1==""){
							alert("UOM is required");
							document.getElementById('uom'+j).value
							return false;
						} if(date1==""){
							alert("Date is required");
							document.getElementById('deliverydate'+j).value
							return false;
						} if(matgrpid1==""){
							alert("Material Group is required");
							document.getElementById('matgrpid'+j).value
							return false;
						}  if(loc1==""){
							alert("Location is required");
							document.getElementById('loc'+j).focus();
							return false;
						} if(store1==""){
							alert("Store is required");
							document.getElementById('store'+j).focus();
							return false;
						}
					}
					j = j+1;
				}  
				return true;
			}

			function RemoveLastRow() {
				var tbl=document.getElementById('mainTable');
				var mlastRow=document.getElementById('mainTable').rows.length-1;
				var i;
				//var r=confirm("Are you sure!To delete selected row");
				if(mlastRow >=2) {
					var r=confirm("Are you sure!To delete last row");
					if(r==true ) {
						tbl.deleteRow(mlastRow);
					} else 
						return false ;
				}    
			}	
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}

			function getMaterialIdFromMaterialSFS(myValue, myVal,myval4) {
				var mlastRow=document.getElementById('mainTable').rows.length-1;
				for(var i=1;i<=mlastRow;i++) {
					if(document.getElementById('matid'+i).value==myValue){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Purchaser Requisition', 
							message:  'Material already exists', 
							timeout:   2000 
						});
						return false;
					}
				}
				//alert("Okay");
				if(myVal!="0"){
					document.getElementById('matid'+myVal).value=myValue;
					document.getElementById('matid'+myVal).focus();
					document.getElementById('quantity'+myVal).value='';
					document.getElementById('pack'+myVal).value='';
					document.getElementById('totQty'+myVal).value='';
					document.getElementById('price'+myVal).value=0.0;
					document.getElementById('totvalue'+myVal).value='';
					document.getElementById('stock'+myVal).value='';
					document.getElementById('matMrp'+myVal).value=0.0;
					document.getElementById('soldQty'+myVal).value=0;
					document.getElementById('rcApprovedPrice'+myVal).value=0.0;
				}else{
					myVal=1;
					document.getElementById('matid1').value=myValue;
					document.getElementById('matid1').focus();
					document.getElementById('quantity'+myVal).value='';
					document.getElementById('pack'+myVal).value='';
					document.getElementById('totQty'+myVal).value='';
					document.getElementById('price'+myVal).value=0.0;
					document.getElementById('totvalue'+myVal).value='';
					document.getElementById('stock'+myVal).value='';
					document.getElementById('matMrp'+myVal).value=0.0;
					document.getElementById('soldQty'+myVal).value=0;
					document.getElementById('rcApprovedPrice'+myVal).value=0.0;
				}
			}
			
			function MM_openBrWindow2(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			function GetValueFromChild21(myValue,ln){
				document.getElementById('prno').value = myValue;
				document.getElementById('prno').focus();
			}
			
			function setDispatch(target){
				//if(validate()){
					document.PurchaseRequisitionForm.dispatch.value=target;
				//}else{
					//return false;
				//}
			}
			
			function getAssignmentCategories(value, fieldName) {
				if(value==1001){
					document.getElementById(fieldName).options[0].selected = true;
					document.getElementById(fieldName).disabled = true;
				}else{
					document.getElementById(fieldName).disabled = false;
				}
				if(value==1002)
					document.getElementById(fieldName).options[1].selected = true;
			}
			
			function getItemCategories(value, fieldName) {
				if(value==1002){
					document.getElementById(fieldName).options[0].selected = true;
					//document.getElementById(fieldName).disabled = true;
				}else
					
					document.getElementById(fieldName).disabled = false;
			}
			
			function checkMaterialRecord1(i,value,loc,matid,store) {
				loc = document.getElementById(loc).value;
				matid = document.getElementById(matid).value;
				// store = document.getElementById(store).value;
				var totQty= document.getElementById('totQty'+i).value;
				var rcVal=document.getElementById('price'+i).value;
				if(matid!="")
					checkMaterialRecordPR(i,value,loc,matid,store,totQty,rcVal);
			}
			
			function checkPurchaseUnitAssignment(value,loc,matid,purchasingUnit) {
				loc = document.getElementById(loc).value;
				matid = document.getElementById(matid).value;
				// store = document.getElementById(store).value;
				if(matid!="")
					purchaseUnitAssignment(value,loc,matid,purchasingUnit);
			}
			
			function validate(){
				var prno=document.getElementById('prno').value;
				if(prno==""){
					alert("Enter PR Number");
					document.getElementById('prno').focus();
					return false;
				}
				return true;
			}
			
			var wind=""; 
			function printFile(printPRId){
				// patientReport is process related Name this name should be same as given in controller print method also
				wind = window.open("Prints/"+printPRId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			$(document).ready(function() {
				
				
				<%
	      	
		HttpSession userses		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
		
		if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
			usernamee2 			=	userr.getMasterStoreTbl().getStoreId(); 
		}
		%>
			//alert('<%=usernamee2%>');	
				//dynCalendar(iteration);
				// binds form submission and fields to the validation engine
				$("#PurchaseRequisitionForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("printPRId")!=null){
					String id = request.getAttribute("printPRId").toString();		 %>
					printFile('<%=id%>');
		<% 		}   %>
		<%		if(request.getAttribute("purchaseRequisitionId")!=null){
					String patId=(String)request.getAttribute("purchaseRequisitionId");%>
					document.getElementById("tempId").value='<%=patId%>';

		<% 		} if(request.getAttribute("Message")!=null){
					String status=(String)request.getAttribute("Message");
					if(request.getAttribute("purchaseRequisitionId")!=null){%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Purchaser Requisition', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
						/*$('<div></div>').appendTo('body').html('<div><h5><%=status%> <br> Do you want to print details?</h5></div>').dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,width: 'auto', resizable: false,
							buttons: {
								No: function () {
									$(this).dialog("close");
								},
								Yes: function () {
									abc('printPR');
									$(this).dialog("close");
									//document.PurchaseRequisitionForm.dispatch.value	=	'printPR';
									//alert(document.PurchaseRequisitionForm.dispatch.value);
									//$('#PurchaseRequisitionForm').trigger('submit');
								}
							},
							close: function (event, ui) {
								$(this).remove();
								window.close();
							}
						});*/
		<%			}else{%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Purchaser Requisition', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
		<%			}
				}				
				String display1="";
				if(request.getAttribute("Display")!=null){
					display1=request.getAttribute("Display").toString();
					if(!display1.equals("display")){ %>
						var currMonth =parseInt(new Date().getMonth())+1;
						var currYear = new Date().getFullYear();
						var currDay = new Date().getDate();
						if(currDay<10){
							currDay='0'+currDay;
						}
						if(currMonth<10){
							currMonth='0'+currMonth;
						}
						document.getElementById("deliverydate").value = currDay+"/"+currMonth+"/"+currYear;
	<%				} else {
						if(request.getAttribute("LineItems")!=null){		%>	
							document.getElementById("prno").readOnly = true;
							document.getElementById("prsearch").style.display="none";
		<%				}
					}
				}	%>
            });	
			
			$(function() {				
				$('#deliverydate').datepicker({				  
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
	
			function dynCalendar(num) {
				$('#deliverydate'+num).datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });
			   <%if(usernamee2!=0){%>
						var storeUidWithItr='store'+num;
						//alert(storeUidWithItr);
						$("#storeUidWithItr option[value='"+<%=usernamee2%>+"']").attr("selected","selected");
						document.getElementById(storeUidWithItr).value='<%=usernamee2%>';
						<%}%>
			}
			function getBuyingGroupAndLocation(matId,matdesc,iteration){
				//alert("getBuyingGroupAndLocation"+iteration);
				if(matId!="" && matdesc!=""){
				document.getElementById("buygrp"+iteration).value=1001;
				document.getElementById("loc"+iteration).value=1001;
				document.getElementById("purchasingUnit"+iteration).value=1001;
			   }
			}
		</script>
	</head>
<%	int sno=1;
	String lengthofItems="1";
	String prid="";
	if(request.getAttribute("PRID")!=null){
		prid=request.getAttribute("PRID").toString();
	}	%>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Purchase Requisition</h3>    
				</div>
	<%			String reqName = "";
				if(request.getAttribute("ReqName")!=null){
					reqName=request.getAttribute("ReqName").toString();
				}	%>
				<form id="PurchaseRequisitionForm"   name="PurchaseRequisitionForm" action="prsave.do" method="Post">
					<table width="100%">
						<tr>
							<td width="30%" align=right>PR No.</td>
							<td width="70%" align=left><input type="text" name="prno" id="prno" maxlength=14 value="<%=prid%>"/>&nbsp;&nbsp;<input type="button" id="prsearch" name="prsearch" value="...." onClick="MM_openBrWindow2('purchaseRequisitionSearch.jsp?lno=0','123','width=850,height=550')"/>&nbsp;&nbsp;<input type="Submit" name="submit" value="Display" onClick="return setDispatch('FetchData')"/></td>
						</tr>
						<tr>
							<td width="30%" align=right>Requisitioner Name</td>
							<td width="70%" align=left><input type="text" name="reqName"  class="input_field_medium validate[custom[onlyLetterSp],maxSize[40]]"  id="reqName" maxlength=40 value="<%=reqName%>"/></td>
						</tr>
					</table>
			<%	   	String disp="";
					if(request.getAttribute("Display")!=null){
						disp=request.getAttribute("Display").toString();
						if(disp.equals("nodisplay")){	%>
							<table id="mainTable" name="mainTable" border='0'>
								<tr class="hder">
									<td>&nbsp;</td>
									<td style="display:none;">Account Assignment</td>
									<td style="display:none;">Item Category</td>
									<td>Material Id</td>
									<td>&nbsp;</td>
									<td>Material Description</td>
									<td>Quantity</td>
									<td>Pack</td>
									<td>Total Qty</td>
									<td>RC Value</td>
									<td>Total Value</td>
									<td>Unit of Measure</td>
									<td>Exp. Delivery Date</td>
									<td>Material Group</td>
									<td style="display:none;">Buying Group</td>
									<td style="display:none;">Location</td>
									<td>Store</td>
									<td>Stock</td>
									 <td>MRP</td>
									 <td>Sold Qty</td>
									<td>Non Rc Approved Price</td>
									<td>Previous Vendor</td> 
									<td>Purchasing Unit</td>
									<!--<td>MRP Controller</td>-->
								</tr>
								<tr>
									<td><Input type="checkbox" checked align="right" id="txtRow1" name="txtRow1"  disabled  /></td>
									<td style="display:none;"><select id="account1" name="account1" onChange="getItemCategories(this.value,'item1')">
											<option value="">Select</option>
							<%	 			try{
												Hashtable ht		= 	util.getAccountAssgmntCatgList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												int	 deptId 		= 	0;
												/*if(prlineVO.  getMasterServiceMaterialGroupTbl()!=null) {
													deptId			=   prlineVO.getMasterServiceMaterialGroupTbl().getEmployeeId(); 
												}*/
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(deptId == id) {  %>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%							} else {  %>
															<option value="<%=id%>" > <%=desc%></option>
							<%							}
													} 
												}
											} catch (Exception e) {
												e.printStackTrace();
											}	%>
										</select>
									</td>
									<td style="display:none;"><select id="item1" name="item1" onChange="getAssignmentCategories(this.value,'account1')">
											<option value="">Select</option>
							<% 				try{
												Hashtable ht		= 	util.getItemCatgList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												int	 deptId 		= 	0;
												/*if(prlineVO.  getMasterServiceMaterialGroupTbl()!=null) {
													deptId			=   prlineVO.getMasterServiceMaterialGroupTbl().getEmployeeId(); 
												}*/
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(deptId == id) {  %>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%							} else {  %>
															<option value="<%=id%>" > <%=desc%></option>
							<%							}
													} 
												}
											} catch (Exception e) {
												e.printStackTrace();
											}	%>
										</select>
									</td> 
									<td><input type="text" class="input_field_medium validate[maxSize[20]]" readOnly id=matid1  size=20 maxlength=20 name=matid1 onBlur="getMaterialDesc(this.value,'matdesc1','uom1','matgrpid1','price1','loc1');getBuyingGroupAndLocation(this.value,'matdesc1','')" > </td>
									<td><input type="button" name="MaterialSearch" value="...." onClick="MM_openBrWindow('materialSFS.jsp?lno=0','123','width=800,height=700')"/></td>
									<td><input type="text" class="input_field_medium" id=matdesc1 readOnly size=11 maxlength=40 name=matdesc1 onMouseOver="txtToolTip(this.id,10)" ></td> 
									<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id=quantity1 onblur="getTotQty(1)"  onKeyPress="return validateIntegerFields(event)" size=11 maxlength=5 name=quantity1 ></td> 
									<td><input type="text" id=pack1 name=pack1 onblur="getTotQty(1)" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]"   /></td>	
									<td><input type="text" id=totQty1 name=totQty1 readOnly /></td>
									<td><input type="text" class="input_field_medium" id=price1 size=11 maxlength=10 name=price1  onblur="getTotQty(1)" readonly ></td>  
									<td><input type="text" class="input_field_medium validate[custom[amount]]" id=totvalue1  size=11 name=totvalue1  readonly></td>
									<td>
										<select id="uom1" name="uom1">
											<option value="">Select</option>
							<% 				try{
												Hashtable ht		= 	util.getUOMList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												int	 deptId 		= 	0;
												/*if(prlineVO.  getMasterServiceMaterialGroupTbl()!=null) {
													deptId			=   prlineVO.getMasterServiceMaterialGroupTbl().getEmployeeId(); 
												}*/
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(deptId == id) {  %>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%							} else {  %>
															<option value="<%=id%>" > <%=desc%></option>
							<%							}
													} 
												}
											} catch (Exception e) {
												e.printStackTrace();
											}	%>
										</select>
									</td> 
									
									<td><input type="text" class="input_field_medium validate[optional,custom[custdate],future[now]] text-input datepicker" name="deliverydate1" size=11 maxlength=10 id="deliverydate1" value="<%=currDate%>" /></td>
									<td><select id="matgrpid1" name="matgrpid1" >    
											<option value="">Select</option> 
							<% 				try{
												Hashtable ht		= 	util.getMaterialGroups();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												int	 deptId 		= 	0;
												/*if(prlineVO.getMasterServiceMaterialGroupTbl()!=null) {
													deptId			=   prlineVO.getMasterServiceMaterialGroupTbl().getEmployeeId(); 
												}*/
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(deptId == id) {  %>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%							} else {  %>
															<option value="<%=id%>" > <%=desc%></option>
							<%							}
													} 
												}
											} catch (Exception e) {
												e.printStackTrace();
											}	%>	
										</select>
									</td> 
									<td style="display:none;"><select id="buygrp1" name="buygrp1"> 
											<option value="">Select</option>
							<%	 			try{
												Hashtable ht		= 	util.getBuyingGroupList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												int	 deptId 		= 	0;
												/*if() {
													deptId			=   prlineVO.  getEmpDetailsTbl().getEmployeeId(); 
												}*/
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(deptId == id) {  %>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%							} else {  %>
															<option value="<%=id%>" > <%=desc%></option>
							<%							}
													} 
												}
											} catch (Exception e) {
												e.printStackTrace();
											}	%>
										</select>
									</td>  
									<td style="display:none;"><select id="loc1" name="loc1" onChange="getStores(this.value,'store1')">
											<option value="">Select</option> 
							<% 				try{
												Hashtable ht		= 	util.getLocationList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												int	 deptId 		= 	0;
												/*if(prlineVO. eMaterialGroupTbl()!=null) {
													deptId			=   prlineVO.getMasterServiceMaterialGroupTbl().getEmployeeId(); 
												}*/
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(deptId == id) {  %>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%							} else {  %>
															<option value="<%=id%>" > <%=desc%></option>
							<%							}
													} 
												}
											} catch (Exception e) {
												e.printStackTrace();
											}	%>
										</select>
									</td> 
									<td><select id="store1" name="store1" onChange="checkMaterialRecord1(1,this.value,'loc1','matid1','store1')"> 
											<option value="">Select</option>
							<% 				try{
												Hashtable ht		= 	util.getStoresList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												int	 deptId 		= 	0;
												/*if(prlineVO. eMaterialGroupTbl()!=null) {
													deptId			=   prlineVO.getMasterServiceMaterialGroupTbl().getEmployeeId(); 
												}*/
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(deptId == id) {  %>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%							} else {  %>
															<option value="<%=id%>" > <%=desc%></option>
							<%							}
													} 
												}
											} catch (Exception e) {
												e.printStackTrace();
											}	%>
										</select>
									</td>
									<td><input type="text" class="input_field_medium validate[custom[onlyNumbers],maxSize[5]]" id=stock1 readOnly name=stock1  ></td> 
									 <td><input type="text" id="matMrp1" readOnly name="matMrp1"  ></td> 
									<td><input type="text" id="soldQty1" readOnly name="soldQty1"  ></td> 
									 <td><input type="text" id="rcApprovedPrice1" readOnly name="rcApprovedPrice1"  ></td> 
									<td><input type="text"  id="previousVendor1" readOnly name="previousVendor1"  ></td> 
									<td><select id="purchasingUnit1" name="purchasingUnit1"  onChange="checkPurchaseUnitAssignment(this.value,'loc1','matid1','purchasingUnit1')"  >
											<option value="">Select</option>
							<%	 			try{
												Hashtable ht		= 	util.getPurchaseUnitList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												int	 deptId 		= 	0;
												/*if(prlineVO. eMaterialGroupTbl()!=null) {
													deptId			=   prlineVO.getMasterServiceMaterialGroupTbl().getEmployeeId(); 
												}*/
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(deptId == id) {  %>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%							} else {  %>
															<option value="<%=id%>" selected="selected" > <%=desc%></option>
							<%							}
													} 
												}
											} catch (Exception e) {
												e.printStackTrace();
											}	%>
										</select>
									</td>  
									<!--<td><select id="mrp" name="mrp"> 
											<option value="">Select</option> 
							<%	 			try{
												Hashtable ht		= 	util.getMRPList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												String desc			=	"";
												int	 deptId 		= 	0;
												/*if(prlineVO. eMaterialGroupTbl()!=null) {
													deptId			=   prlineVO.getMasterServiceMaterialGroupTbl().getEmployeeId(); 
												}*/
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(deptId == id) {  %>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%							} else {  %>
															<option value="<%=id%>" > <%=desc%></option>
							<%							}
													} 
												}
											} catch (Exception e) {
												e.printStackTrace();
											}	%>
										</select>
									</td>--> 
								</tr>
							</table>
							 <%if(usernamee2!=0){%>
						<script>	var storeUidWithItr='store'+1;
						//alert(storeUidWithItr);
						$("#storeUidWithItr option[value='"+<%=usernamee2%>+"']").attr("selected","selected");
						document.getElementById(storeUidWithItr).value='<%=usernamee2%>';
						</script>
						<%}%>
							<script>
								//document.getElementById('tablelength').value=1;
							</script>
				<%		}
					}	
					String display="";
					String lineItemsList="";
					if(request.getAttribute("Display")!=null){
						display=request.getAttribute("Display").toString();
						if(request.getAttribute("TotalLineItems")!=null){
							lengthofItems=request.getAttribute("TotalLineItems").toString();
						}
						if(display.equals("display")){		%>
							<table id="mainTable" border='0' width="100%" >
								<tr class="hder">
									<td>&nbsp;</td>
									<td style="display:none;">Account Assignment</td>
									<td style="display:none;">Item Category</td>
									<td>Material ID</td>
									<td>&nbsp;</td>
									<td>Material Description</td>
									<td>Quantity</td>
									<td>Pack</td>
									<td>Tot Qty</td>
									<td>RC Value</td>
									<td>Total Value</td>
									<td>Unit of Measure</td>
									<td>Exp. Delivery Date</td>
									<td>Material Group</td>
									<td style="display:none;">Buying Group</td>
									<td style="display:none;">Location</td>
									<td>Store</td>
									<td>Stock</td>
									<td>MRP</td>
									<td>Sold Qty</td>
									<td>Non Rc Approved Price</td>
									<td>Previous Vendor</td> 
									<td>Purchasing Unit</td>
									<!--<td>MRP Controller</td>-->
									<td>Status</td> 
								</tr>
							<%	ArrayList list=null;
								if(request.getAttribute("LineItems")!=null){
									list=(ArrayList)request.getAttribute("LineItems");
									Iterator prlistit=list.iterator();
									while(prlistit.hasNext()){
										PurchaseRequistionItemTbl prlineVO=(PurchaseRequistionItemTbl)prlistit.next();
										System.out.println("prid "+prlineVO.getPurchaseRequistionTbl().getPrId() );
										if(lineItemsList.equals("")){
											lineItemsList =  prlineVO.getLineItemNo()+"";
										}else{
											lineItemsList = lineItemsList +"/"+prlineVO.getLineItemNo();
										}	
										sno = prlineVO.getLineItemNo() ; 
										System.out.println("hi----");%>
										
										<tr>
											<td><Input type="checkbox" align="right" checked id="txtRow<%=sno%>" name="txtRow<%=sno%>"  onclick="onClickCheck(this.checked,this.parentNode.parentNode.rowIndex,'<%=sno%>')" disabled /></td>
											<td style="display:none;"><select id="account<%=sno%>" name="account<%=sno%>" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> onChange="getItemCategories(this.value,'item<%=sno%>')" >
													<option value="">Select</option>
							<% 						try{
														Hashtable ht		= 	util.getAccountAssgmntCatgList();
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int	 deptId 		= 	0;
														if(prlineVO.getMasterAccountAssignmentTbl() !=null) {
															deptId			=   prlineVO.getMasterAccountAssignmentTbl().getAccountAssignmentId(); 
														}
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(deptId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%									} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
							<%									}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
												</select>
											</td>
											<td style="display:none;"><select id="item<%=sno%>"  name="item<%=sno%>" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> onChange="getAssignmentCategories(this.value,'account<%=sno%>')">
													<option value="">Select</option>
							<% 						try{
														Hashtable ht		= 	util.getItemCatgList();
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int	 deptId 		= 	0;
														if(prlineVO.getMasterItemCategoryTbl() !=null) {
															deptId			=   prlineVO.getMasterItemCategoryTbl().getItemCategoryId(); 
														}
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(deptId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%									} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
							<%									}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
													<script>getItemCategories('<%="prlineVO.getAccount()"%>','item<%=sno%>');</script>
													<script>getAssignmentCategories('<%="prlineVO.getItem()"%>','account<%=sno%>');</script>   
												</select>
											</td> 
							<%				String matid = "";
											String materialDesc="";
											if(prlineVO.getMsMatServiceHeaderSpTbl() != null){
												if(!prlineVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("0")){
													matid = prlineVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString()+"";
													materialDesc= prlineVO.getMsMatServiceHeaderSpTbl().getMaterialDesc();
												}
											} 
											double totQtyD=prlineVO.getTotQty();	
											int totQty=(int)totQtyD;
											
											%>
											<td><input type="text" class="input_field_medium" id="matid<%=sno%>" value="<%=matid%>" readOnly size=11 maxlength=20 name="matid<%=sno%>" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> onBlur="getMaterialDesc(this.value,'matdesc<%=sno%>','uom<%=sno%>','matgrpid<%=sno%>','price<%=sno%>','loc<%=sno%>');" onKeyPress="return validateIntegerFields(event)" readonly ></td>
											<td><input type="button" name="MaterialSearch" value="...." <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> onClick="MM_openBrWindow('materialSFS.jsp?lno='+<%=sno%>+'','123','width=800,height=700')"/></td>
											<td><input type="text" class="input_field_medium" id="matdesc<%=sno%>"  readOnly size=11 maxlength=40 name="matdesc<%=sno%>" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> value="<%=materialDesc%>" onMouseOver="txtToolTip(this.id,10)"  onblur="MaterialIdReadOnly(this.value,'matid<%=sno%>')" ></td> 
											<td><input type="text" class="input_field_medium" id="quantity<%=sno%>"  maxlength=5 value="<%=prlineVO.getQuantity()%>"  onblur="getTotQty(<%=sno%>)" size=11 name="quantity<%=sno%>" onKeyPress="return validateIntegerFields(event)" required ></td> 
											<td><input type="text" size="8" maxlength="8" id="pack<%=sno%>" name="pack<%=sno%>"   value="<%=prlineVO.getPack()%>" onblur="getTotQty(<%=sno%>)" onKeyPress="return validateIntegerFields(event)" required /></td>	
											<td><input type="text" size="8" maxlength="8"  id="totQty<%=sno%>" name="totQty<%=sno%>" value="<%=totQty%>"/></td>
											<td><input type="text" class="input_field_medium" id="price<%=sno%>" value="<%=prlineVO.getPrice()%>" size=11 maxlength=10  onblur="getTotQty(<%=sno%>)" name="price<%=sno%>" readOnly <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> onKeyPress="return validateIntegerFields(event)" ></td>
							<%				double totalPrice1 = 0;
											double quantity = 0;
											double price =0;
											if(prlineVO.getTotQty()!=null && !prlineVO.getTotQty().equals("0")){
												quantity = prlineVO.getTotQty();
											} if(prlineVO.getPrice()!=null && !prlineVO.getPrice().equals("0")){
												price = prlineVO.getPrice();
											}
											
											totalPrice1 = quantity * price;
											String totalPrice = decimalFrt.format(totalPrice1);
											
											double totPrice=0;
											if(prlineVO.getPrice()==1){
												totPrice=totalPrice1*prlineVO.getRcApprovedPrice();
											}else{
												totPrice=totalPrice1;
											}
											String totalPrice2 = decimalFrt.format(totPrice);
											%>
											<td><input type="text" class="input_field_medium" readOnly id="totvalue<%=sno%>" value="<%=totalPrice2%>" maxlength=10 <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> size=11 name="totvalue<%=sno%>" readonly></td>
											<td><select id="uom<%=sno%>" name="uom<%=sno%>" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> >
													<option value="">Select</option>
							<% 						try{
														Hashtable ht 		= 	null;
														if(prlineVO.getMsMatServiceHeaderSpTbl() != null){
															if(!prlineVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("0")){
																ht			=	 util.getUOMListFromMaterialId(prlineVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
															}
														}else{
															ht				= 	util.getUOMList();
														}
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int	 uomId 		= 	0;
														if(prlineVO.getMasterUomTbl()  !=null) {
															uomId			=   prlineVO.getMasterUomTbl().getUomId(); 
														}
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																System.out.println("------- dept::::-----"+uomId);
																 System.out.println("------- id::::-----"+id);
																if(uomId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%									} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
							<%									}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
												</select>
											</td> 
										<%	if(request.getAttribute("Display")!=null){
							display=request.getAttribute("Display").toString();
							if(display.equals("display")){	%>
								<td><input type="text" class="input_field_medium validate[optional,custom[custdate]] text-input datepicker" size=11 name="deliverydate<%=sno%>" id="deliverydate<%=sno%>" maxlength=10 value="<%=util.convertDateFormat(prlineVO.getDeliveryDate())%>"  /></td>
											<script>
											$('#deliverydate'+<%=sno%>).datepicker({ 
													minDate: new Date,
													dateFormat: 'dd/mm/yy',
											   });												
											</script>
	<%						} else {	%>
								<td><input type="text" class="input_field_medium validate[optional,custom[custdate],future[now]] text-input datepicker" size=11 name="deliverydate<%=sno%>" id="deliverydate<%=sno%>" maxlength=10 value="<%=util.convertDateFormat(prlineVO.getDeliveryDate())%>"  /></td>
											<script>
											$('#deliverydate'+<%=sno%>).datepicker({ 
													minDate: new Date,
													dateFormat: 'dd/mm/yy',
											   });												
											</script>
	<%						}
						}	%>
											
											<td><select id="matgrpid<%=sno%>" name="matgrpid<%=sno%>" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> > 
											
													<option value="">Select</option> 
							<% 						try{
														Hashtable ht=null;
														if(prlineVO.getMsMatServiceHeaderSpTbl()!=null){
															if(!prlineVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("0")){
																ht 			= 	util.getMaterialGroupsListFromMaterialId(prlineVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
															}
														}else{
															ht				= 	util.getMaterialGroups();
														}
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int	 deptId 		= 	0;
														if(prlineVO.getMasterMaterialGroupSpTbl() !=null) {
															deptId			=   Integer.parseInt(prlineVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString()); 
														}
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(deptId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%									} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
							<%									}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
												</select>
											</td>
											<td style="display:none;"><select id="buygrp<%=sno%>" name="buygrp<%=sno%>" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%>> 
													<option value="">Select</option>
							<% 						try{
														Hashtable ht		= 	util.getBuyingGroupList();
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int	 deptId 		= 	0;
														if(prlineVO.getMasterBuyingGroupTbl()!=null) {
															deptId			=   prlineVO.getMasterBuyingGroupTbl().getBuyingGroupId();   // getEmpDetailsTbl().getEmployeeId(); 
														}
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(deptId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%									} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
							<%									}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
												</select>
											</td>  
											<td style="display:none;"><select id="loc<%=sno%>" name="loc<%=sno%>" onChange="getStores(this.value,'store<%=sno%>')" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> >
													<option value="">Select</option> 
							<% 						try{
														Hashtable ht=null;
														if(prlineVO.getMsMatServiceHeaderSpTbl()!=null){
															if(!prlineVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("0")){
																ht= util.getLocationsListFromMaterialId(prlineVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
															}
														}else{
															ht				= 	util.getLocationList();
														}
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int	 deptId 		= 	0;
														if(prlineVO.getMasterLocationTbl() !=null) {
															deptId			=   prlineVO.getMasterLocationTbl().getLocationId();   // getEmpDetailsTbl().getEmployeeId(); 
														}
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(deptId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%									} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
							<%									}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
												</select>
											</td> 
											<td><select id="store<%=sno%>" name="store<%=sno%>" onChange="checkMaterialRecord1(<%=sno%>,this.value,'loc<%=sno%>','matid<%=sno%>','store<%=sno%>')">
													<option value="">Select</option>
							<% 						try{
														Hashtable ht		= 	util.getStoreListFromLocationId(prlineVO.getMasterLocationTbl().getLocationId());
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int	 purchaseId 	= 	0;
														if(prlineVO.getMasterStoreTbl() != null) {
															purchaseId		=   prlineVO.getMasterStoreTbl().getStoreId();  
														}
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(purchaseId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%									} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
							<%									}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
												</select>
											</td>
											<td><input type="text" class="input_field_medium" id="stock<%=sno%>" readOnly value="<%=prlineVO.getStock()%>"  name="stock<%=sno%>"></td> 
											<td><input type="text" id="matMrp<%=sno%>" readOnly name="matMrp<%=sno%>" value="<%=prlineVO.getMrp()%>"  ></td> 
											 <td><input type="text" id="soldQty<%=sno%>" readOnly name="soldQty<%=sno%>" value="<%=prlineVO.getSoldQty()%>"  ></td>
											<td><input type="text" id="rcApprovedPrice<%=sno%>" readOnly name="rcApprovedPrice<%=sno%>" value="<%=decimalFrt.format(prlineVO.getRcApprovedPrice())%>"  ></td> 
									          											 
									        <td><input type="text"  id="previousVendor<%=sno%>" readOnly name="previousVendor<%=sno%>" value="<%=prlineVO.getVendorDesc()%>" ></td>  
											<td><select id="purchasingUnit<%=sno%>" name="purchasingUnit<%=sno%>" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> onChange="checkPurchaseUnitAssignment(this.value,'loc<%=sno%>','matid<%=sno%>','purchasingUnit<%=sno%>')">
													<option value="">Select</option>
							<% 						try{
														Hashtable ht		= 	util.getPurchaseUnitList();
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int	 purchaseId 	= 	0;
														if(prlineVO. getMasterPurchaseUnitTbl() != null) {
															purchaseId		=   prlineVO.getMasterPurchaseUnitTbl().getPurchaseUnitId(); 
														}
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(purchaseId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%									} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
							<%									}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
												</select>
											</td> 
										<!--	<td><select id="mrp<%=sno%>" name="mrp<%=sno%>" <%if(!prlineVO.getStatus().equals("Manual")){out.println("disabled");}%> > 
													<option value="">Select</option> 
							<% 						try{
														Hashtable ht		= 	util.getMRPList();
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														int id				=	0;
														String desc			=	"";
														long	empid 		= 	0;
														if(prlineVO.getEmpDetailsTbl()    != null) {
															empid			=   prlineVO.getEmpDetailsTbl().getEmployeeId(); 
														}
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(empid == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%									} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
							<%									}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
												</select>
											</td>--> 
											<td><input type="text" class="input_field_medium" id="status<%=sno%>" value="<%=prlineVO.getStatus()%>"  size=11 name="status<%=sno%>" readonly></td>
										</tr>
							<%			sno++; 
									} 
								}	%>
							</table>
	<%					}
					}	%>
					<table>
						<td align="center"><input id="CmdAdd" type="button" value="Add Row" onClick="addRowToPTable()"  /></td>
						<td align="center" style="display:none;"><input type="button" name="remove" value="Delete Row" id="remove" onClick="deleteRow()" disabled /></td>
						<td><input type="button" name="reset" value="Reset" onClick="resetTable();"  ></td>
	<%					if(request.getAttribute("Display")!=null){
							display=request.getAttribute("Display").toString();
							if(display.equals("display")){	%>
								<td align="center"><input type="Submit" name="Update" value="Update" class="addPointerEvents" onClick="set('update'); return validateUpdateFields(document.PurchaseRequisitionForm.tablelength.value)"/><input type="button" value="View History" onClick="viewHistory()"> 
								<!--<input type="submit" value="Re-Print" name="print" id="print" onClick="set('reprint')"> </td>-->
	<%						} else {	%>
								<td align="center"><input type="Submit" name="Save" value="Save" class="addPointerEvents" onClick="set('save'); return validatePurchaseFields(document.PurchaseRequisitionForm.tablelength.value)" /></td>
	<%						}
						}	%>
						<!-- <td><input type="Submit" name="print" value="Print" onClick="set('printPR');" /></td> !-->
						<input type="hidden" name="increment"  id="increment" value=""/>
						<input type="hidden" id="tempId" name="tempId"  value="<%="prid"%>" />
						<input type="hidden" name="dispatch" id="dispatch" value=""/>
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						<input type="hidden" name="tablelength" id="tablelength" value="<%=lengthofItems%>"/>
						<input type="hidden" name="displayDelete" id="displayDelete" value=""/>
						<input type="hidden" name="length" id="length" value="<%=lengthofItems%>"/>
						<input type="hidden" name="lineItemsList" id="lineItemsList" value="<%=lineItemsList%>"/>
						<input type="hidden" name="deleteLineItems" id="deleteLineItems" value=""/>
						<input type="hidden" id="tempId" name="tempId" />    
					</table>
				</form>
			</div>
		</div>
		
		
		<style>
		
		#mainTable input[type=text],#mainTable select{
		min-width:152px;
		width:100%;
		}
		</style>
	</body>