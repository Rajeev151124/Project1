<%@ page import="com.cgsl.neura.bean.MasterCssdsetTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
	<head>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<script>
			
			function closeWin() {
				window.close();
			}
			
		</script>
	</head>
	<body>
		<form name="viewimage" action="">
			<script id="xmlDataIsland" type="xml/data">
				<companies>
		<% 			ArrayList list=new ArrayList(); 
					if(request.getAttribute("SerList")!=null){
						list = (ArrayList)request.getAttribute("SerList");
					}
					Iterator it	= list.iterator();
					while(it.hasNext()){
						MasterCssdsetTbl cssd	= (MasterCssdsetTbl)it.next(); 	%>
						<company>
							<serGrpName><%=cssd.getMasterMaterialServiceHeaderTblByCssdMaterialId().getMasterServiceMaterialGroupTbl().getServiceMaterialGroupDesc()%></serGrpName>
							<department><%=cssd.getMasterMaterialServiceHeaderTblByCssdMaterialId().getMasterDepartmentTbl().getDepartmentDesc()%></department>
							<service><%=cssd.getMasterMaterialServiceHeaderTblByCssdMaterialId().getMaterialServiceDesc()%></service>
						</company>
		<%			}	%>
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
				var columns = ["Service Group", "Department", "Service Desc"];
				//	create ActiveWidgets Grid javascript object
				var obj = new AW.UI.Grid;
				//	assign unique id for the grid element
				obj.setId("myGrid");
				obj.setStyle("width","97%");
				//	set number of columns, rows
				obj.setColumnCount(3);
				obj.setColumnWidth([100,200,150]);
				//obj.setRowHeight(25);
				obj.setSelectionMode("single-row"); 
				obj.setRowCount('<%=list.size()%>');
				//obj.refresh();
				//	provide column labels
				obj.setHeaderText(columns);
				//	define data formats
				var str = new AW.Formats.String;
				var num = new AW.Formats.Number;
				//	set data formats
				obj.setCellFormat([str, str, str]);
				//	provide external model as a grid data source
				obj.setCellModel(table);
				//	write grid html to the page
				document.write(obj);
			</script>
			<table width="100%" border="0">
				<tr class="odd">
					<th colspan="2" align="right"><td align="right"> <input type="button" value="Close" onclick="closeWin()" /></td> </th>
				</tr>
			</table>
			<input type="hidden" name="path"/>
			<input type="hidden" name="dispatch"/>
		</form>
	</body>
</html>