package defpackage;

import ads_mobile_sdk.ag1;
import ads_mobile_sdk.bl2;
import ads_mobile_sdk.lw1;
import ads_mobile_sdk.rh2;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lj4 {
    public static zs4 a(lj4 lj4Var, String str, boolean z, rh2 rh2Var, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        boolean z2 = (i & 4) == 0;
        if ((i & 8) != 0) {
            rh2Var = rh2.d;
        }
        lj4Var.getClass();
        str.getClass();
        rh2Var.getClass();
        try {
            Object objNewInstance = Class.forName(str).getDeclaredConstructor(null).newInstance(null);
            if (!z) {
                if (objNewInstance instanceof j72) {
                    j72 j72Var = (j72) objNewInstance;
                    if (((rh2Var == rh2.f && (j72Var instanceof MediationBannerAdapter)) || ((rh2Var == rh2.h && (j72Var instanceof MediationInterstitialAdapter)) || (rh2Var == rh2.i && (j72Var instanceof MediationNativeAdapter)))) && !z2) {
                        return new lw1((j72) objNewInstance);
                    }
                }
                if (objNewInstance instanceof t6) {
                    return new ag1((t6) objNewInstance);
                }
            } else if (objNewInstance instanceof RtbAdapter) {
                return new bl2((RtbAdapter) objNewInstance);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
