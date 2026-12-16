package io.ktor.http;

import io.ktor.util.StringValuesBuilderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lio/ktor/http/HeadersBuilder;", "Lio/ktor/util/StringValuesBuilderImpl;", "", "size", "<init>", "(I)V", "Lio/ktor/http/Headers;", "p", "()Lio/ktor/http/Headers;", "", "name", "", "n", "(Ljava/lang/String;)V", "value", "o", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeadersBuilder extends StringValuesBuilderImpl {
    public HeadersBuilder(int r3) {
        super(true, r3);
    }

    @Override // io.ktor.util.StringValuesBuilderImpl
    protected void n(String r3) {
        Intrinsics.h(r3, "name");
        super.n(r3);
        HttpHeaders.f83520a.a(r3);
    }

    @Override // io.ktor.util.StringValuesBuilderImpl
    protected void o(String r3) {
        Intrinsics.h(r3, "value");
        super.o(r3);
        HttpHeaders.f83520a.b(r3);
    }

    public Headers p() {
        return new HeadersImpl(k());
    }

    public /* synthetic */ HeadersBuilder(int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = 8;
    L5:
        this(r3);
    }
}
