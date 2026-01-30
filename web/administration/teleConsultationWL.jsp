<%@ page import="java.util.Date" %>

<head>
	<meta charset="UTF-8">

    <script src="https://cdn.rawgit.com/malsup/blockui/2.70/jquery.blockUI.js"></script>
    <style>
        a.right {
            display: inline-block;
            text-align: right;
            width: 88%;
        }
    </style>
    <script>
        

   
		
        function getOPDPatients() {
            let opdTable1 = $("#opdPatient").dataTable();
            opdTable1.fnDestroy();

            opdTable = $("#opdPatient").dataTable({
                "fnDrawCallback": function () {
                    document.getElementById("patientId").value = "";
                    document.getElementById("episodeId").value = "";
                },
                "fnRowCallback": function (nRow, aData) {
                    if (aData[3] != "") {
                        $('td:eq(1)', nRow).html(
                            '<a href="#" class="view-link" data-patient="' + aData[3] + '" data-episode="' + aData[7] + '" data-tat="' + aData[1] + '">' + aData[3] + '</a>'
                       
                        );
                        $('td:eq(1)', nRow).addClass('clickable').click(function() {
                        var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId=' + aData[3] + '&episodeId=' + aData[7] + '&tatId=' + aData[1];
						var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
                    });

                    }
                    if (aData[8] == "First Visit") {
                        $('td', nRow).css("background-color", "#9FF4C8");
                    } else {
                        $('td', nRow).css("background-color", "#FDACB4");
                    }
                    if (aData[15] == true) {
                        $('td', nRow).css("color", "#3333FF");
                    }
                },
                "bServerSide": true,
                "sAjaxSource": "doctorWorkListAction.do?dispatch=searchTeleConsultationPatients",
                "bProcessing": true,
                "sPaginationType": "full_numbers",
                "bJQueryUI": true,
                "aoColumns": [	{  "sName": "date",bVisible:false },
																	{  "sName": "id",bVisible:false },
																	{ "sName": "tokenNo" },
																	{ "sName": "pat_id"},
																	{ "sName": "first_name"},
																	{ "sName": "age",bSortable:false},
																	{ "sName": "gender"},
																	{ "sName": "episode_Id"},
																	{ "sName": "First Visit"},	
																	{ "sName": "visit_date"},
																	{ "sName": "camp_loc"},
																	{ "sName": "gen_by"},	
																	{ "sName": "action", bVisible:false},
																	{ "sName": "status", bVisible:false},
																	{ "sName": "epd_status", bVisible:false},
																	{ "sName": "refFlag", bVisible:false},
																	{ "sName": "greenFlag", bVisible:false},
																	{ "sName": "greenFlag", bVisible:false},
																	{
                       "aTargets": [0],
                        "fnCreatedCell": function(nTd, sData, oData, iRow, iCol) {
							var b = $('<button id="startConsultBtn"  style="margin:0;height:25px;font-size:8px;">Start Video Consultation</button>');

                           var consultationStarted = localStorage.getItem('consultationStarted') === 'true';
                            // Add click event directly to the button
                            b.button();
                            b.on('click', function () {
                                if(consultationStarted){
                                    alert("Consultation already started")
                                    return false;
                                } 
                                localStorage.setItem('consultationStarted', 'true');
                                $(".startConsultBtn").prop('disabled', true);


								let patientId = oData[3];
								let episodeId = oData[7];
								let patientName = oData[4];
								let doctorName = oData[20];
								let doctorId = oData[19];
                          
                                if (null != oData) {
                                                    var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId=' + oData[3] + '&episodeId=' + oData[7] + '&tatId=' + oData[1]+'&teleType='+ oData[18] + '&userId='+ oData[23] + '&TC';
														
												// Open clinical note on the left side
												var noteWin = window.open(
													url,
													'_blank',
													'scrollbars=1,resizable=1,width=800,height=700,left=0,top=0'
												);
												document.getElementById("patientId").innerHTML = oData[3];
											}

											// Get screen width to position video window on the right
											var screenWidth = screen.availWidth;
											var videoWidth = 500;

											// Open video on the right side
											//var videoUrl = "video.html#"+oData[3]+oData[7]+oData[19];
											var videoUrl = "video.html#" + oData[3] + "/" + oData[7] + "/" + oData[19];
											var videoLeft = screenWidth - videoWidth; // right edge
											window.open(
												videoUrl,
												'_blank',
												'scrollbars=1,resizable=1,width=' + videoWidth + ',height=700,left=' + videoLeft + ',top=0'
											);
										});
										// Clear the table cell and add the button
									
										$(nTd).empty().append(b);
									},
									"bSortable": false
								}
								]
								} );
				setTimeout(getOPDPatients, 240000); // schedule next refresh after 15sec
			}
       
			$(document).ready(function () {
				getOPDPatients();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		 if (request.getAttribute("status") != null) {
					String status =(String)request.getAttribute("status"); %>
					jQuery.blockUI( {
						theme:     true,
						title:    'Tele Consultation Woklist',
						message:  '<%=status%>',
						timeout : 2000
					});
		<%		 }%>
			});
			
			function refresh(){
				getOPDPatients();
			}
			
			
			function set(target){ 
			   document.searchForm.dispatch.value=target; 
		    }
		
	$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForEncounter",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});		


    </script>
</head>

<body id="dt_example">

    <div id="content">
        <div id="wrapper">
            <div style="" id="titletxt">
                <h3>Tele Consultation Worklist<a class="right" href="javascript:refresh();">Refresh</a></h3>
            </div>
            <form id="searchForm" name="searchForm" action="teleConsultationWL.do" method="post">
                <div id="container">
                    <div id="demo_jui">
                        <table width="100%">
                            <tbody>
                                <tr align="left">
                                    <td>
                                        <fieldset class="step">
                                            <legend>OPD Patients</legend>
                                        </fieldset>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                        <table id="opdPatient" class="display" width="100%">
                            <thead>
                                <tr>
                                    <th>date</th>
                                    <th>Id</th>
                                    <th>Patient Q</th>
                                    <th>Patient Id</th>
                                    <th>Patient Name</th>
                                    <th>Age</th>
                                    <th>Gender</th>
                                    <th>Visit Id</th>
                                    <th>Visit Type</th>
                                    <th>Visit Date</th>
                                    <th>Camp Location</th>
                                    <th>Generated By</th>
                                    <th>Action</th>
                                    <th>Status</th>
                                    <th>Encounter Status</th>
                                    <th>Reference Flag</th>
                                    <th>Green Flag</th>
                                    <th>User Id</th>
                                    <th>Start Consultation</th>
                                </tr>
                            </thead>
                            <tbody>
                            </tbody>
                        </table>
                    </div>
                </div>
                <input type="hidden" name="dispatch" id="dispatch" />
                <input type="hidden" name="patientId" id="patientId" />
                <input type="hidden" name="episodeId" id="episodeId" />
                <input type="hidden" name="wList" id="wList" value="doctorWL" />
            </form>
        </div>
    </div>

  
</body>
   
