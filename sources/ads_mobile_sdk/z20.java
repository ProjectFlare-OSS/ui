package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z20 implements lo4 {
    public static final z20 a = new z20();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        a30 a30Var;
        switch (i) {
            case 0:
                a30Var = a30.SAFE_BROWSING_URL_API_TYPE_UNSPECIFIED;
                break;
            case 1:
                a30Var = a30.PVER3_NATIVE;
                break;
            case 2:
                a30Var = a30.PVER4_NATIVE;
                break;
            case 3:
                a30Var = a30.ANDROID_SAFETYNET;
                break;
            case 4:
                a30Var = a30.FLYWHEEL;
                break;
            case 5:
                a30Var = a30.REAL_TIME;
                break;
            case 6:
                a30Var = a30.PVER5_NATIVE_REAL_TIME;
                break;
            case 7:
                a30Var = a30.ANDROID_SAFEBROWSING_REAL_TIME;
                break;
            case 8:
                a30Var = a30.ANDROID_SAFEBROWSING;
                break;
            case 9:
                a30Var = a30.CLIENT_SIDE_DETECTION;
                break;
            default:
                a30Var = null;
                break;
        }
        return a30Var != null;
    }
}
