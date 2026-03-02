import java.util.HashMap;
import java.util.Objects;

public class Monster {
    private Integer hp;
    private Integer xp = 10;
    private Integer maxHP;
    private HashMap<String, Integer> items;

    public Monster(Integer maxHP, Integer xp, HashMap<String, Integer> items) {
        this.maxHP = maxHP;
        hp = this.maxHP;
        this.xp = xp;
        this.items = items;
    }

    public Integer getHp() { return hp; }
    public void setHp(Integer hp) { this.hp = hp; }

    public Integer getXp() { return xp; }

    public HashMap<String, Integer> getItems() { return items; }
    public void setItems(HashMap<String, Integer> items) { this.items = items; }

    public Integer getMaxHP() { return maxHP; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Monster)) return false;
        Monster m = (Monster) o;
        return Objects.equals(hp, m.hp) &&
               Objects.equals(xp, m.xp) &&
               Objects.equals(maxHP, m.maxHP) &&
               Objects.equals(items, m.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hp, xp, maxHP, items);
    }

    @Override
    public String toString() {
        // Update this format once Figure 5 is provided
        return "Monster{hp=" + hp + ", xp=" + xp + ", maxHP=" + maxHP + ", items=" + items + "}";
    }
}