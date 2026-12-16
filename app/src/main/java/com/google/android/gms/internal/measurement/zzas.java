package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzas implements Iterable, zzao {
    private final String zza;

    public zzas(String r3) {
        if (r3 == null) goto L7;
        this.zza = r3;
        return;
    L7:
        throw new IllegalArgumentException("StringValue cannot be null.");
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzas) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzas) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzar(this);
    }

    public final String toString() {
        String r3 = this.zza;
        StringBuilder r4 = new StringBuilder(r3.length() + 2);
        r4.append("\"");
        r4.append(r3);
        r4.append("\"");
        return r4.toString();
    }

    final /* synthetic */ String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return this.zza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzcA(String r26, zzg r27, List r28) {
        if ("charAt".equals(r26) == false) goto L5;
    L39:
        String r3 = "trim";
    L40:
        int r18 = r26.hashCode();
        String r19 = AdError.UNDEFINED_DOMAIN;
        int r10 = 0;
        boolean r11 = false;
        r11 = false;
        int r12 = 0;
        switch(r18) {
            case -1789698943: goto L221;
            case -1776922004: goto L217;
            case -1464939364: goto L213;
            case -1361633751: goto L199;
            case -1354795244: goto L187;
            case -1137582698: goto L184;
            case -906336856: goto L173;
            case -726908483: goto L169;
            case -467511597: goto L153;
            case -399551817: goto L149;
            case 3568674: goto L145;
            case 103668165: goto L133;
            case 109526418: goto L113;
            case 109648666: goto L83;
            case 530542161: goto L71;
            case 1094496948: goto L56;
            case 1943291465: goto L44;
            default: goto L237;
        };
    L56:
        zzas r4 = this;
        if (r26.equals("replace") == false) goto L237;
        zzh.zzc("replace", 2, r28);
        zzao r5 = zzao.zzf;
        if (r28.isEmpty() == true) goto L63;
        r19 = r27.zza((zzao) r28.get(0)).zzc();
        if (r28.size() <= 1) goto L63;
        r5 = r27.zza((zzao) r28.get(1));
    L63:
        String r6 = r19;
        String r7 = r4.zza;
        int r8 = r7.indexOf(r6);
        if (r8 >= 0) goto L66;
    L197:
        return r4;
    L66:
        if ((r5 instanceof zzai) == false) goto L68;
        r5 = ((zzai) r5).zza(r27, Arrays.asList(new zzao[]{new zzas(r6), new zzah(Double.valueOf(r8)), r4}));
    L68:
        String r9 = r7.substring(0, r8);
        String r13 = r5.zzc();
        String r14 = r7.substring(r8 + r6.length());
        StringBuilder r15 = new StringBuilder((String.valueOf(r9).length() + String.valueOf(r13).length()) + String.valueOf(r14).length());
        r15.append(r9);
        r15.append(r13);
        r15.append(r14);
        return new zzas(r15.toString());
    L187:
        r4 = this;
        if (r26.equals("concat") == false) goto L237;
        if (r28.isEmpty() == true) goto L197;
        StringBuilder r16 = new StringBuilder(r4.zza);
    L193:
        if (r12 >= r28.size()) goto L196;
        r16.append(r27.zza((zzao) r28.get(r12)).zzc());
        r12 = r12 + 1;
        goto L193
    L196:
        return new zzas(r16.toString());
    L237:
        throw new IllegalArgumentException("Command not supported");
    L44:
        if (r26.equals("indexOf") == false) goto L237;
        zzh.zzc("indexOf", 2, r28);
        String r17 = this.zza;
        if (r28.size() > 0) goto L49;
        zzg r20 = r27;
    L48:
        String r21 = r19;
        if (r28.size() >= 2) goto L53;
        double r22 = 0.0d;
    L55:
        return new zzah(Double.valueOf(r17.indexOf(r21, (int) zzh.zzi(r22))));
    L53:
        r22 = r20.zza((zzao) r28.get(1)).zzd().doubleValue();
        goto L55
    L49:
        r20 = r27;
        r19 = r20.zza((zzao) r28.get(0)).zzc();
        goto L48
    L71:
        if (r26.equals("substring") == false) goto L237;
        zzh.zzc("substring", 2, r28);
        String r23 = this.zza;
        if (r28.isEmpty() == true) goto L75;
        int r24 = (int) zzh.zzi(r27.zza((zzao) r28.get(0)).zzd().doubleValue());
    L77:
        if (r28.size() <= 1) goto L79;
        int r25 = (int) zzh.zzi(r27.zza((zzao) r28.get(1)).zzd().doubleValue());
    L80:
        int r29 = Math.min(Math.max(r24, 0), r23.length());
        int r30 = Math.min(Math.max(r25, 0), r23.length());
        return new zzas(r23.substring(Math.min(r29, r30), Math.max(r29, r30)));
    L79:
        r25 = r23.length();
        goto L80
    L75:
        r24 = 0;
        goto L77
    L83:
        if (r26.equals("split") == false) goto L237;
        zzh.zzc("split", 2, r28);
        String r31 = this.zza;
        if (r31.length() == 0) goto L87;
        ArrayList r32 = new ArrayList();
        if (r28.isEmpty() == false) goto L91;
        r32.add(this);
    L111:
        return new zzae(r32);
    L91:
        String r33 = r27.zza((zzao) r28.get(0)).zzc();
        if (r28.size() <= 1) goto L94;
        long r34 = zzh.zzh(r27.zza((zzao) r28.get(1)).zzd().doubleValue());
    L96:
        if (r34 == 0) goto L98;
        String[] r35 = r31.split(Pattern.quote(r33), ((int) r34) + 1);
        int r36 = r35.length;
        if (r33.isEmpty() == false) goto L104;
        if (r36 <= 0) goto L104;
        boolean r110 = r35[0].isEmpty();
        int r37 = r36 - 1;
        int r111 = r110;
        r11 = r110;
        if (r35[r37].isEmpty() == false) goto L104;
    L106:
        if (r36 <= r34) goto L108;
        r37 = r37 - 1;
    L108:
        if (r111 >= r37) goto L111;
        r32.add(new zzas(r35[r111]));
        r111 = r111 + 1;
    L104:
        r37 = r36;
        r111 = r11;
        goto L106
    L98:
        return new zzae();
    L94:
        r34 = 2147483647L;
        goto L96
    L87:
        return new zzae(Arrays.asList(new zzao[]{this}));
    L113:
        if (r26.equals("slice") == false) goto L237;
        zzh.zzc("slice", 2, r28);
        String r38 = this.zza;
        if (r28.isEmpty() == true) goto L117;
        double r39 = r27.zza((zzao) r28.get(0)).zzd().doubleValue();
    L118:
        double r40 = zzh.zzi(r39);
        if (r40 >= 0.0d) goto L121;
        double r41 = Math.max(((double) r38.length()) + r40, 0.0d);
    L123:
        if (r28.size() <= 1) goto L125;
        double r42 = r27.zza((zzao) r28.get(1)).zzd().doubleValue();
    L126:
        double r43 = zzh.zzi(r42);
        if (r43 >= 0.0d) goto L129;
        double r44 = Math.max(((double) r38.length()) + r43, 0.0d);
    L130:
        int r45 = (int) r41;
        return new zzas(r38.substring(r45, Math.max(0, ((int) r44) - r45) + r45));
    L129:
        r44 = Math.min(r43, r38.length());
        goto L130
    L125:
        r42 = r38.length();
        goto L126
    L121:
        r41 = Math.min(r40, r38.length());
        goto L123
    L117:
        r39 = 0.0d;
        goto L118
    L133:
        if (r26.equals("match") == false) goto L237;
        zzh.zzc("match", 1, r28);
        String r46 = this.zza;
        if (r28.size() > 0) goto L137;
        String r47 = "";
    L138:
        Matcher r48 = Pattern.compile(r47).matcher(r46);
        if (r48.find() == false) goto L143;
        return new zzae(Arrays.asList(new zzao[]{new zzas(r48.group())}));
    L143:
        return zzao.zzg;
    L137:
        r47 = r27.zza((zzao) r28.get(0)).zzc();
        goto L138
    L145:
        if (r26.equals(r3) == false) goto L237;
        zzh.zza("toUpperCase", 0, r28);
        return new zzas(this.zza.trim());
    L149:
        if (r26.equals("toUpperCase") == false) goto L237;
        zzh.zza("toUpperCase", 0, r28);
        return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
    L153:
        if (r26.equals("lastIndexOf") == false) goto L237;
        zzh.zzc("lastIndexOf", 2, r28);
        String r49 = this.zza;
        if (r28.size() > 0) goto L157;
    L156:
        String r50 = r19;
        if (r28.size() >= 2) goto L161;
        double r51 = Double.NaN;
    L163:
        if (Double.isNaN(r51) == false) goto L165;
        double r52 = Double.POSITIVE_INFINITY;
    L167:
        return new zzah(Double.valueOf(r49.lastIndexOf(r50, (int) r52)));
    L165:
        r52 = zzh.zzi(r51);
        goto L167
    L161:
        r51 = r27.zza((zzao) r28.get(1)).zzd().doubleValue();
        goto L163
    L157:
        r19 = r27.zza((zzao) r28.get(0)).zzc();
        goto L156
    L169:
        if (r26.equals("toLocaleUpperCase") == false) goto L237;
        zzh.zza("toLocaleUpperCase", 0, r28);
        return new zzas(this.zza.toUpperCase());
    L173:
        if (r26.equals("search") == false) goto L237;
        zzh.zzc("search", 1, r28);
        if (r28.isEmpty() == true) goto L177;
        r19 = r27.zza((zzao) r28.get(0)).zzc();
    L177:
        Matcher r53 = Pattern.compile(r19).matcher(this.zza);
        if (r53.find() == false) goto L182;
        return new zzah(Double.valueOf(r53.start()));
    L182:
        return new zzah(Double.valueOf(-1.0d));
    L184:
        if (r26.equals("toLowerCase") == false) goto L237;
        zzh.zza("toLowerCase", 0, r28);
        return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
    L199:
        if (r26.equals("charAt") == false) goto L237;
        zzh.zzc("charAt", 1, r28);
        if (r28.isEmpty() == true) goto L203;
        r10 = (int) zzh.zzi(r27.zza((zzao) r28.get(0)).zzd().doubleValue());
    L203:
        String r54 = this.zza;
        if (r10 < 0) goto L211;
        if (r10 >= r54.length()) goto L211;
        return new zzas(String.valueOf(r54.charAt(r10)));
    L211:
        return zzao.zzm;
    L213:
        if (r26.equals("toLocaleLowerCase") == false) goto L237;
        zzh.zza("toLocaleLowerCase", 0, r28);
        return new zzas(this.zza.toLowerCase());
    L217:
        if (r26.equals(InAppPurchaseConstants.METHOD_TO_STRING) == false) goto L237;
        zzh.zza(InAppPurchaseConstants.METHOD_TO_STRING, 0, r28);
        return this;
    L221:
        if (r26.equals("hasOwnProperty") == false) goto L237;
        zzh.zza("hasOwnProperty", 1, r28);
        String r55 = this.zza;
        zzao r56 = r27.zza((zzao) r28.get(0));
        if ("length".equals(r56.zzc()) == true) goto L225;
        double r57 = r56.zzd().doubleValue();
        if (r57 != Math.floor(r57)) goto L235;
        int r58 = (int) r57;
        if (r58 < 0) goto L235;
        if (r58 >= r55.length()) goto L235;
        return zzao.zzk;
    L235:
        return zzao.zzl;
    L225:
        return zzao.zzk;
    L5:
        if ("concat".equals(r26) == true) goto L39;
        if ("hasOwnProperty".equals(r26) == true) goto L39;
        if ("indexOf".equals(r26) == true) goto L39;
        if ("lastIndexOf".equals(r26) == true) goto L39;
        if ("match".equals(r26) == true) goto L39;
        if ("replace".equals(r26) == true) goto L39;
        if ("search".equals(r26) == true) goto L39;
        if ("slice".equals(r26) == true) goto L39;
        if ("split".equals(r26) == true) goto L39;
        if ("substring".equals(r26) == true) goto L39;
        if ("toLowerCase".equals(r26) == true) goto L39;
        if ("toLocaleLowerCase".equals(r26) == true) goto L39;
        if (InAppPurchaseConstants.METHOD_TO_STRING.equals(r26) == true) goto L39;
        if ("toUpperCase".equals(r26) == true) goto L39;
        if ("toLocaleUpperCase".equals(r26) == true) goto L39;
        r3 = "trim";
        if (r3.equals(r26) == true) goto L40;
        throw new IllegalArgumentException(String.format("%s is not a String function", new Object[]{r26}));
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Double zzd() {
        String r3 = this.zza;
        if (r3.isEmpty() == true) goto L9;
        return Double.valueOf(r3);
    L7:
        return Double.valueOf(Double.NaN);
    L9:
        return Double.valueOf(0.0d);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Boolean zze() {
        return Boolean.valueOf(!this.zza.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Iterator zzf() {
        return new zzaq(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzt() {
        return new zzas(this.zza);
    }
}
