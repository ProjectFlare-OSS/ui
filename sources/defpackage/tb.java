package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelIosOverlay;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;
import com.tombayley.volumepanel.service.ui.sliders.StyleKnobCroller;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tb(io2 io2Var, View view) {
        this.a = 14;
        this.b = io2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fWidth;
        int iWidth;
        int i = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (i) {
            case 0:
                valueAnimator.getClass();
                bc1 bc1Var = ((xb) obj).a;
                bc1Var.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                bc1Var.c(((Float) animatedValue).floatValue());
                return;
            case 1:
                zp zpVar = (zp) obj;
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                int iIntValue = ((Integer) animatedValue2).intValue();
                zpVar.f = iIntValue;
                View view = zpVar.e;
                if (view != null) {
                    view.setBackgroundColor(iIntValue);
                    return;
                }
                return;
            case 2:
                yr yrVar = (yr) obj;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = yrVar.l;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    d14 d14Var = (d14) obj2;
                    d14Var.U = fFloatValue;
                    d14Var.V = fFloatValue;
                    d14Var.Y = yg.b(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue);
                    d14Var.invalidateSelf();
                }
                yrVar.postInvalidateOnAnimation();
                return;
            case 3:
                ((ds0) obj).d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                valueAnimator.getClass();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                ((StyleKnobCroller) obj).setSliderProgressSilentNow(((Float) animatedValue3).floatValue());
                return;
            case 5:
                u12 u12Var = (u12) obj;
                om omVar = u12Var.L;
                if (omVar == null) {
                    omVar = om.a;
                }
                if (omVar == om.b) {
                    u12Var.invalidateSelf();
                    return;
                }
                da0 da0Var = u12Var.o;
                if (da0Var != null) {
                    da0Var.r(u12Var.b.a());
                    return;
                }
                return;
            case 6:
                int i3 = MainActivity.S;
                valueAnimator.getClass();
                j5 j5Var = ((MainActivity) obj).E;
                if (j5Var == null) {
                    um1.w("binding");
                    throw null;
                }
                AppCompatButton appCompatButton = (AppCompatButton) j5Var.f;
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                animatedValue4.getClass();
                int iIntValue2 = ((Integer) animatedValue4).intValue();
                appCompatButton.setTextColor(iIntValue2);
                Drawable[] compoundDrawables = appCompatButton.getCompoundDrawables();
                compoundDrawables.getClass();
                Drawable drawable = compoundDrawables[0];
                Drawable drawable2 = compoundDrawables[1];
                Drawable drawable3 = compoundDrawables[2];
                Drawable drawable4 = compoundDrawables[3];
                if (drawable != null) {
                    drawable.setTint(iIntValue2);
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                }
                if (drawable2 != null) {
                    drawable2.setTint(iIntValue2);
                    drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                }
                if (drawable3 != null) {
                    drawable3.setTint(iIntValue2);
                    drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
                }
                if (drawable4 != null) {
                    drawable4.setTint(iIntValue2);
                    drawable4.setBounds(0, 0, drawable4.getIntrinsicWidth(), drawable4.getIntrinsicHeight());
                }
                appCompatButton.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
                return;
            case 7:
                z42 z42Var = (z42) obj;
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z42Var.k.setAlpha((int) (255.0f * fFloatValue2));
                z42Var.y = fFloatValue2;
                return;
            case 8:
                int i4 = PanelIosOverlay.e0;
                valueAnimator.getClass();
                PanelShortcuts panelShortcuts = ((PanelIosOverlay) obj).getPanelShortcuts();
                Object animatedValue5 = valueAnimator.getAnimatedValue();
                animatedValue5.getClass();
                panelShortcuts.setAlpha(((Float) animatedValue5).floatValue());
                return;
            case 9:
                int i5 = PanelMIUI.t0;
                valueAnimator.getClass();
                Object animatedValue6 = valueAnimator.getAnimatedValue();
                animatedValue6.getClass();
                ((CardView) obj).setRadius(((Float) animatedValue6).floatValue());
                return;
            case 10:
                int i6 = PanelMIUI.t0;
                valueAnimator.getClass();
                gc4 gc4Var = ((PanelMIUI) obj).a0;
                if (gc4Var == null) {
                    um1.w("toolsBinding");
                    throw null;
                }
                LinearLayout linearLayout = gc4Var.g;
                Object animatedValue7 = valueAnimator.getAnimatedValue();
                animatedValue7.getClass();
                linearLayout.setBackgroundColor(((Integer) animatedValue7).intValue());
                return;
            case 11:
                valueAnimator.getClass();
                RecyclerView recyclerView = ((gq2) obj).z;
                ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                Object animatedValue8 = valueAnimator.getAnimatedValue();
                animatedValue8.getClass();
                layoutParams.height = ((Integer) animatedValue8).intValue();
                recyclerView.requestLayout();
                return;
            case 12:
                valueAnimator.getClass();
                bc1 bc1Var2 = ((g83) obj).a;
                bc1Var2.getClass();
                Object animatedValue9 = valueAnimator.getAnimatedValue();
                animatedValue9.getClass();
                bc1Var2.c(((Float) animatedValue9).floatValue());
                return;
            case 13:
                hn3 hn3Var = (hn3) obj;
                valueAnimator.getClass();
                float animatedFraction = valueAnimator.getAnimatedFraction();
                int iOrdinal = hn3Var.d.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    fWidth = hn3Var.getBounds().width() * 1.7f;
                    iWidth = hn3Var.getBounds().width();
                } else if (iOrdinal != 2 && iOrdinal != 3) {
                    ki4.a();
                    return;
                } else {
                    fWidth = hn3Var.getBounds().height() * 1.7f;
                    iWidth = hn3Var.getBounds().height();
                }
                float f = (animatedFraction * iWidth * 1.5f) + fWidth;
                hn3Var.setGradientRadius(f > 0.0f ? f : 1.0f);
                Runnable runnable = hn3Var.c;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                ((View) ((ud4) ((io2) obj).b).d.getParent()).invalidate();
                return;
        }
    }

    public /* synthetic */ tb(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
