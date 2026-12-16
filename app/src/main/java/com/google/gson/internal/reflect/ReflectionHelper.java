package com.google.gson.internal.reflect;

import com.google.gson.JsonIOException;
import com.google.gson.internal.TroubleshootingGuide;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes4.dex */
public class ReflectionHelper {
    private static final RecordHelper RECORD_HELPER = null;

    /* JADX INFO: renamed from: com.google.gson.internal.reflect.ReflectionHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static abstract class RecordHelper {
        private RecordHelper() {
        }

        abstract Method getAccessor(Class<?> r3, Field r4);

        abstract <T> Constructor<T> getCanonicalRecordConstructor(Class<T> r3);

        abstract String[] getRecordComponentNames(Class<?> r3);

        abstract boolean isRecord(Class<?> r3);

        /* synthetic */ RecordHelper(AnonymousClass1 r3) {
            this();
        }
    }

    private static class RecordNotSupportedHelper extends RecordHelper {
        private RecordNotSupportedHelper() {
            super(null);
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public Method getAccessor(Class<?> r3, Field r4) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        <T> Constructor<T> getCanonicalRecordConstructor(Class<T> r3) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        String[] getRecordComponentNames(Class<?> r3) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        boolean isRecord(Class<?> r3) {
            return false;
        }

        /* synthetic */ RecordNotSupportedHelper(AnonymousClass1 r3) {
            this();
        }
    }

    private static class RecordSupportedHelper extends RecordHelper {
        private final Method getName;
        private final Method getRecordComponents;
        private final Method getType;
        private final Method isRecord;

        /* synthetic */ RecordSupportedHelper(AnonymousClass1 r3) throws NoSuchMethodException, ClassNotFoundException {
            this();
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public Method getAccessor(Class<?> r3, Field r4) {
            return r3.getMethod(r4.getName(), null);
        L4:
            e = move-exception;
            throw ReflectionHelper.access$300(e);
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public <T> Constructor<T> getCanonicalRecordConstructor(Class<T> r7) {
            Object[] r3 = (Object[]) this.getRecordComponents.invoke(r7, null);     // Catch: ReflectiveOperationException -> L6
            Class<?>[] r4 = new Class[r3.length];     // Catch: ReflectiveOperationException -> L6
            int r5 = 0;
        L4:
            if (r5 >= r3.length) goto L8;
            r4[r5] = (Class) this.getType.invoke(r3[r5], null);     // Catch: ReflectiveOperationException -> L6
            r5 = r5 + 1;     // Catch: ReflectiveOperationException -> L6
            goto L4
        L8:
            return r7.getDeclaredConstructor(r4);
        L6:
            e = move-exception;
            throw ReflectionHelper.access$300(e);
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        String[] getRecordComponentNames(Class<?> r6) {
            Object[] r7 = (Object[]) this.getRecordComponents.invoke(r6, null);     // Catch: ReflectiveOperationException -> L7
            String[] r3 = new String[r7.length];     // Catch: ReflectiveOperationException -> L7
            int r4 = 0;
        L4:
            if (r4 >= r7.length) goto L9;
            r3[r4] = (String) this.getName.invoke(r7[r4], null);     // Catch: ReflectiveOperationException -> L7
            r4 = r4 + 1;
            goto L4
        L9:
            return r3;
        L7:
            e = move-exception;
            throw ReflectionHelper.access$300(e);
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        boolean isRecord(Class<?> r3) {
            return ((Boolean) this.isRecord.invoke(r3, null)).booleanValue();
        L4:
            e = move-exception;
            throw ReflectionHelper.access$300(e);
        }

        private RecordSupportedHelper() throws NoSuchMethodException, ClassNotFoundException {
            super(null);
            this.isRecord = Class.class.getMethod("isRecord", null);
            this.getRecordComponents = Class.class.getMethod("getRecordComponents", null);
            Class<?> r3 = Class.forName("java.lang.reflect.RecordComponent");
            this.getName = r3.getMethod("getName", null);
            this.getType = r3.getMethod("getType", null);
        }
    }

    static {
        AnonymousClass1 r3 = null;
        RecordHelper r4 = new RecordSupportedHelper(r3);     // Catch: ReflectiveOperationException -> L5
    L6:
        RECORD_HELPER = r4;
        return;
    L5:
        r4 = new RecordNotSupportedHelper(r3);
        goto L6
    }

    private ReflectionHelper() {
    }

    static /* synthetic */ RuntimeException access$300(ReflectiveOperationException r3) {
        return createExceptionForRecordReflectionException(r3);
    }

    private static void appendExecutableParameters(AccessibleObject r3, StringBuilder r4) {
        r4.append('(');
        if ((r3 instanceof Method) == false) goto L5;
        Class<?>[] r5 = ((Method) r3).getParameterTypes();
    L6:
        int r6 = 0;
    L8:
        if (r6 >= r5.length) goto L12;
        if (r6 <= 0) goto L11;
        r4.append(", ");
    L11:
        r4.append(r5[r6].getSimpleName());
        r6 = r6 + 1;
        goto L8
    L12:
        r4.append(')');
        return;
    L5:
        r5 = ((Constructor) r3).getParameterTypes();
        goto L6
    }

    public static String constructorToString(Constructor<?> r3) {
        StringBuilder r4 = new StringBuilder(r3.getDeclaringClass().getName());
        appendExecutableParameters(r3, r4);
        return r4.toString();
    }

    private static RuntimeException createExceptionForRecordReflectionException(ReflectiveOperationException r3) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.2). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", r3);
    }

    public static RuntimeException createExceptionForUnexpectedIllegalAccess(IllegalAccessException r3) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.2). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", r3);
    }

    public static String fieldToString(Field r3) {
        return r3.getDeclaringClass().getName() + "#" + r3.getName();
    }

    public static String getAccessibleObjectDescription(AccessibleObject r4, boolean r5) {
        if ((r4 instanceof Field) == false) goto L6;
        String r6 = "field '" + fieldToString((Field) r4) + "'";
    L12:
        if (r5 == true) goto L14;
        return r6;
    L14:
        if (Character.isLowerCase(r6.charAt(0)) == true) goto L16;
        return r6;
    L16:
        return Character.toUpperCase(r6.charAt(0)) + r6.substring(1);
    L6:
        if ((r4 instanceof Method) == false) goto L9;
        Method r7 = (Method) r4;
        StringBuilder r3 = new StringBuilder(r7.getName());
        appendExecutableParameters(r7, r3);
        r6 = "method '" + r7.getDeclaringClass().getName() + "#" + r3.toString() + "'";
        goto L12
    L9:
        if ((r4 instanceof Constructor) == false) goto L11;
        r6 = "constructor '" + constructorToString((Constructor) r4) + "'";
        goto L12
    L11:
        r6 = "<unknown AccessibleObject> " + r4.toString();
        goto L12
    }

    public static Method getAccessor(Class<?> r3, Field r4) {
        return RECORD_HELPER.getAccessor(r3, r4);
    }

    public static <T> Constructor<T> getCanonicalRecordConstructor(Class<T> r3) {
        return RECORD_HELPER.getCanonicalRecordConstructor(r3);
    }

    private static String getInaccessibleTroubleshootingSuffix(Exception r3) {
        if (r3.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException") == false) goto L12;
        String r4 = r3.getMessage();
        if (r4 != null) goto L7;
    L9:
        String r5 = "reflection-inaccessible";
    L11:
        return "\nSee " + TroubleshootingGuide.createUrl(r5);
    L7:
        if (r4.contains("to module com.google.gson") == false) goto L9;
        r5 = "reflection-inaccessible-to-module-gson";
        goto L11
    L12:
        return "";
    }

    public static String[] getRecordComponentNames(Class<?> r3) {
        return RECORD_HELPER.getRecordComponentNames(r3);
    }

    public static boolean isAnonymousOrNonStaticLocal(Class<?> r3) {
        if (isStatic(r3) == false) goto L5;
        return false;
    L5:
        if (r3.isAnonymousClass() == false) goto L7;
        return true;
    L7:
        if (r3.isLocalClass() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public static boolean isRecord(Class<?> r3) {
        return RECORD_HELPER.isRecord(r3);
    }

    public static boolean isStatic(Class<?> r3) {
        return Modifier.isStatic(r3.getModifiers());
    }

    public static void makeAccessible(AccessibleObject r4) throws JsonIOException {
        r4.setAccessible(true);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new JsonIOException("Failed making " + getAccessibleObjectDescription(r4, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type." + getInaccessibleTroubleshootingSuffix(e), e);
    }

    public static String tryMakeAccessible(Constructor<?> r3) {
        r3.setAccessible(true);     // Catch: Exception -> L6
        return null;
    L6:
        e = move-exception;
        return "Failed making constructor '" + constructorToString(r3) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage() + getInaccessibleTroubleshootingSuffix(e);
    }
}
