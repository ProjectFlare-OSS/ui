package com.tombayley.volumepanel.service.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.as4;
import defpackage.o4;
import defpackage.oh0;
import defpackage.pl0;
import defpackage.ut3;
import defpackage.wk3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class CustomShortcutView extends AppCompatImageView {
    public oh0 d;

    public /* synthetic */ CustomShortcutView(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void a(int i, ut3 ut3Var, String str) {
        ut3Var.getClass();
        this.d = new oh0(str, i, "", "");
        d(ut3Var);
    }

    public final void d(ut3 ut3Var) {
        ut3Var.getClass();
        oh0 oh0Var = this.d;
        if (oh0Var == null) {
            return;
        }
        int i = oh0Var.b;
        if (i == 4 || i == 20) {
            oh0Var.getClass();
            Context context = getContext();
            context.getClass();
            setImageDrawable(as4.t(oh0Var, context));
            return;
        }
        oh0Var.getClass();
        Context context2 = getContext();
        context2.getClass();
        setImageResource(as4.u(oh0Var, context2, ut3Var));
    }

    public final void setShortcutClickListener(wk3 wk3Var) {
        setOnClickListener(new o4(10, this, wk3Var));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomShortcutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomShortcutView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomShortcutView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
