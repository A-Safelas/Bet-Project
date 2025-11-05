package com.eap.plh24;

import java.util.List;

public class BasketballBet extends Bet{
    //Η κλάση περιέχει τις διαθέσιμες εκβάσεις ενός αγώνα μπάσκετ. 
	//1:Νικήτρια η πρώτη ομάδα, 2:Νικήτρια η δεύτερη ομάδα
    private static final List<String> choices = List.of("1","2");
    //Η μέθοδος επιστρέφει τη λίστα των διαθέσιμων επιλογών για έναν αγώνα μπάσκετ
    public BasketballBet(String game, double odds) {
        super(game, odds);
    }
	public static List<String> getChoices() {
        return choices;
    }
}
