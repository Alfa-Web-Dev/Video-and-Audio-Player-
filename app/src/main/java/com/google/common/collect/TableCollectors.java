package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
@IgnoreJRERequirement
final class TableCollectors {

    /* JADX INFO: renamed from: com.google.common.collect.TableCollectors$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class ImmutableTableCollectorState<R, C, V> {
    }

    @IgnoreJRERequirement
    private static final class MutableCell<R, C, V> extends Tables.AbstractCell<R, C, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f37125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f37126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f37127c;

        @Override // com.google.common.collect.Table.Cell
        public Object d() {
            return this.f37126b;
        }

        @Override // com.google.common.collect.Table.Cell
        public Object g() {
            return this.f37125a;
        }

        @Override // com.google.common.collect.Table.Cell
        public Object getValue() {
            return this.f37127c;
        }
    }
}
