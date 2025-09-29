package src.hardware;

import java.util.Map;
import java.util.TreeMap;
import java.util.LinkedHashMap;

public class CashDispenser {
    private Map<Integer, Integer> noteInventory;

    public Map<Integer, Integer> dispense(int amount) {
        Map<Integer, Integer> toDispense = new LinkedHashMap<>();
        if (amount <= 0) {
            return toDispense;
        }
        TreeMap<Integer, Integer> desc = new TreeMap<>((a, b) -> Integer.compare(b, a));
        desc.putAll(noteInventory);
        int remaining = amount;
        for (Map.Entry<Integer, Integer> e : desc.entrySet()) {
            int denom = e.getKey();
            int count = e.getValue();
            int needed = remaining / denom;
            if (needed > 0) {
                int use = Math.min(needed, count);
                if (use > 0) {
                    toDispense.put(denom, use);
                    remaining -= denom * use;
                }
            }
        }
        if (remaining == 0) {
            for (Map.Entry<Integer, Integer> e : toDispense.entrySet()) {
                noteInventory.put(e.getKey(), noteInventory.get(e.getKey()) - e.getValue());
            }
            return toDispense;
        }
        return new LinkedHashMap<>();
    }

    public boolean hasSufficientCash(int amount) {
        if (amount <= 0) {
            return false;
        }
        int total = 0;
        for (Map.Entry<Integer, Integer> e : noteInventory.entrySet()) {
            total += e.getKey() * e.getValue();
        }
        return total >= amount;
    }

    public void setNoteInventory(Map<Integer, Integer> inventory) {
        this.noteInventory = new TreeMap<>((a, b) -> Integer.compare(b, a));
        this.noteInventory.putAll(inventory);
    }
}


