package androidx.room;

import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\t\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00058\u0006X\u0087T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/room/FtsOptions;", "", "<init>", "()V", "TOKENIZER_SIMPLE", "", "TOKENIZER_PORTER", "TOKENIZER_ICU", "TOKENIZER_UNICODE61", "MatchInfo", "Order", "room-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FtsOptions {

    @NotNull
    public static final FtsOptions INSTANCE = null;

    @NotNull
    public static final String TOKENIZER_ICU = "icu";

    @NotNull
    public static final String TOKENIZER_PORTER = "porter";

    @NotNull
    public static final String TOKENIZER_SIMPLE = "simple";

    @RequiresApi(21)
    @NotNull
    public static final String TOKENIZER_UNICODE61 = "unicode61";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/room/FtsOptions$MatchInfo;", "", "<init>", "(Ljava/lang/String;I)V", "FTS3", "FTS4", "room-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final enum MatchInfo extends Enum<MatchInfo> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ MatchInfo[] $VALUES = null;
        public static final MatchInfo FTS3 = null;
        public static final MatchInfo FTS4 = null;

        private static final /* synthetic */ MatchInfo[] $values() {
            return new MatchInfo[]{FTS3, FTS4};
        }

        static {
            FTS3 = new MatchInfo("FTS3", 0);
            FTS4 = new MatchInfo("FTS4", 1);
            MatchInfo[] r3 = $values();
            $VALUES = r3;
            $ENTRIES = EnumEntriesKt.a(r3);
        }

        private MatchInfo(String r3, int r4) {
            super(r3, r4);
        }

        @NotNull
        public static EnumEntries<MatchInfo> getEntries() {
            return $ENTRIES;
        }

        public static MatchInfo valueOf(String r3) {
            return (MatchInfo) Enum.valueOf(MatchInfo.class, r3);
        }

        public static MatchInfo[] values() {
            return (MatchInfo[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/room/FtsOptions$Order;", "", "<init>", "(Ljava/lang/String;I)V", "ASC", "DESC", "room-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final enum Order extends Enum<Order> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ Order[] $VALUES = null;
        public static final Order ASC = null;
        public static final Order DESC = null;

        private static final /* synthetic */ Order[] $values() {
            return new Order[]{ASC, DESC};
        }

        static {
            ASC = new Order("ASC", 0);
            DESC = new Order("DESC", 1);
            Order[] r3 = $values();
            $VALUES = r3;
            $ENTRIES = EnumEntriesKt.a(r3);
        }

        private Order(String r3, int r4) {
            super(r3, r4);
        }

        @NotNull
        public static EnumEntries<Order> getEntries() {
            return $ENTRIES;
        }

        public static Order valueOf(String r3) {
            return (Order) Enum.valueOf(Order.class, r3);
        }

        public static Order[] values() {
            return (Order[]) $VALUES.clone();
        }
    }

    static {
        INSTANCE = new FtsOptions();
    }

    private FtsOptions() {
    }
}
