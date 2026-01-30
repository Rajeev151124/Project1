<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="java.util.Iterator"%>
<%@ page import="java.util.*"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<head>

    <script type="text/javascript">
	
	
	
	<%
			    String username 		 	=  ""; 
			 UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			 username	=	util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
            
			
			long username1 = 0;
			if(user!=null && !user.equals("")){
				if(user.getUserId()!=null && !user.getUserId().equals("")){
					 username1 = user.getEmpDetailsTbl().getEmployeeId();
				}
			}
			
			%>	
	
	
	
       var myApp = new function () {
        this.printTable = function () {
            var tab = document.getElementById('PrintLetterHead');

            var style = "<style>";
            style = style + "body{margin:0 auto;}.letterHead { width: 100%;height: 96.5%; position: relative;}";
            style = style + ".headerTop { width: 100%;background-color: #c31526;}";
            style = style + ".headerTop img { width: 200px;}";
            style = style + ".headerLogo{ text-align:right;padding-right: 30px;}";
            style = style + ".headerLogo img{ width: 100%;}";
            style = style + ".footer{position: absolute;bottom: 0;width: 100%;}";
            style = style + ".footleftlogo{float: left;display: inline-block;padding-left: 30px;}";
            style = style + ".footleftlogo img{ width: 130px; }";
            style = style + ".footrightAdd{float: right;display: inline-block;text-align: right;font-size: 14px;font-weight: bold;padding-right: 30px; }";
            style = style + ".footRightBg{float: right;width: 15px;height: 95px;background: #c31526;position: absolute;right: 0;}";
            style = style + ".footLinePrint{position: absolute;margin: 0 auto;height: 3px;border-top: 3px solid #848484;bottom: -13px;left: 30px; right:30px; margin-top: 3px;padding-top: 3px;margin-bottom: 5px;}";

            style = style + ".clearBoth{clear: both;}.printByleft{float: left;}.printByRight{float: right;}";


            style = style + "</style>";
    
            var win = window.open('', '', 'height=900,width=1024');
            win.document.write(style);  
            win.document.write(tab.outerHTML);
            
            win.document.close();
            win.print();
        }
    }
        
    </script>
<style>
     .print{
        text-align:right;
    }
    .letterHead{
        width: 100%;
        height: 91%;
        position: relative;
    }
    .headerTop{
        width: 400px;
        height: 35px;
        background: #c31526;
    }
   
    .headerLogo{
        text-align:right;
        padding-right: 30px;
    }
    .headerLogo img{
        width: 100%;
    }
    .footer{
        position: absolute;
        bottom: 0;
        width: 100%;
    }
    .footleftlogo{
        float: left;
        display: inline-block;
        padding-left: 30px;
    }
    .footleftlogo img{
        width: 155px;
        
    }
    .footrightAdd{
        float: right;
        display: inline-block;
        text-align: right;
        font-size: 20px;
        font-weight: bold;
        padding-right: 30px;
    }
    .footRightBg{
        float: right;
width: 15px;
height: 95px;
background: #c31526;
position: absolute;
right: 0;
    }
    .footLinePrint{
        position: absolute;
        width: 95.5%;
        margin: 0 auto;
        height: 3px;
        border-top: 3px solid #848484;
        bottom: -10px;
        left: 30px;
        margin-top: 3px;
    padding-top: 3px;
    margin-bottom: 5px;
    }
    .clearBoth{
        clear: both;
    }
    .printByleft{
float: left;
    }
    .printByRight{
float: right;
    }
</style>
</head>
<body id="dt_example">
    <div id="content">            
        <div id="wrapper">
            <div style="" id="titletxt">
                <h3>Letter head</h3>    
            </div>
            <div class="print" >
                <button onclick="myApp.printTable()">Print</button>
            </div>
            <!-- letter head code start here  -->
            <div class="letterHead" id="PrintLetterHead">
                <!-- header start here
                <div class="headerTop"> <img src="images/headerTop.jpg" alt="CHARNOCK"></div>-->
                <div class="headerLogo">
                    <img src="images/Print_logos/logoAndAddress.png" alt="CHARNOCK">
                </div>
                <!-- header end here-->


                 <!-- footer start here-->
                 <div class="footer">
                    

                        <!-- <div class="footleftlogo"><img src="images/CHARNOCK.jpg" alt="SKM111"></div>
                        <div class="footRightBg"> <img src="images/CHARNOCK.jpg" alt="SKM"> </div>


                        <div class="footrightAdd">

                            <div> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=util.getHospitalFullName()%></div>
                            <div><%= util.getStreetAddress() +" "+ util.getMainAddress() %></div>
                            <div>www.charnockhospital.com</div>
                        </div> -->
                        <div class="footLinePrint">
                        <div class="printByleft">Printed by :<%=username1%> - <%=username%></div>
                        <!--<div class="printByRight"></div> -->
                    </div>
                    
                </div>
                <!-- footer end here-->
            </div>
            <!-- letter head code end here  -->

           

           
        </div>
    </div>
</body>