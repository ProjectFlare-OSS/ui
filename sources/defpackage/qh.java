package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.appbar.AppBarLayout;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperIOS;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qh implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qh(ViewGroup viewGroup, Object obj, int i) {
        this.a = i;
        this.b = viewGroup;
        this.c = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.c;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) viewGroup;
                int i2 = AppBarLayout.B;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((j52) obj).r(fFloatValue);
                Drawable drawable = appBarLayout.x;
                if (drawable instanceof j52) {
                    ((j52) drawable).r(fFloatValue);
                }
                Iterator it = appBarLayout.r.iterator();
                if (it.hasNext()) {
                    throw pk4.i(it);
                }
                Iterator it2 = appBarLayout.s.iterator();
                if (it2.hasNext()) {
                    throw pk4.i(it2);
                }
                return;
            case 1:
                int i3 = PanelIOS.n0;
                valueAnimator.getClass();
                AppCompatImageView toggleBtn = ((WrapperIOS) viewGroup).getToggleBtn();
                Object animatedValue = ((ValueAnimator) obj).getAnimatedValue();
                animatedValue.getClass();
                toggleBtn.setAlpha(((Float) animatedValue).floatValue());
                return;
            default:
                SliderMaster.b((SliderMaster) viewGroup, (ValueAnimator) obj, valueAnimator);
                return;
        }
    }
}
