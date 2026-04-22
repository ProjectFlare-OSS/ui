package ads_mobile_sdk;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.y44;
import defpackage.yi4;
import defpackage.yx4;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class do1 implements yi4 {
    public final tl1 a;

    public do1(tl1 tl1Var) {
        tl1Var.getClass();
        this.a = tl1Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) throws Throwable {
        defpackage.fq1 fq1Var;
        tl1 tl1Var;
        yx4 yx4Var = (yx4) this.a.c.get();
        if (yx4Var != null) {
            xn1 xn1Var = (xn1) yx4Var;
            synchronized (xn1Var) {
                if (xn1Var.d.get()) {
                    fq1Var = new defpackage.fq1();
                } else {
                    InternalNativeAd internalNativeAd = xn1Var.i;
                    if (internalNativeAd == null || (tl1Var = internalNativeAd.q) == null) {
                        fq1Var = new defpackage.fq1();
                    } else {
                        FrameLayout frameLayout = xn1Var.b;
                        LinkedHashMap linkedHashMap = xn1Var.h;
                        ImageView.ScaleType scaleType = xn1Var.f;
                        if (scaleType == null) {
                            scaleType = bo1.i;
                        }
                        fq1Var = tl1Var.a(frameLayout, scaleType, linkedHashMap);
                    }
                }
            }
        } else {
            fq1Var = new defpackage.fq1();
        }
        Object objA = bs0Var.a(fq1Var, "nativeAdViewSignalsReady", ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_NATIVE_AD_VIEW_SIGNALS;
    }
}
