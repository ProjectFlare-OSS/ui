package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y10 implements lo4 {
    public static final y10 a = new y10();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : z10.BILLING : z10.UNWANTED : z10.PHISHING : z10.MALWARE : z10.SAFE_OR_OTHER) != null;
    }
}
