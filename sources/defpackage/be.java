package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class be {
    public static final be a;
    public static final be b;
    public static final /* synthetic */ be[] c;

    static {
        be beVar = new be("SHOW_ORIGINAL", 0);
        a = beVar;
        be beVar2 = new be("SHOW_TRANSLATED", 1);
        b = beVar2;
        c = new be[]{beVar, beVar2};
    }

    public static be valueOf(String str) {
        return (be) Enum.valueOf(be.class, str);
    }

    public static be[] values() {
        return (be[]) c.clone();
    }
}
