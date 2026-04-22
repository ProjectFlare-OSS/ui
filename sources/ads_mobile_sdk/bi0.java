package ads_mobile_sdk;

import defpackage.a74;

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
public final class bi0 {
    public static final bi0 b;
    public static final bi0 c;
    public static final bi0[] d;
    public static final /* synthetic */ bi0[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    bi0 EF0;

    static {
        za1 za1Var = za1.DOUBLE;
        bi0 bi0Var = new bi0("DOUBLE", 0, 0, 1, za1Var);
        za1 za1Var2 = za1.FLOAT;
        bi0 bi0Var2 = new bi0("FLOAT", 1, 1, 1, za1Var2);
        za1 za1Var3 = za1.LONG;
        bi0 bi0Var3 = new bi0("INT64", 2, 2, 1, za1Var3);
        bi0 bi0Var4 = new bi0("UINT64", 3, 3, 1, za1Var3);
        za1 za1Var4 = za1.INT;
        bi0 bi0Var5 = new bi0("INT32", 4, 4, 1, za1Var4);
        bi0 bi0Var6 = new bi0("FIXED64", 5, 5, 1, za1Var3);
        bi0 bi0Var7 = new bi0("FIXED32", 6, 6, 1, za1Var4);
        za1 za1Var5 = za1.BOOLEAN;
        bi0 bi0Var8 = new bi0("BOOL", 7, 7, 1, za1Var5);
        za1 za1Var6 = za1.STRING;
        bi0 bi0Var9 = new bi0("STRING", 8, 8, 1, za1Var6);
        za1 za1Var7 = za1.MESSAGE;
        bi0 bi0Var10 = new bi0("MESSAGE", 9, 9, 1, za1Var7);
        za1 za1Var8 = za1.BYTE_STRING;
        bi0 bi0Var11 = new bi0("BYTES", 10, 10, 1, za1Var8);
        bi0 bi0Var12 = new bi0("UINT32", 11, 11, 1, za1Var4);
        za1 za1Var9 = za1.ENUM;
        bi0 bi0Var13 = new bi0("ENUM", 12, 12, 1, za1Var9);
        bi0 bi0Var14 = new bi0("SFIXED32", 13, 13, 1, za1Var4);
        bi0 bi0Var15 = new bi0("SFIXED64", 14, 14, 1, za1Var3);
        bi0 bi0Var16 = new bi0("SINT32", 15, 15, 1, za1Var4);
        bi0 bi0Var17 = new bi0("SINT64", 16, 16, 1, za1Var3);
        bi0 bi0Var18 = new bi0("GROUP", 17, 17, 1, za1Var7);
        bi0 bi0Var19 = new bi0("DOUBLE_LIST", 18, 18, 2, za1Var);
        bi0 bi0Var20 = new bi0("FLOAT_LIST", 19, 19, 2, za1Var2);
        bi0 bi0Var21 = new bi0("INT64_LIST", 20, 20, 2, za1Var3);
        bi0 bi0Var22 = new bi0("UINT64_LIST", 21, 21, 2, za1Var3);
        bi0 bi0Var23 = new bi0("INT32_LIST", 22, 22, 2, za1Var4);
        bi0 bi0Var24 = new bi0("FIXED64_LIST", 23, 23, 2, za1Var3);
        bi0 bi0Var25 = new bi0("FIXED32_LIST", 24, 24, 2, za1Var4);
        bi0 bi0Var26 = new bi0("BOOL_LIST", 25, 25, 2, za1Var5);
        bi0 bi0Var27 = new bi0("STRING_LIST", 26, 26, 2, za1Var6);
        bi0 bi0Var28 = new bi0("MESSAGE_LIST", 27, 27, 2, za1Var7);
        bi0 bi0Var29 = new bi0("BYTES_LIST", 28, 28, 2, za1Var8);
        bi0 bi0Var30 = new bi0("UINT32_LIST", 29, 29, 2, za1Var4);
        bi0 bi0Var31 = new bi0("ENUM_LIST", 30, 30, 2, za1Var9);
        bi0 bi0Var32 = new bi0("SFIXED32_LIST", 31, 31, 2, za1Var4);
        bi0 bi0Var33 = new bi0("SFIXED64_LIST", 32, 32, 2, za1Var3);
        bi0 bi0Var34 = new bi0("SINT32_LIST", 33, 33, 2, za1Var4);
        bi0 bi0Var35 = new bi0("SINT64_LIST", 34, 34, 2, za1Var3);
        bi0 bi0Var36 = new bi0("DOUBLE_LIST_PACKED", 35, 35, 3, za1Var);
        b = bi0Var36;
        bi0 bi0Var37 = new bi0("FLOAT_LIST_PACKED", 36, 36, 3, za1Var2);
        bi0 bi0Var38 = new bi0("INT64_LIST_PACKED", 37, 37, 3, za1Var3);
        bi0 bi0Var39 = new bi0("UINT64_LIST_PACKED", 38, 38, 3, za1Var3);
        bi0 bi0Var40 = new bi0("INT32_LIST_PACKED", 39, 39, 3, za1Var4);
        bi0 bi0Var41 = new bi0("FIXED64_LIST_PACKED", 40, 40, 3, za1Var3);
        bi0 bi0Var42 = new bi0("FIXED32_LIST_PACKED", 41, 41, 3, za1Var4);
        bi0 bi0Var43 = new bi0("BOOL_LIST_PACKED", 42, 42, 3, za1Var5);
        bi0 bi0Var44 = new bi0("UINT32_LIST_PACKED", 43, 43, 3, za1Var4);
        bi0 bi0Var45 = new bi0("ENUM_LIST_PACKED", 44, 44, 3, za1Var9);
        bi0 bi0Var46 = new bi0("SFIXED32_LIST_PACKED", 45, 45, 3, za1Var4);
        bi0 bi0Var47 = new bi0("SFIXED64_LIST_PACKED", 46, 46, 3, za1Var3);
        bi0 bi0Var48 = new bi0("SINT32_LIST_PACKED", 47, 47, 3, za1Var4);
        bi0 bi0Var49 = new bi0("SINT64_LIST_PACKED", 48, 48, 3, za1Var3);
        c = bi0Var49;
        e = new bi0[]{bi0Var, bi0Var2, bi0Var3, bi0Var4, bi0Var5, bi0Var6, bi0Var7, bi0Var8, bi0Var9, bi0Var10, bi0Var11, bi0Var12, bi0Var13, bi0Var14, bi0Var15, bi0Var16, bi0Var17, bi0Var18, bi0Var19, bi0Var20, bi0Var21, bi0Var22, bi0Var23, bi0Var24, bi0Var25, bi0Var26, bi0Var27, bi0Var28, bi0Var29, bi0Var30, bi0Var31, bi0Var32, bi0Var33, bi0Var34, bi0Var35, bi0Var36, bi0Var37, bi0Var38, bi0Var39, bi0Var40, bi0Var41, bi0Var42, bi0Var43, bi0Var44, bi0Var45, bi0Var46, bi0Var47, bi0Var48, bi0Var49, new bi0("GROUP_LIST", 49, 49, 2, za1Var7), new bi0("MAP", 50, 50, 4, za1.VOID)};
        bi0[] bi0VarArrValues = values();
        d = new bi0[bi0VarArrValues.length];
        for (bi0 bi0Var50 : bi0VarArrValues) {
            d[bi0Var50.a] = bi0Var50;
        }
    }

    public bi0(String str, int i, int i2, int i3, za1 za1Var) {
        this.a = i2;
        int iD = a74.d(i3);
        if (iD == 1 || iD == 3) {
            za1Var.getClass();
        }
        if (i3 == 1) {
            za1Var.ordinal();
        }
    }

    public static bi0[] values() {
        return (bi0[]) e.clone();
    }

    public final int a() {
        return this.a;
    }
}
