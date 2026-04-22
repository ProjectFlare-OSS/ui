package defpackage;

import ads_mobile_sdk.bv2;
import ads_mobile_sdk.gi0;
import ads_mobile_sdk.hh1;
import ads_mobile_sdk.qs2;
import ads_mobile_sdk.rq2;
import ads_mobile_sdk.vq2;
import ads_mobile_sdk.y5;
import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pa0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pa0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                ra0 ra0Var = (ra0) this.b;
                ta0 ta0Var = (ta0) this.c;
                fb0 fb0Var = ra0Var.b;
                synchronized (fb0Var) {
                    FileOutputStream fileOutputStreamOpenFileOutput = fb0Var.a.openFileOutput(fb0Var.b, 0);
                    try {
                        fileOutputStreamOpenFileOutput.write(ta0Var.a.toString().getBytes("UTF-8"));
                    } finally {
                        fileOutputStreamOpenFileOutput.close();
                    }
                }
                return null;
            case 1:
                k11 k11Var = (k11) this.b;
                sx sxVar = (sx) this.c;
                eb0 eb0Var = k11Var.h;
                synchronized (eb0Var.b) {
                    eb0Var.a.edit().putLong("fetch_timeout_in_seconds", 60L).putLong("minimum_fetch_interval_in_seconds", sxVar.a).commit();
                    break;
                }
                return null;
            case 2:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.b;
                String str = (String) this.c;
                if (!lottieAnimationView.m) {
                    return k12.b(lottieAnimationView.getContext(), str, null);
                }
                Context context = lottieAnimationView.getContext();
                HashMap map = k12.a;
                return k12.b(context, str, "asset_" + str);
            case 3:
                return ((bv2) this.b).b((y5) this.c);
            case 4:
                return ((gi0) this.b).b(this.c);
            case 5:
                return ((hh1) this.b).a((qs2) this.c);
            case 6:
                return ((rq2) this.b).b((Context) this.c);
            default:
                return ((vq2) this.b).c((Context) this.c);
        }
    }
}
