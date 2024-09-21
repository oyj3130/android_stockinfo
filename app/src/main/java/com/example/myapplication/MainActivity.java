package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import android.os.Handler;

import com.example.myapplication.no1; // Import no1 class

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ScreenSlidePagerAdapter adapter = new ScreenSlidePagerAdapter(this);
        ViewPager2 viewPager = (ViewPager2) findViewById(R.id.viewPager); // Add this line
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(
                findViewById(R.id.tabLayout),
                findViewById(R.id.viewPager),
                (tab, position) -> {
                    switch (position) {
                        case 0:
                            tab.setText("Monday");
                            break;
                        case 1:
                            tab.setText("Tuesday");
                            break;
                        case 2:
                            tab.setText("Wednesday");
                            break;
                    }
                }
        ).attach();


        Button searchBtn = findViewById(R.id.search_btn);
        searchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText texturl;
                texturl = findViewById(R.id.search_text);
                String sendurl = texturl.getText().toString();

                no1 fragment1 = (no1) getSupportFragmentManager().findFragmentByTag("f0");
                if (fragment1 != null) {
                    fragment1.loadUrl(sendurl);
                }

                no2 fragment2 = (no2) getSupportFragmentManager().findFragmentByTag("f1");
                if (fragment2 != null) {
                    fragment2.loadUrl(sendurl);
                }

                no3 fragment3 = (no3) getSupportFragmentManager().findFragmentByTag("f2");
                if (fragment3 != null) {
                    fragment3.loadUrl(sendurl);
                }

                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        ViewPager2 viewPager = findViewById(R.id.viewPager);
                        viewPager.setUserInputEnabled(false);
                    }
                }, 3000); // 1초 후에 스와이프 비활성화

            }
        });
    }

    private static class ScreenSlidePagerAdapter extends FragmentStateAdapter {
        public ScreenSlidePagerAdapter(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            switch (position) {
                case 0:
                    return new no1();
                case 1:
                    return new no2(); // TODO: Replace with other fragments for Tuesday and Wednesday
                default:
                    return new no3();
            }
        }

        @Override
        public int getItemCount() {
            return 3;
        }
    }


}