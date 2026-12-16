package com.google.gson.internal;

import com.google.gson.ReflectionAccessFilter;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ReflectionAccessFilterHelper {

    /* JADX INFO: renamed from: com.google.gson.internal.ReflectionAccessFilterHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static abstract class AccessChecker {
        static final AccessChecker INSTANCE = null;

        static {
            if (JavaVersion.isJava9OrLater() == true) goto L12;
        L6:
            AccessChecker r3 = null;
        L7:
            if (r3 != null) goto L9;
            r3 = new AnonymousClass2();
        L9:
            INSTANCE = r3;
            return;
        L12:
            final Method r4 = AccessibleObject.class.getDeclaredMethod("canAccess", new Class[]{Object.class});     // Catch: NoSuchMethodException -> L11
            r3 = new AnonymousClass1(r4);     // Catch: NoSuchMethodException -> L11
            goto L7
        }

        private AccessChecker() {
        }

        abstract boolean canAccess(AccessibleObject r3, Object r4);

        /* synthetic */ AccessChecker(AnonymousClass1 r3) {
            this();
        }
    }

    private ReflectionAccessFilterHelper() {
    }

    public static boolean canAccess(AccessibleObject r3, Object r4) {
        return AccessChecker.INSTANCE.canAccess(r3, r4);
    }

    public static ReflectionAccessFilter.FilterResult getFilterResult(List<ReflectionAccessFilter> r3, Class<?> r4) {
        Iterator<ReflectionAccessFilter> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        ReflectionAccessFilter.FilterResult r6 = r5.next().check(r4);
        if (r6 == ReflectionAccessFilter.FilterResult.INDECISIVE) goto L4;
        return r6;
    L9:
        return ReflectionAccessFilter.FilterResult.ALLOW;
    }

    public static boolean isAndroidType(Class<?> r3) {
        return isAndroidType(r3.getName());
    }

    public static boolean isAnyPlatformType(Class<?> r3) {
        String r4 = r3.getName();
        if (isAndroidType(r4) == false) goto L5;
        return true;
    L5:
        if (r4.startsWith("kotlin.") == false) goto L7;
        return true;
    L7:
        if (r4.startsWith("kotlinx.") == false) goto L9;
        return true;
    L9:
        if (r4.startsWith("scala.") == true) goto L17;
        return false;
    L17:
        return true;
    }

    public static boolean isJavaType(Class<?> r3) {
        return isJavaType(r3.getName());
    }

    private static boolean isAndroidType(String r3) {
        if (r3.startsWith("android.") == false) goto L5;
        return true;
    L5:
        if (r3.startsWith("androidx.") == false) goto L7;
        return true;
    L7:
        if (isJavaType(r3) == true) goto L14;
        return false;
    L14:
        return true;
    }

    private static boolean isJavaType(String r3) {
        if (r3.startsWith("java.") == false) goto L5;
        return true;
    L5:
        if (r3.startsWith("javax.") == true) goto L11;
        return false;
    L11:
        return true;
    }
}
