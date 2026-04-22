package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y51 {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile jp3 b = new jp3(0);
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.e(115, new a61(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.e(130, new a61(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.e(150, new a61(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.e(180, new a61(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.e(200, new a61(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.a[0] / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        ok1.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static x51 a(float f) {
        float f2;
        x51 a61Var;
        float[] fArr = a;
        if (f < 1.03f) {
            return null;
        }
        int i = (int) (f * 100.0f);
        x51 x51Var = (x51) b.c(i);
        if (x51Var != null) {
            return x51Var;
        }
        jp3 jp3Var = b;
        int iE = um1.e(jp3Var.c, i, jp3Var.a);
        if (iE >= 0) {
            return (x51) b.f(iE);
        }
        int i2 = -(iE + 1);
        int i3 = i2 - 1;
        if (i2 >= b.c) {
            a61 a61Var2 = new a61(new float[]{1.0f}, new float[]{f});
            b(f, a61Var2);
            return a61Var2;
        }
        if (i3 < 0) {
            a61Var = new a61(fArr, fArr);
            f2 = 1.0f;
        } else {
            f2 = b.a[i3] / 100.0f;
            a61Var = (x51) b.f(i3);
        }
        float f3 = b.a[i2] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f2 == f3 ? 0.0f : (f - f2) / (f3 - f2))) * 1.0f) + 0.0f;
        x51 x51Var2 = (x51) b.f(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f4 = fArr[i4];
            float fA = a61Var.a(f4);
            fArr2[i4] = ((x51Var2.a(f4) - fA) * fMax) + fA;
        }
        a61 a61Var3 = new a61(fArr, fArr2);
        b(f, a61Var3);
        return a61Var3;
    }

    public static void b(float f, a61 a61Var) {
        synchronized (c) {
            jp3 jp3VarA = b.clone();
            jp3VarA.e((int) (f * 100.0f), a61Var);
            b = jp3VarA;
        }
    }
}
