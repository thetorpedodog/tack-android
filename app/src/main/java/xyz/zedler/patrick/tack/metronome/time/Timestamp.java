package xyz.zedler.patrick.tack.metronome.time;

import android.os.SystemClock;

import com.google.auto.value.AutoValue;

/**
 * A timestamp relative to {@link SystemClock#uptimeMillis}.
 */
@AutoValue
public abstract class Timestamp {
  public static Timestamp at(long uptime) {
    return new AutoValue_Timestamp(uptime);
  }

  public static Timestamp now() {
    return at(SystemClock.uptimeMillis());
  }

  public abstract long uptimeMillis();

  public Timestamp plus(Duration d) {
    return Timestamp.at(uptimeMillis() + d.millis());
  }

  public Timestamp minus(Duration d) {
    return Timestamp.at(uptimeMillis() - d.millis());
  }
}
