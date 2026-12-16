package com.google.firebase.database.core.utilities;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class Validation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f43517a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f43518b = null;

    static {
        f43517a = Pattern.compile("[\\[\\]\\.#$]");
        f43518b = Pattern.compile("[\\[\\]\\.#\\$\\/\\u0000-\\u001F\\u007F]");
    }

    private static boolean a(String r3) {
        return !f43517a.matcher(r3).find();
    }

    private static boolean b(String r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.length() > 0) goto L6;
        return false;
    L6:
        if (r3.equals(".value") == false) goto L8;
        return true;
    L8:
        if (r3.equals(".priority") == false) goto L10;
        return true;
    L10:
        if (r3.startsWith(".") == false) goto L12;
        return false;
    L12:
        if (f43518b.matcher(r3).find() == true) goto L21;
        return true;
    L21:
        return false;
    }

    private static boolean c(Path r3) {
        ChildKey r4 = r3.s();
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.d().startsWith(".") == false) goto L11;
        return false;
    L11:
        return true;
    }

    private static void d(double r3) {
        if (Double.isInfinite(r3) == true) goto L8;
        if (Double.isNaN(r3) == true) goto L8;
        return;
    L8:
        throw new DatabaseException("Invalid value: Value cannot be NaN, Inf or -Inf.");
    }

    public static void e(String r3) {
        if (a(r3) == false) goto L6;
        return;
    L6:
        throw new DatabaseException("Invalid Firebase Database path: " + r3 + ". Firebase Database paths must not contain '.', '#', '$', '[', or ']'");
    }

    public static void f(String r3) {
        if (r3.startsWith(".info") == false) goto L7;
        e(r3.substring(5));
        return;
    L7:
        if (r3.startsWith("/.info") == false) goto L10;
        e(r3.substring(6));
        return;
    L10:
        e(r3);
    }

    public static void g(String r3) {
        if (b(r3) == false) goto L6;
        return;
    L6:
        throw new DatabaseException("Invalid key: " + r3 + ". Keys must not contain '/', '.', '#', '$', '[', or ']'");
    }

    public static void h(Object r3) {
        if ((r3 instanceof Map) == false) goto L12;
        Map r4 = (Map) r3;
        if (r4.containsKey(".sv") == true) goto L27;
        Iterator r5 = r4.entrySet().iterator();
    L9:
        if (r5.hasNext() == false) goto L28;
        Map.Entry r6 = (Map.Entry) r5.next();
        g((String) r6.getKey());
        h(r6.getValue());
        goto L9
    L28:
        return;
    L27:
        return;
    L12:
        if ((r3 instanceof List) == false) goto L18;
        Iterator r7 = ((List) r3).iterator();
    L15:
        if (r7.hasNext() == false) goto L29;
        h(r7.next());
        goto L15
    L29:
        return;
    L18:
        if ((r3 instanceof Double) == false) goto L20;
    L23:
        d(((Double) r3).doubleValue());
        return;
    L20:
        if ((r3 instanceof Float) == true) goto L23;
    }

    public static void i(Path r3) {
        if (c(r3) == false) goto L6;
        return;
    L6:
        throw new DatabaseException("Invalid write location: " + r3.toString());
    }
}
