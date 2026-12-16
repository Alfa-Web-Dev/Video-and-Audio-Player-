package com.tiktok.appevents.contents;

/* JADX INFO: loaded from: classes6.dex */
public interface TTContentsEventConstants {

    public interface ContentsEventName {
        public static final String EVENT_NAME_ADD_TO_CARD = "AddToCart";
        public static final String EVENT_NAME_ADD_TO_WISHLIST = "AddToWishlist";
        public static final String EVENT_NAME_CHECK_OUT = "Checkout";
        public static final String EVENT_NAME_PURCHASE = "Purchase";
        public static final String EVENT_NAME_VIEW_CONTENT = "ViewContent";
    }

    public static final enum Currency extends Enum<Currency> {
        private static final /* synthetic */ Currency[] $VALUES = null;
        public static final Currency AED = null;
        public static final Currency ARS = null;
        public static final Currency AUD = null;
        public static final Currency BDT = null;
        public static final Currency BGN = null;
        public static final Currency BHD = null;
        public static final Currency BIF = null;
        public static final Currency BOB = null;
        public static final Currency BRL = null;
        public static final Currency CAD = null;
        public static final Currency CHF = null;
        public static final Currency CLP = null;
        public static final Currency CNY = null;
        public static final Currency COP = null;
        public static final Currency CRC = null;
        public static final Currency CZK = null;
        public static final Currency DKK = null;
        public static final Currency DZD = null;
        public static final Currency EGP = null;
        public static final Currency EUR = null;
        public static final Currency GBP = null;
        public static final Currency GTQ = null;
        public static final Currency HKD = null;
        public static final Currency HNL = null;
        public static final Currency HUF = null;
        public static final Currency IDR = null;
        public static final Currency ILS = null;
        public static final Currency INR = null;
        public static final Currency IQD = null;
        public static final Currency ISK = null;
        public static final Currency JOD = null;
        public static final Currency JPY = null;
        public static final Currency KES = null;
        public static final Currency KHR = null;
        public static final Currency KRW = null;
        public static final Currency KWD = null;
        public static final Currency KZT = null;
        public static final Currency LBP = null;
        public static final Currency MAD = null;
        public static final Currency MOP = null;
        public static final Currency MXN = null;
        public static final Currency MYR = null;
        public static final Currency NGN = null;
        public static final Currency NIO = null;
        public static final Currency NOK = null;
        public static final Currency NZD = null;
        public static final Currency OMR = null;
        public static final Currency PEN = null;
        public static final Currency PHP = null;
        public static final Currency PKR = null;
        public static final Currency PLN = null;
        public static final Currency PYG = null;
        public static final Currency QAR = null;
        public static final Currency RON = null;
        public static final Currency RUB = null;
        public static final Currency SAR = null;
        public static final Currency SEK = null;
        public static final Currency SGD = null;
        public static final Currency THB = null;
        public static final Currency TRY = null;
        public static final Currency TWD = null;
        public static final Currency TZS = null;
        public static final Currency UAH = null;
        public static final Currency USD = null;
        public static final Currency VES = null;
        public static final Currency VND = null;
        public static final Currency ZAR = null;

        static {
            Currency r3 = new Currency("AED", 0);
            AED = r3;
            Currency r4 = new Currency("ARS", 1);
            ARS = r4;
            Currency r5 = new Currency("AUD", 2);
            AUD = r5;
            Currency r6 = new Currency("BDT", 3);
            BDT = r6;
            Currency r7 = new Currency("BHD", 4);
            BHD = r7;
            Currency r8 = new Currency("BIF", 5);
            BIF = r8;
            Currency r9 = new Currency("BOB", 6);
            BOB = r9;
            Currency r10 = new Currency("BRL", 7);
            BRL = r10;
            Currency r11 = new Currency("CAD", 8);
            CAD = r11;
            Currency r12 = new Currency("CHF", 9);
            CHF = r12;
            Currency r13 = new Currency("CLP", 10);
            CLP = r13;
            Currency r14 = new Currency("CNY", 11);
            CNY = r14;
            Currency r15 = new Currency("COP", 12);
            COP = r15;
            Currency r16 = new Currency("CRC", 13);
            CRC = r16;
            Currency r17 = new Currency("CZK", 14);
            CZK = r17;
            Currency r18 = new Currency("DKK", 15);
            DKK = r18;
            Currency r19 = new Currency("DZD", 16);
            DZD = r19;
            Currency r20 = new Currency("EGP", 17);
            EGP = r20;
            Currency r21 = new Currency("EUR", 18);
            EUR = r21;
            Currency r22 = new Currency("GBP", 19);
            GBP = r22;
            Currency r23 = new Currency("GTQ", 20);
            GTQ = r23;
            Currency r24 = new Currency("HKD", 21);
            HKD = r24;
            Currency r25 = new Currency("HNL", 22);
            HNL = r25;
            Currency r26 = new Currency("HUF", 23);
            HUF = r26;
            Currency r27 = new Currency("IDR", 24);
            IDR = r27;
            Currency r28 = new Currency("ILS", 25);
            ILS = r28;
            Currency r29 = new Currency("INR", 26);
            INR = r29;
            Currency r30 = new Currency("ISK", 27);
            ISK = r30;
            Currency r31 = new Currency("JPY", 28);
            JPY = r31;
            Currency r32 = new Currency("KES", 29);
            KES = r32;
            Currency r33 = new Currency("KHR", 30);
            KHR = r33;
            Currency r34 = new Currency("KRW", 31);
            KRW = r34;
            Currency r35 = new Currency("KWD", 32);
            KWD = r35;
            Currency r36 = new Currency("KZT", 33);
            KZT = r36;
            Currency r37 = new Currency("MAD", 34);
            MAD = r37;
            Currency r38 = new Currency("MOP", 35);
            MOP = r38;
            Currency r39 = new Currency("MXN", 36);
            MXN = r39;
            Currency r40 = new Currency("MYR", 37);
            MYR = r40;
            Currency r41 = new Currency("NGN", 38);
            NGN = r41;
            Currency r42 = new Currency("NIO", 39);
            NIO = r42;
            Currency r43 = new Currency("NOK", 40);
            NOK = r43;
            Currency r44 = new Currency("NZD", 41);
            NZD = r44;
            Currency r45 = new Currency("OMR", 42);
            OMR = r45;
            Currency r46 = new Currency("PEN", 43);
            PEN = r46;
            Currency r47 = new Currency("PHP", 44);
            PHP = r47;
            Currency r48 = new Currency("PKR", 45);
            PKR = r48;
            Currency r49 = new Currency("PLN", 46);
            PLN = r49;
            Currency r50 = new Currency("PYG", 47);
            PYG = r50;
            Currency r51 = new Currency("QAR", 48);
            QAR = r51;
            Currency r52 = new Currency("RON", 49);
            RON = r52;
            Currency r53 = new Currency("RUB", 50);
            RUB = r53;
            Currency r54 = new Currency("SAR", 51);
            SAR = r54;
            Currency r55 = new Currency("SEK", 52);
            SEK = r55;
            Currency r56 = new Currency("SGD", 53);
            SGD = r56;
            Currency r57 = new Currency("THB", 54);
            THB = r57;
            Currency r58 = new Currency("TRY", 55);
            TRY = r58;
            Currency r59 = new Currency("TWD", 56);
            TWD = r59;
            Currency r60 = new Currency("UAH", 57);
            UAH = r60;
            Currency r61 = new Currency("USD", 58);
            USD = r61;
            Currency r62 = new Currency("VES", 59);
            VES = r62;
            Currency r63 = new Currency("VND", 60);
            VND = r63;
            Currency r64 = new Currency("ZAR", 61);
            ZAR = r64;
            Currency r65 = new Currency("BGN", 62);
            BGN = r65;
            Currency r66 = new Currency("IQD", 63);
            IQD = r66;
            Currency r67 = new Currency("JOD", 64);
            JOD = r67;
            Currency r68 = new Currency("LBP", 65);
            LBP = r68;
            Currency r69 = new Currency("TZS", 66);
            TZS = r69;
            $VALUES = new Currency[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69};
        }

        private Currency(String r3, int r4) {
            super(r3, r4);
        }

        public static Currency valueOf(String r3) {
            return (Currency) Enum.valueOf(Currency.class, r3);
        }

        public static Currency[] values() {
            return (Currency[]) $VALUES.clone();
        }
    }

    public interface Params {
        public static final String EVENT_PROPERTY_CONTENTS = "contents";
        public static final String EVENT_PROPERTY_CONTENT_ID = "content_id";
        public static final String EVENT_PROPERTY_CONTENT_TYPE = "content_type";
        public static final String EVENT_PROPERTY_CURRENCY = "currency";
        public static final String EVENT_PROPERTY_DESCRIPTION = "description";
        public static final String EVENT_PROPERTY_ORDER_ID = "order_id";
        public static final String EVENT_PROPERTY_VALUE = "value";
    }
}
