package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import defpackage.nc0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {
    public boolean a;

    public Guideline(Context context) {
        super(context);
        this.a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.a = z;
    }

    public void setGuidelineBegin(int i) {
        nc0 nc0Var = (nc0) getLayoutParams();
        if (this.a && nc0Var.a == i) {
            return;
        }
        nc0Var.a = i;
        setLayoutParams(nc0Var);
    }

    public void setGuidelineEnd(int i) {
        nc0 nc0Var = (nc0) getLayoutParams();
        if (this.a && nc0Var.b == i) {
            return;
        }
        nc0Var.b = i;
        setLayoutParams(nc0Var);
    }

    public void setGuidelinePercent(float f) {
        nc0 nc0Var = (nc0) getLayoutParams();
        if (this.a && nc0Var.c == f) {
            return;
        }
        nc0Var.c = f;
        setLayoutParams(nc0Var);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.a = true;
        super.setVisibility(8);
    }
}
