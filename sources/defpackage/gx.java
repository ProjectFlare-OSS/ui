package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gx {
    public static final gx a;
    public static final gx b;
    public static final gx c;
    public static final /* synthetic */ gx[] d;

    static {
        gx gxVar = new gx("SUSPEND", 0);
        a = gxVar;
        gx gxVar2 = new gx("DROP_OLDEST", 1);
        b = gxVar2;
        gx gxVar3 = new gx("DROP_LATEST", 2);
        c = gxVar3;
        d = new gx[]{gxVar, gxVar2, gxVar3};
    }

    public static gx valueOf(String str) {
        return (gx) Enum.valueOf(gx.class, str);
    }

    public static gx[] values() {
        return (gx[]) d.clone();
    }
}
