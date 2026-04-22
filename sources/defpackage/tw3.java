package defpackage;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tw3 {
    public Drawable a;
    public CharSequence b;
    public int c;
    public View d;
    public TabLayout e;
    public vw3 f;

    public final void a(int i) {
        TabLayout tabLayout = this.e;
        if (tabLayout == null) {
            xw.l("Tab not attached to a TabLayout");
            return;
        }
        this.a = rx.y(tabLayout.getContext(), i);
        TabLayout tabLayout2 = this.e;
        if (tabLayout2.A == 1 || tabLayout2.D == 2) {
            tabLayout2.i(true);
        }
        vw3 vw3Var = this.f;
        if (vw3Var != null) {
            vw3Var.e();
        }
    }

    public final void b(String str) {
        if (TextUtils.isEmpty(null) && !TextUtils.isEmpty(str)) {
            this.f.setContentDescription(str);
        }
        this.b = str;
        vw3 vw3Var = this.f;
        if (vw3Var != null) {
            vw3Var.e();
        }
    }
}
