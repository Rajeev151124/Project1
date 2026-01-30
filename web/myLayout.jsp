<%@ taglib uri="http://struts.apache.org/tags-tiles" prefix="tiles" %>

<html>
	<head>
		<title>..:: Neura ::..</title>
	<script>
		   /* $(document).ready(function() {
            // Disable autocomplete for all text input fields in the form
				$("input[type=text]").attr("autocomplete", "off");
			});*/
	</script>

	</head>  	
	<body>
		<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<td width="100%" colspan="2" valign="top" height="63" class="mainHeader">
					<tiles:insert attribute="header"/>
				</td>
			</tr>
			<tr>
				<td width="15%" valign="top" height="100%" id="content_left_panel"  class="menuPart">
					<tiles:insert attribute="menu"/>
				</td>
				<td width="100%" valign="top" height="100%">
					<tiles:insert attribute="body"/>
				</td>
			</tr>
			<tr>
				<td width="100%" colspan="2" valign="top">
					<tiles:insert attribute="footer"/>
				</td>
			</tr>
		</table>
	</body>
</html>