package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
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
public final class lz0 {
    public static final lz0 b;
    public static final lz0 c;
    public static final lz0[] d;
    public static final /* synthetic */ lz0[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    lz0 EF0;

    static {
        ho1 ho1Var = ho1.e;
        lz0 lz0Var = new lz0("DOUBLE", 0, 0, 1, ho1Var);
        ho1 ho1Var2 = ho1.d;
        lz0 lz0Var2 = new lz0("FLOAT", 1, 1, 1, ho1Var2);
        ho1 ho1Var3 = ho1.c;
        lz0 lz0Var3 = new lz0("INT64", 2, 2, 1, ho1Var3);
        lz0 lz0Var4 = new lz0("UINT64", 3, 3, 1, ho1Var3);
        ho1 ho1Var4 = ho1.b;
        lz0 lz0Var5 = new lz0("INT32", 4, 4, 1, ho1Var4);
        lz0 lz0Var6 = new lz0("FIXED64", 5, 5, 1, ho1Var3);
        lz0 lz0Var7 = new lz0("FIXED32", 6, 6, 1, ho1Var4);
        ho1 ho1Var5 = ho1.f;
        lz0 lz0Var8 = new lz0("BOOL", 7, 7, 1, ho1Var5);
        ho1 ho1Var6 = ho1.g;
        lz0 lz0Var9 = new lz0("STRING", 8, 8, 1, ho1Var6);
        ho1 ho1Var7 = ho1.j;
        lz0 lz0Var10 = new lz0("MESSAGE", 9, 9, 1, ho1Var7);
        ho1 ho1Var8 = ho1.h;
        lz0 lz0Var11 = new lz0("BYTES", 10, 10, 1, ho1Var8);
        lz0 lz0Var12 = new lz0("UINT32", 11, 11, 1, ho1Var4);
        ho1 ho1Var9 = ho1.i;
        lz0 lz0Var13 = new lz0("ENUM", 12, 12, 1, ho1Var9);
        lz0 lz0Var14 = new lz0("SFIXED32", 13, 13, 1, ho1Var4);
        lz0 lz0Var15 = new lz0("SFIXED64", 14, 14, 1, ho1Var3);
        lz0 lz0Var16 = new lz0("SINT32", 15, 15, 1, ho1Var4);
        lz0 lz0Var17 = new lz0("SINT64", 16, 16, 1, ho1Var3);
        lz0 lz0Var18 = new lz0("GROUP", 17, 17, 1, ho1Var7);
        lz0 lz0Var19 = new lz0("DOUBLE_LIST", 18, 18, 2, ho1Var);
        lz0 lz0Var20 = new lz0("FLOAT_LIST", 19, 19, 2, ho1Var2);
        lz0 lz0Var21 = new lz0("INT64_LIST", 20, 20, 2, ho1Var3);
        lz0 lz0Var22 = new lz0("UINT64_LIST", 21, 21, 2, ho1Var3);
        lz0 lz0Var23 = new lz0("INT32_LIST", 22, 22, 2, ho1Var4);
        lz0 lz0Var24 = new lz0("FIXED64_LIST", 23, 23, 2, ho1Var3);
        lz0 lz0Var25 = new lz0("FIXED32_LIST", 24, 24, 2, ho1Var4);
        lz0 lz0Var26 = new lz0("BOOL_LIST", 25, 25, 2, ho1Var5);
        lz0 lz0Var27 = new lz0("STRING_LIST", 26, 26, 2, ho1Var6);
        lz0 lz0Var28 = new lz0("MESSAGE_LIST", 27, 27, 2, ho1Var7);
        lz0 lz0Var29 = new lz0("BYTES_LIST", 28, 28, 2, ho1Var8);
        lz0 lz0Var30 = new lz0("UINT32_LIST", 29, 29, 2, ho1Var4);
        lz0 lz0Var31 = new lz0("ENUM_LIST", 30, 30, 2, ho1Var9);
        lz0 lz0Var32 = new lz0("SFIXED32_LIST", 31, 31, 2, ho1Var4);
        lz0 lz0Var33 = new lz0("SFIXED64_LIST", 32, 32, 2, ho1Var3);
        lz0 lz0Var34 = new lz0("SINT32_LIST", 33, 33, 2, ho1Var4);
        lz0 lz0Var35 = new lz0("SINT64_LIST", 34, 34, 2, ho1Var3);
        lz0 lz0Var36 = new lz0("DOUBLE_LIST_PACKED", 35, 35, 3, ho1Var);
        b = lz0Var36;
        lz0 lz0Var37 = new lz0("FLOAT_LIST_PACKED", 36, 36, 3, ho1Var2);
        lz0 lz0Var38 = new lz0("INT64_LIST_PACKED", 37, 37, 3, ho1Var3);
        lz0 lz0Var39 = new lz0("UINT64_LIST_PACKED", 38, 38, 3, ho1Var3);
        lz0 lz0Var40 = new lz0("INT32_LIST_PACKED", 39, 39, 3, ho1Var4);
        lz0 lz0Var41 = new lz0("FIXED64_LIST_PACKED", 40, 40, 3, ho1Var3);
        lz0 lz0Var42 = new lz0("FIXED32_LIST_PACKED", 41, 41, 3, ho1Var4);
        lz0 lz0Var43 = new lz0("BOOL_LIST_PACKED", 42, 42, 3, ho1Var5);
        lz0 lz0Var44 = new lz0("UINT32_LIST_PACKED", 43, 43, 3, ho1Var4);
        lz0 lz0Var45 = new lz0("ENUM_LIST_PACKED", 44, 44, 3, ho1Var9);
        lz0 lz0Var46 = new lz0("SFIXED32_LIST_PACKED", 45, 45, 3, ho1Var4);
        lz0 lz0Var47 = new lz0("SFIXED64_LIST_PACKED", 46, 46, 3, ho1Var3);
        lz0 lz0Var48 = new lz0("SINT32_LIST_PACKED", 47, 47, 3, ho1Var4);
        lz0 lz0Var49 = new lz0("SINT64_LIST_PACKED", 48, 48, 3, ho1Var3);
        c = lz0Var49;
        e = new lz0[]{lz0Var, lz0Var2, lz0Var3, lz0Var4, lz0Var5, lz0Var6, lz0Var7, lz0Var8, lz0Var9, lz0Var10, lz0Var11, lz0Var12, lz0Var13, lz0Var14, lz0Var15, lz0Var16, lz0Var17, lz0Var18, lz0Var19, lz0Var20, lz0Var21, lz0Var22, lz0Var23, lz0Var24, lz0Var25, lz0Var26, lz0Var27, lz0Var28, lz0Var29, lz0Var30, lz0Var31, lz0Var32, lz0Var33, lz0Var34, lz0Var35, lz0Var36, lz0Var37, lz0Var38, lz0Var39, lz0Var40, lz0Var41, lz0Var42, lz0Var43, lz0Var44, lz0Var45, lz0Var46, lz0Var47, lz0Var48, lz0Var49, new lz0("GROUP_LIST", 49, 49, 2, ho1Var7), new lz0("MAP", 50, 50, 4, ho1.a)};
        lz0[] lz0VarArrValues = values();
        d = new lz0[lz0VarArrValues.length];
        for (lz0 lz0Var50 : lz0VarArrValues) {
            d[lz0Var50.a] = lz0Var50;
        }
    }

    public lz0(String str, int i, int i2, int i3, ho1 ho1Var) {
        this.a = i2;
        int iQ = nm4.q(i3);
        if (iQ == 1 || iQ == 3) {
            ho1Var.getClass();
        }
        if (i3 == 1) {
            ho1Var.ordinal();
        }
    }

    public static lz0 valueOf(String str) {
        return (lz0) Enum.valueOf(lz0.class, str);
    }

    public static lz0[] values() {
        return (lz0[]) e.clone();
    }
}
