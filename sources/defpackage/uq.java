package defpackage;

import ads_mobile_sdk.xn1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uq extends FrameLayout {
    public final xn1 a;
    public final FrameLayout b;

    public uq(Context context) {
        super(context);
        FrameLayout frameLayoutA = a(context);
        this.b = frameLayoutA;
        this.a = new xn1(this, frameLayoutA);
    }

    public final FrameLayout a(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        return frameLayout;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        super.bringChildToFront(this.b);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.b;
        if (um1.d(frameLayout, view)) {
            return;
        }
        super.bringChildToFront(frameLayout);
    }

    public final b6 getAdChoicesView() {
        View viewB = this.a.b("3011");
        if (viewB instanceof b6) {
            return (b6) viewB;
        }
        return null;
    }

    public final View getCallToActionView() {
        return this.a.b("3002");
    }

    public final View getHeadlineView() {
        return this.a.b("3001");
    }

    public final View getIconView() {
        return this.a.b("3003");
    }

    public final xn1 getNativeAdViewContainer() {
        return this.a;
    }

    public final View getStarRatingView() {
        return this.a.b("3009");
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        super.addView(this.b);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (um1.d(this.b, view)) {
            return;
        }
        super.removeView(view);
    }

    public final void setAdChoicesView(b6 b6Var) {
        this.a.a(b6Var, "3011");
    }

    public final void setCallToActionView(View view) {
        this.a.a(view, "3002");
    }

    public final void setHeadlineView(View view) {
        this.a.a(view, "3001");
    }

    public final void setIconView(View view) {
        this.a.a(view, "3003");
    }

    public final void setStarRatingView(View view) {
        this.a.a(view, "3009");
    }

    public uq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        FrameLayout frameLayoutA = a(context);
        this.b = frameLayoutA;
        this.a = new xn1(this, frameLayoutA);
    }

    public uq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        FrameLayout frameLayoutA = a(context);
        this.b = frameLayoutA;
        this.a = new xn1(this, frameLayoutA);
    }

    public uq(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        FrameLayout frameLayoutA = a(context);
        this.b = frameLayoutA;
        this.a = new xn1(this, frameLayoutA);
    }
}
