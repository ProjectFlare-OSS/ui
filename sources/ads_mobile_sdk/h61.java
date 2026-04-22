package ads_mobile_sdk;

import defpackage.ki4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum h61 {
    INTERNAL_ERROR,
    INVALID_REQUEST,
    NO_FILL,
    APP_ID_MISSING,
    NETWORK_ERROR,
    /* JADX INFO: Fake field, exist only in values array */
    INVALID_AD_UNIT_ID,
    /* JADX INFO: Fake field, exist only in values array */
    INVALID_AD_SIZE,
    /* JADX INFO: Fake field, exist only in values array */
    MEDIATION_SHOW_ERROR,
    /* JADX INFO: Fake field, exist only in values array */
    NOT_READY,
    AD_RESPONSE_ALREADY_USED,
    /* JADX INFO: Fake field, exist only in values array */
    APP_NOT_FOREGROUND,
    /* JADX INFO: Fake field, exist only in values array */
    INTERNAL_SHOW_ERROR,
    MEDIATION_NO_FILL,
    INVALID_AD_RESPONSE,
    REQUEST_ID_MISMATCH,
    TIMEOUT,
    CANCELLED,
    WEB_VIEW_DESTROYED_ERROR,
    ADAPTER_INITIALIZATION_ERROR,
    INVALID_DATA_URL;

    public final defpackage.yy1 a() {
        int iOrdinal = ordinal();
        defpackage.yy1 yy1Var = defpackage.yy1.NO_FILL;
        defpackage.yy1 yy1Var2 = defpackage.yy1.INVALID_REQUEST;
        defpackage.yy1 yy1Var3 = defpackage.yy1.INTERNAL_ERROR;
        switch (iOrdinal) {
            case 0:
                return yy1Var3;
            case 1:
                return yy1Var2;
            case 2:
                return yy1Var;
            case 3:
                return defpackage.yy1.APP_ID_MISSING;
            case 4:
                return defpackage.yy1.NETWORK_ERROR;
            case 5:
            case 6:
                return yy1Var2;
            case 7:
            case 8:
                return yy1Var3;
            case 9:
                return defpackage.yy1.AD_RESPONSE_ALREADY_USED;
            case 10:
            case 11:
                return yy1Var3;
            case 12:
                return yy1Var;
            case 13:
                return defpackage.yy1.INVALID_AD_RESPONSE;
            case 14:
                return defpackage.yy1.REQUEST_ID_MISMATCH;
            case 15:
                return defpackage.yy1.TIMEOUT;
            case 16:
                return defpackage.yy1.CANCELLED;
            case 17:
            case 18:
            case 19:
                return yy1Var3;
            default:
                ki4.a();
                return null;
        }
    }
}
