package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ha implements lo4 {
    public static final ha a = new ha();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        ia iaVar;
        switch (i) {
            case 0:
                iaVar = ia.DEVICE_IDENTIFIER_NO_ID;
                break;
            case 1:
                iaVar = ia.DEVICE_IDENTIFIER_APP_SPECIFIC_ID;
                break;
            case 2:
                iaVar = ia.DEVICE_IDENTIFIER_GLOBAL_ID;
                break;
            case 3:
                iaVar = ia.DEVICE_IDENTIFIER_ADVERTISER_ID;
                break;
            case 4:
                iaVar = ia.DEVICE_IDENTIFIER_ADVERTISER_ID_UNHASHED;
                break;
            case 5:
                iaVar = ia.DEVICE_IDENTIFIER_ANDROID_AD_ID;
                break;
            case 6:
                iaVar = ia.DEVICE_IDENTIFIER_GFIBER_ADVERTISING_ID;
                break;
            case 7:
                iaVar = ia.DEVICE_IDENTIFIER_PER_APP_ID;
                break;
            case 8:
                iaVar = ia.DEVICE_IDENTIFIER_PER_APP_ID_V2;
                break;
            case 9:
                iaVar = ia.DEVICE_IDENTIFIER_CONNECTED_TV_IFA;
                break;
            default:
                iaVar = null;
                break;
        }
        return iaVar != null;
    }
}
