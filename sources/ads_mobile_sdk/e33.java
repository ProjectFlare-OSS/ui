package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e33 {
    public final qd2 a;
    public e91 b;
    public eg2 c;
    public o6 d;

    public e33(qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var) {
        qd2Var.getClass();
        e91Var.getClass();
        eg2Var.getClass();
        o6Var.getClass();
        this.a = qd2Var;
        this.b = e91Var;
        this.c = eg2Var;
        this.d = o6Var;
    }

    public final void a(e33 e33Var) {
        e33Var.getClass();
        e91 e91Var = e33Var.b;
        e91 e91Var2 = this.b;
        e91Var2.b = e91Var.b;
        e91Var2.a = e91Var.a;
        e91Var2.e = e91Var.e;
        e91Var2.d = e91Var.d;
        e91Var2.c = e91Var.c;
        eg2 eg2Var = e33Var.c;
        eg2 eg2Var2 = this.c;
        eg2Var2.b = eg2Var.b;
        eg2Var2.d = eg2Var.d;
        eg2Var2.e = eg2Var.e;
        eg2Var2.a = eg2Var.a;
        eg2Var2.c = eg2Var.c;
        eg2Var2.f = eg2Var.f;
        o6 o6Var = e33Var.d;
        o6 o6Var2 = this.d;
        o6Var2.b = o6Var.b;
        o6Var2.c = o6Var.c;
        o6Var2.a = o6Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e33)) {
            return false;
        }
        e33 e33Var = (e33) obj;
        return defpackage.um1.d(this.a, e33Var.a) && defpackage.um1.d(this.b, e33Var.b) && defpackage.um1.d(this.c, e33Var.c) && defpackage.um1.d(this.d, e33Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TraceMetaSet(publisherRequestTraceMeta=" + this.a + ", internalRequestTraceMeta=" + this.b + ", renderTraceMeta=" + this.c + ", adTraceMeta=" + this.d + ")";
    }
}
