package defpackage;

import android.animation.ValueAnimator;
import com.tombayley.volumepanel.service.ui.panels.PanelAndroid16RGB;
import com.tombayley.volumepanel.service.ui.panels.PanelRGB;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class km2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ bc1 b;
    public final /* synthetic */ ValueAnimator c;

    public /* synthetic */ km2(bc1 bc1Var, ValueAnimator valueAnimator, int i) {
        this.a = i;
        this.b = bc1Var;
        this.c = valueAnimator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        ValueAnimator valueAnimator2 = this.c;
        bc1 bc1Var = this.b;
        switch (i) {
            case 0:
                int i2 = PanelAndroid16RGB.l0;
                valueAnimator.getClass();
                Object animatedValue = valueAnimator2.getAnimatedValue();
                animatedValue.getClass();
                bc1Var.c(((Float) animatedValue).floatValue());
                break;
            default:
                int i3 = PanelRGB.h0;
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator2.getAnimatedValue();
                animatedValue2.getClass();
                bc1Var.c(((Float) animatedValue2).floatValue());
                break;
        }
    }
}
