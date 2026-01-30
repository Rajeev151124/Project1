<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<%  SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.CardiologyResultTbl" scope="page" />
		<script>
			$(function(){
				$(function() {
				  $('#dateFrom').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						constrainInput: true,
						changeMonth: true,
						changeYear: true
				   });
				});
			});//]]> 
			$(function(){
				$(function() {
				   $('#dateTo').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						constrainInput: true,
						changeMonth: true,
						changeYear: true
				   });
				});
			});
			
			function set(target){
				document.printresult.dispatch.value=target;
			}
			
			/*function printSample(patID,epiID,cardioResultId,testID,resultDesc,age,gender,patientDOB,printcount){
				
				document.getElementById("patientId").value=patID;
				document.getElementById("episodeId").value=epiID;
				document.getElementById("cardiologyResultId").value=cardioResultId;
				document.getElementById("PrTestId").value=testID;
				document.getElementById("PrResultDesc").value=resultDesc;
				document.getElementById("age").value=age;
				document.getElementById("gender").value=gender;
				document.getElementById("PrPatientDOB").value=patientDOB;
				document.getElementById("pCount").value=printcount;
				document.printresult.dispatch.value	=	'cardiologySampleRePrint';
				$('#printresult').trigger('submit');
			}*/
			    function printCardSample(cardioResultId){
					 var url		=	'cardiologyFinalPrint.jsp?cardiologyResultId='+cardioResultId;
					 window.open(url,'','scrollbars=yes, resizable=yes,height=800, width=700');
				}
				$(function() {
					var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
					previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientStatusOpen",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
					},
					select: function( event, ui ) {
						$( "#patientId" ).val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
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
				     .append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+ "-" +item.episodeID+ "</a>" )
					.appendTo( ul );
				};	
			});
			
			function resetServiceValue(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				var table = document.getElementById("t1");
				for(var i = table.rows.length - 1; i > 0; i--)
				{
					table.deleteRow(i);
				}
			}
		
		$(document).ready(function () {
				$("#printresult").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("empty")!=null) { %>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Cardiology Print Result', 
			            message:  'No result found', 
			            timeout:   2000 
			        });
			 <% }if(request.getAttribute("printFormId")!=null && !request.getAttribute("printFormId").equals("")){
					String id = request.getAttribute("printFormId").toString();%>
					printFile('<%=id%>');
			<%	}
				if(request.getAttribute("display")!=null && request.getAttribute("display").equals("display")){
					if(request.getAttribute("dateFrom")!=null){
						String fromDate=request.getAttribute("dateFrom").toString();%>
						document.getElementById('dateFrom').value='<%=fromDate%>'
			<%		}if(request.getAttribute("dateTo")!=null){
						String toDate=request.getAttribute("dateTo").toString();%>
						document.getElementById('dateTo').value='<%=toDate%>'
			<%		}if(request.getAttribute("patId")!=null){
						String patId=request.getAttribute("patId").toString();%>
						document.getElementById('patientId').value='<%=patId%>'
			<%		}
				}else{%>
					$("#dateFrom").val(dateFormat(new Date(), "DD/MM/YYYY"));
					$("#dateTo").val(dateFormat(new Date(), "DD/MM/YYYY"));  
			<%	}
				ArrayList list=new ArrayList();
				//ArrayList list1=new ArrayList();
				if(request.getAttribute("printResultList")!=null){	
					list =(ArrayList)request.getAttribute("printResultList");
					//list1 =(ArrayList)request.getAttribute("printResultList");
				}%>				 
		});	
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			function MM_openBrWindow(theURL,winName,features) {
			  window.open(theURL,winName,features);
			}
			var wind=""; 
			function printFile(patientId){
				wind = window.open("Prints/cardiologyPrint"+patientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			function searchValidation(){
				if((document.getElementById('patientId').value=="") && (document.getElementById('dateFrom').value=="" && document.getElementById('dateTo').value=="")){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Cardiology Print Result', 
			            message:  'Enter Patient ID or Date range for search', 
			            timeout:   2000 
			        });
					return false;
				}
			}
		</script>
	</head>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Cardiology Print Details</h3>    
				</div>
				<FORM name="printresult" id="printresult" action="cardioPrintSummary.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="100%">
								<table width="100%">
									<tbody>										
										<tr >
											<td align="right" width="47%" >Patient ID</td>
											<td width="53%">
												<input type="text" maxlength="10" name="patientId"  id="patientId" />&nbsp;&nbsp;
													<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>
											</td>
										</tr>
										<tr >
											<td align=right width=47%>Date [From - To] </td>
										  <td><input type="text" name="dateFrom" id="dateFrom" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/>
												- 
											   <input type="text" name="dateTo" id="dateTo" class="input_field_medium validate[custom[custdate],future[#dateFrom],past[now]] text-input datepicker" />
											</td>
										</tr>
									
										<tr>
											<th colspan="2" class=tblFooters align="right" >
												<input type='submit'  value="Search" onclick="set('cardioPrintResultsearch');return searchValidation();"/>
												<input type="button" id="reset" name="reset" value="Reset" onclick="resetServiceValue();">
											</th>
										</tr>
									</tbody>
								</table>
							</td>
						</tr>
						<tr>
							<td> 
								<table border="0" id="t1" width=100%>
									<tbody>
										<tr class="hder">
											<th>Date</th>
											<th>Patient ID</th>
											<th>Patient Name</th>
											<th>Episode ID</th>
											<th>Service Name</th>
											<th>Prescribed By</th>
											<th>Print</th>
										</tr>
			  
			<%			
							if(list.size()>0 ){
								String patId="";
								String patName="";
								String episodeId="";
								//String age = "";
								//String gender ="";
								//String patientDOB = "";
								//String resultDesc="";
								//int serviceId=0;
								String serviceName="";
								String prescribedBy="";
								String genDate	= "";
								int cardioResultId=0;
								//int printCount=0;
								
								Iterator it1 = list.iterator();
								while(it1.hasNext()){
									CardiologyResultTbl cardioPrintBean= (CardiologyResultTbl)it1.next();
									if(cardioPrintBean.getPatientDetailsTbl()!=null){
										String fName	=	"";
										String lName	=	"";
										if(cardioPrintBean.getCardiologyResultId()!=null && !cardioPrintBean.getCardiologyResultId().equals("")){
											cardioResultId	=	cardioPrintBean.getCardiologyResultId();
										}
										if(cardioPrintBean.getGeneratedDate()!=null && !cardioPrintBean.getGeneratedDate().equals("")){
											genDate	=	sdf.format(cardioPrintBean.getGeneratedDate());
										}										
										if(cardioPrintBean.getPatientDetailsTbl().getPatientId()!=null && !cardioPrintBean.getPatientDetailsTbl().getPatientId().equals("")){
											patId=cardioPrintBean.getPatientDetailsTbl().getPatientId();
										}
										if(cardioPrintBean.getPatientDetailsTbl().getFirstName()!=null && !cardioPrintBean.getPatientDetailsTbl().getFirstName().equals("")){
											fName	=	cardioPrintBean.getPatientDetailsTbl().getFirstName();
										}
										if(cardioPrintBean.getPatientDetailsTbl().getLastName()!=null && !cardioPrintBean.getPatientDetailsTbl().getLastName().equals("")){
											lName	=	cardioPrintBean.getPatientDetailsTbl().getLastName();
										}
										patName=fName+" "+lName;
										/*if(cardioPrintBean.getPatientDetailsTbl().getDob()!=null){
											age	=	util.findAgeFromDOB(cardioPrintBean.getPatientDetailsTbl().getDob());
											patientDOB   =   sdf.format(cardioPrintBean.getPatientDetailsTbl().getDob());
										}
										if(cardioPrintBean.getPatientDetailsTbl().getMasterGenderTbl()!=null && cardioPrintBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
											gender	=	cardioPrintBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
										}
										if(cardioPrintBean.getPrintCount()!=null && cardioPrintBean.getPrintCount()!=0){
											printCount=cardioPrintBean.getPrintCount();
										}if(cardioPrintBean.getAssignParametersTbl()!=null && cardioPrintBean.getAssignParametersTbl().getMasterTestTbl()!=null ){
											if(cardioPrintBean.getAssignParametersTbl().getMasterTestTbl().getTestId()!=null && !cardioPrintBean.getAssignParametersTbl().getMasterTestTbl().getTestId().equals("")){
												serviceId=cardioPrintBean.getAssignParametersTbl().getMasterTestTbl().getTestId();
											}
											if(cardioPrintBean.getAssignParametersTbl().getMasterTestTbl().getTestDesc()!=null && !cardioPrintBean.getAssignParametersTbl().getMasterTestTbl().getTestDesc().equals("")){
												serviceName=cardioPrintBean.getAssignParametersTbl().getMasterTestTbl().getTestDesc();
											}								
										}*/
										if(cardioPrintBean.getGeneratedBy()!=null && !cardioPrintBean.getGeneratedBy().equals("")){
											prescribedBy=cardioPrintBean.getGeneratedBy();
										}if(cardioPrintBean.getEpisodeServiceRenderedTbl()!=null&&cardioPrintBean.getEpisodeServiceRenderedTbl().getServiceAlias()!=null&&!cardioPrintBean.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
											serviceName = cardioPrintBean.getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase();
										}
									}
									if(cardioPrintBean.getEpisodeDetailsTbl()!=null){
										episodeId=cardioPrintBean.getEpisodeDetailsTbl().getEpisodeId();
									}	%>
										<tr>
											<td><%=genDate%></td>
											<td><%=patId%></td>
											<td><%=patName%></td>
											<td><%=episodeId%></td>	
											<td><%=serviceName%></td>
											<td><%=prescribedBy%></td>
											<td><input type="button" value="Print" id="print" name="print" onclick="printCardSample('<%=cardioResultId%>')" /></td>
											<td>&nbsp;</td>
										</tr>
			<%					}
							} %>
									</tbody>
								</table>
							</td>
						</tr>
						<input type="hidden" name="patientId" id ="patientId"  />
						<input type="hidden" name="episodeId" id ="episodeId" />
						<input type="hidden" name="cardiologyResultId" id ="cardiologyResultId"  />
						<input type="hidden" name="PrTestGroupId" id ="PrTestGroupId" />
						<input type="hidden" name="PrTestId" id ="PrTestId"  />
						<input type="hidden" name="PrResultDesc" id ="PrResultDesc" />
						<input type="hidden" name="age" id ="age" />
						<input type="hidden" name="gender" id ="gender" />
						<input type="hidden" name="PrPatientDOB" id ="PrPatientDOB" />
						<input type="hidden" name="pCount" id ="pCount" />
						<input type="hidden" name="dispatch" value=""/>
					</table>
				</FORM>
			</div>	
		</div>	
	</body>
