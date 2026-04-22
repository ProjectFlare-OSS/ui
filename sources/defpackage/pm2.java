package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelIosOverlay;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pm2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ View c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pm2(ValueAnimator valueAnimator, PanelIosOverlay panelIosOverlay, tn2 tn2Var) {
        this.a = 1;
        this.b = valueAnimator;
        this.c = panelIosOverlay;
        this.d = tn2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        View view = this.c;
        switch (i) {
            case 0:
                PanelCustom panelCustom = (PanelCustom) view;
                bc1 bc1Var = (bc1) obj2;
                ValueAnimator valueAnimator2 = (ValueAnimator) obj;
                int i2 = PanelCustom.l0;
                valueAnimator.getClass();
                rm2 rm2Var = panelCustom.j0;
                if (rm2Var == null || ((jt3) ((io2) rm2Var).b).h) {
                    Object animatedValue = valueAnimator2.getAnimatedValue();
                    animatedValue.getClass();
                    bc1Var.c(((Float) animatedValue).floatValue());
                } else {
                    valueAnimator.cancel();
                    Iterator<T> it = panelCustom.getWrappers().iterator();
                    while (it.hasNext()) {
                        ((mi1) it.next()).h(false);
                    }
                }
                break;
            case 1:
                PanelIosOverlay panelIosOverlay = (PanelIosOverlay) view;
                int i3 = PanelIosOverlay.e0;
                valueAnimator.getClass();
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                int iOrdinal = ((tn2) obj2).ordinal();
                if (iOrdinal == 0) {
                    animatedFraction = 1.0f - animatedFraction;
                } else if (iOrdinal != 1) {
                }
                panelIosOverlay.setAlpha(animatedFraction);
                break;
            default:
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                float fFloatValue = ((Float) animatedValue2).floatValue();
                float f = ((s33) obj2).a;
                ((xv3) view).z = nm4.d(((s33) obj).a, f, fFloatValue, f);
                break;
        }
    }

    public /* synthetic */ pm2(View view, Object obj, Object obj2, int i) {
        this.a = i;
        this.c = view;
        this.d = obj;
        this.b = obj2;
    }
}
