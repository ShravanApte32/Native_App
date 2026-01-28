package com.example.elements_layouts

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DisplayDetailsAdapter(private val userList: List<User>) : RecyclerView.Adapter<DisplayDetailsAdapter.MyViewHolder>() {

    class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        var tvName = itemView.findViewById<TextView>(R.id.tvName)
        var tvGender = itemView.findViewById<TextView>(R.id.tvGender)
        var tvRating = itemView.findViewById<TextView>(R.id.tvRating)
        var tvCaste = itemView.findViewById<TextView>(R.id.tvCaste)

    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DisplayDetailsAdapter.MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.displaydetails,parent,false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: DisplayDetailsAdapter.MyViewHolder,
        position: Int
    ) {
        val userDetails = userList[position]

        holder.tvName.text = userDetails.Name
        holder.tvGender.text = userDetails.Gender
        holder.tvRating.text = userDetails.Rating.plus(" Stars")
        holder.tvCaste.text = userDetails.Caste
    }

    override fun getItemCount(): Int {
        return userList.size
    }

}
