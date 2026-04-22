package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h81 {
    public static final h81 a;
    public static final h81 b;
    public static final h81 c;
    public static final h81 d;
    public static final h81 e;
    public static final /* synthetic */ h81[] f;

    static {
        h81 h81Var = new h81("ON_CONFIGURE", 0);
        a = h81Var;
        h81 h81Var2 = new h81("ON_CREATE", 1);
        b = h81Var2;
        h81 h81Var3 = new h81("ON_UPGRADE", 2);
        c = h81Var3;
        h81 h81Var4 = new h81("ON_DOWNGRADE", 3);
        d = h81Var4;
        h81 h81Var5 = new h81("ON_OPEN", 4);
        e = h81Var5;
        f = new h81[]{h81Var, h81Var2, h81Var3, h81Var4, h81Var5};
    }

    public static h81 valueOf(String str) {
        return (h81) Enum.valueOf(h81.class, str);
    }

    public static h81[] values() {
        return (h81[]) f.clone();
    }
}
