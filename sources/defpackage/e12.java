package defpackage;

import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e12 implements y12 {
    public final /* synthetic */ int a;
    public final WeakReference b;

    public e12(LottieAnimationView lottieAnimationView, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new WeakReference(lottieAnimationView);
                break;
            default:
                this.b = new WeakReference(lottieAnimationView);
                break;
        }
    }

    @Override // defpackage.y12
    public final void onResult(Object obj) {
        int i = this.a;
        WeakReference weakReference = this.b;
        switch (i) {
            case 0:
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) weakReference.get();
                if (lottieAnimationView != null) {
                    int i2 = lottieAnimationView.g;
                    if (i2 != 0) {
                        lottieAnimationView.setImageResource(i2);
                    }
                    y12 y12Var = lottieAnimationView.f;
                    if (y12Var == null) {
                        y12Var = LottieAnimationView.q;
                    }
                    y12Var.onResult(th);
                    break;
                }
                break;
            default:
                f12 f12Var = (f12) obj;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) weakReference.get();
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setComposition(f12Var);
                    break;
                }
                break;
        }
    }
}
