package id.co.xl.rbt.model;

public class Config {
	private String channel;
	private String header;
	private String name;
	private String value;
	private String description;
	
	public String getChannel() {
		return channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}
	public String getHeader() {
		return header;
	}
	public void setHeader(String header) {
		this.header = header;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String toString()
	{
		StringBuilder sb = new StringBuilder();
		sb.append("Config : channel["+channel+"] header["+header+"] name["+name+"] value["+value+"] description["+description+"]");
		return sb.toString();
	}
}
