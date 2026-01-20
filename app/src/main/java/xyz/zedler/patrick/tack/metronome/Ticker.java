package xyz.zedler.patrick.tack.metronome;

import java.time.Duration;
import java.time.Instant;

/**
 * Keeps track of when ticks should happen.
 */
public class Ticker {
  private Rhythm current;
  private int index;

  private Ticker(Rhythm current, int index) {
    this.current = current;
    this.index = index;
  }

  public static Ticker create(Rhythm r) {
    return new Ticker(r, 0);
  }

  /**
   * Advances the Ticker and gives the time of the next tick.
   */
  public Instant tick() {
    index++;
    return beatTime(index);
  }

  /**
   * The time when a given beat index will fire.
   */
  public Instant beatTime(int index) {
    return current.beatTime(index);
  }

  /**
   * The current beat index.
   */
  public int index() {
    return index;
  }

  /**
   * Updates the tempo, pivoting around the next beat.
   */
  public void updateTempo(int beatsPer, Duration duration) {
    current = current.resetTempo(index, beatsPer, duration);
  }

  /**
   * Updates the tempo, pivoting around the given index.
   */
  public void updateTempo(int index, Instant at, int beatsPer, Duration duration) {
    current = Rhythm.withBeatAt(index, at, beatsPer, duration);
  }
}

