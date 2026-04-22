package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ne0 implements lo4 {
    public static final ne0 a = new ne0();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        oe0 oe0Var;
        switch (i) {
            case 0:
                oe0Var = oe0.DEVICE_TYPE_UNKNOWN;
                break;
            case 1:
                oe0Var = oe0.DEVICE_TYPE_PHONE;
                break;
            case 2:
                oe0Var = oe0.DEVICE_TYPE_TABLET;
                break;
            case 3:
                oe0Var = oe0.DEVICE_TYPE_WATCH;
                break;
            case 4:
                oe0Var = oe0.DEVICE_TYPE_AUTO;
                break;
            case 5:
                oe0Var = oe0.DEVICE_TYPE_TV;
                break;
            case 6:
                oe0Var = oe0.DEVICE_TYPE_PC;
                break;
            default:
                oe0Var = null;
                break;
        }
        return oe0Var != null;
    }
}
