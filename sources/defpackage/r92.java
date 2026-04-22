package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r92 {
    public static final PointF a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(int i) {
        return Math.max(0, Math.min(255, i));
    }

    public static int d(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!((i ^ i2) >= 0) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static void e(si3 si3Var, Path path) {
        Path path2;
        path.reset();
        PointF pointF = si3Var.b;
        ArrayList arrayList = si3Var.a;
        path.moveTo(pointF.x, pointF.y);
        float f = pointF.x;
        float f2 = pointF.y;
        PointF pointF2 = a;
        pointF2.set(f, f2);
        int i = 0;
        while (i < arrayList.size()) {
            zg0 zg0Var = (zg0) arrayList.get(i);
            PointF pointF3 = zg0Var.a;
            PointF pointF4 = zg0Var.b;
            PointF pointF5 = zg0Var.c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (si3Var.c) {
            path3.close();
        }
    }

    public static float f(float f, float f2, float f3) {
        return nm4.d(f2, f, f3, f);
    }

    public static void g(ur1 ur1Var, int i, ArrayList arrayList, ur1 ur1Var2, wr1 wr1Var) {
        if (ur1Var.a(i, wr1Var.getName())) {
            String name = wr1Var.getName();
            ur1 ur1Var3 = new ur1(ur1Var2);
            ur1Var3.a.add(name);
            ur1 ur1Var4 = new ur1(ur1Var3);
            ur1Var4.b = wr1Var;
            arrayList.add(ur1Var4);
        }
    }
}
