package poker;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Deck {

	private List<Card> karty = new LinkedList<Card>();
	
	public Deck() {
		int k = 0;
		for(int i = 2; i <= 14; ++i) {
			for(int j = 1; j <= 4; ++j) {
				this.karty.add(new Card(i,j));
			}
		}
		Random r = new Random();
		for(int i = 1; i <= 100; ++i) {
			int m1 = r.nextInt(52);
			int m2 = r.nextInt(52);
			if(m1 != m2) {
				Card c = this.karty.remove(m1);
				this.karty.add(m2, c);
			}
		}
	}
	
	public void print() {
		for(Card c : this.karty) {
			System.out.print(c);
			System.out.print(" ");
		}
		System.out.println();
	}
	
	public List<Card> getPokerHand() throws Exception {
		if(this.karty.size() < 5) throw new Exception("Za mala ilosc kart.");
		List<Card> ret = new ArrayList<Card>();
		for(int i = 0; i < 5; ++i) {
			ret.add(this.karty.remove(0));
		}
		return ret;
	}
	
	public static boolean isPoker(List<Card> hand) throws Exception {
		List<Card> list = new ArrayList<Card>();
		if(hand.size() != 5) throw new Exception("Hand does not have 5 cards.");
		list.add(hand.get(0));
		for(int i = 0; i < 4; ++i) {
			int j = 0;
			while(j < i + 1 && list.get(j).getRankInt() >= hand.get(i+1).getRankInt()) ++j;
			list.add(j, hand.get(i+1));
		}
		//Deck.printHand(list);
		int color = list.get(0).getColorInt();
		boolean ret = true;
		for(int i = 1; i < list.size(); ++i) {
			if(list.get(i).getColorInt() != color) {
				ret = false;
			}
		}
		int rank = list.get(0).getRankInt();
		for(int i = 1; i < list.size(); ++i) {
			if(list.get(i).getRankInt() != list.get(i-1).getRankInt() - 1) {
				ret = false;
			}
		}
		return ret;
	}
	
	public static boolean isColor(List<Card> hand) throws Exception {
		if(hand.size() != 5) throw new Exception("Hand does not have 5 cards.");
		if(Deck.isPoker(hand)) return false;
		int color = hand.get(0).getColorInt();
		for(int i = 1; i < hand.size(); ++i) {
			if(hand.get(i).getColorInt() != color) {
				return false;
			}
		}
		return true;
	}
	
	public static boolean isFull(List<Card> hand) throws Exception {
		List<Card> list = new ArrayList<Card>();
		if(hand.size() != 5) throw new Exception("Hand does not have 5 cards.");
		list.add(hand.get(0));
		for(int i = 0; i < 4; ++i) {
			int j = 0;
			while(j < i + 1 && list.get(j).getRankInt() >= hand.get(i+1).getRankInt()) ++j;
			list.add(j, hand.get(i+1));
		}
		if(	
			(list.get(0).getRankInt() == list.get(1).getRankInt() &&
			list.get(1).getRankInt() == list.get(2).getRankInt() &&
			list.get(3).getRankInt() == list.get(4).getRankInt() &&
			list.get(0).getRankInt() != list.get(3).getRankInt()
			) ||
			(list.get(0).getRankInt() == list.get(1).getRankInt() &&
			list.get(2).getRankInt() == list.get(3).getRankInt() &&
			list.get(3).getRankInt() == list.get(4).getRankInt() &&
			list.get(0).getRankInt() != list.get(2).getRankInt()
			)
		) return true;
		return false;
	}
	
	public static boolean isFourOfAKind(List<Card> hand) throws Exception {
		if(hand.size() != 5) throw new Exception("Hand does not have 5 cards.");
		List<Card> list = new ArrayList<Card>();
		if(hand.size() != 5) throw new Exception("Hand does not have 5 cards.");
		list.add(hand.get(0));
		for(int i = 0; i < 4; ++i) {
			int j = 0;
			while(j < i + 1 && list.get(j).getRankInt() >= hand.get(i+1).getRankInt()) ++j;
			list.add(j, hand.get(i+1));
		}
		if(	(list.get(0).getRankInt() == list.get(1).getRankInt() &&
			list.get(1).getRankInt() == list.get(2).getRankInt() &&
			list.get(2).getRankInt() == list.get(3).getRankInt()
			) ||
			(list.get(3).getRankInt() == list.get(4).getRankInt() &&
			list.get(1).getRankInt() == list.get(2).getRankInt() &&
			list.get(2).getRankInt() == list.get(3).getRankInt()	
			)
		) return true;
		return false;
	}
	
	public static boolean isThreeOfAKind(List<Card> hand) throws Exception {
		if(hand.size() != 5) throw new Exception("Hand does not have 5 cards.");
		List<Card> list = new ArrayList<Card>();
		list.add(hand.get(0));
		for(int i = 0; i < 4; ++i) {
			int j = 0;
			while(j < i + 1 && list.get(j).getRankInt() >= hand.get(i+1).getRankInt()) ++j;
			list.add(j, hand.get(i+1));
		}
		if(Deck.isFull(hand)) return false;
		if(Deck.isFourOfAKind(hand)) return false;
		if(	(list.get(0).getRankInt() == list.get(1).getRankInt() &&
			list.get(1).getRankInt() == list.get(2).getRankInt()
			) ||
			(list.get(1).getRankInt() == list.get(2).getRankInt() &&
			list.get(2).getRankInt() == list.get(3).getRankInt()	
			) ||
			(list.get(2).getRankInt() == list.get(3).getRankInt() &&
			list.get(3).getRankInt() == list.get(4).getRankInt()	
			)
		) return true;
		return false;
	}
	
	public static boolean isStraight(List<Card> hand) throws Exception {
		List<Card> list = new ArrayList<Card>();
		if(hand.size() != 5) throw new Exception("Hand does not have 5 cards.");
		list.add(hand.get(0));
		for(int i = 0; i < 4; ++i) {
			int j = 0;
			while(j < i + 1 && list.get(j).getRankInt() >= hand.get(i+1).getRankInt()) ++j;
			list.add(j, hand.get(i+1));
		}
		if(Deck.isColor(hand)) return false;
		if(Deck.isPoker(hand)) return false;
		//Deck.printHand(list);
		boolean ret = true;
		int rank = list.get(0).getRankInt();
		for(int i = 1; i < list.size(); ++i) {
			if(list.get(i).getRankInt() != list.get(i-1).getRankInt() - 1) {
				ret = false;
			}
		}
		return ret;
	}
	
	public static boolean is2Pairs(List<Card> hand) throws Exception {
		if(hand.size() != 5) throw new Exception("Hand does not have 5 cards.");
		if(Deck.isThreeOfAKind(hand)) return false;
		if(Deck.isFourOfAKind(hand)) return false;
		if(Deck.isFull(hand)) return false;
		List<Card> list = new ArrayList<Card>();
		list.add(hand.get(0));
		for(int i = 0; i < 4; ++i) {
			int j = 0;
			while(j < i + 1 && list.get(j).getRankInt() >= hand.get(i+1).getRankInt()) ++j;
			list.add(j, hand.get(i+1));
		}
		int count = 0;
		if(list.get(0).getRankInt() == list.get(1).getRankInt()) ++count;
		if(list.get(1).getRankInt() == list.get(2).getRankInt()) ++count;
		if(list.get(2).getRankInt() == list.get(3).getRankInt()) ++count;
		if(list.get(3).getRankInt() == list.get(4).getRankInt()) ++count;
		if(count == 2) return true;
		return false;
		
	}
	
	public static boolean isPair(List<Card> hand) throws Exception {
		if(hand.size() != 5) throw new Exception("Hand does not have 5 cards.");
		if(Deck.isThreeOfAKind(hand)) return false;
		if(Deck.isFourOfAKind(hand)) return false;
		if(Deck.isStraight(hand)) return false;
		if(Deck.isFull(hand)) return false;
		if(Deck.is2Pairs(hand)) return false;
		for(Card c1 : hand) {
			for(Card c2 : hand) {
				if(c1 != c2 && c1.getRankInt() == c2.getRankInt()) return true;
			}
		}
		return false;
	}
	
	public static void printHand(List<Card> hand) {
		for(int i = 0; i < hand.size(); ++i) {
			System.out.print(hand.get(i));
			System.out.print(" ");
		}
		System.out.println();
	}
	
}
