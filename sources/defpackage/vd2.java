package defpackage;

import android.widget.Button;
import android.widget.RatingBar;
import android.widget.TextView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.tombayley.volumepanel.app.ui.ads.widget.AdIconView;
import com.tombayley.volumepanel.app.ui.ads.widget.AdNotificationView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vd2 {
    public NativeAdView a;
    public AdIconView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public RatingBar g;
    public TextView h;
    public Button i;
    public AdNotificationView j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd2)) {
            return false;
        }
        vd2 vd2Var = (vd2) obj;
        return um1.d(this.a, vd2Var.a) && um1.d(this.b, vd2Var.b) && um1.d(this.c, vd2Var.c) && um1.d(this.d, vd2Var.d) && um1.d(this.e, vd2Var.e) && um1.d(this.f, vd2Var.f) && um1.d(this.g, vd2Var.g) && um1.d(this.h, vd2Var.h) && um1.d(this.i, vd2Var.i) && um1.d(this.j, vd2Var.j);
    }

    public final int hashCode() {
        NativeAdView nativeAdView = this.a;
        int iHashCode = (nativeAdView == null ? 0 : nativeAdView.hashCode()) * 31;
        AdIconView adIconView = this.b;
        int iHashCode2 = (iHashCode + (adIconView == null ? 0 : adIconView.hashCode())) * 31;
        TextView textView = this.c;
        int iHashCode3 = (iHashCode2 + (textView == null ? 0 : textView.hashCode())) * 31;
        TextView textView2 = this.d;
        int iHashCode4 = (iHashCode3 + (textView2 == null ? 0 : textView2.hashCode())) * 961;
        TextView textView3 = this.e;
        int iHashCode5 = (iHashCode4 + (textView3 == null ? 0 : textView3.hashCode())) * 31;
        TextView textView4 = this.f;
        int iHashCode6 = (iHashCode5 + (textView4 == null ? 0 : textView4.hashCode())) * 31;
        RatingBar ratingBar = this.g;
        int iHashCode7 = (iHashCode6 + (ratingBar == null ? 0 : ratingBar.hashCode())) * 31;
        TextView textView5 = this.h;
        int iHashCode8 = (iHashCode7 + (textView5 == null ? 0 : textView5.hashCode())) * 31;
        Button button = this.i;
        int iHashCode9 = (iHashCode8 + (button == null ? 0 : button.hashCode())) * 31;
        AdNotificationView adNotificationView = this.j;
        return iHashCode9 + (adNotificationView != null ? adNotificationView.hashCode() : 0);
    }

    public final String toString() {
        return "NativeAdViews(nativeAdView=" + this.a + ", adIconView=" + this.b + ", headlineView=" + this.c + ", bodyView=" + this.d + ", mediaContentView=null, storeView=" + this.e + ", advertiserView=" + this.f + ", starRatingView=" + this.g + ", priceView=" + this.h + ", callToActionView=" + this.i + ", adNotificationView=" + this.j + ")";
    }
}
