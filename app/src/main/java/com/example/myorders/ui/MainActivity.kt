package com.example.myorders.ui
import android.view.MotionEvent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.children
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.content.res.AppCompatResources
import com.example.myorders.R
import com.google.android.material.bottomnavigation.BottomNavigationView
class MainActivity : AppCompatActivity() {
    private var selectedTabIndex = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        setContentView(R.layout.activity_main)
        val ordersRecycler = findViewById<RecyclerView>(R.id.ordersRecycler)
        val tabAll = findViewById<TextView>(R.id.tabAll)
        val tabCompleted = findViewById<TextView>(R.id.tabCompleted)
        val tabCancelled = findViewById<TextView>(R.id.tabCancelled)
        val tabBookedAgain = findViewById<TextView>(R.id.tabBookedAgain)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)
        val fab = findViewById<View>(R.id.fabHelpContainer)
        val searchBar = findViewById<View>(R.id.searchBar)
        val btnFilter = findViewById<View>(R.id.btnFilter)
        val btnSort = findViewById<View>(R.id.btnSort)
        val sample = createSampleOrders()
        ordersRecycler.layoutManager = LinearLayoutManager(this)
        ordersRecycler.adapter = OrdersAdapter(sample)
        bottomNav.selectedItemId = R.id.menu_orders
        listOf(fab, searchBar, btnFilter, btnSort).forEach { applyPressFeedback(it) }
        val tabs = listOf(tabAll, tabCompleted, tabCancelled, tabBookedAgain)
        tabs.forEachIndexed { index, tab ->
            tab.setOnClickListener { setSelectedTab(index, tabs) }
            applyPressFeedback(tab)
        }
        setSelectedTab(selectedTabIndex, tabs)
        bottomNav.post {
            (bottomNav.getChildAt(0) as? ViewGroup)?.children?.forEach { applyPressFeedback(it) }
        }
        bottomNav.setOnItemSelectedListener { true }
    }
    private fun setSelectedTab(index: Int, tabs: List<TextView>) {
        selectedTabIndex = index
        tabs.forEachIndexed { tabIndex, tab ->
            tab.background = AppCompatResources.getDrawable(this, if (tabIndex == index) R.drawable.tab_selected else R.drawable.tab_unselected)
            tab.isSelected = tabIndex == index
            tab.setTypeface(null, if (tabIndex == index) android.graphics.Typeface.BOLD else android.graphics.Typeface.NORMAL)
        }
    }
    private fun applyPressFeedback(view: View) {
        view.isClickable = true
        view.isFocusable = true
        view.setOnTouchListener { v, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> v.animate().scaleX(0.98f).scaleY(0.98f).setDuration(90).start()
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> v.animate().scaleX(1f).scaleY(1f).setDuration(120).start()
            }
            false
        }
    }
    private fun createSampleOrders(): List<Order> {
        return listOf(
            Order("Four Wheeler", "05 Feb, 4:46 PM | Order ID: #ORD12345", "741, Gumanwara", "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India", "₹ 229.0", cancelled = true),
            Order("Four Wheeler", "05 Feb, 4:46 PM | Order ID: #ORD12346", "741, Gumanwara", "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India", "₹ 229.0", cancelled = true),
            Order("Four Wheeler", "05 Feb, 4:46 PM | Order ID: #ORD12347", "332, Gumanwara", "GC72+GGV, Kamrari, Madhya Pradesh 475661, India", "₹ 1515.0", cancelled = true),
            Order("Four Wheeler", "05 Feb, 4:46 PM | Order ID: #ORD12348", "332, Gumanwara", "GC72+GGV, Kamrari, Madhya Pradesh 475661, India", "₹ 1634.0", cancelled = false),
        )
    }
}
