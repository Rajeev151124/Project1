<%@ page import="java.util.*"%>
<%@ page import="java.lang.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.text.DateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialTransferReturnItemTbl"%>
<%@ page import="com.cgsl.neura.bean.MaterialTransferReturnHeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.StoreUserAssignTbl"%>
<% Utility util = Utility.getInstance(); 
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	 TokenProcessor tp		=	TokenProcessor.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());%>
<jsp:useBean id="returnItemBean" class="com.cgsl.neura.bean.MaterialTransferReturnItemTbl" scope="page" />
<head>	<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Transfer', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
			});
		<%	if(request.getAttribute("returnMaterialPrintId")!=null && !request.getAttribute("returnMaterialPrintId").equals("")){
				String recId	=	request.getAttribute("returnMaterialPrintId").toString();%>
				printFile('<%=recId%>');
		<%	}%>
		
			function printFile(returnId){
				wind = window.open("Prints/MaterialTransferReturn"+returnId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			} 
		<%	if(request.getAttribute("returnMaterialApprovePrintId")!=null && !request.getAttribute("returnMaterialApprovePrintId").equals("")){
				String recId	=	request.getAttribute("returnMaterialApprovePrintId").toString();
				System.out.println("*****************************");
				String args[] =recId.split("-");
				String randomNo = args[1];
				recId =args[0];%>
				printFile1('<%=recId%>','<%=randomNo%>');
        <%}%>				
		
			
		function printFile1(returnId,randomNo){
			wind = window.open("Prints/"+randomNo+"MaterialTransferReturnApprove"+returnId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		} 
		
		
			function set(target){
					
				document.saveForm.dispatch.value=target;		
			}
			function checkValidation(target){
				var length = document.getElementById('matTblLength').value;
				if(length==0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Store To Store', 
						message:  'Please Add a Material For Return', 
						timeout:   2000 
					});
					return false;
				}else{
					var i;
					var uncheckedCount = 0;
					for(i=1;i<=parseInt(length);i++){
						if(document.getElementById('check'+i).checked){
							if(document.getElementById('returnQty'+i).value=="" || parseInt(document.getElementById('returnQty'+i).value==0)){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Return Store To Store', 
									message:  'Please enter return quantity.', 
									timeout:   2000 
								});
								return false;
							}
						}else{
							//alert("hi");
							$('#returnQty'+i).removeClass("validate[required,custom[onlyNumbers]]");
							uncheckedCount++;
						}
					}
					if(uncheckedCount>0 && uncheckedCount==length){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Return Store To Store', 
							message:  'Please check atleast one row.', 
							timeout:   2000 
						});
						return false;
					}
					if(target=='disapproveReturnStoreToStore'){
						$('#approvedRemarks').removeClass("validate[required]");
					}
					
					var flag = $("#saveForm").validationEngine('validate');
					if(flag){
						$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
					    $('.addPointerEvents').removeClass('pointerEvents');
					     }, 3000);
						document.saveForm.dispatch.value=target;		
						$('#saveForm').trigger('submit');
					}
				}
			}
			
			
			function disableMenuItems(){
				if(document.getElementById("toStore").value!=''){
					$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("selected","selected");
					$("#toStore option[value!='"+document.getElementById("toStore").value+"']").attr("disabled","disabled");
				}else if(document.getElementById("fromStore").value!=''){
					$("#fromStore option[value='"+document.getElementById("fromStore").value+"']").attr("selected","selected");
					$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				}
			}
			
			$(function() {
				autocompleteFun();
				
			});
			function resetAutocomplete() {
    const matTblLength = parseInt(document.getElementById("matTblLength").value);
    const toStoreElement = document.getElementById("toStore");
    const firstSelectedStoreIdElement = document.getElementById("firstSelectedStoreId");
    if (matTblLength === 0) {
        $("#material").autocomplete("destroy");
        autocompleteFun();
        firstSelectedStoreIdElement.value = toStoreElement.value;
        toStoreElement.disabled = false;
    } else {
        jQuery.blockUI({ 
            theme: true, 
            title: 'Return Store To Store', 
            message: 'You cannot change the store after adding material.', 
            timeout: 2500 
        });
        toStoreElement.value = firstSelectedStoreIdElement.value;
        toStoreElement.disabled = true;
    }
}
			function autocompleteFun(){
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#material" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchMaterialsForReturnStoreToStore&toStoreId="+document.getElementById("toStore").value+"&fromStoreId="+document.getElementById("fromStore").value,
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
						},		
					select: function( event, ui ) {
						$(" #material ").val( ui.item.id );
						$(" #materialId ").val( ui.item.id );
						$(" #materialDesc ").val( ui.item.name );
						$(" #issueItemId ").val( ui.item.issueItemId );
						$(" #issuedQty ").val( ui.item.issuedQty );
						$(" #batchNo ").val( ui.item.batchNo );
						$(" #expDate ").val( ui.item.expiryDate );
						$(" #qtyOnHand ").val( ui.item.availableQty );
						$(" #returnQty ").val( ui.item.returnQty );
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("material").value='';
							document.getElementById("materialId").value='';
							document.getElementById("materialDesc").value='';
							document.getElementById("issueItemId").value='';
							document.getElementById("issuedQty").value='';
							document.getElementById("batchNo").value='';
							document.getElementById("expDate").value='';
							document.getElementById("qtyOnHand").value='';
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
					.append( "<a>" + item.id + " - " + item.name +" - "+item.issuedQty+" - "+ item.batchNo +" - "+item.issuedDate+"</a>" )
					.appendTo( ul );
					
				};
			}
			
			function resetServiceValues(){
				document.getElementById("material").value='';
				document.getElementById("material").readOnly=false;
				document.getElementById("materialId").value='';
				document.getElementById("materialDesc").value='';
				document.getElementById("issuedQty").value='';
				document.getElementById("issueItemId").value='';
				document.getElementById("batchNo").value='';
				document.getElementById("expDate").value='';
				document.getElementById("qtyOnHand").value='';
			}
			
			$('#add').live('click', function (event){
				if(document.getElementById("material").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Transfer Issue', 
						message:  'Please Select Material', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("fromStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Transfer Issue', 
						message:  'Please select From Store', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("toStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Transfer Issue', 
						message:  'Please select To Store', 
						timeout:   2000 
					});
					return false;
				}else{
					if(document.getElementById("matTblLength").value != 0){
						var length = document.getElementById('matTblLength').value;
						var issueItemId	=	document.getElementById("issueItemId").value;
						var i;
						for(i=1;i<=parseInt(length);i++){
							var issueItemId1	=	document.getElementById('issueItemId'+i).value
							if(issueItemId==issueItemId1){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Return Store To Store', 
									message:  'Record Already Exists', 
									timeout:   2000 
								});
								//document.getElementById("material").value	=	"";
								//document.getElementById('material').readOnly=false;
								resetServiceValues();
								return false;
							}
						}
					}
					addRowToMaterialTable1($("#materialId").val(),$("#materialDesc").val(),$("#issueItemId").val(),$("#issuedQty").val(),$("#batchNo").val(),$("#expDate").val(),$("#qtyOnHand").val(), $("#returnQty").val());
				}
				
			});
			function addRowToMaterialTable1(matId,desc,issueItemId,issuedQty,batchNo,expDate,qtyOnHand, returnQty){
				var tbl 		= document.getElementById('materialTbl');
				var iteration	= tbl.rows.length;	
				var row = tbl.insertRow(iteration);
				
				 var cell6		= 	row.insertCell(0);
				 var el6		= 	document.createElement('input');
				 el6.type		=	'checkbox';
				 el6.name 		= 	'check' + iteration;
				 el6.id 		= 'check'+ iteration;
				 el6.checked 	= true;
				 //el6.onclick= function(){calculateCheckedRowCount(iteration)};
				 cell6.appendChild(el6);
				
				var cell0 = row.insertCell(1);
				var el0=document.createElement("div");
				el0.id="materialName1h"+iteration;
				el0.name="materialName1h"+iteration;
				var textNode = document.createTextNode(matId);
				el0.appendChild(textNode);
				
				var el0h = document.createElement('input');
				el0h.type="hidden";
				el0h.id="materialId"+ iteration;
				el0h.name="materialId"+ iteration;
				el0h.value=matId;
				cell0.appendChild(el0h);
				
				var el1h = document.createElement('input');
				el1h.type="hidden";
				el1h.id="issueItemId"+ iteration;
				el1h.name="issueItemId"+ iteration;
				el1h.value=issueItemId;
				cell0.appendChild(el1h);
				
				var el2h = document.createElement('input');
				el2h.type = 'hidden';
				el2h.name = 'transferReturnItemId' + iteration;
				el2h.id = 'transferReturnItemId' + iteration;
				el2h.value='';
				cell0.appendChild(el2h);
				
				cell0.appendChild(el0);
				
				var cell1 = row.insertCell(2);
				var el1=document.createElement("div");
				el1.id="materialDesc1h"+iteration;
				el1.name="materialDesc1h"+iteration;
				var textNode = document.createTextNode(desc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				
				var cell4 = row.insertCell(3);
				var el4=document.createElement("div");
				el4.id="batchNo"+iteration;
				el4.name="batchNo"+iteration;
				var textNode = document.createTextNode(batchNo);
				el4.appendChild(textNode);
				cell4.appendChild(el4);
				
				var cell5 = row.insertCell(4);
				var el5=document.createElement("div");
				el5.id="expDate"+iteration;
				el5.name="expDate"+iteration;
				var textNode = document.createTextNode(expDate);
				el5.appendChild(textNode);
				cell5.appendChild(el5);
				
				var cell3 = row.insertCell(5);
				var el3=document.createElement("div");
				el3.id="issuedQty"+iteration;
				el3.name="issuedQty"+iteration;
				var textNode = document.createTextNode(issuedQty);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
				
				var cell4 = row.insertCell(6);
				var el3=document.createElement("div");
				el3.id="qtyOnHandDiv"+iteration;
				el3.name="qtyOnHandDiv"+iteration;
				var textNode = document.createTextNode(qtyOnHand);
				el3.appendChild(textNode);
				var el3h = document.createElement('input');
				el3h.type="hidden";
				el3h.id="qtyOnHand"+ iteration;
				el3h.name="qtyOnHand"+ iteration;
				el3h.value=qtyOnHand;
				cell4.appendChild(el3h);
				cell4.appendChild(el3);
				
				var cell5 = row.insertCell(7);
				var el5=document.createElement("input");
				el5.type = 'text';
				el5.id="returnQty"+iteration;
				el5.name="returnQty"+iteration;
				el5.setAttribute('class', 'input_field_medium validate[required,custom[onlyNumbers]]');
                el5.onkeypress = function(event) {
                var char = String.fromCharCode(event.which);
                if (!/[\d]/.test(char) || this.value.length >= 10) {
                event.preventDefault(); 
                }
                };
                if(returnQty != "")
					el5.value=returnQty; 
                else
                	el5.value=issuedQty; 
				el5.onblur = function(){checkValidationForReturnQty(iteration)};
				cell5.appendChild(el5);
				
				var el3h382 = document.createElement('input');
				el3h382.type="hidden";
				el3h382.id="returnQtyRes"+ iteration;
				el3h382.name="returnQtyRes"+ iteration;
				el3h382.value=returnQty;
				cell5.appendChild(el3h382);
				
				/*var cell9 = row.insertCell(8);
				var el9 = document.createElement('img');
				el9.id = iteration;
				el9.name = 'del'+iteration;
				el9.src="images/delete.png";
				el9.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
				cell9.appendChild(el9);*/
				document.getElementById("matTblLength").value=iteration;
				resetServiceValues();
				
			}
			function deleteRecordFromMaterialTable(event) {
				var index= event;
				//alert(index);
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
								var tbl 		= 	document.getElementById('materialTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("materialTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('materialName1h' + i).id			=	'materialName1h' + j;
											document.getElementById('materialName1h' + j).name			=	'materialName1h' + j;
											document.getElementById('materialId' + i).id				=	'materialId' + j;
											document.getElementById('materialId' + j).name				=	'materialId' + j;
											
											document.getElementById('materialDesc1h' + i).id			=	'materialDesc1h' + j;
											document.getElementById('materialDesc1h' + j).name			=	'materialDesc1h' + j;
											document.getElementById('issueItemId' + i).id				=	'issueItemId' + j;
											document.getElementById('issueItemId' + j).name				=	'issueItemId' + j;
											
											document.getElementById('batchNo' + i).id					=	'batchNo' + j;
											document.getElementById('batchNo' + j).name					=	'batchNo' + j;
											document.getElementById('expDate' + i).id					=	'expDate' + j;
											document.getElementById('expDate' + j).name					=	'expDate' + j;
											
											document.getElementById('issuedQty' + i).id					=	'issuedQty' + j;
											document.getElementById('issuedQty' + j).name				=	'issuedQty' + j;
											
											document.getElementById('qtyOnHandDiv' + i).id				=	'qtyOnHandDiv' + j;
											document.getElementById('qtyOnHandDiv' + j).name			=	'qtyOnHandDiv' + j;
											document.getElementById('qtyOnHand' + i).id					=	'qtyOnHand' + j;
											document.getElementById('qtyOnHand' + j).name				=	'qtyOnHand' + j;
											
											document.getElementById('returnQty' + i).id					=	'returnQty' + j;
											document.getElementById('returnQty' + j).name				=	'returnQty' + j;
											
											document.getElementById(i).id								=	j;
											document.getElementById(j).name								=	'del' + j;
											document.getElementById(j).onclick							=	function(event){deleteRecordFromMaterialTable(event.target.id)};
										}(i));
									}
									document.getElementById('matTblLength').value						=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('matTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromMaterialTable(event.target.id)};
							}
						}
					});
			}
			function checkValidationForReturnQty(i){
				var issuedQty = document.getElementById('issuedQty'+i).innerHTML;
				var returnQty = document.getElementById('returnQty'+i).value;
				var qtyOnHand = document.getElementById('qtyOnHandDiv'+i).innerHTML;
				var returnQtyRes = document.getElementById('returnQtyRes'+i).value;
				if( (parseInt(issuedQty)<parseInt(returnQty)) || (returnQtyRes != "" && parseInt(returnQtyRes)<parseInt(returnQty)) || (parseInt(qtyOnHand)<parseInt(returnQty))){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Return Store To Store', 
						message:  'Return quantity should be less than issued/available quantity', 
						timeout:   2000 
					});
					document.getElementById('returnQty'+i).value = "";
				}
			}
			
			/*function calculateCheckedRowCount(i){
				var matTblLength = document.getElementById("matTblLength").value;
				var count = document.getElementById('checkedRowCount').value;
				if(document.getElementById('check'+i).checked){
					count = parseInt(count)+1;
					if(matTblLength==count){
						document.getElementById("checkboxall").checked=true;
					}
				}else{
					count = parseInt(count)-1;
					document.getElementById("checkboxall").checked=false;
				}
				document.getElementById('checkedRowCount').value = count
			}*/
			
			function disableMenuItems1(){
				if(document.getElementById("fromStore").value!=''){
					$("#fromStore option[value='"+document.getElementById("fromStore").value+"']").attr("selected","selected");
					$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
					<%
					
		HttpSession userses2		=	request.getSession(false);
		UserProfilesTbl userr2	=	(UserProfilesTbl)userses2.getAttribute("LoginDetails");
					ArrayList adda=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",userr2.getUserId().toString()); 
					if(adda!=null && adda.size()>0){
						
						Iterator it = adda.iterator();
						while(it.hasNext()){
							StoreUserAssignTbl test = (StoreUserAssignTbl)it.next();%>
							
							$("#fromStore option[value='"+<%=test.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
				}else if(document.getElementById("toStore").value!=''){
					$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("selected","selected");
					$("#toStore option[value!='"+document.getElementById("toStore").value+"']").attr("disabled","disabled");
				}
			}
			function disableMenuItems2(){
				$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				<%
					
		
					ArrayList adda1=util.tableDetails("StoreUserAssignTbl","userProfilesTbl.userId",user.getUserId().toString()); 
					if(adda1!=null && adda1.size()>0){
						
						Iterator it1 = adda1.iterator();
						while(it1.hasNext()){
							StoreUserAssignTbl test1 = (StoreUserAssignTbl)it1.next();%>
							
							$("#fromStore option[value='"+<%=test1.getMasterStoreTbl().getStoreId()%>+"']").attr("disabled",false);
					
					<%	}
					}
					%>
			}
	function loadValues() {
	
	<%	Integer userStoreId			=	0;
		String userName = "";
		HttpSession userses		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
		if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
			userStoreId 			=	userr.getMasterStoreTbl().getStoreId();
			userName = userr.getUserName();
		}
		if(request.getAttribute("returnItemBean") != null && !request.getAttribute("returnItemBean").equals("")) {
			ArrayList<MaterialTransferReturnItemTbl> itemBean = (ArrayList<MaterialTransferReturnItemTbl>)request.getAttribute("returnItemBean");
			int ep = 1;
			for(MaterialTransferReturnItemTbl itemTbl : itemBean) {
				if(ep==1 && itemTbl!=null && itemTbl.getMaterialTransferReturnHeaderTbl()!=null){
					if(itemTbl.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByFromStoreId()!=null){%>
						$("#approvedByRow").show();
						$("#approvedBy").val('<%=userName%>');
						$("#approvedRemarksRow").show();
						document.getElementById("titletxt").innerHTML = '<h3>Return Store To Store Approval</h3>';
						$("#fromStore option[value='<%=itemTbl.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByFromStoreId().getStoreId()%>']").attr("selected",true);
						$("#fromStore option[value!='<%=itemTbl.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByFromStoreId().getStoreId()%>']").attr("disabled","disabled");
				<%	}if(itemTbl.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByToStoreId()!=null){%>
						$("#toStore option[value='<%=itemTbl.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByToStoreId().getStoreId()%>']").attr("selected",true);
						$("#toStore option[value!='<%=itemTbl.getMaterialTransferReturnHeaderTbl().getMasterStoreTblByToStoreId().getStoreId()%>']").attr("disabled","disabled");
				<%	}if(itemTbl.getMaterialTransferReturnHeaderTbl().getTransferReturnHeaderId()!=null){%>
						document.getElementById("transferReturnHeaderId").value=	'<%=itemTbl.getMaterialTransferReturnHeaderTbl().getTransferReturnHeaderId()%>';
				<%	}if(itemTbl.getMaterialTransferReturnHeaderTbl().getGeneratedBy()!=null){%>
						document.getElementById("loginBy").value		=	'<%=itemTbl.getMaterialTransferReturnHeaderTbl().getGeneratedBy()%>';
				<%	}if(itemTbl.getMaterialTransferReturnHeaderTbl().getRemarks()!=null){%>
						document.getElementById("returnRemarks").value		=	`<%=itemTbl.getMaterialTransferReturnHeaderTbl().getRemarks()%>`;
				<%	}
				}%> 
				addRowToMaterialTable1('','','','','','');
				document.getElementById('matTblLength').value='<%=ep%>';
				document.getElementById("transferReturnItemId<%=ep%>").value = '<%=itemTbl.getTransferReturnItemId()%>';
			<%	if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl()!=null ) {%>
					document.getElementById("materialName1h<%=ep%>").innerHTML = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
					document.getElementById("materialDesc1h<%=ep%>").innerHTML = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
					document.getElementById("materialId<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
			<%	}if(itemTbl!=null && itemTbl.getMaterialTransferIssueItemTbl()!=null ) {%>
					document.getElementById("issueItemId<%=ep%>").value = '<%=itemTbl.getMaterialTransferIssueItemTbl().getTransferIssueItemId()%>';
				<%	if(itemTbl!=null && itemTbl.getMaterialTransferIssueItemTbl().getBatchNo()!=null ) {%>
						document.getElementById("batchNo<%=ep%>").innerHTML = '<%=itemTbl.getMaterialTransferIssueItemTbl().getBatchNo()%>';
				<%	}if(itemTbl!=null && itemTbl.getMaterialTransferIssueItemTbl().getExpiryDate()!=null ) {%>
						document.getElementById("expDate<%=ep%>").innerHTML = '<%=sdf.format(itemTbl.getMaterialTransferIssueItemTbl().getExpiryDate())%>';
				<%	}if(itemTbl!=null && itemTbl.getMaterialTransferIssueItemTbl().getIssuedQty()!=null ) {%>
						document.getElementById("issuedQty<%=ep%>").innerHTML = '<%=itemTbl.getMaterialTransferIssueItemTbl().getIssuedQty()%>';
				<%	}if(itemTbl!=null && itemTbl.getQtyOnHand()!=null ) {%>
						document.getElementById("qtyOnHandDiv<%=ep%>").innerHTML = '<%=itemTbl.getQtyOnHand()%>';
						document.getElementById("qtyOnHand<%=ep%>").value = '<%=itemTbl.getQtyOnHand()%>';
				<%	}if(itemTbl!=null && itemTbl.getReturnRequestQty()!=null ) {%>
						document.getElementById("returnQty<%=ep%>").value = '<%=itemTbl.getReturnRequestQty()%>';
						document.getElementById("returnQty<%=ep%>").readOnly = true;
				<%	}%>
			<%	}
				ep++;%>
		<%	}%>
			
	<%	}else{
			if(userStoreId!= null && userStoreId>0) { %>	
				$("#fromStore").val('<%=userStoreId%>');
				$("#toStore option[value='<%=userStoreId%>']").attr("disabled","disabled");
				$("#loginBy").val('<%=userName%>');
				disableMenuItems1();
		<%	}else{%>
		disableMenuItems2();
		<%}
		}%>
		
	}
	
	/*function addRowToMaterialTable(){
		var mlastRow=document.getElementById('materialTbl').rows.length-1;
		var tbl = document.getElementById('materialTbl');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder');
		if(mlastRow==-1) {
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode('Check');
			cell1.className	=	"hder";
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Material ID');
			cell2.className	=	"hder";
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode('Description');
			cell3.className	=	"hder";
			cell3.appendChild(textNode);
			
			var cell4 = row.insertCell(3);
			var textNode = document.createTextNode('Batch No.');
			cell4.className	=	"hder";
			cell4.appendChild(textNode);
			
			var cell5 = row.insertCell(4);
			var textNode = document.createTextNode('Expiry Date');
			cell5.className	=	"hder";
			cell5.appendChild(textNode);
			
			var cell6 = row.insertCell(5);
			var textNode = document.createTextNode('Issued Qty');
			cell6.className	=	"hder";
			cell6.appendChild(textNode);
			
			var cell7 = row.insertCell(6);
			var sp2 = document.createElement("span");
			sp2.className="mandatory";
			var sptxt2 = document.createTextNode("*");
			sp2.appendChild(sptxt2);
			var textNode = document.createTextNode('Return Qty');
			cell7.className	=	"hder";
			cell7.appendChild(textNode);
			cell7.appendChild(sp2);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('matTblLength').value=iteration;
		if(mlastRow>=0) {
			var cell11		= 	row.insertCell(0);
			var sp1		= 	document.createElement('input');
			sp1.type		=	'checkbox';
			sp1.name 		= 	'check' + iteration;
			sp1.id 		=	'check'+ iteration;
			sp1.onclick	= function(){calculateCheckedRowCount(iteration)};
			cell11.appendChild(sp1);
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el0h = document.createElement('input');
			el0h.type = 'hidden';
			el0h.name = 'transferReturnItemId' + iteration;
			el0h.id = 'transferReturnItemId' + iteration;
			cell1.appendChild(el0h);
			
			var el1 = document.createElement('input');
			el1.type = 'text';
			el1.name = 'materialID' + iteration;
			el1.id = 'materialID' + iteration;
			el1.readOnly = true;
			el1.setAttribute('class','validate[required] ');
			cell1.appendChild(el1); 
			// create a new cell  --2
			var cell2 = row.insertCell(2);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'materialDesc' + iteration;
			el2.id = 'materialDesc' + iteration;
			el2.setAttribute('class','validate[required] ');
			el2.readOnly = true;
			cell2.appendChild(el2); 
			// create a new cell  --3
			var cell5 = row.insertCell(3);
			var el5 = document.createElement('input');
			el5.type = 'text';
			el5.name = 'batchNo' + iteration;
			el5.id = 'batchNo' + iteration;
			el5.setAttribute('class','validate[required] ');
			el5.readOnly = true;
			cell5.appendChild(el5); 
			
			// create a new cell  --4
			var cell3 = row.insertCell(4);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'expiryDate' + iteration;
			el3.id = 'expiryDate' + iteration;
			el3.setAttribute('class','validate[required] ');
			el3.readOnly = true;
			cell3.appendChild(el3);
			
			// create a new cell  --5
			var cell4 = row.insertCell(5);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'issuedQuantity' + iteration;
			el4.id = 'issuedQuantity' + iteration;
			el4.setAttribute('class','validate[required]');
			el4.readOnly = true;
			cell4.appendChild(el4); 
			// create a new cell  --5
			var cell4 = row.insertCell(6);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'returnQuantity' + iteration;
			el4.id = 'returnQuantity' + iteration;
			el4.setAttribute('class','validate[required]');
			el4.readOnly = true;
			cell4.appendChild(el4); 
		}
    }*/
	
	function allCheckBox(){
		var matTblLength = document.getElementById("matTblLength").value;
		for(var i=1;i<=matTblLength;i++){
			if(document.getElementById("checkboxall").checked){
				document.getElementById("check"+i).checked=true;
				//calculateCheckedRowCount(i);
			}else{
				document.getElementById("check"+i).checked=false;
				//calculateCheckedRowCount(i);
			}
		}
	}
			
	function Timer(){
		 document.getElementById("toStoreClearButton").click();
	}
	
	function storefunnction(){
		if(document.getElementById("toStore").value==""){
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Return Store To Store', 
				 message:  "Please select ToStore",
				timeout:   2500 
			});
		}
	}
	function restrictEnter(event) {
	    if (event.key === 'Enter' || event.keyCode === 13) {
	        return false; // Prevents Enter key action
	    }
	    storefunnction(); // Call your existing function
	}
			
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Return Store To Store</h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="returnStoretoStoreAction.do" method="post" > 
					<table width="100%" border="0">
						<tr>
							<td width="50%" align="right"> Requested by From Sub-Store<span class="mandatory">*</span></td>
							<td>
								<select name="fromStore" id="fromStore" class=" input_field_ldropdown validate[required]" >
									<option value="">Select</option>
								 <% try {	    
												Hashtable ht		= 	util.getStoreList();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												Integer id			=	0;
												int locId1 = 	0;
                                                int storeId			=	0;
												String desc			=	"";
												 if(userr.getMasterLocationTbl() != null) {
											locId1			=	userr.getMasterLocationTbl().getLocationId();
											ht			=	util.getStroesByLocation(locId1);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}   
										
												if(listOfIds != null){for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == storeId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
									  		}
										}
                                         ht.clear();
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
									
								</select>
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right"> To Sub-Store<span class="mandatory">*</span></td>
							<td>
								<select name="toStore" id="toStore" class=" input_field_ldropdown validate[required]" onchange="resetAutocomplete()">
									<option value="">Select</option>
									 <% try {	    
												Hashtable ht		= 	util.getFromStore();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String  id			=   "";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
													id 				= listOfIds.get(i).toString();
													desc 			= 	ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc%></option>
								<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
								 
								</select>
								<a href="returnStoretoStore.do" id='toStoreClearButton'><input type="button" value="Clear"></a>
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right"> Date - Time </td>
						<% 	Date d= new Date();
							SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
							String currDate=sdf1.format(d);	%>
							<td>
								<input type="text" id="date" size="11" name="date" value="<%=currDate%>" class="input_field_medium" readonly="true"/>
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right" >Material<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="material" name="material"  class="input_field_medium"  onkeypress="return restrictEnter(event);" value=""/>
								<input type="hidden" id="materialId" name="materialId" />
								<input type="hidden" id="materialDesc" name="materialDesc" />
								<input type="hidden" id="issueItemId" name="issueItemId" />
								<input type="hidden" id="issuedQty" name="issuedQty" />
								<input type="hidden" id="expDate" name="expDate" />
								<input type="hidden" id="batchNo" name="batchNo" />
								<input type="hidden" id="qtyOnHand" name="qtyOnHand" />
								<input type="hidden" id="returnQty" name="returnQty" />
								<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues()"/>
								<%	if(request.getAttribute("returnItemBean")!=null){%>
								      <input type="button" id="add" name="add" value="Add" disabled />
								<%}else{%>
									<input type="button" id="add" name="add" value="Add" />
								<%}%>
							</td>
						</tr>
						<tr>
						   <td width="50%" align="right" >Return Request By<span class="mandatory">*</span></td>
							<td><input type="text" id="loginBy" size="11" name="loginBy" class="input_field_medium" readonly="true"/></td>
						</tr>
						<tr id="approvedByRow" style="display:none">
						   <td width="50%" align="right" >Return Approved By<span class="mandatory">*</span></td>
							<td><input type="text" id="approvedBy" size="11" name="approvedBy" class="input_field_medium" readonly="true"/></td>
						</tr>
						<tr>
							<td width="50%" align="right">Remarks</td>
							<td>
							<textarea id="returnRemarks" name="returnRemarks" rows="2" cols="30" class=" input_field_ldropdown validate[optional]" ></textarea>
							</td>
						</tr>
						<tr id="approvedRemarksRow" style="display:none">
							<td width="50%" align="right">Approved Remarks<span class="mandatory">*</span></td>
							<td>
							<textarea id="approvedRemarks" name="approvedRemarks" rows="2" cols="30" class=" input_field_large validate[required]" ></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="materialTbl" width="100%">
									<thead>
										<tr class="hder" >
											<th width="8%">Check All<input type="checkbox" id="checkboxall" name="checkboxall" value="" onclick='allCheckBox();'></th>
											<th>Material ID</th>
											<th>Description</th>
											<th>Batch No.</th>
											<th>Expiry Date</th>
											<th>Issued Qty.</th>
											<th>Quantity On Hand</th>
											<th>Return Qty.<span class="mandatory">*</span></th>
										<!--	<th>Delete</th> -->
										</tr>
									</thead>
									<input name="matTblLength" id="matTblLength" type="hidden" value="0" />
								</table>
							</td>
						</tr>	
					</table>
				    <table width="100%">
						<tr>
							<th class="tblFooters" align="right"  colSpan="5">
							<%	if(request.getAttribute("returnItemBean")!=null){%>
									<input name="approve" type="submit" id="approve" value="Approve" class="addPointerEvents" onClick="return checkValidation('approveReturnStoreToStore');" />
									<input name="disApprove" type="submit" id="disApprove" value="Dis Approve" onClick="return checkValidation('disapproveReturnStoreToStore');" />
							<%	}else{%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents"  onClick="return checkValidation('returnStoreToStore');" />
							<%	}%>
								
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="firstSelectedStoreId" id="firstSelectedStoreId"/>
								<input type="hidden" name="transferReturnHeaderId" id="transferReturnHeaderId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								
							</th>
						</tr>
					</table>
				</form>
			</div>
			</div>
		</body>
	</html>
