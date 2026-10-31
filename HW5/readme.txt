In this many-to-many version of my speaker system, I introduced an
additional observable class TemperatureSensor. DisplayObserver
now observes two observables (TemperatureSensor and VolumeSensor)
which receive temperature and noise events, respectively.

My observable classes no longer extend an observable superclass,
as DisplayObserver must now be able to receive multiple different
event types.

Testing DisplayObserver now involves asserting that the appropriate
messages are printed depending on the event type.