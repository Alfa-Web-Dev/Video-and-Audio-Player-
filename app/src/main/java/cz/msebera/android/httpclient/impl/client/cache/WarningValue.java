package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.client.utils.DateUtils;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
class WarningValue {
    private static final String ASCTIME_DATE = "(Mon|Tue|Wed|Thu|Fri|Sat|Sun) ((Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) ( |\\d)\\d) (\\d{2}:\\d{2}:\\d{2}) \\d{4}";
    private static final String DATE1 = "\\d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \\d{4}";
    private static final String DATE2 = "\\d{2}-(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)-\\d{2}";
    private static final String DATE3 = "(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) ( |\\d)\\d";
    private static final String DOMAINLABEL = "\\p{Alnum}([\\p{Alnum}-]*\\p{Alnum})?";
    private static final String HOST = "((\\p{Alnum}([\\p{Alnum}-]*\\p{Alnum})?\\.)*\\p{Alpha}([\\p{Alnum}-]*\\p{Alnum})?\\.?)|(\\d+\\.\\d+\\.\\d+\\.\\d+)";
    private static final String HOSTNAME = "(\\p{Alnum}([\\p{Alnum}-]*\\p{Alnum})?\\.)*\\p{Alpha}([\\p{Alnum}-]*\\p{Alnum})?\\.?";
    private static final String HOSTPORT = "(((\\p{Alnum}([\\p{Alnum}-]*\\p{Alnum})?\\.)*\\p{Alpha}([\\p{Alnum}-]*\\p{Alnum})?\\.?)|(\\d+\\.\\d+\\.\\d+\\.\\d+))(\\:\\d*)?";
    private static final Pattern HOSTPORT_PATTERN = null;
    private static final String HTTP_DATE = "((Mon|Tue|Wed|Thu|Fri|Sat|Sun), (\\d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \\d{4}) (\\d{2}:\\d{2}:\\d{2}) GMT)|((Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday), (\\d{2}-(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)-\\d{2}) (\\d{2}:\\d{2}:\\d{2}) GMT)|((Mon|Tue|Wed|Thu|Fri|Sat|Sun) ((Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) ( |\\d)\\d) (\\d{2}:\\d{2}:\\d{2}) \\d{4})";
    private static final String IPV4ADDRESS = "\\d+\\.\\d+\\.\\d+\\.\\d+";
    private static final String MONTH = "Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec";
    private static final String PORT = "\\d*";
    private static final String RFC1123_DATE = "(Mon|Tue|Wed|Thu|Fri|Sat|Sun), (\\d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \\d{4}) (\\d{2}:\\d{2}:\\d{2}) GMT";
    private static final String RFC850_DATE = "(Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday), (\\d{2}-(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)-\\d{2}) (\\d{2}:\\d{2}:\\d{2}) GMT";
    private static final String TIME = "\\d{2}:\\d{2}:\\d{2}";
    private static final String TOPLABEL = "\\p{Alpha}([\\p{Alnum}-]*\\p{Alnum})?";
    private static final String WARN_DATE = "\"(((Mon|Tue|Wed|Thu|Fri|Sat|Sun), (\\d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \\d{4}) (\\d{2}:\\d{2}:\\d{2}) GMT)|((Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday), (\\d{2}-(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)-\\d{2}) (\\d{2}:\\d{2}:\\d{2}) GMT)|((Mon|Tue|Wed|Thu|Fri|Sat|Sun) ((Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) ( |\\d)\\d) (\\d{2}:\\d{2}:\\d{2}) \\d{4}))\"";
    private static final Pattern WARN_DATE_PATTERN = null;
    private static final String WEEKDAY = "Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday";
    private static final String WKDAY = "Mon|Tue|Wed|Thu|Fri|Sat|Sun";
    private int init_offs;
    private int offs;
    private final String src;
    private String warnAgent;
    private int warnCode;
    private Date warnDate;
    private String warnText;

    static {
        HOSTPORT_PATTERN = Pattern.compile(HOSTPORT);
        WARN_DATE_PATTERN = Pattern.compile(WARN_DATE);
    }

    WarningValue(String r3) {
        this(r3, 0);
    }

    public static WarningValue[] getWarningValues(Header r4) {
        ArrayList r3 = new ArrayList();
        String r5 = r4.getValue();
        int r6 = 0;
    L4:
        if (r6 >= r5.length()) goto L12;
        WarningValue r7 = new WarningValue(r5, r6);     // Catch: IllegalArgumentException -> L7
        r3.add(r7);     // Catch: IllegalArgumentException -> L7
        r6 = r7.offs;     // Catch: IllegalArgumentException -> L7
    L7:
        int r8 = r5.indexOf(44, r6);
        if (r8 == (-1)) goto L12;
        r6 = r8 + 1;
    L12:
        return (WarningValue[]) r3.toArray(new WarningValue[0]);
    }

    private boolean isChar(char r3) {
        if (r3 >= 0) goto L4;
        return false;
    L4:
        if (r3 > 127) goto L9;
        return true;
    L9:
        return false;
    }

    private boolean isControl(char r3) {
        if (r3 == 127) goto L10;
        if (r3 >= 0) goto L6;
        return false;
    L6:
        if (r3 <= 31) goto L13;
        return false;
    L13:
        return true;
    L10:
        return true;
    }

    private boolean isSeparator(char r3) {
        if (r3 != '(') goto L5;
        return true;
    L5:
        if (r3 != ')') goto L7;
        return true;
    L7:
        if (r3 != '<') goto L9;
        return true;
    L9:
        if (r3 != '>') goto L11;
        return true;
    L11:
        if (r3 != '@') goto L13;
        return true;
    L13:
        if (r3 != ',') goto L15;
        return true;
    L15:
        if (r3 != ';') goto L17;
        return true;
    L17:
        if (r3 != ':') goto L19;
        return true;
    L19:
        if (r3 != '\\') goto L21;
        return true;
    L21:
        if (r3 != '\"') goto L23;
        return true;
    L23:
        if (r3 != '/') goto L25;
        return true;
    L25:
        if (r3 != '[') goto L27;
        return true;
    L27:
        if (r3 != ']') goto L29;
        return true;
    L29:
        if (r3 != '?') goto L31;
        return true;
    L31:
        if (r3 != '=') goto L33;
        return true;
    L33:
        if (r3 != '{') goto L35;
        return true;
    L35:
        if (r3 != '}') goto L37;
        return true;
    L37:
        if (r3 != ' ') goto L39;
        return true;
    L39:
        if (r3 == '\t') goto L62;
        return false;
    L62:
        return true;
    }

    private boolean isTokenChar(char r3) {
        if (isChar(r3) == true) goto L5;
        return false;
    L5:
        if (isControl(r3) == false) goto L7;
        return false;
    L7:
        if (isSeparator(r3) == true) goto L13;
        return true;
    L13:
        return false;
    }

    private void parseError() {
        throw new IllegalArgumentException("Bad warn code \"" + this.src.substring(this.init_offs) + "\"");
    }

    protected void consumeCharacter(char r3) {
        if ((this.offs + 1) <= this.src.length()) goto L5;
    L6:
        parseError();
    L7:
        this.offs++;
        return;
    L5:
        if (r3 == this.src.charAt(this.offs)) goto L7;
        goto L6
    }

    protected void consumeHostPort() {
        Matcher r3 = HOSTPORT_PATTERN.matcher(this.src.substring(this.offs));
        if (r3.find() == true) goto L6;
        parseError();
    L6:
        if (r3.start() == 0) goto L8;
        parseError();
    L8:
        this.offs += r3.end();
    }

    protected void consumeLinearWhitespace() {
    L3:
        if (this.offs >= this.src.length()) goto L21;
        char r3 = this.src.charAt(this.offs);
        if (r3 == '\t') goto L20;
        if (r3 == '\r') goto L11;
        if (r3 == ' ') goto L20;
        return;
    L11:
        if ((this.offs + 2) >= this.src.length()) goto L31;
        if (this.src.charAt(this.offs + 1) != '\n') goto L32;
        if (this.src.charAt(this.offs + 2) != ' ') goto L17;
    L19:
        this.offs += 2;
        goto L20
    L17:
        if (this.src.charAt(this.offs + 2) == '\t') goto L19;
        return;
    L32:
        return;
    L31:
        return;
    L20:
        this.offs++;
        goto L3
    }

    protected void consumeQuotedString() {
        if (this.src.charAt(this.offs) == '\"') goto L5;
        parseError();
    L5:
        this.offs++;
        boolean r3 = false;
    L7:
        if (this.offs >= this.src.length()) goto L23;
        if (r3 == true) goto L23;
        char r4 = this.src.charAt(this.offs);
        if ((this.offs + 1) >= this.src.length()) goto L16;
        if (r4 != '\\') goto L16;
        if (isChar(this.src.charAt(this.offs + 1)) == false) goto L16;
        this.offs += 2;
    L16:
        if (r4 == '\"') goto L17;
        if (r4 == '\"') goto L22;
        if (isControl(r4) == true) goto L22;
        this.offs++;
    L22:
        parseError();
        goto L7
    L17:
        this.offs++;
        r3 = true;
    L23:
        if (r3 == true) goto L42;
        parseError();
        return;
    }

    protected void consumeToken() {
        if (isTokenChar(this.src.charAt(this.offs)) == true) goto L6;
        parseError();
    L6:
        if (this.offs >= this.src.length()) goto L11;
        if (isTokenChar(this.src.charAt(this.offs)) == false) goto L15;
        this.offs++;
        goto L6
    L15:
        return;
    }

    protected void consumeWarnAgent() {
        int r3 = this.offs;
        consumeHostPort();     // Catch: IllegalArgumentException -> L5
        this.warnAgent = this.src.substring(r3, this.offs);     // Catch: IllegalArgumentException -> L5
        consumeCharacter(TokenParser.SP);     // Catch: IllegalArgumentException -> L5
        return;
    L5:
        this.offs = r3;
        consumeToken();
        this.warnAgent = this.src.substring(r3, this.offs);
        consumeCharacter(TokenParser.SP);
    }

    protected void consumeWarnCode() {
        if ((this.offs + 4) <= this.src.length()) goto L5;
    L12:
        parseError();
    L13:
        String r3 = this.src;
        int r4 = this.offs;
        this.warnCode = Integer.parseInt(r3.substring(r4, r4 + 3));
        this.offs += 4;
        return;
    L5:
        if (Character.isDigit(this.src.charAt(this.offs)) == false) goto L12;
        if (Character.isDigit(this.src.charAt(this.offs + 1)) == false) goto L12;
        if (Character.isDigit(this.src.charAt(this.offs + 2)) == false) goto L12;
        if (this.src.charAt(this.offs + 3) == ' ') goto L13;
        goto L12
    }

    protected void consumeWarnDate() {
        int r3 = this.offs;
        Matcher r4 = WARN_DATE_PATTERN.matcher(this.src.substring(r3));
        if (r4.lookingAt() == true) goto L5;
        parseError();
    L5:
        int r5 = this.offs + r4.end();
        this.offs = r5;
        this.warnDate = DateUtils.parseDate(this.src.substring(r3 + 1, r5 - 1));
    }

    protected void consumeWarnText() {
        int r3 = this.offs;
        consumeQuotedString();
        this.warnText = this.src.substring(r3, this.offs);
    }

    protected void consumeWarnValue() {
        consumeLinearWhitespace();
        consumeWarnCode();
        consumeWarnAgent();
        consumeWarnText();
        if ((this.offs + 1) < this.src.length()) goto L5;
    L9:
        consumeLinearWhitespace();
        if (this.offs == this.src.length()) goto L13;
        consumeCharacter(',');
        return;
    L13:
        return;
    L5:
        if (this.src.charAt(this.offs) != ' ') goto L9;
        if (this.src.charAt(this.offs + 1) != '\"') goto L9;
        consumeCharacter(TokenParser.SP);
        consumeWarnDate();
        goto L9
    }

    public String getWarnAgent() {
        return this.warnAgent;
    }

    public int getWarnCode() {
        return this.warnCode;
    }

    public Date getWarnDate() {
        return this.warnDate;
    }

    public String getWarnText() {
        return this.warnText;
    }

    public String toString() {
        if (this.warnDate == null) goto L7;
        return String.format("%d %s %s \"%s\"", new Object[]{Integer.valueOf(this.warnCode), this.warnAgent, this.warnText, DateUtils.formatDate(this.warnDate)});
    L7:
        return String.format("%d %s %s", new Object[]{Integer.valueOf(this.warnCode), this.warnAgent, this.warnText});
    }

    WarningValue(String r3, int r4) {
        this.init_offs = r4;
        this.offs = r4;
        this.src = r3;
        consumeWarnValue();
    }
}
