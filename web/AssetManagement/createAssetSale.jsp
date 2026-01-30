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
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.IndentIssueItemTbl"%>
<%@ page import="com.cgsl.neura.bean.IndentItemTbl"%>
<%@ page import="com.cgsl.neura.bean.AssetAcquisitionTbl"%>
<%@ page import="com.cgsl.neura.bean.AssetSalesTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.AssetSalesTbl" scope="page" />
<% Utility util = Utility.getInstance();
HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<IndentIssueItemTbl> issueItemList = null;
	ArrayList<IndentItemTbl> itemList = null;	
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
 %>

    <head>	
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
		<script>

				$(document).ready(function() {
					// binds form submission and fields to the validation engine
					$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%		if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Asset Sales', 
				            message:  '<%=status%>', 
				            timeout:   2000 
				        });
			<%		}	%>		
					
				});
                        function set(target){
                          //        alert("Welcome...");
                                document.saveForm.dispatch.value=target;
                        }
                function checkCondition(i){
                        document.getElementById("reqdQuant"+i).setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
                        var req= document.getElementById('reqdQuant'+i).value;
                                if(req==0){
                                        jQuery.blockUI( { 
                                                theme:     true, 
                                                title:    'Save Indent', 
                                                message:  'Ordered Quantity should not be zero or empty ', 
                                                timeout:   2000 
                                        });
                                        document.getElementById('reqdQuant'+i).value = "";
                                        return false;
                                }
                }
                        function enable(val){
                                if(val=='Reject'){
                                        document.getElementById('rejectedReasonLbl').style.display = "table-row";
                                        //document.getElementById("accept").checked = false;
                                }else{
                                        document.getElementById('rejectedReasonLbl').style.display = "none";
                                        document.getElementById("reject").checked = false;
                                }
                        }
                        function setReject(target){
                                document.saveForm.dispatch.value=target;                
                                $('#saveForm').trigger('submit');
                        
                        }
                        function setDisApprove(target){
                                $('#disapproveReason').removeClass("validate[optional]");
                                $('#disapproveReason').addClass("validate[required]");
                                document.saveForm.dispatch.value=target;                
                                $('#saveForm').trigger('submit');
                        
                        }
                function getAssetNameList(ccName,companyCodeId) {
                        //alert(companyCodeId);
                fieldName                         =         ccName;
                var dept                        =        companyCodeId;
                xmlHttp                                =        GetXmlHttpObject();
                if (xmlHttp == null) {
                        alert ("Your browser does not support AJAX!");
                        return;
                } else {
                        if( dept!="")
                        {
                                var url        =   "ajaxAction.do?dispatch=getAssetIdAndDesc&companyCodeId="+dept;
                        
                        
                        xmlHttp.onreadystatechange        =        stateChangedDoc;
                        xmlHttp.open("GET",url,true);
                        xmlHttp.send(null);
                        jQuery.blockUI({ css: { border: 'none',
                                                                        padding: '10px',
                                                                        backgroundColor: '#000',
                                                                        '-webkit-border-radius': '10px',
                                                                        '-moz-border-radius': '10px',
                                                                        opacity: .5,
                                                                        color: '#fff'
                                                                } });
                        }
                }
        }
        function stateChangedDoc() {
        var test = $('#test').val();                
                if (xmlHttp.readyState == 4) { 
                        var combo                                        =        document.getElementById(fieldName);
                        combo.options.length                =        0;
                        var results                                        =        xmlHttp.responseXML.getElementsByTagName("tag")[0];
                        if(results.childNodes[0] != null) { 
                                var items                        =        results.childNodes[0].nodeValue.split(",");
                                var count                        =        items.length;
                                var i                                =        0;
                                var j                                =        1;
                                combo.options[0]         =         new Option('','');
                                while(i < count) {                                
                                        var m                         =         new Option(items[i+1],items[i]);
                                        combo.options[j]=        m;
                                        if(test!="" && test == items[i]){
                                                combo.options[j].selected         =         true;
                                        }
                                        i                                 =         i + 2;
                                        j                                 =         j + 1;
                                }
                                jQuery.unblockUI();
                        }else{
                                jQuery.blockUI( { 
                                    theme:     true, 
                                    title:    'Episode', 
                                    message:  'Rostering Not Done For Doctor', 
                                    timeout:   3000 
                                });
                        }
                }
        }
        
        function calculateProfitOrLoss(){
                
                var actualAmt = document.getElementById('amount').value;                
                var sellingPrice = document.getElementById('sellingPrice').value;                
                                
                if(actualAmt < sellingPrice){                        
                        var profit = sellingPrice - actualAmt;
                        document.getElementById('profitAmount').value = profit;
                        document.getElementById('lossAmount').value = 0;
                }else if(actualAmt > sellingPrice){
                        var loss = actualAmt - sellingPrice;
                        document.getElementById('profitAmount').value = 0;
                        document.getElementById('lossAmount').value = loss;
                }else{
                        document.getElementById('profitAmount').value = 0;
                        document.getElementById('lossAmount').value = 0;
                }
                
        }
	window.onload=function(){
		loadValues();
	}
	function loadValues(){
			<%if(request.getAttribute("formBean")!=null){
			form =(AssetSalesTbl)request.getAttribute("formBean"); %>
			document.getElementById('assetSalesId').value	 =	'<%=form.getAssetSalesId()%>';
			
			<%		if(form.getMasterAssetClassTbl().getAssetClassId()!=null){%>
							$("select[name='assetClass'] option[value='<%=form.getMasterAssetClassTbl().getAssetClassId() %>']").attr("selected", true);
				<%		} if(form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId() != null) { %>
							$("select[name='compayCode'] option[value='<%=form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId() %>']").attr("selected", true);
				<%	}if(form.getMasterAssetClassTbl().getAssetClassId()!=null ){%>
				$("select[name='assetClass'] option[value='<%=form.getMasterAssetClassTbl().getAssetClassId()%>']").attr("selected", true);
                <%  }else{%>
					$("select[name='assetClass'] option[value='']").attr("selected", false);
				<%	}%>
               <%	if(form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()!=null){%>
						$("select[name='assetName'] option[value='<%=form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()%>']").attr("selected", true);
						getAssetNameList('assetName','<%=form.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeId()%>');
				<%	}else{%>
						$("select[name='assetName'] option[value='']").attr("selected", false);
				<%	}%>
				<%if(form.getAmount()!=null ){%>
						$("#amount").val('<%=form.getAmount()%>').attr('readonly',true);
                        <%        }%>
				<%if(form.getSellingPrice()!=null ){%>
						$("#sellingPrice").val('<%=form.getSellingPrice()%>').attr('readonly',false);
                        <%        }%>		
							<%if(form.getProfitAmount()!=null ){%>
						$("#profitAmount").val('<%=form.getProfitAmount()%>').attr('readonly',false);
                        <%        }%>
				<%if(form.getLossAmount()!=null ){%>
						$("#lossAmount").val('<%=form.getLossAmount()%>').attr('readonly',false);
                        <%        }if(form.getAssetManagementDesc()!=null ){%>
						$("#test").val('<%=form.getAssetManagementDesc()%>').attr('readonly',false);
                        <%        }%>	
				<%if(form.getCustomerName()!=null ){%>
						$("#customerName").val('<%=form.getCustomerName()%>').attr('readonly',false);
                        <%        }%>
		<%}%>
			}	
				
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Asset Sales</h3> 
				</div>
				<form name="saveForm"  id="saveForm" action="createAssetSaleAction.do" method="post">
					<table width="100%" border="0">
						                        <tr>
                                                        <td width="50%" align="right"> Company Code<span class="mandatory">*</span></td>
                                                        <td>
                                                                <select name="compayCode" id="compayCode"   class="input_field_mdropdown validate[required]" onchange="getAssetNameList('assetName',this.value)" >
                                                                        <option value="">Select</option>
                                                                 <% try {            
                                                                                                Hashtable ht                =         util.getCompayCode();
                                                                                                ArrayList listOfIds =        (ArrayList) ht.get("Ids");
                                                                                                String   id                        =        "";
                                                                                                String desc                        =        "";
                                                                                                for(int i=0;i<listOfIds.size();i++) {
                                                                                                        id                                 =         listOfIds.get(i).toString();
                                                                                                        desc                         =         ht.get(id).toString();%>
                                                                                                        <option value="<%=id%>" > <%=desc%></option>
                                                                <%                                }
                                                                                } catch (Exception e) {
                                                                                        e.printStackTrace();
                                                                                }         %>
                                                                </select>
                                                        </td>                        
                                                </tr>
                                                <tr>
                                                        <td width="50%" align="right"> Asset Class<span class="mandatory">*</span></td>
                                                        <td>
                                                                <select name="assetClass" id="assetClass" class="input_field_mdropdown validate[required]">
                                                                        <option value="">Select</option>
                                                                        <% try {            
                                                                                        Hashtable ht                =         util.getAssetClass();
                                                                                        ArrayList listOfIds =        (ArrayList) ht.get("Ids");
                                                                                        String  id                        =   "";
                                                                                        String desc                        =        "";
                                                                                        for(int i=0;i<listOfIds.size();i++) {
                                                                                                id                                 = listOfIds.get(i).toString();
                                                                                                desc                         =         ht.get(id).toString();%>
                                                                                                <option value="<%=id%>" > <%=desc%></option>
                                                        <%                                }
                                                                                } catch (Exception e) {
                                                                                        e.printStackTrace();
                                                                                }         %>
                                                                </select>
                                                        </td>                        
                                                </tr>
                                                <tr>
                                                        <td width="50%" align="right">Asset Name<span class="mandatory">*</span></td>
                                                        <td>
                                                                <select name="assetName" id="assetName" class="input_field_mdropdown validate[]"  >
                                                                        <option value="">Select</option>
                                                                        <% try {            
                                                                                        Hashtable ht                =         util.getAssetIdAndDesc(0);
                                                                                        ArrayList listOfIds =        (ArrayList) ht.get("Ids");
                                                                                        String  id                        =   "";
                                                                                        String desc                        =        "";
                                                                                        for(int i=0;i<listOfIds.size();i++) {
                                                                                                id  =    listOfIds.get(i).toString();
                                                                                                if(desc!=null && !desc.equals("")){
                                                                                                desc =     ht.get(id).toString();
                                                                                                }%>
                                                                                                <option value="<%=id%>" > <%=desc%></option>
                                                        <%                                }
                                                                                } catch (Exception e) {
                                                                                        e.printStackTrace();
                                                                                }         %>
                                                                </select>
                                                        </td>                        
                                                </tr>
						<tr>
							<td width="50%" align="right" >Amount<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="amount" name="amount" class="input_field_medium validate[required]" value=""/>
							
							</td>		
						</tr>																	
						<tr>
							<td width="50%" align="right" >Selling Price<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="sellingPrice" name="sellingPrice" class="input_field_medium validate[required]" onblur="calculateProfitOrLoss()" />
							
							</td>		
						</tr>
						<tr>
							<td width="50%" align="right" >Profit Amount<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="profitAmount" name="profitAmount" class="input_field_medium validate[required]" value=""/>
							
							</td>		
						</tr>
						<tr>
							<td width="50%" align="right" >Loss Amount<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="lossAmount" name="lossAmount" class="input_field_medium validate[required]" value=""/>
							
							</td>		
						</tr>
						<tr>
							<td width="50%" align="right" >Customer Name<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="customerName" name="customerName" class="input_field_medium validate[required]" value=""/>
							
							</td>		
						</tr>						
					</table>
					<table width="100%">
						<tr>
							<th class="tblFooters" align="right"  colSpan="5">
						          <%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){%>
									
										<input type="submit" name="update" value="Update" id="update" onclick="set('updateAssetSale')"/>
							<%		}
								}else{%>
									<input name="save" type="submit" id="save" value="Save"  onclick="set('saveAssetSale')"/>
 									<!-- <input name="reset" type="button" id="reset" value="reset" onclick="set('resetFun')"/> -->
 										<% 	}  %>	
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="assetSalesId" id="assetSalesId"/>
								<input type="hidden" name="test" id="test"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY%>" value='<%=session.getAttribute("org.apache.struts.action.TOKEN")%>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>
