public class Pole {

  private boolean hasMine;
  private boolean hasFlag;
  private boolean covered;
  private int mineCounter;
  private int flagState;

  private int wiersz;
  private int kolumna;

  {
    hasFlag = false;
    flagState = 0;
    covered = true;
    mineCounter = 0;
  }

  public void uncover() {
    this.hasFlag = false;
    this.covered = false;
  }
  
  public boolean hasFlag() {
     return flagState == 1; 
  }
  
  public int getMineCounter() {
     return this.mineCounter; 
  }

  public boolean isCovered() {
    return covered;
  }

  public Pole(boolean hasMine, int wiersz, int kolumna) {
    super();
    this.hasMine = hasMine;
    this.wiersz = wiersz;
    this.kolumna = kolumna;
  }

  public boolean isHasMine() {
    return hasMine;
  }

  public void wyswietlPole() {
    if (this.hasMine) {
      System.out.print("[X]");
    } else if (this.mineCounter == 0) {
      System.out.print("[ ]");
    } else {
      System.out.print("[" + this.mineCounter + "]");
    }
  }

  public void incrementMines() {
    this.mineCounter++;
  }

  public void displayProcessing() {
    float x = kolumna * BOX_X;
    float y = wiersz * BOX_Y;
    if (covered) {
      if (this.flagState == 1) {
        image(flagImage, x, y, BOX_X, BOX_Y);
      } else if (this.flagState == 2) {
        image(pytajnikImage, x, y, BOX_X, BOX_Y);
      } else {
        fill(155,155,0);
        rect(x, y, BOX_X, BOX_Y);
      }
    } else {
      if (hasMine) {
        image(bombaImage, x, y, BOX_X, BOX_Y);
      } else {
        if (mineCounter > 0) {
          image(mineImages[mineCounter], x, y, BOX_X, BOX_Y);
        }
      }
    }
  }

  public void toggleFlag() {
    if (!this.covered) {
      this.flagState = 0;
      return;
    }
    this.flagState = (this.flagState + 1) % 3;
  }
}