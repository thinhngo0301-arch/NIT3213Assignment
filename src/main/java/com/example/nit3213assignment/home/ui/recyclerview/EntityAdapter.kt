package com.example.nit3213assignment.home.ui.recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nit3213assignment.R
import com.example.nit3213assignment.home.data.Entity

class EntityAdapter(private val onClick: (Entity) -> Unit)
    : ListAdapter<Entity, EntityAdapter.EntityVH>(diff) {

    companion object {
        val diff = object : DiffUtil.ItemCallback<Entity>() {
            override fun areItemsTheSame(a: Entity, b: Entity) =
                a.property1 == b.property1 && a.property2 == b.property2
            override fun areContentsTheSame(a: Entity, b: Entity) = a == b
        }
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int): EntityVH {
        val v = LayoutInflater.from(p.context).inflate(R.layout.item_layout_restful_api_dev, p, false)
        return EntityVH(v)
    }
    override fun onBindViewHolder(h: EntityVH, i: Int) = h.bind(getItem(i), onClick)

    class EntityVH(v: View): RecyclerView.ViewHolder(v) {
        fun bind(e: Entity, onClick: (Entity)->Unit) = with(itemView) {
            findViewById<TextView>(R.id.tvProp1).text = e.property1
            findViewById<TextView>(R.id.tvProp2).text = e.property2
            setOnClickListener { onClick(e) }
        }
    }
}