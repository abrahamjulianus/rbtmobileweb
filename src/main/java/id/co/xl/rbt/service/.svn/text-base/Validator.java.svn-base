package id.co.xl.rbt.service;

//import java.io.File;

import org.springframework.stereotype.Service;

@Service
public class Validator {
		
	public static String getWebSoundPath(String vcode) 
	{
		return "/media/wav/"
				+ vcode.substring(0, 1) + "/" + vcode.substring(1, 4) + "/"
				+ vcode.substring(4, 7) + "/" + vcode.substring(7, 10) + "/"
				+ vcode.substring(10, 13) + "/" + vcode.substring(13) + "/"
				+ vcode + ".wav";
	}
	
	public static String getWebImgPath(String vcode) 
	{
		String pathImage = "/media/png/"
				+ vcode.substring(0, 1) + "/" + vcode.substring(1, 4) + "/"
				+ vcode.substring(4, 7) + "/" + vcode.substring(7, 10) + "/"
				+ vcode.substring(10, 13) + "/" + vcode.substring(13) + "/"
				+ vcode + ".png";
		
		/*String pathmobileweb = "/mobileweb"+pathImage;
		
		File f = new File(pathmobileweb);
		//System.out.println(f.toString());
		//System.out.println(f.getAbsolutePath());
		//System.out.println(f.getPath());
		if(f.exists()){
			
		}else{
			pathImage = "/img/rbt.png";
		}*/
		
		return pathImage;
	}
	
	public static String validateLength (String wording, int wording_long) {
		if (wording.length() > wording_long) 
		{
			wording = wording.substring(0, wording_long - 2) + "..";
		}else{
			if(wording.length() == wording_long){
				//noproblem
			}else{
				int needspace = wording_long - wording.length();
				for(int i=0;i<needspace;i++){
					wording = wording+" ";
				}
			}
		}
		return wording;
	}
}