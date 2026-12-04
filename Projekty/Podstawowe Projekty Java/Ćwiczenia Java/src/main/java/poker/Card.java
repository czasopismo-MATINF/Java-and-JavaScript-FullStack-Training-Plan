package poker;


import java.util.Random;

public class Card {

	static enum Color {
		CLUBS, SPADES, DIAMONDS, HEARTS
	}
	
	static enum Rank {
		R2, R3, R4, R5, R6, R7, R8, R9, R10, J, Q, K, A
	}
	
	private Rank rank;
	private Color color;
	
	private int rankInt;
	private int colorInt;
	
	private void calculateRankColorInt() {
		switch(this.rank) {
			case R2 : this.rankInt = 2;
			break;
			case R3 : this.rankInt = 3;
			break;
			case R4 : this.rankInt = 4;
			break;
			case R5 : this.rankInt = 5;
			break;
			case R6 : this.rankInt = 6;
			break;
			case R7 : this.rankInt = 7;
			break;
			case R8 : this.rankInt = 8;
			break;
			case R9 : this.rankInt = 9;
			break;
			case R10 : this.rankInt = 10;
			break;
			case J : this.rankInt = 11;
			break;
			case Q : this.rankInt = 12;
			break;
			case K : this.rankInt = 13;
			break;
			case A : this.rankInt = 14;
			break;
		}
		switch(this.color) {
			case CLUBS : this.colorInt = 1;
			break;
			case SPADES : this.colorInt = 2;
			break;
			case DIAMONDS : this.colorInt = 3;
			break;
			case HEARTS : this.colorInt = 4;
			break;
		}
	}
	
	private void calculateRankColorEnum() {
		switch(this.rankInt) {
			case 2 : this.rank = Rank.R2;
			break;
			case 3 : this.rank = Rank.R3;
			break;
			case 4 : this.rank = Rank.R4;
			break;
			case 5 : this.rank = Rank.R5;
			break;
			case 6 : this.rank = Rank.R6;
			break;
			case 7 : this.rank = Rank.R7;
			break;
			case 8 : this.rank = Rank.R8;
			break;
			case 9 : this.rank = Rank.R9;
			break;
			case 10 : this.rank = Rank.R10;
			break;
			case 11 : this.rank = Rank.J;
			break;
			case 12 : this.rank = Rank.Q;
			break;
			case 13 : this.rank = Rank.K;
			break;
			case 14 : this.rank = Rank.A;
			break;
		}
		switch(this.colorInt) {
			case 1 : this.color = Color.CLUBS;
			break;
			case 2 : this.color = Color.SPADES;
			break;
			case 3 : this.color = Color.DIAMONDS;
			break;
			case 4 : this.color = Color.HEARTS;
			break;
		}
	}
	
	public Card(Rank r, Color c) {
		this.rank = r;
		this.color = c;
		this.calculateRankColorInt();
	}
	
	public Card(int rank, int color) {
		this.rankInt = rank;
		this.colorInt = color;
		this.calculateRankColorEnum();
	}
	
	public boolean isValid() {
		if(this.rankInt < 2 || this.rankInt > 14 || this.colorInt < 1 || this.colorInt > 4) return false;
		if( (this.rankInt == 2 && this.rank != Rank.R2) ||
			(this.rankInt == 3 && this.rank != Rank.R3) ||
			(this.rankInt == 4 && this.rank != Rank.R4) ||
			(this.rankInt == 5 && this.rank != Rank.R5) ||
			(this.rankInt == 6 && this.rank != Rank.R6) ||
			(this.rankInt == 7 && this.rank != Rank.R7) ||
			(this.rankInt == 8 && this.rank != Rank.R8) ||
			(this.rankInt == 9 && this.rank != Rank.R9) ||
			(this.rankInt == 10 && this.rank != Rank.R10) ||
			(this.rankInt == 11 && this.rank != Rank.J) ||
			(this.rankInt == 12 && this.rank != Rank.Q) ||
			(this.rankInt == 13 && this.rank != Rank.K) ||
			(this.rankInt == 14 && this.rank != Rank.A) ||
			(this.colorInt == 1 && this.color != Color.CLUBS) ||
			(this.colorInt == 2 && this.color != Color.SPADES) ||
			(this.colorInt == 3 && this.color != Color.DIAMONDS) ||
			(this.colorInt == 4 && this.color != Color.HEARTS)
		) {
			return false;
		}
		return true;
	}

	public int getRankInt() {
		return rankInt;
	}

	public void setRankInt(int rankInt) {
		this.rankInt = rankInt;
		this.calculateRankColorEnum();
	}

	public int getColorInt() {
		return colorInt;
	}

	public void setColorInt(int colorInt) {
		this.colorInt = colorInt;
		this.calculateRankColorEnum();
	}

	public void setRank(Rank rank) {
		this.rank = rank;
		this.calculateRankColorInt();
	}

	public void setColor(Color color) {
		this.color = color;
		this.calculateRankColorInt();
	}

	public Rank getRank() {
		return rank;
	}

	public Color getColor() {
		return color;
	}
	
	public String getColorName() {
		switch(this.color) {
			case SPADES : return "S";
			case CLUBS : return "C";
			case DIAMONDS : return "D";
			case HEARTS : return "H";
			default : return "Other";
		}
	}
	
	public String getRankName() {
		if(this.rankInt <= 10 && this.rankInt >= 2) return "" + this.rankInt;
		switch(this.rankInt) {
			case 11 : return "J";
			case 12 : return "Q";
			case 13 : return "K";
			case 14 : return "A";
			default : return "Other";
		}
	}
	
	public String toString() {
		return this.getRankName() + this.getColorName();
	}
	
}
