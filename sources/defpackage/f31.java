package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f31 {
    public static final f31 a;
    public static final f31 b;
    public static final /* synthetic */ f31[] c;

    static {
        f31 f31Var = new f31("UP", 0);
        a = f31Var;
        f31 f31Var2 = new f31("DOWN", 1);
        b = f31Var2;
        c = new f31[]{f31Var, f31Var2};
    }

    public static f31 valueOf(String str) {
        return (f31) Enum.valueOf(f31.class, str);
    }

    public static f31[] values() {
        return (f31[]) c.clone();
    }
}
