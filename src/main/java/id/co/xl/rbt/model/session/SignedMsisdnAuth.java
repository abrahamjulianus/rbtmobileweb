package id.co.xl.rbt.model.session;

public class SignedMsisdnAuth {
	private String msisdn;
	private long timestamp;
	private String sign;
	
	public String getMsisdn() {
		return msisdn;
	}
	public void setMsisdn(String msisdn) {
		this.msisdn = msisdn;
	}
	public long getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}
	public String getSign() {
		return sign;
	}
	public void setSign(String sign) {
		this.sign = sign;
	}
	@Override
	public String toString() {
		return "SignedMsisdnAuth [msisdn=" + msisdn + ", timestamp=" + timestamp + ", sign=" + sign + "]";
	}
	
}
