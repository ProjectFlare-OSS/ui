package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import defpackage.an3;
import defpackage.ea4;
import defpackage.gj2;
import defpackage.ii1;
import defpackage.mi1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.rn2;
import defpackage.tm3;
import defpackage.u11;
import defpackage.um1;
import defpackage.v50;
import defpackage.x60;
import defpackage.yc4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class WrapperOneUi3 extends SliderMaster implements mi1 {
    public static final /* synthetic */ int m0 = 0;
    public o44 d0;
    public rn2 e0;
    public AppCompatImageView f0;
    public int g0;
    public AppCompatImageView h0;
    public float i0;
    public float j0;
    public final int k0;
    public boolean l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperOneUi3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0, 8, null);
        context.getClass();
        this.k0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // defpackage.mi1
    public final void a(int i, boolean z) {
        super.a(i, z);
        n();
    }

    public final AppCompatImageView getExpandBtn() {
        AppCompatImageView appCompatImageView = this.h0;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        um1.w("expandBtn");
        throw null;
    }

    public rn2 getPanelActions() {
        return this.e0;
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        return this;
    }

    @Override // defpackage.mi1
    public o44 getType() {
        return this.d0;
    }

    @Override // defpackage.mi1
    public View getView() {
        return this;
    }

    public final int m(View view, float f) {
        if (f <= view.getY() + (view.getHeight() / 2)) {
            int i = PanelOneUi3.c0;
            return u11.p(this.g0);
        }
        int progressBackgroundColor = getProgressBackgroundColor();
        int iB = x60.c(progressBackgroundColor) > 0.2d ? x60.b(progressBackgroundColor, 0.85f, -16777216) : x60.b(progressBackgroundColor, 0.85f, -1);
        return Build.VERSION.SDK_INT >= 26 ? Color.argb(1.0f, Color.red(iB) / 255.0f, Color.green(iB) / 255.0f, Color.blue(iB) / 255.0f) : Color.argb(255, Color.red(iB), Color.green(iB), Color.blue(iB));
    }

    public final void n() {
        float height = getHeight() - ((getProgress() / 100.0f) * getHeight());
        AppCompatImageView appCompatImageView = this.f0;
        if (appCompatImageView == null) {
            um1.w("toggleBtn");
            throw null;
        }
        int iM = m(appCompatImageView, height);
        AppCompatImageView appCompatImageView2 = this.f0;
        if (appCompatImageView2 == null) {
            um1.w("toggleBtn");
            throw null;
        }
        appCompatImageView2.setImageTintList(ColorStateList.valueOf(iM));
        getExpandBtn().setImageTintList(ColorStateList.valueOf(m(getExpandBtn(), height)));
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.expand_btn);
        viewFindViewById.getClass();
        this.h0 = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.toggle_mute_btn);
        viewFindViewById2.getClass();
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById2;
        this.f0 = appCompatImageView;
        appCompatImageView.setOnClickListener(new ea4(12, this));
        setDirection(pm3.c);
        setThicknessType(tm3.a);
        c(new an3(6, 1.1f));
        f();
        setProgressChangedListener(new gj2((Object) this));
        post(new yc4(8, this));
        if (Build.VERSION.SDK_INT == 24) {
            setLayerType(1, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r0 != 3) goto L18;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            r8.getClass()
            int r0 = r8.getActionMasked()
            r1 = 0
            if (r0 == 0) goto L4a
            r2 = 1
            if (r0 == r2) goto L47
            r3 = 2
            if (r0 == r3) goto L14
            r8 = 3
            if (r0 == r8) goto L47
            goto L46
        L14:
            boolean r0 = r7.l0
            if (r0 == 0) goto L19
            return r2
        L19:
            float r0 = r8.getX()
            float r3 = r7.i0
            float r0 = r0 - r3
            double r3 = (double) r0
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = java.lang.Math.pow(r3, r5)
            float r0 = (float) r3
            float r8 = r8.getY()
            float r3 = r7.j0
            float r8 = r8 - r3
            double r3 = (double) r8
            double r3 = java.lang.Math.pow(r3, r5)
            float r8 = (float) r3
            float r0 = r0 + r8
            double r3 = (double) r0
            double r3 = java.lang.Math.sqrt(r3)
            float r8 = (float) r3
            int r0 = r7.k0
            float r0 = (float) r0
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 <= 0) goto L46
            r7.l0 = r2
            return r2
        L46:
            return r1
        L47:
            r7.l0 = r1
            return r1
        L4a:
            r7.l0 = r1
            float r0 = r8.getX()
            r7.i0 = r0
            float r8 = r8.getY()
            r7.j0 = r8
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi3.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.g0 = v50Var.b;
        super.setAccentColorData(v50Var);
        n();
    }

    public final void setExternalSliderListener(om3 om3Var) {
        om3Var.getClass();
        setSliderListener(om3Var);
    }

    public void setPanelActions(rn2 rn2Var) {
        this.e0 = rn2Var;
    }

    @Override // com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setPanelBackgroundColor(int i) {
        setProgressBackgroundColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.5f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb((int) (0.5f * 255.0f), Color.red(i), Color.green(i), Color.blue(i)));
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        getLayoutParams().height = i;
        requestLayout();
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
        AppCompatImageView appCompatImageView = this.f0;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        } else {
            um1.w("toggleBtn");
            throw null;
        }
    }

    public void setType(o44 o44Var) {
        this.d0 = o44Var;
    }

    @Override // defpackage.mi1
    public /* bridge */ void setWrapperWidth(int i) {
        super.setWrapperWidth(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperOneUi3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperOneUi3(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperOneUi3(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
