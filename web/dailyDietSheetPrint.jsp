<%@ page import="com.cgsl.neura.bean.DieticianWorklistTbl" %>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<% 
Utility util = Utility.getInstance();
 String floorId = "";
 String nStation = "";
 
 if(request.getParameter("floorId") != null){
			floorId	=	request.getParameter("floorId");
		}
		
		if(request.getParameter("nStation") != null){
			nStation	=	request.getParameter("nStation");
		}
				
				String floorDesc = "";
				SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
				
		ArrayList list = new ArrayList();

%>
<head>
<title>Daily Diet Sheet Print</title>
  <script type="text/javaScript" src="js/ajax.js"></script>
        <script type="text/javascript" src="js/validations.js"></script>    
		<script src="autocompleteManager/cgslJquery.js"></script> 		
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>		
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script language ="JavaScript" SRC="js/timepicker.js"></script>
        <script type="text/javascript" src="js/jquery.blockUI.js"></script>
<script type="text/javascript">

$(document).ready(function () {
				
				<%
				list=util.displayDailyDietSheetPrint(floorId,nStation);
				 
				 if(list!=null && list.size()>0){ %>
					document.getElementById('dailyDietTable').style.display="table";
			<%	 }
				%>
				
		
			});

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
}
.noBorderInTr td{
	 border: 0;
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
<body>

<table id="dailyDietTable" style="display:none" width="100%" class="diettable noBorderBottom display">
   
   <!-- <tr>
        <td colspan="11" style="font-weight: bold;text-align: center;" > Daily Diet Sheet </td>
       
    </tr>-->
    <tr  class="noBorderInTr" style="border: 0 !important;">
       <td colspan="13" style="text-align:left">
		
		<img width="75px" src="images/CH_LogoJPG.jpg">
		
		</td>
        <td colspan="2" style="font-weight: bold;text-align: left;" id="location">Location : <%=floorDesc%> </td>
    </tr>
    <tr  class="noBorderInTr" style="border: 0 !important;">
       <td colspan="13" style="text-align:left; ">
		<div style="width:110px !important;">
		<p><span style="font-size: 10px; display:inline-block; text-align:center;"><b>BMC 195, Teghoria, <br>Biswa Bangla Sarani,<br> Kolkata, West Bengal - 700157, India.</b></span></p>
		<p style="font-size: 8px; display:block; text-align:center;"><span >CIN=U85110WB1999PTC089714</span></p>
		<p style="font-size: 8px; display:block; text-align:center;"><span>Phone:033-40-500-500</span></p>
		<p style="font-size: 8px; display:block; text-align:center;"><span>Fax:033-40-500-600</span></p>
		</div>
		</td>
        <td colspan="2" style="font-weight: bold;text-align: left;" >Date : <%= sdf.format(new Date()) %> </td>
    </tr>

    <tr>
	     <th class="srNo">SNo.</th>
        <th>Bed No.</th>
        <th>Patient Name</th>
         <th>Patient ID</th>
		 <th>Encounter ID</th>
         <th>Admitting Doctor</th>
        <th>Dietician note</th>
		<th>Others Handover</th>
		
		<th>Diet Plan</th>
		<th>Dinner</th>
        <th>Breakfast</th>
        <th>Mid Morning</th>
        <th>Lunch</th>
        <th>Evening & Snacks</th>
        
		
    </tr>
	
	<!-- dynamic logic  -->
	
	
	
	 <% 
	 
								 if(list!=null && list.size()>0){
								int size	=	list.size();
								int j=0;
								for(int i = 0; i < size ; i++){ 
								j++;
								Object[] obj	=	(Object[])list.get(i); 
								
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
									<%	} %>								
									
									
									<%if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	} %>
									<%if(obj.length>1 && obj[1]!=null){%>
											<td><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	} %>
									<%if(obj.length>2 && obj[2]!=null){%>
											<td><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	} %>
									<%if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									<%if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									
									<%if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									
									
									<%if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									
									
									
									<%if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									
									<%if(obj.length>12 && obj[12]!=null){%>
											<td><%=obj[12].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									
									
									<%if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									
									
									
									<%if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									
									
									
									<%if(obj.length>10 && obj[10]!=null){%>
											<td><%=obj[10].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									
									
									
									<%if(obj.length>11 && obj[11]!=null){%>
											<td><%=obj[11].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	} %>
									
									</tr>
							<% 	 }list.clear(); %>
							<script>
							window.print();
							</script>
						<%	} %>



	
	
	
	
	<tr style="border: 0 !important;">
        <td colspan="3" style="font-weight: bold;text-align: center;padding:15px 0 0 0px" >Signature of Dietitian </td>
        <td style="border: 0 !important;"></td>
        <td style="border: 0 !important;"></td>
        <td style="border: 0 !important;"></td>
        <td style="border: 0 !important;"></td>
        <td style="border: 0 !important;"></td>
        <td colspan="3" style="font-weight: bold;text-align: center;padding:15px 0 0 0px" >Signature of Allocated Staff(Canteen) </td>
    </tr>
					
</table>


</body>
</html>