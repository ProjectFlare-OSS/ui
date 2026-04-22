package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.tombayley.volumepanel.R;
import defpackage.cj4;
import defpackage.f72;
import defpackage.n80;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f12 extends cj4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ g12 b;
    public final /* synthetic */ InternalNativeAd c;
    public final /* synthetic */ ImageView.ScaleType d;

    public f12(Context context, g12 g12Var, InternalNativeAd internalNativeAd, ImageView.ScaleType scaleType) {
        this.a = context;
        this.b = g12Var;
        this.c = internalNativeAd;
        this.d = scaleType;
    }

    @Override // defpackage.cj4
    public final void a(n80 n80Var, LinearLayout linearLayout) {
        n80Var.getClass();
        linearLayout.getClass();
        NativeAdView nativeAdView = new NativeAdView(n80Var);
        nativeAdView.setTag("ad_view_tag");
        nativeAdView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setBackgroundColor(-1);
        linearLayout.addView(nativeAdView);
        LinearLayout linearLayout2 = new LinearLayout(n80Var);
        linearLayout2.setTag("layout_tag");
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(-1);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        nativeAdView.addView(linearLayout2);
        Resources resources = this.a.getResources();
        if (resources == null) {
            return;
        }
        String string = resources.getString(R.string.native_headline);
        string.getClass();
        linearLayout2.addView(g12.a(this.b, n80Var, string, "headline_header_tag"));
        String str = (String) this.c.p.d.get("headline");
        if (str == null) {
            str = "";
        }
        View viewB = g12.b(this.b, n80Var, str, "headline_tag");
        nativeAdView.setHeadlineView(viewB);
        linearLayout2.addView(viewB);
        String string2 = resources.getString(R.string.native_body);
        string2.getClass();
        linearLayout2.addView(g12.a(this.b, n80Var, string2, "body_header_tag"));
        String str2 = (String) this.c.p.d.get("body");
        View viewB2 = g12.b(this.b, n80Var, str2 != null ? str2 : "", "body_tag");
        nativeAdView.setBodyView(viewB2);
        linearLayout2.addView(viewB2);
        String string3 = resources.getString(R.string.native_media_view);
        string3.getClass();
        linearLayout2.addView(g12.a(this.b, n80Var, string3, "media_view_header_tag"));
        f72 f72Var = new f72(n80Var);
        f72Var.setTag("media_view_tag");
        f72Var.setImageScaleType(this.d);
        linearLayout2.addView(f72Var);
        nativeAdView.b(new vl1(this.c), f72Var);
    }

    @Override // defpackage.nz4
    public final void onDestroy() {
        this.c.destroy();
    }
}
