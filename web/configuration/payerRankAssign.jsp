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
			$("#cghs").change(function() {
				$("#payerRankTbl").empty();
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
					url: "ajaxAction.do?dispatch=getPayerRankAssign&tpa="+tpa,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								/*console.log(data);
								console.log(data.payerRankAssignmentId)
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
			var mlastRow=document.getElementById('payerRankTbl').rows.length-1;
				// set the textbox as readonly ...
			var tbl = document.getElementById('payerRankTbl');
			tbl.style.width = '80%';
			var lastRow = tbl.rows.length;
			// if there's no header row in the table, then iteration = lastRow + 1
			var iteration = lastRow;
			
			var row = tbl.insertRow(lastRow);
			
			var cell2 		= 	row.insertCell(0);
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
						 e12.style.width='300px';
	<% 				}
				} catch(Exception ex) {
					ex.printStackTrace();
				} 	%>	
			e12.onchange	=	function (){payerAssignCheck(iteration);};				
			cell2.appendChild(e12);
			cell2.align='left';
			 			
			var cell1 		= 	row.insertCell(1);
			var el1 		= 	document.createElement('input');
			el1.type		=	"text";
			el1.name 		= 	'rank' + iteration;
			el1.id 			= 	'rank' + iteration;
			el1.className	=	'input_field_medium validate[required]';
			if(data!=''){
				el1.value=data.rank;
			}else{
				el1.value=''
			}
			cell1.appendChild(el1);
			cell1.align='left';
			
			
			
			var cell4 = row.insertCell(2);
			var el4 = document.createElement('img');
			el4.name = 'rowDel' + iteration;
			el4.id = 'rowDel' + iteration;
			el4.src="images/delete.png";
			if(data==''){
				el4.onclick = function(){deleteRecordFromServicesTable(iteration)};
			}
			cell4.appendChild(el4);
			cell4.align='right';
			
			var cell3 = row.insertCell(3);
			var el3 = document.createElement('input');
				el3.type = 'hidden';
				el3.name = 'payerRankAssignmentId' + iteration;
				el3.id = 'payerRankAssignmentId' + iteration;
				if(data!=''){
					el3.value=data.payerRankAssignmentId
				}else{
					el3.value=''
				}
				cell3.align	=	'left'
				cell3.appendChild(el3);	
				
				document.getElementById('tbllength').value=	iteration+1;
				$("#saveForm").validationEngine();
		}
		
		function payerAssignCheck(iteration){
			var length	=	document.getElementById('tbllength').value;
			//alert(iteration+"---"+length)
			if(document.getElementById('rank'+iteration).value!='' && document.getElementById('payer'+iteration).value!=''){
				for(var i=1;i<length;i++){
					if(i!=iteration){
						if(document.getElementById('payer'+i).value == document.getElementById('payer'+iteration).value){
							alert("This Assignment Already Done!")
							document.getElementById('rank'+iteration).value	=	'';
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
							var length=document.getElementById('payerRankTbl').rows.length-1;
							document.getElementById("payerRankTbl").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								(function(i) {
								var j	=	i-1;
								document.getElementById('rank'+i).id			=	'rank' + j;
								document.getElementById('rank'+j).name			=	'rank' + j;
								document.getElementById('payer'+i).id			=	'payer' + j;
								document.getElementById('payer'+j).name			=	'payer' + j;
								document.getElementById('rowDel'+i).id						=	'rowDel'+j;
								document.getElementById('rowDel'+j).name					=	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
								}(i));
							}
							document.getElementById('tbllength').value		=	length-1;
							if(document.getElementById('tbllength').value == 0) {
								//document.getElementById("serviceTbl").deleteRow(0);
								//document.getElementById("payerRankTbl").style.display ="none";
							}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('payerRankTbl').value != 0){
							document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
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
					<h3> Payer Rank Assignment</h3>    
				</div>
				<form id="saveForm" name="saveForm"  action="payerRankAssgnAction.do" method="post">
					<table width="100%"  id="templatedetails" border='0'>
						<tr>
							<td align="right" width="40%">CGHS</td>							
							<td align="left">
								<select id="cghs" name="cghs" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getCustomerListforCGHSPayer("Z003");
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
							<td colspan='4'>
								<table border="0" width="100%" id="displayHeader">
									<tr  class="hder">
										<td  >Payer<span class="mandatory">*</span></td>
										<td>Rank<span class="mandatory">*</span></td>
										<td>Delete</td>
										
									</tr>
								</table>
								<table border="0" width="100%" id="payerRankTbl" >
								</table>
							</td>
						</tr>	
						<input type="hidden" name="tbllength" id="tbllength" value=""/> 
						<tr>
							<td colspan="3">
								<table width="100%" id="addRow">
									<tr>
										<td align='right'><input name="btnAdd2" type="button" id="btnAdd" onclick="addNewRow('');" value="Add Row" /></td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<table width="100%" id='footertbl'>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
								<input name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#insertForm').validationEngine('hideAll');"/>
						</tr>
					</table>
					<input type="hidden" id="dispatch" name="dispatch">
				</form>
			</div>
		</div>
	</body>