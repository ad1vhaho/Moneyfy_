 package com.example.moneyfy.adapter

import android.net.Uri
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.moneyfy.R
import com.example.moneyfy.data.*
import java.text.NumberFormat
import java.util.Locale

class CategoryAdapter(private val items:List<Category>):RecyclerView.Adapter<CategoryAdapter.VH>(){ class VH(v:View):RecyclerView.ViewHolder(v){val t:TextView=v.findViewById(R.id.tvCategory)}; override fun onCreateViewHolder(p:ViewGroup,v:Int)=VH(LayoutInflater.from(p.context).inflate(R.layout.item_category,p,false)); override fun getItemCount()=items.size; override fun onBindViewHolder(h:VH,i:Int){h.t.text="${items[i].icon}  ${items[i].name}"} }
class ExpenseAdapter(private val items:List<Expense>):RecyclerView.Adapter<ExpenseAdapter.VH>(){
 class VH(v:View):RecyclerView.ViewHolder(v){
  val a:TextView=v.findViewById(R.id.tvAmount)
  val d:TextView=v.findViewById(R.id.tvDescription)
  val date:TextView=v.findViewById(R.id.tvDate)
  val c:TextView=v.findViewById(R.id.tvCategory)
  val img:ImageView=v.findViewById(R.id.imgExpense)
 }
 override fun onCreateViewHolder(p:ViewGroup,v:Int)=VH(LayoutInflater.from(p.context).inflate(R.layout.item_expense,p,false))
 override fun getItemCount()=items.size
 override fun onBindViewHolder(h:VH,i:Int){
  val e=items[i]
  val f=NumberFormat.getCurrencyInstance(Locale("en","ZA"))
  h.a.text=f.format(e.amount)
  h.d.text=e.description
  h.date.text="${e.date}  ${e.startTime}-${e.endTime}"
  h.c.text=e.categoryName

  // Safe image loading: prevents the Expenses screen from crashing if an old/invalid image URI is saved.
  if(!e.imageUri.isNullOrEmpty()){
   try{
    h.img.visibility=View.VISIBLE
    h.img.setImageURI(Uri.parse(e.imageUri))
   }catch(ex:Exception){
    h.img.setImageDrawable(null)
    h.img.visibility=View.GONE
   }
  }else{
   h.img.setImageDrawable(null)
   h.img.visibility=View.GONE
  }
 }
}
data class ReportItem(val name:String,val total:Double)
class ReportAdapter(private val items:List<ReportItem>):RecyclerView.Adapter<ReportAdapter.VH>(){ class VH(v:View):RecyclerView.ViewHolder(v){val c:TextView=v.findViewById(R.id.tvCategory);val t:TextView=v.findViewById(R.id.tvTotal)}; override fun onCreateViewHolder(p:ViewGroup,v:Int)=VH(LayoutInflater.from(p.context).inflate(R.layout.item_report,p,false)); override fun getItemCount()=items.size; override fun onBindViewHolder(h:VH,i:Int){val f=NumberFormat.getCurrencyInstance(Locale("en","ZA")); h.c.text=items[i].name; h.t.text="Total spent: ${f.format(items[i].total)}"} }
