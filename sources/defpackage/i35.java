package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i35 implements c45 {
    public final c45 a;
    public final String b;

    public i35(String str) {
        this.a = c45.po;
        this.b = str;
    }

    @Override // defpackage.c45
    public final Boolean a() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i35)) {
            return false;
        }
        i35 i35Var = (i35) obj;
        return this.b.equals(i35Var.b) && this.a.equals(i35Var.a);
    }

    @Override // defpackage.c45
    public final String h() {
        throw new IllegalStateException("Control is not a String");
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // defpackage.c45
    public final Iterator k() {
        return null;
    }

    @Override // defpackage.c45
    public final c45 o(String str, k24 k24Var, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    @Override // defpackage.c45
    public final Double p() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // defpackage.c45
    public final c45 q() {
        return new i35(this.b, this.a.q());
    }

    public i35(String str, c45 c45Var) {
        this.a = c45Var;
        this.b = str;
    }
}
