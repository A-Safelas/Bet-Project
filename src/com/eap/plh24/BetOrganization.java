package com.eap.plh24;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BetOrganization {
	//Λίστα με τους διαθέσιμους παίχτες
	private final List<Customer> cList = new ArrayList<>();
	//Λίστα με τα διαθέσιμα στοιχήματα για αγώνες ποδοσφαίρου και μπάσκετ
	private final List<Bet> betList = new ArrayList<>();
	private static BetOrganization instance;
	private BetOrganization() {
	}
	public static BetOrganization getInstance() {
		if (instance == null) {
			instance = new BetOrganization();
		}
		return instance;
	}
	public boolean checkCustomerBetInList(CustomerBet customerBet){
		for (Bet bet : betList){
			if (bet.getGame().equals(customerBet.getBetName()))
				return true;
		}
		return false;
	}
	public List<Bet> getBetList() {
		return betList;
	}
	public void addCustomer(Customer customer) {
		cList.add(customer);
	}
	public void addBet(Bet bet) {
		betList.add(bet);
	}
	//Η μέθοδος υπολογίζει τα κέρδη του παίχτη που δίδεται ως παράμετρός της.
	//Πιο συγκεκριμένα, η παράμετρος αφορά στην λίστα στοιχημάτων του εκάστοτε παίχτη
	private double calculateGainsPerCustomer(IGiveBetList customer) {
		double totalGains = 0.0;
		//Ληψη αποτελεσματων απο το GameEmulator
		GameEmulator emulator = GameEmulator.getInstance();
		Map<String, String> results = emulator.getEmulatedGamesResults();
		//Προσπεραση ολων των bet απο τους παιχτες
		for (CustomerBet customerBet : customer.getCustomerBetList()) {
			String game = customerBet.getBetName();
			//Check εαν ταιριαζουν οι αγωνες με τις επιλογες του παιχτη
			if (results.containsKey(game) && results.get(game).equals(customerBet.getChoice())) {
				//Βρισκουμε το bet στη λιστα
				Bet bet = betList.stream()
						.filter(b -> b.getGame().equals(game))
						.findFirst()
						.orElse(null);
				//Εαν υπαρχει υπολογιζεται το αποτελεσμα
				if (bet != null) {
					totalGains += customerBet.getStake() * bet.getOdd();
				}
			}
		}
		totalGains = Math.ceil(totalGains);
		return totalGains;
	}
	public void showCustomersResults(){
		System.out.println("------------------Results-------------------");
		for (Customer customer : cList){
			System.out.println("####################################");
			System.out.println("Customer name: "+customer.getName());
			System.out.println("Customer money paid: "+customer.getMoneyPlayed());
			System.out.println("Customer gains: "+ calculateGainsPerCustomer(customer));
		}
		System.out.println("--------------End-of-Results----------------");
	}
	//Εγγραφή των αποτελεσμάτων των παιχτών στο αρχείο κειμένου "bet-results.txt"
	//Το αρχείο αυτό θα αντικαθίσταται από νέο αρχείο, κάθε φορά που εκτελείται το πρόγραμμα (δεν κρατάμε τα προηγούμενα δεδομένα)
	//Το format του αρχείου να είναι ίδιο με την εκτύπωση των αποτελεσμάτων (showCustomersResults)
	public void printCustomersResultsToTextFile(){
		try (FileWriter writer = new FileWriter("bet-results.txt")) {
			writer.write("------------------Results-------------------\n");
			for (Customer customer : cList) {
				writer.write("####################################\n");
				writer.write("Customer name: " + customer.getName() + "\n");
				writer.write("Customer money paid: " + customer.getMoneyPlayed() + "\n");
				writer.write("Customer gains: " + calculateGainsPerCustomer(customer) + "\n");
			}
			writer.write("--------------End-of-Results----------------\n");
		} catch (IOException e) {
			System.err.println("Error writing to file: " + e.getMessage());
		}
	}
}
