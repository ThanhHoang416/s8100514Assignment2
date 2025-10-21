package com.example.s8100514Assignment2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button

import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter

import androidx.recyclerview.widget.RecyclerView



class EntityAdapter(
    private val onDetailClick: (Entity) -> Unit
) : ListAdapter<Entity, EntityAdapter.EntityViewHolder>(DiffCallback())
{
    inner class EntityViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){

        private val field: TextView = itemView.findViewById(R.id.field)
        private val concept: TextView = itemView.findViewById(R.id.concept)
        private val scientist: TextView = itemView.findViewById(R.id.scientist)
        private val yearProposed: TextView = itemView.findViewById(R.id.yearProposed)
        private val branch: TextView = itemView.findViewById(R.id.branch)
        private val descriptionButton: Button = itemView.findViewById(R.id.description_button)

        fun bind(entity: Entity){
            field.text = "Field: ${entity.field}"
            concept.text = "Concept: ${entity.concept}"
            scientist.text = "Scientist: ${entity.scientist}"
            yearProposed.text = "Year Proposed: ${entity.yearProposed}"
            branch.text = "Branch: ${entity.branch}"

            descriptionButton.setOnClickListener{
                onDetailClick(entity)
            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntityViewHolder{
        val view = LayoutInflater.from(parent.context).inflate(R.layout.entity_item, parent, false)
        return EntityViewHolder(view)
    }

    override fun onBindViewHolder(holder: EntityViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Entity>() {
        override fun areItemsTheSame(oldItem: Entity, newItem: Entity): Boolean {
            // If your Entity has a unique property (like concept or field), use that:
            return oldItem.concept == newItem.concept
        }

        override fun areContentsTheSame(oldItem: Entity, newItem: Entity): Boolean {
            return oldItem == newItem
        }
    }





}



