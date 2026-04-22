package com.tombayley.volumepanel.app.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import defpackage.gj2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class GridAutoFitLayoutManager extends GridLayoutManager {
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public gj2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridAutoFitLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
    }

    public final void I1() {
        int i;
        if (this.Q && (i = this.T) != 0) {
            int iQ = (int) (i / ((this.S * 2) + this.R));
            if (iQ > Q()) {
                iQ = Q();
            }
            if (iQ == 0) {
                iQ = 1;
            }
            G1(iQ);
        }
    }
}
