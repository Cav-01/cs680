I considered an app that implements the observer design pattern by
having an observable class VolumeSensor that sends event
notifications to observers TooLoudObserver and DisplayObserver
whenever the volume of a speaker is changed (a NoiseEvent occurs).

TooLoudObserver checks whether the volume of the observable is
above a given threshold, printing a warning message if positive
and doing nothing otherwise. DisplayObserver simply prints the
speaker and its current volume whenever notified.

Testing involves asserting that the case-appropriate messages are
printed by both observers upon an event.