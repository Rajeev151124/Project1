<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.Map.Entry"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.*"%>
<%
	Utility util = Utility.getInstance();
%>
<head>


<script src="js/aw.js" type="text/javascript"></script>
<script src="js/XYGraph.js" type="text/javascript"></script>
 
 


<script>
function set(target){ 
					
					document.searchForm.dispatch.value=target; 
				}
$(document).ready(function(){
	
	<%  if(request.getAttribute("status") != null) {
		String status 	=	(String) request.getAttribute("status");   	%>
		jQuery.blockUI({ 
			theme:     true, 
			title:    'Store Update', 
			message:  '<%=status%>', 
			timeout:   2000 
				});
<%	} 	%>	
	
	
});



function getStoreDetails(value) {
	//alert("----"+value);
	//document.getElementById("userStore").visble="true";
	/* $.ajax({
		type: "GET",
		url: "ajaxAction.do?dispatch=getStoreDetails&v="+value,
		dataType:"json",
		success: function(data){
			document.getElementById("userStore").value=data;
		}
	}); */
	
	var jqxhr = $.post("ajaxAction.do?dispatch=getStoreDetails&id="+value, {type: "data",success: function (data){} })
										.done(function(responseText) {
											
											var res=responseText.toString();	
											
											if(res=='User not Mapped with any Store'){
											document.getElementById("userStore").innerHTML=res.bold();	
											document.getElementById("userStore").style.color = "red";
											}else{
											document.getElementById("userStore").innerHTML=res.bold();
											document.getElementById("userStore").style.color = "green";
											}
										})
}
 $(function () {
        $("#update").click(function () {
            var user = $("#userId");
			 var store = $("#storeId");
            if (user.val() == "") {               
                alert("Please select a User!");
                return false;
            }else if(user.val() == "Select"){
			alert("Please select a User!");
                return false;	
			}
			 if (store.val() == "") {               
                alert("Please select a Store!");
                return false;
            }else if(store.val() == "Select"){
			alert("Please select a Store!");
                return false;	
			}
            return true;
        });
    });

</script>
</head>
<body id="dt_example">

	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Change User Store</h3>
			</div>
			<form name="searchForm" id="searchForm"
				action="changeUserStoreAction.do" method="post">
				<table width="70%" align="center" border="0" style='padding: 30px'>
					<tr>
						<td width="30%" align="right"><b>User Name :<span	class="mandatory" />*</b></td>
						<td width="30%" align="left"><select id="userId" name="userId" class="input_field_mdropdown validate[required]" onchange="getStoreDetails(this.value,'userStore')">
						
						<option value="">Select</option>
						<% 					try {
							String id				=	""; 
							EmpDetailsTbl empDetailsTbl			=	null;
							String userName= "";
							String user_Id="";
										List<UserProfilesTbl> list		= 	util.getStoreUserList();	
										Collections.sort(list, new Comparator<UserProfilesTbl>(){
											public int compare(UserProfilesTbl o1, UserProfilesTbl o2){
												return o1.getUserName().compareTo(o2.getUserName());
											}
										});
										if(list!=null){
																						
										//Set<Map.Entry<String, EmpDetailsTbl>> entrySet=ht.entrySet();
										for (UserProfilesTbl profileList : list){
										id=String.valueOf(profileList.getUserId());
										empDetailsTbl=(EmpDetailsTbl)profileList.getEmpDetailsTbl();
										
										userName=profileList.getUserName()+"=>"+ empDetailsTbl.getMasterTitleTbl().getTitleDesc()+" "+empDetailsTbl.getFirstName()+" "+ empDetailsTbl.getLastName();     %>
										
										<option value="<%=id%>"> <%=userName%></option>
										
										
										
											
											
							<%			     }									
										
										}
										
										
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
						</select>
						
						
						
						
						
						</td>
						
					</tr>
					<tr>
					<td width="30%" align="right"><b>Current Store :</b></td>
					<td><!--<input type="text" id="userStore" width="30%" align="left"/>-->
					<p id="userStore"/><br/><br/>
					</td>
					</tr>
					<tr>
						<td width="30%" align="right"><b>Store Name:</b><span class="mandatory" />*
						</td>
						<td width="30%" align="left"><select id="storeId" name="storeId" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
						<% 					try {
										Hashtable ht		= 	util.getMasterStoreList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
						</select>
						</td>
					</tr>
					<tr>
						<td></td>
						
						<td align="right"><input  type="submit" name="update" id="update" value="Update" onClick="set('updateUserWiseStore'); return checkValidation()"></td>
						<input type="hidden" id="dispatch" name="dispatch">
					</tr>
					<tr>
					<td align="center" colspan="2" style='padding: 200px'><font color="red">Note: Logging out is required to get Updated Store!</font></td>
					</tr>
				</table>
			</form>
		</div>
	</div>
</body>
