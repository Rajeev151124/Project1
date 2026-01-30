<%@ page language="java" %>
<%@ page import="java.util.*"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Bed Maintenance ::..</title>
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
			function setValue(val){
				document.getElementById('bedId').value=val;
			}
			window.onload = function() {
				<%		String msg="";
			if(request.getAttribute("status")!=null){
				msg=request.getAttribute("status").toString();%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Bed Maintenance', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
		<%	}
				ArrayList list=new ArrayList();
				list=(ArrayList)request.getAttribute("TransferList");
				if(list.size()==0){%>
					document.getElementById('confirm').style.display='none';
		<%		}%>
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
            <h3>Bed Maintenance</h3>    
        </div>
		<form name="servicePharmacy" action="serviceBedMain.do" method="post">
			<table class=data id=tableId width="100%">
				<input type="hidden" value="" name="bedId" id="bedId"/>
				<script id="xmlDataIsland" type="xml/data">
					<companies>
					<%
						ArrayList TransferList=new ArrayList();
						TransferList=(ArrayList)request.getAttribute("TransferList");
						Iterator it=TransferList.iterator();
						while(it.hasNext()){
							ServiceWorkListVO svo=(ServiceWorkListVO)it.next();%>
						<company>
							<BookingID><%=svo.getServiceRenderedId()%></BookingID>
							<SourceDepartment><%=svo.getBedName()%></SourceDepartment>
							<SourceWard><%=svo.getRoom()%></SourceWard>
							<SourceBed><%=svo.getNursingStation()%></SourceBed>
							<SourceWard><%=svo.getFloor()%></SourceWard>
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
					var columns = ["Bed Id","Bed Name","Room","Nursing Station","Floor"];

					//	create ActiveWidgets Grid javascript object
					var obj = new AW.UI.Grid;

					//	assign unique id for the grid element
					obj.setId("myGrid");
					obj.setStyle("width","100%");
					//	set number of columns, rows
					obj.setColumnCount(5);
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
					obj.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};

				</script>	
			</table>
			<input type="submit" name="confirm" id="confirm" value="Confirm" onclick="set('confirmBedMTransfer');return saveValidation();"/>
			<input type="hidden" id="dispatch" name="dispatch"/>
			<input type="button" name="Back" value="Back" onclick="return displayBookingStatus()"/>
		</form>
		</div>
	</div>
	</body>
</html>
