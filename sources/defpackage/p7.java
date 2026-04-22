package defpackage;

import com.tombayley.preferences.AdvancedSeekBarPreference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p7 implements n7, m7 {
    public final /* synthetic */ r33 a;
    public final /* synthetic */ AdvancedSeekBarPreference b;

    public p7(AdvancedSeekBarPreference advancedSeekBarPreference, r33 r33Var) {
        this.b = advancedSeekBarPreference;
        this.a = r33Var;
    }

    @Override // defpackage.n7
    public void a() {
        n7 n7Var;
        AdvancedSeekBarPreference advancedSeekBarPreference = this.b;
        if (advancedSeekBarPreference.Y || (n7Var = advancedSeekBarPreference.N) == null) {
            return;
        }
        n7Var.a();
    }

    @Override // defpackage.n7
    public void b(int i, boolean z) {
        n7 n7Var;
        AdvancedSeekBarPreference advancedSeekBarPreference = this.b;
        advancedSeekBarPreference.D(i);
        if (advancedSeekBarPreference.Y || (n7Var = advancedSeekBarPreference.N) == null) {
            return;
        }
        n7Var.b(i, z || this.a.a);
    }

    @Override // defpackage.m7
    public void g(int i) {
        r33 r33Var = this.a;
        r33Var.a = true;
        te2 te2Var = this.b.O;
        if (te2Var != null) {
            te2Var.g(i);
        }
        r33Var.a = false;
    }

    @Override // defpackage.n7
    public void i(int i) {
        n7 n7Var;
        AdvancedSeekBarPreference advancedSeekBarPreference = this.b;
        if (advancedSeekBarPreference.Y || (n7Var = advancedSeekBarPreference.N) == null) {
            return;
        }
        n7Var.i(i);
    }

    @Override // defpackage.m7
    public void m(int i) {
        r33 r33Var = this.a;
        r33Var.a = true;
        te2 te2Var = this.b.O;
        if (te2Var != null) {
            te2Var.m(i);
        }
        r33Var.a = false;
    }

    public p7(r33 r33Var, AdvancedSeekBarPreference advancedSeekBarPreference) {
        this.a = r33Var;
        this.b = advancedSeekBarPreference;
    }
}
