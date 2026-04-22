package com.tombayley.volumepanel.app.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.R;
import defpackage.pl0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PermissionStatusTextToggle extends FrameLayout {
    public final View a;
    public final View b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionStatusTextToggle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        LayoutInflater.from(context).inflate(R.layout.permission_status_text_toggle, this);
        View viewFindViewById = findViewById(R.id.permission_granted_view);
        viewFindViewById.getClass();
        this.a = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.permission_not_granted_view);
        viewFindViewById2.getClass();
        this.b = viewFindViewById2;
        viewFindViewById.setVisibility(8);
        viewFindViewById2.setVisibility(8);
    }

    public final void setGranted(boolean z) {
        View view = this.b;
        View view2 = this.a;
        if (z) {
            view2.setVisibility(0);
            view.setVisibility(8);
        } else {
            view2.setVisibility(8);
            view.setVisibility(0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PermissionStatusTextToggle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PermissionStatusTextToggle(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PermissionStatusTextToggle(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
