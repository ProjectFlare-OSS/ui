package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nr0 {
    public final String a;
    public final String b;
    public final String c;
    public final Runnable d;
    public long e = -1;
    public int f = -1;
    public String g;
    public String h;

    public nr0(String str, String str2, String str3, Runnable runnable) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = runnable;
    }

    public final void a(int i, long j, String str) {
        this.e = j;
        this.f = i;
        this.g = str;
        this.h = str.concat("_has_shown");
    }
}
