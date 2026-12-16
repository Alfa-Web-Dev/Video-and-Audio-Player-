package org.jacoco.core.runtime;

import com.facebook.appevents.integrity.IntegrityManager;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class AgentOptions {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f98941b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f98942c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Collection f98943d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f98944a;

    public static final enum OutputMode extends Enum<OutputMode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final OutputMode f98945a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final OutputMode f98946b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final OutputMode f98947c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final OutputMode f98948d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ OutputMode[] f98949e = null;

        static {
            OutputMode r3 = new OutputMode("file", 0);
            f98945a = r3;
            OutputMode r4 = new OutputMode("tcpserver", 1);
            f98946b = r4;
            OutputMode r5 = new OutputMode("tcpclient", 2);
            f98947c = r5;
            OutputMode r6 = new OutputMode("none", 3);
            f98948d = r6;
            f98949e = new OutputMode[]{r3, r4, r5, r6};
        }

        private OutputMode(String r3, int r4) {
            super(r3, r4);
        }

        public static OutputMode valueOf(String r3) {
            return (OutputMode) Enum.valueOf(OutputMode.class, r3);
        }

        public static final OutputMode[] values() {
            return (OutputMode[]) f98949e.clone();
        }
    }

    static {
        f98941b = Pattern.compile(",(?=[a-zA-Z0-9_\\-]+=)");
        f98942c = null;
        f98943d = Arrays.asList(new String[]{"destfile", "append", "includes", "excludes", "exclclassloader", "inclbootstrapclasses", "inclnolocationclasses", "sessionid", "dumponexit", "output", IntegrityManager.INTEGRITY_TYPE_ADDRESS, "port", "classdumpdir", "jmx"});
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        Iterator r4 = f98943d.iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        String r5 = (String) r4.next();
        String r6 = (String) this.f98944a.get(r5);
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
}
