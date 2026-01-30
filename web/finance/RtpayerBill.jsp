<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="payerbill" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" /> 
<jsp:useBean id="status" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" />
<jsp:useBean id="payerName" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<title>..:: Neura - FinalReceipt ::..</title>
		<script>
			function set(target){
				document.insertForm.dispatch.value=target;
			}
			function summaryBill(){
				<% 	if(request.getAttribute("generatePdfPrintForPayerCon")!=null && !request.getAttribute("generatePdfPrintForPayerCon").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("generatePdfPrintForPayerCon").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% 	}%>
			}
			
			function detailBill(){
				<% 	if(request.getAttribute("detailedPdfPrint")!=null && !request.getAttribute("detailedPdfPrint").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("detailedPdfPrint").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% 	}%>
			}
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			
			$(document).ready(function () {
				<% 	String corrHouseNp	=	"";
					String corrStreetNo	=	"";
					String corrCityNo	=	"";
					String dischargeDateandTime="";
					String admitDateandTime="";
					if(request.getAttribute("FormBean")!=null){
						payerbill=(PatientMainMenuVO)request.getAttribute("FormBean");
						if(payerbill.getHouseno()!=null && !payerbill.getHouseno().equals("")){
						corrHouseNp		=	payerbill.getHouseno();
					}
					if(payerbill.getStreet()!=null && !payerbill.getStreet().equals("")){
						corrStreetNo	=	payerbill.getStreet();
					}
					if(payerbill.getCity()!=null && !payerbill.getCity().equals("")){
						corrCityNo		=	payerbill.getCity();
					}
					if(payerbill.getDischargeDate()!=null && !payerbill.getDischargeDate().equalsIgnoreCase("")){
						dischargeDateandTime=payerbill.getDischargeDate();
					}
					if(payerbill.getDischargeTime()!=null && !payerbill.getDischargeTime().equalsIgnoreCase("")){
						dischargeDateandTime=dischargeDateandTime+" & "+payerbill.getDischargeTime();
					}
					if(payerbill.getAdmitDate()!=null && !payerbill.getAdmitDate().equalsIgnoreCase("")){
						admitDateandTime=payerbill.getAdmitDate();
					}
					if(payerbill.getAdmitTime()!=null && !payerbill.getAdmitTime().equalsIgnoreCase("")){
						admitDateandTime=admitDateandTime+" & "+payerbill.getAdmitTime();
					}
					}
					if(request.getAttribute("fStatus")!=null){
						status=(PatientMainMenuVO)request.getAttribute("fStatus");
					}
					if(request.getAttribute("pbeanpay")!=null){
						payerName=(PatientMainMenuVO)request.getAttribute("pbeanpay");
					}%>
			});	
		</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
				<%  int status1=0;
					try{
						status1 = status.getStatus();
					}catch(Exception e){}
					if(status1==1){%>
						<h3>FINAL BILL</h3>
				<%  }
					if(status1==0){ %>
						<h3>INTERIM BILL</h3>
				<% 	}%>
				</div>
				<FORM name="insertForm" action="Rtfinalbill.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td>
								<table width="100%" border="0">
									<tbody>
										<tr >
											<td width="9%" align=right>Patient Id:</td>
											<td width="20%" ><b><%=payerbill.getPatientId()%></b>
												<input type="hidden"  id="patientId"  size="15" maxlength="15" readonly="readonly" name="patientId" value="<%=payerbill.getPatientId()%>"/> 
											</td>
											<td width="15%" align=right>Episode Id:</td>
											<td width="23%" ><b><%=payerbill.getEpisodeId()%></b><input type="hidden"  id="episodeId" readonly="readonly" size="15" name="episodeId" value="<%=payerbill.getEpisodeId()%>"/></td>
											<td width="15%" align=right>Bill No:</td>
											<td width="23%" ><b><%=payerbill.getReceiptNo()%></b><input type="hidden"  id="billNo" readonly="readonly" size="15" name="billNo" /></td>
										</tr>
										<tr >
											<td align=right>Patient Name: </td>
											<td><b><%=payerbill.getPatientName()%></b>
											<input type="hidden"  id="patientName" readonly="readonly" size="25" name="patientName" value="<%=payerbill.getPatientName()%>"/> 
											</td>
											<td align=right >Age:</td>
											<td><b><%=payerbill.getAge()%></b><input type="hidden"  id="age" readonly="readonly" size="15" name="age" value="<%=payerbill.getAge()%>"/>
												<input type="hidden" id="dateofBirth" name="dateofBirth"/></td>
											<td align=right>Gender:</td>
											<td><b><%=payerbill.getGender()%></b><input type="hidden"  id="gender" readonly="readonly" size="15" name="gender" value="<%=payerbill.getGender()%>"/></td>
										</tr>
										<tr >
											<td rowspan="2" align=right>Address:</td>
											<td rowspan="2"><b><%=corrHouseNp+"\n"+corrStreetNo+"\n"+corrCityNo%></b>
											</td>
											<td align=right >Ref Doctor:</td>
											<td><b><%=payerbill.getRefDoctor()%></b><input type="hidden"  id="refDoctor" readonly="readonly" size="15" name="refDoctor" value="<%=payerbill.getRefDoctor()%>"/></td>
											<td align=right>Ref Hosp:</td>
											<td><b><%=payerbill.getRefHospital()%></b><input type="hidden"  id="refHospital" readonly="readonly" size="15" name="refHospital" value="<%=payerbill.getRefHospital()%>"/></td>
										</tr>
										<tr >
											<td align=right >Admit Date & Time:</td>
											<td><b><%=admitDateandTime%></b><input type="hidden"  id="admitDate"  size="15" readonly="readonly" name="admitDate" value="<%=admitDateandTime%>" /></td>
											<td align=right >Disc Date & Time:</td>
											<td><b><%=dischargeDateandTime%></b><input type="hidden"  id="discDate"  size="15" readonly="readonly" name="discDate" value="<%=dischargeDateandTime%>"/></td>
										</tr>
										<tr >
											<td height="27" align=right>Attending Dr:</td>
											<td><b><%=payerbill.getConsultingDr()%></b><input type="hidden"  id="consultingDr" readonly="readonly" size="15" name="consultingDr" value="<%=payerbill.getConsultingDr()%>" /></td>
											<td align=right >PayerPlan:</td>
										<%	if(!(payerbill.getPatientId()).equalsIgnoreCase("") && payerbill.getPatientId()!=null){
												Hashtable ht= util.getTPAListpayer(payerbill.getPatientId(),payerbill.getEpisodeId());
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												String id=""; String desc="";
												int g=listOfIds.size();
												if(listOfIds!=null){			
													for(int i=0;i<listOfIds.size();i++){
														id = listOfIds.get(i).toString();
														desc = ht.get(id).toString();%>      				
											<td><b><%=desc%></b></td> 	 
										<%			}
												} 
											} %>         
											<td colspan="2"></td> 
										</tr>
										<tr class=even>		 
										</tr>
									</tbody>
								</table>
							</td>	
						</tr>
					</table>  
				   <script id="xmlDataIsland" type="xml/data">
					<companies>
					<%  ArrayList patientList=new ArrayList();
						if(request.getAttribute("payerbilllist")!=null){
							patientList =(ArrayList)request.getAttribute("payerbilllist");
						}
						if(patientList.size()>0 && patientList!=null){
							Iterator it1 = patientList.iterator();
							while(it1.hasNext()){
								PatientMainMenuVO pBean=(PatientMainMenuVO)it1.next();%>
						<company>
							<serName><%=pBean.getSerName()%></serName>
							<genDate><%=pBean.getGenDate()%></genDate>
							<quantity><%=pBean.getQuantity()%></quantity>
							<payerContribution><%=pBean.getPayerContribution()%></payerContribution>
							<patientContribution><%=pBean.getPatientContribution()%></patientContribution>
						</company>
					<%		}
						}%>
					</companies>
					</script>
					<script type="text/javascript">

						//	create ActiveWidgets data model - XML-based table
						var table = new AW.XML.Table;

						//  get reference to the xml data island node
						var xmlNode = document.getElementById("xmlDataIsland");

						// extract xml string
						var xmlString = xmlNode.innerHTML;

						//	assign xml data
						table.setXML(xmlString);

						//	define column labels
						var columns = ["Particulars", "Date", "Qty", "PayerAmount", "PatientAmount"];

						//	create ActiveWidgets Grid javascript object
						var obj = new AW.UI.Grid;

						//	assign unique id for the grid element
						obj.setId("myGrid");
						obj.setStyle("width","99%");
						//	set number of columns, rows
						obj.setColumnCount(5);
						obj.setColumnWidth([175,100,100,125,100]);
						obj.setRowCount(<%=patientList.size()%>);

						//	provide column labels
						obj.setHeaderText(columns);

						//	define data formats
						var str = new AW.Formats.String;
						var num = new AW.Formats.Number;

						//	set data formats
						obj.setCellFormat([str, str, str, str, str,str]);

						//	provide external model as a grid data source
						obj.setCellModel(table);

						//	write grid html to the page
						document.write(obj);
						obj.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};

					</script>	
					<TABLE class=data id="bill" width="100%"> 
						<TR>
							<TH height="22" colSpan=7 align=right class=tblFooters>  
								<input type="button" name="back" id="back" value="Back" onclick="history.back();"/>
								<input type="button" name="summary" id="summary" value="Summary Bill" onclick="summaryBill();"/>
								<input type="button" name="detail" id="detail" value="Detail Bill" onclick="detailBill();"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
							</TH>
						</TR>   
					</TABLE>
				</form>
			</div>
		</div>	
	</body>
</html>