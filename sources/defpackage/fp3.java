package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fp3 extends w23 {
    public int a;
    public int b;
    public int c;
    public int d;

    public /* synthetic */ fp3(int i, int i2, int i3, int i4) {
        this(i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    @Override // defpackage.w23
    public final void f(Rect rect, View view, RecyclerView recyclerView, k33 k33Var) {
        rect.getClass();
        view.getClass();
        k33Var.getClass();
        rect.left = this.a;
        rect.top = this.b;
        rect.right = this.c;
        rect.bottom = this.d;
    }

    public fp3(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = 0;
    }
}
