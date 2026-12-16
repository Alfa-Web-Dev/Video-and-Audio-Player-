package com.google.api.client.util;

import androidx.media3.exoplayer.ExoPlayer;
import java.io.Serializable;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class DateTime implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final TimeZone f35560d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f35561e = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35564c;

    static {
        f35560d = TimeZone.getTimeZone("GMT");
        f35561e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d+)?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?");
    }

    public DateTime(long r3) {
        this(false, r3, null);
    }

    private static void a(StringBuilder r3, int r4, int r5) {
        if (r4 >= 0) goto L4;
        r3.append('-');
        r4 = -r4;
    L4:
        int r6 = r4;
    L5:
        if (r6 <= 0) goto L7;
        r6 = r6 / 10;
        r5 = r5 - 1;
        goto L5
    L7:
        int r7 = 0;
    L8:
        if (r7 >= r5) goto L10;
        r3.append('0');
        r7 = r7 + 1;
        goto L8
    L10:
        if (r4 == 0) goto L15;
        r3.append(r4);
        return;
    }

    public static DateTime b(String r17) {
        Matcher r3 = f35561e.matcher(r17);
        if (r3.matches() == true) goto L10;
        String r4 = String.valueOf(r17);
        if (r4.length() == 0) goto L7;
        String r5 = "Invalid date/time format: ".concat(r4);
    L9:
        throw new NumberFormatException(r5);
    L7:
        r5 = new String("Invalid date/time format: ");
        goto L9
    L10:
        int r6 = Integer.parseInt(r3.group(1));
        int r7 = Integer.parseInt(r3.group(2)) - 1;
        int r8 = Integer.parseInt(r3.group(3));
        if (r3.group(4) == null) goto L13;
        boolean r12 = true;
    L14:
        String r13 = r3.group(9);
        if (r13 == null) goto L17;
        boolean r14 = true;
    L18:
        if (r14 == false) goto L26;
        if (r12 == true) goto L26;
        String r9 = String.valueOf(r17);
        if (r9.length() == 0) goto L23;
        String r10 = "Invalid date/time format, cannot specify time zone shift without specifying time: ".concat(r9);
    L25:
        throw new NumberFormatException(r10);
    L23:
        r10 = new String("Invalid date/time format, cannot specify time zone shift without specifying time: ");
    L26:
        if (r12 == false) goto L32;
        int r11 = Integer.parseInt(r3.group(5));
        int r15 = Integer.parseInt(r3.group(6));
        int r16 = Integer.parseInt(r3.group(7));
        if (r3.group(8) == null) goto L31;
        int r18 = (int) (((double) Integer.parseInt(r3.group(8).substring(1))) / Math.pow(10.0d, r3.group(8).substring(1).length() - 3));
    L30:
        int r19 = r11;
    L33:
        GregorianCalendar r20 = new GregorianCalendar(f35560d);
        r20.set(r6, r7, r8, r19, r15, r16);
        r20.set(14, r18);
        long r21 = r20.getTimeInMillis();
        if (r12 == false) goto L45;
        if (r14 == false) goto L45;
        if (Character.toUpperCase(r13.charAt(0)) != 'Z') goto L39;
        int r110 = 0;
    L44:
        Integer r22 = Integer.valueOf(r110);
    L47:
        return new DateTime(!r12, r21, r22);
    L39:
        int r23 = (Integer.parseInt(r3.group(11)) * 60) + Integer.parseInt(r3.group(12));
        if (r3.group(10).charAt(0) != '-') goto L42;
        r110 = -r23;
    L43:
        r21 = r21 - (((long) r110) * 60000);
        goto L44
    L42:
        r110 = r23;
    L45:
        r22 = null;
        goto L47
    L31:
        r18 = 0;
        goto L30
    L32:
        r12 = r12;
        r18 = 0;
        r19 = 0;
        r15 = 0;
        r16 = 0;
        goto L33
    L17:
        r14 = false;
        goto L18
    L13:
        r12 = false;
        goto L14
    }

    public String d() {
        StringBuilder r3 = new StringBuilder();
        GregorianCalendar r4 = new GregorianCalendar(f35560d);
        r4.setTimeInMillis(this.f35562a + (((long) this.f35564c) * 60000));
        a(r3, r4.get(1), 4);
        r3.append('-');
        a(r3, r4.get(2) + 1, 2);
        r3.append('-');
        a(r3, r4.get(5), 2);
        if (this.f35563b == true) goto L15;
        r3.append('T');
        a(r3, r4.get(11), 2);
        r3.append(':');
        a(r3, r4.get(12), 2);
        r3.append(':');
        a(r3, r4.get(13), 2);
        if (r4.isSet(14) == false) goto L7;
        r3.append('.');
        a(r3, r4.get(14), 3);
    L7:
        int r5 = this.f35564c;
        if (r5 != 0) goto L10;
        r3.append('Z');
        goto L15
    L10:
        if (r5 <= 0) goto L12;
        r3.append('+');
    L13:
        int r6 = r5 / 60;
        a(r3, r6, 2);
        r3.append(':');
        a(r3, r5 % 60, 2);
        goto L15
    L12:
        r3.append('-');
        r5 = -r5;
    L15:
        return r3.toString();
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof DateTime) == true) goto L8;
        return false;
    L8:
        DateTime r9 = (DateTime) r8;
        if (this.f35563b == r9.f35563b) goto L11;
    L15:
        return false;
    L11:
        if (this.f35562a != r9.f35562a) goto L15;
        if (this.f35564c != r9.f35564c) goto L15;
        return true;
    }

    public int hashCode() {
        long r3 = this.f35562a;
        if (this.f35563b == false) goto L5;
        long r4 = 1;
    L7:
        return Arrays.hashCode(new long[]{r3, r4, this.f35564c});
    L5:
        r4 = 0;
        goto L7
    }

    public String toString() {
        return d();
    }

    public DateTime(boolean r3, long r4, Integer r5) {
        this.f35563b = r3;
        this.f35562a = r4;
        if (r3 == false) goto L5;
        int r6 = 0;
    L8:
        this.f35564c = r6;
        return;
    L5:
        if (r5 != null) goto L7;
        r6 = TimeZone.getDefault().getOffset(r4) / ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS;
        goto L8
    L7:
        r6 = r5.intValue();
        goto L8
    }
}
