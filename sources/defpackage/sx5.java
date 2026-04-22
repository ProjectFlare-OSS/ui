package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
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
public final class sx5 {
    public static final sx5 c;
    public static final sx5 d;
    public static final sx5 e;
    public static final /* synthetic */ sx5[] f;
    public final wx5 a;
    public final int b;

    /* JADX INFO: Fake field, exist only in values array */
    sx5 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    sx5 EF2;

    static {
        sx5 sx5Var = new sx5("DOUBLE", 0, wx5.d, 1);
        sx5 sx5Var2 = new sx5("FLOAT", 1, wx5.c, 5);
        wx5 wx5Var = wx5.b;
        sx5 sx5Var3 = new sx5("INT64", 2, wx5Var, 0);
        c = sx5Var3;
        sx5 sx5Var4 = new sx5("UINT64", 3, wx5Var, 0);
        wx5 wx5Var2 = wx5.a;
        sx5 sx5Var5 = new sx5("INT32", 4, wx5Var2, 0);
        sx5 sx5Var6 = new sx5("FIXED64", 5, wx5Var, 1);
        sx5 sx5Var7 = new sx5("FIXED32", 6, wx5Var2, 5);
        sx5 sx5Var8 = new sx5("BOOL", 7, wx5.e, 0);
        sx5 sx5Var9 = new sx5("STRING", 8, wx5.f, 2);
        d = sx5Var9;
        wx5 wx5Var3 = wx5.i;
        sx5 sx5Var10 = new sx5("GROUP", 9, wx5Var3, 3);
        e = sx5Var10;
        f = new sx5[]{sx5Var, sx5Var2, sx5Var3, sx5Var4, sx5Var5, sx5Var6, sx5Var7, sx5Var8, sx5Var9, sx5Var10, new sx5("MESSAGE", 10, wx5Var3, 2), new sx5("BYTES", 11, wx5.g, 2), new sx5("UINT32", 12, wx5Var2, 0), new sx5("ENUM", 13, wx5.h, 0), new sx5("SFIXED32", 14, wx5Var2, 5), new sx5("SFIXED64", 15, wx5Var, 1), new sx5("SINT32", 16, wx5Var2, 0), new sx5("SINT64", 17, wx5Var, 0)};
    }

    public sx5(String str, int i, wx5 wx5Var, int i2) {
        this.a = wx5Var;
        this.b = i2;
    }

    public static sx5[] values() {
        return (sx5[]) f.clone();
    }
}
