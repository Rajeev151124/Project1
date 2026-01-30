<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<html>
	<head>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<script>
			function setValue1(val,value) {
				window.opener.getNyhaClassicationFromSFS(val,value);
				window.close();
			}
		</script>
	</head>
	<body>
		<form name="mallumpatti">
			<table width="100%" border="0">
				<script id="xmlDataIsland" type="xml/data">
					<companies>
			<% 			Hashtable ht		= 	util.getNYHAClassificationList();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						int id				=	0; 
						String desc			=	"";
						String longDesc		=	"";
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();	
								longDesc	=	util.getNYHALongDesc(id);			%>	
								<company>
									<ID><%=id%></ID>
									<Description><%=desc%></Description>
									<LongDescription><%=longDesc%></LongDescription>
								</company>
			<%				}
						}	 	%>		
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
					var columns = ["ID","Description","LongDescription"];
					//	create ActiveWidgets Grid javascript object
					var obj = new AW.UI.Grid;
					//	assign unique id for the grid element
					obj.setId("myGrid");
					obj.setStyle("width","97%");
					obj.setSize(400,100);
					//	set number of columns, rows
					obj.setColumnCount(3);
					obj.setRowCount(4);
					obj.setColumnWidth([75,75,245]);
					//	provide column labels
					obj.setHeaderText(columns);
					//	define data formats
					var str = new AW.Formats.String;
					var num = new AW.Formats.Number;
					//	set data formats
					obj.setCellFormat([str,str,str]);
					//	provide external model as a grid data source
					obj.setCellModel(table);
					//	write grid html to the page
					document.write(obj);
					obj.onCellClicked = function(event, col, row){setValue1(this.getCellText(0, row),this.getCellText(1, row))};
				</script>	
			</table> 
		</form>
	</body>
</html>