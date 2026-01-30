<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df = new DecimalFormat("#0.00"); %>

<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.PatientPaymentApportionmentTbl" scope="page" />
<jsp:useBean id="form2" class="com.cgsl.neura.bean.PatientPaymentApportionmentTbl" scope="page" />
<jsp:useBean id="form3" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" />
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
%>
		<script>
		function dynamicCal(iteration) {
			$('#chequeDate'+iteration).datepicker({ 
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		}
		$(function(){
			$(function() {
			   $('#date').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
			 $('#chequeDate2').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
			});
		});
		$(function(){
			$(function() {
			   $('#cdate').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
		});
		<%		if(request.getAttribute("printCrId")!=null){
			String id = request.getAttribute("printCrId").toString(); %>
			printFile('<%=id%>');
	<% 	}%>
		
		
		function printFile(crId){
			wind = window.open("Prints/CRNT"+crId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		}
		function MM_openBrWindow(theURL,winName,features) { 
			window.open(theURL,winName,features);
		}
			
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 6,
				source: "ajaxAction.do?dispatch=searchAdvanceReceipts",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 300
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					document.getElementById("patientId").readOnly=true;
					$(" #patientName").val( ui.item.name );
					document.getElementById("patientName").readOnly=true;
					$(" #tAmount").val( ui.item.amount );
					document.getElementById("tAmount").readOnly=true;
					$(" #rAmount").val( ui.item.amount );
					document.getElementById("rAmount").readOnly=true;
					$(" #episodeId").val( ui.item.episodeId );
					document.getElementById("episodeId").readOnly=true;
					$(" #receiptId").val( ui.item.receiptId );
					document.getElementById("receiptId").readOnly=true;
					$(" #etype").val( ui.item.etype );
					document.getElementById("etype").readOnly=true;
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
					if (this.value.includes(validOptions[i])) {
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
				.append( "<a>" + item.id + "-" + item.name +"-" + item.receiptId +"-" + item.episodeId +"-" + item.billDate +"-" + item.amount +  "</a>" )
				.appendTo( ul );
				
			};	
		});
			
			function resetPatientValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("episodeId").value='';
				document.getElementById("episodeId").readOnly=false;
			}
			
			function mandatory() {
				var patientId=document.getElementById("patientId").value;
				if(patientId==""){
					alert("Please select the  PatientId:");
					document.getElementById("patientId").focus();
					return false;
				}else								
					return true;
			}			
			function viewHistory(){
				var value=document.getElementById('patientId').value;
				window.open('changeHistory.jsp?name=Patient Id&id='+value+'&tableName=patient_payment_apportionment_tbl','127','width=500,height=300')
			}
			
			function addRowToTable(obj1,obj2,obj3,obj4,obj5,obj6,obj7){
				var tbl=document.getElementById('tblSample2');
				var lastRow=tbl.rows.length;
				var iteration=lastRow-1;
				var row=tbl.insertRow(lastRow);
				var cell0=row.insertCell(0);
				var textNode=document.createTextNode(iteration);
				cell0.appendChild(textNode);

				var cell1=row.insertCell(1);
				var el1=document.createElement('input');
				el1.type='text';
				el1.name='txtRow1'+iteration;
				el1.id='txtRow1'+iteration;
				el1.readOnly=true;
				el1.size=25;
				
				el1.value=obj1;
				cell1.appendChild(el1);
			

				var cell2=row.insertCell(2);
				var el2=document.createElement('input');
				el2.type='text';
				el2.name='txtRow2'+iteration;
				el2.id='txtRow2'+iteration;
				el2.readOnly=true;
				el2.size=30;
				el2.maxLength=2;
				el2.value=obj2;
				cell2.appendChild(el2);

				var cell3=row.insertCell(3);
				var el3=document.createElement('input');
				el3.type='text';
				el3.name='txtRow3'+iteration;
				el3.id='txtRow3'+iteration;
				el3.readOnly=true;
				el3.size=10;
				el3.maxLength=2;
				el3.value=obj3;
				cell3.appendChild(el3);

				var cell4=row.insertCell(4);
				var el4=document.createElement('input');
				el4.type='text';
				el4.name='txtRow4'+iteration;
				el4.id='txtRow4'+iteration;
				el4.readOnly=true;
				el4.size=15;
				el4.value=obj4;
				cell4.appendChild(el4);

				
			}
			function MM_openBrWindow(theURL,winName,features) { 
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function set(target){
				document.insertForm.dispatch.value=target;
			}
			function displayStatus(status,ID){
				if(status=="C"){
					alert("Successfully Created\n ID "+ID);
				}else  if(status=="U"){
				  alert("Succesfully Updated \n ID "+ID);		
				}
			}
			function displayStatus1(status){
				if(status=="E"){
					alert("Payment Apportion already exists");
				}else if(status=="F"){
					alert("Failure");
				}
			}
			window.onload = function() {
				<% if(request.getAttribute("depositRefund")!=null && !request.getAttribute("depositRefund").equals("")){ %>
				MM_openBrWindow("Prints/"+'<%=request.getAttribute("depositRefund").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		 	<%	}if(request.getParameter("patientId") != null && request.getParameter("patientId") != "") { %>
					document.getElementById("patientId").value	=	'<%=request.getParameter("patientId")%>';
			<%	}	
				String payerstr1 = "";
				String payerstr2 = "";
				String payerstr3 = "";
				String msg ="";
				ArrayList payerList = new ArrayList();
					if(request.getAttribute("payerlist")!=null){	
						payerList=(ArrayList)request.getAttribute("payerlist");%>
						document.getElementById("patientId").readOnly=true;
			<%		}
					if(payerList.size()==0){
						payerstr1="disabled";
						payerstr2="disabled";
						payerstr3="disabled";
					}
					if(payerList.size()==1){
						payerstr2="disabled";
						payerstr3="disabled";
					}
					if(payerList.size()==2){
						payerstr3="disabled";
					}
					if(request.getAttribute("Message")!=null){
						msg = (String)request.getAttribute("Message");%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'PATIENT PAYMENT APPORTIONMENT', 
							message:  '<%=msg%>', 
							timeout:   2000 
						});
				<%	}
					String status="";
					if(request.getAttribute("status")!=null){
						String st = (String)request.getAttribute("status");
						String otId= "";
						if(st.equals("C")||st.equals("U")){
							if(request.getAttribute("statusId")!=null){
								otId = (String) request.getAttribute("statusId");								
								status = "onload = displayStatus('"+st+"','"+otId+"')";
							}
						}else if(st.equals("E")||st.equals("F")){
							status = "onload = displayStatus1('"+st+"')";
						}
					}
					double payer1=0,payer2=0,payer3=0;
					String patId="";
					String epdId="";
					String patName="";
					if(request.getAttribute("payerBean")!=null){
						form1 =(PatientPaymentApportionmentTbl)request.getAttribute("payerBean");
						
					}
					if(request.getAttribute("PayerNames")!=null){
						form2 =(PatientPaymentApportionmentTbl)request.getAttribute("PayerNames");
						if(form2.getPatientDetailsTbl()!=null){
							patId=form2.getPatientDetailsTbl().getPatientId();
							patName=form2.getPatientDetailsTbl().getFirstName()+" "+form2.getPatientDetailsTbl().getLastName();
						}
						if(form2.getEpisodeDetailsTbl()!=null){
							epdId=form2.getEpisodeDetailsTbl().getEpisodeId();
						} 
					}%>
			}
			function setMethod(target){
				document.insertForm.dispatch.value = target;
			}
			
			function changeMandotory(value){
				
			if(value==1002 || value==1006){	
			
				$('#remarks2').toggleClass("validate[optional]");
			}else{
				$('#remarks2').addClass("validate[optional]");
			}
			
			if(value==1004 || value==1005){
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[optional]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional]");
				$('#chequeDate2').addClass("validate[required,text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[required,custom[onlyNumbers,maxSize[9]]]");
				$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[10]]]");
			}
			else if(value==1002 || value==1003 ){
				
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[optional]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[required],custom[onlyNumbers,minSize[1],maxSize[10]]]");
				$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[optional]");
				$('#remove').addClass("validate[optional]");
				$('#tid2').addClass("validate[required, custom[onlyNumbers,minSize[3],maxSize[5]]]");
			}
			else if(value==1001 || 1007){
				
				$('#amt2').addClass("validate[required,custom[amount]]");
			}
			
		}
	function addPaymentModeRows(){
			var mlastRow=document.getElementById('paymentTbl').rows.length-1;
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			if(lastRow < 20){
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				var cell10 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'paymentMode' + iteration;
				el0.id 			= 	'paymentMode' + iteration;
				cell10.align	=	'center'
				el0.className	=	'input_field_mdropdown validate[required]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption)						
				<% try{
					 Hashtable ht			=	util.getPaymentModeList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el0.options.add(objOption1)
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>
				el0.onchange	=	function (){paymentModeSelect(this.value,iteration);};				
				cell10.appendChild(el0);
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
					el1.type = 'text';
					el1.name = 'amt' + iteration;
					el1.id = 'amt' + iteration;
					el1.className	=	"input_field_small validate[required,custom[amount]]"; 
					el1.style.display='none';
					el1.style.direction='RTL';
					el1.onblur	=	function (){amountBalance(this.value,iteration);};
					cell1.align	=	'center'
					cell1.appendChild(el1);	
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'holderName' + iteration;
					el2.id = 'holderName' + iteration;
					el2.className	=	"input_field_medium validate[optional,custom[onlyLetterSp]]";  
					el2.style.display='none';
					cell2.align	=	'center'
					cell2.appendChild(el2);
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'cardNumber' + iteration;
					el3.id = 'cardNumber' + iteration;
					el3.className	=	"input_field_medium validate[optional, custom[onlyNumbers,maxSize[16]]]"; 
					el3.style.display='none';
					cell3.align	=	'center'
					cell3.appendChild(el3);	
				var cell14 		= 	row.insertCell(4);
				var el4 		= 	document.createElement('SELECT');
				el4.name 		= 	'bank' + iteration;
				el4.id 			= 	'bank' + iteration;
				el4.className	=	'input_field_mdropdown validate[optional]';
				el4.style.display='none';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				cell14.align	=	'center'
				el4.options.add(objOption)
				<% try{
					 Hashtable ht			=	util.getBankList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el4.options.add(objOption1)
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>																		
				cell14.appendChild(el4);
				var cell15 		= 	row.insertCell(5);
				var el5 		= 	document.createElement('SELECT');
				el5.name 		= 	'cardType' + iteration;
				el5.id 			= 	'cardType' + iteration;
				el5.className	=	'input_field_mdropdown validate[optional]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el5.style.display='none';
				el5.options.add(objOption)
				var objOption1	=	document.createElement('option');
				var objOption2	=	document.createElement('option');
				var objOption3	=	document.createElement('option');
				var objOption4	=	document.createElement('option');
				var objOption5	=	document.createElement('option');
				var objOption6	=	document.createElement('option');
				objOption1.text	=	"VISA Card"; 
				objOption1.value=	"VISA";
				objOption2.text	=	"VISA ELECTRON"; 
				objOption2.value=	"VISAELECTRON";
				objOption3.text	=	"MASTER CARD"; 
				objOption3.value=	"MASTERCARD";
				objOption4.text	=	"MAESTRO"; 
				objOption4.value=	"MAESTRO";
				objOption5.text	=	"CIRRUS"; 
				objOption5.value=	"CIRRUS";
				objOption6.text	=	"AMERICAN EXPRESS"; 
				objOption6.value=	"AMERICANEXPRESS";
				el5.options.add(objOption1);
				el5.options.add(objOption2)
				el5.options.add(objOption3)	
				el5.options.add(objOption4)
				el5.options.add(objOption5)
				el5.options.add(objOption6)
				cell15.align	=	'center'				
				cell15.appendChild(el5);
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
					el6.type = 'text';
					el6.name = 'batchNo' + iteration;
					el6.id = 'batchNo' + iteration;
					el6.className	=	"input_field_medium validate[optional]"; 
					el6.style.display='none';
					cell6.align	=	'center'
					cell6.appendChild(el6);
					
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'approvalNo' + iteration;
				el7.id = 'approvalNo' + iteration;
				el7.className	=	"input_field_medium validate[required]"; 
				el7.style.display='none';
				cell7.align	=	'center'
				cell7.appendChild(el7);

				var cell71 = row.insertCell(8);
				var el71 = document.createElement('input');
				el71.type = 'text';
				el71.name = 'tid' + iteration;
				el71.id = 'tid' + iteration;
				el71.className	=	"input_field_medium validate[required,custom[onlyNumbers,minSize[3]]]"; 
				el71.style.display='none';
				cell71.align	=	'center'
				cell71.appendChild(el71);
				
				var cell8= row.insertCell(9);
				var el8=document.createElement("input");
				el8.type='text';
				el8.name='chequeDate'+ iteration;
				el8.id='chequeDate'+ iteration;
				el8.className="input_field_medium validate[required, text-input datepicker]";
				el8.readOnly=true;				el8.style.display='none';
				cell8.align='center';
				cell8.appendChild(el8);
				
				var cell9= row.insertCell(10);
				var el9=document.createElement("input");
				el9.type='text';
				el9.name='chequeNeftRno'+ iteration;
				el9.id='chequeNeftRno'+ iteration;
				el9.className="input_field_medium validate[required]";
				el9.style.display='none';
				cell9.align='center';
				cell9.appendChild(el9);
												
				var cell10= row.insertCell(11);
				var el10=document.createElement("input");
				el10.type='text';
				el10.name='remarks'+ iteration;
				el10.id='remarks'+ iteration;
				el10.className="input_field_medium validate[optional]";
				el10.style.display='none';
				cell10.align='center';
				cell10.appendChild(el10);
									
				var cell11 = row.insertCell(12);
				var el11 = document.createElement('img');
				el11.name = 'rowDel' + iteration;
				el11.id = 'rowDel' + iteration;
				el11.src="images/delete.png";
				el11.onclick = function(){deleteRecordFromServicesTable(iteration)};
				cell11.appendChild(el11);
				dynamicCal(iteration);
					document.getElementById("paymentTblLength").value	=	lastRow;
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Pyament Mode', 
					message:  'Can Not Allow More Than 3 Rows ', 
					timeout:   2000 
				});
			}	
		}
		function deleteRecordFromServicesTable(index) {

		document.getElementById('rowDel' + index).onclick	=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
					},
					Yes: function () {
						var length=document.getElementById('paymentTbl').rows.length-1;
						document.getElementById("paymentTbl").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('paymentMode'+i).id			=	'paymentMode' + j;
								document.getElementById('paymentMode'+j).name		=	'paymentMode' + j;
								document.getElementById('paymentMode'+j).onchange 	= 	function() { paymentModeSelect(this.value,j)};
								document.getElementById('amt'+i).id					=	'amt' + j;
								document.getElementById('amt'+j).name				=	'amt' + j;
								document.getElementById('holderName' + i).id		=	'holderName' + j;
								document.getElementById('holderName' + j).name		=	'holderName' + j;
								document.getElementById('cardNumber' + i).id		=	'cardNumber' + j;
								document.getElementById('cardNumber' + j).name		=	'cardNumber' + j;
								document.getElementById('bank' + i).id				=	'bank' + j;
								document.getElementById('bank' + j).name			=	'bank' + j;
								document.getElementById('cardType' + i).id			=	'cardType' + j;
								document.getElementById('cardType' + j).name		=	'cardType' + j;
								document.getElementById('approvalNo' + i).id		=	'approvalNo' + j;
								document.getElementById('approvalNo' + j).name		=	'approvalNo' + j;
								document.getElementById('tid' + i).id		=	'tid' + j;
								document.getElementById('tid' + j).name		=	'tid' + j;
								document.getElementById('chequeDate'+i).id			=	'chequeDate' + j;
								document.getElementById('chequeDate'+j).name		=	'chequeDate' + j;
								document.getElementById('batchNo' + i).id			=	'batchNo' + j;
								document.getElementById('batchNo' + j).name			=	'batchNo' + j;
								document.getElementById('rowDel' + i).id			=	'rowDel' + j;
								document.getElementById('rowDel' + j).name			=	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
							}(i));	
						}
						document.getElementById('paymentTblLength').value		=	length-1;
						if(document.getElementById('paymentTblLength').value == 0) {
							document.getElementById("paymentTbl").style.display ="none";
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('paymentTblLength').value != 0){
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
					}
				}
			});
	}	
	function paymentModeSelect(value,iteration){
			if(document.getElementById("paymentMode"+iteration).value=='1001'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1002' || document.getElementById("paymentMode"+iteration).value=='1003'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="table";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("cardType"+iteration).style.display="table";
				document.getElementById("batchNo"+iteration).style.display="table";
				document.getElementById("approvalNo"+iteration).style.display="table";
				document.getElementById("tid"+iteration).style.display="table";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1004' || document.getElementById("paymentMode"+iteration).value=='1005'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="table";
				document.getElementById("remarks"+iteration).style.display="table";
				document.getElementById("rowDel"+iteration).style.display="table";
			}else{
				document.getElementById("amt"+iteration).style.display="none";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="none";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="none";
				document.getElementById("rowDel"+iteration).style.display="table";
			}
		}
		
	function paymentModeSelectInitial(){
		if(document.getElementById("paymentMode2").value=='1001'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1002' || document.getElementById("paymentMode2").value=='1003'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="table";
			document.getElementById("cardNumber2").style.display="table";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="table";
			document.getElementById("batchNo2").style.display="table";
			document.getElementById("approvalNo2").style.display="table";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1004' || document.getElementById("paymentMode2").value=='1005'){
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="table";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1006' ){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else{
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}		
	}
	function outs(out){
			document.getElementById("amt2").value = parseFloat(document.getElementById("rAmount").value);
		}
		function vcheck(){
			var rAmt	=	parseFloat(document.getElementById("rAmount").value);
			var depAmount	= 	parseFloat(document.getElementById("dAmount").value);
			if(rAmt>depAmount){
				if(payingAmt != totalAmt){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  'Amount not match in payment mode', 
					timeout:   2000 
				});
				return false;
			}
			}
		}
		function validationpaying(){
			var depAmount =  document.getElementById("tAmount").value;
			var rAmount= document.getElementById("rAmount").value; 
			if(parseInt(rAmount)>parseInt(depAmount)){
				jQuery.blockUI({ 
						theme:     true, 
						title:    'Payment', 
						message:  'RefundAmount is greater than DepositAmount', 
						timeout:   2000 
					});
					document.getElementById("rAmount").value = 0.0;
					document.getElementById("amt2").value = 0.0;
					return false;
			}else{	
				document.getElementById("amt2").value	= rAmount;
				return true;
				
			}
		}	
	function checkBalance(){
			var payingAmt	=	parseFloat(document.getElementById("rAmount").value);
			var depAmount	= 	parseFloat(document.getElementById("tAmount").value);
			var tbl 		= 	document.getElementById('paymentTbl');
			var lastRow 	= 	tbl.rows.length;
			var totalAmt	=	0.0;
			for(var i=2;i<lastRow;i++){
				if(document.getElementById("amt"+i).value != ""){
					totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
				}
			}
			if(payingAmt != totalAmt){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  'Amount not match in payment mode', 
					timeout:   2000 
				});
				return false;
			}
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
		function amountBalance(value,iteration){
				
				var tbl = document.getElementById('paymentTbl');
				var lastRow = tbl.rows.length;
				var amt=0.00;
				for(var i=3;i<lastRow;i++){
					if(document.getElementById("amt"+i).value !=''){
						amt	=	amt	+ parseFloat(document.getElementById("amt"+i).value);
					}	
				}
				var payingAmt	=	parseFloat(document.getElementById("rAmount").value);
				var remain		=	payingAmt	-	amt;
				if(remain >0){
					document.getElementById("amt2").value	=	remain;
				}else{
					document.getElementById("amt2").value	=	0.00;
				}
				
			}
		$(document).ready(function(){
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
				
			<%	if(request.getAttribute("status")!=null){
				String status1 =(String)request.getAttribute("status"); 
					if(request.getAttribute("creditId")!=null){
					String creditNo=(String)request.getAttribute("creditId");%>
					document.getElementById("tempId").value='<%=creditNo%>';
					document.getElementById("refundtype").value="AdvanceCancel";
					$('<div></div>').appendTo('body')
						.html('<div><h6><%=status1%> <br> Do you want to print details?</h6></div>')
						.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								No: function () {
									$(this).dialog("close");
								},
								Yes: function () {
									document.insertForm.dispatch.value	=	'print1';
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
						message:  '<%=status1%>', 
						timeout:   2000 
					});
		 <% 	}
			}  	%>
			
			});	
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Advance Cancellation</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="ipdRefundAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td colspan="2">
								<table width="100%">
									<tbody>										
										<tr >
											<td width="50%" align=right>Patient ID</td>
											<td width="50%" >
												<input type="text" id="patientId"  size="15" name="patientId" maxlength="14" value="<%=patId%>" /> 
												<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetPatientValues()"/>
												</td>
										</tr>
										<tr >
											<td align=right width="15%">Patient Name </td>
											<td width="15%"><input type="text" id="patientName" readonly="readonly"   size="20" name="patientName" value="<%=patName%>" /></td>
										</tr>
										<tr>
										<td align=right width="15%">Episode Id</td>
										<td><input type="text" size="15" readOnly name="episodeId" id="episodeId" value=""></td>
										</tr>
										<tr>
										<tr>
										<td align=right width="15%">Receipt Id</td>
										<td><input type="text" size="15" readOnly name="receiptId" id="receiptId" value=""></td>
										</tr>
										<tr>
										<td align=right width="15%">Total Paid Amount</td>
										<td><input type="text" size="15" readOnly name="tAmount" id="tAmount" value=""></td>
										</tr>
										<tr>
										<td align=right width="15%">RefundAmount</td>	
										<td><input type="text" size="15" readonly  name="rAmount" id="rAmount" onblur="validationpaying()"></td>
										</tr>
										<tr>
										<td align=right width="15%">UserName<span class="mandatory">*</span></td>	
										<td width="15%" ><select id="userID" name="userID" class="input_field_mdropdown validate[required]">
														<option value="" >Select</option>
														<%
														try {
															Hashtable ht = util.getUserList();
															ArrayList listOfIds = (ArrayList) ht.get("Ids");
															int id = 0;
															String desc = "";
															for (int i = 0; i < listOfIds.size(); i++) {
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();%>
															<option  value="<%=id%>"><%=desc%></option>
												<%			}
														} catch (Exception ex) {
															ex.printStackTrace();
														}%>
													</select>
									</td>
									</tr>
										<tr>
										<td align=right width="15%">Remarks</td>	
										<td><input type="text" size="50"  name="remarks" id="remarks"value="" ></td>
										</tr>
									</tbody>
								</table>
								<table width="60%" border="0" id="tblSample1" align="center">
								</table>
								
										<table width="100%" height="50%" border="0" id="tblSample2">
										<%Double totAmount=0.0;	
										Double DepositAmount=0.0;			
										if(request.getAttribute("totPayAmount")!=null){	
										totAmount=Double.parseDouble(request.getAttribute("totPayAmount").toString());
										}%> 
										
										
										<tr>
										<td colspan="7">
										<table width="100%" border="0" id="paymentTbl">
											<tr align="center">
												<td colspan="13" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
											</tr>
											<tr class="hder">
												<td width="10%">Payment Mode<span class="mandatory">*</span></td>
												<td width="5%">Amount<span class="mandatory">*</span></td>
												<td width="10%">Card Holder Name</td>
												<td width="10%">Card Number</td>
												<td width="8%">Bank</td>
												<td width="8%">Card Type</td>
												<td width="6%">Batch Number</td>
												<td width="7%">invoice No<span class="mandatory">*</span></td>
												<td width="7%" class="invoice">TID<span class="mandatory">*</span></td>
												<td width="6%" >Date<span class="mandatory">*</span></td>
												<td width="7%">Cheque/NEFT R.No<span class="mandatory">*</span></td>
												<td width="6%"class="amd">Remarks</td>
												<td width="5%">Delete</td>
											</tr>
											<tr>
												<td align="center">
													<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandotory(this.value);" class="input_field_mdropdown validate[required]">
														<option  value="" >Select</option>
															<% try{
																 Hashtable ht			=	util.getPaymentModeList() ;
																 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																 Integer id				=	0;
																 String desc			=	"";
																 for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(id!=1007){
																		if(desc.equalsIgnoreCase("cash")){%>
																			<option value="<%=id%>"  selected="selected"> <%=desc%></option>
																		<%}else{%>
																		
																			<option value="<%=id%>" > <%=desc%></option>
																		<%}
																	}
															     }	
															}catch(Exception ex){
																ex.printStackTrace();
															} %>	
													</select>
												</td>
												<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;"  onblur="outs()" style="display:table"/></td>
												<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2"  style="display:none"/></td>
												<td align="center"><input type="text" name="cardNumber2" id="cardNumber2"  style="display:none"/></td>
												<td align="center"><select id="bank2" name="bank2"  style="display:none">
														<option value="" >Select</option>
														<%
														try {
															Hashtable ht = util.getBankList();
															ArrayList listOfIds = (ArrayList) ht.get("Ids");
															int id = 0;
															String desc = "";
															for (int i = 0; i < listOfIds.size(); i++) {
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();%>
															<option  value="<%=id%>"><%=desc%></option>
												<%			}
														} catch (Exception ex) {
															ex.printStackTrace();
														}%>
													</select>
												</td>
												<td align="center"><select id="cardType2" name="cardType2"  style="display:none">
														<option value="" >Select</option>
														<option value="VISA" >VISA Card</option>
														<option value="VISAELECTRON" >VISA ELECTRON</option>
														<option value="MASTERCARD" >MASTER CARD</option>
														<option value="MAESTRO" >MAESTRO</option>
														<option value="CIRRUS">CIRRUS</option>
														<option value="AMERICANEXPRESS">AMERICAN EXPRESS</option>
													</select>
												</td>
												<td align="center"><input type="text" name="batchNo2" id="batchNo2"  style="display:none"/></td>
												<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[required, custom[onlyNumbers,minSize[1]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="tid2" id="tid2" class="input_field_medium validate[required, custom[onlyNumbers,minSize[3]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="chequeDate2" id="chequeDate2" placeholder="DD/MM/YYYY" size="7"  readOnly> </td>										
												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2"  type="String" style="display:none"/></td>
												<td align="center"><input type="text" name="remarks2" id="remarks2"  style="display:none"/></td>
												
												<td align="center"></td>
											</tr>
										</table>
									</td>
								</tr>
								<tr id="PaymentModeAddButtonId" style="display:table;">
									<td colspan="4" align="right">
										<input type="button" id="btnAdd" value="Add Row" onClick="addPaymentModeRows()">
									</td>
								</tr>			
								<tr>
								<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
								</tr>
								<tr>
								<td>
								<input type="hidden" id="tempId" name="tempId"/>
								<input type="hidden" id="etype" name="etype"/>
								<input type="hidden" id="refundtype" name="refundtype"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="submit" id="save" name="save" value="Save" onclick=" set('saveAdvanceRefund');return checkBalance();return vcheck(); return validation();">
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								</td>
								</tr>								
								</table>
							</td>
						</tr>	
					</table>
				</form>		
			</div>
        </div>
	</body>
