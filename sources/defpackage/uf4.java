package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class uf4 {
    public static final mf4 c;
    public static final of4 d;
    public static final qf4 e;
    public static final /* synthetic */ uf4[] f;
    public final wf4 a;
    public final int b;

    /* JADX INFO: Fake field, exist only in values array */
    uf4 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    uf4 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    uf4 EF2;

    static {
        uf4 uf4Var = new uf4("DOUBLE", 0, wf4.d, 1);
        uf4 uf4Var2 = new uf4("FLOAT", 1, wf4.c, 5);
        wf4 wf4Var = wf4.b;
        uf4 uf4Var3 = new uf4("INT64", 2, wf4Var, 0);
        uf4 uf4Var4 = new uf4("UINT64", 3, wf4Var, 0);
        wf4 wf4Var2 = wf4.a;
        uf4 uf4Var5 = new uf4("INT32", 4, wf4Var2, 0);
        uf4 uf4Var6 = new uf4("FIXED64", 5, wf4Var, 1);
        uf4 uf4Var7 = new uf4("FIXED32", 6, wf4Var2, 5);
        uf4 uf4Var8 = new uf4("BOOL", 7, wf4.e, 0);
        mf4 mf4Var = new mf4("STRING", 8, wf4.f, 2);
        c = mf4Var;
        wf4 wf4Var3 = wf4.i;
        of4 of4Var = new of4("GROUP", 9, wf4Var3, 3);
        d = of4Var;
        qf4 qf4Var = new qf4("MESSAGE", 10, wf4Var3, 2);
        e = qf4Var;
        f = new uf4[]{uf4Var, uf4Var2, uf4Var3, uf4Var4, uf4Var5, uf4Var6, uf4Var7, uf4Var8, mf4Var, of4Var, qf4Var, new sf4("BYTES", 11, wf4.g, 2), new uf4("UINT32", 12, wf4Var2, 0), new uf4("ENUM", 13, wf4.h, 0), new uf4("SFIXED32", 14, wf4Var2, 5), new uf4("SFIXED64", 15, wf4Var, 1), new uf4("SINT32", 16, wf4Var2, 0), new uf4("SINT64", 17, wf4Var, 0)};
    }

    public uf4(String str, int i, wf4 wf4Var, int i2) {
        this.a = wf4Var;
        this.b = i2;
    }

    public static uf4 valueOf(String str) {
        return (uf4) Enum.valueOf(uf4.class, str);
    }

    public static uf4[] values() {
        return (uf4[]) f.clone();
    }
}
