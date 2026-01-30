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
	 <style>
	 	.pointerEvents{
			pointer-events:none !important;
			}
	</style>
    	<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js"></script>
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
			<%	if(issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) {
				System.out.print("-----idddd------"+issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()); 	%>
					document.getElementById("materialID<%=ep%>").value = '<%=issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
					//document.getElementById("matId<%=ep%>").value = '<%=issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
					document.getElementById("materialID<%=ep%>").readOnly = true;
					getBatchByMaterialId(document.getElementById("materialID<%=ep%>").value,<%=ep%>);
					abc(document.getElementById("materialID<%=ep%>").value,<%=ep%>);
			<% }if(issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) {
					%>
					document.getElementById("materialDesc<%=ep%>").value = '<%=issueItemBean1.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
					document.getElementById("materialDesc<%=ep%>").readOnly = true;
			<% }if(issueItemBean1.getUom() != null) { 	%>
					document.getElementById("uom<%=ep%>").value = '<%=issueItemBean1.getUom()%>';
					document.getElementById("uom<%=ep%>").readOnly = true;
			<% }if(issueItemBean1.getQuantityOnHand() != null) { 	%>
					//document.getElementById("QtyonHand<%=ep%>").value = '<%=issueItemBean1.getQuantityOnHand()%>';
					//document.getElementById("QtyonHand<%=ep%>").readOnly = true;			
			<% }if(issueItemBean1.getRequiredQuantity() != null) { 	%>
					document.getElementById("requiredQty<%=ep%>").value = '<%=issueItemBean1.getRequiredQuantity()%>';
					document.getElementById("requiredQty<%=ep%>").readOnly = true;	
			<% }if(issueItemBean1.getIssueQty() != null) { 	%>
					document.getElementById("issuedQty<%=ep%>").value = '<%=issueItemBean1.getIssueQty()%>';
					document.getElementById("issuedQty<%=ep%>").readOnly = false;
			<% }if(issueItemBean1.getRequiredQuantity() != null && issueItemBean1.getIssueQty() != null) { 	%>
					document.getElementById("subQty<%=ep%>").value='<%=issueItemBean1.getRequiredQuantity()-issueItemBean1.getIssueQty()%>';
					document.getElementById("subQty<%=ep%>").readOnly = true;
			
			<% }ep++;
		}
				
			}%>
			
	<%	}%>
		
	}
			function abc(materialId,iteration){
				$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForStoS&material="+materialId+"&store="+document.getElementById("fromStore").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById("QtyonHand"+iteration).value=data.quant;
								});
							}else{
								document.getElementById("QtyonHand"+iteration).value="0";
							}
						}
					});
			}
			function check(){
			<%
				int ep1 = 1;
			%>
			var issue =document.getElementById("issuedQty<%=ep1%>").value
			var reqqty=document.getElementById("requiredQty<%=ep1%>").value
			if(issue==reqqty){
				document.getElementById("issuedQty<%=ep1%>").readOnly = true;
				}
				<%ep1++;%>
			}
			$(document).ready(function(){
				document.getElementById('checkedRowCount').value=0;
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
			
		function checkCondition(i){
			var issue= document.getElementById('issuedQty'+i).value;
			var required=document.getElementById('requiredQty'+i).value;
			var pendingQty=document.getElementById('subQty'+i).value;
			var iteration=document.getElementById("matTblLength").value;
			var matplant =  document.getElementById("batchNo"+i).value;
			var values=matplant.split(",");
			if(parseInt(issue)>0){
				var issue = document.getElementById("issuedQty"+i).value;
				if(parseInt(values[1])<parseInt(issue)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Issue Indent ', 
							message:  'Issue Quantity should be less than Quantity on Hand', 
							timeout:   3000 
						});
						return false;
				}else if(parseInt(issue)> parseInt(required)  ){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Issue Indent', 
						message:  'please enter below or equal required value', 
						timeout:   3000 
					});
					return false;
					document.getElementById('issuedQtyvalue').value=false;
				}else if(parseInt(issue)>parseInt(pendingQty)  ){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Issue Indent', 
						message:  'please enter below or equal pendingQty value', 
						timeout:   3000 
					});
					return false;
				}
			}
			if(parseInt(issue)==0){
				if(parseInt(values[1])==0 ){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Issue Indent ', 
							message:  'please Enter Issue Quantity Should be Zero', 
							timeout:   2000 
						});
						return false;
					 
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Issue Indent', 
						message:  'Issue Quantity should not be zero or empty', 
						timeout:   3000 
					});
				}
				
			}				
		}
		/*function checkPendingQty(i){
			var issue= document.getElementById('issuedQty'+i).value;
			var required=document.getElementById('requiredQty'+i).value;
			var subtotal=document.getElementById('subQty'+i).value
				if(subtotal==0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Issue Indent', 
						message:  'Issue Quantity should not be zero or empty', 
						timeout:   2000 
					});
				}else if(parseInt(subtotal)> parseInt(issue)  ){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Issue Indent', 
							message:  'please enter below or equal Issued value', 
							timeout:   3000 
						});
						document.getElementById('issuedQtyvalue').value=false;
			
				}
				
		}*/
		function calculateCheckedRowCount(i){
			var matTblLength = document.getElementById("matTblLength").value;
			var count = document.getElementById('checkedRowCount').value;
			
			if(document.getElementById('check'+i).checked){
				count = parseInt(count)+1;
				if(matTblLength==count){
					document.getElementById("checkboxall").checked=true;
				}
			}else{
				count = parseInt(count)-1;
				document.getElementById("checkboxall").checked=false;
			}
			document.getElementById('checkedRowCount').value = count;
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
					sp5.className="mandatory";
					var sptxt5 = document.createTextNode("*");
					sp5.appendChild(sptxt5);
					var textNode = document.createTextNode('Required Qty');
					cell5.className	=	"hder";
					cell5.appendChild(textNode);
					cell5.appendChild(sp5);
					
					var cell6 = row.insertCell(6);
					var sp6 = document.createElement("span");
					var sptxt6 = document.createTextNode("*");
					sp6.appendChild(sptxt6);
					var textNode = document.createTextNode('Batch No');
					cell6.className	=	"hder";
					cell6.appendChild(textNode);
					cell6.appendChild(sp6);
					
					var cell7 = row.insertCell(7);
					var sp7 = document.createElement("span");
					var sptxt7 = document.createTextNode("*");
					sp7.appendChild(sptxt7);
					var textNode = document.createTextNode('Issued Qty');
					cell7.className	=	"hder";
					cell7.appendChild(textNode);
					cell7.appendChild(sp7);
					
					var cell8 = row.insertCell(8);
					var sp8 = document.createElement("span");
					var sptxt8 = document.createTextNode("*");
					sp8.appendChild(sptxt8);
					var textNode = document.createTextNode('Pending Qty');
					cell8.className	=	"hder";
					cell8.appendChild(textNode);
					cell8.appendChild(sp8);
					
					
					/*var cell10 = row.insertCell(8);
					var sp10 = document.createElement("span");
					var sptxt10 = document.createTextNode("*");
					sp10.appendChild(sptxt10);
					var textNode = document.createTextNode('plant');
					cell10.className	=	"hder";
					cell10.appendChild(textNode);
					cell10.appendChild(sp10);*/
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
			el0.onclick= function(){calculateCheckedRowCount(iteration)};
			var el0h = document.createElement('input');
			el0h.type = 'hidden';
			el0h.name = 'indentId' + iteration;
			el0h.id = 'indentId' + iteration;
			
			var el1h = document.createElement('input');
			el1h.type = 'hidden';
			el1h.name = 'indentItemId' + iteration;
			el1h.id = 'indentItemId' + iteration;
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
			el1h.name = 'itemtId' + iteration;
			el1h.id = 'itemId' + iteration;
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
			el4.setAttribute('readOnly',true);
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
			// create a new cell  --6
			var cell6 = row.insertCell(6);
			var el6 = document.createElement('SELECT');
			el6.type = 'text';
			el6.name = 'batchNo' + iteration;
			el6.id = 'batchNo' + iteration;
			el6.setAttribute('class','validate[required] ');
			
			var el6h = document.createElement('input');
			el6h.type = 'hidden';
			el6h.name = 'expDate' + iteration;
			el6h.id = 'expDate' + iteration;
			el6h.setAttribute('class','validate[required] ');
			cell6.appendChild(el6);
			cell6.appendChild(el6h);
			
			// create a new cell  --7
			var cell7 = row.insertCell(7);
			var el7 = document.createElement('input');
			el7.type = 'text';
			el7.name = 'issuedQty' + iteration;
			el7.id = 'issuedQty' + iteration;
			//el7.setAttribute('class','validate[required,onlyNumbers]');	
			el7.setAttribute('class','input_field validate[required,custom[onlyNumbers]]');
			el7.setAttribute('maxlength','4');
			el7.onblur= function(){checkCondition(iteration)};
			/*var el7h = document.createElement('input');
			el7h.type = 'hidden';
			el7h.name = 'subQty' + iteration;
			el7h.id = 'subQty' + iteration;	*/		
			cell7.appendChild(el7); 
			//cell7.appendChild(el7h);
			
			
			// create a new cell  --8
			var cell8 = row.insertCell(8);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'subQty' + iteration;
			el8.id = 'subQty' + iteration;
			cell8.appendChild(el8); 
			$("#issueBeanList").validationEngine();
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
										objOption1.text	=	data.batchNo+","+data.stock+","+data.mrp+","+data.mfgDate; 
										objOption1.value=	data.batchNo+","+data.stock+","+data.mrp+","+data.mfgDate;  
										document.getElementById("batchNo"+iteration).options.add(objOption1);
										document.getElementById("plant").value=data.plant;
										document.getElementById("expDate"+iteration).value=data.expDate;
									});	
								}
							}
							if(property=="status"){
								if(cheif!=null && cheif.length){
									$.each(cheif, function(s,data){
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Indent Issue', 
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
	function Set(target){
				   document.saveForm.dispatch.value=target;		
				   $('#saveForm').trigger('submit');	
									
			}
	function getSave(target){
		var length = document.getElementById('matTblLength').value;
		var count = document.getElementById('checkedRowCount').value;
		if(parseInt(count)>0){
			if(parseFloat(length)>0){
				for(var i=1;i<=length;i++){
					if(document.getElementById('check'+i).checked){						
						$('#issuedQty'+i).addClass("validate[required]");
						var reqQuant	=	document.getElementById('issuedQty'+i).value;
						var matplant =  document.getElementById("batchNo"+i).value;
						var required =  document.getElementById("subQty"+i).value;	
						var values=matplant.split(",");
						if(reqQuant==0){
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Indent Creation', 
							message:  'Issued quantity should not be Zero or Empty', 
							timeout:   2000 
							});
							return false;
						}
						if(parseInt(values[1])<parseInt(reqQuant)){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Issue Indent ', 
								message:  'Issue Quantity should be less than Quantity on Hand', 
								timeout:   3000 
							});
							return false;
						}else if(parseInt(reqQuant)> parseInt(required)  ){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Issue Indent', 
								message:  'please enter below or equal required value', 
								timeout:   3000 
							});
							document.getElementById('issuedQtyvalue').value=false;
							return false;
						}
					}else{
						$('#issuedQty'+i).removeClass("validate[required]");
						$('#issuedQty'+i).addClass("validate[optional]");
						$('#batchNo'+i).removeClass("validate[required]");
						$('#batchNo'+i).addClass("validate[optional]");
						document.getElementById("check"+i).checked=false;
					}
				}
				var flag = $("#saveForm").validationEngine('validate');
				if(flag){
					$('.addPointerEvents').addClass('pointerEvents');
					   setTimeout(function () {
					 $('.addPointerEvents').removeClass('pointerEvents');
					}, 6000);
					document.saveForm.dispatch.value=target;		
					$('#saveForm').trigger('submit');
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
				<h3>Issue Indent </h3>    
			</div>
			
			<form name="saveForm"  id="saveForm" action="issueIndentAction.do" method="post"> 
				<table width="100%" border="0">
					<tr id="patId">
						<td width="50%" align="right">Indent Id </td>
						<td>
							<input type="text" id="indentId" name="indentId" readOnly class="input_field_medium validate[required]" />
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
						<!-- <a href="issueIndentAction.do" id='fromStoreClearButton'><input type="button" value="Clear"></a>-->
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
							<input type="text" id="time" size="11" name="time" value="<%=currTime%>" class="input_field_small" readonly="true"/>
						</td>			
					</tr>
					<tr id="IndId">
						<td width="50%" align="right">issuedBy </td>
						<td>
							<input type="text" id="loginBy" name="loginBy" class="input_field_medium validate[required]"  readonly="true" />
						</td>
					</tr>
					<tr>
						<td width="50%" align="right"> Remarks </td>
						<td>
							<textarea id="remarks" name="remarks" rows="2" cols="17" ></textarea>
						</td>
					</tr>
					<tr>
						<td colspan="2">
							<table id="materialTbl" width="100%">
								<thead>
									<tr class="hder" >
										<th width="8%">Check All<input type="checkbox" id="checkboxall" name="checkboxall" value="" onclick='allCheckBox();'></th>
										<th>Material ID</th>
										<th>Description</th>
										<th>UOM</th>
										<th width="15%">SubStore</br>(Quantity On Hand)</th>
										<th>ReqQty</th>
										<th width="15%">MainStore</br>BatchNo,QTY,MRP,MfgDate</th>
										<th>IssuedQty</th>
										<th>PendingQty</th>										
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
					   <%	if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("Issued")){ %>
									<input name="save" type="button" id="save" value="Issued " class="addPointerEvents" onclick="getSave('savePartialIssueIndent')" />
							<%	}
							} else{	%>
								<input name="save" type="button" id="save" value="Save & Issue" class="addPointerEvents" onClick="getSave('saveIssueIndent')" />
							 <%  }  %>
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
