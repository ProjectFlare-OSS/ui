package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kp2 extends ll0 {
    public final /* synthetic */ int e;
    public final String f;
    public final tx g;
    public final boolean h;

    public kp2(int i, String str, boolean z) {
        this.e = i;
        switch (i) {
            case 1:
                tx txVar = tx.b;
                Objects.requireNonNull(str, "name == null");
                this.f = str;
                this.g = txVar;
                this.h = z;
                break;
            case 2:
                tx txVar2 = tx.b;
                Objects.requireNonNull(str, "name == null");
                this.f = str;
                this.g = txVar2;
                this.h = z;
                break;
            default:
                tx txVar3 = tx.b;
                Objects.requireNonNull(str, "name == null");
                this.f = str;
                this.g = txVar3;
                this.h = z;
                break;
        }
    }

    @Override // defpackage.ll0
    public final void d(y53 y53Var, Object obj) {
        int i = this.e;
        boolean z = this.h;
        String str = this.f;
        tx txVar = this.g;
        switch (i) {
            case 0:
                if (obj != null) {
                    txVar.getClass();
                    String string = obj.toString();
                    if (string != null) {
                        y53Var.a(str, string, z);
                        break;
                    }
                }
                break;
            case 1:
                if (obj != null) {
                    txVar.getClass();
                    String string2 = obj.toString();
                    if (string2 != null) {
                        y53Var.b(str, string2, z);
                        break;
                    }
                }
                break;
            default:
                if (obj != null) {
                    txVar.getClass();
                    String string3 = obj.toString();
                    if (string3 != null) {
                        y53Var.d(str, string3, z);
                        break;
                    }
                }
                break;
        }
    }
}
