<%@ page import="java.util.*"%>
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
<%@ page import="com.cgsl.neura.bean.IndentIssueItemTbl"%>
<%@ page import="com.cgsl.neura.bean.IndentItemTbl"%>
<% Utility util = Utility.getInstance();
HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<IndentIssueItemTbl> issueItemList = null;
	ArrayList<IndentItemTbl> itemList = null;	
 %>

    <head>	
	     <style>
	 	.pointerEvents{
			pointer-events:none !important;
			}
	</style>
    	<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script>
		
				$(document).ready(function() {
					// binds form submission and fields to the validation engine
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%		if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Save Indent', 
				            message:  '<%=status%>', 
				            timeout:   2000 
				        });
			<%		}	%>		
					loadValues();
				});
				
			
		
			function GetValueFromChild(myValue){
				document.getElementById('patientId').value=myValue;
				document.getElementById('patientId').focus(); 
			}

			function PopupCenter(pageURL, title,w,h,criteria) {
				if(document.getElementById("fromStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Save Indent', 
						message:  'Select From Store First', 
						timeout:   2000 
					});
				}else if(document.getElementById("toStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Save Indent', 
						message:  'Select To Store First', 
						timeout:   2000 
					});
				}else{
					var pageURL		=	""+pageURL+"?criteria="+criteria;
					var left 		= 	(screen.width/2)-(w/2)+85;
					var top 		= 	(screen.height/2)-(h/2)-32;
					var targetWin 	= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
					targetWin.focus();
				}	
			}
			
			function closeForm(){
				window.opener.location.reload();
				self.close();
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			function getUOM(materialId,itr){
				$.ajax({
						type: "POST",
						url: "indentWLAction.do?dispatch=getUOM&materialId="+materialId,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById('UOM1h'+itr).innerHTML=data.uomDesc;
									document.getElementById('UOM'+itr).value=data.uom;
								});
							}
						}
					});
			}
			
			
			function deleteRecordFromMaterialTable(event) {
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
								var tbl 		= 	document.getElementById('materialTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("materialTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											//console.log("=====>J  Value "+j);
											document.getElementById('check' + i).id			=	'check' + j;
											document.getElementById('check' + j).name			=	'check' + j;
											
											document.getElementById('materialName1h' + i).id			=	'materialName1h' + j;
											document.getElementById('materialName1h' + j).name			=	'materialName1h' + j;
											document.getElementById('materialName' + i).id				=	'materialName' + j;
											document.getElementById('materialName' + j).name			=	'materialName' + j;
											
											document.getElementById('materialDesc1h' + i).id			=	'materialDesc1h' + j;
											document.getElementById('materialDesc1h' + j).name			=	'materialDesc1h' + j;
											document.getElementById('materialDesc' + i).id				=	'materialDesc' + j;
											document.getElementById('materialDesc' + j).name			=	'materialDesc' + j;
											
											document.getElementById('UOM1h' + i).id						=	'UOM1h' + j;
											document.getElementById('UOM1h' + j).name					=	'UOM1h' + j;
											document.getElementById('UOM' + i).id						=	'UOM' + j;
											document.getElementById('UOM' + j).name						=	'UOM' + j;
											
											/*document.getElementById('batch1' + i).id					=	'batch1' + j;
											document.getElementById('batch1' + j).name					=	'batch1' + j;
											document.getElementById('batch' + i).id						=	'batch' + j;
											document.getElementById('batch' + j).name					=	'batch' + j;*/
											document.getElementById('quantOnHand' + i).id				=	'quantOnHand' + j;
											document.getElementById('quantOnHand' + j).name			=	'quantOnHand' + j;
											document.getElementById('quantOnHand1' + i).id				=	'quantOnHand1' + j;
											document.getElementById('quantOnHand1' + j).name			=	'quantOnHand1' + j;
											/* document.getElementById('matPlant' + i).id					=	'matPlant' + j;
											document.getElementById('matPlant' + j).name				=	'matPlant' + j; */
											document.getElementById('matPlant' + i).id				=	'matPlant' + j;
											document.getElementById('matPlant' + j).name				=	'matPlant' + j;
											
											document.getElementById('reqdQuant' + i).id					=	'reqdQuant' + j;
											document.getElementById('reqdQuant' + j).name				=	'reqdQuant' + j;
											
											//document.getElementById('remarks' + i).id					=	'remarks' + j;
										//	document.getElementById('remarks' + j).name					=	'remarks' + j;
											
											document.getElementById(i).id								=	j;
											document.getElementById(j).name								=	'del' + j;
											document.getElementById(j).onclick							=	function(event){deleteRecordFromMaterialTable(event.target.id)};
										}(i));
									}
									document.getElementById('matTblLength').value					=	length-2;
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
			
			function checkTableLength(){
				if(document.getElementById('matTblLength').value==0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Save Indent', 
						message:  'Please Add a Material For Creation of Indent', 
						timeout:   2000 
					});
					return false;
				}else{
					return true;
				}
			}
			function disableMenuItems1(){
				if(document.getElementById("fromStore").value!=''){
					$("#fromStore option[value='"+document.getElementById("fromStore").value+"']").attr("selected","selected");
					$("#fromStore option[value!='"+document.getElementById("fromStore").value+"']").attr("disabled","disabled");
				}else if(document.getElementById("toStore").value!=''){
					$("#toStore option[value='"+document.getElementById("toStore").value+"']").attr("selected","selected");
					$("#toStore option[value!='"+document.getElementById("toStore").value+"']").attr("disabled","disabled");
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
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#material" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchIndentMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #material ").val( ui.item.id );
						$(" #materialD ").val( ui.item.name );
						$(" #materialTypeID ").val( ui.item.matType );
						document.getElementById("material").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("material").value='';
							document.getElementById("materialD").value='';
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
			
			function resetServiceValues(){
				document.getElementById("material").value='';
				document.getElementById("material").readOnly=false;
				document.getElementById("materialD").value='';
				document.getElementById("materialTypeID").value='';
			}
			
			
			$('#add').live('click', function (event){
				console.log("dsfsdf");
				if(document.getElementById("material").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Indent Creation', 
						message:  'Please Select Material', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("fromStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Indent Creation', 
						message:  'Please select From Store', 
						timeout:   2000 
					});
					return false;
				} else if(document.getElementById("toStore").value==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Indent Creation', 
						message:  'Please select To Store', 
						timeout:   2000 
					});
					return false;
				}else{
					if(document.getElementById("matTblLength").value != 0){
						var length = document.getElementById('matTblLength').value;
						var matid	=	document.getElementById("material").value;
						var i;
						for(i=1;i<=parseInt(length);i++){
							var materialId	=	document.getElementById('materialName'+i).value
							if(matid==materialId){
								jQuery.blockUI( { 
								theme:     true, 
								title:    'Indent Creation', 
								message:  'Record Already Exists', 
								timeout:   2000 
								});
								document.getElementById("material").value	=	"";
								document.getElementById('material').readOnly=false;
								return false;
							}
						}
					}
					if(document.getElementById("toStore").value=="MG02"){
						if(document.getElementById("materialTypeID").value!="ZGEN"){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Indent Creation', 
								message:  'This Material cannot be indented from This store', 
								timeout:   2000 
							});
							return false;
						}
					}else if(document.getElementById("toStore").value=="MG01"){
						if(document.getElementById("materialTypeID").value=="ZGEN"){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Indent Creation', 
								message:  'This Material cannot be indented from This store', 
								timeout:   2000 
							});
							return false;
						}
					}
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForStoS&material="+document.getElementById("material").value+"&store="+document.getElementById("fromStore").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									addRowToMaterialTable1(data,document.getElementById("materialD").value);
									resetServiceValues();
								});
							}else{
								addRowToMaterialTableIfNoStock(document.getElementById("material").value,document.getElementById("materialD").value);
								resetServiceValues();
							}
						}
					});
				}
				
			});
			
			
			
			
			$('#save').live('click', function (event) {
				var flag1	=	checkTableLength();
				var count = document.getElementById('checkedRowCount').value;
				if(flag1){
					var flag = $("#saveForm").validationEngine('validate');
					if(flag){
						if(parseInt(count)>0){
							if(document.getElementById("matTblLength").value != 0){
								var length 	= document.getElementById('matTblLength').value;
								for(var i=1;i<=length;i++){
									if(document.getElementById("check"+i).checked){
										var reqQuant	=	document.getElementById('reqdQuant'+i).value;
										if(reqQuant==0){
											jQuery.blockUI( { 
											theme:     true, 
											title:    'Indent Creation', 
											message:  'Required quantity should not be Zero or Empty', 
											timeout:   2000 
											});
											document.getElementById("save").disabled = false;
											return false;
										}
									}
								  }
							}
							//document.getElementById("save").disabled = true;
							var jqxhr = $.post("createIndentAction.do?dispatch=createIndent",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									var temp	=	responseText.split("$");
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Indent', 
										message:  "Indent Raised with Indent Number :"+responseText, 
										timeout:   2000 
									});
									var timer=setInterval(function () {Timer()}, 2000);
									document.getElementById("save").disabled = true;
								})
						}else{
							jQuery.blockUI( { 
								  theme:     true, 
								  title:    'Save Indent', 
								  message:  "Please Check At Least One CheckBox",
								  timeout:   3000 
							});
							document.getElementById("save").disabled = false;
							return false;
						}
					}
				}else{
					document.getElementById("save").disabled = false;
				}
			});//Akshat
			
			
			function Timer(){
			  document.getElementById("toStoreClearButton").click();
			}
			
			
			function loadValues() {
				<%	Integer usernamee			=	0;	
					HttpSession userses		=	request.getSession(false);
					UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
					if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
						usernamee 			=	userr.getMasterStoreTbl().getStoreId();
					   
				}if(usernamee!= null && usernamee>0) { %>	
					$("#fromStore").val('<%=usernamee%>');
					disableMenuItems1();
			<%	}%>
			<%	if(request.getAttribute("itemBean1") != null && !request.getAttribute("itemBean1").equals("")) {
					issueItemList = (ArrayList<IndentIssueItemTbl>)request.getAttribute("itemBean1");
					int ep =1;
					for(IndentIssueItemTbl itemTbl : issueItemList) {
							if(ep==1){
								if(itemTbl!=null && itemTbl.getIndentIssueHeaderTbl()!=null && itemTbl.getIndentIssueHeaderTbl().getMasterStoreTblforfromstore()!=null){%>
									$("#fromStore option[value='<%=itemTbl.getIndentIssueHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("selected",true);
									$("#fromStore option[value!='<%=itemTbl.getIndentIssueHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("disabled","disabled");
							<%	}if(itemTbl!=null && itemTbl.getIndentIssueHeaderTbl().getMasterStoreTblfortostore()!=null){%>
									$("#toStore option[value='<%=itemTbl.getIndentIssueHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("selected",true);
									$("#toStore option[value!='<%=itemTbl.getIndentIssueHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("disabled","disabled");
							<%	}if(itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl().getRemarks()!=null){%>
									document.getElementById("remarks").value=	'<%=itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl().getRemarks()%>';
									document.getElementById("remarks").readOnly = true;
							<%	}if(itemTbl.getIndentIssueHeaderTbl().getIndentIssueHeaderId()!=null){%>
									document.getElementById("indentissueHeaderId").value=	'<%=itemTbl.getIndentIssueHeaderTbl().getIndentIssueHeaderId()%>';
							<%	}if(itemTbl.getIndentIssueItemId()!=null){%>
									document.getElementById("indentIssueItemId").value=	'<%=itemTbl.getIndentIssueItemId()%>';		
							<%	}if(itemTbl!=null && itemTbl.getIndentIssueHeaderTbl().getLoginBy()!=null){ %>
									document.getElementById("loginBy").value		=	'<%=itemTbl.getIndentIssueHeaderTbl().getLoginBy()%>';
							<%  }if(itemTbl!=null && itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl()!=null && itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl().getApprovedBy()!=null){ %>
									document.getElementById("loginUserBy").value		=	'<%=itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl().getApprovedBy()%>';
									document.getElementById("aproID").style.display='table-row';
							<% }if(itemTbl!=null && itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl()!=null && itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl().getStatus()!=null && itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl().getStatus().equalsIgnoreCase("Approved")){ %>
									document.getElementById("approved").style.display='none';
									document.getElementById('titletxt1').innerHTML = 'Approve/Disapprove Indent';
									document.getElementById("disapprove").style.display='none';
									$('#close').show();
							<% }if(itemTbl!=null && itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl()!=null && itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl().getApprovedBy()!=null){ %>
									document.getElementById("acceptBy").value		=	'<%=itemTbl.getIndentIssueHeaderTbl().getIndentHeaderTbl().getApprovedBy()%>';
									document.getElementById("acceptID").style.display='table-row';
									document.getElementById('titletxt1').innerHTML = 'Approve/Disapprove Indent';
							<% }else{
									if(request.getAttribute("buttonText").equals("Approved")){%>
									<%	if(user!=null && user.getEmpDetailsTbl()!=null){ %>
											document.getElementById("loginUserBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
											document.getElementById("aproID").style.display='table-row';
											document.getElementById('titletxt1').innerHTML = 'Approve/Disapprove Indent';
							<%  		} 
									}
									else if(request.getAttribute("buttonText").equals("Accept")){ %>
										<%	if(user!=null && user.getEmpDetailsTbl()!=null){%>
											document.getElementById("acceptBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
											document.getElementById("acceptID").style.display='table-row';
							<% 			}
									}
							}%>
							document.getElementById("materialRow").style.display='none';
						<%} %>
						addRowToItemTbl();
						document.getElementById("indentIssueItemId<%=ep%>").value = '<%=itemTbl.getIndentIssueItemId()%>';
					<%	if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl()!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) { 	%>
							document.getElementById("materialID<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
							document.getElementById("materialID<%=ep%>").readOnly = true;
							getQuantOnHand(document.getElementById("materialID<%=ep%>").value,<%=ep%>);
					<%	}if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl()!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) { 	%>
					
							document.getElementById("materialDesc<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
							document.getElementById("materialDesc<%=ep%>").readOnly = true;
					<%	}if(itemTbl!=null && itemTbl.getUom() != null) { 	%>
							document.getElementById("uom<%=ep%>").value = '<%=itemTbl.getUom()%>';
							document.getElementById("uom<%=ep%>").readOnly = true;
					<%	}if(itemTbl!=null && itemTbl.getQuantityOnHand() != null) { 	%>
							//document.getElementById("quantitiOnHand<%=ep%>").value = '<%=itemTbl.getQuantityOnHand()%>';
							//document.getElementById("quantitiOnHand<%=ep%>").readOnly = true;
					<%	}if(itemTbl!=null && itemTbl.getRequestQty() != null) { 	%>
							document.getElementById("orderQuantity<%=ep%>").value = '<%=itemTbl.getRequestQty()%>';
							document.getElementById("orderQuantity<%=ep%>").readOnly = true;
					<%	}if(itemTbl!=null && itemTbl.getIssueQty() != null) { 	%>
							document.getElementById("issuedQuantity<%=ep%>").value = '<%=itemTbl.getIssueQty()%>';
							document.getElementById("approvedQuantity<%=ep%>").value = '<%=itemTbl.getIssueQty()%>';
							document.getElementById("approvedQuantity<%=ep%>").readOnly = true;
							
					<%	}else{%>
							document.getElementById("approvedQuantity<%=ep%>").readOnly = true;
					
					<%}if(itemTbl!=null && itemTbl.getPlant() != null) { 	%>
							document.getElementById("plant").value = '<%=itemTbl.getPlant()%>';
							document.getElementById("plant").readOnly = true;
					<%	}
						ep++;
				 }%>
				 document.getElementById("clear").style.display	=	'none';	
			<%	}else if(request.getAttribute("itemBean2") != null && !request.getAttribute("itemBean2").equals("")){
					itemList = (ArrayList<IndentItemTbl>)request.getAttribute("itemBean2");
					int ep =1;
					for(IndentItemTbl itemTbl : itemList) {
						if(ep==1){
								if(itemTbl!=null && itemTbl.getIndentHeaderTbl()!=null && itemTbl.getIndentHeaderTbl().getMasterStoreTblforfromstore()!=null){%>
									$("#fromStore option[value='<%=itemTbl.getIndentHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("selected",true);
									$("#fromStore option[value!='<%=itemTbl.getIndentHeaderTbl().getMasterStoreTblforfromstore().getStoreId()%>']").attr("disabled","disabled");
							<%	}if(itemTbl!=null && itemTbl.getIndentHeaderTbl().getMasterStoreTblfortostore()!=null){%>
									$("#toStore option[value='<%=itemTbl.getIndentHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("selected",true);
									$("#toStore option[value!='<%=itemTbl.getIndentHeaderTbl().getMasterStoreTblfortostore().getStoreId()%>']").attr("disabled","disabled");
							<%	}if(itemTbl.getIndentHeaderTbl().getRemarks()!=null){%>
									document.getElementById("remarks").value=	'<%=itemTbl.getIndentHeaderTbl().getRemarks()%>';
									document.getElementById("remarks").readOnly = true;
							<%	}if(itemTbl.getIndentHeaderTbl().getIndentHeaderId()!=null){%>
									document.getElementById("indentHeaderId").value=	'<%=itemTbl.getIndentHeaderTbl().getIndentHeaderId()%>';
							<%	}if(itemTbl.getIndentItemId()!=null){%>
									document.getElementById("indentItemId").value=	'<%=itemTbl.getIndentItemId()%>';		
							<%	}if(itemTbl!=null && itemTbl.getIndentHeaderTbl().getLoginBy()!=null){ %>
									document.getElementById("loginBy").value		=	'<%=itemTbl.getIndentHeaderTbl().getLoginBy()%>';
							<%  }if(itemTbl!=null && itemTbl.getIndentHeaderTbl()!=null && itemTbl.getIndentHeaderTbl().getApprovedBy()!=null){ %>
									document.getElementById("loginUserBy").value		=	'<%=itemTbl.getIndentHeaderTbl().getApprovedBy()%>';
									document.getElementById("aproID").style.display='table-row';
							<% }if(itemTbl!=null && itemTbl.getIndentHeaderTbl()!=null && itemTbl.getIndentHeaderTbl().getStatus()!=null && itemTbl.getIndentHeaderTbl().getStatus().equalsIgnoreCase("Approved")){ %>
									document.getElementById("approved").style.display='none';
									document.getElementById('titletxt1').innerHTML = 'Approve/Disapprove Indent';
									document.getElementById("disapprove").style.display='none';
									$('#close').show();
							<% }if(itemTbl!=null && itemTbl.getIndentHeaderTbl()!=null && itemTbl.getIndentHeaderTbl().getApprovedBy()!=null){ %>
									document.getElementById("acceptBy").value		=	'<%=itemTbl.getIndentHeaderTbl().getApprovedBy()%>';
									document.getElementById("acceptID").style.display='table-row';
									document.getElementById('titletxt1').innerHTML = 'Approve/Disapprove Indent';
							<% }else{
									if(request.getAttribute("buttonText").equals("Approved")){%>
									<%	if(user!=null && user.getEmpDetailsTbl()!=null){ %>
											document.getElementById("loginUserBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
											document.getElementById("aproID").style.display='table-row';
											document.getElementById('titletxt1').innerHTML = 'Approve/Disapprove Indent';
							<%  		} 
									}
									else if(request.getAttribute("buttonText").equals("Accept")){ %>
										<%	if(user!=null && user.getEmpDetailsTbl()!=null){%>
											document.getElementById("acceptBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
											document.getElementById("acceptID").style.display='table-row';
							<% 			}
									}
							}%>
							document.getElementById("materialRow").style.display='none';
					<%	} %>
						addRowToItemTbl();
						document.getElementById("indentItemId<%=ep%>").value = '<%=itemTbl.getIndentItemId()%>';
					<%	if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl()!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) { 	%>
							document.getElementById("materialID<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
							document.getElementById("materialID<%=ep%>").readOnly = true;
							getQuantOnHand(document.getElementById("materialID<%=ep%>").value,<%=ep%>);
					<%	}if(itemTbl!=null && itemTbl.getMsMatServiceHeaderSpTbl()!=null && itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) { 	%>
					
							document.getElementById("materialDesc<%=ep%>").value = '<%=itemTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
							document.getElementById("materialDesc<%=ep%>").readOnly = true;
					<%	}if(itemTbl!=null && itemTbl.getUom() != null) { 	%>
							document.getElementById("uom<%=ep%>").value = '<%=itemTbl.getUom()%>';
							document.getElementById("uom<%=ep%>").readOnly = true;
					<%	}if(itemTbl!=null && itemTbl.getQuantityOnHand() != null) { 	%>
							//document.getElementById("quantitiOnHand<%=ep%>").value = '<%=itemTbl.getQuantityOnHand()%>';
							//document.getElementById("quantitiOnHand<%=ep%>").readOnly = true;
					<%	}if(itemTbl!=null && itemTbl.getRequiredQuantity() != null) { 	%>
							document.getElementById("orderQuantity<%=ep%>").value = '<%=itemTbl.getRequiredQuantity()%>';
							document.getElementById("orderQuantity<%=ep%>").readOnly = true;
					<%	}if(itemTbl!=null && itemTbl.getPlant() != null) { 	%>
							document.getElementById("plant").value = '<%=itemTbl.getPlant()%>';
							document.getElementById("plant").readOnly = true;
					<%	}
						ep++;
					}%>
					 document.getElementById("clear").style.display	='none';	
			<%	}else{
					if(user!=null && user.getEmpDetailsTbl()!=null){ %>
						document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
						document.getElementById('titletxt1').innerHTML = 'Save Indent';
				<%  } 
				} %>
					
			}
			
		function getQuantOnHand(materialId,iteration){
			$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getIndentMaterialDetailsForStoS&material="+materialId+"&store="+document.getElementById("fromStore").value,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								document.getElementById("quantitiOnHand"+iteration).value=data.quant;
							});
						}else{
							document.getElementById("quantitiOnHand"+iteration).value="0";
						}
					}
				});
		}
		function checkCondition(i){
			var req= document.getElementById('reqdQuant'+i).value;
			var checkedRow = document.getElementById('check'+i).checked;
			if(checkedRow && req==0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Save Indent', 
						message:  'Ordered Quantity should not be zero or empty ', 
						timeout:   2000 
					});
					document.getElementById('reqdQuant'+i).value = "";
					
					return false;
				}
		}
		
			function set(target){
				$('#disapproveReason').removeClass("validate[required]");
				$('#disapproveReason').addClass("validate[optional]");
				var length = document.getElementById('matTblLength').value;
				var count = document.getElementById('checkedRowCount').value;
				if(parseInt(count)>0){
					if(parseFloat(length)>0){
						var flag = $("#saveForm").validationEngine('validate');
						if(flag){
						$('.addPointerEvents').addClass('pointerEvents');
						   setTimeout(function () {
						 $('.addPointerEvents').removeClass('pointerEvents');
						}, 6000);
						document.saveForm.dispatch.value=target;		
						   $('#saveForm').trigger('submit');
						}
					}
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Indent Issue', 
						 message:  "Please Check At Least One CheckBox",
						timeout:   3000 
					});
					return false;
				}	
			}
	
		function addRowToItemTbl(){
				var mlastRow=document.getElementById('materialTbl').rows.length-1;
					var tbl = document.getElementById('materialTbl');
					var lastRow = tbl.rows.length;
					var iteration = lastRow;
					var row = tbl.insertRow(lastRow);
					if(lastRow ==0)
						$(row).addClass('hder');
					if(mlastRow==-1) {
						//var cell0 = row.insertCell(0);
						//var textNode = document.createTextNode('');
						//cell0.appendChild(textNode);
						
						var cell2 = row.insertCell(0);
						var sp2 = document.createElement("span");
						sp2.className="mandatory";
						var sptxt2 = document.createTextNode("*");
						sp2.appendChild(sptxt2);
						var textNode = document.createTextNode('Material ID');
						cell2.className	=	"hder";
						cell2.appendChild(textNode);
						cell2.appendChild(sp2);
						
						var cell3 = row.insertCell(1);
						var sp3 = document.createElement("span");
						sp3.className="mandatory";
						var sptxt3 = document.createTextNode("*");
						sp3.appendChild(sptxt3);
						var textNode = document.createTextNode('Material Desc');
						cell3.className	=	"hder";
						cell3.appendChild(textNode);
						cell3.appendChild(sp3);
						
						var cell4 = row.insertCell(2);
						var sp4 = document.createElement("span");
						sp4.className="mandatory";
						var sptxt4 = document.createTextNode("*");
						sp4.appendChild(sptxt4);
						var textNode = document.createTextNode('UOM');
						cell4.className	=	"hder";
						cell4.appendChild(textNode);
						cell4.appendChild(sp4);
						
						var cell5 = row.insertCell(3);
						var sp5 = document.createElement("span");
						sp5.className="mandatory";
						var sptxt5 = document.createTextNode("*");
						sp5.appendChild(sptxt5);
						var textNode = document.createTextNode('QuantityIn Hand');
						cell5.className	=	"hder";
						cell5.appendChild(textNode);
						cell5.appendChild(sp5);
						
						
						var cell6 = row.insertCell(4);
						var sp6 = document.createElement("span");
						var sptxt6 = document.createTextNode("*");
						sp6.appendChild(sptxt6);
						var textNode = document.createTextNode('OrderedQuantity');
						cell6.className	=	"hder";
						cell6.appendChild(textNode);
						cell6.appendChild(sp6);
						
						var cell7 = row.insertCell(5);
						var sp7 = document.createElement("span");
						var sptxt7 = document.createTextNode("*");
						sp7.appendChild(sptxt6);
						var textNode = document.createTextNode('ApprovedQuantity');
						cell7.className	=	"hder";
						cell7.appendChild(textNode);
						cell7.appendChild(sp7);
						
						var iteration = 1;
						var row = tbl.insertRow(1);
						mlastRow=0;
			}
			document.getElementById('matTblLength').value=iteration;
			if(mlastRow>=0) {
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				document.getElementById('checkboxall').checked = false;
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('input');
				el0.type = 'checkbox';
				el0.name = 'check' + iteration;
				el0.id = 'check' + iteration;
				el0.onclick= function(){calculateCheckedRowCount(iteration)};
				el0.checked = false;
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'indentIssueItemId' + iteration;
				el0h.id = 'indentIssueItemId' + iteration;
				cell0.appendChild(el0);
				var el00h = document.createElement('input');
				el00h.type = 'hidden';
				el00h.name = 'indentItemId' + iteration;
				el00h.id = 'indentItemId' + iteration;
				cell0.appendChild(el0);
				cell0.appendChild(el00h);
				cell0.appendChild(el0h);
				
				// create a new cell  --1
				var cell2 = row.insertCell(1);
				
				var el0h = document.createElement('input');
				el0h.type = 'hidden';
				el0h.name = 'indentIssueItemId' + iteration;
				el0h.id = 'indentIssueItemId' + iteration;
				//cell0.appendChild(el1);
				cell2.appendChild(el0h);
				
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'materialID' + iteration;
				el2.id = 'materialID' + iteration;
				el2.setAttribute('class','validate[required] ');
				cell2.appendChild(el2); 
				
				// create a new cell  --2
				var cell3 = row.insertCell(2);
				var el3 = document.createElement('input');
				el3.type = 'text';
				el3.name = 'materialDesc' + iteration;
				el3.id = 'materialDesc' + iteration;
				el3.setAttribute('class','validate[required] ');
				cell3.appendChild(el3); 
				
				// create a new cell  --3
				var cell4 = row.insertCell(3);
				var el4 = document.createElement('input');
				el4.type = 'text';
				el4.name = 'uom' + iteration;
				el4.id = 'uom' + iteration;
				el4.setAttribute('class','validate[required] ');
				cell4.appendChild(el4);
				
				// create a new cell  --4
				var cell5 = row.insertCell(4);
				var el5 = document.createElement('input');
				el5.type = 'text';
				el5.name = 'quantitiOnHand' + iteration;
				el5.id = 'quantitiOnHand' + iteration;
				el5.setAttribute('class','validate[required]');
				el5.setAttribute('readOnly',true);
				cell5.appendChild(el5); 
				
				// create a new cell  --5
				var cell6 = row.insertCell(5);
				var el6 = document.createElement('input');
				el6.type = 'text';
				el6.name = 'orderQuantity' + iteration;
				el6.id = 'orderQuantity' + iteration;  
				el6.setAttribute('class','validate[required, custom[onlyNumbers]] ');
				el6.onblur= function(){checkCondition(iteration)};
				cell6.appendChild(el6);
				
				//Issued Quantity
				<%	 if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("Accept")){	%>
					
				<%}else{%>
				var cell7 = row.insertCell(6);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'approvedQuantity' + iteration;
				el7.id = 'approvedQuantity' + iteration;  
				el7.setAttribute('class','validate[optional, custom[onlyNumbers]] ');
				//el6.onblur= function(){checkCondition(iteration)};
				var el7h = document.createElement('input');
				el7h.type = 'hidden';
				el7h.name = 'issuedQuantity' + iteration;
				el7h.id = 'issuedQuantity' + iteration;
				cell7.appendChild(el7h);				
				cell7.appendChild(el7);				
				<%}%>
				
				/*var cell9 = row.insertCell(7);
				var el9 = document.createElement('img');
				el9.id = iteration;
				el9.name = 'del'+iteration;
				el9.src="images/delete.png";
				el9.disabled="true";
				//el6.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
				cell9.appendChild(el9);*/
		
				
				
				
				$("#itemList").validationEngine();
			}
		}
		
			function calculateCheckedRowCount(i){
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
				}

				
			function addRowToMaterialTable1(data,desc){
				var tbl 		= document.getElementById('materialTbl');
				var iteration	= tbl.rows.length;	
				
				var row = tbl.insertRow(iteration);
				
				/*var e = document.getElementById("dietItem");
				var str = e.options[e.selectedIndex].text;*/
					
				var cell0		= 	row.insertCell(0);
				 var el0		= 	document.createElement('input');
				 el0.type		=	'checkbox';
				 el0.name 		= 	'check' + iteration;
				 el0.id 		= 'check'+ iteration;
				 //el0.checked 	= true;
				 el0.onclick= function(){calculateCheckedRowCount(iteration)};
				 cell0.appendChild(el0);
					
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="materialName1h"+iteration;
				el1.name="materialName1h"+iteration;
				var textNode = document.createTextNode(data.matId);
				el1.appendChild(textNode);
				var el1h = document.createElement('input');
				el1h.type="hidden";
				el1h.id="materialName"+ iteration;
				el1h.name="materialName"+ iteration;
				el1h.value=data.matId;
				cell1.appendChild(el1h);
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="materialDesc1h"+iteration;
				el2.name="materialDesc1h"+iteration;
				var textNode = document.createTextNode(desc);
				el2.appendChild(textNode);
				var el2h = document.createElement('input');
				el2h.type="hidden";
				el2h.id="materialDesc"+ iteration;
				el2h.name="materialDesc"+ iteration;
				el2h.value=desc;
				cell2.appendChild(el2h);
				cell2.appendChild(el2);
				
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="UOM1h"+iteration;
				el3.name="UOM1h"+iteration;
				var textNode = document.createTextNode(data.uomDesc);
				el3.appendChild(textNode);
				var el3h = document.createElement('input');
				el3h.type="hidden";
				el3h.id="UOM"+ iteration;
				el3h.name="UOM"+ iteration;
				el3h.value=data.uom;
				cell3.appendChild(el3h);
				cell3.appendChild(el3);
				
				/*var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="batch1"+iteration;
				el3.name="batch1"+iteration;
				var textNode = document.createTextNode(val4);
				el3.appendChild(textNode);
				var el3h = document.createElement('input');
				el3h.type="hidden";
				el3h.id="batch"+ iteration;
				el3h.name="batch"+ iteration;
				el3h.value=val4;
				cell3.appendChild(el3h);
				cell3.appendChild(el3);*/
				
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('div');
				el4.name = 'quantOnHand1' + iteration;
				el4.id 	= 'quantOnHand1' + iteration;
				var textNode =	document.createTextNode(data.quant);
				el4.appendChild(textNode);
				
				var el51 = document.createElement('input');
				el51.type="hidden";
				el51.id="matPlant"+ iteration;
				el51.name="matPlant"+ iteration;
				el51.value=data.plant;
				
				var el4h = document.createElement('input');
				el4h.type="hidden";
				el4h.id="quantOnHand"+ iteration;
				el4h.name="quantOnHand"+ iteration;
				el4h.value=data.quant;
				cell4.appendChild(el4h);
				cell4.appendChild(el4);
				cell4.appendChild(el51);
				
				var cell5 = row.insertCell(5);
				var el5=document.createElement("input");
				el5.type = 'text';
				el5.id="reqdQuant"+iteration;
				el5.name="reqdQuant"+iteration;
				//el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
				el5.setAttribute('maxlength','6');
				el5.onblur= function(){checkCondition(iteration)};
				el5.value="";
				cell5.appendChild(el5);
				
				/*var cell6 = row.insertCell(6);
				var el6=document.createElement("input");
				el6.type = 'text';
				el6.id="issuedQuant"+iteration;
				el6.name="issuedQuant"+iteration;
				//el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
				el6.setAttribute('maxlength','6');
				el6.onblur= function(){checkCondition(iteration)};
				el6.value="";
				cell6.appendChild(el6);*/
				
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('img');
				el6.id = iteration;
				el6.name = 'del'+iteration;
				el6.src="images/delete.png";
				el6.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
				cell6.appendChild(el6);
				
				document.getElementById("matTblLength").value=iteration;
				
			}
			
			function addRowToMaterialTableIfNoStock(matId,desc){
				var tbl 		= document.getElementById('materialTbl');
				var iteration	= tbl.rows.length;	
				
				var row = tbl.insertRow(iteration);
				
				/*var e = document.getElementById("dietItem");
				var str = e.options[e.selectedIndex].text;*/
					
				var cell0		= 	row.insertCell(0);
				 var el0		= 	document.createElement('input');
				 el0.type		=	'checkbox';
				 el0.name 		= 	'check' + iteration;
				 el0.id 		= 'check'+ iteration;
				 //el0.checked 	= true;
				 el0.onclick= function(){calculateCheckedRowCount(iteration)};
				 cell0.appendChild(el0);
					
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="materialName1h"+iteration;
				el1.name="materialName1h"+iteration;
				var textNode = document.createTextNode(matId);
				el1.appendChild(textNode);
				var el1h = document.createElement('input');
				el1h.type="hidden";
				el1h.id="materialName"+ iteration;
				el1h.name="materialName"+ iteration;
				el1h.value=matId;
				cell1.appendChild(el1h);
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(2);
				var el2=document.createElement("div");
				el2.id="materialDesc1h"+iteration;
				el2.name="materialDesc1h"+iteration;
				var textNode = document.createTextNode(desc);
				el2.appendChild(textNode);
				var el2h = document.createElement('input');
				el2h.type="hidden";
				el2h.id="materialDesc"+ iteration;
				el2h.name="materialDesc"+ iteration;
				el2h.value=desc;
				cell2.appendChild(el2h);
				cell2.appendChild(el2);
				
				var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="UOM1h"+iteration;
				el3.name="UOM1h"+iteration;
				var textNode = document.createTextNode("-");
				el3.appendChild(textNode);
				var el3h = document.createElement('input');
				el3h.type="hidden";
				el3h.id="UOM"+ iteration;
				el3h.name="UOM"+ iteration;
				el3h.value="";
				cell3.appendChild(el3h);
				cell3.appendChild(el3);
				
				/*var cell3 = row.insertCell(3);
				var el3=document.createElement("div");
				el3.id="batch1"+iteration;
				el3.name="batch1"+iteration;
				var textNode = document.createTextNode(val4);
				el3.appendChild(textNode);
				var el3h = document.createElement('input');
				el3h.type="hidden";
				el3h.id="batch"+ iteration;
				el3h.name="batch"+ iteration;
				el3h.value=val4;
				cell3.appendChild(el3h);
				cell3.appendChild(el3);*/
				
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('div');
				el4.name = 'quantOnHand1' + iteration;
				el4.id 	= 'quantOnHand1' + iteration;
				var textNode =	document.createTextNode("0");
				el4.appendChild(textNode);
				
				var el51 = document.createElement('input');
				el51.type="hidden";
				el51.id="matPlant"+ iteration;
				el51.name="matPlant"+ iteration;
				el51.value="";
				
				var el4h = document.createElement('input');
				el4h.type="hidden";
				el4h.id="quantOnHand"+ iteration;
				el4h.name="quantOnHand"+ iteration;
				el4h.value="0";
				cell4.appendChild(el4h);
				cell4.appendChild(el4);
				cell4.appendChild(el51);
				
				var cell5 = row.insertCell(5);
				var el5=document.createElement("input");
				el5.type = 'text';
				el5.id="reqdQuant"+iteration;
				el5.name="reqdQuant"+iteration;
				//el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
				el5.setAttribute('maxlength','6');
				el5.onblur= function(){checkCondition(iteration)};
				el5.value="";
				cell5.appendChild(el5);
				
				/*var cell6 = row.insertCell(6);
				var el6=document.createElement("input");
				el6.type = 'text';
				el6.id="issuedQuant"+iteration;
				el6.name="issuedQuant"+iteration;
				//el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
				el6.setAttribute('maxlength','6');
				el6.onblur= function(){checkCondition(iteration)};
				el6.value="";
				cell6.appendChild(el6);*/
				
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('img');
				el6.id = iteration;
				el6.name = 'del'+iteration;
				el6.src="images/delete.png";
				el6.onclick = function(event){deleteRecordFromMaterialTable(event.target.id)};
				cell6.appendChild(el6);
				
				document.getElementById("matTblLength").value=iteration;
				getUOM(matId,iteration);
			}
			
			function allCheckBox(){
			  var matTblLength = document.getElementById("matTblLength").value;
			  for(var i=1;i<=matTblLength;i++){
			    if(document.getElementById("checkboxall").checked){
			        document.getElementById("check"+i).checked=true;
					calculateCheckedRowCount(i);
				 }else{ 
				    document.getElementById("check"+i).checked=false;
					calculateCheckedRowCount(i);
				 }
			  }
			}
			function enable(val){
				if(val=='Reject'){
					document.getElementById('rejectedReasonLbl').style.display = "table-row";
					//document.getElementById("accept").checked = false;
				}else{
					document.getElementById('rejectedReasonLbl').style.display = "none";
					document.getElementById("reject").checked = false;
				}
			}
			function setReject(target){
				document.saveForm.dispatch.value=target;		
				$('#saveForm').trigger('submit');
			
			}
			function setDisApprove(target){
				$('#disapproveReason').removeClass("validate[optional]");
				$('#disapproveReason').addClass("validate[required]");
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
				 $('.addPointerEvents').removeClass('pointerEvents');
				}, 6000);
				document.saveForm.dispatch.value=target;		
				$('#saveForm').trigger('submit');
			
			}
		     window.onload = function(){
				 var remarks = document.getElementById("remarks");
				  remarks.onkeyup = function(evt){
					 enterEventHandler(evt);
				 };
			 };
			 
			 function enterEventHandler(evt){
				 evt = evt ||nwindow.event;
					 if(evt.keyCode == 13){
						 evt.preventDefault();
						 const textArea1 = evt.target;
						 const start = textArea1.selectionStart;
						 const end = textArea1.selectionEnd;
						 const text = textArea1.value;
						 textArea1.value = text.substring(0, start)+ "\n" + text.substring(end);
						 textArea1.selectionStart = textArea1.selectionEnd = start +1;
					 }
			 }
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3 id="titletxt1" ></h3>    
				</div>
				<form name="saveForm"  id="saveForm" action="createIndentAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="50%" align="right"> From Store<span class="mandatory">*</span></td>
							<td>
								<select name="fromStore" id="fromStore" class=" input_field_ldropdown validate[required]" >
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
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right"> To Store<span class="mandatory">*</span></td>
							<td>
								<select name="toStore" id="toStore" class=" input_field_ldropdown validate[required]" onchange="disableMenuItems()">
									<option value="">Select</option>
								 <% try {	    
												Hashtable ht		= 	util.getToStore();
												ArrayList listOfIds =	(ArrayList) ht.get("Ids");
												String   id			=	"";
												String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
													id 				= 	listOfIds.get(i).toString();
													desc 			= 	ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc%></option>
								<%				}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
								</select>
								<a href="saveIndent.do" id='toStoreClearButton'><input type="button" value="Clear" id="clear"></a>
							</td>			
						</tr>
						<tr>
							<td width="50%" align="right"> Date - Time </td>
						<% 	Date d= new Date();
							SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
							SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm:ss");
							String currDate=sdf1.format(d);
							String currTime=sdf2.format(d);	%>
							<td>
								<input type="text" id="date" size="11" name="date" value="<%=currDate%>" class="input_field_medium" readonly="true"/> -
								<input type="text" id="time" size="11" name="time" value="<%=currTime%>" class="input_field_small" readonly="true"/>
							</td>			
						</tr>
						<tr id="materialRow">
							<td width="50%" align="right" >Material<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="material" name="material" class="input_field_medium" value=""/>
								<input type="hidden" id="materialD" name="materialD" class="input_field_medium" value=""/>
								<input type="hidden" id="materialTypeID" name="materialTypeID" value=""/>
								<input type="button" id="matClear" name="matClear" value="Clear" onclick="resetServiceValues()"/>
								<input type="button" id="add" name="add" value="Add" />
							</td>
						</tr>
						<tr>
						   <td width="50%" align="right" >Indented By<span class="mandatory">*</span></td>
						   <td><input type="text" id="loginBy" name="loginBy" class="input_field_medium validate[required]" readonly="true"/></td>
						</tr>
						<tr>
						   <td width="50%" align="right">Remarks</td>
						   <td><textarea  id="remarks" name="remarks" class="input_field_medium validate[optional]" size="50" style="text-transform:capitalize;" ></textarea> </td>
						</tr>
						<tr id ="aproID" style="display:none">
						   <td width="50%" align="right" >Approve By<span class="mandatory">*</span></td>
						   <td><input type="text" id="loginUserBy" name="loginUserBy" class="input_field_medium validate[required]" readonly="true"/></td>
						</tr>
						<tr id ="acceptID" style="display:none">
						   <td width="50%" align="right" >Login By<span class="mandatory">*</span></td>
						   <td><input type="text" id="acceptBy" name="acceptBy" class="input_field_medium validate[required]" readonly="true"/></td>
						</tr>
						<%	 if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("Approved")){	%>
						<tr id ="aproID" style="display:none">
						   <td width="50%" align="right" >Disapprove By<span class="mandatory">*</span></td>
						   <td><input type="text" id="loginUserBy" name="loginUserBy" class="input_field_medium validate[required]" readonly="true"/></td>
						</tr>
						<tr>
						   <td width="50%" align="right">Disapprove Reason</td>
						   <td><textarea  id="disapproveReason" name="disapproveReason" class="input_field_medium validate[optional]" style="text-transform:capitalize;" cols="17" rows="3" ></textarea> </td>
						</tr>
						<%}%>
						<%	 if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("Accept")){	%>
						<tr>
							<td colspan="3" align="center">
							<!--<input type="radio" id= "accept" value="Accept" name="status" onclick="enable(this.value)" class="input_field validate[required]"/> -->
							<!--<label for = "form1_no" >Accept</label>-->
							<input type="radio" id= "reject" value="Reject" name="status" onclick="enable(this.value)" class="input_field validate[required]"/>
							<label for = "form2_yes" >Reject</label>
							</td>
							<td></td>
						</tr>
						<%}%>
						<tr id="rejectedReasonLbl" style="display:none">
							<td   align="right">Reject Reason<span class="mandatory">*</span></td>
							<td> <textarea id="rejectReason" name="rejectReason" class="input_field validate[required]" rows="2" cols="17" ></textarea></td> 
							
							<td></td>
						</tr>
						<!--<tr>
						  <td colspan="2" align="center"><input type="checkbox" id="checkboxall" name="checkboxall" onclick='allCheckBox();'> Select All</td>
						</tr>-->
						<tr>
							<td colspan="2">
								<table id="materialTbl" width="100%">
									<thead>
										<tr class="hder" >
											<th width="8%">Check All<input type="checkbox" id="checkboxall" name="checkboxall" value="" onclick='allCheckBox();'></th>
											<th>Material ID</th>
											<th>Description</th>
											<th>UOM</th>
											<th width="15%">Sub-Store</br>(Quantity On Hand)</th>
											<th>Required Quantity</th>
										 <%	if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("Approved")){	%>
											<th>Quantity To Be Approved</th>
										<%	}%>
										 <%	if(request.getAttribute("buttonText")==null ){	%>
											<th>Delete</th>
										<%	}%>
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
						   <%	if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("Approved")){	%>
									<input name="approved" type="button" value="Approve" id="approved" class="addPointerEvents" onclick="set('approveCreateIndent')" />
								 	<input name="disapprove" type="button" value="Disapprove" id="disapprove" class="addPointerEvents" onclick="setDisApprove('disapproveCreateIndent')" />
									<input name="close" type="submit" value="Back" id="close" style="display:none" onclick="set('redirectToSubStoreWL')" />
							<%	}else if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("Accept")){	%>
									<!-- <input name="accept" type="submit" value="Accept & Save" id="accept" onclick="set('accept')" /> -->
									<input name="reject" type="button" value="Reject" id="reject" onclick="setReject('reject')" />
							<%	}else{	%>
									<input name="save" type="button" id="save" value="Raise Indent" />
							<%  }  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="indentissueHeaderId" id="indentissueHeaderId"/>
								<input type="hidden" name="indentHeaderId" id="indentHeaderId"/>
								<input type="hidden" name="indentIssueItemId" id="indentIssueItemId"/>
								<input type="hidden" name="indentItemId" id="indentItemId"/>
								<input type="hidden" name="issuedQuant" id="issuedQuant"/>
								<input type="hidden" name="reqdQuant" id="reqdQuant"/>
								<input type="hidden" name="plant" id="plant"/>
								<input type="hidden" name="checkedRowCount" id="checkedRowCount" value="0" />
								<input type="hidden" name="minqty" id="minqty"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>
