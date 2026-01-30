<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
        <head>
                <meta http-equiv="X-UA-Compatible" content="IE=9" />
                <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
                <title>Neura : Login Page</title>
                <!-- Page styles -->
                <!-- Page styles -->
                <link type='text/css' href='css/megenta.css' rel='stylesheet' media='screen' />
                <link type='text/css' href='css/style.css' rel='stylesheet' media='screen' />
                <link type='text/css' href='css/demo.css' rel='stylesheet' media='screen' />
                <!-- Contact Form CSS files -->
                <link type='text/css' href='css/basic.css' rel='stylesheet' media='screen' />
                <link type='text/css' rel="stylesheet" href="css/all.css">

<!-- Load jQuery, SimpleModal and Basic JS files -->
                <script type='text/javascript' src='js/jquery1.js'></script>
                <script type='text/javascript' src='js/jquery.simplemodal.js'></script>
                <script type='text/javascript' src='js/basic.js'></script>

                <!-- IE 6 "fixes" -->
                <!--[if lt IE 7]>
                <link type='text/css' href='css/basic_ie.css' rel='stylesheet' media='screen' />
                <![endif]-->
                <!-- JS files are loaded at the bottom of the page -->
        <script>
                        function set(target) {
                                document.LoginForm.dispatch.value                                                =        target;                
                        }
                        function validateFields() {
                                if(document.LoginForm.userName.value=="") {
                                        document.getElementById('testi').innerHTML                         =         "<span style='color:#FF0000; font-size:13px;'>Enter User Name</span>";
                                        document.LoginForm.userName.focus();
                                        return false;
                                }else if(document.getElementById("otpFetch").checked == true){
                                         if(document.LoginForm.otp.value=="") {
                                                alert("Please enter OTP.");
                                                return false;
                                        }
                                }else if(document.LoginForm.intialPassword.value=="") {
                                        document.getElementById('testi').innerHTML                         =         "<span style='color:#FF0000; font-size:13px;'>Enter Password</span>";
                                        document.LoginForm.intialPassword.focus();
                                        return false;
                                }
                                /* 
                                const usr_input = document.getElementById("submit").value;
                                if (usr_input == '' || usr_input == null) {
                                        alert("Please Enter Captcha");
                                        generate(); 
                                        return false;
                                }
                                if (usr_input !== captcha.innerHTML) {
                                        alert("Please Enter Correct Captcha");
                                        generate(); 
                                        return false;
                                } */
//Rahiman Captcha Code start here 
const usr_input = document.getElementById("submit").value;

            // Check if the input matches the captcha
            if (usr_input === captchaValue) {
               //alert("Matched");
               // generate();  // Regenerate captcha
				return true;
            } else {
if (usr_input == '' || usr_input == null) {
                                        alert("Please Enter Captcha");
                                       // generate(); 
                                        return false;
                                }

/* if (usr_input !== captchaValue) {
                alert("Please Enter Correct Captcha");
                generate();  // Regenerate captcha
				return false;
                                } */
               
            }
//Rahiman Captcha Code end here 


                                return true;
                        
                        }                          
                           


     
                        $(document).ready(function(){
                                     $('form, form input, form textarea').each(function() {
                                $(this).attr('autocomplete', 'off');

                        });
									generate();
                                document.getElementById("copyright_year").innerHTML  = new Date().getFullYear();
								 document.getElementById("copyright_year1").innerHTML  = new Date().getFullYear();
                        document.LoginForm.userName.focus();
                                history.forward(1);
                <%                HttpSession userses                                                                      =         request.getSession(false);
                                String msg                                                                                                =        "";
                                String status                                                                                        =        "";
                                String password                                                                                        =        "";
                                String userId                                         =   "";
                                if(request.getAttribute("Message")!=null) {
                                        msg                                                                                                        =        request.getAttribute("Message").toString();
                                }
                                if(!msg.equals("")) {                                                                                 %>
                                         setTimeout(function () {
                 displayErrorMessage('<%=msg%>');
                   }, 200)
                                        <%        if(!msg.equals("") && msg.equals("Previous Logins Logout Successfully.")){%>
                                        document.getElementById('userName').value='<%=request.getAttribute("userId")%>';
                                document.getElementById('intialPassword').value="";
                                document.getElementById('intialPassword').value='<%=request.getAttribute("password")%>';
                                
                                                
                                        <%}%>
                <%                }if(request.getAttribute("status")!=null) {
                                        status                                                                                                =        request.getAttribute("status").toString();                %>
                                        if('<%=status%>'==("Inactive")) {   
                                                //alert("user is Inactive Status,can't Login");        
                                                document.getElementById('testi').innerHTML                         =         "<span style=color:#ff0000>user is Inactive Status,can't Login</span>";
                                                return false;        
                                        }else if('<%=status%>'==("resubmit")){
                                                document.getElementById('testi').innerHTML                         =         "<span style=color:#ff0000>Invalid Action</span>";
                                                return false;
                                        }
                <%          }if(request.getAttribute("userId")!=null){
                                     userId   = request.getAttribute("userId").toString();        %>
                <%      }
                                if(request.getAttribute("checkedLdap")!=null){%>
                                        var checkedLdap = '<%=(String)request.getAttribute("checkedLdap")%>';
                                        if(checkedLdap == 'pswd'){
                                                document.getElementById('passWord').checked = true;
                                                document.querySelector(".getOtpBtn").style.display="none";
                                                document.querySelector(".dyn_table").style.display="none";
                                                document.getElementById("intialPassword").disabled=false;
                                        }else if(checkedLdap == 'otp'){
                                                document.getElementById('otpFetch').checked = true;
                                                document.getElementById('userName').value = '<%=userId%>';
                                                document.querySelector(".getOtpBtn").style.display="table-row";
                                                document.querySelector(".dyn_table").style.display="table-row";
                                                document.getElementById("intialPassword").disabled=true;
                                        }else if(checkedLdap == 'ldap'){
                                                document.getElementById('ldapFetch').checked = true;
                                                document.querySelector(".getOtpBtn").style.display="none";
                                                document.querySelector(".dyn_table").style.display="none";
                                                document.getElementById("intialPassword").disabled=false;
                                        }else{
                                                document.getElementById('passWord').checked = true;
                                                document.querySelector(".getOtpBtn").style.display="none";
                                                document.querySelector(".dyn_table").style.display="none";
                                                document.getElementById("intialPassword").disabled=false;
                                        }
                <%                }else{%>
                                        document.getElementById('passWord').checked = true;
                                        document.querySelector(".getOtpBtn").style.display="none";
                                        document.querySelector(".dyn_table").style.display="none";
                                        document.getElementById("intialPassword").disabled=false;
                <%                }                                                                                                                        %>        
                                if(document.getElementById("passWord").checked == true){
                                          document.querySelector(".frtpwd").style.display="table-row";
                                }else{
                                          document.querySelector(".frtpwd").style.display="none";
                                }

 $('#submit').live('keypress', function (e) {
    var ingnore_key_codes = [33,64,35,36,37,94,38,42,40,41,95,45,43,61,92,124,39,34,58,59,125,93,123,91,46,44,60,62,47,63,126,96 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
 

                        });
function displayErrorMessage(val) {
                                alert(val);
                                if(val =="Enter Correct User Name"){
                                        document.getElementById("userName").value                        =        "<span style=color:#ff0000>Enter username</span>";
                                        document.getElementById("intialPassword").value                        =        "";
                                }if( val =="Enter Correct PassWord"){
                                        document.getElementById("intialPassword").value                        =        "";
                                }
                        }
                        function getOtp(){
                                if(document.LoginForm.userName.value=="") {
                                        document.getElementById('testi').innerHTML                         =         "<span style=color:#ff0000>Enter username</span>";
                                        document.LoginForm.userName.focus();
                                        return false;
                                }else{
                                        var userName = document.getElementById("userName").value;
                                         var responseItems="";
                                        responseItems=$.ajax({
                                                type: "GET",
                                                url:         "loginAction.do?dispatch=generateOTP&userName="+userName,
                                                async: false
                                    }).responseText;
                                       alert(responseItems);
                                           if(responseItems=="OTP Sent Successfully to your registered mobile."){
                                           document.querySelector(".dyn_table").style.display="table-row";
                                           }
                            }
                   }
                   
                   
                   function OtpRadioClick(){
                          // otpFetch
                          document.getElementById('testi').innerHTML         =         "";
                          document.getElementById("userName").value=''; 
                          document.getElementById("intialPassword").value='';
                          if(document.getElementById("otpFetch").checked == true){
                                   document.querySelector(".getOtpBtn").style.display="table-row";
                                   document.getElementById("intialPassword").disabled=true;
                          }else{
                                   document.querySelector(".getOtpBtn").style.display="none";
                                   document.querySelector(".dyn_table").style.display="none";
                                   document.getElementById("intialPassword").disabled=false;
                          }
                          if(document.getElementById("passWord").checked == true){
                                  document.querySelector(".frtpwd").style.display="table-row";
                          }else{
                                  document.querySelector(".frtpwd").style.display="none";
                          }
                          
                   }
                </script>
                <style>
                .click_btn{
                        padding-top:1px;
                }
                        .click_btn input{
                                background: #dd8e1a;
    border: none;
    color: #fff;
    font-size: 12px;
    width: 120px;
        /* height:20px; */
    border-radius: 10px;
        margin-bottom: 3px;
        padding:5px;
                        }
                        .otp_ip{
                                width: 210px;
                                left: -7px;
                                position: relative;
                        }
                .otp_ip input{
                        background: #00214e;
    border-radius: 10px;
    color: #fff;
    border: 1px solid #ffffffad;
        height: 13px;
        width: 135px !important;
        margin-bottom:10px;
        padding-left: 84px;
        
                }
                .otp_ip input::placeholder{
                        color: #fff !important;
                }
                .input_login{
                        color: #fff;
                        box-shadow:0 0 5px 2px rgb(131 146 161 / 10%) !important;
                        width: 130px;
                        margin-top: -1px;
                }
        
                input[type="text"]{
                        border: 1px solid #B2B2B2;
                        margin-top: 0px;
                         margin-left: -30px;
                        width: 100%;
                }

                .teXtWrite{
                        position: absolute;
                        font-size: 14px;
                        color: #ffffff;
                        top: 4px;
                        left: 11px;
                        border-right:1px solid #ffffff;
                        padding-right: 10px;
                }
                .login_fields{
                        margin-top: 156px;
                        margin-left: 73px;
                }
                .loginWithOTP span{
                        font-size: 14px;
                        font-weight: bold;
                        color: #ffffff;
                }
                .radioChanges{
                        margin-top: 150px;
                        margin-left: 90px
                }
                .bgChanges{
                        /*margin-top: 6px;*/
                        margin-top:40px;
                }
                .bgChanges td{
                        min-width:90px;

                }
                .getOtpBtn{
                        position: relative;
                        top: -29px;
                        left: 9px;
                }
                .click_btn input{
                        width: 100%;
                }
                .dyn_table{
                        position: relative;
                        top: -7px;
                        left: 7px;
                }
                #user-input{
                        width: 94px;
                        margin-right: 28px;
                }
.frtpwd a {
    
    font-size: 13px !important;
}
#user-input #submit{
                        border:1px solid #000000;
                }
                .text_captcha{
                        border:1px black solid;
                        width: 90px;
                        margin-left: 15px !important;
                }
                .inline{
                        display:inline-block;
                }
                #icon{
                        color: black;
                        font-size: 18px !important;
                        font-weight: bold;
                        margin-left: 8px;
                        cursor: pointer;
                        background: #ffffff;
                        border-radius: 50%;
                        padding: 4px;
                        margin-top: 2px;
                }
                #button{
                        margin-top: 10px;
                }
                #image{
                                margin-top: px;
                                /* box-shadow: 5px 5px 5px 5px gray; */
                                min-width: 55px;
                                padding: 2px;
                                font-weight: bold;
                                padding-bottom: 0px;
                                height: 20px; 
                                user-select: none;
                                /* text-decoration: line-through; */
                                font-style: italic;
                                font-size: 15px !important;
                                text-align: center;
                                border: white 1px solid;
                                margin-left: 15px;
                                border-radius: 5px;
                                color: #cf462d;
                                background-color: white;
                        }
                        #refresh-span{
                        background: unset !important;
                        border: unset !important;
                        }
                        .message{
                                color:#ff0000;
                                font-size: 15px !important;
                        }
                        input[type="text"]:focus{
                                border-color: white !important;
                                box-shadow: 0 0 10px rgba(40, 167, 69, 0.6) !important;
                        }
.newCaptcha canvas{
margin-left:20px;
}

@font-face{
  font-family: text-security-disc;
  src: url("css/text-security-disc.woff");
}

#intialPassword {
  font-family: text-security-disc;
  -webkit-text-security: disc;
}

                </style>
        </head>
        <body style="margin-top:96px;" class="login_body">
                <form name="LoginForm" action="loginAction.do" method="post">
                        <table width="688" border="0" align="center" cellpadding="0" cellspacing="0" id="nirvana_box">
                                <tr>
                                        <td align="right" style="padding-right:20px;"><table border="0" align="right" cellpadding="0" cellspacing="0">
                                                <tr>
                                                  <td height="22" style="padding-right:5px;"><a href="#" class="toplinks" style="color: black;" ><b>Help</b></a></td>
                                                  <td class="helpIcon"><a href="#" class="toplinks"><img src="images/blank.gif" alt="" width="16" height="16"></a></td>
                                                </tr>
                                        </table></td>
                                </tr>
                                <tr>
                                        <td  valign="top" class="login_bg ">
                                                <table  border="0" cellspacing="0" cellpadding="0" class="radioChanges">
                                                        <tr  style="display:none">
                                                                        <td height="35" colspan="2" class="loginWithOTP" id="loginWithOTP">
                                                                        <span >Login With </span>         <input type="radio" name="checkRadio" id="passWord" value="pswd" checked onclick="OtpRadioClick()"> <span>Password </span>
                                                                        <input type="radio" name="checkRadio" id="otpFetch" value="otp"  onclick="OtpRadioClick()"> <span>OTP </span>
                                                                        <input type="radio" name="checkRadio" id="ldapFetch" value="ldap" onclick="OtpRadioClick()"> <span>LDAP </span>
                                                                        <input type="hidden" name="checkedLdap" id="checkedLdap" value="">
                                                                        </td>
                                                                </tr>
                                                                </table>
                                                <table  border="0" cellspacing="0" cellpadding="0" class="login_fields bgChanges">
                                        <!-- <tr>
                                                        <td height="35" colspan="2" class="loginWithOTP" id="loginWithOTP">
                                                        <span >Login With </span>         <input type="radio" name="checkRadio" id="passWord" value="pswd" checked onclick="OtpRadioClick()"> <span>Password </span>
                                                        <input type="radio" name="checkRadio" id="otpFetch" value="otp"  onclick="OtpRadioClick()"> <span>OTP </span>
                                                        <input type="radio" name="checkRadio" id="ldapFetch" value="ldap" onclick="OtpRadioClick()"> <span>LDAP </span>
                                                        <input type="hidden" name="checkedLdap" id="checkedLdap" value="">
                                                        </td>
                                                </tr> -->
                                        
                                                <tr>
                                                        <td height="15px" colspan="2" class="errorMsg" style="padding-top: 5px; padding-bottom:5px;" id="testi"><ul>
                                                                <li>Error Message </li>
                                                        </ul></td>
                                                </tr>
                                                <tr>
                                                       <td></td>
                                                        <td ><label class="input_login">
                                                                <input type="text"  class="input_login" name="userName" id="userName" value="" autocomplete="off"/>
                                                        </label></td>
                                                </tr>
                                                <!--<tr>
                                                        <td><img src="images/empty_dot.gif" alt="" width="1" height="1" /></td>
                                                        <td height="6"><img src="images/empty_dot.gif" alt="" width="1" height="1" /></td>
                                                </tr>-->
                                                <tr>
                                                       <td></td>
                                                        <td><label class="input_login" style="padding-top: 9px;display: table; padding-bottom:5px;">
                                                                <input type="text"  class="input_login" name="intialPassword" id="intialPassword" value="" autocomplete="off" style="-webkit-text-security: disc;  -moz-text-security: disc;text-security: disc;"/>
                                                        </label></td>
                                                </tr>

                                                <!--<tr>
                                                        <td>&nbsp;</td>
                                                        <td height="15"><img src="images/empty_dot.gif" alt="" width="1" height="1" /></td>
                                                </tr>-->
                                                
                                                <tr class="getOtpBtn" style="display:none"><td class="click_btn" align="center"  colspan="2"><input type="button" id="tablediv"  value="Get OTP" onclick="getOtp()" autocomplete="off"></td></tr>
                                                
                                                <tr class="dyn_table" style="display: none ;"><td class="otp_ip dyn_table" id="fn" colspan="2" >
                                                <div class="teXtWrite">Enter OTP</div><input type="text" name="otp" maxlength="6" class="input_field_medium validate[minSize[6],maxSize[6],onlyNumbers]" placeholder="" id="dyn_table" autocomplete="off"></td></tr>
                                                </span>
                                                <tr >
                                                         <td><div id="user-input" class="inline newCaptcha"><canvas id="captchaCanvas" width="70" height="28" style="border:1px solid #000;"></canvas></div>
                                                <input id="captchaText" name="captchaText" type="hidden"></td>
                                                        <td><input type="text" maxlength="5" id="submit" name ="submit" placeholder="Enter captcha" autocomplete="off"></td>
                                                        
                                                </tr>
                                                <tr>
                                                        <td class="frtpwd" style="text-align: end;display:table-cell;padding-top: 10px;padding-left: 18px !important;float: left;"><a href="forgetPass.do" >Forgot&nbsp;Password </a> </td>
                                                        <td align="" colspan="2" style="padding-right:0px;    text-align: end;" >
                                                                <input type="submit" class="signinbtn" name="login" value="" id="button" onclick="set('login'); return validateFields()" />
                                                        </td>
                                                </tr>
                                        </table></td>
                                </tr>
                                <tr><td class="copyright" style="color: black;color: black;"><b>Copyright &copy;<span id="copyright_year">2024</span> Crane Global Solutions Limited. All rights reserved.</b> </td></tr>
                        </table>
                        <input type="hidden" name="dispatch" id="dispatch"/>

                </form>
                <div id="basic-modal-content">
                        <h3>Neura Help Page</h3>
                        <p>If you are having trouble logging in with your username and password, here are several options you can try:</p>
                        <ol>
                                <li>         Return to the Login Page to make another attempt.</li>
                                <li>         Modify your password by answering your 'Secret Question' in the Forgotten Password Page.</li>
                                <li>         Your browser must be set to accept a 'cookie' to login to the site.</li>
                                <li>         This website has been designed for Google Chrome. 
                                        If your are using a  different one, you may not be able to view and use the site properly. <br />
                                        
                                        
                                </li>
                                <li>         Contact your Administrator
                                        <hr style="padding:0px; margin:0px;" /><br />
                                        <b>Copyright &copy;<span id="copyright_year1"></span> Crane Global Solutions Limited. All rights reserved. </b>
                                </li>
                        </ol>
                </div>
                <!-- preload the images -->
                <div style='display:none'>
                        <img src='images/x.png' alt='' />
                </div>
                
              <script src="js/cgslEncript.js" ></script>    
                <script>
//Captcha Code start here 


let captchaValue = "";

        async function generate() {
            // Clear old input
            document.getElementById("submit").value = "";

            // Generate random captcha text
            const randomChars = "ABCDEFGHJKLMNOPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz0123456789";
            captchaValue = "";
            for (let i = 0; i < 5; i++) {
                captchaValue += randomChars.charAt(Math.floor(Math.random() * randomChars.length));
            }

            // Draw the captcha on a canvas
            const canvas = document.getElementById("captchaCanvas");
            const ctx = canvas.getContext("2d");

            // Clear the canvas
            ctx.clearRect(0, 0, canvas.width, canvas.height);

            // Add background noise for security
            ctx.fillStyle = "#f3f3f3";
            ctx.fillRect(0, 0, canvas.width, canvas.height);

            // captcha text
            ctx.font = "16px Arial";
            ctx.fillStyle = getRandomColor();
            ctx.textBaseline = "middle";
            ctx.textAlign = "center";

            // Slight randomization of text position
            const x = canvas.width / 2;
            const y = canvas.height / 2 + 3;
            ctx.fillText(captchaValue, x, y);
 //var encrypted = CryptoJS.AES.encrypt(captchaValue, "Secret Passphrase");
 document.getElementById('captchaText').value = captchaValue;
var extraVar = await encrypt(captchaValue + ",<%= System.currentTimeMillis()+3*60*1000 %>", 'FOJdhTBkMgVV4YWJjUlXlPC1KLjWJLvy');
document.getElementById('captchaText').value = extraVar;
//console.log(extraVar);
        }

         function getRandomColor() {
            const letters = "0123456789ABCDEF";
            let color = "#923209";
            /* for (let i = 0; i < 6; i++) {
                color += letters[Math.floor(Math.random() * 16)];
            } */
            return color;
        } 
//Captcha Code end here 


  async function encrypt(dataCap, key) {
//console.log("dataCap=="+dataCap);
        const cryptoKey = await crypto.subtle.importKey(
            'raw',
            new TextEncoder().encode(key.padEnd(32).substring(0, 32)),
            { name: 'AES-CBC', length: 256 },
            false,
            ['encrypt']
        );

        const iv = crypto.getRandomValues(new Uint8Array(16));

        const encrypted = await crypto.subtle.encrypt(
            { name: 'AES-CBC', iv: iv },
            cryptoKey,
            new TextEncoder().encode(dataCap)
        );
		//console.log("encrypted=="+encrypted);
        return btoa(String.fromCharCode(...iv) + String.fromCharCode(...new Uint8Array(encrypted)));


    }
       </script>
        </body>
</html>