package com.google.firebase.sessions;

import com.google.firebase.encoders.json.NumberedEnum;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/firebase/sessions/LogEnvironment;", "Lcom/google/firebase/encoders/json/NumberedEnum;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "a", "I", "getNumber", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final enum LogEnvironment extends Enum<LogEnvironment> implements NumberedEnum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LogEnvironment f44815b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LogEnvironment f44816c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LogEnvironment f44817d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LogEnvironment f44818e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ LogEnvironment[] f44819f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f44820g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44821a;

    static {
        f44815b = new LogEnvironment("LOG_ENVIRONMENT_UNKNOWN", 0, 0);
        f44816c = new LogEnvironment("LOG_ENVIRONMENT_AUTOPUSH", 1, 1);
        f44817d = new LogEnvironment("LOG_ENVIRONMENT_STAGING", 2, 2);
        f44818e = new LogEnvironment("LOG_ENVIRONMENT_PROD", 3, 3);
        LogEnvironment[] r3 = d();
        f44819f = r3;
        f44820g = EnumEntriesKt.a(r3);
    }

    private LogEnvironment(String r3, int r4, int r5) {
        super(r3, r4);
        this.f44821a = r5;
    }

    private static final /* synthetic */ LogEnvironment[] d() {
        return new LogEnvironment[]{f44815b, f44816c, f44817d, f44818e};
    }

    public static LogEnvironment valueOf(String r3) {
        return (LogEnvironment) Enum.valueOf(LogEnvironment.class, r3);
    }

    public static LogEnvironment[] values() {
        return (LogEnvironment[]) f44819f.clone();
    }

    @Override // com.google.firebase.encoders.json.NumberedEnum
    public int getNumber() {
        return this.f44821a;
    }
}
