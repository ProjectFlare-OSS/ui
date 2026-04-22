package defpackage;

import android.animation.ValueAnimator;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.service.ui.panels.PanelColorOs6;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lm2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ PanelColorOs6 b;

    public /* synthetic */ lm2(PanelColorOs6 panelColorOs6, int i) {
        this.a = i;
        this.b = panelColorOs6;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        PanelColorOs6 panelColorOs6 = this.b;
        switch (i) {
            case 0:
                int i2 = PanelColorOs6.o0;
                valueAnimator.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                int iIntValue = ((Integer) animatedValue).intValue();
                Iterator<T> it = panelColorOs6.getWrappers().iterator();
                while (it.hasNext()) {
                    ((mi1) it.next()).setPanelBackgroundColor(iIntValue);
                }
                return;
            default:
                int i3 = PanelColorOs6.o0;
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                int iIntValue2 = ((Integer) animatedValue2).intValue();
                CardView cardView = panelColorOs6.W;
                if (cardView != null) {
                    t83.D(cardView, iIntValue2, panelColorOs6.getPanelElevation());
                    return;
                } else {
                    um1.w("sliderAreaCard");
                    throw null;
                }
        }
    }
}
