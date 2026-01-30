<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.bean.StockReturnItemTbl"%>
<%@page import="com.cgsl.neura.bean.IndentIssueHeaderTbl"%>
<%@page import="com.cgsl.neura.bean.IndentHeaderTbl"%>
<%@page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.text.DateFormat"%>
<% Utility util = Utility.getInstance(); 
	StockReturnItemTbl returnBean	= null;
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<StockReturnItemTbl> returnBeanList = new ArrayList<StockReturnItemTbl>();
							%>
<jsp:useBean id="returnItemBean" class="com.cgsl.neura.bean.StockReturnItemTbl" scope="page" />

    <head>	
		<script>
			
		<%	TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);%>
			
	function loadValues() {
				<% if(request.getAttribute("returnBeanList") != null && !request.getAttribute("returnBeanList").equals("")) {
						System.out.println("pallaviiiiiiii");
						returnBeanList = (ArrayList<StockReturnItemTbl>)request.getAttribute("returnBeanList");
						System.out.println("returnBeanList123-----------"+returnBeanList.size());
						int ep = 1;
						String indentHeaderId	=	"";
						String fromStoreDesc	=	"";
						String toStoreDesc = "";
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
							document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
					<%	}
				for(StockReturnItemTbl returnItemBean1:returnBeanList){
						System.out.println("returnBeanList"+returnBeanList.size());
					if(returnItemBean1.getRecievedQty()==null ||Integer.parseInt(returnItemBean1.getReturnQuantity().toString())!=Integer.parseInt(returnItemBean1.getRecievedQty().toString())){
						if(returnItemBean1.getStockReturnHeaderTbl().getReturnHeaderId()!=null){ %>
							document.getElementById("returnId").value		=	'<%=returnItemBean1.getStockReturnHeaderTbl().getReturnHeaderId()%>';
							document.getElementById("returnId").readOnly = true;
					<%  }if(returnItemBean1.getStockReturnHeaderTbl().getMasterStoreTblforfromstore().getStoreDesc()!=null){ %>
								
								//document.getElementById("fromStore").value			=	'<%=returnItemBean1.getStockReturnHeaderTbl().getMasterStoreTblforfromstore().getStoreDesc()%>';
							$("#fromStore option[value='<%=returnItemBean1.getStockReturnHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("selected",true);
							$("#fromStore option[value!='<%=returnItemBean1.getStockReturnHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("disabled","disabled");
					<% 	}if(returnItemBean1.getStockReturnHeaderTbl().getMasterStoreTblfortostore().getStoreDesc()!=null){ %>								
								//document.getElementById("toStore").value			=	'<%=returnItemBean1.getStockReturnHeaderTbl().getMasterStoreTblfortostore().getStoreDesc()%>';
								$("#toStore option[value='<%=returnItemBean1.getStockReturnHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("selected",true);
								$("#toStore option[value!='<%=returnItemBean1.getStockReturnHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("disabled","disabled");
					<% 	}if(returnItemBean1.getStockReturnHeaderTbl().getRemarks()!=null){ %>								
								//document.getElementById("remarks").value			=	'<%=returnItemBean1.getStockReturnHeaderTbl().getRemarks()%>';
								document.getElementById("remarks").value='<%=returnItemBean1.getStockReturnHeaderTbl().getRemarks()%>';
								document.getElementById("remarks").readOnly = true;
								//$("#remarks option[value!='<%=returnItemBean1.getStockReturnHeaderTbl().getRemarks()%>']").attr("disabled","disabled");		
					<% 	}if(returnItemBean1.getStockReturnHeaderTbl().getRemarksByMainStore()!=null){ %>
								document.getElementById("remarks1").value='<%=returnItemBean1.getStockReturnHeaderTbl().getRemarksByMainStore()%>';
								document.getElementById("remarks1").readOnly = true;								
					<% }%>
						addRowToCrossMatchTbl();
						document.getElementById("returnItemId<%=ep%>").value		=	'<%=returnItemBean1.getReturnItemId()%>';
					<%	if(returnItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) {
						System.out.print("-----idddd------"+returnItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()); 	%>
							document.getElementById("materialID<%=ep%>").value = '<%=returnItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
							//document.getElementById("matId<%=ep%>").value = '<%=returnItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
							document.getElementById("materialID<%=ep%>").readOnly = true;
							getBatchByMaterialId(document.getElementById("materialID<%=ep%>").value,<%=ep%>);
					<% }if(returnItemBean1.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) {
						System.out.print("-----------"+returnItemBean1.getMsMatServiceHeaderSpTbl().getMaterialDesc());	%>
							document.getElementById("materialDesc<%=ep%>").value = '<%=returnItemBean1.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
							document.getElementById("materialDesc<%=ep%>").readOnly = true;
					<% }if(returnItemBean1.getUom() != null) { 	%>
							document.getElementById("uom<%=ep%>").value = '<%=returnItemBean1.getUom()%>';
							document.getElementById("uom<%=ep%>").readOnly = true;
					<% }if(returnItemBean1.getQuantityOnHand() != null) { 	%>
							document.getElementById("QtyonHand<%=ep%>").value = '<%=returnItemBean1.getQuantityOnHand()%>';
							document.getElementById("QtyonHand<%=ep%>").readOnly = true;
							
					<% }if(returnItemBean1.getReturnQuantity() != null) { 	%>
							document.getElementById("sentQty<%=ep%>").value = '<%=returnItemBean1.getReturnQuantity()%>';
							document.getElementById("sentQty<%=ep%>").readOnly = true;
					<% }if(returnItemBean1.getRecievedQty() != null) { 	%>
							document.getElementById("ReceivedQty<%=ep%>").value = '<%=returnItemBean1.getRecievedQty()%>';
							document.getElementById("ReceivedQty<%=ep%>").readOnly = false;
					<% }if(returnItemBean1.getRecievedQty() != null) { 	%>
							document.getElementById("pendingReceivedQty<%=ep%>").value = '<%=returnItemBean1.getReturnQuantity()-returnItemBean1.getRecievedQty()%>';
							document.getElementById("pendingReceivedQty<%=ep%>").readOnly = true;
					<% }
						ep++;
					}%>
					
			<%	} }%>
				
			}
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Returns Receive Screen', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
			});
			function calculateCheckedRowCount(i){
				var count = document.getElementById('checkedRowCount').value;
				if(document.getElementById('check'+i).checked){
					count = parseInt(count)+1;
				}else{
					count = parseInt(count)-1;
				}
				document.getElementById('checkedRowCount').value = count
			}
			function addRowToCrossMatchTbl(){
				var mlastRow=document.getElementById('materialTbl').rows.length-1;
				var tbl = document.getElementById('materialTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder');
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('');
					cell0.appendChild(textNode);
					
					//var cell1 = row.insertCell(1);
					//var textNode = document.createTextNode('Material ID');
					//cell1.appendChild(textNode);
					
					var cell1 = row.insertCell(1);
					var sp1 = document.createElement("span");
					sp1.className="mandatory";
					var sptxt1 = document.createTextNode("*");
					sp1.appendChild(sptxt1);
					var textNode = document.createTextNode('Material ID');
					cell1.className	=	"hder";
					cell1.appendChild(textNode);
					cell1.appendChild(sp1);
					
					var cell2 = row.insertCell(2);
					var sp2 = document.createElement("span");
					sp2.className="mandatory";
					var sptxt2 = document.createTextNode("*");
					sp2.appendChild(sptxt2);
					var textNode = document.createTextNode('Material Desc');
					cell2.className	=	"hder";
					cell2.appendChild(textNode);
					cell2.appendChild(sp2);
					
					var cell3 = row.insertCell(3);
					var sp3 = document.createElement("span");
					sp3.className="mandatory";
					var sptxt3 = document.createTextNode("*");
					sp3.appendChild(sptxt3);
					var textNode = document.createTextNode('uom');
					cell3.className	=	"hder";
					cell3.appendChild(textNode);
					cell3.appendChild(sp3);
					
					var cell4 = row.insertCell(4);
					var sp4 = document.createElement("span");
					sp4.className="mandatory";
					var sptxt4 = document.createTextNode("*");
					sp4.appendChild(sptxt4);
					var textNode = document.createTextNode('QtyonHand');
					cell4.className	=	"hder";
					cell4.appendChild(textNode);
					cell4.appendChild(sp4);
					
					
					var cell5 = row.insertCell(5);
					var sp5 = document.createElement("span");
					var sptxt5 = document.createTextNode("*");
					sp5.appendChild(sptxt5);
					var textNode = document.createTextNode('Batch No');
					cell5.className	=	"hder";
					cell5.appendChild(textNode);
					cell5.appendChild(sp5);
					
					
					var cell7 = row.insertCell(6);
					var sp7 = document.createElement("span");
					var sptxt7 = document.createTextNode("*");
					sp7.appendChild(sptxt7);
					var textNode = document.createTextNode('Sent Qty');
					cell7.className	=	"hder";
					cell7.appendChild(textNode);
					cell7.appendChild(sp7);
					
					var cell8 = row.insertCell(7);
					var sp8 = document.createElement("span");
					var sptxt8 = document.createTextNode("*");
					sp8.appendChild(sptxt8);
					var textNode = document.createTextNode('Received Qty');
					cell8.className	=	"hder";
					cell8.appendChild(textNode);
					cell8.appendChild(sp8);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
		}
		document.getElementById('matTblLength').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 = row.insertCell(0);
			var el0 = document.createElement('input');
			el0.type = 'checkbox';
			el0.name = 'check' + iteration;
			el0.id = 'check' + iteration;
			el0.checked = false;
			el0.onclick= function(){calculateCheckedRowCount(iteration)};
			var el0h = document.createElement('input');
			el0h.type = 'hidden';
			el0h.name = 'returnId' + iteration;
			el0h.id = 'returnId' + iteration;
			cell0.appendChild(el0);
			cell0.appendChild(el0h);
			
			var el1h = document.createElement('input');
			el1h.type = 'hidden';
			el1h.name = 'returnItemId' + iteration;
			el1h.id = 'returnItemId' + iteration;
			cell0.appendChild(el0);
			cell0.appendChild(el0h);
			cell0.appendChild(el1h);
			
			var cell1 = row.insertCell(1);
			var el1=document.createElement("input");
			el1.id="materialID"+iteration;
			el1.name="materialID"+iteration;
			var textNode = document.createTextNode(iteration);
			el1.appendChild(textNode);
			var el1h = document.createElement('input');
			el1h.type = 'hidden';
			el1h.name = 'returnId' + iteration;
			el1h.id = 'returnId' + iteration;
			cell1.appendChild(el1);
			cell1.appendChild(el1h);
			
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
			el4.name = 'QtyonHand' + iteration;
			el4.id = 'QtyonHand' + iteration;
			el4.setAttribute('class','validate[required]');
			cell4.appendChild(el4); 
			//cell4.appendChild(el5h);
			// create a new cell  --5
			
			var cell5 = row.insertCell(5);
			var el5 = document.createElement('SELECT');
			el5.type = 'text';
			el5.name = 'batchNo' + iteration;
			el5.id = 'batchNo' + iteration;
			el5.setAttribute('class','validate[required]');
			cell5.appendChild(el5); 
		
			// create a new cell  --6
		
			var cell6 = row.insertCell(6);
			var el6 = document.createElement('input');
			el6.type = 'text';
			el6.name = 'sentQty' + iteration;
			el6.id = 'sentQty' + iteration;
			el6.setAttribute('class','validate[required] ');
			cell6.appendChild(el6); 
			
			// create a new cell  --7
			var cell7 = row.insertCell(7);
			var el7 = document.createElement('input');
			el7.type = 'text';
			el7.name = 'ReceivedQty' + iteration;
			el7.id = 'ReceivedQty' + iteration;
			el7.setAttribute('class','validate[required] ');
			el7.onblur= function(){checkCondition(iteration)};
			cell7.appendChild(el7); 
			$("#returnBeanList").validationEngine();
			//pendingReceivedQty
			
			var cell8 = row.insertCell(8);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'pendingReceivedQty' + iteration;
			el8.id = 'pendingReceivedQty' + iteration;
			el8.setAttribute('class','validate[required] ');
			el8.onblur= function(){checkCondition(iteration)};
			cell8.appendChild(el8); 
			$("#returnBeanList").validationEngine();
			
		}
	}
	function getBatchByMaterialId(materialId,iteration){
			$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getBatchNoByMaterialId&id="+materialId+"&toStoreId="+document.getElementById('toStore').value,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,small){
						$.each(small, function(property, cheif) {
							if(property=="drugsArray"){
								if(cheif.length){
									$.each(cheif, function(s,data){
										var objOption1 	=	document.createElement('option') ;
										objOption1.text	=	data.batchNo+"-"+data.stock+"-"+data.mrp; 
										objOption1.value=	data.batchNo+"-"+data.stock+"-"+data.mrp;
										document.getElementById("batchNo"+iteration).options.add(objOption1);
										
										/*var objOption2 	=	document.createElement('option') ;
										alert("pallavi1+"+data.stock)
										objOption2.text	=	data.stock; 
										objOption2.value=	data.stock;  
										document.getElementById("stock"+iteration).options.add(objOption2);*/
										
										/*var objOption2 	=	document.createElement('option') ;
										alert("pallu"+data.mrp);
										objOption2.text	=	data.mrp; 
										objOption2.value=	data.mrp; 
										//document.getElementById("mrp"+iteration).value=data.mrp;
										document.getElementById("mrp"+iteration).options.add(objOption2);*/
										
									});	
								}
							}
							if(property=="status"){
								if(cheif!=null && cheif.length){
									$.each(cheif, function(s,data){
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Returns Receive Screen', 
											message:   data.status,
											timeout:   3000 
										});
									});	
								}
							}
						});	
					});
				}
			}
		});
	}
		function checkCondition(i){
			var sentQty= document.getElementById('sentQty'+i).value;
			var ReceivedQty=document.getElementById('ReceivedQty'+i).value;
			var pendingReceivedQty=document.getElementById('pendingReceivedQty'+i).value;
				if(ReceivedQty==0){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Receive Indent', 
							message:  'Return Quantity should not be zero or empty', 
							timeout:   3000 
						});
					return false;
				}else if(parseInt(ReceivedQty)> parseInt(pendingReceivedQty)  ){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Receive Indent', 
							message:  'please enter below or equal pendingReceivedQty', 
							timeout:   3000 
						});
					return false;
				}
		}
			function allCheckBox(){
				  var matTblLength = document.getElementById("matTblLength").value
				  for(var i=1;i<=matTblLength;i++){
					if(document.getElementById("checkboxall").checked){
						document.getElementById("check"+i).checked=true;
						calculateCheckedRowCount(i);
					 }else{
						document.getElementById("check"+i).checked=false;
						calculateCheckedRowCount(i);
					 }
				  }
			}
			function set(target){
				var length = document.getElementById('matTblLength').value;
				var count = document.getElementById('checkedRowCount').value;
				if(parseInt(count)>0){
					if(parseFloat(length)>0){
						for(i=0;i<=length;i++){
							checkCondition(i);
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
						title:    'Return Receive Screen', 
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
				<h3>Returns Receive Screen  </h3>    
			</div>
			
			<form name="saveForm"  id="saveForm" action="returnReceiveScreenAction.do" method="post"> 
				<table width="100%" border="0">
					<tr id="patId">
						<td width="50%" align="right">Return Id </td>
						<td>
							<input type="text" id="returnId" name="returnId" class="input_field_medium validate[required]" />
						</td>
					</tr>
					<tr>
						<td width="50%" align="right"> From Store <span class="mandatory">*</span></td>
						<td>
							<select name="fromStore" id="fromStore" class="input_field_mdropdown validate[required]" onchange="disableMenuItems()">
								<option value="">Select</option>
							<% 	try{
									Hashtable ht= util.getFromStore();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									String id=""; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id = listOfIds.get(i).toString();
										desc = ht.get(id).toString();%>
										<option value="<%=id%>"> <%=desc%></option>
							<%  	} 
								}catch(Exception ex){ex.printStackTrace();} %>
							</select>
						</td>			
					</tr>
					<tr>
						<td width="50%" align="right"> To Store <span class="mandatory">*</span></td>
						<td>
							<select name="toStore" id="toStore" class="input_field_mdropdown validate[required]" onchange="disableMenuItems()">
								<option value="">Select</option>
							<% 	try{
									Hashtable ht= util.getToStore();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									String id=""; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id = listOfIds.get(i).toString();
										desc = ht.get(id).toString();%>
										<option value="<%=id%>"> <%=desc%></option>
							<%  	} 
								}catch(Exception ex){ex.printStackTrace();} %>
							</select>
							<a href="issueIndentAction.do" id='fromStoreClearButton'><input type="button" value="Clear"></a>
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
					<tr id="IndId">
						<td width="50%" align="right">ReturnBy </td>
						<td>
							<input type="text" id="loginBy" name="loginBy" class="input_field_medium validate[required]" />
						</td>
					</tr>
					<tr>
						<td width="50%" align="right"> Remarks By SubStore</td>
						<td>
							<textarea id="remarks" name="remarks" rows="2" cols="30" ></textarea>
						</td>
					</tr>
					<tr>
						<td width="50%" align="right"> Remarks By MainStore <span class="mandatory">*</span></td>
						<td>
							<textarea id="remarks1" name="remarks1" rows="2" cols="30" ></textarea>
						</td>
					</tr>
					<tr>
					  <td width="50%" align="right"><input type="checkbox" id="checkboxall" name="checkboxall" onclick='allCheckBox();'> Select All</td>
					</tr>
					<tr>
						<td colspan="2">
							<table id="materialTbl" width="100%">
								<thead>
									<tr class="hder" >
										<th></th>
										<th>Material ID</th>
										<th>Description</th>
										<th>UOM</th>
										<th>QOH</th>
										<th>BatchNo,Qty,MRP</th>
										<!--  <th>MRP</th>-->
										<!--  <th>MfrName</th>-->
										<th>SentQty</th>
										<th>ReceivedQty</th>
										<th>pendingReceivedQty</th>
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
							<input name="save" type="button" value="Accept/Save" id="save" onclick="set('updateReturnsReceive')" />
							<!-- <input name="reject" type="button" id="reject" value="Reject" onclick="set('returnrejected')"/> -->
							
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="materialID" id="materialID"/>
							<input type="hidden" name="materialDesc" id="materialDesc"/>
							<input type="hidden" name="uom" id="uom"/>
							<input type="hidden" name="QtyonHand" id="QtyonHand"/>
							<input type="hidden" name="sentQty" id="sentQty"/>
							<input type="hidden" name="ReceivedQty" id="ReceivedQty"/>
							<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
						</th>
					</tr>
				</table>
			</form>
		</div>
	</div>
	</body>
</html>
