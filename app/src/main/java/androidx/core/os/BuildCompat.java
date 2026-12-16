package androidx.core.os;

import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.PlaybackException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.RequiresOptIn;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007J\b\u0010\f\u001a\u00020\tH\u0007J\b\u0010\r\u001a\u00020\tH\u0007J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0007J\b\u0010\u0012\u001a\u00020\tH\u0007J\b\u0010\u0013\u001a\u00020\tH\u0007J\b\u0010\u0014\u001a\u00020\tH\u0007J\b\u0010\u0015\u001a\u00020\tH\u0007J\b\u0010\u0016\u001a\u00020\tH\u0007J\b\u0010\u0017\u001a\u00020\tH\u0007J\b\u0010\u0018\u001a\u00020\tH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Landroidx/core/os/BuildCompat;", "", "()V", "AD_SERVICES_EXTENSION_INT", "", "R_EXTENSION_INT", "S_EXTENSION_INT", "T_EXTENSION_INT", "isAtLeastN", "", "isAtLeastNMR1", "isAtLeastO", "isAtLeastOMR1", "isAtLeastP", "isAtLeastPreReleaseCodename", "codename", "", "buildCodename", "isAtLeastQ", "isAtLeastR", "isAtLeastS", "isAtLeastSv2", "isAtLeastT", "isAtLeastU", "isAtLeastV", "Api30Impl", "PrereleaseSdkCheck", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BuildCompat {

    @ChecksSdkIntAtLeast(extension = PlaybackException.CUSTOM_ERROR_CODE_BASE)
    @JvmField
    public static final int AD_SERVICES_EXTENSION_INT = 0;

    @NotNull
    public static final BuildCompat INSTANCE = null;

    @ChecksSdkIntAtLeast(extension = 30)
    @JvmField
    public static final int R_EXTENSION_INT = 0;

    @ChecksSdkIntAtLeast(extension = 31)
    @JvmField
    public static final int S_EXTENSION_INT = 0;

    @ChecksSdkIntAtLeast(extension = 33)
    @JvmField
    public static final int T_EXTENSION_INT = 0;

    @RequiresApi(30)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Landroidx/core/os/BuildCompat$Api30Impl;", "", "()V", "getExtensionVersion", "", "extension", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class Api30Impl {

        @NotNull
        public static final Api30Impl INSTANCE = null;

        static {
            INSTANCE = new Api30Impl();
        }

        private Api30Impl() {
        }

        public final int getExtensionVersion(int r3) {
            return SdkExtensions.getExtensionVersion(r3);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/core/os/BuildCompat$PrereleaseSdkCheck;", "", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @RequiresOptIn
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention
    public @interface PrereleaseSdkCheck {
    }

    static {
        INSTANCE = new BuildCompat();
        int r3 = Build.VERSION.SDK_INT;
        int r4 = 0;
        if (r3 < 30) goto L5;
        int r5 = Api30Impl.INSTANCE.getExtensionVersion(30);
    L6:
        R_EXTENSION_INT = r5;
        if (r3 < 30) goto L9;
        int r6 = Api30Impl.INSTANCE.getExtensionVersion(31);
    L10:
        S_EXTENSION_INT = r6;
        if (r3 < 30) goto L13;
        int r7 = Api30Impl.INSTANCE.getExtensionVersion(33);
    L14:
        T_EXTENSION_INT = r7;
        if (r3 < 30) goto L17;
        r4 = Api30Impl.INSTANCE.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE);
    L17:
        AD_SERVICES_EXTENSION_INT = r4;
        return;
    L13:
        r7 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }

    private BuildCompat() {
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 24)
    public static final boolean isAtLeastN() {
        return true;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 25)
    public static final boolean isAtLeastNMR1() {
        if (Build.VERSION.SDK_INT < 25) goto L6;
        return true;
    L6:
        return false;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 26)
    public static final boolean isAtLeastO() {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        return true;
    L6:
        return false;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 27)
    public static final boolean isAtLeastOMR1() {
        if (Build.VERSION.SDK_INT < 27) goto L6;
        return true;
    L6:
        return false;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 28)
    public static final boolean isAtLeastP() {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        return true;
    L6:
        return false;
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public static final boolean isAtLeastPreReleaseCodename(@NotNull String r3, @NotNull String r4) {
        Intrinsics.h(r3, "codename");
        Intrinsics.h(r4, "buildCodename");
        if (Intrinsics.c("REL", r4) == false) goto L5;
        return false;
    L5:
        Locale r5 = Locale.ROOT;
        String r6 = r4.toUpperCase(r5);
        Intrinsics.g(r6, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String r7 = r3.toUpperCase(r5);
        Intrinsics.g(r7, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (r6.compareTo(r7) < 0) goto L9;
        return true;
    L9:
        return false;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 29)
    public static final boolean isAtLeastQ() {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        return true;
    L6:
        return false;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 30)
    public static final boolean isAtLeastR() {
        if (Build.VERSION.SDK_INT < 30) goto L6;
        return true;
    L6:
        return false;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 31, codename = ExifInterface.LATITUDE_SOUTH)
    public static final boolean isAtLeastS() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 31) goto L5;
        return true;
    L5:
        if (r3 < 30) goto L9;
        String r4 = Build.VERSION.CODENAME;
        Intrinsics.g(r4, "CODENAME");
        if (isAtLeastPreReleaseCodename(ExifInterface.LATITUDE_SOUTH, r4) == true) goto L14;
        return false;
    L14:
        return true;
    L9:
        return false;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 32, codename = "Sv2")
    public static final boolean isAtLeastSv2() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 32) goto L5;
        return true;
    L5:
        if (r3 < 31) goto L9;
        String r4 = Build.VERSION.CODENAME;
        Intrinsics.g(r4, "CODENAME");
        if (isAtLeastPreReleaseCodename("Sv2", r4) == true) goto L14;
        return false;
    L14:
        return true;
    L9:
        return false;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 33, codename = "Tiramisu")
    public static final boolean isAtLeastT() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 33) goto L5;
        return true;
    L5:
        if (r3 < 32) goto L9;
        String r4 = Build.VERSION.CODENAME;
        Intrinsics.g(r4, "CODENAME");
        if (isAtLeastPreReleaseCodename("Tiramisu", r4) == true) goto L14;
        return false;
    L14:
        return true;
    L9:
        return false;
    }

    @Deprecated
    @JvmStatic
    @ChecksSdkIntAtLeast(api = 34, codename = "UpsideDownCake")
    public static final boolean isAtLeastU() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 34) goto L5;
        return true;
    L5:
        if (r3 < 33) goto L9;
        String r4 = Build.VERSION.CODENAME;
        Intrinsics.g(r4, "CODENAME");
        if (isAtLeastPreReleaseCodename("UpsideDownCake", r4) == true) goto L14;
        return false;
    L14:
        return true;
    L9:
        return false;
    }

    @JvmStatic
    @ChecksSdkIntAtLeast(api = 35, codename = "VanillaIceCream")
    public static final boolean isAtLeastV() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 35) goto L5;
        return true;
    L5:
        if (r3 < 34) goto L9;
        String r4 = Build.VERSION.CODENAME;
        Intrinsics.g(r4, "CODENAME");
        if (isAtLeastPreReleaseCodename("VanillaIceCream", r4) == true) goto L14;
        return false;
    L14:
        return true;
    L9:
        return false;
    }
}
