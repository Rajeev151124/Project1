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
				<table width="100%" border="0" cellspacing="0" cellpadding="0" class="tblcell">
					<table width="100%" border="0" cellspacing="0" cellpadding="0" class="tblcell">
					<thead  align="left" style="display: table-header-group;">
							<tr>
								<th width="100%" colspan="1">
								  
				<div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/>										
				  </th>
					<tr>
					</thead>
					</table>
					<tr>
					<td colspan="2"><div><font size="5"><b>____________________________________________________________________________________________________________________________</b></font></div></td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="center"><b><h2>Department of Transfusion Medicine</b></h2></div></td>
					<td colspan="2"><div align="center"><b><h1>HIV CONSENT FORM FOR BLOOD / APHERESIS DONOR</b></h1></div></td>
					<td colspan="2" align="center"><div><font size="5"><b>____________________________________________________________________________________________________________________________</b></font></div></td>
				  </tr>
				  <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				  <p><h3>I have been offered the blood test for detection of antibodies to the Human Immunodeficiency Virus (HIV), causative agent of Acquired Immune Deficiency Syndrome (AIDS)</h3></p>
				  <p><h3>I understand that this may not be conclusive because a positive result means additional test may be
				   needed and a negative result does not necessarily eliminate consideration of AIDS. I have also been
				   informed that the results of this blood test will only be released to those health care personnel
                   providing medical care. I understand that these tests results will be a part of medical record and will
                   be released if I have signed an authorization for release of medical information.</h3></p>
				   <p><h3>I am aware that additional information regarding HIV / AIDS and antibody testing is available at my
				   request and therefore acknowledge that I have had the opportunity to ask any questions I have
				   regarding this test prior to giving my consent.</h3></p>
				  <ol>
				  <li><h2>I hereby give my consent for the performing of the HIV test and to the release of results as outlined above</li></h2></ol>
				  
				  <br><h2><b>*</b> I understood the above language.</h2>
				  </br>
				  <td colspan="2" align="center"><div><font size="5"><b>____________________________________________________________________________________________________________________________</b></font></div></td>
				  </tr>
				  </table><table>
				  <tr><td><h2>Signature of Blood / Apheresis Donor:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Date:</td></h2></tr><tr></tr><tr></tr>
				  <tr><td></td></tr>
				  <tr><td><h2>Signature of the Phlebotomist:</td></tr></h2>
				</table>
				<table align="center">
				<tr><td><h2>Cancer Help-line: 99895 24365</h2></td></tr>
				</table>
				
			</form>
		</div>
    </div>
</body>
</html>
