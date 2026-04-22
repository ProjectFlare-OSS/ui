package defpackage;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f94 extends e32 {
    public final /* synthetic */ int e;

    public f94(int i, Class cls, int i2, int i3, int i4) {
        this.e = i4;
        this.a = i;
        this.d = cls;
        this.c = i2;
        this.b = i3;
    }

    @Override // defpackage.e32
    public final Object c(View view) {
        switch (this.e) {
            case 0:
                return Boolean.valueOf(n94.c(view));
            case 1:
                return n94.a(view);
            case 2:
                return p94.b(view);
            default:
                return Boolean.valueOf(n94.b(view));
        }
    }

    @Override // defpackage.e32
    public final void d(View view, Object obj) {
        switch (this.e) {
            case 0:
                n94.f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                n94.e(view, (CharSequence) obj);
                break;
            case 2:
                p94.c(view, (CharSequence) obj);
                break;
            default:
                n94.d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // defpackage.e32
    public final boolean h(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }
}
