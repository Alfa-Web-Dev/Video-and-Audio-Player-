package com.google.firebase.database;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/google/firebase/database/ChildEvent;", "", "<init>", "()V", "Added", "Changed", "Removed", "Moved", "Lcom/google/firebase/database/ChildEvent$Added;", "Lcom/google/firebase/database/ChildEvent$Changed;", "Lcom/google/firebase/database/ChildEvent$Moved;", "Lcom/google/firebase/database/ChildEvent$Removed;", "com.google.firebase-firebase-database"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ChildEvent {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/google/firebase/database/ChildEvent$Added;", "Lcom/google/firebase/database/ChildEvent;", "Lcom/google/firebase/database/DataSnapshot;", "snapshot", "", "previousChildName", "<init>", "(Lcom/google/firebase/database/DataSnapshot;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/firebase/database/DataSnapshot;", "getSnapshot", "()Lcom/google/firebase/database/DataSnapshot;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getPreviousChildName", "com.google.firebase-firebase-database"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Added extends ChildEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataSnapshot f42804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f42805b;

        public Added(DataSnapshot r3, String r4) {
            Intrinsics.h(r3, "snapshot");
            super(null);
            this.f42804a = r3;
            this.f42805b = r4;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Added) == true) goto L8;
            return false;
        L8:
            Added r6 = (Added) r5;
            if (Intrinsics.c(this.f42804a, r6.f42804a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f42805b, r6.f42805b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            int r3 = this.f42804a.hashCode() * 31;
            String r4 = this.f42805b;
            if (r4 != null) goto L5;
            int r5 = 0;
        L7:
            return r3 + r5;
        L5:
            r5 = r4.hashCode();
            goto L7
        }

        public String toString() {
            return "Added(snapshot=" + this.f42804a + ", previousChildName=" + this.f42805b + ')';
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/google/firebase/database/ChildEvent$Changed;", "Lcom/google/firebase/database/ChildEvent;", "Lcom/google/firebase/database/DataSnapshot;", "snapshot", "", "previousChildName", "<init>", "(Lcom/google/firebase/database/DataSnapshot;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/firebase/database/DataSnapshot;", "getSnapshot", "()Lcom/google/firebase/database/DataSnapshot;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getPreviousChildName", "com.google.firebase-firebase-database"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Changed extends ChildEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataSnapshot f42806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f42807b;

        public Changed(DataSnapshot r3, String r4) {
            Intrinsics.h(r3, "snapshot");
            super(null);
            this.f42806a = r3;
            this.f42807b = r4;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Changed) == true) goto L8;
            return false;
        L8:
            Changed r6 = (Changed) r5;
            if (Intrinsics.c(this.f42806a, r6.f42806a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f42807b, r6.f42807b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            int r3 = this.f42806a.hashCode() * 31;
            String r4 = this.f42807b;
            if (r4 != null) goto L5;
            int r5 = 0;
        L7:
            return r3 + r5;
        L5:
            r5 = r4.hashCode();
            goto L7
        }

        public String toString() {
            return "Changed(snapshot=" + this.f42806a + ", previousChildName=" + this.f42807b + ')';
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/google/firebase/database/ChildEvent$Moved;", "Lcom/google/firebase/database/ChildEvent;", "Lcom/google/firebase/database/DataSnapshot;", "snapshot", "", "previousChildName", "<init>", "(Lcom/google/firebase/database/DataSnapshot;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/firebase/database/DataSnapshot;", "getSnapshot", "()Lcom/google/firebase/database/DataSnapshot;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getPreviousChildName", "com.google.firebase-firebase-database"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Moved extends ChildEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataSnapshot f42808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f42809b;

        public Moved(DataSnapshot r3, String r4) {
            Intrinsics.h(r3, "snapshot");
            super(null);
            this.f42808a = r3;
            this.f42809b = r4;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Moved) == true) goto L8;
            return false;
        L8:
            Moved r6 = (Moved) r5;
            if (Intrinsics.c(this.f42808a, r6.f42808a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.f42809b, r6.f42809b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            int r3 = this.f42808a.hashCode() * 31;
            String r4 = this.f42809b;
            if (r4 != null) goto L5;
            int r5 = 0;
        L7:
            return r3 + r5;
        L5:
            r5 = r4.hashCode();
            goto L7
        }

        public String toString() {
            return "Moved(snapshot=" + this.f42808a + ", previousChildName=" + this.f42809b + ')';
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/google/firebase/database/ChildEvent$Removed;", "Lcom/google/firebase/database/ChildEvent;", "Lcom/google/firebase/database/DataSnapshot;", "snapshot", "<init>", "(Lcom/google/firebase/database/DataSnapshot;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/firebase/database/DataSnapshot;", "getSnapshot", "()Lcom/google/firebase/database/DataSnapshot;", "com.google.firebase-firebase-database"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Removed extends ChildEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataSnapshot f42810a;

        public Removed(DataSnapshot r3) {
            Intrinsics.h(r3, "snapshot");
            super(null);
            this.f42810a = r3;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Removed) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f42810a, ((Removed) r4).f42810a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.f42810a.hashCode();
        }

        public String toString() {
            return "Removed(snapshot=" + this.f42810a + ')';
        }
    }

    public /* synthetic */ ChildEvent(DefaultConstructorMarker r3) {
        this();
    }

    private ChildEvent() {
    }
}
