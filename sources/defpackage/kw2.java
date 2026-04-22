package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kw2 extends dl2 {
    public final Object a;

    public kw2(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.dl2
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.dl2
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kw2) {
            return this.a.equals(((kw2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.a + ")";
    }
}
