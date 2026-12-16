package com.google.firebase.sessions;

import com.google.firebase.encoders.json.NumberedEnum;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/google/firebase/sessions/EventType;", "Lcom/google/firebase/encoders/json/NumberedEnum;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "a", "I", "getNumber", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final enum EventType extends Enum<EventType> implements NumberedEnum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EventType f44783b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EventType f44784c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EventType[] f44785d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f44786e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44787a;

    static {
        f44783b = new EventType("EVENT_TYPE_UNKNOWN", 0, 0);
        f44784c = new EventType("SESSION_START", 1, 1);
        EventType[] r3 = d();
        f44785d = r3;
        f44786e = EnumEntriesKt.a(r3);
    }

    private EventType(String r3, int r4, int r5) {
        super(r3, r4);
        this.f44787a = r5;
    }

    private static final /* synthetic */ EventType[] d() {
        return new EventType[]{f44783b, f44784c};
    }

    public static EventType valueOf(String r3) {
        return (EventType) Enum.valueOf(EventType.class, r3);
    }

    public static EventType[] values() {
        return (EventType[]) f44785d.clone();
    }

    @Override // com.google.firebase.encoders.json.NumberedEnum
    public int getNumber() {
        return this.f44787a;
    }
}
