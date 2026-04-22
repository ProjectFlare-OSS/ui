package com.tombayley.volumepanel.app.ui.stylecreator.preferences;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.tombayley.volumepanel.app.ui.premium.MultiColorListPreferenceOverlay;
import defpackage.jg;
import defpackage.l03;
import defpackage.li1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class MultiColorListPreferencePremium extends MultiColorListPreferenceOverlay implements li1 {
    public final jg V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiColorListPreferencePremium(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        context.getClass();
        jg jgVar = new jg(6);
        this.V = jgVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l03.h);
        typedArrayObtainStyledAttributes.getClass();
        String string = typedArrayObtainStyledAttributes.getString(0);
        string.getClass();
        jgVar.c = string;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // defpackage.li1
    public final jg b() {
        return this.V;
    }

    @Override // defpackage.sl2
    public final void d(Activity activity) {
        activity.getClass();
        this.V.x(this);
    }

    @Override // defpackage.sl2
    public final int getOverlayLayout() {
        return this.V.u();
    }
}
