<!--[if lt IE 7 ]> <html class="ie6"> <![endif]-->
<!--[if IE 7 ]> <html class="ie7"> <![endif]-->
<!--[if IE 8 ]> <html class="ie8"> <![endif]-->
<!--[if IE 9 ]> <html class="ie9"> <![endif]-->
<!--[if (gt IE 9)|!(IE)]><!-->
<%@ page import="com.cgsl.neura.bean.MasterRoleAssignmentTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Arrays"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashSet"%>
<%@ page import="java.util.Vector"%>
<%@ include file="../applyCSS.jsp"%>
<html><!--<![endif]-->
	<head>
		<meta http-equiv="X-UA-Compatible" content="IE=EmulateIE8" >
		<meta http-equiv="X-UA-Compatible" content="IE=EmulateIE9">
		<meta http-equiv="x-ua-compatible" content="IE=Edge">
		<meta http-equiv="x-ua-compatible" content="IE=9">
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/zj-accordmenu.css"/>
		<link type="text/css" rel="stylesheet" href="css/jquery-uiCgsl.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<!--[if lt IE 7]>
		<link type='text/css' href='css/basic_ie.css' rel='stylesheet' media='screen'/>
		<![endif]-->
		
		<script type="text/javascript" src="js/yahoo-dom-event.js"></script>
		<script type="text/javascript">
			var rightCollapseDefault='show';
			var excludeModules='38';
		</script>		
			
		<!-- JQuery Form Validations-->
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>		
		<!-- timer-->
		<script type="text/javascript" src="timer/jquery.min.js"></script>	
		
		<!-- HighCharts -->
		<script src="highcharts/jquery.min.js"></script>
		<script src="highcharts/highcharts.js"></script>
		<script src="highcharts/modules/exporting.js"></script>
		
		<!--Auto Complete Manager-->
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="autocompleteManager/jquery-ui.js"></script>
		<style>
			.ui-autocomplete-loading {
				background: white url('images/waitloader.gif') right center no-repeat;
			}
		</style>
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<!--Data Table-->
		 <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
        <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/TableTools.css"/>
		<link href="grid/media/dataTables/ColumnFilterWidgets.css" rel="stylesheet" type="text/css" />
		
        <link type="text/css" rel="stylesheet" href="grid/media/themes/base/jquery-ui.css" media="all"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/smoothness/jquery-ui-1.7.2.custom.css" media="all"/>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script src="grid/scripts/ColumnFilterWidgets.js" type="text/javascript"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
		<script type="text/javascript" src="grid/scripts/TableTools.js"></script>
		<script type="text/javascript" src="grid/scripts/ZeroClipboard.js"></script>
		<script src="grid/scripts/jquery.dataTables.rowGrouping.js" type="text/javascript"></script>
        <script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		
		<!-- calender -->
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css"> 
		
		<!-- context menu -->
		<link href="contextMenu/jquery.contextMenu.css" rel="stylesheet" type="text/css" />
		<script src="contextMenu/jquery.contextmenu.js" type="text/javascript"></script> 
		
		<!-- Validation -->
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		
		<!-- JQuery Session-->
		<script type="text/javascript" src="js/jquery.js"></script>
		
		<!-- Web Cam -->
		<script type="text/javascript" src="webcam_files/jquery.js"></script>
		<!-- JQuery Session-->
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script type="text/javascript" src="timer/jquery.timer.js"></script>
		<script>
			function test1(visibl) {
				if(visibl=="hide") {
					/*var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '34px,*'); */
					setElementVisibility(document.getElementById('main'),false,false);	
					setElementVisibility(document.getElementById('sub'),true,true);	
					$("#content_left_panel").css("width","2.5%");
					$(".copyright").css("padding-left","2.5%");
					
				}else if(visibl=="show") {
				/*	var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '178px,*'); */
					setElementVisibility(document.getElementById('sub'),false,false);	
					setElementVisibility(document.getElementById('main'),true,true);
					$("#content_left_panel").css("width","15%");
					$(".copyright").css("padding-left","15px");
				}
			}
			
			function setElementVisibility(elementToSet, showItSwitch, keepPlacementSwitch) {				
				if (showItSwitch) {
					elementToSet.style.display = "inline";
					elementToSet.style.visibility = "visible";
				}
				else {
					if (keepPlacementSwitch) {
						elementToSet.style.display = "inline";
						elementToSet.style.visibility = "hidden";
					}else {
						elementToSet.style.display = "none";
					}
				}
			}
			function MM_preloadImages() { //v3.0
				var d=document; if(d.images){ if(!d.MM_p) d.MM_p=new Array();
				var i,j=d.MM_p.length,a=MM_preloadImages.arguments; for(i=0; i<a.length; i++)
				if (a[i].indexOf("#")!=0){ d.MM_p[j]=new Image; d.MM_p[j++].src=a[i];}}
			}
			function MM_swapImgRestore() { //v3.0
				var i,x,a=document.MM_sr; for(i=0;a&&i<a.length&&(x=a[i])&&x.oSrc;i++) x.src=x.oSrc;
			}
			function MM_findObj(n, d) { //v4.01
				var p,i,x;  if(!d) d=document; if((p=n.indexOf("?"))>0&&parent.frames.length) {
				d=parent.frames[n.substring(p+1)].document; n=n.substring(0,p);}
				if(!(x=d[n])&&d.all) x=d.all[n]; for (i=0;!x&&i<d.forms.length;i++) x=d.forms[i][n];
				for(i=0;!x&&d.layers&&i<d.layers.length;i++) x=MM_findObj(n,d.layers[i].document);
				if(!x && d.getElementById) x=d.getElementById(n); return x;
			}
			function MM_swapImage() { //v3.0
				var i,j=0,x,a=MM_swapImage.arguments; document.MM_sr=new Array; for(i=0;i<(a.length-2);i+=3)
				if ((x=MM_findObj(a[i]))!=null){document.MM_sr[j++]=x; if(!x.oSrc) x.oSrc=x.src; x.src=a[i+2];}
			}
			function collapse(str){
				//$.cookie('myCookie2', 'myValue2', { expires: 7, path: '/', domain: 'example.com', secure: true, raw: true });
				//jQuery.cookie('name','kirang.com');
				if(str =="collapse"){
					jQuery(".menu_body").css("display","none");
				}else{
					jQuery(".menu_body").css("display","block");
				}
			}
			window.onload = function(){
				//jQuery(".menu_body").css("display","block");
				$('#alphBnt').trigger('click')
			}
			function kk(){
				alert(jQuery.session.get('userID'));
			}
			
			document.addEventListener('DOMContentLoaded', function() {
				var elements = document.querySelectorAll('.menu_body a');

				// Disable right-click and Ctrl + click events for each anchor element
				elements.forEach(function(element) {
					element.addEventListener('contextmenu', function(event) {
						alert("Right click is disabled");
						event.preventDefault(); // Prevent right-click menu
					});

					element.addEventListener('click', function(event) {
						if (event.ctrlKey) {
							alert("Ctrl + click action is disabled");
							event.preventDefault(); // Prevent Ctrl + click action
						}
					});
				});
			});
			
		</script>
		
	</head>
	<body>
    <!-- <a href="#" onclick="kk()">check</a> -->
	 <% HttpSession userses=request.getSession(false);
		ArrayList urllist=new ArrayList();
		String userId			=	"";
		String empID			=	"";
		if(userses.getAttribute("urlList")!=null) {
			urllist =(ArrayList)userses.getAttribute("urlList");
		}
		if(userses.getAttribute("LoginUser")!=null) {
			userId				= 	userses.getAttribute("LoginUser").toString();
		}
		if(userses.getAttribute("empID")!=null) {
			empID				= 	userses.getAttribute("empID").toString();
		}	%>
		<!--<a href="javascript:kk()" >check</a>-->
		<div id="main" style="min-height:100%; height:100%;width:100%;">
			<table width="185" align="center" border="0" cellspacing="0" cellpadding="0" style="min-height:100%; height:100%;" class="lefttNavBg">
				<tr valign="top" >
					<td align="center" valign="top" height="25">
						<table border="0" cellspacing="0" cellpadding="0">
							<tr valign="center" >
								<td class="top_leftnav" width="190" height="10" align="center"><a href="#" onclick="collapse('collapse')">Collapse All</a>&nbsp;/&nbsp;<a href="#" onclick="collapse('expand')">Expand All</a></td>
								<td class="top_leftarrow"><div ><a href="#"><img src="images/blank.gif" width="30" height="25" id="hide"  onclick="test1(this.id);"
										title="click to hide"/></a></div></td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td valign="top">
						<div class="jamod-content borderline">
						<script type="text/javascript">jQuery.noConflict();</script>
						<script type="text/javascript">
							jQuery(document).ready(function() {
								//healthica start here 
								// Soubhik solved for session when we use leatest Jquery use getting issue.
								jQuery.session = {
								get: (key) => {
									//return window.sessionStorage.getItem(key) || this._getFallback(key)
									return window.sessionStorage.getItem(key) 
								},
        						set: (key, value, onceOnly) =>  {
								try {
									window.sessionStorage.setItem(key, value);
								} catch (e) {}
									return false;
								}
								}
								//healthica End here 
								
							//user login information
								jQuery.session.set('userID','<%=userId%>');
								jQuery.session.set('empID','<%=empID%>');
								//for getting the information of the menu clicked
								var elims =jQuery('#'+jQuery.session.get('firstpanel')).parent().parent().next().get();
								jQuery(elims).css("display","block");
								var elims1 =jQuery('#'+jQuery.session.get('secondpanel')).parent().next().get();
								jQuery(elims1).css("display","block");
								var elims1color =jQuery('#'+jQuery.session.get('secondpanel')).parent().get();
								jQuery(elims1color).addClass("active");
								//var elimssub =jQuery('#'+jQuery.session.get('secondpanel')).parent().parent().next().get();
								//jQuery(elimssub).css("display","block");
								// --
								jQuery("#firstpaneagldg p.menu_head").click(function(e) {
									//jQuery.cookie('firstpanel',e.target.id ,{ domain: 'localhost', raw: true });
									jQuery(this).next("div.menu_body").slideToggle(300).siblings("div.menu_body").slideUp("fast");
									if (jQuery(this).hasClass('havesubchild') || jQuery(this).hasClass('havechild')) {
										jQuery("#firstpaneagldg p.menu_head").removeClass('active');
										jQuery(this).addClass('active');
										if(e.target.id != ""){
										jQuery.session.set('secondpanel', e.target.id);
										}
									}
									if(jQuery(this).hasClass('level2') || jQuery(this).hasClass('havechild')){
										jQuery("#firstpaneagldg div.menu_body div.menu_body p.menu_head").removeClass('active');
										jQuery(this).addClass('active');
										if(e.target.id != ""){
										jQuery.session.set('firstpanel', e.target.id);
										}
									}
								});
								//Rahiman start here
								var loc = window.location.href; 
								var dotDoName = loc.substring(loc.lastIndexOf("/") + 1, loc.length);
								$('.level2').find('a[href*="'+dotDoName+'"]').parent().addClass('highlight');
								if(dotDoName == "store.do"){
									$('.level2').find('a[href*="searchstore.do"]').parent().removeClass('highlight');
								}
								//Rahiman end here
							});
						</script>
						<style>
						.highlight a{
						  background: #bc238c;
						}
						.highlight a span{
							color: #ffffff !important;
							font-weight: bold !important;
						}
						#lefttNavBg{
									Z-index:999;
							
						}
						</style>
							<div id="zj_accord-menu">
<div id="firstpaneagldg" class="menu_list">
<ul style="padding: 0px; margin: 0px;">
<%
										if (urllist.size() > 0) {
											Iterator ait = urllist.iterator();
											while (ait.hasNext()) {
												MasterRoleAssignmentTbl arole = (MasterRoleAssignmentTbl) ait
														.next();
												//Rahiman Added code start here 
												String addUnderscrore = arole.getModuleDescription();
												String dataNew = addUnderscrore.replaceAll(" ","_");				
												//Rahiman Added code end here 
									%>
<p class="menu_head level0 havechild"> <a href="#" class="menu-item0 first-item"> <span
											class="menu-title" id="<%=dataNew%>"><%=arole.getModuleDescription()%></span></a> </p>
<div class="menu_body" id="<%=dataNew%>_SUB">
<%
											Vector subSet = arole.getRole();
													ArrayList subList = new ArrayList(subSet);
													Iterator bit = subList.iterator();
													while (bit.hasNext()) {
														MasterRoleAssignmentTbl brole = (MasterRoleAssignmentTbl) bit
																.next();
										%>
<p class="menu_head level1 havesubchild">
  <%
												String text = brole.getProcessDescription().replaceAll(
																	" ", "");
															String s[] = text.split("\\(");
															String id = s[0];
											%>
  <a
												href="#<%=brole.getProcessDescription().replaceAll(" ",
								"")%>"
												id="<%=id%>"
												name="<%=brole.getProcessDescription().replaceAll(" ",
								"")%>"
												class="first-item"><span class="menu-title" id="<%=id%>"><%=brole.getProcessDescription()%></span></a> </p>

															<div class="menu_body">
									<%							Vector ssubSet=brole.getRole();
																ArrayList ssublist=new ArrayList(ssubSet);
																Iterator cit = ssublist.iterator();
																while(cit.hasNext()){
																	MasterRoleAssignmentTbl crole=(MasterRoleAssignmentTbl)cit.next();
																	if(crole.getCreateDesc() !=null && !crole.getCreateDesc().equals("")){%>
																		<p class="menu_head level2">
																		<a href="<%=crole.getCreateUrl()%>"
																		class="last-item" id="<%=crole.getCreateUrl()%>" name="<%=crole.getCreateUrl()%>">
																		<span class="menu-title"> <%=crole.getCreateDesc()%></span>	</a>	</p>
										<%							}
																		
																	if(crole.getUpdateDesc() !=null && !crole.getUpdateDesc().equals("")){%>
																		<p class="menu_head level2">
																		<a href="<%=crole.getUpdateUrl()%>"  
																		class="last-item" id="<%=crole.getUpdateUrl()%>" name="<%=crole.getUpdateUrl()%>">
																		<span class="menu-title"> <%=crole.getUpdateDesc()%></span>	</a>	</p>
																<%	}
																	if(crole.getDisplayDesc() !=null && !crole.getDisplayDesc().equals("")){%>
																		<p class="menu_head level2">
																		<a href="<%=crole.getDisplayUrl()%>"  
																		class="last-item" id="<%=crole.getDisplayUrl()%>" name="<%=crole.getDisplayUrl()%>">
																		<span class="menu-title"> <%=crole.getDisplayDesc()%></span>	</a>	</p>
																<%	}
																}%>
																</div>
															<%	}%>
													</div>	
									<%			}		%>
								</div>
									<%	}		%>
								</ul>
							</div>
						</div>
						<div class="billwo-nav"></div>
						
						
					</td>
				</tr>
				<tr>
					<td class="bottom_nav"><img src="images/blank.gif" alt="" width="185" height="10" /></td>
				</tr>
			</table>
		</div>
		<div id="sub" style="visibility:hidden; left: 0px; top : 0px; position: absolute;min-height:100%; height:100%;" >
			<table width="30" border="0" cellspacing="0" cellpadding="0" style="margin-top: 62px;" class="lefttNavBg">
				<tr>
					<td style="min-height:100%; height:100%;" valign="top" class="lwmark">
						<table width="95%" border="0" cellspacing="0" cellpadding="0" style="min-height:100%; height:100%;" class="lefttNavBg">
							<tr>
								<td valign="top"><div class="top_rightarrow">
									<a href="#"><img src="images/blank.gif" alt=""  height="30" id="show" title="click to Expand" onclick="test1(this.id);"/></a></div></td>
							</tr>
							<tr><td class="leftnav_collapse"  >&nbsp;</td></tr>
							<tr><td class="leftnav_bot_curve" onclick="test1('show');"><img src="images/blank.gif" alt=""  height="7" /></td></tr>
						</table>
					</td>
				</tr>
			</table>
		</div>
		
		<div id="basic-modal-content">
			<h3>Neura Help Page</h3>
		</div>
		<div style='display:none'>
			<img src='images/x.png' alt='' />
		</div>
		<div style="clear: both;"></div>
		<button style="display:none" id="alphBnt">Alphabetical</button>
    
    <button  style="display:none" id="numBnt">Numerical</button>
			<script>
			 $(function(){
	    
	    var alpha = [];
	    
	    $('.abc').each(function(){
	      var alphaArr = [];
	      alphaArr.push($('p', this).text());
	      alphaArr.push($(this));
	      alpha.push(alphaArr);
	      alpha.sort();
		  
	    })
		
	    
	    $('#alphBnt').on('click', function(){
	      $('.abc').remove();
	      for(var i=0; i<alpha.length; i++){
	        $('.menu_list ul').append(alpha[i][1]);
	      }
		
	    })
	    
	    
	    
	  })

			</script>
	</body>
</html>