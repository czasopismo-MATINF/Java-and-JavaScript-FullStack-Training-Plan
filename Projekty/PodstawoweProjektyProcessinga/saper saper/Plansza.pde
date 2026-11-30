import java.awt.Color;
import java.util.Random;

public class Plansza {

  private int width;
  private int height;
  private Pole grid[][];
  private Color color_;
  private int state;

  public Plansza(int width, int height) {
    super();
    this.width = width;
    this.height = height;
    this.state = 0;
    this.color_ = new Color(255, 255, 0);

    Random random = new Random();
    this.grid = new Pole[height][width];
    for (int i = 0; i < height; ++i) {
      for (int j = 0; j < width; ++j) {
        boolean hasMine = false;
        if (random.nextInt(100) < 15)
          hasMine = true;
        grid[i][j] = new Pole(hasMine, i, j);
      }
    }
    this.licznikMin();
  }

  public int getState() {
    return state;
  }

  public void setState(int state) {
    this.state = state;
  }

  private void licznikMin() {
    for (int i = 0; i < this.height; ++i) {
      for (int j = 0; j < this.width; ++j) {
        if (this.grid[i][j].isHasMine())
          this.nowaMina(i, j);
      }
    }
  }

  private boolean czyPrawidloweIndeksy(int i, int j) {
    if (i < 0 || i >= height || j < 0 || j >= width)
      return false;
    return true;
  }

  private void nowaMina(int i, int j) {
    if (this.czyPrawidloweIndeksy(i - 1, j - 1))
      this.grid[i - 1][j - 1].incrementMines();
    if (this.czyPrawidloweIndeksy(i - 1, j))
      this.grid[i - 1][j].incrementMines();
    if (this.czyPrawidloweIndeksy(i - 1, j + 1))
      this.grid[i - 1][j + 1].incrementMines();

    if (this.czyPrawidloweIndeksy(i, j - 1))
      this.grid[i][j - 1].incrementMines();
    if (this.czyPrawidloweIndeksy(i, j + 1))
      this.grid[i][j + 1].incrementMines();

    if (this.czyPrawidloweIndeksy(i + 1, j - 1))
      this.grid[i + 1][j - 1].incrementMines();
    if (this.czyPrawidloweIndeksy(i + 1, j))
      this.grid[i + 1][j].incrementMines();
    if (this.czyPrawidloweIndeksy(i + 1, j + 1))
      this.grid[i + 1][j + 1].incrementMines();
  }

  public void wyswietlPlansze() {
    for (int i = 0; i < height; ++i) {
      for (int j = 0; j < width; ++j) {
        this.grid[i][j].wyswietlPole();
      }
      System.out.println();
    }
  }

  public void displayProcessing() {
    if (this.state == 2) {
      image(lostImage, 0, 0, WIDTH, HEIGHT);
      return;
    }
    if(this.state == 4) {
      image(winImage, 0, 0, WIDTH, HEIGHT);
      return;
    }
    for (int i = 0; i < height; ++i) {
      for (int j = 0; j < width; ++j) {
        this.grid[i][j].displayProcessing();
      }
    }
    for (int i = 0; i <= height; ++i) {
      line(0, BOX_Y*i, width*BOX_X, BOX_Y*i);
    }
    for (int j = 0; j <= width; ++j) {
      line(BOX_X*j, 0, BOX_X*j, BOX_Y*height);
    }
  }

  public void odkryjWszystkieMiny() {
    for (int i = 0; i < height; ++i) {
      for (int j = 0; j < width; ++j) {
        if (this.grid[i][j].isHasMine()) {
          this.grid[i][j].uncover();
        }
      }
    }
  }

  public void odkryjJednoMydlo(int i, int j) {
    if (this.czyPrawidloweIndeksy(i, j)) {
      if (this.grid[i][j].isCovered()) {
        this.grid[i][j].uncover();
        if (this.grid[i][j].getMineCounter() == 0) {
          this.odkryjMydla(i, j);
        }
      }
    }
  }

  public void odkryjMydla(int i, int j) {
    this.odkryjJednoMydlo(i-1, j);
    this.odkryjJednoMydlo(i+1, j);
    this.odkryjJednoMydlo(i, j-1);
    this.odkryjJednoMydlo(i, j+1);

    this.odkryjJednoMydlo(i-1, j-1);
    this.odkryjJednoMydlo(i+1, j-1);
    this.odkryjJednoMydlo(i+1, j+1);
    this.odkryjJednoMydlo(i-1, j+1);
  }

  public void leftMouseClicked(int i, int j) {
    if (i < 0 || i >= height || j < 0 || j >= width) return;
    if (!this.grid[i][j].isCovered()) {
      this.uncoverNeighbours(i, j);
      return;
    }
    if (this.grid[i][j].isHasMine()) {
      //odkryj wszystkie miny 
      this.state = 1;
      this.odkryjWszystkieMiny();
    } else {
      this.grid[i][j].uncover();
      if (this.grid[i][j].getMineCounter() == 0) {
        this.odkryjMydla(i, j);
      }
    }
    if(this.isWon()) {
      this.state = 3;
    }
  }

  public void rightMouseClicked(int i, int j) {
    if (i < 0 || i >= height || j < 0 || j >= width) return;
    this.grid[i][j].toggleFlag();
    if(this.isWon()) {
      this.state = 3;
    }
  }

  public void uncoverNeighbours(int i, int j) {
    for (int k = -1; k <= 1; ++k) {
      for (int l = -1; l <= 1; ++l) {
        this.uncoverNeighbour(i+k, j+l);
      }
    }
  }

  public void uncoverNeighbour(int i, int j) {
    if (!this.czyPrawidloweIndeksy(i, j)) return;
    if (!this.grid[i][j].isCovered()) return;
    if (this.grid[i][j].hasFlag()) return;
    this.grid[i][j].uncover();
    if (this.grid[i][j].isHasMine()) {
      this.state = 1;
      this.odkryjWszystkieMiny();
    } else {
      if (this.grid[i][j].getMineCounter() == 0) {
        this.odkryjMydla(i, j);
      }
    }
  }

  private boolean isWon() {
    for (int i = 0; i < height; ++i) {
      for (int j = 0; j < width; ++j) {
        if (this.grid[i][j].isHasMine() && !this.grid[i][j].hasFlag())
          return false;
        if (this.grid[i][j].hasFlag() && !this.grid[i][j].isHasMine())
          return false;
         if(!this.grid[i][j].isHasMine() && this.grid[i][j].isCovered())
         return false;
      }
    }
    println("WON");
    return true;
  }
}