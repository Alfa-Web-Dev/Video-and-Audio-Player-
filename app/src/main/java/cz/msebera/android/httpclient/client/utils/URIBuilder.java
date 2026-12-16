package cz.msebera.android.httpclient.client.utils;

import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.NameValuePair;
import cz.msebera.android.httpclient.conn.util.InetAddressUtils;
import cz.msebera.android.httpclient.message.BasicNameValuePair;
import cz.msebera.android.httpclient.util.TextUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class URIBuilder {
    private Charset charset;
    private String encodedAuthority;
    private String encodedFragment;
    private String encodedPath;
    private String encodedQuery;
    private String encodedSchemeSpecificPart;
    private String encodedUserInfo;
    private String fragment;
    private String host;
    private List<String> pathSegments;
    private int port;

    /* JADX INFO: renamed from: query, reason: collision with root package name */
    private String f81516query;
    private List<NameValuePair> queryParams;
    private String scheme;
    private String userInfo;

    public URIBuilder() {
        this.port = -1;
    }

    private String buildString() {
        StringBuilder r3 = new StringBuilder();
        String r4 = this.scheme;
        if (r4 == null) goto L5;
        r3.append(r4);
        r3.append(':');
    L5:
        String r5 = this.encodedSchemeSpecificPart;
        if (r5 == null) goto L9;
        r3.append(r5);
    L48:
        if (this.encodedFragment == null) goto L51;
        r3.append("#");
        r3.append(this.encodedFragment);
    L54:
        return r3.toString();
    L51:
        if (this.fragment == null) goto L54;
        r3.append("#");
        r3.append(encodeUric(this.fragment));
        goto L54
    L9:
        if (this.encodedAuthority == null) goto L12;
        r3.append("//");
        r3.append(this.encodedAuthority);
    L26:
        String r6 = this.encodedPath;
        if (r6 != null) goto L29;
        List<String> r7 = this.pathSegments;
        if (r7 == null) goto L37;
        r3.append(encodePath(r7));
    L37:
        if (this.encodedQuery == null) goto L39;
        r3.append("?");
        r3.append(this.encodedQuery);
        goto L48
    L39:
        List<NameValuePair> r8 = this.queryParams;
        if (r8 == null) goto L45;
        if (r8.isEmpty() == true) goto L45;
        r3.append("?");
        r3.append(encodeUrlForm(this.queryParams));
    L45:
        if (this.f81516query == null) goto L48;
        r3.append("?");
        r3.append(encodeUric(this.f81516query));
        goto L48
    L29:
        if (r3.length() != 0) goto L31;
        boolean r9 = true;
    L32:
        r3.append(normalizePath(r6, r9));
        goto L37
    L31:
        r9 = false;
        goto L32
    L12:
        if (this.host == null) goto L26;
        r3.append("//");
        String r10 = this.encodedUserInfo;
        if (r10 == null) goto L16;
        r3.append(r10);
        r3.append("@");
    L20:
        if (InetAddressUtils.isIPv6Address(this.host) == false) goto L22;
        r3.append("[");
        r3.append(this.host);
        r3.append("]");
    L24:
        if (this.port < 0) goto L26;
        r3.append(":");
        r3.append(this.port);
        goto L26
    L22:
        r3.append(this.host);
        goto L24
    L16:
        String r11 = this.userInfo;
        if (r11 == null) goto L20;
        r3.append(encodeUserInfo(r11));
        r3.append("@");
        goto L20
    }

    private void digestURI(URI r3) {
        this.scheme = r3.getScheme();
        this.encodedSchemeSpecificPart = r3.getRawSchemeSpecificPart();
        this.encodedAuthority = r3.getRawAuthority();
        this.host = r3.getHost();
        this.port = r3.getPort();
        this.encodedUserInfo = r3.getRawUserInfo();
        this.userInfo = r3.getUserInfo();
        this.encodedPath = r3.getRawPath();
        String r4 = r3.getRawPath();
        Charset r5 = this.charset;
        if (r5 != null) goto L6;
        r5 = Consts.UTF_8;
    L6:
        this.pathSegments = parsePath(r4, r5);
        this.encodedQuery = r3.getRawQuery();
        String r6 = r3.getRawQuery();
        Charset r7 = this.charset;
        if (r7 != null) goto L10;
        r7 = Consts.UTF_8;
    L10:
        this.queryParams = parseQuery(r6, r7);
        this.encodedFragment = r3.getRawFragment();
        this.fragment = r3.getFragment();
    }

    private String encodePath(List<String> r3) {
        Charset r4 = this.charset;
        if (r4 != null) goto L7;
        r4 = Consts.UTF_8;
    L7:
        return URLEncodedUtils.formatSegments(r3, r4);
    }

    private String encodeUric(String r3) {
        Charset r4 = this.charset;
        if (r4 != null) goto L7;
        r4 = Consts.UTF_8;
    L7:
        return URLEncodedUtils.encUric(r3, r4);
    }

    private String encodeUrlForm(List<NameValuePair> r3) {
        Charset r4 = this.charset;
        if (r4 != null) goto L7;
        r4 = Consts.UTF_8;
    L7:
        return URLEncodedUtils.format(r3, r4);
    }

    private String encodeUserInfo(String r3) {
        Charset r4 = this.charset;
        if (r4 != null) goto L7;
        r4 = Consts.UTF_8;
    L7:
        return URLEncodedUtils.encUserInfo(r3, r4);
    }

    private static String normalizePath(String r3, boolean r4) {
        if (TextUtils.isBlank(r3) == false) goto L6;
        return "";
    L6:
        if (r4 == false) goto L8;
        return r3;
    L8:
        if (r3.startsWith("/") == false) goto L10;
        return r3;
    L10:
        return "/" + r3;
    }

    private List<String> parsePath(String r3, Charset r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.isEmpty() == false) goto L6;
        return null;
    L6:
        return URLEncodedUtils.parsePathSegments(r3, r4);
    }

    private List<NameValuePair> parseQuery(String r3, Charset r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.isEmpty() == false) goto L6;
        return null;
    L6:
        return URLEncodedUtils.parse(r3, r4);
    }

    public URIBuilder addParameter(String r3, String r4) {
        if (this.queryParams != null) goto L5;
        this.queryParams = new ArrayList();
    L5:
        this.queryParams.add(new BasicNameValuePair(r3, r4));
        this.encodedQuery = null;
        this.encodedSchemeSpecificPart = null;
        this.f81516query = null;
        return this;
    }

    public URIBuilder addParameters(List<NameValuePair> r3) {
        if (this.queryParams != null) goto L5;
        this.queryParams = new ArrayList();
    L5:
        this.queryParams.addAll(r3);
        this.encodedQuery = null;
        this.encodedSchemeSpecificPart = null;
        this.f81516query = null;
        return this;
    }

    public URI build() throws URISyntaxException {
        return new URI(buildString());
    }

    public URIBuilder clearParameters() {
        this.queryParams = null;
        this.encodedQuery = null;
        this.encodedSchemeSpecificPart = null;
        return this;
    }

    public Charset getCharset() {
        return this.charset;
    }

    public String getFragment() {
        return this.fragment;
    }

    public String getHost() {
        return this.host;
    }

    public String getPath() {
        if (this.pathSegments != null) goto L6;
        return null;
    L6:
        StringBuilder r3 = new StringBuilder();
        Iterator<String> r4 = this.pathSegments.iterator();
    L8:
        if (r4.hasNext() == false) goto L11;
        String r5 = r4.next();
        r3.append('/');
        r3.append(r5);
        goto L8
    L11:
        return r3.toString();
    }

    public List<String> getPathSegments() {
        if (this.pathSegments == null) goto L7;
        return new ArrayList(this.pathSegments);
    L7:
        return Collections.EMPTY_LIST;
    }

    public int getPort() {
        return this.port;
    }

    public List<NameValuePair> getQueryParams() {
        if (this.queryParams == null) goto L7;
        return new ArrayList(this.queryParams);
    L7:
        return Collections.EMPTY_LIST;
    }

    public String getScheme() {
        return this.scheme;
    }

    public String getUserInfo() {
        return this.userInfo;
    }

    public boolean isAbsolute() {
        if (this.scheme == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isOpaque() {
        return isPathEmpty();
    }

    public boolean isPathEmpty() {
        List<String> r3 = this.pathSegments;
        if (r3 == null) goto L7;
        if (r3.isEmpty() == true) goto L7;
        return false;
    L7:
        if (this.encodedPath != null) goto L12;
        return true;
    L12:
        return false;
    }

    public boolean isQueryEmpty() {
        List<NameValuePair> r3 = this.queryParams;
        if (r3 == null) goto L7;
        if (r3.isEmpty() == true) goto L7;
        return false;
    L7:
        if (this.encodedQuery != null) goto L12;
        return true;
    L12:
        return false;
    }

    public URIBuilder removeQuery() {
        this.queryParams = null;
        this.f81516query = null;
        this.encodedQuery = null;
        this.encodedSchemeSpecificPart = null;
        return this;
    }

    public URIBuilder setCharset(Charset r3) {
        this.charset = r3;
        return this;
    }

    public URIBuilder setCustomQuery(String r3) {
        this.f81516query = r3;
        this.encodedQuery = null;
        this.encodedSchemeSpecificPart = null;
        this.queryParams = null;
        return this;
    }

    public URIBuilder setFragment(String r3) {
        this.fragment = r3;
        this.encodedFragment = null;
        return this;
    }

    public URIBuilder setHost(String r3) {
        this.host = r3;
        this.encodedSchemeSpecificPart = null;
        this.encodedAuthority = null;
        return this;
    }

    public URIBuilder setParameter(String r3, String r4) {
        if (this.queryParams != null) goto L6;
        this.queryParams = new ArrayList();
    L6:
        if (this.queryParams.isEmpty() == true) goto L13;
        Iterator<NameValuePair> r5 = this.queryParams.iterator();
    L9:
        if (r5.hasNext() == false) goto L13;
        if (r5.next().getName().equals(r3) == false) goto L9;
        r5.remove();
    L13:
        this.queryParams.add(new BasicNameValuePair(r3, r4));
        this.encodedQuery = null;
        this.encodedSchemeSpecificPart = null;
        this.f81516query = null;
        return this;
    }

    public URIBuilder setParameters(List<NameValuePair> r3) {
        List<NameValuePair> r4 = this.queryParams;
        if (r4 != null) goto L5;
        this.queryParams = new ArrayList();
    L6:
        this.queryParams.addAll(r3);
        this.encodedQuery = null;
        this.encodedSchemeSpecificPart = null;
        this.f81516query = null;
        return this;
    L5:
        r4.clear();
        goto L6
    }

    public URIBuilder setPath(String r3) {
        if (r3 == null) goto L4;
        List<String> r4 = URLEncodedUtils.splitPathSegments(r3);
    L6:
        return setPathSegments(r4);
    L4:
        r4 = null;
        goto L6
    }

    public URIBuilder setPathSegments(String... r3) {
        if (r3.length <= 0) goto L5;
        List<String> r4 = Arrays.asList(r3);
    L6:
        this.pathSegments = r4;
        this.encodedSchemeSpecificPart = null;
        this.encodedPath = null;
        return this;
    L5:
        r4 = null;
        goto L6
    }

    public URIBuilder setPort(int r3) {
        if (r3 >= 0) goto L4;
        r3 = -1;
    L4:
        this.port = r3;
        this.encodedSchemeSpecificPart = null;
        this.encodedAuthority = null;
        return this;
    }

    @Deprecated
    public URIBuilder setQuery(String r3) {
        Charset r4 = this.charset;
        if (r4 != null) goto L6;
        r4 = Consts.UTF_8;
    L6:
        this.queryParams = parseQuery(r3, r4);
        this.f81516query = null;
        this.encodedQuery = null;
        this.encodedSchemeSpecificPart = null;
        return this;
    }

    public URIBuilder setScheme(String r3) {
        this.scheme = r3;
        return this;
    }

    public URIBuilder setUserInfo(String r3) {
        this.userInfo = r3;
        this.encodedSchemeSpecificPart = null;
        this.encodedAuthority = null;
        this.encodedUserInfo = null;
        return this;
    }

    public String toString() {
        return buildString();
    }

    public URIBuilder(String r3) throws URISyntaxException {
        digestURI(new URI(r3));
    }

    public URIBuilder setPathSegments(List<String> r3) {
        if (r3 != null) goto L5;
    L7:
        ArrayList r4 = null;
    L8:
        this.pathSegments = r4;
        this.encodedSchemeSpecificPart = null;
        this.encodedPath = null;
        return this;
    L5:
        if (r3.size() <= 0) goto L7;
        r4 = new ArrayList(r3);
        goto L8
    }

    public URIBuilder(URI r3) {
        digestURI(r3);
    }

    public URIBuilder setUserInfo(String r3, String r4) {
        return setUserInfo(r3 + ':' + r4);
    }

    public URIBuilder setParameters(NameValuePair... r5) {
        List<NameValuePair> r3 = this.queryParams;
        if (r3 != null) goto L5;
        this.queryParams = new ArrayList();
    L6:
        int r4 = r5.length;
        int r6 = 0;
    L7:
        if (r6 >= r4) goto L9;
        NameValuePair r7 = r5[r6];
        this.queryParams.add(r7);
        r6 = r6 + 1;
        goto L7
    L9:
        this.encodedQuery = null;
        this.encodedSchemeSpecificPart = null;
        this.f81516query = null;
        return this;
    L5:
        r3.clear();
        goto L6
    }
}
