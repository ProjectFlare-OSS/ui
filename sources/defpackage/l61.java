package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l61 {
    public static final l61 d = new l61("", "", false);
    public final String a;
    public final String b;
    public final boolean c;

    static {
        new l61("\n", "  ", true);
    }

    public l61(String str, String str2, boolean z) {
        if (!str.matches("[\r\n]*")) {
            xw.l("Only combinations of \\n and \\r are allowed in newline.");
            throw null;
        }
        if (!str2.matches("[ \t]*")) {
            xw.l("Only combinations of spaces and tabs are allowed in indent.");
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = z;
    }
}
