<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MasterPricingMatrixHeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterPricingMatrixItemTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<jsp:useBean id="header" class="com.cgsl.neura.bean.MasterPricingMatrixHeaderTbl" scope="page" />	
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
			<script type="text/javaScript" src="js/ajax.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
	 
			function addRowToPTable(){
				var mlastRow=document.getElementById('pricingMatrixTbl').rows.length;  
				var tbl = document.getElementById('pricingMatrixTbl');
				var lastRow = tbl.rows.length; 
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('SELECT') ;
				el0.name = 'materialGroup' + iteration;
				el0.id = 'materialGroup' + iteration;
				el0.className	=	'input_field_mdropdown validate[required]';
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el0.options.add(objOption);   
					<% try{
				 Hashtable ht			=	util.getMasterServiceMaterialGroupList() ;
				 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
				 Integer id				=	0;
				 String desc			=	"";
					for(int i=0;i<listOfIds.size();i++){
						id 			= 	Integer.parseInt(listOfIds.get(i).toString());
						desc				= 	ht.get(id).toString(); %>
						var objOption1 		= 	document.createElement('option') ; 
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el0.options.add(objOption1)
	            <% }
				} catch(Exception ex) {
					ex.printStackTrace();
				} 	%>	
				el0.style= "width:auto";
				el0.onchange=function(){checkDuplicate(this.value,iteration)};		
				cell0.appendChild(el0);   
				
				<%-- var cell1 		= 	row.insertCell(1);
				var el1		    = 	document.createElement('SELECT');
				el1.name 		= 	'deptId' + iteration;
				el1.id 			= 	'deptId' + iteration;
				el1.className	=	'input_field_mdropdown validate[optional]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el1.options.add(objOption)
				<% try{
					 Hashtable ht			=	util.getDepartmentList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id 			= 	Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ; 
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el1.options.add(objOption1)
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>	
				el1.style= "width:auto";
				el1.onchange=function(){checkDuplicate(this.value,iteration)};	
				cell1.appendChild(el1); --%>
			
			    var cell2 = row.insertCell(1);
				var el2 = document.createElement('SELECT');
				el2.name = 'freeOfCost' + iteration;
				el2.id = 'freeOfCost' + iteration;
				el2.className	=	"input_field_small validate[required]";
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el2.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text="Free of Cost"; 
				objOption1.value="Free of Cost";
				el2.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="On Payment"; 
				objOption2.value="On Payment";
				el2.options.add(objOption2)
				el2.style= "width:auto";
				cell2.appendChild(el2);
				
				var cell3 = row.insertCell(2);
			    var el3 = document.createElement('img');
			    el3.name = 'rowDel' + iteration;
			    el3.id = 'rowDel' + iteration;
			    el3.src="images/delete.png";
				el3.onclick = function(event){deleteRecord(iteration)};
				el3.style= "width:auto";
			    cell3.appendChild(el3);
                
				document.getElementById('tbllength').value = iteration;
				$('#SaveForm').validationEngine();
			}
			
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.SaveForm.dispatch.value=target;
			}
			
			function searchvalidate(){
			<%  if(request.getAttribute("save")!=null){
					if(request.getAttribute("save").equals("search")){%>
						document.SaveForm.add.disabled=false;
						document.SaveForm.Assign.disabled=true;
						document.SaveForm.update.disabled=false;
			<%      }else{%>
							document.SaveForm.update.disabled=true;
							document.SaveForm.Assign.disabled=false;
							document.SaveForm.add.disabled=false;       	 
					<%  }
				}%>
			}
			
			function validate(){
				var len =  document.getElementById("tbllength").value;
                   // alert(len);
                if(len!=0){
					//addRowToPTable();
                }else{
                    alert("Atleast add one row");
                return false;
                }
				var list = document.getElementById('transactionList').value; 
				if(list !=""){
					alert("Transactions Already Configured");
					return false;
				}else{
					var materialGroup ="";
					var freeOfCost ="";
					var tl = document.getElementById('tbllength').value;
					for(var i=1; i<=tl; i++){
						materialGroup = document.getElementById('materialGroup'+i).value;
						freeOfCost = document.getElementById('freeOfCost'+i).value;
						if(materialGroup==""){  
							alert(" Super Speciality is Required at line"+i);
							return false;
						}else if(freeOfCost==""){  
							alert(" Billing Type is Required at line"+i);
							return false;
						}  
					}
				}
				return true;
			}
			
			 function checkDuplicate(id,iteration){
				var tl = document.getElementById('tbllength').value;
				for(var i=1; i<=tl; i++){
					if(i!=iteration){
						var materialGrp ="";
						materialGrp = document.getElementById('materialGroup'+i).value;
						if(id!="" && materialGrp!=""){
							if(id==materialGrp){
								document.getElementById('materialGroup'+iteration).value="";
								alert(" Duplicate Super Speciality is at line"+i);
								return false;
							}
						}  
					}
					
				}
				return true;
			} 
			
			<% String str	=	"";	%>
			
			$(document).ready(function(){
				$("#SaveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");  %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Assign Role', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	}%>
				searchvalidate();
			<%	if(request.getAttribute("pricingMatrixvo")!=null){
					header =(MasterPricingMatrixHeaderTbl)request.getAttribute("pricingMatrixvo");
				}
				if(request.getAttribute("save")!=null){
					str=(String)request.getAttribute("save");
				}	%>
			});
			
			function resetValidation(){
				$('#SaveForm')[0].submit();
			}
			
			function removeValidations(){
				$('#patientCategory').addClass('validate[required]');
				$('#rateType').addClass('validate[required]');
				$('#materialGroup1').removeClass('validate[required]');
				$('#freeOfCost').removeClass('validate[required]');
				var tb	=	  document.getElementById("tbllength").value;
				var i
				for( i=0;i<=tb;i++){
					$('#materialGroup'+i).removeClass('validate[required]');
					$('#freeOfCost'+i).removeClass('validate[required]');
				}
			}
			function removeValidations1(){
				var tb	=	  document.getElementById("tbllength").value;
			//	alert("===="+document.getElementById("tbllength").value)
				var i
				for( i=0;i<=tb;i++){
					
					$('#freeOfCost'+i).addClass('validate[required]');
				}
			}
			function clearData(){
				document.getElementById("patientCategory").disabled=false;
				document.getElementById("rateType").disabled=false;
				
			}
		//Added by srikar for delete functionality
		 function deleteRecord(event) {
            var index= event;
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,position:"top",
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('rowDel' + index).onclick			=	function(){deleteRecord(index)};
						},
						Yes: function () {
							var length=document.getElementById('pricingMatrixTbl').rows.length-1;
							document.getElementById("pricingMatrixTbl").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								var j	=	i-1;
								document.getElementById('materialGroup'+i).id		=	'materialGroup' + j;
								document.getElementById('materialGroup'+j).name		=	'materialGroup' + j;
								/* document.getElementById('deptId'+i).id			    =	'deptId' + j;
								document.getElementById('deptId'+j).name		    =	'deptId' + j; */
								document.getElementById('freeOfCost'+i).id			=	'freeOfCost' + j;
								document.getElementById('freeOfCost'+j).name		=	'freeOfCost' + j;
                                document.getElementById('rowDel'+i).id			    =	'rowDel'+j;
								document.getElementById('rowDel'+j).name		    =	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=	function(event){deleteRecord(index)};
							}
							document.getElementById('tbllength').value		=	length-1;
							if(document.getElementById('tbllength').value == 0) {
								document.getElementById("pricingMatrixTbl").style.display ="none";
							}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('pricingMatrixTbl').value != 0){
							document.getElementById('rowDel' + index).onclick			=	function(event){deleteRecord(index)};
						}
					}
				});
		} 
			//End here
	
	function stateChangedDoc() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");
				var count			=	items.length;
				var i				=	0;
				var j				=	1;
				combo.options[0] 	= 	new Option('','');
				while(i < count) {				
					var m 			= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue!="" && stateValue == items[i+1]){
						combo.options[j].selected 	= 	true;
					}
					i 				= 	i + 2;
					j 				= 	j + 1;
				}
			}
			jQuery.unblockUI();
		}
	}
	     function refresh(){
				window.location.reload();
			    return false;
			}
			
		/* function getDepartmentListfromGroup(ccName,deptId) {
			if(deptId==""){
				return false;
			}
		fieldName 			= 	ccName;
		var dept			=	deptId;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url        	=   "ajaxAction.do?dispatch=getDepartmentListfromGroup&id="+dept;
			xmlHttp.onreadystatechange	=	stateChangedDocument;
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { border: 'none',
									padding: '10px',
									backgroundColor: '#000',
									'-webkit-border-radius': '10px',
									'-moz-border-radius': '10px',
									opacity: .5,
									color: '#fff'
								} });
		}
	} */

	function stateChangedDocument() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split("~");
				var count			=	items.length;
				var i				=	0;
				var j				=	1;
				combo.options[0] 	= 	new Option('','');
				while(i < count) {				
					var m 			= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue!="" && stateValue == items[i+1]){
						combo.options[j].selected 	= 	true;
					}
					i 				= 	i + 2;
					j 				= 	j + 1;
				}
				jQuery.unblockUI();
			}else{
				//alert('Department Not Done For Doctor');
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Episode', 
			            message:  'No department mapped to this super speciality', 
			            timeout:   3000 
			        });
			}
			//jQuery.unblockUI();
		}
	}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Pricing Matrix</h3>    
				</div>
				<form  id="SaveForm" name="SaveForm"  method="post"  action="pricingMatrixAction.do">
					
				<% int k=1;
				if(str.equals("search")){%>
				<table width="100%" height="94" align="center" >
						<tr>
							<td align="right" width="40%">Patient Category<span class="mandatory">*</span></td>							
							<td align="left">
								<select id="patientCategory" name="patientCategory" disabled style="text-transform:uppercase;width:auto" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getPatientCategoryList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										int id = 0;
										String desc = "";int patCatId=0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												    id = Integer.parseInt(listOfIds.get(i).toString());
												    desc 		= 	ht.get(id).toString();
												    if(header.getMasterPatientcategoryTbl()!=null){
														patCatId	=	header.getMasterPatientcategoryTbl().getPatientCategoryId();
													}
												    if(id==patCatId){%>
														<option  selected="true" value="<%=id%>" > <%=desc%></option>
		<% 											}else {%>
														<option value="<%=id%>" > <%=desc%></option>
		<%											}
												} 
											}
										} catch(Exception e){ e.printStackTrace();}    %>  
								</select>
							</td>
							<td align="left" width="40%"><input name="clear" type="button" value="Clear" onclick="clearData();"/></td>
						</tr>
						<tr>
							<td align="right" width="40%">Rate Type<span class="mandatory">*</span></td>							
							<td align="left">
								<select id="rateType" name="rateType" disabled style="text-transform:uppercase;width:auto" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getRateTypeList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										int id = 0;
										String desc = "";int rateTypeId=0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(header.getMasterRateTypeTbl()!=null){
														rateTypeId	=	header.getMasterRateTypeTbl().getRateTypeId();
												}
						                            if(id==rateTypeId){%>
														<option  selected="true" value="<%=id%>" > <%=desc%></option>
		<% 											}else {%>
														<option value="<%=id%>" > <%=desc%></option>
		<%											}
												} 
											}
										} catch(Exception e){ e.printStackTrace();}    %>  
								</select>
							</td>
							<td></td>
						</tr>
						<tr>
							<td align="right"  width="60%" colspan="3"><input name="Search" type="submit" value="Search" onclick="set('search');removeValidations();"/></td>
						</tr>
					</table>
					<div style="width:100%;"> 
						<table name="pricingMatrixTbl" id="pricingMatrixTbl" width="100%" border="0">
							<tr class="hder">
								<th scope="col" style="width:auto">Super Speciality<span class="mandatory">*</span></th>
								<!-- <th scope="col" style="width:auto">Department</th> -->
								<th scope="col" style="width:auto">Billing Type<span class="mandatory">*</span></th>
								<th scope="col" style="width:auto">Delete</th>
							</tr>  
					<%  
					if(request.getAttribute("pricingMatrixItems")!=null){
						Hashtable ht= util.getMasterServiceMaterialGroupList();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Hashtable ht1= util.getDepartmentList();
						ArrayList listOfIds1 =(ArrayList)ht1.get("Ids");
						ArrayList rolelist=null;
						rolelist = (ArrayList)request.getAttribute("pricingMatrixItems");
						MasterPricingMatrixItemTbl items = null;
						Iterator listIt = rolelist.iterator();
						while(listIt.hasNext()){
							items = (MasterPricingMatrixItemTbl)listIt.next();%>
							
							<tr>
								<td>	
									<select id="materialGroup<%=k%>" name="materialGroup<%=k%>" class="input_field_mdropdown validate[required];" style="width: 200px;" onchange="checkDuplicate(this.value,<%=k%>);">
										<option value="">Select</option>
									<% try{
										
										int id=0; String desc="";Long grpid =0l;
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(items.getMasterMaterialGroupSpTbl()!=null && items.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null){
												grpid = items.getMasterMaterialGroupSpTbl().getMaterialGroupSpId();
											}
											if(grpid==id){ %>
												<option value="<%=id%>" selected> <%=desc%></option>
											<%}else{%> 
												<option value="<%=id%>" > <%=desc%></option>
									<%		  }
										}
										}catch(Exception ex){ex.printStackTrace();}  %>
									</select> 	
								</td>
								<%-- <td>	
									<select id="deptId<%=k%>" name="deptId<%=k%>" class="input_field_mdropdown validate[optional];" style="display:none;width: 200px;" onchange="checkDuplicate(this.value,<%=k%>);">
										<option value="">Select</option>
									<% try{
										
										int id=0; String desc="";int deptid =0;
										for(int i=0;i<listOfIds1.size();i++){
											id = Integer.parseInt(listOfIds1.get(i).toString());
											desc = ht1.get(id).toString();
											if(items.getMasterDepartmentTbl()!=null && items.getMasterDepartmentTbl().getDeptId()!=null){
												deptid = items.getMasterDepartmentTbl().getDeptId();
											}
											if(deptid==id){ %>
												<option value="<%=id%>" selected> <%=desc%></option>
											<%}else{%> 
												<option disabled value="<%=id%>" > <%=desc%></option>
									<%		  }
										}
										}catch(Exception ex){ex.printStackTrace();}  %>
									</select> 	
								</td> --%>
								<td> 
								 <select  id="freeOfCost<%=k%>" name="freeOfCost<%=k%>" class="input_field_mdropdown validate[requried]">            
								 <option value="" >Select</option>
								<%if(items.getBillingType()!=null && !items.getBillingType().equals("") && items.getBillingType().equals("Free of Cost")){%>
									<option value="Free of Cost" selected >Free of Cost</option>
								    <option value="On Payment">On Payment</option>	
								<%}else if(items.getBillingType()!=null && !items.getBillingType().equals("") && items.getBillingType().equals("On Payment")){%>
								    <option value="Free of Cost">Free of Cost</option>
								    <option value="On Payment" selected>On Payment</option>	
								<%}else{%>
								    <option value="Free of Cost">Free of Cost</option>
								    <option value="On Payment">On Payment</option>	
								<%}%>
																			
								 </select>
								</td>
								<td>
									<input type="hidden" name="hdrId" value="<%=items.getMasterPricingMatrixHeaderTbl().getPricingMatrixHeaderId()%>"/>
									<input type="hidden" name="ID<%=k%>" value="<%=items.getPricingMatrixItemId()%>" />
									<input type="hidden" name="transaction" id="transaction" value=""/>
								</td>
							</tr>
					<% k++; }
						}%>
						</table>
					</div>

			<%  }else{ %>
			<table width="100%" height="94" align="center" >
						<tr>
							<td align="right" width="40%">Patient Category<span class="mandatory">*</span></td>							
							<td align="left">
								<select id="patientCategory" name="patientCategory" style="text-transform:uppercase;width:auto" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getPatientCategoryList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										int id = 0;
										String desc = "";int patCatId=0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												    id = Integer.parseInt(listOfIds.get(i).toString());
												    desc 		= 	ht.get(id).toString();
												    if(header.getMasterPatientcategoryTbl()!=null){
														patCatId	=	header.getMasterPatientcategoryTbl().getPatientCategoryId();
													}
												    if(id==patCatId){%>
														<option  selected="true" value="<%=id%>" > <%=desc%></option>
		<% 											}else {%>
														<option value="<%=id%>" > <%=desc%></option>
		<%											}
												} 
											}
										} catch(Exception e){ e.printStackTrace();}    %>  
								</select>
							</td>
							<td align="left" width="40%"><input name="clear" type="button" value="Clear" onclick="clearData();"/></td>
						</tr>
						<tr>
							<td align="right" width="40%">Rate Type<span class="mandatory">*</span></td>							
							<td align="left">
								<select id="rateType" name="rateType" style="text-transform:uppercase;width:auto" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getRateTypeList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										int id = 0;
										String desc = "";int rateTypeId=0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(header.getMasterRateTypeTbl()!=null){
														rateTypeId	=	header.getMasterRateTypeTbl().getRateTypeId();
												}
						                            if(id==rateTypeId){%>
														<option  selected="true" value="<%=id%>" > <%=desc%></option>
		<% 											}else {%>
														<option value="<%=id%>" > <%=desc%></option>
		<%											}
												} 
											}
										} catch(Exception e){ e.printStackTrace();}    %>  
								</select>
							</td>
							<td></td>
						</tr>
						<tr>
							<td align="right"  width="60%" colspan="3"><input name="Search" type="submit" value="Search" onclick="set('search');removeValidations();"/></td>
						</tr>
					</table>
				<div style="width:100%;">
						<table name="pricingMatrixTbl" id="pricingMatrixTbl" width="100%" border="0">
							<tr class="hder">
								<th>Super Speciality<span class="mandatory">*</span></th>
								<!-- <th>Department</th> -->
								<th>Billing Type<span class="mandatory">*</span></th>
								<th>Delete</th>
							</tr>
						</table>
					</div>
			<%	}%>
					<table width="100%" border="0">
						<tr>
							<td align="right" colspan="2">
								<input type="button" name="add" value="Add Row" onclick="addRowToPTable()" />
								<input type="submit" name="Assign"  value="Save" class="addPointerEvents" onclick="set('save');return validate();" />
								<input type="submit" name="update" id="update" value="Update" disabled="true" class="addPointerEvents" onclick="set('update'); removeValidations1();"/>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
							</td>
						</tr>

					</table>
					<% if(str.equals("search")){%>
						<input type="hidden" name="tbllength" id="tbllength" value="<%=k-1%>"/>
					<%}else{%>
						<input type="hidden" name="tbllength" id="tbllength" value=""/>
					<%}%>
						<input type="hidden" name="dispatch" id="dispatch" />
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						<input type="hidden" name="row" id="row" value=""/>
				</form>
			</div> 
		</div> 		
	</body>
