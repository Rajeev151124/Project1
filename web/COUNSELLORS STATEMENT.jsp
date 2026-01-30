<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<html>
<head>
	<title>CONSENT FOR CENTRAL VENOUS CANNULATION</title>
	<style>	
		@page{ 
			size: auto;   /* auto is the initial value */ 
			/* this affects the margin in the printer settings */ 
			margin: 35mm 10mm 25mm 10mm;  
		}
		.tblcell{
			text-align:justify;
		}
	</style>
</head>
<script type="text/javascript">
window.onload = function(){
	<%
	Utility util=Utility.getInstance();
	%>
}
</script>
<body>
	<div id="content">            
        <div id="wrapper">
			<form>	
				 <table width="100%">
					<tr>
						<td><div align="left" id="innerOpdDiv">
						<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  /></td>
						
					</tr>
				</table>
					<tr>
					<td colspan="2"><div><font size="5"><b></b></font></div></td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="center"><b><h2><u>COUNSELLORS STATEMENT</u></b></h2></div></td>
				  </tr>
				  <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				  <p><h3>This is to state that I have counselled about the HIV test to be conducted on the patient and have explained about the implications of the test result - positive, provisionally positive, Negative, or indeterminate. All the details pertaining to HIV with transmission, testing procedure, its limitations and interpretation of results have been explained to the patient in a manner that he understands. After understanding all the information the client has given his consent for conducting the HIV test on him. As a counsellor I promise to keep the results confidential</h3></p>
				  <tr>
				  <td align="left"><span><h2>Name / Signature of Doctor / Counsellor / Nurse:</span></h2></td>
				  </tr>
				  <tr>
				  <td><span><h2>Date:</span></h2></td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="center"><b><h2><u>CONSENT FORM FOR HIV TESTING</u></b></h2></div></td>
				  </tr>
				  <p><h3>This is to state that I have been counselled about the HIV test to be conducted on me and have been explained about the implications of the test result - positive, provisionally positive, Negative or indeterminate. All the details pertaining to HIV, its transmission, testing procedure, its limitations and interpretation of results have been explained to me in a manner that I can understand.</h3></p>
				  <tr><p><h3>I, hereby, give my consent for the test to be conducted on me in order to ascertain my HIV zero-status.</h3></p>
				  </tr>
				   <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				   <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				  <tr>
				  <td><h2>Signature of Patient/Guardian:</h2></td>
				  </tr>
				  <tr>
				  <td><h2>Date:</h2></td>
				  </tr>
				  <tr>
				  <td><h2>Note:</h2>
				  <ol>
				  <li><h2>It may be noted that general consent obtained for carrying out procedures in hospital does not include HIV consent.</li></h2><li><h2>In case of minor, the consent should be obtained from the parents.</li></h2><li><h2>In case of unconscious patients, where there is a need for diagnosis of HIV for management of the patient, consent should be obtained from the parents, spouse/closest relative available at that time.</li></h2><li><h2>In case no attendant is available, the test, if necessary for management, may be carried out on recommendation of two attending doctors.</h2></li>
				  </ol></td>
				  </tr>
				</table>
				<table align="center">
				<tr >
				  <td><h1>Cancer Help-line: 99895 24365</h1></td>
				  </tr>
				</table>
			</form>
		</div>
    </div>
</body>
</html>
