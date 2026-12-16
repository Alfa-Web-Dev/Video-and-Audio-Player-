package androidx.constraintlayout.motion.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"LogConditional"})
public class Debug {
    public Debug() {
    }

    public static void dumpLayoutParams(ViewGroup r11, String r12) {
        StackTraceElement r3 = new Throwable().getStackTrace()[1];
        String r4 = ".(" + r3.getFileName() + ":" + r3.getLineNumber() + ") " + r12 + "  ";
        int r5 = r11.getChildCount();
        System.out.println(r12 + " children " + r5);
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L17;
        View r7 = r11.getChildAt(r6);
        System.out.println(r4 + "     " + getName(r7));
        ViewGroup.LayoutParams r8 = r7.getLayoutParams();
        Field[] r9 = r8.getClass().getFields();
        int r10 = 0;
    L6:
        if (r10 >= r9.length) goto L16;
        Field r13 = r9[r10];
        Object r14 = r13.get(r8);     // Catch: IllegalAccessException -> L18
        if (r13.getName().contains("To") == false) goto L15;
        if (r14.toString().equals("-1") == true) goto L15;
        System.out.println(r4 + "       " + r13.getName() + " " + r14);     // Catch: IllegalAccessException -> L18
    L15:
        r10 = r10 + 1;
        goto L6
    L16:
        r6 = r6 + 1;
        goto L3
    }

    public static void dumpPoc(Object r11) {
        StackTraceElement r3 = new Throwable().getStackTrace()[1];
        String r4 = ".(" + r3.getFileName() + ":" + r3.getLineNumber() + ")";
        Class<?> r5 = r11.getClass();
        System.out.println(r4 + "------------- " + r5.getName() + " --------------------");
        Field[] r6 = r5.getFields();
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L31;
        Field r8 = r6[r7];
        Object r9 = r8.get(r11);     // Catch: IllegalAccessException -> L33
        if (r8.getName().startsWith("layout_constraint") == false) goto L30;
        if ((r9 instanceof Integer) == false) goto L15;
        if (r9.toString().equals("-1") == true) goto L30;
    L15:
        if ((r9 instanceof Integer) == false) goto L20;
        if (r9.toString().equals("0") == true) goto L30;
    L20:
        if ((r9 instanceof Float) == false) goto L25;
        if (r9.toString().equals("1.0") == true) goto L30;
    L25:
        if ((r9 instanceof Float) == true) goto L27;
    L29:
        System.out.println(r4 + "    " + r8.getName() + " " + r9);     // Catch: IllegalAccessException -> L33
        goto L30
    L27:
        if (r9.toString().equals("0.5") == false) goto L29;
    L30:
        r7 = r7 + 1;
        goto L4
    L31:
        System.out.println(r4 + "------------- " + r5.getSimpleName() + " --------------------");
    }

    public static String getActionType(MotionEvent r5) {
        int r6 = r5.getAction();
        Field[] r3 = MotionEvent.class.getFields();
        int r4 = 0;
    L4:
        if (r4 >= r3.length) goto L15;
        Field r7 = r3[r4];
        if (Modifier.isStatic(r7.getModifiers()) == false) goto L14;
        if (r7.getType().equals(Integer.TYPE) == false) goto L14;
        if (r7.getInt(null) != r6) goto L14;
        return r7.getName();
    L14:
        r4 = r4 + 1;
        goto L4
    L15:
        return "---";
    }

    public static String getCallFrom(int r3) {
        StackTraceElement r4 = new Throwable().getStackTrace()[r3 + 2];
        return ".(" + r4.getFileName() + ":" + r4.getLineNumber() + ")";
    }

    public static String getLoc() {
        StackTraceElement r3 = new Throwable().getStackTrace()[1];
        return ".(" + r3.getFileName() + ":" + r3.getLineNumber() + ") " + r3.getMethodName() + "()";
    }

    public static String getLocation() {
        StackTraceElement r3 = new Throwable().getStackTrace()[1];
        return ".(" + r3.getFileName() + ":" + r3.getLineNumber() + ")";
    }

    public static String getLocation2() {
        StackTraceElement r3 = new Throwable().getStackTrace()[2];
        return ".(" + r3.getFileName() + ":" + r3.getLineNumber() + ")";
    }

    public static String getName(View r3) {
        return r3.getContext().getResources().getResourceEntryName(r3.getId());
    L4:
        return "UNKNOWN";
    }

    public static String getState(MotionLayout r3, int r4) {
        return getState(r3, r4, -1);
    }

    public static void logStack(String r6, String r7, int r8) {
        StackTraceElement[] r3 = new Throwable().getStackTrace();
        int r4 = 1;
        int r9 = Math.min(r8, r3.length - 1);
        String r5 = " ";
    L3:
        if (r4 > r9) goto L5;
        StackTraceElement r10 = r3[r4];
        r5 = r5 + " ";
        Log.v(r6, r7 + r5 + (".(" + r3[r4].getFileName() + ":" + r3[r4].getLineNumber() + ") " + r3[r4].getMethodName()) + r5);
        r4 = r4 + 1;
        goto L3
    }

    public static void printStack(String r7, int r8) {
        StackTraceElement[] r3 = new Throwable().getStackTrace();
        int r4 = 1;
        int r9 = Math.min(r8, r3.length - 1);
        String r5 = " ";
    L3:
        if (r4 > r9) goto L5;
        StackTraceElement r6 = r3[r4];
        String r10 = ".(" + r3[r4].getFileName() + ":" + r3[r4].getLineNumber() + ") ";
        r5 = r5 + " ";
        System.out.println(r7 + r5 + r10 + r5);
        r4 = r4 + 1;
        goto L3
    }

    public static String getState(MotionLayout r3, int r4, int r5) {
        if (r4 != (-1)) goto L6;
        return "UNDEFINED";
    L6:
        String r6 = r3.getContext().getResources().getResourceEntryName(r4);
        if (r5 != (-1)) goto L9;
        return r6;
    L9:
        if (r6.length() <= r5) goto L12;
        r6 = r6.replaceAll("([^_])[aeiou]+", "$1");
    L12:
        if (r6.length() <= r5) goto L18;
        int r7 = r6.replaceAll("[^_]", "").length();
        if (r7 > 0) goto L16;
        return r6;
    L16:
        return r6.replaceAll(CharBuffer.allocate((r6.length() - r5) / r7).toString().replace(0, '.') + "_", "_");
    L18:
        return r6;
    }

    public static String getName(Context r3, int r4) {
        if (r4 != (-1)) goto L10;
        return "UNKNOWN";
    L10:
        return r3.getResources().getResourceEntryName(r4);
    L9:
        return "?" + r4;
    }

    public static String getName(Context r5, int[] r6) {
        String r3 = r6.length + "[";     // Catch: Exception -> L17
        int r4 = 0;
    L4:
        if (r4 >= r6.length) goto L15;
        StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L17
        r7.append(r3);     // Catch: Exception -> L17
        if (r4 != 0) goto L9;
        String r8 = "";
    L10:
        r7.append(r8);     // Catch: Exception -> L17
        String r9 = r7.toString();     // Catch: Exception -> L17
        String r10 = r5.getResources().getResourceEntryName(r6[r4]);     // Catch: Resources.NotFoundException -> L13 Exception -> L17
    L14:
        r3 = r9 + r10;     // Catch: Exception -> L17
        r4 = r4 + 1;     // Catch: Exception -> L17
    L13:
        r10 = "? " + r6[r4] + " ";     // Catch: Exception -> L17
        goto L14
    L9:
        r8 = " ";
        goto L10
    L15:
        return r3 + "]";
    L17:
        e = move-exception;
        Log.v("DEBUG", e.toString());
        return "UNKNOWN";
    }

    public static void dumpLayoutParams(ViewGroup.LayoutParams r7, String r8) {
        StackTraceElement r3 = new Throwable().getStackTrace()[1];
        String r4 = ".(" + r3.getFileName() + ":" + r3.getLineNumber() + ") " + r8 + "  ";
        System.out.println(" >>>>>>>>>>>>>>>>>>. dump " + r4 + "  " + r7.getClass().getName());
        Field[] r9 = r7.getClass().getFields();
        int r5 = 0;
    L4:
        if (r5 >= r9.length) goto L14;
        Field r6 = r9[r5];
        Object r10 = r6.get(r7);     // Catch: IllegalAccessException -> L16
        String r11 = r6.getName();     // Catch: IllegalAccessException -> L16
        if (r11.contains("To") == false) goto L13;
        if (r10.toString().equals("-1") == true) goto L13;
        System.out.println(r4 + "       " + r11 + " " + r10);     // Catch: IllegalAccessException -> L16
    L13:
        r5 = r5 + 1;
        goto L4
    L14:
        System.out.println(" <<<<<<<<<<<<<<<<< dump " + r4);
    }
}
