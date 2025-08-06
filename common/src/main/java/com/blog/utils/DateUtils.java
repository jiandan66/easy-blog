
package com.blog.utils;

import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/**
 * 日期处理
 */
@Slf4j
public class DateUtils {
    /**
     * 时间格式(yyyy-MM)
     */
    public final static String DATE_PATTERN_YYYY_MM = "yyyy-MM";

    public final static String DATE_PATTERN_YYYYMM = "yyyyMM";
    /**
     * 时间格式(yyyy-MM-dd)
     */
    public final static String DATE_PATTERN = "yyyy-MM-dd";

    public final static String DATE_PATTERN_YY_MM = "yyyy-MM";
    /**
     * 时间格式(yyyy-MM-dd HH:mm:ss)
     */
    public final static String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    /**
     * 无分隔符日期格式 "yyyyMMddHHmmssSSS"
     */
    public static String DATE_TIME_PATTERN_YYYY_MM_DD_HH_MM_SS_SSS = "yyyyMMddHHmmssSSS";
    public static String DATE_TIME_PATTERN_YYYY_MM_DD_HH_MM_SS = "yyyyMMddHHmmss";
    /**
     * 不带秒的标准日期格式 "yyyy.MM.dd HH:mm"
     */
    public static String PATTERN_YYYY_MM_DD_HH_MM = "yyyy.MM.dd HH:mm";

    public static String PATTERN_YYYY_MM_DD = "yyyy.MM.dd";

    public static String PATTERN_YYYY_MM_DD_T_HH_MM_SSZ = "yyyy-MM-dd'T'HH:mm:ssZ";

    public static String PATTERN_YYYY_MM_DD_T_HH_MM_SS = "yyyy-MM-dd'T'HH:mm:ss";

    public static String PATTERN_YYYY_MM_DD_T_HH_MM_SS_EXCEL = "yyyy/M/d H:mm:ss";

    /**
     * 日期转换格式数组
     */
    public static String[][] regularExp = new String[][]{

            // 默认格式
            {"\\d{4}-((([0][1,3-9]|[1][0-2]|[1-9])-([0-2]\\d|[3][0,1]|[1-9]))|((02|2)-(([1-9])|[0-2]\\d)))\\s+([0,1]\\d|[2][0-3]|\\d):([0-5]\\d|\\d):([0-5]\\d|\\d)",
                    DATE_TIME_PATTERN},
            // 仅日期格式 年月日 时 分
            {"\\d{4}.((([0][1,3-9]|[1][0-2]|[1-9]).([0-2]\\d|[3][0,1]|[1-9]))|((02|2).(([1-9])|[0-2]\\d)))\\s+([0,1]\\d|[2][0-3]|\\d):([0-5]\\d|\\d)",
                    PATTERN_YYYY_MM_DD_HH_MM},
            // 仅日期格式 年月日
            {"\\d{4}.((([0][1,3-9]|[1][0-2]|[1-9]).([0-2]\\d|[3][0,1]|[1-9]))|((02|2).(([1-9])|[0-2]\\d)))",
                    PATTERN_YYYY_MM_DD},
            // 仅日期格式 年月日
            {"\\d{4}-((([0][1,3-9]|[1][0-2]|[1-9])-([0-2]\\d|[3][0,1]|[1-9]))|((02|2)-(([1-9])|[0-2]\\d)))",
                    DATE_PATTERN},
            //  带毫秒格式
            {"\\d{4}((([0][1,3-9]|[1][0-2]|[1-9])([0-2]\\d|[3][0,1]|[1-9]))|((02|2)(([1-9])|[0-2]\\d)))([0,1]\\d|[2][0-3])([0-5]\\d|\\d)([0-5]\\d|\\d)\\d{1,3}",
                    DATE_TIME_PATTERN_YYYY_MM_DD_HH_MM_SS_SSS}
    };

    /**
     * 日期格式化 日期格式为：yyyy-MM-dd
     *
     * @param date 日期
     * @return 返回yyyy-MM-dd格式日期
     */
    public static String format(Date date) {
        return format(date, DATE_PATTERN);
    }

    /**
     * 日期格式化 日期格式为：yyyy-MM-dd
     *
     * @param date    日期
     * @param pattern 格式，如：DateUtils.DATE_TIME_PATTERN
     * @return 返回yyyy-MM-dd格式日期
     */
    public static String format(Date date, String pattern) {
        if (date != null) {
            SimpleDateFormat df = new SimpleDateFormat(pattern);
            return df.format(date);
        }
        return null;
    }

    /**
     * 字符串转换成日期
     *
     * @param strDate 日期字符串
     * @return Date
     */
    public static Date stringToDate(String strDate) {
        if (StrUtil.isBlank(strDate)) {
            return null;
        }

        DateTimeFormatter fmt = DateTimeFormat.forPattern(PATTERN_YYYY_MM_DD_T_HH_MM_SSZ);
        try {
            return fmt.parseDateTime(strDate).toDate();
        } catch (Exception e) {
            // 微信返回的时间字段有不带Z的
            fmt = DateTimeFormat.forPattern(PATTERN_YYYY_MM_DD_T_HH_MM_SS);
            return fmt.parseDateTime(strDate).toDate();
        }
    }

    /**
     * 字符串转换成日期
     *
     * @param strDate 日期字符串
     * @return Date
     */
    public static Date stringToDate(String strDate, String pattern) {
        if (StrUtil.isBlank(strDate)) {
            return null;
        }

        DateTimeFormatter fmt = DateTimeFormat.forPattern(pattern);
        try {
            return fmt.parseDateTime(strDate).toDate();
        } catch (Exception e) {
            // 微信返回的时间字段有不带Z的
            fmt = DateTimeFormat.forPattern(PATTERN_YYYY_MM_DD_T_HH_MM_SS);
            return fmt.parseDateTime(strDate).toDate();
        }
    }


    /**
     * 根据传入的日期格式字符串，获取日期的格式
     *
     * @param dateStr 日期字符串
     * @return 秒
     */
    public static String getDateFormat(String dateStr) {
        String style = null;
        if (StrUtil.isBlank(dateStr)) {
            return null;
        }
        boolean b = false;
        for (int i = 0; i < regularExp.length; i++) {
            b = dateStr.matches(regularExp[i][0]);
            if (b) {
                style = regularExp[i][1];
            }
        }
        if (StrUtil.isBlank(style)) {
            log.info("date_str:" + dateStr);
            log.info("日期格式获取出错，未识别的日期格式");
        }
        return style;
    }

    /**
     * 转换为时间类型格式
     *
     * @param strDate 日期
     * @return Date
     */
    public static Date strToDate(String strDate) {
        try {
            String strType = getDateFormat(strDate);
            SimpleDateFormat sf = new SimpleDateFormat(strType);
            return new Date((sf.parse(strDate).getTime()));
        } catch (Exception e) {
            return null;
        }
    }

    public static long strToTime(String timeStr) {
        Date time = strToDate(timeStr);
        return time.getTime() / 1000;
    }

    /**
     * 根据周数，获取开始日期、结束日期
     *
     * @param week 周期  0本周，-1上周，-2上上周，1下周，2下下周
     * @return 返回date[0]开始日期、date[1]结束日期
     */
    public static Date[] getWeekStartAndEnd(int week) {
        DateTime dateTime = new DateTime();
        LocalDate date = new LocalDate(dateTime.plusWeeks(week));

        date = date.dayOfWeek().withMinimumValue();
        Date beginDate = date.toDate();
        Date endDate = date.plusDays(6).toDate();
        return new Date[]{beginDate, endDate};
    }

    /**
     * 根据时间，获取当前日期的开始日期、结束日期
     *
     * @param dt 时间
     * @return 返回date[0]开始日期、date[1]结束日期
     */
    public static Date[] getWeekStartAndEndByDate(Date dt) {
        LocalDate date = new LocalDate(dt);

        date = date.dayOfWeek().withMinimumValue();
        Date beginDate = date.toDate();
        Date endDate = date.plusDays(6).toDate();
        return new Date[]{beginDate, endDate};
    }

    /**
     * 根据时间，获取月开始日期、结束日期
     *
     * @param month 月 0本月，-1上月，-2上上月，1下月，2下下月
     * @return 返回date[0]开始日期、date[1]结束日期
     */
    public static Date[] getMonthStartAndEnd(int month) {
        Calendar c = Calendar.getInstance();
        c.setTime(new Date());
        c.add(Calendar.MONTH, month);
        //设置为1号,当前日期既为本月第一天
        c.set(Calendar.DAY_OF_MONTH, 1);
        //将小时至0
        c.set(Calendar.HOUR_OF_DAY, 0);
        //将分钟至0
        c.set(Calendar.MINUTE, 0);
        //将秒至0
        c.set(Calendar.SECOND, 0);
        //将毫秒至0
        c.set(Calendar.MILLISECOND, 0);
        Date date1 = c.getTime();
        c = Calendar.getInstance();
        c.setTime(new Date());
        c.add(Calendar.MONTH, month);

        //设置为当月最后一天
        c.set(Calendar.DAY_OF_MONTH, c.getActualMaximum(Calendar.DAY_OF_MONTH));
        //将小时至23
        c.set(Calendar.HOUR_OF_DAY, 23);
        //将分钟至59
        c.set(Calendar.MINUTE, 59);
        //将秒至59
        c.set(Calendar.SECOND, 59);
        //将毫秒至999
//        c.set(Calendar.MILLISECOND, 999);
        Date date2 = c.getTime();
        return new Date[]{date1, date2};
    }

    /**
     * 根据时间，获取月开始日期、结束日期
     *
     * @param date date
     * @return 返回date[0]开始日期、date[1]结束日期
     */
    public static Date[] getMonthStartAndEnd(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        //设置为1号,当前日期既为本月第一天
        c.set(Calendar.DAY_OF_MONTH, 1);
        //将小时至0
        c.set(Calendar.HOUR_OF_DAY, 0);
        //将分钟至0
        c.set(Calendar.MINUTE, 0);
        //将秒至0
        c.set(Calendar.SECOND, 0);
        //将毫秒至0
        c.set(Calendar.MILLISECOND, 0);
        Date date1 = c.getTime();
        c = Calendar.getInstance();
        c.setTime(date);

        //设置为当月最后一天
        c.set(Calendar.DAY_OF_MONTH, c.getActualMaximum(Calendar.DAY_OF_MONTH));
        //将小时至23
        c.set(Calendar.HOUR_OF_DAY, 23);
        //将分钟至59
        c.set(Calendar.MINUTE, 59);
        //将秒至59
        c.set(Calendar.SECOND, 59);
        //将毫秒至999
//        c.set(Calendar.MILLISECOND, 999);
        Date date2 = c.getTime();
        return new Date[]{date1, date2};
    }

    /**
     * 对日期的【秒】进行加/减
     *
     * @param date    日期
     * @param seconds 秒数，负数为减
     * @return 加/减几秒后的日期
     */
    public static Date addDateSeconds(Date date, int seconds) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusSeconds(seconds).toDate();
    }

    /**
     * 对日期的【分钟】进行加/减
     *
     * @param date    日期
     * @param minutes 分钟数，负数为减
     * @return 加/减几分钟后的日期
     */
    public static Date addDateMinutes(Date date, int minutes) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusMinutes(minutes).toDate();
    }

    /**
     * 对日期的【小时】进行加/减
     *
     * @param date  日期
     * @param hours 小时数，负数为减
     * @return 加/减几小时后的日期
     */
    public static Date addDateHours(Date date, int hours) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusHours(hours).toDate();
    }

    /**
     * 对日期的【天】进行加/减
     *
     * @param date 日期
     * @param days 天数，负数为减
     * @return 加/减几天后的日期
     */
    public static Date addDateDays(Date date, int days) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusDays(days).toDate();
    }

    /**
     * 计算两个日期之间的相隔天数
     *
     * @param first
     * @param second
     * @return
     * @throws ParseException
     */
    public static int longOfTwoDate(Date first, Date second) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(first);
        int cnt = 0;
        while (calendar.getTime().compareTo(second) != 0) {
            calendar.add(Calendar.DATE, 1);
            cnt++;
        }
        return cnt;
    }

    /**
     * 对日期的【周】进行加/减
     *
     * @param date  日期
     * @param weeks 周数，负数为减
     * @return 加/减几周后的日期
     */
    public static Date addDateWeeks(Date date, int weeks) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusWeeks(weeks).toDate();
    }

    /**
     * 对日期的【月】进行加/减
     *
     * @param date   日期
     * @param months 月数，负数为减
     * @return 加/减几月后的日期
     */
    public static Date addDateMonths(Date date, int months) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusMonths(months).toDate();
    }

    /**
     * 对日期的【年】进行加/减
     *
     * @param date  日期
     * @param years 年数，负数为减
     * @return 加/减几年后的日期
     */
    public static Date addDateYears(Date date, int years) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusYears(years).toDate();
    }

    /**
     * 比较两个时间的先后顺序
     *
     * @param beginDate
     * @param endDate
     * @return
     */
    public static boolean compareDays(Date beginDate, Date endDate) {
        long begin = beginDate.getTime();
        long end = endDate.getTime();
        return (begin - end) >= 0;
    }

    /**
     * 相差几个月  end - str   等于0 月份相等  大于0 后面大于前面几个月  小于0 后面小于前面几个月
     *
     * @param str
     * @param end
     * @return
     */
    public static int compareTowMonthNotAbs(Date str, Date end) {
        Calendar bef = Calendar.getInstance();
        Calendar aft = Calendar.getInstance();
        bef.setTime(str);
        aft.setTime(end);
        int result = aft.get(Calendar.MONTH) - bef.get(Calendar.MONTH);
        int month = (aft.get(Calendar.YEAR) - bef.get(Calendar.YEAR)) * 12;
        return month + result;
    }


    /**
     * 相差几个月 取绝对值
     *
     * @param str
     * @param end
     * @return
     */
    public static int compareTowMonth(Date str, Date end) {
        Calendar bef = Calendar.getInstance();
        Calendar aft = Calendar.getInstance();
        bef.setTime(str);
        aft.setTime(end);
        int result = aft.get(Calendar.MONTH) - bef.get(Calendar.MONTH);
        int month = (aft.get(Calendar.YEAR) - bef.get(Calendar.YEAR)) * 12;
        return Math.abs(month + result);
    }


    /**
     * 相差几个月  无绝对值
     *
     * @param str
     * @param end
     * @return
     */
    public static int compareMonth(Date str, Date end) {
        Calendar bef = Calendar.getInstance();
        Calendar aft = Calendar.getInstance();
        bef.setTime(str);
        aft.setTime(end);
        int result = aft.get(Calendar.MONTH) - bef.get(Calendar.MONTH);
        int month = (aft.get(Calendar.YEAR) - bef.get(Calendar.YEAR)) * 12;
        return (month + result);
    }

    /**
     * 相差多少天
     *
     * @param str
     * @param end
     * @return
     */
    public static int compareTowDay(Date str, Date end) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(str);
        long time1 = cal.getTimeInMillis();
        cal.setTime(end);
        long time2 = cal.getTimeInMillis();
        long between_days = (time2 - time1) / (1000 * 3600 * 24);

        return Math.abs(Integer.parseInt(String.valueOf(between_days)));
    }

    /**
     * 相差多少天
     *
     * @param str
     * @param end
     * @return
     */
    public static String compareTowDayDouble(Date str, Date end) {
        // 计算时间差（毫秒）
        long timeDiff = str.getTime() - end.getTime();
        // 转换为秒
        double secondsDiff = timeDiff / 1000.0;
        // 保留两位小数
        double secondsDiffWithDecimals = Math.round(secondsDiff * 100.0) / 100.0 / 60 / 60;
        double result = 24 - secondsDiffWithDecimals;
        return String.format("%.2f", result);
    }

    public static String daysBetween(long startDate, long endDate) {
        long min = (endDate - startDate) / 1000 / 60;
        BigDecimal bigDecimal = new BigDecimal(min).setScale(0, BigDecimal.ROUND_UP);
        return bigDecimal + "";
    }

    /**
     * 获取当月多少天
     *
     * @param date
     * @return
     */
    public static int dayByMonth(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);

        return instance.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

    /**
     * 获取传入时间的月份
     *
     * @param date
     * @return
     */
    public static int getMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.MONTH) + 1;
    }

    /**
     * 获取传入时间的月份
     *
     * @param date
     * @return
     */
    public static int getYear(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.YEAR);
    }

    /**
     * 获取传入时间 一天的开始时间
     *
     * @return
     */
    public static Date getStartByDay(Date date) {
        Calendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        // 0可以修改，0代表当前时间，-1代表前一天
        calendar.add(Calendar.DAY_OF_MONTH, 0);

        //一天的开始时间 yyyy:MM:dd 00:00:00
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date dayStart = calendar.getTime();
        return dayStart;

    }

    /**
     * 获取传入时间 一天的结束时间
     *
     * @return
     */
    public static Date getEndByDay(Date date) {
        Calendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        //一天的结束时间 yyyy:MM:dd 23:59:59
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        Date dayEnd = calendar.getTime();
        return dayEnd;


    }

    /**
     * 指定小时的开始和结束时间
     * @param hour
     * @return
     */
    public static Date getStartTimeForHour(int hour) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        return calendar.getTime();
    }

    public static Date getEndTimeForHour(int hour) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);

        return calendar.getTime();
    }

    /**
     * 根据身份证号计算年龄
     *
     * @param idCard 身份证号
     * @return 年龄，如果解析失败返回-1
     */
    public static double calculateAge(String idCard) {
        try {
            // 假设身份证号中出生日期的起始和结束位置（这里根据具体身份证号码格式可能需要调整）
            String birthdayStr = idCard.substring(6, 14);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
            Date birthday = sdf.parse(birthdayStr);

            Calendar birthDate = Calendar.getInstance();
            birthDate.setTime(birthday);

            Calendar currentDate = Calendar.getInstance();

            // 计算出生日期到当前日期的总天数
            long days = daysBetween(birthDate, currentDate);

            // 使用公式计算年龄，并保留两位小数
            double age = days / 365.25;

            // 使用 DecimalFormat 格式化输出
            DecimalFormat df = new DecimalFormat("#.##");
            return Double.parseDouble(df.format(age));
        } catch (ParseException | IndexOutOfBoundsException e) {
            e.printStackTrace();
            return -1; // 解析失败返回-1
        }
    }

    /**
     * 计算两个日期之间的天数
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @return 日期间的天数
     */
    public static long daysBetween(Calendar startDate, Calendar endDate) {
        long startMillis = startDate.getTimeInMillis();
        long endMillis = endDate.getTimeInMillis();
        return (endMillis - startMillis) / (1000 * 60 * 60 * 24);
    }


    /**
     * 计算两个日期之间的天数保留两位小数
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @return 日期间的天数
     */
    public static String daysBetween(Date startDate, long endDate) {
        long start = (startDate.getTime() / 1000 + 8 * 3600) / 86400 + 70 * 365 + 19;
        DecimalFormat df = new DecimalFormat("#.##");
        double end = (double) (endDate / 1000 + 8 * 3600) / 86400 + 70 * 365 + 19;
        double endDouble = Double.parseDouble(df.format(end));
        double days = (double) start - endDouble;
        String string = String.valueOf(Double.parseDouble(df.format(days)));
        string = string.replaceAll("-", "");
        return string;
    }


    /**
     * 计算区间
     *
     * @param date
     * @return
     */
    public static String getDataForTime(Date date) {
        int hour = date.getHours();
        int minute = date.getMinutes();
        // 将小时转换为分钟并加上分钟数
        int timeSlot = hour * 60 + minute;
        // 计算时间段的起始小时
        int timeSlotStart = timeSlot / 60;
        // 计算时间段的结束小时
        int timeSlotEnd = (timeSlot / 60 + 1) % 24;
        return timeSlotStart + "-" + timeSlotEnd;
    }

    /**
     * 获取某月的天
     *
     * @param date
     * @return
     */
    public static int getDayByMonth(Date date) {
        DateTime dateTime = new DateTime(date);
        int dayOfMonth = dateTime.getDayOfMonth();
        return dayOfMonth;
    }

    public static boolean isSameDay(Date date1, Date date2) {
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(date1);
        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(date2);

        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH) &&
                cal1.get(Calendar.DAY_OF_MONTH) == cal2.get(Calendar.DAY_OF_MONTH);
    }

    public static void main(String[] args) {
        long time = 1731042111797L;
        String string = daysBetween(time, System.currentTimeMillis());
        System.out.println("string = " + string);
    }
}
