package com.mbridge.msdk.tracker;

import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f56959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f56962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f56963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f56964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f56965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f56966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f56967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f56968j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f56969k;

    public e(String r4) {
        this.f56960b = 0;
        this.f56961c = 0;
        this.f56965g = 0;
        this.f56966h = 604800000;
        this.f56968j = false;
        this.f56969k = false;
        this.f56959a = r4;
        this.f56964f = System.currentTimeMillis();
        this.f56963e = UUID.randomUUID().toString();
    }

    public void a(int r3) {
        this.f56961c = r3;
    }

    public void b(int r3) {
        this.f56960b = r3;
    }

    public void c(long r3) {
        this.f56964f = r3;
    }

    public long d() {
        return this.f56965g;
    }

    public String g() {
        return this.f56959a;
    }

    public int h() {
        return this.f56961c;
    }

    public JSONObject i() {
        JSONObject r3 = this.f56962d;
        if (r3 != null) goto L6;
        JSONObject r4 = new JSONObject();
        this.f56962d = r4;
        return r4;
    L6:
        return r3;
    }

    public h j() {
        return this.f56967i;
    }

    public long k() {
        return this.f56966h;
    }

    public long l() {
        return this.f56964f;
    }

    public int m() {
        return this.f56960b;
    }

    public String n() {
        return this.f56963e;
    }

    public boolean o() {
        return this.f56969k;
    }

    public boolean p() {
        return this.f56968j;
    }

    public void a(JSONObject r3) {
        this.f56962d = r3;
    }

    void b(long r3) {
        this.f56966h = r3;
    }

    void a(String r3) {
        this.f56963e = r3;
    }

    public void a(long r3) {
        this.f56965g = r3;
    }

    public void a(h r3) {
        this.f56967i = r3;
    }

    public void a(boolean r3) {
        this.f56969k = r3;
    }
}
