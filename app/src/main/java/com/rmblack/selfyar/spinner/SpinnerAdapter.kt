package com.rmblack.selfyar.spinner

import android.content.Context
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.appcompat.widget.AppCompatTextView
import com.google.android.material.imageview.ShapeableImageView
import com.rmblack.selfyar.R

class SpinnerAdapter(
    context: Context,
    resource: Int,
    data: List<String>,
    private val spinnerTitle: String,
    private val spinnerIcon: Int
) : ArrayAdapter<String>(context, resource, data) {

    private val layoutInflater: LayoutInflater = LayoutInflater.from(context)

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        val view: View =
            convertView ?: layoutInflater.inflate(R.layout.item_spinner, parent, false)

        val item = getItem(position)
        if (item == null) {
            setHeaderView(view)
        } else {
            setItemView(view, item)
        }

        return view
    }

    private fun setHeaderView(view: View) {
        val tvTitle = view.findViewById<AppCompatTextView>(R.id.tv_title)
        tvTitle.text = spinnerTitle
        val ivIcon = view.findViewById<ShapeableImageView>(R.id.iv_icon)
        ivIcon.setImageResource(spinnerIcon)
    }

    private fun setItemView(view: View, itemText: String) {
        val tvTitle = view.findViewById<AppCompatTextView>(R.id.tv_title)
        tvTitle.text = spinnerTitle
        val tvItemText = view.findViewById<AppCompatTextView>(R.id.tv_item_text)
        tvItemText.text = itemText
        val ivIcon = view.findViewById<ShapeableImageView>(R.id.iv_icon)
        ivIcon.setImageResource(spinnerIcon)
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View

        if (position == 0) {
            view = layoutInflater.inflate(R.layout.item_spinner_dropdown_header, parent, false)
            setDropDownHeaderView(view, parent)
        } else {
            view = layoutInflater.inflate(R.layout.item_spinner_dropdown, parent, false)
            getItem(position)?.let {
                setDropDownItemView(view, it)
            }
        }

        return view
    }

    private fun setDropDownHeaderView(view: View, parent: ViewGroup) {
        val tvTitle = view.findViewById<AppCompatTextView>(R.id.tv_text)
        val title = "$spinnerTitle: "
        tvTitle.text = title
        view.setOnClickListener {
            val root = parent.rootView
            root.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_BACK))
            root.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_BACK))
        }
    }

    private fun setDropDownItemView(view: View, text: String) {
        val tvItemText = view.findViewById<AppCompatTextView>(R.id.tv_item_text)
        tvItemText.text = text
    }

    override fun getItem(position: Int): String? {
        if (position == 0) return null
        return super.getItem(position - 1)
    }

    override fun getCount() = super.getCount() + 1

    override fun isEnabled(position: Int) = position != 0

}