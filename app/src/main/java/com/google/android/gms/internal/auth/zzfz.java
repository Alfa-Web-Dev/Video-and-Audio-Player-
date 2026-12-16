package com.google.android.gms.internal.auth;

import cz.msebera.android.httpclient.message.TokenParser;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzfz {
    private static final char[] zza = null;

    static {
        char[] r3 = new char[80];
        zza = r3;
        Arrays.fill(r3, TokenParser.SP);
    }

    static String zza(zzfx r3, String r4) {
        StringBuilder r5 = new StringBuilder();
        r5.append("# ");
        r5.append(r4);
        zzd(r3, r5, 0);
        return r5.toString();
    }

    static void zzb(StringBuilder r4, int r5, String r6, Object r7) {
        if ((r7 instanceof List) == false) goto L9;
        Iterator r8 = ((List) r7).iterator();
    L6:
        if (r8.hasNext() == false) goto L14;
        zzb(r4, r5, r6, r8.next());
        goto L6
    L14:
        return;
    L9:
        if ((r7 instanceof Map) == false) goto L15;
        Iterator r9 = ((Map) r7).entrySet().iterator();
    L12:
        if (r9.hasNext() == false) goto L48;
        zzb(r4, r5, r6, (Map.Entry) r9.next());
        goto L12
    L48:
        return;
    L15:
        r4.append('\n');
        zzc(r5, r4);
        if (r6.isEmpty() == true) goto L25;
        StringBuilder r3 = new StringBuilder();
        r3.append(Character.toLowerCase(r6.charAt(0)));
        int r10 = 1;
    L19:
        if (r10 >= r6.length()) goto L24;
        char r11 = r6.charAt(r10);
        if (Character.isUpperCase(r11) == false) goto L23;
        r3.append("_");
    L23:
        r3.append(Character.toLowerCase(r11));
        r10 = r10 + 1;
        goto L19
    L24:
        r6 = r3.toString();
    L25:
        r4.append(r6);
        if ((r7 instanceof String) == false) goto L30;
        r4.append(": \"");
        r4.append(zzgx.zza(new zzec(((String) r7).getBytes(zzfa.zzb))));
        r4.append(TokenParser.DQUOTE);
        return;
    L30:
        if ((r7 instanceof zzef) == false) goto L34;
        r4.append(": \"");
        r4.append(zzgx.zza((zzef) r7));
        r4.append(TokenParser.DQUOTE);
        return;
    L34:
        if ((r7 instanceof zzev) == false) goto L38;
        r4.append(" {");
        zzd((zzev) r7, r4, r5 + 2);
        r4.append("\n");
        zzc(r5, r4);
        r4.append("}");
        return;
    L38:
        if ((r7 instanceof Map.Entry) == false) goto L41;
        r4.append(" {");
        Map.Entry r12 = (Map.Entry) r7;
        int r13 = r5 + 2;
        zzb(r4, r13, "key", r12.getKey());
        zzb(r4, r13, "value", r12.getValue());
        r4.append("\n");
        zzc(r5, r4);
        r4.append("}");
        return;
    L41:
        r4.append(": ");
        r4.append(r7);
    }

    private static void zzc(int r3, StringBuilder r4) {
    L2:
        if (r3 <= 0) goto L8;
        int r5 = 80;
        if (r3 > 80) goto L7;
        r5 = r3;
    L7:
        r4.append(zza, 0, r5);
        r3 = r3 - r5;
        goto L2
    }

    private static void zzd(zzfx r18, StringBuilder r19, int r20) {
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
        if (r8.hasNext() == false) goto L104;
        Map.Entry r10 = (Map.Entry) r8.next();
        String r11 = ((String) r10.getKey()).substring(r13);
        if (r11.endsWith("List") == false) goto L40;
        if (r11.endsWith("OrBuilderList") == true) goto L40;
        if (r11.equals("List") == true) goto L40;
        Method r15 = (Method) r10.getValue();
        if (r15 == null) goto L40;
        if (r15.getReturnType().equals(List.class) == false) goto L40;
        zzb(r19, r20, r11.substring(0, r11.length() - 4), zzev.zzg(r15, r18, new Object[0]));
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
        zzb(r19, r20, r11.substring(0, r11.length() - 3), zzev.zzg(r16, r18, new Object[0]));
    L53:
        if (r3.contains("set".concat(r11)) == false) goto L38;
        if (r11.endsWith("Bytes") == true) goto L57;
    L58:
        Method r12 = (Method) r10.getValue();
        Method r17 = (Method) r4.get("has".concat(r11));
        if (r12 == null) goto L38;
        Object r21 = zzev.zzg(r12, r18, new Object[0]);
        if (r17 != null) goto L101;
        if ((r21 instanceof Boolean) == false) goto L68;
        if (((Boolean) r21).booleanValue() == false) goto L38;
    L102:
        zzb(r19, r20, r11, r21);
        goto L38
    L68:
        if ((r21 instanceof Integer) == false) goto L73;
        if (((Integer) r21).intValue() == 0) goto L38;
    L73:
        if ((r21 instanceof Float) == false) goto L78;
        if (Float.floatToRawIntBits(((Float) r21).floatValue()) == 0) goto L38;
    L78:
        if ((r21 instanceof Double) == false) goto L83;
        if (Double.doubleToRawLongBits(((Double) r21).doubleValue()) == 0) goto L38;
    L83:
        if ((r21 instanceof String) == false) goto L86;
        boolean r110 = r21.equals("");
    L88:
        if (r110 == true) goto L38;
    L86:
        if ((r21 instanceof zzef) == false) goto L91;
        r110 = r21.equals(zzef.zzb);
        goto L88
    L91:
        if ((r21 instanceof zzfx) == false) goto L96;
        if (r21 == ((zzfx) r21).zze()) goto L38;
    L96:
        if ((r21 instanceof Enum) == false) goto L102;
        if (((Enum) r21).ordinal() == 0) goto L38;
    L101:
        if (((Boolean) zzev.zzg(r17, r18, new Object[0])).booleanValue() == false) goto L38;
    L57:
        if (r5.containsKey("get".concat(String.valueOf(r11.substring(0, r11.length() - 5)))) == true) goto L38;
    L104:
        if ((r18 instanceof zzeu) == true) goto L109;
        zzha r22 = ((zzev) r18).zzc;
        if (r22 == null) goto L135;
        r22.zzg(r19, r20);
        return;
    L135:
        return;
    L109:
        zzeu r23 = (zzeu) r18;
        throw null;
    }
}
