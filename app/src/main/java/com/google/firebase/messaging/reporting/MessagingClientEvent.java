package com.google.firebase.messaging.reporting;

import com.google.firebase.encoders.proto.ProtoEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class MessagingClientEvent {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final MessagingClientEvent f44371p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f44372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MessageType f44375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SDKPlatform f44376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f44377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f44378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f44379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f44380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f44381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f44382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Event f44383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f44384m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f44385n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f44386o;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f44387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f44388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f44389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private MessageType f44390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private SDKPlatform f44391e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f44392f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f44393g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f44394h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f44395i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f44396j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f44397k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Event f44398l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f44399m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f44400n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f44401o;

        Builder() {
            this.f44387a = 0;
            this.f44388b = "";
            this.f44389c = "";
            this.f44390d = MessageType.f44407b;
            this.f44391e = SDKPlatform.f44413b;
            this.f44392f = "";
            this.f44393g = "";
            this.f44394h = 0;
            this.f44395i = 0;
            this.f44396j = "";
            this.f44397k = 0;
            this.f44398l = Event.f44402b;
            this.f44399m = "";
            this.f44400n = 0;
            this.f44401o = "";
        }

        public MessagingClientEvent a() {
            return new MessagingClientEvent(this.f44387a, this.f44388b, this.f44389c, this.f44390d, this.f44391e, this.f44392f, this.f44393g, this.f44394h, this.f44395i, this.f44396j, this.f44397k, this.f44398l, this.f44399m, this.f44400n, this.f44401o);
        }

        public Builder b(String r3) {
            this.f44399m = r3;
            return this;
        }

        public Builder c(String r3) {
            this.f44393g = r3;
            return this;
        }

        public Builder d(String r3) {
            this.f44401o = r3;
            return this;
        }

        public Builder e(Event r3) {
            this.f44398l = r3;
            return this;
        }

        public Builder f(String r3) {
            this.f44389c = r3;
            return this;
        }

        public Builder g(String r3) {
            this.f44388b = r3;
            return this;
        }

        public Builder h(MessageType r3) {
            this.f44390d = r3;
            return this;
        }

        public Builder i(String r3) {
            this.f44392f = r3;
            return this;
        }

        public Builder j(int r3) {
            this.f44394h = r3;
            return this;
        }

        public Builder k(long r3) {
            this.f44387a = r3;
            return this;
        }

        public Builder l(SDKPlatform r3) {
            this.f44391e = r3;
            return this;
        }

        public Builder m(String r3) {
            this.f44396j = r3;
            return this;
        }

        public Builder n(int r3) {
            this.f44395i = r3;
            return this;
        }
    }

    public static final enum Event extends Enum<Event> implements ProtoEnum {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Event f44402b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Event f44403c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Event f44404d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ Event[] f44405e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44406a;

        static {
            f44402b = new Event("UNKNOWN_EVENT", 0, 0);
            f44403c = new Event("MESSAGE_DELIVERED", 1, 1);
            f44404d = new Event("MESSAGE_OPEN", 2, 2);
            f44405e = d();
        }

        private Event(String r3, int r4, int r5) {
            super(r3, r4);
            this.f44406a = r5;
        }

        private static /* synthetic */ Event[] d() {
            return new Event[]{f44402b, f44403c, f44404d};
        }

        public static Event valueOf(String r3) {
            return (Event) Enum.valueOf(Event.class, r3);
        }

        public static Event[] values() {
            return (Event[]) f44405e.clone();
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f44406a;
        }
    }

    public static final enum MessageType extends Enum<MessageType> implements ProtoEnum {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MessageType f44407b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MessageType f44408c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final MessageType f44409d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final MessageType f44410e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ MessageType[] f44411f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44412a;

        static {
            f44407b = new MessageType("UNKNOWN", 0, 0);
            f44408c = new MessageType("DATA_MESSAGE", 1, 1);
            f44409d = new MessageType("TOPIC", 2, 2);
            f44410e = new MessageType("DISPLAY_NOTIFICATION", 3, 3);
            f44411f = d();
        }

        private MessageType(String r3, int r4, int r5) {
            super(r3, r4);
            this.f44412a = r5;
        }

        private static /* synthetic */ MessageType[] d() {
            return new MessageType[]{f44407b, f44408c, f44409d, f44410e};
        }

        public static MessageType valueOf(String r3) {
            return (MessageType) Enum.valueOf(MessageType.class, r3);
        }

        public static MessageType[] values() {
            return (MessageType[]) f44411f.clone();
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f44412a;
        }
    }

    public static final enum SDKPlatform extends Enum<SDKPlatform> implements ProtoEnum {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final SDKPlatform f44413b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final SDKPlatform f44414c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final SDKPlatform f44415d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final SDKPlatform f44416e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ SDKPlatform[] f44417f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44418a;

        static {
            f44413b = new SDKPlatform("UNKNOWN_OS", 0, 0);
            f44414c = new SDKPlatform("ANDROID", 1, 1);
            f44415d = new SDKPlatform("IOS", 2, 2);
            f44416e = new SDKPlatform("WEB", 3, 3);
            f44417f = d();
        }

        private SDKPlatform(String r3, int r4, int r5) {
            super(r3, r4);
            this.f44418a = r5;
        }

        private static /* synthetic */ SDKPlatform[] d() {
            return new SDKPlatform[]{f44413b, f44414c, f44415d, f44416e};
        }

        public static SDKPlatform valueOf(String r3) {
            return (SDKPlatform) Enum.valueOf(SDKPlatform.class, r3);
        }

        public static SDKPlatform[] values() {
            return (SDKPlatform[]) f44417f.clone();
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f44418a;
        }
    }

    static {
        f44371p = new Builder().a();
    }

    MessagingClientEvent(long r3, String r4, String r5, MessageType r6, SDKPlatform r7, String r8, String r9, int r10, int r11, String r12, long r13, Event r14, String r15, long r16, String r18) {
        this.f44372a = r3;
        this.f44373b = r4;
        this.f44374c = r5;
        this.f44375d = r6;
        this.f44376e = r7;
        this.f44377f = r8;
        this.f44378g = r9;
        this.f44379h = r10;
        this.f44380i = r11;
        this.f44381j = r12;
        this.f44382k = r13;
        this.f44383l = r14;
        this.f44384m = r15;
        this.f44385n = r16;
        this.f44386o = r18;
    }

    public static Builder p() {
        return new Builder();
    }

    public String a() {
        return this.f44384m;
    }

    public long b() {
        return this.f44382k;
    }

    public long c() {
        return this.f44385n;
    }

    public String d() {
        return this.f44378g;
    }

    public String e() {
        return this.f44386o;
    }

    public Event f() {
        return this.f44383l;
    }

    public String g() {
        return this.f44374c;
    }

    public String h() {
        return this.f44373b;
    }

    public MessageType i() {
        return this.f44375d;
    }

    public String j() {
        return this.f44377f;
    }

    public int k() {
        return this.f44379h;
    }

    public long l() {
        return this.f44372a;
    }

    public SDKPlatform m() {
        return this.f44376e;
    }

    public String n() {
        return this.f44381j;
    }

    public int o() {
        return this.f44380i;
    }
}
