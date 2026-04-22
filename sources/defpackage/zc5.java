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
public final class zc5 {
    public static final zc5 b;
    public static final zc5 c;
    public static final zc5[] d;
    public static final /* synthetic */ zc5[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    zc5 EF0;

    static {
        de5 de5Var = de5.e;
        zc5 zc5Var = new zc5("DOUBLE", 0, 0, 1, de5Var);
        de5 de5Var2 = de5.d;
        zc5 zc5Var2 = new zc5("FLOAT", 1, 1, 1, de5Var2);
        de5 de5Var3 = de5.c;
        zc5 zc5Var3 = new zc5("INT64", 2, 2, 1, de5Var3);
        zc5 zc5Var4 = new zc5("UINT64", 3, 3, 1, de5Var3);
        de5 de5Var4 = de5.b;
        zc5 zc5Var5 = new zc5("INT32", 4, 4, 1, de5Var4);
        zc5 zc5Var6 = new zc5("FIXED64", 5, 5, 1, de5Var3);
        zc5 zc5Var7 = new zc5("FIXED32", 6, 6, 1, de5Var4);
        de5 de5Var5 = de5.f;
        zc5 zc5Var8 = new zc5("BOOL", 7, 7, 1, de5Var5);
        de5 de5Var6 = de5.g;
        zc5 zc5Var9 = new zc5("STRING", 8, 8, 1, de5Var6);
        de5 de5Var7 = de5.j;
        zc5 zc5Var10 = new zc5("MESSAGE", 9, 9, 1, de5Var7);
        de5 de5Var8 = de5.h;
        zc5 zc5Var11 = new zc5("BYTES", 10, 10, 1, de5Var8);
        zc5 zc5Var12 = new zc5("UINT32", 11, 11, 1, de5Var4);
        de5 de5Var9 = de5.i;
        zc5 zc5Var13 = new zc5("ENUM", 12, 12, 1, de5Var9);
        zc5 zc5Var14 = new zc5("SFIXED32", 13, 13, 1, de5Var4);
        zc5 zc5Var15 = new zc5("SFIXED64", 14, 14, 1, de5Var3);
        zc5 zc5Var16 = new zc5("SINT32", 15, 15, 1, de5Var4);
        zc5 zc5Var17 = new zc5("SINT64", 16, 16, 1, de5Var3);
        zc5 zc5Var18 = new zc5("GROUP", 17, 17, 1, de5Var7);
        zc5 zc5Var19 = new zc5("DOUBLE_LIST", 18, 18, 2, de5Var);
        zc5 zc5Var20 = new zc5("FLOAT_LIST", 19, 19, 2, de5Var2);
        zc5 zc5Var21 = new zc5("INT64_LIST", 20, 20, 2, de5Var3);
        zc5 zc5Var22 = new zc5("UINT64_LIST", 21, 21, 2, de5Var3);
        zc5 zc5Var23 = new zc5("INT32_LIST", 22, 22, 2, de5Var4);
        zc5 zc5Var24 = new zc5("FIXED64_LIST", 23, 23, 2, de5Var3);
        zc5 zc5Var25 = new zc5("FIXED32_LIST", 24, 24, 2, de5Var4);
        zc5 zc5Var26 = new zc5("BOOL_LIST", 25, 25, 2, de5Var5);
        zc5 zc5Var27 = new zc5("STRING_LIST", 26, 26, 2, de5Var6);
        zc5 zc5Var28 = new zc5("MESSAGE_LIST", 27, 27, 2, de5Var7);
        zc5 zc5Var29 = new zc5("BYTES_LIST", 28, 28, 2, de5Var8);
        zc5 zc5Var30 = new zc5("UINT32_LIST", 29, 29, 2, de5Var4);
        zc5 zc5Var31 = new zc5("ENUM_LIST", 30, 30, 2, de5Var9);
        zc5 zc5Var32 = new zc5("SFIXED32_LIST", 31, 31, 2, de5Var4);
        zc5 zc5Var33 = new zc5("SFIXED64_LIST", 32, 32, 2, de5Var3);
        zc5 zc5Var34 = new zc5("SINT32_LIST", 33, 33, 2, de5Var4);
        zc5 zc5Var35 = new zc5("SINT64_LIST", 34, 34, 2, de5Var3);
        zc5 zc5Var36 = new zc5("DOUBLE_LIST_PACKED", 35, 35, 3, de5Var);
        b = zc5Var36;
        zc5 zc5Var37 = new zc5("FLOAT_LIST_PACKED", 36, 36, 3, de5Var2);
        zc5 zc5Var38 = new zc5("INT64_LIST_PACKED", 37, 37, 3, de5Var3);
        zc5 zc5Var39 = new zc5("UINT64_LIST_PACKED", 38, 38, 3, de5Var3);
        zc5 zc5Var40 = new zc5("INT32_LIST_PACKED", 39, 39, 3, de5Var4);
        zc5 zc5Var41 = new zc5("FIXED64_LIST_PACKED", 40, 40, 3, de5Var3);
        zc5 zc5Var42 = new zc5("FIXED32_LIST_PACKED", 41, 41, 3, de5Var4);
        zc5 zc5Var43 = new zc5("BOOL_LIST_PACKED", 42, 42, 3, de5Var5);
        zc5 zc5Var44 = new zc5("UINT32_LIST_PACKED", 43, 43, 3, de5Var4);
        zc5 zc5Var45 = new zc5("ENUM_LIST_PACKED", 44, 44, 3, de5Var9);
        zc5 zc5Var46 = new zc5("SFIXED32_LIST_PACKED", 45, 45, 3, de5Var4);
        zc5 zc5Var47 = new zc5("SFIXED64_LIST_PACKED", 46, 46, 3, de5Var3);
        zc5 zc5Var48 = new zc5("SINT32_LIST_PACKED", 47, 47, 3, de5Var4);
        zc5 zc5Var49 = new zc5("SINT64_LIST_PACKED", 48, 48, 3, de5Var3);
        c = zc5Var49;
        e = new zc5[]{zc5Var, zc5Var2, zc5Var3, zc5Var4, zc5Var5, zc5Var6, zc5Var7, zc5Var8, zc5Var9, zc5Var10, zc5Var11, zc5Var12, zc5Var13, zc5Var14, zc5Var15, zc5Var16, zc5Var17, zc5Var18, zc5Var19, zc5Var20, zc5Var21, zc5Var22, zc5Var23, zc5Var24, zc5Var25, zc5Var26, zc5Var27, zc5Var28, zc5Var29, zc5Var30, zc5Var31, zc5Var32, zc5Var33, zc5Var34, zc5Var35, zc5Var36, zc5Var37, zc5Var38, zc5Var39, zc5Var40, zc5Var41, zc5Var42, zc5Var43, zc5Var44, zc5Var45, zc5Var46, zc5Var47, zc5Var48, zc5Var49, new zc5("GROUP_LIST", 49, 49, 2, de5Var7), new zc5("MAP", 50, 50, 4, de5.a)};
        zc5[] zc5VarArrValues = values();
        d = new zc5[zc5VarArrValues.length];
        for (zc5 zc5Var50 : zc5VarArrValues) {
            d[zc5Var50.a] = zc5Var50;
        }
    }

    public zc5(String str, int i, int i2, int i3, de5 de5Var) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            de5Var.getClass();
        }
        if (i3 == 1) {
            de5 de5Var2 = de5.a;
            de5Var.ordinal();
        }
    }

    public static zc5[] values() {
        return (zc5[]) e.clone();
    }
}
