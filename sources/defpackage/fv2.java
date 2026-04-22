package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fv2 extends w23 {
    public Drawable a;
    public int b;
    public boolean c = true;
    public final /* synthetic */ gv2 d;

    public fv2(gv2 gv2Var) {
        this.d = gv2Var;
    }

    @Override // defpackage.w23
    public final void f(Rect rect, View view, RecyclerView recyclerView, k33 k33Var) {
        if (i(view, recyclerView)) {
            rect.bottom = this.b;
        }
    }

    @Override // defpackage.w23
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        if (this.a == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        int width = recyclerView.getWidth();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (i(childAt, recyclerView)) {
                int height = childAt.getHeight() + ((int) childAt.getY());
                this.a.setBounds(0, height, width, this.b + height);
                this.a.draw(canvas);
            }
        }
    }

    public final boolean i(View view, RecyclerView recyclerView) {
        o33 o33VarM = recyclerView.M(view);
        if (!(o33VarM instanceof ov2) || !((ov2) o33VarM).y) {
            return false;
        }
        boolean z = this.c;
        int iIndexOfChild = recyclerView.indexOfChild(view);
        if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
            return z;
        }
        o33 o33VarM2 = recyclerView.M(recyclerView.getChildAt(iIndexOfChild + 1));
        return (o33VarM2 instanceof ov2) && ((ov2) o33VarM2).x;
    }
}
