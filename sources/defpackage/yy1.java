package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum yy1 {
    INTERNAL_ERROR(0),
    INVALID_REQUEST(1),
    NETWORK_ERROR(2),
    NO_FILL(3),
    TIMEOUT(4),
    CANCELLED(5),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_FOUND(7),
    APP_ID_MISSING(8),
    REQUEST_ID_MISMATCH(10),
    INVALID_AD_RESPONSE(11),
    AD_RESPONSE_ALREADY_USED(12);

    public final int a;

    yy1(int i) {
        this.a = i;
    }
}
