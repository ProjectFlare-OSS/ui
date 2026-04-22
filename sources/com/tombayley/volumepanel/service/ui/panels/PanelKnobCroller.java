package com.tombayley.volumepanel.service.ui.panels;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.pl0;
import defpackage.ut3;
import defpackage.wo2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelKnobCroller extends wo2 {
    public final ut3 V;

    public /* synthetic */ PanelKnobCroller(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // defpackage.vo2
    public final void B(boolean z) {
    }

    @Override // defpackage.vo2
    public ut3 getStyle() {
        return this.V;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelKnobCroller(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelKnobCroller(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.V = ut3.m;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelKnobCroller(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
