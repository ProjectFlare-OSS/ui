package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i61 implements Comparable {
    public final int a;
    public final int b;
    public final String c;
    public final String d;

    public i61(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i61 i61Var = (i61) obj;
        i61Var.getClass();
        int i = this.a - i61Var.a;
        return i == 0 ? this.b - i61Var.b : i;
    }
}
