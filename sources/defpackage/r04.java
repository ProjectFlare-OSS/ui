package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r04 {
    public static final r04 a;
    public static final r04 b;
    public static final /* synthetic */ r04[] c;

    static {
        r04 r04Var = new r04("On", 0);
        a = r04Var;
        r04 r04Var2 = new r04("Off", 1);
        b = r04Var2;
        c = new r04[]{r04Var, r04Var2, new r04("Indeterminate", 2)};
    }

    public static r04 valueOf(String str) {
        return (r04) Enum.valueOf(r04.class, str);
    }

    public static r04[] values() {
        return (r04[]) c.clone();
    }
}
