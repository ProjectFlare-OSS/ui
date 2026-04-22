package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class en2 {
    public static final en2 a;
    public static final en2 b;
    public static final en2 c;
    public static final /* synthetic */ en2[] d;

    static {
        en2 en2Var = new en2("NONE", 0);
        a = en2Var;
        en2 en2Var2 = new en2("UP", 1);
        b = en2Var2;
        en2 en2Var3 = new en2("DOWN", 2);
        c = en2Var3;
        d = new en2[]{en2Var, en2Var2, en2Var3};
    }

    public static en2 valueOf(String str) {
        return (en2) Enum.valueOf(en2.class, str);
    }

    public static en2[] values() {
        return (en2[]) d.clone();
    }
}
