<%@page import="com.cgsl.neura.utility.Utility"%>
<html xmlns:v="urn:schemas-microsoft-com:vml"
xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:w="urn:schemas-microsoft-com:office:word"
xmlns:m="http://schemas.microsoft.com/office/2004/12/omml"
xmlns="http://www.w3.org/TR/REC-html40">
	<% Utility util = Utility.getInstance();
	String patientFullname = "";
		String patDoctNa = "";
		String age = "";
		String gender = "";
		String episode= "";
		String bedName= "";
		String DateOfAdmission= "";
		String patDoctName1 = "";
		
		String docWithoutQul="";
		String patId = "";
		int Lnt = 0;
		if(request.getParameter("patientFullname") != null){
			patientFullname	=	request.getParameter("patientFullname");
			Lnt = patientFullname.length();
			/* if(Lnt > 28 ){
					patientFullname = patientFullname.substring(0,28);
			} */

		} 
		if(request.getParameter("patDoctNamee") != null){
			patDoctNa	=	request.getParameter("patDoctNamee");
			Lnt = patDoctNa.length();
			if(Lnt > 30 ){
					patDoctNa = patDoctNa.substring(0,30);
			}

		}
		
		if(request.getParameter("patDoctNamee") != null){
			patDoctName1	=	request.getParameter("patDoctNamee");
		}
		
		if(request.getParameter("patAge") != null){
			age	=	request.getParameter("patAge");
		}
		
		if(request.getParameter("bedName") != null){
			bedName	=	request.getParameter("bedName");
		}
		
		if(request.getParameter("patGender") != null){
			gender	=	request.getParameter("patGender").substring(0,1);
		}
		if(request.getParameter("episodeId")!= null){
			episode	=	(String)request.getParameter("episodeId");
		}
		if(request.getParameter("patId")!= null){
			patId	=	(String)request.getParameter("patId");
		}
		
		if(request.getParameter("DateOfAdmission")!= null){
			DateOfAdmission	=	(String)request.getParameter("DateOfAdmission");
		}
		if(request.getParameter("docNameWtoutQul")!= null){
			docWithoutQul	=	(String)request.getParameter("docNameWtoutQul");
		}
			%>
		<head>
			<style>
			 fieldset{border:none;font-weight:bold;}
			 tr {height:109.6px !important;}
			td {font-size:10px !important;font-family:tahoma;padding:0.5mm 3mm; vertical-align: top;}
			/*td div {line-height: 14% !important;}*/
			td div {line-height: 1.5 !important; float:left;}
			td div:first-child {font-size:12px !important;width:70%; float:left;font-weight:bold; clear:both;}
			td div:last-child {font-size:10px !important;width:70%; float:left;}
			 @page  
		{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin:0.03mm 0.05mm 0.05mm 0.05mm;   /*0.5mm; */ /* margin: 2mm;  */ 
		
		}
		tr.break td {
			padding-top: 0.5mm;/* padding-top: 34px; */
			font-size: 10pt !important;
			height: 29mm; /* 26 */
			width:  70mm; /* 62 */

		}
		</style>
		
		<script>
			window.onload = function() {
				window.print();
			}
		</script>		
				
				<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
				<meta name=ProgId content=Word.Document>
				<meta name=Generator content="Microsoft Word 12">
				<meta name=Originator content="Microsoft Word 12">
				<link rel=File-List href="IP%20Labels_files/filelist.xml">
				
				
				<link rel=themeData href="IP%20Labels_files/themedata.thmx">
				<link rel=colorSchemeMapping href="IP%20Labels_files/colorschememapping.xml">
				
				<style>
				.wrapword {
				    white-space: -moz-pre-wrap !important;  /* Mozilla, since 1999 */
				    white-space: -webkit-pre-wrap;          /* Chrome & Safari */ 
				    white-space: -pre-wrap;                 /* Opera 4-6 */
				    white-space: -o-pre-wrap;               /* Opera 7 */
				    white-space: pre-wrap;                  /* CSS3 */
				    word-wrap: break-word;                  /* Internet Explorer 5.5+ */
				    word-break: break-all;
				    white-space: normal;
				}
				</style>
				
				</head>
				
				<body lang=EN-US style='tab-interval:.5in'>
				
				<div class=Section1>
				<table width='100%'" >
		  
		  <%for(int i=1;i<=10;i++){%>
		  
		   <tr >
		  <td width='33.3%' ><div style="width:100%;" class="wrapword"><%=patientFullname%><o:p></o:p></div>
		   <div style="clear:both"></div>
		  <div style="width:50%;">G/Age: <%=gender%>/<%=age%> <o:p></o:p> </div>
		  <div style="width:50%;">PatID:<%=patId%><o:p></o:p></div>
		  <div style="clear:both"></div>
		    <div style="width:50%;">EID:<%=episode%><o:p></o:p></div>
		    <div style="width:50%;">BedNo:<%=bedName%></div>
			<div style="clear:both"></div>
			 <div style="width:20%;">DOA:<%=DateOfAdmission%></div>
		  <div style="clear:both"></div>
		  <div ><%=patDoctName1%><o:p></o:p></div>
		  </td>
		  		  <td width='33.3%' ><div style="width:100%;" class="wrapword"><%=patientFullname%><o:p></o:p></div>
		   <div style="clear:both"></div>
		  <div style="width:50%;">G/Age: <%=gender%>/<%=age%> <o:p></o:p> </div>
		  <div style="width:50%;">PatID:<%=patId%><o:p></o:p></div>
		  <div style="clear:both"></div>
		    <div style="width:50%;">EID:<%=episode%><o:p></o:p></div>
		    <div style="width:50%;">BedNo:<%=bedName%></div>
			<div style="clear:both"></div>
			 <div style="width:20%;">DOA:<%=DateOfAdmission%></div>
		  <div style="clear:both"></div>
		  <div ><%=patDoctName1%><o:p></o:p></div>
		  </td>
		  		  <td width='33.3%' ><div style="width:100%;" class="wrapword"><%=patientFullname%><o:p></o:p></div>
		   <div style="clear:both"></div>
		  <div style="width:50%;">G/Age: <%=gender%>/<%=age%> <o:p></o:p> </div>
		  <div style="width:50%;">PatID:<%=patId%><o:p></o:p></div>
		  <div style="clear:both"></div>
		    <div style="width:50%;">EID:<%=episode%><o:p></o:p></div>
		    <div style="width:50%;">BedNo:<%=bedName%></div>
			<div style="clear:both"></div>
			 <div style="width:50%;">DOA:<%=DateOfAdmission%></div>
		  <div style="clear:both"></div>
		  <div ><%=patDoctName1%><o:p></o:p></div>
		  </td>
		  
		  </tr>
		  
		  
		  <%}%>
</table>

</div>

</body>

</html>
