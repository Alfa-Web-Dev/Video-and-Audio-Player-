package marabillas.loremar.lmvideodownloader.extractKit.json;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class XMLParserConfiguration {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final XMLParserConfiguration f95433g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final XMLParserConfiguration f95434h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f95435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f95436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f95437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f95438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set f95439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f95440f;

    static {
        f95433g = new XMLParserConfiguration();
        f95434h = new XMLParserConfiguration().h(true);
    }

    public XMLParserConfiguration() {
        this.f95440f = 512;
        this.f95435a = false;
        this.f95436b = HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT;
        this.f95437c = false;
        this.f95438d = Collections.EMPTY_MAP;
        this.f95439e = Collections.EMPTY_SET;
    }

    protected XMLParserConfiguration a() {
        return new XMLParserConfiguration(this.f95435a, this.f95436b, this.f95437c, this.f95438d, this.f95439e);
    }

    public Set b() {
        return this.f95439e;
    }

    public int c() {
        return this.f95440f;
    }

    protected /* bridge */ /* synthetic */ Object clone() {
        return a();
    }

    public Map d() {
        return this.f95438d;
    }

    public String e() {
        return this.f95436b;
    }

    public boolean f() {
        return this.f95437c;
    }

    public boolean g() {
        return this.f95435a;
    }

    public XMLParserConfiguration h(boolean r3) {
        XMLParserConfiguration r4 = a();
        r4.f95435a = r3;
        return r4;
    }

    private XMLParserConfiguration(boolean r3, String r4, boolean r5, Map r6, Set r7) {
        this.f95440f = 512;
        this.f95435a = r3;
        this.f95436b = r4;
        this.f95437c = r5;
        this.f95438d = Collections.unmodifiableMap(r6);
        this.f95439e = Collections.unmodifiableSet(r7);
    }
}
