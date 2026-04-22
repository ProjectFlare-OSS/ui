package ads_mobile_sdk;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.eq4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ss0 extends FrameLayout {
    public final bs0 a;
    public eq4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss0(bs0 bs0Var) {
        super(bs0Var.getContext());
        bs0Var.getClass();
        this.a = bs0Var;
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        addView(bs0Var);
        setBackgroundColor(0);
    }

    public final bs0 a() {
        return this.a;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        eq4 eq4Var = this.b;
        if (eq4Var == null) {
            return false;
        }
        ((hc0) eq4Var).a(motionEvent);
        return false;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        fp0.b("Attempting to remove ad from its container, this should not be done unless the ad is destroyed.", null);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        fp0.b("Attempting to remove ad from its container, this should not be done unless the ad is destroyed.", null);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        fp0.b("Attempting to remove ad from its container, this should not be done unless the ad is destroyed.", null);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        fp0.b("Attempting to remove ad from its container, this should not be done unless the ad is destroyed.", null);
        super.removeViews(i, i2);
    }
}
