<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="org.hibernate.*"%>
<%@ page import="java.sql.*" %>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.QuotationVO"%>
<%@page import="com.cgsl.neura.bean.PricingComparisionVO"%>
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura Compare Price::..</title>
		<script>
		
			function setHome(target){
			    document.quotationForm.dispatch.value=target; 
			}
			
			function set(target){
				document.quotationForm.dispatch.value=target;
				return true;
			}

			function fetchVendor(val,val1,val2){
				document.getElementById('vendor'+val).value=val1;
				document.getElementById('mat'+val).value=val2;
			}

			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}

			function GetValueFromChild21(myValue,value1){
				if(value1==0){
					document.getElementById('fromprid').value=myValue;
					document.getElementById('fromprid').focus();
				}
				if(value1==1){
					document.getElementById('toprid').value=myValue;
					document.getElementById('toprid').focus();
				}
			}

			function GetValueFromChild2(myValue,value1,value2){
				if(value1==0){
					document.getElementById('fromrfqid').value=myValue;
					document.getElementById('fromrfqid').focus();
				}
				if(value1==1){
					document.getElementById('torfqid').value=myValue;
					document.getElementById('torfqid').focus();
				}
				if(value1==2){
					document.getElementById('collectiveNo').value=value2;
					document.getElementById('collectiveNo').focus();
				}
			}

			function setValue(val){
				document.getElementById('resultby').value = val;
			}
			function validation() {
				var fromRfq 	=   document.getElementById('fromrfqid').value;
				var toRfq		= 	document.getElementById('torfqid').value;
				var priceDate	=	document.getElementById('price').value;
				var cNo			=	document.getElementById('collectiveNo').value;
				if(fromRfq == "" && toRfq == ""  && cNo==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pricing Comparison', 
						message:  'Please Enter RFQ / Collective Data', 
						timeout:   2000 
					});
				   return false;
				}
				if(cNo!=""){
				}else{
					if(fromRfq == "" || toRfq == "" ){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Pricing Comparison', 
							message:  'Please Enter RFQ Data', 
							timeout:   2000 
						});
					   return false;
					}else{
						var rfqFrm	= fromRfq.split("RFQT");
						var rfqTo	= toRfq.split("RFQT");
						if(rfqFrm[1] > rfqTo[1]){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Pricing Comparison', 
								message:  'TO RFQ should be Greater Than FROM FRQ', 
								timeout:   2000 
							});
							return false;
						}
					}
				}
				
				if(document.getElementById('price').checked || document.getElementById('price1').checked){
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pricing Comparison', 
						message:  'Please Select Price / Delivery Date', 
						timeout:   2000 
					});
					return false;
				}
				return true;
			}
			
			$(document).ready(function (){
				$('#quotationForm').validationEngine();
			});
			
		</script>
	</head>
<%
	String fromprid="";
	String toprid="";
	String fromrfqid="";
	String torfqid="";
	String coll_no ="";
	boolean fromrfqflag = false;
	boolean torfqflag = false;
	String fromrfq="";
	String torfq="";
	Map hmsmap = new HashMap();
	if(request.getAttribute("FROMPRID")!=null){
		fromprid = (String)request.getAttribute("FROMPRID");
	}
	if(request.getAttribute("TOPRID")!=null){
		toprid = (String)request.getAttribute("TOPRID");
	}
    
	if(request.getAttribute("FROMRFQID")!=null){
		fromrfqid = (String)request.getAttribute("FROMRFQID");
	}
   
	if(request.getAttribute("TORFQID")!=null){
		torfqid = (String)request.getAttribute("TORFQID");
	}
   
	if(request.getAttribute("FROM_RFQID")!=null){
		fromrfq = (String)request.getAttribute("FROM_RFQID");
		fromrfqflag = true;
	}
	if(request.getAttribute("TO_RFQID")!=null){
		torfq = (String)request.getAttribute("TO_RFQID");
		torfqflag = true;
	}
   
	if(request.getAttribute("HMSMAP")!=null){
		hmsmap = (HashMap)request.getAttribute("HMSMAP");
	}
   
	if(request.getAttribute("CollectiveNO")!=null){
		coll_no = (String)request.getAttribute("CollectiveNO");
	}
	int k=0;
	ArrayList list=null;
	QuotationVO vo=new QuotationVO();
	SortedSet vendorID = new TreeSet();
	SortedSet MatID = new TreeSet();
	SortedSet price = new TreeSet(); 
	if(request.getAttribute("PList")!=null){
		list=(ArrayList)request.getAttribute("PList");
		for(int i=list.size()-1;i>=0;i--){
			vo=(QuotationVO)list.get(i);
			vendorID.add(vo.getVendorid());
			MatID.add(vo.getMaterialid());
			if(vo.getPrice()!=null){
				price.add(vo.getPrice());
			}
		}
	}
    Iterator i_t = MatID.iterator();
    while(i_t.hasNext()){
       System.out.println(" MAT ID "+(i_t.next()).toString());
    }	 %>
  <body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Pricing Comparision</h3>    
				</div>
				<form id="quotationForm"  name="quotationForm" action="displayCompare.do" method="post">
					<div style="width:100%; border:0px solid">
						<table width="100%">
							<tbody> 
							<!--	<tr>
									<td width=43% align="right">From PR ID</td>
									<td width="57%" ><input class="textfield" id="fromprid" name="fromprid" value="<%=fromprid%>" /> <input type="button" name="PRSearch" value="..." onClick="MM_openBrWindow('purchaseRequisitionSearch.jsp?lno=0','123','width=800,height=700')"/> 
									&nbsp;&nbsp;  To PR ID
									<input class="textfield" id="toprid"  name="toprid" value="<%=toprid%>" /><input type="button" name="PRSearch" value="..." onClick="MM_openBrWindow('purchaseRequisitionSearch.jsp?lno=1','124','width=800,height=700')"/>	</td>
								</tr> --> 
								<tr>
									<td align="right">From RFQ ID</td>
									<td ><input type="text" class="textfield" id="fromrfqid"  name="fromrfqid"  value="<%=fromrfqid%>" />
										<input type="button" name="rfqglobalSearch" value="..." onclick="MM_openBrWindow('rfqSearch.jsp?lno=0','123','width=800,height=700')"/>
										&nbsp;&nbsp;  To RFQ ID
										<input type="text" class="textfield" id="torfqid"  name="torfqid"  value="<%=torfqid%>" />
										<input type="button" name="rfqglobalSearch" value="..." onclick="MM_openBrWindow('rfqSearch.jsp?lno=1','123','width=800,height=700')"/> 
									</td>
								</tr>
								<tr>
									<td width=43% align="right">Collective No </td>
									<td width="57%" >
									<input type="hidden"  id="transactiontype"  size="11" name="transactiontype" value="" />
									<input type="text" class="textfield" id="collectiveNo"  size="11" name="collectiveNo" value="<%=coll_no%>" />
									<input type='button'  value="..."  onclick="MM_openBrWindow('rfqSearch.jsp?lno=2','123','width=800,height=700')" />	</td> 
								</tr>
								<tr>
									<td align="right">Result By</td>
									<td><label>
											<input type="radio" name="price" id="price" value="1" onclick="setValue(this.value)" />
											Price
										</label>
										<label>
											<input type="radio" name="price" id="price1" value="2" onclick="setValue(this.value);" />
											Delivery Date
										</label>
									</td>
								</tr>
								<tr>
									<td colspan="2" align="right">
										<input type="submit" name="Submit" value="Display" align="right" onclick="set('display');return validation();"/>
										<input type="submit" name="reset" id="reset" value=" Reset" onclick="set('reset');"/>
									</td>
								</tr>
							</tbody>
						</table>
					</div>
					<div style="width:100%; border:0px solid"> 
						<table width="100%" class="data" id="tablestructure">
							<thead>
								<tr>
									<TH width="8%" height="45" id="th1"></TH>
									<%  Utility ut=Utility.getInstance();
										QuotationVO qvo=new QuotationVO();
										String vendorName="",vid="";
										int i=1;
										ArrayList matList=null;
										if(vendorID!=null){
											Iterator itlist=vendorID.iterator();
											while(itlist.hasNext()){
												vid=(String)itlist.next();
												vendorName=ut.getVendorNameFromVendorID(vid); %>
											<TH width="20%" id="th2"><%=vendorName%>(<%=vid%>)</TH>
									<%  	}
										}%>
								</tr>
							</thead>
							<tbody>
								<% 	Iterator mid = MatID.iterator();
									String materialName="",pri_ce="",delivery_date="";
									String mid1="";
									PricingComparisionVO prcvo=null;
									PricingComparisionVO prcvo1=null;
									String genKey = "";
									while (mid.hasNext()) { 
										mid1=mid.next().toString();
										materialName=ut.getMaterialNameFromMaterialId(mid1);%>
								<tr>
								<td align="middle"><strong><%=materialName%></strong></td>
								  <% Iterator vendor = vendorID.iterator();
									while (vendor.hasNext()) { 
										String vend=(String)vendor.next();
										if(!fromrfqflag && !torfqflag){
											pri_ce = ut.getPrice(mid1,vend,fromrfqid,torfqid);
											delivery_date = ut.getDeliveryDate(mid1,vend,fromrfqid,torfqid);
										}else{
											pri_ce = ut.getPrice(mid1,vend,fromrfq,torfq);
											delivery_date = ut.getDeliveryDate(mid1,vend,fromrfq,torfq);
										}
										if(pri_ce==null){
										   pri_ce="";	
										}
										genKey = mid1+"-"+vend;
										prcvo =(PricingComparisionVO)hmsmap.get(genKey);
										if(!pri_ce.equals("")){  %>
											<td><strong>Price</strong>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=pri_ce%> <strong>&nbsp;&nbsp;&nbsp; Delivery Date</strong>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=delivery_date%> &nbsp;&nbsp;&nbsp;<strong>Rank</strong>&nbsp;&nbsp;<%=prcvo.getRank()%>  </td>
									<%	}else{%>
											<td>No Price</td>
									<%	}
									}%>
								</tr>
								 <% } %>
							</tbody>
						</table>
					</div>
						<table width="100%" border="0">
							<tr>
								<TH class="tblFooters" align="right" colSpan="2">&nbsp;</TH>
							</tr>
						</table>
						<input type="hidden" name="dispatch" value=""/>
						<input type="hidden" name="count" value="<%=k%>"/>
						<input type="hidden" name="resultby" id="resultby" value=""/>
				</form>
			</div>	
		</div>		
	</body>
</html>

