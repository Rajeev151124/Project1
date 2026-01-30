<%@ page import="com.cgsl.neura.bean.AccountDocumentVO" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date" %>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
 <jsp:useBean id="form" class="com.cgsl.neura.bean.AccountDocumentVO" scope="page" />

	<head>
		<title>..:: Neura - Account Document View::..</title>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<script>
		function set(target){
			document.insertForm.dispatch.value=target;
		}
		function validate(){
			if(document.getElementById("documentNo").value==""){
				alert("Please enter or select Document No");
				document.getElementById("documentNo").focus();
				return false;
			}
			if(document.getElementById("seviceEntity").value==""){
				alert("Please select Service Entity");
				document.getElementById("seviceEntity").focus();
				return false;
			}
			return true;
		}
		function MM_openBrWindow2(theURL,winName,features) { 
			targetWin = window.open(theURL,winName,features);
			targetWin.focus();
		} 
		function GetValueFromChild(myValue,val1,val2){
			document.getElementById('documentNo').value=myValue;
			document.getElementById('fiscalYear').value=val1;
			var se = document.getElementById('seviceEntity');
			for(var i =1 ; i< se.length ; i++){
				if(se.options[i].text==val2){
					document.getElementById('seviceEntity').options[i].selected = true;
				}
			} 
			document.getElementById('documentNo').focus();
		} 
		$(document).ready(function(){
			
	<%		String msg="";
			if(request.getAttribute("status")!=null){
				msg=request.getAttribute("status").toString();%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Service WorkList', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
	<%		}	
			if(request.getAttribute("AccountDocumentBean")!=null){
				form = (AccountDocumentVO)request.getAttribute("AccountDocumentBean");%>
				$("#fiscalYear").val('<%=form.getFiscalYear()%>') ;
	<%		} %>
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		});

		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Account Document View</h3>    
			</div>
				<form name="insertForm" id="insertForm" action="accountDocumentView.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="100%"> 
								<table width="100%">
									<tbody>
										<tr >
											<td width="50%" align=right>Document Number <span class="mandatory">*</span> </td>
											<td width="50%"><input type="text" class="input_field_medium validate[required,custom[onlyLetterNumber],maxSize[15]]" maxlength="15"  name="documentNo" id="documentNo" value="<%=form.getDocumentNo()%>" />
												<a href="javascript:MM_openBrWindow2('accountDocumentViewSearch.jsp','123','width=835,height=650'); ">
													<img border="0" src="images/icon_sfs.gif" class="icon">
												</a>
											</td>
										</tr>
										<tr >
											<td width="50%" align=right>Service Entity <span class="mandatory">*</span> </td>
											<td width="50%" >
												<select class="input_field_mdropdown validate[required]" id="seviceEntity" name="seviceEntity"/>            
													<option value="">Select...</option>
										<% 			try {	    
														Hashtable ht		= 	util.getServiceEntityList();
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0; 
														String desc			=	"";
														int serviceEntityId	=	0;
														if(form.getSeviceEntityId() != null) {
															serviceEntityId	=	form.getSeviceEntityId(); 
														}
														for(int i=0;i<listOfIds.size();i++) {
															id 				= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 			= 	ht.get(id).toString();
															if(serviceEntityId == id) {	%>
																<option value="<%=id%>" selected="selected"> <%=desc%></option>
										<%					} else {	%>
																<option value="<%=id%>" > <%=desc%></option>
										<% 					}				
														}
													} catch (Exception e) {
														e.printStackTrace();
													} 	%>
												</select>
											</td>
										</tr>
										<tr >
											<td width="50%" align=right>Fiscal Year</td>
											<td width="50%"><input type="text" class="input_field_small" name="fiscalYear" id="fiscalYear"  size="8" maxlength="4"  /></td>
										</tr>
										<tr>
											<th class="tblFooters" align="right" colSpan="5"> 
												<input type="submit" name="display" value="Display" id="display" onclick="set('display');"/>  
												<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
											</th>
										</tr>
									</tbody>
								</table>
						<%    	ArrayList list=new ArrayList();
								try{ 
									if(request.getAttribute("ListOfAccountDocuments")!=null){
										list =(ArrayList)request.getAttribute("ListOfAccountDocuments");
									}
									if(list.size()>0 && list!=null){ %>
								<table width="100%">
									<tbody>
										
										<tr align="left">
											<td colspan="4">
												<fieldset class="step">
													<legend>Data Entry View</legend>
												</fieldset>
											</td>
										</tr>
										<tr >
											<td width="25%" align="right">Document Date </td>
											<td width="25%"><input type="text" name="documentDate" class="input_field_small" id="documentDate" value="<%=form.getDocumentDateFrom()%>"  readonly /></td>
											<td width="25%" align="right">Posting Date  </td>
											<td width="25%"><input type="text" name="postingDate" id="postingDate" class="input_field_small" value="<%=form.getPostingDateFrom()%>"   readonly/></td>
										</tr>
										<tr >
											<td width="25%" align="right">Period </td>
											<td width="25%"><input type="text" name="period" id="period" class="input_field_small" value="<%=form.getPeriod()%>"   readonly/></td>
											<td width="25%" align="right">Currency</span> </td>
											<td width="25%"><input type="text" name="currency" id="currency" class="input_field_medium" value="<%=form.getCurrency()%>"  readonly/></td>
										</tr>
									</tbody>
								</table>
								<script id="xmlDataIsland" type="xml/data">
									<companies>
							<% 		java.util.Iterator it = list.iterator();
									while(it.hasNext()){
										AccountDocumentVO vo = (AccountDocumentVO)it.next(); %>
										<company>
											<td><%=form.getServiceEntityName()%></td>
											<td><%=vo.getPostingKey()%></td>
											<td><%=vo.getAccountNo()%></td>
											<td><%=vo.getGlAcName()%></td>
											<td><%=vo.getAmount()%></td>
											<td><%=vo.getCostCenterName()%></td>
											<td><%=form.getCurrency()%></td>
										</company>
							<%		}  %>
									</companies>
								</script>
								 <script type="text/javascript">

									//	create ActiveWidgets data model - XML-based table
									var table = new AW.XML.Table;

									//  get reference to the xml data island node
									var xmlNode = document.getElementById("xmlDataIsland");

									// extract xml string
									var xmlString = xmlNode.innerHTML;

									//	assign xml data
									table.setXML(xmlString);

									//	define column labels
									var columns =["Service Entity", "Posting key", "Account No ","Description","Amount","Cost Center ","Currency"];

									//	create ActiveWidgets Grid javascript object
									var obj = new AW.UI.Grid;

									//	assign unique id for the grid element
									obj.setId("myGrid");
									obj.setStyle("width","97%");
									//	set number of columns, rows
									obj.setColumnCount(7);
									obj.setRowCount(<%=list.size()%>);
									
									 obj.setRowHeight(23);
									 obj.setColumnWidth([130,80,80,180,80,150,70]);
									obj.setSelectionMode("single-row"); 
									 //obj.refresh();
									//	provide column labels
									obj.setHeaderText(columns);

									//	define data formats
									var str = new AW.Formats.String;
									var num = new AW.Formats.Number;

									//	set data formats
									obj.setCellFormat([str, str, str, str, str, str, str]);

									//	provide external model as a grid data source
									obj.setCellModel(table);
									   
									//	write grid html to the page
									document.write(obj);
									//obj.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)),(this.getCellText(1, row)),(this.getCellText(4, row)))};

								</script>
						<% 			} 
								}catch(Exception e){e.printStackTrace();} %>
							<input type="hidden" name="dispatch" id="dispatch"/> 
							</td>
						</tr>
		
					</table>
				</form>
			</div>
		</div>
	</body>
