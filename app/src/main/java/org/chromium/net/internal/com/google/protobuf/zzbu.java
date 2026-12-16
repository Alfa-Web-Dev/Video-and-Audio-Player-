package org.chromium.net.internal.com.google.protobuf;

import cz.msebera.android.httpclient.message.TokenParser;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes7.dex */
final class zzbu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f98429a = null;

    static {
        char[] r3 = new char[80];
        f98429a = r3;
        Arrays.fill(r3, TokenParser.SP);
    }

    static String a(zzbs r3, String r4) {
        StringBuilder r5 = new StringBuilder();
        r5.append("# ");
        r5.append(r4);
        d(r3, r5, 0);
        return r5.toString();
    }

    static void b(StringBuilder r7, int r8, String r9, Object r10) {
        if ((r10 instanceof List) == false) goto L9;
        Iterator r11 = ((List) r10).iterator();
    L6:
        if (r11.hasNext() == false) goto L14;
        b(r7, r8, r9, r11.next());
        goto L6
    L14:
        return;
    L9:
        if ((r10 instanceof Map) == false) goto L15;
        Iterator r12 = ((Map) r10).entrySet().iterator();
    L12:
        if (r12.hasNext() == false) goto L81;
        b(r7, r8, r9, (Map.Entry) r12.next());
        goto L12
    L81:
        return;
    L15:
        r7.append('\n');
        c(r8, r7);
        int r3 = 0;
        if (r9.isEmpty() == true) goto L25;
        StringBuilder r4 = new StringBuilder();
        r4.append(Character.toLowerCase(r9.charAt(0)));
        int r5 = 1;
    L19:
        if (r5 >= r9.length()) goto L24;
        char r6 = r9.charAt(r5);
        if (Character.isUpperCase(r6) == false) goto L23;
        r4.append('_');
    L23:
        r4.append(Character.toLowerCase(r6));
        r5 = r5 + 1;
        goto L19
    L24:
        r9 = r4.toString();
    L25:
        r7.append(r9);
        if ((r10 instanceof String) == false) goto L56;
        r7.append(": \"");
        String r13 = (String) r10;
        boolean r14 = false;
        boolean r15 = false;
        boolean r16 = false;
    L29:
        if (r3 >= r13.length()) goto L46;
        char r17 = r13.charAt(r3);
        if (r17 < ' ') goto L45;
        if (r17 > '~') goto L45;
        if (r17 != '\"') goto L37;
        r16 = true;
    L44:
        r3 = r3 + 1;
        goto L29
    L37:
        if (r17 != '\'') goto L39;
        r15 = true;
        goto L44
    L39:
        if (r17 != '\\') goto L44;
        r14 = true;
    L45:
        String r18 = zzcl.a(r13.getBytes(StandardCharsets.UTF_8));
    L53:
        r7.append(r18);
        r7.append(TokenParser.DQUOTE);
        return;
    L46:
        if (r14 == false) goto L48;
        r13 = r13.replace("\\", "\\\\");
    L48:
        if (r15 == false) goto L50;
        r18 = r13.replace("'", "\\'");
    L51:
        if (r16 == false) goto L53;
        r18 = r18.replace("\"", "\\\"");
        goto L53
    L50:
        r18 = r13;
        goto L51
    L56:
        if ((r10 instanceof zzp) == false) goto L60;
        r7.append(": \"");
        r7.append(zzcl.a(((zzp) r10).x()));
        r7.append(TokenParser.DQUOTE);
        return;
    L60:
        if ((r10 instanceof GeneratedMessageLite) == false) goto L64;
        r7.append(" {");
        d((GeneratedMessageLite) r10, r7, r8 + 2);
        r7.append('\n');
        c(r8, r7);
        r7.append('}');
        return;
    L64:
        if ((r10 instanceof Map.Entry) == false) goto L67;
        int r19 = r8 + 2;
        r7.append(" {");
        Map.Entry r110 = (Map.Entry) r10;
        b(r7, r19, "key", r110.getKey());
        b(r7, r19, "value", r110.getValue());
        r7.append('\n');
        c(r8, r7);
        r7.append('}');
        return;
    L67:
        r7.append(": ");
        r7.append(r10);
    }

    private static void c(int r3, StringBuilder r4) {
    L2:
        if (r3 <= 0) goto L8;
        int r5 = 80;
        if (r3 > 80) goto L7;
        r5 = r3;
    L7:
        r4.append(f98429a, 0, r5);
        r3 = r3 - r5;
        goto L2
    }

    private static void d(zzbs r18, StringBuilder r19, int r20) {
        HashSet r3 = new HashSet();
        HashMap r4 = new HashMap();
        TreeMap r5 = new TreeMap();
        Method[] r6 = r18.getClass().getDeclaredMethods();
        int r7 = r6.length;
        int r9 = 0;
    L3:
        int r13 = 3;
        if (r9 >= r7) goto L24;
        Method r14 = r6[r9];
        if (Modifier.isStatic(r14.getModifiers()) == true) goto L23;
        if (r14.getName().length() < 3) goto L23;
        if (r14.getName().startsWith("set") == false) goto L14;
        r3.add(r14.getName());
        goto L23
    L14:
        if (Modifier.isPublic(r14.getModifiers()) == false) goto L23;
        if (r14.getParameterTypes().length != 0) goto L23;
        if (r14.getName().startsWith("has") == false) goto L21;
        r4.put(r14.getName(), r14);
        goto L23
    L21:
        if (r14.getName().startsWith("get") == false) goto L23;
        r5.put(r14.getName(), r14);
    L23:
        r9 = r9 + 1;
        goto L3
    L24:
        Iterator r8 = r5.entrySet().iterator();
    L26:
        if (r8.hasNext() == false) goto L105;
        Map.Entry r10 = (Map.Entry) r8.next();
        String r11 = ((String) r10.getKey()).substring(r13);
        if (r11.endsWith("List") == false) goto L40;
        if (r11.endsWith("OrBuilderList") == true) goto L40;
        if (r11.equals("List") == true) goto L40;
        Method r15 = (Method) r10.getValue();
        if (r15 == null) goto L40;
        if (r15.getReturnType().equals(List.class) == false) goto L40;
        b(r19, r20, r11.substring(0, r11.length() - 4), GeneratedMessageLite.w(r15, r18, new Object[0]));
    L38:
        r13 = 3;
    L40:
        if (r11.endsWith("Map") == false) goto L53;
        if (r11.equals("Map") == true) goto L53;
        Method r16 = (Method) r10.getValue();
        if (r16 == null) goto L53;
        if (r16.getReturnType().equals(Map.class) == false) goto L53;
        if (r16.isAnnotationPresent(Deprecated.class) == true) goto L53;
        if (Modifier.isPublic(r16.getModifiers()) == false) goto L53;
        b(r19, r20, r11.substring(0, r11.length() - 3), GeneratedMessageLite.w(r16, r18, new Object[0]));
    L53:
        if (r3.contains("set".concat(r11)) == false) goto L38;
        if (r11.endsWith("Bytes") == true) goto L57;
    L58:
        Method r12 = (Method) r10.getValue();
        Method r17 = (Method) r4.get("has".concat(r11));
        if (r12 == null) goto L38;
        Object r21 = GeneratedMessageLite.w(r12, r18, new Object[0]);
        if (r17 == null) goto L63;
        boolean r110 = ((Boolean) GeneratedMessageLite.w(r17, r18, new Object[0])).booleanValue();
    L102:
        if (r110 == false) goto L38;
        b(r19, r20, r11, r21);
        goto L38
    L63:
        if ((r21 instanceof Boolean) == false) goto L68;
        if (((Boolean) r21).booleanValue() == true) goto L100;
    L66:
        r110 = false;
    L100:
        r110 = true;
        goto L102
    L68:
        if ((r21 instanceof Integer) == false) goto L73;
        if (((Integer) r21).intValue() != 0) goto L100;
    L73:
        if ((r21 instanceof Float) == false) goto L78;
        if (Float.floatToRawIntBits(((Float) r21).floatValue()) != 0) goto L100;
    L78:
        if ((r21 instanceof Double) == false) goto L83;
        if (Double.doubleToRawLongBits(((Double) r21).doubleValue()) != 0) goto L100;
    L83:
        if ((r21 instanceof String) == false) goto L86;
        boolean r111 = r21.equals("");
    L88:
        if (r111 == false) goto L100;
    L86:
        if ((r21 instanceof zzp) == false) goto L91;
        r111 = r21.equals(zzp.f98531b);
        goto L88
    L91:
        if ((r21 instanceof zzbs) == false) goto L96;
        if (r21 != ((zzbs) r21).zzu()) goto L100;
    L96:
        if ((r21 instanceof Enum) == false) goto L100;
        if (((Enum) r21).ordinal() != 0) goto L100;
    L57:
        if (r5.containsKey("get".concat(String.valueOf(r11.substring(0, r11.length() - 5)))) == true) goto L38;
    L105:
        if ((r18 instanceof zzar) == false) goto L111;
        Iterator r22 = ((zzar) r18).extensions.f();
        if (r22.hasNext() == false) goto L111;
        zzas r23 = (zzas) ((Map.Entry) r22.next()).getKey();
        throw null;
    L111:
        zzco r24 = ((GeneratedMessageLite) r18).unknownFields;
        if (r24 == null) goto L132;
        r24.i(r19, r20);
        return;
    }
}
