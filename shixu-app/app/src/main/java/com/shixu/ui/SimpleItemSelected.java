package com.shixu.ui;

import android.view.View;
import android.widget.AdapterView;

/** 只关心选中项的下拉监听。 */
public abstract class SimpleItemSelected implements AdapterView.OnItemSelectedListener {

    public abstract void onItemSelected(int position);

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        onItemSelected(position);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }
}
