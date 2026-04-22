package defpackage;

import com.tombayley.volumepanel.app.ui.modules.preferences.ColorsPreferenceGroup;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class th0 implements zb1, sa2 {
    public final /* synthetic */ ai0 a;
    public final /* synthetic */ StyleCreatorActivity b;

    public /* synthetic */ th0(ai0 ai0Var, StyleCreatorActivity styleCreatorActivity) {
        this.a = ai0Var;
        this.b = styleCreatorActivity;
    }

    @Override // defpackage.sa2
    public boolean c() {
        ai0 ai0Var = this.a;
        ai0Var.o0 = ai0Var.p0;
        if (ai0Var.g0().h()) {
            return true;
        }
        this.b.F();
        return false;
    }

    @Override // defpackage.zb1
    public long d() {
        return this.b.z().getCustomStyleData().g();
    }

    @Override // defpackage.zb1
    public void f(String str) {
        gh0 gh0Var = new gh0(str, 3);
        int i = StyleCreatorActivity.P;
        this.b.w(gh0Var, true);
        ColorsPreferenceGroup colorsPreferenceGroup = this.a.k0;
        colorsPreferenceGroup.getClass();
        colorsPreferenceGroup.P();
    }

    @Override // defpackage.zb1
    public ArrayList g() {
        int[] iArrL = this.b.z().getCustomStyleData().l();
        iArrL.getClass();
        return new ArrayList(bm.o0(iArrL));
    }

    @Override // defpackage.zb1
    public void h(long j) {
        vb vbVar = new vb(2, j);
        int i = StyleCreatorActivity.P;
        this.b.w(vbVar, true);
    }

    public th0(StyleCreatorActivity styleCreatorActivity, ai0 ai0Var) {
        this.b = styleCreatorActivity;
        this.a = ai0Var;
    }
}
