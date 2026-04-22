package com.tombayley.dropdowntipslist;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tombayley.volumepanel.R;
import defpackage.bq;
import defpackage.h03;
import defpackage.la;
import defpackage.nr0;
import defpackage.um1;
import defpackage.vv;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class DropDownList extends LinearLayout {
    public static final /* synthetic */ int n = 0;
    public SharedPreferences a;
    public final LinearLayout b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public boolean f;
    public int g;
    public final LinkedHashMap h;
    public final int i;
    public final int j;
    public final int k;
    public final boolean l;
    public boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropDownList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.h = new LinkedHashMap();
        View.inflate(context, R.layout.drop_down_list, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.list_container);
        this.b = linearLayout;
        ImageView imageView = (ImageView) findViewById(R.id.arrow);
        this.c = imageView;
        TextView textView = (TextView) findViewById(R.id.header_title_prefix);
        TextView textView2 = (TextView) findViewById(R.id.header_title);
        this.d = textView2;
        TextView textView3 = (TextView) findViewById(R.id.num_tips);
        this.e = textView3;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.header);
        textView2.setSelected(true);
        viewGroup.setOnClickListener(new vv(3, this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h03.a);
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(2, -16777216);
        this.i = color;
        int iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.6f, Color.red(color) / 255.0f, Color.green(color) / 255.0f, Color.blue(color) / 255.0f) : Color.argb(153, Color.red(color), Color.green(color), Color.blue(color));
        this.j = iArgb;
        int color2 = typedArrayObtainStyledAttributes.getColor(0, -16776961);
        this.k = color2;
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.l = z;
        setKeepSpaceIfEmpty(typedArrayObtainStyledAttributes.getBoolean(1, false));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(this.m ? 4 : 8);
        textView.setTextColor(color);
        textView2.setTextColor(color);
        textView3.setTextColor(color2);
        imageView.setImageTintList(ColorStateList.valueOf(iArgb));
        if (z) {
            viewGroup.setVisibility(8);
            linearLayout.setVisibility(0);
        }
    }

    public final void a(LinkedList linkedList) {
        int i;
        String str;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            nr0 nr0Var = (nr0) it.next();
            nr0Var.getClass();
            String str2 = nr0Var.a;
            long j = nr0Var.e;
            if (j == -1 || (i = nr0Var.f) == -1 || (str = nr0Var.g) == null) {
                throw new Exception("setAppearAfter() must be called when creating the Item");
            }
            boolean z = this.l;
            if (!z) {
                if (i != -1) {
                    long j2 = i;
                    long j3 = getPreferences().getLong(str, 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (j3 == 0) {
                        getPreferences().edit().putLong(str, jCurrentTimeMillis).apply();
                    }
                    if (jCurrentTimeMillis - j > j2 * 3600000) {
                    }
                }
                if (getPreferences().getBoolean(nr0Var.h, false)) {
                }
            }
            int i2 = this.g + 1;
            this.g = i2;
            Integer numValueOf = Integer.valueOf(i2);
            LinearLayout linearLayout = this.b;
            this.h.put(numValueOf, Integer.valueOf(linearLayout.getChildCount()));
            if (linearLayout.getChildCount() == 0) {
                this.d.setText(str2);
            }
            this.e.setText(String.valueOf(i2));
            setVisibility(0);
            la laVar = new la(this, i2, 5, nr0Var);
            View viewInflate = View.inflate(getContext(), R.layout.drop_down_list_item, null);
            viewInflate.getClass();
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            TextView textView = (TextView) viewGroup.findViewById(R.id.title);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.description);
            TextView textView3 = (TextView) viewGroup.findViewById(R.id.action);
            ImageView imageView = (ImageView) viewGroup.findViewById(R.id.dismiss_item);
            textView.setText(str2);
            textView2.setText(nr0Var.b);
            String str3 = nr0Var.c;
            textView3.setText(str3);
            textView.setTextColor(this.i);
            int i3 = this.j;
            textView2.setTextColor(i3);
            imageView.setImageTintList(ColorStateList.valueOf(i3));
            textView3.setTextColor(this.k);
            if (z) {
                imageView.setVisibility(8);
            } else {
                imageView.setOnClickListener(new vv(4, laVar));
            }
            if (str3 == null) {
                textView3.setVisibility(8);
            }
            if (nr0Var.d != null) {
                textView3.setOnClickListener(new bq(this, laVar, nr0Var, 3));
            }
            linearLayout.addView(viewGroup);
        }
    }

    public final boolean getKeepSpaceIfEmpty() {
        return this.m;
    }

    public final SharedPreferences getPreferences() {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        um1.w("preferences");
        throw null;
    }

    public final void setKeepSpaceIfEmpty(boolean z) {
        this.m = z;
        setVisibility(z ? 4 : 8);
    }

    public final void setPreferences(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.a = sharedPreferences;
    }
}
