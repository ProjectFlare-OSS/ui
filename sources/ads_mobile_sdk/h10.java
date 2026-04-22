package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h10 implements lo4 {
    public static final h10 a = new h10();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        i10 i10Var;
        switch (i) {
            case 0:
                i10Var = i10.ACTION_UNSPECIFIED;
                break;
            case 1:
                i10Var = i10.PROCEED;
                break;
            case 2:
                i10Var = i10.DISCARD;
                break;
            case 3:
                i10Var = i10.KEEP;
                break;
            case 4:
                i10Var = i10.CLOSE;
                break;
            case 5:
                i10Var = i10.CANCEL;
                break;
            case 6:
                i10Var = i10.DISMISS;
                break;
            case 7:
                i10Var = i10.BACK;
                break;
            case 8:
                i10Var = i10.OPEN_SUBPAGE;
                break;
            case 9:
                i10Var = i10.PROCEED_DEEP_SCAN;
                break;
            case 10:
                i10Var = i10.OPEN_LEARN_MORE_LINK;
                break;
            default:
                i10Var = null;
                break;
        }
        return i10Var != null;
    }
}
