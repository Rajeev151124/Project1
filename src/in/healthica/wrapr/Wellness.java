package in.healthica.wrapr;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public class Wellness {
	
	private String name;
    private String value;
    private JsonObject wellness = new JsonObject();
    
    public Wellness() {}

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
	public JsonObject getWellness() {
		return wellness;
	}

	public void setWellness(JsonObject wellness) {
		this.wellness = wellness;
	}


	public void addWellness(String title, JsonArray wellness) {
		this.wellness.add(title, wellness);
	}
	 
    
}
