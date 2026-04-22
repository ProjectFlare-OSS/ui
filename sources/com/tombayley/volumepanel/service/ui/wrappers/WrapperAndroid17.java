package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import defpackage.gh4;
import defpackage.o44;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.qm3;
import defpackage.rn2;
import defpackage.tm3;
import defpackage.z14;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperAndroid17 extends gh4 {
    public o44 h0;
    public rn2 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid17(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    @Override // defpackage.gh4
    public rn2 getPanelActions() {
        return this.i0;
    }

    @Override // defpackage.gh4, defpackage.mi1
    public o44 getType() {
        return this.h0;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setEffect(qm3.d);
        setDirection(pm3.c);
        setThicknessType(tm3.a);
        f();
        setProgressChangedListener(new z14(4));
        if (Build.VERSION.SDK_INT == 24) {
            setLayerType(1, null);
        }
    }

    @Override // defpackage.gh4
    public void setPanelActions(rn2 rn2Var) {
        this.i0 = rn2Var;
    }

    @Override // defpackage.gh4
    public void setType(o44 o44Var) {
        this.h0 = o44Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid17(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ WrapperAndroid17(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperAndroid17(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
