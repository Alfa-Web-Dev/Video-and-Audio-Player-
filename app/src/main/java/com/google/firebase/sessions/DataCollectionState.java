package com.google.firebase.sessions;

import com.google.firebase.encoders.json.NumberedEnum;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/google/firebase/sessions/DataCollectionState;", "Lcom/google/firebase/encoders/json/NumberedEnum;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "a", "I", "getNumber", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final enum DataCollectionState extends Enum<DataCollectionState> implements NumberedEnum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DataCollectionState f44768b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DataCollectionState f44769c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DataCollectionState f44770d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DataCollectionState f44771e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DataCollectionState f44772f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DataCollectionState f44773g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ DataCollectionState[] f44774h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f44775i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44776a;

    static {
        f44768b = new DataCollectionState("COLLECTION_UNKNOWN", 0, 0);
        f44769c = new DataCollectionState("COLLECTION_SDK_NOT_INSTALLED", 1, 1);
        f44770d = new DataCollectionState("COLLECTION_ENABLED", 2, 2);
        f44771e = new DataCollectionState("COLLECTION_DISABLED", 3, 3);
        f44772f = new DataCollectionState("COLLECTION_DISABLED_REMOTE", 4, 4);
        f44773g = new DataCollectionState("COLLECTION_SAMPLED", 5, 5);
        DataCollectionState[] r3 = d();
        f44774h = r3;
        f44775i = EnumEntriesKt.a(r3);
    }

    private DataCollectionState(String r3, int r4, int r5) {
        super(r3, r4);
        this.f44776a = r5;
    }

    private static final /* synthetic */ DataCollectionState[] d() {
        return new DataCollectionState[]{f44768b, f44769c, f44770d, f44771e, f44772f, f44773g};
    }

    public static DataCollectionState valueOf(String r3) {
        return (DataCollectionState) Enum.valueOf(DataCollectionState.class, r3);
    }

    public static DataCollectionState[] values() {
        return (DataCollectionState[]) f44774h.clone();
    }

    @Override // com.google.firebase.encoders.json.NumberedEnum
    public int getNumber() {
        return this.f44776a;
    }
}
