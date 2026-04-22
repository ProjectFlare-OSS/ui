package defpackage;

import ads_mobile_sdk.o1;
import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t6 implements o72 {
    public static final s6 Companion = new s6();
    public static final String ERROR_MESSAGE_METHOD_NOT_FOUND = "Method is not found";

    public abstract p84 getSDKVersionInfo();

    public abstract p84 getVersionInfo();

    public abstract void initialize(Context context, jk1 jk1Var, List<n72> list);

    public void loadAppOpenAd(k72 k72Var, h72 h72Var) {
        k72Var.getClass();
        h72Var.getClass();
        h72Var.onFailure(new c6(o1.a.a(), getClass().getSimpleName().concat(" does not support app open ads.")));
    }

    public void loadBannerAd(l72 l72Var, h72 h72Var) {
        l72Var.getClass();
        h72Var.getClass();
        h72Var.onFailure(new c6(o1.a.a(), getClass().getSimpleName().concat(" does not support banner ads.")));
    }

    public void loadInterscrollerAd(l72 l72Var, h72 h72Var) {
        l72Var.getClass();
        h72Var.getClass();
        h72Var.onFailure(new c6(o1.a.a(), getClass().getSimpleName().concat(" does not support interscroller ads.")));
    }

    public void loadInterstitialAd(p72 p72Var, h72 h72Var) {
        p72Var.getClass();
        h72Var.getClass();
        h72Var.onFailure(new c6(o1.a.a(), getClass().getSimpleName().concat(" does not support interstitial ads.")));
    }

    public void loadNativeAd(r72 r72Var, h72 h72Var) {
        r72Var.getClass();
        h72Var.getClass();
        h72Var.onFailure(new c6(o1.a.a(), getClass().getSimpleName().concat(" does not support native ads.")));
    }

    public void loadNativeAdMapper(r72 r72Var, h72 h72Var) {
        r72Var.getClass();
        h72Var.getClass();
        throw new IllegalStateException(ERROR_MESSAGE_METHOD_NOT_FOUND);
    }

    public void loadRewardedAd(t72 t72Var, h72 h72Var) {
        t72Var.getClass();
        h72Var.getClass();
        h72Var.onFailure(new c6(o1.a.a(), getClass().getSimpleName().concat(" does not support rewarded ads.")));
    }

    public void loadRewardedInterstitialAd(t72 t72Var, h72 h72Var) {
        t72Var.getClass();
        h72Var.getClass();
        h72Var.onFailure(new c6(o1.a.a(), getClass().getSimpleName().concat(" does not support rewarded interstitial ads.")));
    }
}
