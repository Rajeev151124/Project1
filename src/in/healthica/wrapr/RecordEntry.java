package in.healthica.wrapr;

import java.util.Date;

public class RecordEntry {
	private String id;
	private String title;
	private Date timestamp;

	public RecordEntry(String id, String title, Date timestamp)
	{
		this.id = id;
		this.title = title;
		this.timestamp = timestamp;
	}
	
	
	public RecordEntry(String id, String title)
	{
		this.id = id;
		this.title = title;
		this.timestamp = new Date(0);
	}
	
	public String getId() {
		return this.id;
	}
	
	public String getTitle() {
		return this.title;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}


	public Date getTimestamp() {
		return timestamp;
	}


	public void setTimestamp(Date timestamp) {
		this.timestamp = timestamp;
	}
}
