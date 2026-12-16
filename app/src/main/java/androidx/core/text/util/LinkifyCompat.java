package androidx.core.text.util;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.net.MailTo;
import androidx.core.util.PatternsCompat;
import com.tiktok.util.UrlConst;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class LinkifyCompat {
    private static final Comparator<LinkSpec> COMPARATOR = null;
    private static final String[] EMPTY_STRING = null;

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static void addLinks(TextView r3, Pattern r4, String r5, String[] r6, Linkify.MatchFilter r7, Linkify.TransformFilter r8) {
            Linkify.addLinks(r3, r4, r5, r6, r7, r8);
        }

        static boolean addLinks(Spannable r3, Pattern r4, String r5, String[] r6, Linkify.MatchFilter r7, Linkify.TransformFilter r8) {
            return Linkify.addLinks(r3, r4, r5, r6, r7, r8);
        }
    }

    private static class LinkSpec {
        int end;
        URLSpan frameworkAddedSpan;
        int start;
        String url;

        LinkSpec() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface LinkifyMask {
    }

    static {
        EMPTY_STRING = new String[0];
        COMPARATOR = new a();
    }

    private LinkifyCompat() {
    }

    public static /* synthetic */ int a(LinkSpec r3, LinkSpec r4) {
        int r5 = r3.start;
        int r6 = r4.start;
        if (r5 >= r6) goto L6;
        return -1;
    L6:
        if (r5 <= r6) goto L10;
        return 1;
    L10:
        return Integer.compare(r4.end, r3.end);
    }

    private static void addLinkMovementMethod(@NonNull TextView r3) {
        if ((r3.getMovementMethod() instanceof LinkMovementMethod) == false) goto L5;
        return;
    L5:
        if (r3.getLinksClickable() == false) goto L9;
        r3.setMovementMethod(LinkMovementMethod.getInstance());
        return;
    }

    public static boolean addLinks(@NonNull Spannable r10, int r11) {
        if (shouldAddLinksFallbackToFramework() == false) goto L7;
        return Linkify.addLinks(r10, r11);
    L7:
        if (r11 != 0) goto L9;
        return false;
    L9:
        URLSpan[] r3 = (URLSpan[]) r10.getSpans(0, r10.length(), URLSpan.class);
        int r4 = r3.length - 1;
    L10:
        if (r4 < 0) goto L13;
        r10.removeSpan(r3[r4]);
        r4 = r4 - 1;
        goto L10
    L13:
        if ((r11 & 4) == 0) goto L15;
        Linkify.addLinks(r10, 4);
    L15:
        ArrayList r5 = new ArrayList();
        if ((r11 & 1) == 0) goto L18;
        Spannable r6 = r10;
        gatherLinks(r5, r6, PatternsCompat.AUTOLINK_WEB_URL, new String[]{"http://", UrlConst.HTTPS, "rtsp://"}, Linkify.sUrlMatchFilter, null);
    L20:
        if ((r11 & 2) == 0) goto L23;
        gatherLinks(r5, r6, PatternsCompat.AUTOLINK_EMAIL_ADDRESS, new String[]{MailTo.MAILTO_SCHEME}, null, null);
    L23:
        if ((r11 & 8) == 0) goto L25;
        gatherMapLinks(r5, r6);
    L25:
        pruneOverlaps(r5, r6);
        if (r5.size() != 0) goto L28;
        return false;
    L28:
        Iterator r12 = r5.iterator();
    L30:
        if (r12.hasNext() == false) goto L34;
        LinkSpec r13 = (LinkSpec) r12.next();
        if (r13.frameworkAddedSpan != null) goto L30;
        applyLink(r13.url, r13.start, r13.end, r6);
        goto L30
    L34:
        return true;
    L18:
        r6 = r10;
        goto L20
    }

    private static void applyLink(String r3, int r4, int r5, Spannable r6) {
        r6.setSpan(new URLSpan(r3), r4, r5, 33);
    }

    private static String findAddress(String r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return WebView.findAddress(r3);
    L7:
        return FindAddress.findAddress(r3);
    }

    private static void gatherLinks(ArrayList<LinkSpec> r4, Spannable r5, Pattern r6, String[] r7, Linkify.MatchFilter r8, Linkify.TransformFilter r9) {
        Matcher r10 = r6.matcher(r5);
    L4:
        if (r10.find() == false) goto L11;
        int r3 = r10.start();
        int r11 = r10.end();
        String r12 = r10.group(0);
        if (r8 == null) goto L9;
        if (r8.acceptMatch(r5, r3, r11) == false) goto L4;
    L9:
        if (r12 == null) goto L4;
        LinkSpec r13 = new LinkSpec();
        r13.url = makeUrl(r12, r7, r10, r9);
        r13.start = r3;
        r13.end = r11;
        r4.add(r13);
        goto L4
    }

    private static void gatherMapLinks(ArrayList<LinkSpec> r5, Spannable r6) {
        String r7 = r6.toString();
        int r3 = 0;
    L15:
        String r4 = findAddress(r7);     // Catch: UnsupportedOperationException -> L14
        if (r4 == null) goto L25;
        int r8 = r7.indexOf(r4);     // Catch: UnsupportedOperationException -> L14
        if (r8 < 0) goto L12;
        LinkSpec r9 = new LinkSpec();     // Catch: UnsupportedOperationException -> L14
        int r10 = r4.length() + r8;     // Catch: UnsupportedOperationException -> L14
        r9.start = r8 + r3;     // Catch: UnsupportedOperationException -> L14
        r3 = r3 + r10;     // Catch: UnsupportedOperationException -> L14
        r9.end = r3;     // Catch: UnsupportedOperationException -> L14
        r7 = r7.substring(r10);     // Catch: UnsupportedOperationException -> L14
        r9.url = "geo:0,0?q=" + URLEncoder.encode(r4, "UTF-8");     // Catch: UnsupportedOperationException -> L14
        r5.add(r9);     // Catch: UnsupportedOperationException -> L14
    L12:
        return;
    L25:
        return;
    }

    private static String makeUrl(@NonNull String r6, @NonNull String[] r7, Matcher r8, @Nullable Linkify.TransformFilter r9) {
        if (r9 == null) goto L4;
        r6 = r9.transformUrl(r8, r6);
    L4:
        String r3 = r6;
        int r10 = r7.length;
        int r11 = 0;
    L5:
        if (r11 >= r10) goto L12;
        String r4 = r7[r11];
        if (r3.regionMatches(true, 0, r4, 0, r4.length()) == true) goto L8;
        r11 = r11 + 1;
        goto L5
    L8:
        boolean r12 = true;
        if (r3.regionMatches(false, 0, r4, 0, r4.length()) == true) goto L13;
        r3 = r4 + r3.substring(r4.length());
    L13:
        if (r12 == false) goto L15;
    L18:
        return r3;
    L15:
        if (r7.length <= 0) goto L18;
        return r7[0] + r3;
    L12:
        r12 = false;
        goto L13
    }

    private static void pruneOverlaps(ArrayList<LinkSpec> r10, Spannable r11) {
        int r3 = 0;
        URLSpan[] r4 = (URLSpan[]) r11.getSpans(0, r11.length(), URLSpan.class);
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        URLSpan r7 = r4[r6];
        LinkSpec r8 = new LinkSpec();
        r8.frameworkAddedSpan = r7;
        r8.start = r11.getSpanStart(r7);
        r8.end = r11.getSpanEnd(r7);
        r10.add(r8);
        r6 = r6 + 1;
        goto L3
    L5:
        Collections.sort(r10, COMPARATOR);
        int r9 = r10.size();
    L7:
        if (r3 >= (r9 - 1)) goto L28;
        LinkSpec r12 = r10.get(r3);
        int r13 = r3 + 1;
        LinkSpec r14 = r10.get(r13);
        int r15 = r12.start;
        int r16 = r14.start;
        if (r15 > r16) goto L27;
        int r17 = r12.end;
        if (r17 <= r16) goto L27;
        int r18 = r14.end;
        if (r18 > r17) goto L16;
    L14:
        int r19 = r13;
    L22:
        if (r19 == (-1)) goto L27;
        Object r20 = r10.get(r19).frameworkAddedSpan;
        if (r20 == null) goto L26;
        r11.removeSpan(r20);
    L26:
        r10.remove(r19);
        r9 = r9 - 1;
        goto L7
    L16:
        if ((r17 - r15) > (r18 - r16)) goto L14;
        if ((r17 - r15) >= (r18 - r16)) goto L21;
        r19 = r3;
        goto L22
    L21:
        r19 = -1;
    L27:
        r3 = r13;
        goto L7
    }

    private static boolean shouldAddLinksFallbackToFramework() {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean addLinks(@NonNull TextView r4, int r5) {
        if (shouldAddLinksFallbackToFramework() == false) goto L7;
        return Linkify.addLinks(r4, r5);
    L7:
        if (r5 != 0) goto L9;
        return false;
    L9:
        CharSequence r3 = r4.getText();
        if ((r3 instanceof Spannable) == true) goto L12;
        SpannableString r6 = SpannableString.valueOf(r3);
        if (addLinks(r6, r5) == false) goto L19;
        addLinkMovementMethod(r4);
        r4.setText(r6);
        return true;
    L19:
        return false;
    L12:
        if (addLinks((Spannable) r3, r5) == false) goto L19;
        addLinkMovementMethod(r4);
        return true;
    }

    public static void addLinks(@NonNull TextView r7, @NonNull Pattern r8, @Nullable String r9) {
        if (shouldAddLinksFallbackToFramework() == false) goto L6;
        Linkify.addLinks(r7, r8, r9);
        return;
    L6:
        addLinks(r7, r8, r9, null, null, null);
    }

    public static void addLinks(@NonNull TextView r7, @NonNull Pattern r8, @Nullable String r9, @Nullable Linkify.MatchFilter r10, @Nullable Linkify.TransformFilter r11) {
        if (shouldAddLinksFallbackToFramework() == false) goto L6;
        Linkify.addLinks(r7, r8, r9, r10, r11);
        return;
    L6:
        addLinks(r7, r8, r9, null, r10, r11);
    }

    public static void addLinks(@NonNull TextView r6, @NonNull Pattern r7, @Nullable String r8, @Nullable String[] r9, @Nullable Linkify.MatchFilter r10, @Nullable Linkify.TransformFilter r11) {
        if (shouldAddLinksFallbackToFramework() == false) goto L6;
        Api24Impl.addLinks(r6, r7, r8, r9, r10, r11);
        return;
    L6:
        SpannableString r3 = SpannableString.valueOf(r6.getText());
        if (addLinks(r3, r7, r8, r9, r10, r11) == false) goto L10;
        r6.setText(r3);
        addLinkMovementMethod(r6);
        return;
    }

    public static boolean addLinks(@NonNull Spannable r6, @NonNull Pattern r7, @Nullable String r8) {
        if (shouldAddLinksFallbackToFramework() == false) goto L7;
        return Linkify.addLinks(r6, r7, r8);
    L7:
        return addLinks(r6, r7, r8, null, null, null);
    }

    public static boolean addLinks(@NonNull Spannable r6, @NonNull Pattern r7, @Nullable String r8, @Nullable Linkify.MatchFilter r9, @Nullable Linkify.TransformFilter r10) {
        if (shouldAddLinksFallbackToFramework() == false) goto L7;
        return Linkify.addLinks(r6, r7, r8, r9, r10);
    L7:
        return addLinks(r6, r7, r8, null, r9, r10);
    }

    public static boolean addLinks(@NonNull Spannable r6, @NonNull Pattern r7, @Nullable String r8, @Nullable String[] r9, @Nullable Linkify.MatchFilter r10, @Nullable Linkify.TransformFilter r11) {
        if (shouldAddLinksFallbackToFramework() == false) goto L7;
        return Api24Impl.addLinks(r6, r7, r8, r9, r10, r11);
    L7:
        if (r8 != null) goto L10;
        r8 = "";
    L10:
        if (r9 != null) goto L12;
    L13:
        r9 = EMPTY_STRING;
    L14:
        String[] r3 = new String[r9.length + 1];
        r3[0] = r8.toLowerCase(Locale.ROOT);
        int r12 = 0;
    L16:
        if (r12 >= r9.length) goto L22;
        String r4 = r9[r12];
        r12 = r12 + 1;
        if (r4 != null) goto L20;
        String r5 = "";
    L21:
        r3[r12] = r5;
        goto L16
    L20:
        r5 = r4.toLowerCase(Locale.ROOT);
        goto L21
    L22:
        Matcher r13 = r7.matcher(r6);
        boolean r14 = false;
    L24:
        if (r13.find() == false) goto L32;
        int r15 = r13.start();
        int r16 = r13.end();
        String r17 = r13.group(0);
        if (r10 == null) goto L28;
        boolean r18 = r10.acceptMatch(r6, r15, r16);
    L29:
        if (r18 == false) goto L24;
        if (r17 == null) goto L24;
        applyLink(makeUrl(r17, r3, r13, r11), r15, r16, r6);
        r14 = true;
        goto L24
    L28:
        r18 = true;
        goto L29
    L32:
        return r14;
    L12:
        if (r9.length >= 1) goto L14;
        goto L13
    }
}
