package com.example.whattodrink.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.whattodrink.databinding.ItemDrinkBinding
import com.example.whattodrink.model.DrinkModel

class DrinkAdapter(
    private var drinkList: List<DrinkModel>,
    private val onDeleteClick: (DrinkModel) -> Unit
) : RecyclerView.Adapter<DrinkAdapter.DrinkVH>() {


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DrinkVH {
        val binding = ItemDrinkBinding.inflate(
            LayoutInflater.
            from(parent.context),
            parent,
            false)

        return DrinkVH(binding)
    }

    override fun onBindViewHolder(
        holder: DrinkVH,
        position: Int
    ) {
        //Add textview to the drink
        holder.binding.drinkNameText.text = drinkList[position].drinkName

        //Delete drink by click icon
        holder.binding.drinkDeleteImageView.setOnClickListener {
            onDeleteClick(drinkList[position])
        }
    }

    override fun getItemCount(): Int {
        return drinkList.size
    }

    inner class DrinkVH(val binding: ItemDrinkBinding) : RecyclerView.ViewHolder(binding.root) {

    }

    //Update list with a new list
    fun updateList(newDrinkList: List<DrinkModel>) {
        drinkList = newDrinkList
        notifyDataSetChanged()
    }
}