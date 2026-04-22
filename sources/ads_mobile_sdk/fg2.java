package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum fg2 {
    FILL(0),
    NO_FILL(1),
    TIMEOUT(2),
    NOT_FOUND(3),
    CANCELLED(4),
    EXCEPTION(5),
    ERROR(6),
    RENDERED_BUT_LOST(8),
    INFLIGHT(9);

    public final int a;

    fg2(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }
}
