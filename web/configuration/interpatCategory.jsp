
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.action.Action"%>
<head>
	<script>	
	<%
	 TokenProcessor tp		=	TokenProcessor.getInstance();
    tp.saveToken(request);
	%>
		function set(target){
			$('.addPointerEvents').addClass('pointerEvents');
			$('#save').css('background', 'rgb(235 0 0 / 82%)');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
					 $('#save').css('background', 'rgb(38 235 0 / 93%)');
			 }, 3000);
			document.saveForm.dispatch.value=target;
		}
		
		$(document).ready(function(){
			$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<% 	if(request.getAttribute("status")!=null){
				String msg = request.getAttribute("status").toString();%>
					jQuery.blockUI( { 
					theme:     true, 
					title:    'International Category', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
	<% 		}	%>
			getCatList();
		});
	
		function getCatList(){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getInterCatList",
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToInterCat(data);
						});
					}
				}
			});
			
		}
		function addRowToInterCat(data){
			var mlastRow=document.getElementById('ccTblPP').rows.length-1;
			var tbl = document.getElementById('ccTblPP');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('hder'); 
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Category');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Percentage(%)');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(2);
				var textNode = document.createTextNode('Delete');
				cell3.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('interTblLength').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --0 or Index
				var cell0 	= 	row.insertCell(0);
				cell0.align	=	'center';
				var el0 	= 	document.createElement('input');
				el0.type 	= 	'text';
				el0.name 	= 	'interCategory' + iteration;
				el0.id 		= 	'interCategory' + iteration;
				el0.value		=	data.interCategory;
				el0.setAttribute('class','input_field_mdropdown validate[required]');
				cell0.appendChild(el0);
				// create a new cell  --1
				var cell1	=	row.insertCell(1);
				cell1.align	=	'center';
				var el1		=	document.createElement("input");
				el1.type 	= 	'text';
				el1.id		=	"interPercentage"+iteration;
				el1.name	=	"interPercentage"+iteration;
				el1.value	=	data.interPercentage;
				el1.setAttribute('class','input_field_mdropdown validate[required,custom[amount]]');
				cell1.appendChild(el1);
				//Delete img
				var cell2 = row.insertCell(2);
				cell2.align	=	'center';
				var el2 = document.createElement('img');
				el2.name = 'del'+ iteration;
				el2.id =  iteration;
				el2.src="images/delete.png";
				//el2.onclick = function(event){deleteConditionRows(event.target.id)};
				cell2.appendChild(el2);
				//Hidden variable category ID
				var cell3 = row.insertCell(3);
				var el3h	=	document.createElement('input');
				el3h.type	=	'hidden';
				el3h.name	=	'interId' + iteration;
				el3h.id 	=	'interId' + iteration;
				el3h.setAttribute('value',data.interId);
				cell3.appendChild(el3h);
			}
			$("#saveForm").validationEngine();
		}
		function addRowForInterpercent(){
			var iteration = document.getElementById('interTblLength').value;
			var tbl = document.getElementById('ccTblPP');
			var lastRow = tbl.rows.length;
			//var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			iteration++;
			//alert(iteration);
			var cell0 	= 	row.insertCell(0);
			cell0.align	=	'center';
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'text';
			el0.name 	= 	'interCategory' + iteration;
			el0.id 		= 	'interCategory' + iteration;
			el0.setAttribute('class','input_field_mdropdown validate[required]');
			//el0.value		=	data.interCategory;
			cell0.appendChild(el0);
			// create a new cell  --1
			var cell1	=	row.insertCell(1);
			cell1.align	=	'center';
			var el1		=	document.createElement("input");
			el1.type 	= 	'text';
			el1.id		=	"interPercentage"+iteration;
			el1.name	=	"interPercentage"+iteration;
			el1.setAttribute('class','input_field_mdropdown validate[required,custom[amount]]');
			//el1.value	=	data.interPercentage;
			cell1.appendChild(el1);
			//Delete img
			var cell2 = row.insertCell(2);
			cell2.align	=	'center';
			var el2 = document.createElement('img');
			el2.name = 'del'+ iteration;
			el2.id =  iteration;
			el2.src="images/delete.png";				
			el2.onclick = function(event){deleteConditionRows(event.target.id)};
			cell2.appendChild(el2);
			//Hidden variable category ID
			var cell3 = row.insertCell(3);
			var el3	=	document.createElement('input');
			el3.type	=	'hidden';
			el3.name	=	'interId' + iteration;
			el3.id 	=	'interId' + iteration;
			//el0h.setAttribute('value',data.interId);
			cell3.appendChild(el3);
			document.getElementById('interTblLength').value=iteration;
			$("#saveForm").validationEngine();
		}
		//delete functionality
		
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
								var tbl 		= 	document.getElementById('ccTblPP');
								var length  	= 	tbl.rows.length;
								//if(length>2){
									document.getElementById("ccTblPP").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('interCategory'+i).id		=	'interCategory' + j;
											document.getElementById('interCategory'+j).name		=	'interCategory' + j;
											document.getElementById('interPercentage'+i).id		=	'interPercentage' + j;
											document.getElementById('interPercentage'+j).name	=	'interPercentage' + j;
											document.getElementById(i).id						=	j;
											document.getElementById(j).name						=	'del' + j;
											document.getElementById(j).onclick					=	function(event){deleteConditionRows(event.target.id)};
										}(i));
									}
									document.getElementById('interTblLength').value				=	length-2;
								//}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('interTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteConditionRows(event.target.id)};
							}
						}
					});
			}
	</script>	
</head>
<body>
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
					<h3>International category</h3>    
			</div>
			<form name="saveForm" id="saveForm" action="interpatCatAction.do" method="post">
				<table width="100%">
					<tr>
						<td align ="right">
							<table class="odd" id="ccTblPP" border="0" width="100%"></table>
							<input  type="button" name="add" value="Add Row" onclick="addRowForInterpercent();"/>
							<input type="submit" id="save" name="save" class="addPointerEvents" value="Save" onclick="set('saveCategory')"/>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							<input type="hidden" name="interTblLength" id="interTblLength" />
							<input type="hidden" name="dispatch" id="dispatch" />
						</td>
					</tr>
					
				 </table>	
			</form>
		
		</div>
	</div>
</body>