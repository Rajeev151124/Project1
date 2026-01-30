<%@page import="org.apache.struts.Globals"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="com.cgsl.neura.FileTracking.FileTrackingDAO"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<% Utility util = Utility.getInstance(); 
   Date disDate=null;
     TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
%>

<html>
<head>
	<script type="text/javascript" src="js/ajax.js"></script>
	<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
<script>
function set(target) {
	document.getElementById("fileTableLength").value=len;
	document.createForm.dispatch.value	=	target;	
}
	$(document).ready(function() {
				$("#createForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
				
			<%	if(request.getAttribute("status") != null) {
				String status 				=	(String) request.getAttribute("status");  %>
				
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'File Tracking Details', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
					//searchFileTracking();
			<%	}  %>
				
				
			});
		var len="";
function addFileRows() {
	           len=document.getElementById('fileTable').rows.length
				var tbl 		= 	document.getElementById('fileTable');
				var lastRow	 	= 	tbl.rows.length;
				var iteration 	= 	lastRow-1;
				var row 		= 	tbl.insertRow(lastRow);
				
  				var cell0 		= 	row.insertCell(0);
                var el0=document.createElement("div");
				el0.id="sno"+iteration;
				el0.name="sno"+iteration;
				var textNode = document.createTextNode(iteration+1);
				el0.appendChild(textNode);
				cell0.appendChild(el0);
				
				var cell1 		= 	row.insertCell(1);
				var el1		= 	document.createElement('input');
				el1.type		=	'text';
				el1.className	=	"input_field validate[required]";	
				el1.name 		= 	'caseSheetId' + iteration;
				el1.id 			= 	'caseSheetId' + iteration;
				el1.onchange     =   function(){caseSheet(this.value,iteration)};
				el1.onkeyup     =   function(){onKeyFun(this.value,iteration)};
				
				cell1.appendChild(el1);
				
  				var cell2 		= 	row.insertCell(2);
				var el2		= 	document.createElement('SELECT');
				el2.name 		= 	'location' + iteration;
				el2.id 			= 	'location' + iteration;
				el2.onclick     =   function(){caseSheetAvail(iteration)};
				el2.className	=	"input_field validate[required]";
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el2.options.add(objOption)
				var objOption0 = document.createElement('option') ;  
				objOption0.text="JIMS College"; 
				objOption0.value="1002";
				el2.options.add(objOption0) 
				var objOption0 = document.createElement('option') ;  
				objOption0.text="JIMS Hospital"; 
				objOption0.value="1003";
				el2.options.add(objOption0) 
				cell2.appendChild(el2);
				
				var cell3 		= 	row.insertCell(3);
				var el3		= 	document.createElement('SELECT');
				el3.name 		= 	'status' + iteration;
				el3.id 			= 	'status' + iteration;
				el3.onclick     =   function(){statusAvail(iteration)};
				el3.className	=	"input_field validate[required]";
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el3.options.add(objOption)
				var objOption0 = document.createElement('option') ;  
				objOption0.text="New"; 
				objOption0.value="New";
				el3.options.add(objOption0) 
				var objOption0 = document.createElement('option') ;  
				objOption0.text="Old"; 
				objOption0.value="Old";
				el3.options.add(objOption0) 
				cell3.appendChild(el3);
				
				 var cell4 = row.insertCell(4);
					var el4 = document.createElement('img');
					el4.name = 'del' + iteration;
					el4.id = 'del' + iteration;
					el4.src="images/delete.png";
					el4.onclick = function(){deleteRecordFromTable(iteration+1)};
					cell4.appendChild(el4);
                document.getElementById('fileTableLength').value=iteration+1;					
			}
		$(function() {
				
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#lastEpisodeFromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#lastEpisodeToDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});	
		function onKeyFun(i, itr) {
			  if (i != "" && i.length >= 1) {
			    $.ajax({
			      type: "GET",
			      url: "ajaxAction.do?dispatch=gitch&caseSheetId=" + i,
			      dataType: "json",
			      success: function (data) {
			        if (data.Messages.length) {
			          $.each(data.Messages, function (s, mainData) {
			            var caseSheeId = mainData.caseId;
			            alert("Last CaseSheetId Is " + caseSheeId);

			            var a = 1;
			            var parts = caseSheeId.split("-");

			            if (parts.length === 2) {
			              var prefix = parts[0] + "-";
			              var num = parseInt(parts[1]);

			              if (!isNaN(num)) {
			                num += a;
			                document.getElementById("caseSheetId" + itr).value = prefix + num;
			              } else {
			                document.getElementById("caseSheetId" + itr).value = caseSheeId;
			              }
			            } else if (!isNaN(parseInt(caseSheeId))) {
			              var num = parseInt(caseSheeId) + a;
			              document.getElementById("caseSheetId" + itr).value = num;
			            } else {
			              document.getElementById("caseSheetId" + itr).value = caseSheeId;
			            }
			          });
			        }
			      }
			    });
			  }
			}
			
		 function caseSheet(i,itr){
			
			$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=fetch&caseSheetId="+i,
						dataType:"json",
						success: function(data){
											if(data.Messages.length){
									var flag="";
									$.each(data.Messages, function(s,mainData){
										flag=mainData.str;
									
										if(flag=="1"){
											alert("This Case Sheet ID is already Exists.Please enter new Case Sheet ID.");
											document.getElementById("caseSheetId"+itr).value="";
												document.getElementById("caseSheetId"+itr).readOnly=false;
										}
									});
								}
							
						}
						}) 
							
			}
	  function caseSheetAvail(i){
		 
				 if(document.getElementById("caseSheetId"+i).value!=""){
					 document.getElementById("caseSheetId"+i).readOnly=true;
				for(var j=1;i>0;j++){
				var caseId=document.getElementById("caseSheetId"+(i-1)).value;
				var sheetId=document.getElementById("caseSheetId"+i).value;
				if(caseId==sheetId){
					i--;
				}else{
					alert("Please Enter Same Case Sheet ID");
					document.getElementById("caseSheetId"+i).value="";
					document.getElementById("location"+i).value="";
					document.getElementById("caseSheetId"+i).disabled=false;
					document.getElementById("caseSheetId"+i).readOnly=false;
					i=0;
				}
				}
			
			 }else{
				 alert("Please Enter Case Sheet ID");
				 document.getElementById("location"+i).value="";
				 	document.getElementById("caseSheetId"+i).readOnly=false;
			
			 }
		}	 
function statusAvail(i){
	var loc=document.getElementById("location"+i).value;
	if(loc==""){
		alert("Please Enter Case Sheet ID and Location");
		document.getElementById("status"+i).value="";
		}
		
}			 
				
			function deleteRecordFromTable(index) {


				var length  	= 	document.getElementById('fileTableLength').value;
				if(length==1){
					document.getElementById('del' + j).disabled=true;
				}
				var ind=parseInt(index)-1;


				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
								document.getElementById('del' + ind).onclick			=	function(){deleteRecordFromTable(index)};
							},
							Yes: function () {
								document.getElementById("add").disabled=false;

								document.getElementById("fileTable").deleteRow(index);
							for(var i=index;i< length; i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('caseSheetId'+i).id			=	'caseSheetId' + j;
										document.getElementById('caseSheetId'+j).name		=	'caseSheetId' + j;
										document.getElementById('location'+i).id		=	'location' + j;
										document.getElementById('location'+j).name		=	'location' + j;
										document.getElementById('status'+i).id		=	'status' + j;
										document.getElementById('status'+j).name		=	'status' + j;
										document.getElementById('del' + i).id				=	'del' + j;
										document.getElementById('del' + j).name				=	'del' + j;
										document.getElementById('sno' + i).id				=	'sno' + j;
										document.getElementById('sno' + j).name				=	'sno' + j;
										document.getElementById('sno' + j).innerHTML 		=	j+1;
										document.getElementById('del' + j).onclick			=	function(){deleteRecordFromTable(j+1)};

									}(i));

								}
								document.getElementById('fileTableLength').value				=	length-1;
								if(document.getElementById('fileTableLength').value == 0) {
									document.getElementById("fileTable").deleteRow(0);
								}
								$(this).remove();
                           len=document.getElementById('fileTable').rows.length-1;
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('fileTableLength').value != 0){
								document.getElementById('del' + ind).onclick			=	function(){deleteRecordFromTable(index)};
							}
						}
					});
			}
			
			 $(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientFile",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						$(" #patientName ").val( ui.item.name );
						document.getElementById("patientName").readOnly=true;
						$(" #episodeId ").val( ui.item.episodeDate );
						document.getElementById("episodeId").readOnly=true;
						$(" #episodeDate").val( ui.item.episode );
						document.getElementById("episodeDate").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("episodeId").value='';
							document.getElementById("generatedDate").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.episode+ "-" + item.episodeDate+ "</a>" )
					.appendTo( ul );
					
				};	
				
			}); 
			 
			 
			  $(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientVal" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchFileCreation",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #patientVal ").val( ui.item.id );
						$(" #patientNam ").val( ui.item.name );
						document.getElementById("patientNam").readOnly=true;
						$(" #caseSheetVal ").val( ui.item.caseSheetVal );
						document.getElementById("caseSheetVal").readOnly=true;
						$(" #locationID ").val( ui.item.locationID );
						document.getElementById("locationID").readOnly=true;
						$(" #lastEpisodeId ").val( ui.item.episode );
						document.getElementById("lastEpisodeId").readOnly=true;
						$(" #lastEpisodeDate").val( ui.item.episodeDate );
						document.getElementById("lastEpisodeDate").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientVal").value='';
							document.getElementById("patientNam").value='';
							document.getElementById("caseSheetVal").value='';
							document.getElementById("locationID").value='';
							document.getElementById("lastEpisodeId").value='';
							document.getElementById("lastEpisodeDate").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.caseSheetVal+ "-" + item.locationID+ "-" +item.episode+ "-"+item.episodeDate+ "</a>" )
					.appendTo( ul );
					
				};	
				
			}); 
	function searchFileTracking(){
		//alert("Hiii");
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var patientVal=document.getElementById('patientVal').value;
				var patientNam=document.getElementById('patientNam').value;
				var locationID=document.getElementById('locationID').value;
				var lastEpisodeId=document.getElementById('lastEpisodeId').value;
				var lastEpisodeDate=document.getElementById('lastEpisodeDate').value;
				var caseSheetVal=document.getElementById('caseSheetVal').value;
				var lastEpisodeFromDate=document.getElementById('lastEpisodeFromDate').value;
				var lastEpisodeToDate=document.getElementById('lastEpisodeToDate').value;
				
				var oTable1 = $("#searchFileCreationTbl").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#searchFileCreationTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "fileTrackingAction.do?dispatch=searchFileCreationDetails&fromDate="+fromDate+"&toDate="+toDate+"&patientVal="+patientVal+"&patientNam="+patientNam+"&locationID="+locationID+"&lastEpisodeId="+lastEpisodeId+"&lastEpisodeDate="+lastEpisodeDate+"&caseSheetVal="+caseSheetVal+"&lastEpisodeFromDate="+lastEpisodeFromDate+"&lastEpisodeToDate="+lastEpisodeToDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
											if(aData[8] != ""){
												$('td:eq(8)', nRow).html('<a href="#fileTrackingAction" style="color: #636"> Edit </a>').addClass('clickable').click(function() {	
												var url='searchUpdateFileDetails.jsp?fileId='+aData[8];
												var targetWin = window.open(url,'_blank','scrollbars=yes,width:500,height:500;');
												});
												
								         }	
									}
							});
			}
			
		$('#search').live('click', function (event) {
			$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				searchFileTracking();
			document.getElementById('searchFileCreationTbl').style.display = "table";
			document.getElementById('searchFileCreationTbl').style.width = "100%";

			}
		});
		function refrshFile(){
			document.getElementById("patientId").value="";
			document.getElementById("patientName").value="";
			document.getElementById("episodeId").value="";
			document.getElementById("episodeDate").value="";
		}
		var tableToExcel = (function () {
            var uri = 'data:application/vnd.ms-excel;base64,', 
			template = '<html xmlns:o="urn:schemas-microsoft-com:office:office" xmlns:x="urn:schemas-microsoft-com:office:excel" xmlns="http://www.w3.org/TR/REC-html40"><head><!--[if gte mso 9]><xml><x:ExcelWorkbook><x:ExcelWorksheets><x:ExcelWorksheet><x:Name>{worksheet}</x:Name><x:WorksheetOptions><x:DisplayGridlines/></x:WorksheetOptions>			</x:ExcelWorksheet></x:ExcelWorksheets></x:ExcelWorkbook></xml><![endif]--></head><body> <table>{table}</table></body></html>'                
			, base64 = function (s) { 
			return window.btoa(unescape(encodeURIComponent(s))); 
			}, 
			format = function (s, c) { 
			return s.replace(/{(\w+)}/g, function (m, p) { 
			return c[p]; 
			});
			};                
			return function (table, name) {                
			if (!table.nodeType) 
				table = document.getElementById(table);               
			var ctx = { worksheet: name || 'Worksheet', table: table.innerHTML };                
			var link = document.createElement("a");    
			link.href = uri + base64(format(template, ctx));
			link.style = "visibility:hidden";
			link.download = "File Tracking Report - " + document.getElementById("fromDate").value + "_" +
			document.getElementById("toDate").value+".xls";
			
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);	          
			};        
		})();	
			</script>
	
	
</head>
<body>
<div id="content">            
 <div id="wrapper">	
	<div id="order">
		<div class="webfx-main-body">
		<!-- begin tab pane -->
			<div>
				<table width="100%">
					<tr>
						<td height="10%" valign="top">
						
			<div class="tab-pane" id="article-tab1">
				<script type="text/javascript">
					tabPane = new WebFXTabPane( document.getElementById( "article-tab1" ), true );
				</script>
				
	<div class="tab-page" id="create-page1" >
			<h2 id="tab11" class="tab">Create File</h2>
				<form id="createForm" name="createForm" action="fileTrackingAction.do" method="post">
					<table width="100%" border="0">
						<tr>	
							<td>Patient ID<span class="mandatory">*</span></td>
								<td>
							       <input type="text" id="patientId" name="patientId" style="background-color: #ECF6C3;" class="input_field_medium validate[required]" />
								</td>
								
							<td>Patient Name<span class="mandatory">*</span></td>
								<td>
							       <input type="text" id="patientName" name="patientName" style="background-color: #ECF6C3;" class="input_field_medium validate[required]" />
								</td>
								<td>Last Episode ID<span class="mandatory">*</span></td>
								<td>
							       <input type="text" id="episodeId" name="episodeId" style="background-color: #ECF6C3;" class="input_field_medium validate[required]" />
								</td>
								<td>Last Episode Date<span class="mandatory">*</span></td>
								<td>
							       <input type="text" id="episodeDate" name="episodeDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required]" />
								</td>
						
						<tr>
							<td colspan="4">
						<table width="100%" border="0" id="fileTable">
									<tr class="hder">
										<td width="6%">S.No</td>
										<td width="17%">Case Sheet ID</td>
										<td width="13%">Location</td>
										<td width="13%">Status</td>
										<td width="13%">Action</td>
									</tr>
									
							
						
					</table></td></tr>
					
						<tr>
							<td align="right">
								<input type="button" id="add" name="add" value="Add Files" onClick="addFileRows()"/>
								<input type="hidden" id="fileTableLength" name="fileTableLength" />

							</td>
							<td><input type="submit" id="create" name="create" value="Create" onclick="set('save'); "/></td>
							<td><input type="button" name="reset" id="reset" value="Reset" onclick="refrshFile();"/></td>
						</tr>
						<input type="hidden" id="dispatch" name="dispatch"/>
					    <input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</tr>    
					</table>
				</form>
				</div>
				<div class="tab-page" id="search-page1" >
					<h2 id="tab22" class="tab">Search/Update File</h2>
				<form id="searchForm" name="searchForm" action="fileTrackingAction.do" method="post">
					<table width="100%" border="0">
						<tr>
									<td>File Created From Date</td>
									<td><input type="text" id="fromDate"   name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>File Created To Date</td>
									<td><input type="text" id="toDate"   name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional,custom[custdate],future1[#fromDate],past[now]] text-input datepicker" /></td>
									<td>Patient ID</td>
								<td>
							       <input type="text" id="patientVal" name="patientVal" style="background-color: #ECF6C3;" />
								</td>
								
							    <td>Patient Name</td>
								<td>
							       <input type="text" id="patientNam" name="patientNam" style="background-color: #ECF6C3;"/>
								</td>
								 <td>Case Sheet Id</td>
								<td>
							       <input type="text" id="caseSheetVal" name="caseSheetVal" style="background-color: #ECF6C3;" />
								</td></tr>
						<tr>
								<td>Location</td>
								<td>  <input type="text" name="locationID" id="locationID" style="background-color: #ECF6C3;">
							     
							    </td>
								<td>Last Episode ID</td>
								<td>
							       <input type="text" id="lastEpisodeId" name="lastEpisodeId" style="background-color: #ECF6C3;" />
								</td>
								<td>Last Episode Date</td>
								<td>
							       <input type="text" id="lastEpisodeDate" name="lastEpisodeDate" style="background-color: #ECF6C3;" />
								</td>
								<td>Last Episode From Date</td>
								<td>
							       <input type="text" id="lastEpisodeFromDate" name="lastEpisodeFromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" />
								</td>
								<td>Last Episode To Date</td>
								<td>
							       <input type="text" id="lastEpisodeToDate" name="lastEpisodeToDate" style="background-color: #ECF6C3;" class="input_field_medium validate[custom[custdate],future1[#lastEpisodeFromDate],past[now]] text-input datepicker" />
								</td>
								</tr><tr>
								<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
								<td align="right"><input type="Reset" id="reset" name="reset" value="Reset" /></td>
								<td align="right">
									<input type="button" name="prints" id="prints" value="Export to Excel" onclick="tableToExcel('searchFileCreationTbl', 'File Tracking Report');"> 
								</td>
                              <input type="hidden" name="dispatch" id="dispatch"/>
						 </tr>
					</table>	
					<div id="demo_jui">
							<table id="searchFileCreationTbl" style="display:none;" class="display">
								<thead>
									<tr>
									    <th width="1%">S.No</th>
										<th width="100%">Patient ID</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Case Sheet ID</th>
										<th width="25%">Last Episode ID</th>
										<th width="25%">Last Episode Date</th>
										<th width="25%">Location</th>
										<th width="25%">File Status</th>
										<th width="25%" >Action</th>
									</tr>
								</thead>
																
							</table>
						</div>
					</form>
				</div>
				</div>
				</td>
			</tr>
				</table>
			</div>
		</div>
		</div></div>
	</div>
</body>
</html>