package defpackage;

import androidx.appcompat.widget.ActionBarContextView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements ob4 {
    public boolean a;
    public int b;
    public Object c;

    public static int e(int i, int i2) {
        if (i2 < 0) {
            xw.i("cannot store more than MAX_VALUE elements");
            return 0;
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    @Override // defpackage.ob4
    public void a() {
        this.a = true;
    }

    @Override // defpackage.ob4
    public void b() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }

    @Override // defpackage.ob4
    public void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.f = null;
        super/*android.view.View*/.setVisibility(this.b);
    }

    public void d(Object... objArr) {
        int length = objArr.length;
        k85.d(length, objArr);
        int i = this.b + length;
        Object[] objArr2 = (Object[]) this.c;
        if (objArr2.length < i) {
            this.c = Arrays.copyOf(objArr2, e(objArr2.length, i));
            this.a = false;
        } else if (this.a) {
            this.c = (Object[]) objArr2.clone();
            this.a = false;
        }
        System.arraycopy(objArr, 0, (Object[]) this.c, this.b, length);
        this.b += length;
    }
}
