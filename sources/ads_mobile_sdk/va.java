package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class va implements lo4 {
    public static final va a = new va();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        wa waVar;
        switch (i) {
            case 0:
                waVar = wa.NETWORK_INTERFACE_UNSPECIFIED;
                break;
            case 1:
                waVar = wa.NETWORK_INTERFACE_NOT_SET;
                break;
            case 2:
                waVar = wa.NETWORK_INTERFACE_ERROR;
                break;
            case 3:
                waVar = wa.NETWORK_INTERFACE_WIFI;
                break;
            case 4:
                waVar = wa.NETWORK_INTERFACE_CELLULAR;
                break;
            case 5:
                waVar = wa.NETWORK_INTERFACE_ETHERNET;
                break;
            case 6:
                waVar = wa.NETWORK_INTERFACE_LOOPBACK;
                break;
            case 7:
                waVar = wa.NETWORK_INTERFACE_OTHER;
                break;
            case 8:
                waVar = wa.NETWORK_INTERFACE_NO_CONNECTION;
                break;
            default:
                waVar = null;
                break;
        }
        return waVar != null;
    }
}
