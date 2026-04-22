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
public final class kz0 {
    public static final kz0 b;
    public static final kz0 c;
    public static final kz0[] d;
    public static final /* synthetic */ kz0[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    kz0 EF0;

    static {
        go1 go1Var = go1.e;
        kz0 kz0Var = new kz0("DOUBLE", 0, 0, 1, go1Var);
        go1 go1Var2 = go1.d;
        kz0 kz0Var2 = new kz0("FLOAT", 1, 1, 1, go1Var2);
        go1 go1Var3 = go1.c;
        kz0 kz0Var3 = new kz0("INT64", 2, 2, 1, go1Var3);
        kz0 kz0Var4 = new kz0("UINT64", 3, 3, 1, go1Var3);
        go1 go1Var4 = go1.b;
        kz0 kz0Var5 = new kz0("INT32", 4, 4, 1, go1Var4);
        kz0 kz0Var6 = new kz0("FIXED64", 5, 5, 1, go1Var3);
        kz0 kz0Var7 = new kz0("FIXED32", 6, 6, 1, go1Var4);
        go1 go1Var5 = go1.f;
        kz0 kz0Var8 = new kz0("BOOL", 7, 7, 1, go1Var5);
        go1 go1Var6 = go1.g;
        kz0 kz0Var9 = new kz0("STRING", 8, 8, 1, go1Var6);
        go1 go1Var7 = go1.j;
        kz0 kz0Var10 = new kz0("MESSAGE", 9, 9, 1, go1Var7);
        go1 go1Var8 = go1.h;
        kz0 kz0Var11 = new kz0("BYTES", 10, 10, 1, go1Var8);
        kz0 kz0Var12 = new kz0("UINT32", 11, 11, 1, go1Var4);
        go1 go1Var9 = go1.i;
        kz0 kz0Var13 = new kz0("ENUM", 12, 12, 1, go1Var9);
        kz0 kz0Var14 = new kz0("SFIXED32", 13, 13, 1, go1Var4);
        kz0 kz0Var15 = new kz0("SFIXED64", 14, 14, 1, go1Var3);
        kz0 kz0Var16 = new kz0("SINT32", 15, 15, 1, go1Var4);
        kz0 kz0Var17 = new kz0("SINT64", 16, 16, 1, go1Var3);
        kz0 kz0Var18 = new kz0("GROUP", 17, 17, 1, go1Var7);
        kz0 kz0Var19 = new kz0("DOUBLE_LIST", 18, 18, 2, go1Var);
        kz0 kz0Var20 = new kz0("FLOAT_LIST", 19, 19, 2, go1Var2);
        kz0 kz0Var21 = new kz0("INT64_LIST", 20, 20, 2, go1Var3);
        kz0 kz0Var22 = new kz0("UINT64_LIST", 21, 21, 2, go1Var3);
        kz0 kz0Var23 = new kz0("INT32_LIST", 22, 22, 2, go1Var4);
        kz0 kz0Var24 = new kz0("FIXED64_LIST", 23, 23, 2, go1Var3);
        kz0 kz0Var25 = new kz0("FIXED32_LIST", 24, 24, 2, go1Var4);
        kz0 kz0Var26 = new kz0("BOOL_LIST", 25, 25, 2, go1Var5);
        kz0 kz0Var27 = new kz0("STRING_LIST", 26, 26, 2, go1Var6);
        kz0 kz0Var28 = new kz0("MESSAGE_LIST", 27, 27, 2, go1Var7);
        kz0 kz0Var29 = new kz0("BYTES_LIST", 28, 28, 2, go1Var8);
        kz0 kz0Var30 = new kz0("UINT32_LIST", 29, 29, 2, go1Var4);
        kz0 kz0Var31 = new kz0("ENUM_LIST", 30, 30, 2, go1Var9);
        kz0 kz0Var32 = new kz0("SFIXED32_LIST", 31, 31, 2, go1Var4);
        kz0 kz0Var33 = new kz0("SFIXED64_LIST", 32, 32, 2, go1Var3);
        kz0 kz0Var34 = new kz0("SINT32_LIST", 33, 33, 2, go1Var4);
        kz0 kz0Var35 = new kz0("SINT64_LIST", 34, 34, 2, go1Var3);
        kz0 kz0Var36 = new kz0("DOUBLE_LIST_PACKED", 35, 35, 3, go1Var);
        b = kz0Var36;
        kz0 kz0Var37 = new kz0("FLOAT_LIST_PACKED", 36, 36, 3, go1Var2);
        kz0 kz0Var38 = new kz0("INT64_LIST_PACKED", 37, 37, 3, go1Var3);
        kz0 kz0Var39 = new kz0("UINT64_LIST_PACKED", 38, 38, 3, go1Var3);
        kz0 kz0Var40 = new kz0("INT32_LIST_PACKED", 39, 39, 3, go1Var4);
        kz0 kz0Var41 = new kz0("FIXED64_LIST_PACKED", 40, 40, 3, go1Var3);
        kz0 kz0Var42 = new kz0("FIXED32_LIST_PACKED", 41, 41, 3, go1Var4);
        kz0 kz0Var43 = new kz0("BOOL_LIST_PACKED", 42, 42, 3, go1Var5);
        kz0 kz0Var44 = new kz0("UINT32_LIST_PACKED", 43, 43, 3, go1Var4);
        kz0 kz0Var45 = new kz0("ENUM_LIST_PACKED", 44, 44, 3, go1Var9);
        kz0 kz0Var46 = new kz0("SFIXED32_LIST_PACKED", 45, 45, 3, go1Var4);
        kz0 kz0Var47 = new kz0("SFIXED64_LIST_PACKED", 46, 46, 3, go1Var3);
        kz0 kz0Var48 = new kz0("SINT32_LIST_PACKED", 47, 47, 3, go1Var4);
        kz0 kz0Var49 = new kz0("SINT64_LIST_PACKED", 48, 48, 3, go1Var3);
        c = kz0Var49;
        e = new kz0[]{kz0Var, kz0Var2, kz0Var3, kz0Var4, kz0Var5, kz0Var6, kz0Var7, kz0Var8, kz0Var9, kz0Var10, kz0Var11, kz0Var12, kz0Var13, kz0Var14, kz0Var15, kz0Var16, kz0Var17, kz0Var18, kz0Var19, kz0Var20, kz0Var21, kz0Var22, kz0Var23, kz0Var24, kz0Var25, kz0Var26, kz0Var27, kz0Var28, kz0Var29, kz0Var30, kz0Var31, kz0Var32, kz0Var33, kz0Var34, kz0Var35, kz0Var36, kz0Var37, kz0Var38, kz0Var39, kz0Var40, kz0Var41, kz0Var42, kz0Var43, kz0Var44, kz0Var45, kz0Var46, kz0Var47, kz0Var48, kz0Var49, new kz0("GROUP_LIST", 49, 49, 2, go1Var7), new kz0("MAP", 50, 50, 4, go1.a)};
        kz0[] kz0VarArrValues = values();
        d = new kz0[kz0VarArrValues.length];
        for (kz0 kz0Var50 : kz0VarArrValues) {
            d[kz0Var50.a] = kz0Var50;
        }
    }

    public kz0(String str, int i, int i2, int i3, go1 go1Var) {
        this.a = i2;
        int iQ = nm4.q(i3);
        if (iQ == 1 || iQ == 3) {
            go1Var.getClass();
        }
        if (i3 == 1) {
            go1Var.ordinal();
        }
    }

    public static kz0 valueOf(String str) {
        return (kz0) Enum.valueOf(kz0.class, str);
    }

    public static kz0[] values() {
        return (kz0[]) e.clone();
    }
}
