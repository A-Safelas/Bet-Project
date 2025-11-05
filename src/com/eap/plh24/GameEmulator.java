package com.eap.plh24;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

//Η συγκεκριμένη κλάση χρησιμοποιείται κατά την εκτέλεση του προγράμματος, για την τυχαία παραγωγή των αποτελεσμάτων των αγώνων.
public class GameEmulator {
    private static GameEmulator instance;
	//Αντικείμενο που μπορεί να χρησιμοποιηθεί για την παραγωγή τυχαίων αριθμών
    Random r = new Random();
	//Η συγκεκριμένη δομή HashMap θα μας βοηθήσει να αντιστοιχήσουμε κάθε αγώνα με ένα αποτέλεσμα.
	//Συγκεκριμένα, για κάθε μοναδικό όνομα αγώνα (πρώτη παράμετρος String),
	//θα αντιστοιχούμε ένα μονάδικο αποτέλεσμα (1-Χ-2) ή (1-2), ανάλογα με το είδος του αγώνα (ποδόσφαιρο ή μπάσκετ)
    private final Map<String,String> emulatedGamesResults = new HashMap<>();
    //Διαθέσιμες επιλογές για ποδόσφαιρο
    private final String[] footballChoices = FootballBet.getChoices().toArray(new String[0]);
    //Διαθέσιμες επιλογές για μπάσκετ
    private final String[] basketballChoices = BasketballBet.getChoices().toArray(new String[0]);
    // Private constructor για την singleton
    private GameEmulator() {

    }
    //Μεθοδος για την ληψη του instance
    public static GameEmulator getInstance() {
        if (instance == null) {
            instance = new GameEmulator();  // Initialize the instance
        }
        return instance;
    }
    //Η μέθοδος αυτή παράγει τα δεδομένα του HashMap "emulatedGamesResults"
	//π.χ. ότι στον αγώνα ποδοσφαίρου "Βραζιλία-Ν.Κορέα" αντιστοιχεί το αποτέλεσμα "1"
    public void doGameEmulation(){
        BetOrganization betOrganization = BetOrganization.getInstance();
        //basketball bets
        betOrganization.getBetList().stream()
                //filter μονο για μπασκετ
                .filter(bet -> bet instanceof BasketballBet)
                //αποτελεσμα αγωνα
                .forEach(bet -> emulatedGamesResults.put(
                        bet.getGame(),
                        basketballChoices[r.nextInt(basketballChoices.length)]
                ));
        //football bets
        betOrganization.getBetList().stream()
                //filter μονο για ποδοσφαιρο
                .filter(bet -> bet instanceof FootballBet)
                //αποτελεσμα αγωνα
                .forEach(bet -> emulatedGamesResults.put(
                        bet.getGame(),
                        footballChoices[r.nextInt(footballChoices.length)]
                ));
    }
    public Map<String, String> getEmulatedGamesResults() {

        return emulatedGamesResults;
    }
}
