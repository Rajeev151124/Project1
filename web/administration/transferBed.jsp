<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.SearchBedInputVO" %>
<%@ page import="com.cgsl.neura.bean.BookBedTbl" %>
<%@ page import="com.cgsl.neura.bean.TransferBedOutputVO" %>
<% Utility util = Utility.getInstance(); 
Hashtable nursingListHt		 = 	util.getNursingStationListForOp();
	Hashtable bedListHt		 = 	util.getBedListForOp();%>
<jsp:useBean id="svo" class="com.cgsl.neura.bean.SearchBedInputVO" scope="page" />
<jsp:useBean id="svo1" class="com.cgsl.neura.bean.SearchBedInputVO" scope="page" />
<jsp:useBean id="bvo" class="com.cgsl.neura.bean.BookBedTbl" scope="page" />
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<link href="css/aw.css" rel="stylesheet">
		<script src="js/aw.js" type="text/javascript"></script>
		<script>
			$(function() {
				/*$('#desFromDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy'
				});
				$('#desToDate').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy'
				});
				$('#fromDate').datepicker({ 
					 dateFormat: 'dd/mm/yy'
				});*/
			});
          
			document.addEventListener("DOMContentLoaded", function(){
				var button = document.getElementById("showRoomStatus");
				if(button){
					button.addEventListener("click",function(event){
					var transferValidate = $('#transferbed').validationEngine('validate');
						if(transferValidate){
							event.target.disabled = true;
							MM_openBrWindow('searchbookbed.do','123','width=600,height=400,scrollbars=Yes'); 
						}
						setTimeout(function(){
							event.target.disabled = false;
						},1000);
				   });
                }
			});
		   
			function set(target){
				if(target=="reset"){
					$('#reasonForTransfer').removeClass("validate[required]");
					$('#floorId').removeClass("validate[required]");
				}
				document.transferbed.dispatch.value=target;				
			}
			/* function MM_openBrWindowPatient(theURL,winName,features) {
				window.open(theURL,winName,features);
			} */
			function GetValueFromChild(id,firstName,alias,gender,bloodGroup,DOB,age,mobile,city,country,state,pinCode) {
				document.getElementById("patientID").value=id;
			}
			function showTransfered(){
				//document.getElementById('TransferBedId').style.display="table-row";
			}
			window.onload = function() {
				document.getElementById("transferRequest").disabled=true;
				<%	if(request.getAttribute("ThrowAlert")!=null && !request.getAttribute("ThrowAlert").equals("")){
					String alert =request.getAttribute("ThrowAlert").toString();		
					%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'BED TRANSFER', 
							message:  '<%=alert%>', 
							timeout:   2000 
						});
					<%
				  }
				
					if(request.getAttribute("TransferBedFormBean")!=null){
						svo =(SearchBedInputVO)request.getAttribute("TransferBedFormBean");
					} 
					ArrayList transferList=new ArrayList();
					if(request.getAttribute("TransferBedList")!=null){
						transferList =(ArrayList)request.getAttribute("TransferBedList");
					}
					if(request.getAttribute("TransferBedList")!=null){
						ArrayList tList =(ArrayList)request.getAttribute("TransferBedList");		
						if(tList.size()==0){%>
							jQuery.blockUI({ 
								theme:     true, 
								title:    'BED TRANSFER', 
								message:  'No records found', 
								timeout:   2000 
							});
				<%		}
					}
					if(request.getAttribute("transferStatus")!=null){		
						String tID = (String)request.getAttribute("transferStatus");%>		
						jQuery.blockUI({ 
							theme:     true, 
							title:    'BED TRANSFER', 
							message:  'Bed transfered successfully \n Transfer ID : '+'<%=tID%>', 
							timeout:   2000 
						});
				<%	}else if(request.getAttribute("status")!=null){
						String status = (String)request.getAttribute("status");%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'BED TRANSFER', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}
					if(request.getAttribute("BookBedInputVO")!=null){
						bvo = (BookBedTbl)request.getAttribute("BookBedInputVO");%>
						$('#srcDestBedDetailsDiv').show();
						$('#srcBedDetailsandDestBedDetailsDiv').show();
						document.getElementById('showRoomStatus').style.display="table-row";
			<%	} %>
					self.close();
			}
			function setIdValue(bookingID,bedName){
				document.getElementById("transferRequest").disabled=false;
			<%	 if(transferList.size()>0 && transferList!=null){
					Iterator it1 = transferList.iterator();
					while(it1.hasNext()){
						TransferBedOutputVO addVO = (TransferBedOutputVO)it1.next();	
					 String bed =addVO.getBedName();
					 String svalue = addVO.getBookingID()+";"+addVO.getLineID();%>
					var bookID = '<%=addVO.getBookingID()%>';
					var bname = '<%=bed%>'; 
					if(bookingID==bookID && bedName==bname){
						document.getElementById("selectedBookingID").value = '<%=svalue%>';
					}
			<%		}
				}%>					
			}
			function searchValidations(target){
				var bookingID=document.transferbed.bookingID.value;	
				var patientID=document.transferbed.patientID.value;	
				//var fromDate=document.transferbed.fromDate.value;		
				//var departmentID=document.transferbed.departmentID.value;				
				//var doctorID=document.transferbed.doctorID.value;				
				//var wardID=document.transferbed.wardID.value;
				if(bookingID=="" && patientID=="" ){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'BED TRANSFER', 
						message:  'Enter any search criteria', 
						timeout:   3000 
					});
					$('#patientID').focus();
					
					return false;	
				}
				$('#reasonForTransfer').removeClass("validate[required]");
				$('#desFromDate').removeClass("validate[required]");
				$('#desToDate').removeClass("validate[required]");
				$('#desDepartmentID').removeClass("validate[required]");
				$('#desDoctorID').removeClass("validate[required]");
				$('#desWardID').removeClass("validate[required]");
				document.transferbed.dispatch.value=target;
				return true;
			}
			function MM_openBrWindow(theURL,winName,features) {
				var srcFDate=document.transferbed.srcFromDate.value;		
				var srcTDate=document.transferbed.srcToDate.value;
				var srcFromDate = new Date();
				var srcToDate = new Date();
				var srcFArr = srcFDate.split("/");
				var srcTArr = srcTDate.split("/");
				srcFromDate.setFullYear(srcFArr[2],srcFArr[1]-1,srcFArr[0]);
				srcToDate.setFullYear(srcTArr[2],srcTArr[1]-1,srcTArr[0]);
				var reasonForTransfer=document.transferbed.reasonForTransfer.value;		
				var fromDate=document.transferbed.desFromDate.value;		
				var toDate=document.transferbed.desToDate.value;
				var floorId = document.transferbed.floorId.value;
				var srcDoctorID=document.transferbed.srcDoctorID.value;				
				var cDate = new Date();
				var fDate = new Date();
				var dateArr = fromDate.split("/");
				fDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
				var tDate = new Date();
				var toArr = toDate.split("/");
				tDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
				if(tDate.getTime() < fDate.getTime()){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'BED TRANSFER', 
						message:  'To date should be greater than from date', 
						timeout:   3000 
					});
					document.transferbed.desToDate.value = "";
					document.transferbed.desToDate.focus();
					return false;
				}
				if(fDate.getTime() < cDate.getTime()){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'BED TRANSFER', 
							message:  'From date should not be a past date', 
							timeout:   2000 
						});
						document.transferbed.desFromDate.value = "";
						document.transferbed.desFromDate.focus();
						return false;
				}
				var transferValidate = $('#transferbed').validationEngine('validate');
				if(transferValidate){
					theURL = theURL +'?dispatch=search&patientID='+ document.transferbed.desPatientID.value +
					'&fromDate=' + document.transferbed.desFromDate.value +'&toDate=' + document.transferbed.desToDate.value +
					'&doctorID='+document.transferbed.srcdoctorID.value+'&floorId=' + document.transferbed.floorId.value+'&nursingStationId=' + document.transferbed.nursingStationId.value+'&ipBedId=' + document.transferbed.ipBedId.value+
					'&fromTransfer=fromTransfer&selectedBookingID=' +document.transferbed.sBookingID.value+ 
					'&srcToDate=' + document.transferbed.srcToDate.value + '&srcFromDate=' + document.transferbed.srcFromDate.value + 
					'&lineID=' +document.transferbed.lineID.value + '&reasonID=' +document.transferbed.reasonForTransfer.value+
					'&bedId='+document.transferbed.bedId.value;
					//window.open(theURL,winName,features);
				//	var targetWin = window.open(theURL,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
				var targetWin = window.open(theURL,'123','scrollbars=yes');
					//targetWin.focus();
				}else{
					return false;
				}				
				
			}
			function sample(){
				alert(document.getElementById('departmentID').value);
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL	=	""+pageURL+"?criteria="+criteria;
				var left = (screen.width/2)-(w/2)+85;
				var top = (screen.height/2)-(h/2)-32;
				var targetWin = window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				//targetWin.focus();
			}
			$(document).ready(function(){
					
				$("#transferbed").validationEngine();				
			});
			
			/* function viewHistory(){
				var value=document.getElementById('sBookingID').value;
				window.open('changeHistory.jsp?name=Booking Id&id='+value,'127','width=500,height=300')
			} */
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchBookBedPatientDetails",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$( "#patientID" ).val( ui.item.id );
						$( "#bookingID" ).val( ui.item.bookingId );
						document.getElementById("bookingID").readOnly=true;
						document.getElementById("patientID").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientID").value='';
							document.getElementById("bookingID").value='';
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name + "-" + item.age + "-" + item.gender + "-" + item.bedName+"-"+item.rateType+ "-" +item.episodeId+ " </a>" )
					.appendTo( ul );
					
				};	
				
			});
			function resetServiceValues(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
				document.getElementById("bookingID").value='';
				document.getElementById("bookingID").readOnly=false;
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Transfer Bed</h3>    
            </div>
			<form name="transferbed" id="transferbed" action="searchtransferbed.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td width="98%">
							<table width="100%">
								<tbody>									
									<tr >
										<td width="50%" align=right>Booking ID </td>
										<%	String bID = "";
											if(svo.getBookingID()!=null)
												bID = svo.getBookingID();%>				
										<td ><input type="text" class="input_field_medium" id="bookingID" size="15" maxlength="14" name="bookingID" value="<%=bID%>" />
										&nbsp;</td>
									</tr>
									<tr >
										<td width="50%" align=right>Patient ID</td>
										<%	String pID = "";
											if(svo.getPatientID()!=null)
												pID = svo.getPatientID();%>				
										<td ><input type="text" class="input_field_medium" id="patientID" size="15" name="patientID" value="<%=pID%>" maxlength="14"/>
										&nbsp;
										<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
										<!--<input type="button" value="..." onclick="PopupCenter('patientIPDSFS.jsp','111',835,650,'search');"/> --> </td>
									</tr>
									<!-- <tr>
										<td width="50%" align=right>Date</td>
										<td >
											<input type="text" class="input_field_medium validate[custom[custdate],maxSize[10]]" id="fromDate" maxlength="10" name="fromDate" />
										</td>
									</tr> -->
									<tr>
										<th class=tblFooters align=right colspan=5>
											<input name="search" type="submit" id="search" value="Search" onclick="return searchValidations('search')"/>
											<input name="reset" type="submit" id="reset" value="Reset" onclick="set('reset');"/>
											<input type="submit" name="resetPage" id="resetPage" style="display:none;" onclick="set('reset');"/>
											
										&nbsp;</th>
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
					<tr>
						<td>
							<script id="xmlDataIsland" type="xml/data">
							<companies>
							<%
							
							 if(transferList.size()>0 && transferList!=null){
								Iterator it1 = transferList.iterator();
								while(it1.hasNext()){
									TransferBedOutputVO addVO = (TransferBedOutputVO)it1.next();
									String bed = addVO.getBedName();
									String fdate ="",tdate="";
									String age="";
									String doctor="";
									String roomType="";
									String name="";
									String gender="";
									String SDATE_FORMAT = "dd/MM/yyyy";
									java.text.SimpleDateFormat ssdf = new java.text.SimpleDateFormat(SDATE_FORMAT);	
							
									if(addVO.getFromDate()!=null){
										fdate = ssdf.format(addVO.getFromDate());
									}	
									if(addVO.getToDate()!=null){
										tdate = ssdf.format(addVO.getToDate());
									}
									if(addVO.getDocName()!=null){
										doctor = addVO.getDocName();
									}
									if(addVO.getRateTypeName()!=null){
										roomType = addVO.getRateTypeName();
									}
									if(addVO.getPatientID()!=null){
										name = util.getPatientNameFromId(addVO.getPatientID());
									}
									if(addVO.getGender()!=null){
										gender = addVO.getGender();
									}
									if(addVO.getAge()!=null){
										age = addVO.getAge();
									}
									String svalue = addVO.getBookingID()+";"+addVO.getLineID();
							
							%>
								<company>
									<BookingID><%=addVO.getBookingID()%></BookingID>
									<BedNO><%=bed%></BedNO>
									<RoomType><%=roomType%></RoomType>
									<FromDate><%=fdate%></FromDate>
									<ToDate><%=tdate%></ToDate>
									<Doctor><%=doctor%></Doctor>
									<PatientID><%=addVO.getPatientID()%></PatientID>
									<PatientName><%=name%></PatientName>
									<Age><%=age%></Age>
									<PatientGender><%=gender%></PatientGender>
								</company>
								<%}}%>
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
								var columns = ["Booking ID","Bed NO.", "Room Type", "From Date", "To Date", "Doctor", "Patient ID", "Patient Name","Age", "Patient Gender"];

								//	create ActiveWidgets Grid javascript object
								var obj = new AW.UI.Grid;

								//	assign unique id for the grid element
								obj.setId("myGrid");
								obj.setStyle("width","97%");
								//	set number of columns, rows
								obj.setColumnCount(10);
								obj.setRowCount(<%=transferList.size()%>);

								//	provide column labels
								obj.setHeaderText(columns);

								//	define data formats
								var str = new AW.Formats.String;
								var num = new AW.Formats.Number;

								//	set data formats
								obj.setCellFormat([str, str, str, str, str,str,str,str,str,str]);

								//	provide external model as a grid data source
								obj.setCellModel(table);

								//	write grid html to the page
								document.write(obj);
								obj.onCellClicked = function(event, col, row){setIdValue((this.getCellText(0, row)),(this.getCellText(1, row)))};

							</script>
						</td>
					</tr>
					<tr>
						<td>
							<table width="100%">
								<tr>      	
									<th class=tblFooters align="right" width="100%" >
										<input type="hidden" name="selectedBookingID" id="selectedBookingID"/>
										<input  id="transferRequest" name="transferRequest" type="submit"  value="Transfer Request" onclick="set('transferRequest')" />
									&nbsp;</th>
								</tr> 
							</table>
						</td>
					</tr>
					<tr>
					<td width="100%">
					<div id="srcDestBedDetailsDiv" style="display:none;">
					<table width="100%">
					<tr align="left">
						<td align="left" width="100%" colspan="2">
							<fieldset class="step"><legend>Source / Destination Bed Details</legend></fieldset>
						</td>
					</tr>
					<tr >
						<td align=right>Patient ID</td>
							<input type="hidden" name="sBookingID" id="sBookingID" value="<%=bvo.getBookingId()%>"/>
							<input type="hidden" name="lineID" id="lineID" value="<%=bvo.getLineId()%>"/>
												<%	
													String DATE_FORMAT = "dd/MM/yyyy";
													java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
													Calendar cal 	= 	Calendar.getInstance();
													cal.setTime(new Date(System.currentTimeMillis()));
													cal.add(Calendar.DAY_OF_YEAR, 1);
													String pid = "";
													String pname ="";
													String fd = "", td = "";
													String srcdept ="";
													String srcdoc ="";
													String srcrt="";
													String wardId="";
													String srcbedcode="";
													String RateType = "";
													String Floor = "";
													int bedId = 0;
													long srcdoctorID = 0;
													String date=sdf.format(new Date());
													String toDate1=sdf.format(cal.getTime());
													if(bvo!=null){
														if(bvo.getPatientDetailsTbl()!= null){
															pid = bvo.getPatientDetailsTbl().getPatientId();
														}
														if(bvo.getPatientDetailsTbl()!= null && bvo.getPatientDetailsTbl().getFirstName()!=null){
															if(bvo.getPatientDetailsTbl().getFirstName()!= null && bvo.getPatientDetailsTbl().getLastName()!=null){
																pname =bvo.getPatientDetailsTbl().getFirstName()+" "+bvo.getPatientDetailsTbl().getLastName();
															}else{
																pname =bvo.getPatientDetailsTbl().getFirstName();
															}
														}
														Calendar from = Calendar.getInstance();
														Calendar to = Calendar.getInstance();
														java.text.SimpleDateFormat dsdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
														if(bvo.getDateFrom()!=null){
															String arrFrom[] =dsdf.format( bvo.getDateFrom()).split("-");
															from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
															fd = sdf.format(from.getTime());
														}	
														if(bvo.getDateTo()!=null){
															String arrTo[] =dsdf.format( bvo.getDateTo()).split("-");
															to.set(Integer.parseInt(arrTo[0]),Integer.parseInt(arrTo[1])-1,Integer.parseInt(arrTo[2]));						
															td = sdf.format(to.getTime());
														}
														
														if(bvo.getEmpDetailsTbl()!=null && bvo.getEmpDetailsTbl().getFirstName()!=null){
															srcdoc = bvo.getEmpDetailsTbl().getFirstName();
														}
														if(bvo.getEmpDetailsTbl()!=null && bvo.getEmpDetailsTbl().getEmployeeId()!=null){
															srcdoctorID = bvo.getEmpDetailsTbl().getEmployeeId();
														}
														if(bvo.getMasterBedTbl()!=null){
															srcbedcode = bvo.getMasterBedTbl().getBedCode();
														}
														if(bvo.getMasterBedTbl()!=null && bvo.getMasterBedTbl().getBedId()!=null){
															 bedId = bvo.getMasterBedTbl().getBedId();
														}
														if(bvo.getMasterRateTypeTbl()!=null && bvo.getMasterRateTypeTbl().getRateTypeDesc()!=null){
															RateType = bvo.getMasterRateTypeTbl().getRateTypeDesc();
														}
														if(bvo.getMasterBedTbl()!=null && bvo.getMasterBedTbl().getNursingCategoryTbl()!=null && bvo.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
															Floor = bvo.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
														}
													}		  		                
												%>
							<td width="51%" >
								<input style="width:206px" type="text" id="desPatientID" value="<%=pid%>" size="15" name="desPatientID" disabled="disabled" />
							</td>
							</tr>
								<tr >
									<td width="49%" align=right>Patient Name</td>
									<td ><input type="text" id="desPatientName" value="<%=pname%>" size="30" name="desPatientName" disabled/>
									&nbsp;</td>
								</tr>
						</table></div>
					</td>
					</tr>
					<tr>
						<td valign="top">
						<div id="srcBedDetailsandDestBedDetailsDiv" style="display:none;">
							<table width="100%" border="0">
								<tr>
									<td width="50%">
										<table width="100%">
											<tbody>												
												<tr >
													<td width="49%" align=left colspan="2"><fieldset class="step"><legend>Source Bed Details</legend></fieldset></td>
												</tr>
												<tr >
													<td align=right>Date</td>
													<td ><input type="text" id="srcFromDate" value="<%=fd%>" size="11" name="srcFromDate" readOnly="true" /> -                  
													 <input type="text" id="srcToDate" value="<%=td%>" size="11" name="srcToDate" readOnly="true" /></td>
												</tr>
												<tr >
													<td align=right>Doctor </td>
													<td ><input type="text" id="srcDoctorID" name="srcDoctorID" size="30" value="<%=srcdoc%>" disabled />                      </td>
													<input type="hidden" id="srcdoctorID" name="srcdoctorID" size="30" value="<%=srcdoctorID%>" disabled />
												</tr>
												<tr>
													<td align=right>Floor </td>
													<td ><input type="text" id="floor" name="floor" size="30" value="<%=Floor%>" disabled />                      </td>
												</tr>
												<tr>
													<td align=right>RateType </td>
													<td ><input type="text" id="ratetype" name="ratetype" size="30" value="<%=RateType%>" disabled />                      </td>
												</tr>
												<tr>
													<td align=right>Bed No </td>
													<td ><input type="text" id="srcBedNo" name="srcBedNo" size="30" value="<%=srcbedcode%>" disabled />                      </td>
												</tr>
												
											</tbody>
										</table>
									</td>
									<td>
										<table width="100%">
											<tbody>												
												<tr >
													<td width="45%" align=left colspan="2"><fieldset class="step"><legend>Destination Bed Details</legend></fieldset></td>													
												</tr>
												<TR >
													<TD width=36% align=right>Reasons For Transfer <span class="mandatory">*</span></TD>
													<td ><select  style="width:164px" id="reasonForTransfer" name="reasonForTransfer" class="input_field_mdropdown validate[required]">
														<option value=""> Select </option>
						<% 									try{
																Hashtable ht= util.getReasonForTransferList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																if(listOfIds!=null){
																	for(int i=0;i<listOfIds.size();i++){
																		id = Integer.parseInt(listOfIds.get(i).toString());
																		desc = ht.get(id).toString(); %>
																			<option value="<%=id%>"> <%=desc%> </option>
											 <%        				} 
																}
															}catch(Exception ex){ex.printStackTrace();}%>
														</select>
													</TD>    
												</TR>
												<tr >
													<td align=right>Date [From - To] <span class="mandatory">*</span></td>
													<td ><input type="text" class="input_field_small validate[required,custom[custdate],future[now],past[#desToDate],maxSize[10]] text-input datepicker" id="desFromDate" maxlength="10" name="desFromDate" value="<%=date%>" readOnly="true"/> - 
														<input type="text" class="input_field_small validate[required,custom[custdate],future[now],past[#desToDate],maxSize[10]]" id="desToDate" maxlength="10"  name="desToDate" value="<%=toDate1%>" readOnly="true" />
													</td>
												</tr>
												<TR>
													<td align=right>Floor<span class="mandatory">*</span></td>
													<td>  
														<select style="width:164px" id="floorId" name="floorId"   class="input_field_mdropdown validate[required]">
														<option value="">Select</option>
											<% 			try {	    
															Hashtable ht		= 	util.getFloorList();
															ArrayList listOfIds =	(ArrayList) ht.get("Ids");
															Integer id			=	0; 
															String desc			=	"";
															int floorId			=	0;
															if(svo.getFloorId() != null) {
																floorId		=	svo.getFloorId(); 
															}
															if(listOfIds!=null){
																for(int i=0;i<listOfIds.size();i++) {
																	id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																	desc 			= 	ht.get(id).toString();
																	if(floorId	==	id) {	%>
																		<option value="<%=id%>" selected> <%=desc%></option>
												<%					} else {	%>
																		<option value="<%=id%>" > <%=desc%></option>
												<% 					}				
																}
															}
														} catch (Exception e) {
															e.printStackTrace();
														} 	%>
														</select>
													</td>
												</TR>
                     <tr id="nurseValues" style="display:none;">
							<td align=right>Nursing Station<span class="mandatory">*</span></td>
									<td align=left>  
										<select id="nursingStationId" name="nursingStationId" onchange="getBedName(this.value,'ipBedId')"  class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<%		try {
										ArrayList listOfIds =	(ArrayList)nursingListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	nursingListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
										</select>
									</td></tr>
								<tr style="display:none;">	<td align=right>Bed<span class="mandatory">*</span></td>
									<td align=left>  
										<select id="ipBedId" name="ipBedId" class="input_field_mdropdown validate[required]" onChange="showTransfered()">
										<option value="">Select</option>
										<%		try {
										ArrayList listOfIds =	(ArrayList)bedListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	bedListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
										</select>
									</td>
									
								</tr>
								<tr  height="52">
									<td width="45%" align=right>&nbsp;</td>
									<td >&nbsp;</td>
								</tr>
							</table>
							</td>
						</tr>
												<tr  height="27">
													<td width="45%" align=right>&nbsp;</td>
													<td >&nbsp;</td>
												</tr>
											</tbody>
										</table>
									</td>
								</tr>
							</table>
							<table width="100%">
								<tr>
									<th class=tblFooters align=right colspan=5>
										<input type="hidden" name="bedId" id="bedId" value="<%=bedId%>"/>
										<input  style="display:none" name="showRoomStatus" type="button" id="showRoomStatus" value="Show Room Status"  />
										<!--  <input type="button" id="View History" value="View History" onClick="viewHistory()" /> -->
										
										<input  style="display:none;" id="TransferBedId" name="TransferBedId" type="submit"  value="Transfer Bed" onclick="set('transferbed')" />
										<input type="hidden" name="dispatch" id="dispatch"/>
									</th>
								</tr>
							</table>
							</div>
						</td>
					</tr>    
				</table>
			</form>
		</div>
		</div>
	</body>
