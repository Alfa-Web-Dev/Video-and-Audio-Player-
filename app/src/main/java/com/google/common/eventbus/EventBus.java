package com.google.common.eventbus;

import com.google.common.base.MoreObjects;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public class EventBus {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f37275b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37276a;

    static final class LoggingHandler implements SubscriberExceptionHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final LoggingHandler f37277a = null;

        static {
            f37277a = new LoggingHandler();
        }

        LoggingHandler() {
        }
    }

    static {
        f37275b = Logger.getLogger(EventBus.class.getName());
    }

    public String toString() {
        return MoreObjects.c(this).j(this.f37276a).toString();
    }
}
