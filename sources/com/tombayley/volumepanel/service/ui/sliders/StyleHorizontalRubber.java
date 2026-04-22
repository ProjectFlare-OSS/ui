package com.tombayley.volumepanel.service.ui.sliders;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.jem.rubberpicker.RubberSeekBar;
import com.tombayley.volumepanel.R;
import defpackage.ii1;
import defpackage.ll0;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.um1;
import defpackage.v50;
import defpackage.vm2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class StyleHorizontalRubber extends FrameLayout implements ii1 {
    public RubberSeekBar a;
    public o44 b;
    public om3 c;
    public boolean d;
    public boolean e;
    public ValueAnimator f;
    public boolean g;
    public final vm2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleHorizontalRubber(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.e = true;
        this.g = true;
        this.h = new vm2(16, this);
    }

    @Override // defpackage.ii1
    public ValueAnimator getCurrentAnimator() {
        return this.f;
    }

    @Override // android.view.View
    public View getRootView() {
        return this;
    }

    public final RubberSeekBar getRubberPicker() {
        RubberSeekBar rubberSeekBar = this.a;
        if (rubberSeekBar != null) {
            return rubberSeekBar;
        }
        um1.w("rubberPicker");
        throw null;
    }

    public boolean getSliderJumpToTouch() {
        return this.g;
    }

    public om3 getSliderListener() {
        return this.c;
    }

    @Override // defpackage.ii1
    public /* bridge */ float getSliderProgress() {
        return -1.0f;
    }

    public final o44 getType() {
        o44 o44Var = this.b;
        if (o44Var != null) {
            return o44Var;
        }
        um1.w("type");
        throw null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.rubber_picker);
        viewFindViewById.getClass();
        setRubberPicker((RubberSeekBar) viewFindViewById);
        getRubberPicker().setOnRubberSeekBarChangeListener(this.h);
    }

    @Override // defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        getRubberPicker().setNormalTrackColor(v50Var.b);
        getRubberPicker().setHighlightTrackColor(v50Var.b);
        getRubberPicker().setHighlightThumbOnTouchColor(v50Var.b);
    }

    @Override // defpackage.ii1
    public void setCurrentAnimator(ValueAnimator valueAnimator) {
        this.f = valueAnimator;
    }

    @Override // defpackage.ii1
    public /* bridge */ void setPanelBackgroundColor(int i) {
    }

    public final void setRubberPicker(RubberSeekBar rubberSeekBar) {
        rubberSeekBar.getClass();
        this.a = rubberSeekBar;
    }

    @Override // defpackage.ii1
    public void setSliderJumpToTouch(boolean z) {
        this.g = z;
    }

    @Override // defpackage.ii1
    public void setSliderListener(om3 om3Var) {
        this.c = om3Var;
    }

    @Override // defpackage.ii1
    public void setSliderProgressSilent(int i) {
        if (this.d) {
            return;
        }
        int iO = ll0.o(i, 0, 100);
        this.e = false;
        getRubberPicker().setCurrentValue(iO);
        this.e = true;
    }

    @Override // defpackage.ii1
    public /* bridge */ void setSliderProgressSilentNow(float f) {
    }

    public final void setType(o44 o44Var) {
        o44Var.getClass();
        this.b = o44Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleHorizontalRubber(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleHorizontalRubber(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ StyleHorizontalRubber(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
