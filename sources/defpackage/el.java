package defpackage;

import android.animation.LayoutTransition;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.material.appbar.AppBarLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.FrameLayoutRounded;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class el {
    public boolean a = true;
    public boolean b = true;
    public int c;

    public final void a(AppBarLayout appBarLayout, boolean z) {
        appBarLayout.getClass();
        ViewParent parent = appBarLayout.getParent();
        parent.getClass();
        LayoutTransition layoutTransition = ((ViewGroup) parent).getLayoutTransition();
        boolean zIsTransitionTypeEnabled = layoutTransition.isTransitionTypeEnabled(4);
        if (z && !zIsTransitionTypeEnabled && this.c == 0) {
            layoutTransition.enableTransitionType(4);
        } else {
            if (z || !zIsTransitionTypeEnabled) {
                return;
            }
            layoutTransition.disableTransitionType(4);
        }
    }

    public final void b(AppBarLayout appBarLayout, final FrameLayoutRounded frameLayoutRounded) {
        final float dimension = appBarLayout.getContext().getResources().getDimension(R.dimen.corner_radius_main);
        appBarLayout.a(new sh() { // from class: cl
            @Override // defpackage.sh
            public final void a(AppBarLayout appBarLayout2, int i) {
                el elVar = this.a;
                elVar.c = i;
                if (elVar.a) {
                    elVar.a(appBarLayout2, i == 0);
                    float fPow = (float) Math.pow((-i) / appBarLayout2.getHeight(), 3.0d);
                    float f = dimension;
                    float f2 = f - (fPow * f);
                    FrameLayoutRounded frameLayoutRounded2 = frameLayoutRounded;
                    frameLayoutRounded2.setTopLeftCornerRadius(f2);
                    frameLayoutRounded2.setTopRightCornerRadius(f2);
                }
            }
        });
        AppBarLayout.Behavior behavior = new AppBarLayout.Behavior();
        behavior.o = new dl(this);
        ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
        layoutParams.getClass();
        ((pe0) layoutParams).b(behavior);
    }
}
