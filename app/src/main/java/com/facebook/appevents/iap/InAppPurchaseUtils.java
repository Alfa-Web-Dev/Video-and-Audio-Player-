package com.facebook.appevents.iap;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J#\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\b\nJE\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u001e\u0010\u000f\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u0010\"\b\u0012\u0002\b\u0003\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u001e\u0010\u000f\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u0010\"\b\u0012\u0002\b\u0003\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0012JE\u0010\u0014\u001a\u0004\u0018\u00010\u00012\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0016\u0010\u000f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0010\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseUtils;", "", "()V", "getClass", "Ljava/lang/Class;", "className", "", "getClassFromContext", "context", "Landroid/content/Context;", "getClassFromContext$facebook_core_release", "getDeclaredMethod", "Ljava/lang/reflect/Method;", "clazz", "methodName", "args", "", "getDeclaredMethod$facebook_core_release", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", "getMethod", "invokeMethod", "method", "obj", "(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "BillingClientVersion", "IAPProductType", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InAppPurchaseUtils {

    @NotNull
    public static final InAppPurchaseUtils INSTANCE = null;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", ListAdTypeShortCode.NONE, "V1", "V2_V4", "V5_V7", "V8_PLUS", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final enum BillingClientVersion extends Enum<BillingClientVersion> {
        private static final /* synthetic */ BillingClientVersion[] $VALUES = null;
        public static final BillingClientVersion NONE = null;
        public static final BillingClientVersion V1 = null;
        public static final BillingClientVersion V2_V4 = null;
        public static final BillingClientVersion V5_V7 = null;
        public static final BillingClientVersion V8_PLUS = null;

        @NotNull
        private final String type;

        private static final /* synthetic */ BillingClientVersion[] $values() {
            return new BillingClientVersion[]{NONE, V1, V2_V4, V5_V7, V8_PLUS};
        }

        static {
            NONE = new BillingClientVersion(ListAdTypeShortCode.NONE, 0, "none");
            V1 = new BillingClientVersion("V1", 1, "Android-GPBL-V1");
            V2_V4 = new BillingClientVersion("V2_V4", 2, "Android-GPBL-V2-V4");
            V5_V7 = new BillingClientVersion("V5_V7", 3, "Android-GPBL-V5-V7");
            V8_PLUS = new BillingClientVersion("V8_PLUS", 4, "Android-GPBL-V8-Plus");
            $VALUES = $values();
        }

        private BillingClientVersion(String r3, int r4, String r5) {
            super(r3, r4);
            this.type = r5;
        }

        public static BillingClientVersion valueOf(String r3) {
            return (BillingClientVersion) Enum.valueOf(BillingClientVersion.class, r3);
        }

        public static BillingClientVersion[] values() {
            return (BillingClientVersion[]) $VALUES.clone();
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "INAPP", "SUBS", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final enum IAPProductType extends Enum<IAPProductType> {
        private static final /* synthetic */ IAPProductType[] $VALUES = null;
        public static final IAPProductType INAPP = null;
        public static final IAPProductType SUBS = null;

        @NotNull
        private final String type;

        private static final /* synthetic */ IAPProductType[] $values() {
            return new IAPProductType[]{INAPP, SUBS};
        }

        static {
            INAPP = new IAPProductType("INAPP", 0, BillingClient.ProductType.INAPP);
            SUBS = new IAPProductType("SUBS", 1, BillingClient.ProductType.SUBS);
            $VALUES = $values();
        }

        private IAPProductType(String r3, int r4, String r5) {
            super(r3, r4);
            this.type = r5;
        }

        public static IAPProductType valueOf(String r3) {
            return (IAPProductType) Enum.valueOf(IAPProductType.class, r3);
        }

        public static IAPProductType[] values() {
            return (IAPProductType[]) $VALUES.clone();
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    static {
        INSTANCE = new InAppPurchaseUtils();
    }

    private InAppPurchaseUtils() {
    }

    @JvmStatic
    @Nullable
    public static final Class<?> getClass(@NotNull String r3) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseUtils.class) == false) goto L15;
        return null;
    L15:
        Intrinsics.h(r3, "className");     // Catch: Throwable -> L8
        return Class.forName(r3);
    L10:
        return null;
    L8:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, InAppPurchaseUtils.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Class<?> getClassFromContext$facebook_core_release(@NotNull Context r3, @NotNull String r4) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseUtils.class) == false) goto L15;
        return null;
    L15:
        Intrinsics.h(r3, "context");     // Catch: Throwable -> L8
        Intrinsics.h(r4, "className");     // Catch: Throwable -> L8
        return r3.getClassLoader().loadClass(r4);
    L10:
        return null;
    L8:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, InAppPurchaseUtils.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Method getDeclaredMethod$facebook_core_release(@NotNull Class<?> r3, @NotNull String r4, @NotNull Class<?>... r5) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseUtils.class) == false) goto L13;
        return null;
    L13:
        Intrinsics.h(r3, "clazz");     // Catch: Throwable -> L8
        Intrinsics.h(r4, "methodName");     // Catch: Throwable -> L8
        Intrinsics.h(r5, "args");     // Catch: Throwable -> L8
        return r3.getDeclaredMethod(r4, (Class[]) Arrays.copyOf(r5, r5.length));
    L10:
        return null;
    L8:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, InAppPurchaseUtils.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Method getMethod(@NotNull Class<?> r3, @NotNull String r4, @NotNull Class<?>... r5) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseUtils.class) == false) goto L13;
        return null;
    L13:
        Intrinsics.h(r3, "clazz");     // Catch: Throwable -> L8
        Intrinsics.h(r4, "methodName");     // Catch: Throwable -> L8
        Intrinsics.h(r5, "args");     // Catch: Throwable -> L8
        return r3.getMethod(r4, (Class[]) Arrays.copyOf(r5, r5.length));
    L10:
        return null;
    L8:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, InAppPurchaseUtils.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Object invokeMethod(@NotNull Class<?> r3, @NotNull Method r4, @Nullable Object r5, @NotNull Object... r6) {
        if (CrashShieldHandler.isObjectCrashing(InAppPurchaseUtils.class) == false) goto L17;
        return null;
    L17:
        Intrinsics.h(r3, "clazz");     // Catch: Throwable -> L9
        Intrinsics.h(r4, "method");     // Catch: Throwable -> L9
        Intrinsics.h(r6, "args");     // Catch: Throwable -> L9
        if (r5 == null) goto L11;
        Object r7 = r3.cast(r5);     // Catch: Throwable -> L9
    L19:
        return r4.invoke(r7, Arrays.copyOf(r6, r6.length));
    L14:
        return null;
    L11:
        r7 = null;
    L9:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, InAppPurchaseUtils.class);
        return null;
    }
}
