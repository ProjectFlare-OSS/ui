package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m82 extends hy1 implements a82 {
    public static final Method D;
    public b93 C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // defpackage.a82
    public final void c(y72 y72Var, MenuItem menuItem) {
        b93 b93Var = this.C;
        if (b93Var != null) {
            b93Var.c(y72Var, menuItem);
        }
    }

    @Override // defpackage.a82
    public final void k(y72 y72Var, b82 b82Var) {
        b93 b93Var = this.C;
        if (b93Var != null) {
            b93Var.k(y72Var, b82Var);
        }
    }

    @Override // defpackage.hy1
    public final tr0 q(Context context, boolean z) {
        l82 l82Var = new l82(context, z);
        l82Var.setHoverListener(this);
        return l82Var;
    }
}
