package com.google.common.eventbus;

import com.google.common.collect.Queues;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class Dispatcher {

    /* JADX INFO: renamed from: com.google.common.eventbus.Dispatcher$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class ImmediateDispatcher extends Dispatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ImmediateDispatcher f37274a = null;

        static {
            f37274a = new ImmediateDispatcher();
        }

        private ImmediateDispatcher() {
        }
    }

    private static final class LegacyAsyncDispatcher extends Dispatcher {

        private static final class EventWithSubscriber {
        }
    }

    private static final class PerThreadQueuedDispatcher extends Dispatcher {

        /* JADX INFO: renamed from: com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher$1, reason: invalid class name */
        class AnonymousClass1 extends ThreadLocal<Queue<Event>> {
            protected Queue a() {
                return Queues.a();
            }

            @Override // java.lang.ThreadLocal
            protected /* bridge */ /* synthetic */ Queue<Event> initialValue() {
                return a();
            }
        }

        /* JADX INFO: renamed from: com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher$2, reason: invalid class name */
        class AnonymousClass2 extends ThreadLocal<Boolean> {
            protected Boolean a() {
                return Boolean.FALSE;
            }

            @Override // java.lang.ThreadLocal
            protected /* bridge */ /* synthetic */ Boolean initialValue() {
                return a();
            }
        }

        private static final class Event {
        }
    }

    Dispatcher() {
    }
}
