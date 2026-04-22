package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e30 implements lo4 {
    public static final e30 a = new e30();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : f30.BILLING : f30.UNWANTED : f30.PHISHING : f30.MALWARE : f30.SAFE_OR_OTHER) != null;
    }
}
