package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import defpackage.d55;
import defpackage.gh4;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.sm3;
import defpackage.tm3;
import defpackage.x60;
import defpackage.yc4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperAndroid12 extends gh4 {
    public static final /* synthetic */ int h0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid12(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setDirection(pm3.c);
        setThicknessType(tm3.a);
        setRoundedProgressLevel(true);
        setBackgroundType(sm3.b);
        Context context = getContext();
        context.getClass();
        setBackgroundTrackThickness(d55.p(context, 2));
        setShowSliderIcon(true);
        f();
        post(new yc4(2, this));
    }

    @Override // defpackage.gh4, com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster, defpackage.ii1
    public void setPanelBackgroundColor(int i) {
        super.setPanelBackgroundColor(i);
        int i2 = x60.c(getSliderBackgroundColor()) > 0.4d ? -16777216 : -1;
        setProgressBackgroundColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.5f, Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f) : Color.argb((int) (0.5f * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid12(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ WrapperAndroid12(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid12(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
