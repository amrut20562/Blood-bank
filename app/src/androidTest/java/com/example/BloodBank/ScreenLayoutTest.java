package com.example.BloodBank;

import android.content.Context;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Spinner;

import androidx.appcompat.view.ContextThemeWrapper;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class ScreenLayoutTest {
    @Test
    public void screensMeasureOnCompactPhonesInBothThemes() {
        InstrumentationRegistry.getInstrumentation().runOnMainSync(this::measureScreens);
    }

    private void measureScreens() {
        Context app = InstrumentationRegistry.getInstrumentation().getTargetContext();
        for (int mode : new int[]{Configuration.UI_MODE_NIGHT_NO, Configuration.UI_MODE_NIGHT_YES}) {
            Configuration config = new Configuration(app.getResources().getConfiguration());
            config.uiMode = (config.uiMode & ~Configuration.UI_MODE_NIGHT_MASK) | mode;
            Context context = new ContextThemeWrapper(app.createConfigurationContext(config), R.style.Theme_BloodBank);
            float density = context.getResources().getDisplayMetrics().density;
            FrameLayout parent = new FrameLayout(context);
            int[] layouts = {R.layout.activity_login, R.layout.activity_resistration, R.layout.activity_main,
                    R.layout.fragment_bood_info, R.layout.fragment_search_doner, R.layout.fragment_profile,
                    R.layout.activity_edit_profile, R.layout.activity_request_blood, R.layout.activity_registor_donor,
                    R.layout.activity_admin, R.layout.activity_inventory, R.layout.activity_records,
                    R.layout.custom_list_view, R.layout.record};
            for (int layout : layouts) {
                View screen = LayoutInflater.from(context).inflate(layout, parent, false);
                screen.measure(View.MeasureSpec.makeMeasureSpec((int) (320 * density), View.MeasureSpec.EXACTLY),
                        View.MeasureSpec.makeMeasureSpec((int) (568 * density), View.MeasureSpec.AT_MOST));
                assertTrue(context.getResources().getResourceName(layout), screen.getMeasuredHeight() > 0);
                Spinner picker = screen.findViewById(R.id.Spinner_blood_group);
                if (picker != null) assertEquals(8, picker.getCount());
            }
        }
    }
}
