<%@ page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.DieticianWorklistTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>;
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
<% Utility util = Utility.getInstance();
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
String desc1			=	"";
ArrayList listOfIds1 = null;
Integer fId = null;
String floorDesc = "";
Integer nId = null;
ArrayList list	=	new ArrayList();

if(request.getAttribute("dailydietsheet")!=null){
		list	=	(ArrayList)request.getAttribute("dailydietsheet");
	}

%>
	<head>
		 <script type="text/javaScript" src="js/ajax.js"></script>
		 <script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript">
			
		
			$(document).ready(function () {
				<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   
                    System.out.println(status);					%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Daily Diet Sheet', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			   <%	}%>
				//alert('<%=request.getAttribute("nursingStationId")%>');
				document.getElementById("florId").value ='<%=request.getAttribute("nursingStationId")%>'
				document.getElementById("nursingStationIdText").value ='<%=request.getAttribute("nursingStationId")%>'
				//alert('<%=request.getAttribute("floorId")%>');
				<%	
				if(request.getAttribute("dailydietsheet")!=null){
					list	=	(ArrayList)request.getAttribute("dailydietsheet");
						
						
						if(list!=null && list.size()>0){%>
						document.getElementById('dailyDietTable').style.display="table";
						document.getElementById('print').style.display="inline-block";
					$("select[name='floorId'] option[value='<%=request.getAttribute("floorId")%>']").attr("selected", true);		
					getNursingName('<%=request.getAttribute("floorId")%>','nursingStationId');
						<%	}
						}%>
						
				
			});
							
							function Print(){
							   var divToPrint=document.getElementById("dailyDietTable");
							 //  newWin= window.open("");
							//   newWin.document.write(divToPrint.outerHTML);
							//   newWin.print();
							 //  newWin.close();
							 
							 var wind1111=""; 
					wind1111 = window.open("dailyDietSheetPrint.jsp?floorId="+document.getElementById("florId").value+"&nStation="+document.getElementById("nurStation").value,"Report4","width=1140,toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind1111.window.focus();
							 
							}
							
							function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
							
		</script>
		
		
		
			 <script >
      var myApp = new function () {
        this.printTable = function () {
            var tab = document.getElementById('dailyDietTable');

            var style = "<style>";
            style = style + "body{margin:0 auto; width:98%; padding-top:10px;}.letterHead { width: 100%;height: 96.5%; position: relative;}";
            style = style + ".diettable{ width: 100%;}  .diettable, .diettable th, .diettable td { border: 1px solid black; border-collapse: collapse; text-align: center;}.dropsTab{ width: auto!important;margin-bottom: 20px;}.dropsTab, .dropsTab th, .dropsTab td { border: 0px solid black;  border-collapse: collapse;  text-align: left !important;}.noBorderBottom{border-bottom: 0;border-right: 0;}.noBorderInTr td{ border: 0;}.srNo, .srNoTd{min-width:5px !important;width:20px!important;max-width:35px !important;}";

            style = style + ".clearBoth{clear: both;}.printByleft{float: left;}.printByRight{float: right;} p{margin:0;}";


            style = style + "</style>";
    
            var win = window.open('dailyDietSheet', 'dailyDietSheet', 'height=900,width=1024');
            win.document.write(style);  
            win.document.write(tab.outerHTML);
            
            win.document.close();
            win.print();
        }
    }
        
    </script>
	<script>
    // Set custom error message when the validation fails
    function setCustomMessage(selectElement) {
        selectElement.setCustomValidity("Please select Floor.");
    }

    // Clear custom error message when user interacts with the select element
    function clearCustomMessage(selectElement) {
        selectElement.setCustomValidity("");
    }
</script>

		
		
		<style>

.diettable{
    width: 100%;
}

    .diettable, .diettable th, .diettable td {
  border: 1px solid black;
  border-collapse: collapse;
  text-align: center;
}
.dropsTab{
    width: auto!important;
    margin-bottom: 20px;
}
.dropsTab, .dropsTab th, .dropsTab td {
  border: 0px solid black;
  border-collapse: collapse;
  text-align: left !important;
}
.noBorderBottom{
    border-bottom: 0;
	 border-right: 0;
}
.noBorderInTr td{
	 border: 0;
}

.noBorderIn td{
	 border: none;
}
.srNo, .srNoTd{
min-width:5px !important;
width:20px!important;
max-width:35px !important;
}
@media print {
			thead {
				display: table-header-group;
			}
		}
		
</style>
	</head>
	<body >
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Daily Diet Sheet</h3>
				</div>
				<form id="searchForm" name="searchForm" action="dailyDietSheetAction.do" method="post">
					<table width="100%">
						<tbody>
							<TR>
								<td align=right>Floor <span
										class="mandatory">*</span> </td>
								<td>  
									<select id="floorId" name="floorId"  class="input_field_mdropdown" onchange="getNursingName(this.value,'nursingStationId')" required oninvalid="setCustomMessage(this)" oninput="clearCustomMessage(this)">
									<option value="">Select</option>
						<% 			try {	    
										Hashtable ht		= 	util.getFloorWithOutAtidhiList();
										 listOfIds1 =	(ArrayList) ht.get("Ids");
										Integer id			=	0; 
										String desc = "";
										int floorId			=	0;
										for(int i=0;i<listOfIds1.size();i++) {
											id 				= 	Integer.parseInt(listOfIds1.get(i).toString());
											desc 			= 	ht.get(id).toString();
											if(floorId	==	id) {

												%>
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
							</TR>
							<TR>
								<td align=right>Nursing Station</td>
								<td>  
									<select id="nursingStationId" name="nursingStationId"  class="input_field_mdropdown">
										<option value="">Select</option>
							
									</select>&nbsp;
									<input type="submit" id="search" name="search" value="Search" onclick="set('displayDailyDietSheet');">
									<input type="button" id="print" name="print" value="Print" onclick="myApp.printTable();" style="display:none">
								</td>
							</TR>
						</tbody>
					</table>
					<fieldset class="step">
						<legend>Daily Diet Sheet</legend>
					</fieldset>
					<div id="">
					<!-- Record table start here  -->
<table id="dailyDietTable" style="display:none" width="100%" class="diettable">
   
    <tr class="noBorderInTr" style="border: 0 !important;">
        <td colspan="11" style="font-weight: bold;text-align: center;" > Daily Diet Sheet </td>
       
    </tr>
    <tr  class="noBorderInTr" style="border: 0 !important;">
        <td colspan="11"  style="text-align:left">
		
		<img width="100%" src="images/Print_logos/logoAndAddress.png" style="margin-left:10px; margin-bottom10px;">
		
		</td>
        <td colspan="4" style="font-weight: bold;text-align: left; position: relative; right: 21px;" >
		<table>
			<tr>
			<td id="location">Location : <%=floorDesc%> </td>
			</tr>
			<tr>
			<td>Date : <%= sdf.format(new Date()) %></td>
			</tr>
		</table>
		
		</td>
    </tr>
    <!--<tr  class="noBorderInTr" style="border: 0 !important;">
         <td colspan="13" style="text-align:left; ">
		<div style="width:201px !important; padding-bottom:25px; padding-left:10px;">

		<p style="font-size: 10px; display:inline-block; text-align:center;"><b><%=util.getStreetAddress()%></b></p>
		<p style="font-size: 10px; display:inline-block; text-align:center;"><b><%=util.getMainAddress()%></b></p>
		<p style="font-size: 10px; display:inline-block; text-align:center;"><%=util.getPhoneNo()%></p>
		
		</div>
		</td> 
        
        <td colspan="2" style="font-weight: bold;text-align: left;position: absolute; right: 26px " > </td>
    </tr>-->

   <tr>
	     <th class="srNo">SNo.</th>
        <th>Bed No.</th>
        <th>Patient Name</th>
         <th>Patient ID</th>
		 <th>Encounter ID</th>
         <th>Admitting Doctor</th>
        <th>Dietitian</th>
		<th>Others Handover</th>
		
		<th>Diet Plan</th>
		 <th>Dinner</th>
        <th>Breakfast</th>
        <th>Mid Morning</th>
        <th>Lunch</th>
        <th>Evening & Snacks</th>
       
		
    </tr>
	
	<% if(list!=null && list.size()>0){%>
						<% int j=0;
								for (int i = 0; i < list.size(); i++){
								j++;%>
								<%	Object[] obj = (Object[])list.get(i);
									if(obj.length>13 && obj[13]!=null){
									floorDesc = obj[13].toString();
								} %>
								
								<script>
								
								$("td[id='location']").html('Location: '+'<%=floorDesc%>');
								
								</script>
									
									<tr>
									<%	if(obj!=null){%>
											<td  class="srNoTd"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
                               <%	}if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
								
									<%	}if(obj.length>4&& obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
									<%	}else{%>
									       
											<td></td>
									
									<%	}if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
											
											
									
									<%	}if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
											
											
											
											
											
											
									<%	}if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
									<%	}else{%>
									
											<td></td>
											
											<%	}if(obj.length>12 && obj[12]!=null){%>
											<td><%=obj[12].toString()%></td>
									<%	}else{%>
											
											<td></td>
											
									<%	}if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
								
											<td></td>
									<%	}if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
									<%	}else{%>
											<td></td>
											<%	}if(obj.length>10 && obj[10]!=null){%>
											<td><%=obj[10].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>11 && obj[11]!=null){%>
											<td><%=obj[11].toString()%></td>
									<%	}else{%>
											
											<td></td>
									
									<%	}%>											
							</tr>
						<%		}list.clear();%>
								 
							
						<%}%>	
						</tbody>


	
	
	
	
	<tr style="border: 0 !important;">
        <td colspan="3" style="font-weight: bold;text-align: center;padding:15px 0 0 0px" >Signature of Dietitian </td>
		<td style="border-bottom-style: hidden;border-right-style: hidden;"></td>
		<td style="border-bottom-style: hidden;border-right-style: hidden;"></td>
		<td style="border-bottom-style: hidden;border-right-style: hidden;"></td>
		<td style="border-bottom-style: hidden;border-right-style: hidden;"></td>
		<td style="border-bottom-style: hidden"></td>
        <td colspan="3" style="font-weight: bold;text-align: center;padding:15px 0 0 0px" >Signature of Allocated Staff(Canteen) </td>
        <td style="border-bottom-style: hidden;border-right-style: hidden;"></td>
		<td style="border-bottom-style: hidden;border-right-style: hidden;"></td>
		<td style="border-bottom-style: hidden;border-right-style: hidden;"></td>
	</tr>
					
</table>
<!-- Record table end here  -->
					</div>
					
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="florId" id="florId" />
					<input type="hidden" name="nursingStationIdText" id="nursingStationIdText" />
					
				</form>
			</div>
		</div>
	</body>