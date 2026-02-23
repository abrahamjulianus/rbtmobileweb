package id.co.xl.rbt.model;

public class BuyForm {
	
	private String crypt;
	private String token;
	private String msisdn;
	private String artist;	
	private String title;
	private String mcode;
	private String vcode;
	private String kd_free;
	private String kd_5k;
	private String kd_3k;
	private String kd_2k;
	private String kd_1k;
	private String purch_type;
	
	public String getCrypt() {
		return crypt;
	}
	public void setCrypt(String crypt) {
		this.crypt = crypt;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getMsisdn() {
		return msisdn;
	}
	public void setMsisdn(String msisdn) {
		this.msisdn = msisdn;
	}	
	public String getArtist() {
		return artist;
	}
	public void setArtist(String artist) {
		this.artist = artist;
	}	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}	
	public String getMcode() {
		return mcode;
	}
	public void setMcode(String mcode) {
		this.mcode = mcode;
	}
	public String getVcode() {
		return vcode;
	}
	public void setVcode(String vcode) {
		this.vcode = vcode;
	}
	public String getKd_free() {
		return kd_free;
	}
	public void setKd_free(String kd_free) {
		this.kd_free = kd_free;
	}	
	public String getKd_5k() {
		return kd_5k;
	}
	public void setKd_5k(String kd_5k) {
		this.kd_5k = kd_5k;
	}	
	public String getKd_3k() {
		return kd_3k;
	}
	public void setKd_3k(String kd_3k) {
		this.kd_3k = kd_3k;
	}
	public String getKd_2k() {
		return kd_2k;
	}
	public void setKd_2k(String kd_2k) {
		this.kd_2k = kd_2k;
	}
	public String getKd_1k() {
		return kd_1k;
	}
	public void setKd_1k(String kd_1k) {
		this.kd_1k = kd_1k;
	}
	public String getPurch_type() {
		return purch_type;
	}
	public void setPurch_type(String purch_type) {
		this.purch_type = purch_type;
	}	
	
	public String toString()
	{
		StringBuilder sb = new StringBuilder();
		sb.append("BuyForm : crypt["+crypt+"] token["+token+"] msisdn["+msisdn+"] artist["+artist+"] title["+title+"] mcode["+mcode+"] "
				+ "vcode["+vcode+"] kd_free["+kd_free+"] kd_5k["+kd_5k+"] kd_3k["+kd_3k+"] kd_2k["+kd_2k+"] kd_1k["+kd_1k+"] purch_type["+purch_type+"]");
		return sb.toString();
	}
}
