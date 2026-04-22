package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bm2 implements s30 {
    public final Class a;

    public bm2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // defpackage.s30
    public final Class a() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bm2) {
            return um1.d(this.a, ((bm2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
