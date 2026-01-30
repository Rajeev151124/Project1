<%@ page import="com.cgsl.neura.bean.PaymentApportionmentWorkListVO"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PaymentApportionmentWorkListVO" scope="page" />
	<head>
		<link type="text/css" rel="stylesheet" href="css/aw.css"/>
		<script type="text/javascript" src="js/aw.js"></script>
		<script type="text/javascript">
			
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy'
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy'
				})
			});
			
			function setValue(val,val1) {
				document.getElementById("displayPA").disabled	=	false;
				document.getElementById("patientId").value 		= 	val;
				document.getElementById("episodeId").value=val1;
			}	
			
			function set(target) {
				document.saveForm.dispatch.value				=	target;
			}
			
			function loadValues() {
				document.getElementById("displayPA").disabled	=	true;
		<%		if(request.getAttribute("formBean") != null) {
					form 				=	(PaymentApportionmentWorkListVO) request.getAttribute("formBean");	%>
					document.getElementById("fromDate").value	=	'<%=form.getFromDate()%>';
					document.getElementById("toDate").value		=	'<%=form.getToDate()%>';
		<%		}
				ArrayList paWorkList	=	new ArrayList();
				if(request.getAttribute("paWorkList") != null) {
					paWorkList 			=	(ArrayList)request.getAttribute("paWorkList");
				}	%>
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine();
		<%		if(request.getAttribute("status") != null) {
					String status 		=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Payment Apportionment WorkList', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		} 	%>
				loadValues();
			});
			
			function removeValidation(){
				$('#fromDate').removeClass("validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker");
				$('#toDate').removeClass("validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker");
			}
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Payment Apportionment WorkList</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="paymentApportionmentWorkListAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td align="right">Episode Creation Date [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker"  maxlength="10" /> -
								<input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" maxlength="10" /></td>
						</tr>
						<tr>
							<th align="right" colspan="2">
								<input type="submit" id="search" name="search" value="Search" onclick="set('searchPaymentApportionmentWorkList');" />
								<input type="submit" name="reset" id="reset" value="Reset" onclick="set('reset');return removeValidation();" />
							</th>
						</tr>
						<tr>
							<td colspan="2">
								<script id="xmlDataIsland" type="xml/data">
									<companies>
				<%			 			try {
											Iterator it								=	paWorkList.iterator();
											while(it.hasNext()) {
												PaymentApportionmentWorkListVO pa	=	(PaymentApportionmentWorkListVO)it.next();	%>
												<company>
													<PatientId><%=pa.getPatientId()%></PatientId>
													<PatientName><%=pa.getPatientName()%></PatientName>
													<EpisodeType><%=pa.getEpisodeType()%></EpisodeType>
													<EpisodeId><%=pa.getEpisodeId()%></EpisodeId>
												</company>
				<%							}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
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
									var columns = ["Patient Id","Patient Name", "Episode Type", "Episode Id"];
									//	create ActiveWidgets Grid javascript object
									var obj = new AW.UI.Grid;
									//	assign unique id for the grid element
									obj.setId("myGrid");
									obj.setStyle("width","99%");
									obj.setStyle("height","250");
									obj.setColumnWidth([100,150,100,150]);
									//	set number of columns, rows
									obj.setColumnCount(4);
									obj.setRowCount(<%=paWorkList.size()%>);
									//	provide column labels
									obj.setHeaderText(columns);
									//	define data formats
									var str = new AW.Formats.String;
									var num = new AW.Formats.Number;
									//	set data formats
									obj.setCellFormat([str,str,str,str]);
									//	provide external model as a grid data source
									obj.setCellModel(table);
									//	write grid html to the page
									document.write(obj);
									//obj.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};
									obj.onCellClicked = function(event, col, row){setValue(this.getCellText(0, row),this.getCellText(3, row))};
								</script>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right">
								<input type="submit" name="displayPA" id="displayPA" value="Make Payment Apportionment" disabled="true" onclick="set('displayPaymentApportionment');"/>
							</td>
						</tr>
					</table>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="patientId" name="patientId"/>
					<input type="hidden" id="episodeId" name="episodeId"/>
				</form>		
			</div>	
		</div>
	</body>