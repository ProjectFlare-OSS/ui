package defpackage;

import android.animation.ValueAnimator;
import com.tombayley.bottomnav.BottomNavTab;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ev implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ BottomNavTab b;

    public /* synthetic */ ev(BottomNavTab bottomNavTab, int i) {
        this.a = i;
        this.b = bottomNavTab;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        BottomNavTab bottomNavTab = this.b;
        switch (i) {
            case 0:
                BottomNavTab.b(bottomNavTab, valueAnimator);
                break;
            default:
                BottomNavTab.a(bottomNavTab, valueAnimator);
                break;
        }
    }
}
