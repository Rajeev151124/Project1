	<head>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/themes/base/jquery-ui.css" media="all"/>
		<link type="text/css" rel="stylesheet" href="grid/media/themes/smoothness/jquery-ui-1.7.2.custom.css" media="all"/>
		<script type="text/javascript" src="grid/scripts/jquery.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#patient tbody tr").live('dblclick',function (event) {
				
				var aData = oTable.fnGetData(this); // get datarow
				console.log(aData);
				/*assign a value to display*/
		<%		HttpSession session1=	request.getSession(false);
				String purpose 		=	"";
				int lno				=	0;
				String identityParam ="";
				
				
				if(request.getParameter("purpose")!=null){
					String s = request.getParameter("purpose");
					session1.setAttribute("purpose",s);
					purpose = (String)session1.getAttribute("purpose");
					if(request.getParameter("lno")!=null){
						lno		=	Integer.parseInt(request.getParameter("lno"));
					}
					if(request.getParameter("identityParam")!=null){
						identityParam		=	request.getParameter("identityParam");
					}
					if(request.getParameter("purpose")=="famHis"){  %>
						if (null != aData) {  // null if we clicked on title row 
							document.getElementById("familyHistory").value	=	aData[0];
							document.getElementById("familyHistoryID").value=	aData[0];
						}
		<%			} if(request.getParameter("purpose")=="proDiag"){ %>
						if (null != aData) { 
							document.getElementById("pDiagnosisID").value=aData[0];
							document.getElementById("provisionalDiagnosis").value=aData[0];
						}
		<%			} if(request.getParameter("purpose")=="finDiag"){ %>
						if (null != aData) { 
							document.getElementById("fDiagnosisID").value=aData[0];
							document.getElementById("finalDiagnosis").value=aData[0];
						}
		<%			} if(request.getParameter("purpose")=="drugs"){ %>
						if (null != aData) { 
							document.getElementById("drugsID").value=aData[0];
							document.getElementById("drugs").value=aData[0];
						}
		<%			}
				}	%>
				console.log('<%=identityParam%>');
				<%if(identityParam.equals("tab1")){%>
				console.log("--tab1--");
				
					var p = '<%=purpose%>';
					
					window.opener.GetICDValueFromChild1(aData[0],p,<%=lno%>,aData[3],aData[2]);// IcdCode_id,Purpose,IcdCode_shortDesc,IcdCode_LongDesc,
					window.close();
				<%}else if(identityParam.equals("tab2")){%>
				//alert("--tab2--");
					var p = '<%=purpose%>';
					window.opener.GetICDValueFromChild2(aData[0],p,<%=lno%>,aData[3],aData[2]);// IcdCode_id,Purpose,IcdCode_shortDesc,IcdCode_LongDesc,
					window.close();
				<%}else if(identityParam.equals("tab3")){%>
				//alert("--tab3--");
					var p = '<%=purpose%>';
					window.opener.GetICDValueFromChild3(aData[0],p,<%=lno%>,aData[3],aData[2]);// IcdCode_id,Purpose,IcdCode_shortDesc,IcdCode_LongDesc,
					window.close();
				<%}else if(identityParam.equals("tab4")){%>
					//alert("--tab4--");
					var p = '<%=purpose%>';
					window.opener.GetICDValueFromChild4(aData[0],p,<%=lno%>,aData[3],aData[2]);// IcdCode_id,Purpose,IcdCode_shortDesc,IcdCode_LongDesc,
					window.close();
				<%}else{%>
					<%if (purpose.equals("dischargeNote")){%>
						console.log("--if discharge note--");
						javascript:messageAsDesIsAdded(aData[2]);
						window.opener.GetICDValueFromChild(aData[0],'<%=lno%>','<%=purpose%>',aData[1],aData[2])//IcdCode_id,Purpose,IcdCode_shortDesc,IcdCode_LongDesc,
						
						//window.close()
					<%}else{%>
						console.log("--if not discharge note window will close --");
						var p = '<%=purpose%>';
						window.opener.GetICDValueFromChild(aData[0],p,aData[1],aData[2]);// IcdCode_id,Purpose,IcdCode_shortDesc,IcdCode_LongDesc,
						window.close()
					<%}%>
				<%}%>
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchICDCode.do?dispatch=searchICDCodes",
								"bProcessing": true,
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"sPaginationType": "full_numbers",
								"iDisplayLength": 25,
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "ICD_Code" },
												{ "sName": "ICD_Description" },
												{ "sName": "Chapter" },
												{ "sName": "Chapter_Description" },
												{ "sName": "Group" },
												{ "sName": "Group_Description" },
												{ "sName": "Sub_Group" },
												{ "sName": "Sub_Group_Description" },
												{ "sName": "Sub_Group_Level" },
												{ "sName": "Sub Group_Level_Description" },
												{ "sName": "icd_code_long_Description" }
											 ]
							});
							oTable.fnSetColumnVis( 0, false,false );
							oTable.fnSetColumnVis( 2, false,false );
							oTable.fnSetColumnVis( 3, false,false );
							oTable.fnSetColumnVis( 6, false,false );
							oTable.fnSetColumnVis( 7, false,false );
							oTable.fnSetColumnVis( 8, false,false );
							oTable.fnSetColumnVis( 9, false,false );
			});
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>ICD Search</h3>
				</div>
				<form id="searchForm" name="searchForm" action="searchICDCode.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:opx solid">
						<div id="demo_jui">
							<table id="patient" class="display">
								<thead>
									<tr>
										<th>ICD Code Id</th>
										<th>ICD Code</th>
										<th>Chapter</th>
										<th>Chapter Description</th>
										<th>Group</th>
										<th>Group Description</th>
										<th>Sub Group</th>
										<th>Sub Group Description</th>
										<th>Sub Group Level</th>
										<th>Sub Group Level Description</th>
										<th>ICD Code Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="familyHistory" id="familyHistory"/>
				</form>
			</div>
		</div>
	</body>