package org.jacoco.agent.rt.internal_8ff85ea.core.runtime;

import com.facebook.appevents.integrity.IntegrityManager;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class AgentOptions {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f98824b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f98825c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Collection f98826d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f98827a;

    public static final enum OutputMode extends Enum<OutputMode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final OutputMode f98828a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final OutputMode f98829b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final OutputMode f98830c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final OutputMode f98831d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ OutputMode[] f98832e = null;

        static {
            OutputMode r3 = new OutputMode("file", 0);
            f98828a = r3;
            OutputMode r4 = new OutputMode("tcpserver", 1);
            f98829b = r4;
            OutputMode r5 = new OutputMode("tcpclient", 2);
            f98830c = r5;
            OutputMode r6 = new OutputMode("none", 3);
            f98831d = r6;
            f98832e = new OutputMode[]{r3, r4, r5, r6};
        }

        private OutputMode(String r3, int r4) {
            super(r3, r4);
        }

        public static OutputMode valueOf(String r3) {
            return (OutputMode) Enum.valueOf(OutputMode.class, r3);
        }

        public static final OutputMode[] values() {
            return (OutputMode[]) f98832e.clone();
        }
    }

    static {
        f98824b = Pattern.compile(",(?=[a-zA-Z0-9_\\-]+=)");
        f98825c = null;
        f98826d = Arrays.asList(new String[]{"destfile", "append", "includes", "excludes", "exclclassloader", "inclbootstrapclasses", "inclnolocationclasses", "sessionid", "dumponexit", "output", IntegrityManager.INTEGRITY_TYPE_ADDRESS, "port", "classdumpdir", "jmx"});
    }

    public AgentOptions() {
        this.f98827a = new HashMap();
    }

    private int f(String r3, int r4) {
        String r5 = (String) this.f98827a.get(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return Integer.parseInt(r5);
    }

    private String g(String r3, String r4) {
        String r5 = (String) this.f98827a.get(r3);
        if (r5 != null) goto L5;
        return r4;
    L5:
        return r5;
    }

    private boolean h(String r3, boolean r4) {
        String r5 = (String) this.f98827a.get(r3);
        if (r5 != null) goto L6;
        return r4;
    L6:
        return Boolean.parseBoolean(r5);
    }

    private void l(String r3, String r4) {
        this.f98827a.put(r3, r4);
    }

    public String a() {
        return g(IntegrityManager.INTEGRITY_TYPE_ADDRESS, f98825c);
    }

    public boolean b() {
        return h("append", true);
    }

    public String c() {
        return g("destfile", "jacoco.exec");
    }

    public boolean d() {
        return h("dumponexit", true);
    }

    public boolean e() {
        return h("jmx", false);
    }

    public OutputMode i() {
        String r3 = (String) this.f98827a.get("output");
        if (r3 != null) goto L7;
        return OutputMode.f98828a;
    L7:
        return OutputMode.valueOf(r3);
    }

    public int j() {
        return f("port", 6300);
    }

    public String k() {
        return g("sessionid", null);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        Iterator r4 = f98826d.iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        String r5 = (String) r4.next();
        String r6 = (String) this.f98827a.get(r5);
        if (r6 == null) goto L4;
        if (r3.length() <= 0) goto L10;
        r3.append(',');
    L10:
        r3.append(r5);
        r3.append('=');
        r3.append(r6);
        goto L4
    L12:
        return r3.toString();
    }

    public AgentOptions(Properties r4) {
        this();
        Iterator r3 = f98826d.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        String r5 = (String) r3.next();
        String r6 = r4.getProperty(r5);
        if (r6 == null) goto L4;
        l(r5, r6);
        goto L4
    }
}
