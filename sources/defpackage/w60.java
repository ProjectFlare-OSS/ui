package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w60 implements cy3 {
    public final long a;

    public w60(long j) {
        this.a = j;
        if (j != 16) {
            return;
        }
        nk1.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.cy3
    public final float a() {
        return s50.d(this.a);
    }

    @Override // defpackage.cy3
    public final long d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w60) && s50.c(this.a, ((w60) obj).a);
    }

    public final int hashCode() {
        int i = s50.g;
        return Long.hashCode(this.a);
    }

    @Override // defpackage.cy3
    public final ji3 q() {
        return null;
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) s50.i(this.a)) + ')';
    }
}
