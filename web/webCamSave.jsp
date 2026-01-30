<%@ page import="java.io.*"%>
<%@ page import="java.lang.*"%>
<%@ page import="java.awt.Color"%>
<%@ page import="java.awt.image.BufferedImage"%>
<%@ page import="java.io.ByteArrayInputStream"%>;
<%@ page import="java.util.Random"%>
<%@ page import="javax.imageio.ImageIO"%>
<%@ page import="com.sun.enterprise.util.StringUtils"%>
<%@ page import="org.apache.commons.codec.binary.Base64"%>
<% 	try	{
		String png = new String(request.getParameter("image"));
		String s[]=png.split(",");
		png			=	 s[1];
		String decoded = StringUtils.replace(png, "%2F", "/");
		Base64 decoder = new Base64();
		byte[] imgBytes = decoder.decodeBase64(decoded);
		BufferedImage image = ImageIO.read(new ByteArrayInputStream(imgBytes));
		Random rand = new Random();
		int randNum=rand.nextInt();	
		ImageIO.write(image, "png",new File("C:\\"+randNum+".png"));
		response.setContentType("text/text;charset=utf-8");
			response.setHeader("cache-control", "no-cache");
			response.getWriter().print(randNum);
	} catch(Exception e) {
		e.printStackTrace();
	}	%>