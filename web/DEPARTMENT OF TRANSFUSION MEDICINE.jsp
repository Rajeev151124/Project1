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
					<td colspan="2"><div align="center"><b><h2><u>DEPARTMENT OF TRANSFUSION MEDICINE</u></b></h2></div></td>
				  </tr>
				  <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="center"><b><h3>CONSENT FORM FOR TRANSFUSION OF BLOOD / BLOOD COMPONENTS</b></h3></div></td>
				  </tr>
				  <p><h3>A blood transfusion is a life-saving medical procedure ordered by a physician. Blood can be given "whole" but more often a component or combination of components or apheresis component is transfused. The most common components are</h3></p>
				  <tr><td align="center">
				  <p><h3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Red cells&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;for blood loss or low haemoglobin&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</p></h3><p><h3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Platelets&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;for bleeding conditions or low counts</p></h3><p><h3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Plasma&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;to restore blood volume or provide blood factors</p></h3><p><h3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Cryoprecipitate&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;to provide special clotting factors</p></h3></td>
				  </tr>
				  <tr><td>
				  <ol>
				  <li><h3>I agree to the administration of blood and / or components in the interest of proper medical care.</li></h3><li><h3>I have been informed of the transfusion options available which may include banked blood (allogeneic) provided by voluntary replacement (relative) donors.</li></h3><li><h3>I have been informed that despite careful screening in accordance with national regulations there are instances of acquiring life threatening infections such as AIDS. Hepatitis and other viruses or diseases as yet unknown. I understand that there is no practical way to eliminate all risks, I also understand that unpredictable reactions may occur which include but are not limited to fever, rash and shortness of breath, shock and in rare occasions death.</li></h3><li><h3>Expected benefits of transfusion may include minimizing shock, brain and other organ damage, hastening recovery and limiting blood loss, however, I understand that there are no guarantees offered as to the expected benefits.</h3></li><li><h3>l have had the opportunity to ask questions about transfusions, alternate forms of treatment, risk of non-treatment, the procedures to be used and the relative risks and hazards involved and I believe that I have sufficient knowledge to make an informed decision.</h3></li>
				  </ol></td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="left"><b><h3><u>AUTHORIZATION OF PATIENT</u></b></h3></div></td>
				  </tr>
				 
					Patient:<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					&nbsp;&nbsp;&nbsp;&nbsp;Date:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Witness<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					&nbsp;&nbsp;&nbsp;&nbsp;Date:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Doctor:<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					&nbsp;&nbsp;&nbsp;&nbsp;Date:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					<u><h2>PATIENT REPRESENTATIVE / SURROGATE</u></h2><h3>
					The patient is unable of consent because ____________________________ and 
					I  ______________________________ (Name / Relationship to the patient), </br><br>therefore for the patient I acknowledge that I have had an opportunity to discuss  and understand this procedure, as stated above, with my physician or</br><br> physician designee, and hereby consent to this procedure.</p></h3>
					</br>
					Patient:<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					&nbsp;&nbsp;&nbsp;&nbsp;Date:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Witness<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					&nbsp;&nbsp;&nbsp;&nbsp;Date:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					Doctor:<div style="border-bottom:1px solid #000000; display: inline-block;width: 300px;">&nbsp;&nbsp;&nbsp;&nbsp;</div>
					&nbsp;&nbsp;&nbsp;&nbsp;Date:<div style="border-bottom:1px solid #000000; display: inline-block;width: 200px;">&nbsp;&nbsp;&nbsp;&nbsp;</div></br></br>
					
				</table>
				<table align="center">
				<tr><td><h2>Cancer Help-line: 99895 24365</h2></td></tr>
				</table>
				
			</form>
		</div>
    </div>
</body>
</html>
