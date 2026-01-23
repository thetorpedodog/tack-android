package xyz.zedler.patrick.tack.metronome.time;

import com.google.auto.value.AutoValue;

@AutoValue
public abstract class Duration {
  public static final Duration MINUTE = ofMillis(60 * 1000);

  public static Duration ofMillis(long millis) {
    return new AutoValue_Duration(millis);
  }

  public abstract long millis();

  public Duration multipliedBy(long mul) {
    return Duration.ofMillis(millis() * mul);
  }

  public Duration dividedBy(long div) {
    return Duration.ofMillis(millis() / div);
  }
}
