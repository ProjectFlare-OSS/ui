package defpackage;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l41 {
    public static final int[] a = new int[2];
    public static final Rect b = new Rect();

    public static final f23 a(View view, ed edVar) {
        int[] iArr = a;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        edVar.getLocationInWindow(iArr);
        int i3 = iArr[0];
        float f = i2 - iArr[1];
        view.getFocusedRect(b);
        float f2 = (i - i3) + r1.left;
        return new f23(f2, r1.top + f, r1.width() + f2, f + r1.top + r1.height());
    }

    public static final k41 b(int i) {
        if (i == 1) {
            return new k41(2);
        }
        if (i == 2) {
            return new k41(1);
        }
        if (i == 17) {
            return new k41(3);
        }
        if (i == 33) {
            return new k41(5);
        }
        if (i == 66) {
            return new k41(4);
        }
        if (i != 130) {
            return null;
        }
        return new k41(6);
    }
}
