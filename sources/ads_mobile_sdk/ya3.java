package ads_mobile_sdk;

import android.content.Context;
import android.view.ViewGroup;
import defpackage.as4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ya3 {
    public final ViewGroup.LayoutParams a;
    public final int b;
    public final ViewGroup c;
    public final Context d;

    public ya3(ViewGroup.LayoutParams layoutParams, int i, ViewGroup viewGroup, Context context) {
        layoutParams.getClass();
        viewGroup.getClass();
        context.getClass();
        this.a = layoutParams;
        this.b = i;
        this.c = viewGroup;
        this.d = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ya3)) {
            return false;
        }
        ya3 ya3Var = (ya3) obj;
        return defpackage.um1.d(this.a, ya3Var.a) && this.b == ya3Var.b && defpackage.um1.d(this.c, ya3Var.c) && defpackage.um1.d(this.d, ya3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + as4.b(this.b, this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WebViewParentLayoutInfo(layoutParams=" + this.a + ", index=" + this.b + ", parent=" + this.c + ", originalContext=" + this.d + ")";
    }
}
