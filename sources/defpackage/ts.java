package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ts extends kc0 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ts(zc0 zc0Var, int i) {
        super(zc0Var);
        this.e = i;
    }

    @Override // defpackage.kc0
    public final boolean a(og4 og4Var) {
        switch (this.e) {
            case 0:
                return og4Var.j.b;
            case 1:
                return og4Var.j.d;
            case 2:
                return og4Var.j.a == 2;
            case 3:
                int i = og4Var.j.a;
                if (i != 3) {
                    return Build.VERSION.SDK_INT >= 30 && i == 6;
                }
                return true;
            default:
                return og4Var.j.e;
        }
    }

    @Override // defpackage.kc0
    public final boolean b(Object obj) {
        boolean zBooleanValue;
        switch (this.e) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                cf2 cf2Var = (cf2) obj;
                return Build.VERSION.SDK_INT >= 26 ? (cf2Var.a && cf2Var.b) ? false : true : !cf2Var.a;
            case 3:
                cf2 cf2Var2 = (cf2) obj;
                return !cf2Var2.a || cf2Var2.c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }
}
