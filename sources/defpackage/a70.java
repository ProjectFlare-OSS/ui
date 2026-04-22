package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a70 implements ye0, Serializable {
    public final ye0 a;
    public final we0 b;

    public a70(we0 we0Var, ye0 ye0Var) {
        ye0Var.getClass();
        we0Var.getClass();
        this.a = ye0Var;
        this.b = we0Var;
    }

    public final boolean equals(Object obj) {
        boolean zD;
        if (this == obj) {
            return true;
        }
        if (obj instanceof a70) {
            a70 a70Var = (a70) obj;
            int i = 2;
            a70 a70Var2 = a70Var;
            int i2 = 2;
            while (true) {
                ye0 ye0Var = a70Var2.a;
                a70Var2 = ye0Var instanceof a70 ? (a70) ye0Var : null;
                if (a70Var2 == null) {
                    break;
                }
                i2++;
            }
            a70 a70Var3 = this;
            while (true) {
                ye0 ye0Var2 = a70Var3.a;
                a70Var3 = ye0Var2 instanceof a70 ? (a70) ye0Var2 : null;
                if (a70Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    we0 we0Var = this.b;
                    if (!um1.d(a70Var.get(we0Var.getKey()), we0Var)) {
                        zD = false;
                        break;
                    }
                    ye0 ye0Var3 = this.a;
                    if (!(ye0Var3 instanceof a70)) {
                        ye0Var3.getClass();
                        we0 we0Var2 = (we0) ye0Var3;
                        zD = um1.d(a70Var.get(we0Var2.getKey()), we0Var2);
                        break;
                    }
                    this = (a70) ye0Var3;
                }
                if (zD) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        return e91Var.invoke(this.a.fold(obj, e91Var), this.b);
    }

    @Override // defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        xe0Var.getClass();
        while (true) {
            we0 we0Var = this.b.get(xe0Var);
            if (we0Var != null) {
                return we0Var;
            }
            ye0 ye0Var = this.a;
            if (!(ye0Var instanceof a70)) {
                return ye0Var.get(xe0Var);
            }
            this = (a70) ye0Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        xe0Var.getClass();
        we0 we0Var = this.b;
        we0 we0Var2 = we0Var.get(xe0Var);
        ye0 ye0Var = this.a;
        if (we0Var2 != null) {
            return ye0Var;
        }
        ye0 ye0VarMinusKey = ye0Var.minusKey(xe0Var);
        return ye0VarMinusKey == ye0Var ? this : ye0VarMinusKey == zv0.a ? we0Var : new a70(we0Var, ye0VarMinusKey);
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        ye0Var.getClass();
        return ye0Var == zv0.a ? this : (ye0) ye0Var.fold(this, new z60(1));
    }

    public final String toString() {
        return s82.t(new StringBuilder("["), (String) fold("", new z60(0)), ']');
    }
}
