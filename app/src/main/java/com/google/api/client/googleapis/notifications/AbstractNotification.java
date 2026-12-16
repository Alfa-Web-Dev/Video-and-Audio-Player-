package com.google.api.client.googleapis.notifications;

import com.google.api.client.util.Beta;
import com.google.api.client.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public abstract class AbstractNotification {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f35130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f35132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f35133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f35134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f35135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f35136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f35137h;

    protected Objects.ToStringHelper a() {
        return Objects.b(this).a("messageNumber", Long.valueOf(this.f35130a)).a("resourceState", this.f35131b).a("resourceId", this.f35132c).a("resourceUri", this.f35133d).a("channelId", this.f35134e).a("channelExpiration", this.f35135f).a("channelToken", this.f35136g).a("changed", this.f35137h);
    }

    public String toString() {
        return a().toString();
    }
}
