package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cf4 implements bf4 {
    public final String b;
    public final sk1 c;
    public final sk1 d;

    public cf4(String str) {
        this.b = str;
        this.c = new sk1(str);
        this.d = new sk1(str.concat(" maximum"));
    }

    public final String toString() {
        return this.b;
    }
}
