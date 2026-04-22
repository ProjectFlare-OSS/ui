package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import com.like.LikeButton;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j4 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public j4(ob4 ob4Var, View view) {
        this.a = 13;
        this.b = ob4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.j = false;
                break;
            case 9:
                LikeButton likeButton = (LikeButton) obj;
                likeButton.c.setInnerCircleRadiusProgress(0.0f);
                likeButton.c.setOuterCircleRadiusProgress(0.0f);
                likeButton.b.setCurrentProgress(0.0f);
                likeButton.a.setScaleX(1.0f);
                likeButton.a.setScaleY(1.0f);
                break;
            case 13:
                ((ob4) obj).a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.j = false;
                break;
            case 1:
                rg rgVar = (rg) obj;
                ArrayList arrayList = new ArrayList(rgVar.e);
                int size = arrayList.size();
                while (i2 < size) {
                    ColorStateList colorStateList = ((a52) arrayList.get(i2)).b.o;
                    if (colorStateList != null) {
                        rgVar.setTintList(colorStateList);
                    }
                    i2++;
                }
                break;
            case 2:
                super.onAnimationEnd(animator);
                yr yrVar = (yr) obj;
                ViewGroup viewGroupX = z34.x(yrVar);
                ViewOverlay overlay = viewGroupX != null ? viewGroupX.getOverlay() : null;
                if (overlay != null) {
                    ArrayList arrayList2 = yrVar.l;
                    int size2 = arrayList2.size();
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        overlay.remove((d14) obj2);
                    }
                    break;
                }
                break;
            case 3:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                bottomSheetBehavior.N(5);
                WeakReference weakReference = bottomSheetBehavior.X;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.X.get()).requestLayout();
                    break;
                }
                break;
            case 4:
                ds0 ds0Var = (ds0) obj;
                ds0Var.p();
                ds0Var.r.start();
                break;
            case 5:
                ((ExpandableTransformationBehavior) obj).b = null;
                break;
            case 6:
                e31 e31Var = (e31) obj;
                e31Var.r = 0;
                e31Var.m = null;
                break;
            case 7:
                ((HideBottomViewOnScrollBehavior) obj).k = null;
                break;
            case 8:
                ((HideViewOnScrollBehavior) obj).k = null;
                break;
            case 9:
                DecelerateInterpolator decelerateInterpolator = LikeButton.m;
                break;
            case 10:
                l42 l42Var = (l42) obj;
                l42Var.b.setTranslationY(0.0f);
                l42Var.b(0.0f);
                break;
            case 11:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.p.get()).requestLayout();
                    break;
                }
                break;
            case 12:
                ((d24) obj).n();
                animator.removeListener(this);
                break;
            default:
                ((ob4) obj).c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 1:
                rg rgVar = (rg) obj;
                ArrayList arrayList = new ArrayList(rgVar.e);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    c52 c52Var = ((a52) arrayList.get(i2)).b;
                    ColorStateList colorStateList = c52Var.o;
                    if (colorStateList != null) {
                        rgVar.setTint(colorStateList.getColorForState(c52Var.s, colorStateList.getDefaultColor()));
                    }
                }
                break;
            case 6:
                e31 e31Var = (e31) obj;
                e31Var.s.a(0, false);
                e31Var.r = 2;
                e31Var.m = animator;
                break;
            case 13:
                ((ob4) obj).b();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ j4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
