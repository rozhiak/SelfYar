package com.rmblack.selfyar.spinner

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.rmblack.selfyar.R

class SpinnerAdapter<String>(private val spinnerTitle: String, context: Context, resource: Int, data: List<String>) :
    ArrayAdapter<String>(context, resource, data) {

    private val layoutInflater: LayoutInflater = LayoutInflater.from(context)

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        val view: View =
            convertView ?: layoutInflater.inflate(R.layout.item_spinner_self, parent, false)

        getItem(position)?.let {
            setItemView(view, it)
        }

        return view
    }

    private fun setItemView(view: View, text: String) {

    }

    private fun setDropDownItemView(view: View, text: String) {

    }

}