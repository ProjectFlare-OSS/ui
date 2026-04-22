package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fw3 {
    public final dw3 a;
    public final ArrayList b = new ArrayList();
    public fl1 c;
    public fl1 d;
    public int e;

    public fw3(ViewGroup viewGroup) {
        fl1 fl1Var = fl1.e;
        this.c = fl1Var;
        this.d = fl1Var;
        Drawable background = viewGroup.getBackground();
        this.e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        dw3 dw3Var = new dw3(this, viewGroup.getContext(), viewGroup);
        this.a = dw3Var;
        dw3Var.setWillNotDraw(true);
        qs3 qs3Var = new qs3(4, this);
        WeakHashMap weakHashMap = s94.a;
        j94.l(dw3Var, qs3Var);
        s94.p(dw3Var, new ew3(this));
        viewGroup.addView(dw3Var, 0);
    }
}
