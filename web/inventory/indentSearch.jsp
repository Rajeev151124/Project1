<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.IndentVO" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>

<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	Date d = new Date();
	String currDate=sdf.format(d);
	tp.saveToken(request);
%>

	<head>
		<script>
			
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			});
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
				$('#fromDate').val('<%=currDate%>');
				$('#toDate').val('<%=currDate%>');
				<%	if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("") && request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){%>
						SearchIndent(); 
				<%	}
					ArrayList<IndentVO> searchIndentList	=	new ArrayList<IndentVO>();
					if(request.getAttribute("searchIndentList")!=null){
						searchIndentList	=	(ArrayList)request.getAttribute("searchIndentList");%>
						document.getElementById('searchIndent').style.display="table";
						$('#fromDate').val('<%=request.getAttribute("fromDate")%>');
						$('#toDate').val('<%=request.getAttribute("toDate")%>');
						var myTable=$('#searchIndent').dataTable();			  
						$('.dataTables_filter input').unbind('keyup change').bind('keyup change', function(e){
							if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Search Indent', 
									message:  'Special symbols are not allowed', 
									timeout:   2000 
								});
								$(this).val("");
								return false;
							}else {
								myTable.fnFilter($(this).val());
							}
						});
				<%	}%>
			});	
			
			function SearchIndent(){
				$("#searchIndent").dataTable( {
								"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									"copy",
									"csv",
									"xls",
									{
										"sExtends": "pdf",
										"sPdfOrientation": "landscape",
										"sPdfMessage": "Search Indent"
									},
									"print"
								]
							},
							"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "no_of_Reservation" },
												{ "sName": "material_desc" },
												{ "sName": "location_desc" },
												{ "sName": "req_Qty" },
												{ "sName": "qty_withdrawn" },
												{ "sName": "receiving_storeloc" },
												{ "sName": "bal_qty" },
												{ "sName": "indented_date"},
												{ "sName": "indented_by"}
											 ]
							});
			}
			
		/*	$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#storeDesc" ).autocomplete({
					minLength: 2,
					source: "ajaxAction.do?dispatch=getStoresCodesList",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						$( "#storeDesc" ).val( ui.item.name);
						$( "#store" ).val( ui.item.code);
						document.getElementById("storeDesc").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("storeDesc").value='';
							document.getElementById("store").value='';
							return false;
						}else{
							document.getElementById("storeDesc").readOnly=true;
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
					.append( "<a>" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetStoreValue(){
				document.getElementById('store').value="";
				document.getElementById('storeDesc').value="";
				document.getElementById('storeDesc').readOnly=false;
			}
			$(function(){
				var myTable=$('#searchIndent').dataTable();			  
				$('.dataTables_filter input').unbind('keyup change').bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Search Indent', 
							message:  'Special symbols are not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			});*/
			
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Search Indent</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchIndentAction.do" method="post">		
					<table>
						<tr>
							<td>From Date<span class="mandatory">*</span></td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
							<td>To Date<span class="mandatory">*</span></td>
							<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
							<td>Receiving Store</td>
							<!-- <td><input type="text" id="storeDesc" name="storeDesc" class="input_field_medium"/><input type="button" id="storeClear" name="storeClear" value="Clear" onclick="resetStoreValue()"/>
								<input type="hidden" id="store" name="store" class="input_field_medium"/>
							</td>-->
							<td>
								<select name="store" id="store" class=" input_field_ldropdown" >
									<option value="">Select</option>
								<% 	try{
										Hashtable ht= util.getStoreFromSAP();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>
								<%  	} 
									}catch(Exception ex){ex.printStackTrace();} %>
								</select>
							</td>
							<td class="tblFooters" align="right" colspan="2">
									<input type="submit" id="search" name="search" value="Search" onclick="set('searchIndent')" />
									<input type="reset" id="reset" name="reset" value="Reset" />
									<input type="hidden" id="dispatch" name="dispatch" />
							</td>
						</tr>
					</table>
										
					<div id="demo_jui">
						<table id="searchIndent" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No</th>
									<th>Reservation Nos</th>
									<th>Material Desc</th>
									<!--th>Issuing Plant</th-->
									<th>Issuing Store</th>
									<th>Requirement Quantity</th>
									<th>Quantity Withdrawn</th>
									<!--th>Receiving Plant</th-->
									<th>Receiving Store</th>
									<th>Balance Qty</th>
									<th>Indented Date</th>
									<th>Indented By</th>
								</tr>
							</thead>
							<tbody>
		          		<% if(searchIndentList!=null && searchIndentList.size()>0){ 
							int i=0;
							for(IndentVO ed : searchIndentList) {%>
								<tr>
								<%	if(ed!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ed.getNoOfReservation()!=null && !ed.getNoOfReservation().equals("")){%>
										<td><%=ed.getNoOfReservation()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ed.getMaterialName()!=null && !ed.getMaterialName().equals("")){%>
										<td><%=ed.getMaterialName()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ed.getIssuingStoreLocDesc()!=null && !ed.getIssuingStoreLocDesc().equals("")){%>
										<td><%=ed.getIssuingStoreLocDesc()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ed.getRequirementQty()!=null && !ed.getRequirementQty().equals("")){%>
										<td><%=ed.getRequirementQty()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ed.getQtyWithdrawn()!=null && !ed.getQtyWithdrawn().equals("")){%>
										<td><%=ed.getQtyWithdrawn()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ed.getRecvngStoreLocDesc()!=null && !ed.getRecvngStoreLocDesc().equals("")){%>
										<td><%=ed.getRecvngStoreLocDesc()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ed.getNetQuantity()!=null && !ed.getNetQuantity().equals("")){%>
										<td><%=ed.getNetQuantity()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ed.getIndentDate()!=null && !ed.getIndentDate().equals("")){%>
										<td><%=sdf.format(ed.getIndentDate())%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(ed.getIndentedBy()!=null && !ed.getIndentedBy().equals("")){%>
										<td><%=ed.getIndentedBy()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									i++;%>									
								</tr>
						<% 	 }
							} %>
						</tbody>
					</table>
				  </div>
			   </form>
			</div>
		</div>
	</body>

				        
			
			