package xyz.zedler.patrick.tack.metronome;

import com.google.auto.value.AutoValue;

import xyz.zedler.patrick.tack.metronome.time.Duration;
import xyz.zedler.patrick.tack.metronome.time.Timestamp;

/**
 * Keeps track of when ticks should happen.
 */
class Ticker {
  private Rhythm current;
  private int index;

  private Ticker(Rhythm current, int index) {
    this.current = current;
    this.index = index;
  }

  static Ticker create(Rhythm r) {
    return new Ticker(r, 0);
  }

  /**
   * Advances the Ticker and gives the time of the next tick.
   */
  Timestamp tick() {
    index++;
    return beatTime(index);
  }

  /**
   * The time when a given beat index will fire.
   */
  Timestamp beatTime(int index) {
    return current.beatTime(index);
  }

  /**
   * The current beat index.
   */
  int index() {
    return index;
  }

  /**
   * Updates the tempo, pivoting around the next beat.
   */
  void updateTempo(int beatsPer, Duration duration) {
    current = current.resetTempo(index, beatsPer, duration);
  }

  /**
   * Updates the tempo, pivoting around the given index.
   */
  void updateTempo(int index, Timestamp at, int beatsPer, Duration duration) {
    current = Rhythm.withBeatAt(index, at, beatsPer, duration);
  }
}

@AutoValue
abstract class Rhythm {
  static Rhythm create(Timestamp startTime, int beatsPer, Duration duration) {
    return new AutoValue_Rhythm(startTime, beatsPer, duration);
  }

  static Rhythm withBeatAt(int beatIdx, Timestamp beatTime, int beatsPer, Duration duration) {
    Duration newOffset = duration.multipliedBy(beatIdx).dividedBy(beatsPer);
    Timestamp newStart = beatTime.minus(newOffset);
    return create(newStart, beatsPer, duration);
  }

  /**
   * The Instant at which this rhythm started (for phasing and indexing).
   */
  abstract Timestamp startTime();

  /**
   * The number of beats in each {@link #duration()}.
   */
  abstract int beatsPer();

  /**
   * The duration over which beats are counted.
   */
  abstract Duration duration();

  /**
   * Gets the time at which beat <code>idx</code> should fire.
   */
  Timestamp beatTime(int idx) {
    return startTime().plus(duration().multipliedBy(idx).dividedBy(beatsPer()));
  }

  /**
   * Creates a new rhythm which intersects with this rhythm at beat <code>idx</code>.
   */
  Rhythm resetTempo(int idx, int beatsPer, Duration duration) {
    return withBeatAt(idx, beatTime(idx), beatsPer, duration);
  }
}

