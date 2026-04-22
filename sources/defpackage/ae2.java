package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ae2 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public ae2(float f, float f2, float f3, int i, long j) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ae2.class == obj.getClass()) {
            ae2 ae2Var = (ae2) obj;
            return this.c == ae2Var.c && this.d == ae2Var.d && this.b == ae2Var.b && this.a == ae2Var.a && this.e == ae2Var.e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + pk4.e(this.a, s82.j(s82.j(Float.hashCode(this.c) * 31, this.d, 31), this.b, 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.c + ", touchY=" + this.d + ", progress=" + this.b + ", swipeEdge=" + this.a + ", frameTimeMillis=" + this.e + ')';
    }
}
