package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import defpackage.gh4;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.sm3;
import defpackage.tm3;
import defpackage.v50;
import defpackage.yc4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperAndroid16 extends gh4 {
    public static final /* synthetic */ int h0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid16(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setDirection(pm3.c);
        setThicknessType(tm3.a);
        setRoundedProgressLevel(true);
        setBackgroundType(sm3.a);
        setShowSliderIcon(true);
        f();
        post(new yc4(3, this));
    }

    @Override // defpackage.gh4, com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        super.setAccentColorData(v50Var);
        int sliderProgressColor = getSliderProgressColor();
        setProgressBackgroundColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.3f, Color.red(sliderProgressColor) / 255.0f, Color.green(sliderProgressColor) / 255.0f, Color.blue(sliderProgressColor) / 255.0f) : Color.argb((int) (0.3f * 255.0f), Color.red(sliderProgressColor), Color.green(sliderProgressColor), Color.blue(sliderProgressColor)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid16(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ WrapperAndroid16(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid16(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
