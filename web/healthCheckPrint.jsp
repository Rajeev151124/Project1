<%@page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import= "java.util.List"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.MasterCssdsetTbl"%>
<%@ page import="com.cgsl.neura.administration.HelthCheckPrintDAO"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCssdsetTbl" scope="page" />
<%Utility util = Utility.getInstance();%>
<%HelthCheckPrintDAO dao = new HelthCheckPrintDAO();%>
<html>
	<head>
		<style>
			.duplicate{
				background-image:url('images/duplicate_watermark.jpg');
				background-size: 750px 650px;
				background-repeat: no-repeat;
			}
			 @page  
			{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 10mm 10mm 25mm 10mm;  
			} 
			tr.spaceUnder > td
			{
			  padding-bottom: 1em;
			}
		</style>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script>
			
		<%		String str=null;
				str		      =	 request.getParameter("packageId");
 				List list = util.getObjectListWithTwoConditions("MasterCssdsetTbl","matServiceHeaderSpTblByPackage.materialServiceSpId",str,"activeFlag","1");
				//String charge =  util.getSingleColumnFromTblWithTwoConditions("charge","MsServicePackRateTbl","msMatServiceHeaderSpTbl.materialServiceSpId",str,"masterRateTypeTbl.rateTypeId","1040");
				Double charge = dao.getChargeForHealthChek(str);
		%>		
			
		</script>
	</head>
	<body class="">
		<div id="content">            
			<div id="wrapper1">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">				
					<tr>
						<td width="100%"><div align="left" id="innerOpdDiv">
						<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></div></td>
						</tr>
					<tr>
						<td colspan="4">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td colspan="4" style="border-top:1px solid #000">
										<table width="100%" border="0" cellpadding="0" cellspacing="0">
						<%					Iterator itr = list.iterator();
											String desc	 = null;	
											String packDesc	 = null;
											int count	=0;
											String deptDesc="";
											while(itr.hasNext()){
												form			=	(MasterCssdsetTbl)itr.next(); 
												deptDesc = ""; 
												if(form.getMasterDepartmentTbl()!=null && form.getMasterDepartmentTbl().getDepartmentDesc()!=null && !form.getMasterDepartmentTbl().getDepartmentDesc().equals("")){
												     deptDesc=form.getMasterDepartmentTbl().getDepartmentDesc();
												} 
												if(count==0){
													packDesc = (String)form.getMatServiceHeaderSpTblByPackage().getMaterialDesc();%>						
													<tr><td><b><%=packDesc%></b></td>
													<td align="right"><b>Rs. &nbsp;<%=charge%></b></td></tr>
						<%
												}
												desc	=	(String)form.getMatServiceHeaderSpTblByCssdMaterialId().getMaterialDesc();						
												count++;
						%>						
												<tr><td><%=count%>)&nbsp;&nbsp;<%=desc%>
						<%						if(desc.contains("DOCTOR FEES")){%>
													(<%=deptDesc%>)</td></tr>
						<%	}
						}%>						
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</div>
		</div>
	</body>
</html>