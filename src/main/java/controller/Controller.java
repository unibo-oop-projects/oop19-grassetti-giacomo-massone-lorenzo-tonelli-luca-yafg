package controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.observable.ChangeViewEvent;
import controller.observable.GameObserver;
import model.Model;
import view.View;

public class Controller<T> {

    private final Model model;
    private final View<T> view;

    //events on the same list will be executed all at once
    private List<List<GameObserver>> events = new ArrayList<>();

    public Controller(Model model, View<T> view) {
        this.model = model;
        this.view = view;
        events.register(new ArrayList<GameObserver>(Arrays.asList(new ChangeViewEvent<T>(this.view))));
    }

    protected List<List<GameObserver>> getEvents() {
        return this.events;
    }

    public View<T> getView() {
        return this.view;
    }

    public Model getModel() {
        return this.model;
    }

    public void consumeEvenents() {
        this.events.get(0).forEach(e -> e.consume());
        this.events.unregister(0);
    }
}
