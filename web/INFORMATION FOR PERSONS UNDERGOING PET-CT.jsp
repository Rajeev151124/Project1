<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<html>
<head>
	<title></title>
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
					 <table width="100%">
						<tr>
							<td><div align="left" id="innerOpdDiv">
							<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  /></td>
							
						</tr>
				</table>
					<tr>
					<td colspan="2"><div><font size="5"><b>____________________________________________________________________________________________________________________________</b></font></div></td>
				  </tr>
				  <tr>
					<td colspan="2"><div align="center"><b><h1>INFORMATION FOR PERSONS UNDERGOING PET-CT</b></h1></div></td>
					<td colspan="2" align="center"><div><font size="5"><b>____________________________________________________________________________________________________________________________</b></font></div></td>
				  </tr>
				  <tr>
					<td colspan="2">&nbsp;</td>
				  </tr>
				  <ol>
				  <li><h2>PET-CT scan is generally an outpatient procedure</li><li><h2>The whole scanning procedure takes about 3 hours from the time of entry into the department.
				  </h2></li><li><h2>Patients should have already followed the Preparations as instructed by the PET-CT staff or the hand-out given to them during the time of taking appointment.
				  </h2></li><li><h2>All the relevant case records & films should be submitted to the staff before the scanning procedure itself.
				  </h2></li><li><h2>No patient relatives/attendees are allowed to stay with the patient in view of radiation hazard.
				  They have to wait at the waiting room.
				  </h2></li><li><h2>The patient will be asked to change over into the hospital dress.
				  </h2></li><li><h2>Height, Weight & Blood Glucose Levels will be recorded.
				  </h2></li><li><h2>The scan will be performed only if the glucose levels are within the Limits (ie.150 mg/dl). If it is slightly above this limit, the doctor may try to rectify it by giving small doses of insulin intravenously. If the readings are very high, then the scan is postponed to some other day till the
				  normal levels are reached.
				  </h2></li><li><h2>A nurse will insert an intravenous (IV) catheter into a vein in your hand or arm.
				  </h2></li><li><h2>A radiopharmaceutical (e.g. F-18 FDG) will be injected into the bloodstream.
				  </h2></li><li><h2>Depending on the type of scan you are Undergoing you may be asked to drink some contrast
				  material that will localize in the GI Tract and help in the interpretation.
				  </h2></li><li><h2>After the injection, you will be asked to rest quietly, avoiding talking walking, reading or listening to the music in an isolated room for about one hour.
				  </h2></li><li><h2>Before taking you up for scan, you will be instructed to pass urine in the special toilet located in room number 1.
				  </h2></li><li><h2>You will then be shifted into the scanner room and PET-CT imaging will begin. You will need to remain still during imaging which will last around 20 to 25min.
				  </h2></li><li><h2>An IV contrast may be given during the scan if required, Please inform the staff if you had any allergic reactions to contrast in previous occasions.
				  </h2></li><li><h2>When the examination is completed, you may be asked to wait until the doctor checks the images and if required by the doctor, additional images may be taken.
				  </h2></li><li><h2>The intravenous line inserted for the procedure will usually be removed at the end of the study.
				  </h2></li><li><h2>Your submitted records are usually handed over along with the PET/CT report which is
                  issued on the same or the next working day.
				  </h2></li></ol>
				  </tr>
				  </table>
			</form>
		</div>
    </div>
</body>
</html>
