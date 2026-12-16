package androidx.core.text.util;

import android.icu.number.NumberFormatter;
import android.icu.number.UnlocalizedNumberFormatter;
import android.icu.text.DateFormat;
import android.icu.text.DateTimePatternGenerator;
import android.icu.util.Calendar;
import android.icu.util.MeasureUnit;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
public final class LocalePreferences {
    private static final String TAG = "LocalePreferences";
    private static final String[] WEATHER_FAHRENHEIT_COUNTRIES = null;

    /* JADX INFO: renamed from: androidx.core.text.util.LocalePreferences$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$icu$text$DateFormat$HourCycle = null;

        static {
            int[] r3 = new int[b.a().length];
            $SwitchMap$android$icu$text$DateFormat$HourCycle = r3;
            r3[d.a(c.a())] = 1;     // Catch: NoSuchFieldError -> L8
        L18:
            $SwitchMap$android$icu$text$DateFormat$HourCycle[d.a(e.a())] = 2;     // Catch: NoSuchFieldError -> L9
        L12:
            $SwitchMap$android$icu$text$DateFormat$HourCycle[d.a(f.a())] = 3;     // Catch: NoSuchFieldError -> L10
        L14:
            $SwitchMap$android$icu$text$DateFormat$HourCycle[d.a(g.a())] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    @RequiresApi(24)
    private static class Api24Impl {
        private Api24Impl() {
        }

        static String getCalendarType(@NonNull Locale r3) {
            return Calendar.getInstance(r3).getType();
        }

        static Locale getDefaultLocale() {
            return Locale.getDefault(Locale.Category.FORMAT);
        }
    }

    @RequiresApi(33)
    private static class Api33Impl {
        private Api33Impl() {
        }

        static String getHourCycle(@NonNull Locale r3) {
            return getHourCycleType(DateTimePatternGenerator.getInstance(r3).getDefaultHourCycle());
        }

        private static String getHourCycleType(DateFormat.HourCycle r3) {
            int r4 = AnonymousClass1.$SwitchMap$android$icu$text$DateFormat$HourCycle[r3.ordinal()];
            if (r4 != 1) goto L5;
            return HourCycle.H11;
        L5:
            if (r4 != 2) goto L7;
            return HourCycle.H12;
        L7:
            if (r4 != 3) goto L9;
            return HourCycle.H23;
        L9:
            if (r4 == 4) goto L12;
            return "";
        L12:
            return HourCycle.H24;
        }

        static String getResolvedTemperatureUnit(@NonNull Locale r3) {
            String r4 = ((UnlocalizedNumberFormatter) ((UnlocalizedNumberFormatter) NumberFormatter.with().usage("weather")).unit(MeasureUnit.CELSIUS)).locale(r3).format(1).getOutputUnit().getIdentifier();
            if (r4.startsWith(TemperatureUnit.FAHRENHEIT) == false) goto L5;
            return TemperatureUnit.FAHRENHEIT;
        L5:
            return r4;
        }
    }

    public static class CalendarType {
        public static final String CHINESE = "chinese";
        public static final String DANGI = "dangi";
        public static final String DEFAULT = "";
        public static final String GREGORIAN = "gregorian";
        public static final String HEBREW = "hebrew";
        public static final String INDIAN = "indian";
        public static final String ISLAMIC = "islamic";
        public static final String ISLAMIC_CIVIL = "islamic-civil";
        public static final String ISLAMIC_RGSA = "islamic-rgsa";
        public static final String ISLAMIC_TBLA = "islamic-tbla";
        public static final String ISLAMIC_UMALQURA = "islamic-umalqura";
        public static final String PERSIAN = "persian";
        private static final String U_EXTENSION_TAG = "ca";

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public @interface CalendarTypes {
        }

        private CalendarType() {
        }
    }

    public static class FirstDayOfWeek {
        public static final String DEFAULT = "";
        public static final String FRIDAY = "fri";
        public static final String MONDAY = "mon";
        public static final String SATURDAY = "sat";
        public static final String SUNDAY = "sun";
        public static final String THURSDAY = "thu";
        public static final String TUESDAY = "tue";
        private static final String U_EXTENSION_TAG = "fw";
        public static final String WEDNESDAY = "wed";

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public @interface Days {
        }

        private FirstDayOfWeek() {
        }
    }

    public static class HourCycle {
        public static final String DEFAULT = "";
        public static final String H11 = "h11";
        public static final String H12 = "h12";
        public static final String H23 = "h23";
        public static final String H24 = "h24";
        private static final String U_EXTENSION_TAG = "hc";

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public @interface HourCycleTypes {
        }

        private HourCycle() {
        }
    }

    public static class TemperatureUnit {
        public static final String CELSIUS = "celsius";
        public static final String DEFAULT = "";
        public static final String FAHRENHEIT = "fahrenhe";
        public static final String KELVIN = "kelvin";
        private static final String U_EXTENSION_TAG = "mu";

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public @interface TemperatureUnits {
        }

        private TemperatureUnit() {
        }
    }

    static {
        WEATHER_FAHRENHEIT_COUNTRIES = new String[]{"BS", "BZ", "KY", "PR", "PW", "US"};
    }

    private LocalePreferences() {
    }

    private static String getBaseFirstDayOfWeek(@NonNull Locale r3) {
        return getStringOfFirstDayOfWeek(java.util.Calendar.getInstance(r3).getFirstDayOfWeek());
    }

    private static String getBaseHourCycle(@NonNull Locale r3) {
        if (android.text.format.DateFormat.getBestDateTimePattern(r3, "jm").contains("H") == false) goto L6;
        return HourCycle.H23;
    L6:
        return HourCycle.H12;
    }

    @NonNull
    public static String getCalendarType() {
        return getCalendarType(true);
    }

    private static Locale getDefaultLocale() {
        return Locale.getDefault();
    }

    @NonNull
    public static String getFirstDayOfWeek() {
        return getFirstDayOfWeek(true);
    }

    @NonNull
    public static String getHourCycle() {
        return getHourCycle(true);
    }

    private static String getStringOfFirstDayOfWeek(int r7) {
        String[] r3 = {FirstDayOfWeek.SUNDAY, FirstDayOfWeek.MONDAY, FirstDayOfWeek.TUESDAY, FirstDayOfWeek.WEDNESDAY, FirstDayOfWeek.THURSDAY, FirstDayOfWeek.FRIDAY, FirstDayOfWeek.SATURDAY};
        if (r7 >= 1) goto L5;
        return "";
    L5:
        if (r7 <= 7) goto L7;
        return "";
    L7:
        return r3[r7 - 1];
    }

    private static String getTemperatureHardCoded(Locale r3) {
        if (Arrays.binarySearch(WEATHER_FAHRENHEIT_COUNTRIES, r3.getCountry()) < 0) goto L6;
        return TemperatureUnit.FAHRENHEIT;
    L6:
        return TemperatureUnit.CELSIUS;
    }

    @NonNull
    public static String getTemperatureUnit() {
        return getTemperatureUnit(true);
    }

    private static String getUnicodeLocaleType(String r3, String r4, Locale r5, boolean r6) {
        String r7 = r5.getUnicodeLocaleType(r3);
        if (r7 == null) goto L5;
        return r7;
    L5:
        if (r6 == true) goto L7;
        return r4;
    L7:
        return null;
    }

    @NonNull
    public static String getCalendarType(@NonNull Locale r3) {
        return getCalendarType(r3, true);
    }

    @NonNull
    public static String getFirstDayOfWeek(@NonNull Locale r3) {
        return getFirstDayOfWeek(r3, true);
    }

    @NonNull
    public static String getHourCycle(@NonNull Locale r3) {
        return getHourCycle(r3, true);
    }

    @NonNull
    public static String getTemperatureUnit(@NonNull Locale r3) {
        return getTemperatureUnit(r3, true);
    }

    @NonNull
    public static String getCalendarType(boolean r3) {
        return getCalendarType(Api24Impl.getDefaultLocale(), r3);
    }

    @NonNull
    public static String getFirstDayOfWeek(boolean r3) {
        return getFirstDayOfWeek(Api24Impl.getDefaultLocale(), r3);
    }

    @NonNull
    public static String getHourCycle(boolean r3) {
        return getHourCycle(Api24Impl.getDefaultLocale(), r3);
    }

    @NonNull
    public static String getTemperatureUnit(boolean r3) {
        return getTemperatureUnit(Api24Impl.getDefaultLocale(), r3);
    }

    @NonNull
    public static String getCalendarType(@NonNull Locale r3, boolean r4) {
        String r5 = getUnicodeLocaleType(DownloadCommon.DOWNLOAD_REPORT_CANCEL, "", r3, r4);
        if (r5 == null) goto L6;
        return r5;
    L6:
        return Api24Impl.getCalendarType(r3);
    }

    @NonNull
    public static String getFirstDayOfWeek(@NonNull Locale r3, boolean r4) {
        String r5 = getUnicodeLocaleType("fw", "", r3, r4);
        if (r5 == null) goto L6;
        return r5;
    L6:
        return getBaseFirstDayOfWeek(r3);
    }

    @NonNull
    public static String getHourCycle(@NonNull Locale r3, boolean r4) {
        String r5 = getUnicodeLocaleType("hc", "", r3, r4);
        if (r5 == null) goto L6;
        return r5;
    L6:
        if (Build.VERSION.SDK_INT < 33) goto L10;
        return Api33Impl.getHourCycle(r3);
    L10:
        return getBaseHourCycle(r3);
    }

    @NonNull
    public static String getTemperatureUnit(@NonNull Locale r3, boolean r4) {
        String r5 = getUnicodeLocaleType("mu", "", r3, r4);
        if (r5 == null) goto L6;
        return r5;
    L6:
        if (Build.VERSION.SDK_INT < 33) goto L10;
        return Api33Impl.getResolvedTemperatureUnit(r3);
    L10:
        return getTemperatureHardCoded(r3);
    }
}
