package com.mbridge.msdk.dycreator.bus;

import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public final class EventBus {
    public static String TAG;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static ExecutorService f53206n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile EventBus f53207o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map<Class<?>, List<Class<?>>> f53208p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, CopyOnWriteArrayList<Subscription>> f53209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Object, List<Class<?>>> f53210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, Object> f53211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<List<Object>> f53212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ThreadLocal<BooleanWrapper> f53213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f53214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HandlerPoster f53215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final BackgroundPoster f53216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AsyncPoster f53217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SubscriberMethodFinder f53218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f53219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f53220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map<String, Object> f53221m;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.bus.EventBus$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f53224a = null;

        static {
            int[] r3 = new int[ThreadMode.values().length];
            f53224a = r3;
            r3[ThreadMode.PostThread.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f53224a[ThreadMode.MainThread.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f53224a[ThreadMode.BackgroundThread.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f53224a[ThreadMode.Async.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static final class BooleanWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f53225a;

        BooleanWrapper() {
        }
    }

    interface PostCallback {
        void onPostCompleted(List<SubscriberExceptionEvent> r3);
    }

    static {
        f53206n = Executors.newCachedThreadPool();
        TAG = "Event";
        f53208p = new HashMap();
    }

    public EventBus() {
        this.f53209a = new HashMap();
        this.f53210b = new HashMap();
        this.f53211c = new ConcurrentHashMap();
        this.f53212d = new AnonymousClass1(this);
        this.f53213e = new AnonymousClass2(this);
        this.f53214f = "onEvent";
        this.f53215g = new HandlerPoster(this, Looper.getMainLooper(), 10);
        this.f53216h = new BackgroundPoster(this);
        this.f53217i = new AsyncPoster(this);
        this.f53218j = new SubscriberMethodFinder();
        this.f53220l = true;
        this.f53221m = new ConcurrentHashMap();
    }

    private void a(Object r3, String r4, boolean r5) {
        Iterator<SubscriberMethod> r6 = this.f53218j.a(r3.getClass(), r4).iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        a(r3, r6.next(), r5);
        goto L4
    }

    public static void clearCaches() {
        SubscriberMethodFinder.a();
        f53208p.clear();
    }

    public static void clearSkipMethodNameVerifications() {
        SubscriberMethodFinder.clearSkipMethodNameVerifications();
    }

    public static EventBus getDefault() {
        if (f53207o != null) goto L16;
        monitor-enter(EventBus.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53207o != null) goto L11;
        f53207o = new EventBus();     // Catch: Throwable -> L9
    L11:
        monitor-exit(EventBus.class);     // Catch: Throwable -> L9
    L16:
        return f53207o;
    }

    public static void skipMethodNameVerificationFor(Class<?> r3) {
        SubscriberMethodFinder.a(r3);
    }

    public void configureLogSubscriberExceptions(boolean r3) {
        if (this.f53219k == true) goto L7;
        this.f53220l = r3;
        return;
    L7:
        throw new EventBusException("This method must be called before any registration");
    }

    public Object getStickyEvent(Class<?> r3) {
        Map<Class<?>, Object> r4 = this.f53211c;
        monitor-enter(r4);
        Object r5 = this.f53211c.get(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public void post(Object r6) {
        List<Object> r3 = this.f53212d.get();
        r3.add(r6);
        BooleanWrapper r7 = this.f53213e.get();
        if (r7.f53225a == false) goto L5;
        return;
    L5:
        if (Looper.getMainLooper() != Looper.myLooper()) goto L7;
        boolean r4 = true;
    L8:
        r7.f53225a = true;
    L20:
    L13:
        th = move-exception;
        r7.f53225a = false;
        throw th;
    L10:
        if (r3.isEmpty() == true) goto L15;
        a(r3.remove(0), r4);     // Catch: Throwable -> L13
        goto L20
    L15:
        r7.f53225a = false;
        return;
    L7:
        r4 = false;
        goto L8
    }

    public void postSticky(Object r4) {
        post(r4);
        Map<Class<?>, Object> r3 = this.f53211c;
        monitor-enter(r3);
        this.f53211c.put(r4.getClass(), r4);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void register(Object r3) {
        a(r3, this.f53214f, false);
    }

    public void registerSticky(Object r3) {
        a(r3, this.f53214f, true);
    }

    public void release() {
        if (f53207o == null) goto L30;
        f53207o = null;
        f53206n = null;
        Map<Class<?>, List<Class<?>>> r3 = f53208p;
        if (r3 != null) goto L7;
    L9:
        Map<Class<?>, CopyOnWriteArrayList<Subscription>> r4 = this.f53209a;
        if (r4 != null) goto L12;
    L14:
        Map<Object, List<Class<?>>> r5 = this.f53210b;
        if (r5 != null) goto L17;
    L19:
        Map<Class<?>, Object> r6 = this.f53211c;
        if (r6 != null) goto L22;
    L24:
        Map<String, Object> r7 = this.f53221m;
        if (r7 != null) goto L27;
        return;
    L27:
        if (r7.size() <= 0) goto L32;
        this.f53221m.clear();
        return;
    L32:
        return;
    L22:
        if (r6.size() <= 0) goto L24;
        this.f53211c.clear();
        goto L24
    L17:
        if (r5.size() <= 0) goto L19;
        this.f53210b.clear();
        goto L19
    L12:
        if (r4.size() <= 0) goto L14;
        this.f53209a.clear();
        goto L14
    L7:
        if (r3.size() <= 0) goto L9;
        r3.clear();
        goto L9
    }

    public Object removeStickyEvent(Class<?> r3) {
        Map<Class<?>, Object> r4 = this.f53211c;
        monitor-enter(r4);
        Object r5 = this.f53211c.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void unregister(Object r5, Class<?>... r6) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (r6.length == 0) goto L19;
        List<Class<?>> r3 = this.f53210b.get(r5);     // Catch: Throwable -> L10
        if (r3 == null) goto L15;
        int r4 = r6.length;     // Catch: Throwable -> L10
        int r7 = 0;
    L8:
        if (r7 >= r4) goto L13;
        Class<?> r8 = r6[r7];     // Catch: Throwable -> L10
        a(r5, r8);     // Catch: Throwable -> L10
        r3.remove(r8);     // Catch: Throwable -> L10
        r7 = r7 + 1;     // Catch: Throwable -> L10
        goto L8
    L13:
        if (r3.isEmpty() == false) goto L16;
        this.f53210b.remove(r5);     // Catch: Throwable -> L10
    L16:
        monitor-exit(this);
        return;
    L15:
        Log.w(TAG, "Subscriber to unregister was not registered before: " + r5.getClass());     // Catch: Throwable -> L10
        goto L16
    L19:
        throw new IllegalArgumentException("Provide at least one event class");     // Catch: Throwable -> L10
    }

    public void register(String r3, Object r4) {
        Map<String, Object> r5 = this.f53221m;
        if (r5 != null) goto L5;
    L7:
        this.f53221m.put(r3, r4);
        a(r4, this.f53214f, false);
        return;
    L5:
        if (r5.containsKey(r3) == false) goto L7;
        unregister(this.f53221m.get(r3));
        goto L7
    }

    public void registerSticky(Object r3, String r4) {
        a(r3, r4, true);
    }

    public void registerSticky(Object r7, Class<?> r8, Class<?>... r9) {
        a(r7, this.f53214f, true, r8, r9);
    }

    public synchronized void registerSticky(Object r8, String r9, Class<?> r10, Class<?>... r11) {
        monitor-enter(this);
        a(r8, r9, true, r10, r11);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean removeStickyEvent(Object r4) {
        Map<Class<?>, Object> r3 = this.f53211c;
        monitor-enter(r3);
        Class<?> r5 = r4.getClass();     // Catch: Throwable -> L9
        if (r4.equals(this.f53211c.get(r5)) == false) goto L12;
        this.f53211c.remove(r5);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return true;
    L12:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    L9:
        th = move-exception;
        throw th;
    }

    private synchronized void a(Object r6, String r7, boolean r8, Class<?> r9, Class<?>... r10) {
        monitor-enter(this);
        Class<?> r3 = r6.getClass();     // Catch: Throwable -> L9
        Iterator<SubscriberMethod> r11 = this.f53218j.a(r3, r7).iterator();     // Catch: Throwable -> L9
    L4:
        if (r11.hasNext() == false) goto L19;
        SubscriberMethod r4 = r11.next();     // Catch: Throwable -> L9
        if (r9 == r4.f53238c) goto L8;
        if (r10 == null) goto L4;
        int r5 = r10.length;     // Catch: Throwable -> L9
        int r12 = 0;
    L13:
        if (r12 >= r5) goto L4;
        if (r10[r12] == r4.f53238c) goto L16;
        r12 = r12 + 1;
        goto L13
    L16:
        a(r6, r4, r8);     // Catch: Throwable -> L9
        goto L4
    L8:
        a(r6, r4, r8);     // Catch: Throwable -> L9
        goto L4
    L19:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void register(Object r3, String r4) {
        a(r3, r4, false);
    }

    public void register(Object r7, Class<?> r8, Class<?>... r9) {
        a(r7, this.f53214f, false, r8, r9);
    }

    public synchronized void register(Object r8, String r9, Class<?> r10, Class<?>... r11) {
        monitor-enter(this);
        a(r8, r9, false, r10, r11);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void unregister(Object r4) {
        monitor-enter(this);
        List<Class<?>> r3 = this.f53210b.get(r4);     // Catch: Throwable -> L9
        if (r3 == null) goto L12;
        Iterator<Class<?>> r5 = r3.iterator();     // Catch: Throwable -> L9
    L7:
        if (r5.hasNext() == false) goto L11;
        a(r4, r5.next());     // Catch: Throwable -> L9
        goto L7
    L11:
        this.f53210b.remove(r4);     // Catch: Throwable -> L9
    L13:
        monitor-exit(this);
        return;
    L12:
        Log.w(TAG, "Subscriber to unregister was not registered before: " + r4.getClass());     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private void a(Object r7, SubscriberMethod r8, boolean r9) {
        boolean r3 = true;
        this.f53219k = true;
        Class<?> r4 = r8.f53238c;
        CopyOnWriteArrayList<Subscription> r5 = this.f53209a.get(r4);
        Subscription r6 = new Subscription(r7, r8);
        if (r5 != null) goto L5;
        r5 = new CopyOnWriteArrayList();
        this.f53209a.put(r4, r5);
    L13:
        r8.f53236a.setAccessible(true);
        r5.add(r6);
        List<Class<?>> r10 = this.f53210b.get(r7);
        if (r10 != null) goto L16;
        r10 = new ArrayList();
        this.f53210b.put(r7, r10);
    L16:
        r10.add(r4);
        if (r9 == false) goto L32;
        Map<Class<?>, Object> r11 = this.f53211c;
        monitor-enter(r11);
        Object r12 = this.f53211c.get(r4);     // Catch: Throwable -> L29
        monitor-exit(r11);     // Catch: Throwable -> L29
        if (r12 != null) goto L24;
        return;
    L24:
        if (Looper.getMainLooper() == Looper.myLooper()) goto L27;
        r3 = false;
    L27:
        a(r6, r12, r3);
        return;
    L29:
        th = move-exception;
        throw th;
    L32:
        return;
    L5:
        Iterator<Subscription> r13 = r5.iterator();
    L7:
        if (r13.hasNext() == false) goto L13;
        if (r13.next().equals(r6) == false) goto L7;
        throw new EventBusException("Subscriber " + r7.getClass() + " already registered to event " + r4);
    }

    public synchronized void unregister(String r4) {
        monitor-enter(this);
        Map<String, Object> r3 = this.f53221m;     // Catch: Throwable -> L13
        if (r3 != null) goto L6;
    L17:
        monitor-exit(this);
        return;
    L6:
        if (r3.containsKey(r4) == false) goto L17;
        Object r5 = this.f53221m.remove(r4);     // Catch: Throwable -> L13
        List<Class<?>> r6 = this.f53210b.get(r5);     // Catch: Throwable -> L13
        if (r6 == null) goto L16;
        Iterator<Class<?>> r7 = r6.iterator();     // Catch: Throwable -> L13
    L11:
        if (r7.hasNext() == false) goto L15;
        a(r5, r7.next());     // Catch: Throwable -> L13
        goto L11
    L15:
        this.f53210b.remove(r5);     // Catch: Throwable -> L13
        goto L17
    L16:
        Log.w(TAG, "Subscriber to unregister was not registered before: " + r5.getClass());     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    private void a(Object r4, Class<?> r5) {
        CopyOnWriteArrayList<Subscription> r6 = this.f53209a.get(r5);
        if (r6 == null) goto L10;
        int r3 = r6.size();
        int r7 = 0;
    L5:
        if (r7 >= r3) goto L14;
        if (r6.get(r7).f53242a != r4) goto L9;
        r6.remove(r7);
        r7 = r7 - 1;
        r3 = r3 - 1;
    L9:
        r7 = r7 + 1;
        goto L5
    L14:
        return;
    }

    private void a(Object r8, boolean r9) throws Error {
        if (r8 == null) goto L38;
        Class<?> r3 = r8.getClass();     // Catch: Exception -> L15
        List<Class<?>> r4 = a(r3);     // Catch: Exception -> L15
        int r5 = r4.size();     // Catch: Exception -> L15
        int r6 = 0;
        boolean r7 = false;
    L4:
        if (r6 >= r5) goto L22;
        Class<?> r10 = r4.get(r6);     // Catch: Exception -> L15
        monitor-enter(this);     // Catch: Exception -> L15
        CopyOnWriteArrayList<Subscription> r11 = this.f53209a.get(r10);     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        if (r11 == null) goto L18;
        Iterator<Subscription> r12 = r11.iterator();     // Catch: Exception -> L15
    L12:
        if (r12.hasNext() == false) goto L17;
        a(r12.next(), r8, r9);     // Catch: Exception -> L15
        goto L12
    L17:
        r7 = true;
    L18:
        r6 = r6 + 1;
        goto L4
    L19:
        th = move-exception;
        throw th;     // Catch: Exception -> L15
    L22:
        if (r7 == true) goto L39;
        Log.d(TAG, "No subscripers registered for event " + r3);     // Catch: Exception -> L15
        if (r3 != NoSubscriberEvent.class) goto L26;
        return;
    L26:
        if (r3 == SubscriberExceptionEvent.class) goto L41;
        post(new NoSubscriberEvent(this, r8));     // Catch: Exception -> L15
        return;
    L41:
        return;
    L39:
        return;
    L15:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private void a(Subscription r3, Object r4, boolean r5) {
        int r6 = AnonymousClass3.f53224a[r3.f53243b.f53237b.ordinal()];
        if (r6 != 1) goto L5;
        a(r3, r4);
        return;
    L5:
        if (r6 != 2) goto L7;
        if (r5 == false) goto L22;
        a(r3, r4);
        return;
    L22:
        this.f53215g.a(r3, r4);
        return;
    L7:
        if (r6 != 3) goto L9;
        if (r5 == false) goto L17;
        this.f53216h.enqueue(r3, r4);
        return;
    L17:
        a(r3, r4);
        return;
    L9:
        if (r6 != 4) goto L13;
        this.f53217i.enqueue(r3, r4);
        return;
    L13:
        throw new IllegalStateException("Unknown thread mode: " + r3.f53243b.f53237b);
    }

    private List<Class<?>> a(Class<?> r5) {
        Map<Class<?>, List<Class<?>>> r3 = f53208p;
        monitor-enter(r3);
        List<Class<?>> r4 = r3.get(r5);     // Catch: Throwable -> L9
        if (r4 != null) goto L12;
        r4 = new ArrayList();     // Catch: Throwable -> L9
        Class<?> r6 = r5;
    L7:
        if (r6 == null) goto L11;
        r4.add(r6);     // Catch: Throwable -> L9
        a(r4, r6.getInterfaces());     // Catch: Throwable -> L9
        r6 = r6.getSuperclass();     // Catch: Throwable -> L9
        goto L7
    L11:
        f53208p.put(r5, r4);     // Catch: Throwable -> L9
    L12:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r4;
    L9:
        th = move-exception;
        throw th;
    }

    static void a(List<Class<?>> r4, Class<?>[] r5) {
        int r3 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        Class<?> r7 = r5[r6];
        if (r4.contains(r7) == true) goto L7;
        r4.add(r7);
        a(r4, r7.getInterfaces());
    L7:
        r6 = r6 + 1;
        goto L3
    }

    void a(PendingPost r3) {
        Object r4 = r3.f53231a;
        Subscription r5 = r3.f53232b;
        PendingPost.a(r3);
        a(r5, r4);
    }

    void a(Subscription r5, Object r6) throws Error {
        r5.f53243b.f53236a.invoke(r5.f53242a, new Object[]{r6});     // Catch: IllegalAccessException -> L4 InvocationTargetException -> L6
        return;
    L4:
        e = move-exception;
        throw new IllegalStateException("Unexpected exception", e);
    L6:
        e = move-exception;
        Throwable r3 = e.getCause();
        if ((r6 instanceof SubscriberExceptionEvent) == false) goto L14;
        Log.e(TAG, "SubscriberExceptionEvent subscriber " + r5.f53242a.getClass() + " threw an exception", r3);
        SubscriberExceptionEvent r7 = (SubscriberExceptionEvent) r6;
        Log.e(TAG, "Initial event " + r7.causingEvent + " caused exception in " + r7.causingSubscriber, r7.throwable);
        return;
    L14:
        if (this.f53220l == false) goto L16;
        Log.e(TAG, "Could not dispatch event: " + r6.getClass() + " to subscribing class " + r5.f53242a.getClass(), r3);
    L16:
        post(new SubscriberExceptionEvent(this, r3, r6, r5.f53242a));
    }
}
