<%@ page language="java" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<!DOCTYPE html>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>		
		<link type="text/css" rel="stylesheet" href="css/zj-accordmenu.css"/>
		<link type="text/css" rel="stylesheet" href="css/jquery-uiCgsl.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<script type="text/javascript" src="js/jquery.js"></script>			
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<title>..:: PharmacyList ::..</title>
		<script>
			function set(target){
				document.servicePharmacy.dispatch.value=target;
			}
			var tempArray = new Array();
			var conQty=0;
			var totStock=0;
			function setValue(val){
				/*if(document.getElementById('confirmQty'+val).value!=""){
					document.getElementById('batchNo').value=document.getElementById('batch'+val).value;
					document.getElementById('stock').value=document.getElementById('totQty'+val).value;
					document.getElementById('expiryDate').value=document.getElementById('expDate'+val).value;
					document.getElementById('conQty').value=document.getElementById('confirmQty'+val).value;
				}else{
					alert("Please Enter Confirm Quantity");
					document.getElementById('check'+val).checked=false;
				}*/
				if(document.getElementById('check'+val).checked==true){
					if(document.getElementById('confirmQty'+val).value!=""){
						var matDocId=document.getElementById('matDocumentId'+val).value;
						conQty=conQty+parseInt(document.getElementById('confirmQty'+val).value);
						totStock=totStock+parseInt(document.getElementById('totQty'+val).value);
						document.getElementById('conQty').value=conQty;
						document.getElementById('stock').value=totStock;
						tempArray.push(matDocId);
						localStorage.setItem(matDocId,document.getElementById('matDocumentId'+val).value+"@"+document.getElementById('batch'+val).value+"@"+document.getElementById('expDate'+val).value+"@"+document.getElementById('totQty'+val).value+"@"+document.getElementById('confirmQty'+val).value);
					}else{
						alert("Please Enter Confirm Quantity");
						document.getElementById('check'+val).checked=false;
					}
				}else{
					var matDocId=document.getElementById('matDocumentId'+val).value;
					conQty=conQty-parseInt(document.getElementById('confirmQty'+val).value);
					document.getElementById('conQty').value=conQty;
					totStock=totStock-parseInt(document.getElementById('totQty'+val).value);
					document.getElementById('stock').value=totStock;
					localStorage.removeItem(matDocId);
					tempArray.remove(matDocId);
				}
			}
			Array.prototype.remove = function() {
				var what, a = arguments, L = a.length, ax;
				while (L && this.length) {
					what = a[--L];
					while ((ax = this.indexOf(what)) !== -1) {
						this.splice(ax, 1);
					}
				}
				return this;
			};
			function displayBookingStatus(){
				var finalArray = new Array();
				<%String ro=(String)request.getAttribute("rowNo");%>
				if(document.getElementById('stock').value!="" && document.getElementById('stock').value!=0 ){
					var stock=document.getElementById('stock').value;
					var conFirmQty=document.getElementById('conQty').value;
					//console.log("ConQTY----"+conFirmQty);
					if(tempArray.length>0) {
						//console.log("tempArray Value---"+tempArray.length);
						for(var i=0;i<tempArray.length;i++){
							var newImag 	= { "docId": tempArray[i],"docVal":localStorage.getItem(tempArray[i])};
							finalArray.push(newImag);
							//console.log("push Value---"+localStorage.getItem(tempArray[i]));
							localStorage.removeItem(tempArray[i]);
						}
						var JSONString	=	JSON.stringify(finalArray);
					}
					window.opener.GetValueFromChild(<%=ro%>,JSONString.toString(),stock,conFirmQty);
					window.close();
				}else{
					alert("Please select record");
				}
				
			}
			function validatepass(value,value1,id){
				if(value > value1){
					alert("Confirmed Quantity should be less than Total Stock");
					document.getElementById(id).value="";
					return false;
				}
				return true;
			}
			window.onload = function() {
			localStorage.clear();
	<%		String msg="";
			if(request.getAttribute("status")!=null){
				msg=request.getAttribute("status").toString();%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Service WorkList Pharmacy', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
	<%		}
			ArrayList pharmacyList=new ArrayList();
			if(request.getAttribute("pharmacyList")!=null){
				pharmacyList=(ArrayList)request.getAttribute("pharmacyList");
			}%>	
			};
		</script>
	</head>
	<body>
		<div id="content">            
        <div id="wrapper">
		<div style="" id="titletxt">
            <h3>Service Work List Pharmacy</h3>    
        </div>
		<form name="servicePharmacy" action="serviceWorkPharmacy.do" method="post">
			<%if(pharmacyList.size()>0){%>
			<table class=data id=tableId width="100%">
				<THEAD>
					<TR class='hder'>
						<th width="3%" id=th1>Select</th>
						<th width="14%" id=th3>ServiceName</th>
						<th width="14%" id=th4>BatchNO</th>
						<th width="14%" id=th4>ExpiryDate</th>
						<th width="14%" id=th5>StockAvail</th>
						<th width="14%" id=th5>Confirm Quantity</th>
						<th width="14%" id=th5>Store</th>
						<th width="14%" id=th5>Location</th>
					</TR>
				</THEAD>
				
			<%  int i=0;
				Iterator it=pharmacyList.iterator();
				while(it.hasNext()){
					ServiceWorkListPharmacyVO svo=(ServiceWorkListPharmacyVO)it.next();%>
					<tr>
						<td><input type="checkbox" name="checkButton" id="check<%=i%>" onClick="setValue('<%=i%>')">
							<input type="hidden" name="matDocumentId<%=i%>" class="input_field_medium" readonly id="matDocumentId<%=i%>" value="<%=svo.getMaterialDocumentId()%>"/></td>
						<%String sername=util.getMaterialNameFromMaterialId(Integer.parseInt(svo.getServiceId()));%>
						<td><input type="text" name="serName<%=i%>" class="input_field_medium" readonly id="serName<%=i%>" value="<%=sername%>" /></td>
						<td><input type="text" name="batch<%=i%>" class="input_field_small" readonly id="batch<%=i%>" value="<%=svo.getBatch()%>"/></td>
						<td><input type="text" name="expDate<%=i%>" class="input_field_small" readonly id="expDate<%=i%>" value="<%=svo.getExpiryDate()%>"/></td>
						<td><input type="text" name="totQty<%=i%>" class="input_field_small" readonly id="totQty<%=i%>" value="<%=svo.getTotquantity()%>"/></td>
						<td><input type="text" id="confirmQty<%=i%>"  name="confirmQty<%=i%>" class="input_field_small"  onBlur=" return validatepass(this.value,<%=svo.getTotquantity()%>,'confirmQty<%=i%>')"/></td>
						<td><%=svo.getStoreDesc()%></td>
						<td><%=svo.getLocationDesc()%></td>
					</tr>
			<%	i++;	
				}%>
				
			</table>
			<input type="button" name="confirm" id="confirm" value="OK" onclick="displayBookingStatus();"/>
			<%}else{%>
				No Stock For This Material. 
			<%}%>
			<input type="hidden" id="dispatch" name="dispatch"/>
			<input type="hidden" id="batchNo" name="batchNo"/>
			<input type="hidden" id="expiryDate" name="expiryDate"/>
			<input type="hidden" id="stock" name="stock"/>
			<input type="hidden" id="conQty" name="conQty"/>
		</form>
	</body>
	</div>
	</div>
</html>