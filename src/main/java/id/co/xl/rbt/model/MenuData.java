package id.co.xl.rbt.model;

public class MenuData {
	private String headerId;
	private String headerName;
	private String detailName;
	//private String detailLink;
	private String detailImg;
	private String detailType;
	private String detailMcode;
	private String detailVcode;
	private String detailArtist;
	private String detailTitle;
	private String detailArtist_short;
	private String detailTitle_short;
	private String detailAttr;	
	private String detailPurc;
	private String detailDesc;
	private String detailStartdate;
	private String detailEnddate;
	private String pathSong;
	private String pathImg;
	
	public String getHeaderId() {
		return headerId;
	}
	public void setHeaderId(String headerId) {
		this.headerId = headerId;
	}
	public String getHeaderName() {
		return headerName;
	}
	public void setHeaderName(String headerName) {
		this.headerName = headerName;
	}
	public String getDetailName() {
		return detailName;
	}
	public void setDetailName(String detailName) {
		this.detailName = detailName;
	}
	/*public String getDetailLink() {
		return detailLink;
	}
	public void setDetailLink(String detailLink) {
		this.detailLink = detailLink;
	}*/
	public String getDetailImg() {
		return detailImg;
	}
	public void setDetailImg(String detailImg) {
		this.detailImg = detailImg;
	}	
	public String getDetailType() {
		return detailType;
	}
	public void setDetailType(String detailType) {
		this.detailType = detailType;
	}	
	public String getDetailMcode() {
		return detailMcode;
	}
	public void setDetailMcode(String detailMcode) {
		this.detailMcode = detailMcode;
	}	
	public String getDetailVcode() {
		return detailVcode;
	}
	public void setDetailVcode(String detailVcode) {
		this.detailVcode = detailVcode;
	}
	public String getDetailArtist() {
		return detailArtist;
	}
	public void setDetailArtist(String detailArtist) {
		this.detailArtist = detailArtist;
	}
	public String getDetailTitle() {
		return detailTitle;
	}
	public void setDetailTitle(String detailTitle) {
		this.detailTitle = detailTitle;
	}
	public String getDetailArtist_short() {
		return detailArtist_short;
	}
	public void setDetailArtist_short(String detailArtist_short) {
		this.detailArtist_short = detailArtist_short;
	}
	public String getDetailTitle_short() {
		return detailTitle_short;
	}
	public void setDetailTitle_short(String detailTitle_short) {
		this.detailTitle_short = detailTitle_short;
	}
	public String getDetailAttr() {
		return detailAttr;
	}
	public void setDetailAttr(String detailAttr) {
		this.detailAttr = detailAttr;
	}
	public String getDetailPurc() {
		return detailPurc;
	}
	public void setDetailPurc(String detailPurc) {
		this.detailPurc = detailPurc;
	}
	public String getDetailDesc() {
		return detailDesc;
	}
	public void setDetailDesc(String detailDesc) {
		this.detailDesc = detailDesc;
	}
	public String getDetailStartdate() {
		return detailStartdate;
	}
	public void setDetailStartdate(String detailStartdate) {
		this.detailStartdate = detailStartdate;
	}
	public String getDetailEnddate() {
		return detailEnddate;
	}
	public void setDetailEnddate(String detailEnddate) {
		this.detailEnddate = detailEnddate;
	}
	public String getPathSong() {
		return pathSong;
	}
	public void setPathSong(String pathSong) {
		this.pathSong = pathSong;
	}
	public String getPathImg() {
		return pathImg;
	}
	public void setPathImg(String pathImg) {
		this.pathImg = pathImg;
	}
	
	public String toString()
	{
		StringBuilder sb = new StringBuilder();
		sb.append("MenuData : headerId["+headerId+"] headerName["+headerName+"] detailName["+detailName+"] detailImg["+detailImg+"] "
				+ "detailType["+detailType+"] detailMcode["+detailMcode+"] detailVcode["+detailVcode+"] detailArtist["+detailArtist+"] detailTitle["+detailTitle+"] detailAttr["+detailAttr+"] "
				+ "detailPurc["+detailPurc+"] detailDesc["+detailDesc+"] detailStartdate["+detailStartdate+"] detailEnddate["+detailEnddate+"]");
		//detailLink["+detailLink+"] 
		return sb.toString();
	}
}
