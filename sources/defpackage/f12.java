package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f12 {
    public HashMap c;
    public HashMap d;
    public float e;
    public HashMap f;
    public ArrayList g;
    public jp3 h;
    public p02 i;
    public ArrayList j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public final nr2 a = new nr2();
    public final HashSet b = new HashSet();
    public int p = 0;

    public final void a(String str) {
        h02.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.m - this.l) / this.n) * 1000.0f);
    }

    public final Map c() {
        float fC = r74.c();
        if (fC != this.e) {
            for (Map.Entry entry : this.d.entrySet()) {
                HashMap map = this.d;
                String str = (String) entry.getKey();
                x12 x12Var = (x12) entry.getValue();
                float f = this.e / fC;
                int i = (int) (x12Var.a * f);
                int i2 = (int) (x12Var.b * f);
                x12 x12Var2 = new x12(i, i2, x12Var.c, x12Var.d, x12Var.e);
                Bitmap bitmap = x12Var.f;
                if (bitmap != null) {
                    x12Var2.f = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                }
                map.put(str, x12Var2);
            }
        }
        this.e = fC;
        return this.d;
    }

    public final z32 d(String str) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            z32 z32Var = (z32) this.g.get(i);
            String str2 = z32Var.a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return z32Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append(((pt1) obj).a("\t"));
        }
        return sb.toString();
    }
}
