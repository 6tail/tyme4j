package com.tyme.jd;

import com.tyme.AbstractTyme;
import com.tyme.culture.Week;
import com.tyme.solar.SolarDay;
import com.tyme.solar.SolarTime;
import com.tyme.unit.SecondUnit;

/**
 * 儒略日
 *
 * @author 6tail
 */
public class JulianDay extends AbstractTyme {

  /**
   * 2000年儒略日数(2000-1-1 12:00:00 UTC)
   */
  public static final double J2000 = 2451545;

  /**
   * 儒略日
   */
  protected double day;

  public JulianDay(double day) {
    this.day = day;
  }

  public static JulianDay fromJulianDay(double day) {
    return new JulianDay(day);
  }

  public static JulianDay fromYmdHms(int year, int month, int day, int hour, int minute, int second) {
    int y = year;
    int m = month;
    double d = day + ((second / 60D + minute) / 60 + hour) / 24;
    int n = 0;
    boolean g = y * 372 + m * 31 + (int) d >= 588829;
    if (m <= 2) {
      m += 12;
      y--;
    }
    if (g) {
      n = (int) (y * 0.01);
      n = 2 - n + (int) (n * 0.25);
    }
    return fromJulianDay((int) (365.25 * (y + 4716)) + (int) (30.6001 * (m + 1)) + d + n - 1524.5);
  }

  /**
   * 儒略日
   *
   * @return 儒略日
   */
  public double getDay() {
    return day;
  }

  public String getName() {
    return day + "";
  }

  public JulianDay next(int n) {
    return fromJulianDay(day + n);
  }

  /**
   * 公历日
   *
   * @return 公历日
   */
  public SolarDay getSolarDay() {
    SecondUnit u = getSecondUnit(false);
    return new SolarDay(u.getYear(), u.getMonth(), u.getDay());
  }

  /**
   * 公历时刻
   *
   * @return 公历时刻
   */
  public SolarTime getSolarTime() {
    SecondUnit u = getSecondUnit(true);
    int y = u.getYear();
    int m = u.getMonth();
    int d = u.getDay();
    int hour = u.getHour();
    int minute = u.getMinute();
    int second = u.getSecond();
    return second < 60 ? new SolarTime(y, m, d, hour, minute, second) : new SolarTime(y, m, d, hour, minute, second - 60).next(60);
  }

  protected SecondUnit getSecondUnit(boolean withTime) {
    int d = (int) (day + 0.5);
    double f = day + 0.5 - d;

    if (d >= 2299161) {
      int c = (int) ((d - 1867216.25) / 36524.25);
      d += 1 + c - (int) (c * 0.25);
    }
    d += 1524;
    int y = (int) ((d - 122.1) / 365.25);
    d -= (int) (365.25 * y);
    int m = (int) (d / 30.601);
    d -= (int) (30.601 * m);
    if (m > 13) {
      m -= 12;
    } else {
      y -= 1;
    }
    m -= 1;
    y -= 4715;
    int hour = 0;
    int minute = 0;
    int second = 0;
    if (withTime) {
      f *= 24;
      hour = (int) f;

      f -= hour;
      f *= 60;
      minute = (int) f;

      f -= minute;
      f *= 60;
      second = (int) Math.round(f);
    }
    return new SecondUnit(y, m, d, hour, minute, second){};
  }

  /**
   * 星期
   *
   * @return 星期
   */
  public Week getWeek() {
    return Week.fromIndex((int) (day + 0.5) + 7000001);
  }

  /**
   * 儒略日相减
   *
   * @param target 儒略日
   * @return 差
   */
  public double subtract(JulianDay target) {
    return day - target.getDay();
  }
}
