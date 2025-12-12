package graphsketch.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Simple event bus for pub/sub communication between components.
 */
public class EventBus {
    private static final EventBus instance = new EventBus();
    private final Map<String, List<EventListener>> listeners = new HashMap<>();
    
    private EventBus() {
        // Singleton
    }
    
    public static EventBus getInstance() {
        return instance;
    }
    
    /**
     * Subscribes to an event type.
     */
    public void subscribe(String eventType, EventListener listener) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
    }
    
    /**
     * Unsubscribes from an event type.
     */
    public void unsubscribe(String eventType, EventListener listener) {
        List<EventListener> eventListeners = listeners.get(eventType);
        if (eventListeners != null) {
            eventListeners.remove(listener);
        }
    }
    
    /**
     * Publishes an event to all subscribers.
     */
    public void publish(String eventType, Object data) {
        List<EventListener> eventListeners = listeners.get(eventType);
        if (eventListeners != null) {
            for (EventListener listener : new ArrayList<>(eventListeners)) {
                listener.onEvent(eventType, data);
            }
        }
    }
    
    /**
     * Clears all listeners.
     */
    public void clear() {
        listeners.clear();
    }
    
    /**
     * Functional interface for event listeners.
     */
    @FunctionalInterface
    public interface EventListener {
        void onEvent(String eventType, Object data);
    }
}

