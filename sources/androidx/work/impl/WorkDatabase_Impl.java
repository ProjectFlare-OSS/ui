package androidx.work.impl;

import android.content.Context;
import defpackage.gj2;
import defpackage.il0;
import defpackage.jo2;
import defpackage.kn1;
import defpackage.l35;
import defpackage.l92;
import defpackage.ps3;
import defpackage.w83;
import defpackage.wu3;
import defpackage.x24;
import defpackage.xg0;
import defpackage.xt;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile l35 k;
    public volatile xg0 l;
    public volatile ps3 m;
    public volatile jo2 n;
    public volatile ps3 o;
    public volatile x24 p;
    public volatile l92 q;

    @Override // defpackage.s83
    public final kn1 e() {
        return new kn1(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // defpackage.s83
    public final wu3 g(il0 il0Var) {
        w83 w83Var = new w83(il0Var, new gj2(this));
        Context context = il0Var.a;
        context.getClass();
        return il0Var.c.c(new xt(context, il0Var.b, w83Var, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final xg0 r() {
        xg0 xg0Var;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new xg0(this);
                }
                xg0Var = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xg0Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final l92 s() {
        l92 l92Var;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new l92(this);
                }
                l92Var = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return l92Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final jo2 t() {
        jo2 jo2Var;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new jo2(this);
                }
                jo2Var = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jo2Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final ps3 u() {
        ps3 ps3Var;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    this.o = new ps3(this, 14);
                }
                ps3Var = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ps3Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final x24 v() {
        x24 x24Var;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new x24(this);
                }
                x24Var = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return x24Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final l35 w() {
        l35 l35Var;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new l35(this);
                }
                l35Var = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return l35Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final ps3 x() {
        ps3 ps3Var;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new ps3(this, 15);
                }
                ps3Var = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ps3Var;
    }
}
