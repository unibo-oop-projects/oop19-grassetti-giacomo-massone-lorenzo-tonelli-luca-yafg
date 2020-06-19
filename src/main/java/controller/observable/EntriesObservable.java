package controller.observable;

import java.util.HashMap;
import java.util.Map;

public class EntriesObservable<T> extends ViewObservable<T> {

    private Map<String, Runnable> entries = new HashMap<>();

    public void addEntry(String entry, Runnable r) {
        if(this.entries.get(entry) != r) {
            this.entries.put(entry, r);
            this.notifyObservers();
        }
    }

    public void deleteEntry(String entry) {
        if(this.entries.containsKey(entry)) {
            this.entries.remove(entry);
            this.notifyObservers();
        }
    }

    public Map<String, Runnable> getEntries() {
        return entries;
    }
}
