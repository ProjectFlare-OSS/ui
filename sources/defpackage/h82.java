package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h82 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ i82 a;

    public h82(i82 i82Var) {
        this.a = i82Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
