package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i94 implements View.OnApplyWindowInsetsListener {
    public ue4 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ ai2 c;

    public i94(View view, ai2 ai2Var) {
        this.b = view;
        this.c = ai2Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ue4 ue4VarG = ue4.g(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        ai2 ai2Var = this.c;
        if (i < 30) {
            j94.a(windowInsets, this.b);
            if (ue4VarG.equals(this.a)) {
                return ai2Var.j(view, ue4VarG).f();
            }
        }
        this.a = ue4VarG;
        ue4 ue4VarJ = ai2Var.j(view, ue4VarG);
        if (i >= 30) {
            return ue4VarJ.f();
        }
        WeakHashMap weakHashMap = s94.a;
        h94.c(view);
        return ue4VarJ.f();
    }
}
