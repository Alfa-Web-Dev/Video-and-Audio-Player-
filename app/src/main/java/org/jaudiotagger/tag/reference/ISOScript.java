package org.jaudiotagger.tag.reference;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ISOScript {
    private static Map<String, Script> codeMap;
    private static Map<String, Script> descriptionMap;

    public static final enum Script extends Enum<Script> {
        private static final /* synthetic */ Script[] $VALUES = null;
        public static final Script ARABIC = null;
        public static final Script ARMENIAN = null;
        public static final Script AVESTAN = null;
        public static final Script BALINESE = null;
        public static final Script BATAK = null;
        public static final Script BENGALI = null;
        public static final Script BLISSYMBOLS = null;
        public static final Script BOOK_PAHLAVI = null;
        public static final Script BOPOMOFO = null;
        public static final Script BRAHMI = null;
        public static final Script BRAILLE = null;
        public static final Script BUGINESE = null;
        public static final Script BUHID = null;
        public static final Script CANADIAN_SYLLABICS = null;
        public static final Script CARIAN = null;
        public static final Script CHAKMA = null;
        public static final Script CHAM = null;
        public static final Script CHEROKEE = null;
        public static final Script CIRTH = null;
        public static final Script COPTIC = null;
        public static final Script CUNEIFORM_SUMERO_AKKADIAN = null;
        public static final Script CYPRIOT = null;
        public static final Script CYRILLIC = null;
        public static final Script CYRILLIC_OLD_CHURCH_SLAVONIC_VARIANT = null;
        public static final Script DESERET = null;
        public static final Script DEVANAGARI = null;
        public static final Script EGYPTIAN_DEMOTIC = null;
        public static final Script EGYPTIAN_HIERATIC = null;
        public static final Script EGYPTIAN_HIEROGLYPHS = null;
        public static final Script ETHIOPIC = null;
        public static final Script GEORGIAN = null;
        public static final Script GLAGOLITIC = null;
        public static final Script GOTHIC = null;
        public static final Script GREEK = null;
        public static final Script GUJARATI = null;
        public static final Script GURMUKHI = null;
        public static final Script HANGUL = null;
        public static final Script HANUNOO = null;
        public static final Script HAN_HANJA = null;
        public static final Script HAN_SIMPLIFIED = null;
        public static final Script HAN_TRADITIONAL = null;
        public static final Script HEBREW = null;
        public static final Script HIRAGANA = null;
        public static final Script HIRAGANA_KATAKANA = null;
        public static final Script IMPERIAL_ARAMAIC = null;
        public static final Script INDUS = null;
        public static final Script INSCRIPTIONAL_PAHLAVI = null;
        public static final Script INSCRIPTIONAL_PARTHIAN = null;
        public static final Script JAPANESE = null;
        public static final Script JAVANESE = null;
        public static final Script KAITHI = null;
        public static final Script KANNADA = null;
        public static final Script KATAKANA = null;
        public static final Script KAYAH_LI = null;
        public static final Script KHAROSHTHI = null;
        public static final Script KHMER = null;
        public static final Script KHUTSURI = null;
        public static final Script KOREAN = null;
        public static final Script LANNA = null;
        public static final Script LAO = null;
        public static final Script LATIN = null;
        public static final Script LATIN_FRAKTUR_VARIANT = null;
        public static final Script LATIN_GAELIC_VARIANT = null;
        public static final Script LEPCHA = null;
        public static final Script LIMBU = null;
        public static final Script LINEAR_A = null;
        public static final Script LINEAR_B = null;
        public static final Script LYCIAN = null;
        public static final Script LYDIAN = null;
        public static final Script MALAYALAM = null;
        public static final Script MANDAEAN = null;
        public static final Script MANICHAEAN = null;
        public static final Script MATHEMATICAL_NOTATION = null;
        public static final Script MAYAN_HIEROGLYPHS = null;
        public static final Script MEITEI_MAYEK = null;
        public static final Script MEROITIC = null;
        public static final Script MONGOLIAN = null;
        public static final Script MOON = null;
        public static final Script MYANMAR = null;
        public static final Script NKO = null;
        public static final Script OGHAM = null;
        public static final Script OLD_HUNGARIAN = null;
        public static final Script OLD_ITALIC = null;
        public static final Script OLD_PERMIC = null;
        public static final Script OLD_PERSIAN = null;
        public static final Script OL_CHIKI = null;
        public static final Script ORIYA = null;
        public static final Script ORKHON = null;
        public static final Script OSMANYA = null;
        public static final Script PAHAWH_HMONG = null;
        public static final Script PHAGS_PA = null;
        public static final Script PHOENICIAN = null;
        public static final Script POLLARD_PHONETIC = null;
        public static final Script PSALTER_PAHLAVI = null;
        public static final Script REJANG = null;
        public static final Script RONGORONGO = null;
        public static final Script RUNIC = null;
        public static final Script SAMARITAN = null;
        public static final Script SARATI = null;
        public static final Script SAURASHTRA = null;
        public static final Script SHAVIAN = null;
        public static final Script SIGNWRITING = null;
        public static final Script SINHALA = null;
        public static final Script SUNDANESE = null;
        public static final Script SYLOTI_NAGRI = null;
        public static final Script SYMBOLS = null;
        public static final Script SYRIAC = null;
        public static final Script SYRIAC_EASTERN_VARIANT = null;
        public static final Script SYRIAC_ESTRANGELO_VARIANT = null;
        public static final Script SYRIAC_WESTERN_VARIANT = null;
        public static final Script TAGALOG = null;
        public static final Script TAGBANWA = null;
        public static final Script TAI_LE = null;
        public static final Script TAI_LUE = null;
        public static final Script TAI_VIET = null;
        public static final Script TAMIL = null;
        public static final Script TELUGU = null;
        public static final Script TENGWAR = null;
        public static final Script THAANA = null;
        public static final Script THAI = null;
        public static final Script TIBETAN = null;
        public static final Script TIFINAGH = null;
        public static final Script UGARITIC = null;
        public static final Script VAI = null;
        public static final Script VISIBLE_SPEECH = null;
        public static final Script YI = null;
        private String code;
        private String description;

        static {
            Script r3 = new Script("ARABIC", 0, "Arab", "Arabic");
            ARABIC = r3;
            Script r4 = new Script("IMPERIAL_ARAMAIC", 1, "Armi", "Imperial Aramaic");
            IMPERIAL_ARAMAIC = r4;
            Script r5 = new Script("ARMENIAN", 2, "Armn", "Armenian");
            ARMENIAN = r5;
            Script r6 = new Script("AVESTAN", 3, "Avst", "Avestan");
            AVESTAN = r6;
            Script r7 = new Script("BALINESE", 4, "Bali", "Balinese");
            BALINESE = r7;
            Script r8 = new Script("BATAK", 5, "Batk", "Batak");
            BATAK = r8;
            Script r9 = new Script("BENGALI", 6, "Beng", "Bengali");
            BENGALI = r9;
            Script r10 = new Script("BLISSYMBOLS", 7, "Blis", "Blissymbols");
            BLISSYMBOLS = r10;
            Script r11 = new Script("BOPOMOFO", 8, "Bopo", "Bopomofo");
            BOPOMOFO = r11;
            Script r12 = new Script("BRAHMI", 9, "Brah", "Brahmi");
            BRAHMI = r12;
            Script r13 = new Script("BRAILLE", 10, "Brai", "Braille");
            BRAILLE = r13;
            Script r14 = new Script("BUGINESE", 11, "Bugi", "Buginese");
            BUGINESE = r14;
            Script r15 = new Script("BUHID", 12, "Buhd", "Buhid");
            BUHID = r15;
            Script r16 = new Script("CHAKMA", 13, "Cakm", "Chakma");
            CHAKMA = r16;
            Script r17 = new Script("CANADIAN_SYLLABICS", 14, "Cans", "Canadian Syllabics");
            CANADIAN_SYLLABICS = r17;
            Script r18 = new Script("CARIAN", 15, "Cari", "Carian");
            CARIAN = r18;
            Script r19 = new Script("CHAM", 16, "Cham", "Cham");
            CHAM = r19;
            Script r20 = new Script("CHEROKEE", 17, "Cher", "Cherokee");
            CHEROKEE = r20;
            Script r21 = new Script("CIRTH", 18, "Cirt", "Cirth");
            CIRTH = r21;
            Script r22 = new Script("COPTIC", 19, "Copt", "Coptic");
            COPTIC = r22;
            Script r23 = new Script("CYPRIOT", 20, "Cprt", "Cypriot");
            CYPRIOT = r23;
            Script r24 = new Script("CYRILLIC", 21, "Cyrl", "Cyrillic");
            CYRILLIC = r24;
            Script r25 = new Script("CYRILLIC_OLD_CHURCH_SLAVONIC_VARIANT", 22, "Cyrs", "Cyrillic (Old Church Slavonic variant)");
            CYRILLIC_OLD_CHURCH_SLAVONIC_VARIANT = r25;
            Script r26 = new Script("DEVANAGARI", 23, "Deva", "Devanagari");
            DEVANAGARI = r26;
            Script r27 = new Script("DESERET", 24, "Dsrt", "Deseret");
            DESERET = r27;
            Script r28 = new Script("EGYPTIAN_DEMOTIC", 25, "Egyd", "Egyptian demotic");
            EGYPTIAN_DEMOTIC = r28;
            Script r29 = new Script("EGYPTIAN_HIERATIC", 26, "Egyh", "Egyptian hieratic");
            EGYPTIAN_HIERATIC = r29;
            Script r30 = new Script("EGYPTIAN_HIEROGLYPHS", 27, "Egyp", "Egyptian hieroglyphs");
            EGYPTIAN_HIEROGLYPHS = r30;
            Script r31 = new Script("ETHIOPIC", 28, "Ethi", "Ethiopic");
            ETHIOPIC = r31;
            Script r32 = new Script("KHUTSURI", 29, "Geok", "Khutsuri");
            KHUTSURI = r32;
            Script r33 = new Script("GEORGIAN", 30, "Geor", "Georgian");
            GEORGIAN = r33;
            Script r34 = new Script("GLAGOLITIC", 31, "Glag", "Glagolitic");
            GLAGOLITIC = r34;
            Script r35 = new Script("GOTHIC", 32, "Goth", "Gothic");
            GOTHIC = r35;
            Script r36 = new Script("GREEK", 33, "Grek", "Greek");
            GREEK = r36;
            Script r37 = new Script("GUJARATI", 34, "Gujr", "Gujarati");
            GUJARATI = r37;
            Script r38 = new Script("GURMUKHI", 35, "Guru", "Gurmukhi");
            GURMUKHI = r38;
            Script r39 = new Script("HANGUL", 36, "Hang", "Hangul");
            HANGUL = r39;
            Script r40 = new Script("HAN_HANJA", 37, "Hani", "Han (Hanzi, Kanji, Hanja)");
            HAN_HANJA = r40;
            Script r41 = new Script("HANUNOO", 38, "Hano", "Hanunoo");
            HANUNOO = r41;
            Script r42 = new Script("HAN_SIMPLIFIED", 39, "Hans", "Han (Simplified variant)");
            HAN_SIMPLIFIED = r42;
            Script r43 = new Script("HAN_TRADITIONAL", 40, "Hant", "Han (Traditional variant)");
            HAN_TRADITIONAL = r43;
            Script r44 = new Script("HEBREW", 41, "Hebr", "Hebrew");
            HEBREW = r44;
            Script r45 = new Script("HIRAGANA", 42, "Hira", "Hiragana");
            HIRAGANA = r45;
            Script r46 = new Script("PAHAWH_HMONG", 43, "Hmng", "Pahawh Hmong");
            PAHAWH_HMONG = r46;
            Script r47 = new Script("HIRAGANA_KATAKANA", 44, "Hrkt", "Hiragana + Katakana");
            HIRAGANA_KATAKANA = r47;
            Script r48 = new Script("OLD_HUNGARIAN", 45, "Hung", "Old Hungarian");
            OLD_HUNGARIAN = r48;
            Script r49 = new Script("INDUS", 46, "Inds", "Indus");
            INDUS = r49;
            Script r50 = new Script("OLD_ITALIC", 47, "Ital", "Old Italic");
            OLD_ITALIC = r50;
            Script r51 = new Script("JAVANESE", 48, "Java", "Javanese");
            JAVANESE = r51;
            Script r52 = new Script(ViewHierarchyConstants.JAPANESE, 49, "Jpan", "Japanese");
            JAPANESE = r52;
            Script r53 = new Script("KAYAH_LI", 50, "Kali", "Kayah Li");
            KAYAH_LI = r53;
            Script r54 = new Script("KATAKANA", 51, "Kana", "Katakana");
            KATAKANA = r54;
            Script r55 = new Script("KHAROSHTHI", 52, "Khar", "Kharoshthi");
            KHAROSHTHI = r55;
            Script r56 = new Script("KHMER", 53, "Khmr", "Khmer");
            KHMER = r56;
            Script r57 = new Script("KANNADA", 54, "Knda", "Kannada");
            KANNADA = r57;
            Script r58 = new Script("KOREAN", 55, "Kore", "Korean");
            KOREAN = r58;
            Script r59 = new Script("KAITHI", 56, "Kthi", "Kaithi");
            KAITHI = r59;
            Script r60 = new Script("LANNA", 57, "Lana", "Lanna");
            LANNA = r60;
            Script r61 = new Script("LAO", 58, "Laoo", "Lao");
            LAO = r61;
            Script r62 = new Script("LATIN_FRAKTUR_VARIANT", 59, "Latf", "Latin (Fraktur variant)");
            LATIN_FRAKTUR_VARIANT = r62;
            Script r63 = new Script("LATIN_GAELIC_VARIANT", 60, "Latg", "Latin (Gaelic variant)");
            LATIN_GAELIC_VARIANT = r63;
            Script r64 = new Script("LATIN", 61, "Latn", "Latin");
            LATIN = r64;
            Script r65 = new Script("LEPCHA", 62, "Lepc", "Lepcha");
            LEPCHA = r65;
            Script r66 = new Script("LIMBU", 63, "Limb", "Limbu");
            LIMBU = r66;
            Script r67 = new Script("LINEAR_A", 64, "Lina", "Linear A");
            LINEAR_A = r67;
            Script r68 = new Script("LINEAR_B", 65, "Linb", "Linear B");
            LINEAR_B = r68;
            Script r69 = new Script("LYCIAN", 66, "Lyci", "Lycian");
            LYCIAN = r69;
            Script r70 = new Script("LYDIAN", 67, "Lydi", "Lydian");
            LYDIAN = r70;
            Script r71 = new Script("MANDAEAN", 68, "Mand", "Mandaean");
            MANDAEAN = r71;
            Script r72 = new Script("MANICHAEAN", 69, "Mani", "Manichaean");
            MANICHAEAN = r72;
            Script r73 = new Script("MAYAN_HIEROGLYPHS", 70, "Maya", "Mayan hieroglyphs");
            MAYAN_HIEROGLYPHS = r73;
            Script r74 = new Script("MEROITIC", 71, "Mero", "Meroitic");
            MEROITIC = r74;
            Script r75 = new Script("MALAYALAM", 72, "Mlym", "Malayalam");
            MALAYALAM = r75;
            Script r76 = new Script("MONGOLIAN", 73, "Mong", "Mongolian");
            MONGOLIAN = r76;
            Script r77 = new Script("MOON", 74, "Moon", "Moon");
            MOON = r77;
            Script r78 = new Script("MEITEI_MAYEK", 75, "Mtei", "Meitei Mayek");
            MEITEI_MAYEK = r78;
            Script r79 = new Script("MYANMAR", 76, "Mymr", "Myanmar");
            MYANMAR = r79;
            Script r80 = new Script("NKO", 77, "Nkoo", "N'ko");
            NKO = r80;
            Script r81 = new Script("OGHAM", 78, "Ogam", "Ogham");
            OGHAM = r81;
            Script r82 = new Script("OL_CHIKI", 79, "Olck", "Ol Chiki");
            OL_CHIKI = r82;
            Script r83 = new Script("ORKHON", 80, "Orkh", "Orkhon");
            ORKHON = r83;
            Script r84 = new Script("ORIYA", 81, "Orya", "Oriya");
            ORIYA = r84;
            Script r85 = new Script("OSMANYA", 82, "Osma", "Osmanya");
            OSMANYA = r85;
            Script r86 = new Script("OLD_PERMIC", 83, "Perm", "Old Permic");
            OLD_PERMIC = r86;
            Script r87 = new Script("PHAGS_PA", 84, "Phag", "Phags-pa");
            PHAGS_PA = r87;
            Script r88 = new Script("INSCRIPTIONAL_PAHLAVI", 85, "Phli", "Inscriptional Pahlavi");
            INSCRIPTIONAL_PAHLAVI = r88;
            Script r89 = new Script("PSALTER_PAHLAVI", 86, "Phlp", "Psalter Pahlavi");
            PSALTER_PAHLAVI = r89;
            Script r90 = new Script("BOOK_PAHLAVI", 87, "Phlv", "Book Pahlavi");
            BOOK_PAHLAVI = r90;
            Script r91 = new Script("PHOENICIAN", 88, "Phnx", "Phoenician");
            PHOENICIAN = r91;
            Script r92 = new Script("POLLARD_PHONETIC", 89, "Plrd", "Pollard Phonetic");
            POLLARD_PHONETIC = r92;
            Script r93 = new Script("INSCRIPTIONAL_PARTHIAN", 90, "Prti", "Inscriptional Parthian");
            INSCRIPTIONAL_PARTHIAN = r93;
            Script r94 = new Script("REJANG", 91, "Rjng", "Rejang");
            REJANG = r94;
            Script r95 = new Script("RONGORONGO", 92, "Roro", "Rongorongo");
            RONGORONGO = r95;
            Script r96 = new Script("RUNIC", 93, "Runr", "Runic");
            RUNIC = r96;
            Script r97 = new Script("SAMARITAN", 94, "Samr", "Samaritan");
            SAMARITAN = r97;
            Script r98 = new Script("SARATI", 95, "Sara", "Sarati");
            SARATI = r98;
            Script r99 = new Script("SAURASHTRA", 96, "Saur", "Saurashtra");
            SAURASHTRA = r99;
            Script r100 = new Script("SIGNWRITING", 97, "Sgnw", "SignWriting");
            SIGNWRITING = r100;
            Script r101 = new Script("SHAVIAN", 98, "Shaw", "Shavian");
            SHAVIAN = r101;
            Script r102 = new Script("SINHALA", 99, "Sinh", "Sinhala");
            SINHALA = r102;
            Script r103 = new Script("SUNDANESE", 100, "Sund", "Sundanese");
            SUNDANESE = r103;
            Script r104 = new Script("SYLOTI_NAGRI", 101, "Sylo", "Syloti Nagri");
            SYLOTI_NAGRI = r104;
            Script r105 = new Script("SYRIAC", 102, "Syrc", "Syriac");
            SYRIAC = r105;
            Script r106 = new Script("SYRIAC_ESTRANGELO_VARIANT", 103, "Syre", "Syriac (Estrangelo variant)");
            SYRIAC_ESTRANGELO_VARIANT = r106;
            Script r107 = new Script("SYRIAC_WESTERN_VARIANT", 104, "Syrj", "Syriac (Western variant)");
            SYRIAC_WESTERN_VARIANT = r107;
            Script r108 = new Script("SYRIAC_EASTERN_VARIANT", 105, "Syrn", "Syriac (Eastern variant)");
            SYRIAC_EASTERN_VARIANT = r108;
            Script r109 = new Script("TAGBANWA", 106, "Tagb", "Tagbanwa");
            TAGBANWA = r109;
            Script r110 = new Script("TAI_LE", 107, "Tale", "Tai Le");
            TAI_LE = r110;
            Script r111 = new Script("TAI_LUE", 108, "Talu", "Tai Lue");
            TAI_LUE = r111;
            Script r112 = new Script("TAMIL", 109, "Taml", "Tamil");
            TAMIL = r112;
            Script r113 = new Script("TAI_VIET", 110, "Tavt", "Tai Viet");
            TAI_VIET = r113;
            Script r114 = new Script("TELUGU", 111, "Telu", "Telugu");
            TELUGU = r114;
            Script r115 = new Script("TENGWAR", Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, "Teng", "Tengwar");
            TENGWAR = r115;
            Script r116 = new Script("TIFINAGH", Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, "Tfng", "Tifinagh");
            TIFINAGH = r116;
            Script r117 = new Script("TAGALOG", Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, "Tglg", "Tagalog");
            TAGALOG = r117;
            Script r118 = new Script("THAANA", Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, "Thaa", "Thaana");
            THAANA = r118;
            Script r119 = new Script("THAI", 116, "Thai", "Thai");
            THAI = r119;
            Script r120 = new Script("TIBETAN", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, "Tibt", "Tibetan");
            TIBETAN = r120;
            Script r121 = new Script("UGARITIC", Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, "Ugar", "Ugaritic");
            UGARITIC = r121;
            Script r122 = new Script("VAI", Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, "Vaii", "Vai");
            VAI = r122;
            Script r123 = new Script("VISIBLE_SPEECH", AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, "Visp", "Visible Speech");
            VISIBLE_SPEECH = r123;
            Script r124 = new Script("OLD_PERSIAN", Sdk.SDKError.Reason.TPAT_ERROR_VALUE, "Xpeo", "Old Persian");
            OLD_PERSIAN = r124;
            Script r125 = new Script("CUNEIFORM_SUMERO_AKKADIAN", 122, "Xsux", "Cuneiform, Sumero-Akkadian");
            CUNEIFORM_SUMERO_AKKADIAN = r125;
            Script r126 = new Script("YI", Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, "Yiii", "Yi");
            YI = r126;
            Script r127 = new Script("MATHEMATICAL_NOTATION", Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, "Zmth", "Mathematical notation");
            MATHEMATICAL_NOTATION = r127;
            Script r128 = new Script("SYMBOLS", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, "Zsym", "Symbols");
            SYMBOLS = r128;
            $VALUES = new Script[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128};
        }

        private Script(String r3, int r4, String r5, String r6) {
            super(r3, r4);
            this.code = r5;
            this.description = r6;
        }

        static /* synthetic */ String access$000(Script r3) {
            return r3.code;
        }

        static /* synthetic */ String access$100(Script r3) {
            return r3.description;
        }

        public static Script valueOf(String r3) {
            return (Script) Enum.valueOf(Script.class, r3);
        }

        public static Script[] values() {
            return (Script[]) $VALUES.clone();
        }

        public String getCode() {
            return this.code;
        }

        public String getDescription() {
            return this.description;
        }

        @Override // java.lang.Enum
        public String toString() {
            return getDescription();
        }
    }

    static {
        codeMap = new HashMap();
        Script[] r3 = Script.values();
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        Script r7 = r3[r6];
        codeMap.put(Script.access$000(r7), r7);
        r6 = r6 + 1;
        goto L3
    L5:
        descriptionMap = new HashMap();
        Script[] r8 = Script.values();
        int r9 = r8.length;
    L6:
        if (r5 >= r9) goto L8;
        Script r10 = r8[r5];
        descriptionMap.put(Script.access$100(r10), r10);
        r5 = r5 + 1;
        goto L6
    }

    public ISOScript() {
    }

    public static String[] getDescriptionsAsArray() {
        ArrayList r3 = new ArrayList();
        Script[] r4 = Script.values();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L6;
        r3.add(Script.access$100(r4[r6]));
        r6 = r6 + 1;
        goto L3
    L6:
        return (String[]) r3.toArray(new String[0]);
    }

    public static Script getScriptByCode(String r3) {
        return codeMap.get(r3);
    }

    public static Script getScriptByDescription(String r3) {
        return descriptionMap.get(r3);
    }
}
