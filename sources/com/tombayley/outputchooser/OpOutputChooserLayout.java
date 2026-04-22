package com.tombayley.outputchooser;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.outputchooser.view.AutoSizingList;
import com.tombayley.volumepanel.R;
import defpackage.jj2;
import defpackage.ju;
import defpackage.ki4;
import defpackage.nj2;
import defpackage.oj2;
import defpackage.pj2;
import defpackage.um1;
import defpackage.vv;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class OpOutputChooserLayout extends LinearLayout {
    public final nj2 a;
    public oj2 b;
    public final ju c;
    public AutoSizingList d;
    public pj2[] e;
    public boolean f;
    public View g;
    public AppCompatImageView h;
    public TextView i;
    public AppCompatImageView j;
    public TextView k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpOutputChooserLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = new nj2(this);
        ju juVar = new ju(Looper.getMainLooper());
        this.c = juVar;
        this.f = true;
        juVar.b = this;
    }

    public final oj2 getMCallback() {
        return this.b;
    }

    public final pj2[] getMItems() {
        return this.e;
    }

    public final boolean getMItemsVisible() {
        return this.f;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        TextView textView = this.i;
        if (textView == null) {
            um1.w("mEmptyText");
            throw null;
        }
        textView.setTextSize(0, textView.getResources().getDimensionPixelSize(R.dimen.output_chooser_list_item_empty_text_size));
        AutoSizingList autoSizingList = this.d;
        autoSizingList.getClass();
        int childCount = autoSizingList.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AutoSizingList autoSizingList2 = this.d;
            autoSizingList2.getClass();
            View childAt = autoSizingList2.getChildAt(i);
            childAt.getClass();
            TextView textView2 = (TextView) childAt.findViewById(R.id.empty_text);
            if (textView2 != null) {
                textView2.setTextSize(0, textView2.getResources().getDimensionPixelSize(R.dimen.output_chooser_list_item_empty_text_size));
            }
            TextView textView3 = (TextView) childAt.findViewById(android.R.id.title);
            if (textView3 != null) {
                textView3.setTextSize(0, textView3.getResources().getDimensionPixelSize(R.dimen.output_chooser_list_item_title_text_size));
            }
            TextView textView4 = (TextView) childAt.findViewById(android.R.id.summary);
            if (textView4 != null) {
                textView4.setTextSize(0, textView4.getResources().getDimensionPixelSize(R.dimen.output_chooser_list_item_summary_text_size));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        AutoSizingList autoSizingList = (AutoSizingList) findViewById(android.R.id.list);
        this.d = autoSizingList;
        autoSizingList.getClass();
        autoSizingList.setAdapter(this.a);
        AutoSizingList autoSizingList2 = this.d;
        autoSizingList2.getClass();
        int i = 8;
        autoSizingList2.setVisibility(8);
        View viewFindViewById = findViewById(android.R.id.empty);
        viewFindViewById.getClass();
        this.g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View view = this.g;
        if (view == null) {
            um1.w("mEmpty");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.empty_text);
        viewFindViewById2.getClass();
        this.i = (TextView) viewFindViewById2;
        View view2 = this.g;
        if (view2 == null) {
            um1.w("mEmpty");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.empty_icon);
        viewFindViewById3.getClass();
        this.h = (AppCompatImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(android.R.id.title);
        viewFindViewById4.getClass();
        this.k = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.settings_back);
        viewFindViewById5.getClass();
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById5;
        this.j = appCompatImageView;
        appCompatImageView.setOnClickListener(new vv(i, this));
    }

    public final void setBackIconType(jj2 jj2Var) {
        int i;
        jj2Var.getClass();
        int iOrdinal = jj2Var.ordinal();
        float f = 0.0f;
        int i2 = R.drawable.ic_volume_setting_back;
        if (iOrdinal != 0) {
            i = 17;
            if (iOrdinal == 1) {
                f = 90.0f;
            } else if (iOrdinal == 2) {
                f = 180.0f;
                i = 21;
            } else if (iOrdinal == 3) {
                f = 270.0f;
            } else {
                if (iOrdinal != 4) {
                    ki4.a();
                    return;
                }
                i2 = R.drawable.ic_close;
            }
        } else {
            i = 19;
        }
        AppCompatImageView appCompatImageView = this.j;
        if (appCompatImageView == null) {
            um1.w("mSettingsBackIcon");
            throw null;
        }
        appCompatImageView.setRotation(f);
        AppCompatImageView appCompatImageView2 = this.j;
        if (appCompatImageView2 == null) {
            um1.w("mSettingsBackIcon");
            throw null;
        }
        appCompatImageView2.setImageResource(i2);
        AppCompatImageView appCompatImageView3 = this.j;
        if (appCompatImageView3 == null) {
            um1.w("mSettingsBackIcon");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = appCompatImageView3.getLayoutParams();
        layoutParams.getClass();
        ((LinearLayout.LayoutParams) layoutParams).gravity = i;
    }

    public final void setBackKeyColor(int i) {
        AppCompatImageView appCompatImageView = this.j;
        if (appCompatImageView != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(i));
        } else {
            um1.w("mSettingsBackIcon");
            throw null;
        }
    }

    public final void setCallback(oj2 oj2Var) {
        ju juVar = this.c;
        juVar.getClass();
        juVar.removeMessages(2);
        juVar.getClass();
        juVar.obtainMessage(2, oj2Var).sendToTarget();
    }

    public final void setEmptyIconColor(int i) {
        AppCompatImageView appCompatImageView = this.h;
        if (appCompatImageView != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(i));
        } else {
            um1.w("mEmptyIcon");
            throw null;
        }
    }

    public final void setEmptyState(String str) {
        TextView textView = this.i;
        if (textView != null) {
            textView.setText(str);
        } else {
            um1.w("mEmptyText");
            throw null;
        }
    }

    public final void setEmptyTextColor(int i) {
        TextView textView = this.i;
        if (textView != null) {
            textView.setTextColor(i);
        } else {
            um1.w("mEmptyText");
            throw null;
        }
    }

    public final void setItems(pj2[] pj2VarArr) {
        ju juVar = this.c;
        juVar.getClass();
        juVar.removeMessages(1);
        juVar.getClass();
        juVar.obtainMessage(1, pj2VarArr).sendToTarget();
    }

    public final void setMCallback(oj2 oj2Var) {
        this.b = oj2Var;
    }

    public final void setMItems(pj2[] pj2VarArr) {
        this.e = pj2VarArr;
    }

    public final void setMItemsVisible(boolean z) {
        this.f = z;
    }

    public final void setSelectedIconColor(int i) {
        this.l = i;
    }

    public final void setTitle(int i) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(i);
        } else {
            um1.w("mTitle");
            throw null;
        }
    }

    public final void setTitleColor(int i) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextColor(i);
        } else {
            um1.w("mTitle");
            throw null;
        }
    }
}
