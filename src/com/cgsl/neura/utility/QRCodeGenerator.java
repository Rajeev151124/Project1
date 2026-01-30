/**
 * 
 */
package com.cgsl.neura.utility;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import net.glxn.qrgen.QRCode;
import net.glxn.qrgen.image.ImageType;

import org.apache.log4j.Logger;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;

/**
 * Mar 21, 2013
 * @author anil.kumar
 * @version
 */
public class QRCodeGenerator {
	public static void getQRCode(String msg,String path,String fileName){
		org.apache.log4j.Logger log					=	Logger.getLogger(QRCodeGenerator.class);
		try {
			ByteArrayOutputStream out = QRCode.from(msg).withSize(94, 94).to(ImageType.PNG).stream();
			FileOutputStream fout = new FileOutputStream(new File(path,fileName));
			fout.write(out.toByteArray());
			fout.flush();
			fout.close();
		} catch (FileNotFoundException e) {
			log.error(e);
		} catch (IOException e) {
			log.error(e);
		}
		try{
			BitMatrix bitMatrix;
		//  Write Barcode
            bitMatrix = new Code128Writer().encode(msg, BarcodeFormat.CODE_128, 300, 30, null);
            String fName=fileName.substring(0,10);
            MatrixToImageWriter.writeToStream(bitMatrix,"png",new FileOutputStream(new File(path,fName+".png")));
           // MatrixToImageWriter.writeToFile(matrix, format, file)
        }catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
	}
}
