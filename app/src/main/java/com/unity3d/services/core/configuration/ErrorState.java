package com.unity3d.services.core.configuration;

/* JADX INFO: loaded from: classes6.dex */
public final enum ErrorState extends Enum<ErrorState> {
    private static final /* synthetic */ ErrorState[] $VALUES = null;
    public static final ErrorState CreateWebApp = null;
    public static final ErrorState CreateWebview = null;
    public static final ErrorState CreateWebviewConfigError = null;
    public static final ErrorState CreateWebviewGameIdDisabled = null;
    public static final ErrorState CreateWebviewInvalidArgument = null;
    public static final ErrorState CreateWebviewTimeout = null;
    public static final ErrorState InitModules = null;
    public static final ErrorState InvalidGameId = null;
    public static final ErrorState InvalidHash = null;
    public static final ErrorState LoadCache = null;
    public static final ErrorState MalformedWebviewRequest = null;
    public static final ErrorState NetworkConfigRequest = null;
    public static final ErrorState NetworkWebviewRequest = null;
    public static final ErrorState ResetWebApp = null;
    private String _stateMetricName;

    private static /* synthetic */ ErrorState[] $values() {
        return new ErrorState[]{CreateWebApp, NetworkConfigRequest, NetworkWebviewRequest, InvalidHash, CreateWebview, MalformedWebviewRequest, ResetWebApp, LoadCache, InitModules, CreateWebviewTimeout, CreateWebviewGameIdDisabled, CreateWebviewConfigError, CreateWebviewInvalidArgument, InvalidGameId};
    }

    static {
        CreateWebApp = new ErrorState("CreateWebApp", 0, "create_webapp");
        NetworkConfigRequest = new ErrorState("NetworkConfigRequest", 1, "network_config");
        NetworkWebviewRequest = new ErrorState("NetworkWebviewRequest", 2, "network_webview");
        InvalidHash = new ErrorState("InvalidHash", 3, "invalid_hash");
        CreateWebview = new ErrorState("CreateWebview", 4, "create_webview");
        MalformedWebviewRequest = new ErrorState("MalformedWebviewRequest", 5, "malformed_webview");
        ResetWebApp = new ErrorState("ResetWebApp", 6, "reset_webapp");
        LoadCache = new ErrorState("LoadCache", 7, "load_cache");
        InitModules = new ErrorState("InitModules", 8, "init_modules");
        CreateWebviewTimeout = new ErrorState("CreateWebviewTimeout", 9, "create_webview_timeout");
        CreateWebviewGameIdDisabled = new ErrorState("CreateWebviewGameIdDisabled", 10, "create_webview_game_id_disabled");
        CreateWebviewConfigError = new ErrorState("CreateWebviewConfigError", 11, "create_webview_config_error");
        CreateWebviewInvalidArgument = new ErrorState("CreateWebviewInvalidArgument", 12, "create_webview_invalid_arg");
        InvalidGameId = new ErrorState("InvalidGameId", 13, "check_gameId");
        $VALUES = $values();
    }

    private ErrorState(String r3, int r4, String r5) {
        super(r3, r4);
        this._stateMetricName = r5;
    }

    public static ErrorState valueOf(String r3) {
        return (ErrorState) Enum.valueOf(ErrorState.class, r3);
    }

    public static ErrorState[] values() {
        return (ErrorState[]) $VALUES.clone();
    }

    public String getMetricName() {
        return this._stateMetricName;
    }
}
