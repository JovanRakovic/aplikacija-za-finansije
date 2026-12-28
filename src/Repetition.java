public enum Repetition{
	ONCE	("Jendom"),
	DAILY	("Dnevno"),
	WEEKLY	("Nedeljno"),
	MONTHLY	("Mjesecno"),
	YEARLY	("Godisnje");
	
	private String action;

    public String getAction()
    {
        return this.action;
    }

    private Repetition(String action)
    {
        this.action = action;
    }
}
