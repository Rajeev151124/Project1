<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MsServicePackRateTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %> 
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.BedChargesCompPricesTbl" %>  
<%@ page import="com.cgsl.neura.bean.MasterOpDocConsDetailTbl" %>
<% Utility util				 =  Utility.getInstance(); 
   SimpleDateFormat sdf		 =	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		 =	TokenProcessor.getInstance();
   tp.saveToken(request);
   Date curDate				=	new Date();
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MsServicePackRateTbl" scope="page" />
<jsp:useBean id="formOpDocCons" class="com.cgsl.neura.bean.MasterOpDocConsDetailTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			function distressFieldsAddRow(updateVal) {
				//console.log("updateVal--"+updateVal);
					//alert("-mat--"+document.getElementById("materialServiceSpId").value);
					//alert("-par--"+document.getElementById("rateId").value);
				var tblLength=document.getElementById('servicePackageRateTblLength').value;	
				if(document.getElementById("materialServiceSpId").value=="BEDC000001"){
					document.getElementById("rmc").style.display="table-cell";
					document.getElementById("nurCar").style.display="table-cell";
					document.getElementById("luxTax").style.display="table-cell";
					document.getElementById("medCar").style.display="table-cell";
					document.getElementById("adurCar").style.display="table-cell";
					document.getElementById("admedCar").style.display="table-cell";
					for(var i=1;i<=parseInt(tblLength);i++){
						document.getElementById("roomChargesCell"+i).style.display="table-cell";
						document.getElementById("nurCareCell"+i).style.display="table-cell";
						document.getElementById("luxuryTaxPerCell"+i).style.display="table-cell";
						//setting luxury tax value 
						/*if(updateVal=='update'){
						}else{
							document.getElementById("luxuryTaxPer"+i).value="10";
						}*/
						document.getElementById("medSupportCell"+i).style.display="table-cell";
						document.getElementById("additionalNurCareCell"+i).style.display="table-cell";
						document.getElementById("addtionalMedSupportCell"+i).style.display="table-cell";
					}
				} else {
					document.getElementById("rmc").style.display="none";
					document.getElementById("nurCar").style.display="none";
					document.getElementById("luxTax").style.display="none";
					document.getElementById("medCar").style.display="none";
					document.getElementById("adurCar").style.display="none";
					document.getElementById("admedCar").style.display="none";
					for(var i=1;i<=parseInt(tblLength);i++){
						document.getElementById("roomCharges"+i).value="";
						//setting luxury tax value 
						document.getElementById("luxuryTaxPer"+i).value="";
						document.getElementById("nurCare"+i).value="";
						document.getElementById("medSupport"+i).value="";
						document.getElementById("additionalNurCare"+i).value="";
						document.getElementById("addtionalMedSupport"+i).value="";
						
						document.getElementById("roomChargesCell"+i).style.display="none";
						document.getElementById("luxuryTaxPerCell"+i).style.display="none";
						document.getElementById("nurCareCell"+i).style.display="none";
						document.getElementById("medSupportCell"+i).style.display="none";
						document.getElementById("additionalNurCareCell"+i).style.display="none";
						document.getElementById("addtionalMedSupportCell"+i).style.display="none";
					}
				}
			}
			
			function addConditionRows(val) {
				var tbl 		= 	document.getElementById('servicePackageRateTbl');
				var lastRow 	= 	document.getElementById('servicePackageRateTblLength').value;
				var iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'rateTypeId' + iteration;
				el0.id 			= 	'rateTypeId' + iteration;
				el0.className	=	'input_field_mdropdown validate[required]' ;
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption);
			<% 	try {
					Hashtable ht		=	util.getRateTypeList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					Integer id			=	0;
					String desc			=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 				= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 			= 	ht.get(id).toString();	  %>
						var objOption1 	= 	document.createElement('option') ;
						objOption1.text	=	"<%=desc%>"; 
						objOption1.value=	"<%=id%>";
						el0.options.add(objOption1) ;	
			<% 		} 
				} catch (Exception e) {
					e.printStackTrace();
				} 	%>
				//el0.onchange=function(){distressFieldsAddRow(iteration)};
				cell0.appendChild(el0); 
				
				var cell1 		=	row.insertCell(1);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.name 		= 	'charge' + iteration;
				el1.id 			= 	'charge' + iteration;
				el1.setAttribute('class','input_field_mdropdown validate[required,custom[amount],maxSize[8]]');
				cell1.appendChild(el1);	
				
				var cell5 		= 	row.insertCell(2);
				var el5 		= 	document.createElement('input');
				el5.type		= 	'text';
				el5.name 		= 	'fromDate' + iteration;
				el5.id 			= 	'fromDate' + iteration;
				el5.setAttribute('class','input_field_medium validate[custom[custdate],required] text-input datepicker ');
				//el5.onblur     = function(){checkingValidations(iteration)};
				cell5.appendChild(el5);
				
				var cell6 		=	row.insertCell(3);
				var el6 		= 	document.createElement('input');
				el6.type 		= 	'text';
				el6.name 		= 	'toDate' + iteration;
				el6.id 			= 	'toDate' + iteration;
				el6.setAttribute('class','input_field_medium validate[custom[custdate],future[#fromDate'+iteration+']] text-input datepicker ');
				cell6.appendChild(el6);	

				//to enter bed charges
				var cell9		=	row.insertCell(4);
				cell9.id 		= 	'roomChargesCell'+iteration;
				var el9 		= 	document.createElement('input');
				el9.type 		= 	'text';
				el9.name 		= 	'roomCharges' + iteration; 
				el9.id 			= 	'roomCharges' + iteration;
				el9.setAttribute('class','input_field_mdropdown validate[required,custom[amount],maxSize[8]]');
				//el9.style.display='none';
				cell9.appendChild(el9);
				cell9.setAttribute('style','display:none;')
				
				var cell20		=	row.insertCell(5);
				cell20.id 		= 	'luxuryTaxPerCell'+iteration;
				var el20 		= 	document.createElement('input');
				el20.type 		= 	'text';
				el20.name 		= 	'luxuryTaxPer' + iteration; 
				el20.id 		= 	'luxuryTaxPer' + iteration;
				el20.size		=	3; 
				//el20.value		=	10; 
				el20.setAttribute('class','input_field_mdropdown validate[required,custom[amount],maxSize[8]]');
				//el9.style.display='none';
				cell20.appendChild(el20);
				cell20.setAttribute('style','display:none;')
				
				var cell10		=	row.insertCell(6);
				cell10.id 		= 	'nurCareCell'+iteration;
				var el10 		= 	document.createElement('input');
				el10.type 		= 	'text';
				el10.name 		= 	'nurCare' + iteration;
				el10.id 		= 	'nurCare' + iteration;
				el10.setAttribute('class','input_field_mdropdown validate[required,custom[amount],maxSize[8]]');
				//el10.style.display='none';
				cell10.appendChild(el10);
				cell10.setAttribute('style','display:none;')
				
				var cell11		=	row.insertCell(7);
				cell11.id 		= 	'medSupportCell'+iteration;
				var el11 		= 	document.createElement('input');
				el11.type 		= 	'text';
				el11.name 		= 	'medSupport' + iteration;
				el11.id 		= 	'medSupport' + iteration;
				el11.setAttribute('class','input_field_mdropdown validate[required,custom[amount],maxSize[8]]');
				//el11.style.display='none';
				cell11.appendChild(el11);
				cell11.setAttribute('style','display:none;')
				
				var cell12		=	row.insertCell(8);
				cell12.id 		= 	'additionalNurCareCell'+iteration;
				var el12 		= 	document.createElement('input');
				el12.type 		= 	'text';
				el12.name 		= 	'additionalNurCare' + iteration;
				el12.id 		= 	'additionalNurCare' + iteration;
				el12.setAttribute('class','input_field_mdropdown validate[required,custom[amount],maxSize[8]]');
				//el12.style.display='none';
				cell12.appendChild(el12);
				cell12.setAttribute('style','display:none;')
				
				var cell13		=	row.insertCell(9);
				cell13.id 		= 	'addtionalMedSupportCell'+iteration;
				var el13 		= 	document.createElement('input');
				el13.type 		= 	'text';
				el13.name 		= 	'addtionalMedSupport' + iteration;
				el13.id 		= 	'addtionalMedSupport' + iteration;
				el13.setAttribute('class','input_field_mdropdown validate[required,custom[amount],maxSize[8]]');
				//el13.style.display='none';
				cell13.appendChild(el13);
				cell13.setAttribute('style','display:none;')
				
				//govind code cut and copied to here
				
				var cell7 = row.insertCell(10);
				var el7 = document.createElement('img');
				el7.name = 'del'+ iteration;
				el7.id =  iteration;
				el7.src="images/delete.png";				
				el7.onclick = function(event){deleteConditionRows(event.target.id)};
				cell7.appendChild(el7);
				
				var cell8		=	row.insertCell(11);
				var el8 		= 	document.createElement('input');
				el8.type 		= 	'hidden';
				el8.name 		= 	'servicePackageRateId' + iteration;
				el8.id 			= 	'servicePackageRateId' + iteration;
				cell8.appendChild(el8);
				
				var cell19		=	row.insertCell(12);
				var el19 		= 	document.createElement('input');
				el19.type 		= 	'hidden';
				el19.name 		= 	'bedChargesCompPricesId' + iteration;
				el19.id 		= 	'bedChargesCompPricesId' + iteration;
				cell19.appendChild(el19);
												
				document.saveForm.servicePackageRateTblLength.value	=	iteration;
				dynamicCal(iteration);
				$("#saveForm").validationEngine();
				
				distressFieldsAddRow(val);
			}
			
			function checkingValidations(iteration){
				var len	=	document.getElementById("servicePackageRateTblLength").value;
				for(var i=parseInt(len);parseInt(i)>=1;i--) {
					for(var j=parseInt(i)-1;parseInt(j)>=1;j--){
						if(document.getElementById("rateTypeId"+i).value == document.getElementById("rateTypeId"+j).value){
							var fromDate	=	document.getElementById("fromDate"+i).value;
						    var toDate	=	document.getElementById("toDate"+j).value;
							var tDate	=	new Date();
							var fDate	=	new Date();
							var frmArr = fromDate.split("/");
							fDate.setFullYear(frmArr[2],frmArr[1]-1,frmArr[0]);
							var toArr = toDate.split("/");
							tDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
							if(fromDate!="" && toDate!=""){
							   if(fDate.getTime() > tDate.getTime()){
							   	//console.log("==fromDate==="+fromDate);
							   }else{
									var skillsSelect = document.getElementById("rateTypeId"+i);
									var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
									
									if(document.getElementById("servicePackageRateId"+i).value != "") {
									//this condition for dont make empty in updation time already saved
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Service Package Rate',
											message:  'To Date Should Be Less Than Of Below Rate Type '+selectedText+' From Date', 
											timeout:   4000 
										});
										document.getElementById("toDate"+j).value="";
									}else {
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Service Package Rate', 
											message:  'From Date Should Be Greater Than Of Above Rate Type '+selectedText+' ToDate', 
											timeout:   4000 
										});
										document.getElementById("fromDate"+i).value="";
									}
									//console.log("frm date is less i=="+i+"====j====="+j);
									break;
							   }
							}
						}	
					}
				}
			
			}
			
			function checkingValidationsFirst(){
				var rateIdVal		=	document.getElementById("rateId").value;
				var	custIdVal		=	document.getElementById("payerId").value;
				var corporateIdVal	=	document.getElementById("tpaCorporateId").value;
				if(rateIdVal=="" && custIdVal=="" && corporateIdVal==""){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Service Package Rate', 
			            message:  'plz Select Rate OR Payer OR Corporate', 
			            timeout:   4000 
			        });
					return false;
				}
				var len	=	document.getElementById("servicePackageRateTblLength").value;
				for(var i=parseInt(len);parseInt(i)>=1;i--) {
					for(var j=parseInt(i)-1;parseInt(j)>=1;j--){
						if(document.getElementById("rateTypeId"+i).value == document.getElementById("rateTypeId"+j).value){
							$('#toDate'+j).addClass('validate[required]');
						}	
					}
				}
				checkingValidations();
				if(document.getElementById("materialServiceSpId").value=="BEDC000001" && document.getElementById("rateId").value=="0110000006"){
					comparePrices();
				}
			}
			
			function comparePrices(){ 
				var len	=	document.getElementById("servicePackageRateTblLength").value;	
				for(j=1;j<=len;j++ ){
					var servicePrice	=	0.0;
					var price1			=	0.0;
					var price2			=	0.0;
					var price3			=	0.0;
					var price4			=	0.0;
					var price5			=	0.0;
					var totalPrice		=	0.0;
					if(document.getElementById("charge"+j).value	!=	""){
						servicePrice	= parseFloat(document.getElementById("charge"+j).value);
					}
					if(document.getElementById("roomCharges"+j).value	!=	""){
						price1	= parseFloat(document.getElementById("roomCharges"+j).value);
					}
					if(document.getElementById("nurCare"+j).value	!=	""){
						price2	= parseFloat(document.getElementById("nurCare"+j).value);
					}
					if(document.getElementById("medSupport"+j).value	!=	""){
						price3	= parseFloat(document.getElementById("medSupport"+j).value);
					}
					if(document.getElementById("additionalNurCare"+j).value	!=	""){
						price4	= parseFloat(document.getElementById("additionalNurCare"+j).value);
					}
					if(document.getElementById("addtionalMedSupport"+j).value	!=	""){
						price5	= parseFloat(document.getElementById("addtionalMedSupport"+j).value);
					}
					
					totalPrice = price1+price2+price3+price4+price5;
					//alert(servicePrice+"  "+totalPrice);
					if(servicePrice == totalPrice){
						//alert(" if is true");
					}else{
					//	alert(" if is false");
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Service Package Rate', 
							message:  'Service Price Is Not Equal To Component Prices', 
							timeout:   4000 
						});
						
						document.getElementById("roomCharges"+j).value	=	"";
						document.getElementById("luxuryTaxPer"+j).value	=	"";
						document.getElementById("nurCare"+j).value		=	"";
						document.getElementById("medSupport"+j).value	=	"";
						document.getElementById("additionalNurCare"+j).value="";
						document.getElementById("addtionalMedSupport"+j).value="";
						return false;
					}
			    }
				return true;
			}
			
			function dynamicCal(iteration) {
				$('#fromDate'+iteration).datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate'+iteration).datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			} 
			
			function deleteConditionRows(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('servicePackageRateTbl');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("servicePackageRateTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('servicePackageRateId'+i).id		=	'servicePackageRateId' + j;
											document.getElementById('servicePackageRateId'+j).name		=	'servicePackageRateId' + j;
											document.getElementById('rateTypeId'+i).id			=	'rateTypeId' + j;
											document.getElementById('rateTypeId'+j).name		=	'rateTypeId' + j;
											document.getElementById('charge'+i).id			    =	'charge' + j;
											document.getElementById('charge'+j).name			=	'charge' + j;
											//document.getElementById('drFees'+i).id			    =	'drFees' + j;
											//document.getElementById('drFees'+j).name			=	'drFees' + j;
										//	document.getElementById('points'+i).id		     	=	'points' + j;
										//	document.getElementById('points'+j).name			=	'points' + j;
										//	document.getElementById('timeSlotId'+i).id			=	'timeSlotId' + j;
										//	document.getElementById('timeSlotId'+j).name		=	'timeSlotId' + j;
											destoryFromDate(i);
											document.getElementById('fromDate'+i).id			=	'fromDate' + j;
											document.getElementById('fromDate'+j).name			=	'fromDate' + j;
											document.getElementById('fromDate' + j).onclick		=	function(){dynCalendar('fromDate' + j)};
											destoryToDate(i);
											document.getElementById('toDate' + i).id			=	'toDate' + j;
											document.getElementById('toDate' + j).name			=	'toDate' + j;
											document.getElementById('toDate' + j).onclick		=	function(){dynCalendar('toDate' + j)};
											document.getElementById('roomCharges' + i).id		=	'roomCharges' + j;
											document.getElementById('roomCharges' + j).name		=	'roomCharges' + j;
											document.getElementById('luxuryTaxPer' + i).id		=	'luxuryTaxPer' + j;
											document.getElementById('luxuryTaxPer' + j).name	=	'luxuryTaxPer' + j;
											document.getElementById('nurCare' + i).id			=	'nurCare' + j;
											document.getElementById('nurCare' + j).name			=	'nurCare' + j;
											document.getElementById('medSupport' + i).id		=	'medSupport' + j;
											document.getElementById('medSupport' + j).name		=	'medSupport' + j;
											document.getElementById('additionalNurCare' + i).id		=	'additionalNurCare' + j;
											document.getElementById('additionalNurCare' + j).name	=	'additionalNurCare' + j;
											document.getElementById('addtionalMedSupport' + i).id	=	'addtionalMedSupport' + j;
											document.getElementById('addtionalMedSupport' + j).name	=	'addtionalMedSupport' + j;
											   
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'del' + j;
											document.getElementById(j).onclick					=	function(event){deleteConditionRows(event.target.id)};
											reArangeId(j);
											dynamicCal(j);
										}(i));
									}
									document.getElementById('servicePackageRateTblLength').value				=	length-2;
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('servicePackageRateTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}
				function destoryFromDate(i){
				$("#fromDate"+i).datepicker('destroy');
				document.getElementById('fromDate'+i).onclick= null;
				}
				function destoryToDate(i){
				$("#toDate"+i).datepicker('destroy');
				document.getElementById('toDate'+i).onclick= null;
				}
				function dynCalendar(num) {
				$('#'+num).datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0"
			   });
				$("#"+num).datepicker('show');
			}
			

			//Detaching calender from the row.
			function reArangeId(num){ 
				$('#startDate'+num).datepicker("destroy");										
			}
			
			function loadValues() {
				<%	int k =1;	
				    int flg=0;
					if(request.getAttribute("formBeanList") != null) {
							ArrayList<MsServicePackRateTbl> list  	=	(ArrayList<MsServicePackRateTbl>) request.getAttribute("formBeanList");
							Iterator it				=	list.iterator();
							while(it.hasNext()){
								form	=	(MsServicePackRateTbl)it.next(); 
								if(form!=null){		%>
									addConditionRows('update');
						<%			if(k==1){
										if(form.getMsMatServiceHeaderSpTbl()!=null) {  %>
											document.getElementById("materialServiceSpId").value	=	'<%=form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>'
											document.getElementById("materialName").value			=	'<%=form.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>'
											document.getElementById("materialName").readOnly		=	true;
											doctorDeptDisable('<%=form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>');
						<%				}if(form.getServicePackageAlias()!=null) {  %>
											document.getElementById("alias").value		=	'<%=form.getServicePackageAlias()%>';
						<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z010")) {  %>
											$("#rateId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
											$("#rateId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
											$("#payerId option[value!='']").attr("disabled","disabled");
											$("#tpaCorporateId option[value!='']").attr("disabled","disabled");
						<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z004")) {  %>
											$("#payerId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
											$("#payerId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
											$("#rateId option[value!='']").attr("disabled","disabled");
											$("#tpaCorporateId option[value!='']").attr("disabled","disabled");
						<%				}if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && form.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equals("Z003")) {  %>
											$("#tpaCorporateId option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected","selected");
											$("#tpaCorporateId option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
											$("#rateId option[value!='']").attr("disabled","disabled");
											$("#payerId option[value!='']").attr("disabled","disabled");
						<%				}if(form.getEmpDetailsTbl()!=null) {  
						                      flg=1;%>
											$("#doctorId option[value='<%=form.getEmpDetailsTbl().getEmployeeId()%>']").attr("selected","selected");
											$("#doctorId option[value!='<%=form.getEmpDetailsTbl().getEmployeeId()%>']").attr("disabled","disabled");
						<%				}if(form.getMasterDepartmentTbl()!=null) { 	  
                                            flg=1;						%>
											$("#deptId option[value='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("selected","selected");
											$("#deptId option[value!='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("disabled","disabled");
						<%				}if(form.getMedicalDisciplineId()!=null && flg!=0) {						%>
											$("#medicalDiscipline option[value='<%=form.getMedicalDisciplineId().getMedicalDisciplineId()%>']").attr("selected","selected");
											$("#medicalDiscipline option[value!='<%=form.getMedicalDisciplineId().getMedicalDisciplineId()%>']").attr("disabled","disabled");
						<%				}else if(form.getMedicalDisciplineId()!=null){%>
							                $("#medicalDiscipline option[value='<%=form.getMedicalDisciplineId().getMedicalDisciplineId()%>']").attr("selected","selected");
											$("#medicalDiscipline option[value!='<%=form.getMedicalDisciplineId().getMedicalDisciplineId()%>']").attr("disabled","disabled");
											document.getElementById("doctorId").disabled=true;
											document.getElementById("deptId").disabled=true;
						<%				}if(form.getServiceCode()!=null) { 	  %>
											document.getElementById("serviceCode").value		=	'<%=form.getServiceCode()%>';
						<%				}
									}
									if(form.getServicePackRateId()!=null) {%>
										$("#servicePackageRateId<%=k%>").val('<%=form.getServicePackRateId()%>');
							<%		}if(form.getLuxuryTaxPercentage()!=null && !form.getLuxuryTaxPercentage().equals("")){%>
											$("#luxuryTaxPer<%=k%>").val('<%=form.getLuxuryTaxPercentage()%>');
											document.getElementById("luxuryTaxPer<%=k%>").readOnly=true;
								<%	}else{ %>
										$("#luxuryTaxPer<%=k%>").val('');
								<%  }
									if(form.getRoomCharges()!=null && !form.getRoomCharges().equals("")){%>
										$("#roomCharges<%=k%>").val('<%=form.getRoomCharges()%>');
										document.getElementById("roomCharges<%=k%>").readOnly=true;
								<%	}
									if(form.getNursingCare()!=null && !form.getNursingCare().equals("")){%>
										$("#nurCare<%=k%>").val('<%=form.getNursingCare()%>');
										document.getElementById("nurCare<%=k%>").readOnly=true;
								<%	}
									if(form.getMedicalSupportFacility()!=null && !form.getMedicalSupportFacility().equals("")){%>
										$("#medSupport<%=k%>").val('<%=form.getMedicalSupportFacility()%>');
										document.getElementById("medSupport<%=k%>").readOnly=true;
								<%	}
									if(form.getAddnlNursingCare()!=null && !form.getAddnlNursingCare().equals("")){%>
										$("#additionalNurCare<%=k%>").val('<%=form.getAddnlNursingCare()%>');
										document.getElementById("additionalNurCare<%=k%>").readOnly=true;
								<%	}
									if(form.getAddnlMedicalSupportFacility()!=null && !form.getAddnlMedicalSupportFacility().equals("")){%>
										$("#addtionalMedSupport<%=k%>").val('<%=form.getAddnlMedicalSupportFacility()%>');
										document.getElementById("addtionalMedSupport<%=k%>").readOnly=true;
								<%	}
									if(form.getMasterRateTypeTbl()!=null) {  %>
										$("#rateTypeId<%=k%> option[value='<%=form.getMasterRateTypeTbl().getRateTypeId()%>']").attr("selected","selected");
										$("#rateTypeId<%=k%> option[value!='<%=form.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
				<%					}if(form.getCharge()!=null){  %>
										$("#charge<%=k%>").val('<%=form.getCharge()%>');
										document.getElementById("charge<%=k%>").readOnly=true;
				<%					}if(form.getValidFrom()!=null){  %>
										$("#fromDate<%=k%>").val('<%=sdf.format(form.getValidFrom())%>');
										$('#fromDate<%=k%>').attr('readonly',true).datepicker("destroy");
				<%					}if(form.getValidTo()!=null && !form.getValidTo().equals("")){ 
										if(form.getValidTo().before(curDate)){ %>
											$('#toDate<%=k%>').attr('readonly',true).datepicker("destroy");
				<%						} %>
										$("#toDate<%=k%>").val('<%=sdf.format(form.getValidTo())%>');
				<%					} %>
										document.getElementById("<%=k%>").onclick=false;
										distressFieldsAddRow();
					<%			k++;
								}
							}
						}else{ %>
							addConditionRows();
				<%		}%>
				<%	if(request.getAttribute("masterOpDocConsDetailBean") != null){
					formOpDocCons=(MasterOpDocConsDetailTbl)request.getAttribute("masterOpDocConsDetailBean");
					if(formOpDocCons != null){%>
						$('.followup').css("display", "block");
					<%if(formOpDocCons.getDiscount()!=null) { 	  %>
						document.getElementById("flow_up_visit_amount").value		=	'<%=formOpDocCons.getDiscount()%>';
					
					<%	}
					if(formOpDocCons.getValidityLimit()!=null) { 	  %>
					document.getElementById("flow_up_visit_validity").value		=	'<%=formOpDocCons.getValidityLimit()%>';
				
				<%	}
					if(formOpDocCons.getNoOfConsultationLinit()!=null) { 	  %>
					document.getElementById("flow_up_visit_count").value		=	'<%=formOpDocCons.getNoOfConsultationLinit()%>';
				
				<%	}
					if(formOpDocCons.getOpDoctorConsultationId()!=null) { %>
					document.getElementById("opDocConsId").value		=	'<%=formOpDocCons.getOpDoctorConsultationId()%>';
				<%	}
					}
				} %>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Service Package Rate', 
			            message:  '<%=status%>', 
			            timeout:   4000 
			        });
			<%	}  %>
				loadValues();
					
			});
			
			function fullDelete(){
				var len	=	document.getElementById("servicePackageRateTblLength").value;
				for(var i=1;parseInt(i)<=parseInt(len);i++) {
					document.getElementById("servicePackageRateTbl").deleteRow(1);
				}
				document.getElementById("servicePackageRateTblLength").value=0;	
			}
			
			function disableEnable(strBoolean){
				document.getElementById('tpaCorporateId').disabled=strBoolean;
				document.getElementById('tpaCorporateId').value="";
			}
			
			function toggle(strBln){
				document.getElementById('rateId').disabled=strBln;
				document.getElementById('rateId').value="";
				document.getElementById('payerId').disabled=strBln;
				document.getElementById('payerId').value="";
			}
			
			function disableOnChange(value,str){
				if(value == "" && str == 'rateId'){
					document.getElementById('payerId').disabled=false;
					document.getElementById('payerId').value="";
					disableEnable(false);
				}else if(value != "" && str == 'rateId'){
					document.getElementById('payerId').disabled=true;
					document.getElementById('payerId').value="";
					disableEnable(true);
				}
				if(value == "" && str == 'payerId'){
					document.getElementById('rateId').disabled=false;
					document.getElementById('rateId').value="";
					disableEnable(false);
				}else if(value != "" && str == 'payerId'){
					document.getElementById('rateId').disabled=true;
					document.getElementById('rateId').value="";
					disableEnable(true);
				}
				if(value == "" && str == 'tpaCorporateId'){
					toggle(false);
				}else if(value != "" && str == 'tpaCorporateId'){
					toggle(true);
				}
				distressFieldsAddRow('');
			}
			function getDoctorsAlongWithAnaesthetistAndLabConsultantByDept(deptId, medicalDisciplineId, doctorfield) {
				var deptID 		=	deptID;
				fieldName 		=	doctorfield;
				xmlHttp=GetXmlHttpObject();
				if (xmlHttp==null){
						alert ("Your browser does not support AJAX!");
						return;
				}else{
					  var url = "ajaxAction.do?dispatch=getDoctorsAlongWithAnaesthetistAndLabConsultantByDept"
            + "&deptID=" + deptId
            + "&medicalDisciplineID=" + medicalDisciplineId;
					xmlHttp.onreadystatechange=stateChanged;
						xmlHttp.open("GET",url,true);
						xmlHttp.send(null);
						jQuery.blockUI({ css: { 
					border: 'none', 
					padding: '10px', 
					backgroundColor: '#000', 
					'-webkit-border-radius': '10px', 
					'-moz-border-radius': '10px', 
					opacity: .5, 
					color: '#fff'
					} });
				}
			}
			
			function stateChanged() {
	if (xmlHttp.readyState == 4) {
		var combo = document.getElementById(fieldName);
		combo.options.length = 0;
		var responseXML = xmlHttp.responseXML;
		if (!responseXML || !responseXML.getElementsByTagName("tag")[0]) {
			combo.options[0] = new Option('Select');
			jQuery.unblockUI();
			return;
		}

		var results = responseXML.getElementsByTagName("tag")[0];
		if (results.childNodes[0] != null) {
			var items = results.childNodes[0].nodeValue.split(",");
			var count = items.length;
			var i = 0;
			var j = 1;
			combo.options[0] = new Option('Select');
			while (i < count) {
				var option = new Option(items[i + 1], items[i]);
				combo.options[j] = option;
				if (typeof stateValue !== "undefined" && stateValue !== "" && stateValue == items[i + 1]) {
					combo.options[j].selected = true;
				}
				i = i + 2;
				j = j + 1;
			}
		}
		jQuery.unblockUI();
	}
}
			function refresh(){
				window.location.reload();
			    return false;
			}
			
			function doctorDeptDisable(value){
				if(value != "" && value != 'DROP000021'){
					document.getElementById('deptId').disabled=true;
					document.getElementById('deptId').value="";
					document.getElementById('doctorId').disabled=true;
					document.getElementById('doctorId').value="";
					 document.getElementById('medicalDiscipline').required = false;
        $('#medicalDiscipline').removeClass('validate[required]'); 
        $('#medicalDisciplineMandatory').hide();
				}else if(value != "" && value == 'DROP000021'){
					document.getElementById('deptId').disabled=false;
					document.getElementById('deptId').value="";
					document.getElementById('doctorId').disabled=false;
					document.getElementById('doctorId').value="";
        document.getElementById('medicalDiscipline').required = true;
        $('#medicalDiscipline').addClass('validate[required]'); 
		$('#medicalDisciplineMandatory').show();
				}else{
					document.getElementById('deptId').disabled=false;
					document.getElementById('deptId').value="";
					document.getElementById('doctorId').disabled=false;
					document.getElementById('doctorId').value="";
        document.getElementById('medicalDiscipline').required = true;
        $('#medicalDiscipline').addClass('validate[required]'); 
		$('#medicalDisciplineMandatory').show();
				}
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#materialName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=getAllMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
					},
					select: function( event, ui ) {
						$( "#materialName" ).val( ui.item.matName);
						$( "#materialServiceSpId" ).val( ui.item.matId);
						document.getElementById("materialName").readOnly=true;
						doctorDeptDisable(ui.item.matId);
if(document.getElementById("materialServiceSpId").value == "DROP000021"){
							
							$('.followup').css("display", "block"); 
						}else{
							$('.followup').css("display", "none"); 
						}
						distressFieldsAddRow('');
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("materialName").value='';
							document.getElementById("materialServiceSpId").value='';
							return false;
						}else{
							document.getElementById("materialName").readOnly=true;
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
					.append( "<a>" + item.matName +"-"+item.matGrpName+"</a>" )
					.appendTo( ul );
				};	
			});
			
			function resetProcedureValue(){
				document.getElementById('materialServiceSpId').value="";
				document.getElementById('materialName').value="";
				document.getElementById('materialName').readOnly=false;
				$('.followup').css("display", "none");
				distressFieldsAddRow('');
			}
			function getDeptList(val){
				document.getElementById('deptId').value="";
				document.getElementById('doctorId').value="";
				getDepartmentListFromMedicalDiscipline(val,'deptId');
			}
			function changeDepartmentSelection(val){
				//alert("jiii"+val);
				getMasterTableIdsAndNamesForDeptAndMedDescId(val,'doctorId');
			}
			function checkDiscountPercentage(){
				var discountPer =document.getElementById('flow_up_visit_amount').value;
				//alert(discountPer);
				if(discountPer > 100){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Service Package Rate', 
			            message:  'You can not give more than 100% ', 
			            timeout:   4000 
			        });
					document.getElementById('flow_up_visit_amount').value='';
					return false;
				}
			}
			
			function checkQuote(event) {
		
				if (event.keyCode === 13) {
					event.preventDefault(); 
					return false; 
				}
			}

		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Service Package Rate</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="servicePackageRateAction.do" method="post" onkeydown="checkQuote(event)" >			
					<table width="100%" border="0">
						<tr>
							<input type="hidden" id="servicePackageRateId" name="servicePackageRateId"/>
							<td align="right" width="15%">Service Package<span class="mandatory">*</span></td>
							<td width="15%">
							<%if(request.getAttribute("formBeanList") != null) { %>
								<input type="text" class="input_field_medium" name="materialName" id="materialName">
							<%}else{ %>
								<input type="text" class="input_field_medium" name="materialName" id="materialName">
								<input type="button" id="procedureResetBtn" name="procedureResetBtn" value="Clear" onclick="resetProcedureValue();"/>
							<%} %>
								<input type="hidden" class="input_field_medium" name="materialServiceSpId" id="materialServiceSpId">
							</td>
							<td align="right" width="5%">Alias</td>
							<td align="left" width="13%"><input type="text" id="alias" name="alias" class="input_field_medium" /></td>
							<td align="left" width="2%">Code</td>
							<td align="left" width="45%"><input type="text" id="serviceCode" name="serviceCode" class="input_field_medium" /></td>
						</tr>
						<tr>
							<td align="right">Rate</td>
							<td align="left">
								<select id="rateId" name="rateId"  onchange="disableOnChange(this.value,'rateId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getRateList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										String id			=	"";
										String desc			=	"";
										String rateId		= 	"";											
										if(form.getMsCustomerSpTbl() != null) {
											rateId		=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(rateId == id) {  %>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%							} else {  %>
													<option value="<%=id%>" > <%=desc%></option>
					<%							}
											} 
										}
									} catch (Exception e) {
										e.printStackTrace();
									}	%>
								</select>
							</td>
							<td align="right"></td>
							<td align="left"></td>
						</tr>
						<tr>
							<td align="right">--OR--</td>
							<td align="left"></td>
							<td align="right"></td>
							<td align="left"></td>
						</tr>
						<tr>
							<td align="right">Payer(Insurance)</td>							
							<td align="left">
								<select id="payerId" name="payerId" onchange="disableOnChange(this.value,'payerId');" class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCustomerList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String payerId		=	null;
										String id			=	null; 
										String desc			=	"";
										if(form.getMsCustomerSpTbl()!= null) {
											payerId	=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										}
										
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(payerId)) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td align="right"></td>
							<td align="left"></td>
						</tr>	
						<tr>
							<td align="right">--OR--</td>
							<td align="left"></td>
							<td align="right"></td>
							<td align="left"></td>
						</tr>							
						<tr>
							<td align="right">Corporate</td>							
							<td align="left">
								<select id="tpaCorporateId" name="tpaCorporateId" onchange="disableOnChange(this.value,'tpaCorporateId');"class="input_field_mdropdown">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getTPACorporateList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String id			=	""; 
										String desc			=	"";
										String tpaId		=	"";
										if(form.getMsCustomerSpTbl()!= null) {
											tpaId	=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										}
										
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id == tpaId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<!-- <td align="right"></td>
							<td align="left"></td> -->
							<td align="right" colspan=4 style='display:none' ><div style="width:50%;display:none;float:left" id="titletxt" class="followup" >
												<h3 align="center" style='display:none' >OP FOLLOW UP CONFIGURATION</h3>    
											</div></td>
							<td align="left" > 
							</td>
						</tr>	
						<tr>
							
							<td align="right">Medical Discipline<span class="mandatory" id="medicalDisciplineMandatory" >*</span></td>
							<td>
								<select id="medicalDiscipline" name="medicalDiscipline" class="input_field_mdropdown validate[required]" onchange="getDeptList(this.value,'deptId');">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getMedicalDisiciplineList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<!-- <td align="left"></td> <span class="mandatory followup" style="display:none">*</span>          -->
							<td align="right" width="5%" style="display:none"><span class="followup" style="display:none">Discount(%)</span></td>
							<td align="left" width="13%" style="display:none"  ><input type="text" class="input_field_medium validate[custom[onlyNumbers],required] followup" name="flow_up_visit_amount" id="flow_up_visit_amount" style="display:none" onblur="checkDiscountPercentage()"></td>
							</tr>	
							<tr>
							<td align="right">Speciality</td>							
							<td align="left">
								<select id="deptId" name="deptId" class="input_field_mdropdown"  onchange="getDoctorsAlongWithAnaesthetistAndLabConsultantByDept(this.value, document.getElementById('medicalDiscipline').value, 'doctorId');">
									<option value="">Select</option>
				<% 					try {
										
										
										Hashtable ht		= 	util.getDepartmentListFromMedicalDiscipline(0);
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 		Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												%>
													<option value="<%=id%>"> <%=desc%></option>						 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}%>
								</select>
							</td>
							<!-- <td align="right"></td>
							<td align="left"></td> <span class="mandatory followup" style="display:none">*</span>          -->
							<td align="right" width="5%" style="display:none" ><span class="followup" style="display:none">Validity</span></td>
							<td align="left" width="13%" style="display:none"><input type="text" class="input_field_medium validate[custom[onlyNumbers],required] followup" name="flow_up_visit_validity" id="flow_up_visit_validity" style="display:none"></td>
						</tr>
						<tr>
							<td align="right">Doctor</td>							
							<td align="left">
								<select id="doctorId" name="doctorId" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 				try {
										Hashtable ht		= 	util.getEmployeeList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										Integer doctorId			=	0;
										if(form.getEmpDetailsTbl()!= null) {
											doctorId	=	form.getEmpDetailsTbl().getEmployeeId().intValue(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == doctorId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<!-- <td align="right"></td>
							<td align="left"></td>  <span class="mandatory followup" style="display:none">*</span>-->
							<td align="right" width="5%" style="display:none"><span class="followup" style="display:none"> No Of Visits</span></td>
							<td align="left" width="13%" style="display:none"><input type="text" class="input_field_medium validate[custom[onlyNumbers],required] followup" name="flow_up_visit_count" id="flow_up_visit_count" style="display:none"></td>
						</tr>									
								
						<tr>
							<td colspan="6">
								<table width="100%" id="servicePackageRateTbl" border="0">
									<tr class="hder">
										<td  align="center">Rate Type<span class="mandatory">*</span></td>
										<td  align="center">Charge<span class="mandatory">*</span></td>
										<td  align="center">Valid From<span class="mandatory">*</span></td>
										<td  align="center">Valid To</td>
										<td id="rmc" style="display:none;" align="center">Room Charges<span class="mandatory">*</span></td>
										<td id="luxTax" style="display:none;" align="center">Luxury Tax Percentage<span class="mandatory">*</span></td>
										<!-- <td id="nurCar" style="display:none;" align="center">Nursing Care<span class="mandatory">*</span></td>
										<td id="medCar" style="display:none;" align="center">Medical Support Facility<span class="mandatory">*</span></td> -->
										<td id="nurCar" style="display:none;" align="center">Hospitality<span class="mandatory">*</span></td>
										<td id="medCar" style="display:none;" align="center">Medical Utility<span class="mandatory">*</span></td>
										<td id="adurCar" style="display:none;" align="center">Additional Nursing Care<span class="mandatory">*</span></td>
										<td id="admedCar" style="display:none;" align="center">Additional Medical Support Facility<span class="mandatory">*</span></td>
										<td align="center">Delete</td>
									</tr>		 
								</table>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="6">
								<input type="button" name="add" value="Add" onclick="addConditionRows();"/>
					<%			if(request.getAttribute("buttonText") != null) {	//set('save1');set('update')
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('update');return checkingValidationsFirst();" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="fullDelete();loadValues();"/>
					<%				}
								} else {	%>
									
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');return checkingValidationsFirst();" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="servicePackageRateTblLength" name="servicePackageRateTblLength" value="0"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							<input type="hidden" id="opDocConsId" name="opDocConsId"/>
							</th>
						</tr>
					</table> 
				</form>
			</div>
		</div>
	</body>