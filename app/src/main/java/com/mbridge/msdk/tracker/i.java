package com.mbridge.msdk.tracker;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class i implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f56974i = "CREATE TABLE IF NOT EXISTS %s (id INTEGER PRIMARY KEY,uuid TEXT,name TEXT,type INTEGER,time_stamp INTEGER,duration INTEGER,properties TEXT,priority INTEGER,state INTEGER,invalid_time INTEGER,ignore_max_timeout INTEGER,ignore_max_retry_times INTEGER,report_error_message TEXT,report_count INTEGER)";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static String f56975j = "DROP TABLE IF EXISTS %s";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f56976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f56979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f56980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f56981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f56982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f56983h;

    static {
    }

    public i(e r3) {
        this.f56981f = false;
        this.f56982g = false;
        this.f56976a = r3;
        this.f56979d = r3.n();
    }

    public void a(boolean r3) {
        this.f56982g = r3;
    }

    public void b(boolean r3) {
        this.f56981f = r3;
    }

    public e d() {
        return this.f56976a;
    }

    public long g() {
        return this.f56980e;
    }

    public int h() {
        return this.f56977b;
    }

    public String i() {
        return this.f56983h;
    }

    public int j() {
        return this.f56978c;
    }

    public String k() {
        return this.f56979d;
    }

    public boolean l() {
        return this.f56982g;
    }

    public boolean m() {
        return this.f56981f;
    }

    public void a(int r3) {
        this.f56977b = r3;
    }

    public void b(int r3) {
        this.f56978c = r3;
    }

    public void a(long r3) {
        this.f56980e = r3;
    }

    public void a(String r3) {
        this.f56983h = r3;
    }
}
