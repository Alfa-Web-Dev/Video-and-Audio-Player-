package cz.msebera.android.httpclient.impl.cookie;

import com.vungle.ads.internal.protos.Sdk;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.message.ParserCursor;
import cz.msebera.android.httpclient.util.Args;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class LaxExpiresHandler extends AbstractCookieAttributeHandler implements CommonCookieAttributeHandler {
    private static final Pattern DAY_OF_MONTH_PATTERN = null;
    private static final BitSet DELIMS = null;
    private static final Map<String, Integer> MONTHS = null;
    private static final Pattern MONTH_PATTERN = null;
    private static final Pattern TIME_PATTERN = null;
    static final TimeZone UTC = null;
    private static final Pattern YEAR_PATTERN = null;

    static {
        UTC = TimeZone.getTimeZone("UTC");
        BitSet r3 = new BitSet();
        r3.set(9);
        int r4 = 32;
    L4:
        if (r4 > 47) goto L6;
        r3.set(r4);
        r4 = r4 + 1;
        goto L4
    L6:
        int r5 = 59;
    L8:
        if (r5 > 64) goto L10;
        r3.set(r5);
        r5 = r5 + 1;
        goto L8
    L10:
        int r6 = 91;
    L12:
        if (r6 > 96) goto L14;
        r3.set(r6);
        r6 = r6 + 1;
        goto L12
    L14:
        int r7 = Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
    L16:
        if (r7 > 126) goto L18;
        r3.set(r7);
        r7 = r7 + 1;
        goto L16
    L18:
        DELIMS = r3;
        ConcurrentHashMap r8 = new ConcurrentHashMap(12);
        r8.put("jan", 0);
        r8.put("feb", 1);
        r8.put("mar", 2);
        r8.put("apr", 3);
        r8.put("may", 4);
        r8.put("jun", 5);
        r8.put("jul", 6);
        r8.put("aug", 7);
        r8.put("sep", 8);
        r8.put("oct", 9);
        r8.put("nov", 10);
        r8.put("dec", 11);
        MONTHS = r8;
        TIME_PATTERN = Pattern.compile("^([0-9]{1,2}):([0-9]{1,2}):([0-9]{1,2})([^0-9].*)?$");
        DAY_OF_MONTH_PATTERN = Pattern.compile("^([0-9]{1,2})([^0-9].*)?$");
        MONTH_PATTERN = Pattern.compile("^(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)(.*)?$", 2);
        YEAR_PATTERN = Pattern.compile("^([0-9]{2,4})([^0-9].*)?$");
    }

    public LaxExpiresHandler() {
    }

    private void copyContent(CharSequence r6, ParserCursor r7, StringBuilder r8) {
        int r3 = r7.getPos();
        int r4 = r7.getPos();
        int r5 = r7.getUpperBound();
    L3:
        if (r4 >= r5) goto L8;
        char r9 = r6.charAt(r4);
        if (DELIMS.get(r9) == true) goto L8;
        r3 = r3 + 1;
        r8.append(r9);
        r4 = r4 + 1;
    L8:
        r7.updatePos(r3);
    }

    private void skipDelims(CharSequence r6, ParserCursor r7) {
        int r3 = r7.getPos();
        int r4 = r7.getPos();
        int r5 = r7.getUpperBound();
    L3:
        if (r4 >= r5) goto L7;
        char r8 = r6.charAt(r4);
        if (DELIMS.get(r8) == false) goto L7;
        r3 = r3 + 1;
        r4 = r4 + 1;
    L7:
        r7.updatePos(r3);
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "expires";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r21, String r22) throws MalformedCookieException {
        Args.notNull(r21, "Cookie");
        ParserCursor r4 = new ParserCursor(0, r22.length());
        StringBuilder r5 = new StringBuilder();
        boolean r7 = false;
        int r8 = 0;
        boolean r9 = false;
        boolean r10 = false;
        boolean r11 = false;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        int r16 = 0;
    L59:
        if (r4.atEnd() == true) goto L27;
        skipDelims(r22, r4);     // Catch: NumberFormatException -> L57
        r5.setLength(0);     // Catch: NumberFormatException -> L57
        copyContent(r22, r4, r5);     // Catch: NumberFormatException -> L57
        if (r5.length() == 0) goto L27;
        if (r7 == true) goto L13;
        Matcher r6 = TIME_PATTERN.matcher(r5);     // Catch: NumberFormatException -> L57
        if (r6.matches() == false) goto L13;
        r13 = Integer.parseInt(r6.group(1));     // Catch: NumberFormatException -> L57
        r14 = Integer.parseInt(r6.group(2));     // Catch: NumberFormatException -> L57
        r15 = Integer.parseInt(r6.group(3));     // Catch: NumberFormatException -> L57
        r7 = true;
    L13:
        if (r9 == true) goto L17;
        Matcher r3 = DAY_OF_MONTH_PATTERN.matcher(r5);     // Catch: NumberFormatException -> L57
        if (r3.matches() == false) goto L17;
        r12 = Integer.parseInt(r3.group(1));     // Catch: NumberFormatException -> L57
        r9 = true;
    L17:
        if (r10 == true) goto L21;
        Matcher r17 = MONTH_PATTERN.matcher(r5);     // Catch: NumberFormatException -> L57
        if (r17.matches() == false) goto L21;
        r16 = MONTHS.get(r17.group(1).toLowerCase(Locale.ROOT)).intValue();     // Catch: NumberFormatException -> L57
        r10 = true;
    L21:
        if (r11 == true) goto L59;
        Matcher r18 = YEAR_PATTERN.matcher(r5);     // Catch: NumberFormatException -> L57
        if (r18.matches() == false) goto L59;
        r8 = Integer.parseInt(r18.group(1));     // Catch: NumberFormatException -> L57
        r11 = true;
    L27:
        if (r7 == false) goto L56;
        if (r9 == false) goto L56;
        if (r10 == false) goto L56;
        if (r11 == false) goto L56;
        if (r8 >= 70) goto L34;
    L36:
        if (r8 < 0) goto L41;
        if (r8 > 69) goto L41;
        r8 = r8 + 2000;
    L41:
        if (r12 < 1) goto L54;
        if (r12 > 31) goto L54;
        if (r8 < 1601) goto L54;
        if (r13 > 23) goto L54;
        if (r14 > 59) goto L54;
        if (r15 > 59) goto L54;
        Calendar r19 = Calendar.getInstance();
        r19.setTimeZone(UTC);
        r19.setTimeInMillis(0);
        r19.set(13, r15);
        r19.set(12, r14);
        r19.set(11, r13);
        r19.set(5, r12);
        r19.set(2, r16);
        r19.set(1, r8);
        r21.setExpiryDate(r19.getTime());
        return;
    L54:
        throw new MalformedCookieException("Invalid 'expires' attribute: " + r22);
    L34:
        if (r8 > 99) goto L36;
        r8 = r8 + 1900;
    L56:
        throw new MalformedCookieException("Invalid 'expires' attribute: " + r22);
    L58:
        throw new MalformedCookieException("Invalid 'expires' attribute: " + r22);
    }
}
