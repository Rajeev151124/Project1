	var fieldName;
	var stateValue				=	"";

	function GetXmlHttpObject() {
		var xmlHttp				=	null;
		try  {
			xmlHttp				=	new XMLHttpRequest();  // Firefox, Opera 8.0+, Safari
		} catch (e) { 		
			try {
				xmlHttp			=	new ActiveXObject("Msxml2.XMLHTTP");  // Internet Explorer
			} catch (e) {
				xmlHttp			=	new ActiveXObject("Microsoft.XMLHTTP");
			} 
		}
		return xmlHttp;
	}
	function getChiefComplaintsBasedOnSpeciality(str,name)	{
		var deptId		=	str;
		fieldName	 			= 	name;		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url       	 	=   "ajaxAction.do?dispatch=getChiefComplaintsBasedOnSpeciality&deptId="+deptId;
			xmlHttp.onreadystatechange	=	stateChangedGeneric;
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
	function stateChangedGeneric() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseText;		
			if(results != null && results !="") {
					var items			=	results.split("~");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('','');
					while(i < count) {
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i+1]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			jQuery.unblockUI();	
		}

	}
	function addLevelWiseRowToChiefComplaintTable(id,comId){
		var ccLevelDesc=""
		var j = 0;
		var desc = comId.replace(/[^a-zA-Z0-9]/g, '');
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getLevel1ChiefComplaints&chiefComplaintId="+id,
			dataType:"json",
			success: function(data){
			var datatablevalue = data.Results.length;
			if(data.Results.length){ 

					j = document.getElementById('chiefComplaintTblLen').value;
					document.getElementById('chiefComplaintTblLen').value = parseFloat(document.getElementById('chiefComplaintTblLen').value) + parseFloat(data.Results.length);
					var k = "<tr id=" + id + "Row><td width=100%><b>" + desc + "</b><a href='javascript:void(0);' class='deleteRowChef' data-rowid='" + id + "' data-rowid1='" + datatablevalue + "' data-rowid0='" + desc + "' data-rowid2='" + data.level1Desc + "' data-rowid3='" + data.level1Id + "'   ><img src=images/delete.png align=right></a><table border=1 id=" + id + "" + desc + "Tbl width=100% ></table></td></tr>";
					$("#chiefComplaintTbl").append(k);
					k="";
					$.each(data.Results, function(key,val){	
				
						j++;
						ccLevelDesc = val.level1Desc.replace(/[^a-zA-Z0-9]/g, '');
						k="<tr><td id="+val.level1Id+"Cell1><input id="+val.level1Id+"CheckBox name=firstCell"+j+" type=checkbox onclick=getLevel2ChiefComplaints("+val.level1Id+",'"+desc+"','"+ccLevelDesc+"',"+j+") />&nbsp;<label id="+val.level1Id+"Lbl1>"+val.level1Desc+"</label> <input type=hidden name=firstCellValue"+j+" value="+val.level1Id+" /> <input type=hidden name=patCcId"+j+"  /> <input type=hidden name=ccId"+j+" value="+val.ccId+" /></td><td id="+val.level1Id+"Cell2 style=display:none><input type=hidden name=secondeCellType"+j+" value=NONE /><textarea id=secondCell"+j+" name=secondCell"+j+"  rows=2 cols=30 readOnly ></textarea></td><td width=35% id="+val.level1Id+"Cell3 style=display:none><textarea id=thirdCell"+j+" name=thirdCell"+j+" rows=2 cols=50 ></textarea></td></tr>"
						$("#"+id+""+desc+"Tbl").append(k);
						k="";
						
					});
					
					
					
				}
			}
		});
	}
	$(document).on('click', '.deleteRowChef', function() {
     var rowId = $(this).data('rowid');
	  var totalLength = $(this).data('rowid1');
	   var descValues =$(this).data('rowid0');
	   var level1Id =$(this).data('rowid2');
	   var level1Desc =$(this).data('rowid3');
	    $('<div></div>').appendTo('body').html('<div><h5>Are you sure want to remove?</h5></div>').dialog({
			modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
			width: 'auto', resizable: false,
			buttons: {
				Ok: function () {
					 $("#" + rowId + "Row").remove();
					 $("#" + level1Id).remove();
					 $("#" + level1Desc).remove();
					 $("#" + rowId + descValues+"Tbl").remove();
					 $(this).dialog("close");
					//var chiflength=document.getElementById("chiefComplaintTblLen").value;
				    //var tableLength=chiflength-totalLength;
					//var chiflength=document.getElementById("chiefComplaintTblLen").value=tableLength;
				}
			},
			close: function (event, ui) {
				$(this).remove();
			}
		});
	});
	function  getLevel2ChiefComplaints(id,ccdesc,level1Desc,iteration){
		// alert(id+","+ccdesc+","+level1Desc+","+iteration);
		if(document.getElementById(""+id+"CheckBox").checked){
			var desc1 = ccdesc+""+level1Desc;
			desc = desc1.replace(/[^a-zA-Z0-9]/g, '');
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getLevel2ChiefComplaints&ccLevel1Id="+id,
				dataType:"json",
				success: function(data){
					if(data.Results.length){
						$("#"+id+"Cell2").empty();
						$.each(data.Results, function(key,val){	
							if(val.level2Type=="LISTBOX"){
								var temp	=	val.level2Desc;
								var check1	=	temp.split(",");
								k="<input type=hidden name=secondeCellType"+iteration+" value=LISTBOX /><input type=hidden name=level2Id"+iteration+" value="+val.level2Id+" /><select  id=secondCell"+iteration+" name=secondCell"+iteration+" multiple size='5' onchange=appendMultiDataToCell("+iteration+") >";
								for(var i=0;i<check1.length;i++){
									k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
								}
								k = k+"</select>";
								$("#"+id+"Cell2").append(k);
								k="";
								document.getElementById(""+id+"Cell2").style.display = 'table-cell';
								document.getElementById(""+id+"Cell3").style.display = 'table-cell';
							}else if(val.level2Type=="DROPDOWN"){
								var temp	=	val.level2Desc;
								var check1	=	temp.split(",");
								k="<input type=hidden name=secondeCellType"+iteration+" value=DROPDOWN /><input type=hidden name=level2Id"+iteration+" value="+val.level2Id+" /><select  id=secondCell"+iteration+" name=secondCell"+iteration+" onchange=appendDataToCell("+iteration+") > <option value=''>Select</option>";
								for(var i=0;i<check1.length;i++){
									k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
								}
								k = k+"</select>";
								$("#"+id+"Cell2").append(k);
								k="";
								document.getElementById(""+id+"Cell2").style.display = 'table-cell';
								document.getElementById(""+id+"Cell3").style.display = 'table-cell';
							}else if(val.level2Type=="TBANDDD"){//Text box cum Dropdown
								var temp	=	val.level2Desc;
								var check1	=	temp.split(",");
								k="<input type=hidden name=secondeCellType"+iteration+" value=TBANDDD /><input type=hidden name=level2Id"+iteration+" value="+val.level2Id+" /><input type=text id=secondCellText"+iteration+" name=secondCellText"+iteration+" size=5 onblur=appendTextDataToCell("+iteration+") />&nbsp;<select  id=secondCell"+iteration+" name=secondCell"+iteration+" onchange=appendTextDataToCell("+iteration+") > <option value=''>Select</option>";
								for(var i=0;i<check1.length;i++){
									k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
								}
								k = k+"</select>";
								$("#"+id+"Cell2").append(k);
								k="";
								document.getElementById(""+id+"Cell2").style.display = 'table-cell';
								document.getElementById(""+id+"Cell3").style.display = 'table-cell';
							}else if(val.level2Type=="CHECKBOX"){
								
							}
						});
					}else{
						document.getElementById(""+id+"Cell2").style.display = 'table-cell';
						document.getElementById(""+id+"Cell3").style.display = 'table-cell';
					}
				}
			});
			document.getElementById("thirdCell"+iteration).value=document.getElementById(""+id+"Lbl1").innerHTML;
		}else{
			document.getElementById(""+id+"Cell2").style.display = 'none';
			document.getElementById(""+id+"Cell3").style.display = 'none';
		}
		
	}
	function appendDataToCell(iteration){
		if(document.getElementById("secondCell"+iteration).value!=""){
			var arr = document.getElementById("thirdCell"+iteration).value.split('--');
			document.getElementById("thirdCell"+iteration).value = arr[0];
			var desc = document.getElementById("secondCell"+iteration).value;
			document.getElementById("thirdCell"+iteration).value = document.getElementById("thirdCell"+iteration).value+"--"+desc;
		}else{
			var arr = document.getElementById("thirdCell"+iteration).value.split('--');
			document.getElementById("thirdCell"+iteration).value = arr[0];
		}
	}
	function appendMultiDataToCell(iteration){
		if(document.getElementById("secondCell"+iteration).value!=""){
			var arr = document.getElementById("thirdCell"+iteration).value.split('--');
			document.getElementById("thirdCell"+iteration).value = arr[0];
			var x=document.getElementById("secondCell"+iteration);
			desc = "";
			for (var i = 0; i < x.options.length; i++) {
				if(x.options[i].selected ==true){
					if(desc==""){
						desc = x.options[i].text;
					}else{
						desc = desc+", "+x.options[i].text;
					}
				}
			}
			document.getElementById("thirdCell"+iteration).value = document.getElementById("thirdCell"+iteration).value+"--"+desc;
		}else{
			var arr = document.getElementById("thirdCell"+iteration).value.split('--');
			document.getElementById("thirdCell"+iteration).value = arr[0];
		}
	}
	function appendTextDataToCell(iteration){
		var desc = "";
		if(document.getElementById("secondCellText"+iteration).value!=""){
			desc = document.getElementById("secondCellText"+iteration).value;
		}
		if(document.getElementById("secondCell"+iteration).value!=""){
			if(desc!=""){
				desc = desc+" "+document.getElementById("secondCell"+iteration).value
			}else{
				desc = document.getElementById("secondCell"+iteration).value;
			}
		}
		if(desc!=""){
			var arr = document.getElementById("thirdCell"+iteration).value.split('--');
			document.getElementById("thirdCell"+iteration).value = arr[0];
			document.getElementById("thirdCell"+iteration).value = document.getElementById("thirdCell"+iteration).value+"--"+desc;
		}else{
			var arr = document.getElementById("thirdCell"+iteration).value.split('--');
			document.getElementById("thirdCell"+iteration).value = arr[0];
		}
	}
	function getLevelWiseChiefComplaintsWhileLoad(){
		var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		var epdType=document.getElementById('episodeType').value;
		var tatId=document.getElementById('tatId').value;
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getLevelWiseChiefComplaintsForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){// alert(JSON.stringify());
				if(data.Messages.length){
					var j=1;
					var str = "";
					var ccDesc="";
					var ccLevelDesc="";
					document.getElementById('chiefComplaintTblLen').value = data.Messages.length
					
					$.each(data.Messages, function(i,data){
						
						if(data.signOff=="1" || data.signOff=="0"){
							ccDesc = data.ccDesc.replace(/[^a-zA-Z0-9]/g, '');
							if(str=="" || str!=data.ccId){
								str = data.ccId;
								k="<tr id="+data.ccId+"Row><td width=100%><b>"+ccDesc+"</b><table border=1 id="+data.ccId+""+ccDesc+"Tbl width=100% ></table></td></tr>"
								$("#chiefComplaintTbl").append(k);
								k="";
							}
							ccLevelDesc = data.level1Desc.replace(/[^a-zA-Z0-9]/g, '');
							if(data.isLevel1Check=="1"){
								if(data.level2Type=="LISTBOX"){
									k="<tr><td id="+data.level1Id+"Cell1><input id="+data.level1Id+"CheckBox name=firstCell"+j+" type=checkbox checked=true onclick=getLevel2ChiefComplaints("+data.level1Id+",'"+ccDesc+"','"+ccLevelDesc+"',"+j+") />&nbsp;<label id="+data.level1Id+"Lbl1>"+data.level1Desc+" </label><input type=hidden name=firstCellValue"+j+" value="+data.level1Id+" /> <input type=hidden name=patCcId"+j+" value="+data.patCcId+" /> <input type=hidden name=ccId"+j+" value="+data.ccId+" /></td>";
									k=k+"<td id="+data.level1Id+"Cell2 ><input type=hidden name=secondeCellType"+j+" value=LISTBOX /><input type=hidden name=level2Id"+j+" value="+data.level2Id+" />";
									var check1	=	"";
									if(data.level2Value!=null){
										var temp1	= 	data.level2Value;//save data
										check1	=	temp1.split(",");
									}
									var temp2	= data.level2Desc;//level2 data
									var check2	=	temp2.split(",");
									k=k+"<select  id=secondCell"+j+" name=secondCell"+j+" onchange=appendDataToCell("+j+") multiple size='5' >"  ;
									k=k+"<option value=''>Select</option>";
									for(var i=0;i<check2.length;i++){
										if(check1.indexOf(check2[i])>-1){
											k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
										}else{
											k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
										}
									}
									k = k+"</select></td>";
									k=k+"<td width=35% id="+data.level1Id+"Cell3><textarea id=thirdCell"+j+" name=thirdCell"+j+" rows=2 cols=50 >"+data.level3Remarks+"</textarea></td></tr>";                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        
								}else if(data.level2Type=="DROPDOWN"){
									k="<tr><td id="+data.level1Id+"Cell1><input id="+data.level1Id+"CheckBox name=firstCell"+j+" type=checkbox checked=true onclick=getLevel2ChiefComplaints("+data.level1Id+",'"+ccDesc+"','"+ccLevelDesc+"',"+j+") />&nbsp;<label id="+data.level1Id+"Lbl1>"+data.level1Desc+" </label><input type=hidden name=firstCellValue"+j+" value="+data.level1Id+" /> <input type=hidden name=patCcId"+j+" value="+data.patCcId+" /> <input type=hidden name=ccId"+j+" value="+data.ccId+" /></td>";
									k=k+"<td id="+data.level1Id+"Cell2 ><input type=hidden name=secondeCellType"+j+" value=DROPDOWN /><input type=hidden name=level2Id"+j+" value="+data.level2Id+" />";
									var check1	=	"";
									if(data.level2Value!=null){
										var temp1	= 	data.level2Value;//save data
										check1	=	temp1.split(",");
									}
									var temp2	= data.level2Desc;//level2 data
									var check2	=	temp2.split(",");
									k=k+"<select  id=secondCell"+j+" name=secondCell"+j+" onchange=appendDataToCell("+j+")>"  ;
									k=k+"<option value=''>Select</option>";
									for(var i=0;i<check2.length;i++){
										if(check1.indexOf(check2[i])>-1){
											k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
										}else{
											k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
										}
									}
									k = k+"</select></td>";
									k=k+"<td width=35% id="+data.level1Id+"Cell3><textarea id=thirdCell"+j+" name=thirdCell"+j+" rows=2 cols=50 >"+data.level3Remarks+"</textarea></td></tr>";
								}else if(data.level2Type=="TBANDDD"){
									k="<tr><td id="+data.level1Id+"Cell1><input id="+data.level1Id+"CheckBox name=firstCell"+j+" type=checkbox checked=true onclick=getLevel2ChiefComplaints("+data.level1Id+",'"+ccDesc+"','"+ccLevelDesc+"',"+j+") />&nbsp;<label id="+data.level1Id+"Lbl1>"+data.level1Desc+" </label><input type=hidden name=firstCellValue"+j+" value="+data.level1Id+" /> <input type=hidden name=patCcId"+j+" value="+data.patCcId+" /> <input type=hidden name=ccId"+j+" value="+data.ccId+" /></td>";
									k=k+"<td id="+data.level1Id+"Cell2 ><input type=hidden name=secondeCellType"+j+" value=DROPDOWN /><input type=hidden name=level2Id"+j+" value="+data.level2Id+" />";
									k=k+"<input type=text id=secondCellText"+j+" name=secondCellText"+j+" size=5 onblur=appendTextDataToCell("+j+") value="+data.level2Duration+" >&nbsp;"
									var check1	=	"";
									if(data.level2Value!=null){
										var temp1	= 	data.level2Value;//save data
										check1	=	temp1.split(",");
									}
									var temp2	= data.level2Desc;//level2 data
									var check2	=	temp2.split(",");
									k=k+"<select  id=secondCell"+j+" name=secondCell"+j+" onchange=appendTextDataToCell("+j+")>"  ;
									k=k+"<option value=''>Select</option>";
									for(var i=0;i<check2.length;i++){
										if(check1.indexOf(check2[i])>-1){
											k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
										}else{
											k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
										}
									}
									k = k+"</select></td>";
									k=k+"<td width=35% id="+data.level1Id+"Cell3><textarea id=thirdCell"+j+" name=thirdCell"+j+" rows=2 cols=50 >"+data.level3Remarks+"</textarea></td></tr>";
								}else{
									
									k="<tr><td id="+data.level1Id+"Cell1><input id="+data.level1Id+"CheckBox name=firstCell"+j+" type=checkbox checked=true onclick=getLevel2ChiefComplaints("+data.level1Id+",'"+ccDesc+"','"+ccLevelDesc+"',"+j+") />&nbsp;<label id="+data.level1Id+"Lbl1>"+data.level1Desc+"</label> <input type=hidden name=firstCellValue"+j+" value="+data.level1Id+" /> <input type=hidden name=patCcId"+j+" value="+data.patCcId+" /> <input type=hidden name=ccId"+j+" value="+data.ccId+" /></td><td id="+data.level1Id+"Cell2 ><input type=hidden name=secondeCellType"+j+" value=NONE /><textarea id=secondCell"+j+" name=secondCell"+j+"  readOnly rows=2 cols=30 >"+data.level2Value+"</textarea></td><td width=35% id="+data.level1Id+"Cell3><textarea id=thirdCell"+j+" name=thirdCell"+j+" rows=2 cols=50 >"+data.level3Remarks+"</textarea></td></tr>"
								}
							}else{
						
								k="<tr><td id="+data.level1Id+"Cell1><input id="+data.level1Id+"CheckBox name=firstCell"+j+" type=checkbox onclick=getLevel2ChiefComplaints("+data.level1Id+",'"+ccDesc+"','"+ccLevelDesc+"',"+j+") />&nbsp;<label id="+data.level1Id+"Lbl1>"+data.level1Desc+" </label><input type=hidden name=firstCellValue"+j+" value="+data.level1Id+" /> <input type=hidden name=patCcId"+j+" value="+data.patCcId+" /> <input type=hidden name=ccId"+j+" value="+data.ccId+" /></td><td id="+data.level1Id+"Cell2 style=display:none><input type=hidden name=secondeCellType"+j+" value=NONE /><textarea id=secondCell"+j+" name=secondCell"+j+"  readOnly rows=2 cols=30 ></textarea></td><td width=35% id="+data.level1Id+"Cell3 style=display:none><textarea id=thirdCell"+j+" name=thirdCell"+j+" rows=2 cols=50 ></textarea></td></tr>"
							}
							$("#"+data.ccId+""+ccDesc+"Tbl").append(k);
							k="";
							j++;
						}
						
						
						
						if(data.signOff == 1){// Enable  By Anilkumar After the Signoff
							//$('#cheifComplaintsForm').css('pointer-events', 'none');
							//$('#searchChiefComp').css('pointer-events', 'auto');
							//$('#searchHistory').css('pointer-events', 'auto');
							//$('#ExaminationForm').css('pointer-events', 'none');
							//$('#allergyForm').css('pointer-events', 'none');
							//$('#medicalForm').css('pointer-events', 'none');
							//$('#rosForm').css('pointer-events', 'none');
							//$('#generalExaminationForm').css('pointer-events', 'none');
							//$('#diagnosisSaveForm').css('pointer-events', 'none');
							//$('#orderForm').css('pointer-events', 'none');
							//$('#searchOrder').css('pointer-events', 'auto');
							//$('#patServicesDetails').css('pointer-events', 'auto');
							//$('#patOpdDrugsDetails').css('pointer-events', 'auto');
							//$('#patIpdDrugsDetails').css('pointer-events', 'auto');
							//$('#patPhysicianAdviceTbl').css('pointer-events', 'auto');
							//$('#patDietDetails').css('pointer-events', 'auto');
							document.getElementById("mainRecord").disabled	=	true;
							document.getElementById("mainSignOff").disabled	=	true;
						}
						
					});
					
					
				}
				
			}
			
		});
	}
	//Chief Complaints print priview start here
	function getLevelWiseChiefComplaintsForPP(epdId,epdType,tatId){
		
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getLevelWiseChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				console.log("Chief Complaints===="+ JSON.stringify(data));
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.isLevel1Check=="1"){
							if(time!=""){
								if(data.signOff=="1"){document.getElementById('ccRowPP').style="display:table-row";
									addLevelWiseRowToChiefComplaintPP(data);
								}else{document.getElementById('ccRowPP').style="display:table-row";
								addLevelWiseRowToChiefComplaintPP(data);
							}
							}else{document.getElementById('ccRowPP').style="display:table-row";
								addLevelWiseRowToChiefComplaintPP(data);
							}
						}
					});
				}else{
					document.getElementById('ccRowPP').style="display:none";
				}
				//getPatHistPresentIllnessForPP(epdId,epdType,tatId);
			}
		});
		
		
	}
	function addLevelWiseRowToChiefComplaintPP(data){
		var mlastRow=document.getElementById('ccTblPP').rows.length-1;
		var tbl = document.getElementById('ccTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Chief Complaint');
			cell2.appendChild(textNode);
			var cell5 = row.insertCell(2);
			var textNode = document.createTextNode('Level 1');
			cell5.appendChild(textNode);
			var cell51 = row.insertCell(3);
			var textNode = document.createTextNode('Level 2');
			cell51.appendChild(textNode);
			var cell52 = row.insertCell(4);
			var textNode = document.createTextNode('Level 3');
			cell52.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('ccTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'ccCheckPP' + iteration;
			el0.id 		= 	'ccCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			
			var cell2 = row.insertCell(1);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="ccDescPP"+iteration;
			el2.name="ccDescPP"+iteration;
			var textNode = document.createTextNode(data.ccDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="level1DescPP"+iteration;
			el2.name="level1DescPP"+iteration;
			var textNode = document.createTextNode(data.level1Desc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(3);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="level2DescPP"+iteration;
			el2.name="level2DescPP"+iteration;
			var textNode = document.createTextNode(data.level2Duration+" "+data.level2Value);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(4);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="level3DescPP"+iteration;
			el2.name="level3DescPP"+iteration;
			var textNode = document.createTextNode(data.level3Remarks);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
		}
	}
	
	
	//Examination start here
	function getLevelWiseExaminationsForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getLevelWiseExaminationsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				console.log("Examination ===="+ JSON.stringify(data))
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.exmIsLevel1Check=="1"){
							if(time!=""){
								if(data.signOff=="1"){
									document.getElementById('examinationRowPP').style="display:table-row";
									addLevelWiseRowToExaminationPP(data);
								}else{
									document.getElementById('examinationRowPP').style="display:table-row";
								addLevelWiseRowToExaminationPP(data);
							}

							}else{document.getElementById('examinationRowPP').style="display:table-row";
								addLevelWiseRowToExaminationPP(data);
							}
						}
					});
				}else{
					document.getElementById('examinationRowPP').style="display:none";
					//document.getElementById('examinationRowPP1').style="display:none";
				}
				
			}
		});
		
	}
	function addLevelWiseRowToExaminationPP(data){
		var mlastRow=document.getElementById('examinationTblPP').rows.length-1;
		var tbl = document.getElementById('examinationTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Examination');
			cell2.appendChild(textNode);
			var cell5 = row.insertCell(2);
			var textNode = document.createTextNode('Level 1');
			cell5.appendChild(textNode);
			var cell51 = row.insertCell(3);
			var textNode = document.createTextNode('Level 2');
			cell51.appendChild(textNode);
			var cell52 = row.insertCell(4);
			var textNode = document.createTextNode('Level 3');
			cell52.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('examinationTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'exmCheckPP' + iteration;
			el0.id 		= 	'exmCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			
			var cell2 = row.insertCell(1);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="exmDescPP"+iteration;
			el2.name="exmDescPP"+iteration;
			var textNode = document.createTextNode(data.examinationDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="exmLevel1DescPP"+iteration;
			el2.name="exmLevel1DescPP"+iteration;
			var textNode = "";
			if(data.exmLevel1Type=="CHECKBOX"){
				textNode = document.createTextNode(data.exmLevel1Desc);
			}else{
				textNode = document.createTextNode(data.exmLevel1Value);
			}
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(3);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="exmLevel2DescPP"+iteration;
			el2.name="exmLevel2DescPP"+iteration;
			var textNode = document.createTextNode(data.exmLevel2Value);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(4);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="exmLevel3DescPP"+iteration;
			el2.name="exmLevel3DescPP"+iteration;
			var textNode = document.createTextNode(data.exmLevel3Remarks);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
		}
	}
	
	
	
	/* Examination Script Start*/
	function getExaminationBasedOnSpeciality(str,name)	{
		var deptId		=	str;
		fieldName	 			= 	name;		
		xmlHttp					=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url       	 	=   "ajaxAction.do?dispatch=getExaminationBasedOnSpeciality&deptId="+deptId;
			xmlHttp.onreadystatechange	=	stateChangedGeneric;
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
	function addLevelWiseRowToExaminationTable(id,desc1){
		var ccLevelDesc=""
		var j = 0;
		var desc = desc1.replace(/[^a-zA-Z0-9]/g, '');
		$.ajax({
			type: "POST",
			url: "clinicalRecordAjaxAction.do?dispatch=getLevel1Examinations&examinationId="+id,
			dataType:"json",
			success: function(data){
				var tableTotalLength = data.Results.length
				if(data.Results.length){
					j=document.getElementById('examinationTblLen').value;
					document.getElementById('examinationTblLen').value = parseFloat(document.getElementById('examinationTblLen').value)+parseFloat(data.Results.length);
					var k = "<tr id=" + id + "ExaminationRow><td width=100%><b>" + desc1 + "</b><a href='javascript:void(0);' class='deleteRow' data-rowid='" + id + "'   data-rowid1='" + tableTotalLength + "' ><img src=images/delete.png align=right></a><table border=1 id=" + id + "" + desc + "Tbl width=100% ></table></td></tr>";
					$("#examinationTbl").append(k);
					k="";
					$.each(data.Results, function(key,val){	
						j++;
						ccLevelDesc = val.level1Desc.replace(/[^a-zA-Z0-9]/g, '');
						if(val.level1Type=="LISTBOX"){
							var temp	=	val.level1Desc;
							var check1	=	temp.split(",");
							k="<tr><td width=33%  id="+val.level1Id+"ExaminationCell1><input type=hidden name=firstExmCellType"+j+" value=LISTBOX /> <input type=hidden name=examinationId"+j+" value="+val.examinationId+" /> <input type=hidden name=firstExmCellValue"+j+" value="+val.level1Id+" /><select multiple size='5' id=firstExmCell"+j+" name=firstExmCell"+j+" onchange=appendExmMultiDataToThirdCell("+j+",'FirstLevel') > ";
							for(var i=0;i<check1.length;i++){
								k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
							}
							k = k+"</select></td>";
							if(val.isStaticText=="1"){
								k=k+"<td width=33% id="+val.level1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 >"+val.staticText+"</textarea></td>";
							}else{
								k=k+"<td width=33% id="+val.level1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 ></textarea></td>";
							}
							k=k+"<td width=33% id="+val.level1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 ></textarea></td></tr>";
							$("#"+id+""+desc+"Tbl").append(k);
							k="";
						}else if(val.level1Type=="DROPDOWN"){
							var temp	=	val.level1Desc;
							var check1	=	temp.split(",");
							k="<tr><td width=33%  id="+val.level1Id+"ExaminationCell1><input type=hidden name=firstExmCellType"+j+" value=DROPDOWN /><input type=hidden name=examinationId"+j+" value="+val.examinationId+" /> <input type=hidden name=firstExmCellValue"+j+" value="+val.level1Id+" /><select  id=firstExmCell"+j+" name=firstExmCell"+j+" onchange=appendExmDataToThirdCell("+j+",'FirstLevel')  > ";
							for(var i=0;i<check1.length;i++){
								k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
							}
							k = k+"</select></td>";
							if(val.isStaticText=="1"){
								k=k+"<td width=33% id="+val.level1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+" readOnly rows=2 cols=40 >"+val.staticText+"</textarea></td>";
							}else{
								k=k+"<td width=33% id="+val.level1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 ></textarea></td>";
							}
							k=k+"<td width=33% id="+val.level1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 ></textarea></td></tr>";
							$("#"+id+""+desc+"Tbl").append(k);
							k="";
							appendExmDataToThirdCell(j,'FirstLevel')
						}else if(val.level1Type=="TBANDDD"){//Text box cum Dropdown
							
						}else if(val.level1Type=="CHECKBOX"){
							if(id==1036){//Hard code for Glasgow Coma Scale(Special Requirement)
								k="<tr><td><input id="+val.level1Id+"ExamCheckBox  name=firstExmCell"+j+"  type=checkbox checked=true  />&nbsp;<label id="+val.level1Id+"ExamLbl1 >"+val.level1Desc+" </label><input type=hidden name=firstExmCellType"+j+" value=CHECKBOX /><input type=hidden name=examinationId"+j+" value="+val.examinationId+" /><input type=hidden name=firstExmCellValue"+j+" value="+val.level1Id+" /></td>";
							}else{
								k="<tr><td><input id="+val.level1Id+"ExamCheckBox  name=firstExmCell"+j+"  type=checkbox onclick=getLevel2Examinations("+val.level1Id+",'"+ccLevelDesc+"',"+j+") />&nbsp;<label id="+val.level1Id+"ExamLbl1 >"+val.level1Desc+" </label><input type=hidden name=firstExmCellType"+j+" value=CHECKBOX /><input type=hidden name=examinationId"+j+" value="+val.examinationId+" /><input type=hidden name=firstExmCellValue"+j+" value="+val.level1Id+" /></td>";
							}//2nd cell
							if(val.isStaticText=="1"){
								k=k+"<td width=33% id="+val.level1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /> <textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 >"+val.staticText+"</textarea></td>";
							}else{
								k=k+"<td width=33% id="+val.level1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /> <textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 ></textarea></td>";
							}//3rd cell
							if(id==1036){//Hard code for Glasgow Coma Scale(Special Requirement)
								if(val.level1Id==1002){
									k=k+"<td width=33% id="+val.level1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 >E-  M-  V-</textarea></td></tr>";
								}else{
									k=k+"<td width=33% id="+val.level1Id+"ExaminationCell3 ></td></tr>";
								}
							}else{
								k=k+"<td width=33% id="+val.level1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 ></textarea></td></tr>";
							}
							$("#"+id+""+desc+"Tbl").append(k);
							k="";
						}
					});
				}
			}
		});
	}
	function getLevel2Examinations(id,desc1,iteration){
		var desc = desc1.replace(/[^a-zA-Z0-9]/g, '');
		if(document.getElementById(""+id+"ExamCheckBox").checked){
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getLevel2Examinations&examinationLevel1Id="+id,
				dataType:"json",
				success: function(data){
					if(data.Results.length){
						$.each(data.Results, function(key,val){	
							if(val.level2Type=="LISTBOX"){
								$("#"+id+"ExaminationCell2").empty();
								var temp	=	val.level2Desc;
								var check1	=	temp.split(",");
								k="<input type=hidden name=secondExmCellType"+iteration+" value=LISTBOX /><input type=hidden name=secondExmCellValue"+iteration+" value="+val.level2Id+" /><select multiple size='5' id=secondExmCell"+iteration+" name=secondExmCell"+iteration+"  onchange=appendExmMultiDataToThirdCell("+iteration+",'SecondLevel')> ";
								for(var i=0;i<check1.length;i++){
									k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
								}
								k = k+"</select>";
								$("#"+id+"ExaminationCell2").append(k);
								k="";
							}else if(val.level2Type=="DROPDOWN"){
								$("#"+id+"ExaminationCell2").empty();
								var temp	=	val.level2Desc;
								var check1	=	temp.split(",");
								k="<input type=hidden name=secondExmCellType"+iteration+" value=DROPDOWN /><input type=hidden name=secondExmCellValue"+iteration+" value="+val.level2Id+" /><select  id=secondExmCell"+iteration+" name=secondExmCell"+iteration+" onchange=appendExmDataToThirdCell("+iteration+",'SecondLevel') > ";
								for(var i=0;i<check1.length;i++){
									k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
								}
								k = k+"</select>";
								$("#"+id+"ExaminationCell2").append(k);
								k="";
								appendExmDataToThirdCell(iteration,'SecondLevel');
							}else if(val.level2Type=="2TEXTBOXES"){
								$("#"+id+"ExaminationCell2").empty();
								k="<input type=hidden name=secondExmCellType"+iteration+" value=2TEXTBOXES /><input type=hidden name=secondExmCellValue"+iteration+" value="+val.level2Id+" />";
								k=k+"<table id="+val.level2Id+"ExmCell2Tbl ><tr><td>"+val.lable1Name+"&nbsp; <input type=text id=secondExmTxt1"+iteration+" name=secondExmTxt1"+iteration+" onBlur=append1stTxtBoxToThirdCell('"+val.lable1Name+"',"+iteration+") size=6 /> &nbsp;&nbsp; "+val.lable2Name+"&nbsp; <input type=text id=secondExmTxt2"+iteration+" name=secondExmTxt2"+iteration+" onBlur=append2ndTxtBoxToThirdCell('"+val.lable2Name+"',"+iteration+") size=6 /></td></tr></table>";
								$("#"+id+"ExaminationCell2").append(k);
								k="";
								append1stTxtBoxToThirdCell(val.lable1Name,iteration);
								append2ndTxtBoxToThirdCell(val.lable2Name,iteration);
							}else if(val.level2Type=="2DROPDOWNS"){
								$("#"+id+"ExaminationCell2").empty();
								var temp	=	val.level2Desc;
								var check	=	temp.split("/");
								var check1	=	check[0].split(",");
								var check2	=	check[1].split(",");
								k="<input type=hidden name=secondExmCellType"+iteration+" value=2DROPDOWNS /><input type=hidden name=secondExmCellValue"+iteration+" value="+val.level2Id+" />";
								k=k+"<table id="+val.level2Id+"ExmCell2Tbl ><tr><td>"+val.lable1Name+"&nbsp; <select id=secondExmTxt1"+iteration+" name=secondExmTxt1"+iteration+" onchange=append1stTxtBoxToThirdCell('"+val.lable1Name+"',"+iteration+") >";
								for(var i=0;i<check1.length;i++){
									k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
								}
								k=k+"</select>";
								k=k+"&nbsp;&nbsp; "+val.lable2Name+"&nbsp; <select id=secondExmTxt2"+iteration+" name=secondExmTxt2"+iteration+" onchange=append2ndTxtBoxToThirdCell('"+val.lable2Name+"',"+iteration+")>";
								for(var i=0;i<check2.length;i++){
									k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
								}
								k=k+"</select></td></tr></table>";
								$("#"+id+"ExaminationCell2").append(k);
								k="";
								append1stTxtBoxToThirdCell(val.lable1Name,iteration);
								append2ndTxtBoxToThirdCell(val.lable2Name,iteration);
							}
						});
					}
				}
			});
		}else{
			$("#"+id+"ExaminationCell2").empty();
			k="<input type=hidden name=secondExmCellType"+iteration+" value=NONE /><textarea id=secondExmCell"+iteration+" name=secondExmCell"+iteration+"  readOnly rows=2 cols=40 ></textarea>";
			$("#"+id+"ExaminationCell2").append(k);
			k="";
			desc1="";
		}
		//document.getElementById("thirdExmCell"+iteration).value=desc1;
		document.getElementById("thirdExmCell"+iteration).value=document.getElementById(""+id+"ExamLbl1").innerHTML;
	}
	function appendExmMultiDataToThirdCell(iteration,levelType){
		if(levelType=="FirstLevel"){
			if(document.getElementById("firstExmCell"+iteration).value!=""){
				var arr = document.getElementById("thirdExmCell"+iteration).value.split('--');
				var x=document.getElementById("firstExmCell"+iteration);
				desc = "";
				for (var i = 0; i < x.options.length; i++) {
					if(x.options[i].selected ==true){
						if(desc==""){
							desc = x.options[i].text;
						}else{
							desc = desc+", "+x.options[i].text;
						}
					}
				}
				if(arr[1]=="undefined" || arr[1]==undefined){
					document.getElementById("thirdExmCell"+iteration).value = desc;
				}else{
					document.getElementById("thirdExmCell"+iteration).value = desc+"--"+arr[1];
				}
			}else{
				var arr = document.getElementById("thirdExmCell"+iteration).value.split('--');
				document.getElementById("thirdExmCell"+iteration).value = arr[0];
			}
		}else{
			if(document.getElementById("secondExmCell"+iteration).value!=""){
				var arr = document.getElementById("thirdExmCell"+iteration).value.split('--');
				document.getElementById("thirdExmCell"+iteration).value = arr[0];
				var x=document.getElementById("secondExmCell"+iteration);
				desc = "";
				for (var i = 0; i < x.options.length; i++) {
					if(x.options[i].selected ==true){
						if(desc==""){
							desc = x.options[i].text;
						}else{
							desc = desc+", "+x.options[i].text;
						}
					}
				}
				document.getElementById("thirdExmCell"+iteration).value = document.getElementById("thirdExmCell"+iteration).value+"--"+desc;
			}else{
				var arr = document.getElementById("thirdExmCell"+iteration).value.split('--');
				document.getElementById("thirdExmCell"+iteration).value = arr[0];
			}
		}
	}
	function appendExmDataToThirdCell(iteration,levelType){
		if(levelType=="FirstLevel"){
			if(document.getElementById("firstExmCell"+iteration).value!=""){
				var arr = document.getElementById("thirdExmCell"+iteration).value.split('--');
				if(!arr[1]=="undefined" || !arr[1]==undefined){
					document.getElementById("thirdExmCell"+iteration).value = document.getElementById("thirdExmCell"+iteration).value;
				}
			}else{
				var arr = document.getElementById("thirdExmCell"+iteration).value.split('--');
				document.getElementById("thirdExmCell"+iteration).value = arr[0];
			}
		}else{
			if(document.getElementById("secondExmCell"+iteration).value!=""){
				var arr = document.getElementById("thirdExmCell"+iteration).value.split('--');
				document.getElementById("thirdExmCell"+iteration).value = arr[0];
				var desc = document.getElementById("secondExmCell"+iteration).value;
				document.getElementById("thirdExmCell"+iteration).value = document.getElementById("thirdExmCell"+iteration).value+"--"+desc;
			}else{
				var arr = document.getElementById("thirdExmCell"+iteration).value.split('--');
				document.getElementById("thirdExmCell"+iteration).value = arr[0];
			}
		}
		
	}
	function append1stTxtBoxToThirdCell(labelName,iteration){
		if(document.getElementById("secondExmTxt1"+iteration).value!=""){
			var arr = document.getElementById("thirdExmCell"+iteration).value.split(',');
			var arr1 = arr[0].split(':');
			document.getElementById("thirdExmCell"+iteration).value = arr1[0];
			if(arr[1]=="undefined" || arr[1]==undefined){
				document.getElementById("thirdExmCell"+iteration).value = document.getElementById("thirdExmCell"+iteration).value+": "+labelName+"-"+document.getElementById("secondExmTxt1"+iteration).value;
			}else{
				document.getElementById("thirdExmCell"+iteration).value = document.getElementById("thirdExmCell"+iteration).value+": "+labelName+"-"+document.getElementById("secondExmTxt1"+iteration).value+", "+arr[1];
			}
		}else{
			var arr = document.getElementById("thirdExmCell"+iteration).value.split(':');
			document.getElementById("thirdExmCell"+iteration).value = arr[0];
		}
	}
	function append2ndTxtBoxToThirdCell(labelName,iteration){
		if(document.getElementById("secondExmTxt2"+iteration).value!=""){
			var arr = document.getElementById("thirdExmCell"+iteration).value.split(',');
			document.getElementById("thirdExmCell"+iteration).value = arr[0];
			document.getElementById("thirdExmCell"+iteration).value = document.getElementById("thirdExmCell"+iteration).value+", "+labelName+"-"+document.getElementById("secondExmTxt2"+iteration).value;
		}else{
			var arr = document.getElementById("thirdExmCell"+iteration).value.split(',');
			document.getElementById("thirdExmCell"+iteration).value = arr[0];
		}
	}
	// added Anilkumar 
	$(document).on('click', '.deleteRow', function() {
     var rowId = $(this).data('rowid');
	 var totalLength = $(this).data('rowid1');
	$('<div></div>').appendTo('body').html('<div><h5>Are you sure want to remove?</h5></div>').dialog({
			modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
			width: 'auto', resizable: false,
			buttons: {
				Ok: function () {
					 $("#" + rowId + "ExaminationRow").remove();
					$(this).dialog("close");
					
				}
			},
			close: function (event, ui) {
				$(this).remove();
			}
		});
	});
	/* function deleteExaminationRow(id){
		$('<div></div>').appendTo('body').html('<div><h5>Are you sure want to delete?</h5></div>').dialog({
			modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
			width: 'auto', resizable: false,
			buttons: {
				Ok: function () {
					$("#"+id+"ExaminationRow").remove();
					$(this).dialog("close");
				}
			},
			close: function (event, ui) {
				$(this).remove();
			}
		});
	} */
	function getLevelWiseExaminationsWhileLoad(){
	var patId=document.getElementById('patientID').value;
		var epdId=document.getElementById('episodeID').value;
		var epdType=document.getElementById('episodeType').value;
		var tatId=document.getElementById('tatId').value;
		//alert("patId=="+patId+"===epdId=="+epdId+"====epdType===="+epdType+"====tatId===="+tatId);
		$.ajax({
			type: "GET",
			url: "ajaxAction.do?dispatch=getLevelWiseExaminationsForPP&episodeType="+epdType+"&episodeId="+epdId+"&tatId="+tatId,
			dataType:"json",
			success: function(data){

			//	alert("Examination ===="+ JSON.stringify(data));

				if(data.Messages.length){
					var j=1;
					var str = "";
					var id="";
					var desc="";
					var desc1="";
					var ccLevelDesc = "";
					$('#examinationTbl').empty();
					$("#examinationTblLen").val("");
					document.getElementById('examinationTblLen').value = data.Messages.length;
					$.each(data.Messages, function(key,val){
						id=val.examinationId;
						desc1=val.examinationDesc;
						desc = desc1.replace(/[^a-zA-Z0-9]/g, '');
						ccLevelDesc = val.exmLevel1Desc.replace(/[^a-zA-Z0-9]/g, '');
						if(val.signOff=="1" || val.signOff=="0"){
							if(str=="" || str!=val.examinationId){
								str = val.examinationId;
								k="<tr id="+id+"ExaminationRow><td width=100%><b>"+desc1+"</b><table border=1 id="+id+""+desc+"Tbl width=100% ></table></td></tr>"
								$("#examinationTbl").append(k);
								k="";
							}
							if(val.exmIsLevel1Check=="1"){
								if(val.exmLevel1Type=="LISTBOX"){
									var check1	=	"";
									if(val.exmLevel1Value!=null){
										var temp1	= 	val.exmLevel1Value;//saved data
										check1	=	temp1.split(",");
									}
									var temp2	= val.exmLevel1Desc;//level2 data
									var check2	=	temp2.split(",");
									k="<tr><td width=33%  id="+val.exmLevel1Id+"ExaminationCell1><input type=hidden name=patExId"+j+" value="+val.patExmId+" /> <input type=hidden name=firstExmCellType"+j+" value=LISTBOX /> <input type=hidden name=examinationId"+j+" value="+val.examinationId+" /> <input type=hidden name=firstExmCellValue"+j+" value="+val.exmLevel1Id+" /><select multiple size='5' id=firstExmCell"+j+" name=firstExmCell"+j+" onchange=appendExmMultiDataToThirdCell("+j+",'FirstLevel') > ";
									for(var i=0;i<check2.length;i++){
										if(check1.indexOf(check2[i])>-1){
											k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
										}else{
											k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
										}
									}
									k = k+"</select></td>";
									if(val.isStaticText=="1"){
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 >"+val.staticText+"</textarea></td>";
									}else{
										if(val.exmLevel2Id!=""){
											if(val.exmLevel2Type=="LISTBOX"){
												var check11	=	"";
												if(val.exmLevel2Value!=null){
													var temp11	= 	val.exmLevel2Value;//saved data
													check11	=	temp11.split(",");
												}
												var temp22	= val.exmLevel2Desc;//level2 data
												var check22	=	temp22.split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=LISTBOX /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" /><select multiple size='5' id=secondExmCell"+j+" name=secondExmCell"+j+"  onchange=appendExmMultiDataToThirdCell("+j+",'SecondLevel')> ";
												for(var i=0;i<check22.length;i++){
													if(check11.indexOf(check22[i])>-1){
														k=k+"<option selected value='"+check22[i]+"'>"+check22[i]+"</option>";
													}else{
														k=k+"<option value='"+check22[i]+"'>"+check22[i]+"</option>";
													}
												}
												k = k+"</select></td>";
											}else if(val.exmLevel2Type=="DROPDOWN"){
												var check11	=	"";
												if(val.exmLevel2Value!=null){
													var temp11	= 	val.exmLevel2Value;//saved data
													check11	=	temp11.split(",");
												}
												var temp22	= val.exmLevel2Desc;//level2 data
												var check22	=	temp22.split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=DROPDOWN /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" /><select  id=secondExmCell"+j+" name=secondExmCell"+j+"  onchange=appendExmDataToThirdCell("+j+",'SecondLevel')> ";
												for(var i=0;i<check22.length;i++){
													if(check11.indexOf(check22[i])>-1){
														k=k+"<option selected value='"+check22[i]+"'>"+check22[i]+"</option>";
													}else{
														k=k+"<option value='"+check22[i]+"'>"+check22[i]+"</option>";
													}
												}
												k = k+"</select></td>";
												//appendExmDataToThirdCell(iteration,'SecondLevel');
											}else if(val.exmLevel2Type=="2TEXTBOXES"){
												var temp = val.exmLevel2Value.split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=2TEXTBOXES /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" />";
												k=k+"<table id="+val.exmLevel2Id+"ExmCell2Tbl ><tr><td>"+val.exmLevel2Label1+"&nbsp; <input type=text id=secondExmTxt1"+j+" name=secondExmTxt1"+j+" onBlur=append1stTxtBoxToThirdCell('"+val.exmLevel2Label1+"',"+j+") size=6 value="+temp[0]+" /> &nbsp;&nbsp; "+val.exmLevel2Label2+"&nbsp; <input type=text id=secondExmTxt2"+j+" name=secondExmTxt2"+j+" onBlur=append2ndTxtBoxToThirdCell('"+val.exmLevel2Label2+"',"+j+") size=6 value="+temp[1]+" /></td></tr></table>";
												k = k+"</td>";
												//append1stTxtBoxToThirdCell(val.exmLevel2Label1,j);
												//append2ndTxtBoxToThirdCell(val.exmLevel2Label2,j);
											}else if(val.exmLevel2Type=="2DROPDOWNS"){
												var check11	=	"";
												if(val.exmLevel2Value!=null){
													var temp11	= 	val.exmLevel2Value;//saved data
													check11	=	temp11.split(",");
												}
												var temp	= val.exmLevel2Desc;//level2 data
												var check	=	temp.split("/");
												var check1	=	check[0].split(",");
												var check2	=	check[1].split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=2DROPDOWNS /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" />";
												k=k+"<table id="+val.exmLevel2Id+"ExmCell2Tbl ><tr><td>"+val.exmLevel2Label1+"&nbsp; <select id=secondExmTxt1"+j+" name=secondExmTxt1"+j+" onchange=append1stTxtBoxToThirdCell('"+val.exmLevel2Label1+"',"+j+") >";
												for(var i=0;i<check1.length;i++){
													if(check11[0].indexOf(check1[i])>-1){
														k=k+"<option selected value='"+check1[i]+"'>"+check1[i]+"</option>";
													}else{
														k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
													}
												}
												k=k+"</select>";
												k=k+"&nbsp;&nbsp; "+val.exmLevel2Label2+"&nbsp; <select id=secondExmTxt2"+j+" name=secondExmTxt2"+j+" onchange=append2ndTxtBoxToThirdCell('"+val.exmLevel2Label2+"',"+j+")>";
												for(var i=0;i<check2.length;i++){
													if(check11[1].indexOf(check2[i])>-1){
														k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
													}else{
														k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
													}
												}
												k=k+"</select></td></tr></table>";
												k = k+"</td>";
												//append1stTxtBoxToThirdCell(val.exmLevel2Label1,j);
												//append2ndTxtBoxToThirdCell(val.exmLevel2Label2,j);
											}
										}else{
											k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 >"+val.exmLevel2Value+"</textarea></td>";
										}
									}
									k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 >"+val.exmLevel3Remarks+"</textarea></td></tr>";
									$("#"+id+""+desc+"Tbl").append(k);
									k="";
								}else if(val.exmLevel1Type=="DROPDOWN"){
									var check1	=	"";
									if(val.exmLevel1Value!=null){
										var temp1	= 	val.exmLevel1Value;//saved data
										check1	=	temp1.split(",");
									}
									var temp2	= val.exmLevel1Desc;//level1 data
									var check2	=	temp2.split(",");
									k="<tr><td width=33%  id="+val.exmLevel1Id+"ExaminationCell1><input type=hidden name=patExId"+j+" value="+val.patExmId+" /><input type=hidden name=firstExmCellType"+j+" value=DROPDOWN /><input type=hidden name=examinationId"+j+" value="+val.examinationId+" /> <input type=hidden name=firstExmCellValue"+j+" value="+val.exmLevel1Id+" /><select  id=firstExmCell"+j+" name=firstExmCell"+j+" onchange=appendExmDataToThirdCell("+j+",'FirstLevel')  > ";
									for(var i=0;i<check2.length;i++){
										if(check1.indexOf(check2[i])>-1){
											k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
										}else{
											k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
										}
									}
									k = k+"</select></td>";
									if(val.isStaticText=="1"){
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+" readOnly rows=2 cols=40 >"+val.staticText+"</textarea></td>";
									}else{
										if(val.exmLevel2Id!=""){
											if(val.exmLevel2Type=="LISTBOX"){
												var check11	=	"";
												if(val.exmLevel2Value!=null){
													var temp11	= 	val.exmLevel2Value;//saved data
													check11	=	temp11.split(",");
												}
												var temp22	= val.exmLevel2Desc;//level2 data
												var check22	=	temp22.split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=LISTBOX /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" /><select multiple size='5' id=secondExmCell"+j+" name=secondExmCell"+j+"  onchange=appendExmMultiDataToThirdCell("+j+",'SecondLevel')> ";
												for(var i=0;i<check22.length;i++){
													if(check11.indexOf(check22[i])>-1){
														k=k+"<option selected value='"+check22[i]+"'>"+check22[i]+"</option>";
													}else{
														k=k+"<option value='"+check22[i]+"'>"+check22[i]+"</option>";
													}
												}
												k = k+"</select></td>";
											}else if(val.exmLevel2Type=="DROPDOWN"){
												var check11	=	"";
												if(val.exmLevel2Value!=null){
													var temp11	= 	val.exmLevel2Value;//saved data
													check11	=	temp11.split(",");
												}
												var temp22	= val.exmLevel2Desc;//level2 data
												var check22	=	temp22.split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=DROPDOWN /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" /><select id=secondExmCell"+j+" name=secondExmCell"+j+"  onchange=appendExmDataToThirdCell("+j+",'SecondLevel')> ";
												for(var i=0;i<check22.length;i++){
													if(check11.indexOf(check22[i])>-1){
														k=k+"<option selected value='"+check22[i]+"'>"+check22[i]+"</option>";
													}else{
														k=k+"<option value='"+check22[i]+"'>"+check22[i]+"</option>";
													}
												}
												k = k+"</select></td>";
												//appendExmDataToThirdCell(iteration,'SecondLevel');
											}else if(val.exmLevel2Type=="2TEXTBOXES"){
												var temp = val.exmLevel2Value.split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=2TEXTBOXES /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" />";
												k=k+"<table id="+val.exmLevel2Id+"ExmCell2Tbl ><tr><td>"+val.exmLevel2Label1+"&nbsp; <input type=text id=secondExmTxt1"+j+" name=secondExmTxt1"+j+" onBlur=append1stTxtBoxToThirdCell('"+val.exmLevel2Label1+"',"+j+") size=6 value="+temp[0]+" /> &nbsp;&nbsp; "+val.exmLevel2Label2+"&nbsp; <input type=text id=secondExmTxt2"+j+" name=secondExmTxt2"+j+" onBlur=append2ndTxtBoxToThirdCell('"+val.exmLevel2Label2+"',"+j+") size=6 value="+temp[1]+" /></td></tr></table>";
												k = k+"</td>";
												//append1stTxtBoxToThirdCell(val.exmLevel2Label1,j);
												//append2ndTxtBoxToThirdCell(val.exmLevel2Label2,j);
											}else if(val.exmLevel2Type=="2DROPDOWNS"){
												var check11	=	"";
												if(val.exmLevel2Value!=null){
													var temp11	= 	val.exmLevel2Value;//saved data
													check11	=	temp11.split(",");
												}
												var temp	= val.exmLevel2Desc;//level2 data
												var check	=	temp.split("/");
												var check1	=	check[0].split(",");
												var check2	=	check[1].split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=2DROPDOWNS /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" />";
												k=k+"<table id="+val.exmLevel2Id+"ExmCell2Tbl ><tr><td>"+val.exmLevel2Label1+"&nbsp; <select id=secondExmTxt1"+j+" name=secondExmTxt1"+j+" onchange=append1stTxtBoxToThirdCell('"+val.exmLevel2Label1+"',"+j+") >";
												for(var i=0;i<check1.length;i++){
													if(check11[0].indexOf(check1[i])>-1){
														k=k+"<option selected value='"+check1[i]+"'>"+check1[i]+"</option>";
													}else{
														k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
													}
												}
												k=k+"</select>";
												k=k+"&nbsp;&nbsp; "+val.exmLevel2Label2+"&nbsp; <select id=secondExmTxt2"+j+" name=secondExmTxt2"+j+" onchange=append2ndTxtBoxToThirdCell('"+val.exmLevel2Label2+"',"+j+")>";
												for(var i=0;i<check2.length;i++){
													if(check11[1].indexOf(check2[i])>-1){
														k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
													}else{
														k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
													}
												}
												k=k+"</select></td></tr></table>";
												k = k+"</td>";
												//append1stTxtBoxToThirdCell(val.exmLevel2Label1,j);
												//append2ndTxtBoxToThirdCell(val.exmLevel2Label2,j);
											}
										}else{
											k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 >"+val.exmLevel2Value+"</textarea></td>";
										}
									}
									k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 >"+val.exmLevel3Remarks+"</textarea></td></tr>";
									$("#"+id+""+desc+"Tbl").append(k);
									k="";
									appendExmDataToThirdCell(j,'FirstLevel')
								}else if(val.exmLevel1Type=="TBANDDD"){//Text box cum Dropdown
									
								}else if(val.exmLevel1Type=="CHECKBOX"){
									if(val.examinationId==1036){//Hard code for Glasgow Coma Scale(Special Requirement)
										k="<tr><td><input id="+val.exmLevel1Id+"ExamCheckBox  name=firstExmCell"+j+"  type=checkbox checked=true  />&nbsp;"+val.exmLevel1Desc+" <input type=hidden name=patExId"+j+" value="+val.patExmId+" /> <input type=hidden name=firstExmCellType"+j+" value=CHECKBOX /><input type=hidden name=examinationId"+j+" value="+val.examinationId+" /><input type=hidden name=firstExmCellValue"+j+" value="+val.exmLevel1Id+" /></td>";
									}else{
										k="<tr><td><input id="+val.exmLevel1Id+"ExamCheckBox  name=firstExmCell"+j+"  type=checkbox checked=true onclick=getLevel2Examinations("+val.exmLevel1Id+",'"+ccLevelDesc+"',"+j+") />&nbsp;<label id="+val.exmLevel1Id+"ExamLbl1 >"+val.exmLevel1Desc+" </label><input type=hidden name=patExId"+j+" value="+val.patExmId+" /> <input type=hidden name=firstExmCellType"+j+" value=CHECKBOX /><input type=hidden name=examinationId"+j+" value="+val.examinationId+" /><input type=hidden name=firstExmCellValue"+j+" value="+val.exmLevel1Id+" /></td>";
									}
									if(val.isStaticText=="1"){
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /> <textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 >"+val.staticText+"</textarea></td>";
									}else{
										if(val.exmLevel2Id!=""){
											if(val.exmLevel2Type=="LISTBOX"){
												var check11	=	"";
												if(val.exmLevel2Value!=null){
													var temp11	= 	val.exmLevel2Value;//saved data
													check11	=	temp11.split(",");
												}
												var temp22	= val.exmLevel2Desc;//level2 data
												var check22	=	temp22.split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=LISTBOX /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" /><select multiple size='5' id=secondExmCell"+j+" name=secondExmCell"+j+"  onchange=appendExmMultiDataToThirdCell("+j+",'SecondLevel')> ";
												for(var i=0;i<check22.length;i++){
													if(check11.indexOf(check22[i])>-1){
														k=k+"<option selected value='"+check22[i]+"'>"+check22[i]+"</option>";
													}else{
														k=k+"<option value='"+check22[i]+"'>"+check22[i]+"</option>";
													}
												}
												k = k+"</select></td>";
											}else if(val.exmLevel2Type=="DROPDOWN"){
												var check11	=	"";
												if(val.exmLevel2Value!=null){
													var temp11	= 	val.exmLevel2Value;//saved data
													check11	=	temp11.split(",");
												}
												var temp22	= val.exmLevel2Desc;//level2 data
												var check22	=	temp22.split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=DROPDOWN /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" /><select  id=secondExmCell"+j+" name=secondExmCell"+j+"  onchange=appendExmDataToThirdCell("+j+",'SecondLevel')> ";
												for(var i=0;i<check22.length;i++){
													if(check11.indexOf(check22[i])>-1){
														k=k+"<option selected value='"+check22[i]+"'>"+check22[i]+"</option>";
													}else{
														k=k+"<option value='"+check22[i]+"'>"+check22[i]+"</option>";
													}
												}
												k = k+"</select></td>";
												//appendExmDataToThirdCell(iteration,'SecondLevel');
											}else if(val.exmLevel2Type=="2TEXTBOXES"){
												var temp = val.exmLevel2Value.split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=2TEXTBOXES /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" />";
												k=k+"<table id="+val.exmLevel2Id+"ExmCell2Tbl ><tr><td>"+val.exmLevel2Label1+"&nbsp; <input type=text id=secondExmTxt1"+j+" name=secondExmTxt1"+j+" onBlur=append1stTxtBoxToThirdCell('"+val.exmLevel2Label1+"',"+j+") size=6 value="+temp[0]+" /> &nbsp;&nbsp; "+val.exmLevel2Label2+"&nbsp; <input type=text id=secondExmTxt2"+j+" name=secondExmTxt2"+j+" onBlur=append2ndTxtBoxToThirdCell('"+val.exmLevel2Label2+"',"+j+") size=6 value="+temp[1]+" /></td></tr></table>";
												k = k+"</td>";
												//append1stTxtBoxToThirdCell(val.exmLevel2Label1,j);
												//append2ndTxtBoxToThirdCell(val.exmLevel2Label2,j);
											}else if(val.exmLevel2Type=="2DROPDOWNS"){
												var check11	=	"";
												if(val.exmLevel2Value!=null){
													var temp11	= 	val.exmLevel2Value;//saved data
													check11	=	temp11.split(",");
												}
												var temp	= val.exmLevel2Desc;//level2 data
												var check	=	temp.split("/");
												var check1	=	check[0].split(",");
												var check2	=	check[1].split(",");
												k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=2DROPDOWNS /><input type=hidden name=secondExmCellValue"+j+" value="+val.exmLevel2Id+" />";
												k=k+"<table id="+val.exmLevel2Id+"ExmCell2Tbl ><tr><td>"+val.exmLevel2Label1+"&nbsp; <select id=secondExmTxt1"+j+" name=secondExmTxt1"+j+" onchange=append1stTxtBoxToThirdCell('"+val.exmLevel2Label1+"',"+j+") >";
												for(var i=0;i<check1.length;i++){
													if(check11[0].indexOf(check1[i])>-1){
														k=k+"<option selected value='"+check1[i]+"'>"+check1[i]+"</option>";
													}else{
														k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
													}
												}
												k=k+"</select>";
												k=k+"&nbsp;&nbsp; "+val.exmLevel2Label2+"&nbsp; <select id=secondExmTxt2"+j+" name=secondExmTxt2"+j+" onchange=append2ndTxtBoxToThirdCell('"+val.exmLevel2Label2+"',"+j+")>";
												for(var i=0;i<check2.length;i++){
													if(check11[1].indexOf(check2[i])>-1){
														k=k+"<option selected value='"+check2[i]+"'>"+check2[i]+"</option>";
													}else{
														k=k+"<option value='"+check2[i]+"'>"+check2[i]+"</option>";
													}
												}
												k=k+"</select></td></tr></table>";
												k = k+"</td>";
												//append1stTxtBoxToThirdCell(val.exmLevel2Label1,j);
												//append2ndTxtBoxToThirdCell(val.exmLevel2Label2,j);
											}
										}else{
											k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 >"+val.exmLevel2Value+"</textarea></td>";
										}
									}
									if(val.examinationId==1036){//Hard code for Glasgow Coma Scale(Special Requirement)
										if(val.exmLevel1Id==1002){
											k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 >"+val.exmLevel3Remarks+"</textarea></td></tr>";
										}else{
											k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ></td></tr>";
										}
									}else{
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 >"+val.exmLevel3Remarks+"</textarea></td></tr>";
									}
									$("#"+id+""+desc+"Tbl").append(k);
									k="";
								}
							}else{//UnChecked Data
								if(val.exmLevel1Type=="LISTBOX"){
									var temp	=	val.exmLevel1Desc;
									var check1	=	temp.split(",");
									k="<tr><td width=33%  id="+val.exmLevel1Id+"ExaminationCell1><input type=hidden name=patExId"+j+" value="+val.patExmId+" /><input type=hidden name=firstExmCellType"+j+" value=LISTBOX /> <input type=hidden name=examinationId"+j+" value="+val.examinationId+" /> <input type=hidden name=firstExmCellValue"+j+" value="+val.exmLevel1Id+" /><select multiple size='5' id=firstExmCell"+j+" name=firstExmCell"+j+" onchange=appendExmMultiDataToThirdCell("+j+",'FirstLevel') > ";
									for(var i=0;i<check1.length;i++){
										k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
									}
									k = k+"</select></td>";
									if(val.isStaticText=="1"){
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 >"+val.staticText+"</textarea></td>";
									}else{
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 ></textarea></td>";
									}
									k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 ></textarea></td></tr>";
									$("#"+id+""+desc+"Tbl").append(k);
									k="";
									appendExmMultiDataToThirdCell(j,'FirstLevel');
								}else if(val.exmLevel1Type=="DROPDOWN"){
									var temp	=	val.exmLevel1Desc;
									var check1	=	temp.split(",");
									k="<tr><td width=33%  id="+val.exmLevel1Id+"ExaminationCell1><input type=hidden name=patExId"+j+" value="+val.patExmId+" /><input type=hidden name=firstExmCellType"+j+" value=DROPDOWN /><input type=hidden name=examinationId"+j+" value="+val.examinationId+" /> <input type=hidden name=firstExmCellValue"+j+" value="+val.exmLevel1Id+" /><select  id=firstExmCell"+j+" name=firstExmCell"+j+" onchange=appendExmDataToThirdCell("+j+",'FirstLevel')  > ";
									for(var i=0;i<check1.length;i++){
										k=k+"<option value='"+check1[i]+"'>"+check1[i]+"</option>";
									}
									k = k+"</select></td>";
									if(val.isStaticText=="1"){
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+" readOnly rows=2 cols=40 >"+val.staticText+"</textarea></td>";
									}else{
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /><textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 ></textarea></td>";
									}
									k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 ></textarea></td></tr>";
									$("#"+id+""+desc+"Tbl").append(k);
									k="";
									appendExmDataToThirdCell(j,'FirstLevel')
								}else if(val.exmLevel1Type=="TBANDDD"){//Text box cum Dropdown
									
								}else if(val.exmLevel1Type=="CHECKBOX"){
									if(val.examinationId==1036){//Hard code for Glasgow Coma Scale(Special Requirement)
										k="<tr><td><input id="+val.exmLevel1Id+"ExamCheckBox  name=firstExmCell"+j+"  type=checkbox />&nbsp;"+val.exmLevel1Desc+" <input type=hidden name=patExId"+j+" value="+val.patExmId+" /> <input type=hidden name=firstExmCellType"+j+" value=CHECKBOX /><input type=hidden name=examinationId"+j+" value="+val.examinationId+" /><input type=hidden name=firstExmCellValue"+j+" value="+val.exmLevel1Id+" /></td>";
									}else{
										k="<tr><td><input id="+val.exmLevel1Id+"ExamCheckBox  name=firstExmCell"+j+"  type=checkbox onclick=getLevel2Examinations("+val.exmLevel1Id+",'"+ccLevelDesc+"',"+j+") />&nbsp;<label id="+val.exmLevel1Id+"ExamLbl1 >"+val.exmLevel1Desc+" </label><input type=hidden name=patExId"+j+" value="+val.patExmId+" /> <input type=hidden name=firstExmCellType"+j+" value=CHECKBOX /><input type=hidden name=examinationId"+j+" value="+val.examinationId+" /><input type=hidden name=firstExmCellValue"+j+" value="+val.exmLevel1Id+" /></td>";
									}
									if(val.isStaticText=="1"){
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /> <textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 >"+val.staticText+"</textarea></td>";
									}else{
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell2 ><input type=hidden name=secondExmCellType"+j+" value=NONE /> <textarea id=secondExmCell"+j+" name=secondExmCell"+j+"  readOnly rows=2 cols=40 ></textarea></td>";
									}
									if(val.examinationId==1036){//Hard code for Glasgow Coma Scale(Special Requirement)
										if(val.exmLevel1Id==1002){
											k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 ></textarea></td></tr>";
										}else{
											k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ></td></tr>";
										}	
									}else{
										k=k+"<td width=33% id="+val.exmLevel1Id+"ExaminationCell3 ><textarea id=thirdExmCell"+j+" name=thirdExmCell"+j+"  rows=2 cols=40 ></textarea></td></tr>";
									}
									$("#"+id+""+desc+"Tbl").append(k);
									k="";
								}
							}
						}
						j++;
					});
				}
			}
		});
	}
	
	$(function() {
		  // choose target dropdown
		  var select = $('#searchHistory');
		//  alert("abc");
		  select.html(select.find('option').sort(function(x, y) {
		    // to change to descending order switch "<" for ">"
		    return $(x).text() > $(y).text() ? 1 : -1;
		  }));

		  // select default item after sorting (first item)
		  // $('#searchHistory').get(0).selectedIndex = 0;
		   $("#searchHistory option[value='']").attr("selected",true);
		   
		});
		
		//Rahiman code start here
		 function getdataInventoryTbl(data){
			 var dataInventoryStr = '';
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getTreatmentHistory&pId="+document.getElementById('pId').value,
					dataType:"json",
					success: function(dataInventory){
						 if(dataInventory.invList.length){
							var length =dataInventory.invList.length;
							$.each(dataInventory.invList, function(i,dataInventory){
								dataInventoryStr += dataInventory.batchNo+","+dataInventory.ExpDate+","+dataInventory.Stock + "\n";
									return true;
							});
						}
						document.getElementById('dataInventory').innerHTML = dataInventoryStr;
						addRowToDrugsTable(data);
						addRowDataInventory();	//this id(dataInventory) clear funtion 							
					}
				});
			}	
			function addRowDataInventory(){
				document.getElementById('dataInventory').innerHTML = '';	
			}
			function addRowToDrugsTable(data,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,ttt,addedNew,anewdataIp) {
										var epdType=document.getElementById('episodeType').value;
										var mlastRow=document.getElementById('tblDrugs').rows.length-1;
										var aRow1 = document.getElementById('txtRow1'+mlastRow);
										var tbl = document.getElementById('tblDrugs');
										var lastRow = tbl.rows.length;
										var iteration = lastRow;
										var row = tbl.insertRow(lastRow);
										if(lastRow ==0)
											$(row).addClass('hder');
										var flag="flase";
										if(mlastRow==-1){
											var cell0 = row.insertCell(0);
											var textNode = document.createTextNode('S.No.');
											cell0.appendChild(textNode);
											var cell11 = row.insertCell(1);
											var textNode = document.createTextNode('');
											cell11.appendChild(textNode);
var cell11M = row.insertCell(2);
			var textNodeM = document.createTextNode('Repeat Medicine(Check All)');
			var checkAllElement=document.createElement('input');
			checkAllElement.type='checkbox';
			//checkAllElement.disabled='true';
			//checkAllElement.checked='false';
			checkAllElement.id='checkAllMed';
			checkAllElement.name='checkAllMed';
			checkAllElement.onclick=function() {checkAllMed()};
			cell11M.appendChild(textNodeM);
			cell11M.appendChild(checkAllElement);
			
											
											var cell2 = row.insertCell(3);
											var textNode = document.createTextNode('Drugs');
											cell2.appendChild(textNode);
											var cell3 = row.insertCell(4);
											var textNode = document.createTextNode('Generic');
											cell3.appendChild(textNode);
											var cell4 = row.insertCell(5);
											var textNode = document.createTextNode('Category');
											cell4.appendChild(textNode);
											
											
											var cell5 = row.insertCell(6);
											var el55=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Frequency');
											el55.appendChild(textNode);
											el55.appendChild(sp);
											cell5.appendChild(el55);
											var cell10 = row.insertCell(7);
											var textNode = document.createTextNode('Dosage Quantity');
											cell10.appendChild(textNode);
											var cell6 = row.insertCell(8);
											var el66=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Duration (Days)');
											el66.appendChild(textNode);
											el66.appendChild(sp);
											cell6.appendChild(el66);
											
											var cell7TQ = row.insertCell(9);
											var el77TQ=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNodeTQ = document.createTextNode('Total Quantity');
											el77TQ.appendChild(textNodeTQ);
											el77TQ.appendChild(sp);
											cell7TQ.appendChild(el77TQ);
											
											var cell8 = row.insertCell(10);
											var textNode = document.createTextNode('Strength');
											cell8.setAttribute("style","display:none;");
											cell8.appendChild(textNode);
											
											var cell9 = row.insertCell(11);
											var textNode = document.createTextNode('I/E');
											cell9.setAttribute("style","display:none;");
											cell9.appendChild(textNode);
											
											var cell11 = row.insertCell(12);
											//var textNode = document.createTextNode('Dosage Period');
											//cell11.setAttribute("style","min-width: 250px;");
											


								var newRow1 = row.parentNode.insertRow(row.rowIndex + 1);
								var newRow2 = row.parentNode.insertRow(row.rowIndex + 2);

								// Create and append cells to the first new row
								var cell1 = newRow1.insertCell(0);
								cell1.colSpan = 4; // Span across four columns if you want to combine into one large cell
								var textNode1 = document.createTextNode('Dosage Period');
											cell1.setAttribute("style","min-width: 150px;");
								cell1.appendChild(textNode1);

								    var cellMorning = newRow2.insertCell(0);
								    var textNode = document.createTextNode('M');
								    cellMorning.style.fontWeight = 'bold';
								    cellMorning.appendChild(textNode);
											var cellAfterNoon = newRow2.insertCell(1);
								    var textNode = document.createTextNode('A');
								    cellAfterNoon.style.fontWeight = 'bold';
								    cellAfterNoon.appendChild(textNode);
											var cellEven = newRow2.insertCell(2);
								    var textNode = document.createTextNode('E');
								    cellEven.style.fontWeight = 'bold';
								    cellEven.appendChild(textNode);
											var cellNign = newRow2.insertCell(3);
								    var textNode = document.createTextNode('N');
								    cellNign.style.fontWeight = 'bold';
								    cellNign.appendChild(textNode);
								cell11.appendChild(newRow1);
											cell11.appendChild(newRow2);
											
											var cell11D = row.insertCell(13);
											var textNodeD = document.createTextNode('Remarks');
											cell11D.appendChild(textNodeD);
											
											var cell11 = row.insertCell(14);
											var textNode = document.createTextNode('');//Medical Instructions
											cell11.appendChild(textNode);
			
											var cell13 = row.insertCell(15);
											var textNode = document.createTextNode('Build MAR');
											cell13.appendChild(textNode);
											
											var cell12 = row.insertCell(16);
											var textNode = document.createTextNode('Remove');
											cell12.appendChild(textNode);
											
											var iteration = 1;
											var row = tbl.insertRow(1);
											mlastRow=0;
										}
										document.getElementById('drugstablelength').value=iteration;
										if(mlastRow>=0) {
											var cell0 = row.insertCell(0);
											var el0=document.createElement("div");
											el0.id="drugsSno"+iteration;
											el0.name="drugsSno"+iteration;
											var textNode = document.createTextNode(iteration);
											el0.appendChild(textNode);
											cell0.appendChild(el0);
											//create a cell for Favourite
											//checkFavDrug(document.getElementById('drugsID').value,document.getElementById("favUser").value,iteration);
											var cell11 = row.insertCell(1);
											var el11h = document.createElement('input');
											el11h.type = 'hidden';
											el11h.name = 'isFavDrug' + iteration;
											el11h.id = 'isFavDrug' + iteration;
											cell11.appendChild(el11h);
											/*var el11 = document.createElement('img');
											el11.name = 'fav' + iteration;
											el11.id = document.getElementById('drugsID').value;
											if(document.getElementById("favImage").value == "1" ) {
												el11.src="images/favourite_icon.png";
												el11.onclick = function(event){makeUnFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
											} else {
												el11.src="images/unfavourite_icon.png";
												el11.onclick = function(event){makeFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
											}
											cell11.appendChild(el11);	*/

											var cell11M = row.insertCell(2);
											var el11hM = document.createElement('input');
											el11hM.type = 'hidden';
											el11hM.name = 'isMontlyMedicine' + iteration;
											el11hM.id = 'isMontlyMedicine' + iteration;
											cell11M.appendChild(el11hM);
											var el11M = document.createElement('input');
											el11M.type = 'checkbox';
											//el11M.disabled='true';
											el11M.name = 'monthMedicine' + iteration;
											el11M.id =  'monthMedicine' + iteration;
											el11M.onclick = function(event){saveUpdateMonthlyMedicine(data.id,document.getElementById("patientID").value,document.getElementById('dosagePerid'+iteration).value,
											document.getElementById('dsgQty'+iteration).value,document.getElementById('dosages'+iteration).value,document.getElementById('duration'+iteration).value,document.getElementById('durationUom'+iteration).value,
											document.getElementById('medInsts'+iteration).value)};
											cell11M.appendChild(el11M);
											
											// create a new cell  --2
											var cell2 = row.insertCell(3);
											
											var eldh = document.createElement('input');
											eldh.type = 'hidden';
											eldh.name = 'hDeptId' + iteration;
											eldh.id = 'hDeptId' + iteration;
											eldh.value = data.dept;
											
											var elsh = document.createElement('input');
											elsh.type = 'hidden';
											elsh.name = 'hSerGrpId' + iteration;
											elsh.id = 'hSerGrpId' + iteration;
											elsh.value = data.serviceGroup;
											
											var el2h = document.createElement('input');
											el2h.type = 'hidden';
											el2h.name = 'hdrugss' + iteration;
											el2h.id = 'hdrugss' + iteration;
											el2h.value = data.id;
											var el2 = document.createElement('input');
											el2.type = 'text';
											el2.name = 'drugss' + iteration;
											el2.id = 'drugss' + iteration;
											el2.setAttribute('class','input_field_color');
											el2.style="color:black";
											el2.size = 15;
											el2.readonly=true;
											el2.disabled=true;
											el2.value= data.name;
											cell2.appendChild(el2);
											cell2.appendChild(el2h);
											cell2.appendChild(eldh);
											cell2.appendChild(elsh);
											// create a new cell   --3
											var cell3 = row.insertCell(4);
											var el3 = document.createElement('div');
											el3.type = 'text';
											el3.name = 'molecules' + iteration;
											el3.id = 'molecules' + iteration;
											var gene;
											if(data.generic.length>10){
												el3.value = data.generic.substring(0, 10) + '...'; 
												el3.title = data.generic;
											}else{
												el3.value = data.generic;
												el3.title = data.generic;
											}
											var textNode 	= 	document.createTextNode(el3.value);
											el3.appendChild(textNode);
											cell3.appendChild(el3);
											// create a new cell   --4
											var cell4 = row.insertCell(5);
											var el4 = document.createElement('div');
											el4.type = 'text';
											el4.name = 'laboratory' + iteration;
											el4.id = 'laboratory' + iteration;
											var textNode 	= 	document.createTextNode(data.laboratory);
											el4.appendChild(textNode);
											
											
											var el5i = document.createElement('input');
											el5i.name = 'route' + iteration;
											el5i.id = 'route' + iteration;
											el5i.type='hidden';
											
											var el2hF = document.createElement('input');
											el2hF.type = 'hidden';
											el2hF.name = 'formOfDosage' + iteration;
											el2hF.id = 'formOfDosage' + iteration;
											el2hF.value = data.formOfDosage;
											
											cell4.appendChild(el5i);
											cell4.appendChild(el2hF);
											cell4.appendChild(el4);
											
											// create a new cell   --5
											var cell5 = row.insertCell(6);
											var el5 = document.createElement('select');
											el5.name = 'dosages' + iteration;
											el5.id = 'dosages' + iteration;
											el5.setAttribute('class','input_field_color');
											var objOption0 = document.createElement('option') ;
											objOption0.text="Select"; 
											objOption0.value="";
											el5.options.add(objOption0)
											var objOption1 = document.createElement('option') ;
											objOption1.text="OD";
											objOption1.value="OD";
											el5.options.add(objOption1)
											var objOption2 = document.createElement('option') ;
											objOption2.text="BD";
											objOption2.value="BD";
											el5.options.add(objOption2)
											var objOption3 = document.createElement('option') ;
											objOption3.text="TID"; 
											objOption3.value="TD";
											el5.options.add(objOption3)
											var objOption4 = document.createElement('option') ;
											objOption4.text="QID"; 
											objOption4.value="QD";
											el5.options.add(objOption4)
											var objOption5 = document.createElement('option') ;
											objOption5.text="HS"; 
											objOption5.value="HS";
											el5.options.add(objOption5)
											var objOption6 = document.createElement('option') ;
											objOption6.text="SOS"; 
											objOption6.value="SOS";
											el5.options.add(objOption6)
											var objOption7 = document.createElement('option') ;
											objOption7.text="STAT"; 
											objOption7.value="STAT";
											el5.options.add(objOption7)
											if(!(epdType =='ipd' || epdType=='dac' || epdType=='emg')){
												var objOption8 = document.createElement('option') ;
												objOption8.text="As Advised by Dr"; 
												objOption8.value="ADVBYDOC";
												el5.options.add(objOption8)
											}
											el5.onchange = function() { checkDosage(this.value,iteration),getTotalQuantityDynamically(iteration)};
											el5.className	=	"validate[required]";
											cell5.appendChild(el5);
											
											var cell10 = row.insertCell(7);
											var el10 = document.createElement('select');
											el10.name = 'dsgQty' + iteration;
											el10.id = 'dsgQty' + iteration;
											el10.setAttribute('class','input_field_color');
											var objOption2 = document.createElement('option') ;
											objOption2.text="1";
											objOption2.value="1";
											el10.options.add(objOption2)
											var objOption3 = document.createElement('option') ;
											objOption3.text="2";
											objOption3.value="2";
											el10.options.add(objOption3)
											var objOption4 = document.createElement('option') ;
											objOption4.text="3";
											objOption4.value="3";
											el10.options.add(objOption4)
											var objOption5 = document.createElement('option') ;
											objOption5.text="4";
											objOption5.value="4";
											el10.options.add(objOption5)
											var objOption6 = document.createElement('option') ;
											objOption6.text="5";
											objOption6.value="5";
											el10.options.add(objOption6)
											var objOption9 = document.createElement('option') ;
											objOption9.text="1/2"; 
											objOption9.value="0.5";
											el10.options.add(objOption9)
											el10.onchange = function() {getTotalQuantityDynamically(iteration),checkDosage(this.value,iteration)};
											el10.className	=	"validate[required]"
											cell10.appendChild(el10);
											// create a new cell   --7
											var cell7 = row.insertCell(8);
											var el7 = document.createElement('select');
											el7.name = 'duration' + iteration;
											el7.id = 'duration' + iteration;
											el7.setAttribute('class','input_field_color');
											for(i=1;i<=31;i++){
												var objOption0 = document.createElement('option') ;
												objOption0.text=i; 
												objOption0.value=i;
												el7.options.add(objOption0)
											}
											var objOption0 = document.createElement('option') ;
											objOption0.text=35; 
											objOption0.value=35;
											el7.options.add(objOption0)
										var objOption0 = document.createElement('option') ;
											objOption0.text=40; 
											objOption0.value=40;
											el7.options.add(objOption0)
										 var objOption0 = document.createElement('option') ;
											objOption0.text=45; 
											objOption0.value=45;
											el7.options.add(objOption0)
										var objOption0 = document.createElement('option') ;
											objOption0.text=50; 
											objOption0.value=50;
											el7.options.add(objOption0)	
											var objOption0 = document.createElement('option') ;
											objOption0.text=55; 
											objOption0.value=55;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=60; 
											objOption0.value=60;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=65; 
											objOption0.value=65;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=70; 
											objOption0.value=70;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=75; 
											objOption0.value=75;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=80; 
											objOption0.value=80;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=85; 
											objOption0.value=85;
											el7.options.add(objOption0)
											var objOption0 = document.createElement('option') ;
											objOption0.text=90; 
											objOption0.value=90;
											el7.options.add(objOption0)
											el7.onchange = function() { calQuantity(this.value,iteration),getTotalQuantityDynamically(iteration)};
											el7.className	=	"validate[required]";
											cell7.appendChild(el7);
			
											var el6 = document.createElement('input');
											el6.name = 'durationUom' + iteration;
											el6.id = 'durationUom' + iteration;
											el6.type='hidden';
											el6.value="Day(s)";
											cell7.appendChild(el6);
			
											
											var cell8tq = row.insertCell(9);
											var el8tq = document.createElement('input');
											el8tq.type = 'text';
											el8tq.name = 'totalQuantity' + iteration;
											el8tq.id = 'totalQuantity' + iteration;
											el8tq.setAttribute('class','input_field_color');
											el8tq.onblur = function() { getTotalQuantityDynamically(iteration)};
											el8tq.size = 3;
											el8tq.readOnly=true;
											el8tq.className	=	"validate[required]";
											el8tq.addEventListener('input', function(event) {
												var regex = /[^0-9\s]/g;
													this.value = this.value.replace(regex, '');
													if(this.value.length>2){
														this.value=this.value.slice(0, 2);
													}
												});
											cell8tq.appendChild(el8tq);
											
											var cell8 = row.insertCell(10);
											var el8 = document.createElement('input');
											el8.type = 'text';
											el8.name = 'strength' + iteration;
											el8.id = 'strength' + iteration;
											el8.setAttribute('class','input_field_color');
											el8.size = 3;
											el8.value = document.getElementById('strength').value;
											el8.readOnly=true;
											cell8.setAttribute("style","display:none;");
											cell8.appendChild(el8);
											// create a new cell   --10
											var cell9 = row.insertCell(11);
											var el9 = document.createElement('input');
											el9.type = 'text';
											el9.name = 'ie' + iteration;
											el9.id = 'ie' + iteration;
											el9.setAttribute('class','input_field_color');
											el9.size = 3;
											el9.readOnly=true;
											cell9.setAttribute("style","display:none;");
											cell9.appendChild(el9);
											
											var cell10Period = row.insertCell(12);
			
											var fDosage = document.createElement('input');
											fDosage.name = 'fDosage' + iteration;
											fDosage.id = 'fDosage' + iteration;
											fDosage.maxLength  = '5';
											fDosage.setAttribute('class','input_field_color  filedDesign');
											fDosage.onblur  =  function() {getTotQty(iteration)};
											fDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var hyphen1  = document.createTextNode('-');
											var hyphen2  = document.createTextNode('-');
											var hyphen3  = document.createTextNode('-');
											var hyphen4  = document.createTextNode('-');
										
											
											var sDosage = document.createElement('input');
											sDosage.name = 'sDosage' + iteration;
											sDosage.id = 'sDosage' + iteration;
											sDosage.maxLength  = '5';
											sDosage.setAttribute('class','input_field_color filedDesign');
											sDosage.onblur = function() {getTotQty(iteration)};
											sDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var tDosage = document.createElement('input');
											tDosage.name = 'tDosage' + iteration;
											tDosage.id = 'tDosage' + iteration;
											tDosage.maxLength  = '5';
											tDosage.setAttribute('class','input_field_color  filedDesign');
											tDosage.onblur = function() {getTotQty(iteration)};
											tDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var foDosage = document.createElement('input');
											foDosage.name = 'foDosage' + iteration;
											foDosage.id = 'foDosage' + iteration;
											foDosage.maxLength  = '5';
											foDosage.setAttribute('class','input_field_color  filedDesign');
											foDosage.onblur = function() { getTotQty(iteration)};
											foDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var fiDosage = document.createElement('input');
											fiDosage.name = 'fiDosage' + iteration;
											fiDosage.maxLength  = '5';
											fiDosage.id = 'fiDosage' + iteration;
											fiDosage.type='hidden';
											fiDosage.setAttribute('class','input_field_color  filedDesign');
											fiDosage.onblur = function() { getTotQty(iteration)};
											fiDosage.addEventListener('input', function(event) {
												var regex = /[^0-9.\s]/g;
													this.value = this.value.replace(regex, '');
												});
											
											var hideData = document.createElement('input');
											hideData.type = 'text';
											hideData.name = 'dosagePerid' + iteration;
											hideData.id = 'dosagePerid' + iteration;
											hideData.setAttribute('class','input_field_color');
											hideData.readOnly=true;
											hideData.setAttribute("style","display:none;");

											var errorMsg = document.createElement('input');
											errorMsg.type = 'text';
											errorMsg.value = 'Value should be less than 100';
											errorMsg.name = 'errorMsg' + iteration;
											errorMsg.id = 'errorMsg' + iteration;
											errorMsg.setAttribute('class','input_field_color errorMsg');
											errorMsg.readOnly=true;
											errorMsg.setAttribute("style","display:none;");
											
											
											cell10Period.appendChild(fDosage);
											cell10Period.appendChild(hyphen1);
											cell10Period.appendChild(sDosage);
											cell10Period.appendChild(hyphen2);
											cell10Period.appendChild(tDosage);
											cell10Period.appendChild(hyphen3);
											cell10Period.appendChild(foDosage);
											//cell10Period.appendChild(hyphen4);
											cell10Period.appendChild(fiDosage);
											cell10Period.appendChild(errorMsg);
											cell10Period.appendChild(hideData);
											
											
											var cell11 = row.insertCell(13);
											var el11 = document.createElement('textarea');
											el11.name = 'predescription' + iteration;
											el11.id = 'predescription' + iteration;
											el11.maxlength='10';
											el11.style.width ='200px';
											el11.style.height= '27px';
											el11.style.overflow="auto";
											el11.setAttribute('class','input_field_color');
											el11.cols= 8;
											el11.style.overflow="auto";
											el11.onkeyup 	= 	function(){mycharcount(this.value,iteration)};
											el11.addEventListener('input', function(event) {
											var regex = /[^a-zA-Z0-9.,@#$&*()>_:-\s]/g;
												this.value = this.value.replace(regex, '');
											});
											cell11.appendChild(el11);
											
											var cell10medInst		= 	row.insertCell(14);
			var el10m 		= 	document.createElement('input');
			el10m.name 		= 	'medInsts' + iteration;
		    el10m.id 			= 	'medInsts' + iteration;
		    el10m.type='hidden';
			el10m.setAttribute("style","width:150px");
			el10m.setAttribute('class','input_field_color');
			el10m.className	=	'input_field_mdropdown validate[optional]' ;
			var objOption	=	document.createElement('option') ;  
			//alert(monthlyMedMedInsts);
			$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=getDataFromTableObjectAjaxDropdown&tableName=MasterMedicalInstructionTbl",
				dataType:"json",
				success: function(data){
					if(data.Routes.length){
						$.each(data.Routes, function(i,data){
							if(monthlyMedMedInsts!="null" && monthlyMedMedInsts!="" && monthlyMedMedInsts==data.Desc){
								$('#medInsts'+iteration).append($('<option selected value="'+data.Desc+'">'+data.Desc+'</option>'));
							}else{
							 $('#medInsts'+iteration).append($('<option>', { 
								value: data.Desc,
								text : data.Desc 
							}));
							}
						});
					}
				}
			});
			
			cell10medInst.appendChild(el10m);
											
											var cell13 		= 	row.insertCell(15);
											var el13 		= 	document.createElement('input');
											el13.type 		= 	'checkbox';
											el13.name 		= 	'buildMar' + iteration;
											el13.id 		= 	'buildMar' + iteration;
											if(epdType=='ipd' || epdType=='emg' || epdType=='dac' ){
												el13.checked	=	true;
											}
											el13.onclick 	= 	function(){removeTimeValidation(iteration)};
											
											var el11h = document.createElement('input');
											el11h.type = 'hidden';
											el11h.name = 'hQuantity' + iteration;
											el11h.id = 'hQuantity' + iteration;
											
											cell13.appendChild(el13);
											cell13.appendChild(el11h);
											var cell12 = row.insertCell(16);
											var el12 = document.createElement('img');
											el12.name = 'DrugsDel' + iteration;
											el12.id = 'DrugsDel' + iteration;
											el12.src="images/delete.png";
											el12.onclick = function(){deleteRecordFromDrugsTable(iteration)};
											cell12.appendChild(el12);
											
											dynamicTimeForDrug(iteration);
										}
										document.getElementById('drugs').value="";
										document.getElementById('drugs').readOnly=false;
										document.getElementById('drugsID').value="";

										var j=iteration;
		
												if(monthlyMedicine!="null" && monthlyMedicine!="" &&  monthlyMedicine!=undefined){
										
											document.getElementById('monthMedicine'+j).checked='true';
											if(monthlyMedDosagePerid!="null" && monthlyMedDosagePerid!=""){
												document.getElementById('dosagePerid'+j).value=monthlyMedDosagePerid;
											}else{
												document.getElementById('dosagePerid'+j).value='';
											}
											if(monthlyMedDosageQty!="null" && monthlyMedDosageQty!=""){											
												document.getElementById('dsgQty'+j).value=monthlyMedDosageQty; 
											}else{
												document.getElementById('dsgQty'+j).value='';
											}
											
											if(monthlyMedDosages!='null' && monthlyMedDosages!=""){
												
												document.getElementById('dosages'+j).value=monthlyMedDosages;
											}else{
												
												document.getElementById('dosages'+j).value='';
											}
											if(monthlyMedDuration!="null" && monthlyMedDuration!=""){
												document.getElementById('duration'+j).value=monthlyMedDuration;
											}else{
												document.getElementById('duration'+j).value='';
											}
											if(monthlyMedDurationUom!="null" && monthlyMedDurationUom!=""){
												document.getElementById('durationUom'+j).value=monthlyMedDurationUom;
											}else{
												document.getElementById('durationUom'+j).value='';
											}
											if(monthlyMedMedInsts!="null" && monthlyMedMedInsts!=""){
												document.getElementById('medInsts'+j).value=monthlyMedMedInsts;
											}else{
												document.getElementById('medInsts'+j).value='';
											}
											if(monthlyMedDosagePerid!="null" && monthlyMedDosagePerid!=""){
												let  perd=monthlyMedDosagePerid;
                                                const 	perd2=perd.split("-");
												var hyphen1  = document.createTextNode('-');
												var hyphen2  = document.createTextNode('-');
												var hyphen3  = document.createTextNode('-');
												var hyphen4  = document.createTextNode('-');
												if(perd2[0]!=null && perd2[0]!=""){
																$( "#fDosage"+j ).val(perd2[0]);	
																document.getElementById('dosagePerid'+j).value=perd2[0];
														}else{
																$( "#sDosage"+j ).val("");	
													}
												if(perd2[1]!=null && perd2[1]!=""){
															$( "#sDosage"+j ).val(perd2[1]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1];
													}else{
															$( "#sDosage"+j ).val("");	
												}
												if(perd2[2]!=null && perd2[2]!=""){
															$( "#tDosage"+j ).val(perd2[2]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1]+"-"+perd2[2];
													}else{
															$( "#tDosage"+j ).val("");	
												}
												if(perd2[3]!=null && perd2[3]!=""){
															$( "#foDosage"+j ).val(perd2[3]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1]+"-"+perd2[2]+"-"+perd2[3];
													}else{
															$( "#foDosage"+j ).val("");	
												}
												if(perd2[4]!=null && perd2[4]!=""){
															$( "#fiDosage"+j ).val(perd2[4]);	
															document.getElementById('dosagePerid'+j).value=perd2[0]+"-"+perd2[1]+"-"+perd2[2]+"-"+perd2[3]+"-"+perd2[4];
													}else{
															$( "#fiDosage"+j ).val("");	
												}
											}
										}else{
											
											document.getElementById('durationUom'+j).value='Day(s)';
										}
										getTotalQuantityDynamically(j);
									/*if(addedNew!="" && addedNew!="undefined"){
									

										$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=medicationGridAuto&term="+addedNew,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							
							$.each(data.userDetails, function(i,data){
								
										
									$( "#dsgQty"+j ).val(data.dosQuan);	
									$( "#duration"+j ).val(data.duration);	
									$( "#totalQuantity"+j ).val(data.confQty);	
									$( "#medInsts"+j ).val(data.medInst);	

								let  per=data.dosperiod;

									const 	per2=per.split("-");
									var hyphen1  = document.createTextNode('-');
							var hyphen2  = document.createTextNode('-');
							var hyphen3  = document.createTextNode('-');
							var hyphen4  = document.createTextNode('-');
								if(per2[0]!=null && per2[0]!=""){
												$( "#fDosage"+j ).val(per2[0]);	
												document.getElementById('dosagePerid'+j).value=per2[0];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[1]!=null && per2[1]!=""){
												$( "#sDosage"+j ).val(per2[1]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[2]!=null && per2[2]!=""){
												$( "#tDosage"+j ).val(per2[2]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2];
										}else{
												$( "#tDosage"+j ).val("");	
									}
									if(per2[3]!=null && per2[3]!=""){
												$( "#foDosage"+j ).val(per2[3]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3];
										}else{
												$( "#foDosage"+j ).val("");	
									}
									if(per2[4]!=null && per2[4]!=""){
												$( "#fiDosage"+j ).val(per2[4]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3]+"-"+per2[4];
										}else{
												$( "#fiDosage"+j ).val("");	
									}
									
								

						});}}});

}*/
/*if(anewdataIp!="" && anewdataIp!="undefined"){		
										$.ajax({
					type: "GET",
					url: "ajaxAction.do?dispatch=medicationGridAutoIp&term="+anewdataIp,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							
							$.each(data.userDetails, function(i,data){
								console.log(data.frequency);	
								console.log(data.dosQuan);	
								console.log(data.duration);	

								console.log(data.medInst);	
								console.log(data.dosperiod);	
	
									$( "#dsgQty"+j ).val(data.dosQuan);	
									$( "#duration"+j ).val(data.duration);	
									$( "#totalQuantity"+j ).val(data.confQty);	
									$( "#medInsts"+j ).val(data.medInst);	

								let  per=data.dosperiod;

									const 	per2=per.split("-");
									var hyphen1  = document.createTextNode('-');
							var hyphen2  = document.createTextNode('-');
							var hyphen3  = document.createTextNode('-');
							var hyphen4  = document.createTextNode('-');
								if(per2[0]!=null && per2[0]!=""){
												$( "#fDosage"+j ).val(per2[0]);	
												document.getElementById('dosagePerid'+j).value=per2[0];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[1]!=null && per2[1]!=""){
												$( "#sDosage"+j ).val(per2[1]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1];
										}else{
												$( "#sDosage"+j ).val("");	
									}
									if(per2[2]!=null && per2[2]!=""){
												$( "#tDosage"+j ).val(per2[2]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2];
										}else{
												$( "#tDosage"+j ).val("");	
									}
									if(per2[3]!=null && per2[3]!=""){
												$( "#foDosage"+j ).val(per2[3]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3];
										}else{
												$( "#foDosage"+j ).val("");	
									}
									if(per2[4]!=null && per2[4]!=""){
												$( "#fiDosage"+j ).val(per2[4]);	
												document.getElementById('dosagePerid'+j).value=per2[0]+"-"+per2[1]+"-"+per2[2]+"-"+per2[3]+"-"+per2[4];
										}else{
												$( "#fiDosage"+j ).val("");	
									}
										
						});}}});
										
									if(!document.getElementById('monthMedicine'+j).checked){
										$.ajax({
											type: "GET",
											url: "ajaxAction.do?dispatch=getDataFromTableObjectAjaxDropdown&tableName=MonthlyMedicineForPatientTbl&patientId="+document.getElementById('patientID').value+"&drugId="+document.getElementById('hdrugss'+j).value+" ",
											dataType:"json",
											success: function(data){
												if(data.Routes.length){
													$.each(data.Routes, function(i,data){
														if(data!="null" && data!=""){
															$('#monthMedicine'+j).checked=true;
															document.getElementById('monthMedicine'+j).checked=true;
														}
													});
												}
											}
										});
									}

}*/
										if(!document.getElementById('monthMedicine'+j).checked){
											$.ajax({
												type: "GET",
												url: "ajaxAction.do?dispatch=getDataFromTableObjectAjaxDropdown&tableName=MonthlyMedicineForPatientTbl&patientId="+document.getElementById('patientID').value+"&drugId="+document.getElementById('hdrugss'+j).value+" ",
												dataType:"json",
												success: function(data){
													if(data.Routes.length){
														$.each(data.Routes, function(i,data){
															if(data!="null" && data!=""){
																$('#monthMedicine'+j).checked=true;
																document.getElementById('monthMedicine'+j).checked=true;
															}
														});
													}
												}
											});
										}
										$("#orderForm").validationEngine();
									}
									
			//Validation for double quotes,single quotes						
			function checkQuote() {
			if(event.keyCode == 34) {//double quotes
				event.keyCode = 0;
				return false;
			}
			if(event.keyCode == 39) {//single quotes
				event.keyCode = 0;
				return false;
			}
		}
			function getTotalQuantityDynamically(iterValue){
			    var storeId;
				var dosages=0;
				var dosageQty;
				var duration;
				var durationUom;
				var quantityOnHand;
				var totQty;
				var totalQty= document.getElementById("totalQuantity"+iterValue).value;
			//	alert("==totalQty="+totalQty);
				if(document.getElementById("episodeType").value=="opd"){
					    storeId = 0;
		        }else if(document.getElementById("episodeType").value=="ipd"){
				        
				}
				if(document.getElementById('dosages'+iterValue).value!="null" && document.getElementById('dosages'+iterValue).value!="" ){
					
					if(document.getElementById('dosages'+iterValue).value!="ADVBYDOC"){
						$('#predescription'+iterValue).removeClass("input_field_color validate[required]");
						$('#predescription'+iterValue).addClass("input_field_color validate[optional]");
					}else{
						$('#predescription'+iterValue).removeClass("input_field_color validate[optional]");
						$('#predescription'+iterValue).addClass("input_field_color validate[required]");
					}
					if(document.getElementById('dosages'+iterValue).value=="OD"){
						document.getElementById('fDosage'+iterValue).value="";
						document.getElementById('sDosage'+iterValue).value="";
						document.getElementById('tDosage'+iterValue).value="";
						document.getElementById('foDosage'+iterValue).value="";
						document.getElementById('dosagePerid'+iterValue).value="";
						dosages=1;
					}else if(document.getElementById('dosages'+iterValue).value=="BD"){
						dosages=2;
						document.getElementById('fDosage'+iterValue).value="1";
						document.getElementById('sDosage'+iterValue).value="0";
						document.getElementById('tDosage'+iterValue).value="0";
						document.getElementById('foDosage'+iterValue).value="1";
						document.getElementById('dosagePerid'+iterValue).value="1-0-0-1";
					}else if(document.getElementById('dosages'+iterValue).value=="TD"){
						dosages=3;
						document.getElementById('fDosage'+iterValue).value="1";
						document.getElementById('sDosage'+iterValue).value="1";
						document.getElementById('tDosage'+iterValue).value="0";
						document.getElementById('foDosage'+iterValue).value="1";
						document.getElementById('dosagePerid'+iterValue).value="1-1-0-1";
					}else if(document.getElementById('dosages'+iterValue).value=="QD"){
						document.getElementById('fDosage'+iterValue).value="1";
						document.getElementById('sDosage'+iterValue).value="1";
						document.getElementById('tDosage'+iterValue).value="1";
						document.getElementById('foDosage'+iterValue).value="1";
						document.getElementById('dosagePerid'+iterValue).value="1-1-1-1";
						dosages=4;
					}else if(document.getElementById('dosages'+iterValue).value=="HS"){
						
						document.getElementById('fDosage'+iterValue).value="0";
						document.getElementById('sDosage'+iterValue).value="0";
						document.getElementById('tDosage'+iterValue).value="0";
						document.getElementById('foDosage'+iterValue).value="1";
						document.getElementById('dosagePerid'+iterValue).value="0-0-0-1";
						dosages=1;
					}else{
						document.getElementById('fDosage'+iterValue).value="";
						document.getElementById('sDosage'+iterValue).value="";
						document.getElementById('tDosage'+iterValue).value="";
						document.getElementById('foDosage'+iterValue).value="";
						document.getElementById('dosagePerid'+iterValue).value="";
						dosages=1;
					}
				}else{
					document.getElementById('fDosage'+iterValue).value="";
					document.getElementById('sDosage'+iterValue).value="";
					document.getElementById('tDosage'+iterValue).value="";
					document.getElementById('foDosage'+iterValue).value="";
					document.getElementById('dosagePerid'+iterValue).value="";
				}
				  dosageQty=document.getElementById('dsgQty'+iterValue).value;
				duration=document.getElementById('duration'+iterValue).value;
				if(document.getElementById('durationUom'+iterValue).value=="Day(s)"){
					durationUom=1;
				}else if(document.getElementById('durationUom'+iterValue).value=="Week(s)"){
					durationUom=7;
				}else if(document.getElementById('durationUom'+iterValue).value=="Month(s)"){
					durationUom=30;
				}else if(document.getElementById('durationUom'+iterValue).value=="Year(s)"){
					durationUom=365;
				}
				
				if(document.getElementById('formOfDosage'+iterValue).value!="null" && document.getElementById('formOfDosage'+iterValue).value!="" && 
				document.getElementById('dosages'+iterValue).value!="null" && document.getElementById('dosages'+iterValue).value!="" && dosages>0  &&
						(document.getElementById('formOfDosage'+iterValue).value=="Capsule" || document.getElementById('formOfDosage'+iterValue).value=="Tablet"
						|| document.getElementById('formOfDosage'+iterValue).value=="Not Applicable")){
						
						if(dosages>0){
					
							totQty=dosages*dosageQty*duration*durationUom;
							document.getElementById('totalQuantity'+iterValue).value=Math.round(totQty);
						}
				}else{
					//AKT-3 TAB	
					//document.getElementById('totalQuantity'+iterValue).value=1;
					if(document.getElementById('formOfDosage'+iterValue).value!="null" && document.getElementById('formOfDosage'+iterValue).value!="" ){
						//$('#totalQuantity'+iterValue).removeClass("validate[required]");
						//$('#totalQuantity'+iterValue).addClass("validate[optional]");
						if(document.getElementById('formOfDosage'+iterValue).value!="Capsule" && document.getElementById('formOfDosage'+iterValue).value!="Tablet" && document.getElementById('formOfDosage'+iterValue).value!="Not Applicable"){
							
							document.getElementById('totalQuantity'+iterValue).value=1;
							document.getElementById('totalQuantity'+iterValue).readOnly=false;
						//	alert("Hissi"+totalQty);
							if(totalQty!=""){
							}else{
								totalQty = 1;
							}
							document.getElementById('totalQuantity'+iterValue).value=Math.round(totalQty);
						
						}
					}else{
						if(dosages>0){
					
							totQty=dosages*dosageQty*duration*durationUom;
							document.getElementById('totalQuantity'+iterValue).value=Math.round(totQty);
						}
					}
				}
			}
function getTotQty(j){
				
				var quantity1="";var quantity2="";var quantity3="";var quantity4="";
		          if(document.getElementById('fDosage'+j).value!=null && document.getElementById('fDosage'+j).value!=""){
				     quantity1 =  document.getElementById('fDosage'+j).value;
		          }
		          if(document.getElementById('sDosage'+j).value!=null && document.getElementById('sDosage'+j).value!=""){
				     quantity2 =  document.getElementById('sDosage'+j).value;
		          }	
		          if(document.getElementById('tDosage'+j).value!=null && document.getElementById('tDosage'+j).value!=""){	
				     quantity3 =  document.getElementById('tDosage'+j).value;	
		          }	
		          if(document.getElementById('foDosage'+j).value!=null && document.getElementById('foDosage'+j).value!=""){	
				     quantity4 =  document.getElementById('foDosage'+j).value;	
		          }
		          /*if(document.getElementById('fiDosage'+j).value!=null && document.getElementById('fiDosage'+j).value!=""){	 
				     quantity5 =  document.getElementById('fiDosage'+j).value;
		          }*/	
				
				//quantity1						
				if(quantity1 != "" ) {
				
				if(quantity1 <=99.99){
				var FirstFiled1 = quantity1;	
				document.getElementById('errorMsg'+j).style.display="none";
				
				}else{
				
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('fDosage'+j).value = "";	
				
				
				}	
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled1 = "0";
				}else{
				FirstFiled1 = "";
				}
				}				
				
				//quantity2
				if(quantity2 != ""  ) {
				if(quantity2 <=99.99){
				var FirstFiled2 = "-"+quantity2;
				
				document.getElementById('errorMsg'+j).style.display="none";	
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('sDosage'+j).value =""
				}
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled2 ="-0";
				}else{
				FirstFiled2 = "";
				}
				}
				//quantity3
				if(quantity3 != "" ) {
				if(quantity3 <=99.99 ){
				var FirstFiled3 = "-"+quantity3;
				document.getElementById('errorMsg'+j).style.display="none";	
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('tDosage'+j).value = "";
				}
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled3 = "-0";
				}else{
				FirstFiled3 = "";
				}
				}
				//quantity4
				if(quantity4 != "") {
				if(quantity4 <=99.99 ){
				var FirstFiled4 = "-"+quantity4;	
				document.getElementById('errorMsg'+j).style.display="none";
				}else{
				document.getElementById('errorMsg'+j).style.display="table-row";
				document.getElementById('foDosage'+j).value = "";
				}
				}else{
				if(quantity1>0 || quantity2>0 || quantity3>0 || quantity4>0){
				FirstFiled4 = "-0";
				}else{
				FirstFiled4 = "";
				}
				}
					
			if(FirstFiled1==undefined){
				FirstFiled1="0";
			}
			if(FirstFiled2==undefined){
				FirstFiled2="-0";
			}
			if(FirstFiled3==undefined){
				FirstFiled3="-0";
			}
			if(FirstFiled4==undefined){
				FirstFiled4="-0";
			}
			var n = FirstFiled1 + FirstFiled2  + FirstFiled3 + FirstFiled4;
			if(n=="undefined"){
				n="";
			}
			document.getElementById('dosagePerid'+j).value=n;
			return false; 
		}
			function deleteRecordFromDrugsTable(index) {
										document.getElementById('DrugsDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Remove?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('drugstablelength').value;
														document.getElementById("tblDrugs").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('drugsSno' + i).id			=	'drugsSno' + j;
																document.getElementById('drugsSno' + j).name		=	'drugsSno' + j;
																document.getElementById('drugsSno' + j).innerHTML	=	j;
																document.getElementById('isFavDrug'+i).id			=	'isFavDrug' + j;
																document.getElementById('isFavDrug'+j).name			=	'isFavDrug' + j;
																//document.getElementsByName('fav'+i)[0].name			=	'fav' + j;
																document.getElementById('hDeptId'+i).id				=	'hDeptId' + j;
																document.getElementById('hDeptId'+j).name			=	'hDeptId' + j;
																document.getElementById('hSerGrpId'+i).id				=	'hSerGrpId' + j;
																document.getElementById('hSerGrpId'+j).name			=	'hSerGrpId' + j;
																document.getElementById('hdrugss'+i).id				=	'hdrugss' + j;
																document.getElementById('hdrugss'+j).name			=	'hdrugss' + j;
																document.getElementById('drugss'+i).id				=	'drugss' + j;
																document.getElementById('drugss'+j).name			=	'drugss' + j;
																document.getElementById('molecules' + i).id			=	'molecules' + j;
																document.getElementById('molecules' + j).name		=	'molecules' + j;
																document.getElementById('laboratory' + i).id		=	'laboratory' + j;
																document.getElementById('laboratory' + j).name		=	'laboratory' + j;
																document.getElementById('route' + i).id				=	'route' + j;
																document.getElementById('route' + j).name			=	'route' + j;
																document.getElementById('durationUom' + i).id		=	'durationUom' + j;
																document.getElementById('durationUom' + j).name		=	'durationUom' + j;
																document.getElementById('dsgQty' + i).id			=	'dsgQty' + j;
																document.getElementById('dsgQty' + j).name		=	'dsgQty' + j;
																document.getElementById('dsgQty' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
																document.getElementById('duration' + i).id			=	'duration' + j;
																document.getElementById('duration' + j).name		=	'duration' + j;
																document.getElementById('duration' + j).onchange 	= 	function() {calQuantity(this.value,j),getTotalQuantityDynamically(j)};
																document.getElementById('strength' + i).id			=	'strength' + j;
																document.getElementById('strength' + j).name		=	'strength' + j;
																document.getElementById('ie' + i).id				=	'ie' + j;
																document.getElementById('ie' + j).name				=	'ie' + j;
																document.getElementById('dosages' + i).id			=	'dosages' + j;
																document.getElementById('dosages' + j).name			=	'dosages' + j;
																document.getElementById('dosages' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
																document.getElementById('totalQuantity' + i).id			=	'totalQuantity' + j;
																document.getElementById('totalQuantity' + j).name		=	'totalQuantity' + j;
																document.getElementById('totalQuantity' + j).onblur 	= 	function() {getTotalQuantityDynamically(j)};
																document.getElementById('fDosage' + i).id			=	'fDosage' + j;
																document.getElementById('fDosage' + j).name		=	'fDosage' + j;
																document.getElementById('fDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('sDosage' + i).id			=	'sDosage' + j;
																document.getElementById('sDosage' + j).name		=	'sDosage' + j;
																document.getElementById('sDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('tDosage' + i).id			=	'tDosage' + j;
																document.getElementById('tDosage' + j).name		=	'tDosage' + j;
																document.getElementById('tDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('fiDosage' + i).id			=	'fiDosage' + j;
																document.getElementById('fiDosage' + j).name		=	'fiDosage' + j;
																document.getElementById('fiDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('foDosage' + i).id			=	'foDosage' + j;
																document.getElementById('foDosage' + j).name		=	'foDosage' + j;
																document.getElementById('foDosage' + j).onblur 	= 	function() {getTotQty(j)};
																document.getElementById('errorMsg' + i).id			=	'errorMsg' + j;
																document.getElementById('errorMsg' + j).name		=	'errorMsg' + j;
																document.getElementById('predescription' + i).id	=	'predescription' + j;
																document.getElementById('predescription' + j).name	=	'predescription' + j;
																document.getElementById('medInsts' + i).id			=	'medInsts' + j;
																document.getElementById('medInsts' + j).name		=	'medInsts' + j;
																document.getElementById('dosagePerid' + i).id	=	'dosagePerid' + j;
																document.getElementById('dosagePerid' + j).name	=	'dosagePerid' + j;
																document.getElementById('buildMar' + i).id			=	'buildMar' + j;
																document.getElementById('buildMar' + j).name		=	'buildMar' + j;
																document.getElementById('buildMar' + j).onclick 	= 	function() {removeTimeValidation(this.value,j)};
																document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
																document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
																document.getElementById('formOfDosage' + i).id			=	'formOfDosage' + j;
																document.getElementById('formOfDosage' + j).name		=	'formOfDosage' + j;
																document.getElementById('monthMedicine' + i).id			=	'monthMedicine' + j;
									document.getElementById('monthMedicine' + j).name		=	'monthMedicine' + j;
									document.getElementById('monthMedicine' + j).onclick 	= 	function() { saveUpdateMonthlyMedicine(document.getElementById('hdrugss'+j).value,document.getElementById("patientID").value,document.getElementById('dosagePerid'+j).value,document.getElementById('dsgQty'+j).value,document.getElementById('dosages'+j).value,document.getElementById('duration'+j).value,document.getElementById('durationUom'+j).value,document.getElementById('medInsts'+j).value)};
									document.getElementById('isMontlyMedicine' + i).id			=	'isMontlyMedicine' + j;
									document.getElementById('isMontlyMedicine' + j).name		=	'isMontlyMedicine' + j;
																document.getElementById('DrugsDel' + i).id			=	'DrugsDel' + j;
																document.getElementById('DrugsDel' + j).name		=	'DrugsDel' + j;
																document.getElementById('DrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTable(j)};
															}(i));	
														}
														document.getElementById('drugstablelength').value			=	length-1;
														if(document.getElementById('drugstablelength').value == 0) {
															document.getElementById("tblDrugs").deleteRow(0);
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('drugstablelength').value != 0){
														document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
													}
												}
											});
										}
	function addMonthlyMedicine(val) {//alert("=========");
									if(val) {
										var patId = document.getElementById('patientID').value;
										if(patId.length !=0  && patId!='undefined'){
											$.ajax({
												type: "POST",
												url: "ajaxAction.do?dispatch=getMonthlyMedicineList&patientId="+patId,
												dataType:"json",
												success: function(data){
													if(data.Messages.length){
														$.each(data.Messages, function(i,data){
															//patIdFromAjax=data.pcId;
															//alert("Employee Id Already Exists! ");
															
															
															if(data.dosagePerid!="null" && data.dosagePerid!=""){
																//document.getElementById('dosagePerid'+i).value=data.dosagePerid;
																monthlyMedDosagePerid=data.dosagePerid;
															}else{
																monthlyMedDosagePerid='';
															}
															if(data.dosageQty!="null" && data.dosageQty!=""){
																//document.getElementById('dosageQty'+i).value=data.dosageQty;
																monthlyMedDosageQty=data.dosageQty;
															}else{
																monthlyMedDosageQty='';
															}
															//alert(data.dosages);
															if(data.dosages!="null" && data.dosages!=""){
																//document.getElementById('dosages'+i).value=data.dosages;
																monthlyMedDosages=data.dosages;
															}else{
																monthlyMedDosages='';
															}
															if(data.duration!="null" && data.duration!=""){
																//document.getElementById('duration'+i).value=data.duration;
																monthlyMedDuration=data.duration;
															}else{
																monthlyMedDuration='';
															}
															if(data.durationUom!="null" && data.durationUom!=""){
																//document.getElementById('durationUom'+i).value=data.durationUom;
																monthlyMedDurationUom=data.durationUom;
															}else{
																monthlyMedDurationUom='';
															}
															if(data.medInsts!="null" && data.medInsts!=""){
																//document.getElementById('medInsts'+i).value=data.medInsts;
																monthlyMedMedInsts=data.medInsts;
															}else{
																monthlyMedMedInsts='';
															}
															//alert(data.route);
															if(data.route!="null" && data.route!=""){
																//document.getElementById('route'+i).value=data.route;
																monthlyMedMedRoute=data.route;
															}else{
																monthlyMedMedRoute='';
															}
															addElementsFromSearchGrid(data.materialServiceSpId,'MonthlyMedicine',monthlyMedDosagePerid,monthlyMedDosageQty,
															monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,'','');
														});
													}else{
														document.getElementById('monthlyMedAdd').checked=false;
														alert("Repeat Medicine Not Saved For This Patient");
													}
												}
											});
										}
									}else{
										if(!val){
											var i;	
											var	drugstablelength =document.getElementById('drugstablelength').value;
											for(i=drugstablelength;i>=1;i--){
												if(document.getElementById('monthMedicine'+i).checked){
													//alert("Hii");
													deleteRecordFromDrugsTableWithOutYesNo(i);
												}
											}
										}
									}
								}
							function deleteRecordFromDrugsTableWithOutYesNo(index) {
								
								document.getElementById('DrugsDel' + index).onclick			=	"";
								var length  = 	document.getElementById('drugstablelength').value;
								document.getElementById("tblDrugs").deleteRow(index);
								for(var i=index+1;i<=length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('drugsSno' + i).id			=	'drugsSno' + j;
										document.getElementById('drugsSno' + j).name		=	'drugsSno' + j;
										document.getElementById('drugsSno' + j).innerHTML	=	j;
										document.getElementById('isFavDrug'+i).id			=	'isFavDrug' + j;
										document.getElementById('isFavDrug'+j).name			=	'isFavDrug' + j;
										//document.getElementsByName('fav'+i)[0].name			=	'fav' + j;
										document.getElementById('hDeptId'+i).id				=	'hDeptId' + j;
										document.getElementById('hDeptId'+j).name			=	'hDeptId' + j;
										document.getElementById('hSerGrpId'+i).id				=	'hSerGrpId' + j;
										document.getElementById('hSerGrpId'+j).name			=	'hSerGrpId' + j;
										document.getElementById('hdrugss'+i).id				=	'hdrugss' + j;
										document.getElementById('hdrugss'+j).name			=	'hdrugss' + j;
										document.getElementById('drugss'+i).id				=	'drugss' + j;
										document.getElementById('drugss'+j).name			=	'drugss' + j;
										document.getElementById('molecules' + i).id			=	'molecules' + j;
										document.getElementById('molecules' + j).name		=	'molecules' + j;
										document.getElementById('laboratory' + i).id		=	'laboratory' + j;
										document.getElementById('laboratory' + j).name		=	'laboratory' + j;
										document.getElementById('route' + i).id				=	'route' + j;
										document.getElementById('route' + j).name			=	'route' + j;
										document.getElementById('durationUom' + i).id		=	'durationUom' + j;
										document.getElementById('durationUom' + j).name		=	'durationUom' + j;
										document.getElementById('dsgQty' + i).id			=	'dsgQty' + j;
										document.getElementById('dsgQty' + j).name		=	'dsgQty' + j;
										document.getElementById('dsgQty' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
										document.getElementById('duration' + i).id			=	'duration' + j;
										document.getElementById('duration' + j).name		=	'duration' + j;
										document.getElementById('duration' + j).onchange 	= 	function() {calQuantity(this.value,j),getTotalQuantityDynamically(j)};
										document.getElementById('dosages' + i).id			=	'dosages' + j;
										document.getElementById('dosages' + j).name			=	'dosages' + j;
										document.getElementById('dosages' + j).onchange 	= 	function() {getTotalQuantityDynamically(j),checkDosage(this.value,j)};
										document.getElementById('strength' + i).id			=	'strength' + j;
										document.getElementById('strength' + j).name		=	'strength' + j;
										document.getElementById('ie' + i).id				=	'ie' + j;
										document.getElementById('ie' + j).name				=	'ie' + j;
										document.getElementById('buildMar' + i).id			=	'buildMar' + j;
										document.getElementById('buildMar' + j).name		=	'buildMar' + j;
										document.getElementById('buildMar' + j).onclick 	= 	function() {removeTimeValidation(this.value,j)};
										document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
										document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
										document.getElementById('totalQuantity' + i).id			=	'totalQuantity' + j;
										document.getElementById('totalQuantity' + j).name		=	'totalQuantity' + j;
										document.getElementById('totalQuantity' + j).onblur 	= 	function() {getTotalQuantityDynamically(j)};
										document.getElementById('fDosage' + i).id			=	'fDosage' + j;
										document.getElementById('fDosage' + j).name		=	'fDosage' + j;
										document.getElementById('fDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('sDosage' + i).id			=	'sDosage' + j;
										document.getElementById('sDosage' + j).name		=	'sDosage' + j;
										document.getElementById('sDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('tDosage' + i).id			=	'tDosage' + j;
										document.getElementById('tDosage' + j).name		=	'tDosage' + j;
										document.getElementById('tDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('fiDosage' + i).id			=	'fiDosage' + j;
										document.getElementById('fiDosage' + j).name		=	'fiDosage' + j;
										document.getElementById('fiDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('foDosage' + i).id			=	'foDosage' + j;
										document.getElementById('foDosage' + j).name		=	'foDosage' + j;
										document.getElementById('foDosage' + j).onblur 	= 	function() {getTotQty(j)};
										document.getElementById('errorMsg' + i).id			=	'errorMsg' + j;
										document.getElementById('errorMsg' + j).name		=	'errorMsg' + j;
										document.getElementById('predescription' + i).id	=	'predescription' + j;
										document.getElementById('predescription' + j).name	=	'predescription' + j;
										document.getElementById('medInsts' + i).id			=	'medInsts' + j;
										document.getElementById('medInsts' + j).name		=	'medInsts' + j;
										document.getElementById('dosagePerid' + i).id			=	'dosagePerid' + j;
										document.getElementById('dosagePerid' + j).name		=	'dosagePerid' + j;
										document.getElementById('formOfDosage' + i).id			=	'formOfDosage' + j;
										document.getElementById('formOfDosage' + j).name		=	'formOfDosage' + j;
										document.getElementById('monthMedicine' + i).id			=	'monthMedicine' + j;
										document.getElementById('monthMedicine' + j).name		=	'monthMedicine' + j;
										document.getElementById('monthMedicine' + j).onclick 	= 	function() { saveUpdateMonthlyMedicine(document.getElementById('hdrugss'+j).value,document.getElementById("patientID").value,document.getElementById('dosagePerid'+j).value,document.getElementById('dsgQty'+j).value,document.getElementById('dosages'+j).value,document.getElementById('duration'+j).value,document.getElementById('durationUom'+j).value,document.getElementById('medInsts'+j).value)};
										document.getElementById('isMontlyMedicine' + i).id			=	'isMontlyMedicine' + j;
										document.getElementById('isMontlyMedicine' + j).name		=	'isMontlyMedicine' + j;
										document.getElementById('DrugsDel' + i).id			=	'DrugsDel' + j;
										document.getElementById('DrugsDel' + j).name		=	'DrugsDel' + j;
										document.getElementById('DrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTableWithOutYesNo(j)};
									}(i));	
								}
								document.getElementById('drugstablelength').value			=	length-1;
								if(document.getElementById('drugstablelength').value == 0) {
									document.getElementById("tblDrugs").deleteRow(0);
								}
							}
							function addElementsFromSearchGrid(elementId,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp){
								
											//document.getElementById('drugId').value=elementId;
										 				$.ajax({
														type: "GET",
														url: "ajaxAction.do?dispatch=searchDrugs&term="+elementId+"&episodeId=opd",
														dataType:"json",
														 //success:function( event, ui ) {
														success: function(data){
															if(data[0]!="null"){
																
															//alert("--"+data[0].id);	
															//const txt= JSON.stringify(data[0]);
															//const obj = JSON.parse(txt);
															//alert(obj.id);
															document.getElementById('drugsID').value=data[0].id;
																checkDrugForOrder(data[0],monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,
													monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
																
															}
														}
													});
									}
									function saveUpdateMonthlyMedicine(drug,user,dosagePerid,dosageQty,dosages,duration,durationUom,medInsts,route) {
										//alert(drug);
										var drugId			=	drug;
										var userId			=	user;
										fieldName2			= 	drug;
										xmlHttp				=	GetXmlHttpObject();
										if (xmlHttp == null) {
											alert ("Your browser does not support AJAX!");
											return;
										} else {
											var url			=	"ajaxAction.do?dispatch=saveUpdateMonthlyMedicine&drugId="+drugId+"&patientId="+userId+"&dosagePerid="+dosagePerid
											+"&dosageQty="+dosageQty+"&dosages="+dosages+"&duration="+duration+"&durationUom="+durationUom+"&medInsts="+medInsts+"&route="+route;
											xmlHttp.onreadystatechange	=	matChangedForMontlyMedicine;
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
	function matChangedForMontlyMedicine() {
		if (xmlHttp.readyState == 4) {
			var results1		=	xmlHttp.responseText;
			if(results1=="Drug Removed From Repeat Medicine"){
				document.getElementById('checkAllMed').checked=false;
			}
			if(results1 != null && results1 != "") {$('<div></div>').appendTo('body')
			    .html('<div><h6>' + results1 + '</h6></div>')
			    .dialog({
			        modal: true, // Ensures modal behavior (blocks background interaction)
			        title: 'Message',
			        zIndex: 10000, // Dialog stays on top
			        autoOpen: true,
			        width: 'auto',
			        resizable: false,
			        closeOnEscape: false, // Prevents closing with Esc key
			        draggable: false, // Prevent dragging
			        open: function(event, ui) {
			            // Add overlay to block background interaction, but allow modal interaction
			            $("body").append('<div id="dialog-overlay"></div>');
			            $("#dialog-overlay").css({
			                position: "fixed",
			                top: 0,
			                left: 0,
			                width: "100%",
			                height: "100%",
			                background: "rgba(0, 0, 0, 0.5)", // Semi-transparent background
			                zIndex: 9998 // Below the dialog
			            });

			            // Ensure dialog remains interactive (above the overlay)
			            $(".ui-dialog").css("z-index", 10000);

			            // Optionally hide the close button on the dialog (optional)
			            $(".ui-dialog-titlebar-close").hide();
			        },
			        buttons: {
			            OK: function () {
			                $(this).dialog("close"); // Close dialog on OK
			            }
			        },
			        close: function (event, ui) {
			            // Remove overlay and dialog when closing
			            $("#dialog-overlay").remove(); // Remove overlay
			            $(this).remove(); // Remove the dialog itself
			        }
			    });
}
			//document.getElementById(fieldName2).src		=	"images/unfavourite_icon.png";
			//	document.getElementById(fieldName2).onclick	=	function(event){saveUpdateMonthlyMedicine(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	
	var countEquals='';
	function saveUpdateMonthlyMedicineForCheckAll(drug,user,dosagePerid,dosageQty,dosages,duration,durationUom,medInsts,countEs) {

		var drugId			=	drug;
		var userId			=	user;
		fieldName2			= 	drug;
		countEquals			=	countEs;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url			=	"ajaxAction.do?dispatch=saveUpdateMonthlyMedicine&drugId="+drugId+"&patientId="+userId+"&dosagePerid="+dosagePerid
			+"&dosageQty="+dosageQty+"&dosages="+dosages+"&duration="+duration+"&durationUom="+durationUom+"&medInsts="+medInsts;
		xmlHttp.onreadystatechange	=	matChangedForMontlyMedicineForCheckAll;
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
	function matChangedForMontlyMedicineForCheckAll() {
		if (xmlHttp.readyState == 4) {

			var results1		=	xmlHttp.responseText;

			if(countEquals=='End' && results1 != null && results1 != "") {
				$('<div></div>').appendTo('body')
					.html('<div><h6>'+results1+'</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							ok: function () {
								$(this).dialog("close");
							}
						},
						close: function (event, ui) {
							$(this).remove();
						}
					});
			}
			countEquals='';
			//document.getElementById(fieldName2).src		=	"images/unfavourite_icon.png";
			//	document.getElementById(fieldName2).onclick	=	function(event){saveUpdateMonthlyMedicine(event.target.id,document.getElementById("favUser").value)};
			jQuery.unblockUI();			
		}
	}
	function checkAllMed(){
							//alert('Hi'+document.getElementById('checkAllMed').checked);
							
		var tbllen 		= 	document.orderForm.drugstablelength.value;
		var countEquals='';
		var falseRet='false';
		var alertVar=1;
			for (i1=1;i1<=tbllen;i1++){
				if(!document.getElementById('monthMedicine'+i1).checked){
					falseRet='true';
					alertVar=i1;
				}
			}	
		
			for (i=1;i<=tbllen;i++){
				if(i==tbllen || !document.getElementById('monthMedicine'+1).checked  || i==alertVar){
											countEquals='End';
										}
										if(document.getElementById('checkAllMed').checked){
											if(!document.getElementById('monthMedicine'+i).checked){
												saveUpdateMonthlyMedicineForCheckAll(document.getElementById('hdrugss'+i).value,document.getElementById("patientID").value,document.getElementById('dosagePerid'+i).value,
															document.getElementById('dsgQty'+i).value,document.getElementById('dosages'+i).value,document.getElementById('duration'+i).value,document.getElementById('durationUom'+i).value,
															document.getElementById('medInsts'+i).value,countEquals);
											}
											document.getElementById('monthMedicine'+i).checked=true;
										}else{
											document.getElementById('monthMedicine'+i).checked=false;
											//alert(falseRet);
											if(falseRet=='false'){
												saveUpdateMonthlyMedicineForCheckAll(document.getElementById('hdrugss'+i).value,document.getElementById("patientID").value,document.getElementById('dosagePerid'+i).value,
															document.getElementById('dsgQty'+i).value,document.getElementById('dosages'+i).value,document.getElementById('duration'+i).value,document.getElementById('durationUom'+i).value,
															document.getElementById('medInsts'+i).value,countEquals);
											}
										}
										
										
									}
								
							}
	function mycharcount(value,i){
		var maxLength=1000;
		var chrlen=value.length;
		if(chrlen>maxLength){
			 document.getElementById('predescription'+i).value = document.getElementById('predescription'+i).value.substring(0, maxLength);
		}
	}