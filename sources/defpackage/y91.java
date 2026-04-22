package defpackage;

import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y91 {
    public final o4 a;
    public final String b;

    public y91(o4 o4Var, String str) {
        this.a = o4Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y91) {
            y91 y91Var = (y91) obj;
            if (this.a == y91Var.a && this.b.equals(y91Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(R.drawable.ic_super_status_bar_style_light) + pk4.e(R.drawable.ic_super_status_bar_style_dark, pk4.e(R.drawable.ic_super_status_bar, s82.k(this.a.hashCode() * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GeneralStyleData(clickListener=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", titleIconRes=");
        sb.append(R.drawable.ic_super_status_bar);
        sb.append(", previewImageResForLightMode=");
        sb.append(R.drawable.ic_super_status_bar_style_dark);
        sb.append(", previewImageResForDarkMode=");
        return pk4.n(sb, R.drawable.ic_super_status_bar_style_light, ")");
    }
}
