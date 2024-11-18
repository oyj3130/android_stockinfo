package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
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
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication.no1; // Import no1 class

public class MainActivity extends AppCompatActivity {

    public int loadedWebViewCount = 0; // 로딩 완료된 웹뷰 개수

    private String sendurl;
    public String getSendurl() {
        return sendurl;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ScreenSlidePagerAdapter adapter = new ScreenSlidePagerAdapter(this);
        ViewPager2 viewPager = (ViewPager2) findViewById(R.id.viewPager); // Add this line
        viewPager.setAdapter(adapter);
        viewPager.setOffscreenPageLimit(5); // 화면 밖에 있는 5개의 프래그먼트도 생성

        new TabLayoutMediator(
                findViewById(R.id.tabLayout),
                findViewById(R.id.viewPager),
                (tab, position) -> {
                    switch (position) {
                        case 0:
                            tab.setText("Naver");
                            break;
                        case 1:
                            tab.setText("Google");
                            break;
                        case 2:
                            tab.setText("Youtube");
                            break;
                        case 3:
                            tab.setText("Daum");
                            break;
                        case 4:
                            tab.setText("MS Bing");
                            break;
                        case 5:
                            tab.setText("ChatGpt");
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
                sendurl = texturl.getText().toString();
                //sendurl = Uri.encode(sendurl, "UTF-8"); //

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

                no4 fragment4 = (no4) getSupportFragmentManager().findFragmentByTag("f3");
                if (fragment4 != null) {
                    fragment4.loadUrl(sendurl);
                }

                no5 fragment5 = (no5) getSupportFragmentManager().findFragmentByTag("f4");
                if (fragment5 != null) {
                    fragment5.loadUrl(sendurl);
                }

                no6 fragment6 = (no6) getSupportFragmentManager().findFragmentByTag("f5");
                if (fragment6 != null) {
                    fragment6.loadUrl(sendurl);
                }

                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        ViewPager2 viewPager = findViewById(R.id.viewPager);
                        viewPager.setUserInputEnabled(false);
                    }
                }, 500); // 1초 후에 스와이프 비활성화

                // 키보드 숨기기
                // 키보드 숨김 기능 호출 전에 currentFocus 검사
                if (getCurrentFocus() != null) {
                    InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                }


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
            Fragment fragment;
            Log.d("MainActivity", "oyjdebug createFragment called with position: " + position);
            switch (position) {
                case 0:
                    fragment = new no1();
                    break;
                case 1:
                    fragment = new no2();
                    break;
                case 2:
                    fragment = new no3();
                    break;
                case 3:
                    fragment = new no4();
                    break;
                case 4:
                    fragment = new no5();
                    break;
                case 5:
                    fragment = new no6();
                    break;
                default:
                    fragment = new no1(); // 기본값으로 no1 프래그먼트 사용
                    break;
            }
            fragment.setArguments(new Bundle()); // Bundle을 생성하여 태그를 저장할 공간을 만듭니다.
            fragment.getArguments().putString("fragmentTag", "f" + position); // 태그를 저장합니다.

            // 프래그먼트 생성 시점에 URL 로드
            if (fragment instanceof no1) {
                ((no1) fragment).loadUrl("초기 URL"); // no1 프래그먼트의 경우
            } else if (fragment instanceof no2) {
                ((no2) fragment).loadUrl("초기 URL"); // no2 프래그먼트의 경우
            } else if (fragment instanceof no3) {
                ((no3) fragment).loadUrl("초기 URL"); // no3 프래그먼트의 경우
            } else if (fragment instanceof no4) {
                ((no4) fragment).loadUrl("초기 URL"); // no4 프래그먼트의 경우
            } else if (fragment instanceof no5) {
                ((no5) fragment).loadUrl("초기 URL"); // no5 프래그먼트의 경우
            } else if (fragment instanceof no6) {
                ((no6) fragment).loadUrl("초기 URL"); // no6 프래그먼트의 경우
            }


            return fragment;
        }

        @Override
        public int getItemCount() {
            return 6;
        }
    }
    public void increaseLoadedWebViewCount() {
        loadedWebViewCount++;
        if (loadedWebViewCount == 5) { // 모든 웹뷰 로딩 완료
            ViewPager2 viewPager = findViewById(R.id.viewPager); // ViewPager2 타입으로 캐스팅
            viewPager.setUserInputEnabled(false);
        }
    }
    @Override
    public void onBackPressed() {
        ViewPager2 viewPager = findViewById(R.id.viewPager);
        int currentItem = viewPager.getCurrentItem();

        Fragment currentFragment = getSupportFragmentManager().findFragmentByTag("f" + currentItem);

        if (currentFragment instanceof no1) {
            WebView webView = ((no1) currentFragment).getWebView();
            if (webView != null && webView.canGoBack()) {
                webView.goBack();
                return;
            }
        } else if (currentFragment instanceof no2) {
            WebView webView = ((no2) currentFragment).getWebView();
            if (webView != null && webView.canGoBack()) {
                webView.goBack();
                return;
            }
        } else if (currentFragment instanceof no3) {
            WebView webView = ((no3) currentFragment).getWebView();
            if (webView != null && webView.canGoBack()){
                webView.goBack();
                return;
            }
        } else if (currentFragment instanceof no4) {
            WebView webView = ((no4) currentFragment).getWebView();
            if (webView != null && webView.canGoBack()){
                webView.goBack();
                return;
            }
        } else if (currentFragment instanceof no5) {
            WebView webView = ((no5) currentFragment).getWebView();
            if (webView != null && webView.canGoBack()){
                webView.goBack();
                return;
            }
        } else if (currentFragment instanceof no6) {
            WebView webView = ((no6) currentFragment).getWebView();
            if (webView != null && webView.canGoBack()){
                webView.goBack();
                return;
            }
        }


        super.onBackPressed();
    }

}