<%	String pid = request.getParameter("patientId");
	String eid = request.getParameter("episodeId");
	String RNo = request.getParameter("receiptNo");
	String pname = request.getParameter("patientName");
	String age = request.getParameter("age");
	String gender = request.getParameter("gender");
	String cdr = request.getParameter("consultingDr");
	String pamount = request.getParameter("payingAmount");
	String discount = request.getParameter("lessDiscount");
	String pmode = request.getParameter("paymentMode");
	String amount = request.getParameter("amount");%>
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>IP ADVANCE RECIEPT</title>
		<script>
		 function abc(){
			//alert("HIII");
			 window.print("inPatientAdvanceReceipt1.jsp");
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
		</script>
	</head>
	<body onload="abc()" >
		<form name="bill" action="">
			<p align="center" class="style1">Advance Receipt</p>
			<p>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>BillCum Receipt No</strong></em> <%=RNo%>
			<hr/>  </p>
			<p><em><strong>Patient ID
			</strong></em> <%=pid%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em> <strong> Episode ID
			</strong></em> <%=eid%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<hr/>  </p>
			<p><em><strong>Patient Name </strong></em>&nbsp;&nbsp;&nbsp;<%=pname%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Age</strong></em><%=age%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Gender </strong></em> <%=gender%><hr/>
			</p>
			<p><em><strong>  </strong></em></p>
			<p><em><strong>Paid Rs.<%=pamount%> /- (Only)</strong></em> </p>
			(<script language="JavaScript">
											var value1=<%=pamount%>;
											var amount=document.write(chequeAmount(value1-0));
											</script>Only)
			<hr/>
		</form>
	</body>
</html>