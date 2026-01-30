<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.LabSampleTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
   
    <head>       
        <title>Untitled Document</title>
        <link href="css/generic.css" type="text/css" rel="stylesheet">
        <LINK href="css/mainstyle.css" type=text/css rel=stylesheet>
        <style>
       
            #photo{
                width:125px;
                height:140px;
                position:relative;
            }

            img{
                position:relative;
            }
           
        </style>
        <style>
            .pid_bg {
                //background-image:url(images/pid_bg.jpg);
                width:330px;
                height:203px;
            }
            .logo {
                display:inline-block;
                width:100px;
                height:50px;
            }
            .qrcode {
                display:inline;
                width:100px;
                height:75px;
            }
            .id-container {
                background-image:url(images/pid_bg.jpg);
                width:0px;
                height:50px;
                border:0px solid;
            }
            .id-container-column-left {
                width:100px;
                float:left;
            }
            .id-container-column-middle {
                width:120px;
                float:left;
                padding-top: 5px;
                padding-right: 0px;
                padding-bottom: 0px;
                padding-left: 0px;
            }
            .id-container-column-middle label {
                float: left;
                padding: 2px 0px 0px 1px;
                width: 130px;
                text-transform:uppercase;
                font-family:arial;
                font-size:.6em;
            }
            .id-container-column-middle label.dytxt {
                float: left;
                padding: 2px 1px;
                width: 130px;
                text-transform:uppercase;
                font-family:arial;
                font-weight:800;
                font-size:.7em;
            }
            .id-container-column-right{padding-top:10px;text-align:center;}
            .id-container-column-right label{font-family:arial; text-transform:uppercase; color:#309a93;font-size:.6em;}
            .pid{ padding-top: 5px;text-align: center;}
            .pid label{font-family:arial;font-size:.7em; text-transform:uppercase; font-weight:800;}
            .barcode{margin-left:5px;}
            .pht{text-align:right;}
        </style>
            <script>
                window.onload = function() {
    <%          	 byte[] barImage;
                     LabSampleTbl bean    =    null;
                     if(request.getAttribute("sampleId")!=null && !request.getAttribute("sampleId").equals("")){
                    	 bean    =    (LabSampleTbl)util.getObject("LabSampleTbl","sampleId",(String)request.getAttribute("sampleId"),0,0);
                     }
                     if(bean != null) {
                        if(bean.getBarcodeImage() != null) {   
                            barImage=Base64.encodeBase64(bean.getBarcodeImage());%>
                            createThumbNailForBarCode('<%=new String(barImage)%>')
                 <%		}
                    } 
                     String msg="";
					if(request.getAttribute("status")!=null){		
						msg=request.getAttribute("status").toString();%>
						alert('<%=msg%>');
				<%	}
					if(request.getAttribute("save")!=null){
						if(request.getAttribute("save").equals("successfull")){%>
							opener.document.getElementById("resetPage").click();
					<%}}%>
                    
                }   
				function print1(){
					window.print();
				}
    <%            if(bean.getBarcodeImage() != null){%>
                    function createThumbNailForBarCode(imag){
                        imag = 'data:image/png;base64,'+imag;
                        bCode.setAttribute("src", imag);
                    }
    <%            }%>
            </script>
    </head>
        <body>
            <div class="id-container" align="left">
                <div class="barcode"><img  id="bCode" height="38" width="225"/></div>
            </div>
		 	<input type="button" value="Print" onclick="print1()"/>
		<!-- 	<a type="button"  href="fileDownload">Download</a>-->
        </body>    