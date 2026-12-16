package com.google.gson.internal;

import com.google.gson.InstanceCreator;
import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ConstructorConstructor {
    private final Map<Type, InstanceCreator<?>> instanceCreators;
    private final List<ReflectionAccessFilter> reflectionFilters;
    private final boolean useJdkUnsafe;

    public ConstructorConstructor(Map<Type, InstanceCreator<?>> r3, boolean r4, List<ReflectionAccessFilter> r5) {
        this.instanceCreators = r3;
        this.useJdkUnsafe = r4;
        this.reflectionFilters = r5;
    }

    public static /* synthetic */ Map a() {
        return new ConcurrentHashMap();
    }

    public static /* synthetic */ Collection b() {
        return new ArrayList();
    }

    public static /* synthetic */ Map c() {
        return new LinkedHashMap();
    }

    static String checkInstantiable(Class<?> r3) {
        int r4 = r3.getModifiers();
        if (Modifier.isInterface(r4) == false) goto L7;
        return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + r3.getName();
    L7:
        if (Modifier.isAbstract(r4) == true) goto L9;
        return null;
    L9:
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + r3.getName() + "\nSee " + TroubleshootingGuide.createUrl("r8-abstract-class");
    }

    public static /* synthetic */ Object d(String r3) {
        throw new JsonIOException(r3);
    }

    public static /* synthetic */ Object e(Class r4) {
        return UnsafeAllocator.INSTANCE.newInstance(r4);
    L4:
        e = move-exception;
        throw new RuntimeException("Unable to create instance of " + r4 + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
    }

    public static /* synthetic */ Object f(Type r3) {
        if ((r3 instanceof ParameterizedType) == false) goto L11;
        Type r4 = ((ParameterizedType) r3).getActualTypeArguments()[0];
        if ((r4 instanceof Class) == false) goto L9;
        return new EnumMap((Class) r4);
    L9:
        throw new JsonIOException("Invalid EnumMap type: " + r3.toString());
    L11:
        throw new JsonIOException("Invalid EnumMap type: " + r3.toString());
    }

    public static /* synthetic */ Object g(InstanceCreator r3, Type r4) {
        return r3.createInstance(r4);
    }

    public static /* synthetic */ Map h() {
        return new ConcurrentSkipListMap();
    }

    private static boolean hasStringKeyType(Type r3) {
        if ((r3 instanceof ParameterizedType) == true) goto L5;
        return true;
    L5:
        Type[] r4 = ((ParameterizedType) r3).getActualTypeArguments();
        if (r4.length != 0) goto L9;
        return false;
    L9:
        if (GsonTypes.getRawType(r4[0]) != String.class) goto L11;
        return true;
    L11:
        return false;
    }

    public static /* synthetic */ Object i(InstanceCreator r3, Type r4) {
        return r3.createInstance(r4);
    }

    public static /* synthetic */ Map j() {
        return new TreeMap();
    }

    public static /* synthetic */ Object k(String r3) {
        throw new JsonIOException(r3);
    }

    public static /* synthetic */ Collection l() {
        return new LinkedHashSet();
    }

    public static /* synthetic */ Object m(Type r3) {
        if ((r3 instanceof ParameterizedType) == false) goto L11;
        Type r4 = ((ParameterizedType) r3).getActualTypeArguments()[0];
        if ((r4 instanceof Class) == false) goto L9;
        return EnumSet.noneOf((Class) r4);
    L9:
        throw new JsonIOException("Invalid EnumSet type: " + r3.toString());
    L11:
        throw new JsonIOException("Invalid EnumSet type: " + r3.toString());
    }

    public static /* synthetic */ Object n(String r3) {
        throw new JsonIOException(r3);
    }

    private static ObjectConstructor<? extends Collection<? extends Object>> newCollectionConstructor(Class<?> r3) {
        if (r3.isAssignableFrom(ArrayList.class) == false) goto L7;
        return new q();
    L7:
        if (r3.isAssignableFrom(LinkedHashSet.class) == false) goto L11;
        return new r();
    L11:
        if (r3.isAssignableFrom(TreeSet.class) == false) goto L15;
        return new s();
    L15:
        if (r3.isAssignableFrom(ArrayDeque.class) == true) goto L17;
        return null;
    L17:
        return new t();
    }

    private static <T> ObjectConstructor<T> newDefaultConstructor(Class<? super T> r3, ReflectionAccessFilter.FilterResult r4) {
        if (Modifier.isAbstract(r3.getModifiers()) == false) goto L25;
        return null;
    L25:
        final Constructor<? super T> r5 = r3.getDeclaredConstructor(null);     // Catch: NoSuchMethodException -> L24
        ReflectionAccessFilter.FilterResult r6 = ReflectionAccessFilter.FilterResult.ALLOW;
        if (r4 != r6) goto L9;
    L17:
        if (r4 != r6) goto L23;
        final String r7 = ReflectionHelper.tryMakeAccessible(r5);
        if (r7 == null) goto L23;
        return new k(r7);
    L23:
        return new m(r5);
    L9:
        if (ReflectionAccessFilterHelper.canAccess(r5, null) == true) goto L11;
    L15:
        final String r8 = "Unable to invoke no-args constructor of " + r3 + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.";
        return new j(r8);
    L11:
        if (r4 != ReflectionAccessFilter.FilterResult.BLOCK_ALL) goto L17;
        if (Modifier.isPublic(r5.getModifiers()) == false) goto L15;
    L24:
        return null;
    }

    private static <T> ObjectConstructor<T> newDefaultImplementationConstructor(Type r3, Class<? super T> r4) {
        if (Collection.class.isAssignableFrom(r4) == false) goto L7;
        return (ObjectConstructor<T>) newCollectionConstructor(r4);
    L7:
        if (Map.class.isAssignableFrom(r4) == true) goto L9;
        return null;
    L9:
        return (ObjectConstructor<T>) newMapConstructor(r3, r4);
    }

    private static ObjectConstructor<? extends Map<? extends Object, Object>> newMapConstructor(Type r3, Class<?> r4) {
        if (r4.isAssignableFrom(LinkedTreeMap.class) == false) goto L9;
        if (hasStringKeyType(r3) == false) goto L9;
        return new e();
    L9:
        if (r4.isAssignableFrom(LinkedHashMap.class) == false) goto L13;
        return new f();
    L13:
        if (r4.isAssignableFrom(TreeMap.class) == false) goto L17;
        return new g();
    L17:
        if (r4.isAssignableFrom(ConcurrentHashMap.class) == false) goto L21;
        return new h();
    L21:
        if (r4.isAssignableFrom(ConcurrentSkipListMap.class) == true) goto L23;
        return null;
    L23:
        return new i();
    }

    private static <T> ObjectConstructor<T> newSpecialCollectionConstructor(final Type r3, Class<? super T> r4) {
        if (EnumSet.class.isAssignableFrom(r4) == false) goto L7;
        return new c(r3);
    L7:
        if (r4 == EnumMap.class) goto L9;
        return null;
    L9:
        return new d(r3);
    }

    private <T> ObjectConstructor<T> newUnsafeAllocator(final Class<? super T> r3) {
        if (this.useJdkUnsafe == true) goto L5;
        final String r4 = "Unable to create instance of " + r3 + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (r3.getDeclaredConstructors().length != 0) goto L10;
        r4 = r4 + " Or adjust your R8 configuration to keep the no-args constructor of the class.";
    L10:
        return new b(r4);
    L5:
        return new u(r3);
    }

    public static /* synthetic */ Object o(String r3) {
        throw new JsonIOException(r3);
    }

    public static /* synthetic */ Map p() {
        return new LinkedTreeMap();
    }

    public static /* synthetic */ Object q(String r3) {
        throw new JsonIOException(r3);
    }

    public static /* synthetic */ Collection r() {
        return new TreeSet();
    }

    public static /* synthetic */ Object s(Constructor r5) {
        return r5.newInstance(null);
    L5:
        e = move-exception;
        throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
    L11:
        e = move-exception;
        throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(r5) + "' with no args", e);
    L8:
        e = move-exception;
        throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(r5) + "' with no args", e.getCause());
    }

    public static /* synthetic */ Collection t() {
        return new ArrayDeque();
    }

    public static /* synthetic */ Object u(String r3) {
        throw new JsonIOException(r3);
    }

    public <T> ObjectConstructor<T> get(TypeToken<T> r3) {
        return get(r3, true);
    }

    public String toString() {
        return this.instanceCreators.toString();
    }

    public <T> ObjectConstructor<T> get(TypeToken<T> r4, boolean r5) {
        final Type r3 = r4.getType();
        Class<? super T> r6 = r4.getRawType();
        final InstanceCreator<?> r7 = this.instanceCreators.get(r3);
        if (r7 != null) goto L5;
        final InstanceCreator<?> r8 = this.instanceCreators.get(r6);
        if (r8 != null) goto L9;
        ObjectConstructor<T> r9 = newSpecialCollectionConstructor(r3, r6);
        if (r9 == null) goto L13;
        return r9;
    L13:
        ReflectionAccessFilter.FilterResult r10 = ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters, r6);
        ObjectConstructor<T> r11 = newDefaultConstructor(r6, r10);
        if (r11 == null) goto L16;
        return r11;
    L16:
        ObjectConstructor<T> r12 = newDefaultImplementationConstructor(r3, r6);
        if (r12 == null) goto L19;
        return r12;
    L19:
        final String r13 = checkInstantiable(r6);
        if (r13 == null) goto L24;
        return new n(r13);
    L24:
        if (r5 == true) goto L28;
        final String r14 = "Unable to create instance of " + r6 + "; Register an InstanceCreator or a TypeAdapter for this type.";
        return new o(r14);
    L28:
        if (r10 == ReflectionAccessFilter.FilterResult.ALLOW) goto L32;
        final String r15 = "Unable to create instance of " + r6 + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.";
        return new p(r15);
    L32:
        return newUnsafeAllocator(r6);
    L9:
        return new l(r8, r3);
    L5:
        return new a(r7, r3);
    }
}
