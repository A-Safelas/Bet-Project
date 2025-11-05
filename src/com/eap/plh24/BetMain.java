package com.eap.plh24;

import java.util.Map;

public class BetMain {
	public static void main(String[] args) {
		BetOrganization bo = BetOrganization.getInstance();
		//Κατά την προσομοίωση ΔΕΝ ζητούνται δεδομένα εισόδου στο πρόγραμμα
		//Όλα τα δεδομένα είναι hardcoded μέσα στον κώδικά σας
		//1.Δημιουργία διαθέσιμων στοιχημάτων για το ποδόσφαιρο
		Bet basketballBet1 = new BasketballBet("Chicago Bulls vs Milwaukee Bucks", 1.8);
		Bet basketballBet2 = new BasketballBet("Boston Celtics vs Brooklyn Nets", 1.4);
		Bet basketballBet3 = new BasketballBet("Los Angeles Lakers vs Golden State Warriors", 2.3);
		Bet basketballBet4 = new BasketballBet("Toronto Raptors vs Philadelphia 76ers",1.2);
		Bet basketballBet5 = new BasketballBet("Atlanta Hawks vs Orlando Magic",1.5);
		//2.Δημιουργία διαθέσιμων στοιχημάτων για το μπάσκετ
		Bet footballBet1 = new FootballBet("Manchester United vs Manchester City", 1.7);
		Bet footballBet2 = new FootballBet("Liverpool vs Arsenal", 1.9);
		Bet footballBet3 = new FootballBet("Chelsea vs Leicester City", 1.1);
		Bet footballBet4 = new FootballBet("Juventus vs AC Milan", 1.3);
		Bet footballBet5 = new FootballBet("Barcelona vs Real Madrid", 1.6);
		// Προσθηκη των bets στο συστημα
		bo.addBet(basketballBet1);
		bo.addBet(basketballBet2);
		bo.addBet(basketballBet3);
		bo.addBet(basketballBet4);
		bo.addBet(basketballBet5);

		bo.addBet(footballBet1);
		bo.addBet(footballBet2);
		bo.addBet(footballBet3);
		bo.addBet(footballBet4);
		bo.addBet(footballBet5);
		//3.Δημιουργία παιχτών
		Customer customer1 = new Customer("Ethan Parker");
		Customer customer2 = new Customer("Madison Clark");
		GoldCustomer customer3 = new GoldCustomer("Olivia Davis");
		GoldCustomer customer4 = new GoldCustomer("Jackson Lewis");
		PlatinumCustomer customer5 = new PlatinumCustomer("Noah Carter");
		PlatinumCustomer customer6 = new PlatinumCustomer("Sophia Turner");
		//4.Δημιουργία στοιχημάτων των παιχτών
		CustomerBet Ethan1 = new CustomerBet("Los Angeles Lakers vs Golden State Warriors","Basketball",90,"1");
		CustomerBet Ethan2 = new CustomerBet("Juventus vs AC Milan","Football",20,"X");
		CustomerBet Madison1 = new CustomerBet("Chelsea vs Leicester City","Football",58,"2");
		CustomerBet Madison2 = new CustomerBet("Atlanta Hawks vs Orlando Magic","Basketball",46,"1");
		CustomerBet Olivia1 = new CustomerBet("Barcelona vs Real Madrid","Football",900,"1");
		CustomerBet Olivia2 = new CustomerBet("Liverpool vs Arsenal","Football",200,"2");
		CustomerBet Jackson1 = new CustomerBet("Manchester United vs Manchester City","Football",800,"X");
		CustomerBet Jackson2 = new CustomerBet("Boston Celtics vs Brooklyn Nets","Basketball",400,"2");
		CustomerBet Noah1 = new CustomerBet("Los Angeles Lakers vs Golden State Warriors","Basketball",1800,"2");
		CustomerBet Noah2 = new CustomerBet("Toronto Raptors vs Philadelphia 76ers","Basketball",1200,"1");
		CustomerBet Sophia1 = new CustomerBet("Barcelona vs Real Madrid","Football",1450,"2");
		CustomerBet Sophia2 = new CustomerBet("Chelsea vs Leicester City","Football",1608,"X");

		customer1.addCustomerBet(Ethan1);
		customer1.addCustomerBet(Ethan2);
		customer2.addCustomerBet(Madison1);
		customer2.addCustomerBet(Madison2);
		customer3.addCustomerBet(Olivia1);
		customer3.addCustomerBet(Olivia2);
		customer4.addCustomerBet(Jackson1);
		customer4.addCustomerBet(Jackson2);
		customer5.addCustomerBet(Noah1);
		customer5.addCustomerBet(Noah2);
		customer6.addCustomerBet(Sophia1);
		customer6.addCustomerBet(Sophia2);
		//5.Προσθήκη παιχτών στο σύστημα
		bo.addCustomer(customer1);
		bo.addCustomer(customer2);
		bo.addCustomer(customer3);
		bo.addCustomer(customer4);
		bo.addCustomer(customer5);
		bo.addCustomer(customer6);
		//6.Προσομοίωση αγώνων
		GameEmulator emulator = GameEmulator.getInstance();
		emulator.doGameEmulation();
		//Map για να αποθηκευονται τα αποτελεσματα των αγωνων
		Map<String, String> results = emulator.getEmulatedGamesResults();
		//7.Προβολή συνολικών αποτελεσμάτων παιχτών
		System.out.println("Game Results:");
		results.forEach((game, result) -> System.out.println(game + " -> " + result));
		bo.showCustomersResults();
		//8.Και εγγραφή αυτών σε αρχείο κειμένου
		bo.printCustomersResultsToTextFile();
	}
}
