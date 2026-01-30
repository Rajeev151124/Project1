package in.healthica.wrapr;

public class FollowUpAdvices {
	
    private String followup;
    private String followupMessage;
    public FollowUpAdvices() {}
    
    
    public FollowUpAdvices(String followup, String followupMessage) {
        this.followup = followup;
        this.followupMessage = followupMessage;
    }
    // Getters and Setters

	public String getFollowup() {
		return followup;
	}

	public void setFollowup(String followup) {
		this.followup = followup;
	}

	public String getFollowupMessage() {
		return followupMessage;
	}

	public void setFollowupMessage(String followupMessage) {
		this.followupMessage = followupMessage;
	}

	
}
