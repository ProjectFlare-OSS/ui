package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r83 {
    public static final r83 a;
    public static final r83 b;
    public static final r83 c;
    public static final /* synthetic */ r83[] d;

    static {
        r83 r83Var = new r83("AUTOMATIC", 0);
        a = r83Var;
        r83 r83Var2 = new r83("TRUNCATE", 1);
        b = r83Var2;
        r83 r83Var3 = new r83("WRITE_AHEAD_LOGGING", 2);
        c = r83Var3;
        d = new r83[]{r83Var, r83Var2, r83Var3};
    }

    public static r83 valueOf(String str) {
        return (r83) Enum.valueOf(r83.class, str);
    }

    public static r83[] values() {
        return (r83[]) d.clone();
    }
}
