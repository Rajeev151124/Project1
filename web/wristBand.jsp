<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.net.InetAddress"%>

<%	
	Utility util			=	Utility.getInstance(); 
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm"); %>
	<script src="autocompleteManager/cgslJquery.js"></script>
<script>
window.onload = function() {
<%
	
	String pName		=	"";
	String pId			=	"";
	String eId			=	"";
	String bedName		=	"";
	String dateAdmit	=	"";
	String fullAge		=	"";
	String bookRateType	=	"";
	String empName		=	"";
	String gender 		= 	"";
	byte[] barImage     = 	null;
	
	if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") && request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
	   BookBedTbl book	=	(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"), "episodeDetailsTbl.episodeId", request.getParameter("episodeId"));
  	   if(book!=null){
  		   if(book.getPatientDetailsTbl()!=null && book.getEpisodeDetailsTbl()!=null){
  			   pId		=	book.getPatientDetailsTbl().getPatientId();
  			   pName	=	(String)util.getPatientFullName(book.getPatientDetailsTbl());
			   gender   =  book.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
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
  			   dateAdmit =	sdf1.format(book.getEpisodeDetailsTbl().getGeneratedTime());
  			   if(book.getMasterBedTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null){
			  		bookRateType	=	book.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc();
			   }
  			   if(book.getEmpDetailsTbl()!=null){
  					 empName	=	(String)util.getDoctorFullName(book.getEmpDetailsTbl());
		       }
			   if(book.getPatientDetailsTbl()!=null && book.getPatientDetailsTbl().getPatientId()!=null){
					    barImage       =util.getRadBarcode(book.getPatientDetailsTbl().getPatientId());	
				}
				if(barImage != null) {	
				barImage=Base64.encodeBase64(barImage);%>
			   createThumbNailForBarCode('<%=new String(barImage)%>')
		<%   }
			   
  		   }   
  	   }
   }       %>
			window.print();
			}
			
	function createThumbNailForBarCode(imag){
		imag = 'data:image/png;base64,'+imag;
	 for(var i=1;i<=8;i++){
		$("#bCode"+i).attr("src",imag);
		$("#bCodeSec"+i).attr("src",imag);
		$("#bCodeThi"+i).attr("src",imag);
			
		
		}
	}
	</script>
	
<html>
<head>
	<title></title>
	<style>	
		<style>    
        @page{ 
            size: auto;   /* auto is the initial value */ 
            margin: 1mm 10mm 15mm 10mm;  
        }
        .tblcell{
            text-align:justify;
        }
        .barCodeTab{
            padding: 49px 26px;
            table-layout: fixed;
            width: 100%;
        }
        .barCodeTab tr td{
            padding: 20px;
            height: 128.5px;
            width: 33%;
            overflow: hidden;
            word-wrap: break-word;
        }
        .barName{
            font-size: 12px;
            word-wrap: break-word;
            white-space: normal;
            text-align: center;
        }
        .barCodeTab img {
            height: 20px;
            width: 150px;
        }
	</style>
</head>

<body>
	<div id="content">            
        <div id="wrapper">
			<form>	
				<table width="100%" border="0" cellspacing="0" cellpadding="0" class="tblcell">
					<tr>
						<td>
							<table width="100%" class="barCodeTab">
							<%for(int i=1;i<=8;i++){%>
								<tr>
									<td align="center"><div class="barName"><b><%=pName%><div><img id="bCode<%=i%>" height="25" width="200"/>
									<div class="barName"><%=pId%></div></td>
									<td align="center"><div class="bCodeSec"><b><%=pName%><div><img id="bCodeSec<%=i%>" height="25" width="200"/></div>
									<div class="barName"><%=pId%></div></td>
									<td align="center"><div class="bCodeThi"><b><%=pName%><div><img id="bCodeThi<%=i%>" height="25" width="200"/>
									<div class="barName"><%=pId%></div></td>
								</tr>
								<%}%>
							</table>
						</td>
					</tr>
				</table>
			</form>
		</div>
    </div>
</body>
</html>
