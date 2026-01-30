<%@ page import="com.cgsl.neura.bean.PatientBillingVO"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.PatientBillingVO" scope="page" />
<jsp:useBean id="form2" class="com.cgsl.neura.bean.PatientBillingVO" scope="page" />
<script src="js/aw.js" type="text/javascript"></script>
<link href="css/aw.css" rel="stylesheet">
<script>
function setIdValue(value) {
	document.getElementById("billing").value=value;
	document.getElementById("display").disabled=false;
}	   
function validation() {
	$("#billNo").removeClass("validate[required]");
}
function billValidation() {	
	$("#patientId").removeClass("validate[required]");
}
function setPatient(target) {	
	document.insertForm.dispatch.value=target;
	document.getElementById('billNo').value="";
}
function set(target){
  	document.insertForm.dispatch.value=target;
}
function certify() {
	var queryString = "";	 
	var pid= document.getElementById("patientId").value;	 
	queryString = queryString + "patientId="+pid+"&";   
	var eid=document.getElementById("episodeId").value;		  
	queryString = queryString + "episodeId="+eid+"&";  	
	var pname=document.getElementById("patientName").value; 	 
	queryString = queryString + "patientName="+pname+"&"; 		  
	var age=document.getElementById("age").value; 	  
	queryString = queryString + "age="+age+"&";  	 
	var gender=document.getElementById("gender").value;	  
	queryString = queryString + "gender="+gender+"&";  	  
	var cdr=document.getElementById("consultingDr").value; 	  
	queryString = queryString + "consultingDr="+cdr+"&";	  
	var discount=document.getElementById("lessDiscount").value; 	  
	queryString = queryString + "lessDiscount="+discount+"&";  	  
	var pamount=document.getElementById("payingAmount").value; 	  
	queryString = queryString + "payingAmount="+pamount+"&";		  
	var amount=document.getElementById("amount").value; 	  
	queryString = queryString + "amount="+amount+"&"; 	  
	var billno = document.getElementById('billNo').value;	  
	queryString = queryString + "billno="+billno+"&"; 
	var refAmt = document.getElementById('refAmt').value;	  
	queryString = queryString + "refAmt="+refAmt+"&";  
	var dueAmt = document.getElementById('dueAmt').value;	  
	queryString = queryString + "dueAmt="+dueAmt+"&";  
	MM_openBrWindow('PatientBillingprint.jsp?'+queryString,'','width=750,height=900');	  
}  
function MM_openBrWindow(theURL,winName,features) { 	
	targetWin = window.open(theURL,winName,features);
	targetWin.focus();
}
function getTotal() {
	if(document.getElementById('billNo').value=="null" || document.getElementById('billNo').value=="" ){
	   document.getElementById("print").disabled = true;
	}
	document.getElementById("display").disabled=true;          
	var currMonth = new Date().getMonth();
	var currYear = new Date().getFullYear();
	var currDay = new Date().getDate();
	var date2 = document.getElementById("age").value;
	if(date2!=""){
	var dOBYear = date2.substring(0,date2.indexOf("-"));
	var dOBMonth = date2.substring(date2.indexOf("-")+1,date2.lastIndexOf("-"));
	var dOBDay = date2.substring(date2.lastIndexOf("-")+1,date2.length);
	var diffYears=0;
	var diffMonths=0;
	var diffDays=0;
	var count=0;
	var count1=0;
	if(currYear>=dOBYear) {
	  diffYears = currYear - dOBYear;
	  if((currMonth + 1 ) >= dOBMonth) {
		 count = count+1;
		 diffMonths = (currMonth + 1 ) - dOBMonth;
		 if(diffMonths==0 && diffYears==0)
			  count1 = count1 + 1;
		 }else if(diffYears!=0) {
		   count = count+1;
		   diffMonths = (12 - dOBMonth) + (currMonth + 1);
		   diffYears = diffYears - 1;
	    }
	    if(count!=0) {
		  if(currDay >= dOBDay) {
			 diffDays = currDay  -  dOBDay;
		  }else if(count1==0)  {
			  diffDays = (30 - dOBDay) + currDay;
			  diffMonths = diffMonths - 1;
		   }else {
			 alert("Please enter validate Date of Birth");
			 document.getElementById("age").focus();
		   }
	    }else {
		   alert("Please enter validate Date of Birth");
		   document.getElementById("age").focus();
	   }
	}else{
		alert("Please enter validate Date of Birth");
		document.getElementById("age").focus();
	}
	document.getElementById("age").value = diffYears;   
	}else {
	    document.getElementById("age").value = "";   
	}
}
function GetValueFromChild(patId,patName,epiId) {
 	document.getElementById('patientId').value=patId;
 	document.getElementById('episodeId').value=epiId;
 	document.getElementById('patientId').focus(); 
}
function MM_openBrWindow1(theURL,winName,features) {
  	var time	=	""; 
  	time		=	document.getElementById('patientId').value;
  	if(time	!=	""){
  		targetWin = window.open(theURL+'?patient='+time,winName,features); 
		targetWin.focus();
	}else{
		$("#patientId").addClass("validate[required]");
	}
	$("#insertForm").submit();
}	
function displayErrorMessage(val) {
	alert(val);
	//alert(" Hai ");
}
function removeValidation(){
	$("#patientId").removeClass("validate[required]");
	$("#billNo").removeClass("validate[required]");
}
function displayErrorMessage1(val1) {
	alert(val1);
}
$(document).ready(function(){
	$("#insertForm").validationEngine();
});
window.onload = function() {    		
			 <% 
			 String msg = "";
				if(request.getAttribute("status")!=null){				 
				  msg = request.getAttribute("status").toString();%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Patient Billing', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		}%>	
}	
</script>
<%ArrayList bannerlist = null;
if(request.getAttribute("Banner")!=null) {
	String str = request.getAttribute("Banner").toString();
	javax.servlet.http.HttpSession sess = request.getSession(false);
	if(sess.getAttribute("BannerList")!=null) {
		bannerlist =(ArrayList)sess.getAttribute("BannerList");
		if(str.equalsIgnoreCase("patientpayment")&& bannerlist.size()>0) { %>
<%		}
	}
}%>
<body onload="getTotal()">
	<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Out-Patient Billing</h3>    
			</div>
			<form name="insertForm" id="insertForm" action="billAction.do" method="post">
			<% 	if(request.getAttribute("list1")!=null) {
					form1=(PatientBillingVO)request.getAttribute("list1");
				}%>
				<table width="100%" border="0">
					<tr>
						<td colspan="2">
							<table width="100%" >
								<tbody>	
									<tr >
										<td width="13%" align=right>Patient ID</td>
										<td width="25%">
										<input type="text" class="input_field_medium validate[required]" id="patientId"  size="15" name="patientId" maxlength="15" value="<%=form1.getPatientId()%>" /> 
										<input name="Search" type="button" value="..." id="Search" onClick="MM_openBrWindow('patientOPDSFS.jsp','123','width=835,height=650')"/>
										<input name="fetch" type="submit" value="Search" id="fetch" onclick="setPatient('esearch');validation();"/>	</td>
										<td width="16%" align=right>Episode ID</td>
										<td width="12%"><input type="text" class="input_field_medium" id="episodeId"  size="15" name="episodeId" readonly="readonly" value="<%=form1.getEpisodeId()%>"/></td>
										<td width="14%" align=right>Bill No</td>
										<td width="20%" >
									<%	if(request.getAttribute("billFlag")!=null){
											String billFlag=(String)request.getAttribute("billFlag");
											if(billFlag.equals("0")){%>
												<input type="text" class="input_field_medium validate[required]" id="billNo"  size="15"  name="billNo" value=""/> 
									<%		}else{%>
												<input type="text" class="input_field_medium validate[required]" id="billNo"  size="15"  name="billNo" value="<%=form1.getBillNo()%>"/> 
									<%		}
										}else{%>
											<input type="text" class="input_field_medium validate[required]" id="billNo"  size="15"  name="billNo" value=""/> 
									<%	}%>
											
											<input name="fetch" type="submit" value="Search" id="fetch" onclick="set('esearch');billValidation();" />		  
										</td>
									</tr>
									<tr >
										<td align=right width="13%">Patient Name</td>
										<td width="25%">        
											<input type="text" class="input_field_medium" id="patientName"  size="15" name="patientName" readonly="readonly" maxlength="15" value="<%=form1.getFirstName()%> <%=form1.getMiddleName()%> <%=form1.getLastName()%>"/> 
										</td>
										<td align=right width="16%">Age</td>
										<td width="12%"><input type="text" class="input_field_medium" id="age"  size="15" name="age" readonly="readonly" value="<%=form1.getAge()%>"/>
										  <input type="hidden" id="dateofBirth" name="dateofBirth"/></td>
										<td align=right width="14%">Gender</td>		 
										<td width="20%"><input type="text" class="input_field_medium" id="gender"  size="15" name="gender" readonly="readonly" value="<%=form1.getGender()%>"/></td>
									</tr>
									<tr >
										<td align=right>Address</td>
										<td width="25%" rowspan="3">
											<textarea name="address" id="address" cols="20" readonly="readonly" rows="3"><%=form1.getHouseno()+"\n"+form1.getStreet()+"\n"+form1.getCity()%></textarea>           
										</td>
										<td align=right width="16%">Ref. Doctor</td>
										<td width="12%"><input type="text" class="input_field_medium" id="refDoctor"  readonly="readonly" size="15" name="refDoctor" value="<%=form1.getRefDoctor()%>"/></td>
										<td align=right width="14%">Ref. Hospital</td>
										<td width="20%"><input type="text" class="input_field_medium" id="refHospital"  readonly="readonly" size="15" name="refHospital" value="<%=form1.getRefHospital()%>"/></td>
									</tr>
									<tr >
										<td></td>
										<td width="16%" align=right>Consulting Dr.</td>
										<td><input type="text" class="textfield" id="consultingDr" size="15" readonly="readonly" name="consultingDr" value="<%=form1.getConsultingDr()%>" />    

										<input type="hidden" id="serviceRender" name="serviceRender"/> </td>
										<td align=right>Payer-Plan</td>
										<%
											if(!(form1.getPatientId()).equalsIgnoreCase("") && form1.getPatientId()!=null){
												Hashtable ht		= util.getTPAListpayer(form1.getPatientId(),form1.getEpisodeId());
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												Integer id = 0; String desc="";
												
												int j	=	listOfIds.size();
												if(listOfIds!=null) {	%>		
													<td>
												<%	for(int i=0;i<listOfIds.size();i++){
														id 		= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 	= 	ht.get(id).toString(); 
														if(i ==0){				%>
															<%=desc%>	 
												<%		} else { %>
															,<%=desc%>
												<%		} 
													}	%>
													</td> 
												<%} 
											}
										%> 
										
									</tr>
									<tr >
										    
										<td colspan="5"></td>    
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
				</table>
				<script id="xmlDataIsland" type="xml/data">
					<companies>	
					<% 	int i =1;
						boolean counter 			= 	false;
						HttpSession recieptSess   	= 	request.getSession(false);	  
						String billno 				= 	"";
						ArrayList patientList	  	=	new ArrayList();
						ArrayList discList 		  	= 	new ArrayList();
						if(request.getAttribute("list")!=null) {
							patientList =(ArrayList)request.getAttribute("list");	
							recieptSess.setAttribute("RecieptSess",patientList);	
						}   
						if(patientList.size()>0 && patientList!=null) {
							Iterator it1 = patientList.iterator();
							while(it1.hasNext()) {
								PatientBillingVO pBean	=	(PatientBillingVO)it1.next(); 
								double sprice 	= 	pBean.getSerprice();
								int quantity=pBean.getQuantity();
								double netprice=sprice*quantity;
								if(pBean.getBillNo()==null){
									billno = "0";
								}else{
									billno = pBean.getBillNo();
								} %>
								<company>	
									<sno><%=i%></sno>		
									<serviceGroup><%=pBean.getServiceGroup()%></serviceGroup>
									<department><%=pBean.getDepartment()%></department>
									<serName><%=pBean.getSerName()%></serName>
									<serprice><%=df.format(pBean.getSerprice())%></serprice>
									<quantity><%=pBean.getQuantity()%></quantity>  
									<netprice><%=df.format(netprice)%></netprice> 
									<billno><%=billno%></billno>
									<billno><%=pBean.getStatus()%></billno>
								</company>
								<%i++;
							}
						}%>
					</companies>
				</script>
				<script type="text/javascript">
					//	create ActiveWidgets data model - XML-based table
					var table = new AW.XML.Table;
					//  get reference to the xml data island node
					var xmlNode = document.getElementById("xmlDataIsland");
					// extract xml string
					var xmlString = xmlNode.innerHTML;
					//	assign xml data
					table.setXML(xmlString);
					//	define column labels
					var columns = ["SNo","Ser Group","Dept","Ser Name","Ser Price","Quantity","Net Price","Bill No.","Status"];
					//	create ActiveWidgets Grid javascript object
					var obj = new AW.UI.Grid;
					//	assign unique id for the grid element
					obj.setId("myGrid");
					obj.setStyle("width","100%");
					//	set number of columns, rows
					obj.setColumnCount(9);
					obj.setRowCount(<%=patientList.size()%>);
					//	provide column labels
					obj.setHeaderText(columns);
					//	define data formats
					var str = new AW.Formats.String;
					var num = new AW.Formats.Number;
					//	set data formats
					obj.setCellFormat([str,str,str,str,str,str,str,str]);
					//	provide external model as a grid data source
					obj.setCellModel(table);
					//	write grid html to the page
					document.write(obj);
					obj.onCellClicked = function(event, col, row){setIdValue((this.getCellText(0, row)))};
				</script>	
				<table width="100%" border="0"> 
				  
				 <% if(request.getAttribute("list1")!=null) {
						form2			=	(PatientBillingVO)request.getAttribute("list1");
					}
					double tprice = form2.getAmount();
					double tamt = form2.getTotalamtPaid();%>
					<TR >  
						<TD height="25" align=right width="55%">Total Amount</TD>
						<TD height="25" align=left width="45%"><%=df.format(form2.getAmount())%></TD>  
						<input name="amount" type="hidden" id="amount" value="<%=form2.getAmount()%>">  
					</TR> 
					<TR class=even>     
						<TD height="25" align=right width="55%">Discount</TD>
						<TD height="25" align=left width="45%"><%=df.format(form2.getTotalDiscount())%>
							<input name="lessDiscount" id="lessDiscount" type="hidden" value="<%=form2.getTotalDiscount()%>">
						</TD>      
					</TR> 
					<TR >     
						<TD height="25" align=right width="55%">Amount Paid</TD>
						<TD height="25" align=left width="45%"><%=df.format(form2.getTotalamtPaid())%></TD>     
						<input name="payingAmount" id="payingAmount" type="hidden" value="<%=form2.getTotalamtPaid()%>"> 
					</TR>
					<TR class=even>  
						<TD height="25" align=right width="55%">Refund</TD>
						<%double refAmt=0.00;
						if(!form2.getRefAmt().equals("")){
							refAmt=Double.parseDouble(form2.getRefAmt());
						}%>
						<TD height="25" align=left width="45%"><%=df.format(refAmt)%></TD>  
						<input name="refAmt" id="refAmt" type="hidden" value="<%=form2.getRefAmt()%>"> 
					</TR>	
					<% double dueamt =0;
						dueamt =   form2.getAmount()- form2.getTotalamtPaid()-form2.getTotalDiscount();  
					 %>
					<TR >     
						<TD height="25" align=right width="55%">Amount Due</TD>
						<TD height="25" align=left width="45%"><%=df.format(dueamt)%></TD>  
						<input name="dueAmt" id="dueAmt" type="hidden" value="<%=dueamt%>"> 
					</TR>   
					<TR>
					  <TH class=tblFooters align=right colSpan=9>  
					  <input type="hidden" id="billing" name="billing" value="" />   
					 
					<%if(request.getAttribute("list1")!=null){%>
							<input name="print" type="button" value="Print" id="print" onclick="certify();" />   
						<%  if(dueamt>0){%>
								<input type="submit" name="Payment" value="Payment" onclick="set('paymentRedirect');return removeValidation();" />
								<input type="submit" name="Discount" value="Discount" onclick="set('discountRedirect');return removeValidation();" />
						<%	}%>
							<%String discount  = ""; 
							if(request.getAttribute("Dis_Count")!=null) {  	
								discount = request.getAttribute("Dis_Count").toString();
							}
							if(!discount.equals("")) {%>
								<input type="button" name="Discount" value="Discount" onClick="MM_openBrWindow('discounttype.do?dispatch=search&discount=<%=discount%>','123','width=835,height=450')" />
						<%  }
					}%>
						 <input type=submit onclick="set('resetbill');return removeValidation();" value="Reset" /> 
					  </TH>
					</TR>
				</table>
				<input type="hidden" name="dispatch" id="dispatch" />
			</form>
		</div>
	</div>
</body>