package cz.msebera.android.httpclient.client.utils;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.conn.routing.RouteInfo;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.TextUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public class URIUtils {
    public static final EnumSet<UriFlag> DROP_FRAGMENT = null;
    public static final EnumSet<UriFlag> DROP_FRAGMENT_AND_NORMALIZE = null;
    public static final EnumSet<UriFlag> NORMALIZE = null;
    public static final EnumSet<UriFlag> NO_FLAGS = null;

    public static final enum UriFlag extends Enum<UriFlag> {
        private static final /* synthetic */ UriFlag[] $VALUES = null;
        public static final UriFlag DROP_FRAGMENT = null;
        public static final UriFlag NORMALIZE = null;

        static {
            UriFlag r3 = new UriFlag("DROP_FRAGMENT", 0);
            DROP_FRAGMENT = r3;
            UriFlag r4 = new UriFlag("NORMALIZE", 1);
            NORMALIZE = r4;
            $VALUES = new UriFlag[]{r3, r4};
        }

        private UriFlag(String r3, int r4) {
            super(r3, r4);
        }

        public static UriFlag valueOf(String r3) {
            return (UriFlag) Enum.valueOf(UriFlag.class, r3);
        }

        public static UriFlag[] values() {
            return (UriFlag[]) $VALUES.clone();
        }
    }

    static {
        NO_FLAGS = EnumSet.noneOf(UriFlag.class);
        UriFlag r3 = UriFlag.DROP_FRAGMENT;
        DROP_FRAGMENT = EnumSet.of(r3);
        UriFlag r4 = UriFlag.NORMALIZE;
        NORMALIZE = EnumSet.of(r4);
        DROP_FRAGMENT_AND_NORMALIZE = EnumSet.of(r3, r4);
    }

    private URIUtils() {
    }

    @Deprecated
    public static URI createURI(String r3, String r4, int r5, String r6, String r7, String r8) throws URISyntaxException {
        StringBuilder r9 = new StringBuilder();
        if (r4 == null) goto L9;
        if (r3 == null) goto L6;
        r9.append(r3);
        r9.append("://");
    L6:
        r9.append(r4);
        if (r5 <= 0) goto L9;
        r9.append(':');
        r9.append(r5);
    L9:
        if (r6 != null) goto L11;
    L12:
        r9.append('/');
    L13:
        if (r6 == null) goto L15;
        r9.append(r6);
    L15:
        if (r7 == null) goto L17;
        r9.append('?');
        r9.append(r7);
    L17:
        if (r8 == null) goto L20;
        r9.append('#');
        r9.append(r8);
    L20:
        return new URI(r9.toString());
    L11:
        if (r6.startsWith("/") == true) goto L13;
        goto L12
    }

    public static HttpHost extractHost(URI r9) {
        if (r9 != null) goto L6;
        return null;
    L6:
        if (r9.isAbsolute() == false) goto L43;
        int r3 = r9.getPort();
        String r4 = r9.getHost();
        if (r4 != null) goto L30;
        r4 = r9.getAuthority();
        if (r4 == null) goto L30;
        int r5 = r4.indexOf(64);
        if (r5 < 0) goto L17;
        int r6 = r5 + 1;
        if (r4.length() <= r6) goto L16;
        r4 = r4.substring(r6);
        goto L17
    L16:
        r4 = null;
    L17:
        if (r4 == null) goto L30;
        int r7 = r4.indexOf(58);
        if (r7 < 0) goto L30;
        int r8 = r7 + 1;
        int r10 = r8;
        int r11 = 0;
    L22:
        if (r10 >= r4.length()) goto L26;
        if (Character.isDigit(r4.charAt(r10)) == false) goto L26;
        r11 = r11 + 1;
        r10 = r10 + 1;
    L26:
        if (r11 > 0) goto L39;
    L29:
        r4 = r4.substring(0, r7);
        goto L30
    L39:
        r3 = Integer.parseInt(r4.substring(r8, r11 + r8));     // Catch: NumberFormatException -> L35
    L30:
        String r12 = r9.getScheme();
        if (TextUtils.isBlank(r4) == true) goto L44;
        return new HttpHost(r4, r3, r12);
    L45:
        return null;
    L44:
        return null;
    L43:
        return null;
    }

    public static URI normalizeSyntax(URI r4) throws URISyntaxException {
        if (r4.isOpaque() == false) goto L5;
        return r4;
    L5:
        if (r4.getAuthority() == null) goto L41;
        URIBuilder r3 = new URIBuilder(r4);
        List<String> r5 = r3.getPathSegments();
        Stack r6 = new Stack();
        Iterator<String> r7 = r5.iterator();
    L9:
        if (r7.hasNext() == false) goto L20;
        String r8 = r7.next();
        if (".".equals(r8) == true) goto L9;
        if ("..".equals(r8) == true) goto L16;
        r6.push(r8);
        goto L9
    L16:
        if (r6.isEmpty() == true) goto L9;
        r6.pop();
        goto L9
    L20:
        if (r6.size() != 0) goto L22;
        r6.add("");
    L22:
        r3.setPathSegments(r6);
        if (r3.getScheme() == null) goto L26;
        r3.setScheme(r3.getScheme().toLowerCase(Locale.ROOT));
    L26:
        if (r3.getHost() == null) goto L29;
        r3.setHost(r3.getHost().toLowerCase(Locale.ROOT));
    L29:
        return r3.build();
    L41:
        return r4;
    }

    public static URI resolve(URI r3, String r4) {
        return resolve(r3, URI.create(r4));
    }

    @Deprecated
    public static URI rewriteURI(URI r3, HttpHost r4, boolean r5) throws URISyntaxException {
        if (r5 == false) goto L4;
        EnumSet<UriFlag> r6 = DROP_FRAGMENT;
    L6:
        return rewriteURI(r3, r4, r6);
    L4:
        r6 = NO_FLAGS;
        goto L6
    }

    public static URI rewriteURIForRoute(URI r3, RouteInfo r4) throws URISyntaxException {
        return rewriteURIForRoute(r3, r4, true);
    }

    public static URI resolve(URI r3, URI r4) {
        Args.notNull(r3, "Base URI");
        Args.notNull(r4, "Reference URI");
        String r5 = r4.toASCIIString();
        if (r5.startsWith("?") == false) goto L10;
        String r6 = r3.toASCIIString();
        int r7 = r6.indexOf(63);
        if (r7 <= (-1)) goto L8;
        r6 = r6.substring(0, r7);
    L8:
        return URI.create(r6 + r5);
    L10:
        if (r5.isEmpty() == false) goto L12;
        String r8 = r3.resolve(URI.create("#")).toASCIIString();
        URI r9 = URI.create(r8.substring(0, r8.indexOf(35)));
    L18:
        return normalizeSyntax(r9);
    L15:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L12:
        r9 = r3.resolve(r4);
        goto L18
    }

    public static URI rewriteURI(URI r3, HttpHost r4, EnumSet<UriFlag> r5) throws URISyntaxException {
        Args.notNull(r3, "URI");
        Args.notNull(r5, "URI flags");
        if (r3.isOpaque() == false) goto L5;
        return r3;
    L5:
        URIBuilder r6 = new URIBuilder(r3);
        if (r4 == null) goto L8;
        r6.setScheme(r4.getSchemeName());
        r6.setHost(r4.getHostName());
        r6.setPort(r4.getPort());
    L10:
        if (r5.contains(UriFlag.DROP_FRAGMENT) == false) goto L13;
        r6.setFragment(null);
    L13:
        if (r5.contains(UriFlag.NORMALIZE) == false) goto L24;
        ArrayList r7 = new ArrayList(r6.getPathSegments());
        Iterator<String> r8 = r7.iterator();
    L16:
        if (r8.hasNext() == false) goto L22;
        if (r8.next().isEmpty() == false) goto L16;
        if (r8.hasNext() == false) goto L16;
        r8.remove();
        goto L16
    L22:
        r6.setPathSegments(r7);
    L24:
        if (r6.isPathEmpty() == false) goto L27;
        r6.setPathSegments(new String[]{""});
    L27:
        return r6.build();
    L8:
        r6.setScheme(null);
        r6.setHost(null);
        r6.setPort(-1);
        goto L10
    }

    public static URI rewriteURIForRoute(URI r3, RouteInfo r4, boolean r5) throws URISyntaxException {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r4.getProxyHost() == null) goto L20;
        if (r4.isTunnelled() == true) goto L20;
        if (r3.isAbsolute() == true) goto L12;
        HttpHost r6 = r4.getTargetHost();
        if (r5 == false) goto L16;
        EnumSet<UriFlag> r7 = DROP_FRAGMENT_AND_NORMALIZE;
    L18:
        return rewriteURI(r3, r6, r7);
    L16:
        r7 = DROP_FRAGMENT;
        goto L18
    L12:
        return rewriteURI(r3);
    L20:
        if (r3.isAbsolute() == false) goto L27;
        if (r5 == false) goto L23;
        EnumSet<UriFlag> r8 = DROP_FRAGMENT_AND_NORMALIZE;
    L25:
        return rewriteURI(r3, null, r8);
    L23:
        r8 = DROP_FRAGMENT;
        goto L25
    L27:
        return rewriteURI(r3);
    }

    public static URI resolve(URI r3, HttpHost r4, List<URI> r5) throws URISyntaxException {
        Args.notNull(r3, "Request URI");
        if (r5 != null) goto L5;
    L12:
        URIBuilder r6 = new URIBuilder(r3);
    L14:
        if (r6.getFragment() != null) goto L16;
        r6.setFragment(r3.getFragment());
    L16:
        if (r4 == null) goto L21;
        if (r6.isAbsolute() == true) goto L21;
        r6.setScheme(r4.getSchemeName());
        r6.setHost(r4.getHostName());
        r6.setPort(r4.getPort());
    L21:
        return r6.build();
    L5:
        if (r5.isEmpty() == true) goto L12;
        r6 = new URIBuilder(r5.get(r5.size() - 1));
        String r7 = r6.getFragment();
        int r8 = r5.size() - 1;
    L8:
        if (r7 != null) goto L11;
        if (r8 < 0) goto L11;
        r7 = r5.get(r8).getFragment();
        r8 = r8 - 1;
    L11:
        r6.setFragment(r7);
        goto L14
    }

    public static URI rewriteURI(URI r3, HttpHost r4) throws URISyntaxException {
        return rewriteURI(r3, r4, NORMALIZE);
    }

    public static URI rewriteURI(URI r3) throws URISyntaxException {
        Args.notNull(r3, "URI");
        if (r3.isOpaque() == false) goto L5;
        return r3;
    L5:
        URIBuilder r4 = new URIBuilder(r3);
        if (r4.getUserInfo() == null) goto L9;
        r4.setUserInfo(null);
    L9:
        if (r4.getPathSegments().isEmpty() == false) goto L12;
        r4.setPathSegments(new String[]{""});
    L12:
        if (TextUtils.isEmpty(r4.getPath()) == false) goto L15;
        r4.setPath("/");
    L15:
        if (r4.getHost() == null) goto L17;
        r4.setHost(r4.getHost().toLowerCase(Locale.ROOT));
    L17:
        r4.setFragment(null);
        return r4.build();
    }
}
