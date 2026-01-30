<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.PackageGroupTestTbl"%>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.bean.BarCodeInfoVO"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<head>
		<style>
			tr.withPriorityCss{
				background-color:#FFA500;
			}
		</style>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%
			Utility util = Utility.getInstance();
			TokenProcessor tp		=	TokenProcessor.getInstance();
		    tp.saveToken(request);
		%>
			function set(target) {
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
								
			function loadValues() {
		<%		if(request.getAttribute("labList") != null && !request.getAttribute("labList").equals("")) {
					ArrayList	labList	=	(ArrayList)request.getAttribute("labList");
					Iterator serListIt	=	labList.iterator();	
					int ep	 =	1;
					int pe	 =	1;
					int noRd =  0;
					while(serListIt.hasNext()){
						PackageGroupTestTbl labVo		=	(PackageGroupTestTbl)serListIt.next(); 
						String val=	"0";
						if(labVo.getSmpBarcodeId() != null && labVo.getSmpBarcodeId().equals("0")) { noRd = noRd+1;  %>
							addRowOfContainers('<%=val%>','');
							document.getElementById("pendingID").style.display			 =	"table-row";
					<%		if(labVo.getPatientDetailsTbl()!= null) {
					            if(labVo.getPatientDetailsTbl().getPatientStatus()!=null && labVo.getPatientDetailsTbl().getPatientStatus().toString().equalsIgnoreCase("Inactive")){ %>
								   $('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
							       document.getElementById("marque").textContent = "This Patient is Inactive... Remarks:"+'<%=labVo.getPatientDetailsTbl().getRemarks()%>';
					<%	        } %>
					
								document.getElementById("patientId<%=ep%>").value   	 = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
								document.getElementById("patientIdh<%=ep%>").innerHTML   = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
					<%		}if(labVo.getEpisodeDetailsTbl() != null) { 	%>
								document.getElementById("episodeId<%=ep%>").value  		 = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
								document.getElementById("episodeIdh<%=ep%>").innerHTML 	 = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
					<%		}if(labVo.getMasterContainerTypeTbl()!= null) { 	%>
								document.getElementById("containerId<%=ep%>").value	 = 	'<%=labVo.getMasterContainerTypeTbl().getContainerTypeId()%>';
					<%		}if(labVo.getMasterContainerTypeTbl()!= null) { 	
								String container = labVo.getMasterContainerTypeTbl().getContainerTypeDesc().replace("\\", "").replace("\"", "").replace("\'", "");%>
								document.getElementById("conName<%=ep%>").value		 = 	'<%=container%>';
								document.getElementById("conNameh<%=ep%>").innerHTML = 	'<%=container%>';
					<%		}if(labVo.getSmpBarcodeId()!= null) { 	%>
								document.getElementById("barcode<%=ep%>").value		 = 	'<%=labVo.getSmpBarcodeId()%>';
					<%		}if(labVo.getVolumeRequired() != null) { 	%>
								document.getElementById("volume<%=ep%>").value		 = 	'<%=labVo.getVolumeRequired()%>';
								document.getElementById("volumeh<%=ep%>").innerHTML	 = 	'<%=labVo.getVolumeRequired()%>';
					<%		}if(labVo.getOrderId() != null) { 	%>
								document.getElementById("orderId<%=ep%>").value		 = 	'<%=labVo.getOrderId()%>';
								document.getElementById("orderIdh<%=ep%>").innerHTML = 	'<%=labVo.getOrderId()%>';
					<%		}if(labVo.getPatientDetailsTbl()!= null && labVo.getPatientDetailsTbl().getMasterPatientcategoryTbl()!= null && labVo.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!= null) { 	%>
					            document.getElementById("patientCategoryId<%=ep%>").value		 = 	'<%=labVo.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId()%>';
					            document.getElementById("patientCategoryIdh<%=ep%>").innerHTML = 	'<%=labVo.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
		            <%		}
							ep++;
						}else{ %>
							addRowOfCollected('<%=val%>','');
							document.getElementById("colletedID").style.display			 =	"table-row";
					<%		if(labVo.getPatientDetailsTbl()!= null) { 	%>
								document.getElementById("patientIdC<%=pe%>").value   	 = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
								document.getElementById("patientIdhC<%=pe%>").innerHTML   = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
					<%		}if(labVo.getEpisodeDetailsTbl() != null) { 	%>
								document.getElementById("episodeIdC<%=pe%>").value  		 = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
								document.getElementById("episodeIdhC<%=pe%>").innerHTML 	 = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
					<%		}if(labVo.getMasterContainerTypeTbl()!= null) { 	%>
								document.getElementById("containerIdC<%=pe%>").value	 = 	'<%=labVo.getMasterContainerTypeTbl().getContainerTypeId()%>';
					<%		}if(labVo.getMasterContainerTypeTbl()!= null) { 	%>
								document.getElementById("conNameC<%=pe%>").value		 = 	'<%=labVo.getMasterContainerTypeTbl().getContainerTypeDesc()%>';
								document.getElementById("conNamehC<%=pe%>").innerHTML = 	'<%=labVo.getMasterContainerTypeTbl().getContainerTypeDesc()%>';
					<%		}if(labVo.getSmpBarcodeId()!= null) { 	%>
								document.getElementById("barcodeC<%=pe%>").value		 = 	'<%=labVo.getSmpBarcodeId()%>';
								document.getElementById("barcodehC<%=pe%>").innerHTML = 	'<%=labVo.getSmpBarcodeId()%>';
					<%		}if(labVo.getVolumeRequired() != null) { 	%>
								document.getElementById("volumeC<%=pe%>").value		 = 	'<%=labVo.getVolumeRequired()%>';
								document.getElementById("volumehC<%=pe%>").innerHTML	 = 	'<%=labVo.getVolumeRequired()%>';
					<%		}if(labVo.getOrderId() != null) { 	%>
								document.getElementById("orderIdC<%=pe%>").value		 = 	'<%=labVo.getOrderId()%>';
								document.getElementById("orderIdhC<%=pe%>").innerHTML = 	'<%=labVo.getOrderId()%>';
					<%		}if(labVo.getPatientDetailsTbl()!= null && labVo.getPatientDetailsTbl().getMasterPatientcategoryTbl()!= null && labVo.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!= null) { 	%>
		           				document.getElementById("patientCategoryIdC<%=pe%>").value		 = 	'<%=labVo.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId()%>';
		           				document.getElementById("patientCategoryIdhC<%=pe%>").innerHTML = 	'<%=labVo.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
                    <%	    }
							pe++;
						}
					} 
					if(noRd==0){   %> 
						document.getElementById("pendingNowRd").style.display		=	"table-row";
				<%	}
					
				} if(request.getAttribute("detailedList") != null && !request.getAttribute("detailedList").equals("")) {
					ArrayList<EpisodeServiceRenderedTbl>	detailList	=	(ArrayList<EpisodeServiceRenderedTbl>)request.getAttribute("detailedList");
					Iterator detailIt	=	detailList.iterator();	
					int epp	=	1;
					while(detailIt.hasNext()){
						EpisodeServiceRenderedTbl slabVo		=	(EpisodeServiceRenderedTbl)detailIt.next();
						String val=	"0";
						if(slabVo.getPriority() != null && slabVo.getPriority()==(byte)1) { 
							val="1";
						}%>
						orderDetails('<%=val%>');
				<%		if(slabVo.getPatientDetailsTbl()!= null) { 	%>
							document.getElementById("spatientId<%=epp%>").innerHTML   = 	'<%=slabVo.getPatientDetailsTbl().getPatientId()%>';
				<%		}if(slabVo.getEpisodeDetailsTbl() != null) { 	%>
							document.getElementById("sepisodeId<%=epp%>").innerHTML 	 = 	'<%=slabVo.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%		}if(slabVo.getMsMatServiceHeaderSpTbl()!= null) { 	%>
							document.getElementById("sername<%=epp%>").innerHTML		 = 	'<%=slabVo.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
				<%		}if(slabVo.getMasterDepartmentTbl()!= null) { 	%>
							document.getElementById("sdeptname<%=epp%>").innerHTML	 = 	'<%=slabVo.getMasterDepartmentTbl().getDepartmentDesc()%>';
				<%		}if(slabVo.getOrderId() != null) { 	%>
							document.getElementById("sorder<%=epp%>").innerHTML		 = 	'<%=slabVo.getOrderId()%>';
				<%		}if(slabVo.getServicePrice() != null) {	%>
							document.getElementById("pService<%=epp%>").innerHTML		 = 	'<%=slabVo.getServicePrice()%>';
				<%		}if(slabVo.getPatientDetailsTbl()!= null && slabVo.getPatientDetailsTbl().getMasterPatientcategoryTbl()!= null && slabVo.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!= null) { 	%>
				            document.getElementById("spatientCategory<%=epp%>").innerHTML   = 	'<%=slabVo.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
	            <%		}
						epp++;
					}
				} %>
			}
			
			 $(document).ready(function() {
                                var popups = [];
                                $("#saveForm").validationEngine({autoHidePrompt: true, autoHideDelay: 3000, fadeDuration: 0.3});

                                <% 
                                if (request.getAttribute("barcodeList") != null) {
                                        ArrayList<BarCodeInfoVO> barcodeList = (ArrayList<BarCodeInfoVO>) request.getAttribute("barcodeList");
                                        int index = 0;
                                        for (BarCodeInfoVO barVo : barcodeList) {
                                                String barCodeId = barVo.getBarCodeId() != null ? barVo.getBarCodeId() : "";
                                                String orderId = barVo.getOrderId() != null ? barVo.getOrderId() : "";
                                                String episodeId = barVo.getEpisodId() != null ? barVo.getEpisodId() : "";
                                                String containerName = barVo.getContainerName() != null ? barVo.getContainerName() : "";
                                                String url = "labBarcodePrint.jsp?barCodeId=" + barCodeId + "&orderId=" + orderId + "&episodeId=" + episodeId + "&containerName=" + containerName;
                                %>
                                        setTimeout(function() {
                                                var url = '<%=url%>';
                                                popups.push(window.open(url, '', 'width=200,height=100'));
                                        }, <%= index * 2000%>); // Delay each popup by 1 second (1000ms)
                                <% 
                                                index++;
                                        }
                                } 
                                %>

                                <% if (request.getAttribute("status") != null) {
                                        String status = (String) request.getAttribute("status"); %>
                                        jQuery.blockUI({
                                                theme: true,
                                                title: 'Lab Sample Collection',
                                                message: '<%=status%>',
                                                timeout: 2000
                                        });
                                <% } %>

                                loadValues();
                        });
			
			function addRowOfContainers(val,colr) {
				var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('containerDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					var textNode1 = document.createTextNode('Check');
					cell1.appendChild(textNode1);
					
					//var cell2 = row.insertCell(1);
					//var textNode2 = document.createTextNode('Color');
					//cell2.appendChild(textNode2);
					
					var cell2 = row.insertCell(1);
					var textNode2 = document.createTextNode('Patient ID');
					cell2.appendChild(textNode2);
					
					var cell3 = row.insertCell(2);
					var textNode3 = document.createTextNode('Encounter ID');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(3);
					var textNode4 = document.createTextNode('Order ID');
					cell4.appendChild(textNode4);
					
					var cell5 = row.insertCell(4);
					var textNode5 = document.createTextNode('Patient Category');
					cell5.appendChild(textNode5);
					
					var cell6 = row.insertCell(5);
					var textNode6 = document.createTextNode('Container Name');
					cell6.appendChild(textNode6);
					
					var cell7 = row.insertCell(6);
					var textNode7 = document.createTextNode('Volume');
					cell7.appendChild(textNode7);
					
					var cell8 = row.insertCell(7);
					var textNode8 = document.createTextNode('Collection Site');
					cell8.appendChild(textNode8);
					
					var cell9 = row.insertCell(8);
					var textNode9 = document.createTextNode('Collection Route');
					cell9.appendChild(textNode9);
					
					var cell10 = row.insertCell(9);
					var textNode10 = document.createTextNode('Sample Collect Remarks');
					cell10.appendChild(textNode10);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('containerDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					if(val == '1'){
						$(row).addClass('withPriorityCss');
					}
					var cell11 		= 	row.insertCell(0);
					var el111 		= 	document.createElement('input');
					el111.type 		= 	'checkbox';
					el111.name 		= 	'labcheckID' + iteration;
					el111.id 		= 	'labcheckID' + iteration;
					cell11.appendChild(el111);
					
					//var cell1 		= 	row.insertCell(1);
					//var el18 		= 	document.createElement('div');
					//el18.id			= colr;					
					//cell1.appendChild(el18);
					
					
					var cell1 		= 	row.insertCell(1);
					var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'patientId' + iteration;
					el11.id 		= 	'patientId' + iteration;
					el11.size		=	13;
					cell1.appendChild(el11);
					
					var el11h 		= 	document.createElement('label');
					el11h.name 		= 	'patientIdh' + iteration;
					el11h.id 		= 	'patientIdh' + iteration;
					cell1.appendChild(el11h);
					
					var cell3 		= 	row.insertCell(2);
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'episodeId' + iteration;
					el13.id 		= 	'episodeId' + iteration;
					el13.size		=	13;
					cell3.appendChild(el13);
					
					var el13h    	= 	document.createElement('label');
					el13h.name 		= 	'episodeIdh' + iteration;
					el13h.id 		= 	'episodeIdh' + iteration;
					cell3.appendChild(el13h);
					
					var cell31 		= 	row.insertCell(3);
					var el131 		= 	document.createElement('input');
					el131.type 		= 	'hidden';
					el131.name 		= 	'orderId' + iteration;
					el131.id 		= 	'orderId' + iteration;
					el131.size		=	13;
					cell31.appendChild(el131);
					
					var el132h    	= 	document.createElement('label');
					el132h.name 	= 	'orderIdh' + iteration;
					el132h.id 		= 	'orderIdh' + iteration;
					cell31.appendChild(el132h);
					
					var cell32 		= 	row.insertCell(4);
					var el132 		= 	document.createElement('input');
					el132.type 		= 	'hidden';
					el132.name 		= 	'patientCategoryId' + iteration;
					el132.id 		= 	'patientCategoryId' + iteration;
					el132.size		=	13;
					cell32.appendChild(el132);
					
					var el132h1   	= 	document.createElement('label');
					el132h1.name 	= 	'patientCategoryIdh' + iteration;
					el132h1.id 		= 	'patientCategoryIdh' + iteration;
					cell32.appendChild(el132h1);
					
					var cell4 		= 	row.insertCell(5);
					cell4.setAttribute('bgColor',colr);
					var el14 		= 	document.createElement('input');
					el14.type 		= 	'hidden';
					el14.name 		= 	'conName' + iteration;
					el14.id 		= 	'conName' + iteration;
					cell4.appendChild(el14);
					
					var el14h    	= 	document.createElement('label');
					el14h.name 		= 	'conNameh' + iteration;
					el14h.id 		= 	'conNameh' + iteration;
					cell4.appendChild(el14h);
					
					var el15 		= 	document.createElement('input');
					el15.type 		= 	'hidden';
					el15.name 		= 	'containerId' + iteration;
					el15.id 		= 	'containerId' + iteration;
					el15.size		=	5;
					cell4.appendChild(el15);
					
					var cell8 		= 	row.insertCell(6);
					var el18 		= 	document.createElement('input');
					el18.type 		= 	'hidden';
					el18.name 		= 	'volume' + iteration;
					el18.id 		= 	'volume' + iteration;
					el18.size		=	6;
					cell8.appendChild(el18);
					
					var el18h    	= 	document.createElement('label');
					el18h.name 		= 	'volumeh' + iteration;
					el18h.id 		= 	'volumeh' + iteration;
					cell8.appendChild(el18h);
					
					var el19 		= 	document.createElement('input');
					el19.type 		= 	'hidden';
					el19.name 		= 	'barcode' + iteration;
					el19.id 		= 	'barcode' + iteration;
					cell8.appendChild(el19);
					
					var cell22 		= 	row.insertCell(7);
					var el22 		= 	document.createElement('SELECT') ;
					el22.name 		= 	'collectionSite' + iteration;
					el22.id 		= 	'collectionSite' + iteration;
					el22.className	=	'input_field_sdropdown';
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el22.options.add(objOption) 
					
					var cell77 		= 	row.insertCell(8);
					var el77 		= 	document.createElement('input');
					el77.type 		= 	'text';
					el77.name 		= 	'samplecollectremarks' + iteration;
					el77.id 		= 	'samplecollectremarks' + iteration;
					el77.maxLength  =   100;
					el77.onkeypress = function(){return checkQuote(this.value, 'onkeypress', iteration)};
					el77.onchange = function(){ checkQuote(this.value, 'onchange', iteration)};
					cell77.appendChild(el77);
					
					var el77h    	= 	document.createElement('text');
					el77h.name 	    = 	'samplecollectremarksh' + iteration;
					el77h.id 		= 	'samplecollectremarksdh' + iteration;
					cell77.appendChild(el77h);
					
		<% 			try {
						Hashtable ht			=	 util.getCollectionSite();
						ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
						int id					=	0; 
						String desc				=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 					= 	Integer.parseInt(listOfIds.get(i).toString());
							desc 				= 	ht.get(id).toString();	%>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el22.options.add(objOption1);
			<%	
						}
					} catch (Exception ex) {
						ex.printStackTrace();
					}	%>
					cell22.appendChild(el22); 
					
					var cell23 		= 	row.insertCell(8);
					var el23 		= 	document.createElement('SELECT') ;
					el23.name 		= 	'collectionRoute' + iteration;
					el23.id 		= 	'collectionRoute' + iteration;
					el23.className	=	'input_field_sdropdown';
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el23.options.add(objOption) 
		<% 			try {
						Hashtable ht			=	 util.getCollectionRoute();
						ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
						int id					=	0; 
						String desc				=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 					= 	Integer.parseInt(listOfIds.get(i).toString());
							desc 				= 	ht.get(id).toString();	%>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el23.options.add(objOption1);
			<%	
						}
					} catch (Exception ex) {
						ex.printStackTrace();
					}	%>
					cell23.appendChild(el23); 
				}
			}
			function checkQuote(val, method, it) {
				if(event.keyCode == 13) {//Enter
	                event.keyCode = 0;
	                return false;
                }
				if(event.keyCode == 34 || event.keyCode == 39) {//double quotes //single quotes
					event.keyCode = 0;
					return false;
				}
				if(event.keyCode == 27 || event.keyCode == 92 ||event.keyCode == 124) {//escape,pipe,backslash
					event.keyCode = 0;
					return false;
				}
				if(method == 'onchange'){
					
					if(val.includes("'") || val.includes("|") || val.includes("\"") || val.includes("\\") || val.includes("'")){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Lab Sample Collection', 
							message:  'Entred special characters are not allowed', 
							timeout:   2000 
						});
						document.getElementById('samplecollectremarks'+it).value = "";
					}
				}	
			}
			function addRowOfCollected(val,colr) {
				var mlastRow=document.getElementById('containerDetailsColletedTbl').rows.length-1;
				var tbl = document.getElementById('containerDetailsColletedTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					var textNode1 = document.createTextNode('Check');
					cell1.appendChild(textNode1);
					
					//var cell2 = row.insertCell(1);
					//var textNode2 = document.createTextNode('Color');
					//cell2.appendChild(textNode2);
					
					var cell2 = row.insertCell(1);
					var textNode2 = document.createTextNode('PatientID');
					cell2.appendChild(textNode2);
					
					var cell3 = row.insertCell(2);
					var textNode3 = document.createTextNode('EncounterID');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(3);
					var textNode4 = document.createTextNode('OrderID');
					cell4.appendChild(textNode4);
					
					var cell5 = row.insertCell(4);
					var textNode5 = document.createTextNode('Patient Category');
					cell5.appendChild(textNode5);
					
					var cell6 = row.insertCell(5);
					var textNode6 = document.createTextNode('ContainerName');
					cell6.appendChild(textNode6);
					
					var cell7 = row.insertCell(6);
					var textNode7 = document.createTextNode('volume');
					cell7.appendChild(textNode7);
					
					var cell8 = row.insertCell(7);
					var textNode8 = document.createTextNode('BarcodeID');
					cell8.appendChild(textNode8);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('containerColletedTblLength').value=iteration;
				if(mlastRow>=0){
					if(val == '1'){
							$(row).addClass('withPriorityCss');
					}
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell11 		= 	row.insertCell(0);
					var el111 		= 	document.createElement('input');
					el111.type 		= 	'checkbox';
					el111.name 		= 	'labcheckIDC' + iteration;
					el111.id 		= 	'labcheckIDC' + iteration;
					cell11.appendChild(el111);
					
					//cell4.setAttribute('bgColor',colr);
					//var cell1 		= 	row.insertCell(1);
					//cell1.align		=	"center";
					//var el18 		= 	document.createElement('div');
					//el18.id			= 	colr;					
					//cell1.appendChild(el18);
					
					
					
					
					var cell1 		= 	row.insertCell(1);
					var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'patientIdC' + iteration;
					el11.id 		= 	'patientIdC' + iteration;
					el11.size		=	13;
					cell1.appendChild(el11);
					
					var el11h 		= 	document.createElement('label');
					el11h.name 		= 	'patientIdhC' + iteration;
					el11h.id 		= 	'patientIdhC' + iteration;
					cell1.appendChild(el11h);
					
					var cell3 		= 	row.insertCell(2);
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'episodeIdC' + iteration;
					el13.id 		= 	'episodeIdC' + iteration;
					el13.size		=	13;
					cell3.appendChild(el13);
					
					var el13h    	= 	document.createElement('label');
					el13h.name 		= 	'episodeIdhC' + iteration;
					el13h.id 		= 	'episodeIdhC' + iteration;
					cell3.appendChild(el13h);
					
					var cell31 		= 	row.insertCell(3);
					var el131 		= 	document.createElement('input');
					el131.type 		= 	'hidden';
					el131.name 		= 	'orderIdC' + iteration;
					el131.id 		= 	'orderIdC' + iteration;
					el131.size		=	13;
					cell31.appendChild(el131);
					
					var el131h    	= 	document.createElement('label');
					el131h.name 	= 	'orderIdhC' + iteration;
					el131h.id 		= 	'orderIdhC' + iteration;
					cell31.appendChild(el131h);
					
					var cell32 		= 	row.insertCell(4);
					var el132 		= 	document.createElement('input');
					el132.type 		= 	'hidden';
					el132.name 		= 	'patientCategoryIdC' + iteration;
					el132.id 		= 	'patientCategoryIdC' + iteration;
					el132.size		=	13;
					cell32.appendChild(el132);
					
					var el132h    	= 	document.createElement('label');
					el132h.name 	= 	'patientCategoryIdhC' + iteration;
					el132h.id 		= 	'patientCategoryIdhC' + iteration;
					cell32.appendChild(el132h);
					
					var cell4 		= 	row.insertCell(5);					
					cell4.setAttribute('bgcolor',colr);
					var el14 		= 	document.createElement('input');
					el14.type 		= 	'hidden';
					el14.name 		= 	'conNameC' + iteration;
					el14.id 		= 	'conNameC' + iteration;
					cell4.appendChild(el14);
					
					var el14h    	= 	document.createElement('label');
					el14h.name 		= 	'conNamehC' + iteration;
					el14h.id 		= 	'conNamehC' + iteration;
					cell4.appendChild(el14h);
					
					var el15 		= 	document.createElement('input');
					el15.type 		= 	'hidden';
					el15.name 		= 	'containerIdC' + iteration;
					el15.id 		= 	'containerIdC' + iteration;
					el15.size		=	5;
					cell4.appendChild(el15);
					
					var cell8 		= 	row.insertCell(6);
					var el18 		= 	document.createElement('input');
					el18.type 		= 	'hidden';
					el18.name 		= 	'volumeC' + iteration;
					el18.id 		= 	'volumeC' + iteration;
					el18.size		=	6;
					cell8.appendChild(el18);
					
					var el18h    	= 	document.createElement('label');
					el18h.name 		= 	'volumehC' + iteration;
					el18h.id 		= 	'volumehC' + iteration;
					cell8.appendChild(el18h);
					
					var cell9 		= 	row.insertCell(7);
					var el19 		= 	document.createElement('input');
					el19.type 		= 	'hidden';
					el19.name 		= 	'barcodeC' + iteration;
					el19.id 		= 	'barcodeC' + iteration;
					cell9.appendChild(el19);
					
					var el19h    	= 	document.createElement('label');
					el19h.name 		= 	'barcodehC' + iteration;
					el19h.id 		= 	'barcodehC' + iteration;
					cell9.appendChild(el19h);
			
				}
			}
			
			// function rePrintFun(){
			// 	   var a = document.getElementById('containerColletedTblLength').value;
			// 	   var flag = 0;
			// 	   var b;
			// 	   var arr = [];
			// 	   var popups = [];
			// 	   var checkFlag=false;
			// 		for(b=1;b<=a;b++){
			// 			if(document.getElementById('labcheckIDC'+b).checked) {
			// 				var episodeId = document.getElementById('episodeIdC'+b).value;
			// 				var orderID = document.getElementById('orderIdC'+b).value;
			// 				var bcode = document.getElementById('barcodeC'+b).value;
			// 				var cName = document.getElementById('conNameC'+b).value;
			// 				var str = episodeId+","+orderID+","+bcode+","+cName;
			// 				arr.push(str);
			// 				checkFlag = true;
			// 			}
			// 		}
			// 		if(!checkFlag){
			// 			alert("Please select checkbox");
			// 		}
			// 		console.log("---length--"+arr.length);
			// 		for(var i=0;i<arr.length;i++){
			// 			var res = arr[i].split(",");
			// 			var url		=	'labBarcodePrint.jsp?barCodeId='+res[2]+'&orderId='+res[1]+'&episodeId='+res[0]+'&containerName='+res[3];
			// 			popups.push(window.open(url,'','width=200, height=100'));
			// 		}
			// }
			async function rePrintFun() {
			var a = document.getElementById('containerColletedTblLength').value;
			var arr = [];
			var checkFlag = false;

			for (var b = 1; b <= a; b++) {
				if (document.getElementById('labcheckIDC' + b).checked) {
					var episodeId = document.getElementById('episodeIdC' + b).value;
					var orderID = document.getElementById('orderIdC' + b).value;
					var bcode = document.getElementById('barcodeC' + b).value;
					var cName = document.getElementById('conNameC' + b).value;
					var str = episodeId + "," + orderID + "," + bcode + "," + cName;
					arr.push(str);
					checkFlag = true;
						}
					}

					if (!checkFlag) {
						alert("Please select checkbox");
						return;
					}

					// Sequentially open each window and wait for print to finish
					for (let i = 0; i < arr.length; i++) {
						let res = arr[i].split(",");
						let url = 'labBarcodePrint.jsp?barCodeId=' + res[2] + '&orderId=' + res[1] + '&episodeId=' + res[0] + '&containerName=' + res[3];

						await openAndPrintWindow(url);
					}
				}

				function openAndPrintWindow(url) {
					return new Promise((resolve) => {
						var printWindow = window.open(url, '', 'width=200,height=100');

						if (!printWindow) {
							alert("Popup blocked. Please allow popups for this site.");
							resolve();
							return;
						}

						// Listen for the print window to close
						var timer = setInterval(function () {
							if (printWindow.closed) {
								clearInterval(timer);
								resolve();
							}
						}, 500);
					});
				}

			function validationCheckPending(){
				var tbllen 		= 	document.saveForm.containerDetailsTblLength.value;
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('labcheckID'+i).checked) {
						return true;
					}
				}
				jQuery.blockUI( { 
			        theme:     true, 
			        title:    'Lab', 
			        message:  'Please Check Atleast One', 
			        timeout:   3000 
			    });
				return false;
			}
			
			function validationCheckCollected(){
				var tbllen 		= 	document.saveForm.containerColletedTblLength.value;
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('labcheckIDC'+i).checked) {
						return true;
					}
				}
				jQuery.blockUI( { 
			        theme:     true, 
			        title:    'Lab', 
			        message:  'Please Check Atleast One', 
			        timeout:   3000 
			    });
				return false;
			}
			
			
			// order Details functions
			function orderDetails(val) {
				var mlastRow=document.getElementById('orderDetailsTbl').rows.length-1;
				var tbl = document.getElementById('orderDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					var textNode1 = document.createTextNode('PatientID');
					cell1.appendChild(textNode1);
					
					var cell2 = row.insertCell(1);
					var textNode2 = document.createTextNode('EpisodeID');
					cell2.appendChild(textNode2);
					
					var cell2 = row.insertCell(2);
					var textNode2 = document.createTextNode('Service');
					cell2.appendChild(textNode2);
					
					var cell3 = row.insertCell(3);
					var textNode3 = document.createTextNode('Department');
					cell3.appendChild(textNode3);  
					
					/* var cell4 = row.insertCell(4);
					var textNode4 = document.createTextNode('Barcode');
					cell4.appendChild(textNode4); */
					
					var cell5 = row.insertCell(4);
					var textNode5 = document.createTextNode('OrderID');
					cell5.appendChild(textNode5);

					var cell6 = row.insertCell(5);
					var textNode6 = document.createTextNode('Patient Category');
					cell6.appendChild(textNode6);

					var cell7 = row.insertCell(6);
					var textNode7 = document.createTextNode('Service Price');
					cell7.appendChild(textNode7);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('orderTblLength').value=iteration;
				if(mlastRow>=0){
					if(val == '1'){
							$(row).addClass('withPriorityCss');
					}
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
				
					var cell1 		= 	row.insertCell(0);
					var el11h 		= 	document.createElement('label');
					el11h.name 		= 	'spatientId' + iteration;
					el11h.id 		= 	'spatientId' + iteration;
					cell1.appendChild(el11h);
					
					var cell12 		= 	row.insertCell(1);
					var el11h2 		= 	document.createElement('label');
					el11h2.name 	= 	'sepisodeId' + iteration;
					el11h2.id 		= 	'sepisodeId' + iteration;
					cell12.appendChild(el11h2);
					
					var cell13 		= 	row.insertCell(2);
					var el11h3 		= 	document.createElement('label');
					el11h3.name 	= 	'sername' + iteration;
					el11h3.id 		= 	'sername' + iteration;
					cell13.appendChild(el11h3);
					
					var cell14 		= 	row.insertCell(3);
					var el11h4 		= 	document.createElement('label');
					el11h4.name 	= 	'sdeptname' + iteration;
					el11h4.id 		= 	'sdeptname' + iteration;
					cell14.appendChild(el11h4);
					
					/* var cell15 		= 	row.insertCell(4);
					var el11h5 		= 	document.createElement('label');
					el11h5.name 	= 	'sbarcode' + iteration;
					el11h5.id 		= 	'sbarcode' + iteration;
					cell15.appendChild(el11h5); */
					
					var cell16 		= 	row.insertCell(4);
					var el11h6 		= 	document.createElement('label');
					el11h6.name 	= 	'sorder' + iteration;
					el11h6.id 		= 	'sorder' + iteration;
					cell16.appendChild(el11h6);
					
					var cell17 		= 	row.insertCell(5);
					var el11h7 		= 	document.createElement('label');
					el11h7.name 	= 	'spatientCategory' + iteration;
					el11h7.id 		= 	'spatientCategory' + iteration;
					cell17.appendChild(el11h7);
					
					var cell18 		= 	row.insertCell(6);
					var el11h8 		= 	document.createElement('label');
					el11h8.name 	= 	'pService' + iteration;
					el11h8.id 		= 	'pService' + iteration;
					cell18.appendChild(el11h8);
				}
			}
			//order details end
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Sample Collection</h3>    
				</div>
				<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
				<form id="saveForm" name="saveForm" action="saveLabSample.do" method="post">			
					<table width="100%">
						<tr align="center">
							<td colspan="11" align="left"><fieldset class="step"><legend>Sample Pending</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="containerDetailsTbl" border="0" width="100%">
									<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength" />
								</table>
							</td>
						</tr>
						<tr id="pendingID" style="display:none">
							<td colspan="2">
									<input type="submit" id="insertSample" name="insertSample" value="Collect Sample" class="addPointerEvents" onclick="set('insertSample');return validationCheckPending();" />
									<input type="hidden" id="dispatch" name="dispatch" />
								</td>
							</td>
						</tr>
						<tr id="pendingNowRd" style="display:none">
							<td align="center"> No Records </td>
						</tr>
						<tr align="center">
							<td colspan="11" align="left"><fieldset class="step"><legend>Order Details</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="orderDetailsTbl" border="0" width="100%">
									<input type="hidden" name="orderTblLength" id="orderTblLength" />
								</table>
							</td>
						</tr>
						<tr align="center">
							<td colspan="11" align="left"><fieldset class="step"><legend>Sample Collected</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="containerDetailsColletedTbl" border="0" width="100%">
									<input type="hidden" name="containerColletedTblLength" id="containerColletedTblLength" />
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								</table>
							</td>
						</tr>
						<tr id="colletedID" style="display:none">
							 <td align="right" colspan="2">
								<input type="button" id="rePrint" name="rePrint" value="Re-Print" onclick="rePrintFun()" />
							</td> 
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>