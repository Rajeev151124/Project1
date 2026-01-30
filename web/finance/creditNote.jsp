<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.NumberFormat"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
 <jsp:useBean id="form" class="com.cgsl.neura.bean.CreditNoteTbl" scope="page" />
	<script>
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);	
	%>
		function saveValidations(target){
			var pid = document.getElementById('patientId').value;
			if(pid==""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Credit Note', 
					message:  'Enter Patient Id', 
					timeout:   2000 
				});
				return false;
			}
			var due = document.getElementById('totalDueAmt').value;
			var amt = document.getElementById('creditNoteAmount').value;
			if(due<0){
				if(amt>0){
					var dueAmt = due.split("-");
					if(parseFloat(amt)!=parseFloat(dueAmt[1])){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Credit Note', 
							message:  'Credit amount should be equal to Total Due Amount', 
							timeout:   2000 
						});
						document.getElementById('creditNoteAmount').value = "";
						document.getElementById('creditNoteAmount').focus();
						return false;
					}
				}else{
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Credit Note', 
						message:  'Enter Credit Amount', 
						timeout:   2000 
					});
					document.getElementById('creditNoteAmount').focus();
					return false;
				}
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Credit Note', 
					message:  'No Credit Amount for this patient', 
					timeout:   2000 
				});
				return false;
			}
			document.insertForm.dispatch.value=target;
			return true;
		}
		function validatePatID(target){
			var pid=document.getElementById("patientId").value;
			if(pid==""){
				alert("Enter Patient ID");
				document.getElementById("patientId").focus();
				return false;
			}
			document.insertForm.dispatch.value=target;
			return true;
		}
		function validateCreditNo(target){
			var no=document.getElementById("creditNoteId").value;
			if(no==""){
				alert("Enter Credit Note No");
				document.getElementById("creditNoteId").focus();
				return false;
			}
			document.insertForm.dispatch.value=target;
			return true;
		}
		function validateCreditAmt(amt){
			var due = document.getElementById('totalDueAmt').value;
			if(due<0){
				if(amt>0){
					var dueAmt = due.split("-");
					if(parseFloat(amt)!=parseFloat(dueAmt[1])){
						alert("Credit amount should be equal to Total Due Amount");
						document.getElementById('creditNoteAmount').value = "";
						document.getElementById('creditNoteAmount').focus();
					}
				}else{
					alert("Enter Credit Amount");
					document.getElementById('creditNoteAmount').focus();
				}
			}
		}
		function set(target){
			document.insertForm.dispatch.value=target;
		}
		function MM_openBrWindow(theURL,winName,features){ 
			window.open(theURL,winName,features);
		}
		var wind=""; 
		function printFile(crId){
			wind = window.open("Prints/CRNT"+crId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		}
		function closeWin(){
			if(wind && wind.open() && !wind.closed)wind.close();
		}
		function ismaxlength(obj){
			var mlength=obj.getAttribute? parseInt(obj.getAttribute("maxlength")) : ""
			if (obj.getAttribute && obj.value.length>mlength)
				obj.value=obj.value.substring(0,mlength)
		}
		$(document).ready(function (){
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			//document.getElementById('hiddentable').style.display = "none";
		<%	if(request.getAttribute("status")!=null){
				String status =(String)request.getAttribute("status"); 
					if(request.getAttribute("creditId")!=null){
					String creditNo=(String)request.getAttribute("creditId");%>
					document.getElementById("tempId").value='<%=creditNo%>';
					$('<div></div>').appendTo('body')
						.html('<div><h6><%=status%> <br> Do you want to print details?</h6></div>')
						.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								No: function () {
									$(this).dialog("close");
								},
								Yes: function () {
									document.insertForm.dispatch.value	=	'print';
									$("#insertForm")[0].submit();
									$(this).dialog("close");
								}
							},
							close: function (event, ui) {
								$(this).remove();
							}
						});
				<%}else{%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Credit Note', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		 <% 	}
			}  	%>
	<%		if(request.getAttribute("printCrId")!=null){
				String id = request.getAttribute("printCrId").toString(); %>
				printFile('<%=id%>');
		<% 	}
			double dis=0,rAmt=0,vAmt=0,tAmt=0,selfShare=0,payerShare=0;
			double totDue = 0;
			String name="";
			String age="";
			String gender="";
			String address="";
			String refDoc="";
			String refHos="";
			String docName="";
			String creditNoteNo = "";
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			if(request.getAttribute("CreditNoteBean")!=null){
				form=(CreditNoteTbl)request.getAttribute("CreditNoteBean");
				if(form!=null){
					if(form.getCreditNoteId()!=null){%>
						document.getElementById("creditNoteId").value='<%=form.getCreditNoteId()%>';
						document.getElementById("tempId").value='<%=form.getCreditNoteId()%>';
						document.getElementById("print").disabled=false;
			<%		} 	
					if(form.getPatientDetailsTbl()!=null){
						if(form.getPatientDetailsTbl().getFirstName()!=null){
							name=form.getPatientDetailsTbl().getFirstName();
						}if(form.getPatientDetailsTbl().getLastName()!=null){
							name=name+" "+form.getPatientDetailsTbl().getLastName();
						}if(form.getPatientDetailsTbl().getDob()!=null){
							age=util.convertDatetoAge(sdf.format(form.getPatientDetailsTbl().getDob()));
						}if(form.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							gender=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}if(form.getPatientDetailsTbl().getCorrHsno()!=null && form.getPatientDetailsTbl().getCorrStreet()!=null && form.getPatientDetailsTbl().getCorrCity()!=null){
							address=form.getPatientDetailsTbl().getCorrHsno()+"\n"+form.getPatientDetailsTbl().getCorrStreet()+"\n"+form.getPatientDetailsTbl().getCorrCity();
						}%>
						document.getElementById("patientId").value='<%=form.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patientName").value='<%=name%>';
						document.getElementById("age").value='<%=age%>';
						document.getElementById("gender").value='<%=gender%>';
		<%			}if(form.getEpisodeDetailsTbl()!=null){
						if(form.getEpisodeDetailsTbl().getRefHospital()!=null){
							refHos=form.getEpisodeDetailsTbl().getRefHospital();
						}if(form.getEpisodeDetailsTbl().getRefDoctor()!=null){
							refDoc=form.getEpisodeDetailsTbl().getRefDoctor();
						}if(form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
							if(form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
								docName=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
						}%>
						document.getElementById("episodeId").value='<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
						document.getElementById("refDoctor").value='<%=refDoc%>';
						document.getElementById("refHospital").value='<%=refHos%>';
						document.getElementById("consultingDr").value='<%=docName%>';
		<%			}if(form.getTotalBillAmount()!=null){%>
						document.getElementById("totalBillAmount").value='<%=form.getTotalBillAmount()%>';
		<%			}if(form.getTotalDiscountAmount()!=null){
						dis=form.getTotalDiscountAmount();%>
						document.getElementById("totalDiscountAmount").value='<%=form.getTotalDiscountAmount()%>';
		<%			}if(form.getTotalRefundAmount()!=null){
						rAmt=form.getTotalRefundAmount();%>
						document.getElementById("totalRefundAmount").value='<%=form.getTotalRefundAmount()%>';
		<%			}
					double sum = dis + rAmt;
					double netAmt=0.00;
					if(form.getTotalBillAmount()!=null){
						netAmt=form.getTotalBillAmount();
					}
					netAmt=netAmt-sum;
					form.setNetAmount(netAmt);
					if(form.getSelfUtilizedAmount()!=null){%>
						document.getElementById("selfUtilizedAmount").value='<%=form.getSelfUtilizedAmount()%>';
		<%			}if(form.getPayerUtilizedAmount()!=null){
						payerShare=form.getPayerUtilizedAmount();%>
						document.getElementById("payerUtilizedAmount").value='<%=form.getPayerUtilizedAmount()%>';
		<%			}
					if(form.getNetAmount()!=null){%>
						document.getElementById("netAmount").value='<%=form.getNetAmount()%>';
		<%			}if(form.getPatientPaidAmount()!=null){
						selfShare=form.getPatientPaidAmount();%>
						document.getElementById("patientPaidAmount").value='<%=form.getPatientPaidAmount()%>';
		<%			}
					totDue = netAmt - payerShare;
					totDue = totDue - selfShare;
					form.setTotalDueAmount(totDue);
					if(form.getTotalDueAmount()!=null){%>
						document.getElementById("totalDueAmount").value='<%=form.getTotalDueAmount()%>';
		<%				if(form.getTotalDueAmount()!=0){%>
							document.getElementById("patientId").readOnly=true;
							document.getElementById("afocus").style.display='none';
		<%				}
					}
					if(form.getCreditNoteAmount()!=null){%>
						//document.getElementById("creditNoteAmount").value='<%=form.getCreditNoteAmount()%>';
						document.getElementById("creditAmt2").value='<%=form.getCreditNoteAmount()%>';
		<%			}if(form.getReceivedBy()!=null){%>
						document.getElementById("receivedBy").value='<%=form.getReceivedBy()%>';
		<%			}if(form.getReasonForCreditNote()!=null){%>
						document.getElementById("reasonForCreditNote").value='<%=form.getReasonForCreditNote()%>';
		<%			}if(form.getPhoneNo()!=null){%>
						document.getElementById("phoneNo").value='<%=form.getPhoneNo()%>';
		<%			}
				}	
			}%>
		}); 
		// Patient SFS  
			function GetValueFromChild(id,name,epdId,epdType,epdDate,status) {
				document.getElementById("patientId").value		=	id;
				document.getElementById("episodeId").value		=	epdId;
				document.getElementById("patientName").value	=	name;
			}
	</script>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>CREDIT NOTE</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="creditNoteAction.do" method="post">
					<table width="98%">
						<tbody>
							<tr >
								<td width="12%"  >Patient ID</td>
								<td width="30%" >
									<input type="text" id="patientId"  name="patientId" />
									&nbsp;<a id="afocus" href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
										<img border="0" src="images/icon_sfs.gif" class="icon">
									</a>
									&nbsp;<input type="submit" name="fetchDetails" value="Search" onClick="return validatePatID('fetchDetails')"/>
								</td>
								<td width="14%" >Episode ID</td>
								<td width="14%" ><input type="text" id="episodeId" readonly="readonly"  name="episodeId" /></td>
								<td width="9%" >Credit Note No</td>
								<td width="20%" >
									<input type="text" id="creditNoteId"  name="creditNoteId" value="<%=creditNoteNo%>"/>		  
									&nbsp;<input type="submit" name="" value="Search" onClick="return validateCreditNo('fetchCreditNoteNoDetails')"/>			
								</td>
							</tr>
							<tr >
								<td  width="12%">Patient Name </td>
								<td width="30%">        
									<input type="text" id="patientName" readonly="readonly"  name="patientName" />		  </td>
								<td  width="14%">Age</td>
								<td width="14%"><input type="text" id="age" readonly="readonly"  name="age" />
								</td>
								<td  width="9%">Gender</td>
								<td width="20%"><input type="text" id="gender" readonly="readonly"  name="gender" /></td>
							</tr>
							<tr >
								<td rowspan="2">Address</td>
								<td width="30%" rowspan="2">
									<textarea name="address" id="address"  cols="16" readonly="readonly" rows="3"><%=address%></textarea>				   </td>
								<td width="14%">Ref Doctor</td>
								<td width="14%"><input type="text" id="refDoctor" readonly="readonly"  name="refDoctor"/></td>
								<td  width="9%">Ref Hosp</td>
								<td width="20%"><input type="text" id="refHospital" readonly="readonly"   name="refHospital"/></td>
							</tr>
							<tr >
								<td width="14%" height="27" >Consulting Dr</td>
								<td colspan=3>
								<input type="text" id="consultingDr" readonly="readonly"  name="consultingDr" value=""/>
								</td> 
							</tr>        
						</tbody>
					</table>
					<table  id="bill" width="98%">
						<thead>
							<tr align="center">
								<td colspan="10" align="left"><fieldset class="step"><legend>Particulars</legend></fieldset></td>
							</tr>
						</thead>
						<tr >
							<td width="23%">Bill Amount</td>
							<td width="77%"><input type="text" name="totalBillAmount" id="totalBillAmount"  readOnly/></td>
						</tr>
						<tr >
							<td>Discount</td>
							<td><input type = "text" name="totalDiscountAmount" id="totalDiscountAmount"  readOnly/></td>
						</tr>
						<tr >
							<td>Returns Amount </td>
							<td><input type="text" name="totalRefundAmount" id="totalRefundAmount"  readOnly/></td>
						</tr>
						<tr >
							<td>Net Amount </td>
							<td><input type = "text" name="netAmount" id="netAmount"  readOnly/></td>
						</tr>
						<tr >
							<td>Self Utilized  Amount</td>
							<td><input type="text" name="selfUtilizedAmount" id="selfUtilizedAmount"   readonly="readOnly"/></td>
						</tr>
						<tr >
							<td>Payer Utilized Amount </td>
							<td><input type="text" name="payerUtilizedAmount" id="payerUtilizedAmount"   readonly="readOnly"/></td>
						</tr>
						<tr >
							<td>Patient Paid Amount </td>
							<td><input type="text" name="patientPaidAmount" id="patientPaidAmount"  readonly="readOnly"/></td>
						</tr>
						<tr >
							<td height="15">Due Amount </td>
							<td><input type="text" name="totalDueAmount" id="totalDueAmount"   readonly="readOnly"/></td>
						</tr>
						<tr >
							<td height="15">Credit Amount Given</td>
							<td><input type="text" name="creditAmt2" id="creditAmt2"  readonly="readOnly"/></td>
						</tr>
						<tr >
							<td height="15">Total Due Amount </td>
							<% 	double totalDueAmt = 0.00;
								double creditAmt=0.00;
								String readOnly = "";
								if(form.getCreditNoteAmount()!=null){
									readOnly = "readOnly";
									creditAmt= form.getCreditNoteAmount();
								}
								totalDueAmt = totDue +creditAmt;%>
							<td><input type="text" name="totalDueAmt" id="totalDueAmt" value="<%=totalDueAmt%>"  readonly="readOnly"/></td>
						</tr>
					</table >
					<table  id="bill" width="98%">
						<thead>
							<tr align="center">
								<td colspan="10" align="left"><fieldset class="step"><legend>Details</legend></fieldset></td>
							</tr>
						</thead>
						<tr >
							<td>Credit Amount </td>
							<td><input type="text" name="creditNoteAmount" id="creditNoteAmount" class="input_field_medium validate[optional,custom[amount]]"  <%=readOnly%>  /></td>
							<td >Cash Recieved By</td>
							<td><input type="text" name="receivedBy" id="receivedBy"  <%=readOnly%> maxlength="40" /></td>
						</tr>
						<tr ><td width="23%">Reason for giving credit note </td>
							<td >
								<textarea name="reasonForCreditNote" id="reasonForCreditNote" cols="30" rows="3" maxlength="100" onkeyup="return ismaxlength(this)" <%=readOnly%> ></textarea>
							</td>
							<td width="20%" >Phone No.</td>
							<td width="30%"><input type="text" name="phoneNo" id="phoneNo" class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[10]]"  <%=readOnly%> /></td>	
						</tr>
					</table>
					<table  id="bill" width="98%">
						<tr > 
							<td colspan="2">
								<div align="right">
									<input type="hidden" id="tempId" name="tempId"  /> 
									<input type="submit" value="Save" id="save" onclick="return saveValidations('saveCreditNote');">
									<input type="submit" value="Print" id="print" name="print" disabled onclick="set('print');">
									<input type="submit" value="Reset" id="reset" onclick="set('reset');">
									<input type="hidden" id="dispatch" name="dispatch" /> 
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								</div>
							</td>    
						</tr>
					</table>
				</form>	
			</div>	
		</div>
	</body>