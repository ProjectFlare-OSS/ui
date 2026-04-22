package defpackage;

import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i52 extends jw {
    public final int o;

    public i52(int i) {
        this.o = i;
    }

    @Override // defpackage.jw
    public final void A(pj3 pj3Var, float f) {
        j52 j52Var = (j52) pj3Var;
        float[] fArr = j52Var.C;
        if (fArr != null) {
            int i = this.o;
            if (fArr[i] != f) {
                fArr[i] = f;
                g7 g7Var = j52Var.E;
                if (g7Var != null) {
                    float fI = j52Var.i();
                    MaterialButton materialButton = (MaterialButton) g7Var.b;
                    int i2 = (int) (fI * 0.11f);
                    if (materialButton.E != i2) {
                        materialButton.E = i2;
                        materialButton.v();
                        materialButton.invalidate();
                    }
                }
                j52Var.invalidateSelf();
            }
        }
    }

    @Override // defpackage.jw
    public final float t(pj3 pj3Var) {
        float[] fArr = ((j52) pj3Var).C;
        if (fArr != null) {
            return fArr[this.o];
        }
        return 0.0f;
    }
}
