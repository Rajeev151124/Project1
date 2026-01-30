<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterDepartmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<% Utility util = Utility.getInstance(); 
	String ipaddress	=	request.getServerName();//ownIP.getHostAddress();	
	int port			=	request.getLocalPort();%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterDepartmentTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function viewHistory(){
              //  var value=document.getElementById('departmentCode').value;
				var value=document.getElementById('deptId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Department Code&id='+value+'&tbl=master_department_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			function createThumbNailForPhoto1(imag1){
				imag1 = 'data:image/png;base64,'+imag1;
				photoCard1.setAttribute("src", imag1);
			}
			 function validateSize(file) {
            var fileExtension = [ 'jpg'];
            var sizeLimit = 100;
            
            if ($.inArray($(file).val().split('.').pop().toLowerCase(), fileExtension) == -1) {
                alert("Only JPG format is allowed.");
                document.getElementById("file1").value = ""; 
            } else {
                var sizeInKB = file.files[0].size / 1024;
                if (sizeInKB >= sizeLimit) {
                    alert("File size should not exceed more than 100 KB");
                    document.getElementById("file1").value = ""; 
                }
            }
        }
			
			function loadValues(){
		<%		if(request.getAttribute("departmentFormBean")!=null){
					bean =(MasterDepartmentTbl)request.getAttribute("departmentFormBean");%>
					$("#departmentCode").val('<%=bean.getDepartmentCode()%>');
					$("#departmentDesc").val('<%=bean.getDepartmentDesc()%>');
					$("#deptId").val('<%=bean.getDeptId()%>');
					$("#isBedAvaliable").val('<%=bean.getIsBedAvaliable()%>');
					//$("#clinicalDeptY").val('<%=bean.getIsClinicalFlag()%>');
					var request1 = new XMLHttpRequest();
					console.log(document.getElementById("departmentCode").value);
					request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/DepartmentImages/'+document.getElementById("departmentCode").value+'.jpg', true);
					request1.send();
					request1.onload = function() {
					status = request1.status;
					if (request1.status == 200) 
				{  
			            document.getElementById('imagePath1').style.display='block';
						document.getElementById("imagePath1").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/DepartmentImages/'+document.getElementById("departmentCode").value+'.jpg" alt="Photo" height="80" width="80">';
				 } else {
				 
				}
			  }
					
				<%	if(bean.getEmpDetailsTbl()!=null){%>
						$("select[name='hod'] option[value='<%=bean.getEmpDetailsTbl().getEmployeeId()%>']").attr("selected", true);
						
				<%	}else{%>
						$("select[name='hod'] option[value='']").attr("selected", false);
				<%	}%>
				<%	if(bean.getMasterMaterialGroupSpTbl()!=null){%>
						$("select[name='materialGroup'] option[value='<%=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>']").attr("selected", true);
						
				<%	}else{%>
						$("select[name='materialGroup'] option[value='']").attr("selected", true);
				<%	}if(bean.getEmpImage() != null) {
						byte[] patIdCardImage1;
						patIdCardImage1=Base64.encodeBase64(bean.getEmpImage());%>
						document.getElementById('imagePath1').style.display='block';
						createThumbNailForPhoto1('<%=new String(patIdCardImage1)%>')
			<%		}%>
					<%		if(bean.getGeneratedDate()!=null){ %>
						document.getElementById("genDate").value		=	'<%=sdf.format(bean.getGeneratedDate())%>';
	            <%  }else{ %>
			            document.getElementById("genDate").value='';
	            <%  }
					if(bean.getGeneratedTime()!=null){ %>
						document.getElementById("genTime").value		=	'<%=sdft.format(bean.getGeneratedTime())%>'; 
	            <%  }else{ %>
			            document.getElementById("genTime").value='';
	            <%  }
					if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){ %>
						document.getElementById("genBy").value=	'<%=bean.getGeneratedBy()%>';
	            <%  }else{ %>
			            document.getElementById("genBy").value='';
	            <%  }
				}
				if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){%>
						document.getElementById("departmentCode").readOnly	=	false;
		    <%		}
			
				}%>
				
				<%	if(bean.getIsClinicalFlag()!=null && bean.getIsClinicalFlag()==1){%>
						$('#clinicalDeptY').attr("checked", "checked");
					<%	}else{%>
						$('#clinicalDeptN').attr("checked", "checked");
						<%}%>
						
				
				
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'Department', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
				loadValues();
			});
			//by sagar
			//$("input[type=clinicalDeptY]:nth-child(1)").trigger("click")
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Department</h3>    
				</div>
				<form  id="saveForm" name="saveForm" action="department.do" method="post" enctype="multipart/form-data">		
					<table width="100%">
						<tr>
							<td align="right">Department Code <span class="mandatory">*</span></td>
							<td><input type="text" id="departmentCode" name="departmentCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[40]]" maxlength="40" /></td>
						</tr>
						<tr>
							<td align="right">Department Description<span class="mandatory">*</span></td>
							<td><input type="text" id="departmentDesc" name="departmentDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr> 
						<tr>
							<td align="right">HOD<span class="mandatory">*</span></td>
							<td>
								<select id="hod" name="hod" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
						<%	 try{
								Hashtable ht= util.getEmployeeList();
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								Long	hodId=0L;
								if(bean.getEmpDetailsTbl()!=null){
									hodId	=	bean.getEmpDetailsTbl().getEmployeeId();
								}
								int id=0; String desc="";
								if(listOfIds!=null){
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString(); 
										if(hodId==id){%>
											<option selected value="<%=id%>" ><%=desc%> </option>
						<%				}else{%>
											<option value="<%=id%>" > <%=desc%></option>
						<%				}
									} 
								}
							} catch(Exception ex){
								ex.printStackTrace();
							} 	%>  
								</select>
							</td>
						</tr>	
						<tr>
							<td align="right">Parent Department <span class="mandatory">*</span></td>
							<td>
								<select id="materialGroup" name="materialGroup" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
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
							<td align="right">Is clinical <span class="mandatory">*</span></td>
							<td  align="left">
							<input type="radio" id="clinicalDeptY" name="clinicalDeptY" >Yes
							<input type="radio" id="clinicalDeptN" name="clinicalDeptY" checked>No
							</td>
						<tr>
						<tr>
								
										<td align="right">
											Department Image
										</td>  
										<td><input type="file" name="file1" id="file1" onchange="validateSize(this)" value=""/></td>
							</tr>
							<tr>
							<td align="left"></td>  
										<td><div style="display:none;" id="imagePath1" width="104" height="127"	 align="left"><img align="left" id="photoCard1" width="104" height="127"></div></td>
							</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
							<%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){%>
										<input type="button" value="View History" onclick="viewHistory()" />
										<input type="submit" name="update" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input name="reset" type="button" value="Reset" id="reset" onclick="loadValues();"/>
							<%		}
								}else{%>
									<input type="submit" name="save" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input name="reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
							<% 	}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="deptId" id="deptId"/>
								<input type="hidden" name="isBedAvaliable" id="isBedAvaliable"/>
								<input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="genTime" id="genTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>		
				</form>
			</div>
		</div>
	</body>