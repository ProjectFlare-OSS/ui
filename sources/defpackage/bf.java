package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bf {
    public final Path a;
    public RectF b;
    public float[] c;

    public bf(Path path) {
        this.a = path;
    }

    public static void a(bf bfVar, e93 e93Var) {
        if (bfVar.b == null) {
            bfVar.b = new RectF();
        }
        RectF rectF = bfVar.b;
        rectF.getClass();
        float f = e93Var.a;
        long j = e93Var.h;
        long j2 = e93Var.g;
        long j3 = e93Var.f;
        long j4 = e93Var.e;
        rectF.set(f, e93Var.b, e93Var.c, e93Var.d);
        if (bfVar.c == null) {
            bfVar.c = new float[8];
        }
        float[] fArr = bfVar.c;
        fArr.getClass();
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = bfVar.a;
        RectF rectF2 = bfVar.b;
        rectF2.getClass();
        float[] fArr2 = bfVar.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }
}
