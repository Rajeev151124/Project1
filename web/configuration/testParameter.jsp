<%@ page import="com.cgsl.neura.bean.MasterTestParametersTbl" %>
<%@ page import="com.cgsl.neura.bean.ParametersValueTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterHumanTypeTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>

<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterTestParametersTbl" scope="page" />
<jsp:useBean id="beanParam" class="com.cgsl.neura.bean.ParametersValueTbl" scope="page" />
<% Utility util = Utility.getInstance(); %>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		
		<script>
		<%
	    SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	%>
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
			}
			
			function viewHistory(){
				var value=document.getElementById('testParamId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Test Parameter Id&id='+value+'&tableName=master_test_parameters_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function quantitativeFunction(value){
				var tbl 		= 	document.getElementById('quantitativeTable');
				var len  	= 	tbl.rows.length;
				if(value=="Value"){
					document.getElementById('quantitativeTable').style.display="table";
					document.getElementById('qualitativeTable').style.display="none";
					document.getElementById('qualitativeResult').value = "";
					document.getElementById('uomid').style.display="table-row";
					document.getElementById('templateTable').style.display="none";
					document.getElementById('editorTable').style.display="none";
					document.getElementById('uom').value = "";
					for(var i=0;i<len;i++){
						$('#prefix'+i).removeClass('validate[optional]');
						$('#prefix'+i).addClass('validate[required]');
					}
				}else if(value=="Fixed"){
					document.getElementById('uomid').style.display="none";
					document.getElementById('uom').value = "";
					document.getElementById('quantitativeTable').style.display="none";
					document.getElementById('qualitativeTable').style.display="table";
					document.getElementById('templateTable').style.display="none";
					document.getElementById('editorTable').style.display="none";
					document.getElementById("qualitativeResult").value = "";
					for(var i=0;i<len;i++){
						$('#prefix'+i).removeClass('validate[required]');
						$('#prefix'+i).addClass('validate[optional]');
					}
				}else if(value=="Template"){
					document.getElementById('quantitativeTable').style.display="none";
					document.getElementById('qualitativeTable').style.display="none";
					document.getElementById('qualitativeResult').value = "";
					document.getElementById('uomid').style.display="none";
					document.getElementById('uom').value = "";
					document.getElementById('templateTable').style.display="table";	
                    document.getElementById('editorTable').style.display="none";
                    for(var i=0;i<len;i++){
                    	$('#prefix'+i).removeClass('validate[required]');
						$('#prefix'+i).addClass('validate[optional]');
					}
				}else if(value=="Editor"){
					document.getElementById('quantitativeTable').style.display="none";
					document.getElementById('qualitativeTable').style.display="none";
					document.getElementById('qualitativeResult').value = "";
					document.getElementById('uomid').style.display="none";
					document.getElementById('uom').value = "";
					document.getElementById('editorTable').style.display="table";
					document.getElementById('templateTable').style.display="none";
					for(var i=0;i<len;i++){
						$('#prefix'+i).removeClass('validate[required]');
						$('#prefix'+i).addClass('validate[optional]');
					}
				}
			}
			function parametsFtn(){
				var tbl = document.getElementById('quantitativeTable');
				var lastRow = tbl.rows.length-1;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell  -0
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('SELECT');
				el0.type = 'text';
				el0.name = 'prefix' + iteration;
				el0.id = 'prefix' + iteration;
				if(document.getElementById("resultType").value!=null && document.getElementById("resultType").value!="" 
						&& document.getElementById("resultType").value == "Value")
					el0.className	=	"input_field_small validate[required]";
				else
				el0.className	=	"input_field_small validate[optional]";
				
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text="Normal"; 
				objOption1.value="normal";
				el0.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="Critical"; 
				objOption2.value="critical";
				el0.options.add(objOption2)
				cell0.appendChild(el0);
				//create new cell for prefix description
				var cell99 = row.insertCell(1);
				var el99 = document.createElement('input');
				el99 .type = 'text';
				el99 .name = 'prefixdesc' + iteration;
				el99 .id = 'prefixdesc' + iteration;				
				el99.onkeypress = function(){return checkQuote(iteration)};
				el99.oninput=function(){removeQuotes(this)};
				el99.maxLength = 100;
				el99 .size=8;
				el99 .className	=	"input_field_small validate[optional]";
				cell99.appendChild(el99 );
				// create a new cell  -1
				var cell1 		= 	row.insertCell(2);
				var el1 		= 	document.createElement('SELECT') ;
				el1.name 		= 	'humType' + iteration;
				el1.id 			= 	'humType' + iteration;
				//el1.className	=	'input_field_sdropdown';
				el1.className	=	"input_field_mdropdown validate[optional]";	
				//el1.onchange=function(){displayFieldsRow(iteration)};
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el1.options.add(objOption) 
	<% 			try {
					Hashtable ht			=		util.getHumanTypeList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					int id					=	0; 
					String desc				=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 					= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 				= 	ht.get(id).toString();	 %>
						var objOption1 		= 	document.createElement('option') ;  
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el1.options.add(objOption1)
	<% 				}
				} catch (Exception ex) {
					ex.printStackTrace();
				}	%>
				cell1.appendChild(el1);
				// create a new cell  -2
				var cell2 = row.insertCell(3);
				var el2 = document.createElement('SELECT');
				el2.name = 'oper1' + iteration;
				el2.id = 'oper1' + iteration;
				el2.className	=	"input_field_small validate[optional]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el2.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text=">"; 
				objOption1.value=">";
				el2.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="<"; 
				objOption2.value="<";
				el2.options.add(objOption2) 
				var objOption3 = document.createElement('option') ;  
				objOption3.text="="; 
				objOption3.value="=";
				el2.options.add(objOption3) 
				var objOption4 = document.createElement('option') ;  
				objOption4.text=">="; 
				objOption4.value=">=";
				el2.options.add(objOption4) 
				var objOption5 = document.createElement('option') ;  
				objOption5.text="<="; 
				objOption5.value="<=";
				el2.options.add(objOption5) 
				cell2.appendChild(el2);
				// create a new cell  -3
				var cell3 = row.insertCell(4);
				var el3 = document.createElement('input');
				el3.type = 'text';
				el3.name = 'fromAge' + iteration;
				el3.id = 'fromAge' + iteration;
				el3.onkeypress = function(){return checkQuote(iteration)};
				el3.maxLength = 5;
				el3.size=6;
				el3.className	=	"input_field_small validate[optional,custom[onlyNumbers],minSize[1],maxSize[5]]";
				cell3.appendChild(el3); 
				//create a new cell -4
				var cell4 = row.insertCell(5);
				var el4 = document.createElement('SELECT');
				el4.name = 'fromUnit' + iteration;
				el4.id = 'fromUnit' + iteration;
				el4.className	=	"input_field_small validate[optional]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el4.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text="day(s)"; 
				objOption1.value="day(s)";
				el4.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="week(s)"; 
				objOption2.value="week(s)";
				el4.options.add(objOption2) 
				var objOption3 = document.createElement('option') ;  
				objOption3.text="month(s)"; 
				objOption3.value="month(s)";
				el4.options.add(objOption3) 
				var objOption4 = document.createElement('option') ;  
				objOption4.text="year(s)"; 
				objOption4.value="year(s)";
				el4.options.add(objOption4) 
				cell4.appendChild(el4);	
				//create a new cell -5
				var cell5 = row.insertCell(6);
				var el5 = document.createElement('SELECT');
				el5.name = 'oper2' + iteration;
				el5.id = 'oper2' + iteration;
				el5.className	=	"input_field_small validate[optional]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el5.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text=">"; 
				objOption1.value=">";
				el5.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="<"; 
				objOption2.value="<";
				el5.options.add(objOption2) 
				var objOption3 = document.createElement('option') ;  
				objOption3.text="="; 
				objOption3.value="=";
				el5.options.add(objOption3) 
				var objOption4 = document.createElement('option') ;  
				objOption4.text=">="; 
				objOption4.value=">=";
				el5.options.add(objOption4) 
				var objOption5 = document.createElement('option') ;  
				objOption5.text="<="; 
				objOption5.value="<=";
				el5.options.add(objOption5) 
				cell5.appendChild(el5);
				//create a new cell -6
				var cell6 = row.insertCell(7);
				var el6 = document.createElement('input');
				el6.type = 'text';
				el6.name = 'toAge' + iteration;
				el6.id = 'toAge' + iteration;
				el6.onkeypress = function(){return checkQuote(iteration)};
				el6.maxLength = 5;
				el6.size=6;
				el6.className	=	"input_field_small validate[optional,custom[onlyNumbers],minSize[1],maxSize[5]]";
				cell6.appendChild(el6); 
				//create a new cell -7
			    var cell7 = row.insertCell(8);
				var el7 = document.createElement('SELECT');
				el7.name = 'toUnit' + iteration;
				el7.id = 'toUnit' + iteration;
				el7.className	=	"input_field_small validate[optional]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el7.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text="day(s)"; 
				objOption1.value="day(s)";
				el7.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="week(s)"; 
				objOption2.value="week(s)";
				el7.options.add(objOption2) 
				var objOption3 = document.createElement('option') ;  
				objOption3.text="month(s)"; 
				objOption3.value="month(s)";
				el7.options.add(objOption3) 
				var objOption4 = document.createElement('option') ;  
				objOption4.text="year(s)"; 
				objOption4.value="year(s)";
				el7.options.add(objOption4) 
				cell7.appendChild(el7);	
				//create a new cell -8
				var cell8 = row.insertCell(9);
				var el8 = document.createElement('SELECT');
				el8.name = 'oper3' + iteration;
				el8.id = 'oper3' + iteration;
				el8.className	=	"input_field_small validate[optional]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el8.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text=">"; 
				objOption1.value=">";
				el8.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="<"; 
				objOption2.value="<";
				el8.options.add(objOption2) 
				var objOption3 = document.createElement('option') ;  
				objOption3.text="="; 
				objOption3.value="=";
				el8.options.add(objOption3) 
				var objOption4 = document.createElement('option') ;  
				objOption4.text=">="; 
				objOption4.value=">=";
				el8.options.add(objOption4) 
				var objOption5 = document.createElement('option') ;  
				objOption5.text="<="; 
				objOption5.value="<=";
				el8.options.add(objOption5) 
				cell8.appendChild(el8);
				//create a new cell -9
				var cell9 = row.insertCell(10);
				var el9 = document.createElement('input');
				el9.type = 'text';
				el9.name = 'value1' + iteration;
				el9.id = 'value1' + iteration;
				el9.onkeypress = function(){return checkQuote(iteration)};
				el9.maxLength = 10;
				el9.size=6;
				el9.className	=	"input_field_small validate[optional,custom[amount],minSize[1],maxSize[10]]";
				cell9.appendChild(el9);
				//create a new cell -10
				var cell10 = row.insertCell(11);
				var el10 = document.createElement('SELECT');
				el10.name = 'oper4' + iteration;
				el10.id = 'oper4' + iteration;
				el10.className	=	"input_field_small validate[optional]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el10.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text=">"; 
				objOption1.value=">";
				el10.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="<"; 
				objOption2.value="<";
				el10.options.add(objOption2) 
				var objOption3 = document.createElement('option') ;  
				objOption3.text="="; 
				objOption3.value="=";
				el10.options.add(objOption3) 
				var objOption4 = document.createElement('option') ;  
				objOption4.text=">="; 
				objOption4.value=">=";
				el10.options.add(objOption4) 
				var objOption5 = document.createElement('option') ;  
				objOption5.text="<="; 
				objOption5.value="<=";
				el10.options.add(objOption5) 
				cell10.appendChild(el10);
				//create a new cell -11
				var cell11 = row.insertCell(12);
				var el11 = document.createElement('input');
				el11.type = 'text';
				el11.name = 'value2' + iteration;
				el11.id = 'value2' + iteration;
				el11.onkeypress = function(){return checkQuote(iteration)};
				el11.maxLength = 10;
				el11.size=6;
				el11.className	=	"input_field_small validate[optional,custom[amount],minSize[1],maxSize[10]]";
				cell11.appendChild(el11);
				//create anew cell -12
				var cell12 = row.insertCell(13);
				var el12 = document.createElement('input');
				el12.type = 'text';
				el12.name = 'suffix' + iteration;
				el12.id = 'suffix' + iteration;
				el12.onkeypress = function(){return checkQuote(iteration)};
				el12.oninput=function(){removeQuotes(this)};
				el12.maxLength = 1000;
				el12.size=8;
				el12.className	=	"input_field_small validate[optional]";
				cell12.appendChild(el12);
				//create a new cell -13
			    var cell13 = row.insertCell(14);
				var el13 = document.createElement('img');
				//el13.type = 'image';
				el13.name = 'bdel' + iteration;
				el13.id = iteration;
				el13.src="images/delete.png";
				el13.onclick = function(event){deleteConditionRows(event.target.id)};
				cell13.appendChild(el13);
				//create a new cell -14
				var cell14 = row.insertCell(15);
				var el14 = document.createElement('input');
				el14.type = 'hidden';
				el14.name = 'parametersVauleId' + iteration;
				el14.id = 'parametersVauleId' + iteration;
				el14.maxLength = 4;
				//el14.className	=	"input_field_small validate[optional,custom[onlyNumbers],minSize[1],maxSize[4]]";
				cell14.appendChild(el14); 				
				document.saveForm.tablelength.value=lastRow;
			//	$('#saveForm').validationEngine();
		    }
		    
		//delete row functionality
			function deleteConditionRows(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('quantitativeTable');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("quantitativeTable").deleteRow(index);
									for(var i=parseInt(index)+1;i<length-1;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('prefix'+i).id				=	'prefix' + j;
											document.getElementById('prefix'+j).name			=	'prefix' + j;
											document.getElementById('prefixdesc'+i).id			=	'prefixdesc' + j;
											document.getElementById('prefixdesc'+j).name		=	'prefixdesc' + j;											
											document.getElementById('humType'+i).id				=	'humType' + j;
											document.getElementById('humType'+j).name			=	'humType' + j;
											document.getElementById('oper1'+i).id				=	'oper1' + j;
											document.getElementById('oper1'+j).name				=	'oper1' + j;
											document.getElementById('fromAge'+i).id				=	'fromAge' + j;
											document.getElementById('fromAge'+j).name			=	'fromAge' + j;
											document.getElementById('fromUnit'+i).id			=	'fromUnit' + j;
											document.getElementById('fromUnit'+j).name			=	'fromUnit' + j;
											document.getElementById('oper2'+i).id				=	'oper2' + j;
											document.getElementById('oper2'+j).name				=	'oper2' + j;
											document.getElementById('toAge'+i).id				=	'toAge' + j;
											document.getElementById('toAge'+j).name				=	'toAge' + j;
											document.getElementById('toUnit'+i).id				=	'toUnit' + j;
											document.getElementById('toUnit'+j).name			=	'toUnit' + j;
											document.getElementById('oper3'+i).id				=	'oper3' + j;
											document.getElementById('oper3'+j).name				=	'oper3' + j;
											document.getElementById('value1'+i).id				=	'value1' + j;
											document.getElementById('value1'+j).name			=	'value1' + j;
											document.getElementById('oper4'+i).id				=	'oper4' + j;
											document.getElementById('oper4'+j).name				=	'oper4' + j;
											document.getElementById('value2'+i).id				=	'value2' + j;
											document.getElementById('value2'+j).name			=	'value2' + j;
											document.getElementById('suffix'+i).id				=	'suffix' + j;
											document.getElementById('suffix'+j).name			=	'suffix' + j;
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'bdel' + j;
											document.getElementById(j).onclick					=	function(event){deleteConditionRows(event.target.id)};
											
										}(i));
									}
									document.getElementById('tablelength').value			=	length-3;
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('tablelength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}
			
			/* function checkParameterValues(){
			    var tblVal	=	document.getElementById('tablelength').value;
				for(var i=1 ; i<=tblVal; i++){
					if(document.getElementById('lowerLimit'+i).value!=""){
						if(parseInt(document.getElementById('lowerLimit'+i).value)>parseInt(document.getElementById('upperLimit'+i).value)){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'TEST PARAMETER', 
								message:  'Lower Limit should be less than Upper Limit', 
								timeout:   2000 
							});
							document.getElementById('upperLimit'+i).value="";
						}
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'TEST PARAMETER', 
							message:  'Please Enter Lower Limit', 
							timeout:   2000 
						});
						document.getElementById('upperLimit'+i).value="";
					}
					
					//Age Checking
					
					if(document.getElementById('fromAge'+i).value!=""){
						if(parseInt(document.getElementById('fromAge'+i).value)>parseInt(document.getElementById('toAge'+i).value)){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'TEST PARAMETER', 
								message:  'From Age should be less than To Age', 
								timeout:   2000 
							});
							document.getElementById('toAge'+i).value="";
						}
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'TEST PARAMETER', 
							message:  'Please Enter From Age', 
							timeout:   2000 
						});
						document.getElementById('toAge'+i).value="";
					}
				}
			} */
			
			$(document).ready(function(){
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				//document.getElementById('quantitativeTable').style.display="table";			 
		<% 		if(request.getAttribute("status")!=null){
					String msg = request.getAttribute("status").toString();%>
						jQuery.blockUI( { 
						theme:     true, 
						title:    'TEST PARAMETER', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<% 		}	%>
				loadValues("");
				$('.jqte-test').jqte();
			});
			
			function fullDelete(){
				var len	=	document.getElementById("tablelength").value;
				for(var i=1;parseInt(i)<=parseInt(len);i++) {
					document.getElementById("quantitativeTable").deleteRow(1);
				}
				document.getElementById("tablelength").value=0;	
			}
				
			function loadValues(text){
			
			<%	if(request.getAttribute("testParamBean")!=null){
					bean = (MasterTestParametersTbl)request.getAttribute("testParamBean");%>
					$('#testParamId').val('<%=bean.getTestParamId()%>');
					$('#parameterLongDesc').val('<%=bean.getParameterLongDesc()%>');
					$('#paramShortDesc').val('<%=bean.getParamShortDesc()%>');
		    <% 		if (beanParam.getGeneratedDate()!=null){%>	
					document.getElementById("genDate").value		=	'<%=sdf.format(beanParam.getGeneratedDate())%>';
	        <% 		}if (bean.getGeneratedTime()!=null){%>
					document.getElementById("genTime").value		=	'<%=sdft.format(bean.getGeneratedTime())%>';
		    <% 		}if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){ %>
				    document.getElementById("genBy").value=	'<%=bean.getGeneratedBy()%>';
	        <%    }   else{ %>
				    document.getElementById("genBy").value='';
	        <%      }if(bean.getTatHours()!=null){ %>
				     document.getElementById("tatHours").value='<%=bean.getTatHours()%>';
			<%      } %>
					var tbl 		= 	document.getElementById('quantitativeTable');
					var len  	= 	tbl.rows.length;
			<%		if(bean.getResultType() != null  && bean.getResultType().equalsIgnoreCase("Value")) {	%>
						$('#resultType').val('<%=bean.getResultType()%>');
			<%			if(bean.getNablValue()!=null){ %>
						$('#nablValue').val('<%=bean.getNablValue()%>');
			<%			}
						if(bean.getMasterUomSpTbl() != null){ %>
							$("select[name='uom'] option[value='<%=bean.getMasterUomSpTbl().getUomSpId()%>']").attr("selected", true);
			<%	        }   %>
						document.getElementById('uomid').style.display="table-row";
						document.getElementById('quantitativeTable').style.display="table";
						document.getElementById('qualitativeTable').style.display="none";
						document.getElementById('templateTable').style.display="none";
						document.getElementById('editorTable').style.display="none";
						for(var i=0;i<len;i++){
							$('#prefix'+i).removeClass('validate[optional]');
							$('#prefix'+i).addClass('validate[required]');
						}
			<% 		}else if(bean.getResultType() != null  && bean.getResultType().equalsIgnoreCase("Fixed")) {	%>
						$('#resultType').val('<%=bean.getResultType()%>');
			<%			String donorHis="";
					if(bean.getQualitativeResult()!=null){
						donorHis=bean.getQualitativeResult().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").trim();
					}%>
						var donorHistory = "<%=donorHis%>";
						//alert(donorHistory);
						while(donorHistory.includes('br/>')) {
							donorHistory = donorHistory.replace('<br/>', '\n');
						}
						document.getElementById("qualitativeResult").value = donorHistory;
						document.getElementById('quantitativeTable').style.display="none";
						document.getElementById('qualitativeTable').style.display="table";
						document.getElementById('templateTable').style.display="none";
						document.getElementById('editorTable').style.display="none";
						document.getElementById('uomid').style.display="none";
						document.getElementById('uom').value = "";
						for(var i=0;i<len;i++){
							$('#prefix'+i).removeClass('validate[required]');
							$('#prefix'+i).addClass('validate[optional]');
						}
			<%		}else if(bean.getResultType() != null  && bean.getResultType().equalsIgnoreCase("Template")) {	%>
							$('#resultType').val('<%=bean.getResultType()%>');
				<%			String templeDataResult	=	"";
							if(bean.getQualitativeResult() != null  && !bean.getQualitativeResult().equals("")) {	
								templeDataResult	=	bean.getQualitativeResult().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
							} %>
							var tempHistory = '<%=templeDataResult%>';
							while(tempHistory.includes('br/>')) {
								tempHistory = tempHistory.replace('<br/>', '\n');
							}
							document.getElementById('templeteData').value =	tempHistory;
							document.getElementById('quantitativeTable').style.display="none";
							document.getElementById('qualitativeTable').style.display="none";
							document.getElementById('templateTable').style.display="table";
							document.getElementById('editorTable').style.display="none";
							document.getElementById('uomid').style.display="none";
							document.getElementById('uom').value = "";
							for(var i=0;i<len;i++){
								$('#prefix'+i).removeClass('validate[required]');
								$('#prefix'+i).addClass('validate[optional]');
							}
				<%	}else if(bean.getResultType() != null  && bean.getResultType().equalsIgnoreCase("Editor")) {	%>
							$('#resultType').val('<%=bean.getResultType()%>');
							<%if(bean.getNablValue()!=null){ %>
							$('#nablValue').val('<%=bean.getNablValue()%>');
			    <% }       String templeDataResult	=	"";
							if(bean.getQualitativeResult() != null  && !bean.getQualitativeResult().equals("")) {	
								templeDataResult	=	bean.getQualitativeResult().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\'", "");
							} %>
							var tempHistory = '<%=templeDataResult%>';
							document.getElementById('editorData').value =	tempHistory;
							document.getElementById('quantitativeTable').style.display="none";
							document.getElementById('qualitativeTable').style.display="none";
							document.getElementById('templateTable').style.display="none";
							document.getElementById('editorTable').style.display="table";
							document.getElementById('uomid').style.display="none";
							document.getElementById('uom').value = "";
							for(var i=0;i<len;i++){
								$('#prefix'+i).removeClass('validate[required]');
								$('#prefix'+i).addClass('validate[optional]');
							}
				<%	}
			
					if(request.getAttribute("parameterValList")!=null && !request.getAttribute("parameterValList").equals("")){
					    ArrayList list	=	(ArrayList)request.getAttribute("parameterValList");
					    if(list!=null && list.size()>0){
							Iterator it = list.iterator();
							int j=1;
						    while(it.hasNext()){
								beanParam	=	(ParametersValueTbl)it.next();  %>
									if(text==""){
										parametsFtn();
									}
							<%		if(beanParam.getMasterHumanTypeTbl()!= null){ %>
										$("select[name='humType<%=j%>'] option[value='<%=beanParam.getMasterHumanTypeTbl().getHumanTypeId()%>']").attr("selected", true);
							<%		}if(beanParam.getPrefix()!=null){ %>
										$('#prefix<%=j%>').val('<%=beanParam.getPrefix()%>');
							<%		}if(beanParam.getPrefixDesc()!=null){
								String prefixDesc	=	beanParam.getPrefixDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
								%>
										$('#prefixdesc<%=j%>').val('<%=prefixDesc%>');
							<%	   }if(beanParam.getOperator1()!=null){%>
										$('#oper1<%=j%>').val('<%=beanParam.getOperator1()%>');
						    <%	   }if(beanParam.getFromAge()!=null){%>
										$('#fromAge<%=j%>').val('<%=beanParam.getFromAge()%>');
							<%     }if(beanParam.getUnitFromAge()!=null){%>	
										$('#fromUnit<%=j%>').val('<%=beanParam.getUnitFromAge()%>');
							<%     }if(beanParam.getOperator2()!=null){%>
										$('#oper2<%=j%>').val('<%=beanParam.getOperator2()%>');
							<%     }if(beanParam.getToAge()!=null){%>
										$('#toAge<%=j%>').val('<%=beanParam.getToAge()%>');
							<%     }if(beanParam.getUnitToAge()!=null){%>
										$('#toUnit<%=j%>').val('<%=beanParam.getUnitToAge()%>');
							<%     }if(beanParam.getOperator3()!=null){%>
										$('#oper3<%=j%>').val('<%=beanParam.getOperator3()%>');
						    <%     }if(beanParam.getValue1()!=null){%>
										$('#value1<%=j%>').val('<%=beanParam.getValue1()%>');
							<%     }if(beanParam.getOperator4()!=null){%>
										$('#oper4<%=j%>').val('<%=beanParam.getOperator4()%>');
							<%     }if(beanParam.getValue2()!=null){%>
										$('#value2<%=j%>').val('<%=beanParam.getValue2()%>');
							<%     }if(beanParam.getSuffix()!=null){
								String suffix	=	beanParam.getSuffix().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
							%>
										$('#suffix<%=j%>').val('<%=suffix%>');
							<%     }if(beanParam.getParametersValueId()!=null){%>
							            $('#parametersVauleId<%=j%>').val('<%=beanParam.getParametersValueId()%>');	
						    <%     }%>
							            document.getElementById("<%=j%>").onclick=false;
							<%  j++;
							}
								
						}
					}
				}
			
			else { %>
					parametsFtn();
			<%  } %>
			}
			
			function resetResult(){
				//document.getElementById("quantitative").click();
			}
			function removeQuotes(input){
				input.value = input.value.replace(/[\\"']/g,'');
			}
			function checkQuote() {
                    if(event.keyCode == 34) {//double quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if(event.keyCode == 39) {//single quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if (event.keyCode === 13 || event.keyCode === 92) {//enter button and \ symbols
    				    event.keyCode = 0;
    					return false;
                    }
                }
	        ClassicEditor
	            .create( document.querySelector( '#editorData' ) )
	            .catch( error => {
	                console.error( error );
	            } );
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Test Parameters</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="testParameter.do" method="post">			
					<table width="100%" border="0">
						<tr>
							<td width="100%"> 
								<table width="100%">
									<tbody>									
										<tr>
											<td align="right">Test Code <span class="mandatory">*</span></td>
											<td ><input type="text" id="paramShortDesc"  name="paramShortDesc" style="text-transform:uppercase" onkeypress="return checkQuote();" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4]" maxlength="20" /></td>
										</tr>  
										<tr>
											<td width="40%" align="right">Test Parameter Full Description <span class="mandatory">*</span></td>
											<td width="60%" ><input type="text" id="parameterLongDesc"  name="parameterLongDesc" onkeypress="return checkQuote();" style="text-transform:uppercase" class="input_field_medium validate[required,maxSize[50]]" maxlength="50" /></td>
											
										</tr>
										<tr>
											<td align="right">Result Type  <span class="mandatory">*</span></td>
											<td ><select name="resultType" id="resultType" style="text-transform:uppercase" class="input_field_medium validate[required]" onChange="quantitativeFunction(this.value)">
													<option  value="" selected="true">Select</option>
												 	<option  value="Value" >Value</option>
													<option  value="Fixed">Fixed</option>
													<option  value="Template">TextArea</option>
													<option  value="Editor">Editor</option>
												</select>
											</td>
										</tr>
										<tr>
											<td align="right">NABL</td>
											<td ><select name="nablValue" id="nablValue" style="text-transform:uppercase" >
													<option  value="1" selected="true">Yes</option>
												 	<option  value="0" >No</option>
												</select>
											</td>
										</tr>
										<!-- *** (TAT) Added by Sunayana Mehar*** -->
										<tr>
										  <td align="right">TAT</td>
										  <td><input type="text"  id="tatHours" name="tatHours" style="text-transform:uppercase" onkeypress="return checkQuote();" class="input_field_medium validate[custom[onlyNumbersColon]],minSize[5]" maxlength="5"/>(HH:mm)</td>
										</tr>
										<tr  id="uomid" style="display:none">
											<td align="right">UOM</td>
											<td><select id="uom" name="uom"  class="input_field_mdropdown">
												<option selected="true" value="">Select</option>
					                    <% 		try{
													Hashtable ht= util.getMasterSpUOMList();
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; String desc="";int uomId = 0;
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString(); %> 
														<option value="<%=id%>" > <%=desc%></option>
												<%	} 
												}catch(Exception ex){ex.printStackTrace();} %>
												</select>
											</td>
										</tr>
									</tbody>
								</table >
								<table id="quantitativeTable" width="100%" style="text-transform:uppercase" style="display:none">
									<tr  class="hder">
									    <th>Prefix</th>
										<th>Prefix Description</th>
										<th>Human Type</th>
										<th>Oper 1</th>
										<th>From Age</th>
										<th>From Unit</th>
										<th>Oper 2</th>
										<th>To Age</th>
										<th>To Unit</th>
										<th>Oper 3</th>
										<th>Value 1</th>
										<th>Oper 4</th>
										<th>Value 2</th>
										<th>Suffix</th>
										<th>Delete</th>
									</tr>
									
									<tr>
										<td align="right" colspan="14"><input name="btnAdd" type="button" id="btnAdd" onclick="parametsFtn();" value="Add Row" /></td>
									</tr>
										<input name="tablelength" id="tablelength" type="hidden" value="" />
								</table>
								<table id="qualitativeTable" width="100%" style="display:none;">
									<tr>
										<td width="40%" align="right">Qualitative Result    </td>
										<td width="60%" >
											<textarea style="overflow:auto;" onkeypress="return checkQuote();" oninput="removeQuotes(this)" cols="25" rows="5" id="qualitativeResult"  name="qualitativeResult" class="input_field_color  validate[optional]" >
											</textarea>
											[ use '/' to enter multiple results]
										</td>
									</tr>
								</table>
								<table id="templateTable" width="100%" style="display:none;">
									<tr align="center">
										<td>
											<textarea   style="overflow:auto;" name="templeteData" id ="templeteData" rows="12" cols="80" onkeypress="return checkQuote();" oninput="removeQuotes(this)"></textarea>
										</td>
									</tr>
								</table>
								<table id="editorTable" width="100%" style="display:none;">
									<tr>
										<td>
											<textarea name="editorData" id ="editorData" class="jqte-test" rows="12" cols="80"></textarea>
										</td>
									</tr>
								</table>
								
								<table width="100%">
									<tbody>
										<tr>
											<th class="tblFooters" align="right" colSpan="2">
					<%							if(request.getAttribute("update")!=null){
													if(request.getAttribute("update").equals("update")){%> 
														<input type="button" value="View History" onClick="viewHistory()">
														<input id="update" name="update" type="submit"  value="Update" class="addPointerEvents" onclick="set('updateTestParameter');"/>
														<input type="button" id="reset" name="reset" value="Reset" onclick="fullDelete();loadValues('');"/>
					<%								}
												}else{ %>
													<!-- <input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveTestParameter');checkParameterValues()"/> -->
													<input type="submit" id="save" name="save" value="Save" onclick="set('saveTestParameter')"/>
													<input type="reset" id="reset" name="reset" value="Reset" onclick="resetResult();$('#saveForm').validationEngine('hideAll');"/>
					<%}%>
												<input type="hidden" name="dispatch" id="dispatch"/>
												<input type="hidden" id="testParamId"  size="20" name="testParamId" value=""/>
												<input type="hidden" id="genDate"  name="genDate" value=""/>
					                            <input type="hidden" id="genTime"  name="genTime" value=""/>
					                            <input type="hidden" id="genBy"  name="genBy" value=""/>
											</th>  
										</tr>
									</tbody>
								</table>
							</td>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>
