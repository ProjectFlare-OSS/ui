package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m30 implements lo4 {
    public static final m30 a = new m30();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        n30 n30Var;
        switch (i) {
            case 0:
                n30Var = n30.UNKNOWN;
                break;
            case 1:
                n30Var = n30.PHISHING_INTERSTITIAL;
                break;
            case 2:
                n30Var = n30.CLIENT_SIDE_PHISHING_INTERSTITIAL;
                break;
            case 3:
                n30Var = n30.MALWARE_INTERSTITIAL;
                break;
            case 4:
                n30Var = n30.UWS_INTERSTITIAL;
                break;
            case 5:
                n30Var = n30.BILLING_INTERSTITIAL;
                break;
            case 6:
                n30Var = n30.BINARY_MALWARE_DOWNLOAD_WARNING;
                break;
            default:
                n30Var = null;
                break;
        }
        return n30Var != null;
    }
}
