<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.ReservationHeaderTbl"%>
<%@page import="com.cgsl.neura.bean.ReservationItemTbl"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="resVo" class="com.cgsl.neura.bean.ReservationHeaderTbl" scope="page" />
<jsp:useBean id="reslineVO" class="com.cgsl.neura.bean.ReservationItemTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>

			$(function() {
				var date = new Date();
				var currentMonth = date.getMonth();
				var currentDate = date.getDate();
				var currentYear = date.getFullYear();
				$('#baseLineDate1').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
		
			var iteration;
			function getStoreCheck2(str,itn) {
				var matid=str;
				iteration=itn;
				xmlHttp=GetXmlHttpObject();
				if (xmlHttp==null){
					alert ("Your browser does not support AJAX!");
					return;
				}else {
					var url="ajaxAction.do?dispatch=getUOMCheckByMaterial&matId="+matid;
					xmlHttp.onreadystatechange=storeCheckChange;
					xmlHttp.open("GET",url,true);
					xmlHttp.send(null);
				}
				
			}
			
			function storeCheckChange() { 
			    if (xmlHttp.readyState==4) {
				    var length=0;
					if(document.getElementById('tablelength').value!="" && document.getElementById('tablelength').value!="0"){
						length=document.getElementById('tablelength').value;			
					}
					var result=xmlHttp.responseText;
					var uom=result.split("-");	
					var k=0;
					var aa=0;
					var count=0;
					var count1=0;
					var locstore=uom[2].split(",");
					while(k<locstore.length){
						if(document.getElementById('lineStore'+iteration).value!=""){
							aa=1;				
						k++;
						if(document.getElementById('lineStore'+iteration).value==locstore[k]){
							count1++;
						}}
						   k++;	
					}
						if(count1!=1 && aa==1){
							alert("Material not assigned to Store");
							document.getElementById('lineStore'+iteration).value="";
							return "false";
						}			
				}
			}

			function checkmaterial() {
				var leng='0';
				leng=document.getElementById("tablelength").value;
				xmlHttp=GetXmlHttpObject();
				if (xmlHttp==null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
					var url="checkmaterial.do?tablelength="+leng;
					xmlHttp.onreadystatechange=function(){disperror};
					xmlHttp.open("GET",url,true);
					xmlHttp.send(null);
				}
			}
			
			function disperror() {
				if (xmlHttp.readyState==4) { 
					var result=xmlHttp.responseTEXT;
					if(document.getElementById("errordiv"))	{
						document.getElementById('errordiv').innetHTML=result;
					}
				}
			}
			
			var rowValue;
			function select(iter){
			   var i=2;
			   var count=iter;
				 //rowValue = this.parentNode.parentNode.rowIndex; 
				 rowValue = iter;
				for(i=2;i<=count-1;i++){
					if(document.getElementById('rad'+i).checked==true){
						deselect(i);
					}
				}
				document.getElementById('rad'+count).checked=true;
			}
			
			function getMaterialIdFromMaterialSFS(val,fieldname,name){
				document.getElementById("materialid"+fieldname).value=val;
				document.getElementById("materialname"+fieldname).value=name;
				getUom1(val,fieldname);
			}
			
			function GetValueFromChild(val,fieldname,name){
				document.getElementById("materialid"+fieldname).value=val;
				document.getElementById("materialname"+fieldname).value=name;
				getUom(val,fieldname);
			}			
			
			function GetValueFromChildRer(val) {
				document.getElementById('reservationid').value=val;
			}
			
			function GetValueFromChild2(val,movementtype) {
				document.getElementById('movementType').value=val;
				document.getElementById('transactiontype').value=movementtype;
				disp(movementtype);
			}
			
			function GetReservationNoFromChild(id){ 
				document.getElementById('reservationid').value=id;
			}
			
			// function to get Stores
			function getStoresnew(str,name)	{
				var profit=str;
				fieldName = name;
				xmlHttp=GetXmlHttpObject();
				if (xmlHttp==null){
					alert ("Your browser does not support AJAX!");
					return;
				} else{
					var url="ajaxAction.do?dispatch=getStoresListByLocationId&locId="+profit;
					xmlHttp.onreadystatechange=stateChangedstores;
					xmlHttp.open("GET",url,true);
					
					xmlHttp.send(null);
				}
			}

			function stateChangedstores() { 
				if (xmlHttp.readyState==4) { 
					for(var k=1;k<=fieldName;k++) {
						if(document.getElementById("vostoreid"+k)!=null){
							stateValue=document.getElementById("vostoreid"+k).value;
						}
						var combo=document.getElementById("lineStore"+k);
						combo.options.length=0;
						var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
						var items=results.childNodes[0].nodeValue.split(",");
						//document.getElementById('txt').innerHTML=items;
						// document.getElementById("htext").value=items[0];
						var count=items.length;
						var i=0;
						var j=1;
						combo.options[0] = new Option('');
						while(i<count){
							var options=items[i];
						//	combo.options[i]=new Option(items[i]);
							var m = new Option(items[i+1],items[i]);
							combo.options[j] =m;
							if(stateValue!="" && stateValue == items[i]){
							   combo.options[j].selected = true;
							}
							i = i + 2;
							j = j + 1;
						}
					}// end of for loop
				}
			}
			
			function getStoresnew1(str,name) {
				var profit=str;
				fieldName = name;
				xmlHttp=GetXmlHttpObject();
				if (xmlHttp==null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else{
					var url="ajaxAction.do?dispatch=getStoresListByLocationId&locId="+profit;
					xmlHttp.onreadystatechange=stateChangedstores1;
					xmlHttp.open("GET",url,true);
					xmlHttp.send(null);
				}
			}

			function stateChangedstores1() { 
				if (xmlHttp.readyState==4){ 
				  // for(var k=1;k<=fieldName;k++) {
					if(document.getElementById("vostoreid"+fieldName)!=null) {
						stateValue=document.getElementById("vostoreid"+fieldName).value;
					}
					var combo=document.getElementById("lineStore"+fieldName);
					combo.options.length=0;
					var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
					var items=results.childNodes[0].nodeValue.split(",");
					//document.getElementById('txt').innerHTML=items;
					// document.getElementById("htext").value=items[0];
					var count=items.length;
					var i=0;
					var j=1;
					combo.options[0] = new Option('');
					while(i<count){
						var options=items[i];
					//	combo.options[i]=new Option(items[i]);
						var m = new Option(items[i+1],items[i]);
						combo.options[j] =m;
						if(stateValue!="" && stateValue == items[i]){
						   combo.options[j].selected = true;
						}
						i = i + 2;
						j = j + 1;
					}
				  //  }// end of for loop
				}
			}
			
			// end of stores function
			function disp1(val){
				if(val=="Goods Issue"){
					//document.getElementById("gissue1").style.display="inline";
					document.getElementById("gissue2").style.display="table-row";
					document.getElementById("transfer1").style.display="none";
					document.getElementById("transfer2").style.display="none";
				}else{
					//document.getElementById("gissue1").style.display="none";
					document.getElementById("gissue2").style.display="none";
					document.getElementById("transfer1").style.display="inline";
					document.getElementById("transfer2").style.display="inline";
				}
			}
			
			function disp(val){
				var str=val.split(",");
				var sp = str[1];
				if(sp.indexOf("Goods Issue")==0){
					document.getElementById("gissue2").style.display="table-row";
					document.getElementById("transfer1").style.display="none";
					document.getElementById("transfer2").style.display="none";
				}else{
					document.getElementById("gissue2").style.display="none";
					document.getElementById("transfer1").style.display="table-row";
					document.getElementById("transfer2").style.display="table-row";
				}
			}
			
			function deselect(it){
				document.getElementById('rad'+it).checked=false;
			}
	
			//to get Uom 
			function getUom1(str,fieldname) {
			   var materialid=str;
				xmlHttp=GetXmlHttpObject();
				if (xmlHttp==null){
					alert ("Your browser does not support AJAX!");
					return;
				} else {
				var url="ajaxAction.do?dispatch=getUom1&materialid="+materialid;
					xmlHttp.onreadystatechange=function(){MateChanged(fieldname)};
					xmlHttp.open("GET",url,true);
					xmlHttp.send(null);
				}
			}
			
			function MateChanged(fieldname) { 
				if (xmlHttp.readyState==4) { 
					var results=xmlHttp.responseXML.getElementsByTagName("tag")[0];
					var disp=results.childNodes[0].nodeValue.split(",");
					if(document.getElementById("unitOfEntry"+fieldname)) {
						document.getElementById("unitOfEntry"+fieldname).value=disp[2];
						document.getElementById("uomDesc"+fieldname).value=disp[3];
					}
				}
			}
			
		//end of UOM
			function addRowToAmSnacks()	{
				var count =document.getElementById("itemCount").value;
				var mlastRow=document.getElementById('tab1').rows.length-1;
				var aRow1 = document.getElementById('itemNo'+mlastRow);
				var aRow2 = document.getElementById(('material')+mlastRow);
				var aRow3 = document.getElementById('quantity'+mlastRow);
				var aRow4 = document.getElementById(('unitOfEntry')+mlastRow);
				var aRow5 = document.getElementById('location'+mlastRow);
				var aRow6 = document.getElementById(('store')+mlastRow);
				var aRow7 = document.getElementById('batch'+mlastRow);
				var aRow8 = document.getElementById(('costCenter')+mlastRow);
				var aRow9 = document.getElementById('glAccount'+mlastRow);
				 // if(aRow1.value !='')
				//	{
				  // set the textbox as readonly ...
				   var tbl = document.getElementById('tab1');
				   var lastRow = tbl.rows.length;
				   //alert("----lastRow-------"+lastRow);
				  // if there's no header row in the table, then iteration = lastRow + 1
				   var iteration = lastRow;
				   var row = tbl.insertRow(lastRow);
				  // create a new cell  --0 or Index
				 // var cell0 = row.insertCell(0);
				  //var textNode = document.createTextNode(Sancks);
					//var el0=document.createElement('LABLE');
					//el0.type='lable';
					//el0.name='amsnacks'+iteration;
					//el0.id='amsnacks'+iteration;
				   //cell0.appendChild(el0);
				   // create a new cell  --0
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('input');
				el0.type = 'checkbox';
				el0.name = 'row' + iteration;
				el0.id = 'row' + iteration;
				el0.onclick = function (){select(iteration)};
				cell0.appendChild(el0); 
				el0.checked="true";
				 // create a new cell  --1
				 /*var cell1 = row.insertCell(1);
				  var el1 = document.createElement('input');
				  el1.type = 'text';
				  el1.name = 'itemNo' + iteration;
				  el1.id = 'itemNo' + iteration;
				  el1.size = 6;
				  el1.value=iteration;
				  cell1.appendChild(el1); */
				  // create a new cell --2
				var cell2 = row.insertCell(1);
				//var textNode = document.createTextNode(iteration);
				var el2 = document.createElement('input');
				el2.type = 'hidden';
				el2.name = 'materialid' + iteration;
				el2.id = 'materialid' + iteration;
				el2.readonly;
				el2.size = 11;
				var el2_1 = document.createElement('input');
				el2_1.type = 'text';
				el2_1.name = 'materialname' + iteration;
				el2_1.id = 'materialname' + iteration;
				el2_1.className	=	"input_field_mdropdown validate[required]";	
				el2_1.readonly;
				el2_1.size = 11;
				var el2_2 = document.createElement('input');
				el2_2.type = 'button';
				el2_2.value="...";
				el2_2.onclick=function(){getmaterial(iteration)} ; 
				document.getElementById("itemCount").value = lastRow;
				// el2.onChange=getMaterialDesc(this.value,'unitOfEntry');
				cell2.appendChild(el2);
				cell2.appendChild(el2_1);
				cell2.appendChild(el2_2);
				// create a new cell  --3
				var cell3 = row.insertCell(2);
				var el3 = document.createElement('input');
				el3.type = 'text';
				el3.name = 'uomDesc' + iteration;
				el3.id = 'uomDesc' + iteration;
				el3.readonly;
				el3.size = 11;
				cell3.appendChild(el3);
				var el3_1 = document.createElement('input');
				el3_1.type = 'hidden';
				el3_1.name = 'unitOfEntry' + iteration;
				el3_1.id = 'unitOfEntry' + iteration;
				el3_1.readonly;
				el3_1.size = 11;
				cell3.appendChild(el3_1); 
			   // create a new cell  --4
				var cell4 = row.insertCell(3);
				var el4 = document.createElement('input');
				el4.type = 'text';
				el4.name = 'quantity' + iteration;
				el4.id = 'quantity' + iteration;
				el4.className	=	"input_field_mdropdown validate[required,custom[onlyNumbers]]";	
				el4.size = 11;
				el4.onkeypress=function(){return validateIntegerFields(event)};
				cell4.appendChild(el4); 
				// create a new cell  --5
				var cell5 = row.insertCell(4);
				var el5 = document.createElement('input');
				el5.type = 'text';
				el5.name = 'locName' + iteration;
				el5.id = 'locName' + iteration;
				el5.readonly;
				el5.size = 16;
				cell5.appendChild(el5);
				var el5_1 = document.createElement('input');
				el5_1.type = 'hidden';
				el5_1.name = 'lineLocation' + iteration;
				el5_1.id = 'lineLocation' + iteration;
				el5_1.size = 11;
				el5_1.value=document.resForm.location.value;
				cell5.appendChild(el5_1); 
				// create a new cell --6
				var cell6 = row.insertCell(5);
				//var textNode = document.createTextNode(iteration);
				var el6=document.createElement('SELECT');
				el6.name = 'lineStore' + iteration;
				el6.id = 'lineStore' + iteration;
				el6.className	=	"input_field_mdropdown validate[required]";	
				el6.onchange=function(){getStoreCheck2(document.getElementById('materialid'+iteration).value, iteration)};
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el6.options.add(objOption)
				cell6.appendChild(el6);
				  // create a new cell --7
				 /* var cell7 = row.insertCell(7);
				  //var textNode = document.createTextNode(iteration);
				  var el7=document.createElement('SELECT');
				  el7.name = 'batch' + iteration;
				  el7.id = 'batch' + iteration;
				 var objOption = document.createElement('option') ;  
				  objOption.text="Select"; 
				  objOption.value="Select";
				   el7.options.add(objOption)
				  cell7.appendChild(el7);
				 var momType= document.getElementById("movementType").value;
				 alert(momType);
				 if(momType == 101)	 {
				 // create a new cell --8
				  var cell8 = row.insertCell(8);
				  //var textNode = document.createTextNode(iteration);
				  var el8=document.createElement('SELECT');
				  el8.name = 'costCenter' + iteration;
				  el8.id = 'costCenter' + iteration;
				 var objOption = document.createElement('option') ;  
				  objOption.text="Select"; 
				  objOption.value="Select";
				   el8.options.add(objOption)
				  cell8.appendChild(el8);
				   // create a new cell --9
				  var cell9 = row.insertCell(9);
				  //var textNode = document.createTextNode(iteration);
				  var el9=document.createElement('SELECT');
				  el9.name = 'glAccount' + iteration;
				  el9.id = 'glAccount' + iteration;
				 var objOption = document.createElement('option') ;  
				  objOption.text="Select"; 
				  objOption.value="Select";
				   el9.options.add(objOption)
				  cell9.appendChild(el9);
				  }else{   //close if condition of mom type
					   var cell8 = row.insertCell(8);
				  //var textNode = document.createTextNode(iteration);
				  var el8=document.createElement('SELECT');
				  el8.name = 'costCenter' + iteration;
				  el8.id = 'costCenter' + iteration;
				 var objOption = document.createElement('option') ;  
				  objOption.text="Select"; 
				  objOption.value="Select";
				   el8.options.add(objOption)
				  el8.disabled=true;
				  cell8.appendChild(el8);
				   // create a new cell --9
				  var cell9 = row.insertCell(9);
				  //var textNode = document.createTextNode(iteration);
				  var el9=document.createElement('SELECT');
				  el9.name = 'glAccount' + iteration;
				  el9.id = 'glAccount' + iteration;
				 var objOption = document.createElement('option') ;  
				  objOption.text="Select"; 
				  objOption.value="Select";
				   el9.options.add(objOption)
				  el9.disabled=true;
				  cell9.appendChild(el9);
				  }
				  el2.onchange=function(){getMaterialDesc(this.value,'unitOfEntry'+iteration);}*/
				document.resForm.tablelength.value=iteration;
				if(document.getElementById("location").value!='')  {
				    var val=document.getElementById("location").value;
					var str=val.split(",");
					var sp = str[0];
					var spname=str[1];
				  getStoresnew1(sp,iteration);
				  getallstores(document.getElementById("location").value);
				}
				// } else 
				// alert('First fill the last row to add a new Row');
			}
			
			function getmaterial(val){
				var url="materialSFS.jsp?lno="+val+"";
				targetWin = window.open(url,'123','width=835,height=650')
				targetWin.focus();
			}
			function chkmaterial(val) {
				var url="checkMaterial.jsp?lno='"+val+"'";
				targetWin = window.open(url,'123','width=835,height=650')
				targetWin.focus();
			}
			
			function set(target){
				document.resForm.dispatch.value=target;
			}
			
			function set1(location){
				document.resForm.lineLocation.value=location;
			}
			
			function validation(value){
				if(value == 102) { 
					document.getElementById("costCenter").style.display="none";
					document.getElementById("cclable").style.display="none";
					document.getElementById("glAccount").style.display="none";
					document.getElementById("gllable").style.display="none";
				}
			}
			
			function getallstores(val) {
			    var str=val.split(",");
				var sp = str[0];
				var spname=str[1];
				var tbl = document.getElementById('tab1');
				var lastRow = tbl.rows.length;
				 // if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow-1;
				for(var i=1;i<=iteration;i++){
				  document.getElementById("lineLocation"+i).value=sp;
				   document.getElementById("locName"+i).value=spname;
				}
				getStoresnew(sp,iteration);
			}
			
			$(document).ready(function () {
					$('#resForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
					loadValues();
			});
			
			function loadValues(){
			<%	if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Reservation', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	} 
				if(request.getAttribute("updateResHeader")!=null)  {
					resVo=(ReservationHeaderTbl)request.getAttribute("updateResHeader");   %>
					document.getElementById("reservationid").value='<%=resVo.getReservationId()%>';
			<%		if(resVo.getBaseLineDate()!=null){	
						Date db = resVo.getBaseLineDate();
						String dob=util.convertDateFormat(db);      %>			
						document.getElementById("baseLineDate1").value	=	  '<%=dob%>';
			<%      }
					if(resVo.getMasterMovementTypeTbl()!=null){
						int  movetype=resVo.getMasterMovementTypeTbl().getMovementTypeId();
						String  movetypeDesc=resVo.getMasterMovementTypeTbl().getMovementTypeDesc();
						String val=movetype+","+movetypeDesc;	 %>
						$("select[name='transactiontype'] option[value='<%=movetype%>']").attr("selected", true);
						disp('<%=val%>');
						$("select[name='location'] option[value='<%=resVo.getMasterLocationTblByLocationId().getLocationId()%>']").attr("selected", true);
			<%			if(resVo.getMasterLocationTblByReceivingLocationId() != null) { %>
							$("select[name='receivingLocation'] option[value='<%=resVo.getMasterLocationTblByReceivingLocationId().getLocationId()%>']").attr("selected", true);
			<%			} if(resVo.getMasterStoreTbl() != null) { %>				
							$("select[name='receivingStore'] option[value='<%=resVo.getMasterStoreTbl().getStoreId()%>']").attr("selected", true);
			<%		   	}
					}
				} %>							
			}
			
			function removeValidations(){
				$('#reservationid').removeClass('validate[required]');
				$('#baseLineDate1').addClass('validate[required]');
				$('#transactiontype').addClass('validate[required]');
				$('#location').addClass('validate[required]');
				$('#costcenter').addClass('validate[required]');
				$('#receivingLocation').addClass('validate[required]');
				$('#receivingStore').addClass('validate[required]');
				$('#materialname1').addClass('validate[required]');
				$('#quantity1').addClass('validate[required,custom[onlyNumbers]]');
				$('#lineStore1').addClass('validate[required]');
			}
			
			function addValidations() {
				$('#reservationid').addClass('validate[required]');
				$('#baseLineDate1').removeClass('validate[required]');
				$('#transactiontype').removeClass('validate[required]');
				$('#location').removeClass('validate[required]');
				$('#costcenter').removeClass('validate[required]');
				$('#receivingLocation').removeClass('validate[required]');
				$('#receivingStore').removeClass('validate[required]');
				$('#materialname1').removeClass('validate[required]');
				$('#quantity1').removeClass('validate[required,custom[onlyNumbers]]');
				$('#lineStore1').removeClass('validate[required]');
				var tb	=	  document.getElementById("tablelength").value;
				var i
				for( i=0;i<=tb;i++){
					$('#materialname'+i).removeClass('validate[required]');
					$('#quantity'+i).removeClass('validate[required,custom[onlyNumbers]]');
					$('#lineStore'+i).removeClass('validate[required]');
				}
			}
			function resetValidation(){
				$('#resForm')[0].submit();
			}
			function viewHistory(){
				var value=document.getElementById('reservationid').value;
				targetWin = window.open('changeHistory.jsp?name=Reservation ID&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
		</script>
	</head>
	<body>
	<div id="content">            
        <div id="wrapper">
			<div id="titletxt" style="">
               <h3>Make Reservation</h3>    
            </div>
	    <form name="resForm"  id="resForm" action="reserv.do" method="post">
			<div style="width:100%; border:solid;border-width:thin;border-color:#99B8CA">
				<table width="100%">
					<tbody>
						<tr align="left">
							<TD colspan="2" align="left"><fieldset class="step"><legend>Search Reservation</legend></fieldset></TD>
						</tr>  
						<tr>
							<td width=23% align="right">Reservation No<span class="mandatory">*</span></td>
							<td width="41%">
								<input type="text" id="reservationid"  name="reservationid" class="input_field_medium validate[required]" readonly/> &nbsp;&nbsp;
								<a href="javascript:PopupCenter('reservationSearch.jsp','111',835,650,'search'); "><img border="0" src="images/icon_sfs.gif" class="icon"></a>
								<input type="submit"  id="display" name="display" value="Display" onclick="addValidations();set('display');"/> 
							</td>	
						</tr>
						<tr align="left">
							<TD colspan="2" align="left"><fieldset class="step"><legend>Create Reservation</legend></fieldset></TD>
						</tr>  
						<tr>
							<td width=23% align=right>Base Line Date<span class="mandatory">*</span></td>
							<td width="41%"><input type="text" id="baseLineDate1" readOnly="readOnly" name="baseLineDate1" /></td>
						</tr>
						<tr>
							<td width=43% align="right">Movement Type<span class="mandatory">*</span></td>
							<td width="58%"><select name="transactiontype" id="transactiontype"  onchange="disp(this.value);">
										<option  value="">Select</option>
									<% try{
										Hashtable ht= util.getMovementTypeListTrsGods();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int titleId=0;
										 if(resVo.getMasterMovementTypeTbl()!= null) {
											titleId		=	resVo.getMasterMovementTypeTbl().getMovementTypeId(); 
										}
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==titleId){ %>
											<option selected="true" value="<%=id%>,<%=desc%>" > <%=desc%></option>
										<%  	}	else {  %>
											   <option value="<%=id%>,<%=desc%>" > <%=desc%></option>
										 <%     }	
										 } }catch(Exception ex){ex.printStackTrace();} %>
										</select>
									</td>
						</tr>
						<tr>
							<td width=43% align="right">Location <span class="mandatory">*</span></td>
							<td width="57%" ><select name="location" id="location"  onChange="getallstores(this.value);" >
							<option value="">Select</option>
							<% try{
										Hashtable ht= util.getLocationList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int titleId=0;
										 if(resVo.getMasterLocationTblByLocationId()!= null) {
											titleId		=	resVo.getMasterLocationTblByLocationId().getLocationId(); 
										}
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==titleId){ %>
											<option selected="true" value="<%=id%>,<%=desc%>" > <%=desc%></option>
										<%  	} else {  %>
											   <option value="<%=id%>,<%=desc%>" > <%=desc%></option>
										 <%     }	
										 } }catch(Exception ex){ex.printStackTrace();} %>
										</select></td>
						</tr>
						<tr   id="gissue2">
							<td width=43% align="right">Cost Center <span class="mandatory">*</span></td>
							<td width="57%" ><select name="costcenter" id="costcenter"  >
							 <option value="">Select</option>
							<% try{
										Hashtable ht= util.getCostCenterList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int titleId=0;
										 if(resVo.getMasterCostCenterTbl()!= null) {
											titleId		=	resVo.getMasterCostCenterTbl().getCostCenterId(); 
										}
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==titleId){ %>
											<option selected="true" value="<%=id%>" > <%=desc%></option>
										<%  	}	else {  %>
											   <option value="<%=id%>" > <%=desc%></option>
										 <%     }	
										 } }catch(Exception ex){ex.printStackTrace();} %>
										</select></td>
						</tr>	
						<tr   id="transfer1" style="display:none">
							<td width=43% align="right">Receiving Location<span class="mandatory">*</span> </td>
							<td width="57%" ><select name="receivingLocation" id="receivingLocation"    onChange="getStores(this.value,'receivingStore')">
								<option value="">Select</option>
							<% try{
										Hashtable ht= util.getLocationList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int titleId=0;
										 if(resVo.getMasterLocationTblByReceivingLocationId()!= null) {
											titleId		=	resVo.getMasterLocationTblByReceivingLocationId().getLocationId(); 
										}
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==titleId){ %>
											<option selected="true" value="<%=id%>" > <%=desc%></option>
										<%  	}	else {  %>
											   <option value="<%=id%>" > <%=desc%></option>
										 <%     }	
										 } }catch(Exception ex){ex.printStackTrace();} %>
										</select></td>
						</tr>	
						<tr   id="transfer2" style="display:none">
							<td width=43% align="right">Receiving Store<span class="mandatory">*</span></td>
							<td width="57%" ><select name="receivingStore" id="receivingStore"  >
								<option value="">Select</option>
							<% try{
										Hashtable ht= util.getStoresList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int titleId=0;
										 if(resVo.getMasterStoreTbl()!= null) {
											titleId		=	resVo.getMasterStoreTbl().getStoreId(); 
										}
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==titleId){ %>
											<option selected="true" value="<%=id%>" > <%=desc%></option>
										<%  	}	else {  %>
											   <option value="<%=id%>" > <%=desc%></option>
										 <%     }	
										 } }catch(Exception ex){ex.printStackTrace();} %>		
							</select></td>
						</tr>
					</tbody>
				</table>
			</div>
			<br/>
			<div style="height:175px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
				<table width ="100%" id="tab1" >
					<THEAD>
						<tr class="hder">
							<TH id="th1"></TH>
							<TH id="th2" style="display:none"><span ct="CP">Item No</span></TH>
							<TH id="th3">Material</TH>
							<TH id="th5">Unit of Entry</TH>
							<TH id="th4">Qty</TH>
							<TH id="th6">Location Id</TH>
							<TH id="th6">Store</TH>
						</tr>
					</THEAD>
					<tbody>
					  <%ArrayList listitem=new ArrayList();
						  if(request.getAttribute("updateResLineItem")!=null) {
							listitem=(ArrayList)request.getAttribute("updateResLineItem");  
							if(listitem.size()>0 && listitem!=null){
								  int k=1; 
							  Iterator it1 = listitem.iterator();
									   while(it1.hasNext()){
						      reslineVO=(ReservationItemTbl)it1.next();	  %>
						<tr>
							<%
							String  lineItemval="";
							  if(reslineVO.getLineItemId()!=null){
								 lineItemval	=	reslineVO.getLineItemId().toString();
							  }
							String matId = "";
							 if(reslineVO.getMsMatServiceHeaderSpTbl()!=null){
								 matId	=	reslineVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString();
							  }
							  int lineLoc = 0;
							   if(reslineVO.getMasterLocationTbl()!=null){
								 lineLoc	=Integer.parseInt(reslineVO.getMasterLocationTbl().getLocationId().toString());
							  }
							  String unitEty = "";
							   if(reslineVO.getMasterUomTbl()!=null){
								 unitEty	=	reslineVO.getMasterUomTbl().getUomId().toString();
							  }
							  String store = "";
							   if(reslineVO.getMasterUomTbl()!=null){
								 store	=	reslineVO.getMasterStoreTblByItem().getStoreId().toString();
							  }%>
							<td height="27" align=middle><INPUT id=row1 type="checkbox"	  name=row<%=k%> checked/> </td>
							<td align='center' style="display:none"><input class="textfield" id='itemNo<%=k%>'  size="6" name='itemNo<%=k%>' value="<%=lineItemval%>"  readonly/></td>
							<td align='center'>	<input type='hidden' id='materialid<%=k%>' name='materialid<%=k%>' size='11' value="<%=matId%>" readonly/>
							<input type='text' id='materialname<%=k%>' name='materialname<%=k%>' size='11' value="<%=util.getMaterialNameFromMaterialId(matId)%>" readonly />
							<input type='button'  value="..."  onclick="getmaterial('<%=k%>');" /></td>
							<td align='center'>
							<input type='text' id='uomDesc<%=k%>' name='uomDesc<%=k%>' size='11' value="<%=util.getUomNameFromUomId(unitEty)%>" readonly />
							<input type="hidden" id="unitOfEntry<%=k%>"  size="11" name="unitOfEntry<%=k%>" value="<%=unitEty%>"   /></td>
							<td align='center'><input type='text' class="textfield" id="quantity<%=k%>"  size="11" name="quantity<%=k%>" value="<%=reslineVO.getQantity()%>" onkeypress=" return validateIntegerFields(event)"/></td>
							<td align='center'>
							<input type='text' id='locName<%=k%>' name='locName<%=k%>' size='11' value="<%=util.getLocationNameFromLocationId(lineLoc)%>" readonly />
							<input type="hidden" id="lineLocation<%=k%>"  size="11" name="lineLocation<%=k%>" value="<%=lineLoc%>"  /></td>
							<td align='center'>
							<input type="hidden" id="vostoreid<%=k%>"  size="11" name="vostoreid<%=k%>" value="<%=store%>"   />
							<select name="lineStore<%=k%>" id="lineStore<%=k%>"  >
								<option value="">Select</option>
						   </select>
						   </td>
						</tr>
					  <%
					  k++;
					   }// end of while		   %>
						<!-- to update stores -->
						<script>
							getallstores(document.getElementById("location").value);
						</script>
						<!-- end of stores updation-->
					   <%
					   } %>
						<input type="hidden" name="tablelength" id="tablelength" value="<%=listitem.size()%>"/>
					<%   //end of if(list)
					   }//end of if (updateitem)
					   else {  %>
						<tr>
							<input type="hidden" name="tablelength" id="tablelength" value="1"/> 
							<td height="27" align="middle"><INPUT id="row1" type="checkbox"	  name="row1"  checked/> </td>
							<td align='left' style="display:none"><input class="textfield" id="itemNo1"  size="6" name="itemNo1" value="1"  readonly/></td>
							<td align='left'>
							<input type='hidden' id='materialid1' name='materialid1' size='11' />
							<input type='text' id='materialname1' name='materialname1' size='11' readonly />
							<input type='button'  value="..."  onclick="getmaterial('1');" /></td>
							<td align='left'>
							<input type='text' id='uomDesc1' name='uomDesc1' size='11' readonly/>
							<input type="hidden" id="unitOfEntry1"  size="11" name="unitOfEntry1" /></td>
							<td align='left'><input type='text' class="textfield" id="quantity1"  size="11" name="quantity1" /></td>
							<td align='left'><input type='text' id='locName1' name='locName1' size='11' readonly/>
							<input type="hidden" id="lineLocation1"  size="11" name="lineLocation1" /></td>
							<td align='left'><select name="lineStore1" id="lineStore1" onchange="getStoreCheck2(document.getElementById('materialid1').value,1)">
								<option value="">Select</option>
						   </select></td>
						</tr>
					  <%} %>
					</tbody>
				</table>
			</div>
			<div style="width:100%;">
				<input type="hidden" name="itemCount" id = "itemCount" value="" />
				<table width="100%">
					<TH class="tblFooters" align="right" colSpan="2">
						<% if(request.getAttribute("updateResLineItem")!=null) {%>
								<input id="reset" name="reset"  type="submit" value="Reset" onclick="set('reset');return resetValidation();"/>
								<input name="add1" type="button" id="add1" value="Add" onclick="addRowToAmSnacks()" />
								<input type="submit" value="Update" id="save" name="save" onclick="removeValidations();set('update');"/>&nbsp;<input type="button" value="View History" onClick="viewHistory()" >
						<%  }else {	%>
								<input  type="submit" id="reset" name="reset" value="Reset" onclick="set('reset');return resetValidation();"/>
								<input name="add1" type="button" id="add1" value="Add" onclick="addRowToAmSnacks()" />
								<input type="submit" value="Save" id="save" name="save" onclick="removeValidations();set('save');"/>  
						 <%	}%>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					</TH>
				</table>
			</div>	
	    </form>
		</div>
		</div>
	</body>