package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z30 implements lo4 {
    public static final z30 a = new z30();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        a40 a40Var;
        switch (i) {
            case 1:
                a40Var = a40.EVENT_URL;
                break;
            case 2:
                a40Var = a40.LANDING_PAGE;
                break;
            case 3:
                a40Var = a40.LANDING_REFERRER;
                break;
            case 4:
                a40Var = a40.CLIENT_REDIRECT;
                break;
            case 5:
                a40Var = a40.SERVER_REDIRECT;
                break;
            case 6:
                a40Var = a40.RECENT_NAVIGATION;
                break;
            case 7:
                a40Var = a40.REFERRER;
                break;
            default:
                a40Var = null;
                break;
        }
        return a40Var != null;
    }
}
