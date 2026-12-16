package fi.iki.elonen;

import androidx.browser.trusted.sharing.ShareTarget;
import com.loopj.android.http.AsyncHttpClient;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import cz.msebera.android.httpclient.client.methods.HttpPatch;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;

/* JADX INFO: loaded from: classes6.dex */
public abstract class NanoHTTPD {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f81683h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f81684i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f81685j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Logger f81686k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f81688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile ServerSocket f81689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServerSocketFactory f81690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Thread f81691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected AsyncRunner f81692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TempFileManagerFactory f81693g;

    /* JADX INFO: renamed from: fi.iki.elonen.NanoHTTPD$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface AsyncRunner {
        void a();

        void b(ClientHandler r3);

        void c(ClientHandler r3);
    }

    public class ClientHandler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f81694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Socket f81695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ NanoHTTPD f81696c;

        public ClientHandler(NanoHTTPD r3, InputStream r4, Socket r5) {
            this.f81696c = r3;
            this.f81694a = r4;
            this.f81695b = r5;
        }

        public void a() {
            NanoHTTPD.a(this.f81694a);
            NanoHTTPD.a(this.f81695b);
        }

        @Override // java.lang.Runnable
        public void run() {
            OutputStream r3 = null;
            OutputStream r6 = this.f81695b.getOutputStream();     // Catch: Throwable -> L16 Exception -> L18
            TempFileManager r4 = NanoHTTPD.b(this.f81696c).create();     // Catch: Throwable -> L9 Exception -> L11
            HTTPSession r5 = new HTTPSession(this.f81696c, r4, this.f81694a, r6, this.f81695b.getInetAddress());     // Catch: Throwable -> L9 Exception -> L11
        L6:
            if (this.f81695b.isClosed() == true) goto L13;
            r5.h();     // Catch: Throwable -> L9 Exception -> L11
        L13:
            NanoHTTPD.a(r6);
        L14:
            NanoHTTPD.a(this.f81694a);
            NanoHTTPD.a(this.f81695b);
            this.f81696c.f81692f.b(this);
            return;
        L11:
            e = e;
            r3 = r6;
        L20:
            if ((e instanceof SocketException) == false) goto L24;
            if ("NanoHttpd Shutdown".equals(e.getMessage()) == false) goto L24;
        L26:
            NanoHTTPD.a(r3);
        L24:
            if ((e instanceof SocketTimeoutException) == true) goto L26;
            NanoHTTPD.c().log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", e);     // Catch: Throwable -> L16
        L9:
            th = th;
            r3 = r6;
        L27:
            NanoHTTPD.a(r3);
            NanoHTTPD.a(this.f81694a);
            NanoHTTPD.a(this.f81695b);
            this.f81696c.f81692f.b(this);
            throw th;
        L18:
            e = e;
        L16:
            th = th;
            goto L27
        }
    }

    protected static class ContentType {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f81697e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Pattern f81698f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Pattern f81699g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f81700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f81701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f81702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f81703d;

        static {
            f81697e = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);
            f81698f = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
            f81699g = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
        }

        public ContentType(String r6) {
            this.f81700a = r6;
            if (r6 == null) goto L5;
            this.f81701b = d(r6, f81697e, "", 1);
            this.f81702c = d(r6, f81698f, null, 2);
        L7:
            if (ShareTarget.ENCODING_TYPE_MULTIPART.equalsIgnoreCase(this.f81701b) == false) goto L10;
            this.f81703d = d(r6, f81699g, null, 2);
            return;
        L10:
            this.f81703d = null;
            return;
        L5:
            this.f81701b = "";
            this.f81702c = "UTF-8";
            goto L7
        }

        private String d(String r3, Pattern r4, String r5, int r6) {
            Matcher r7 = r4.matcher(r3);
            if (r7.find() == true) goto L5;
            return r5;
        L5:
            return r7.group(r6);
        }

        public String a() {
            return this.f81703d;
        }

        public String b() {
            return this.f81701b;
        }

        public String c() {
            return this.f81700a;
        }

        public String e() {
            String r3 = this.f81702c;
            if (r3 != null) goto L6;
            return "US-ASCII";
        L6:
            return r3;
        }

        public boolean f() {
            return ShareTarget.ENCODING_TYPE_MULTIPART.equalsIgnoreCase(this.f81701b);
        }

        public ContentType g() {
            if (this.f81702c == null) goto L5;
            return this;
        L5:
            return new ContentType(this.f81700a + "; charset=UTF-8");
        }
    }

    public static class Cookie {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f81704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f81705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f81706c;

        public String a() {
            return String.format("%s=%s; expires=%s", new Object[]{this.f81704a, this.f81705b, this.f81706c});
        }
    }

    public class CookieHandler implements Iterable<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f81707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList f81708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ NanoHTTPD f81709c;

        public CookieHandler(NanoHTTPD r7, Map r8) {
            this.f81709c = r7;
            this.f81707a = new HashMap();
            this.f81708b = new ArrayList();
            String r9 = (String) r8.get("cookie");
            if (r9 == null) goto L10;
            String[] r10 = r9.split(";");
            int r11 = r10.length;
            int r3 = 0;
        L5:
            if (r3 >= r11) goto L14;
            String[] r4 = r10[r3].trim().split("=");
            if (r4.length != 2) goto L9;
            this.f81707a.put(r4[0], r4[1]);
        L9:
            r3 = r3 + 1;
            goto L5
        L14:
            return;
        }

        public void a(Response r4) {
            Iterator r3 = this.f81708b.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            r4.b("Set-Cookie", ((Cookie) r3.next()).a());
            goto L4
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.f81707a.keySet().iterator();
        }
    }

    public static class DefaultAsyncRunner implements AsyncRunner {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f81710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f81711b;

        public DefaultAsyncRunner() {
            this.f81711b = Collections.synchronizedList(new ArrayList());
        }

        @Override // fi.iki.elonen.NanoHTTPD.AsyncRunner
        public void a() {
            Iterator r3 = new ArrayList(this.f81711b).iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ((ClientHandler) r3.next()).a();
            goto L4
        }

        @Override // fi.iki.elonen.NanoHTTPD.AsyncRunner
        public void b(ClientHandler r3) {
            this.f81711b.remove(r3);
        }

        @Override // fi.iki.elonen.NanoHTTPD.AsyncRunner
        public void c(ClientHandler r5) {
            this.f81710a++;
            Thread r3 = new Thread(r5);
            r3.setDaemon(true);
            r3.setName("NanoHttpd Request Processor (#" + this.f81710a + ")");
            this.f81711b.add(r5);
            r3.start();
        }
    }

    public static class DefaultServerSocketFactory implements ServerSocketFactory {
        public DefaultServerSocketFactory() {
        }

        @Override // fi.iki.elonen.NanoHTTPD.ServerSocketFactory
        public ServerSocket create() {
            return new ServerSocket();
        }
    }

    public static class DefaultTempFile implements TempFile {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f81712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final OutputStream f81713b;

        public DefaultTempFile(File r3) {
            File r4 = File.createTempFile("NanoHTTPD-", "", r3);
            this.f81712a = r4;
            this.f81713b = new FileOutputStream(r4);
        }

        @Override // fi.iki.elonen.NanoHTTPD.TempFile
        public void delete() {
            NanoHTTPD.a(this.f81713b);
            if (this.f81712a.delete() == false) goto L6;
            return;
        L6:
            throw new Exception("could not delete temporary file: " + this.f81712a.getAbsolutePath());
        }

        @Override // fi.iki.elonen.NanoHTTPD.TempFile
        public String getName() {
            return this.f81712a.getAbsolutePath();
        }
    }

    public static class DefaultTempFileManager implements TempFileManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f81714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f81715b;

        public DefaultTempFileManager() {
            File r3 = new File(System.getProperty("java.io.tmpdir"));
            this.f81714a = r3;
            if (r3.exists() == true) goto L5;
            r3.mkdirs();
        L5:
            this.f81715b = new ArrayList();
        }

        @Override // fi.iki.elonen.NanoHTTPD.TempFileManager
        public TempFile a(String r3) {
            DefaultTempFile r4 = new DefaultTempFile(this.f81714a);
            this.f81715b.add(r4);
            return r4;
        }

        @Override // fi.iki.elonen.NanoHTTPD.TempFileManager
        public void clear() {
            Iterator r3 = this.f81715b.iterator();
        L4:
            if (r3.hasNext() == false) goto L10;
            ((TempFile) r3.next()).delete();     // Catch: Exception -> L8
        L8:
            e = move-exception;
            NanoHTTPD.c().log(Level.WARNING, "could not delete file ", e);
            goto L4
        L10:
            this.f81715b.clear();
        }
    }

    private class DefaultTempFileManagerFactory implements TempFileManagerFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NanoHTTPD f81716a;

        private DefaultTempFileManagerFactory(NanoHTTPD r3) {
            this.f81716a = r3;
        }

        @Override // fi.iki.elonen.NanoHTTPD.TempFileManagerFactory
        public TempFileManager create() {
            return new DefaultTempFileManager();
        }

        /* synthetic */ DefaultTempFileManagerFactory(NanoHTTPD r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    protected class HTTPSession implements IHTTPSession {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TempFileManager f81717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final OutputStream f81718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final BufferedInputStream f81719c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f81720d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f81721e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f81722f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Method f81723g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Map f81724h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Map f81725i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private CookieHandler f81726j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f81727k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f81728l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f81729m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f81730n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ NanoHTTPD f81731o;

        public HTTPSession(NanoHTTPD r3, TempFileManager r4, InputStream r5, OutputStream r6, InetAddress r7) {
            this.f81731o = r3;
            this.f81717a = r4;
            this.f81719c = new BufferedInputStream(r5, 8192);
            this.f81718b = r6;
            if (r7.isLoopbackAddress() == false) goto L5;
        L8:
            String r8 = "127.0.0.1";
        L9:
            this.f81728l = r8;
            if (r7.isLoopbackAddress() == false) goto L12;
        L15:
            String r9 = "localhost";
        L16:
            this.f81729m = r9;
            this.f81725i = new HashMap();
            return;
        L12:
            if (r7.isAnyLocalAddress() == true) goto L15;
            r9 = r7.getHostName().toString();
            goto L16
        L5:
            if (r7.isAnyLocalAddress() == true) goto L8;
            r8 = r7.getHostAddress().toString();
            goto L9
        }

        private void e(BufferedReader r6, Map r7, Map r8, Map r9) {
            String r3 = r6.readLine();     // Catch: IOException -> L12
            if (r3 != null) goto L5;
            return;
        L5:
            StringTokenizer r4 = new StringTokenizer(r3);     // Catch: IOException -> L12
            if (r4.hasMoreTokens() == false) goto L32;
            r7.put("method", r4.nextToken());     // Catch: IOException -> L12
            if (r4.hasMoreTokens() == false) goto L30;
            String r5 = r4.nextToken();     // Catch: IOException -> L12
            int r10 = r5.indexOf(63);     // Catch: IOException -> L12
            if (r10 < 0) goto L14;
            g(r5.substring(r10 + 1), r8);     // Catch: IOException -> L12
            String r11 = NanoHTTPD.l(r5.substring(0, r10));     // Catch: IOException -> L12
        L16:
            if (r4.hasMoreTokens() == false) goto L18;
            this.f81730n = r4.nextToken();     // Catch: IOException -> L12
        L19:
            String r12 = r6.readLine();     // Catch: IOException -> L12
        L20:
            if (r12 == null) goto L27;
            if (r12.trim().isEmpty() == true) goto L27;
            int r13 = r12.indexOf(58);     // Catch: IOException -> L12
            if (r13 < 0) goto L26;
            r9.put(r12.substring(0, r13).trim().toLowerCase(Locale.US), r12.substring(r13 + 1).trim());     // Catch: IOException -> L12
        L26:
            r12 = r6.readLine();     // Catch: IOException -> L12
        L27:
            r7.put("uri", r11);     // Catch: IOException -> L12
            return;
        L18:
            this.f81730n = "HTTP/1.1";     // Catch: IOException -> L12
            NanoHTTPD.c().log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");     // Catch: IOException -> L12
            goto L19
        L14:
            r11 = NanoHTTPD.l(r5);     // Catch: IOException -> L12
            goto L16
        L30:
            throw new ResponseException(Response.Status.f81772o, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");     // Catch: IOException -> L12
        L32:
            throw new ResponseException(Response.Status.f81772o, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");     // Catch: IOException -> L12
        L12:
            e = move-exception;
            throw new ResponseException(Response.Status.E, "SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
        }

        private void f(ContentType r21, ByteBuffer r22, Map r23, Map r24) {
            int[] r4 = k(r22, r21.a().getBytes());     // Catch: Exception -> L11 ResponseException -> L13
            int r6 = 2;
            if (r4.length < 2) goto L73;
            int r5 = 1024;
            byte[] r7 = new byte[1024];     // Catch: Exception -> L11 ResponseException -> L13
            int r8 = 0;
            int r9 = 0;
            int r10 = 0;
        L6:
            int r12 = 1;
            if (r9 >= (r4.length - 1)) goto L71;
            r22.position(r4[r9]);     // Catch: Exception -> L11 ResponseException -> L13
            if (r22.remaining() >= r5) goto L15;
            int r11 = r22.remaining();     // Catch: Exception -> L11 ResponseException -> L13
        L16:
            r22.get(r7, r8, r11);     // Catch: Exception -> L11 ResponseException -> L13
            BufferedReader r13 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(r7, r8, r11), Charset.forName(r21.e())), r11);     // Catch: Exception -> L11 ResponseException -> L13
            String r14 = r13.readLine();     // Catch: Exception -> L11 ResponseException -> L13
            if (r14 == null) goto L70;
            if (r14.contains(r21.a()) == false) goto L70;
            String r15 = r13.readLine();     // Catch: Exception -> L11 ResponseException -> L13
            String r16 = null;
            int r17 = r6;
            String r18 = null;
            String r19 = null;
        L21:
            if (r15 == null) goto L46;
            if (r15.trim().length() <= 0) goto L46;
            Matcher r20 = NanoHTTPD.d().matcher(r15);     // Catch: Exception -> L11 ResponseException -> L13
            if (r20.matches() == false) goto L41;
            Matcher r25 = NanoHTTPD.e().matcher(r20.group(r6));     // Catch: Exception -> L11 ResponseException -> L13
        L28:
            if (r25.find() == false) goto L41;
            String r26 = r25.group(r12);     // Catch: Exception -> L11 ResponseException -> L13
            if ("name".equalsIgnoreCase(r26) == false) goto L33;
            r16 = r25.group(2);     // Catch: Exception -> L11 ResponseException -> L13
        L40:
            r12 = 1;
            goto L28
        L33:
            if ("filename".equalsIgnoreCase(r26) == false) goto L40;
            String r27 = r25.group(2);     // Catch: Exception -> L11 ResponseException -> L13
            if (r27.isEmpty() == true) goto L38;
            if (r10 <= 0) goto L39;
            StringBuilder r110 = new StringBuilder();     // Catch: Exception -> L11 ResponseException -> L13
            r110.append(r16);     // Catch: Exception -> L11 ResponseException -> L13
            r110.append(String.valueOf(r10));     // Catch: Exception -> L11 ResponseException -> L13
            r16 = r110.toString();     // Catch: Exception -> L11 ResponseException -> L13
            r10 = r10 + 1;     // Catch: Exception -> L11 ResponseException -> L13
            goto L38
        L39:
            r10 = r10 + 1;     // Catch: Exception -> L11 ResponseException -> L13
        L38:
            r18 = r27;
        L41:
            Matcher r28 = NanoHTTPD.f().matcher(r15);     // Catch: Exception -> L11 ResponseException -> L13
            if (r28.matches() == false) goto L44;
            int r111 = 2;
            r19 = r28.group(2).trim();     // Catch: Exception -> L11 ResponseException -> L13
        L45:
            r15 = r13.readLine();     // Catch: Exception -> L11 ResponseException -> L13
            r17 = r17 + 1;     // Catch: Exception -> L11 ResponseException -> L13
            r6 = r111;
            r12 = 1;
            goto L21
        L44:
            r111 = 2;
        L46:
            int r112 = r6;
            int r29 = 0;
        L47:
            int r30 = r17 - 1;     // Catch: Exception -> L11 ResponseException -> L13
            if (r17 <= 0) goto L51;
            r29 = n(r7, r29);     // Catch: Exception -> L11 ResponseException -> L13
            r17 = r30;
            goto L47
        L51:
            if (r29 >= (r11 - 4)) goto L68;
            int r31 = r4[r9] + r29;     // Catch: Exception -> L11 ResponseException -> L13
            r9 = r9 + 1;     // Catch: Exception -> L11 ResponseException -> L13
            int r32 = r4[r9] - 4;     // Catch: Exception -> L11 ResponseException -> L13
            r22.position(r31);     // Catch: Exception -> L11 ResponseException -> L13
            List r33 = (List) r23.get(r16);     // Catch: Exception -> L11 ResponseException -> L13
            if (r33 != null) goto L55;
            r33 = new ArrayList();     // Catch: Exception -> L11 ResponseException -> L13
            r23.put(r16, r33);     // Catch: Exception -> L11 ResponseException -> L13
        L55:
            if (r19 != null) goto L57;
            byte[] r34 = new byte[r32 - r31];     // Catch: Exception -> L11 ResponseException -> L13
            r22.get(r34);     // Catch: Exception -> L11 ResponseException -> L13
            r33.add(new String(r34, r21.e()));     // Catch: Exception -> L11 ResponseException -> L13
        L66:
            r6 = r112;
            r5 = 1024;
            r8 = 0;
            goto L6
        L57:
            String r35 = m(r22, r31, r32 - r31, r18);     // Catch: Exception -> L11 ResponseException -> L13
            if (r24.containsKey(r16) == true) goto L60;
            r24.put(r16, r35);     // Catch: Exception -> L11 ResponseException -> L13
        L65:
            r33.add(r18);     // Catch: Exception -> L11 ResponseException -> L13
            goto L66
        L60:
            int r36 = r112;
        L62:
            if (r24.containsKey(r16 + r36) == false) goto L64;
            r36 = r36 + 1;     // Catch: Exception -> L11 ResponseException -> L13
            goto L62
        L64:
            r24.put(r16 + r36, r35);     // Catch: Exception -> L11 ResponseException -> L13
            goto L65
        L68:
            throw new ResponseException(Response.Status.E, "Multipart header size exceeds MAX_HEADER_SIZE.");     // Catch: Exception -> L11 ResponseException -> L13
        L70:
            throw new ResponseException(Response.Status.f81772o, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");     // Catch: Exception -> L11 ResponseException -> L13
        L15:
            r11 = r5;
            goto L16
        L71:
            return;
        L73:
            throw new ResponseException(Response.Status.f81772o, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");     // Catch: Exception -> L11 ResponseException -> L13
        L13:
            e = move-exception;
            throw e;
        L11:
            e = move-exception;
            throw new ResponseException(Response.Status.E, e.toString());
        }

        private void g(String r5, Map r6) {
            if (r5 != null) goto L6;
            this.f81727k = "";
            return;
        L6:
            this.f81727k = r5;
            StringTokenizer r3 = new StringTokenizer(r5, "&");
        L8:
            if (r3.hasMoreTokens() == false) goto L17;
            String r7 = r3.nextToken();
            int r4 = r7.indexOf(61);
            if (r4 < 0) goto L12;
            String r8 = NanoHTTPD.l(r7.substring(0, r4)).trim();
            String r9 = NanoHTTPD.l(r7.substring(r4 + 1));
        L13:
            List r10 = (List) r6.get(r8);
            if (r10 != null) goto L16;
            r10 = new ArrayList();
            r6.put(r8, r10);
        L16:
            r10.add(r9);
            goto L8
        L12:
            r8 = NanoHTTPD.l(r7).trim();
            r9 = "";
            goto L13
        }

        private int i(byte[] r9, int r10) {
            int r3 = 0;
        L3:
            int r4 = r3 + 1;
            if (r4 >= r10) goto L23;
            byte r5 = r9[r3];
            if (r5 == 13) goto L8;
        L17:
            if (r5 != 10) goto L22;
            if (r9[r4] != 10) goto L22;
            return r3 + 2;
        L22:
            r3 = r4;
            goto L3
        L8:
            if (r9[r4] != 10) goto L17;
            int r6 = r3 + 3;
            if (r6 >= r10) goto L17;
            if (r9[r3 + 2] != 13) goto L17;
            if (r9[r6] != 10) goto L17;
            return r3 + 4;
        L23:
            return 0;
        }

        private int[] k(ByteBuffer r11, byte[] r12) {
            int[] r3 = new int[0];
            if (r11.remaining() >= r12.length) goto L5;
            return r3;
        L5:
            int r4 = r12.length + 4096;
            byte[] r5 = new byte[r4];
            if (r11.remaining() >= r4) goto L8;
            int r6 = r11.remaining();
        L9:
            r11.get(r5, 0, r6);
            int r7 = r6 - r12.length;
            int r8 = 0;
        L10:
            int r9 = 0;
        L11:
            if (r9 >= r7) goto L23;
            int r10 = 0;
        L14:
            if (r10 >= r12.length) goto L22;
            if (r5[r9 + r10] != r12[r10]) goto L22;
            if (r10 != (r12.length - 1)) goto L21;
            int[] r13 = new int[r3.length + 1];
            System.arraycopy(r3, 0, r13, 0, r3.length);
            r13[r3.length] = r8 + r9;
            r3 = r13;
        L21:
            r10 = r10 + 1;
        L22:
            r9 = r9 + 1;
            goto L11
        L23:
            r8 = r8 + r7;
            System.arraycopy(r5, r4 - r12.length, r5, 0, r12.length);
            r7 = r4 - r12.length;
            if (r11.remaining() >= r7) goto L26;
            r7 = r11.remaining();
        L26:
            r11.get(r5, r12.length, r7);
            if (r7 > 0) goto L10;
            return r3;
        L8:
            r6 = r4;
            goto L9
        }

        private RandomAccessFile l() {
            return new RandomAccessFile(this.f81717a.a(null).getName(), "rw");
        L4:
            e = move-exception;
            throw new Error(e);
        }

        private String m(ByteBuffer r4, int r5, int r6, String r7) {
            if (r6 <= 0) goto L19;
            FileOutputStream r3 = null;
            TempFile r8 = this.f81717a.a(r7);     // Catch: Throwable -> L12 Exception -> L14
            ByteBuffer r9 = r4.duplicate();     // Catch: Throwable -> L12 Exception -> L14
            FileOutputStream r10 = new FileOutputStream(r8.getName());     // Catch: Throwable -> L12 Exception -> L14
            FileChannel r11 = r10.getChannel();     // Catch: Throwable -> L8 Exception -> L10
            r9.position(r5).limit(r5 + r6);     // Catch: Throwable -> L8 Exception -> L10
            r11.write(r9.slice());     // Catch: Throwable -> L8 Exception -> L10
            String r12 = r8.getName();     // Catch: Throwable -> L8 Exception -> L10
            NanoHTTPD.a(r10);
            return r12;
        L10:
            e = e;
            r3 = r10;
        L16:
            throw new Error(e);     // Catch: Throwable -> L12
        L8:
            th = th;
            r3 = r10;
        L17:
            NanoHTTPD.a(r3);
            throw th;
        L14:
            e = e;
        L12:
            th = th;
            goto L17
        L19:
            return "";
        }

        private int n(byte[] r3, int r4) {
        L3:
            if (r3[r4] == 10) goto L6;
            r4 = r4 + 1;
            goto L3
        L6:
            return r4 + 1;
        }

        @Override // fi.iki.elonen.NanoHTTPD.IHTTPSession
        public final Map a() {
            return this.f81725i;
        }

        @Override // fi.iki.elonen.NanoHTTPD.IHTTPSession
        public final Map b() {
            HashMap r3 = new HashMap();
            Iterator r4 = this.f81724h.keySet().iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            String r5 = (String) r4.next();
            r3.put(r5, ((List) this.f81724h.get(r5)).get(0));
            goto L4
        L6:
            return r3;
        }

        @Override // fi.iki.elonen.NanoHTTPD.IHTTPSession
        public void c(Map r20) {
            RandomAccessFile r3 = null;
            long r4 = j();     // Catch: Throwable -> L6
            if (r4 >= 1024) goto L8;
            ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: Throwable -> L6
            DataOutput r7 = new DataOutputStream(r5);     // Catch: Throwable -> L6
            RandomAccessFile r6 = null;
        L46:
            byte[] r8 = new byte[512];     // Catch: Throwable -> L19
        L13:
            if (this.f81721e < 0) goto L21;
            if (r4 <= 0) goto L21;
            int r9 = this.f81719c.read(r8, 0, (int) Math.min(r4, 512));     // Catch: Throwable -> L19
            this.f81721e = r9;     // Catch: Throwable -> L19
            r4 = r4 - ((long) r9);     // Catch: Throwable -> L19
            if (r9 <= 0) goto L13;
            r7.write(r8, 0, r9);     // Catch: Throwable -> L19
        L21:
            if (r5 == null) goto L23;
            ByteBuffer r10 = ByteBuffer.wrap(r5.toByteArray(), 0, r5.size());     // Catch: Throwable -> L19
        L25:
            if (Method.f81734c.equals(this.f81723g) == false) goto L40;
            ContentType r11 = new ContentType((String) this.f81725i.get("content-type"));     // Catch: Throwable -> L19
            if (r11.f() == true) goto L29;
            byte[] r12 = new byte[r10.remaining()];     // Catch: Throwable -> L19
            r10.get(r12);     // Catch: Throwable -> L19
            String r13 = new String(r12, r11.e()).trim();     // Catch: Throwable -> L19
            if ("application/x-www-form-urlencoded".equalsIgnoreCase(r11.b()) == false) goto L37;
            g(r13, this.f81724h);     // Catch: Throwable -> L19
        L42:
            NanoHTTPD.a(r6);
            return;
        L37:
            if (r13.length() == 0) goto L42;
            r20.put("postData", r13);     // Catch: Throwable -> L19
            goto L42
        L29:
            if (r11.a() == null) goto L32;
            f(r11, r10, this.f81724h, r20);     // Catch: Throwable -> L19
            goto L42
        L32:
            throw new ResponseException(Response.Status.f81772o, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");     // Catch: Throwable -> L19
        L40:
            if (Method.f81733b.equals(this.f81723g) == false) goto L42;
            r20.put(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, m(r10, 0, r10.limit(), null));     // Catch: Throwable -> L19
            goto L42
        L23:
            r10 = r6.getChannel().map(FileChannel.MapMode.READ_ONLY, 0, r6.length());     // Catch: Throwable -> L19
            r6.seek(0);     // Catch: Throwable -> L19
        L19:
            th = th;
            r3 = r6;
        L44:
            NanoHTTPD.a(r3);
            throw th;
        L8:
            r6 = l();     // Catch: Throwable -> L6
            r5 = null;
            r7 = r6;
        L6:
            th = th;
            goto L44
        }

        @Override // fi.iki.elonen.NanoHTTPD.IHTTPSession
        public String d() {
            return this.f81727k;
        }

        @Override // fi.iki.elonen.NanoHTTPD.IHTTPSession
        public final Method getMethod() {
            return this.f81723g;
        }

        @Override // fi.iki.elonen.NanoHTTPD.IHTTPSession
        public final String getUri() {
            return this.f81722f;
        }

        public void h() {
            byte[] r5 = new byte[8192];     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            boolean r6 = false;
            this.f81720d = 0;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            this.f81721e = 0;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            this.f81719c.mark(8192);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            int r3 = this.f81719c.read(r5, 0, 8192);     // Catch: Throwable -> L12 ResponseException -> L14 SSLException -> L65 IOException -> L67
        L6:
            if (r3 == (-1)) goto L63;
        L7:
            if (r3 <= 0) goto L25;
            int r7 = this.f81721e + r3;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            this.f81721e = r7;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            int r4 = i(r5, r7);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            this.f81720d = r4;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            if (r4 > 0) goto L25;
            BufferedInputStream r8 = this.f81719c;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            int r9 = this.f81721e;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            r3 = r8.read(r5, r9, 8192 - r9);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L25:
            if (this.f81720d >= this.f81721e) goto L27;
            this.f81719c.reset();     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            this.f81719c.skip(this.f81720d);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L27:
            this.f81724h = new HashMap();     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            Map r10 = this.f81725i;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            if (r10 != null) goto L30;
            this.f81725i = new HashMap();     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L31:
            BufferedReader r11 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(r5, 0, this.f81721e)));     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            HashMap r12 = new HashMap();     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            e(r11, r12, this.f81724h, this.f81725i);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            String r13 = this.f81728l;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            if (r13 == null) goto L34;
            this.f81725i.put("remote-addr", r13);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            this.f81725i.put("http-client-ip", this.f81728l);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L34:
            Method r14 = Method.a((String) r12.get("method"));     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            this.f81723g = r14;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            if (r14 == null) goto L62;
            this.f81722f = (String) r12.get("uri");     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            this.f81726j = new CookieHandler(this.f81731o, this.f81725i);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            String r15 = (String) this.f81725i.get("connection");     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            if ("HTTP/1.1".equals(this.f81730n) == false) goto L42;
            if (r15 != null) goto L40;
        L41:
            boolean r16 = true;
        L43:
            Response r17 = this.f81731o.q(this);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            if (r17 == null) goto L60;
            String r18 = (String) this.f81725i.get("accept-encoding");     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            this.f81726j.a(r17);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            r17.y(this.f81723g);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            if (this.f81731o.y(r17) == false) goto L51;
            if (r18 == null) goto L51;
            if (r18.contains(AsyncHttpClient.ENCODING_GZIP) == false) goto L51;
            r6 = true;
        L51:
            r17.r(r6);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            r17.t(r16);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            r17.k(this.f81718b);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            if (r16 == false) goto L58;
            if (r17.h() == true) goto L58;
            NanoHTTPD.a(r17);
            this.f81717a.clear();
            return;
        L58:
            throw new SocketException("NanoHttpd Shutdown");     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L60:
            throw new ResponseException(Response.Status.E, "SERVER INTERNAL ERROR: Serve() returned a null response.");     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L40:
            if (r15.matches("(?i).*close.*") == false) goto L41;
        L42:
            r16 = false;
            goto L43
        L62:
            throw new ResponseException(Response.Status.f81772o, "BAD REQUEST: Syntax error. HTTP verb " + ((String) r12.get("method")) + " unhandled.");     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L30:
            r10.clear();     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            goto L31
        L63:
            NanoHTTPD.a(this.f81719c);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            NanoHTTPD.a(this.f81718b);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            throw new SocketException("NanoHttpd Shutdown");     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L65:
            e = move-exception;
            throw e;     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L67:
            NanoHTTPD.a(this.f81719c);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            NanoHTTPD.a(this.f81718b);     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
            throw new SocketException("NanoHttpd Shutdown");     // Catch: Throwable -> L12 ResponseException -> L14 IOException -> L16 SSLException -> L18 SocketTimeoutException -> L20 SocketException -> L22
        L14:
            e = move-exception;
            NanoHTTPD.o(e.d(), "text/plain", e.getMessage()).k(this.f81718b);     // Catch: Throwable -> L12
            NanoHTTPD.a(this.f81718b);     // Catch: Throwable -> L12
        L71:
            NanoHTTPD.a(null);
            this.f81717a.clear();
            return;
        L22:
            e = move-exception;
            throw e;     // Catch: Throwable -> L12
        L20:
            e = move-exception;
            throw e;     // Catch: Throwable -> L12
        L18:
            e = move-exception;
            NanoHTTPD.o(Response.Status.E, "text/plain", "SSL PROTOCOL FAILURE: " + e.getMessage()).k(this.f81718b);     // Catch: Throwable -> L12
            NanoHTTPD.a(this.f81718b);     // Catch: Throwable -> L12
        L16:
            e = move-exception;
            NanoHTTPD.o(Response.Status.E, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e.getMessage()).k(this.f81718b);     // Catch: Throwable -> L12
            NanoHTTPD.a(this.f81718b);     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            NanoHTTPD.a(null);
            this.f81717a.clear();
            throw th;
        }

        public long j() {
            if (this.f81725i.containsKey("content-length") == true) goto L5;
            int r3 = this.f81720d;
            int r4 = this.f81721e;
            if (r3 < r4) goto L9;
            return 0;
        L9:
            return r4 - r3;
        L5:
            return Long.parseLong((String) this.f81725i.get("content-length"));
        }
    }

    public interface IHTTPSession {
        Map a();

        Map b();

        void c(Map r3);

        String d();

        Method getMethod();

        String getUri();
    }

    public static final enum Method extends Enum<Method> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Method f81732a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f81733b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f81734c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Method f81735d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Method f81736e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Method f81737f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Method f81738g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Method f81739h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Method f81740i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Method f81741j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Method f81742k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final Method f81743l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final Method f81744m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final Method f81745n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final Method f81746o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Method f81747p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ Method[] f81748q = null;

        static {
            Method r3 = new Method("GET", 0);
            f81732a = r3;
            Method r4 = new Method("PUT", 1);
            f81733b = r4;
            Method r5 = new Method("POST", 2);
            f81734c = r5;
            Method r6 = new Method("DELETE", 3);
            f81735d = r6;
            Method r7 = new Method("HEAD", 4);
            f81736e = r7;
            Method r8 = new Method("OPTIONS", 5);
            f81737f = r8;
            Method r9 = new Method("TRACE", 6);
            f81738g = r9;
            Method r10 = new Method("CONNECT", 7);
            f81739h = r10;
            Method r11 = new Method(HttpPatch.METHOD_NAME, 8);
            f81740i = r11;
            Method r12 = new Method("PROPFIND", 9);
            f81741j = r12;
            Method r13 = new Method("PROPPATCH", 10);
            f81742k = r13;
            Method r14 = new Method("MKCOL", 11);
            f81743l = r14;
            Method r15 = new Method("MOVE", 12);
            f81744m = r15;
            Method r16 = new Method("COPY", 13);
            f81745n = r16;
            Method r17 = new Method("LOCK", 14);
            f81746o = r17;
            Method r18 = new Method("UNLOCK", 15);
            f81747p = r18;
            f81748q = new Method[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18};
        }

        private Method(String r3, int r4) {
            super(r3, r4);
        }

        static Method a(String r3) {
            if (r3 != null) goto L8;
            return null;
        L8:
            return valueOf(r3);
        L7:
            return null;
        }

        public static Method valueOf(String r3) {
            return (Method) Enum.valueOf(Method.class, r3);
        }

        public static Method[] values() {
            return (Method[]) f81748q.clone();
        }
    }

    public static class Response implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IStatus f81749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f81750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InputStream f81751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f81752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Map f81753e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map f81754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Method f81755g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f81756h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f81757i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f81758j;

        private static class ChunkedOutputStream extends FilterOutputStream {
            public ChunkedOutputStream(OutputStream r3) {
                super(r3);
            }

            public void d() {
                ((FilterOutputStream) this).out.write("0\r\n\r\n".getBytes());
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int r4) {
                write(new byte[]{(byte) r4}, 0, 1);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] r3) {
                write(r3, 0, r3.length);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] r4, int r5, int r6) {
                if (r6 != 0) goto L4;
                return;
            L4:
                ((FilterOutputStream) this).out.write(String.format("%x\r\n", new Object[]{Integer.valueOf(r6)}).getBytes());
                ((FilterOutputStream) this).out.write(r4, r5, r6);
                ((FilterOutputStream) this).out.write("\r\n".getBytes());
            }
        }

        public interface IStatus {
            String getDescription();
        }

        public static final enum Status extends Enum<Status> implements IStatus {
            public static final Status A = null;
            public static final Status B = null;
            public static final Status C = null;
            public static final Status D = null;
            public static final Status E = null;
            public static final Status F = null;
            public static final Status G = null;
            public static final Status H = null;
            private static final /* synthetic */ Status[] I = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final Status f81760c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final Status f81761d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final Status f81762e = null;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final Status f81763f = null;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static final Status f81764g = null;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public static final Status f81765h = null;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public static final Status f81766i = null;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public static final Status f81767j = null;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public static final Status f81768k = null;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final Status f81769l = null;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public static final Status f81770m = null;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public static final Status f81771n = null;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public static final Status f81772o = null;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public static final Status f81773p = null;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final Status f81774q = null;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final Status f81775r = null;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            public static final Status f81776s = null;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public static final Status f81777t = null;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public static final Status f81778u = null;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public static final Status f81779v = null;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public static final Status f81780w = null;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public static final Status f81781x = null;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public static final Status f81782y = null;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public static final Status f81783z = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f81784a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f81785b;

            static {
                Status r3 = new Status("SWITCH_PROTOCOL", 0, 101, "Switching Protocols");
                f81760c = r3;
                Status r4 = new Status("OK", 1, 200, "OK");
                f81761d = r4;
                Status r5 = new Status("CREATED", 2, 201, "Created");
                f81762e = r5;
                Status r6 = new Status("ACCEPTED", 3, 202, "Accepted");
                f81763f = r6;
                Status r7 = new Status("NO_CONTENT", 4, 204, "No Content");
                f81764g = r7;
                Status r8 = new Status("PARTIAL_CONTENT", 5, 206, "Partial Content");
                f81765h = r8;
                Status r9 = new Status("MULTI_STATUS", 6, 207, "Multi-Status");
                f81766i = r9;
                Status r10 = new Status("REDIRECT", 7, 301, "Moved Permanently");
                f81767j = r10;
                Status r11 = new Status("FOUND", 8, 302, "Found");
                f81768k = r11;
                Status r12 = new Status("REDIRECT_SEE_OTHER", 9, 303, "See Other");
                f81769l = r12;
                Status r13 = new Status("NOT_MODIFIED", 10, 304, "Not Modified");
                f81770m = r13;
                Status r14 = new Status("TEMPORARY_REDIRECT", 11, 307, "Temporary Redirect");
                f81771n = r14;
                Status r15 = new Status("BAD_REQUEST", 12, 400, "Bad Request");
                f81772o = r15;
                Status r16 = new Status("UNAUTHORIZED", 13, 401, "Unauthorized");
                f81773p = r16;
                Status r17 = new Status("FORBIDDEN", 14, 403, "Forbidden");
                f81774q = r17;
                Status r18 = new Status("NOT_FOUND", 15, 404, "Not Found");
                f81775r = r18;
                Status r19 = new Status("METHOD_NOT_ALLOWED", 16, 405, "Method Not Allowed");
                f81776s = r19;
                Status r20 = new Status("NOT_ACCEPTABLE", 17, 406, "Not Acceptable");
                f81777t = r20;
                Status r21 = new Status("REQUEST_TIMEOUT", 18, 408, "Request Timeout");
                f81778u = r21;
                Status r22 = new Status("CONFLICT", 19, 409, "Conflict");
                f81779v = r22;
                Status r23 = new Status("GONE", 20, 410, "Gone");
                f81780w = r23;
                Status r24 = new Status("LENGTH_REQUIRED", 21, 411, "Length Required");
                f81781x = r24;
                Status r25 = new Status("PRECONDITION_FAILED", 22, 412, "Precondition Failed");
                f81782y = r25;
                Status r26 = new Status("PAYLOAD_TOO_LARGE", 23, 413, "Payload Too Large");
                f81783z = r26;
                Status r27 = new Status("UNSUPPORTED_MEDIA_TYPE", 24, 415, "Unsupported Media Type");
                A = r27;
                Status r28 = new Status("RANGE_NOT_SATISFIABLE", 25, 416, "Requested Range Not Satisfiable");
                B = r28;
                Status r29 = new Status("EXPECTATION_FAILED", 26, 417, "Expectation Failed");
                C = r29;
                Status r30 = new Status("TOO_MANY_REQUESTS", 27, CommonGatewayClient.CODE_TOO_MANY_REQUESTS, "Too Many Requests");
                D = r30;
                Status r31 = new Status("INTERNAL_ERROR", 28, 500, "Internal Server Error");
                E = r31;
                Status r32 = new Status("NOT_IMPLEMENTED", 29, 501, "Not Implemented");
                F = r32;
                Status r33 = new Status("SERVICE_UNAVAILABLE", 30, 503, "Service Unavailable");
                G = r33;
                Status r34 = new Status("UNSUPPORTED_HTTP_VERSION", 31, 505, "HTTP Version Not Supported");
                H = r34;
                I = new Status[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34};
            }

            private Status(String r3, int r4, int r5, String r6) {
                super(r3, r4);
                this.f81784a = r5;
                this.f81785b = r6;
            }

            public static Status valueOf(String r3) {
                return (Status) Enum.valueOf(Status.class, r3);
            }

            public static Status[] values() {
                return (Status[]) I.clone();
            }

            @Override // fi.iki.elonen.NanoHTTPD.Response.IStatus
            public String getDescription() {
                return "" + this.f81784a + " " + this.f81785b;
            }
        }

        protected Response(IStatus r3, String r4, InputStream r5, long r6) {
            this.f81753e = new AnonymousClass1(this);
            this.f81754f = new HashMap();
            this.f81749a = r3;
            this.f81750b = r4;
            boolean r7 = false;
            if (r5 != null) goto L5;
            this.f81751c = new ByteArrayInputStream(new byte[0]);
            this.f81752d = 0;
        L7:
            if (this.f81752d >= 0) goto L9;
            r7 = true;
        L9:
            this.f81756h = r7;
            this.f81758j = true;
            return;
        L5:
            this.f81751c = r5;
            this.f81752d = r6;
            goto L7
        }

        static /* synthetic */ Map a(Response r3) {
            return r3.f81754f;
        }

        private void l(OutputStream r9, long r10) {
            byte[] r3 = new byte[(int) 16384];
            if (r10 != (-1)) goto L5;
            boolean r4 = true;
        L7:
            if (r10 > 0) goto L9;
            if (r4 == true) goto L9;
            return;
        L9:
            if (r4 == false) goto L11;
            long r5 = 16384;
        L12:
            int r6 = this.f81751c.read(r3, 0, (int) r5);
            if (r6 <= 0) goto L25;
            r9.write(r3, 0, r6);
            if (r4 == true) goto L7;
            r10 = r10 - ((long) r6);
            goto L7
        L25:
            return;
        L11:
            r5 = Math.min(r10, 16384);
            goto L12
        L5:
            r4 = false;
            goto L7
        }

        private void m(OutputStream r3, long r4) {
            if (this.f81757i == false) goto L6;
            GZIPOutputStream r5 = new GZIPOutputStream(r3);
            l(r5, -1);
            r5.finish();
            return;
        L6:
            l(r3, r4);
        }

        private void n(OutputStream r3, long r4) {
            if (this.f81755g != Method.f81736e) goto L5;
        L8:
            m(r3, r4);
            return;
        L5:
            if (this.f81756h == false) goto L8;
            ChunkedOutputStream r5 = new ChunkedOutputStream(r3);
            m(r5, -1);
            r5.d();
        }

        public void b(String r3, String r4) {
            this.f81753e.put(r3, r4);
        }

        public String c(String r3) {
            return (String) this.f81754f.get(r3.toLowerCase());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            InputStream r3 = this.f81751c;
            if (r3 == null) goto L6;
            r3.close();
            return;
        }

        public String d() {
            return this.f81750b;
        }

        public boolean h() {
            return CampaignEx.JSON_NATIVE_VIDEO_CLOSE.equals(c("connection"));
        }

        protected void j(PrintWriter r3, String r4, String r5) {
            r3.append(r4).append(": ").append(r5).append("\r\n");
        }

        protected void k(OutputStream r7) {
            SimpleDateFormat r3 = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            r3.setTimeZone(TimeZone.getTimeZone("GMT"));
        L8:
            e = move-exception;
            NanoHTTPD.c().log(Level.SEVERE, "Could not send response to the client", e);
            return;
        L4:
            if (this.f81749a == null) goto L45;
            PrintWriter r4 = new PrintWriter(new BufferedWriter(new OutputStreamWriter(r7, new ContentType(this.f81750b).e())), false);     // Catch: IOException -> L8
            r4.append("HTTP/1.1 ").append(this.f81749a.getDescription()).append(" \r\n");     // Catch: IOException -> L8
            String r5 = this.f81750b;     // Catch: IOException -> L8
            if (r5 == null) goto L11;
            j(r4, "Content-Type", r5);     // Catch: IOException -> L8
        L11:
            if (c("date") != null) goto L13;
            j(r4, "Date", r3.format(new Date()));     // Catch: IOException -> L8
        L13:
            Iterator r6 = this.f81753e.entrySet().iterator();     // Catch: IOException -> L8
        L15:
            if (r6.hasNext() == false) goto L18;
            Map.Entry r8 = (Map.Entry) r6.next();     // Catch: IOException -> L8
            j(r4, (String) r8.getKey(), (String) r8.getValue());     // Catch: IOException -> L8
            goto L15
        L18:
            if (c("connection") != null) goto L25;
            if (this.f81758j == false) goto L22;
            String r9 = "keep-alive";
        L23:
            j(r4, "Connection", r9);     // Catch: IOException -> L8
            goto L25
        L22:
            r9 = CampaignEx.JSON_NATIVE_VIDEO_CLOSE;
        L25:
            if (c("content-length") == null) goto L28;
            this.f81757i = false;     // Catch: IOException -> L8
        L28:
            if (this.f81757i == false) goto L31;
            j(r4, "Content-Encoding", AsyncHttpClient.ENCODING_GZIP);     // Catch: IOException -> L8
            q(true);     // Catch: IOException -> L8
        L31:
            if (this.f81751c == null) goto L33;
            long r10 = this.f81752d;     // Catch: IOException -> L8
        L35:
            if (this.f81755g == Method.f81736e) goto L40;
            if (this.f81756h == false) goto L40;
            j(r4, "Transfer-Encoding", "chunked");     // Catch: IOException -> L8
        L42:
            r4.append("\r\n");     // Catch: IOException -> L8
            r4.flush();     // Catch: IOException -> L8
            n(r7, r10);     // Catch: IOException -> L8
            r7.flush();     // Catch: IOException -> L8
            NanoHTTPD.a(this.f81751c);     // Catch: IOException -> L8
            return;
        L40:
            if (this.f81757i == true) goto L42;
            r10 = p(r4, r10);     // Catch: IOException -> L8
            goto L42
        L33:
            r10 = 0;
            goto L35
        L45:
            throw new Error("sendResponse(): Status can't be null.");     // Catch: IOException -> L8
        }

        protected long p(PrintWriter r5, long r6) {
            String r3 = c("content-length");
            if (r3 != null) goto L9;
        L7:
            r5.print("Content-Length: " + r6 + "\r\n");
            return r6;
        L9:
            r6 = Long.parseLong(r3);     // Catch: NumberFormatException -> L6
        L6:
            NanoHTTPD.c().severe("content-length was no number " + r3);
            goto L7
        }

        public void q(boolean r3) {
            this.f81756h = r3;
        }

        public void r(boolean r3) {
            this.f81757i = r3;
        }

        public void t(boolean r3) {
            this.f81758j = r3;
        }

        public void y(Method r3) {
            this.f81755g = r3;
        }
    }

    public static final class ResponseException extends Exception {
        private static final long serialVersionUID = 6569838532917408380L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Response.Status f81786a;

        public ResponseException(Response.Status r3, String r4) {
            super(r4);
            this.f81786a = r3;
        }

        public Response.Status d() {
            return this.f81786a;
        }

        public ResponseException(Response.Status r3, String r4, Exception r5) {
            super(r4, r5);
            this.f81786a = r3;
        }
    }

    public static class SecureServerSocketFactory implements ServerSocketFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SSLServerSocketFactory f81787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f81788b;

        @Override // fi.iki.elonen.NanoHTTPD.ServerSocketFactory
        public ServerSocket create() {
            SSLServerSocket r3 = (SSLServerSocket) this.f81787a.createServerSocket();
            String[] r4 = this.f81788b;
            if (r4 == null) goto L5;
            r3.setEnabledProtocols(r4);
        L6:
            r3.setUseClientMode(false);
            r3.setWantClientAuth(false);
            r3.setNeedClientAuth(false);
            return r3;
        L5:
            r3.setEnabledProtocols(r3.getSupportedProtocols());
            goto L6
        }
    }

    public class ServerRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f81789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IOException f81790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f81791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ NanoHTTPD f81792d;

        public ServerRunnable(NanoHTTPD r3, int r4) {
            this.f81792d = r3;
            this.f81791c = false;
            this.f81789a = r4;
        }

        static /* synthetic */ boolean a(ServerRunnable r3) {
            return r3.f81791c;
        }

        static /* synthetic */ IOException b(ServerRunnable r3) {
            return r3.f81790b;
        }

        @Override // java.lang.Runnable
        public void run() {
            ServerSocket r3 = NanoHTTPD.i(this.f81792d);     // Catch: IOException -> L5
            if (NanoHTTPD.g(this.f81792d) == null) goto L7;
            InetSocketAddress r4 = new InetSocketAddress(NanoHTTPD.g(this.f81792d), NanoHTTPD.h(this.f81792d));     // Catch: IOException -> L5
        L8:
            r3.bind(r4);     // Catch: IOException -> L5
            this.f81791c = true;     // Catch: IOException -> L5
        L22:
            Socket r5 = NanoHTTPD.i(this.f81792d).accept();     // Catch: IOException -> L12
            int r6 = this.f81789a;     // Catch: IOException -> L12
            if (r6 <= 0) goto L14;
            r5.setSoTimeout(r6);     // Catch: IOException -> L12
        L14:
            InputStream r7 = r5.getInputStream();     // Catch: IOException -> L12
            NanoHTTPD r8 = this.f81792d;     // Catch: IOException -> L12
            r8.f81692f.c(r8.j(r5, r7));     // Catch: IOException -> L12
        L18:
            if (NanoHTTPD.i(this.f81792d).isClosed() == false) goto L22;
            return;
        L12:
            e = move-exception;
            NanoHTTPD.c().log(Level.FINE, "Communication with the client broken", e);
            goto L18
        L7:
            r4 = new InetSocketAddress(NanoHTTPD.h(this.f81792d));     // Catch: IOException -> L5
        L5:
            e = move-exception;
            this.f81790b = e;
        }
    }

    public interface ServerSocketFactory {
        ServerSocket create();
    }

    public interface TempFile {
        void delete();

        String getName();
    }

    public interface TempFileManager {
        TempFile a(String r3);

        void clear();
    }

    public interface TempFileManagerFactory {
        TempFileManager create();
    }

    static {
        f81683h = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
        f81684i = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
        f81685j = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
        f81686k = Logger.getLogger(NanoHTTPD.class.getName());
    }

    public NanoHTTPD(int r3) {
        this(null, r3);
    }

    static /* synthetic */ void a(Object r3) {
        p(r3);
    }

    static /* synthetic */ TempFileManagerFactory b(NanoHTTPD r3) {
        return r3.f81693g;
    }

    static /* synthetic */ Logger c() {
        return f81686k;
    }

    static /* synthetic */ Pattern d() {
        return f81683h;
    }

    static /* synthetic */ Pattern e() {
        return f81685j;
    }

    static /* synthetic */ Pattern f() {
        return f81684i;
    }

    static /* synthetic */ String g(NanoHTTPD r3) {
        return r3.f81687a;
    }

    static /* synthetic */ int h(NanoHTTPD r3) {
        return r3.f81688b;
    }

    static /* synthetic */ ServerSocket i(NanoHTTPD r3) {
        return r3.f81689c;
    }

    protected static String l(String r3) {
        return URLDecoder.decode(r3, "UTF8");
    L4:
        e = move-exception;
        f81686k.log(Level.WARNING, "Encoding not supported, ignored", e);
        return null;
    }

    public static Response n(Response.IStatus r6, String r7, InputStream r8, long r9) {
        return new Response(r6, r7, r8, r9);
    }

    public static Response o(Response.IStatus r4, String r5, String r6) {
        ContentType r3 = new ContentType(r5);
        if (r6 == null) goto L5;
    L9:
        e = move-exception;
        f81686k.log(Level.SEVERE, "encoding problem, responding nothing", e);
        byte[] r7 = new byte[0];
    L15:
        return n(r4, r3.c(), new ByteArrayInputStream(r7), r7.length);
    L7:
        if (Charset.forName(r3.e()).newEncoder().canEncode(r6) == true) goto L11;
        r3 = r3.g();     // Catch: UnsupportedEncodingException -> L9
    L11:
        r7 = r6.getBytes(r3.e());     // Catch: UnsupportedEncodingException -> L9
        goto L15
    L5:
        return n(r4, r5, new ByteArrayInputStream(new byte[0]), 0);
    }

    private static final void p(Object r3) {
        if (r3 == null) goto L21;
    L17:
        e = move-exception;
        f81686k.log(Level.SEVERE, "Could not close", e);
        return;
    L4:
        if ((r3 instanceof Closeable) == false) goto L8;
        ((Closeable) r3).close();     // Catch: IOException -> L17
        return;
    L8:
        if ((r3 instanceof Socket) == false) goto L12;
        ((Socket) r3).close();     // Catch: IOException -> L17
        return;
    L12:
        if ((r3 instanceof ServerSocket) == false) goto L16;
        ((ServerSocket) r3).close();     // Catch: IOException -> L17
        return;
    L16:
        throw new IllegalArgumentException("Unknown object to close");     // Catch: IOException -> L17
    }

    protected ClientHandler j(Socket r3, InputStream r4) {
        return new ClientHandler(this, r4, r3);
    }

    protected ServerRunnable k(int r3) {
        return new ServerRunnable(this, r3);
    }

    public ServerSocketFactory m() {
        return this.f81690d;
    }

    public Response q(IHTTPSession r9) {
        HashMap r7 = new HashMap();
        Method r4 = r9.getMethod();
        if (Method.f81733b.equals(r4) == false) goto L5;
    L15:
        r9.c(r7);     // Catch: ResponseException -> L9 IOException -> L12
    L7:
        Map r6 = r9.b();
        r6.put("NanoHttpd.QUERY_STRING", r9.d());
        return r(r9.getUri(), r4, r9.a(), r6, r7);
    L9:
        e = move-exception;
        return o(e.d(), "text/plain", e.getMessage());
    L12:
        e = move-exception;
        return o(Response.Status.E, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
    L5:
        if (Method.f81734c.equals(r4) == false) goto L7;
        goto L7
    }

    public Response r(String r3, Method r4, Map r5, Map r6, Map r7) {
        return o(Response.Status.f81775r, "text/plain", "Not Found");
    }

    public void s(AsyncRunner r3) {
        this.f81692f = r3;
    }

    public void t(TempFileManagerFactory r3) {
        this.f81693g = r3;
    }

    public void u() {
        v(5000);
    }

    public void v(int r3) {
        w(r3, true);
    }

    public void w(int r3, boolean r4) {
        this.f81689c = m().create();
        this.f81689c.setReuseAddress(true);
        ServerRunnable r5 = k(r3);
        Thread r6 = new Thread(r5);
        this.f81691e = r6;
        r6.setDaemon(r4);
        this.f81691e.setName("NanoHttpd Main Listener");
        this.f81691e.start();
    L4:
        if (ServerRunnable.a(r5) == true) goto L11;
        if (ServerRunnable.b(r5) != null) goto L11;
        Thread.sleep(10);     // Catch: Throwable -> L15
    L11:
        if (ServerRunnable.b(r5) != null) goto L14;
        return;
    L14:
        throw ServerRunnable.b(r5);
    }

    public void x() {
        p(this.f81689c);     // Catch: Exception -> L6
        this.f81692f.a();     // Catch: Exception -> L6
        Thread r3 = this.f81691e;     // Catch: Exception -> L6
        if (r3 == null) goto L8;
        r3.join();     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        f81686k.log(Level.SEVERE, "Could not stop all connections", e);
    }

    protected boolean y(Response r3) {
        if (r3.d() != null) goto L5;
        return false;
    L5:
        if (r3.d().toLowerCase().contains("text/") == false) goto L7;
        return true;
    L7:
        if (r3.d().toLowerCase().contains("/json") == false) goto L13;
        return true;
    L13:
        return false;
    }

    public final boolean z() {
        if (this.f81689c != null) goto L5;
        return false;
    L5:
        if (this.f81691e == null) goto L10;
        return true;
    L10:
        return false;
    }

    public NanoHTTPD(String r3, int r4) {
        this.f81690d = new DefaultServerSocketFactory();
        this.f81687a = r3;
        this.f81688b = r4;
        t(new DefaultTempFileManagerFactory(this, null));
        s(new DefaultAsyncRunner());
    }
}
