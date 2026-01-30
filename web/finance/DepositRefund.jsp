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
<%@ page import="java.text.SimpleDateFormat"%>
<% DecimalFormat df = new DecimalFormat("#0.00"); %>

<% Utility util   = Utility.getInstance(); 
   SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss"); %>
   
<jsp:useBean id="form1" class="com.cgsl.neura.bean.PatientPaymentApportionmentTbl" scope="page" />
<jsp:useBean id="form2" class="com.cgsl.neura.bean.PatientPaymentApportionmentTbl" scope="page" />
<jsp:useBean id="form3" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" />
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
%>
    <style>
        .pointerEvents{
         pointer-events:none !important;
        }
	</style>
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
		});//]]>
		//<![CDATA[ 
		$(function(){
			$(function() {
			   $('#cdate').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
		});//]]>
		<%
		if(request.getAttribute("receiptId")!= null && !request.getAttribute("receiptId").equals("")){
			String receiptId	=	request.getAttribute("receiptId").toString();%>
			printFile('<%=receiptId%>');
		<% } %>
		
		function printFile(receiptId){
			wind = window.open("Prints/"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		}
			
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchPatient",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 300
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					document.getElementById("patientId").readOnly=true;
					$(" #episodeId ").val( ui.item.id );
					document.getElementById("episodeId").readOnly=true;
					$(" #patientName").val( ui.item.name );
					document.getElementById("patientName").readOnly=true;
					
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
				.append( "<a>" + item.id + "-" + item.name + "</a>" )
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

				//cell----1
				var cell1=row.insertCell(1);
				var el1=document.createElement('input');
				el1.type='text';
				el1.name='txtRow1'+iteration;
				el1.id='txtRow1'+iteration;
				el1.readOnly=true;
				el1.size=25;
				
				el1.value=obj1;
				cell1.appendChild(el1);
				//cell----2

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

				//cell------3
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

				//cell---------4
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
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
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
		 	<%	if(request.getParameter("patientId") != null && request.getParameter("patientId") != "") { %>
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
						//document.getElementById("patClear").disabled=true;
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
			/* if(value==1001 || value==1002 || value==1003  || value==1004 || value==1005){
				$('#tid2').removeClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
				
			}else{
				$('#tid2').addClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			} */
			if(value==1004 || value==1005){
				//alert(value);
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[optional]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional]");
				$('#chequeDate2').addClass("validate[required,text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[required,maxSize[9]]");
				$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[10]]]");
			}
			else if(value==1002 || value==1003 ){
				//alert("rk");
				//alert(value);
				//$('#amt').show();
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
				//alert(value);
				//$('#amt').show();
				$('#amt2').addClass("validate[required,custom[amount]]");
				//$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				//$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				//$('#bank2').addClass("validate[optional]");
				//$('#cardType2').addClass("validate[optional]");
				//$('#batchNo2').addClass("validate[optional]");
				//$('#approvalNo2').addClass("validate[optional]");
				//$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				//$('#chequeNeftRno2').addClass("validate[optional]");
				//$('#remove').addClass("validate[optional]");
				//$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			}
			
		}
	function addPaymentModeRows(){
			var mlastRow=document.getElementById('paymentTbl').rows.length-1;
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			// if there's no header row in the table, then iteration = lastRow + 1
			if(lastRow < 20){
			//if(lastRow < 7){
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell   --0 type of text field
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
				// create a new cell   --1 text field name
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
					el1.type = 'text';
					el1.name = 'amt' + iteration;
					el1.id = 'amt' + iteration;
					//el1.size = '10';
					el1.className	=	"input_field_small validate[required,custom[amount]]"; 
					el1.style.display='none';
					el1.style.direction='RTL';
					el1.onblur	=	function (){amountBalance(this.value,iteration);};
					//el1.style.display='table';
					cell1.align	=	'center'
					cell1.appendChild(el1);	
				// create a new cell   --2 text field value
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'holderName' + iteration;
					el2.id = 'holderName' + iteration;
					//el2.size = '40';
					el2.className	=	"input_field_medium validate[optional,custom[onlyLetterSp]]";  
					//el2.style.display='table';
					el2.style.display='none';
					cell2.align	=	'center'
					cell2.appendChild(el2);
				// create a new cell   --3 //text filed size  
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'cardNumber' + iteration;
					el3.id = 'cardNumber' + iteration;
					//el3.size = '16';
					el3.className	=	"input_field_medium validate[optional, custom[onlyNumbers,maxSize[16]]]"; 
					//el3.style.display='table';
					el3.style.display='none';
					cell3.align	=	'center'
					cell3.appendChild(el3);	
				// create a new cell   --4 //text field validation 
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
				// create a new cell   --5 //text field validation 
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
				// create a new cell   --6 //text filed size  
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
					el6.type = 'text';
					el6.name = 'batchNo' + iteration;
					el6.id = 'batchNo' + iteration;
					//el6.size = '3';
					el6.className	=	"input_field_medium validate[optional]"; 
					//el6.style.display='table';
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
				
				//added code for date
				var cell8= row.insertCell(9);
				var el8=document.createElement("input");
				el8.type='text';
				el8.name='chequeDate'+ iteration;
				el8.id='chequeDate'+ iteration;
				el8.className="input_field_medium validate[required, text-input datepicker]";
				el8.style.display='none';
				cell8.align='center';
				cell8.appendChild(el8);
				
				//added code for cheque/neft R.no
				var cell9= row.insertCell(10);
				var el9=document.createElement("input");
				el9.type='text';
				el9.name='chequeNeftRno'+ iteration;
				el9.id='chequeNeftRno'+ iteration;
				el9.className="input_field_medium validate[required]";
				el9.style.display='none';
				cell9.align='center';
				cell9.appendChild(el9);
												
				//added code for remarks
				var cell10= row.insertCell(11);
				var el10=document.createElement("input");
				el10.type='text';
				el10.name='remarks'+ iteration;
				el10.id='remarks'+ iteration;
				el10.className="input_field_medium validate[optional]";
				el10.style.display='none';
				cell10.align='center';
				cell10.appendChild(el10);
									
				//create a cell for delete --7
				var cell11 = row.insertCell(12);
				var el11 = document.createElement('img');
				el11.name = 'rowDel' + iteration;
				el11.id = 'rowDel' + iteration;
				el11.src="images/delete.png";
				el11.onclick = function(){deleteRecordFromServicesTable(iteration)};
				cell11.appendChild(el11);
				dynamicCal(iteration);
					document.getElementById("paymentTblLength").value	=	lastRow;
					//alert(""+document.getElementById("paymentTblLength").value);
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
							//document.getElementById("serviceTbl").deleteRow(0);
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
		//alert("paymentModeSelectInitial");
		//alert('payment mode:'+document.getElementById("paymentMode2").value);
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
			//alert('cheque');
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
			//var depAmount =  parseFloat(document.getElementById("totalBillAmount").value);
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
			var depAmount =  document.getElementById("dAmount").value;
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
			var depAmount	= 	parseFloat(document.getElementById("dAmount").value);
			var tbl 		= 	document.getElementById('paymentTbl');
			var lastRow 	= 	tbl.rows.length;
			var totalAmt	=	0.0;
			for(var i=2;i<lastRow;i++){
				if(document.getElementById("amt"+i).value != ""){
					totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
				}
			}
			//alert(totalAmt+""+payingAmt)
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
				//alert(value);
			}
		$(document).ready(function(){
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				
			<%	if(request.getAttribute("status") != null) {
					String statusssss 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Deposit Refunded', 
						message:  '<%=statusssss%>', 
						timeout:   2000 
					});
			<%	} %>
			});	
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Deposit Refund</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="depositRefundPay.do" method="post">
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
												<input type="submit" name="search" value="Search"  id="search" onClick="return validatePatID('refundSearch')" />
											</td>
										</tr>
										<tr >
											<td width="21%" align=right>Episode ID</td>
											<td width="15%" ><input type="text" id="episodeId" readonly="readonly"  name="episodeId"  size="15" value="<%=epdId%>"/>
											</td>
										</tr>
										<tr >
											<td align=right width="15%">Patient Name </td>
											<td width="15%"><input type="text" id="patientName" readonly="readonly"   size="20" name="patientName" value="<%=patName%>" /></td>
										</tr>
									</tbody>
								</table>
								<table width="60%" border="0" id="tblSample1" align="center">
								</table>
								<div  style="width:100%; height:350px; overflow:scroll; border:1px solid">
									<table width="100%" border="0" id="tblSample" >
										<tr class="hder">
											<td width="3%"></td>
											<td width="5%">Episode Id</td>
											<td width="7%">Receipt No</td>
											<td width="10%">Amount</td>
											<td width="10%">Date</td>
											<td></td>
										</tr>
									<% 	ArrayList<PaymentDetailsTbl> a1=null; 
										int k=1;
										if(request.getAttribute("receipList")!=null){	
											a1=(ArrayList)request.getAttribute("receipList");
											Iterator it=a1.iterator();
											while(it.hasNext()){	
												String episodeId="";
												String receiptno="";
												double amount=0.00;
												String date="";
												PaymentDetailsTbl pbean=(PaymentDetailsTbl)it.next();	
												if(pbean.getEpisodeDetailsTbl().getEpisodeId()!=null){
													episodeId=pbean.getEpisodeDetailsTbl().getEpisodeId();
												}
												if(pbean.getTotalAmount()!=null){
													amount=pbean.getTotalAmount();
												}
												if(pbean.getReceiptId()!=null){
													receiptno=pbean.getReceiptId();
												}
												if(pbean.getGeneratedTime()!=null){
													date=sdf.format(pbean.getGeneratedTime());
												}
												%>
										<TR>
											<TD><%=k%></TD>
											<TD><input type="text" name="EpisodeId<%=k%>" readOnly id="EpisodeId<%=k%>" value="<%=episodeId%>" size="10"/>
											<TD><input type="text" name="receiptno<%=k%>" id="receiptno<%=k%>" readOnly size="12" value="<%=receiptno%>"/></TD>
											<TD><input type="text" name="amount<%=k%>" readOnly value="<%=amount%>" size="15"/></TD>
											<TD><input type="text" name="date<%=k%>" readOnly id="date<%=k%>" size="20" value="<%=date%>"/></TD>
										</TR>
								<%  k=k+1; 
											}
										} %> 
									</table>
								</div>
										<table width="100%" height="50%" border="0" id="tblSample2">
										<%Double totAmount=0.0;	
										Double DepositAmount=0.0;			
										if(request.getAttribute("totPayAmount")!=null){	
											totAmount=Double.parseDouble(request.getAttribute("totPayAmount").toString());
										}
										if(request.getAttribute("DepositAmount")!=null){	
											DepositAmount=Double.parseDouble(request.getAttribute("DepositAmount").toString());
										}%> 
										<tr>
											<th colspan="0" width="50%">&nbsp;Total</th>
											<td>Total Paid Amount</td>
											<td align="right" ><input type="text" size="15" readOnly name="text1" id="text1" value="<%=totAmount%>"></td>
											<td>Available Deposit Amount</td>
											<td><input type="text" size="15" readOnly name="dAmount" id="dAmount" value="<%=DepositAmount%>"></td>
											<td>Refund Amount</td>
											<td><input type="text" size="15"  name="rAmount" id="rAmount" onblur="validationpaying() " ></td>
										</tr>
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
												<td width="7%">Invoice No<span class="mandatory">*</span></td>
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
																	if(desc.equalsIgnoreCase("cash")){%>
																		<option value="<%=id%>"  selected="selected"> <%=desc%></option>
																	<%}else if(id==1004 || id==1006){%>
																	
																		<option value="<%=id%>" > <%=desc%></option>
																	<%}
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
								<!--<tr id="PaymentModeAddButtonId" style="display:table;">
									<td colspan="4" align="right">
										<input type="button" id="btnAdd" value="Add Row" onClick="addPaymentModeRows()">
									</td>
								</tr>-->			
								<tr>
								<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
								</tr>
								<tr>
								<td>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick=" set('DepositRefund');return checkBalance();return vcheck(); return validation();">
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
