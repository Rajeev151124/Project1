<%@ page language="java" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<!DOCTYPE html>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" />
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - IP RECIEPT ::..</title>
		<script>
			function set(target){
				document.outpatient.dispatch.value=target;
			}
			function certify(){
				<%if(session.getAttribute("printInPatientRecptId")!=null){
					
					String recId	=	session.getAttribute("printInPatientRecptId").toString();%>
					printFile1('<%=recId%>');
				<%}%>
			}
			function withoutLogoPrint(){
				<%if(session.getAttribute("printInPatientRecptId")!=null){
					
					String recId	=	session.getAttribute("printInPatientRecptId").toString();%>
					printWithoutLogoFile('<%=recId%>');
				<%}%>
			}
			function makeArray0() {
				for (i = 0; i<makeArray0.arguments.length; i++)
				this[i] = makeArray0.arguments[i];
			}
			var numbers = new makeArray0('','one','two','three','four','five','six','seven','eight','nine','ten','eleven','twelve','thirteen','fourteen','fifthteen','sixteen','seventeen','eighteen','nineteen');
			var numbers10 = new makeArray0('','ten','twenty','thirty','fourty','fifty','sixty','seventy','eighty','ninety');
			function chequeAmount(input) {
				var rupees = Math.floor(input);
				var paise = Math.round((input*100 - rupees*100));
				var thousands = (rupees - rupees % 1000) / 1000;
				var lakhs = 0;
				var crores = 0;
				rupees -= thousands * 1000;
				if(thousands > 99) {
					lakhs = Math.floor(thousands / 100) ;
					thousands = thousands - lakhs*100;
				}
				if(lakhs > 99) {
					crores = Math.floor(lakhs / 100) ;
					lakhs = lakhs - crores*100;
				}
				if(crores > 99) {
					alert ("Amount Too Long");
					return '';
				}
				var hundreds = (rupees - rupees % 100) / 100;
				rupees -= hundreds * 100;
				var output = '';
				output += (crores > 0 ? fN(crores) + ' Crores ' : '') +
						((( lakhs >0 || thousands > 0 ||
							hundreds > 0 || rupees > 0 ||
							paise > 0
						) && crores > 0) ? 'and ' : '') +
							(lakhs > 0 ? fN(lakhs) + ' Lakhs ' : '') +
							(thousands > 0 ? fN(thousands) + ' thousand ' : '') +
							(hundreds > 0 ? fN(hundreds) + ' hundred ' : '') +
							(rupees > 0 ? fN(rupees) + ' ' : '') +
							((lakhs >0 || thousands > 0 || hundreds > 0 || rupees > 0) ? 'rupees ' : '') +
							((Math.floor(input) > 0 && paise > 0) ? 'and ' : '') +
							(paise > 0 ? fN(paise) + ' paise' : '');
				return output.substring(0,1).toUpperCase() + output.substring(1);
			}
			function fN(i) {
				if (i<20) return numbers[i];
					var tens = (i - i % 10) / 10, units = i - (i - i % 10);
				return numbers10[tens] + ((tens > 0 && units > 0) ? '-' : '') + numbers[units];
			}
			function MM_openBrWindow(theURL,winName,features) { 
				window.open(theURL,winName,features);
			}
			function getTotal(){
				closeWin();
			<%  if(request.getAttribute("PrintrefundId")!=null){
					String id = request.getAttribute("PrintrefundId").toString(); %>
					printFile('<%=id%>');
			<% 	} %>
			}
			function validateIntegerFields(e){
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				numcheck=/\d/;
				return numcheck.test(keychar);
			}		
			var wind=""; 
			function printFile(receiptId){
				// patientReport is process related Name this name should be same as given in controller print method also
				wind = window.open("Prints/Receipt"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			var wind1=""; 
			function printFile1(receiptId){
				// patientReport is process related Name this name should be same as given in controller print method also
				wind1 = window.open("Prints/Payment"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
			}
			function printWithoutLogoFile(receiptId){
				wind1 = window.open("Prints/PaymentWithoutlogo"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
			}
			$(document).ready(function(){
				certify();
			});	
		</script>
	</head>
	<%  String patId="";
		String epdId="";
		String patName="";
		if(request.getAttribute("FormBean")!=null){
			form =(PaymentDetailsTbl)request.getAttribute("FormBean");
			if(form.getPatientDetailsTbl()!=null){
				patId=form.getPatientDetailsTbl().getPatientId();
				patName=form.getPatientDetailsTbl().getFirstName()+" "+form.getPatientDetailsTbl().getLastName();
			}
			if(form.getEpisodeDetailsTbl()!=null){
				epdId=form.getEpisodeDetailsTbl().getEpisodeId();
			}
		}    
		if(request.getAttribute("form")!=null){
			form =(PaymentDetailsTbl)request.getAttribute("form");
			if(form.getPatientDetailsTbl()!=null){
				patId=form.getPatientDetailsTbl().getPatientId();
				patName=form.getPatientName();
			}
			if(form.getEpisodeDetailsTbl()!=null){
				epdId=form.getEpisodeDetailsTbl().getEpisodeId();
			}
		} %>
	<body onload="getTotal();">
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Receipt</h3>    
				</div>
				<FORM name="outpatient" action="inpatientreceipt.do" method=post>
					<table width="90%" border="0">
						<tr>
							<td colspan="2">
								<table width="100%">
									<tbody>
										<tr >
											<td width="18%" align=left>Patient Id</td>
											<td width="20%">
												<input class="textfield" id="patientId" maxlength="14" size="20" readonly="readonly" name="patientId" value="<%=patId%>" onkeypress=" return validateIntegerFields(event)"/></td>
											<td width="13%" align=left>Episode Id</td>
											<td width="16%" ><input class="textfield" id="episodeId" readonly="readonly" size="14" name="episodeId" value="<%=epdId%>"/></td>
											<td width="15%" align=left>Receipt No</td>
											<td width="24%" ><input class="textfield" id="receiptNo" readonly="readonly" size="15" name="receiptNo" value="<%=form.getReceiptNo()%>"/></td>
										</tr>
										<tr >
											<td width="18%" align=left>Patient Name </td>
											<td width="14%"><input class="textfield" id="patientName" readonly="readonly" size="25" name="patientName" value="<%=patName%>"/></td>
											<td align=left width="13%">Age</td>
											<td width="16%"><input class="textfield" id="age" readonly="readonly" size="11" name="age" value="<%=form.getAge()%>"/>
												<input type="hidden" id="dateofBirth" name="dateofBirth"/></td>
												<td align=left width="15%">Gender</td>
										  <td width="24%"><input class="textfield" id="gender" readonly="readonly" size="15" name="gender" value="<%=form.getGender()%>"/></td>
										</tr>
										<tr >
											<td align=left height=30 colspan="7">Paid Rs.<%=form.getPayingAmount()%>/-
												 (<script language="JavaScript">
											var value1=<%=form.getPayingAmount()%>;
											 var amount=document.write(chequeAmount(value1-0));
											 </script>Only)
											<input type="hidden" id="payingAmount" name="payingAmount" value="<%=form.getPayingAmount()%>"/></td>
										</tr>    
										<tr >
											<td colspan="3" height=30 align=left>towards advance against services.</td>
											<td colspan="3" align=left>       Authorised Signatory</td>
										</tr>
										<TR>
											<TH colspan=7 align=right class=tblFooters>
												<input type=submit	name="home" id="home" value="Home" onClick="set('homepage');" style="display:none;"/>
												<input name="print" type="button" value="Print" id="print" onclick="certify()" /> 
												<input name="logoPrint" type="button" value="WithoutLogoPrint" id="logoPrint" onclick="withoutLogoPrint()" />       
												<input type="hidden" id="dispatch" name="dispatch"/>
											</TH>
										</TR>
									</tbody>
								</table>
							</td>	
						</tr>
					</TABLE>
				</form>	
			</div>
		</div>
	</body>
</html>