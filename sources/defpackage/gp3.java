package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gp3 {
    public final cy3 a;
    public final long b;
    public final d61 c;
    public final b61 d;
    public final c61 e;
    public final String f;
    public final long g;
    public final ms h;
    public final dy3 i;
    public final oz1 j;
    public final long k;
    public final vx3 l;
    public final ki3 m;
    public final z34 n;

    public gp3(long j, long j2, d61 d61Var, b61 b61Var, c61 c61Var, um1 um1Var, String str, long j3, ms msVar, dy3 dy3Var, oz1 oz1Var, long j4, vx3 vx3Var, ki3 ki3Var, int i) {
        ki3 ki3Var2;
        cy3 w60Var;
        long j5 = (i & 1) != 0 ? s50.f : j;
        long j6 = (i & 2) != 0 ? ty3.c : j2;
        d61 d61Var2 = (i & 4) != 0 ? null : d61Var;
        b61 b61Var2 = (i & 8) != 0 ? null : b61Var;
        c61 c61Var2 = (i & 16) != 0 ? null : c61Var;
        String str2 = (i & 64) != 0 ? null : str;
        long j7 = (i & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) != 0 ? ty3.c : j3;
        ms msVar2 = (i & 256) != 0 ? null : msVar;
        dy3 dy3Var2 = (i & 512) != 0 ? null : dy3Var;
        oz1 oz1Var2 = (i & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 ? null : oz1Var;
        long j8 = (i & 2048) != 0 ? s50.f : j4;
        vx3 vx3Var2 = (i & 4096) != 0 ? null : vx3Var;
        ki3 ki3Var3 = (i & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? null : ki3Var;
        if (j5 != 16) {
            ki3Var2 = ki3Var3;
            w60Var = new w60(j5);
        } else {
            ki3Var2 = ki3Var3;
            w60Var = ke1.t;
        }
        this.a = w60Var;
        this.b = j6;
        this.c = d61Var2;
        this.d = b61Var2;
        this.e = c61Var2;
        this.f = str2;
        this.g = j7;
        this.h = msVar2;
        this.i = dy3Var2;
        this.j = oz1Var2;
        this.k = j8;
        this.l = vx3Var2;
        this.m = ki3Var2;
        this.n = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp3)) {
            return false;
        }
        gp3 gp3Var = (gp3) obj;
        if (this == gp3Var || (ty3.a(this.b, gp3Var.b) && um1.d(this.c, gp3Var.c) && um1.d(this.d, gp3Var.d) && um1.d(this.e, gp3Var.e) && um1.d(null, null) && um1.d(this.f, gp3Var.f) && ty3.a(this.g, gp3Var.g) && um1.d(this.h, gp3Var.h) && um1.d(this.i, gp3Var.i) && um1.d(this.j, gp3Var.j) && s50.c(this.k, gp3Var.k))) {
            if (um1.d(this.a, gp3Var.a) && um1.d(this.l, gp3Var.l) && um1.d(this.m, gp3Var.m) && um1.d(this.n, gp3Var.n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        cy3 cy3Var = this.a;
        long jD = cy3Var.d();
        int i = s50.g;
        int iHashCode = Long.hashCode(jD) * 31;
        ji3 ji3VarQ = cy3Var.q();
        int iHashCode2 = (Float.hashCode(cy3Var.a()) + ((iHashCode + (ji3VarQ != null ? ji3VarQ.hashCode() : 0)) * 31)) * 31;
        uy3[] uy3VarArr = ty3.b;
        int iH = pk4.h(iHashCode2, this.b, 31);
        d61 d61Var = this.c;
        int i2 = (iH + (d61Var != null ? d61Var.a : 0)) * 31;
        b61 b61Var = this.d;
        int iHashCode3 = (i2 + (b61Var != null ? Integer.hashCode(b61Var.a) : 0)) * 31;
        c61 c61Var = this.e;
        int iHashCode4 = (((iHashCode3 + (c61Var != null ? Integer.hashCode(c61Var.a) : 0)) * 31) + 0) * 31;
        String str = this.f;
        int iH2 = pk4.h((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31, this.g, 31);
        ms msVar = this.h;
        int iHashCode5 = (iH2 + (msVar != null ? Float.hashCode(msVar.a) : 0)) * 31;
        dy3 dy3Var = this.i;
        int iHashCode6 = (iHashCode5 + (dy3Var != null ? dy3Var.hashCode() : 0)) * 31;
        oz1 oz1Var = this.j;
        int iH3 = pk4.h((iHashCode6 + (oz1Var != null ? oz1Var.a.hashCode() : 0)) * 31, this.k, 31);
        vx3 vx3Var = this.l;
        int i3 = (iH3 + (vx3Var != null ? vx3Var.a : 0)) * 31;
        ki3 ki3Var = this.m;
        int iHashCode7 = (i3 + (ki3Var != null ? ki3Var.hashCode() : 0)) * 961;
        z34 z34Var = this.n;
        return iHashCode7 + (z34Var != null ? z34Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        cy3 cy3Var = this.a;
        sb.append((Object) s50.i(cy3Var.d()));
        sb.append(", brush=");
        sb.append(cy3Var.q());
        sb.append(", alpha=");
        sb.append(cy3Var.a());
        sb.append(", fontSize=");
        sb.append((Object) ty3.d(this.b));
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append((Object) null);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f);
        sb.append(", letterSpacing=");
        sb.append((Object) ty3.d(this.g));
        sb.append(", baselineShift=");
        sb.append(this.h);
        sb.append(", textGeometricTransform=");
        sb.append(this.i);
        sb.append(", localeList=");
        sb.append(this.j);
        sb.append(", background=");
        sb.append((Object) s50.i(this.k));
        sb.append(", textDecoration=");
        sb.append(this.l);
        sb.append(", shadow=");
        sb.append(this.m);
        sb.append(", platformStyle=null, drawStyle=");
        sb.append(this.n);
        sb.append(')');
        return sb.toString();
    }
}
