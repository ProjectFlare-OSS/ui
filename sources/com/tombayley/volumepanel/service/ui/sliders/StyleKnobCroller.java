package com.tombayley.volumepanel.service.ui.sliders;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.sdsmdg.harjot.crollerTest.Croller;
import com.tombayley.volumepanel.R;
import defpackage.gj2;
import defpackage.ji1;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.rn2;
import defpackage.tb;
import defpackage.um1;
import defpackage.v50;
import defpackage.x60;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class StyleKnobCroller extends FrameLayout implements ji1 {
    public o44 a;
    public om3 b;
    public rn2 c;
    public Croller d;
    public boolean e;
    public boolean f;
    public AppCompatImageView g;
    public ValueAnimator h;
    public boolean i;

    public /* synthetic */ StyleKnobCroller(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // defpackage.ii1
    public ValueAnimator getCurrentAnimator() {
        return this.h;
    }

    public final AppCompatImageView getKnobIcon() {
        AppCompatImageView appCompatImageView = this.g;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        um1.w("knobIcon");
        throw null;
    }

    public final rn2 getPanelActions() {
        return this.c;
    }

    @Override // android.view.View
    public View getRootView() {
        return this;
    }

    public boolean getSliderJumpToTouch() {
        return this.i;
    }

    public om3 getSliderListener() {
        return this.b;
    }

    @Override // defpackage.ii1
    public float getSliderProgress() {
        if (this.d != null) {
            return r0.getProgress();
        }
        um1.w("knob");
        throw null;
    }

    public final o44 getType() {
        o44 o44Var = this.a;
        if (o44Var != null) {
            return o44Var;
        }
        um1.w("type");
        throw null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.slider);
        viewFindViewById.getClass();
        this.d = (Croller) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.knob_icon);
        viewFindViewById2.getClass();
        setKnobIcon((AppCompatImageView) viewFindViewById2);
        Croller croller = this.d;
        if (croller != null) {
            croller.setOnCrollerChangeListener(new gj2((Object) this));
        } else {
            um1.w("knob");
            throw null;
        }
    }

    @Override // defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        Croller croller = this.d;
        if (croller == null) {
            um1.w("knob");
            throw null;
        }
        croller.setProgressPrimaryColor(v50Var.b);
        Croller croller2 = this.d;
        if (croller2 == null) {
            um1.w("knob");
            throw null;
        }
        croller2.setIndicatorColor(v50Var.b);
        getKnobIcon().setImageTintList(ColorStateList.valueOf(v50Var.b));
    }

    @Override // defpackage.ii1
    public void setCurrentAnimator(ValueAnimator valueAnimator) {
        this.h = valueAnimator;
    }

    @Override // defpackage.ji1
    public void setIcon(int i) {
        getKnobIcon().setImageResource(i);
    }

    public final void setKnobIcon(AppCompatImageView appCompatImageView) {
        appCompatImageView.getClass();
        this.g = appCompatImageView;
    }

    public final void setPanelActions(rn2 rn2Var) {
        this.c = rn2Var;
    }

    @Override // defpackage.ii1
    public void setPanelBackgroundColor(int i) {
        int iB = x60.c(i) > 0.2d ? x60.b(i, 0.1f, -16777216) : x60.b(i, 0.1f, -1);
        Croller croller = this.d;
        if (croller == null) {
            um1.w("knob");
            throw null;
        }
        croller.setProgressSecondaryColor(iB);
        Croller croller2 = this.d;
        if (croller2 == null) {
            um1.w("knob");
            throw null;
        }
        croller2.setMainCircleColor(i);
        Croller croller3 = this.d;
        if (croller3 != null) {
            croller3.setBackCircleColor(iB);
        } else {
            um1.w("knob");
            throw null;
        }
    }

    @Override // defpackage.ii1
    public void setSliderJumpToTouch(boolean z) {
        this.i = z;
    }

    @Override // defpackage.ii1
    public void setSliderListener(om3 om3Var) {
        this.b = om3Var;
    }

    @Override // defpackage.ii1
    public void setSliderProgressSilent(int i) {
        if (this.f) {
            return;
        }
        float f = i;
        Croller croller = this.d;
        if (croller == null) {
            um1.w("knob");
            throw null;
        }
        float progress = croller.getProgress();
        if (f == progress) {
            return;
        }
        ValueAnimator currentAnimator = getCurrentAnimator();
        if (currentAnimator != null) {
            currentAnimator.removeAllUpdateListeners();
        }
        ValueAnimator currentAnimator2 = getCurrentAnimator();
        if (currentAnimator2 != null) {
            currentAnimator2.removeAllListeners();
        }
        ValueAnimator currentAnimator3 = getCurrentAnimator();
        if (currentAnimator3 != null) {
            currentAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(progress, f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new tb(4, this));
        valueAnimatorOfFloat.start();
        setCurrentAnimator(valueAnimatorOfFloat);
    }

    @Override // defpackage.ii1
    public void setSliderProgressSilentNow(float f) {
        if (this.f) {
            return;
        }
        this.e = false;
        Croller croller = this.d;
        if (croller == null) {
            um1.w("knob");
            throw null;
        }
        croller.setProgress((int) f);
        this.e = true;
    }

    public final void setType(o44 o44Var) {
        o44Var.getClass();
        this.a = o44Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleKnobCroller(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleKnobCroller(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.e = true;
        this.i = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleKnobCroller(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
