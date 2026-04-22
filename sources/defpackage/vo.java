package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vo {
    public String a;
    public String b;
    public String c;
    public String d;
    public long e;
    public byte f;

    public final wo a() {
        if (this.f == 1 && this.a != null && this.b != null && this.c != null && this.d != null) {
            return new wo(this.a, this.b, this.c, this.d, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutId");
        }
        if (this.b == null) {
            sb.append(" variantId");
        }
        if (this.c == null) {
            sb.append(" parameterKey");
        }
        if (this.d == null) {
            sb.append(" parameterValue");
        }
        if ((this.f & 1) == 0) {
            sb.append(" templateVersion");
        }
        xw.p(nm4.j("Missing required properties:", sb));
        return null;
    }
}
