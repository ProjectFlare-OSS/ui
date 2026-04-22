package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r00 implements lo4 {
    public static final r00 a = new r00();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : s00.ENTERPRISE_MANAGED : s00.NOT_MANAGED : s00.UNAVAILABLE : s00.UNKNOWN) != null;
    }
}
