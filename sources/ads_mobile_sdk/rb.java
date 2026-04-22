package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rb implements lo4 {
    public static final rb a = new rb();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        sb sbVar;
        switch (i) {
            case 0:
                sbVar = sb.UNKNOWN_ENCRYPTION_METHOD;
                break;
            case 1:
                sbVar = sb.BITSLICER;
                break;
            case 2:
                sbVar = sb.TINK_HYBRID;
                break;
            case 3:
                sbVar = sb.UNENCRYPTED;
                break;
            case 4:
                sbVar = sb.DG;
                break;
            case 5:
                sbVar = sb.DG_XTEA;
                break;
            case 6:
                sbVar = sb.ADSHIELD_3;
                break;
            default:
                sbVar = null;
                break;
        }
        return sbVar != null;
    }
}
