package ads_mobile_sdk;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import defpackage.ev4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wo1 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ ev4 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ double c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo1(ev4 ev4Var, String str, double d, int i, int i2) {
        super(0);
        this.a = ev4Var;
        this.b = str;
        this.c = d;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(Resources.getSystem(), (Bitmap) ((op0) this.a).b);
        Uri uri = Uri.parse(this.b);
        uri.getClass();
        return new a81(bitmapDrawable, uri, this.c, this.d, this.e);
    }
}
