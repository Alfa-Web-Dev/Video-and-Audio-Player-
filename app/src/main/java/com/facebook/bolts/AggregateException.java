package com.facebook.bolts;

import androidx.core.app.NotificationCompat;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00060\u0001j\u0002`\u0002:\u0001\u000eB!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\rH\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/facebook/bolts/AggregateException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "detailMessage", "", "innerThrowables", "", "", "(Ljava/lang/String;Ljava/util/List;)V", "printStackTrace", "", NotificationCompat.CATEGORY_ERROR, "Ljava/io/PrintStream;", "Ljava/io/PrintWriter;", "Companion", "facebook-bolts_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AggregateException extends Exception {

    @NotNull
    public static final Companion Companion = null;
    private static final long serialVersionUID = 1;

    @NotNull
    private final List<Throwable> innerThrowables;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/facebook/bolts/AggregateException$Companion;", "", "()V", "serialVersionUID", "", "facebook-bolts_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public AggregateException(@Nullable String r3, @Nullable List<? extends Throwable> r4) {
        if (r4 != null) goto L4;
    L6:
        Throwable r5 = null;
    L7:
        super(r3, r5);
        if (r4 != null) goto L10;
        r4 = CollectionsKt.n();
    L10:
        List<Throwable> r6 = Collections.unmodifiableList(r4);
        Intrinsics.g(r6, "unmodifiableList(innerThrowables ?: emptyList())");
        this.innerThrowables = r6;
        return;
    L4:
        if (r4.isEmpty() == true) goto L6;
        r5 = r4.get(0);
        goto L7
    }

    @Override // java.lang.Throwable
    public void printStackTrace(@NotNull PrintStream r6) {
        Intrinsics.h(r6, NotificationCompat.CATEGORY_ERROR);
        super.printStackTrace(r6);
        Iterator<Throwable> r3 = this.innerThrowables.iterator();
        int r4 = -1;
    L4:
        if (r3.hasNext() == false) goto L9;
        Throwable r5 = r3.next();
        r6.append("\n");
        r6.append("  Inner throwable #");
        r4 = r4 + 1;
        r6.append(String.valueOf(r4));
        r6.append(": ");
        if (r5 == null) goto L8;
        r5.printStackTrace(r6);
    L8:
        r6.append("\n");
        goto L4
    }

    @Override // java.lang.Throwable
    public void printStackTrace(@NotNull PrintWriter r6) {
        Intrinsics.h(r6, NotificationCompat.CATEGORY_ERROR);
        super.printStackTrace(r6);
        Iterator<Throwable> r3 = this.innerThrowables.iterator();
        int r4 = -1;
    L4:
        if (r3.hasNext() == false) goto L9;
        Throwable r5 = r3.next();
        r6.append("\n");
        r6.append("  Inner throwable #");
        r4 = r4 + 1;
        r6.append(String.valueOf(r4));
        r6.append(": ");
        if (r5 == null) goto L8;
        r5.printStackTrace(r6);
    L8:
        r6.append("\n");
        goto L4
    }
}
