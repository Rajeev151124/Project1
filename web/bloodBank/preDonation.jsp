<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.DonorRegTbl"%>
<%@ page import="com.cgsl.neura.bean.PreDonorDetailsTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="preBean" class="com.cgsl.neura.bean.PreDonorDetailsTbl" scope="page" />
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");	%>
	<head>
		<style>
			#linkColor{
				color:#6A5ACD;
			}.pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			$(function() {
				var date = new Date();
				var currentMonth = date.getMonth();
				var currentDate = date.getDate();
				var currentYear = date.getFullYear();
			   $('#dateOfBirth').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0",
					onClose: function(dateText, inst) {
						$(this).focus();
					}
			   });
			   // $('#dateOfBirth').datepicker().change(function(){console.log('Kiran');});
			    $('#expiryDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'mm/yy',
					changeMonth: true,
					changeYear: true
				});
			});
			
			function setGender(value){
				var genderList = document.getElementById("gender");
				var genderValue = document.getElementById("gender").value;
				if(genderValue!="Intermediate"){
					var title;
					if(value==1001 || value==1007)
						title =1001;
					else if(value=="" || value==1005)
						title ="";
					else if(value==1002 || value==1004 || value==1003 || value==1008)
						title =1002;
					else
						title="";
					for(var i=0;i<genderList.options.length;i++){
						//console.log(genderList.options[i].value+'----'+title);
						if(genderList.options[i].value==title){
							genderList.options[i].checked = true;
						}
					}
				}
			}
			
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value=target;
			}
			
			function maritalStatusFun(value) {
				if(value == "Single" || value == "") {
					document.saveForm.spouseName.disabled				=	true;
					document.getElementById("spouseName").disabled		=	true;
				} else {
					document.getElementById("spouseName").disabled		=	false;
				}
			}
			
			function setTitle(value){
				var titleList = document.getElementById("title");
				var titleValue = document.getElementById("title").value;
				if(titleValue!=1005 && titleValue!=1009 && titleValue!=1010 && titleValue!=1011 && titleValue!=1012 && titleValue!=1013 && titleValue!=1014 && titleValue!=1015 ){
					var title;
					if(value==1001)
						title =1001;
					else if(value=="")
						title ="";
					else
						title =1004;  
					for(var i=0;i<titleList.options.length;i++){
						if(titleList.options[i].value==title){
							titleList.options[i].checked = true;
						}
					}
				}
			}
			
			function changeValue(value){
				if(value == 1001){
					document.getElementById('interPatientType').value=1;
					$("select[name='interPatientType'] option[value='1']").attr("disabled", false);
				}else{
					document.getElementById('interPatientType').value='';
					$("select[name='interPatientType'] option[value='1']").attr("disabled", "disabled");
				}
			}
			
			$(function() {
				$('#dateOfBirth').bind('input', function(){
				//$('#dateOfBirth').change(function(){
					var dobVal=$('#dateOfBirth').val();
					
					if(dobVal.length==2){
						dobVal=dobVal+"/";
						$('#dateOfBirth').val(dobVal);
					}
					if(dobVal.length==5){
						dobVal=dobVal+"/";
						$('#dateOfBirth').val(dobVal);
					}
				});
			});
			
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchPatientStatusOpen",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600,
						"max-height":'200px',
						"overflow-y": 'auto',
						"overflow-x": 'hidden'
					});					
					},
				select: function( event, ui ) {
					$( "#patientId" ).val( ui.item.id );
					document.getElementById("patientId").readOnly=true;
					$( "#patientname" ).val( ui.item.name );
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
				 .append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
				.appendTo( ul );
			};	
			
		});
			function resetServiceValue(){
			document.getElementById("patientId").value='';
			document.getElementById("patientId").readOnly=false;
		}
			function getDonorView(){
				var donorType      = document.getElementById("donorType").value;
				var typeOFDonation = document.getElementById("typeOfBloodCollect").value;
				if(typeOFDonation!=""){
					if(donorType==""){
					 jQuery.blockUI( { 
							theme:     true, 
							message:  'Please Select Donor Type First', 
							timeout:   2000 
						});
						return false;
					}
					if(typeOFDonation!="" && donorType!=""){
					   if((donorType=="voluntary" || donorType=="replacement" ) && typeOFDonation=="wholeblood"){
							$('.amd span').remove();
							$('#plateletCount').removeClass("validate[required,custom[onlyNumbers]]");
							document.getElementById("fourityQuesIDHdr").style.display	=	"table-row";
							document.getElementById("fourityQuesID").style.display		=	"table-row";
							if(donorType=="replacement"){
								document.getElementById("patientIdHide").style.display	=	"table-row";
							}else{
								document.getElementById("patientIdHide").style.display	=	"none";
							}
					   }else if(donorType=="replacement" && typeOFDonation!="wholeblood"){
							$('.amd span').remove();
							$('.amd').append("<span class='mandatory'>*</span>");
							$('#plateletCount').addClass("validate[required,custom[onlyNumbers]]");
							document.getElementById("fourityQuesIDHdr").style.display	=	"none";
							document.getElementById("fourityQuesID").style.display		=	"none";
							document.getElementById("patientIdHide").style.display	=	"table-row";
					   }else{
						    $('.amd span').remove();
						    $('.amd').append("<span class='mandatory'>*</span>");
							$('#plateletCount').addClass("validate[required,custom[onlyNumbers]]");
							document.getElementById("fourityQuesIDHdr").style.display	=	"none";
							document.getElementById("fourityQuesID").style.display		=	"none";
							document.getElementById("patientIdHide").style.display	=	"none";
					   }
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							message:  'Please Select Type Of Donation', 
							timeout:   2000 
						});
						return false;
					}
				}
			}
			
			function getRejectionValidate(val){
				if(val=="yes"){ 
					document.getElementById("rejectionID").style.display	=	"none";
					document.getElementById("reasonForRejection").value="";
				}else{
					document.getElementById("rejectionID").style.display	=	"table-row";
				}
			}
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Pre Donation ', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>	
				loadValues();
			});	 			
			
			function loadValues(){
			<% 	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				String currentDate					=	sdf.format(resultdate);		
				if(request.getAttribute("preDonationId")!=null){
					String preDonorId=(String)request.getAttribute("preDonationId");%>
						document.getElementById("printPreDonorId").value='<%=preDonorId%>';
						preDonationBarCode('<%=preDonorId%>');
			<%	}
				if(request.getAttribute("donorBean")!=null && !request.getAttribute("donorBean").equals("")){
					DonorRegTbl form =(DonorRegTbl)request.getAttribute("donorBean");
					String fName=	"";	
					String lName=	"";	%>	
					document.getElementById("donorId").value='<%=form.getDonorId()%>';
			<%		if(form.getFirstName()!=null){ 
						fName =form.getFirstName().toUpperCase();
					}if(form.getLastName()!=null){ 
						lName =form.getLastName().toUpperCase();
					}%>
					document.getElementById("donorName").value		=	'<%=fName+"  "+lName%>';
			<% 		if(form.getDob()!=null){
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
						document.getElementById("age").value		=	'<%=util.convertDatetoAge(sdfDate2.format(form.getDob()))%>';
			<%		}if(form.getMasterGenderTbl()!=null && form.getMasterGenderTbl().getGenderDesc().equals("Female")){ %>
						document.getElementById("womenID").style.display		=	"table-row";
						document.getElementById("womenID1").style.display		=	"table-row";
						document.getElementById("womenID2").style.display		=	"table-row";
						document.getElementById("womenID3").style.display		=	"table-row";
						document.getElementById("womenID4").style.display		=	"table-row";
						document.getElementById("womenID5").style.display		=	"table-row";
			<%		}
				}if(request.getAttribute("preBean")!=null && !request.getAttribute("preBean").equals("")){
					preBean =(PreDonorDetailsTbl)request.getAttribute("preBean"); 
					if(preBean.getDonorRegTbl().getMasterGenderTbl()!=null&&preBean.getDonorRegTbl().getMasterGenderTbl().getGenderDesc().equals("Female")){%>
						document.getElementById("womenID").style.display		=	"table-row";
						document.getElementById("womenID1").style.display		=	"table-row";
						document.getElementById("womenID2").style.display		=	"table-row";
						document.getElementById("womenID3").style.display		=	"table-row";
						document.getElementById("womenID4").style.display		=	"table-row";
						document.getElementById("womenID5").style.display		=	"table-row";
					<%}%>
					document.getElementById("preDonorId").value='<%=preBean.getPreDonorId()%>';
					document.getElementById("genDate").value		=	'<%=upSdf.format(preBean.getGeneratedDate())%>';
					document.getElementById("genTime").value		=	'<%=sdf.format(preBean.getGeneratedTime())%>';
			<%		if(preBean.getGeneratedBy()!=null && !preBean.getGeneratedBy().equals("")){ %>
						document.getElementById("genBy").value=	'<%=preBean.getGeneratedBy()%>';
			<%		}else{ %>
						document.getElementById("genBy").value='';
			<%		}
					String fName1=	"";	
					String lName1=	"";	%>	
					document.getElementById("donorId").value='<%=preBean.getDonorRegTbl().getDonorId()%>';
			<%		if(preBean.getDonorRegTbl().getFirstName()!=null){ 
						fName1 =preBean.getDonorRegTbl().getFirstName().toUpperCase();
					}if(preBean.getDonorRegTbl().getLastName()!=null){ 
						lName1 =preBean.getDonorRegTbl().getLastName().toUpperCase();
					}if(preBean.getPatientDetailsTbl() != null) { %>
						document.getElementById("patientId").value		=	'<%=preBean.getPatientDetailsTbl().getPatientId()%>';
			<%			String fullName	=	"";
						fullName = util.getPatientFullName(preBean.getPatientDetailsTbl());	%>
						document.getElementById("patientname").value	=	'<%=fullName%>';
			<%		} %>
					document.getElementById("donorName").value		=	'<%=fName1+"  "+lName1%>';
			<% 		if(preBean.getDonorRegTbl().getDob()!=null){
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
						document.getElementById("age").value		=	'<%=util.convertDatetoAge(sdfDate2.format(preBean.getDonorRegTbl().getDob()))%>';
			<%		}if(preBean.getDonorType()!=null){%>
						$("#donorType option[value='<%=preBean.getDonorType()%>']").attr("selected",true);
						$("#donorType option[value!='<%=preBean.getDonorType()%>']").attr("disabled","disabled");
						document.getElementById("donorType").value='<%=preBean.getDonorType()%>';
			<%		}if(preBean.getTypeOfBloodCollect()!=null){ %>
						$("#typeOfBloodCollect option[value='<%=preBean.getTypeOfBloodCollect()%>']").attr("selected",true);
						$("#typeOfBloodCollect option[value!='<%=preBean.getTypeOfBloodCollect()%>']").attr("disabled","disabled");
						getDonorView();
			<%		}
					if(preBean.getIsWellToday1()!=null && preBean.getIsWellToday1().equals("1")){%>
						document.getElementById("isWellToday11").click();
			<%		}else{%>
						document.getElementById("isWellToday12").click();
			<%		}if(preBean.getIsSomethingEat2()!=null && preBean.getIsSomethingEat2().equals("1")){%>
						document.getElementById("isSomethingEat21").click();
			<%		}else{%>
						document.getElementById("isSomethingEat22").click();
			<%		}if(preBean.getIsSleepWell3()!=null && preBean.getIsSleepWell3().equals("1")){%>
						document.getElementById("isSleepWell31").click();
			<%		}else{%>
						document.getElementById("isSleepWell32").click();
			<%		}if(preBean.getIsAnyReasonEffctd4()!=null && preBean.getIsAnyReasonEffctd4().equals("1")){%>
						document.getElementById("isAnyReasonEffctd41").click();
			<%		}else{%>
						document.getElementById("isAnyReasonEffctd42").click();
			<%		}if(preBean.getUnExpWghtLoss5()!=null && preBean.getUnExpWghtLoss5().equals("1")){%>
						document.getElementById("unExpWghtLoss51").click();
			<%		}else{%>
						document.getElementById("unExpWghtLoss52").click();
			<%		}if(preBean.getSwollenGlnds5()!=null && preBean.getSwollenGlnds5().equals("1")){%>
						document.getElementById("swollenGlnds51").click();
			<%		}else{%>
						document.getElementById("swollenGlnds52").click();
			<%		}if(preBean.getRepDiarrhoa5()!=null && preBean.getRepDiarrhoa5().equals("1")){%>
						document.getElementById("repDiarrhoa51").click();
			<%		}else{%>
						document.getElementById("repDiarrhoa52").click();
			<%		}if(preBean.getContLowFever5()!=null && preBean.getContLowFever5().equals("1")){%>
						document.getElementById("contLowFever51").click();
			<%		}else{%>
						document.getElementById("contLowFever52").click();
			<%		}if(preBean.getNone5()!=null && preBean.getNone5().equals("1")){%>
						document.getElementById("none51").click();
			<%		}else{%>
						document.getElementById("none52").click();
			<%		}if(preBean.getHeart7()!=null && preBean.getHeart7().equals("1")){%>
						document.getElementById("heart71").click();
			<%		}else{%>
						document.getElementById("heart72").click();
			<%		}if(preBean.getLung7()!=null && preBean.getLung7().equals("1")){%>
						document.getElementById("lung71").click();
			<%		}else{%>
						document.getElementById("lung72").click();
			<%		}if(preBean.getKidney7()!=null && preBean.getKidney7().equals("1")){%>
						document.getElementById("kidney71").click();
			<%		}else{%>
						document.getElementById("kidney72").click();
			<%		}if(preBean.getCancer7()!=null && preBean.getCancer7().equals("1")){%>
						document.getElementById("cancer71").click();
			<%		}else{%>
						document.getElementById("cancer72").click();
			<%		}if(preBean.getTyphoid7()!=null && preBean.getTyphoid7().equals("1")){%>
						document.getElementById("typhoid71").click();
			<%		}else{%>
						document.getElementById("typhoid72").click();
			<%		}if(preBean.getEpilepsy7()!=null && preBean.getEpilepsy7().equals("1")){%>
						document.getElementById("epilepsy71").click();
			<%		}else{%>
						document.getElementById("epilepsy72").click();
			<%		}if(preBean.getDiabates7()!=null && preBean.getDiabates7().equals("1")){%>
						document.getElementById("diabates71").click();
			<%		}else{%>
						document.getElementById("diabates72").click();
			<%		}if(preBean.getTuber7()!=null && preBean.getTuber7().equals("1")){%>
						document.getElementById("tuber71").click();
			<%		}else{%>
						document.getElementById("tuber72").click();
			<%		}if(preBean.getFaint7()!=null && preBean.getFaint7().equals("1")){%>
						document.getElementById("faint71").click();
			<%		}else{%>
						document.getElementById("faint72").click();
			<%		}if(preBean.getAbBleed7()!=null && preBean.getAbBleed7().equals("1")){%>
						document.getElementById("abBleed71").click();
			<%		}else{%>
						document.getElementById("abBleed72").click();
			<%		}if(preBean.getSexTrans7()!=null && preBean.getSexTrans7().equals("1")){%>
						document.getElementById("sexTrans71").click();
			<%		}else{%>
						document.getElementById("sexTrans72").click();
			<%		}if(preBean.getHepititis7()!=null && preBean.getHepititis7().equals("1")){%>
						document.getElementById("hepititis71").click();
			<%		}else{%>
						document.getElementById("hepititis72").click();
			<%		}if(preBean.getAllergic7()!=null && preBean.getAllergic7().equals("1")){%>
						document.getElementById("allergic71").click();
			<%		}else{%>
						document.getElementById("allergic72").click();
			<%		}if(preBean.getJuandice7()!=null && preBean.getJuandice7().equals("1")){%>
						document.getElementById("juandice71").click();
			<%		}else{%>
						document.getElementById("juandice72").click();
			<%		}if(preBean.getMalaria7()!=null && preBean.getMalaria7().equals("1")){%>
						document.getElementById("malaria71").click();
			<%		}else{%>
						document.getElementById("malaria72").click();
			<%		}if(preBean.getChronic7()!=null && preBean.getChronic7().equals("1")){%>
						document.getElementById("chronic71").click();
			<%		}else{%>
						document.getElementById("chronic72").click();
			<%		}if(preBean.getPolycyt7()!=null && preBean.getPolycyt7().equals("1")){%>
						document.getElementById("polycyt71").click();
			<%		}else{%>
						document.getElementById("polycyt72").click();
			<%		}if(preBean.getAsthma7()!=null && preBean.getAsthma7().equals("1")){%>
						document.getElementById("asthma71").click();
			<%		}else{%>
						document.getElementById("asthma72").click();
			<%		}if(preBean.getLeprocy7()!=null && preBean.getLeprocy7().equals("1")){%>
						document.getElementById("leprocy71").click();
			<%		}else{%>
						document.getElementById("leprocy72").click();
			<%		}if(preBean.getSchizop7()!=null && preBean.getSchizop7().equals("1")){%>
						document.getElementById("schizop71").click();
			<%		}else{%>
						document.getElementById("schizop72").click();
			<%		}if(preBean.getEndocrine7()!=null && preBean.getEndocrine7().equals("1")){%>
						document.getElementById("endocrine71").click();
			<%		}else{%>
						document.getElementById("endocrine72").click();
			<%		}if(preBean.getG6pd7()!=null && preBean.getG6pd7().equals("1")){%>
						document.getElementById("g6pd71").click();
			<%		}else{%>
						document.getElementById("g6pd72").click();
			<%		}if(preBean.getAntibiotic8()!=null && preBean.getAntibiotic8().equals("1")){%>
						document.getElementById("antibiotic81").click();
			<%		}else{%>
						document.getElementById("antibiotic82").click();
			<%		}if(preBean.getAspirin8()!=null && preBean.getAspirin8().equals("1")){%>
						document.getElementById("aspirin81").click();
			<%		}else{%>
						document.getElementById("aspirin82").click();
			<%		}if(preBean.getAlcohol8()!=null && preBean.getAlcohol8().equals("1")){%>
						document.getElementById("alcohol81").click();
			<%		}else{%>
						document.getElementById("alcohol82").click();
			<%		}if(preBean.getSteriods8()!=null && preBean.getSteriods8().equals("1")){%>
						document.getElementById("steriods81").click();
			<%		}else{%>
						document.getElementById("steriods82").click();
			<%		}if(preBean.getDogBiteRabis()!=null && preBean.getDogBiteRabis().equals("1")){%>
						document.getElementById("dogBiteRabis1").click();
			<%		}else{%>
						document.getElementById("dogBiteRabis2").click();
			<%		}if(preBean.getSyphilis()!=null && preBean.getSyphilis().equals("1")){%>
						document.getElementById("syphilis1").click();
			<%		}else{%>
						document.getElementById("syphilis2").click();
			<%		}if(preBean.getImmensedVacinated9()!=null && preBean.getImmensedVacinated9().equals("1")){%>
						document.getElementById("immensedVacinated91").click();
			<%		}else{%>
						document.getElementById("immensedVacinated92").click();
			<%		}if(preBean.getMajor10()!=null && preBean.getMajor10().equals("1")){%>
						document.getElementById("major101").click();
			<%		}else{%>
						document.getElementById("major102").click();
			<%		}if(preBean.getMinor10()!=null && preBean.getMinor10().equals("1")){%>
						document.getElementById("minor101").click();
			<%		}else{%>
						document.getElementById("minor102").click();
			<%		}if(preBean.getBlood10()!=null && preBean.getBlood10().equals("1")){%>
						document.getElementById("blood101").click();
			<%		}else{%>
						document.getElementById("blood102").click();
			<%		}if(preBean.getPregnant11()!=null && preBean.getPregnant11().equals("1")){%>
						document.getElementById("pregnant111").click();
			<%		}else{%>
						document.getElementById("pregnant112").click();
			<%		}if(preBean.getAbortion11()!=null && preBean.getAbortion11().equals("1")){%>
						document.getElementById("abortion111").click();
			<%		}else{%>
						document.getElementById("abortion112").click();
			<%		}if(preBean.getMenstruation11()!=null && preBean.getMenstruation11().equals("1")){%>
						document.getElementById("menstruation111").click();
			<%		}else{%>
						document.getElementById("menstruation112").click();
			<%		}if(preBean.getChild11()!=null && preBean.getChild11().equals("1")){%>
						document.getElementById("child111").click();
			<%		}else{%>
						document.getElementById("child112").click();
			<%		}if(preBean.getDonAccptDonate()!=null && preBean.getDonAccptDonate().equals("1")){%>
						document.getElementById("donAccptDonate1").click();
						getRejectionValidate("yes");
			<%		}else{%>
						document.getElementById("donAccptDonate2").click();
						getRejectionValidate("no");
			<%		}if(preBean.getPreMedPulse()!=null){ %>
						document.getElementById("preMedPulse").value='<%=preBean.getPreMedPulse()%>';
			<%		}if(preBean.getPreMedHeight()!=null){ %>
						document.getElementById("preMedHeight").value='<%=preBean.getPreMedHeight()%>';
			<%		}if(preBean.getPreMedBp()!=null){ %>
						document.getElementById("preMedBp").value='<%=preBean.getPreMedBp()%>';
			<%		}if(preBean.getPreMedWeight()!=null){ %>
						document.getElementById("preMedWeight").value='<%=preBean.getPreMedWeight()%>';
						document.getElementById("officialUse").click();
			<%		}if(preBean.getPreMedHemoglobin()!=null){ %>
						document.getElementById("preMedHemoglobin").value='<%=preBean.getPreMedHemoglobin()%>';
			<%		}if(preBean.getPlateletCount()!=null){ %>
						document.getElementById("plateletCount").value='<%=preBean.getPlateletCount()%>';
			<%		}if(preBean.getHct()!=null){ %>
						document.getElementById("hct").value='<%=preBean.getHct()%>';
			<%		}if(preBean.getSerumProtein()!=null){ %>
						document.getElementById("serumProtein").value='<%=preBean.getSerumProtein()%>';
			<%		}if(preBean.getTemperature()!=null){ %>
						document.getElementById("temperature").value='<%=preBean.getTemperature()%>';
			<%		}if(preBean.getReasonForRejection()!=null){ %>
						document.getElementById("reasonForRejection").value='<%=preBean.getReasonForRejection()%>';
			<%		}if(preBean.getAbnormalTests12()!=null && preBean.getAbnormalTests12().equals("1")){%>
						document.getElementById("abnormalTests121").click();
			<%		}else{%>
						document.getElementById("abnormalTests122").click();
			<%		}if(preBean.getTatooing6()!=null && preBean.getTatooing6().equals("1")){%>
						document.getElementById("tatooing6").checked=true;
			<%		}else{%>
						document.getElementById("tatooing6").checked=false;
			<%		}if(preBean.getEarPiecing6()!=null && preBean.getEarPiecing6().equals("1")){%>
						document.getElementById("earPiecing6").checked=true;
			<%		}else{%>
						document.getElementById("earPiecing6").checked=false;
			<%		}if(preBean.getDentalExtraction6()!=null && preBean.getDentalExtraction6().equals("1")){%>
						document.getElementById("dentalExtraction6").checked=true;
			<%		}else{%>
						document.getElementById("dentalExtraction6").checked=false;
			<%		}if(preBean.getNone6()!=null && preBean.getNone6().equals("1")){%>
						document.getElementById("none6").checked=true;
			<%		}else{%>
						document.getElementById("none6").checked=false;
			<%		}
				}%>		
			}
			function preDonationBarCode(preDonorId) {
				var queryString 	= 	"";	
				//var pid				= 	document.getElementById("printPatientId").value;	 
				queryString 		= 	queryString +"preDonorId="+preDonorId;   
				MM_openBrWindow('preDonorBarCodePrint.jsp?'+queryString,'','width=750,height=900');	  
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			function getPremedicalExam(){
				var val = document.getElementById("officialUse").checked;
				if(val){
					document.getElementById("preMedicalID").style.display		=	"table-row";
				}else{
					document.getElementById("preMedicalID").style.display		=	"none";
				}
			
			}
			<% if(request.getAttribute("prDnId")!=null){
				String id1 = request.getAttribute("prDnId").toString(); %>
				printFile('<%=id1%>');
			<%}%>
			function printFile(prDnId){
				var wind = window.open("Prints/PatientBloodChallan"+prDnId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				// window.print("Prints/PatientReport"+patientId+".pdf");
				wind.window.focus();
			}
			function patDetailsClear(){
				document.getElementById("patientId").value="";
				document.getElementById("patientname").value="";
			}
			
			function checkQuote(event) {
				if (event.keyCode == 13) { 
					event.preventDefault(); 
					return false; 
				}
			}

			function Validate(event) {
                                var regex = new RegExp("[a-z A-Z 0-9-_+/%$.,()@#&=:;]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
			function Resetvalues(){
				location.reload();
			}
		</script>	
		<style>
		table#mainTable
		{
			border-collapse:separate;
			border-spacing:0 8px;
		}
		</style>		
	</head>
	<body>	
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Pre-Donation</h3>    
            </div>
            <form id="saveForm" name="saveForm" action="predonationaction.do" method="post" enctype="multipart/form-data" onkeydown="checkQuote(event)">
				<table width="100%" id="mainTable" cellspacing="0">
				    <tr width="100%" align="center">
						<td>
							<table width="100%">
								<tr>
									<td align="right">
									Donor Type<span class="mandatory">*</span>
									</td>
									<td>
										<select name="donorType" id="donorType" class="input_field_mdropdown validate[required]" onchange="getDonorView();">
											<option  value="">Select</option>
											<option  value="voluntary">Voluntary</option>
											<option  value="replacement">Replacement</option>
										<!--	<option  value="therapeuticPhlebotomy">Therapeutic Phlebotomy </option>-->
										</select>
									</td>
								</tr>
								<tr>
									<td align="right">
									Type Of Donation<span class="mandatory">*</span>
									</td>
									<td>
										<select name="typeOfBloodCollect" id="typeOfBloodCollect" class="input_field_mdropdown validate[required]" onchange="getDonorView();">
												<option  value="">Select</option>
												<option  value="wholeblood">Whole blood</option>
												<option  value="singledonorPlatelet ">Single donor platelet</option>
										</select>
									</td>
								</tr>
								<tr>
									<td align="right">
									Donor RegNo<span class="mandatory">*</span>
									</td>
									<td>
										<input type="text" id="donorId" name="donorId"  class="input_field_medium validate[required]" readonly />
									</td>
								</tr>
								<tr>
									<td align="right">
									Donor Name<span class="mandatory">*</span>
									</td>
									<td>
										<input type="text" id="donorName" name="donorName"  class="input_field_medium validate[required]" readonly />
									</td>
								</tr>
								<tr>
									<td align="right">
									Age<span class="mandatory">*</span>
									</td>
									<td>
										<input type="text" id="age" name="age"  class="input_field_medium validate[required]" readonly />
									</td>
								</tr>
								<tr id="patientIdHide" style="display:none">
									<td align="right">
									Patient Id<span class="mandatory">*</span>
									</td>
									<td>
										<input type="text" id="patientId" name="patientId"  class="input_field_medium validate[required]" /> <input type="button" id="patClear" name="patClear" value="Clear" onClick="patDetailsClear();"/>
									</td>
									<td>Patient Name
										<input type="text" id="patientname" name="patientname"  class="input_field_medium validate[required]" readonly />
									</td>
								</tr>
							</table>						
						</td>
						
					</tr>
					<tr width="100%" align="center" id="fourityQuesIDHdr" style="display:none">	
						<td>
							<fieldset>
								<legend>Donor Questionnaire</legend>
							</fieldset>
						</td>
					</tr>
					<tr id="fourityQuesID" width="100%" style="display:none">
						<td> 
							<table width="80%" >
								<tr width="100%">
									<td width="60%">Do you feel well today? </td>
									<td width="18%"><input type="radio" name="isWellToday1" id="isWellToday11" value="yes" checked="true" />YES</td>
									<td width="25%"><input type="radio" name="isWellToday1"  id="isWellToday12" value="no" />NO
									</td>
                                </tr>
                                <tr>
									<td> Do you have something to eat in the 4th hour?  </td>
									<td><input type="radio" name="isSomethingEat2" id="isSomethingEat21" value="yes" checked />YES </td>
									<td><input type="radio" name="isSomethingEat2"  id="isSomethingEat22" value="no" />NO
									</td>
                                </tr>
                                <tr>
									<td> Did you sleep well last night?  </td>
									<td><input type="radio" name="isSleepWell3" id="isSleepWell31" value="yes" checked />YES</td>
									<td><input type="radio" name="isSleepWell3"  id="isSleepWell32" value="no" />NO</td>
									
                                </tr>					
                                <tr>
									<td > Have you any reason to believe that you may be infected?<br> By either of Hepatits,Malaria,HIV/AIDS,and/or venereal diseases? </td>
									<td><input type="radio" name="isAnyReasonEffctd4" id="isAnyReasonEffctd41" value="yes" checked />YES </td>
									<td><input type="radio" name="isAnyReasonEffctd4"  id="isAnyReasonEffctd42" value="no" />NO</td>
									
                                </tr>					
                                <tr>
									<td>In the last 6 months do you have any history of the following <br>
								    </td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">a) Unexpected weigth loss </span> </td>
									<td><input type="radio" name="unExpWghtLoss5" id="unExpWghtLoss51" value="yes"  />YES </td>
									<td><input type="radio" name="unExpWghtLoss5"  id="unExpWghtLoss52" value="no"checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;"> b) Swollen glands </span></td>
									<td><input type="radio" name="swollenGlnds5" id="swollenGlnds51" value="yes"  />YES</td>
									<td><input type="radio" name="swollenGlnds5"  id="swollenGlnds52" value="no" checked/>NO</td>
								</tr>
								<tr>
								    <td > <span style="margin-left: 30px;">c) Repeated Diarrhoea </span></td>
									<td><input type="radio" name="repDiarrhoa5" id="repDiarrhoa51" value="yes"  />YES</td>
									<td><input type="radio" name="repDiarrhoa5"  id="repDiarrhoa52" value="no" checked />NO</td>
								</tr> 
								<tr>
								    <td> <span style="margin-left: 30px;">d) Continuous low grade fever</span></td>
									<td><input type="radio" name="contLowFever5" id="contLowFever51" value="yes"  />YES</td>
									<td><input type="radio" name="contLowFever5"  id="contLowFever52" value="no" checked />NO</td>
								</tr> 
								<tr>
								    <td > <span style="margin-left: 30px;">e) None of these</span></td>
									<td><input type="radio" name="none5" id="none51" value="yes"  />YES</td>
									<td><input type="radio" name="none5"  id="none52" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> In the last 6 months have you had any ? </td>
									
								</tr>
                               	<tr>
									<td> &nbsp; </td>
									<td><input type="checkbox" name="tatooing6" id="tatooing6" value="Tatooing" >Tatooing</td>
									<td><input type="checkbox" name="earPiecing6" id="earPiecing6" value="EarPiercing">Ear Piercing</td>
								</tr>
								<tr>
									<td>&nbsp;</td>
									<td><input type="checkbox" name="dentalExtraction6" id="dentalExtraction6" value="DentalExtraction">Dental Extraction</td>
									<td><input type="checkbox" name="none6" id="none6" value="Noneofthese">None of these</td>
								</tr>
								<tr>
								    <td>Do you suffer from or have any of the following diseases?</td>
								</tr>
								<tr>
									<td > <span style="margin-left: 30px;"> Heart Disease </span></td>									
									<td><input type="radio" name="heart7" id="heart71" value="yes"  />YES</td>
									<td><input type="radio" name="heart7"  id="heart72" value="no" checked/>NO</td>
									
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;"> Lung Disease</span></td>									
									<td><input type="radio" name="lung7" id="lung71" value="yes"  />YES</td>									
									<td><input type="radio" name="lung7"  id="lung72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td > <span style="margin-left: 30px;">  Kidney Disease</span></td>									
									<td><input type="radio" name="kidney7" id="kidney71" value="yes"  />YES</td>									
									<td><input type="radio" name="kidney7"  id="kidney72" value="no" checked />NO</td>		
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Cancer/Malignant Disease</span></td>									
									<td><input type="radio" name="cancer7" id="cancer71" value="yes" />YES</td>									
									<td><input type="radio" name="cancer7"  id="cancer72" value="no" checked/>NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Typhoid(last 1 yr)</span></td>									
									<td><input type="radio" name="typhoid7" id="typhoid71" value="yes" />YES</td>									
									<td><input type="radio" name="typhoid7"  id="typhoid72" value="no" checked />NO</td>									
									
							    </tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Epilepsy</span></td>									
									<td><input type="radio" name="epilepsy7" id="epilepsy71" value="yes" />YES</td>									
									<td><input type="radio" name="epilepsy7"  id="epilepsy72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Diabetes</span></td>									
									<td><input type="radio" name="diabates7" id="diabates71" value="yes" />YES</td>									
									<td><input type="radio" name="diabates7"  id="diabates72" value="no" checked />NO</td>
							    </tr>
							    <tr>
								    <td> <span style="margin-left: 30px;">  Tuberculosis</span></td>									
									<td><input type="radio" name="tuber7" id="tuber71" value="yes"  />YES</td>									
									<td><input type="radio" name="tuber7"  id="tuber72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Faitnting Spells</span></td>									
									<td><input type="radio" name="faint7" id="faint71" value="yes"  />YES</td>									
									<td><input type="radio" name="faint7"  id="faint72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Abnormal Bleeding tendency</span></td>									
									<td><input type="radio" name="abBleed7" id="abBleed71" value="yes"  />YES</td>									
									<td><input type="radio" name="abBleed7"  id="abBleed72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Sex Tran. Dis.</span></td>									
									<td><input type="radio" name="sexTrans7" id="sexTrans71" value="yes" />YES</td>									
									<td><input type="radio" name="sexTrans7"  id="sexTrans72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Hepatitis B/C </span></td>									
									<td><input type="radio" name="hepititis7" id="hepititis71" value="yes"  />YES</td>									
									<td><input type="radio" name="hepititis7"  id="hepititis72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Allergic Disease</span></td>									
									<td><input type="radio" name="allergic7" id="allergic71" value="yes"  />YES</td>									
									<td><input type="radio" name="allergic7"  id="allergic72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Jaundice</span></td>									
									<td><input type="radio" name="juandice7" id="juandice71" value="yes"  />YES</td>									
									<td><input type="radio" name="juandice7"  id="juandice72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Malaria</span></td>									
									<td><input type="radio" name="malaria7" id="malaria71" value="yes" />YES</td>									
									<td><input type="radio" name="malaria7"  id="malaria72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Chronic Liver Disease</span></td>									
									<td><input type="radio" name="chronic7" id="chronic71" value="yes" />YES</td>									
									<td><input type="radio" name="chronic7"  id="chronic72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Polycythemia Vera</span></td>									
									<td><input type="radio" name="polycyt7" id="polycyt71" value="yes" />YES</td>									
									<td><input type="radio" name="polycyt7"  id="polycyt72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Asthma</span></td>									
									<td><input type="radio" name="asthma7" id="asthma71" value="yes" />YES</td>									
									<td><input type="radio" name="asthma7"  id="asthma72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Leprosy</span></td>									
									<td><input type="radio" name="leprocy7" id="leprocy71" value="yes" />YES</td>									
									<td><input type="radio" name="leprocy7"  id="leprocy72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Schizophrenia</span></td>									
									<td><input type="radio" name="schizop7" id="schizop71" value="yes" />YES</td>									
									<td><input type="radio" name="schizop7"  id="schizop72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Endocrine Disorders</span></td>									
									<td><input type="radio" name="endocrine7" id="endocrine71" value="yes" />YES</td>									
									<td><input type="radio" name="endocrine7"  id="endocrine72" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  G6PD Deficiency</span></td>									
									<td><input type="radio" name="g6pd7" id="g6pd71" value="yes" />YES</td>									
									<td><input type="radio" name="g6pd7"  id="g6pd72" value="no" checked />NO</td>
								</tr>
								<tr>
									 <td> Are you taking or have taken any of these in the past 72 hours?
									 </td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Antibiotics</span></td>									
									<td><input type="radio" name="antibiotic8" id="antibiotic81" value="yes"  />YES</td>									
									<td><input type="radio" name="antibiotic8"  id="antibiotic82" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Aspirin</span></td>									
									<td><input type="radio" name="aspirin8" id="aspirin81" value="yes"  />YES</td>									
									<td><input type="radio" name="aspirin8"  id="aspirin82" value="no" checked />NO</td>
								</tr>
								<tr>
									<td><span style="margin-left: 30px;"> Alcohol</span></td>									
									<td><input type="radio" name="alcohol8" id="alcohol81"  value="yes"  />YES</td>									
									<td><input type="radio" name="alcohol8"  id="alcohol82" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Steroids</span></td>									
									<td><input type="radio" name="steriods8" id="steriods81" value="yes"  />YES</td>									
									<td><input type="radio" name="steriods8"  id="steriods82" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Rabies Vaccination</span></td>									
									<td><input type="radio" name="dogBiteRabis" id="dogBiteRabis1" value="yes"  />YES</td>									
									<td><input type="radio" name="dogBiteRabis"  id="dogBiteRabis2" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Syphilis</span></td>									
									<td><input type="radio" name="syphilis" id="syphilis1" value="yes"  />YES</td>									
									<td><input type="radio" name="syphilis"  id="syphilis2" value="no" checked />NO</td>
								</tr>
								<tr>
									<td> Have you been immunised or vaccinated in the last 1 year? If yes,what?</td>									
									<td><input type="radio" name="immensedVacinated9" id="immensedVacinated91" value="yes"  />YES</td>									
									<td><input type="radio" name="immensedVacinated9"  id="immensedVacinated92" value="no" checked />NO</td>
								</tr>	
								<tr>
									 <td> Is there any history of surgery or blood transfusion in the past 6 months?</td>
								</tr>
								<tr>
									<td> <span style="margin-left: 30px;">  Major</span></td>									
									<td><input type="radio" name="major10" id="major101"  value="yes"  />YES</td>									
									<td><input type="radio" name="major10"  id="major102" value="no" checked />NO</td>
								</tr>
								<tr>
									<td><span style="margin-left: 30px;"> Minor</span></td>									
									<td><input type="radio" name="minor10" id="minor101" value="yes"  />YES</td>									
									<td><input type="radio" name="minor10"  id="minor102" value="no" checked />NO</td>
								</tr>
								<tr>
									<td><span style="margin-left: 30px;">  Blood Transfusion</span></td>									
									<td><input type="radio" name="blood10" id="blood101" value="yes"  />YES</td>									
									<td><input type="radio" name="blood10"  id="blood102" value="no" checked />NO</td>
								</tr>
								<tr id="womenID" style="display:none">
									 <td> For Women Donors? </td>
								</tr>
								<tr id="womenID1" style="display:none">
									<td><span style="margin-left: 30px;">  a) Are you pregnant?</span></td>									
									<td><input type="radio" name="pregnant11" id="pregnant111" value="yes"  />YES</td>									
									<td><input type="radio" name="pregnant11"  id="pregnant112" value="no" checked />NO</td>
								</tr>
								<tr id="womenID2" style="display:none">
									<td><span style="margin-left: 30px;"> b) Have you had any abortion in the last 3 months?</span></td>									
									<td><input type="radio" name="abortion11" id="abortion111" value="yes"  />YES</td>									
									<td><input type="radio" name="abortion11"  id="abortion112" value="no" checked />NO </td>
								</tr>
								<tr id="womenID3" style="display:none">
									<td><span style="margin-left: 30px;"> c) Do you have a child less than 1 year old?</span></td>									
									<td><input type="radio" name="child11" id="child111" value="yes"  />YES</td>									
									<td><input type="radio" name="child11"  id="child112" value="no" checked />NO </td>
								</tr>
								<tr id="womenID4" style="display:none">
									<td><span style="margin-left: 30px;"> d) Last Mensturation period date?</span></td>									
									<td><input type="radio" name="menstruation11" id="menstruation111" value="yes"  />YES</td>									
									<td><input type="radio" name="menstruation11"  id="menstruation112" value="no" checked />NO</td>
								</tr>
								<tr id="womenID5" style="display:none">
									<td> Would like to be informed about any abnormal test at the address furnished by you?</td>									
									<td><input type="radio" name="abnormalTests12" id="abnormalTests121" value="yes"  />YES</td>									
									<td><input type="radio" name="abnormalTests12"  id="abnormalTests122" value="no" checked />NO</td>
								</tr> 
							</table>
						</td> 
					</tr>
					<tr width="100%" align="center">	
						<td>
							<fieldset>
								<legend>DONOR CONSENT</legend>
							</fieldset>
						</td>
					</tr>
					<tr>
						<td>  a). Blood donation is totally voluntary act and no inducement or remuneration  has been offered.</td>									
					</tr>
					<tr>
						<td>  b). Donation of blood/components is a medical procedure and that by donating voluntarily ,I accept the risk associated with this procedure</td>									
					</tr>
					<tr>
						<td>  c). My Blood will be tested for Hepatitis B,Hepatitis C,Malarial parasite ,HIV/AIDS and venereal diseases in addition to any other screening tests required to ensure blood safety.</td>									
					</tr>
					<tr>
						<td>  d). I have read and understood all the information presented and have answered all the questions truthfully .I understand that any incorrect statement or concealment may affect my health or may harm the receipt .I prohibit any information provided by me or about my donation to be disclosed to any individual or government agency without my prior permission.</td>									
					</tr>
					<tr width="100%" >	
						<td> Pre-Medical Examination(Official Use) ? <input type="checkbox" name="officialUse" id="officialUse"  onclick="getPremedicalExam();" /></td>
					</tr>
					<tr width="100%" id="preMedicalID" style="display:none">
						<td> 
							<table width="100%">
								<tr width="100%" align="center">	
									<td colspan="4">
										<fieldset>
											<legend>Pre-Medical Examination(Official Use)</legend>
										</fieldset>
									</td>
								</tr>
								<tr>
									<td align="right" class="md">Height</td>
									<td><input type="text" id="preMedHeight" name="preMedHeight" class="input_field_medium validate[custom[amount],maxSize[15]]" maxlength="6" onkeypress="return Validate(event)"
/>Cms</td>
									<td align="right">Weight<span class="mandatory">*</span></td>
									<td><input type="text" id="preMedWeight" name="preMedWeight" maxlength="6" class="input_field_medium validate[required,custom[amount],minSize[1],maxSize[6]]" onkeypress="return Validate(event)"/>Kgs</td>
								</tr>
								<tr>
									<td align="right">Temperature<span class="mandatory">*</span></td>
									<td><input type="text" id="temperature" name="temperature"  size="6" maxlength="6" class="input_field_medium validate[required,custom[amount, minSize[2],maxSize[6]]]" onkeypress="return Validate(event)"/></td>
									<td align="right" class="md">Blood Pressure <span class="mandatory">*</span></td>
									<td><input type="text" id="preMedBp" name="preMedBp" style="text-transform:capitalize;" maxlength="7" class="input_field_medium validate[required,maxSize[7]]" onkeypress="return Validate(event)"/></td>
								</tr>
								<tr>
									<td align="right" class="md">Hemoglobin<span class="mandatory">*</span></td>
									<td><input type="text" id="preMedHemoglobin" name="preMedHemoglobin" style="text-transform:capitalize;" class="input_field_medium validate[required]" maxlength="6" onkeypress="return Validate(event)"/></td>
									<td align="right" class="md">Pulse<span class="mandatory">*</span></td>
									<td><input type="text" id="preMedPulse" name="preMedPulse" style="text-transform:capitalize;" class="input_field_medium validate[required,custom[amount, minSize[1],maxSize[6]]]" maxlength="6" onkeypress="return Validate(event)"/></td>
								</tr>
								
								<tr>
									<td align="right" class="amd">Platelet Count</td>
									<td><input type="text" id="plateletCount" name="plateletCount" style="text-transform:capitalize;" class="input_field_medium validate[custom[onlyNumbers],maxSize[7]]" maxlength="7" onkeypress="return Validate(event)"/></td>
									<td align="right" class="md">Serum Protein</td>
									<td><input type="text" id="serumProtein" name="serumProtein" style="text-transform:capitalize;" class="input_field_medium validate[maxSize[6]]" maxlength="6" onkeypress="return Validate(event)"/></td>
								</tr>
								<tr>
									<td align="right" class="md">HCT</td>
									<td><input type="text" id="hct" name="hct" style="text-transform:capitalize;" class="input_field_medium validate[maxSize[6]]" maxlength="6" onkeypress="return Validate(event)"/></td>
								</tr>
								<tr>
									<td align="right" class="md">Donor accepted for Blood Donation<span class="mandatory">*</span></td>
									<td ><input type="radio" name="donAccptDonate" id="donAccptDonate1" value="yes" onclick="getRejectionValidate(this.value);"  checked />YES
									<input type="radio" name="donAccptDonate" id="donAccptDonate2" value="no" onclick="getRejectionValidate(this.value);" />NO</td>
								</tr>
								<tr id="rejectionID" style="display:none">
									<td align="right" >Reason for Rejection<span class="mandatory">*</span></td>
									<td><input type="text" id="reasonForRejection" name="reasonForRejection"  class="input_field_medium validate[required]" maxlength="500" onkeypress="return Validate(event)"/></td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td colspan="2"> 
							<table width="100%" border="0">
								<tbody>
									<tr>
										<th class="tblFooters" align="right" colSpan="5">
											&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
											<%	if(request.getAttribute("buttonText") != null) {	
													if(request.getAttribute("buttonText").equals("update")) {	%>	
														<input type="submit" class="addPointerEvents" name="update" id="update" value="Update" onClick="set('update');"> 
														<input type="button" name="reset" id="reset" value="Reset" onClick="Resetvalues();">
											<%		}
												} else {%>
													<input type="submit" class="addPointerEvents"name="save" id="save" value="Save" onClick="set('save');">
													<input type="button" name="reset" id="reset" value="Reset" onClick="Resetvalues();">
											<%	}%>										
											<input type="hidden" id="printPreDonorId" name="printPreDonorId"/>
											<input type="hidden" id="dispatch" name="dispatch" value=""/>
											<input type="hidden" id="preDonorId"  name="preDonorId" value=""/>
											<input type="hidden" id="genDate"  name="genDate" value=""/>
											<input type="hidden" id="genTime"  name="genTime" value=""/>
											<input type="hidden" id="genBy"  name="genBy" value=""/>
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										</th>
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
				</table>
			</form>
			</div>	
        </div>		
	</body>