package com.example.shoppingappdemo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.shoppingappdemo.productlist.ProductListFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // We still need to check this to prevent overlapping fragments on rotation!
        if (savedInstanceState == null) {

            // 1. Start the transaction
            val transaction = supportFragmentManager.beginTransaction()

            // 2. Configure the transaction
            transaction.setReorderingAllowed(true)

            transaction.add(R.id.fragment_container, ProductListFragment())

            // 3. Commit the transaction (Crucial step!)
            transaction.commit()

            /* Note: You can also chain these methods together like this:
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .add(R.id.fragment_container, ProductListFragment())
                .commit()
            */
        }

    }
}