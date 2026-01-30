<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MasterAccountAssignmentTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterAccountAssignmentTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null) {
					String status =(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Status', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		} 	%>
			});

		$(function() {
			$("#TPA").change(function() {
				$("#payerAssgnTbl").empty();
				var tpa = $(this).val();
				document.getElementById('tbllength').value='';
				if(tpa!=''){
					document.getElementById('footertbl').style.display="table";
				}else{
					document.getElementById('footertbl').style.display="none";
				}
				//alert(tpa);
				$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=getPayerTarrifAssign&tpa="+tpa,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								/*console.log(data);
								console.log(data.tarrifAssgnId)
								console.log(data.tpaId)
								console.log(data.insCompany)
								console.log(data.payer)*/
								addNewRow(data);
							});
						}
					}	
				}); 
			});
		});	
		
		function addNewRow(data){
			document.getElementById('displayHeader').style.display="table";
			var mlastRow=document.getElementById('payerAssgnTbl').rows.length-1;
				// set the textbox as readonly ...
			var tbl = document.getElementById('payerAssgnTbl');
			var lastRow = tbl.rows.length;
			// if there's no header row in the table, then iteration = lastRow + 1
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
				
			var cell1 		= 	row.insertCell(0);
			var el1 		= 	document.createElement('SELECT');
			el1.name 		= 	'company' + iteration;
			el1.id 			= 	'company' + iteration;
			el1.className	=	'input_field_mdropdown validate[required]';
			var objOption 	= 	document.createElement('option') ;  
			objOption.text	=	"Select"; 
			objOption.value	=	"";
			el1.options.add(objOption)
			<% try{
				 Hashtable ht			=	util.getPayerInsuranceCompanyList() ;
				 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
				 String id				=	"";
				 String desc			=	"";
					for(int i=0;i<listOfIds.size();i++){
						id 					= listOfIds.get(i).toString();
						desc				= 	ht.get(id).toString(); %>
						var objOption1 		= 	document.createElement('option') ;
						if(data.insCompany == '<%=id%>'){
							objOption1.selected=true
						}
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el1.options.add(objOption1)
	<% 				}
				} catch(Exception ex) {
					ex.printStackTrace();
				} 	%>														
			el1.onchange	=	function (){payerAssignCheck(iteration);};				
			cell1.appendChild(el1);
			cell1.align='center';
			
			var cell2 		= 	row.insertCell(1);
			var e12 		= 	document.createElement('SELECT');
			e12.name 		= 	'payer' + iteration;
			e12.id 			= 	'payer' + iteration;
			e12.className	=	'input_field_mdropdown validate[required]';
			var objOption 	= 	document.createElement('option') ;  
			objOption.text	=	"Select"; 
			objOption.value	=	"";
			e12.options.add(objOption)
			<% try{
				 Hashtable ht			=	util.getCustomerListforAllTypes() ;
				 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
				 String id				=	"";
				 String desc			=	"";
					for(int i=0;i<listOfIds.size();i++){
						id 					=	listOfIds.get(i).toString();
						desc				= 	ht.get(id).toString(); %>
						var objOption1 		= 	document.createElement('option') ; 
						if(data.payer == '<%=id%>'){
							objOption1.selected=true
						}						
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						e12.options.add(objOption1)
	<% 				}
				} catch(Exception ex) {
					ex.printStackTrace();
				} 	%>	
			e12.onchange	=	function (){payerAssignCheck(iteration);};				
			cell2.appendChild(e12);
			cell2.align='center';
			
			var cell4 = row.insertCell(2);
			var el4 = document.createElement('img');
			el4.name = 'rowDel' + iteration;
			el4.id = 'rowDel' + iteration;
			el4.src="images/delete.png";
			if(data==''){
				el4.onclick = function(){deleteRecordFromServicesTable(iteration)};
			}
			cell4.appendChild(el4);
			cell4.align='center';
			
			var cell3 = row.insertCell(3);
			var el3 = document.createElement('input');
				el3.type = 'hidden';
				el3.name = 'tarrifAssgnId' + iteration;
				el3.id = 'tarrifAssgnId' + iteration;
				if(data!=''){
					el3.value=data.tarrifAssgnId
				}else{
					el3.value=''
				}
				cell3.align	=	'center'
				cell3.appendChild(el3);	
				
				document.getElementById('tbllength').value=	iteration+1;
		}
		
		function payerAssignCheck(iteration){
			var length	=	document.getElementById('tbllength').value;
			//alert(iteration+"---"+length)
			if(document.getElementById('company'+iteration).value!='' && document.getElementById('payer'+iteration).value!=''){
				for(var i=1;i<length;i++){
					if(i!=iteration){
						if((document.getElementById('company'+i).value == document.getElementById('company'+iteration).value) && (document.getElementById('payer'+i).value == document.getElementById('payer'+iteration).value)){
							//alert(document.getElementById('company'+i).value+"========"+document.getElementById('company'+iteration).value);
							alert("This Assignment Already Done!")
							document.getElementById('company'+iteration).value	=	'';
							document.getElementById('payer'+iteration).value	=	'';
						}
					}
				}
			}	
		}
				//Delete from Services Table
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
							var length=document.getElementById('payerAssgnTbl').rows.length-1;
							document.getElementById("payerAssgnTbl").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('company'+i).id			=	'company' + j;
								document.getElementById('company'+j).name		=	'company' + j;
								document.getElementById('payer'+i).id			=	'payer' + j;
								document.getElementById('payer'+j).name			=	'payer' + j;
								document.getElementById('rowDel'+i).id						=	'rowDel'+j;
								document.getElementById('rowDel'+j).name					=	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=		function(event){deleteRecordFromServicesTable(j)};
									//deleteRecordFromServicesTable(j)
									}(i));
							}
							document.getElementById('tbllength').value		=	length-1;
							if(document.getElementById('tbllength').value == 0) {
								//document.getElementById("serviceTbl").deleteRow(0);
								//document.getElementById("payerAssgnTbl").style.display ="none";
							}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('payerAssgnTbl').value != 0){
							document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
						}
					}
				});
		}
function refreshPage(){
					$("#payerAssgnTbl").empty();
				var tpa = $('#TPA').val();
				document.getElementById('tbllength').value='';
				if(tpa!=''){
					document.getElementById('footertbl').style.display="table";
				}else{
					document.getElementById('footertbl').style.display="none";
				}
				//alert(tpa);
				$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=getPayerTarrifAssign&tpa="+tpa,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								/*console.log(data);
								console.log(data.tarrifAssgnId)
								console.log(data.tpaId)
								console.log(data.insCompany)
								console.log(data.payer)*/
								addNewRow(data);
							});
						}
					}	
				}); 
			}		

		</script>
	</head>
	<body >
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3> Payer Tarrif Assignment</h3>    
				</div>
				<form id="saveForm" name="saveForm"  action="addpayerTarrifAssgn.do" method="post">
					<table width="100%"  id="templatedetails" border='0'>
						<tr>
							<td align="right" width="40%">TPA</td>							
							<td align="left">
								<select id="TPA" name="TPA" style="text-transform:uppercase" class="input_field_mdropdown validate[required] ">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCustomerListforAllTypesExceptGipsaPayer("Z004");
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String id			=	""; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();%>
													<option value="<%=id%>"><%=desc%></option>
					<%						}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td></td>
						</tr>
						<tr>
							<td colspan='3'>
								<table border="0" width="100%" id="displayHeader" style="display:none;">
									<tr  class="hder">
										<td>Insurance Company<span class="mandatory">*</span></td>
										<td>Tariff<span class="mandatory">*</span></td>
										<td>Delete</td>
									</tr>
								</table>
								<table border="0" width="100%" id="payerAssgnTbl" >
								</table>
							</td>
						</tr>	
						<input type="hidden" name="tbllength" id="tbllength" value=""/> 
						<tr>
							<td colspan="3">
								<table width="100%" id="addRow">
									<tr>
										<td align='right'><input name="btnAdd2" type="button" id="btnAdd" class="addPointerEvents" onclick="addNewRow('');" value="Add Row" /></td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<table width="100%" id='footertbl' style="display:none;">
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
								<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('savePayerTarrifAssign');"/>
								<input type="button" id="reset" name="reset" value="Reset" onclick="refreshPage();"/>
						</tr>
					</table>
					<input type="hidden" id="dispatch" name="dispatch">
				</form>
			</div>
		</div>
	</body>