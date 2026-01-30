<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.ReOrderLevelTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %> 
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.BedChargesCompPricesTbl" %>
<% Utility util				 =  Utility.getInstance(); 
   SimpleDateFormat sdf		 =	new SimpleDateFormat("dd/MM/yyyy");
   TokenProcessor tp		 =	TokenProcessor.getInstance();
   tp.saveToken(request);
   Date curDate				=	new Date();
   HttpSession session1				=	request.getSession(false);
			UserProfilesTbl user			=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.ReOrderLevelTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<style>
		 .pointerEvents{
			pointer-events:none !important;
			}
		</style>
		<script>
			 
			function calculateMinCheck(iteration){
					if(iteration>=2){
						var minTot =0 ;
						var tbllength = document.getElementById('servicePackageRateTblLength').value;
						for(var i=1;i<=tbllength;i++){
							if(i>=2){
								minTot = parseInt(minTot) + parseInt(document.getElementById('minQty'+i).value);
							}
						}
						if(parseInt(minTot)>parseInt(document.getElementById('minQty1').value)){
							alert("Central Pharmacy Min Qty value shouldn't exceed");
							document.getElementById('minQty'+iteration).value='';
						}
					}
			}
			function checkQuote() {
			if(event.keyCode ==13) {//enter key
				event.keyCode = 0;
				return false;
			}
		}
			function calculateMaxCheck(iteration){
					if(iteration>=2){
						var maxTot =0 ;
						var tbllength = document.getElementById('servicePackageRateTblLength').value;
						for(var i=1;i<=tbllength;i++){
							if(i>=2){
								maxTot = parseInt(maxTot) + parseInt(document.getElementById('maxQty'+i).value);
							}
						}
						if(parseInt(maxTot)>parseInt(document.getElementById('maxQty1').value)){
							alert("Central Pharmacy Max Qty value shouldn't exceed");
							document.getElementById('maxQty'+iteration).value='';
						}
					}
			}
			 function checkDuplicate(tranValue,iteration,id){
				 var  tmpid = id.substring(7, 8);
				var tbllength = document.getElementById('servicePackageRateTblLength').value;
				for(var i=1;i<=tbllength;i++){
					 var curVal= document.getElementById('storeId'+i).value;
					if(i!=tmpid && tranValue==curVal){
						document.getElementById('storeId'+tmpid).value="";
						alert(" Duplicate Store is at line "+i);
						return false;
					}
				}
			   return true;
			 }
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
           $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 3000);
				document.saveForm.dispatch.value	=	target;	
			}
			
			var iteration=0;
			function addConditionRows(val) {
			
				
				var tbl 		= 	document.getElementById('servicePackageRateTbl');
				var lastRow 	= 	document.getElementById('servicePackageRateTblLength').value;
				iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				//Store
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'storeId' + iteration;
				el0.id 			= 	'storeId' + iteration;
				el0.className	=	'input_field_mdropdown validate[required]' ;
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption);
			<% 	try {
					Hashtable ht		=	util.getStoresList();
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
				el0.onchange=function(){checkDuplicate(this.value,iteration,this.id)};
				cell0.appendChild(el0); 
				//min qty
				var cell1 		=	row.insertCell(1);
				var el1 		= 	document.createElement('input');
				el1.type 		= 	'text';
				el1.name 		= 	'minQty' + iteration;
				el1.id 			= 	'minQty' + iteration;
				el1.setAttribute('maxlength', '10');
				el1.setAttribute("onkeypress", "return checkQuote();");
				el1.setAttribute('class','input_field_medium validate[custom [integer],required]');
				cell1.appendChild(el1);
				el1.onblur=function(){calculateMaxChecks(iteration);};
				
				var cell9		=	row.insertCell(2);
				//cell9.id 		= 	'roomChargesCell'+iteration;
				var el9 		= 	document.createElement('input');
				el9.type 		= 	'text';
				el9.name 		= 	'maxQty' + iteration; 
				el9.id 			= 	'maxQty' + iteration;
				el9.setAttribute('maxlength', '10');
				el9.setAttribute("onkeypress", "return checkQuote();");
				//el9.value		= iteration;
				el9.setAttribute('class','input_field_medium validate[custom [integer],required]');
				//el9.style.display='none';
				cell9.appendChild(el9);
				//cell9.setAttribute('style','display:none;')
				el9.onblur=function(){calculateMaxCheck(iteration);};
				el9.onblur=function(){calculateMaxCheckss(iteration);};
				
				
				var cell5 		= 	row.insertCell(3);
				var el5 		= 	document.createElement('input');
				el5.type		= 	'text';
				el5.name 		= 	'fromDate' + iteration;
				el5.id 			= 	'fromDate' + iteration;
				el5.setAttribute("onkeypress", "return checkQuote();");
				el5.className ="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker";
		
				cell5.appendChild(el5);
				
				//To date
				var cell6 		=	row.insertCell(4);
				var el6 		= 	document.createElement('input');
				el6.type 		= 	'text';
				el6.name 		= 	'toDate' + iteration;
				el6.id 			= 	'toDate' + iteration;
				el6.setAttribute("onkeypress", "return checkQuote();");
				el6.className ="input_field_medium validate[custom[custdate],future[#fromDate"+iteration+"]] text-input datepicker";
				cell6.appendChild(el6);	
				
				//govind code cut and copied to here
				
				/* var cell7 = row.insertCell(5);
				var el7 = document.createElement('img');
				el7.name = 'del'+ iteration;
				el7.id =  iteration;
				el7.src="images/delete.png";				
				el7.onclick = function(event){
					deleteConditionRows(event.target.id)
				};
				cell7.appendChild(el7); */
				var cell7 = row.insertCell(5);
				var el7 = document.createElement('img');
				el7.name = 'del'+ iteration;
				el7.id =  iteration;
				if(iteration > 1){	
				el7.src="images/delete.png";				
				el7.onclick = function(event){
					deleteConditionRows(event.target.id)
				};
				}
				cell7.appendChild(el7);
				
				var cell8		=	row.insertCell(6);
				var el8 		= 	document.createElement('input');
				el8.type 		= 	'hidden';
				el8.name 		= 	'reOrderLevelId' + iteration;
				el8.id 			= 	'reOrderLevelId' + iteration;
				cell8.appendChild(el8);							
												
				document.saveForm.servicePackageRateTblLength.value	=	iteration;
				dynamicCal(iteration);
				$("#saveForm").validationEngine();
				
				var minQtyValue =  document.getElementById('minQty1').value ;
				var maxQtyValue =  document.getElementById('maxQty1').value ;
				//alert(minQtyValue);
				var tempMinQtyValue=0;
				var tempMaxQtyValue=0;
				
				if(iteration=="1"){
				 $("#storeId1").val('<%=user.getMasterStoreTbl().getStoreId()%>');
				 //$("#del1 option[value!='"+document.getElementById("storeId1").value+"']").attr("disabled","disabled");
				 if(document.getElementById("storeId1").value!=''){
                                        $("#storeId1 option[value='"+document.getElementById("storeId1").value+"']").attr("selected","selected");
                                        //$("#storeId1 option[value!='"+document.getElementById("storeId1").value+"']").attr("disabled","disabled");
                                        
                                }
				}	
				 
			}
		//}
			function checkingValidations(iteration){
				var len	=	document.getElementById("servicePackageRateTblLength").value;
				for(var i=parseInt(len);parseInt(i)>=1;i--) {
					for(var j=parseInt(i)-1;parseInt(j)>=1;j--){
						if(document.getElementById("storeId"+i).value == document.getElementById("storeId"+j).value){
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
									var skillsSelect = document.getElementById("storeId"+i);
									var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
									
									if(document.getElementById("reOrderLevelId"+i).value != "") {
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
				var len	=	document.getElementById("servicePackageRateTblLength").value;
				checkingValidations();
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
			function calculateMaxChecks(iteration) {
				//alert("======2");
				var minQtyValue = document.getElementById('minQty1').value;
				var maxQtyValue = document.getElementById('maxQty1').value;
				if (maxQtyValue === '') {
					return;
				}
				if (minQtyValue > maxQtyValue) {
					alert("Minimum Quantity cannot be greater than Maximum Quantity.");
					document.getElementById('minQty1').value = '';
				}
			}
			function calculateMaxCheckss(iteration) {
			var minQtyValue = document.getElementById('minQty1').value;
			var maxQtyValue = document.getElementById('maxQty1').value;
			minQtyValue = parseFloat(minQtyValue);
			maxQtyValue = parseFloat(maxQtyValue);
			if (minQtyValue > maxQtyValue) {
				alert("Minimum Quantity cannot be greater than Maximum Quantity.");
				document.getElementById('maxQty1').value = '';
			}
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
											document.getElementById('reOrderLevelId'+i).id		=	'reOrderLevelId' + j;
											document.getElementById('reOrderLevelId'+j).name		=	'reOrderLevelId' + j;
											document.getElementById('fromDate'+i).id			=	'fromDate' + j;
											document.getElementById('fromDate'+j).name			=	'fromDate' + j;
											document.getElementById('toDate' + i).id			=	'toDate' + j;
											document.getElementById('toDate' + j).name			=	'toDate' + j;
											
											document.getElementById('minQty' + i).id			=	'minQty' + j;
											document.getElementById('minQty' + j).name			=	'minQty' + j;
											
											document.getElementById('maxQty' + i).id			=	'maxQty' + j;
											document.getElementById('maxQty' + j).name			=	'maxQty' + j;
											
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

			//Detaching calender from the row.
			function reArangeId(num){ 
				$('#startDate'+num).datepicker("destroy");										
			}
			
			function loadValues() {
				<%	int k =1;	
					if(request.getAttribute("formBeanList") != null) {
							ArrayList<ReOrderLevelTbl> list  	=	(ArrayList<ReOrderLevelTbl>) request.getAttribute("formBeanList");
							Iterator it				=	list.iterator();
							while(it.hasNext()){
								form	=	(ReOrderLevelTbl)it.next(); 
								if(form!=null){		%>
									addConditionRows('update');
						<%			if(k==1){
										if(form.getMsMatServiceHeaderSpTbl()!=null) {  %>
											document.getElementById("materialServiceSpId").value	=	'<%=form.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>'
											document.getElementById("materialName").value			=	'<%=form.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>'
											document.getElementById("materialName").readOnly		=	true;
											document.getElementById("matClear").disabled		=	true;
											document.getElementById("materialServiceSpId").readOnly		=	true;
											
						<%				}
									}if(form.getReOrderLevelId()!=null) {%>
									$("#reOrderLevelId<%=k%>").val('<%=form.getReOrderLevelId()%>');
						<%		}
									if(form.getMasterStoreTbl()!=null) {  %>
										$("#storeId<%=k%> option[value='<%=form.getMasterStoreTbl().getStoreId()%>']").attr("selected","selected");
										<%-- $("#storeId<%=k%> option[value!='<%=form.getMasterStoreTbl().getStoreId()%>']").attr("disabled","disabled"); --%>
				<%					}if(form.getMinQty()!=null){  %>
										$("#minQty<%=k%>").val('<%=form.getMinQty()%>');
										<%-- document.getElementById("minQty<%=k%>").readOnly=true; --%>
				<%					}if(form.getMaxQty()!=null){  %>
										$("#maxQty<%=k%>").val('<%=form.getMaxQty()%>');
										<%--  document.getElementById("maxQty<%=k%>").readOnly=true; --%>
				<%					}if(form.getFromDate()!=null){  %>
										$("#fromDate<%=k%>").val('<%=sdf.format(form.getFromDate())%>');
									<%--	$('#fromDate<%=k%>').attr('readonly',true).datepicker("destroy");	--%>
				<%					}if(form.getToDate()!=null && !form.getToDate().equals("")){ 
										if(form.getToDate().before(curDate)){ %>
											<%-- $('#toDate<%=k%>').attr('readonly',true).datepicker("destroy"); --%>
				<%						} %>
										$("#toDate<%=k%>").val('<%=sdf.format(form.getToDate())%>');
				<%					} %>
										document.getElementById("<%=k%>").onclick=false;
										
					<%			k++;
								}
							}
						}else{ %>
							addConditionRows();
				<%		}%>
				
				//document.getElementById("materialName").readOnly		=	true;
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Re Order Level', 
			            message:  '<%=status%>', 
			            timeout:   4000 
			        });
			<%	}  %>
				loadValues();
					
			});
			
			function fullDelete(){
				var len	=	document.getElementById("servicePackageRateTblLength").value;
				document.getElementById('materialName').readOnly=false;			
				for(var i=1;parseInt(i)<=parseInt(len);i++) {
					document.getElementById("servicePackageRateTbl").deleteRow(1);
				}
				document.getElementById("servicePackageRateTblLength").value=0;	
			}
			
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#materialName" ).autocomplete({
					//alert('in');
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchIndentMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #materialServiceSpId").val( ui.item.id );
						$(" #materialName").val( ui.item.name );
						$(" #materialTypeID ").val( ui.item.matType );
						document.getElementById('materialServiceSpId').readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("materialName").value='';							
							document.getElementById("materialTypeID").value='';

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
					.append( "<a>" + item.id + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			function resetProcedureValue(){
				document.getElementById('materialServiceSpId').value="";
				document.getElementById('materialName').value="";
				document.getElementById('materialName').readOnly=false;
				
				//distressFieldsAddRow('');
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Create Reorder Level</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="createReOrderLevelAction.do" method="post">			
					<table width="100%" border="0">
						<tr>
							<td align="right">Material<span class="mandatory">*</span></td>
							<td><input type="text" id="materialName" name="materialName" class="input_field_mdropdown validate[required]" value=""/>
							<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetProcedureValue()"/></td>
							<td>Material Id <input type="text" id="materialServiceSpId" name="materialServiceSpId" class="input_field_medium" onkeypress="return checkQuote();"value=""/>
								<input type="hidden" id="materialTypeID" name="materialTypeID" value=""/>
																
							</td>
						</tr>
															
									
						<tr>
							<td colspan="6">
								<table width="100%" id="servicePackageRateTbl" border="0">
									<tr class="hder">
										<td  align="center">Store<span class="mandatory">*</span></td>
										<td  align="center">Min Qty<span class="mandatory">*</span></td>
										<td  align="center">Max Qty<span class="mandatory">*</span></td>
										<td  align="center">From Date<span class="mandatory">*</span></td>
										<td  align="center">To Date</td>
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
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateReOrderLevel');return checkingValidationsFirst();" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="fullDelete();loadValues();"/>
					<%				}
								} else {	%>
									
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveReOrderLevel');return checkingValidationsFirst();" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="servicePackageRateTblLength" name="servicePackageRateTblLength" value="0"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table> 
				</form>
			</div>
		</div>
	</body>