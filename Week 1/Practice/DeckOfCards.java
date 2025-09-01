import java.util.Random;
import java.util.Scanner;
public class DeckOfCards {
    public static String[] initDeck() {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
        int numOfCards = suits.length * ranks.length;
        String[] deck = new String[numOfCards];
        int idx = 0;
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[idx++] = rank + " of " + suit;
            }
        }
        return deck;
    }
    public static void shuffleDeck(String[] deck) {
        Random rand = new Random();
        for (int i = 0; i < deck.length; i++) {
            int randomCardNumber = i + rand.nextInt(deck.length - i);
            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }
    }
    public static String[][] distribute(String[] deck, int nPlayers, int nCards) {
        if (nPlayers * nCards > deck.length) return null;
        String[][] players = new String[nPlayers][nCards];
        int idx = 0;
        for (int i = 0; i < nPlayers; i++) {
            for (int j = 0; j < nCards; j++) {
                players[i][j] = deck[idx++];
            }
        }
        return players;
    }
    public static void printPlayers(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.print("Player " + (i+1) + ": ");
            for (int j = 0; j < players[i].length; j++) {
                System.out.print(players[i][j] + ", ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] deck = initDeck();
        shuffleDeck(deck);
        System.out.print("Enter number of players: ");
        int nPlayers = sc.nextInt();
        System.out.print("Enter number of cards per player: ");
        int nCards = sc.nextInt();
        String[][] players = distribute(deck, nPlayers, nCards);
        if (players == null) System.out.println("Not enough cards to distribute!");
        else printPlayers(players);
        sc.close();
    }
}
