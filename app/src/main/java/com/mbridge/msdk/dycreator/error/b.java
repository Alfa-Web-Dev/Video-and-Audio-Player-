package com.mbridge.msdk.dycreator.error;

import org.chromium.net.NetError;

/* JADX INFO: loaded from: classes5.dex */
public final enum b extends Enum<b> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f53302c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f53303d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f53304e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f53305f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f53306g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f53307h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f53308i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f53309j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ b[] f53310k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53312b;

    static {
        f53302c = new b("NOT_FOUND_VIEWOPTION", 0, NetError.ERR_CONNECTION_RESET, "ViewOption is null");
        f53303d = new b("NOT_FOUND_CONTEXT", 1, -102, "context is null");
        f53304e = new b("FILE_CREATE_VIEW_FILE", 2, -103, "file create view is null");
        f53305f = new b("CAMPAIGNEX_IS_NULL", 3, -104, "Campaign size only one");
        f53306g = new b("NOT_FOUND_CAMPAIGN", 4, -105, "campaign is null");
        f53307h = new b("NOT_FOUND_DYNAMIC_FILE", 5, -106, "dynamic file is not exits");
        f53308i = new b("BIND_DATA_FILE_OR_DIR", 6, -107, "data file or file dir is not exits ");
        f53309j = new b("NOT_FOUND_DYNAMIC_OPTION", 7, -108, "dynamic_option is not exits");
        f53310k = d();
    }

    private b(String r3, int r4, int r5, String r6) {
        super(r3, r4);
        this.f53311a = r5;
        this.f53312b = r6;
    }

    private static /* synthetic */ b[] d() {
        return new b[]{f53302c, f53303d, f53304e, f53305f, f53306g, f53307h, f53308i, f53309j};
    }

    public static b valueOf(String r3) {
        return (b) Enum.valueOf(b.class, r3);
    }

    public static b[] values() {
        return (b[]) f53310k.clone();
    }

    public int g() {
        return this.f53311a;
    }

    public String h() {
        return this.f53312b;
    }
}
