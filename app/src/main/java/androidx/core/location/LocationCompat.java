package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class LocationCompat {
    public static final String EXTRA_BEARING_ACCURACY = "bearingAccuracy";
    public static final String EXTRA_IS_MOCK = "mockLocation";
    public static final String EXTRA_MSL_ALTITUDE = "androidx.core.location.extra.MSL_ALTITUDE";
    public static final String EXTRA_MSL_ALTITUDE_ACCURACY = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";
    public static final String EXTRA_SPEED_ACCURACY = "speedAccuracy";
    public static final String EXTRA_VERTICAL_ACCURACY = "verticalAccuracy";

    @Nullable
    private static Field sFieldsMaskField;

    @Nullable
    private static Integer sHasBearingAccuracyMask;

    @Nullable
    private static Integer sHasSpeedAccuracyMask;

    @Nullable
    private static Integer sHasVerticalAccuracyMask;

    @Nullable
    private static Method sSetIsFromMockProviderMethod;

    @RequiresApi(26)
    private static class Api26Impl {
        private Api26Impl() {
        }

        static float getBearingAccuracyDegrees(Location r3) {
            return r3.getBearingAccuracyDegrees();
        }

        static float getSpeedAccuracyMetersPerSecond(Location r3) {
            return r3.getSpeedAccuracyMetersPerSecond();
        }

        static float getVerticalAccuracyMeters(Location r3) {
            return r3.getVerticalAccuracyMeters();
        }

        static boolean hasBearingAccuracy(Location r3) {
            return r3.hasBearingAccuracy();
        }

        static boolean hasSpeedAccuracy(Location r3) {
            return r3.hasSpeedAccuracy();
        }

        static boolean hasVerticalAccuracy(Location r3) {
            return r3.hasVerticalAccuracy();
        }

        static void removeBearingAccuracy(Location r3) {
            byte r4 = (byte) (LocationCompat.getFieldsMaskField().getByte(r3) & (~LocationCompat.getHasBearingAccuracyMask()));     // Catch: IllegalAccessException -> L4 NoSuchFieldException -> L7
            LocationCompat.getFieldsMaskField().setByte(r3, r4);     // Catch: IllegalAccessException -> L4 NoSuchFieldException -> L7
            return;
        L4:
            e = move-exception;
            IllegalAccessError r5 = new IllegalAccessError();
            r5.initCause(e);
            throw r5;
        L7:
            e = move-exception;
            NoSuchFieldError r6 = new NoSuchFieldError();
            r6.initCause(e);
            throw r6;
        }

        static void removeSpeedAccuracy(Location r3) {
            byte r4 = (byte) (LocationCompat.getFieldsMaskField().getByte(r3) & (~LocationCompat.getHasSpeedAccuracyMask()));     // Catch: IllegalAccessException -> L4 NoSuchFieldException -> L7
            LocationCompat.getFieldsMaskField().setByte(r3, r4);     // Catch: IllegalAccessException -> L4 NoSuchFieldException -> L7
            return;
        L4:
            e = move-exception;
            IllegalAccessError r5 = new IllegalAccessError();
            r5.initCause(e);
            throw r5;
        L7:
            e = move-exception;
            NoSuchFieldError r6 = new NoSuchFieldError();
            r6.initCause(e);
            throw r6;
        }

        static void removeVerticalAccuracy(Location r3) {
            byte r4 = (byte) (LocationCompat.getFieldsMaskField().getByte(r3) & (~LocationCompat.getHasVerticalAccuracyMask()));     // Catch: Throwable -> L4
            LocationCompat.getFieldsMaskField().setByte(r3, r4);     // Catch: Throwable -> L4
            return;
        L4:
            e = move-exception;
            IllegalAccessError r5 = new IllegalAccessError();
            r5.initCause(e);
            throw r5;
        }

        static void setBearingAccuracyDegrees(Location r3, float r4) {
            r3.setBearingAccuracyDegrees(r4);
        }

        static void setSpeedAccuracyMetersPerSecond(Location r3, float r4) {
            r3.setSpeedAccuracyMetersPerSecond(r4);
        }

        static void setVerticalAccuracyMeters(Location r3, float r4) {
            r3.setVerticalAccuracyMeters(r4);
        }
    }

    @RequiresApi(28)
    private static class Api28Impl {
        private Api28Impl() {
        }

        static void removeBearingAccuracy(Location r24) {
            if (r24.hasBearingAccuracy() == false) goto L22;
            String r3 = r24.getProvider();
            long r4 = r24.getTime();
            long r5 = r24.getElapsedRealtimeNanos();
            double r6 = r24.getLatitude();
            double r8 = r24.getLongitude();
            boolean r10 = r24.hasAltitude();
            double r11 = r24.getAltitude();
            boolean r13 = r24.hasSpeed();
            float r14 = r24.getSpeed();
            boolean r15 = r24.hasBearing();
            float r12 = r24.getBearing();
            boolean r17 = r24.hasAccuracy();
            float r16 = r24.getAccuracy();
            boolean r19 = r24.hasVerticalAccuracy();
            float r18 = r24.getVerticalAccuracyMeters();
            boolean r21 = r24.hasSpeedAccuracy();
            float r110 = r24.getSpeedAccuracyMetersPerSecond();
            Bundle r111 = r24.getExtras();
            r24.reset();
            r24.setProvider(r3);
            r24.setTime(r4);
            r24.setElapsedRealtimeNanos(r5);
            r24.setLatitude(r6);
            r24.setLongitude(r8);
            if (r10 == false) goto L8;
            r24.setAltitude(r11);
        L8:
            if (r13 == false) goto L10;
            r24.setSpeed(r14);
        L10:
            if (r15 == false) goto L12;
            r24.setBearing(r12);
        L12:
            if (r17 == false) goto L14;
            r24.setAccuracy(r16);
        L14:
            if (r19 == false) goto L16;
            r24.setVerticalAccuracyMeters(r18);
        L16:
            if (r21 == false) goto L18;
            r24.setBearingAccuracyDegrees(r110);
        L18:
            if (r111 == null) goto L21;
            r24.setExtras(r111);
            return;
        L21:
            return;
        }

        static void removeSpeedAccuracy(Location r24) {
            if (r24.hasSpeedAccuracy() == false) goto L22;
            String r3 = r24.getProvider();
            long r4 = r24.getTime();
            long r5 = r24.getElapsedRealtimeNanos();
            double r6 = r24.getLatitude();
            double r8 = r24.getLongitude();
            boolean r10 = r24.hasAltitude();
            double r11 = r24.getAltitude();
            boolean r13 = r24.hasSpeed();
            float r14 = r24.getSpeed();
            boolean r15 = r24.hasBearing();
            float r12 = r24.getBearing();
            boolean r17 = r24.hasAccuracy();
            float r16 = r24.getAccuracy();
            boolean r19 = r24.hasVerticalAccuracy();
            float r18 = r24.getVerticalAccuracyMeters();
            boolean r21 = r24.hasBearingAccuracy();
            float r110 = r24.getBearingAccuracyDegrees();
            Bundle r111 = r24.getExtras();
            r24.reset();
            r24.setProvider(r3);
            r24.setTime(r4);
            r24.setElapsedRealtimeNanos(r5);
            r24.setLatitude(r6);
            r24.setLongitude(r8);
            if (r10 == false) goto L8;
            r24.setAltitude(r11);
        L8:
            if (r13 == false) goto L10;
            r24.setSpeed(r14);
        L10:
            if (r15 == false) goto L12;
            r24.setBearing(r12);
        L12:
            if (r17 == false) goto L14;
            r24.setAccuracy(r16);
        L14:
            if (r19 == false) goto L16;
            r24.setVerticalAccuracyMeters(r18);
        L16:
            if (r21 == false) goto L18;
            r24.setBearingAccuracyDegrees(r110);
        L18:
            if (r111 == null) goto L21;
            r24.setExtras(r111);
            return;
        L21:
            return;
        }

        static void removeVerticalAccuracy(Location r24) {
            if (r24.hasVerticalAccuracy() == false) goto L22;
            String r3 = r24.getProvider();
            long r4 = r24.getTime();
            long r5 = r24.getElapsedRealtimeNanos();
            double r6 = r24.getLatitude();
            double r8 = r24.getLongitude();
            boolean r10 = r24.hasAltitude();
            double r11 = r24.getAltitude();
            boolean r13 = r24.hasSpeed();
            float r14 = r24.getSpeed();
            boolean r15 = r24.hasBearing();
            float r12 = r24.getBearing();
            boolean r17 = r24.hasAccuracy();
            float r16 = r24.getAccuracy();
            boolean r19 = r24.hasSpeedAccuracy();
            float r18 = r24.getSpeedAccuracyMetersPerSecond();
            boolean r21 = r24.hasBearingAccuracy();
            float r110 = r24.getBearingAccuracyDegrees();
            Bundle r111 = r24.getExtras();
            r24.reset();
            r24.setProvider(r3);
            r24.setTime(r4);
            r24.setElapsedRealtimeNanos(r5);
            r24.setLatitude(r6);
            r24.setLongitude(r8);
            if (r10 == false) goto L8;
            r24.setAltitude(r11);
        L8:
            if (r13 == false) goto L10;
            r24.setSpeed(r14);
        L10:
            if (r15 == false) goto L12;
            r24.setBearing(r12);
        L12:
            if (r17 == false) goto L14;
            r24.setAccuracy(r16);
        L14:
            if (r19 == false) goto L16;
            r24.setSpeedAccuracyMetersPerSecond(r18);
        L16:
            if (r21 == false) goto L18;
            r24.setBearingAccuracyDegrees(r110);
        L18:
            if (r111 == null) goto L21;
            r24.setExtras(r111);
            return;
        L21:
            return;
        }
    }

    @RequiresApi(29)
    private static class Api29Impl {
        private Api29Impl() {
        }

        static void removeBearingAccuracy(Location r3) {
            if (r3.hasBearingAccuracy() == true) goto L5;
            return;
        L5:
            double r4 = r3.getElapsedRealtimeUncertaintyNanos();
            Api28Impl.removeBearingAccuracy(r3);
            r3.setElapsedRealtimeUncertaintyNanos(r4);
        }

        static void removeSpeedAccuracy(Location r3) {
            if (r3.hasSpeedAccuracy() == true) goto L5;
            return;
        L5:
            double r4 = r3.getElapsedRealtimeUncertaintyNanos();
            Api28Impl.removeSpeedAccuracy(r3);
            r3.setElapsedRealtimeUncertaintyNanos(r4);
        }

        static void removeVerticalAccuracy(Location r3) {
            if (r3.hasVerticalAccuracy() == true) goto L5;
            return;
        L5:
            double r4 = r3.getElapsedRealtimeUncertaintyNanos();
            Api28Impl.removeVerticalAccuracy(r3);
            r3.setElapsedRealtimeUncertaintyNanos(r4);
        }
    }

    @RequiresApi(31)
    static class Api31Impl {
        private Api31Impl() {
        }

        static boolean isMock(Location r3) {
            return r3.isMock();
        }
    }

    @RequiresApi(33)
    private static class Api33Impl {
        private Api33Impl() {
        }

        static void removeBearingAccuracy(Location r3) {
            r3.removeBearingAccuracy();
        }

        static void removeSpeedAccuracy(Location r3) {
            r3.removeSpeedAccuracy();
        }

        static void removeVerticalAccuracy(Location r3) {
            r3.removeVerticalAccuracy();
        }
    }

    @RequiresApi(34)
    private static class Api34Impl {
        private Api34Impl() {
        }

        static float getMslAltitudeAccuracyMeters(Location r3) {
            return r3.getMslAltitudeAccuracyMeters();
        }

        static double getMslAltitudeMeters(Location r3) {
            return r3.getMslAltitudeMeters();
        }

        static boolean hasMslAltitude(Location r3) {
            return r3.hasMslAltitude();
        }

        static boolean hasMslAltitudeAccuracy(Location r3) {
            return r3.hasMslAltitudeAccuracy();
        }

        static void removeMslAltitude(Location r3) {
            r3.removeMslAltitude();
        }

        static void removeMslAltitudeAccuracy(Location r3) {
            r3.removeMslAltitudeAccuracy();
        }

        static void setMslAltitudeAccuracyMeters(Location r3, float r4) {
            r3.setMslAltitudeAccuracyMeters(r4);
        }

        static void setMslAltitudeMeters(Location r3, double r4) {
            r3.setMslAltitudeMeters(r4);
        }
    }

    private LocationCompat() {
    }

    private static boolean containsExtra(@NonNull Location r3, String r4) {
        Bundle r5 = r3.getExtras();
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.containsKey(r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static float getBearingAccuracyDegrees(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        Bundle r4 = r3.getExtras();
        if (r4 != null) goto L10;
        return 0.0f;
    L10:
        return r4.getFloat(EXTRA_BEARING_ACCURACY, 0.0f);
    L5:
        return Api26Impl.getBearingAccuracyDegrees(r3);
    }

    public static long getElapsedRealtimeMillis(@NonNull Location r3) {
        return TimeUnit.NANOSECONDS.toMillis(r3.getElapsedRealtimeNanos());
    }

    @ReplaceWith(expression = "location.getElapsedRealtimeNanos()")
    @Deprecated
    public static long getElapsedRealtimeNanos(@NonNull Location r3) {
        return r3.getElapsedRealtimeNanos();
    }

    @SuppressLint({"BlockedPrivateApi"})
    static Field getFieldsMaskField() throws NoSuchFieldException {
        if (sFieldsMaskField != null) goto L6;
        Field r3 = Location.class.getDeclaredField("mFieldsMask");
        sFieldsMaskField = r3;
        r3.setAccessible(true);
    L6:
        return sFieldsMaskField;
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    static int getHasBearingAccuracyMask() throws NoSuchFieldException, IllegalAccessException {
        if (sHasBearingAccuracyMask != null) goto L6;
        Field r3 = Location.class.getDeclaredField("HAS_BEARING_ACCURACY_MASK");
        r3.setAccessible(true);
        sHasBearingAccuracyMask = Integer.valueOf(r3.getInt(null));
    L6:
        return sHasBearingAccuracyMask.intValue();
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    static int getHasSpeedAccuracyMask() throws NoSuchFieldException, IllegalAccessException {
        if (sHasSpeedAccuracyMask != null) goto L6;
        Field r3 = Location.class.getDeclaredField("HAS_SPEED_ACCURACY_MASK");
        r3.setAccessible(true);
        sHasSpeedAccuracyMask = Integer.valueOf(r3.getInt(null));
    L6:
        return sHasSpeedAccuracyMask.intValue();
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    static int getHasVerticalAccuracyMask() throws NoSuchFieldException, IllegalAccessException {
        if (sHasVerticalAccuracyMask != null) goto L6;
        Field r3 = Location.class.getDeclaredField("HAS_VERTICAL_ACCURACY_MASK");
        r3.setAccessible(true);
        sHasVerticalAccuracyMask = Integer.valueOf(r3.getInt(null));
    L6:
        return sHasVerticalAccuracyMask.intValue();
    }

    @FloatRange(from = 0.0d)
    public static float getMslAltitudeAccuracyMeters(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.getMslAltitudeAccuracyMeters(r3);
    L7:
        return getOrCreateExtras(r3).getFloat(EXTRA_MSL_ALTITUDE_ACCURACY);
    }

    public static double getMslAltitudeMeters(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.getMslAltitudeMeters(r3);
    L7:
        return getOrCreateExtras(r3).getDouble(EXTRA_MSL_ALTITUDE);
    }

    private static Bundle getOrCreateExtras(@NonNull Location r3) {
        Bundle r4 = r3.getExtras();
        if (r4 != null) goto L6;
        r3.setExtras(new Bundle());
        return r3.getExtras();
    L6:
        return r4;
    }

    private static Method getSetIsFromMockProviderMethod() throws NoSuchMethodException {
        if (sSetIsFromMockProviderMethod != null) goto L6;
        Method r3 = Location.class.getDeclaredMethod("setIsFromMockProvider", new Class[]{Boolean.TYPE});
        sSetIsFromMockProviderMethod = r3;
        r3.setAccessible(true);
    L6:
        return sSetIsFromMockProviderMethod;
    }

    public static float getSpeedAccuracyMetersPerSecond(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        Bundle r4 = r3.getExtras();
        if (r4 != null) goto L10;
        return 0.0f;
    L10:
        return r4.getFloat(EXTRA_SPEED_ACCURACY, 0.0f);
    L5:
        return Api26Impl.getSpeedAccuracyMetersPerSecond(r3);
    }

    public static float getVerticalAccuracyMeters(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        Bundle r4 = r3.getExtras();
        if (r4 != null) goto L10;
        return 0.0f;
    L10:
        return r4.getFloat("verticalAccuracy", 0.0f);
    L5:
        return Api26Impl.getVerticalAccuracyMeters(r3);
    }

    public static boolean hasBearingAccuracy(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return Api26Impl.hasBearingAccuracy(r3);
    L7:
        return containsExtra(r3, EXTRA_BEARING_ACCURACY);
    }

    public static boolean hasMslAltitude(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.hasMslAltitude(r3);
    L7:
        return containsExtra(r3, EXTRA_MSL_ALTITUDE);
    }

    public static boolean hasMslAltitudeAccuracy(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.hasMslAltitudeAccuracy(r3);
    L7:
        return containsExtra(r3, EXTRA_MSL_ALTITUDE_ACCURACY);
    }

    public static boolean hasSpeedAccuracy(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return Api26Impl.hasSpeedAccuracy(r3);
    L7:
        return containsExtra(r3, EXTRA_SPEED_ACCURACY);
    }

    public static boolean hasVerticalAccuracy(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return Api26Impl.hasVerticalAccuracy(r3);
    L7:
        return containsExtra(r3, "verticalAccuracy");
    }

    public static boolean isMock(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 31) goto L7;
        return Api31Impl.isMock(r3);
    L7:
        return r3.isFromMockProvider();
    }

    public static void removeBearingAccuracy(@NonNull Location r3) {
        int r4 = Build.VERSION.SDK_INT;
        if (r4 < 33) goto L7;
        Api33Impl.removeBearingAccuracy(r3);
        return;
    L7:
        if (r4 < 29) goto L11;
        Api29Impl.removeBearingAccuracy(r3);
        return;
    L11:
        if (r4 < 28) goto L15;
        Api28Impl.removeBearingAccuracy(r3);
        return;
    L15:
        if (r4 < 26) goto L18;
        Api26Impl.removeBearingAccuracy(r3);
        return;
    L18:
        removeExtra(r3, EXTRA_BEARING_ACCURACY);
    }

    private static void removeExtra(@NonNull Location r3, String r4) {
        Bundle r5 = r3.getExtras();
        if (r5 == null) goto L8;
        r5.remove(r4);
        if (r5.isEmpty() == false) goto L9;
        r3.setExtras(null);
        return;
    L9:
        return;
    }

    public static void removeMslAltitude(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.removeMslAltitude(r3);
        return;
    L6:
        removeExtra(r3, EXTRA_MSL_ALTITUDE);
    }

    public static void removeMslAltitudeAccuracy(@NonNull Location r3) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.removeMslAltitudeAccuracy(r3);
        return;
    L6:
        removeExtra(r3, EXTRA_MSL_ALTITUDE_ACCURACY);
    }

    public static void removeSpeedAccuracy(@NonNull Location r3) {
        int r4 = Build.VERSION.SDK_INT;
        if (r4 < 33) goto L7;
        Api33Impl.removeSpeedAccuracy(r3);
        return;
    L7:
        if (r4 < 29) goto L11;
        Api29Impl.removeSpeedAccuracy(r3);
        return;
    L11:
        if (r4 < 28) goto L15;
        Api28Impl.removeSpeedAccuracy(r3);
        return;
    L15:
        if (r4 < 26) goto L18;
        Api26Impl.removeSpeedAccuracy(r3);
        return;
    L18:
        removeExtra(r3, EXTRA_SPEED_ACCURACY);
    }

    public static void removeVerticalAccuracy(@NonNull Location r3) {
        int r4 = Build.VERSION.SDK_INT;
        if (r4 < 33) goto L7;
        Api33Impl.removeVerticalAccuracy(r3);
        return;
    L7:
        if (r4 < 29) goto L11;
        Api29Impl.removeVerticalAccuracy(r3);
        return;
    L11:
        if (r4 < 28) goto L15;
        Api28Impl.removeVerticalAccuracy(r3);
        return;
    L15:
        if (r4 < 26) goto L18;
        Api26Impl.removeVerticalAccuracy(r3);
        return;
    L18:
        removeExtra(r3, "verticalAccuracy");
    }

    public static void setBearingAccuracyDegrees(@NonNull Location r3, float r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setBearingAccuracyDegrees(r3, r4);
        return;
    L6:
        getOrCreateExtras(r3).putFloat(EXTRA_BEARING_ACCURACY, r4);
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static void setMock(@NonNull Location r3, boolean r4) {
        getSetIsFromMockProviderMethod().invoke(r3, new Object[]{Boolean.valueOf(r4)});     // Catch: InvocationTargetException -> L4 IllegalAccessException -> L7 NoSuchMethodException -> L10
        return;
    L7:
        e = move-exception;
        IllegalAccessError r5 = new IllegalAccessError();
        r5.initCause(e);
        throw r5;
    L10:
        e = move-exception;
        NoSuchMethodError r6 = new NoSuchMethodError();
        r6.initCause(e);
        throw r6;
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public static void setMslAltitudeAccuracyMeters(@NonNull Location r3, @FloatRange(from = 0.0d) float r4) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.setMslAltitudeAccuracyMeters(r3, r4);
        return;
    L6:
        getOrCreateExtras(r3).putFloat(EXTRA_MSL_ALTITUDE_ACCURACY, r4);
    }

    public static void setMslAltitudeMeters(@NonNull Location r3, double r4) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.setMslAltitudeMeters(r3, r4);
        return;
    L6:
        getOrCreateExtras(r3).putDouble(EXTRA_MSL_ALTITUDE, r4);
    }

    public static void setSpeedAccuracyMetersPerSecond(@NonNull Location r3, float r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setSpeedAccuracyMetersPerSecond(r3, r4);
        return;
    L6:
        getOrCreateExtras(r3).putFloat(EXTRA_SPEED_ACCURACY, r4);
    }

    public static void setVerticalAccuracyMeters(@NonNull Location r3, float r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.setVerticalAccuracyMeters(r3, r4);
        return;
    L6:
        getOrCreateExtras(r3).putFloat("verticalAccuracy", r4);
    }
}
