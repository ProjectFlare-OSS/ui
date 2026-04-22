package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xb implements lo4 {
    public static final xb a = new xb();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : yb.FALLBACK_SIGNALS : yb.PARTNER_SIGNALS : yb.UNITY_SIGNALS : yb.AFMA_SIGNALS : yb.UNKNOWN_PROTO) != null;
    }
}
