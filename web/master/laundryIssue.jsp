<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.bean.IndentItemTbl"%>
<%@page import="com.cgsl.neura.bean.IndentIssueHeaderTbl"%>
<%@page import="com.cgsl.neura.bean.IndentIssueItemTbl"%>
<%@page import="com.cgsl.neura.bean.IndentHeaderTbl"%>
<%@page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterFromStoreTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterToStoreTbl"%>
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
	IndentItemTbl issueBean	= null;
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<IndentItemTbl> issueBeanList = new ArrayList<IndentItemTbl>();
	ArrayList<IndentIssueItemTbl> indenIssueListBean = new ArrayList<IndentIssueItemTbl>();%>
<jsp:useBean id="issueItemBean" class="com.cgsl.neura.bean.IndentItemTbl" scope="page" />

    <head>
    	<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>		
		<script>
			
		<%	TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);%>
			
	function loadValues() {
		<% if(request.getAttribute("issueBeanList") != null && !request.getAttribute("issueBeanList").equals("")) {
				issueBeanList = (ArrayList<IndentItemTbl>)request.getAttribute("issueBeanList");
				if(request.getAttribute("indenIssueListBean") != null && !request.getAttribute("indenIssueListBean").equals("")){
					indenIssueListBean = (ArrayList<IndentIssueItemTbl>)request.getAttribute("indenIssueListBean");
					System.out.println("-------indenIssueListBean-----"+indenIssueListBean);
					for(IndentIssueItemTbl issueItemBean2:indenIssueListBean){
						if(issueItemBean2.getIndentIssueHeaderTbl()!=null){%>
							document.getElementById("indentIssueHeaderId").value		=	'<%=issueItemBean2.getIndentIssueItemId()%>';							
		<%  			}
					}
				}
				int ep = 1;
				String indentHeaderId	=	"";
				String fromStoreDesc	=	"";
				String toStoreDesc = "";
				if(user!=null && user.getEmpDetailsTbl()!=null){ %>
					document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
			<%	}
			for(IndentItemTbl issueItemBean1:issueBeanList){%>
			<%System.out.println("RequiredQuantity:"+issueItemBean1.getRequiredQuantity()+"IssueQty: "+issueItemBean1.getIssueQty());
			if(issueItemBean1.getIssueQty()==null || Integer.parseInt(issueItemBean1.getRequiredQuantity().toString())!=Integer.parseInt(issueItemBean1.getIssueQty().toString())){
			
				if(issueItemBean1.getIndentHeaderTbl().getIndentHeaderId()!=null){%>
					document.getElementById("indentId").value		=	'<%=issueItemBean1.getIndentHeaderTbl().getIndentHeaderId()%>';
					
			<%  }if(issueItemBean1.getIndentHeaderTbl().getMasterStoreTblforfromstore().getStoreDesc()!=null){ %>
						
						//document.getElementById("fromStore").value			=	'<%=issueItemBean1.getIndentHeaderTbl().getMasterStoreTblforfromstore().getStoreDesc()%>';
					$("#fromStore option[value='<%=issueItemBean1.getIndentHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("selected",true);
					$("#fromStore option[value!='<%=issueItemBean1.getIndentHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("disabled","disabled");
			<% 	}if(issueItemBean1.getIndentHeaderTbl().getMasterStoreTblfortostore().getStoreDesc()!=null){ %>
						
						//document.getElementById("toStore").value			=	'<%=issueItemBean1.getIndentHeaderTbl().getMasterStoreTblfortostore().getStoreDesc()%>';
						$("#toStore option[value='<%=issueItemBean1.getIndentHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("selected",true);
						$("#toStore option[value!='<%=issueItemBean1.getIndentHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("disabled","disabled");
			<% }%>
				addRowToCrossMatchTbl();
				document.getElementById("indentItemId<%=ep%>").value		=	'<%=issueItemBean1.getIndentItemId()%>';
			<%	if(issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) {%>
					document.getElementById("materialID<%=ep%>").value = '<%=issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
					document.getElementById("materialID<%=ep%>").readOnly = true;
					abc(document.getElementById("materialID<%=ep%>").value,<%=ep%>);
			<% }if(issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) {
					%>
					document.getElementById("materialDesc<%=ep%>").value = '<%=issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
					document.getElementById("materialDesc<%=ep%>").readOnly = true;
			<% }if(issueItemBean1.getRequiredQuantity() != null) { 	%>
					document.getElementById("requiredQty<%=ep%>").value = '<%=issueItemBean1.getRequiredQuantity()%>';	
			<% }if(issueItemBean1.getUom() != null) { 	%>
					document.getElementById("uom<%=ep%>").value = '<%=issueItemBean1.getUom()%>';
					document.getElementById("uom<%=ep%>").readOnly = true;
			<% }ep++;
			}
				
			}%>
			
	<%	}%>
		
	}
			function abc(materialId,iteration){
				$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForStoSAmc&material="+materialId+"&store="+document.getElementById("fromStore").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById("QtyonHand"+iteration).value=data.quant;
									document.getElementById("QtyonHand"+iteration).readOnly = true;
									document.getElementById("amc"+iteration).value=data.amc;
									document.getElementById("amc"+iteration).readOnly = true;
								});
							}
						}
					});
			}
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Issue Indent', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
				
			});
		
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
					var sp1 = document.createElement("span");
					sp1.className="mandatory";
					var sptxt1 = document.createTextNode("*");
					sp1.appendChild(sptxt1);
					var textNode = document.createTextNode('Material ID');
					cell0.className	=	"hder";
					cell0.appendChild(textNode);
					cell0.appendChild(sp1);
					
					var cell1 = row.insertCell(1);
					var sp1 = document.createElement("span");
					sp1.className="mandatory";
					var sptxt1 = document.createTextNode("*");
					sp1.appendChild(sptxt1);
					var textNode = document.createTextNode('AMC');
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
					sp5.className="mandatory";
					var sptxt5 = document.createTextNode("*");
					sp5.appendChild(sptxt5);
					var textNode = document.createTextNode('Required Qty');
					cell5.className	=	"hder";
					cell5.appendChild(textNode);
					cell5.appendChild(sp5);
					
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('');
					cell6.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
			}
			document.getElementById('matTblLength').value=iteration;
			if(mlastRow>=0) {
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				
				
				var cell0 = row.insertCell(0);
				var el1=document.createElement("input");
				el1.type = 'text';
				el1.id="materialID"+iteration;
				el1.name="materialID"+iteration;
				var textNode = document.createTextNode(iteration);
				el1.appendChild(textNode);
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'indentId' + iteration;
				el0h.id = 'indentId' + iteration;
				var el1h = document.createElement('input');
				el1h.type = 'hidden';
				el1h.name = 'indentItemId' + iteration;
				el1h.id = 'indentItemId' + iteration;
				cell0.appendChild(el1);
				cell0.appendChild(el0h);
				cell0.appendChild(el1h);
				
				var cell1 = row.insertCell(1);
				var el1=document.createElement("input");
				el1.type = 'text';
				el1.id="amc"+iteration;
				el1.name="amc"+iteration;
				var textNode = document.createTextNode(iteration);
				el1.appendChild(textNode);				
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
				
				/*var el5h = document.createElement('input');
				el5h.type="hidden";
				el5h.id="matPlant"+ iteration;
				el5h.name="matPlant"+ iteration;
				el5h.value="";*/
				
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
				var el5 = document.createElement('input');
				el5.type = 'text';
				el5.name = 'requiredQty' + iteration;
				el5.id = 'requiredQty' + iteration;
				el5.setAttribute('class','validate[required,onlyNumbers]');			
				cell5.appendChild(el5); 
				
				var cell0 = row.insertCell(6);
				var el0 = document.createElement('input');
				el0.type = 'checkbox';
				el0.name = 'check' + iteration;
				el0.id = 'check' + iteration;
				el0.onclick= function(){calculateCheckedRowCount(iteration)};
				cell0.appendChild(el0);
				$("#issueBeanList").validationEngine();
			}
		}
	

	function Set(target){
	   document.saveForm.dispatch.value=target;		
	   $('#saveForm').trigger('submit');			
	}
	function getSave(target){
		var length = document.getElementById('matTblLength').value;
		if(parseFloat(length)>0){
			for(var i=1;i<=length;i++){					
				$('#requiredQty'+i).addClass("validate[required]");
				var required =  document.getElementById("requiredQty"+i).value;	
				if(required==0){
					jQuery.blockUI( { 
					theme:     true, 
					title:    'Authorize Indent', 
					message:  'Issued quantity should not be Zero or Empty', 
					timeout:   2000 
					});
					return false;
				}	
			}
			var flag = $("#saveForm").validationEngine('validate');
			if(flag){
				document.saveForm.dispatch.value=target;		
				$('#saveForm').trigger('submit');
			}
		}else{
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Indent Issue', 
				 message:  "No Rows In Table",
				timeout:   3000 
			});
			return false;
		}
	}
	function calculateCheckedRowCount(i){
		var matTblLength = document.getElementById("matTblLength").value;
		var count = document.getElementById('checkedRowCount').value;
		
		if(document.getElementById('check'+i).checked){
			count = parseInt(count)+1;
		}else{
			count = parseInt(count)-1;
		}
		document.getElementById('checkedRowCount').value = count;
	}
	
		</script>
	</head>
	<body>
		<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Autorize Indent </h3>    
			</div>
			
			<form name="saveForm"  id="saveForm" action="authIndentAction.do" method="post"> 
				<table width="100%" border="0">
					<tr id="patId">
						<td width="50%" align="right">Indent Id </td>
						<td>
							<input type="text" id="indentId" name="indentId" class="input_field_medium validate[required]" />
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
							<a href="authIndentAction.do" id='fromStoreClearButton'><input type="button" value="Clear"></a>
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
						<td width="50%" align="right">Authorized By </td>
						<td>
							<input type="text" id="loginBy" name="loginBy" class="input_field_medium validate[required]"  readonly="true" />
						</td>
					</tr>
					<tr>
						<td width="50%" align="right"> Remarks </td>
						<td>
							<textarea id="remarks" name="remarks" rows="2" cols="30" ></textarea>
						</td>
					</tr>
					<tr>
						<td colspan="2">
							<table id="materialTbl" width="100%">
								<thead>
									<tr class="hder" >
										<th>Material ID</th>
										<th>AMC</th>
										<th>Description</th>
										<th>UOM</th>
										<th width="15%">SubStore</br>(Quantity On Hand)</th>
										<th>ReqQty</th>
										<th>Delete</th>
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
							<input name="save" type="button" id="save" value="Authorize " onclick="getSave('authorizeIndent')" />
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="indentIssueHeaderId" id="indentIssueHeaderId"/>							
							<input type="hidden" name="materialID" id="materialID"/>
							<input type="hidden" name="materialDesc" id="materialDesc"/>
							<input type="hidden" name="uom" id="uom"/>
							<input type="hidden" name="QtyonHand" id="QtyonHand"/>
							<input type="hidden" name="requiredQTY" id="requiredQTY"/>
							<input type="hidden" name="plant" id="plant"/>
							<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
							<input type="hidden" name="issuedQtyvalue" id="issuedQtyvalue" value="true" />
						  	<div id ="plant"></div>
						 	<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
						</th>
					</tr>
				</table>
			</form>
		</div>
	</div>
	</body>
</html>
