package com.tombayley.volumepanel.app.ui.ads.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import defpackage.jg0;
import defpackage.k85;
import defpackage.ki4;
import defpackage.pl0;
import defpackage.tc4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AdNotificationView extends CardView {
    public final tc4 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdNotificationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        LayoutInflater.from(context).inflate(R.layout.widget_ad_notification, this);
        AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(this, R.id.ad_notification_text);
        if (appCompatTextView == null) {
            ki4.q("Missing required view with ID: ".concat(getResources().getResourceName(R.id.ad_notification_text)));
            throw null;
        }
        this.g = new tc4(2, appCompatTextView);
        setCardElevation(0.0f);
        setRadius(context.getResources().getDimension(R.dimen.ad_notification_radius));
        setCardBackgroundColor(0);
    }

    public final void setColor(int i) {
        ((AppCompatTextView) this.g.b).setTextColor(k85.q(i, 0.8f));
        setCardBackgroundColor(k85.F(k85.l(i), 0.3f));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdNotificationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdNotificationView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ AdNotificationView(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
