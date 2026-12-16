package androidx.core.net;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MailTo {
    private static final String BCC = "bcc";
    private static final String BODY = "body";
    private static final String CC = "cc";
    private static final String MAILTO = "mailto";
    public static final String MAILTO_SCHEME = "mailto:";
    private static final String SUBJECT = "subject";
    private static final String TO = "to";
    private HashMap<String, String> mHeaders;

    private MailTo() {
        this.mHeaders = new HashMap();
    }

    public static boolean isMailTo(@Nullable String r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.startsWith(MAILTO_SCHEME) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @NonNull
    public static MailTo parse(@NonNull String r10) throws ParseException {
        Preconditions.checkNotNull(r10);
        if (isMailTo(r10) == false) goto L30;
        int r3 = r10.indexOf(35);
        if (r3 == (-1)) goto L7;
        r10 = r10.substring(0, r3);
    L7:
        int r4 = r10.indexOf(63);
        if (r4 != (-1)) goto L10;
        String r5 = Uri.decode(r10.substring(7));
        String r11 = null;
    L11:
        MailTo r6 = new MailTo();
        if (r11 == null) goto L24;
        String[] r12 = r11.split("&");
        int r7 = r12.length;
        int r8 = 0;
    L14:
        if (r8 >= r7) goto L24;
        String[] r9 = r12[r8].split("=", 2);
        if (r9.length == 0) goto L23;
        String r13 = Uri.decode(r9[0]).toLowerCase(Locale.ROOT);
        if (r9.length <= 1) goto L21;
        String r14 = Uri.decode(r9[1]);
    L22:
        r6.mHeaders.put(r13, r14);
        goto L23
    L21:
        r14 = null;
    L23:
        r8 = r8 + 1;
    L24:
        String r15 = r6.getTo();
        if (r15 == null) goto L27;
        r5 = r5 + ", " + r15;
    L27:
        r6.mHeaders.put("to", r5);
        return r6;
    L10:
        r5 = Uri.decode(r10.substring(7, r4));
        r11 = r10.substring(r4 + 1);
        goto L11
    L30:
        throw new ParseException("Not a mailto scheme");
    }

    @Nullable
    public String getBcc() {
        return this.mHeaders.get(BCC);
    }

    @Nullable
    public String getBody() {
        return this.mHeaders.get("body");
    }

    @Nullable
    public String getCc() {
        return this.mHeaders.get(CC);
    }

    @Nullable
    public Map<String, String> getHeaders() {
        return this.mHeaders;
    }

    @Nullable
    public String getSubject() {
        return this.mHeaders.get(SUBJECT);
    }

    @Nullable
    public String getTo() {
        return this.mHeaders.get("to");
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder(MAILTO_SCHEME);
        r3.append('?');
        Iterator<Map.Entry<String, String>> r4 = this.mHeaders.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        Map.Entry<String, String> r5 = r4.next();
        r3.append(Uri.encode(r5.getKey()));
        r3.append('=');
        r3.append(Uri.encode(r5.getValue()));
        r3.append('&');
        goto L4
    L7:
        return r3.toString();
    }

    public static boolean isMailTo(@Nullable Uri r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (MAILTO.equals(r3.getScheme()) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @NonNull
    public static MailTo parse(@NonNull Uri r3) throws ParseException {
        return parse(r3.toString());
    }
}
