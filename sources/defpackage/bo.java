package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bo extends bg0 {
    public final Context a;
    public final j40 b;
    public final j40 c;
    public final String d;

    public bo(Context context, j40 j40Var, j40 j40Var2, String str) {
        if (context == null) {
            ki4.q("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (j40Var == null) {
            ki4.q("Null wallClock");
            throw null;
        }
        this.b = j40Var;
        if (j40Var2 == null) {
            ki4.q("Null monotonicClock");
            throw null;
        }
        this.c = j40Var2;
        if (str != null) {
            this.d = str;
        } else {
            ki4.q("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bg0) {
            bo boVar = (bo) ((bg0) obj);
            if (this.a.equals(boVar.a) && this.b.equals(boVar.b) && this.c.equals(boVar.c) && this.d.equals(boVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return pk4.p(sb, this.d, "}");
    }
}
