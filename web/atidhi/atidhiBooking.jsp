<%@page import="org.apache.struts.Globals"%>
<%@page import="com.google.gson.JsonArray"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.AtidhiDetailsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<% Utility util = Utility.getInstance();
SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy HH:mm");
SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
Date checkInTime = null; 
Date currentDate = null;%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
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
					$('#chequeDate').datepicker({ 
							minDate: new Date,
							dateFormat: 'dd/mm/yy',
							changeMonth: true,
							changeYear: true
					});
					$('#rst').click(function(){
						document.getElementById('patientId').readOnly=false;
						$('#saveForm')[0].reset();
					});
				});
	           $(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForAtidhi",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						$(" #episodeId ").val( ui.item.episodeId );
						$(" #episodeType ").val( ui.item.episodeType );
						$( "#patientName" ).val( ui.item.name );
						$( "#phoneno" ).val( ui.item.mobile);
						$( "#gender" ).val( ui.item.gender);
						$( "#age" ).val( ui.item.age);
						$( "#dr" ).val( ui.item.doctorName);
						$( "#doctorId" ).val( ui.item.doctorId);
						document.getElementById("patientId").readOnly=true;
						document.getElementById("episodeId").readOnly=true;
						document.getElementById("episodeType").readOnly=true;
						document.getElementById("patientName").readOnly=true;
						document.getElementById("phoneno").readOnly=true;
						document.getElementById("gender").readOnly=true;
						document.getElementById("age").readOnly=true;
						document.getElementById("dr").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("episodeId").value='';
							document.getElementById("episodeType").value='';
							document.getElementById("phoneno").value='';
							document.getElementById("gender").value='';
							document.getElementById("age").value='';
							document.getElementById("dr").value='';
							document.getElementById("doctorId").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			$(document).ready(function () {
	    	  $("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	if(request.getAttribute("status") != null) {
						String status 			=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Atidhi Booking', 
				            message:  '<%=status%>', 
				            timeout:   2000 
				        });
				<%	} 
					if(request.getAttribute("pdfId")!=null && !request.getAttribute("pdfId").equals("")){
						String pdfId	=	request.getAttribute("pdfId").toString();%>
						printFile('<%=pdfId%>');
				<%	}	
					if(request.getAttribute("pdfAtidhiReturnedId") != null){	
						String id = request.getAttribute("pdfAtidhiReturnedId").toString(); %>
						printBill('<%=id%>');
			<%		}%>
				loadValues();
			});
			function printFile(receiptId){
				wind = window.open("Prints/AtidhiPaymentBill"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function printBill(printAtidhiId){
				wind = window.open("Prints/AtidhiRefundBill"+printAtidhiId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function loadValues(){
			<%	if(request.getAttribute("atidhiBean")!=null){
					currentDate = new java.util.Date(System.currentTimeMillis());
					AtidhiDetailsTbl form1 =(AtidhiDetailsTbl)request.getAttribute("atidhiBean");	%>	
				<% 	if(form1.getAtidhiBookRoomTbl()!=null){%>
						document.getElementById("bookingId").value='<%=form1.getAtidhiBookRoomTbl().getBookingId()%>';
				<%	}if(form1.getAtidhiBookedId()!=null){%>
						document.getElementById("atidhiDetailsId").value='<%=form1.getAtidhiBookedId()%>'; 
						document.getElementById("bookBed").style.display="none";
						document.getElementById("Search").style.display="none";
						document.getElementById("PaymentDetailsTblRow").style.display="none";
						document.getElementById("PaymentModeAddButtonRow").style.display="none";
						document.getElementById("amountLbl").innerHTML='Paid Amount';
						document.getElementById("nodsLbl").innerHTML='Stayed Days';
						document.getElementById("isExtendRow").style.display="table-row";
						document.getElementById("checkInTimeTd").style.display="table-cell";
						//document.getElementById("extendAmountRow").style.display="table-row";
				<%	}if(form1.getPatientDetailsTbl()!=null){%>
					   document.getElementById("patientId").value='<%=form1.getPatientDetailsTbl().getPatientId()%>';  
					   document.getElementById("patientId").readOnly =true;
					   document.getElementById("patientName").value='<%=util.getPatientFullName(form1.getPatientDetailsTbl())%>'; 
					   document.getElementById("patientName").readOnly =true;
			 <%		}if(form1.getPatientDetailsTbl()!=null && form1.getPatientDetailsTbl().getMasterGenderTbl()!=null){%>
						document.getElementById("gender").value='<%=form1.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';  
						document.getElementById("gender").readOnly =true;
			<%		}if(form1.getPatientDetailsTbl()!=null && form1.getPatientDetailsTbl().getDob()!=null){
						String str1 = util.convertDatetoAge(sdf.format(form1.getPatientDetailsTbl().getDob()));
						String[] splited = str1.split("\\s+");//Split the string by Spaces
						String age1 = "";
						if(splited.length>=2){
							age1	=	splited[0]+" "+splited[1];
						}else {
							age1	=	"0 Yrs";
						}	%>
						document.getElementById("age").value		=	'<%=age1%>';
						document.getElementById("age").readOnly =true;
			<%		}if(form1.getPatientDetailsTbl()!=null && form1.getPatientDetailsTbl().getMobile()!=null){%>
						document.getElementById("phoneno").value='<%=form1.getPatientDetailsTbl().getMobile()%>';  
						document.getElementById("phoneno").readOnly =true;
			<%		}if(form1.getEpisodeDetailsTbl()!=null){%>
					   document.getElementById("episodeId").value='<%=form1.getEpisodeDetailsTbl().getEpisodeId()%>';  
					   document.getElementById("episodeId").readOnly =true;
					   document.getElementById("episodeType").value='<%=form1.getEpisodeDetailsTbl().getEpisodeType()%>'; 
					   document.getElementById("episodeType").readOnly =true;
			 <%		}if(form1.getEpisodeDetailsTbl()!=null && form1.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){%>
					   document.getElementById("dr").value='<%=util.getDoctorFullName(form1.getEpisodeDetailsTbl().getEmpDetailsTbl())%>';  
					   document.getElementById("dr").readOnly =true;
					   document.getElementById("doctorId").value='<%=form1.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()%>'; 
			<%		}if(form1.getAtidhiBookRoomTbl()!=null && form1.getAtidhiBookRoomTbl().getMasterBedTbl()!=null ){%>
			           document.getElementById("bedId").value='<%=form1.getAtidhiBookRoomTbl().getMasterBedTbl().getBedId()%>'; 
			<%		}if(form1.getAttendName()!=null){%>
					   document.getElementById("atname").value='<%=form1.getAttendName()%>'; 
					   document.getElementById("atname").readOnly =true;
				<%	}if(form1.getRoomNo()!=null){%>
					   document.getElementById("room").value='<%=form1.getRoomNo()%>'; 
					   document.getElementById("room").readOnly =true;
			<%		}if(form1.getNoDaysStay()!=null){%>
					   document.getElementById("nods").value='<%=form1.getNoDaysStay()%>'; 
					   document.getElementById("nods").readOnly =true;
				<%	}if(form1.getAdvanceToPaid()!=null){%>
					   document.getElementById("adv").value='<%=form1.getAdvanceToPaid()%>'; 
					   document.getElementById("adv").readOnly =true;
				<%	}if(form1.getAdvancePaid()!=null){%>
					   document.getElementById("keyCharge").value='<%=form1.getAdvancePaid()%>'; 
					   document.getElementById("keyCharge").readOnly =true;
			 <%		}if(form1.getTotalAmt()!=null){%>
					   document.getElementById("amount").value='<%=form1.getTotalAmt()%>'; 
					   document.getElementById("amount").readOnly =true;
			<%		}if(form1.getRoomCharge()!=null){%>
					   document.getElementById("roomCharge").value='<%=form1.getRoomCharge()%>'; 
					   document.getElementById("roomCharge").readOnly =true;
			<%		}if(form1.getGeneratedTime()!=null){
						checkInTime = form1.getGeneratedTime();%>
						document.getElementById("generateTime").value='<%=sdf1.format(form1.getGeneratedTime())%>';
						document.getElementById("generateTime").readOnly =true;
						//checkIsAnyRefundAmount();
			<%		}if(form1.getDiscountInPercentage()!=null){%>
					   document.getElementById("discount").value='<%=form1.getDiscountInPercentage()%>'; 
					   document.getElementById("discount").readOnly =true;	
			<%		}if(form1.getDiscount()!=null){%>
					   document.getElementById("discountPercentage").value='<%=form1.getDiscount()%>'; 
					   document.getElementById("discountPercentage").readOnly =true;		   
			<%		}	
				 
				 	}%> 
			}
	    
			function set(target){
				var formStatus=$('#saveForm').validationEngine('validate');	
				if(formStatus){
				   document.saveForm.dispatch.value=target;
				}
			}
		    var xmlHttp;
	        var fieldName;
	        var stateValue				=	"";

			function GetXmlHttpObject() {
		              var xmlHttp				=	null;
		              try  {
			               xmlHttp				=	new XMLHttpRequest();  // Firefox, Opera 8.0+, Safari
		                 } catch (e) { 		
			                 try {
				             xmlHttp			=	new ActiveXObject("Msxml2.XMLHTTP");  // Internet Explorer
			               } catch (e) {
				               xmlHttp			=	new ActiveXObject("Microsoft.XMLHTTP");
			                 }
		                  }
		                  return xmlHttp;
	                    }
			
			function getFloorforAtidhi(fName,buildingId) {
			          fieldName 			= 	fName;
			          var dept			=	buildingId;
			          xmlHttp = 	GetXmlHttpObject();
			          if (xmlHttp == null) {
				          alert ("Your browser does not support AJAX!");
				          return;
			             } else {
				            var url        	=   "ajaxAction.do?dispatch=getAtidhiFloorList&id="+dept;
				            xmlHttp.onreadystatechange	=	stateChangedFloor;
				            xmlHttp.open("GET",url,true);
				            xmlHttp.send(null);
				            jQuery.blockUI({ css: { border: 'none',
										padding: '10px',
										backgroundColor: '#000',
										'-webkit-border-radius': '10px',
										'-moz-border-radius': '10px',
										opacity: .5,
										color: '#fff'
									} });
				}
			}
			function getBookingId(id){
		        document.getElementById("bookingId").value =id;
				window.opener.close();
					
			}
		

		function stateChangedFloor() { 
			if (xmlHttp.readyState == 4) { 
				var combo					=	document.getElementById(fieldName);
				combo.options.length		=	0;
				var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('','');
					while(i < count) {				
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i+1]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
					jQuery.unblockUI();
				}else{
					jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Episode', 
				            message:  'Floor are not Available', 
				            timeout:   3000 
				        });
				}
				//jQuery.unblockUI();
			}
		}
		var floor = '';
		var bedDetails = [];
			<%JsonArray array = (JsonArray)request.getAttribute("list");
			if(array!=null && array.size()>0){%>
				bedDetails = <%=array%>;
				$.each(bedDetails, function(k, v){
					nursingstation = '<div class="nursingStation"><span style="font-size:16px;">'+v["nuractivityDesc"]+'</span>';
					$.each(v["catArray"], function(ke, va){
						rumRow = '<div class="category"><span style="font-size:13px;">'+va["catDesc"]+'</span><ul>';
						$.each(va["bedArray"], function(key,val){
							bed = '<li><span font size="16"  style="border: 0px solid; text-align:center; display: block; margin-top: 0px; position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><span font size="16">'+val['patName']+val['gender']+'</span><a catid="'+va['catId']+'" bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['patId']+""+val['episodeId']+'"></a></li>';
							rumRow += bed;
						});
						rumRow += '</ul></div>';
						nursingstation += rumRow
					});
					floor += nursingstation+"</div>";
				});
			<%}%>	
             function checkPatient() {
				var patientId			=	document.getElementById("patientId").value;
				var noOfDays			=	document.getElementById("nods").value;
				if(patientId == "") {
					//alert("Please Select Patient");
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Atidhi Booking', 
						message:  'Please Select Patient', 
						timeout:   2000 
					});
				}else if(noOfDays==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Atidhi Booking', 
						message:  'Please Enter No Of Days', 
						timeout:   2000 
					});
				}else {
					PopupCenter('bookRoom.jsp','111',835,650,'search');
				}
			}
           function PopupCenter(pageURL, title,w,h,criteria) {		
				
				var pageURL		=	""+pageURL+"?criteria="+criteria+"&noOfDays="+document.getElementById("nods").value;
				var left 		= 	(screen.width/2)-(w/2)+85;
				var top 		= 	(screen.height/2)-(h/2)-32;
				var targetWin = window.open(pageURL,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
				
			}		
           function checkPayerPlan(){
        	    getRoomDetails();
				
			}	
           function addServiceRows(result) {
                var items		=	result.split("#");
                 var flag=true;
                for(var i=1;i<=parseInt(1);i++){	
					document.getElementById('roomCharge').value=items[7];	
	            } 
				getTotalAmount();
			}
			function getTotalAmount(){
			   var chargesPerDay = document.getElementById("roomCharge").value;
			   var noOfdays = document.getElementById("nods").value;
			   if(parseInt(noOfdays)>0){
				   var totalAmount = parseInt(noOfdays)*parseInt(chargesPerDay);
				   document.getElementById("adv").value=totalAmount;
			   }else{
					alert("Enter valid  No Of days");
			   }
   			}
			function  getTotalAmountWithKeyCharge(keyCharge){
				if(keyCharge!=""){
					 var chargesPerDay = document.getElementById("adv").value;
					 if(parseInt(chargesPerDay)>0){
						var totalAmountWithKey = parseInt(keyCharge)+parseInt(chargesPerDay);
						document.getElementById("amount").value=totalAmountWithKey;
						document.getElementById("amount").readOnly = true;
						document.getElementById("amt2").value=document.getElementById("amount").value;
						document.getElementById("amt2").readOnly=true;
					 }else{
						 document.getElementById("amount").value=chargesPerDay;
						 
					 }
				}
				 
			}
			
			function  getTotalAmountWithDiscountAmount(discountPercentage){
				if(discountPercentage!=""){
					 var discountAmount = document.getElementById("discountPercentage").value;
					 var keyCharge=document.getElementById("keyCharge").value;
					 var roomCharge=document.getElementById("roomCharge").value;
					 var NoOfDays=document.getElementById("nods").value;
					 var advancedToBePayed=parseInt(roomCharge)*parseInt(NoOfDays);
					 var totalAmount=parseInt(keyCharge)+parseInt(advancedToBePayed);
					 var totalAmountWithKeyCharge=document.getElementById("amount").value;
					 if(parseInt(discountAmount)>0){
						var totalAmountWithDiscountAmount = parseInt(totalAmount)-parseInt(discountAmount);
						var FinalAdvanceAmount = parseInt(advancedToBePayed)-parseInt(discountAmount);
						document.getElementById("amount").value=totalAmountWithDiscountAmount;
						document.getElementById("adv").value=FinalAdvanceAmount;
						document.getElementById("amount").readOnly = true;
						document.getElementById("amt2").value=document.getElementById("amount").value;
						document.getElementById("amt2").readOnly=true;
					 }else{
						 document.getElementById("amount").value=chargesPerDay;
						 
					 }
				}
				 
			}
			//from Discount to DiscountPercentage
			function  getDiscountPercentageOnAdvancePaid(discount){
				if(discount!=""){
					var noOfDays = document.getElementById("nods").value;
					 var roomCharge = document.getElementById("roomCharge").value;
					 var chargesPerDay=parseInt(noOfDays)*parseInt(roomCharge);
					 //var chargesPerDay  = document.getElementById("adv").value;
					 if(parseInt(chargesPerDay )>0){
						var discountPercentage = parseInt(chargesPerDay)*(parseInt(discount)/100);
						document.getElementById("discountPercentage").value=discountPercentage;
						//document.getElementById("amount").readOnly = true;
						//document.getElementById("amt2").value=document.getElementById("amount").value;
						//document.getElementById("amt2").readOnly=true;
						getTotalAmountWithDiscountAmount(discountPercentage);
						
					 }else{
						 document.getElementById("discountPercentage").value=0;
						 
					 }
				}
								 
			}
			function  getDiscountFromDiscountPercentage(discount){
				if(discount!=""){
					// var chargesPerDay  = document.getElementById("adv").value;
					 var noOfDays = document.getElementById("nods").value;
					 var roomCharge = document.getElementById("roomCharge").value;
					 var chargesPerDay=parseInt(noOfDays)*parseInt(roomCharge);
					 if(parseInt(chargesPerDay )>0){
						var discount =((parseInt(discount)*100)/parseInt(chargesPerDay)).toFixed(2);
						document.getElementById("discount").value=discount;
						//document.getElementById("amount").readOnly = true;
						//document.getElementById("amt2").value=document.getElementById("amount").value;
						//document.getElementById("amt2").readOnly=true;
						getTotalAmountWithDiscountAmount(discount);
					 }else{
						 document.getElementById("discount").value=0;
						 
					 }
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
				el2.className	=	"input_field_medium validate[required,custom[onlyLetterSp]]";  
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
				el3.className	=	"input_field_medium validate[required, custom[onlyNumbers,maxSize[16]]]"; 
				//el3.style.display='table';
				el3.style.display='none';
				cell3.align	=	'center'
				cell3.appendChild(el3);	
				// create a new cell   --4 //text field validation 
				var cell14 		= 	row.insertCell(4);
				var el4 		= 	document.createElement('SELECT');
				el4.name 		= 	'bank' + iteration;
				el4.id 			= 	'bank' + iteration;
				el4.className	=	'input_field_mdropdown validate[required]';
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
				el5.className	=	'input_field_mdropdown validate[required]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el5.style.display='none';
				el5.options.add(objOption)
				var objOption1	=	document.createElement('option');
				var objOption2	=	document.createElement('option');
				var objOption3	=	document.createElement('option');
				objOption1.text	=	"VISA"; 
				objOption1.value=	"VISA";
				objOption2.text	=	"GoldCard"; 
				objOption2.value=	"Gold Card";
				objOption3.text	=	"Mastercard"; 
				objOption3.value=	"Master card";
				el5.options.add(objOption1);
				el5.options.add(objOption2)
				el5.options.add(objOption3)	
				cell15.align	=	'center'				
				cell15.appendChild(el5);
				// create a new cell   --6 //text filed size  
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
				el6.type = 'text';
				el6.name = 'batchNo' + iteration;
				el6.id = 'batchNo' + iteration;
				//el6.size = '3';
				el6.className	=	"input_field_medium validate[required]"; 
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
				el71.className	=	"input_field_medium validate[required,custom[onlyNumbers,minSize[10],maxSize[10]]]"; 
				el71.style.display='none';
				cell71.align	=	'center'
				cell71.appendChild(el71);
				
				//added code for Date 
				var cell81= row.insertCell(9);
				var el81=document.createElement("input");
				el81.type='text';
				el81.name='chequeDate'+ iteration;
				el81.id='chequeDate'+ iteration;
				el81.className="input_field_medium validate[required]";
				el81.style.display='none';
				cell81.align='center';
				cell81.appendChild(el81);
				
				//added code for cheque/neft R.no
				var cell8= row.insertCell(10);
				var el8=document.createElement("input");
				el8.type='text';
				el8.name='chequeNeftRno'+ iteration;
				el8.id='chequeNeftRno'+ iteration;
				el8.className="input_field_medium validate[required]";
				el8.style.display='none';
				cell8.align='center';
				cell8.appendChild(el8);
												
				//added code for remarks
				var cell9= row.insertCell(11);
				var el9=document.createElement("input");
				el9.type='text';
				el9.name='remarks'+ iteration;
				el9.id='remarks'+ iteration;
				el9.className="input_field_medium validate[required]";
				el9.style.display='none';
				cell9.align='center';
				cell9.appendChild(el9);
				
					
				//create a cell for delete --7
				var cell10 = row.insertCell(12);
				var el10 = document.createElement('img');
				el10.name = 'rowDel' + iteration;
				el10.id = 'rowDel' + iteration;
				el10.src="images/delete.png";
				el10.onclick = function(){deleteRecordFromServicesTable(iteration)};
				cell10.appendChild(el10);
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
				document.getElementById("chequeDate").style.display="none";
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
				document.getElementById("chequeDate").style.display="none";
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
				document.getElementById("chequeDate").style.display="table";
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
				document.getElementById("chequeDate").style.display="table";
				document.getElementById("chequeNeftRno2").style.display="none";
				document.getElementById("remarks2").style.display="table";
			}else{
				document.getElementById("amt2").style.display="none";
				document.getElementById("holderName2").style.display="none";
				document.getElementById("cardNumber2").style.display="none";
				document.getElementById("bank2").style.display="none";
				document.getElementById("cardType2").style.display="none";
				document.getElementById("batchNo2").style.display="none";
				document.getElementById("approvalNo2").style.display="none";
				document.getElementById("tid2").style.display="none";
				document.getElementById("chequeNeftRno2").style.display="none";
				document.getElementById("remarks2").style.display="none";
			}		
		}
		function amountBalance(value,iteration){
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			var amt=0.00;
			for(var i=3;i<lastRow;i++){
				if(document.getElementById("amt"+i).value !=''){
					amt	=	amt	+	parseFloat(document.getElementById("amt"+i).value);
				}	
			}
			var payingAmt	=	parseFloat(document.getElementById("amount").value);
			var remain		=	payingAmt	-	amt;
			if(remain >0){
				document.getElementById("amt2").value	=	remain;
			}else{
				document.getElementById("amt2").value	=	0.00;
			}
			//alert(value);
		}
		function changeMandotory(value){

			if(value==1002 || value==1006){			
				$('#remarks2').toggleClass("validate[required]");
				
			}else{
				
				$('#remarks2').addClass("validate[required]");
			}
			
			if(value==1006){
				//amt
			$('#amt2').toggleClass("validate[required,custom[amount]]");
			$('#holderName2').toggleClass("validate[required,custom[onlyLetterSp]]");
			$('#cardNumber2').toggleClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
			$('#bank2').toggleClass("validate[required]");
			$('#cardType2').toggleClass("validate[required]");
			$('#batchNo2').toggleClass("validate[required]");
			$('#approvalNo2').toggleClass("validate[required]");
			$('#chequeDate').toggleClass("validate[optional, text-input datepicker]");
			$('#chequeNeftRno2').toggleClass("validate[required]");
		//	$('#tid2').addClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			}
			else{
				//$('#amt').show();
			$('#amt2').addClass("validate[required,custom[amount]]");
			$('#holderName2').addClass("validate[required,custom[onlyLetterSp]]");
			$('#cardNumber2').addClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
			$('#bank2').addClass("validate[required]");
			$('#cardType2').addClass("validate[required]");
			$('#batchNo2').addClass("validate[required]");
			$('#approvalNo2').addClass("validate[required]");
			$('#chequeDate').addClass("validate[optional, text-input datepicker]");
			$('#chequeNeftRno2').addClass("validate[required]");
			$('#remove').addClass("validate[required]");
			//$('#tid2').removeClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			}
			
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

	function deleteRecordFromServicesTable(index) {
		document.getElementById('rowDel' + index).onclick			=	"";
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
	function checkBalance(){
		var payingAmt = 0.0;
		if(document.getElementById("amountToPay").value!=""){
			payingAmt	=	parseFloat(document.getElementById("amountToPay").value);
		}else if(document.getElementById("amount").value!=""){
			payingAmt	=	parseFloat(document.getElementById("amount").value);
		}
		var tbl 		= document.getElementById('paymentTbl');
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

	function checkCancel()	{
		var patientId = document.getElementById('patientId').value;
		if(patientId==""){
		  alert("please Enter Patient Id");
		  return false;
		}
	}	
	function displayExtendRows(){
		if(document.getElementById("isExtend").checked){
			document.getElementById("extendAmountRow").style.display="table-row";
			document.getElementById("PaymentDetailsTblRow").style.display="table-row";
			document.getElementById("PaymentModeAddButtonRow").style.display="table-row";
			document.getElementById("update").disabled=false;
			document.getElementById("refundAmountAtidhi").style.display ='none';
		}else{
			document.getElementById("extendAmountRow").value="";
			document.getElementById("extendAmountRow").value="";
			document.getElementById("extendAmountRow").style.display="none";
			document.getElementById("PaymentDetailsTblRow").style.display="none";
			document.getElementById("PaymentModeAddButtonRow").style.display="none";
			document.getElementById("update").disabled=true;
			checkIsAnyRefundAmount();
			document.getElementById("refundAmountAtidhi").style.display ='table-row';
		}
		
	}
	function calculatePayingAmt(){
			if(document.getElementById("noOfDaysToStay").value!=""){
			var noOfdays = document.getElementById("noOfDaysToStay").value;
			var chargesPerDay = document.getElementById("roomCharge").value;
			if(parseInt(noOfdays)>0){
			   document.getElementById("amountToPay").value = parseInt(noOfdays)*parseInt(chargesPerDay);
			   document.getElementById("amountToPay").readOnly=true;
			   document.getElementById("amt2").value=document.getElementById("amountToPay").value;
			   document.getElementById("amt2").readOnly=true;
			}
		}
	}
	function calculateChangedDaysPayingAmt(){
	
		if(document.getElementById("nods").value!=""){
			var noOfdays = document.getElementById("nods").value;
			var chargesPerDay = document.getElementById("roomCharge").value;
			if(parseInt(noOfdays)>0 && parseInt(chargesPerDay)>0){
			   document.getElementById("adv").value = parseInt(noOfdays)*parseInt(chargesPerDay);
			   document.getElementById("adv").readOnly=true;
			   getTotalAmountWithKeyCharge(document.getElementById("keyCharge").value);
			}
		}
	}
	function checkIsAnyRefundAmount(){
	<%	if(checkInTime!=null){
			Long diffDays = ExpiryDateCheck.dateDifferenceWithOrderDate(checkInTime,currentDate);%>
			var diffDays1 = parseInt(<%=diffDays%>);
			var diffDays = parseInt(diffDays1)+1;
			var noOfdays = document.getElementById("nods").value;
			var tblLength = document.getElementById("paymentTblLength").value;
			var roomCharge = document.getElementById("roomCharge").value;
			if(parseInt(diffDays)<parseInt(noOfdays)){
				var refundDays = parseInt(noOfdays)-parseInt(diffDays);
				var refundAmount = parseInt(roomCharge)*parseInt(refundDays);
				//alert("Refund Amount "+refundAmount);
				document.getElementById("refundAmount").value = refundAmount;
				document.getElementById("refundAmount").readOnly=true;
				document.getElementById("refundKeyCharge").value = document.getElementById("keyCharge").value;
				document.getElementById("refundKeyCharge").readOnly=true;
				document.getElementById("totalRefundAmt").value = parseInt(document.getElementById("refundAmount").value)+parseInt(document.getElementById("refundKeyCharge").value);
				document.getElementById("totalRefundAmt").readOnly=true;
				document.getElementById("refundAmountAtidhi").style.display ='table-row';
				$('<div></div>').appendTo('body').html('<div><h5>Total Refund Amount is Rs.'+document.getElementById("totalRefundAmt").value+'<br>Do you want to Proceed?</h5></div>').dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							window.close();
						},
						Yes: function () {
							document.saveForm.dispatch.value = 'checkOut';
							$("#saveForm")[0].submit();
							$(this).dialog("close");
							window.close();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						window.close();
					}
				});
			}else if(parseInt(diffDays)>parseInt(noOfdays)){
				var refundDays = parseInt(diffDays)-parseInt(noOfdays);
				alert("You need to Pay "+refundDays+" day(s) Amount for CheckOut");
			}else{
				document.getElementById("refundAmount").value = 0.0;
				document.getElementById("refundAmount").readOnly=true;
				document.getElementById("refundKeyCharge").value = document.getElementById("keyCharge").value;
				document.getElementById("refundKeyCharge").readOnly=true;
				document.getElementById("totalRefundAmt").value = parseInt(document.getElementById("refundAmount").value)+parseInt(document.getElementById("refundKeyCharge").value);
				document.getElementById("totalRefundAmt").readOnly=true;
				document.getElementById("refundAmountAtidhi").style.display ='table-row';
				$('<div></div>').appendTo('body').html('<div><h5>Total Refund Amount is Rs.'+document.getElementById("totalRefundAmt").value+'<br>Do you want to Proceed?</h5></div>').dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							window.close();
						},
						Yes: function () {
							document.saveForm.dispatch.value = 'checkOut';
							$("#saveForm")[0].submit();
							$(this).dialog("close");
							window.close();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						window.close();
					}
				});
			}
	<%	}%>
		
	}
</script>
</head>
	<body>
	 <div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Athidhi & Dormitory</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="atidhiBookingAction.do" method="post">
					<table width="100%" border="0">
						<tr colspan="4">
							<td width="25%" align="right">MR/TR/CL No<span class="mandatory">*</span><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]"></td>
							<td width="25%" align="right">Name<input type="text" id="patientName" name="patientName"></td>
							<td></td>
							<td></td>
						</tr>
						<tr colspan="4">
							<td width="25%" align="right">Encounter Id<input type="text" id="episodeId" name="episodeId"></td>
							<td width="25%" align="right">Encounter Type<input type="text" style="text-transform:capitalize;" id="episodeType" name="episodeType"></td>
							<td></td>
							<td></td>
						</tr>
						<tr colspan="4">
							<td width="25%" align="right">Gender<input type="text" id="gender" name="gender">
								<!--<select style="width:144px" name="gender" id="gender">
									<option value="" selected>Select</option>
									<option value="1001">Male</option>
									<option value="1002">Female</option>
								</select>-->
							</td>
							<td width="25%" align="right">Age
								<input  type="text" id="age" name="age" /> </td>
							<td></td>
							<td></td>
						</tr>
						<tr colspan="4">
							<td width="25%" align="right">Phone No.<input type="text" id="phoneno" name="phoneno"></td>
							<td width="25%" align="right">Doctor<input type="text" id="dr" name="dr"><input type="hidden" id="doctorId" name="doctorId"></td>
							<td></td>
							<td></td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Room Details</legend></fieldset></td>
						</tr>
						<tr colspan="4">
							<!-- <td width="25%" align="right">Attendant Name<span class="mandatory">*</span><input type="text" id="atname" name="atname" class="input_field_medium validate[required]"></td> -->
							<td width="35%" align="right"><label id="nodsLbl"> Number of Days Stay</label><span class="mandatory">*</span><input type="text" id="nods" name="nods" class="input_field_medium validate[required,custom[onlyNumbers]]"  onblur="calculateChangedDaysPayingAmt()"></td>
							<td width="25%" align="right"> Room<span class="mandatory">*</span><input type="text" id="room" name="room" readOnly="true" class="input_field_medium validate[required]"></td> 
							<td width="25%" align="left">
								<input type="button" id="bookBed" name="bookBed" value=" Room Book" onClick="checkPatient()"/>
								<input type="button" id="Search" name="Search" value="Get Room Details" onClick="checkPayerPlan();"/>
							</td>
						</tr>
						<tr>
							<td  align="right" width="25%" >Room Charges<span class="mandatory">*</span><input type="text" id="roomCharge" name="roomCharge" readOnly="true" class="input_field_medium validate[required,custom[amount]]"></td> 
							<td width="25%" align="right">Attendant Name<span class="mandatory">*</span><input type="text" id="atname" name="atname" class="input_field_medium validate[required],custom[onlyLetterSp],maxSize[40]]" maxlength="40""></td>
							<!-- <td width="35%" align="right"> Number of Days Stay<span class="mandatory">*</span><input type="text" id="nods" name="nods" class="input_field_medium validate[required,custom[onlyNumbers]]" onblur="getTotalAmount(this.value);"></td>-->
							<td></td>
							<td></td>
						</tr>
						<tr colspan="4">					
							<td width="35%" align="right">Advance to be Paid<span class="mandatory">*</span><input type="text" id="adv" name="adv" readOnly="true" class="input_field_medium validate[required,custom[amount]]"></td>
                            <td width="25%" align="right">Key Charges<span class="mandatory">*</span><input type="text" id="keyCharge" name="keyCharge" class="input_field_medium validate[required,custom[amount]]" onblur="getTotalAmountWithKeyCharge(this.value);"></td>							
							<td></td>
						</tr>
						<tr colspan="4">
							<td width="25%" align="right"><label id="amountLbl">Total Amount</label><span class="mandatory">*</span><input type="text" id="amount" name="amount" readOnly="true" class="input_field_medium validate[required,custom[amount]]" ></td> 
							<td width="25%" id="checkInTimeTd" style="display:none" align="right">CheckIn Time<input type="text" id="generateTime" name="generateTime"></td> 
							<td width="25%" align="right"><label id="discountLbl">Discount Percentage</label><input type="text" id="discount" name="discount"  onblur="getDiscountPercentageOnAdvancePaid(this.value);"></td> 
							
						<td></td>
						</tr>
						<tr colspan="4">
							<td width="25%" align="right"><label id="discountPerLbl">Discount Amount</label><input type="text" id="discountPercentage" name="discountPercentage"  onblur="getDiscountFromDiscountPercentage(this.value);" ></td> 

						<td></td>
						</tr>
						
						<tr align="center" id="isExtendRow" style="display:none">
							<td colspan="4" align="left"><fieldset class="step"><legend>Do you want to Extend &nbsp;<input type="checkbox" id="isExtend" name="isExtend" onclick="displayExtendRows()" /></legend></fieldset></td>
						</tr>
						<tr id="extendAmountRow" style="display:none" >
							<td width="35%" align="right">Number of Days to Stay<span class="mandatory">*</span><input type="text" id="noOfDaysToStay" name="noOfDaysToStay" class="input_field_medium validate[required,custom[onlyNumbers]]" onblur="calculatePayingAmt()" ></td>
							<td width="25%" align="right">Total Amount<span class="mandatory">*</span><input type="text" id="amountToPay" name="amountToPay" class="input_field_medium validate[required,custom[amount]]" ></td> 
						</tr>
						<tr colspan="4" id="refundAmountAtidhi" style="display:none">
							<td width="25%" align="right">Refund Room Amount<input type="text" id="refundAmount" name="refundAmount" class="input_field_medium validate[required,custom[amount]]"></td> 
							<td>Refund Key Charge<input type="text" id="refundKeyCharge" name="refundKeyCharge" class="input_field_medium validate[required,custom[amount]]"></td> 
							<td>Total Amount<input type="text" id="totalRefundAmt" name="totalRefundAmt" class="input_field_medium validate[required,custom[amount]]"></td> 
						</tr>
						<tr id="PaymentDetailsTblRow" >
						   <td colspan="4">
							<table width="100%" border="0" id="paymentTbl">
										<tr align="center">
											<td colspan="13" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
										</tr>
										<tr class="hder">
											<td width="12%">Payment Mode<span class="mandatory">*</span></td>
											<td width="5%">Amount<span class="mandatory">*</span></td>
											<td width="12%">Card Holder Name</td>
											<td width="12%">Card Number<span class="mandatory">*</span></td>
											<td width="8%">Bank<span class="mandatory">*</span></td>
											<td width="8%">Card Type<span class="mandatory" >*</span></td>
											<td width="8%">Batch Number</td>
											<td width="8%">Approval No</td>
											<td width="8%" class="invoice">Invoice No/TID<span class="mandatory">*</span></td>
											<td width="8%" >Date</td>
											<td width="8%">Cheque/NEFT R.No<span class="mandatory">*</span></td>
											<td width="8%"class="amd">Remarks</td>
											<td width="8%">Delete</td>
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
																<%}//if(desc.equalsIgnoreCase("credit card") || desc.equalsIgnoreCase("debit card")){
																else{%>
																	<option value="<%=id%>" > <%=desc%></option>
																<%}
																%>
																	
														  <% }	
														}catch(Exception ex){
															ex.printStackTrace();
														} %>		
												</select>
											</td>
											<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" class="input_field_small validate[required,custom[amount]]" value="" style="display:table"/></td>
											<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2"  style="display:none"/></td>
											<td align="center"><input type="text" name="cardNumber2" id="cardNumber2" class="input_field_medium validate[required, custom[onlyNumbers,maxSize[16]]]" style="display:none"/></td>
											<td align="center"><select id="bank2" name="bank2" class="input_field_mdropdown validate[required]" style="display:none">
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
											<td align="center"><select id="cardType2" name="cardType2" class="input_field_mdropdown validate[required]" style="display:none">
													<option value="" >Select</option>
													<option value="VISA" >VISA</option>
													<option value="GoldCard" >Gold Card</option>
													<option value="Mastercard" >Master card</option>
												</select>
											</td>
											<td align="center"><input type="text" name="batchNo2" id="batchNo2"  style="display:none"/></td>
											<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" style="display:none"/></td>
											<td align="center"><input type="text" name="tid2" id="tid2" class="input_field_medium validate[required, custom[onlyNumbers,minSize[2]]]" style="display:none"/></td>
											<td align="center"><input type="text" name="chequeDate" id="chequeDate" placeholder="DD/MM/YYYY" size="7" class="input_field_medium validate[optional, text-input datepicker]" readOnly> </td>												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2" class="input_field_medium validate[required]" type="String" style="display:none"/></td>
											<td align="center"><input type="text" name="remarks2" id="remarks2" class="input_field_medium validate[required]" style="display:none"/></td>
											<td align="center"></td>
										</tr>
									</table>
								</td>
						</tr>		
						<tr id="PaymentModeAddButtonRow" style="display:table;">
							<td colspan="4" align="right">
								<input type="button" id="btnAdd" value="Add Row" onClick="addPaymentModeRows()">
							</td>
						</tr>
						<tr>
						<%	if(request.getAttribute("atidhiBean")!=null){%>
								<td align="right"  colspan="3"><input type="submit" id="update" name="update" value="Update" onclick="set('update');return checkBalance();" disabled /></td>
								<td align="right"  width="2%"><input type="button" id="checkOut" name="checkOut" value="CheckOut" onclick="checkIsAnyRefundAmount()"/></td>
						<%	}else{%>
								<td align="right" colspan="4"><input type="button" name="rst" id="rst" value="Reset" /></td>
								<td align="right" colspan="4"><input type="submit" id="save" name="save" value="Save" onclick="set('save');return checkBalance();"/></td>
						<%	}%>
						</tr>
						<tr>
								<!-- <input type="button" id="update" name="update" value="Update" />
							  <input type="submit" id="cancel" name="cancel" value="Cancel" onclick="set('cancel');return checkCancel();"/>-->
							<td>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
								<input type="hidden" name="bookingId" id="bookingId"/>
								<input type="hidden" name="atidhiDetailsId" id="atidhiDetailsId"/>
								<input type="hidden" name="bedId" id="bedId"/>
							</td>
						</tr>
					</table>
			    </form>
	</body>
	<script>
		$('#floor').html(floor);
		$('.A').click(function(){
			$('.A').removeClass('S');
			$(this).addClass('A S');
			
			$('#bedID').val($(this).attr('bid'));
			$('#catID').val($(this).attr('catid'));
		});
		$('.B').click(function(){
			$('.A').removeClass('S');
			$('#bedID').val('');
			$('#catID').val('');
		});
		if(floor != ""){
			$('#priority_bookbed_table').css('display','block');
			$('#bed_status_info').css('display','block');
		}
	</script>		
	</html>