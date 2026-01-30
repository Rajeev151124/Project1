<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.text.DateFormat"%>
<%  Utility util = Utility.getInstance();
    ArrayList list	=	new ArrayList();
    SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	HttpSession	session1					=	request.getSession(false);
    String userName		                    =	session1.getAttribute("LoginUser").toString();
   if(request.getAttribute("employeeAttendanceData")!=null){
	  list	=	(ArrayList)request.getAttribute("employeeAttendanceData"); }%>
    <head>
		<script>
		<%	TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);%>
			$(function() {
				$('#date').datepicker({ 
			        maxDate: new Date,
                    changeMonth: true,
                    changeYear: true,
                    dateFormat: 'dd/mm/yy',
                    onSelect: function(date){
                        var dates = date.split('/');
                        var lastDate = new Date(dates[2], dates[1], 0);
                        var y = lastDate.getFullYear(), 
                        m = lastDate.getMonth(),
                        d = lastDate.getDate();
                        m = ('0'+ (m+1)).slice(-2);
                        $('#date').val(m+'/'+y);
				     }
				});								   
			});
			$(document).ready(function(){
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<% if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Attendance Sheet', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			   <%  } %>
			     loadValues();
				
			});
			function loadValues(){
				<%
				 Date empDate			= null;
				 if(request.getAttribute("date")!=null && !request.getAttribute("date").equals("")){
					 empDate	=	(Date)request.getAttribute("date");%>
					 document.getElementById('date').value='<%=sdf1.format(empDate)%>';
				<%}if(request.getAttribute("export")!=null && request.getAttribute("export").toString().equals("export")){%>
				       EmployeeMonthAttendanceTbl("<%=userName%>");
				       document.getElementById("EmployeeMonthAttendanceTbl").style.display	=	"table";
	            <%} %>
			}
			
			function searchValidation(target){
				var flag =$("#saveForm").validationEngine('validate');
			        if(flag){
				       if(target=="storeExcelData"){	
					       var file = document.getElementById("file").value;
					       if(file==""){
						      alert("Please Attach File");
						      return false;
					        }else{
					          var fileExtend        = file.split(".");
					          if(fileExtend[1]=="xls"){
						         return true;
					            }else{
						          alert("Please Upload Valid File Of XLS Format");
						          return false;
					            }
					        }
				        }
			        }
			}
			function validator(file){
				var ext = file.split(".").pop();
				switch(ext)
				{
					case 'xls':
						break;
					default:
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Attendance Sheet', 
							message:  'This is not an allowed file type.', 
							timeout:   2500 
						});
						$('#file').val('');
				}
			}
			function set(target){
				 document.saveForm.dispatch.value=target;
				 if(target == "downloadSampleExcelTemplate"){
					 document.saveForm.submit();
				 }
			}
			function EmployeeMonthAttendanceTbl(user) {
				var str = 'Employee Month Attendance Report';
				$("#pdf").live(
						'click',
						function() {
							generatePDFForTime(false, str + ' ', 'From : '
									+ document.getElementById('date').value,'#EmployeeMonthAttendanceTbl', user,1);
						});
				$("#EmployeeMonthAttendanceTbl")
						.dataTable(
								{
									"oTableTools" : {
										"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
										"aButtons" : [ {
											"sExtends" : "xls",
											"sTitle" : str.toUpperCase()
													+ "  From Date  "
													+ document.getElementById('date').value,
											"bShowAll" : false
										} ]
									},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"sPaginationType" : "full_numbers",
									"aoColumns" : [ {"sName" : "empid"},
									                {"sName" : "employeename"}, 
									                {"sName" : "presentdays"}, 
									                {"sName" : "workingdays"}
									               ]});
			}
		</script>
	</head>
	<body>
		<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Employee Attendance</h3>    
			</div>
			<form action="timeDataMaintananceAction.do" name="saveForm" id="saveForm" method="post" enctype="multipart/form-data" > 
				<table width="50%" border="0">
				 <tr>
				     <td width="25%">Month<span class="mandatory">*</span></td>
				     <td width="25%"><input type="text" id="date" name="date" placeholder="MM/YYYY" class="input_field_medium validate[required,past[now]] text-input datepicker" /></td>
				  </tr>		
				  <tr>
				     <td width="25%">Import Attendance Sheet(.xls)</td>
				     <td width="25%"> <input type="file"  name="file" id="file"/></td>
				     <td>
						<a href="#" onclick="set('downloadSampleExcelTemplate')">Sample Template</a>
					 </td>
				  </tr>					
				  <tr>
					 <td colspan="100" align="right">
                        <input type="submit" id="save" value="Upload" name="save"  onclick="set('storeExcelData');return searchValidation('storeExcelData');"  />
						<input type="submit" id="export" value="Fetch" name="export"  onclick="set('getExcelData');return searchValidation('getExcelData');"  />
                        <input type="hidden" id="dispatch" name="dispatch" />
		             </td>
				 </tr>								
				</table>
				<div id="demo_jui"> <table id="EmployeeMonthAttendanceTbl" style="display:none" class="display"><thead><tr>
						<th>Emp Id</th><th>Employee Name</th><th>Present Days</th><th>Total Worked Days</th>												
						</tr></thead><tbody>
						<% if(list!=null && list.size()>0){ 
							for (int i = 0; i < list.size(); i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
						<tr>	<%	if(bean.length>0 && bean[0]!=null){ %>
							           <td><%=bean[0].toString()%></td>
								<%	}else{%><td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td align="right"><%=bean[1].toString()%></td>
								<%	}else{%><td></td>
								<%	}if(bean.length>2 && bean[2]!=null){%>
										<td align="right"><%=bean[2]%></td>
								<%	}else{%><td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td align="right"><%=bean[3]%></td>
								<%	}else{%><td></td>
								<%	}%>  </tr> <%	} } %>
					  </tbody></table>
					</div>
			</form>
		  </div>
		</div>
	</body>
</html>
