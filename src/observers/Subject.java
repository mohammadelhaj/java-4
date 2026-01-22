package observers;

import models.Media;

/**
 * Subject interface for the Observer Pattern implementation.
 *
 * This interface defines the contract for objects that can be observed.
 * In our system, the Library acts as the subject that notifies observers
 * when new media is added.
 *
 * The Subject interface provides methods to:
 * - Register observers who want to be notified
 * - Unregister observers who no longer want notifications
 * - Notify all registered observers when events occur
 *
 * This design promotes the Open/Closed principle - new observer types
 * can be added without modifying the subject implementation.
 */
public interface Subject {

    /**
     * Registers an observer to receive notifications from this subject.
     *
     * @param observer The observer to be added to the notification list
     */
    void attach(Observer observer);

    /**
     * Unregisters an observer from receiving notifications.
     *
     * @param observer The observer to be removed from the notification list
     */
    void detach(Observer observer);

    /**
     * Notifies all registered observers about a media addition event.
     *
     * @param media The media that was added and should be included in the notification
     */
    void notifyObservers(Media media);
}