package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class su3 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public su3(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        XmlPullParser xmlPullParser2;
        ColorStateList colorStateList;
        int resourceId;
        ru3 ru3Var = new ru3(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    ki4.g("Expecting menu, got ".concat(name));
                    return;
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                ki4.g("Unexpected end of document");
                return;
            }
            Menu menu2 = ru3Var.a;
            if (eventType != i) {
                if (eventType != 3) {
                    xmlPullParser2 = xmlPullParser;
                    z = z;
                } else {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        xmlPullParser2 = xmlPullParser;
                        z2 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            ru3Var.b = 0;
                            ru3Var.c = 0;
                            ru3Var.d = 0;
                            ru3Var.e = 0;
                            ru3Var.f = true;
                            ru3Var.g = true;
                        } else if (name2.equals("item")) {
                            if (!ru3Var.h) {
                                c82 c82Var = ru3Var.z;
                                if (c82Var == null || !c82Var.b.hasSubMenu()) {
                                    ru3Var.h = true;
                                    ru3Var.b(menu2.add(ru3Var.b, ru3Var.i, ru3Var.j, ru3Var.k));
                                } else {
                                    ru3Var.h = true;
                                    ru3Var.b(menu2.addSubMenu(ru3Var.b, ru3Var.i, ru3Var.j, ru3Var.k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlPullParser2 = xmlPullParser;
                            z = true;
                        }
                        xmlPullParser2 = xmlPullParser;
                        z = z;
                    }
                }
                eventType = xmlPullParser2.next();
                i = 2;
                z = z;
                z2 = z2;
            } else {
                if (!z2) {
                    String name3 = xmlPullParser.getName();
                    boolean zEquals = name3.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w03.p);
                        ru3Var.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        ru3Var.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        ru3Var.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        ru3Var.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        ru3Var.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        ru3Var.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, w03.q);
                            ru3Var.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                            ru3Var.j = (typedArrayObtainStyledAttributes2.getInt(5, ru3Var.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, ru3Var.d) & 65535);
                            ru3Var.k = typedArrayObtainStyledAttributes2.getText(7);
                            ru3Var.l = typedArrayObtainStyledAttributes2.getText(8);
                            ru3Var.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                            String string = typedArrayObtainStyledAttributes2.getString(9);
                            ru3Var.n = string == null ? (char) 0 : string.charAt(0);
                            ru3Var.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                            String string2 = typedArrayObtainStyledAttributes2.getString(10);
                            ru3Var.p = string2 == null ? (char) 0 : string2.charAt(0);
                            ru3Var.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                            if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                                ru3Var.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                ru3Var.r = ru3Var.e;
                            }
                            ru3Var.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                            ru3Var.t = typedArrayObtainStyledAttributes2.getBoolean(4, ru3Var.f);
                            ru3Var.u = typedArrayObtainStyledAttributes2.getBoolean(1, ru3Var.g);
                            ru3Var.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                            ru3Var.y = typedArrayObtainStyledAttributes2.getString(12);
                            ru3Var.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                            ru3Var.x = typedArrayObtainStyledAttributes2.getString(15);
                            String string3 = typedArrayObtainStyledAttributes2.getString(14);
                            boolean z3 = string3 != null;
                            if (z3 && ru3Var.w == 0 && ru3Var.x == null) {
                                ru3Var.z = (c82) ru3Var.a(string3, f, this.b);
                            } else {
                                if (z3) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                ru3Var.z = null;
                            }
                            ru3Var.A = typedArrayObtainStyledAttributes2.getText(17);
                            ru3Var.B = typedArrayObtainStyledAttributes2.getText(22);
                            if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                                ru3Var.D = gr0.c(typedArrayObtainStyledAttributes2.getInt(19, -1), ru3Var.D);
                            } else {
                                ru3Var.D = null;
                            }
                            if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                                if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = yi1.o(context, resourceId)) == null) {
                                    colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                                }
                                ru3Var.C = colorStateList;
                            } else {
                                ru3Var.C = null;
                            }
                            typedArrayObtainStyledAttributes2.recycle();
                            ru3Var.h = false;
                            xmlPullParser2 = xmlPullParser;
                        } else if (name3.equals("menu")) {
                            ru3Var.h = true;
                            SubMenu subMenuAddSubMenu = menu2.addSubMenu(ru3Var.b, ru3Var.i, ru3Var.j, ru3Var.k);
                            ru3Var.b(subMenuAddSubMenu.getItem());
                            xmlPullParser2 = xmlPullParser;
                            b(xmlPullParser2, attributeSet, subMenuAddSubMenu);
                        } else {
                            xmlPullParser2 = xmlPullParser;
                            str = name3;
                            z2 = true;
                        }
                        eventType = xmlPullParser2.next();
                        i = 2;
                        z = z;
                        z2 = z2;
                    }
                }
                xmlPullParser2 = xmlPullParser;
                z = z;
            }
            eventType = xmlPullParser2.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof y72)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof y72) {
                    y72 y72Var = (y72) menu;
                    if (!y72Var.p) {
                        y72Var.w();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((y72) menu).v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((y72) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
