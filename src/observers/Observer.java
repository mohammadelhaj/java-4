package observers;

import models.Media;

/**
 * Observer interface for the Observer Pattern implementation.
 *
 * This interface defines the contract for all objects that want to be notified
 * when certain events occur in the subject (in our case, when new media is added
 * to the library).
 *
 * The Observer pattern promotes loose coupling between the subject (Library)
 * and observers (Students) by:
 * - The subject doesn't need to know the concrete classes of observers
 * - New observer types can be added without modifying the subject
 * - Observers can be attached/detached dynamically at runtime
 */
public interface Observer {

    /**
     * Called by the subject when a notification needs to be sent to this observer.
     *
     * @param newMedia The media object that was just added to the library
     */
    void update(Media newMedia);
}