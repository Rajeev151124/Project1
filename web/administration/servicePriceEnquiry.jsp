<%@page import="com.cgsl.neura.bean.MsServicePackRateTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MsServicePackRateTbl" scope="page" />
 <% Utility util				 =  Utility.getInstance(); 
   UserProfilesTbl user	 =	(UserProfilesTbl)session.getAttribute("LoginDetails");
   SimpleDateFormat sdf	 =	new SimpleDateFormat("dd/MM/yyyy");
 %>
 
 <head>
 <script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
 <link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
 <style>
	A:link {color:black;}
	A:visited {color:black;}
	A:active {color:black;}
	A:hover {color: red;}
</style>
</head>
	<script type="text/javascript" src="js/validations.js"></script>
<script>
 
	function servicePriceFun(){
			str = 'Registration Discount Report';
			$("#pdf").click(function()
			{
				generatePDF(true,str+' ','From :   To : ','#serviceTbl','0010');
			});
			var table = $("#serviceTbl").dataTable({
					"oTableTools" : {
						"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
							"sExtends" : "xls",						
							"bShowAll" : false
						} ]
					},
					"sDom": 'W T<"clear">lfrtip',															
					"bJQueryUI": true,
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "SNo" },	
									{ "sName": "service_id" },
									{ "sName": "service_name" },																							
									{ "sName": "speciality" },	
									{ "sName": "room" },
									{ "sName": "price" }
								 ] 
												
			});
	}
			
			
	$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchServicesForClinicalRecord",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#serviceId" ).val( ui.item.matId);					
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';						
						return false;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true;
					}
				}
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.matName +"=>"+item.matGrpName+"</a>" )
				.appendTo( ul );
				
			};	
	});	
		
		function set(target) {			
				if(document.getElementById("serviceName").value != "") {
					$('#billHead').removeClass("validate[required]");
					$('#superSpeciality').removeClass("validate[required]");
					$('#rateId').removeClass("validate[required]");
				}
				document.enquiryForm.dispatch.value	=	target;					
		}
		
		 $(document).ready(function() {	
		 $("#enquiryForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%if(request.getAttribute("serviceNames") !=null && !request.getAttribute("serviceNames").equals("")){	%>
					servicePriceFun();
					document.getElementById('serviceTbl').style.display = "table" ;
				<%}if(request.getAttribute("roomId") !=null && !request.getAttribute("roomId").equals("")){	
					  	Integer roomId = 	(Integer)request.getAttribute("roomId"); %>
						document.getElementById('roomId').value = '<%=roomId%>' ;
				<%}if(request.getAttribute("serviceName") !=null && !request.getAttribute("serviceName").equals("")){	
					  	String serviceName = 	(String)request.getAttribute("serviceName"); %>
						document.getElementById('serviceName').value = '<%=serviceName%>' ;
				<%}if(request.getAttribute("superSpeciality") !=null && !request.getAttribute("superSpeciality").equals("")){	
					  	Integer superSpeciality = 	(Integer)request.getAttribute("superSpeciality"); %>
						document.getElementById('superSpeciality').value = '<%=superSpeciality%>' ;
				<%}if(request.getAttribute("speciality") !=null && !request.getAttribute("speciality").equals("")){	
					  	Integer speciality = 	(Integer)request.getAttribute("speciality"); %>
						document.getElementById('speciality').value = '<%=speciality%>' ;
				<%}if(request.getAttribute("billHead") !=null && !request.getAttribute("billHead").equals("")){	
					  	Integer billHead = 	(Integer)request.getAttribute("billHead"); %>
						document.getElementById('billHead').value = '<%=billHead%>' ;
				<%}if(request.getAttribute("billHead") !=null && !request.getAttribute("billHead").equals("")){	
					  	Integer billHead = 	(Integer)request.getAttribute("billHead"); %>
						document.getElementById('billHead').value = '<%=billHead%>' ;
				<%}if(request.getAttribute("rateId") !=null && !request.getAttribute("rateId").equals("")){	
					  	String rateId = 	(String)request.getAttribute("rateId"); %>
						document.getElementById('rateId').value = '<%=rateId%>' ;
				<%}if(request.getAttribute("serviceId") !=null && !request.getAttribute("serviceId").equals("")){
					  	String serviceId = 	(String)request.getAttribute("serviceId"); %>
						document.getElementById('serviceId').value = '<%=serviceId%>' ;
				<%}if(request.getAttribute("payerId") !=null && !request.getAttribute("payerId").equals("")){	
					  	String payerId = 	(String)request.getAttribute("payerId"); %>
						document.getElementById('payerId').value = '<%=payerId%>' ;
				<%}%>
				Corporate();
		   });			
		 
		 
		 function Corporate() {
				var rate = document.getElementById("rateId").value ;
				if(rate != '0110000006') {
					document.getElementById("payerId").disabled=false;
				}else {
					document.getElementById("payerId").disabled=true;
				}
		}
		
		
		 
</script>
<body>	
<div id="content">            
<div id="wrapper">
<div style="" id="titletxt">
	<h3>Service Price Enquiry</h3>
</div>
	<form name="enquiryForm" id="enquiryForm"  method="post" action="servicePriceEnquiryAction.do">	
		<table> 
				<tr width="100%"> 
				<td width="65%" align="right">Payer Category<span class="mandatory">*</td>
				<td align="center">
					<select id="rateId" name="rateId" class="input_field_mdropdown validate[required]" onchange="Corporate();">
						<option value="">Select</option>
				<% 				try {
										Hashtable ht		= 	util.getRateList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										String id			=	"";
										String desc			=	"";
										String rateId		= 	"";											
										if(form.getMsCustomerSpTbl() != null) {
											rateId		=	form.getMsCustomerSpTbl().getCustomerSpCode(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(rateId == "0110000006" && rateId != "" ) {  %>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%							} else {  %>
													<option value="<%=id%>" > <%=desc%></option>
					<%							}
											} 
										}
									} catch (Exception e) {
										e.printStackTrace();
									}	%>
					</select>
				</td>
		 </tr>		
		 <tr>
		 <td align="right">Corporate / Payer </td>
		  <td>
		  	<select id="payerId" name="payerId" class="input_field_mdropdown" disabled>
						<option value="">Select</option>
		  <% 			try {
					Hashtable ht			=	 util.getCustomerListforAllTypesExceptGipsaPayer("");
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					String id				=	""; 
					String desc				=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 					= 	listOfIds.get(i).toString();
						desc 				= 	ht.get(id).toString();	%>
						<option value="<%=id%>"><%=desc%></option>
		<%	
	 				}
				} catch (Exception ex) {
					ex.printStackTrace();
				}	%>
				</select>
		  </td>
		  
		 </tr>
		 <tr>
		 <td align="right" id="bill">Bill Heads <span class="mandatory">*</td>
			<td>
				<select id="billHead" name="billHead" class="input_field_mdropdown validate[required]" >
					<option value="">Select</option>
	<%              try {
						Hashtable ht		=	util.getAllBillHeads();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						Long id			=	0l; 
						String desc			=	""; 
					if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			= 	Long.parseLong(listOfIds.get(i).toString());
								desc 		= ht.get(id).toString(); %>
								<option value="<%=id%>"><%=desc%></option>
	<%					  	}
						}
					} catch(Exception ex) {
						ex.printStackTrace();
					}  %>
				</select>	
			</td>
			</tr>
		 <tr>
		 <td align="right" id="speciality">Super Speciality<span class="mandatory">*</td>
		 <td>
		 <select id="superSpeciality" name="superSpeciality" class="input_field_mdropdown validate[required]" >
			<option value="">Select</option>
<% 				try {
				Hashtable ht		=	util.getMasterServiceMaterialGroupList();
				ArrayList listOfIds =	(ArrayList)ht.get("Ids");
				Integer id			=	0; 
				String desc			=	"";
				long mgId			=	0;
				if(listOfIds != null) {
					for(int i=0;i<listOfIds.size();i++) {
						id 			= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 		= 	ht.get(id).toString(); %>
						<option value="<%=id%>"><%=desc%></option>
<%					  	}
				}
			} catch(Exception ex) {
				ex.printStackTrace();
			}  %>
		</select>
		</td>
		 </tr>
		 <tr>
		 <td align="right">Speciality</td>
		 <td>
		 <select class="input_field_mdropdown " id="speciality" name="speciality">
				<option value="">Select</option>
<% 				try {
					Hashtable ht		=	util.getDepartmentList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					Integer id			=	0; 
					String desc			=	"";
					int deptId			=	0;
					if(listOfIds != null) {
						for(int i=0;i<listOfIds.size();i++) {
							id 			= 	Integer.parseInt(listOfIds.get(i).toString());
							desc 		= 	ht.get(id).toString();	%>
								<option value="<%=id%>"><%=desc%></option>
<%					  	}
					}
				} catch(Exception ex) {
					ex.printStackTrace();
				}  %>
			</select></td>
		 </tr>
		 
			<tr>
			<td align="right">Room Category</td>			
			<td>
				<select id="roomId" name="roomId" class="input_field_mdropdown" >
					<option value="">Select</option>
	<% 	try {
					Hashtable ht		=	util.getRateTypeList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					Integer id			=	0;
					String desc			=	"";	
					for(int i=0;i<listOfIds.size();i++) {
						id 				= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 			= 	ht.get(id).toString();		%>
					<option value="<%=id%>"><%=desc%></option>
			<% 		} 
				} catch (Exception e) {
					e.printStackTrace();
				} 	%>
				</select>	
			</td>
			</tr>
			<tr>
			<td align="right">Service Name</td>
			<td><input type="text" id="serviceName" name="serviceName" ></td>
			<td><input type= "submit" id="search" value="search" name="Search" onclick="set('searchServices')"></td>
			</tr>
			
		</table>	

								   <table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none">
										 <thead>
										 	<tr class="hder">
												<th style="width:2" >S.No</th>
												<th style="width:5" >Material Id</th>
												<th style="width:180" >Material Name</th>
												<th width="35%">Speciality</th>
												<th width="15%">Room Category</th>
												<th width="10%">Price</th>
											</tr>
									 </thead>
								<tbody>
          		<%  ArrayList	serList	=	(ArrayList)request.getAttribute("serviceNames");
				if(serList != null )	 {	
          		int size	=	serList.size();			
						for (int i = 0; i <size; i++){
								Object[] edt	=	(Object[])serList.get(i);	%>
								<tr>
								<%	if(edt!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>0 && edt[0]!=null){%>
										<td><%=edt[0].toString()%></td>
								<%	}else{ %>
										<td></td>
								<%	}
									if(edt.length>1 && edt[1]!=null){%>
										<td><%=edt[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>2 && edt[2]!=null){%>
										<td><%=edt[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>3 && edt[3]!=null){	%>
										<td><%=edt[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>4 && edt[4]!=null){%>
										<td><%=edt[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	} 
							}
						}%>
									
					</tr>
				
            </tbody>
	</table>
	<input type="hidden" name="serviceTblLength" id="serviceTblLength" />
	<input type="hidden" id="dispatch" name="dispatch" />
<input type="hidden" id="serviceId" name="serviceId" />	
	</form>
</div>
</div>
</body>