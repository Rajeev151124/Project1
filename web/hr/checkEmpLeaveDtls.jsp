<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.hrBean.EmployeeLeaveDetailsTbl"%>
<%@page import="com.cgsl.neura.hrBean.EmployeeAppliedLeaveTbl"%>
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
	SimpleDateFormat	sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	EmployeeLeaveDetailsTbl issueBean	= null;
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<EmployeeLeaveDetailsTbl> itemBeanList = new ArrayList<EmployeeLeaveDetailsTbl>();%>
<jsp:useBean id="issueItemBean" class="com.cgsl.neura.hrBean.EmployeeLeaveDetailsTbl" scope="page" />

    <head>
    	<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>		
		<script>
			
		<%	TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);%>
			
	function loadValues() {
		<%	if(request.getAttribute("itemBean2") != null && !request.getAttribute("itemBean2").equals("")) {
			itemBeanList = (ArrayList<EmployeeLeaveDetailsTbl>)request.getAttribute("itemBean2");
				int ep =1;
				if(itemBeanList!=null){
					for(EmployeeLeaveDetailsTbl itemTbl : itemBeanList) {
							if(ep==1){
								if(itemTbl.getEmployeeAppliedLeave()!=null){%>
									document.getElementById("leaveHeaderId").value=	'<%=itemTbl.getEmployeeAppliedLeave().getId()%>';
							<%	}if(itemTbl.getEmployeeAppliedLeave().getEmployeeProfDetailsTbl()!=null){%>
									document.getElementById("employeeId").value=	'<%=itemTbl.getEmployeeAppliedLeave().getEmployeeProfDetailsTbl().getEmployeeId()%>';
									document.getElementById("employeeId").readOnly = true;
							<%	}if(itemTbl.getEmployeeAppliedLeave().getEmployeeProfDetailsTbl()!=null){%>
									document.getElementById("employeeName").value=	'<%=itemTbl.getEmployeeAppliedLeave().getEmployeeProfDetailsTbl().getFirstName()%>';
									document.getElementById("employeeName").readOnly = true;
							<%	}if(itemTbl.getEmployeeAppliedLeave().getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl()!=null){%>
									document.getElementById("department").value=	'<%=itemTbl.getEmployeeAppliedLeave().getEmployeeProfDetailsTbl().getMasterHrDepartmentTbl().getDeptHrDesc()%>';		
							<%	} %>
							document.getElementById("loginBy").value	=	'<%=user.getUserName()%>';
						<%	} %>
						addRowToItemTbl();
						document.getElementById("leaveItemId<%=ep%>").value = '<%=itemTbl.getLeaveId()%>';
					<%	if(itemTbl.getLeaveDt()!=null) { 	%>
							document.getElementById("date<%=ep%>").innerHTML = '<%=sdf.format(itemTbl.getLeaveDt())%>';
							document.getElementById("date<%=ep%>").readOnly = true;
					<%	}if(itemTbl.getLeaveDay()!=null) { 	%>
					
							document.getElementById("day<%=ep%>").innerHTML = '<%=itemTbl.getLeaveDay()%>';
							document.getElementById("day<%=ep%>").readOnly = true;
					<%	}if(itemTbl.getLeaveType() != null) { 	%>
							document.getElementById("leaveType<%=ep%>").innerHTML = '<%=itemTbl.getLeaveType()%>';
							document.getElementById("leaveType<%=ep%>").readOnly = true;
					<%	}if(itemTbl.getStatus() != null) { 	%>
							document.getElementById("status<%=ep%>").innerHTML = '<%=itemTbl.getStatus()%>';
							document.getElementById("status<%=ep%>").readOnly = true;
					<%	}
						ep++;
				 }
				}
			}%>
		
	}
			
			
			$(document).ready(function(){
				document.getElementById('checkedRowCount').value=0;
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Leave Management', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
				
			});
			
		
		function calculateCheckedRowCount(i){
			var leaveTblLength = document.getElementById("leaveTblLength").value;
			var count = document.getElementById('checkedRowCount').value;
			
			if(document.getElementById('check'+i).checked){
				count = parseInt(count)+1;
				if(leaveTblLength==count){
					document.getElementById("checkboxall").checked=true;
				}
			}else{
				count = parseInt(count)-1;
				document.getElementById("checkboxall").checked=false;
			}
			document.getElementById('checkedRowCount').value = count;
		}
		function addRowToItemTbl(){
				var mlastRow=document.getElementById('leaveTbl').rows.length-1;
				var tbl = document.getElementById('leaveTbl');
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
					var sp1 = document.createElement("span");
					sp1.className="mandatory";
					var sptxt1 = document.createTextNode("*");
					sp1.appendChild(sptxt1);
					var textNode = document.createTextNode('date');
					cell1.className	=	"hder";
					cell1.appendChild(textNode);
					cell1.appendChild(sp1);
					
					var cell2 = row.insertCell(2);
					var sp2 = document.createElement("span");
					sp2.className="mandatory";
					var sptxt2 = document.createTextNode("*");
					sp2.appendChild(sptxt2);
					var textNode = document.createTextNode('day');
					cell2.className	=	"hder";
					cell2.appendChild(textNode);
					cell2.appendChild(sp2);
					
					var cell3 = row.insertCell(3);
					var sp3 = document.createElement("span");
					sp3.className="mandatory";
					var sptxt3 = document.createTextNode("*");
					sp3.appendChild(sptxt3);
					var textNode = document.createTextNode('leaveType');
					cell3.className	=	"hder";
					cell3.appendChild(textNode);
					cell3.appendChild(sp3);
					
					var cell4 = row.insertCell(4);
					var sp4 = document.createElement("span");
					var sptxt4 = document.createTextNode("*");
					sp4.appendChild(sptxt3);
					var textNode = document.createTextNode('Status');
					cell4.className	=	"hder";
					cell4.appendChild(textNode);
					cell4.appendChild(sp4);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
			}
		document.getElementById('leaveTblLength').value=iteration;
		if(mlastRow>=0) {
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode(iteration);
			cell0.align	=	'center'
			cell0.appendChild(textNode);
			
			
			
			var el1h = document.createElement('input');
			el1h.type = 'hidden';
			el1h.name = 'leaveItemId' + iteration;
			el1h.id = 'leaveItemId' + iteration;
			cell0.appendChild(el1h);
			
			var cell1 = row.insertCell(1);
			var el1=document.createElement("div");
			el1.align	=	'center'
			el1.id="date"+iteration;
			el1.name="date"+iteration;
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			var el2 = document.createElement('div');
			el2.align	=	'center'
			el2.name = 'day' + iteration;
			el2.id = 'day' + iteration;
			el2.setAttribute('class','validate[required] ');
			cell2.appendChild(el2); 
			
			// create a new cell  --3
			var cell3 = row.insertCell(3);
			var el3 = document.createElement('div');
			el3.align	=	'center'
			el3.name = 'leaveType' + iteration;
			el3.id = 'leaveType' + iteration;
			el3.setAttribute('class','validate[required] ');
			cell3.appendChild(el3);	
			
			// create a new cell  --4
			var cell4 = row.insertCell(4);
			var el4 = document.createElement('div');
			el4.align	=	'center'
			el4.name = 'status' + iteration;
			el4.id = 'status' + iteration;
			cell4.appendChild(el4);	
			
			$("#issueBeanList").validationEngine();
		}
	}
	
	
	
	function allCheckBox(){
	  var leaveTblLength = document.getElementById("leaveTblLength").value
	  for(var i=1;i<=leaveTblLength;i++){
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
		var length = document.getElementById('leaveTblLength').value;
		var count = document.getElementById('checkedRowCount').value;
		if(parseInt(count)>0){
			var flag = $("#saveForm").validationEngine('validate');
			if(flag){
				document.saveForm.dispatch.value=target;		
				$('#saveForm').trigger('submit');
			}
		}else{
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Leave Approve', 
				 message:  "please select atleast one row",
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
				<h3>Employee Leave Status </h3>    
			</div>
			
			<form name="saveForm"  id="saveForm" action="viewLeaveStatus.do" method="post"> 
				<table width="100%" border="0">
					<tr id="patId">
						<td width="50%" align="right">Employee Id </td>
						<td>
							<input type="text" id="employeeId" name="employeeId" class="input_field_medium validate[required]" />
						</td>
					</tr>
					<tr>
						<td width="50%" align="right">Employee Name <span class="mandatory">*</span></td>
						<td>
							<input type="text" id="employeeName" name="employeeName" class="input_field_medium validate[required]" />
						</td>			
					</tr>
					<tr>
						<td width="50%" align="right"> Department <span class="mandatory">*</span></td>
						<td>
							<input type="text" id="department" name="department" class="input_field_medium validate[required]" />
						</td>			
					</tr>
					
					<tr id="IndId">
						<td width="50%" align="right">ApprovedBy </td>
						<td>
							<input type="text" id="loginBy" name="loginBy" class="input_field_medium validate[optional]"  readonly="true" />
						</td>
					</tr>
					<!-- <tr>
						<td width="50%" align="right"> Remarks </td>
						<td>
							<textarea id="remarks" name="remarks" rows="2" cols="16" ></textarea>
						</td>
					</tr> -->
					<tr>
						<td colspan="2">
							<table id="leaveTbl" width="100%">
								<thead>
									<tr class="hder" >
										<th>S.No</th>
										<th>Date</th>
										<th>Day</th>
										<th>Leave Type</th>
										<th>Status</th>
									</tr>
								</thead>
								<input name="leaveTblLength" id="leaveTblLength" type="hidden" value="0" />
							</table>
						</td>
					</tr>	
				</table>
			    <table width="100%">
					<tr>
						<th class="tblFooters" align="right"  colSpan="5">
							<input type="hidden" name="leaveHeaderId" id="leaveHeaderId"/>
							<input type="hidden" name="dispatch" id="dispatch"/>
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
