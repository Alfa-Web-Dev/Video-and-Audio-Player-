package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class ClassesInfoCache {
    private static final int CALL_TYPE_NO_ARG = 0;
    private static final int CALL_TYPE_PROVIDER = 1;
    private static final int CALL_TYPE_PROVIDER_WITH_EVENT = 2;
    static ClassesInfoCache sInstance;
    private final Map<Class<?>, CallbackInfo> mCallbackMap;
    private final Map<Class<?>, Boolean> mHasLifecycleMethods;

    @Deprecated
    static class CallbackInfo {
        final Map<Lifecycle.Event, List<MethodReference>> mEventToHandlers;
        final Map<MethodReference, Lifecycle.Event> mHandlerToEvent;

        CallbackInfo(Map<MethodReference, Lifecycle.Event> r5) {
            this.mHandlerToEvent = r5;
            this.mEventToHandlers = new HashMap();
            Iterator<Map.Entry<MethodReference, Lifecycle.Event>> r6 = r5.entrySet().iterator();
        L4:
            if (r6.hasNext() == false) goto L9;
            Map.Entry<MethodReference, Lifecycle.Event> r3 = r6.next();
            Lifecycle.Event r4 = r3.getValue();
            List<MethodReference> r7 = this.mEventToHandlers.get(r4);
            if (r7 != null) goto L8;
            r7 = new ArrayList();
            this.mEventToHandlers.put(r4, r7);
        L8:
            r7.add(r3.getKey());
            goto L4
        }

        private static void invokeMethodsForEvent(List<MethodReference> r3, LifecycleOwner r4, Lifecycle.Event r5, Object r6) {
            if (r3 == null) goto L6;
            int r7 = r3.size() - 1;
        L4:
            if (r7 < 0) goto L8;
            r3.get(r7).invokeCallback(r4, r5, r6);
            r7 = r7 - 1;
            goto L4
        L8:
            return;
        }

        void invokeCallbacks(LifecycleOwner r3, Lifecycle.Event r4, Object r5) {
            invokeMethodsForEvent(this.mEventToHandlers.get(r4), r3, r4, r5);
            invokeMethodsForEvent(this.mEventToHandlers.get(Lifecycle.Event.ON_ANY), r3, r4, r5);
        }
    }

    @Deprecated
    static final class MethodReference {
        final int mCallType;
        final Method mMethod;

        MethodReference(int r3, Method r4) {
            this.mCallType = r3;
            this.mMethod = r4;
            r4.setAccessible(true);
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof MethodReference) == true) goto L8;
            return false;
        L8:
            MethodReference r6 = (MethodReference) r5;
            if (this.mCallType == r6.mCallType) goto L11;
        L13:
            return false;
        L11:
            if (this.mMethod.getName().equals(r6.mMethod.getName()) == false) goto L13;
            return true;
        }

        public int hashCode() {
            return (this.mCallType * 31) + this.mMethod.getName().hashCode();
        }

        void invokeCallback(LifecycleOwner r3, Lifecycle.Event r4, Object r5) {
            int r6 = this.mCallType;     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
            if (r6 != 0) goto L5;
            this.mMethod.invoke(r5, null);     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
            return;
        L5:
            if (r6 != 1) goto L7;
            this.mMethod.invoke(r5, new Object[]{r3});     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
            return;
        L7:
            if (r6 == 2) goto L9;
            return;
        L9:
            this.mMethod.invoke(r5, new Object[]{r3, r4});     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
            return;
        L11:
            e = move-exception;
            throw new RuntimeException(e);
        L13:
            e = move-exception;
            throw new RuntimeException("Failed to call observer method", e.getCause());
        }
    }

    static {
        sInstance = new ClassesInfoCache();
    }

    ClassesInfoCache() {
        this.mCallbackMap = new HashMap();
        this.mHasLifecycleMethods = new HashMap();
    }

    private CallbackInfo createInfo(Class<?> r12, Method[] r13) {
        Class<? super Object> r3 = r12.getSuperclass();
        HashMap r4 = new HashMap();
        if (r3 == null) goto L7;
        CallbackInfo r5 = getInfo(r3);
        if (r5 == null) goto L7;
        r4.putAll(r5.mHandlerToEvent);
    L7:
        Class<?>[] r6 = r12.getInterfaces();
        int r7 = r6.length;
        int r8 = 0;
    L8:
        if (r8 >= r7) goto L14;
        Iterator<Map.Entry<MethodReference, Lifecycle.Event>> r9 = getInfo(r6[r8]).mHandlerToEvent.entrySet().iterator();
    L11:
        if (r9.hasNext() == false) goto L13;
        Map.Entry<MethodReference, Lifecycle.Event> r10 = r9.next();
        verifyAndPutHandler(r4, r10.getKey(), r10.getValue(), r12);
        goto L11
    L13:
        r8 = r8 + 1;
        goto L8
    L14:
        if (r13 != null) goto L17;
        r13 = getDeclaredMethods(r12);
    L17:
        int r11 = r13.length;
        int r14 = 0;
        boolean r15 = false;
    L18:
        if (r14 >= r11) goto L47;
        Method r16 = r13[r14];
        OnLifecycleEvent r17 = (OnLifecycleEvent) r16.getAnnotation(OnLifecycleEvent.class);
        if (r17 == null) goto L44;
        Class<?>[] r18 = r16.getParameterTypes();
        if (r18.length > 0) goto L25;
        int r19 = 0;
    L30:
        Lifecycle.Event r20 = r17.value();
        if (r18.length <= 1) goto L42;
        if (Lifecycle.Event.class.isAssignableFrom(r18[1]) == false) goto L40;
        if (r20 != Lifecycle.Event.ON_ANY) goto L38;
        r19 = 2;
        goto L42
    L38:
        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
    L40:
        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
    L42:
        if (r18.length > 2) goto L46;
        verifyAndPutHandler(r4, new MethodReference(r19, r16), r20, r12);
        r15 = true;
        goto L44
    L46:
        throw new IllegalArgumentException("cannot have more than 2 params");
    L25:
        if (LifecycleOwner.class.isAssignableFrom(r18[0]) == false) goto L28;
        r19 = 1;
        goto L30
    L28:
        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
    L44:
        r14 = r14 + 1;
        goto L18
    L47:
        CallbackInfo r110 = new CallbackInfo(r4);
        this.mCallbackMap.put(r12, r110);
        this.mHasLifecycleMethods.put(r12, Boolean.valueOf(r15));
        return r110;
    }

    private Method[] getDeclaredMethods(Class<?> r3) {
        return r3.getDeclaredMethods();
    L4:
        e = move-exception;
        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
    }

    private void verifyAndPutHandler(Map<MethodReference, Lifecycle.Event> r4, MethodReference r5, Lifecycle.Event r6, Class<?> r7) {
        Lifecycle.Event r3 = r4.get(r5);
        if (r3 == null) goto L8;
        if (r6 == r3) goto L8;
        throw new IllegalArgumentException("Method " + r5.mMethod.getName() + " in " + r7.getName() + " already declared with different @OnLifecycleEvent value: previous value " + r3 + ", new value " + r6);
    L8:
        if (r3 != null) goto L11;
        r4.put(r5, r6);
        return;
    }

    CallbackInfo getInfo(Class<?> r3) {
        CallbackInfo r4 = this.mCallbackMap.get(r3);
        if (r4 == null) goto L6;
        return r4;
    L6:
        return createInfo(r3, null);
    }

    boolean hasLifecycleMethods(Class<?> r7) {
        Boolean r3 = this.mHasLifecycleMethods.get(r7);
        if (r3 != null) goto L5;
        Method[] r4 = getDeclaredMethods(r7);
        int r5 = r4.length;
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L13;
        if (((OnLifecycleEvent) r4[r6].getAnnotation(OnLifecycleEvent.class)) != null) goto L10;
        r6 = r6 + 1;
        goto L7
    L10:
        createInfo(r7, r4);
        return true;
    L13:
        this.mHasLifecycleMethods.put(r7, Boolean.FALSE);
        return false;
    L5:
        return r3.booleanValue();
    }
}
