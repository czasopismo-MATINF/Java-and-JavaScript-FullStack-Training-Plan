package poker;
import java.util.List;

public class MainPoker {

	public static void main(String[] args) throws Exception {
		for(int decks = 0; decks < 100000; ++decks) {
			Deck d = new Deck();
			//d.print();
			List<Card> pokerHand;
			for(int i = 0; i < 10; ++i) {
				pokerHand = d.getPokerHand();
				if(Deck.isPoker(pokerHand)) {
					System.out.println("Mam pokera");
					Deck.printHand(pokerHand);
				} else if(Deck.isColor(pokerHand)) {
					//System.out.println("Mam kolor.");
					//Deck.printHand(pokerHand);
				} else if(Deck.isFull(pokerHand)) {
					//System.out.println("Mam fula");
					//Deck.printHand(pokerHand);
				} else if(Deck.isFourOfAKind(pokerHand)) {
					//System.out.println("Mam 4");
					//Deck.printHand(pokerHand);
				} else if(Deck.isThreeOfAKind(pokerHand)) {
					//System.out.println("Mam 3");
					//Deck.printHand(pokerHand);
				} else if(Deck.isStraight(pokerHand)) {
					//System.out.println("Mam strita");
					//Deck.printHand(pokerHand);
				} else if(Deck.is2Pairs(pokerHand)) {
					//System.out.println("Mam 2 pairs");
					//Deck.printHand(pokerHand);
				} else if(Deck.isPair(pokerHand)) {
					//System.out.println("Mam pare");
					//Deck.printHand(pokerHand);
				}
			}
		}
		
	}

}
