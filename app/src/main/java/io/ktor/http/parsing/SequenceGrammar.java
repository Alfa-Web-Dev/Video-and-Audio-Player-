package io.ktor.http.parsing;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Lio/ktor/http/parsing/SequenceGrammar;", "Lio/ktor/http/parsing/Grammar;", "Lio/ktor/http/parsing/ComplexGrammar;", "", "sourceGrammars", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "grammars", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SequenceGrammar extends Grammar implements ComplexGrammar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f83800a;

    public SequenceGrammar(List r4) {
        Intrinsics.h(r4, "sourceGrammars");
        super(null);
        ArrayList r3 = new ArrayList();
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        Object r6 = (Grammar) r5.next();
        if ((r6 instanceof SequenceGrammar) == true) goto L7;
        r3.add(r6);
        goto L4
    L7:
        CollectionsKt.D(r3, ((ComplexGrammar) r6).a());
        goto L4
    L9:
        this.f83800a = r3;
    }

    @Override // io.ktor.http.parsing.ComplexGrammar
    public List a() {
        return this.f83800a;
    }
}
