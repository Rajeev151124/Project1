<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.AmbulanceConditionTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.AmbulanceConditionTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Ambulance ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
		   
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
            tp.saveToken(request);
            Utility util = Utility.getInstance();
		%>
			function set(target) {
				document.saveForm.dispatch.value=target;
				
			}
			
			
			function openPrintPage(){
		
					window.open('MedicalWareAmbulancePrint.jsp?ambulanceId='+document.getElementById('ambulanceId').value,'Clinical Record','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450');
		
	}
			
			
			function HistiryYES() {
				//alert("Gopi"+document.getElementById("OKL1").checked);
				if(document.getElementById("OKL1").checked){
					document.getElementById("field1").value="Ok";	
				}if(document.getElementById("Not_OkL1").checked){
					document.getElementById("field1").value="No";
				}
				if(document.getElementById("OKL2").checked){
					document.getElementById("field2").value="Ok";	
				}if(document.getElementById("Not_OkL2").checked){
					document.getElementById("field2").value="No";
				}
				if(document.getElementById("OKL4").checked){
					document.getElementById("field4").value="Ok";	
				}if(document.getElementById("Not_OkL4").checked){
					document.getElementById("field4").value="No";
				}
				if(document.getElementById("OKL5").checked){
					document.getElementById("field5").value="Ok";	
				}if(document.getElementById("Not_OkL5").checked){
					document.getElementById("field5").value="No";
				}
				if(document.getElementById("OKL6").checked){
					document.getElementById("field6").value="Ok";	
				}if(document.getElementById("Not_OkL6").checked){
					document.getElementById("field6").value="No";
				}
				if(document.getElementById("OKL7").checked){
					document.getElementById("field7").value="Ok";	
				}if(document.getElementById("Not_OkL7").checked){
					document.getElementById("field7").value="No";
				}
				if(document.getElementById("OKL8").checked){
					document.getElementById("field8").value="Ok";	
				}if(document.getElementById("Not_OkL8").checked){
					document.getElementById("field8").value="No";
				}
				if(document.getElementById("OKL9").checked){
					document.getElementById("field9").value="Ok";	
				}if(document.getElementById("Not_OkL9").checked){
					document.getElementById("field9").value="No";
				}
				if(document.getElementById("OKL10").checked){
					document.getElementById("field10").value="Ok";	
				}if(document.getElementById("Not_OkL10").checked){
					document.getElementById("field10").value="No";
				}
				if(document.getElementById("OKL11").checked){
					document.getElementById("field11").value="Ok";	
				}if(document.getElementById("Not_OkL11").checked){
					document.getElementById("field11").value="No";
				}
				if(document.getElementById("OKL12").checked){
					document.getElementById("field12").value="Ok";	
				}if(document.getElementById("Not_OkL12").checked){
					document.getElementById("field12").value="No";
				}
				if(document.getElementById("OKL13").checked){
					document.getElementById("field13").value="Ok";	
				}if(document.getElementById("Not_OkL13").checked){
					document.getElementById("field13").value="No";
				}
				if(document.getElementById("OKL14").checked){
					document.getElementById("field14").value="Ok";	
				}if(document.getElementById("Not_OkL14").checked){
					document.getElementById("field14").value="No";
				}
				if(document.getElementById("OKL15").checked){
					document.getElementById("field15").value="Ok";	
				}if(document.getElementById("Not_OkL15").checked){
					document.getElementById("field15").value="No";
				}
				if(document.getElementById("OKL16").checked){
					document.getElementById("field16").value="Ok";	
				}if(document.getElementById("Not_OkL16").checked){
					document.getElementById("field16").value="No";
				}
				if(document.getElementById("OKL17").checked){
					document.getElementById("field17").value="Ok";	
				}if(document.getElementById("Not_OkL17").checked){
					document.getElementById("field17").value="No";
				}
				if(document.getElementById("OKL18").checked){
					document.getElementById("field18").value="Ok";	
				}if(document.getElementById("Not_OkL18").checked){
					document.getElementById("field18").value="No";
				}
				if(document.getElementById("OKL19").checked){
					document.getElementById("field19").value="Ok";	
				}if(document.getElementById("Not_OkL19").checked){
					document.getElementById("field19").value="No";
				}
				if(document.getElementById("OKL20").checked){
					document.getElementById("field20").value="Ok";	
				}if(document.getElementById("Not_OkL20").checked){
					document.getElementById("field20").value="No";
				}
				if(document.getElementById("OKL21").checked){
					document.getElementById("field21").value="Ok";	
				}if(document.getElementById("Not_OkL21").checked){
					document.getElementById("field21").value="No";
				}
				if(document.getElementById("OKL22").checked){
					document.getElementById("field22").value="Ok";	
				}if(document.getElementById("Not_OkL22").checked){
					document.getElementById("field22").value="No";
				}
				if(document.getElementById("OKL23").checked){
					document.getElementById("field23").value="Ok";	
				}if(document.getElementById("Not_OkL23").checked){
					document.getElementById("field23").value="No";
				}
				if(document.getElementById("OKL24").checked){
					document.getElementById("field24").value="Ok";	
				}if(document.getElementById("Not_OkL24").checked){
					document.getElementById("field24").value="No";
				}
				if(document.getElementById("OKL25").checked){
					document.getElementById("field25").value="Ok";	
				}if(document.getElementById("Not_OkL25").checked){
					document.getElementById("field25").value="No";
				}
				if(document.getElementById("OKLR19").checked){
					document.getElementById("field26").value="Ok";	
				}if(document.getElementById("Not_OkLR19").checked){
					document.getElementById("field26").value="No";
				}
				
			}
			function resetValues(){
				location.reload();
			}
				function loadValues() {
			<%	if(request.getAttribute("floorCodeFormBean") != null) {
					form =(AmbulanceConditionTbl)request.getAttribute("floorCodeFormBean");%> 
					
				document.getElementById("ambulanceId").value='<%=form.getAmbulanceId()%>';
				<%		}if(form.getMwaDate()!=null)	{%>
						document.getElementById('mwaDate').value='<%=sdf.format(form.getMwaDate())%>'; 
				<%}%>
				
				<%if(form!=null && form.getOxyCyl()!=null){%>
					document.getElementById("okLT1").value='<%=form.getOxyCyl()%>';
				<%}%>
				<%if(form!=null && form.getActFlagOne()!=null && form.getActFlagOne().equals("Ok")){%>
				document.getElementById("OKL1").checked = true;
				document.getElementById("field1").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagOne()!=null && form.getActFlagOne().equals("No")){%>
				document.getElementById("Not_OkL1").checked = true;
				document.getElementById("field1").value="No";
				<%}%>
				
				<% }%>
				<%if(form!=null && form.getAmbuBa()!=null){%>
					document.getElementById("okLT2").value='<%=form.getAmbuBa()%>';
				<%}%>
				<%if(form!=null && form.getActFlagTwo()!=null && form.getActFlagTwo().equals("Ok")){%>
				document.getElementById("OKL2").checked = true;
				document.getElementById("field2").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagTwo()!=null && form.getActFlagTwo().equals("No")){%>
				document.getElementById("Not_OkL2").checked = true;
				document.getElementById("field2").value="No";
				<%}%>
				<% }%>
				<%if(form!=null && form.getSucApp()!=null){%>
					document.getElementById("okLT4").value='<%=form.getSucApp()%>';
				<%}%>
				<%if(form!=null && form.getActFlagThre()!=null && form.getActFlagThre().equals("Ok")){%>
				document.getElementById("OKL4").checked = true;
				document.getElementById("field4").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagThre()!=null && form.getActFlagThre().equals("No")){%>
				document.getElementById("Not_OkL4").checked = true;
				document.getElementById("field4").value="No";
				<%}%>
				<% }%>
				<%if(form!=null && form.getDreMat()!=null){%>
					document.getElementById("okLT5").value='<%=form.getDreMat()%>';
				<%}%>
				<%if(form!=null && form.getActFlagFour()!=null && form.getActFlagFour().equals("Ok")){%>
				document.getElementById("OKL5").checked = true;
				document.getElementById("field5").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagFour()!=null && form.getActFlagFour().equals("No")){%>
				document.getElementById("Not_OkL5").checked = true;
				document.getElementById("field5").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getWatBla()!=null){%>
					document.getElementById("okLT6").value='<%=form.getWatBla()%>';
				<%}%>
				<%if(form!=null && form.getActFlagFive()!=null && form.getActFlagFive().equals("Ok")){%>
				document.getElementById("OKL6").checked = true;
				document.getElementById("field6").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagFive()!=null && form.getActFlagFive().equals("No")){%>
				document.getElementById("Not_OkL6").checked = true;
				document.getElementById("field6").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getStrTwo()!=null){%>
					document.getElementById("okLT7").value='<%=form.getStrTwo()%>';
				<%}%>
				<%if(form!=null && form.getActFlagSix()!=null && form.getActFlagSix().equals("Ok")){%>
				document.getElementById("OKL7").checked = true;
				document.getElementById("field7").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagSix()!=null && form.getActFlagSix().equals("No")){%>
				document.getElementById("Not_OkL7").checked = true;
				document.getElementById("field7").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getCraBan()!=null){%>
					document.getElementById("okLT8").value='<%=form.getCraBan()%>';
				<%}%>
				<%if(form!=null && form.getActFlagSev()!=null && form.getActFlagSev().equals("Ok")){%>
				document.getElementById("OKL8").checked = true;
				document.getElementById("field8").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagSev()!=null && form.getActFlagSev().equals("No")){%>
				document.getElementById("Not_OkL8").checked = true;
				document.getElementById("field8").value="No";
				<% }%>
				<%}%>
				<%if(form!=null && form.getSpiBoa()!=null){%>
					document.getElementById("okLT9").value='<%=form.getSpiBoa()%>';
				<%}%>
				
				<%if(form!=null && form.getActFlagEigh()!=null && form.getActFlagEigh().equals("Ok")){%>
				document.getElementById("OKL9").checked = true;
				document.getElementById("field9").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagEigh()!=null && form.getActFlagEigh().equals("No")){%>
				document.getElementById("Not_OkL9").checked = true;
				document.getElementById("field9").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getTorchL()!=null){%>
					document.getElementById("okLT10").value='<%=form.getTorchL()%>';
				<%}%>
				<%if(form!=null && form.getActFlagNine()!=null && form.getActFlagNine().equals("Ok")){%>
				document.getElementById("OKL10").checked = true;
				document.getElementById("field10").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagNine()!=null && form.getActFlagNine().equals("No")){%>
				document.getElementById("Not_OkL10").checked = true;
				document.getElementById("field10").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getDrinkW()!=null){%>
					document.getElementById("okLT11").value='<%=form.getDrinkW()%>';
				<%}%>
				<%if(form!=null && form.getActFlagTen()!=null && form.getActFlagTen().equals("Ok")){%>
				document.getElementById("OKL11").checked = true;
				document.getElementById("field11").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagTen()!=null && form.getActFlagTen().equals("No")){%>
				document.getElementById("Not_OkL11").checked = true;
				document.getElementById("field11").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getBlaPil()!=null){%>
					document.getElementById("okLT12").value='<%=form.getBlaPil()%>';
				<%}%>
				<%if(form!=null && form.getActFlagElev()!=null && form.getActFlagElev().equals("Ok")){%>
				document.getElementById("OKL12").checked = true;
				document.getElementById("field12").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagElev()!=null && form.getActFlagElev().equals("No")){%>
				document.getElementById("Not_OkL12").checked = true;
				document.getElementById("field12").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getRemarks()!=null){%>
					document.getElementById("okLTR19").value='<%=form.getRemarks()%>';
				<%}%>
				<%if(form!=null && form.getMwaFlagN()!=null && form.getMwaFlagN().equals("Ok")){%>
				document.getElementById("OKLR19").checked = true;
				document.getElementById("field26").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagN()!=null && form.getMwaFlagN().equals("No")){%>
				document.getElementById("Not_OkLR19").checked = true;
				document.getElementById("field26").value="No";
				<% }%>
				<% }%>
				
				<%if(form!=null && form.getmOffier()!=null){%>
					document.getElementById("nOfficer").value='<%=form.getmOffier()%>';
				<%}%>		
				<%if(form!=null && form.getMedicalOfficer()!=null){%>
						document.getElementById("mOfficer").value='<%=form.getMedicalOfficer()%>';
				<%}%>	
				
				<%if(form!=null && form.getSteBas()!=null){%>
				document.getElementById("okLT13").value='<%=form.getSteBas()%>';
				<%}
				if(form!=null && form.getMwaFlagA()!=null && form.getMwaFlagA().equals("Ok")){%>
				document.getElementById("OKL13").checked = true;
				document.getElementById("field13").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagA()!=null && form.getMwaFlagA().equals("No")){%>
				document.getElementById("Not_OkL13").checked = true;
				document.getElementById("field13").value="No";
				<% } }%>
				
				<%if(form!=null && form.getFirstA()!=null){%>
				document.getElementById("okLT14").value='<%=form.getFirstA()%>';
				<%}
				if(form!=null && form.getMwaFlagB()!=null && form.getMwaFlagB().equals("Ok")){%>
				document.getElementById("OKL14").checked = true;
				document.getElementById("field14").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagB()!=null && form.getMwaFlagB().equals("No")){%>
				document.getElementById("Not_OkL14").checked = true;
				document.getElementById("field14").value="No";
				<% } }%>
				
				<%if(form!=null && form.getBpAppa()!=null){%>
				document.getElementById("okLT15").value='<%=form.getBpAppa()%>';
				<%}
				if(form!=null && form.getMwaFlagC()!=null && form.getMwaFlagC().equals("Ok")){%>
				document.getElementById("OKL15").checked = true;
				document.getElementById("field15").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagC()!=null && form.getMwaFlagC().equals("No")){%>
				document.getElementById("Not_OkL15").checked = true;
				document.getElementById("field15").value="No";
				<% } }%>
				
				<%if(form!=null && form.getInjHyd()!=null){%>
				document.getElementById("okLT16").value='<%=form.getInjHyd()%>';
				<%}
				if(form!=null && form.getMwaFlagD()!=null && form.getMwaFlagD().equals("Ok")){%>
				document.getElementById("OKL16").checked = true;
				document.getElementById("field16").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagD()!=null && form.getMwaFlagD().equals("No")){%>
				document.getElementById("Not_OkL16").checked = true;
				document.getElementById("field16").value="No";
				<% } }%>
				
				<%if(form!=null && form.getInjAvi()!=null){%>
				document.getElementById("okLT17").value='<%=form.getInjAvi()%>';
				<%}
				if(form!=null && form.getMwaFlagE()!=null && form.getMwaFlagE().equals("Ok")){%>
				document.getElementById("OKL17").checked = true;
				document.getElementById("field17").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagE()!=null && form.getMwaFlagE().equals("No")){%>
				document.getElementById("Not_OkL17").checked = true;
				document.getElementById("field17").value="No";
				<% } }%>
				
				<%if(form!=null && form.getInjAdr()!=null){%>
				document.getElementById("okLT18").value='<%=form.getInjAdr()%>';
				<%}
				if(form!=null && form.getMwaFlagF()!=null && form.getMwaFlagF().equals("Ok")){%>
				document.getElementById("OKL18").checked = true;
				document.getElementById("field18").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagF()!=null && form.getMwaFlagF().equals("No")){%>
				document.getElementById("Not_OkL18").checked = true;
				document.getElementById("field18").value="No";
				<% } }%>
				
				<%if(form!=null && form.getInjAtr()!=null){%>
				document.getElementById("okLT19").value='<%=form.getInjAtr()%>';
				<%}
				if(form!=null && form.getMwaFlagG()!=null && form.getMwaFlagG().equals("Ok")){%>
				document.getElementById("OKL19").checked = true;
				document.getElementById("field19").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagG()!=null && form.getMwaFlagG().equals("No")){%>
				document.getElementById("Not_OkL19").checked = true;
				document.getElementById("field19").value="No";
				<% } }%>
				
				<%if(form!=null && form.getInjDex()!=null){%>
				document.getElementById("okLT20").value='<%=form.getInjDex()%>';
				<%}
				if(form!=null && form.getMwaFlagH()!=null && form.getMwaFlagH().equals("Ok")){%>
				document.getElementById("OKL20").checked = true;
				document.getElementById("field20").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagH()!=null && form.getMwaFlagH().equals("No")){%>
				document.getElementById("Not_OkL20").checked = true;
				document.getElementById("field20").value="No";
				<% } }%>
				
				<%if(form!=null && form.getInjEme()!=null){%>
				document.getElementById("okLT21").value='<%=form.getInjEme()%>';
				<%}
				if(form!=null && form.getMwaFlagI()!=null && form.getMwaFlagI().equals("Ok")){%>
				document.getElementById("OKL21").checked = true;
				document.getElementById("field21").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagI()!=null && form.getMwaFlagI().equals("No")){%>
				document.getElementById("Not_OkL21").checked = true;
				document.getElementById("field21").value="No";
				<% } }%>
				
				<%if(form!=null && form.getInjDia()!=null){%>
				document.getElementById("okLT22").value='<%=form.getInjDia()%>';
				<%}
				if(form!=null && form.getMwaFlagJ()!=null && form.getMwaFlagJ().equals("Ok")){%>
				document.getElementById("OKL22").checked = true;
				document.getElementById("field22").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagJ()!=null && form.getMwaFlagJ().equals("No")){%>
				document.getElementById("Not_OkL22").checked = true;
				document.getElementById("field22").value="No";
				<% } }%>
				
				<%if(form!=null && form.getInjFor()!=null){%>
				document.getElementById("okLT23").value='<%=form.getInjFor()%>';
				<%}
				if(form!=null && form.getMwaFlagK()!=null && form.getMwaFlagK().equals("Ok")){%>
				document.getElementById("OKL23").checked = true;
				document.getElementById("field23").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagK()!=null && form.getMwaFlagK().equals("No")){%>
				document.getElementById("Not_OkL23").checked = true;
				document.getElementById("field23").value="No";
				<% } }%>
				
				<%if(form!=null && form.getIvFlui()!=null){%>
				document.getElementById("okLT24").value='<%=form.getIvFlui()%>';
				<%}
				if(form!=null && form.getMwaFlagL()!=null && form.getMwaFlagL().equals("Ok")){%>
				document.getElementById("OKL24").checked = true;
				document.getElementById("field24").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagL()!=null && form.getMwaFlagL().equals("No")){%>
				document.getElementById("Not_OkL24").checked = true;
				document.getElementById("field24").value="No";
				<% } }%>
				
				<%if(form!=null && form.getIvCann()!=null){%>
				document.getElementById("okLT25").value='<%=form.getIvCann()%>';
				<%}
				if(form!=null && form.getMwaFlagM()!=null && form.getMwaFlagM().equals("Ok")){%>
				document.getElementById("OKL25").checked = true;
				document.getElementById("field25").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getMwaFlagM()!=null && form.getMwaFlagM().equals("No")){%>
				document.getElementById("Not_OkL25").checked = true;
				document.getElementById("field25").value="No";
				<% } }%>
				
				<%if(form!=null && form.getRemarks()!=null){%>
				document.getElementById("okLT26").value='<%=form.getRemarks()%>';
				<%}
				if(form!=null && form.getMwaFlagN()!=null && form.getMwaFlagN().equals("Ok")){%>
				document.getElementById("OKL26").checked = true;
				<%}else{%>
				<%if(form!=null && form.getMwaFlagN()!=null && form.getMwaFlagN().equals("No")){%>
				document.getElementById("Not_OkL26").checked = true;
				<% } }%>
		}	 
			
			
			

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Ambulance', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			function emptyCheck(){
				if (!document.getElementById("OKL1").checked && !document.getElementById("Not_OkL1").checked &&
					!document.getElementById("OKL2").checked && !document.getElementById("Not_OkL2").checked &&
					!document.getElementById("OKL4").checked && !document.getElementById("Not_OkL4").checked &&
					!document.getElementById("OKL5").checked && !document.getElementById("Not_OkL5").checked &&
					!document.getElementById("OKL6").checked && !document.getElementById("Not_OkL6").checked &&
					!document.getElementById("OKL7").checked && !document.getElementById("Not_OkL7").checked &&
					!document.getElementById("OKL8").checked && !document.getElementById("Not_OkL8").checked &&
					!document.getElementById("OKL9").checked && !document.getElementById("Not_OkL9").checked &&
					!document.getElementById("OKL10").checked && !document.getElementById("Not_OkL10").checked &&
					!document.getElementById("OKL11").checked && !document.getElementById("Not_OkL11").checked &&
					!document.getElementById("OKL12").checked && !document.getElementById("Not_OkL12").checked &&
					!document.getElementById("OKL13").checked && !document.getElementById("Not_OkL13").checked &&
					!document.getElementById("OKL14").checked && !document.getElementById("Not_OkL14").checked &&
					!document.getElementById("OKL15").checked && !document.getElementById("Not_OkL15").checked &&
					!document.getElementById("OKL16").checked && !document.getElementById("Not_OkL16").checked &&
					!document.getElementById("OKL17").checked && !document.getElementById("Not_OkL17").checked &&
					!document.getElementById("OKL18").checked && !document.getElementById("Not_OkL18").checked &&
					!document.getElementById("OKLR19").checked && !document.getElementById("Not_OkLR19").checked &&
					!document.getElementById("OKL20").checked && !document.getElementById("Not_OkL20").checked &&
					!document.getElementById("OKL21").checked && !document.getElementById("Not_OkL21").checked &&
					!document.getElementById("OKL22").checked && !document.getElementById("Not_OkL22").checked &&
					!document.getElementById("OKL23").checked && !document.getElementById("Not_OkL23").checked &&
					!document.getElementById("OKL22").checked && !document.getElementById("Not_OkL22").checked &&
					!document.getElementById("OKL24").checked && !document.getElementById("Not_OkL24").checked &&
					!document.getElementById("OKL25").checked && !document.getElementById("Not_OkL25").checked &&
					!document.getElementById("okLT1").value &&
!document.getElementById("okLT2").value &&
!document.getElementById("okLT4").value &&
!document.getElementById("okLT5").value &&
!document.getElementById("okLT6").value &&
!document.getElementById("okLT7").value &&
!document.getElementById("okLT8").value &&
!document.getElementById("okLT9").value &&
!document.getElementById("okLT10").value &&
!document.getElementById("okLT11").value &&
!document.getElementById("okLT12").value &&
!document.getElementById("okLT13").value &&
!document.getElementById("okLT14").value &&
!document.getElementById("okLT15").value &&
!document.getElementById("okLT16").value &&
!document.getElementById("okLT17").value &&
!document.getElementById("okLT18").value &&
!document.getElementById("okLT19").value &&
!document.getElementById("okLT20").value &&
!document.getElementById("okLT21").value &&
!document.getElementById("okLT22").value &&
!document.getElementById("okLT23").value &&
!document.getElementById("okLT24").value &&
!document.getElementById("okLT25").value &&
!document.getElementById("nOfficer").value &&
!document.getElementById("mOfficer").value 
)
					{
					event.preventDefault();
					alert('Please select at least one CheckBox/TextBox.');
				}}
		</script>
		<script> document.getElementById('saveForm').addEventListener('submit', emptyCheck);</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3><h3>Medical Ware in Ambulance</h3></h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveMwiaAction.do" method="post">
								<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display: none;">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<img  align="left" src="images/pdf/MRPL-Header.jpg" style="margin:5px  5px 0; width:100%;"></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<!-- header logo and banner end here -->
				<br>
				<!-- <table  width="100%" border="0" cellspacing="0" cellpadding="0" >
					<tr><td align="center"><h3>Covid Screening Checklist <input type="text" class="dateTime" id="currentDateTime"></h3></td></tr>
					<tr><td><h3><span style="float: right;padding-right: 50px;" id="currentDateTime"></span></h3></td></tr>
				</table> -->
				<br>
			 	<table>

					<table width="100%" border="0" cellspacing="0" cellpadding="0" style="" class="midTable">
						<tr><td>Date</td><td>:</td>
							<td>
								<input type="text" id="mwaDate" name="mwaDate" class="textBox" style="width: 200px !important;" placeholder="Date" />
					</td>
					
				</tr>
						<tr><td>Oxygen cylinder, Flow meter, humidifier, face mask</td><td>:</td>
							<td>
							<section class="custom">
								<input type="radio" name="OKL1" id="OKL1" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL1">Ok</label>
								<input type="radio" name="OKL1" id="Not_OkL1" value="Not Ok" onclick="HistiryYES()" ><label class=" col" for="Not_OkL1">Not Ok</label>
							</section>
						</td>
						<td>
							<textarea name="okLT1" id="okLT1" cols="30" rows="3"></textarea>
						</td>
					</tr>
						<tr><td>AMBU Bag</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL2" id="OKL2" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL2">Ok</label>
									<input type="radio" name="OKL2" id="Not_OkL2" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL2">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT2" id="okLT2" cols="30" rows="3"></textarea>
							</td>
					</tr>
						<tr><td>Suction Apparatus</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL4" id="OKL4" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL4">Ok</label>
									<input type="radio" name="OKL4" id="Not_OkL4" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL4">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT4" id="okLT4" cols="30" rows="3"></textarea>
							</td>
					</tr>

				</tr>
				<tr><td>Dressing Materials</td><td>:</td>
					<td>
						<section class="custom">
							<input type="radio" name="OKL5" id="OKL5" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL5">Ok</label>
							<input type="radio" name="OKL5" id="Not_OkL5" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL5">Not Ok</label>
						</section>
					</td>
					<td>
						<textarea name="okLT5" id="okLT5" cols="30" rows="3"></textarea>
					</td>
			</tr>
						<tr>
							<td>Water gel Blanket</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL6" id="OKL6" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL6">Ok</label>
									<input type="radio" name="OKL6" id="Not_OkL6" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL6">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT6" id="okLT6" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Stretcher(2) </td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL7" id="OKL7" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL7">Ok</label>
									<input type="radio" name="OKL7" id="Not_OkL7" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL7">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT7" id="okLT7" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Crape Bandage / Splint</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL8" id="OKL8" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL8">Ok</label>
									<input type="radio" name="OKL8" id="Not_OkL8" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL8">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT8" id="okLT8" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Spine Board / Cervical Collar</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL9" id="OKL9" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL9">Ok</label>
									<input type="radio" name="OKL9" id="Not_OkL9" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL9">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT9" id="okLT9" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Torch</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL10" id="OKL10" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL10">Ok</label>
									<input type="radio" name="OKL10" id="Not_OkL10" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL10">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT10" id="okLT10" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Drinking water 5 liters</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL11" id="OKL11" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL11">Ok</label>
									<input type="radio" name="OKL11" id="Not_OkL11" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL11">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT11" id="okLT11" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Blanket, Sheets, Pillow, Towel</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL12" id="OKL12" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL12">Ok</label>
									<input type="radio" name="OKL12" id="Not_OkL12" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL12">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT12" id="okLT12" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Steel basin, Urinals, Bed pan</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL13" id="OKL13" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL13">Ok</label>
									<input type="radio" name="OKL13" id="Not_OkL13" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL13">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT13" id="okLT13" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>First Aid Box</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL14" id="OKL14" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL14">Ok</label>
									<input type="radio" name="OKL14" id="Not_OkL14" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL14">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT14" id="okLT14" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>BP Apparatus & Stethoscope</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL15" id="OKL15" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL15">Ok</label>
									<input type="radio" name="OKL15" id="Not_OkL15" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL15">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT15" id="okLT15" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr><td colspan="4"><h3>Emergency drug kit</h3></td></tr>
						<tr>
							<td>Inj. Hydrocortisone</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL16" id="OKL16" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL16">Ok</label>
									<input type="radio" name="OKL16" id="Not_OkL16" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL16">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT16" id="okLT16" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Inj. Avil</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL17" id="OKL17" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL17">Ok</label>
									<input type="radio" name="OKL17" id="Not_OkL17" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL17">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT17" id="okLT17" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Inj. Adrinalline</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL18" id="OKL18" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL18">Ok</label>
									<input type="radio" name="OKL18" id="Not_OkL18" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL18">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT18" id="okLT18" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Inj. Atropine</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL19" id="OKL19" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL19">Ok</label>
									<input type="radio" name="OKL19" id="Not_OkL19" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL19">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT19" id="okLT19" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Inj. Dexamethasone</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL20" id="OKL20" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL20">Ok</label>
									<input type="radio" name="OKL20" id="Not_OkL20" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL20">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT20" id="okLT20" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Inj. Emeset</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL21" id="OKL21" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL21">Ok</label>
									<input type="radio" name="OKL21" id="Not_OkL21" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL21">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT21" id="okLT21" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Inj. Diazepam</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL22" id="OKL22" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL22">Ok</label>
									<input type="radio" name="OKL22" id="Not_OkL22" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL22">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT22" id="okLT22" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>Inj. Fortwin</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL23" id="OKL23" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL23">Ok</label>
									<input type="radio" name="OKL23" id="Not_OkL23" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL23">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT23" id="okLT23" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>IV Fluids DNS, NS. RL 25% Dextrose, 5D</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL24" id="OKL24" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL24">Ok</label>
									<input type="radio" name="OKL24" id="Not_OkL24" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL24">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT24" id="okLT24" cols="30" rows="3"></textarea>
							</td>
						</tr>
						<tr>
							<td>IV Cannula, Scalp Vein set</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL25" id="OKL25" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL25">Ok</label>
									<input type="radio" name="OKL25" id="Not_OkL25" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL25">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT25" id="okLT25" cols="30" rows="3"></textarea>
							</td>
						</tr>

                        <tr>
							<td> Remarks</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKLR19" id="OKLR19" value="Ok" onclick="HistiryYES()"><label class="col" for="OkLR19">Ok</label>
									<input type="radio" name="OKLR19" id="Not_OkLR19" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkLR19">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLTR19" id="okLTR19" cols="30" rows="3"></textarea>
							</td>
						</tr>
                        <tr>
							<td>Nursing Officer</td><td>:</td>
							<td><input type="text" id="nOfficer" name="nOfficer" class="textBox" style="width: 200px !important;" /></td>
						</tr>
						<tr>
							<td style="text-align: left;">Medical  Officer<td>:</td><td> <input type="text" id="mOfficer" name="mOfficer" class="textBox" style="width: 200px !important;" /></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<input name="update" type="submit" value="Update" id="update" onclick="set('saveMedicalWareInAmbulance');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="resetValues();"/>
										<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()" />
										
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveMedicalWareInAmbulance');emptyCheck();"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="resetValues();"/>
									
									
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								
								<input type="hidden" name="field1" id="field1"/>
								<input type="hidden" name="field2" id="field2"/>
								<input type="hidden" name="field4" id="field4"/>
								<input type="hidden" name="field5" id="field5"/>
								<input type="hidden" name="field6" id="field6"/>
								<input type="hidden" name="field7" id="field7"/>
								<input type="hidden" name="field8" id="field8"/>
								<input type="hidden" name="field9" id="field9"/>
								<input type="hidden" name="field10" id="field10"/>
								<input type="hidden" name="field11" id="field11"/>
								<input type="hidden" name="field12" id="field12"/>
								<input type="hidden" name="field13" id="field13"/>
								<input type="hidden" name="field14" id="field14"/>
								<input type="hidden" name="field15" id="field15"/>
								<input type="hidden" name="field16" id="field16"/>
								<input type="hidden" name="field17" id="field17"/>
								<input type="hidden" name="field18" id="field18"/>
								<input type="hidden" name="field19" id="field19"/>
								<input type="hidden" name="field20" id="field20"/>
								<input type="hidden" name="field21" id="field21"/>
								<input type="hidden" name="field22" id="field22"/>
								<input type="hidden" name="field23" id="field23"/>
								<input type="hidden" name="field24" id="field24"/>
								<input type="hidden" name="field25" id="field25"/>
								<input type="hidden" name="field26" id="field26"/>
								<input type="hidden" name="field27" id="field27"/>
								<input type="hidden" id="genDate"  name="genDate" value=""/>
					            <input type="hidden" id="genTime"  name="genTime" value=""/>
					            <input type="hidden" id="genBy"  name="genBy" value=""/>
								<input type="hidden" name="ambulanceId" id="ambulanceId"/> 
								<input type="hidden" name="noteType" id="noteType" value="Mwia"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    			
			    	</table>
				</form>
				
				 <script>
	
// datetime set start here
	var today = new Date();
var date = today.getDate()+'/'+(today.getMonth()+1)+'/'+today.getFullYear();
var time = today.getHours() + ":" + today.getMinutes() + ":" + today.getSeconds();
//var dateTime = date+' '+time;
var dateTime = date;
  document.getElementById("mwaDate").value = dateTime;
  // datetime set end here
  $( function() {
    $( ".mwaDate" ).datepicker({
      changeMonth: true,
      changeYear: true,
	  minDate: 0,
	  dateFormat: 'dd/mm/yy'
    });
    });

		</script>
			</div>
		</div>
	</body>
</html>