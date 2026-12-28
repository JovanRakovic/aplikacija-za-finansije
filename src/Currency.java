public  enum Currency{ // Konverzija se uvijek gleda kao euro -> [izabrana valuta]
	EURO	("EUR", 1.0		),
	DOLAR	("USD", 1.07	),
	POUND	("GBP", 0.84	),
	RSD		("RSD", 117.72	),
	UAH		("UAH", 48.08	);
	
	private String code;
	private double conversion;

    public String GetCode()
    {
        return this.code;
    }
    
    public double GetConversion() {
    	return this.conversion;
    }

    private Currency(String code, double conversion)
    {
        this.code = code;
        this.conversion = conversion;
    }
}