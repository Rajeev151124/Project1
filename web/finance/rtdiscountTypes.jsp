<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page language="java" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.DiscountServiceDetailsTbl"%>   
<%@ page import="com.cgsl.neura.bean.PatientPaymentHeaderTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<% Utility util = Utility.getInstance(); %>
<% DecimalFormat df = new DecimalFormat("#0.00"); %>
		<jsp:useBean id="form1" class="com.cgsl.neura.bean.DiscountServiceDetailsTbl" scope="page" />
		<jsp:useBean id="form2" class="com.cgsl.neura.bean.PatientPaymentHeaderTbl" scope="page" />
		<script language="javaScript" type="text/javascript" src="js/Discountajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/serviceajax.js"></script>
		<style>
	       .pointerEvents{
                pointer-events:none !important;
				background:#bcbcbc;
                }	
		</style>
	<script>
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>
		function set(target) {		
		 var formStatus=$('#saveForm').validationEngine('validate');
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
			document.insertForm.dispatch.value=target;
		}					
		function displayMessage1(message,message1) {		
			if(message=='save'){
			 alert("Saved Sucessfully "+message1);
			} 
			if(message=='exist'){
			alert("for this Patient discount is already given.");
			}
		}		
		function MM_openBrWindow(theURL,winName,features) { 
			targetWin = window.open(theURL,winName,features);
			targetWin.focus();
		}	
   	
		function GetOfferAmount1(){		  
		  var aRow1 = document.getElementById('amount').value;
		  var aRow2 = document.getElementById('pdisc').value;
		  var aRow3 = document.getElementById('discAmt').value;  
			 if(aRow1 !="" && aRow2!="") {
				  
				  var percentageinrupees=(aRow1)*(aRow2 /100);
				  
				  var finalAmt=aRow1-percentageinrupees;
				  
				  document.getElementById('discAmt').value=percentageinrupees.toFixed(2);         
			}
		}
		function GetPercentage1(){ 
			var aRow1 = document.getElementById('amount').value;
			var aRow2 = document.getElementById('pdisc').value;
			var aRow3 = document.getElementById('discAmt').value;        
				if(aRow1 !="" && aRow3!="")	{        
				  var percetage=((100)*(parseFloat(aRow3)/parseFloat(aRow1)));        
				  document.getElementById('pdisc').value=percetage.toFixed(2);         
				}
		}

		function GetOfferAmount(iteration){
		
		  var aRow1 = document.getElementById('amount'+iteration).value;
		  var aRow2 = document.getElementById('pdisc'+iteration).value;
		  var aRow3 = document.getElementById('discAmt'+iteration).value;  
			 if(aRow1 !="" && aRow2!="") {
				  
				  var percentageinrupees=(aRow1)*(aRow2 /100);
				  
				  var finalAmt=aRow1-percentageinrupees;
				  
				  document.getElementById('discAmt'+iteration).value=percentageinrupees.toFixed(2);         
			}else{
				document.getElementById('discAmt'+iteration).value	=	"";
			}
			
		}
		
		function GetPercentage(iteration){
			var aRow1 = document.getElementById('amount'+iteration).value;
			var aRow2 = document.getElementById('pdisc'+iteration).value;
			var aRow3 = document.getElementById('discAmt'+iteration).value;        
				if(aRow1 !="" && aRow3!="")
				{        
				  var percetage=((100)*(aRow3/aRow1));        
				  document.getElementById('pdisc'+iteration).value=percetage.toFixed(2);         
				}
			
		} 
		
 		
		function calDiscountPercentageForAmount(billHeadsId,i){
			
			var totBillHeadAmt = document.getElementById("totBillHeadAmt"+i).value;
			var discAmnt = document.getElementById("bhDiscAmt"+i).value;
			var len = document.getElementById("serLength1").value;
			
			
			
			if(discAmnt > totBillHeadAmt){
			
				jQuery.blockUI({ 
						theme:     true, 
						title:    'Bill-Head Wise Discount', 
						message:  'Discount amount cannot be more than ' + document.getElementById("totBillHeadAmt"+i).value, 
						timeout:   2000 
					});
				document.getElementById("bhDiscAmt"+i).value = "";	
				for(var j=1;j<=len;j++){
					if(billHeadsId == document.getElementById("matGroupSpId"+j).value){
						document.getElementById("serDiscAmnt"+j).value  = "";
					}
				}
				document.getElementById("discPer"+i).value = "";
			}else{
			
				if(totBillHeadAmt!= "" && discAmnt!= "" && discAmnt > 0.00){
					var discPer=((100)*(discAmnt/totBillHeadAmt)); 
					document.getElementById("discPer"+i).value= discPer.toFixed(2);
					for(var j=1;j<=len;j++){
						if(document.getElementById("matGroupSpId"+j).value==billHeadsId){
							var serPrice = document.getElementById("billPrice"+j).value;
							var iPrice = (serPrice * discPer.toFixed(2))/100;
							document.getElementById("serDiscAmnt"+j).value  =  iPrice.toFixed(2);
						}
					}
				}else{
					document.getElementById("bhDiscAmt"+i).value = "";
				}
			}
		}
		
		
		function calDiscountAmountForPercentage(billHeadsId,iteration){
			var discPercentage = document.getElementById("discPer"+iteration).value;
			var totBillHeadAmt = document.getElementById("totBillHeadAmt"+iteration).value;
			var len = document.getElementById("serLength1").value;
			if(discPercentage != null && discPercentage > 100){
				jQuery.blockUI({ 
						theme:     true, 
						title:    'Bill-Head Wise Discount', 
						message:  'Discount Percentage cannot be more than 100%', 
						timeout:   2000 
				});
				document.getElementById("bhDiscAmt"+i).value = "";	
				for(var j=1;j<=len;j++){
					if(billHeadsId == document.getElementById("matGroupSpId"+j).value){
						document.getElementById("serDiscAmnt"+j).value  = "";
						document.getElementById("serDisc"+j).value = "";
					}
				}
				document.getElementById("discPer"+iteration).value="";	
			}else{
				if(discPercentage != "" && totBillHeadAmt !="" && discPercentage >= 0.00){
					var percentageinrupees	=	(totBillHeadAmt)*(discPercentage /100);
					document.getElementById('bhDiscAmt'+iteration).value = percentageinrupees.toFixed(2); 
					for(var j=1;j<=len;j++){
						if(document.getElementById("matGroupSpId"+j).value==billHeadsId && iteration == document.getElementById("bIteration"+j).value){
						   var serPrice = document.getElementById("billPrice"+j).value;
						   var per = (serPrice)*(discPercentage /100);
						   document.getElementById("serDiscAmnt"+j).value = per.toFixed(2);
						   var percentage=((100)*(per/serPrice));
						   if(parseFloat(percentage)>0){
							document.getElementById("serDisc"+j).value = percentage.toFixed(2);
						   }else{
							document.getElementById("serDisc"+j).value = parseFloat(0.00);
						   }
						   
						}
					}
				}else{
					for(var j=1;j<=len;j++){
						if(document.getElementById("matGroupSpId"+j).value==billHeadsId && iteration == document.getElementById("bIteration"+j).value){
							document.getElementById('bhDiscAmt'+iteration).value = "";
							document.getElementById("serDiscAmnt"+j).value ="";
							document.getElementById("serDisc"+j).value ="";
						}
					}
				}
			}
		}
		
		
		function calBillHeadDiscount(matSerGrpId,b,a){
			var len = document.getElementById("serLength1").value;
			var dPrice = 0.00;
			for(var j=1;j<=len;j++){
				if(document.getElementById("bIteration"+j).value==b){
					dPrice = dPrice + parseFloat(document.getElementById("serDiscAmnt"+j).value);
				}
			}
			document.getElementById("bhDiscAmt"+b).value = dPrice.toFixed(2);
			
		}
		
		function checkRemarkField(iteration){
			var serLength	=	document.getElementById("serviceLength").value;
			for(var i=1;i <= serLength;i++){
				if(document.getElementById('discAmt'+i).value ==""){
					$('#remarks'+i).removeClass('validate[required]');
				}else{
					$('#remarks'+i).addClass('validate[required]');
				}
			}
		}
	
		function disableFields(){
			document.getElementById("disctable").style.display="none";
			document.getElementById("discOnService").style.display="none";
			document.getElementById("billHeadWise").style.display="none";
		}	
		function enableFields1(){
			if(document.getElementById("allow").value="TotalBillAmount"){
				document.getElementById("disctable").style.display="block";
				document.getElementById("TBAAuth").style.display="table";
				document.getElementById("billHeadWise").style.display="none";
				
				document.getElementById("discOnService").style.display="none";
				
				
			} 
			else{
				document.getElementById("disctable").style.display="none";
				document.getElementById("TBAAuth").style.display="none";
				document.getElementById("discOnService").style.display="none";
				document.getElementById("remarksTextHead").style.display="none";
				document.getElementById("remarksText").style.display="none";
			}
		}	
		function enableFields2(){
			if(document.getElementById("allow").value="SDS"){
				document.getElementById("discOnService").style.display="inline";
				
				document.getElementById("disctable").style.display="none";
				document.getElementById("TBAAuth").style.display="table";
				
				
				document.getElementById("billHeadWise").style.display="none";
			} 
			else{
				document.getElementById("disctable").style.display="none";
				document.getElementById("discOnService").style.display="none";
				document.getElementById("billHeadWise").style.display="none";
				document.getElementById("TBAAuth").style.display="none";
				
				
			}
		}
		function enableFields3(){
			if(document.getElementById("allow").value="billHead"){
				document.getElementById("billHeadWise").style.display="inline";
				document.getElementById("discOnService").style.display="none";
				
				document.getElementById("disctable").style.display="none";
				document.getElementById("TBAAuth").style.display="table";
				
				
			} 
			else{
				document.getElementById("disctable").style.display="none";
				document.getElementById("discOnService").style.display="none";
				document.getElementById("TBAAuth").style.display="none";
				
				
			}
		}
		
		function validateAlphaNumericCharacters(e) {
			var validchars='abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890.';
			var keynum;
			var keychar;
			var numcheck;

			 if(window.event){
			   keynum=e.keyCode;
			  }else if(e.which){
				   keynum=e.which;
			   }
			  keychar=String.fromCharCode(keynum);

			  if(validchars.indexOf(keychar)==-1)
			   {
				  return false;
				}
				else
			   {
				return true;
			   }
		}
		
		
		 $(document).ready(function(){
		    <% if(request.getAttribute("billType")!=null){
				if(request.getAttribute("billType").equals("1001")){ %>
			    document.getElementById("postBill").checked	= true;
				changeMandatory('<%=request.getAttribute("billType")%>');
			<% } } %>
		 }); 
		
		
		
		$(document).ready(function(){
		    <% if(request.getAttribute("episodeType")!=null){
		    	if(request.getAttribute("episodeType").equals("opd") || request.getAttribute("episodeType").equals("hlck")|| request.getAttribute("episodeType").equals("diag")||request.getAttribute("episodeType").equals("proc")|| request.getAttribute("episodeType").equals("rtd")){ %>
					document.getElementById("disctypeTbl").style.display = "table";
					document.getElementById("disctypeTbl1").style.display = "none";
			<% }else if(request.getAttribute("episodeType").equals("ipd") || request.getAttribute("episodeType").equals("dac") ||request.getAttribute("episodeType").equals("emg")){ %>
					document.getElementById("disctypeTbl1").style.display = "table";
					document.getElementById("disctypeTbl").style.display = "none";
			<% } } %>
		 }); 
		
		
		$(document).ready(function (){
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			
		<%	if(request.getAttribute("status")!=null){
				String status =(String)request.getAttribute("status"); 
					if(request.getAttribute("discountCreditId")!=null){
					String discountCreditNo=(String)request.getAttribute("discountCreditId");%>
					document.getElementById("tempId").value='<%=discountCreditNo%>';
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
									document.insertForm.dispatch.value	=	'postDiscountPrint';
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
			
			<% if(request.getAttribute("printCrId")!=null){
				String id = request.getAttribute("printCrId").toString(); %>
				printFile('<%=id%>');
				<% } %>
		
		});
		
		
		
		var wind=""; 
		function printFile(crId){
			wind = window.open("Prints/PostBillDiscount"+crId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		}
		function closeWin(){
			if(wind && wind.open() && !wind.closed)wind.close();
		}
		
		
		<%
		 String patientId2	= "";
		 String episodeId2	= "";
		 String patientName2="";
		 String billNo2	=	"";
		 double totalBillAmount2 = 0.00;
		 double amountReceived2 = 0.00;
		 String gender2 =	"";
		 %>
		 <%
		   if(request.getAttribute("list2")!=null){
		      ArrayList payList	=	(ArrayList)request.getAttribute("list2");
			   Iterator itr=payList.iterator();
			   while(itr.hasNext()){
			   PatientPaymentHeaderTbl payHead = (PatientPaymentHeaderTbl)itr.next();
				   patientId2 = payHead.getPatientDetailsTbl().getPatientId();
				   episodeId2 = payHead.getEpisodeDetailsTbl().getEpisodeId();
				   billNo2 = payHead.getBillNo();
				   totalBillAmount2 = payHead.getTotalBillAmount();
				   amountReceived2 = payHead.getAmountReceived();
				   gender2 =payHead.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
				   patientName2=payHead.getPatientDetailsTbl().getFirstName();
			    }
		   }
		 %>
		
		
		
		$(document).ready(function(){
			 <% String msg = "";
				if(request.getAttribute("status")!=null){				 
				  msg = request.getAttribute("status").toString();%>
			<%	}
				if(request.getAttribute("payDivPatientId")!=null && request.getAttribute("payDivEpisodeId")!=null){  %>	
					document.getElementById("payDivPatientId").value	=	'<%=request.getAttribute("payDivPatientId").toString()%>';
					document.getElementById("payDivEpisodeId").value	=	'<%=request.getAttribute("payDivEpisodeId").toString()%>';
						$('<div></div>').appendTo('body')
						.html('<div><h5><center><%=msg%></center></h5></div>')
						.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								Close: function () {
									$(this).dialog("close");
								},
								Payment: function () {
									document.insertForm.dispatch.value	=	'paymentRedirect';
									$("#insertForm")[0].submit();
									$(this).dialog("close");
								}
							},
							close: function (event, ui) {
								$(this).remove();
							}
						});
				<%}else if(request.getAttribute("status")!=null){%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'DISCOUNT', 
							message:  '<%=msg%>', 
							timeout:   2000 
						});
				<%}
				if(request.getAttribute("patientId")!=null && request.getAttribute("episodeId")!=null){
					String patId=(String)request.getAttribute("patientId");
					String epdId=(String)request.getAttribute("episodeId");%>
					$("#patientId").val('<%=patId%>');
					$("#episodeId").val('<%=epdId%>');
		<%		}%>			   
			$("#insertForm").validationEngine();
			<%  String patid ="";
				String patName="";
				String consDocName="";
				String epiid ="";
				String refHos="";
				String refDoc="";
				String age="";
				String corrHouseNp="";
				String corrStreetNo="";
				String corrCityNo="";
				String s[] = new String[2];
				if(request.getParameter("patid")!=null) {			
				   patid = request.getParameter("patid");
				   s=patid.split("=");
				   patid = s[1];	 
				}		
				ArrayList bannerlist = null;
				if(request.getAttribute("Banner")!=null){
				String str = request.getAttribute("Banner").toString();
				javax.servlet.http.HttpSession sess = request.getSession(false);
				if(sess.getAttribute("BannerList")!=null){
					bannerlist =(ArrayList)sess.getAttribute("BannerList");
				if(str.equalsIgnoreCase("patientpayment")&& bannerlist.size()>0){ %>
					

			<%	}}} %>
			<%if(request.getAttribute("list1")!=null) {
					form1	=	(DiscountServiceDetailsTbl)request.getAttribute("list1");
					patid 	= 	form1.getDiscountHeaderTbl().getPatientDetailsTbl().getPatientId();
					epiid 	= 	form1.getDiscountHeaderTbl().getEpisodeDetailsTbl().getEpisodeId();
					if(form1.getDiscountHeaderTbl().getEpisodeDetailsTbl().getRefDoctor()!=null){
						refDoc	=form1.getDiscountHeaderTbl().getEpisodeDetailsTbl().getRefDoctor();
					}
					if(form1.getDiscountHeaderTbl().getEpisodeDetailsTbl().getRefHospital()!=null){
						refHos	=form1.getDiscountHeaderTbl().getEpisodeDetailsTbl().getRefHospital();
					}
					if(form1.getAge()!=null){
						age=form1.getAge();
					}
					if(form1.getDiscountHeaderTbl().getPatientDetailsTbl().getFirstName()!=null){
						patName=form1.getDiscountHeaderTbl().getPatientDetailsTbl().getFirstName();
					}
					if(form1.getDiscountHeaderTbl().getPatientDetailsTbl().getCorrHsno()!=null){
						corrHouseNp=form1.getDiscountHeaderTbl().getPatientDetailsTbl().getCorrHsno();
					}
					if(form1.getDiscountHeaderTbl().getPatientDetailsTbl().getCorrStreet()!=null){
						corrStreetNo=form1.getDiscountHeaderTbl().getPatientDetailsTbl().getCorrStreet();
					}
					if(form1.getDiscountHeaderTbl().getPatientDetailsTbl().getCorrCity()!=null){
						corrCityNo=form1.getDiscountHeaderTbl().getPatientDetailsTbl().getCorrCity();
					}%>
				$("#patientId").attr("readOnly", true);	
				
			<%   }%>
			
				<%if(request.getAttribute("patientId")!=null && request.getAttribute("episodeId")!=null){
				%>
				<%String patId=(String)request.getAttribute("patientId");
				String epId=(String)request.getAttribute("episodeId");
				%>       
				document.getElementById("patientId").value		=	'<%=patId%>';
				document.getElementById("episodeId").value		=	'<%=epId%>';
			 	document.insertForm.dispatch.value	=	'rtsearch';
				$('#authorizedby').removeClass('validate[required]');
				$('#remarks').removeClass('validate[required]');
				$('#insertForm').trigger('submit'); 
				<%}
				if(request.getParameter("patiId")!=null && !request.getParameter("patiId").equals("") && request.getParameter("episId")!=null && !request.getParameter("episId").equals("")){
					%>
					<%String patId=(String)request.getParameter("patiId");
					String epId=(String)request.getParameter("episId");
					%>       
					document.getElementById("patientId").value		=	'<%=patId%>';
					document.getElementById("episodeId").value		=	'<%=epId%>';
				 	document.insertForm.dispatch.value	=	'rtsearch';
					$('#authorizedby').removeClass('validate[required]');
					$('#remarks').removeClass('validate[required]');
					$('#insertForm').trigger('submit'); 
					<%}%>
					$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
		});
		function mandatorycheck(){
			$("#authorizedby").removeClass("validate[required]");
			
		}
		function removeValidation(){
			$('#insertForm')[0].submit();
		}

		
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchRtOpenEpisodeForDisc",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					document.getElementById("patientId").readOnly=true;
					$(" #episodeId ").val( ui.item.episode );
					document.getElementById("episodeId").readOnly=true;
					$(" #episodeType ").val( ui.item.episodeType );
					document.getElementById("episodeType").readOnly=true;
					
					$(" #patientStatus").val(ui.item.patientStatus);
					if(ui.item.patientStatus =='Inactive'){
						$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
							document.getElementById("marque").textContent = "This Patient is Inactive... Remarks:"+ui.item.remarks;
					}
						return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
						document.getElementById("episodeId").value='';
						document.getElementById("patientStatus").value='';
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "</a>" )
				.appendTo( ul );
				
			};	
			
		});
		
		
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			var val=document.getElementById("postBill").value;
			
			$( "#patientId2" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchClosedEpisode&flag="+val,
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
				select: function( event, ui ) {
					$(" #patientId2 ").val( ui.item.id );
					document.getElementById("patientId2").readOnly=true;
					$(" #episodeId2 ").val( ui.item.episode );
					document.getElementById("episodeId2").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId2").value='';
						document.getElementById("episodeId2").value='';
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "</a>" )
				.appendTo( ul );
				
			};	
			
		});
		
		
		function resetServiceValue(){
			$('#blockedId').html(" ");
			document.getElementById("patientId").value='';
			document.getElementById("patientId").readOnly=false;
			document.getElementById("episodeId").value='';
			document.getElementById("episodeId").readOnly=false;
		}
		function copyDiscount(){
			var percentage	=	parseFloat(document.getElementById("pdisc1").value);
			if((document.getElementById("pdisc1").value)==""){
				alert("Can Not Copy Discount");
				document.getElementById('discountCopy').checked	=	false;
				return;
			}
			var serLength	=	document.getElementById("serviceLength").value;
			if(document.getElementById('discountCopy').checked){
				for(var i=2;i<=serLength;i++){
					document.getElementById('pdisc'+i).value	=	percentage;
					GetOfferAmount(i);
				}
			}else{
				for(var i=1;i<=serLength;i++){
					document.getElementById('pdisc'+i).value	=	'';
					document.getElementById('discAmt'+i).value	=	'';
				}
			}			
		}
		function copyRemarks(){
			var rmk	=	document.getElementById("remarks1").value;
			if((document.getElementById("remarks1").value)==""){
				alert("Can Not Copy Remark");
				document.getElementById('remarkCopy').checked	=	false;
				return;
			}
			var serLength	=	document.getElementById("serviceLength").value;
			if(document.getElementById('remarkCopy').checked){
				for(var i=2;i<=serLength;i++){
					document.getElementById('remarks'+i).value	=	rmk;
				}
			}else{
				for(var i=1;i<=serLength;i++){
					document.getElementById('remarks'+i).value	=	'';
				}
			}			
		}
		
		function checkValidation(){
			var amount	=	parseFloat(document.getElementById("amount").value);
			var discAmt	= parseFloat(document.getElementById("discAmt").value);
			var calDiscAmt	=	(amount*20)/100;
		if(((document.getElementById("patientType").value =='1006') || (document.getElementById("patientType").value =='1035') || (document.getElementById("patientType").value =='1034')) && (document.getElementById("cardDetails").value =='1007')){
				if(discAmt<=calDiscAmt){
					$('.mandatory1 span').remove();
					
					$('#authorizedby').removeClass("validate[required]");
					return true;
				}
				else if(document.getElementById("authenticatedBy").value==""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Authenticate', 
					message:  'Please Enter Authenticate Credentials', 
					timeout:   2000 
				});
				return false;
			}
			return true;
				
		}
		else if(document.getElementById("authenticatedBy").value==""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Authenticate', 
					message:  'Please Enter Authenticate Credentials', 
					timeout:   2000 
				});
				return false;
			}
			return true;
		}
		
	function changeMandatory(value){
			
			if(value==1001){
				document.getElementById('preBillTbl').style.display = 'none';
				document.getElementById('preBillbannerTbl').style.display = 'none';
				document.getElementById('disctypeTbl').style.display = 'none';
				document.getElementById('disctable').style.display = 'none';
				document.getElementById('discOnService').style.display = 'none';
				document.getElementById('TBAAuth').style.display = 'none';
				document.getElementById('postBillbannerTbl').style.display = 'table';
				
				document.getElementById('postBillFooter').style.display='table';
				document.getElementById("billHeadWise").style.display="none";
			} 
			else if(value==1002){
				document.getElementById('postBillbannerTbl').style.display = 'none';
				
				document.getElementById('preBillTbl').style.display = 'table';
				document.getElementById('preBillbannerTbl').style.display = 'table';
				
				document.getElementById('disctypeTbl').style.display = 'none';
				document.getElementById("billHeadWise").style.display="none";
			}
	}			

	</script>
	<%
		 String patiId="";
		String episId="";
	
	%>
	<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>RT Discount</h3>    
			</div>
			<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
			<form name="insertForm" id="insertForm" action="rtdiscounttype.do" method="post">	
			<table width="100%"><tr><td>
			<table width="100%">
			<tr>
				<td width="50%" align="right">Bill Type 
					<span class="mandatory">*</span>
				</td>
				<td width="50%" >
					<input type="radio" name="billType" id="postBill" value="1001" onClick="changeMandatory(this.value)" >Post Bill
					<input type="radio" name="billType" id="preBill" checked value="1002" onClick="changeMandatory(this.value)" >Pre Bill
				</td>
			</tr>  
			</table>

		<table width="100%" border="0" id="preBillTbl">
			<table width="100%" border="0" id="preBillbannerTbl">
					<tr>
						<td colspan="2">
							<table width="100%">
							<tbody>							 
								<tr >
									<td width="15%" align=right>Patient ID<span class="mandatory">*</span></td>						
									<% if(request.getParameter("patiId")!=null){ %>
									<td width="30%">
										<input type="text" class="input_field_medium validate[required]" id="patientId" size="15" name="patientId" maxlength="14" value="<%=patiId%>" /> 
									<%}else if(request.getAttribute("list1")!=null ){ %>
									<td width="30%">
										<input type="text" class="input_field_medium validate[required]" id="patientId" size="15" name="patientId" maxlength="14" value="<%=patid%>" /> 
									<%}else{%>
									<td width="30%">
										<input type="text" class="input_field_medium validate[required]" id="patientId" size="15" name="patientId" maxlength="14" value="" /> 
									<%}%>
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>								
										<span class="tblFooters">
										
										<input name="fetch" type="submit" value="Search" id="fetch" onclick="set('rtsearch');mandatorycheck();"/>	
										</span>								
									</td>
									<td width="14%" align=right>Visit ID</td>
									<td width="12%" ><%if(request.getParameter("episId")!=null) { %><input type="text" class="input_field_medium validate[required]" id="episodeId" readonly="readonly" size="15" name="episodeId" value="<%=episId%>"/>
									<%}else if(!epiid.equals("")) { %><input type="text" class="input_field_medium validate[required]" id="episodeId" readonly="readonly" size="15" name="episodeId" value="<%=form1.getDiscountHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()%>"/>
									<%}else { %><input type="text" class="input_field_medium " id="episodeId" readonly="readonly" size="15" name="episodeId" value=""/>
									<%} %></td>
									<td align=right width="17%">Age</td>
									<td width="12%"><input type="text" class="input_field_medium" id="age" readonly="readonly" size="10" name="age" value="<%=age%>"/>
									<input type="hidden" id="dateofBirth" name="dateofBirth"/></td>
									<td><input type="hidden" id="episodeType" name="episodeType" value=""/></td>
								</tr>
								<tr>
									<td align=right width="12%">Patient Name </td>
									<td width="30%">        
										<input type="text" class="input_field_medium" id="patientName" readonly="readonly" size="25" name="patientName" value="<%=patName%>"/>          
									</td>
									<td align=right width="9%">Gender</td>					  
									<td width="20%"><input type="text" class="input_field_medium" id="gender" readonly="readonly" size="11" name="gender" value="<%if(request.getAttribute("list1")!=null){ %> <%=form1.getDiscountHeaderTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%><%}%>"/></td>
									<td width="12%" align=right>Consulting Dr.</td>
									<td><input type="text" class="input_field_medium" id="consultingDr"  size="11" name="consultingDr" value="<%if(request.getAttribute("list1")!=null && form1.getDiscountHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl() != null){ %><%=form1.getDiscountHeaderTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()%> <%}%>"/></td>


								</tr>
								<tr >
									<td align=right>Address</td>
									<td width="30%" rowspan="2">
										<textarea name="address" id="address" cols="20" readonly="readonly" rows="3" value="" class="input_field_color"><%=corrHouseNp+"\n"+corrStreetNo+"\n"+corrCityNo%></textarea>
									</td>
									<td align=right width="14%">Ref. Doctor</td>
									<td width="12%"><input type="text" class="input_field_medium" id="refDoctor" readonly="readonly" size="15" name="refDoctor" value="<%=refDoc%>"/></td>
									<td align=right width="9%">Ref. Hospital</td>					 
									<td width="20%"><input type="text" class="input_field_medium" id="refHospital" readonly="readonly" size="11" name="refHospital" value="<%=refHos%>"/></td>
								</tr>					
								<tr>
									<td></td>						  
									<td align=right>Payer-Plan</td>
									 <%  if(request.getAttribute("list1")!=null) {
											if(!(form1.getDiscountHeaderTbl().getPatientDetailsTbl().getPatientId()).equalsIgnoreCase("") && form1.getDiscountHeaderTbl().getPatientDetailsTbl().getPatientId() != null) {
												Hashtable ht		= 	util.getTPAListpayer1(form1.getDiscountHeaderTbl().getPatientDetailsTbl().getPatientId(),form1.getDiscountHeaderTbl().getEpisodeDetailsTbl().getEpisodeId());
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id=""; String desc="";						
												int j=listOfIds.size();
												if(listOfIds!=null) {			
													for(int i=0;i<listOfIds.size();i++) {
														id = listOfIds.get(i).toString();
														desc = ht.get(id).toString();  %>
														 <td width="10%"><%=desc%></td>  	 
									<%				}
												}
											}
										}  %>
									<td width="10%" colspan="3"></td> 
									<% if(request.getAttribute("patientTypeId")!=null){ %>
									<td align=right width="10%" colspan="3"> 
									<input type="hidden" class="input_field_medium" id="patientType" readonly="readonly" size="25" name="patientName" value="<%=request.getAttribute("patientTypeId")%>"/>          
									</td>
									<%}%>
									<% if(request.getAttribute("cardTypeId")!=null){ %>
									<td align=right width="10%" colspan="3">        
									<input type="hidden" class="input_field_medium" id="cardDetails" readonly="readonly" size="25" name="patientName" value="<%=request.getAttribute("cardTypeId")%>"/>          
									</td>
									<% }%>
								</tr>
							</tbody>
							</table> 
						</td>
					</tr>
			</table>
			<table width="100%" name="disctypetableForOp" id="disctypeTbl" border="0" style="display:none"> 
				<tr width="100%">
					<td width="18%" colspan="6" align="left" id=th7><fieldset class="step">
						<legend>Discount Based On</legend></fieldset>
					</td>
				</tr>			  
				
					
				<tr ><td align="right"><input type="radio" name="allow" id="allow" value="SDS" onclick="enableFields2();" /></td>
					<td>Service</td>
				</tr>
					
			</table>
			<table width="100%" name="disctypetableForIp" id="disctypeTbl1" border="0" style="display:none">
				<tr width="100%">
					<td width="18%" colspan="6" align="left" id=th7><fieldset class="step">
						<legend>Discount Based On</legend></fieldset>
					</td>
				</tr>			  
				<tr >
					<td align=right><input type="radio" name="allow" id="allow" value="TotalBillAmount" onclick="enableFields1();"/></td>
					<td>  Total Bill Amount</td>
				</tr>
				<tr ><td align="right"><input type="radio" name="allow" id="allow" value="billHead" onclick="enableFields3();" /></td>
					<td>Bill-Head Wise</td>
				</tr>
			</table>
			
			<table  width="100%" name="disctable" id="disctable" border="0" align="center" style="display:none;">				
				<tr class="hder">
				<td  id=th7><strong>Discount On</strong></td>
				<td  id=th7><strong>Amount</strong></td>
				<td  id=th8><strong>DiscAmt</strong></td>
				<td  id=th8><strong>Disc%</strong></td>
				</tr>
				<tr >
			  <%double dietamount = 0.00;
			    double totalBillAmount = 0.00;
				double billamount = 0.00;
				double totalbill1 = 0.00;
				if(request.getAttribute("list1")!=null) {
					dietamount = form1.getDietBillAmount();					
					billamount = form1.getBillAmount();
					totalbill1=(dietamount*1)+(billamount*1);
					totalBillAmount = Math.round(totalbill1);
				} %>
				<td align=center>Discount on Total Bill Amount</td>
				<td align=center><input type="text" id="amount" name="amount" type="text" size="10" readOnly value="<%=totalBillAmount%>" class="input_field_medium " /></td>	 
				<td align=center><input  type="text" id="discAmt" name="discAmt" type="text" size="10" onblur="GetPercentage1()" class="input_field_medium validate[required,custom[amount],max[<%=totalBillAmount%>]]"/></td>
				<td align=center><input  type="text" id="pdisc" name="pdisc" type="text" size="10" onblur="GetOfferAmount1()"  class="input_field_medium validate[required,max[100]]"/>
				<input type="hidden" name="generatedBy" id="generatedBy" value="user1"/></td>
				</tr> 
			</table>
			<table  width="100%" name="discOnService" id="discOnService" border="0" align="center" style="display:none;">				
				<tr class="hder">
					<td width="5%"><strong>S.No</strong></td>
					<td width="15%"><strong>Service Group Name</strong></td>
					<td width="25%"><strong>Service Name</strong></td>
					<td width="25%"><strong>Order Quantity</strong></td>
					<td width="25%"><strong>Confirm Quantity</strong></td>
					<td width="8%"><strong>Service Amount</strong></td>
					<td width="8%"><strong>Prev Amount</strong></td>
					<td width="10%"><strong>Disc Amt</strong></td>
					<td width="10%"><strong>Disc%</strong><input type="checkbox" id="discountCopy" name="discountCopy" onclick="copyDiscount();"/></td>
					<td width="27%"><strong>Remarks</strong><input type="checkbox" id="remarkCopy" name="remarkCopy" onclick="copyRemarks();"/></td>
				</tr>
				
				<%
				ArrayList serviceList	=	new ArrayList();
				if(request.getAttribute("list")!=null){
					int i=0;
					serviceList				=	(ArrayList)request.getAttribute("list");
					Iterator serviceIt		=	serviceList.iterator();
					while(serviceIt.hasNext()){
						i++;
						form1	=	(DiscountServiceDetailsTbl)serviceIt.next();%>
				<tr>
					<td align=center><%=i%></td>
					<% String servicegroup="";
						if(form1.getMasterMaterialGroupSpTbl()!=null){
							servicegroup=form1.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
					}%>
					<td align=center><%=servicegroup%></td>		
					<td align=center><%=form1.getMsMatServiceHeaderSpTbl().getMaterialDesc()%></td>
					<td align=center><%=form1.getQuantity()%></td>
					<td align=center><%=form1.getConfirmQuantity()%></td>
					<td align=center><input type="text" id="amount<%=i%>" name="amount<%=i%>" type="text" size="8" readOnly value="<%=form1.getServicePrice()%>"/></td>
					<td align=center><input type="text" id="prevamount<%=i%>" name="prevamount<%=i%>" type="text" size="8" readOnly value="<%=form1.getPrevDiscAmount()%>"/></td>
					<td align=center><input type="text" id="discAmt<%=i%>" name="discAmt<%=i%>" type="text" size="5" onblur="GetPercentage(<%=i%>)" class="input_field_medium validate[custom[amount],max[<%=form1.getServicePrice()%>]]"/></td>	
					<td align=center><input type="text" id="pdisc<%=i%>" name="pdisc<%=i%>" type="text" size="5" onblur="GetOfferAmount(<%=i%>)"  class="input_field_medium validate[max[100]]"/></td>
					<td align=center><textarea name="remarks<%=i%>" id="remarks<%=i%>" cols="27" rows="2" value=""  class="input_field_medium validate[max[256]]"></textarea></td>				
					<input type="hidden" id="materialServiceSpId<%=i%>" name="materialServiceSpId<%=i%>"size="10" value="<%=form1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>"/>
					<input type="hidden" id="materialGroupSpId<%=i%>" name="materialGroupSpId<%=i%>"size="10" value="<%=form1.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>"/>
					<input type="hidden" id="episodeServiecId<%=i%>" name="episodeServiecId<%=i%>" size="10" value="<%=form1.getEpisodeServiceRenderedTbl().getServiceRenderedId()%>"/>
					<input type="hidden" id="servicePrice<%=i%>" name="servicePrice<%=i%>" size="10" value="<%=form1.getEpisodeServiceRenderedTbl().getServicePrice()%>"/>
					<input type="hidden" id="quantity<%=i%>" name="quantity<%=i%>" size="10" value="<%=form1.getEpisodeServiceRenderedTbl().getQuantity()%>"/>
				</tr>	
				<%	}
				}
				%>
				<input type="hidden" id="serviceLength" name="serviceLength" value="<%=serviceList.size()%>"/>
				<input type="hidden" id="payDivPatientId" name="payDivPatientId" value=""/>
				<input type="hidden" id="payDivEpisodeId" name="payDivEpisodeId" value=""/>
			</table>
			
			<table width="100%" name="billHeadWise" id="billHeadWise" border="0" align="center" style="display:none;">
				<tr class="hder">
					<td width="5%"><strong>S.No</strong></td>
					<td width="25%"><strong>Service Name</strong></td>
					<td width="8%"><strong>Service Amount</strong></td>
					<td width="10%"><strong>Disc Amt</strong></td>
					<td width="10%"><strong>Disc%</strong><input type="checkbox" id="discountCopy" name="discountCopy" onclick="copyDiscount();"/></td>
					<td width="27%"><strong>Remarks</strong><input type="checkbox" id="remarkCopy" name="remarkCopy" onclick="copyRemarks();"/></td>
				</tr>
				
				<% 
					Hashtable<String, ArrayList<String>> ht  = new  Hashtable<String,ArrayList<String>>();
					if(request.getAttribute("ht")!= null && !request.getAttribute("ht").equals("")){
						ht = (Hashtable<String, ArrayList<String>>)request.getAttribute("ht");
					}
					ArrayList billHeadList 	=  	new ArrayList();
					String billHead			=	"";
					String serAlias			= 	"";
					String matSerSpId 		= 	"";
					String serviceId		= 	"";
					String matGroupSpId 	= 	"";
					int serLength 			= 	0;
					Double price			= 	0.00;
					int    a				=	0;
					int    b				=	0;
					Iterator en				=	ht.keySet().iterator();
					while(en.hasNext()){
						billHead = en.next().toString();
						ArrayList<String> alist = ht.get(billHead);
						serLength =  serLength + alist.size(); %>
						
						<% Double billHeadPrice	= 	0.00; %>
						<% for(int i=0;i<alist.size();i++){
							a++;
							String strToken	= alist.get(i);
							String args[] 	= strToken.split("&&");
							
							serviceId 		= args[0].toString(); 
							matSerSpId 		= args[1].toString();
							matGroupSpId 	= args[2].toString();
							serAlias 		= args[3].toString();
							billHead 		= args[4].toString();
							price 			= Double.parseDouble(args[5].toString());
							billHeadPrice 	= billHeadPrice + price;
							if(!billHeadList.contains(billHead)){ %>
							<tr>
								<td align="center"> </td>
								<td align=center><b><%=billHead%></b></td>	
								<td align=center><input type="text" id="totBillHeadAmt<%=(b+1)%>" name="totBillHeadAmt<%=(b+1)%>" type="text" size="8" readOnly value=""/></td>
								<td align=center><input type="text" id="bhDiscAmt<%=(b+1)%>" name="bhDiscAmt<%=(b+1)%>" type="text" size="5" readOnly onchange="calDiscountPercentageForAmount(<%=matGroupSpId%>,<%=(b+1)%>)" value="" class="input_field_medium validate[custom[amount]]"/></td>	
								<td align=center><input type="text" id="discPer<%=(b+1)%>" name="discPer<%=(b+1)%>" type="text" size="5" onchange="calDiscountAmountForPercentage(<%=matGroupSpId%>,<%=(b+1)%>)" value="" class="input_field_medium"/></td>								
								<td align=center><textarea name="remarks<%=(b+1)%>" id="remarks<%=(b+1)%>" cols="27" rows="2" value="" class="input_field_medium validate[max[256]]"></textarea></td>				
								<input type="hidden" id="matGroupSpId<%=(b+1)%>" name="matGroupSpId<%=(b+1)%>" size="10" value="<%=matGroupSpId%>"/>
							</tr>
							<%	billHeadList.add(billHead);
							} %>
							
							<tr>
							<td align=center><%=a%></td>
							<td align=center><%=serAlias%></td>
							<td align=center><input type="text" id="billPrice<%=a%>" name="billPrice<%=a%>" type="text" size="8" readOnly value="<%=df.format(price)%>"/></td>
							<td align=center><input type="text" id="serDiscAmnt<%=a%>" name="serDiscAmnt<%=a%>" type="text" size="5" value="" onchange="calBillHeadDiscount(<%=matGroupSpId%>,<%=(b+1)%>,<%=a%>)" class="input_field_medium validate[custom[amount],max[<%=df.format(price)%>]]"/></td>	
							<td align=center><input type="text" id="serDisc<%=a%>" name="serDisc<%=a%>" type="text" size="5" readonly value="" class="input_field_medium validate[max[100]]"/></td>
							<td></td>
							<input type="hidden" id="matSerSpId<%=a%>" name="matSerSpId<%=a%>"size="10" value="<%=matSerSpId%>"/>
							<input type="hidden" id="matGroupSpId<%=a%>" name="matGroupSpId<%=a%>"size="10" value="<%=matGroupSpId%>"/>
							<input type="hidden" id="serviceId<%=a%>" name="serviceId<%=a%>" size="10" value="<%=serviceId%>"/>
							<input type="hidden" id="bIteration<%=a%>" name="bIteration<%=a%>" value="<%=(b+1)%>"/>
							<input type="hidden" id="aIteration" name="aIteration" value="<%=a%>"/>
							</tr>
						<% } %>
						<script>
						document.getElementById("totBillHeadAmt<%=(b+1)%>").value='<%=billHeadPrice%>';
						</script>
						<% b++;
					}
				%>
				<input type="hidden" id="serLength1" name="serLength1" value="<%=serLength%>"/>
				<input type="hidden" id="billHeadCount" name="billHeadCount" value="<%=b%>"/>
			</table>
			
			<table  width="100%" name="TBAAuth" id="TBAAuth" border="0" align="center" style="display:none;">
				<tr class=even>
					<td id="remarksTextHead" >Remarks<span class="mandatory">*</span></td>
					<td colspan="3" id="remarksText" ><textarea style="border: outset;overflow:auto;" class="input_field_medium validate[required]"  name="remarkss" id="remarkss"></textarea></td>
					<td align="right">Authorized By<span class="mandatory">*</span></td>
					<td><select name="authorizedby" id="authorizedby" class="input_field_mdropdown validate[required]">
						<option value="" >select</option>
						<option value="CEO" >CEO</option>
						<option value="MS" >MS</option>
						<option value="COO" >COO</option>
						<option value="GMBILLING" >GM Billing</option>
						<option value="GMFINANCE" >GM FINANCE</option>
						<option value="PET CT TARIFF DIFF">PET CT TARIFF DIFF</option>
						<option value="ROOM RENT DIFF">ROOM RENT DIFF</option>
						<option value="ROOM RENT DIFF">AS PER CREDIT MOU</option>										  										 
						</select>
					</td>
				</tr>
				<tr>
					<td class="tblFooters" align="right" colspan="7">
						<input type="button" id="discountAuthenticate" name="discountAuthenticate" value="Authenticate"/>
						<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('rtsaveDiscount'); return checkValidation()">
						<input type="submit" id="reset" name="reset" value="Reset" onclick="set('reset');return removeValidation();" />
					</td>
				</tr>
			</table>
		</table>
		
	
		<table width="100%" border="0" id="postBillbannerTbl" style="display:none;">
			<tr>
				<td colspan="2">
					<table width="100%">
					<tbody>							 
						<tr>
							<td width="15%" align="right">Patient ID<span class="mandatory">*</span></td>	
							<td width="30%">									
							<input type="text" class="input_field_medium validate[required]" id="patientId2" size="15" name="patientId2" maxlength="14" value="<%=patientId2%>" /> 
							<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>	
							<span class="tblFooters">
							</td>
							<td>
							<input name="fetch" type="submit" value="Search" id="fetch" onclick="set('postBillSearch');mandatorycheck();"/>	
							</span>								
							</td>
						</tr>
						<tr>
							<td width="14%" align="right">Visit ID</td>
							<td width="12%"><input type="text" class="input_field_medium" id="episodeId2" readonly="readonly" size="10" name="episodeId2" value="<%=episodeId2%>"/>
							</td>
							<td align="right" width="17%">Bill No</td>
							<td width="12%"><input type="text" class="input_field_medium" id="billNo" readonly="readonly" size="10" name="billNo" value="<%=billNo2%>"/>
						</tr>
						<tr>
							<td align="right" width="12%">Patient Name </td>
							<td width="30%">        
								<input type="text" class="input_field_medium" id="patientName2" readonly="readonly" size="25" name="patientName2" value="<%=patientName2%>"/>          
							</td>
							
							<td align="right" width="9%">Gender</td>					  
							<td width="20%"><input type="text" class="input_field_medium" id="gender" readonly="readonly" size="11" name="gender" value="<%=gender2%>"/></td>
						</tr>
						<tr>
							<td align="right" width="12%">Total Bill Amount</td>
							<td width="30%">        
							<input type="text" class="input_field_medium" id="totalBillAmount2" readonly="readonly" size="25" name="totalBillAmount2" value="<%=totalBillAmount2%>"/>          
							</td>
							<td align="right" width="12%">Patient Paid Amount </td>
							<td width="30%">        
							<input type="text" class="input_field_medium" id="patPaidAmount" readonly="readonly" size="25" name="patPaidAmount" value="<%=amountReceived2%>"/>          
							</td>
							<td align="right" width="12%">Post Bill Discount</td>
							<td width="30%">        
							<input type="text" class="input_field_medium" id="postBillDiscount" size="25" name="postBillDiscount" value="0.00"/>          
							</td>
						</tr>
					</tbody>
					</table> 
				</td>
			</tr>
			
			<tr>
				<td>
					<table width="100%" align="center">
						<tbody>
						</br></br></br></br>
							<tr align="center">
							<td class="tblFooters" id="postBillFooter" align="center" colspan=7>
								<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('savePostBillDiscount')">
								<input type="submit" id="reset" name="reset" value="Reset" onclick="set('reset');return removeValidation();"/>
							</td>
							</tr>
						</tbody>
					</table>
				</td>
			</tr>
		</table>
				<table width="100%" >	
					<tr>
						<td class="tblFooters" align="right" colspan="7"> 
							<input type="hidden" id="dispatch" name="dispatch">
							<input type="hidden" id="transactionId" name="transactionId" value="1029"/>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							<input type="hidden" id="authenticatedBy" name="authenticatedBy" value=""/>	
						</td>
					</tr>
				</table>	
				</td></tr></table>
			</form>
			<div id="patientCategory-content"></div>
		</div>
	</div>