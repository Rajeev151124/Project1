<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
	<head>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
        <script type="text/javascript">
		
		//Added for Speciality and doctors by srikar
		 function getRoasterDocotrsList(ccName,deptId) {
		    if(deptId==""){ //Added condition for select option in Speciality dropdown
			alert("Please Select valid Speciality");
            window.location.reload();
			return false;
			}
		//alert("664"+deptId);
		fieldName 			= 	ccName;
		var dept			=	deptId;
		//var episodeType		=	document.getElementById("episodeType").value;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			
				var url        	=   "ajaxAction.do?dispatch=getDoctorListForDeptIpd&id="+dept;
				//alert("678");
			}
			
			xmlHttp.onreadystatechange	=	stateChangedDoc;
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
	function stateChangedDoc() { 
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
				//alert('Rostering Not Done For Doctor');
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Episode', 
			            message:  'No doctors are assigned to this department', 
			            timeout:   3000 
			        });
			}
			//jQuery.unblockUI();
		}
	} 
	//End here
		
		$(function() {
			$('#fromDate').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					//yearRange: "0:+100"
				});
				$('#toDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					//yearRange: "0:+100"
				});
			
			  var myTable=$('#patient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Future Schedule WorkList', 
							message:  'Special symbols not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			});
			
			/*--row click event to capture row value which is invisible--*/
			$('#schedule tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			/* Ajax Data grid*/
			
			$('#searchFaWl').live('click', function (event) {
				var flag=$("#searchForm").validationEngine('validate');
				if(flag){
					grid_refresh();
				}
				
			});
			var oTable;
			function grid_refresh(){
				var deptId=document.getElementById('deptIdAttending').value;
				var docId=document.getElementById('consultingDoctorAttending').value;
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				document.getElementById('schedule').style.display='table';
				var oTable1 = $("#schedule").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#schedule").dataTable({
				"sDom": 'T<"clear">lfrtip',
					"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons":  [
									
									
									{
										"sExtends": "xls",
										"mColumns": [0,1,2,3,4,5,6,7,8,9,10]
									},
									{
										"sExtends": "pdf",
										"mColumns": [0,1,2,3,4,5,6,7,8,9,10],
										"sPdfOrientation": "landscape",
										"sPdfMessage": "List of opd patients for <%=util.getHospitalFullName()%> Hospitals "
									},
								]
								
							},
								"bServerSide": true,
								"sAjaxSource": "futureAppointSearchAction.do?dispatch=futureAppointmentSearch&deptId="+deptId+"&docId="+docId+"&purpose=opworklist&fromDate="+fromDate+"&toDate="+toDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aaSorting": [[ 4, "asc" ]],
								"aoColumns": [	{ "sName": "sch_id"},
												{ "sName": "patientId" },
												{ "sName": "patName"},
												{ "sName": "mobile"},
												{ "sName": "sch_date"},
												{ "sName": "from_time"},
												{ "sName": "to_time"},
												{ "sName": "docName"},
												{ "sName": "speciality"},
												{ "sName": "Generated Date"},
												{ "sName": "Generated By"},
												{
							"aTargets": [0],
							"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
							var dateString = oData[4]; 
							const [day, month, year]=dateString.split('/');
							const dateObj = new Date(+year, +month - 1, +day);
							var today = new Date();
							var b = '';
							 if(dateObj>=today ){
                               b=$('<button id="createOpButton" style="margin:0;" disabled>Create OP Visit</button>');
								 }else if (oData[12]=='TP'){
												b=$('<button id="createOpButton" style="margin:0;" disabled>Create OP Visit</button>');
										}else{
											b=$('<button id="createOpButton" style="margin:0;" >Create OP Visit</button>');
                                        }	
													b.button();
															b.on('click',function(){
															document.getElementById('shedulingId').value = oData[0];
															//document.searchForm.dispatch.value	=	'createOPVisit';
															//$("#searchForm")[0].submit();
															window.location.href = "episode.do?shedulingId="+document.getElementById('shedulingId').value+"&type=createOPVisit";
															return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},{ "sName": "Generated Date","bSortable":false}
												

											]
								
							});	
							oTable1.fnSetColumnVis( 12, false,false );
			}
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			
			$(document).ready(function() {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				grid_refresh();
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Future Appointments Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="futureAppointSearchAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table>
								<tr>
									<td align="right"><label id="speDeptChange" >Speciality</label></td>
									<td>
										<select id="deptIdAttending" name="deptIdAttending" class="input_field_mdropdown validate[optional]" onchange="getRoasterDocotrsList('consultingDoctorAttending',this.value)">
											<option value="">Select</option>
						<% 					try {
												Hashtable ht		= 	util.getDepartmentListByCondition();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												int id				=	0; 
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id%>"> <%=desc%></option>					 
						<%							}
												} 
											} catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td align="right"><label id="speDocChange" >Practitioner</label></td>
									<td>
										<select id="consultingDoctorAttending" name="consultingDoctorAttending" class="input_field_mdropdown validate[optional]">
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getDoctorList();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												int id				=	0; 
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id%>"> <%=desc%></option>					 
						<%							}
												}
											} catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td>   </td>
									<td>
										<table>
											<tr>
												<td>From Date</td>
												<td>
													<input type="text" id="fromDate" name="fromDate" value="" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" onkeydown="return false"  maxlength="10"/>
												</td>                                                                
												<td>To Date</td>
												<td>
													<input type="text" id="toDate" name="toDate" value="" class="input_field_medium validate[required,custom[custdate],future[#fromDate],future[now]] text-input datepicker" onkeydown="return false" maxlength="10"/>
												</td>                                                   
												<td><input type="button" name="searchFaWl" id="searchFaWl" value="Search"/></td>
											</tr>
										</table>
									</td>
									
								</tr>
							</table>

							<table id="schedule" class="display" style="display:none;"  width="100%" border="0">

								<thead>
									<tr>
										<th>Scheduling ID</th>
										<th>Patient ID</th>
										<th>Patient Name</th>
										<th>Mobile No.</th>
										<th>Schedule Date</th>
										<th>From Time</th>
										<th>To Time</th>
										<th>Doctor Name</th>
										<th>Speciality</th>
										<th>Generated Date</th>
										<th>Generated By</th>
										<th>Create Episode</th>
										<th></th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="shedulingId" id="shedulingId"/>
				</form>
			</div>
		</div>
    </body>