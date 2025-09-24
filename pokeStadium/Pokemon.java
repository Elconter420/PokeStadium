package pokeStadium;

public class Pokemon {
    private String name;
    private String Urlimage;
    private int id;
    private int hp;
    private int atk;
    private int def;
    private int speed;

    public Pokemon(String name, String urlimage, int id, int hp, int atk, int def, int speed) {
        this.name = name;
        Urlimage = urlimage;
        this.id = id;
        this.hp = hp;
        this.atk = atk;
        this.def = def;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrlimage() {
        return Urlimage;
    }

    public void setUrlimage(String urlimage) {
        Urlimage = urlimage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAtk() {
        return atk;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }

    public int getDef() {
        return def;
    }

    public void setDef(int def) {
        this.def = def;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
