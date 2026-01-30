<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%	
	Utility util	=	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	String pName	=	"";
	String pId		=	"";
	String eId		=	"";
	String bedName	=	"";
	String dateAdmit=	"";
	String fullAge		=	"";
	String bookRateType	=	"";
	String requestedRateType	=	"";
	String empName		=	"";
	if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") && request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
	   BookBedTbl book	=	(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"), "episodeDetailsTbl.episodeId", request.getParameter("episodeId"));
  	   if(book!=null){
  		   if(book.getPatientDetailsTbl()!=null && book.getEpisodeDetailsTbl()!=null){
  			   pId		=	book.getPatientDetailsTbl().getPatientId();
  			   pName	=	book.getPatientDetailsTbl().getFirstName();
  			   if(book.getPatientDetailsTbl().getDob()!=null){
  			  	 	fullAge		=	util.convertDatetoAge(sdf.format(book.getPatientDetailsTbl().getDob()));
					String[] splited = fullAge.split("\\s+");//Split the string by Spaces
					if(splited.length>=2){
						fullAge = splited[0]+" "+splited[1];
					}else {
						fullAge = " Yrs";
					}
  			   }
  			   eId	=	book.getEpisodeDetailsTbl().getEpisodeId();
  			   dateAdmit =	sdf1.format(book.getEpisodeDetailsTbl().getGeneratedDate());
  			   if(book.getMasterBedTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null){
			  		bookRateType	=	book.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc();
			   }
  			   if(book.getMasterRateTypeTbl()!=null){
  					 requestedRateType	=	book.getMasterRateTypeTbl().getRateTypeDesc();
			   }
  			   if(book.getEmpDetailsTbl()!=null){
  					 empName	=	book.getEmpDetailsTbl().getFirstName();
		       }
  			   
  		   }
  		   
  	   }
   }
%>
<html>
<head>
	<title>ROOM NON-AVAILIBILITY FORM</title>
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
	<script>
		window.onload = function() {
			window.print();
		}
	</script>
</head>

<body>
	<div id="content">            
        <div id="wrapper">
			<form>	
				<table width="100%" border="0" cellspacing="0" cellpadding="0" class="tblcell">
					<tr>
				<td colspan="2"><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/>
									<div align="center"><b>ROOM NON-AVAILIBILITY FORM </b></div>	
										</td>
										
				  </tr>
				  <tr>
					<td height="50" colspan="2" >Patient Mr./Mrs./Ms&nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 308px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=pName %></div>
					Aged<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;">&nbsp;&nbsp;&nbsp;<%=fullAge %></div></td>
				  </tr>
				  <tr>
					<td height="50" colspan="2" >Patient ID
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=pId %></div><div style="border-bottom:1px solid #000000; display: inline-block;
					width: 100px;">&nbsp;</div> Admitted on<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=dateAdmit %></div>
					Under </td>
				  </tr>
				  <tr>
					<td height="50" colspan="2" >Dr.&nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;">&nbsp;&nbsp;&nbsp;&nbsp;<%=empName %></div>
					, has requested for&nbsp;
					<div style="border-bottom:1px solid #000000; display: inline-block;
					width: 150px;">&nbsp;&nbsp;&nbsp;<%=requestedRateType %></div>    room. </td>
				  </tr>
				  <tr>
					<td height="50" colspan="2" >But due to the Non-availability of required room, we are providing you the&nbsp;
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 145px;">&nbsp;&nbsp;&nbsp;<%=bookRateType %></div>
					room category. Once the required room is vacant</td>
				  </tr>
				  <tr>
					<td height="50" colspan="2"> we will shift to the room as per your required accordingly.</td>
				  </tr>
				  <tr>
					<td height="50" colspan="2">&nbsp;</td>
				  </tr>
				  <tr>
					<td width="50%" height="80" >Patient Sign:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 240px;">&nbsp;</div></td>
					<td>Date Time:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 100px;">&nbsp;</div></td>
				  </tr>
				  <tr>
					<td height="80">Guardian/Attendant Sign:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 150px;">&nbsp;</div></td>
					<td>Date Time:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 100px;">&nbsp;</div></td>
				  </tr>
				  <tr>
					<td height="80">Admitting Person Sign:
					  <div style="border-bottom:1px solid #000000; display: inline-block;width: 170px;">&nbsp;</div></td>
					<td>Date Time:
					<div style="border-bottom:1px solid #000000; display: inline-block;width: 100px;">&nbsp;</div></td>
				  </tr>
				</table>
			</form>
		</div>
    </div>
</body>
</html>
