package com.tombayley.volumepanel.app.ui.premium;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.R;
import defpackage.pl0;
import defpackage.ql2;
import defpackage.rl2;
import defpackage.sl2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class FrameLayoutOverlay extends FrameLayout implements sl2 {
    public ql2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameLayoutOverlay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a = new ql2(this, rl2.b);
        c(context, attributeSet);
    }

    @Override // defpackage.sl2
    public ql2 getOverlayData() {
        return this.a;
    }

    @Override // defpackage.sl2
    public /* bridge */ int getOverlayLayout() {
        return R.layout.overlay_corner_premium;
    }

    @Override // defpackage.sl2
    public /* bridge */ void setIsLocked(boolean z) {
        super.setIsLocked(z);
    }

    public void setOverlayData(ql2 ql2Var) {
        ql2Var.getClass();
        this.a = ql2Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameLayoutOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameLayoutOverlay(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ FrameLayoutOverlay(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
