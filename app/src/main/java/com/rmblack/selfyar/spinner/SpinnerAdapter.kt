package com.rmblack.selfyar.spinner

import android.content.Context
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.appcompat.widget.AppCompatTextView
import com.rmblack.selfyar.R

class SpinnerAdapter(
    private val spinnerTitle: String,
    context: Context,
    resource: Int,
    data: List<String>
) : ArrayAdapter<String>(context, resource, data) {

    private val layoutInflater: LayoutInflater = LayoutInflater.from(context)

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        val view: View =
            convertView ?: layoutInflater.inflate(R.layout.item_spinner, parent, false)

        getItem(position)?.let {
            setItemView(view, it)
        }

        return view
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View

        if (position == 0) {
            view = layoutInflater.inflate(R.layout.header_spinner, parent, false)
            view.setOnClickListener {
                val root = parent.rootView
                root.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_BACK))
                root.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_BACK))
            }
        } else {
            view = layoutInflater.inflate(R.layout.item_spinner_dropdown, parent, false)
            getItem(position)?.let {
                setDropDownItemView(view, it)
            }
        }

        return view
    }

    private fun setItemView(view: View, itemText: String) {
        val tvTitle = view.findViewById<AppCompatTextView>(R.id.tv_title)
        val tvItemText = view.findViewById<AppCompatTextView>(R.id.tv_item_text)
        tvTitle.text = spinnerTitle
        tvItemText.text = itemText
    }

    private fun setDropDownItemView(view: View, text: String) {
        val tvItemText = view.findViewById<AppCompatTextView>(R.id.tv_item_text)
        tvItemText.text = text
    }

}