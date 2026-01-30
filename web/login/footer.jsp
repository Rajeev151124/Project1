<%@ include file="../applyCSS.jsp" %>
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<meta http-equiv="x-ua-compatible" content="IE=9">
		
		
		<title>Neura : Footer Page</title>
		<script>
		$(document).ready(function() {
			document.getElementById("copyright_year").innerHTML  = new Date().getFullYear();
		});
		function termsCondition(){
			window.open('termsandcondition.html', 'windowname1', 'width=500, height=550, scrollbars=yes');    
			return false;
		}
		function disclaimer(){
			window.open('disclaimer.html', 'windowname1', 'width=500, height=550, scrollbars=yes');    
			return false;
		}
		$(document).ready(function() {
            // Disable autocomplete for all text input fields in the form
            $("input[type=text]").attr("autocomplete", "off");
	
        });
		</script>
    </head>
	<body>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" id="footer_box">
			<tr valign="top">
				<td height="10" colspan="2" class="fbg"><img src="images/blank.gif" alt="" width="1" height="1" /></td>
			</tr>
			<tr valign="top">
				<td width="53%" align="center" class="copyright"><b>Copyright &#x40; <span id="copyright_year">2024</span> Crane Global Solutions Limited. All rights reserved.</b> </td>
			    <td width="47%" align="center" class="copyright"><div align="right" style="padding-right:15px;" id="footer-nav"><a  href="#" style="color:#FFFFFF"  class="terms">Terms and Conditions</a>&nbsp;&nbsp;&nbsp; | &nbsp;&nbsp;&nbsp;<a href="#" style="color:#FFFFFF" class="disclaimer">Disclaimer</a> </div></td>
			</tr>
		</table>
		<div id="basic-terms-content" style="display:none;">
			<h3>CGSL Software Notice and License</h3>
			<p>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;This work (and included software, documentation such as READMEs, or other related items) is being provided by the copyright holders under the following license. By obtaining, using and/or copying this work, you (the licensee) agree that you have read, understood, and will comply with the following terms and conditions.</p>
			<p>Permission to copy, modify, and distribute this software and its documentation, with or without modification, for any purpose and without fee or royalty is hereby granted, provided that you include the following on ALL copies of the software and documentation or portions thereof, including modifications:</p>
			<ol>
				<li> The full text of this NOTICE in a location viewable to users of the redistributed or derivative work.</li>
				<li>Any pre-existing intellectual property disclaimers, notices, or terms and conditions. If none exist, the CGSL Software Short Notice should be included (hypertext is preferred, text is permitted) within the body of any redistributed or derivative code.</li>
				<li> Notice of any changes or modifications to the files, including the date changes were made. (We recommend you provide URIs to the location from which the code is derived.)</li>
			</ol>	
			<ul style="width:85%;">
				<li>THIS SOFTWARE AND DOCUMENTATION IS PROVIDED &quot;AS IS,&quot; AND COPYRIGHT HOLDERS MAKE NO REPRESENTATIONS OR WARRANTIES, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO, WARRANTIES OF MERCHANTABILITY OR FITNESS FOR ANY PARTICULAR PURPOSE OR THAT THE USE OF THE SOFTWARE OR DOCUMENTATION WILL NOT INFRINGE ANY THIRD PARTY PATENTS, COPYRIGHTS, TRADEMARKS OR OTHER RIGHTS.</li>
				<li>COPYRIGHT HOLDERS WILL NOT BE LIABLE FOR ANY DIRECT, INDIRECT, SPECIAL OR CONSEQUENTIAL DAMAGES ARISING OUT OF ANY USE OF THE SOFTWARE OR DOCUMENTATION.</li>
				<li>The name and trademarks of copyright holders may NOT be used in advertising or publicity pertaining to the software without specific, written prior permission. Title to copyright in this software and any associated documentation will at all times remain with copyright holders.
				This work is licensed under the CGSL Software Notice and License.</li>
		  </ul>
		</div>
		<div id="basic-disclaimer-content" style="display:none;">
			<p>The following terms and conditions will be deemed to have been accepted by the User on usage of the website www.CGSL.com. You are requested to read them carefully before you use the services of this site.</p>
			<ol>
				<li>The term User shall refer to the user who is browsing the site. The term CGSL shall refer to CGSL Limited. The term Site refers to www.CGSL.com owned and monitored by CGSL.    </li>
				<li>By using the Site, you agree to follow and be bound by the following terms and conditions concerning your use of the Site. CGSL may revise the Terms of Use at any time without notice to you. Areas of the Site may have different terms of use posted. If there is a conflict between the Terms of Use and terms of use posted for a specific area of the Site, the latter shall have precedence with respect to your use of that area of the Site.    </li>
				<li>CGSL may terminate User's access at any time for any reason. The provisions regarding to disclaimer of warranty, accuracy of information, and indemnification shall survive such termination. CGSL may monitor access to the Site.    </li>
				<li>All content present on this site is the exclusive property of CGSL. The software, text, images, graphics, video and audio used on this site belong to CGSL. No material from this site may be copied, modified, reproduced, republished, uploaded, transmitted, posted or distributed in any form without prior written permission from CGSL. All rights not expressly granted herein are reserved. Unauthorized use of the materials appearing on this site may violate copyright, trademark and other applicable laws, and could result in criminal or civil penalties. CGSL is a registered trademark of CGSL Limited. This trademark may not be used in any manner without prior written consent from CGSL Limited.    </li>
				<li>CGSL does not make any warranties, express or implied, including, without limitation, those of merchantability and fitness for a particular purpose, with respect to any information, data, statements or products made available on the Site.    </li>
				<li>The Site, and all content, materials, information, software, products and services provided on the Site, are provided on an "as is" and "as available" basis. CGSL expressly disclaims all warranties of any kind, whether express or implied, including, but not limited to, the implied warranties of merchantability, fitness for a particular purpose and non-infringement.    </li>
				<li>CGSL shall have no responsibility for any damage to User's computer system or loss of data that results from the download of any content, materials, information from the Site.    </li>
				<li>CGSL may change or discontinue any aspect of its website at any time, including, its content or features. CGSL reserves the right to change the terms and conditions applicable to use of the Site. Such changes shall be effective immediately upon notice, which shall be placed on the Site.    </li>
				<li>In no event will CGSL be liable for damages of any kind, including without limitation, direct, incidental or consequential damages (including, but not limited to, damages for lost profits, business interruption and loss of programs or information) arising out of the use of or inability to use CGSL's website, or any information provided on the website, or in the Products any claim attributable to errors, omissions or other inaccuracies in the Product or interpretations thereof. Some jurisdictions do not allow the limitation or exclusion of liability. Accordingly, some of the above limitations may not apply to the User.    </li>
				<li>User agrees to indemnify, defend and hold CGSL harmless from and against all losses, expenses, damages and costs, including reasonable attorneys' fees, arising out of or relating to any misuse by the User of the content and services provided on the Site.    </li>
				<li>The information contained in the Site has been obtained from sources believed to be reliable. CGSL disclaims all warranties as to the accuracy, completeness or adequacy of such information.    </li>
				<li>CGSL makes no warranty that: (a) the Site will meet your requirements; (b) the Site will be available on an uninterrupted, timely, secure, or error-free basis; (c) the results that may be obtained from the use of the Site or any services offered through the Site will be accurate or reliable.    </li>
				<li>The User's right to privacy is of paramount importance to CGSL. Any information provided by the User will not be shared with any third party. CGSL reserves the right to use the information to provide the User a more personalized online experience.    </li>
				<li>The Site provides links to web sites and access to content, products and services from third parties, including users, advertisers, affiliates and sponsors of the Site. You agree that CGSL is not responsible for the availability of, and content provided on, third party web sites. The User is requested to peruse the policies posted by other web sites regarding privacy and other topics before use. CGSL is not responsible for third party content accessible through the Site, including opinions, advice, statements and advertisements, and User shall bear all risks associated with the use of such content. CGSL is not responsible for any loss or damage of any sort User may incur from dealing with any third party. </li>
			</ol>
		</div>
</body>
</html>	