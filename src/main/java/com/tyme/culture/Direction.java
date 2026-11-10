package com.tyme.culture;

import com.tyme.LoopTyme;
import com.tyme.sixtycycle.SixtyCycle;

/**
 * 方位
 *
 * @author 6tail
 */
public class Direction extends LoopTyme {

  /**
   * 依据后天八卦排序（0坎北, 1坤西南, 2震东, 3巽东南, 4中, 5乾西北, 6兑西, 7艮东北, 8离南）
   */
  public static final String[] NAMES = {"北", "西南", "东", "东南", "中", "西北", "西", "东北", "南"};

  public Direction(int index) {
    super(NAMES, index);
  }

  public Direction(String name) {
    super(NAMES, name);
  }

  public static Direction fromIndex(int index) {
    return new Direction(index);
  }

  public static Direction fromName(String name) {
    return new Direction(name);
  }

  /**
   * 月太岁方位
   *
   * @param month 月干支
   * @return 太岁方位
   */
  public static Direction monthJupiter(SixtyCycle month) {
    int n = new int[]{7, -1, 1, 3}[month.getEarthBranch().next(-2).getIndex() % 4];
    return n == -1 ? month.getHeavenStem().getDirection() : fromIndex(n);
  }

  /**
   * 日太岁方位
   *
   * @param yearJupiter 年太岁方位
   * @param day 日干支
   * @return 太岁方位
   */
  public static Direction dayJupiter(Direction yearJupiter, SixtyCycle day) {
    int index = day.getIndex();
    return index % 12 < 6 ? new Element(index / 12).getDirection() : yearJupiter;
  }

  public Direction next(int n) {
    return fromIndex(nextIndex(n));
  }

  /**
   * 九野
   *
   * @return 九野
   */
  public Land getLand() {
    return Land.fromIndex(index);
  }

  /**
   * 五行
   *
   * @return 五行
   */
  public Element getElement() {
    return Element.fromIndex(new int[]{4, 2, 0, 0, 2, 3, 3, 2, 1}[index]);
  }

}
