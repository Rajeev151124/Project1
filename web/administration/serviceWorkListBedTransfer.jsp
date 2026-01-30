<%@ page import="java.util.*"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: BedTransfer ::..</title>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>		
		<link type="text/css" rel="stylesheet" href="css/zj-accordmenu.css"/>
		<link type="text/css" rel="stylesheet" href="css/jquery-uiCgsl.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<script type="text/javascript" src="js/jquery.js"></script>			
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<script>
			function displayBookingStatus(){
				window.close();
			}
			function set(target){
				document.servicePharmacy.dispatch.value=target;
			}
			function setValue(val,val1){
				document.getElementById('sourceBedId').value=val;
				document.getElementById('bedId').value=val1;
			}
			window.onload = function() {
		<%		String msg="";
				if(request.getAttribute("status")!=null){
					msg=request.getAttribute("status").toString();%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Bed Transfer', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		}
				ArrayList list=new ArrayList();
				list=(ArrayList)request.getAttribute("TransferList");
				if(list.size()==0){%>
					document.getElementById('confirm').style.display='none';
			<%	}%>
			};
			function saveValidation(){
				if(document.getElementById('bedId').value==""){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Bed Maintenance', 
						message:  'Please Select Record', 
						timeout:   2000 
					});
					return false;
				}
				return true;
			}
		</script>
	</head>	
	<body>
		<div id="content">            
        <div id="wrapper">
		<div style="" id="titletxt">
            <h3>Bed Transfer</h3>    
        </div>
		<form name="servicePharmacy" action="serviceTransfer.do" method="post">
			<TABLE class=data id=tableId width="100%">
				<input type="hidden" value="" name="bedId" id="bedId"/>
				<input type="hidden" value="" name="sourceBedId" id="sourceBedId"/>
				<script id="xmlDataIsland" type="xml/data">
					<companies>
					<%  ArrayList TransferList=new ArrayList();
						TransferList=(ArrayList)request.getAttribute("TransferList");
						Iterator it=TransferList.iterator();
						while(it.hasNext()){
							ServiceWorkListVO svo=(ServiceWorkListVO)it.next();%>
						<company>
							<BookingID><%=svo.getServiceRenderedId()%></BookingID>
							<SourceDepartment><%=svo.getSourceDepartment()%></SourceDepartment>
							<SourceBed><%=svo.getSourceBed()%></SourceBed>
							<SourceWard><%=svo.getSourceWard()%></SourceWard>
							<Doctor><%=svo.getChangeDoctor()%></Doctor>
							<FromDate><%=svo.getFromDate()%></FromDate>
							<ToDate><%=svo.getToDate()%></ToDate>
							<PatientID><%=svo.getPatientId()%></PatientID>
							<PatientName><%=svo.getPatientName()%></PatientName>
							<Sex><%=svo.getGender()%></Sex>
							<EpisodeID><%=svo.getEpisodeId()%></EpisodeID>
							<EpisodeType><%=svo.getEpisodeType()%></EpisodeType>
							<Department><%=svo.getDepartment()%></Department>
							<Ward><%=svo.getWardNo()%></Ward>
							<Bed><%=svo.getBedName()%></Bed>
							<Resource><%=svo.getConsultation()%></Resource>
						</company>
					<%	}%>
					</companies>
				</script>
				<script type="text/javascript">

					//	create ActiveWidgets data model - XML-based table
					var table = new AW.XML.Table;

					//  get reference to the xml data island node
					var xmlNode = document.getElementById("xmlDataIsland");

					// extract xml string
					var xmlString = xmlNode.innerHTML;
					//alert(xmlString);
					//	assign xml data
					table.setXML(xmlString);

					//	define column labels
					var columns = ["BookingID","SourceDepartment","SourceBed","SourceWard","Doctor","FromDate","ToDate","PatientID","PatientName","Sex","EpisodeID","EpisodeType","Department","Ward","Bed","Resource"];

					//	create ActiveWidgets Grid javascript object
					var obj = new AW.UI.Grid;

					//	assign unique id for the grid element
					obj.setId("myGrid");
					obj.setStyle("width","100%");
					//	set number of columns, rows
					obj.setColumnCount(16);
					obj.setRowCount(<%=TransferList.size()%>);

					//	provide column labels
					obj.setHeaderText(columns);

					//	define data formats
					var str = new AW.Formats.String;
					var num = new AW.Formats.Number;

					//	set data formats
					obj.setCellFormat([str,str,str,str,str,str,str,str,str,str,str,str,str,str,str,str]);

					//	provide external model as a grid data source
					obj.setCellModel(table);

					//	write grid html to the page
					document.write(obj);
					obj.onCellClicked = function(event, col, row){setValue(this.getCellText(2, row),this.getCellText(14, row))};

				</script>	
			</table>
			<input type="submit" name="confirm" id="confirm" value="Confirm" onclick="set('confirmTransfer');return saveValidation();"/>
			<input type="hidden" id="dispatch" name="dispatch"/>
			<input type="button" name="Back" value="Back" onclick="return displayBookingStatus()"/>
		</form>
		</div>
		</div>
	</body>
</html>