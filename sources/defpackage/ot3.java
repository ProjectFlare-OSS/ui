package defpackage;

import android.content.SharedPreferences;
import com.tombayley.volumepanel.app.ui.home.MainActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ot3 {
    public final MainActivity a;
    public final SharedPreferences b;
    public final String c;
    public final vo2 d;
    public final bi1 e;
    public final b93 f;
    public final qt3 g;

    public ot3(MainActivity mainActivity, SharedPreferences sharedPreferences, String str, vo2 vo2Var, bi1 bi1Var, b93 b93Var, qt3 qt3Var) {
        this.a = mainActivity;
        this.b = sharedPreferences;
        this.c = str;
        this.d = vo2Var;
        this.e = bi1Var;
        this.f = b93Var;
        this.g = qt3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ot3) {
            ot3 ot3Var = (ot3) obj;
            if (this.a == ot3Var.a && this.b.equals(ot3Var.b) && this.c.equals(ot3Var.c) && this.d.equals(ot3Var.d) && um1.d(this.e, ot3Var.e) && this.f == ot3Var.f && this.g.equals(ot3Var.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + s82.k((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31)) * 31;
        bi1 bi1Var = this.e;
        return this.g.hashCode() + ((this.f.hashCode() + ((iHashCode + (bi1Var == null ? 0 : bi1Var.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "PrefChangedData(ctx=" + this.a + ", prefs=" + this.b + ", key=" + this.c + ", previewPanelStyle=" + this.d + ", panelStyleManager=" + this.e + ", panelPreview=" + this.f + ", frag=" + this.g + ")";
    }
}
