package com.tombayley.volumepanel.app.ui.home.preferences;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.ov2;
import defpackage.pl0;
import defpackage.um1;
import defpackage.uo0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceStyleSettingsCustomStyle extends Preference {
    public uo0 M;

    public /* synthetic */ PreferenceStyleSettingsCustomStyle(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        View view = ov2Var.a;
        int i = R.id.create_custom_style_btn;
        MaterialButton materialButton = (MaterialButton) jg0.l(view, R.id.create_custom_style_btn);
        if (materialButton != null) {
            i = R.id.style_feed_btn;
            MaterialButton materialButton2 = (MaterialButton) jg0.l(view, R.id.style_feed_btn);
            if (materialButton2 != null) {
                this.M = new uo0(materialButton, materialButton2);
                view.setBackground(null);
                Context context = this.a;
                context.getClass();
                final MainActivity mainActivity = (MainActivity) context;
                uo0 uo0Var = this.M;
                if (uo0Var == null) {
                    um1.w("binding");
                    throw null;
                }
                final int i2 = 0;
                uo0Var.a.setOnClickListener(new View.OnClickListener() { // from class: nv2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i3 = i2;
                        MainActivity mainActivity2 = mainActivity;
                        switch (i3) {
                            case 0:
                                Intent intentPutExtra = new Intent(mainActivity2, (Class<?>) StyleCreatorActivity.class).putExtra("extra_frag_tag", "style_creator");
                                intentPutExtra.getClass();
                                mainActivity2.startActivityForResult(intentPutExtra, 6);
                                break;
                            default:
                                Intent intentPutExtra2 = new Intent(mainActivity2, (Class<?>) StyleCreatorActivity.class).putExtra("extra_frag_tag", "style_feed");
                                intentPutExtra2.getClass();
                                mainActivity2.startActivityForResult(intentPutExtra2, 6);
                                break;
                        }
                    }
                });
                uo0 uo0Var2 = this.M;
                if (uo0Var2 == null) {
                    um1.w("binding");
                    throw null;
                }
                final int i3 = 1;
                uo0Var2.b.setOnClickListener(new View.OnClickListener() { // from class: nv2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i3;
                        MainActivity mainActivity2 = mainActivity;
                        switch (i32) {
                            case 0:
                                Intent intentPutExtra = new Intent(mainActivity2, (Class<?>) StyleCreatorActivity.class).putExtra("extra_frag_tag", "style_creator");
                                intentPutExtra.getClass();
                                mainActivity2.startActivityForResult(intentPutExtra, 6);
                                break;
                            default:
                                Intent intentPutExtra2 = new Intent(mainActivity2, (Class<?>) StyleCreatorActivity.class).putExtra("extra_frag_tag", "style_feed");
                                intentPutExtra2.getClass();
                                mainActivity2.startActivityForResult(intentPutExtra2, 6);
                                break;
                        }
                    }
                });
                return;
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreferenceStyleSettingsCustomStyle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreferenceStyleSettingsCustomStyle(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceStyleSettingsCustomStyle(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.D = R.layout.fragment_style_settings_custom_style;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreferenceStyleSettingsCustomStyle(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }
}
