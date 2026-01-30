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
<%	ArrayList list=new ArrayList();
	if(request.getAttribute("list")!=null){
		list =(ArrayList)request.getAttribute("list");
	}%>
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>
<jsp:useBean id="rbean" class="com.cgsl.neura.bean.RequestForQuotationTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script language="javascript" type="text/javascript">

			$(function() {
			   $('#rfqDate').datepicker({ 
					minDate: 0,
					dateFormat: 'dd/mm/yy',
				});
				$('#deadDate').datepicker({ 
				 	minDate: 0,
					dateFormat: 'dd/mm/yy',
				});
			});
			
			var rowValue=0;
			function addRowToPTable() {
				var mlastRow=document.getElementById('pr1').rows.length;
				var tbl = document.getElementById('pr1');
				var lastRow = tbl.rows.length-1;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				var cell11 = row.insertCell(0);
				var textNode = document.createTextNode(iteration);
				cell11.appendChild(textNode);
				var cell0 = row.insertCell(1);
				var el0 = document.createElement('input');
				el0.type = 'Checkbox';
				el0.name = 'line' + iteration;
				el0.id = 'line' + iteration;
				cell0.appendChild(el0);
				el0.checked='checked';
				// create a new cell --1
				var cell1 = row.insertCell(2);
				var el1 = document.createElement('SELECT') ;
				el1.name = 'acctAssgn' + iteration;
				el1.id = 'acctAssgn' + iteration;
				el1.className="input_field_mdropdown";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el1.options.add(objOption);
		<% 		try{
					Hashtable ht= ut.getAccountAssingmentList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el1.options.add(objOption1);
		<% 		} }catch(Exception ex){ex.printStackTrace();} %> 
				el1.onchange=function(){accountItemValidation(iteration)};
				cell1.appendChild(el1); 
				// create a new cell  --2
				var cell2 = row.insertCell(3);
				var el2 = document.createElement('SELECT') ;
				el2.name = 'itemCat' + iteration;
				el2.id = 'itemCat' + iteration;
				el2.className="input_field_mdropdown";
				var objOption2 = document.createElement('option') ;  
				objOption2.text="Select"; 
				objOption2.value="";
				el2.options.add(objOption2);
		<% 		try{
					Hashtable ht= ut.getItemCatgList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=desc%>"; 
					objOption1.value="<%=id%>";
					el2.options.add(objOption1);
		<% 		} }catch(Exception ex){ex.printStackTrace();} %> 
				el2.onchange=function(){accountItemValidation(iteration);};
				cell2.appendChild(el2);
				// create a new cell   --3
				var cell3 = row.insertCell(4);
				var el3 = document.createElement('input');
				el3.type = 'text';
				el3.name = 'matId' + iteration;
				el3.id = 'matId' + iteration;
				el3.className="input_field_small";
				el3.size = 11;
				el3.onblur=function(){getMaterialStoreCheck(this.value,iteration,'matGrp'+iteration);getUOM(this.value,iteration, 'matGrp'+iteration)};
				el3.maxLength=10;
				cell3.appendChild(el3); 
				var el31 = document.createElement('input');
				el31.type = 'button';
				el31.name	= 'matbutton'+iteration;
				el31.id = 'matbutton'+iteration;
				//el31.setAttribute();
				el31.value= '....';
				var url='materialSFS.jsp?lno='+iteration;
				el31.onclick= function (){targetWin = window.open(url,'123','width=750,height=300');targetWin.focus();};
				cell3.appendChild(el31); 
				// create a new cell   --4
				var cell4 = row.insertCell(5);
				var el41 = document.createElement('input');
				el41.type = 'text';
				el41.name = 'matDesc' + iteration;
				el41.id = 'matDesc' + iteration;
				el41.className="input_field_small";
				el41.size = 11;
				cell4.appendChild(el41);
				// create a new cell   --5
				var cell5 = row.insertCell(6);
				var el5 = document.createElement('input');
				el5.type = 'text';
				el5.name = 'quantity' + iteration;
				el5.id = 'quantity' + iteration;
				el5.className="input_field_small validate[required,custom[onlyNumbers]]";
				cell5.appendChild(el5);
			   // create a new cell  --6
				var cell6 = row.insertCell(7);
				var el6 = document.createElement('SELECT') ;
				el6.name = 'unitOfMeas' + iteration;
				el6.id = 'unitOfMeas' + iteration;
				el6.className="input_field_mdropdown";
				var objOption4 = document.createElement('option') ;  
				objOption4.text="Select"; 
				objOption4.value="";
				el6.options.add(objOption4); 
		<% 		try{
					Hashtable ht= ut.getUOMList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el6.options.add(objOption1);
		<% 		} }catch(Exception ex){ex.printStackTrace();} %> 
				cell6.appendChild(el6);
				// create a new cell   --7
				var cell7 = row.insertCell(8);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'delDate' + iteration;
				el7.id = 'delDate' + iteration;
				el7.className="input_field_small validate[optional,custom[custdate],future[now]] text-input datepicker";
				el7.size = 11;
				//var el7a= document.createElement('img');
				//el7a.src='img/calender.jpg';
				//el7a.onclick=function (){ShowCalendar(document.getElementById(el7.name),1900,2030,'dd/mm/yyyy')};  
				//el7a.onclick=function (){ShowCalendar(document.getElementById(el7.name),1900,2030,'dd/mm/yyyy')};  
				cell7.appendChild(el7);
				//cell7.appendChild(el7a);
				// create a new cell  --8
				var cell8 = row.insertCell(9);
				var el8 = document.createElement('SELECT') ;
				el8.name = 'matGrp' + iteration;
				el8.id = 'matGrp' + iteration;
				el8.className="input_field_mdropdown";
				var objOption6 = document.createElement('option') ;  
				objOption6.text="Select"; 
				objOption6.value="";
				el8.options.add(objOption6); 
		<% 		try{
					Hashtable ht= ut.getServiceMaterialGroupList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el8.options.add(objOption1);
		<% 		} }catch(Exception ex){ex.printStackTrace();} %> 
				cell8.appendChild(el8);
				// create a new cell  --9
				var cell9 = row.insertCell(10);
				var el9 = document.createElement('SELECT') ;
				el9.name = 'location' + iteration;
				el9.id = 'location' + iteration;
				el9.className="input_field_mdropdown";
				var objOption10 = document.createElement('option') ;  
				objOption10.text="Select"; 
				objOption10.value="";
				el9.options.add(objOption10); 
		<% 		try{
					Hashtable ht= ut.getLocationList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option');  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el9.options.add(objOption1);
		<% 		} }catch(Exception ex){ex.printStackTrace();} %> 
				el9.onchange=function(){getServiceWithLocation(this.value,'location',iteration,document.getElementById('purUnit').value)};
				cell9.appendChild(el9);
				// create a new cell --10
				var cell10 = row.insertCell(11);
				var el10 = document.createElement('SELECT') ;
				el10.name = 'store' + iteration;
				el10.id = 'store' + iteration;
				el10.className="input_field_mdropdown";
				var objOption12 = document.createElement('option');  
				objOption12.text="Select"; 
				objOption12.value="";
				el10.options.add(objOption12);
		<% 		try{
				 Hashtable ht= ut.getStoresList();
				 ArrayList listOfIds =(ArrayList)ht.get("Ids");
				 int id=0; String desc="";
				 for(int i=0;i<listOfIds.size();i++){
					id = Integer.parseInt(listOfIds.get(i).toString());
					desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el10.options.add(objOption1);
		<% 		} }catch(Exception ex){ex.printStackTrace();} %> 
				el10.onchange=function(){getStoreCheck(el3.value, iteration,'matGrp'+iteration)};
				cell10.appendChild(el10);
				document.reqforQtnDisplay.tablelength.value=lastRow  
				dynCalendar(iteration);
				//alert("length "+lastRow);
			}
			function getMaterialIdFromMaterialSFS(id,lineNo,name) {
				document.getElementById('matId'+lineNo).value 	=	id;
				document.getElementById('matDesc'+lineNo).value=name;
				document.getElementById('matId'+lineNo).focus();
			}
			function dynCalendar(num) {				
				$('#delDate'+num).datepicker({ 
					 	minDate:0,
						dateFormat: 'dd/mm/yy',
				   });
			}function mandatory(){
				var documentId= document.getElementById("documentId").value;
				if(documentId==""){
					alert(" Enter PR No");
					document.getElementById("documentId").focus();
					return false;
				}
			}
			function datecheck(){
				var a;
				if(document.reqforQtnDisplay.tablelength.value!="")
					a=document.reqforQtnDisplay.tablelength.value;
				var list=<%=list.size()%>;
				if(list!="" || list!=0)
					a=list;
				var flag=true;
				for(var i=1;i<=a;i++){
					var date1=document.reqforQtnDisplay.deadDate.value;
					var date2=document.getElementById('delDate'+i).value;
					if(date1!="" && date2==""){
						alert("Enter Delivery Date");
						document.getElementById('delDate'+i).focus();
						return false;
					}
					if(date2!="" && date1==""){
						alert("Enter Deadline Date");
						document.reqforQtnDisplay.deadDate.focus();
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
					day2=date2array[0]-1;
					month2=date2array[1];
					year2=date2array[2];
					var date11=new Date(year1,month1-1,day1);
					var date22=new Date(year2,month2-1,day2);
					var today=new Date();
					if (date11.getTime()>date22.getTime()){
						alert("Delivery Date should be greater than Deadline Date for Line Item "+i);
						return false;
					}
				}
				return true;
			}
			function viewHistory(){
				var value=document.getElementById('rfqId').value;
				targetWin = window.open('changeHistory.jsp?name=RFQ ID&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
			function RemoveLastRow(){
				var tbl=document.getElementById('pr1');
				var mlastRow=document.getElementById('pr1').rows.length-1;
				if(rowValue!=0){
					if(mlastRow >=2) {
						var r=confirm("Are you sure!To delete the row");
						if(r==true ) {
							tbl.deleteRow(rowValue);
							rowValue =0;
							var count = parseInt(document.getElementById("tablelength").value);
							count =parseInt(count) - 1;
							document.getElementById("tablelength").value = count;
						}
					}
				}else 
				   alert("please select a row");
			}
			function set1(target){
				document.reqforQtnDisplay.dispatch.value=target;
			}
			function set(target){
				
				if(document.getElementById("vendor").value==""){
					alert(" Select Vendor");
					document.getElementById("vendor").focus();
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
				if(document.getElementById("buyGrp").value==""){
					alert("Select Buying Group");
					document.getElementById("buyGrp").focus();
					return false;
				}
				if(document.getElementById("deadDate").value==""){
					alert("Enter Deadline Date");
					document.getElementById("deadDate").focus();
					return false;
				}
				if(!datecheck())
					return false;
				if(document.reqforQtnDisplay.tablelength.value!=""){
					a=document.reqforQtnDisplay.tablelength.value;
				}else{
					var list=<%=list.size()%>;
					if(list!="" || list!=0)
						a=list;
				}
				for(var i=1;i<=a;i++){
					if(document.getElementById("line"+i)!=null){
						if(document.getElementById("matId"+i).value==""){
							alert("Enter Material ID");
							document.getElementById("matId"+i).focus();
							return false;
						}
						if(document.getElementById("quantity"+i).value==""){
							alert("Enter Quantity");
							document.getElementById("quantity"+i).focus();
							return false;
						}
						if(document.getElementById("delDate"+i).value==""){
							alert("Enter Delivery Date");
							document.getElementById("delDate"+i).focus();
							return false;
						}
						if(document.getElementById("location"+i).value==""){
							alert("Select Location");
							document.getElementById("location"+i).focus();
							return false;
						}
						if(document.getElementById("store"+i).value==""){
							alert("Select Store");
							document.getElementById("store"+i).focus();
							return false;
						}
					}
				}
				var formStatus 		= 	$('#reqforQtnDisplay').validationEngine('validate');
				if(formStatus) {
					document.reqforQtnDisplay.dispatch.value=target;
					return true;
				} else {
					return false;
				}
			}
			function checkVendor(detail){
				if(detail=='serviceEntity'){
					if(document.getElementById('vendor').value==""){
						alert("First select Vendor");
						document.getElementById('serviceEntity').value="";
					}else{
						if(document.getElementById('serviceEntity').value!="")
							//onchange="getPurchaseUnitFromVendor(document.getElementById('vendor').value,'purUnit');"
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
			function MM_openBrWindow2(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function GetValueFromChild2(myValue){
				document.getElementById('rfqId').value = myValue;
				document.getElementById('rfqId').focus();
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
			$(document).ready(function () {
			$("#reqforQtnDisplay").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status")!=null){
					String msg=(String)request.getAttribute("status");%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'REQUEST FOR QUOTATION DISPLAY', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		}	if(list.size() >0) {	%>
						document.getElementById("rfqId").readOnly = true;
						document.getElementById("rfqsearch").style.display="none";
		<%		}	
		
		%>
			});
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Update Request For Quotation</h3>    
            </div>
			<FORM name="reqforQtnDisplay" id="reqforQtnDisplay" method="post" action="displayRequestforQuotation.do">
				<table width="100%">
					<tbody>
	<%					SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat tsdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
						String rfqDate="";
						String collectiveNo="";
						String deadLineDate="";
						String time="";
						String docId="";
						String transId="";
						String genBy="";
						if(request.getAttribute("bean")!=null){
							rbean=(RequestForQuotationTbl)request.getAttribute("bean");
							rfqDate=sdf.format(rbean.getGeneratedDate());
							deadLineDate=sdf.format(rbean.getDeadlineDate());
							if(rbean.getCollectiveNo()!=null){
								collectiveNo=rbean.getCollectiveNo();
							}
							time=tsdf.format(rbean.getGeneratedTime());
							docId=rbean.getDocumentId();
							transId=rbean.getTransactionId();
							genBy=rbean.getGeneratedBy();
						}
						String rfqId="";
						if(request.getAttribute("name")!=null){	
							Enumeration e=(Enumeration)request.getAttribute("name");
							e=request.getParameterNames();
							for(;e.hasMoreElements();){
								String name=(String)e.nextElement();
								if(name.equals("rfqId"))
									rfqId=request.getParameter(name);
								}
						}%>
						<tr>   
							<td width=50%  colspan="2" align=center >RFQ No.<span class="mandatory">*</span>
								<input type="text" id="rfqId" name="rfqId" class="input_field_medium" value="<%= rfqId%>" maxLength="14" />
								<input type="button" id="rfqsearch"  name="rfqsearch" value="...." onclick="MM_openBrWindow2('rfqSearch.jsp?lno=0','123','width=850,height=650')"/> &nbsp;&nbsp;
								<input type="submit" id="search" name="search"  value="Display" onclick=" set1('displayRfq');"/></td>
						</tr>
						<tr >
							<td align=right>Vendor<span class="mandatory">*</span></td>
							<td ><select id="vendor" name="vendor" class="input_field_mdropdown" onchange="getServiceEntityFromVendor(this.value,'serviceEntity')">	
									<option  value="">Select...</option>		
	<% 								try{
										Hashtable ht= ut.getVenderList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";String vendId="";
										if(rbean.getMasterVendorTbl()!=null){
											vendId=rbean.getMasterVendorTbl().getVendorId();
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
								</select></td>
							<td align=left >Buying Group<span class="mandatory">*</span></td>
							<td > <select id="buyGrp" name="buyGrp" class="input_field_mdropdown">	
									<option  value="">Select...</option>		
					<% 				try{
										Hashtable ht= ut.getBuyingGroupList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";int buyGroupId=0;
										if(rbean.getMasterBuyingGroupTbl()!=null){
											buyGroupId=rbean.getMasterBuyingGroupTbl().getBuyingGroupId();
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
									if(rbean.getMasterServiceEntityTbl()!=null){
										serId=rbean.getMasterServiceEntityTbl().getServiceEntityId();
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
							</select></td>
							<td align=left >Collective No.</td>
							<td>  <input type="text" id="collNo" name="collNo" class="input_field_small" maxLength="6" value="<%=collectiveNo%>" /></td>	
						</tr>		
						<tr >
							<td align=right >Purchasing Unit<span class="mandatory">*</span></td>
							<td>
								<select id="purUnit" name="purUnit" class="input_field_mdropdown" onchange="checkVendor('purUnit');">	
								<option  value="">Select...</option>			
					<% 			try{
									Hashtable ht= ut.getPurchaseUnitList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int purId=0;
									if(rbean.getMasterPurchaseUnitTbl()!=null){
										purId=rbean.getMasterPurchaseUnitTbl().getPurchaseUnitId();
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
							<td align=left>Deadline Date <span class="mandatory">*</span></td>
							<td> <input type="text" name="deadDate" id="deadDate" class="input_field_small" value="<%=deadLineDate%>" size="10"></td>
						</tr>
						<tr >
							<td align=right >RFQ Date<span class="mandatory">*</span></td>
							<td> <input type="text" name="rfqDate" id="rfqDate" class="input_field_small" value="<%=rfqDate%>" size="10" ></td>	
							<td></td>
							<td></td>
						</tr>
      				</tbody>
						<input type="hidden" id="documentId" name="documentId" value="<%=docId%>"/>
						<input type="hidden" id="transactionId" name="transactionId" value="<%=transId%>"/>
						<input type="hidden" id="time" name="time" value="<%=time%>"/>
						<input type="hidden" id="genBy" name="genBy" value="<%=genBy%>"/>
				</table>
				<table id="pr1" width="100%" border="0">
					<tbody>
			<%	if(request.getAttribute("empty")==null){
					int i=0;
					if(list.size()>0 ){	%>	
						<tr class="hder">
							<th colspan=2>S.No</th>
							<th>Acct Assign</th>
							<th>Item Category</th>
							<th>Material Id</th>
							<th>Material Description</th>
							<th>Quantity</th>
							<th>Order Unit</th>
							<th>Delivery Date</th>
							<th>Material Group </th>
							<th>Location</th>
							<th>Store</th>
						</tr>
		<%				Iterator it = list.iterator();
						while(it.hasNext()){
							RequestForQuotationItemTbl bean= (RequestForQuotationItemTbl)it.next();
							i++;
							String delivaryDate=sdf.format(bean.getDeliveryDate());
							int quantity=bean.getQuantity();
							int itemCat=0;
							if(bean.getMasterItemCategoryTbl()!=null){
								itemCat=bean.getMasterItemCategoryTbl().getItemCategoryId();
							}%>
						<tr>
							<input type="hidden" name="rfq" value="<%=bean.getRequestForQuotationTbl().getRfqId() %>" />
							<input type="hidden" name="lineNo<%=i%>" value="<%=bean.getLineItemNo() %>" />
							<td><%=i%></td>
							<td><input type="checkbox" checked name="line<%=i%>" id="line<%=i%>" /></td>
							<td>
							<%		if(itemCat==1001){%>
								<select id="acctAssgn<%=i%>" name="acctAssgn<%=i%>" disabled class="input_field_mdropdown" onchange="accountItemValidation(<%=i%>);">	
							<%		}else{%>
								<select id="acctAssgn<%=i%>" name="acctAssgn<%=i%>" class="input_field_mdropdown" onchange="accountItemValidation(<%=i%>);">	
							<%		}%>		
									<option  value="">Select</option>
									<% try{
											Hashtable ht= ut.getAccountAssingmentList();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											int id=0; String desc="";int accAssignId=0;
											if(bean.getMasterAccountAssignmentTbl()!=null){
												accAssignId=bean.getMasterAccountAssignmentTbl().getAccountAssignmentId();
											}
											for(int i1=0;i1<listOfIds.size();i1++){
												id = Integer.parseInt(listOfIds.get(i1).toString());
												desc = ht.get(id).toString();
												if(id==accAssignId){%>
													<option value="<%=id%>"  selected> <%=desc%></option>
									<%			}else{%>
													<option value="<%=id%>"  > <%=desc%></option>
									<% 			}
											}}catch(Exception ex){ex.printStackTrace();} %>	
								</select>	
							</td>
							<td>
								<select id="itemCat<%=i%>" name="itemCat<%=i%>" class="input_field_mdropdown" onchange="accountItemValidation(<%=i%>);">
								<option  value="">Select</option>
							<% 	try{
									Hashtable ht= ut.getItemCatgList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int itemCatId=0;
									if(bean.getMasterItemCategoryTbl()!=null){
										itemCatId=bean.getMasterItemCategoryTbl().getItemCategoryId();
									}
									for(int i2=0;i2<listOfIds.size();i2++){
										id = Integer.parseInt(listOfIds.get(i2).toString());
										desc = ht.get(id).toString();
									if(id==itemCatId){%>
										<option value="<%=id%>"  selected> <%=desc%></option>
							<%		}else{%>
										<option value="<%=id%>"  > <%=desc%></option>
							<% 		}
								}}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td>
							<%int matId=0;String matDesc="";
							if(bean.getMsMatServiceHeaderSpTbl()!=null){
								matId=Integer.parseInt(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
								matDesc=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
							}
							%>
							<td>
							<%if(!bean.getRequestForQuotationTbl().getDocumentId().equals("")){%>
								<%=matId %><input type="hidden" class="input_field_small" readonly id="matId<%=i%>" name="matId<%=i%>" size="10" value="<%=matId %>" onblur="getMaterialStoreCheck(this.value,<%=i%>,'matGrp<%=i%>');getUOM(this.value, <%=i%>, 'matGrp<%=i%>');" />
							<%}else{%>
								<input type="text" readonly id="matId<%=i%>" class="input_field_small" name="matId<%=i%>" size="10" value="<%=matId%>" onblur="getMaterialStoreCheck(this.value,<%=i%>,'matGrp<%=i%>');getUOM(this.value, <%=i%>, 'matGrp<%=i%>');" />
							<%}%>
							</td>
							<td><%if(!bean.getRequestForQuotationTbl().getDocumentId().equals("")){%>
							<%=matDesc %><input type="hidden" readonly id="matDesc<%=i%>" name="matDesc<%=i%>" size="25" value="<%=matDesc%>"/>
							<%}else{%>
								<input type="text" readonly id="matDesc<%=i%>" name="matDesc<%=i%>" class="input_field_medium" size="25" value="<%=matDesc%>"/>
							<%}%>
							</td>
							<td><input type="text" id="quantity<%=i%>" name="quantity<%=i%>" class="input_field_small validate[required,custom[onlyNumbers]]" maxlength="8" size="8" maxlength="8" value="<%=bean.getQuantity() %>" onKeyPress="return validateIntegerFields(event)"/></td>
							<td>
								<select id="unitOfMeas<%=i%>" name="unitOfMeas<%=i%>" class="input_field_mdropdown">
							<%	 try{
									Hashtable ht= ut.getUOMList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int uomId=0;
									if(bean.getMasterUomTbl()!=null){
										uomId=bean.getMasterUomTbl().getUomId();
									}
									for(int i3=0;i3<listOfIds.size();i3++){
										id = Integer.parseInt(listOfIds.get(i3).toString());
										desc = ht.get(id).toString();
									if(id==uomId){%>
										<option value="<%=id%>"  selected> <%=desc%></option>
							<%		}}}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td><script>$(function(){
								$(function() {
								   $('#delDate<%=i%>').datepicker({ 
									  minDate: 0,
										dateFormat: 'dd/mm/yy',
										
								   });
								});
							});//]]></script>
							<td><input type="text" name="delDate<%=i%>" id="delDate<%=i%>" class="input_field_small validate[optional,custom[custdate],future[now]] text-input datepicker" size="10" value="<%=delivaryDate%>"/></td>
							<td>
								<select id="matGrp<%=i%>" name="matGrp<%=i%>" class="input_field_mdropdown">
							<% 	try{
									Hashtable ht= ut.getServiceMaterialGroupList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";long serMatGrp=0;
									if(bean.getMasterMaterialGroupSpTbl()!=null){
										serMatGrp=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId();
									}
									for(int i4=0;i4<listOfIds.size();i4++){
									id = Integer.parseInt(listOfIds.get(i4).toString());
									desc = ht.get(id).toString();
									if(id==serMatGrp){%>
										<option value="<%=id%>"  selected> <%=desc%></option>
							<%		}}}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td>
							<td>
								<select id="location<%=i%>" name="location<%=i%>" class="input_field_mdropdown" onchange="getServiceWithLocation(this.value,'location',<%=i%>,document.getElementById('purUnit').value)">
									<option  value=""></option>>		
							<% 		try{
										Hashtable ht= ut.getLocationList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";int locId=0;
										if(bean.getMasterLocationTbl()!=null){
											locId=bean.getMasterLocationTbl().getLocationId();
										}
										for(int i5=0;i5<listOfIds.size();i5++){
										id = Integer.parseInt(listOfIds.get(i5).toString());
										desc = ht.get(id).toString();
										if(id==locId){%>
											<option value="<%=id%>"  selected> <%=desc%></option>
							<%			}else{%>
											<option value="<%=id%>"  > <%=desc%></option>
							<% 			}
									}}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td>
							<td>
								<select id="store<%=i%>" name="store<%=i%>" class="input_field_mdropdown" onchange="getStoreCheck(document.getElementById('matId<%=i%>').value, <%=i%>, 'matGrp<%=i%>')">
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
			<%			}%>
						<tr>
							<th class=tblFooters align=right  colSpan=13>
								<input id="CmdAdd" type="button" value="Add" onClick="addRowToPTable();" />&nbsp;
								<input type="submit" name="save" value="Update" onclick="return set('updateRfq'); ">&nbsp;<input type="button" value="View History" onClick="viewHistory()" ></th>
         				</tr>
			<%		}}%>
						
   &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					</tbody>
				</table>
				<input type="hidden" name="prTableLength" id="prTableLength" value=""/>
				<input type="hidden" name="tablelength" id="tablelength" value="<%=list.size()%>"/>
				<input type="hidden" name="dispatch" id="dispatch"/>
				<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
			</FORM>
		</div>
		</div>		
	</body>
</html>