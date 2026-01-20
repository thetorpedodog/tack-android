package xyz.zedler.patrick.tack.metronome;

import android.os.SystemClock;

import com.google.auto.value.AutoValue;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

/**
 * Converts between {@link Instant}s and {@link SystemClock#uptimeMillis()}.
 */
@AutoValue
public abstract class TimeBase {
  /**
   * Creates a TimeBase based on the current system times.
   */
  public static TimeBase fromSystemClock() {
    long uptime = SystemClock.uptimeMillis();
    return create(Instant.now(), uptime);
  }

  /**
   * Creates a TimeBase where the given instant corresponds to the given uptimeMillis.
   */
  public static TimeBase create(Instant instant, long uptimeMillis) {
    return new AutoValue_TimeBase(instant.plusMillis(-uptimeMillis));
  }

  /**
   * The Instant when uptimeMillis is 0.
   */
  public abstract Instant base();

  public long toUptimeMillis(Instant i) {
    return base().until(i, ChronoUnit.MILLIS);
  }

  public Instant toInstant(long uptimeMillis) {
    return base().plusMillis(uptimeMillis);
  }
}
