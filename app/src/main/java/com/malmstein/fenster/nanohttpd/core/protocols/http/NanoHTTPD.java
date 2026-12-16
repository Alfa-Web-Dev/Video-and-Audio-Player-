package com.malmstein.fenster.nanohttpd.core.protocols.http;

import android.content.Context;
import android.content.res.AssetManager;
import com.malmstein.fenster.nanohttpd.core.protocols.http.response.Response;
import com.malmstein.fenster.nanohttpd.core.protocols.http.response.Status;
import com.malmstein.fenster.nanohttpd.core.protocols.http.sockets.DefaultServerSocketFactory;
import com.malmstein.fenster.nanohttpd.core.protocols.http.tempfiles.DefaultTempFileManagerFactory;
import com.malmstein.fenster.nanohttpd.core.protocols.http.threading.DefaultAsyncRunner;
import com.malmstein.fenster.nanohttpd.core.protocols.http.threading.IAsyncRunner;
import com.malmstein.fenster.nanohttpd.core.util.IFactory;
import com.malmstein.fenster.nanohttpd.core.util.IFactoryThrowing;
import com.malmstein.fenster.nanohttpd.core.util.IHandler;
import com.malmstein.fenster.nanohttpd.core.util.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.logging.Level;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NanoHTTPD {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f50641j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f50642k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f50643l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Logger f50644m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static Map f50645n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f50647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile ServerSocket f50648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IFactoryThrowing f50649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Thread f50650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IHandler f50651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected List f50652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected IAsyncRunner f50653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private IFactory f50654i;

    public static final class ResponseException extends Exception {
        private static final long serialVersionUID = 6569838532917408380L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Status f50656a;

        public ResponseException(Status r3, String r4) {
            super(r4);
            this.f50656a = r3;
        }

        public Status d() {
            return this.f50656a;
        }

        public ResponseException(Status r3, String r4, Exception r5) {
            super(r4, r5);
            this.f50656a = r3;
        }
    }

    static {
        f50641j = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
        f50642k = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
        f50643l = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
        f50644m = Logger.a(NanoHTTPD.class.getName());
    }

    public NanoHTTPD(String r3, int r4) {
        this.f50649d = new DefaultServerSocketFactory();
        this.f50652g = new ArrayList(4);
        this.f50646a = r3;
        this.f50647b = r4;
        o(new DefaultTempFileManagerFactory());
        n(new DefaultAsyncRunner());
        this.f50651f = new AnonymousClass1(this);
    }

    public static String c(String r3) {
        return URLDecoder.decode(r3, "UTF8");
    L4:
        e = move-exception;
        f50644m.d(Level.WARNING, "Encoding not supported, ignored", e);
        return null;
    }

    public static String d(String r3) {
        int r4 = r3.lastIndexOf(46);
        if (r4 < 0) goto L5;
        String r5 = (String) j().get(r3.substring(r4 + 1).toLowerCase());
    L6:
        if (r5 != null) goto L9;
        return "application/octet-stream";
    L9:
        return r5;
    L5:
        r5 = null;
        goto L6
    }

    private static void i(Context r11, Map r12) {
        if (r11 != null) goto L22;
        f50644m.c(Level.WARNING, "Context is null! Please invoke init(Context) method first");
        return;
    L22:
        AssetManager r13 = r11.getAssets();     // Catch: IOException -> L20
        String[] r3 = r13.list("nanohttpd/minetypes");     // Catch: IOException -> L20
        int r4 = r3.length;     // Catch: IOException -> L20
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L27;
        Properties r6 = new Properties();     // Catch: IOException -> L20
        InputStream r7 = null;
        r7 = r13.open("nanohttpd/minetypes/" + r3[r5]);     // Catch: Throwable -> L12 IOException -> L14
        r6.load(r7);     // Catch: Throwable -> L12 IOException -> L14
    L10:
        l(r7);     // Catch: IOException -> L20
        r12.putAll(r6);     // Catch: IOException -> L20
        r5 = r5 + 1;     // Catch: IOException -> L20
        goto L6
    L12:
        th = move-exception;
        l(r7);     // Catch: IOException -> L20
        throw th;     // Catch: IOException -> L20
    L14:
        e = move-exception;
        f50644m.d(Level.SEVERE, "could not load mimetypes from " + r3[r5], e);     // Catch: Throwable -> L12
        goto L10
    L27:
        return;
    L20:
        f50644m.c(Level.INFO, "no mime types available at assets/nanohttpd/minetypes!");
    }

    protected static Map j() {
        return k(null);
    }

    public static Map k(Context r3) {
        if (r3 != null) goto L6;
        f50644m.c(Level.WARNING, "Context is null! Please invoke init(Context) method first");
        return Collections.EMPTY_MAP;
    L6:
        if (f50645n != null) goto L11;
        HashMap r4 = new HashMap();
        f50645n = r4;
        i(r3, r4);
        if (f50645n.isEmpty() == false) goto L11;
        f50644m.c(Level.WARNING, "no mime types found! please provide mimetypes.properties under the ASSETS folder");
    L11:
        return f50645n;
    }

    public static final void l(Object r3) {
        if (r3 == null) goto L21;
    L17:
        e = move-exception;
        f50644m.d(Level.SEVERE, "Could not close", e);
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

    protected ClientHandler a(Socket r3, InputStream r4) {
        return new ClientHandler(this, r4, r3);
    }

    protected ServerRunnable b(int r3) {
        return new ServerRunnable(this, r3);
    }

    public ServerSocket e() {
        return this.f50648c;
    }

    public IFactoryThrowing f() {
        return this.f50649d;
    }

    public IFactory g() {
        return this.f50654i;
    }

    public Response h(IHTTPSession r3) {
        Iterator r4 = this.f50652g.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Response r5 = (Response) ((IHandler) r4.next()).a(r3);
        if (r5 == null) goto L4;
        return r5;
    L9:
        return (Response) this.f50651f.a(r3);
    }

    protected Response m(IHTTPSession r3) {
        return Response.m(Status.f50721r, "text/plain", "Not Found");
    }

    public void n(IAsyncRunner r3) {
        this.f50653h = r3;
    }

    public void o(IFactory r3) {
        this.f50654i = r3;
    }

    public void p(int r3, boolean r4) {
        this.f50648c = (ServerSocket) f().create();
        this.f50648c.setReuseAddress(true);
        ServerRunnable r5 = b(r3);
        Thread r6 = new Thread(r5);
        this.f50650e = r6;
        r6.setDaemon(r4);
        this.f50650e.setName("NanoHttpd Main Listener");
        this.f50650e.start();
    L4:
        if (r5.b() == true) goto L11;
        if (r5.a() != null) goto L11;
        Thread.sleep(10);     // Catch: Throwable -> L15
    L11:
        if (r5.a() != null) goto L14;
        return;
    L14:
        throw r5.a();
    }

    public void q() {
        l(this.f50648c);     // Catch: Exception -> L6
        this.f50653h.a();     // Catch: Exception -> L6
        Thread r3 = this.f50650e;     // Catch: Exception -> L6
        if (r3 == null) goto L8;
        r3.join();     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        f50644m.d(Level.SEVERE, "Could not stop all connections", e);
    }
}
