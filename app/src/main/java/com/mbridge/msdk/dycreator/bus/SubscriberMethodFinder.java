package com.mbridge.msdk.dycreator.bus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
class SubscriberMethodFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, List<SubscriberMethod>> f53240a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f53241b = null;

    static {
        f53240a = new HashMap();
        f53241b = new ConcurrentHashMap();
    }

    SubscriberMethodFinder() {
    }

    public static void clearSkipMethodNameVerifications() {
        f53241b.clear();
    }

    List<SubscriberMethod> a(Class<?> r16, String r17) {
        String r3 = r16.getName() + '.' + r17;
        Map<String, List<SubscriberMethod>> r4 = f53240a;
        monitor-enter(r4);
        List<SubscriberMethod> r5 = r4.get(r3);     // Catch: Throwable -> L57
        monitor-exit(r4);     // Catch: Throwable -> L57
        if (r5 == null) goto L8;
        return r5;
    L8:
        ArrayList r6 = new ArrayList();
        HashSet r7 = new HashSet();
        StringBuilder r8 = new StringBuilder();
        Class<?> r9 = r16;
    L9:
        if (r9 == null) goto L46;
        String r10 = r9.getName();
        if (r10.startsWith("java.") == true) goto L46;
        if (r10.startsWith("javax.") == true) goto L46;
        if (r10.startsWith("android.") == true) goto L46;
        Method[] r11 = r9.getDeclaredMethods();
        int r12 = r11.length;
        int r13 = 0;
    L18:
        if (r13 >= r12) goto L44;
        Method r14 = r11[r13];
        String r15 = r14.getName();
        if (r15.startsWith(r17) == false) goto L43;
        Class<?>[] r18 = r14.getParameterTypes();
        if (r18.length != 1) goto L43;
        String r19 = r15.substring(r17.length());
        if (r19.length() != 0) goto L27;
        ThreadMode r110 = ThreadMode.PostThread;
    L40:
        Class<?> r111 = r18[0];
        r8.setLength(0);
        r8.append(r15);
        r8.append('>');
        r8.append(r111.getName());
        if (r7.add(r8.toString()) == false) goto L43;
        r6.add(new SubscriberMethod(r14, r110, r111));
        goto L43
    L27:
        if (r19.equals("MainThread") == false) goto L30;
        r110 = ThreadMode.MainThread;
        goto L40
    L30:
        if (r19.equals("BackgroundThread") == false) goto L33;
        r110 = ThreadMode.BackgroundThread;
        goto L40
    L33:
        if (r19.equals("Async") == false) goto L35;
        r110 = ThreadMode.Async;
        goto L40
    L35:
        if (f53241b.containsKey(r9) == true) goto L43;
        throw new EventBusException("Illegal onEvent method, check for typos: " + r14);
    L43:
        r13 = r13 + 1;
        goto L18
    L44:
        r9 = r9.getSuperclass();
    L46:
        if (r6.isEmpty() == true) goto L56;
        Map<String, List<SubscriberMethod>> r20 = f53240a;
        monitor-enter(r20);
        r20.put(r3, r6);     // Catch: Throwable -> L52
        monitor-exit(r20);     // Catch: Throwable -> L52
        return r6;
    L52:
        th = move-exception;
        throw th;
    L56:
        throw new EventBusException("Subscriber " + r16 + " has no methods called " + r17);
    L57:
        th = move-exception;
        throw th;
    }

    static void a() {
        f53240a.clear();
    }

    static void a(Class<?> r3) {
        if (f53240a.isEmpty() == false) goto L7;
        f53241b.put(r3, r3);
        return;
    L7:
        throw new IllegalStateException("This method must be called before registering anything");
    }
}
