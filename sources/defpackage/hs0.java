package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hs0 extends jw {
    public final /* synthetic */ int o;

    public /* synthetic */ hs0(int i) {
        this.o = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jw
    public final void A(pj3 pj3Var, float f) {
        switch (this.o) {
            case 0:
                ((View) pj3Var).setAlpha(f);
                break;
            case 1:
                ((View) pj3Var).setScaleX(f);
                break;
            case 2:
                ((View) pj3Var).setScaleY(f);
                break;
            case 3:
                ((View) pj3Var).setRotation(f);
                break;
            case 4:
                ((View) pj3Var).setRotationX(f);
                break;
            default:
                ((View) pj3Var).setRotationY(f);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jw
    public final float t(pj3 pj3Var) {
        switch (this.o) {
            case 0:
                return ((View) pj3Var).getAlpha();
            case 1:
                return ((View) pj3Var).getScaleX();
            case 2:
                return ((View) pj3Var).getScaleY();
            case 3:
                return ((View) pj3Var).getRotation();
            case 4:
                return ((View) pj3Var).getRotationX();
            default:
                return ((View) pj3Var).getRotationY();
        }
    }
}
