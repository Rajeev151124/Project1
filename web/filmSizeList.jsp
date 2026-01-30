<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.master.MaterialMasterDAO"%>
<% HttpSession fsizesess = request.getSession(true);
  String v = "";
  boolean flag = false;
  ArrayList fsizeList = new ArrayList();%>
<!DOCTYPE>
<html>
	<head>
		<title>Film List Size</title>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script>

			function closeWin() {
		<%		flag = false;	%>
				window.close();
			}
			
			function setNoOfFilms(){
				var listlen = document.getElementById('lenlist').value-1;
				for(var i =0;i<=listlen; i++){
					if(document.getElementById('filmSizeID'+i).checked){
						if(document.getElementById('filmNo'+i).value==""){
							alert(" No. of Films entry is required");
							return false;
						}
					}
				}
				return true;
			}

			var url 	=	"";
			var urls	=	"";
			var vlen 	=	-1;
			function selectFilmSize(fsize,val){
				var i 	=	0;
				var arr	="";
				var fieldVal 	= 	"";
				var fieldVal1 	= 	"";
				var listlen 	= 	document.getElementById('lenlist').value-1;
				if(document.getElementById('filmSizeID'+val).checked) {
					urls 		=	urls+"&fsize"+val+"="+fsize;	
				} else {
					arr 		= 	urls.split('&');
					fieldVal 	=  'fsize'+val+"="+fsize;
					urls 		= 	"";
					for(var kk =0 ; kk<arr.length; kk++) {
						if(arr[kk]!=fieldVal) { 
							if(kk==0) {
								fieldVal1	= 	arr[kk];
							} else {
								fieldVal1 	= 	'&'+arr[kk];
							}
							urls			=	urls+fieldVal1;
						} 
					}
				}
				url 			= 	'saveFilmSizes.do?len='+listlen+urls;
				document.getElementById('urlhide').value	=	url;
			}
			
			function setFilmSizes(matVar) {
				var flag 		= 	setNoOfFilms();
				if(flag) {
					url 		= 	document.getElementById('urlhide').value;
					urls		=	"";
					var nfm 	= 	0;
					var fmtid 	= 	0;
					var fmsid 	=	0;
					var listlen = 	document.getElementById('lenlist').value-1;
					for(var i=0;i<=listlen;i++){
						nfm 	= 	document.getElementById('filmNo'+i).value;
						fmtid 	= 	document.getElementById('fmtypeID'+i).value;
						if(document.getElementById('filmSizeID'+i)!=0){
							fmsid = document.getElementById('filmSizeID'+i).value;
						}	
						urls 	= 	urls+"&filmNo"+i+"="+nfm+"&fmtype"+i+"="+fmtid+"&filmSizeID"+i+"="+fmsid;  
					}
					url 		= 	url+urls+"&matid="+matVar;
					location.replace(url);
					//closeWin();
				}
			}
			
		</script>
	<%  String filmTypes=	"";
		int matId 		= 	0;
		if(request.getParameter("ftypes")!=null){
			filmTypes 	= 	(String)request.getParameter("ftypes");
		}
		if(request.getParameter("matId")!=null){
			matId 		= 	Integer.parseInt(request.getParameter("matId"));
		}
		String fmt[]	= 	filmTypes.split(","); %>
	</head>	
	<body>
		<div id="content">            
			<div id="wrapper">
				<form name="viewfilmsizes" action="saveFilmSizes.do">
					<div style="width:100%; height:200px; overflow:scroll; border:1px solid">
						<table border="1" width="100%">
							<tr>
								<th>&nbsp;</th>
								<th>Film Size</th>
								<th>Film Type</th>		
								<th>No.of Films</th>
							</tr>
					<% 		int k 			=	0;
							String key		=	"";
							Hashtable alList= 	new Hashtable();
							String nFilms 	= 	"";
							MaterialMasterDAO mmDao = new MaterialMasterDAO();
							for(int i = 0 ; i<fmt.length; i++){
								if(fmt[i] != null && fmt[i] != "" && fmt[i] != "null"){
									fsizeList 	= 	mmDao.FilmSizeDescFromFilmType(Integer.parseInt(fmt[i]));
								}
								for(int j=0; j< fsizeList.size(); j+=4){
									if(matId !=0){
										nFilms = 	mmDao.FilmSizesFromMaterialId(matId,Integer.parseInt(fsizeList.get(j+2).toString()),Integer.parseInt(fsizeList.get(j).toString()));
									}	%>
									<tr>
					<% 					if(nFilms.equals("")){	%>
											<td align="center"><input name="filmSizeID<%=k%>" id="filmSizeID<%=k%>" type="checkbox" value="0" onclick="selectFilmSize('<%=fsizeList.get(j).toString()%>','<%=k%>')" /></td>	
					<%					}else{		%>  
											<td align="center"><input name="filmSizeID<%=k%>" id="filmSizeID<%=k%>" type="checkbox" value="<%=fsizeList.get(j).toString()%>" onclick="selectFilmSize('<%=fsizeList.get(j).toString()%>','<%=k%>')" /></td>	
					<%					}	%>
										<td align="center"><%=fsizeList.get(j+1).toString()%></td>
										<td align="center"><%=fsizeList.get(j+3).toString()%><input type="hidden" name="fmtypeID<%=k%>" id="fmtypeID<%=k%>" value="<%=fsizeList.get(j+2).toString()%>"></td>
					<% 					if(nFilms.equals("")){%>
											<td align="center"><input name="filmNo<%=k%>" id="filmNo<%=k%>" type="text" size="5" value="" /></td>
					<%					}else{	%>
											<td align="center"><input name="filmNo<%=k%>" id="filmNo<%=k%>" type="text" size="5" value="<%=nFilms%>" /></td>
					<%					}	%>
									</tr>
					<%				k++;	
								}
							}		%>
						</table>
						<table width="100%" border="0">
							<tr class="odd">
					<%			if(request.getParameter("ftypes") != null){
									if(matId==0){%>
										<td width="85%" align="right"><input type="button" value="Save" onClick="setFilmSizes(0);" /></td></th>
					<%				}else{%>
										<td width="85%" align="right"><input type="button" value="Update" onClick="setFilmSizes('<%=matId%>');" /></td></th>
					<%				}
								}	%>
								<td align="right"><input type="button" value="Close" onclick="closeWin()"/></td>
							</tr>
						</table>
					</div>
					<input type="hidden" name="path" id="path"/>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="urlhide" id="urlhide"/>
					<input type="hidden" name="lenlist" id="lenlist" value="<%=k%>"/>
				</form>
			</div>
        </div>
	</body>
</html>