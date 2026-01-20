package xyz.zedler.patrick.tack.metronome;

import com.google.auto.value.AutoValue;

import java.time.Duration;
import java.time.Instant;

@AutoValue
public abstract class Rhythm {
  public static Rhythm create(Instant startTime, int beatsPer, Duration duration) {
    return new AutoValue_Rhythm(startTime, beatsPer, duration);
  }

  public static Rhythm withBeatAt(int beatIdx, Instant beatTime, int beatsPer, Duration duration) {
    Duration newOffset = duration.multipliedBy(beatIdx).dividedBy(beatsPer);
    Instant newStart = beatTime.minus(newOffset);
    return create(newStart, beatsPer, duration);
  }

  /**
   * The Instant at which this rhythm started (for phasing and indexing).
   */
  public abstract Instant startTime();

  /**
   * The number of beats in each {@link #duration()}.
   */
  public abstract int beatsPer();

  /**
   * The duration over which beats are counted.
   */
  public abstract Duration duration();

  /**
   * Gets the time at which beat <code>idx</code> should fire.
   */
  public Instant beatTime(int idx) {
    return startTime().plus(duration().multipliedBy(idx).dividedBy(beatsPer()));
  }

  /**
   * Creates a new rhythm which intersects with this rhythm at beat <code>idx</code>.
   */
  public Rhythm resetTempo(int idx, int beatsPer, Duration duration) {
    return withBeatAt(idx, beatTime(idx), beatsPer, duration);
  }
}
