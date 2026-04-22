package com.tombayley.volumepanel.service.ui.panels;

import android.content.Context;
import android.util.AttributeSet;
import com.tombayley.volumepanel.R;
import defpackage.bp2;
import defpackage.pl0;
import defpackage.ut3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PanelAndroid16 extends bp2 {
    public final ut3 c0;
    public final int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelAndroid16(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.c0 = ut3.z;
        this.d0 = R.layout.volume_wrapper_android_16;
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.c0;
    }

    @Override // defpackage.bp2
    public int getWrapperLayout() {
        return this.d0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelAndroid16(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelAndroid16(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelAndroid16(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
