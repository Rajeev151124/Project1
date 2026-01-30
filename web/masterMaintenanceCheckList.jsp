<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page  import="com.cgsl.neura.bean.MasterHousekeepingMaintanceItemTbl" %> 
<%@page  import="com.cgsl.neura.bean.HousekeepingProcessTbl" %>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
   
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	tp.saveToken(request);
	%>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
    <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
	<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">
	
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
    <script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
	<script type="text/javascript" src="webcam_files/jquery.js"></script>
	<script type="text/javascript" src="webcam_files/prettify.js"></script>
	<script src="webcam_files/default.js"></script>
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
	
</head>
<body>
<style>
			tr.withPriorityCss{
				background-color:#FFA500;
			}
</style>
<script type="text/javascript">

function set(target) {
	//alert("target"+target);
	document.saveForm.dispatch.value	=	target;	
}



function remarksEnable(id){
	if(document.getElementById("labcheckID"+id).checked ){
		document.getElementById("remarks"+id).value=" ";
		document.getElementById("remarks"+id).disabled = false;
		document.getElementById("quantity"+id).disabled = false;
		document.getElementById("maintRemarks"+id).disabled = false;
		document.getElementById("maintQuantity"+id).disabled = false;
				
	}else{
		document.getElementById("remarks"+id).value="Material Cleaned and Working Condition";
		document.getElementById("remarks"+id).disabled = true;	
		document.getElementById("quantity"+id).disabled = true;	
	} 
}


function loadValues(){
	<%if(request.getAttribute("bedId")!=null && !request.getAttribute("bedId").equals("")){
	System.out.println("-----------bedId---------"+request.getAttribute("bedId").toString());%>
	document.getElementById("bedId").value='<%=request.getAttribute("bedId").toString()%>';
		
  <%}%>
	
	<%if(request.getAttribute("houseKeepingCheckList")!=null && !request.getAttribute("houseKeepingCheckList").equals("")){
		System.out.println("-------------------houseKeepingCheckList-------------------");		
		ArrayList houseKeepingCheckListVO=(ArrayList)request.getAttribute("houseKeepingCheckList");
		Iterator checkList=houseKeepingCheckListVO.iterator();
		int ep=1;
		while(checkList.hasNext()){
			MasterHousekeepingMaintanceItemTbl hmcheckList =(MasterHousekeepingMaintanceItemTbl)checkList.next();
			if(hmcheckList!=null){%>
			//addRowOfContainers('<%=hmcheckList.getItemDesc()%>','<%=hmcheckList.getMasterTransactionItemId()%>')
			addRowOfContainers();
			<% if(hmcheckList.getMasterTransactionItemId()!=null){%>
			document.getElementById("itemIdh<%=ep%>").value ='<%=hmcheckList.getMasterTransactionItemId()%>';
			
			<%}	if(hmcheckList.getItemDesc()!=null){%>
			document.getElementById("itemName<%=ep%>").value ='<%=hmcheckList.getItemDesc()%>';		
			document.getElementById("itemNameh<%=ep%>").value ='<%=hmcheckList.getItemDesc()%>';			
			<%	}%>
			
			
			<%}ep++;}
		%>
		
	
	<%} if(request.getAttribute("hkHodbean")!=null && !request.getAttribute("hkHodbean").equals("")){
		System.out.println("------------------hkHodBean--------------");
		ArrayList<HousekeepingProcessTbl> hkHodBean=(ArrayList)request.getAttribute("hkHodbean");
		Iterator hkHodcheckList=hkHodBean.iterator();
		int ep=1;
		//alert("2");
		//addRowOfContainers();
		while(hkHodcheckList.hasNext()){
			HousekeepingProcessTbl hodAuthcheckList =(HousekeepingProcessTbl)hkHodcheckList.next();
			if(hodAuthcheckList!=null){%>
			addRowOfContainers();
			document.getElementById("itemIdh<%=ep%>").value ='<%=hodAuthcheckList.getMasterHousekeepingMaintanceItemTbl().getMasterTransactionItemId()%>';			
			document.getElementById("itemName<%=ep%>").value ='<%=hodAuthcheckList.getMasterHousekeepingMaintanceItemTbl().getItemDesc()%>';
			<%if(hodAuthcheckList.getMaintenanceDoneRemarks()!=null  ){%>
			document.getElementById("maintRemarks<%=ep%>").value ='<%=hodAuthcheckList.getMaintenanceDoneRemarks()%>';
			<%}if(hodAuthcheckList.getAmount()!=null ){%>
			document.getElementById("maintQuantity<%=ep%>").value ='<%=hodAuthcheckList.getAmount()%>';
			
				
			
	<%}}ep++;}	}	%>
		
	
	
}
//function addRowOfContainers(val,inst) {
	//alert(val+"----"+inst);
	function addRowOfContainers() {
	
	var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
	//alert(mlastRow);
	var tbl = document.getElementById('containerDetailsTbl');
	var lastRow = tbl.rows.length;
	//alert(lastRow);
	var iteration = lastRow;
	var row = tbl.insertRow(lastRow);
	if(lastRow ==0)
	$(row).addClass('hder'); 
	if(mlastRow==-1) {
		
		var cell1 = row.insertCell(0);
		cell1.width="1%";
		var textNode1 = document.createTextNode('Check');
		cell1.appendChild(textNode1);
		
		var cell2 = row.insertCell(1);
		cell2.width="9%";
		var textNode2 = document.createTextNode('Item Desc');
		cell2.appendChild(textNode2);
		
		var cell22 = row.insertCell(2);
		cell22.width="15%";
		var textNode22 = document.createTextNode('Remark');
		cell22.appendChild(textNode22);

		var cell23 = row.insertCell(3);
		cell23.width="15%";
		var textNode23 = document.createTextNode('Quantity');
		cell23.appendChild(textNode23);

		<% if(request.getAttribute("hkHodbean")!=null && !request.getAttribute("hkHodbean").equals("")){%>
		//alert("2");
		var cell24 = row.insertCell(4);
		cell24.width="15%";
		var textNode24 = document.createTextNode('MainteanceDone Remarks');
		cell24.appendChild(textNode24);
		
		
	<%}%>
	
		
	<% if(request.getAttribute("hkHodbean")!=null && !request.getAttribute("hkHodbean").equals("")){%>
		//alert("2");
		var cell25 = row.insertCell(5);
		cell25.width="15%";
		var textNode25 = document.createTextNode('Mainteance Quantity');
		cell25.appendChild(textNode25);
		
		
	<%}%>
		
		
		
				
		var iteration = 1;
		var row = tbl.insertRow(1);
		mlastRow=0;
	}
	//alert(val+"----"+inst);
	document.getElementById('containerDetailsTblLength').value=iteration;
	if(mlastRow>=0){
		var cell11 		= 	row.insertCell(0);
		var el111 		= 	document.createElement('input');
		el111.type 		= 	'checkbox';
		el111.name 		= 	'labcheckID' + iteration;
		el111.id 		= 	'labcheckID' + iteration;
		el111.onclick	=function(){
		 remarksEnable(iteration);	} 
				
		
		var el111p 		= 	document.createElement('input');
		el111p.type 		= 	'hidden';
		el111p.name 		= 	'itemIdh' + iteration;
		el111p.id 			= 	'itemIdh' + iteration;
		el111p.size			=	13;
		el111p.readOnly		=	true;
		cell11.appendChild(el111);
		cell11.appendChild(el111p);
		

		
		
		var cell111 		= 	row.insertCell(1);
		var el1111 		= 	document.createElement('input');
		el1111.type 	= 	'hidden';
		el1111.name 	= 	'itemNameh' + iteration;
		el1111.id 		= 	'itemNameh' + iteration;
		el1111.readOnly	=	true;
		cell111.appendChild(el1111);
		
		var el1111h     = 	document.createElement('input');
		el1111h.type 	= 	'text';
		el1111h.name 	= 	'itemName' + iteration;
		el1111h.id 		= 	'itemName' + iteration;
		//el1111h.value   =val; 
		el1111h.readOnly		=	true;
		cell111.appendChild(el1111h);
		
		
		var cell9 		= 	row.insertCell(2);					
		var el91 		= 	document.createElement('textarea');
			el91.type 		= 	'text';
			el91.name 		= 	'remarks' + iteration;
			el91.id 		= 	'remarks' + iteration;
			el91.className	=	"input_field validate[required]";
			el91.value		='Material Cleaned and Working Condition';
			el91.disabled = true;
		cell9.appendChild(el91);
		var cell10		=row.insertCell(3);		
		var el1112h     = 	document.createElement('input');
		el1112h.type 	= 	'text';
		el1112h.name 	= 	'quantity' + iteration;
		el1112h.id 		= 	'quantity' + iteration;
		el1112h.className	=	"input_field validate[required]";
		el1112h.disabled = true;
		cell10.appendChild(el1112h);

		<%	if(request.getAttribute("hkHodbean")!=null && !request.getAttribute("hkHodbean").equals("")){%>
		//alert("1");
		var cell10		=row.insertCell(4);		
			var el10     = 	document.createElement('textarea');
			el10.type 	= 	'text';
			el10.name 	= 	'maintRemarks' + iteration;
			el10.id 		='maintRemarks' + iteration;
			el10.disabled = true;
			cell10.appendChild(el10);
			
			
		<%}%>
		
		
	<%	if(request.getAttribute("hkHodbean")!=null && !request.getAttribute("hkHodbean").equals("")){%>
	//alert("1");
	var cell11		=row.insertCell(5);		
		var el11     = 	document.createElement('input');
		el11.type 	= 	'text';
		el11.name 	= 	'maintQuantity' + iteration;
		el11.id 		='maintQuantity' + iteration;
		el11.disabled = true;
		cell11.appendChild(el11);
		
		
	<%}%>
	
		
		
			
		
		
		
		}
}

$(document).ready(function () {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	if(request.getAttribute("status") != null) {
					String status1 	=	(String) request.getAttribute("status");   	%>
					$('<div></div>').appendTo('body').html('<div><h5><%=status1%></h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							Ok: function () {
								$(this).dialog("close");
							//	window.opener.oTable3.fnDraw();
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							//window.opener.oTable3.fnDraw();
							window.close();
						}
					});
		<%		}%>	

	<% if(request.getAttribute("status1") != null) {
			String status 	=	(String) request.getAttribute("status1"); 
			System.out.println("****************Status*********"+status);
			%>
			//alert("Status"+status);
			jQuery.blockUI( { 
	            theme:     true, 
	            title:    'Housekeeping CheckList Item ', 
	            message:  '<%=status%>', 
	            timeout:   2000 
	        });
<%		}	%>	
		//gridRefreshOpd();
		
//	});
	
		
				loadValues();

			});



</script>
<div id="content">            
       
         <form id="saveForm" name="saveForm" action="housekeepingWorkListAction.do" method="post">
        	<table width="100%">	
        		<tr>
        			<td>
		        	<div style="width:100%;  overflow:scroll; border:1px solid;">
						<table id="containerDetailsTbl" border="0" width="112%">
							<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength" />
						</table>
					</div>					
				</td>
			</tr>
			<tr>
				<td align="right" colspan="2">
				<%	if(request.getAttribute("hkHodbean")!=null && !request.getAttribute("hkHodbean").equals("")){%>
				<input type="submit" id="update" name="update" value="Update" onclick="set('updateHODAuthorizationCheckList')"  />
				<%}else{%>
					<input type="submit" id="save" name="save" value="Save" onclick="set('saveHouseKeepingCheckList')" />
				
				<%}%>
				</td>
			</tr>
			<tr>			
		</table>
<% if(request.getAttribute("hkHodbean")!=null && !request.getAttribute("hkHodbean").equals("")){%>
<%}else{%>		
	<table>
		<tr>
			<td>Do You want add any item Not aviable in checkList	</td>
			<td></td>
		</tr>
			<tr>
				<td>
				<input type="button" id="addItem" name="addItem" value="Add Item" onclick="addRowOfContainers()" />
				</td>
			</tr>
		</table>
<%}%>		
				
			<input type="hidden" id="bedName" name="bedName"/>
			<input type="hidden" id="bedId" name="bedId"/>
			<input type="hidden" id="dispatch" name="dispatch"/> 
			<input type="hidden" id="maintainceProcessId" name="maintainceProcessId"/>            
									
		</form>
        </div>		
	</body>
</html>