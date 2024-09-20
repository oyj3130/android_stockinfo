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
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {

    private WebView webView = null;
    private Button btn;
    boolean isWebViewExpanded = false; // WebView가 확장되었는지 여부를 저장하는 변수
    ConstraintLayout.LayoutParams initialParams;
    EditText texturl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        webView = (WebView) findViewById(R.id.webview1);

        initialParams = (ConstraintLayout.LayoutParams) webView.getLayoutParams();

        Log.d("WebViewDebug", "Initial Width: " + initialParams.width);
        Log.d("WebViewDebug", "Initial Height: " + initialParams.height);
        Log.d("WebViewDebug", "Initial Top Margin: " + initialParams.topMargin);

        webView.setWebViewClient(new WebViewClient());  // 새 창 띄우기 않기
        webView.setWebChromeClient(new WebChromeClient());

        webView.getSettings().setLoadWithOverviewMode(true);  // WebView 화면크기에 맞추도록 설정 - setUseWideViewPort 와 같이 써야함
        webView.getSettings().setUseWideViewPort(true);  // wide viewport 설정 - setLoadWithOverviewMode 와 같이 써야함

        webView.getSettings().setSupportZoom(false);  // 줌 설정 여부
        webView.getSettings().setBuiltInZoomControls(false);  // 줌 확대/축소 버튼 여부

        webView.getSettings().setJavaScriptEnabled(true); // 자바스크립트 사용여부
//        webview.addJavascriptInterface(new AndroidBridge(), "android");
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true); // javascript가 window.open()을 사용할 수 있도록 설정
        webView.getSettings().setSupportMultipleWindows(true); // 멀티 윈도우 사용 여부

        webView.getSettings().setDomStorageEnabled(true);  // 로컬 스토리지 (localStorage) 사용여부


        //웹페이지 호출
        //webView.loadUrl("https://www.bing.com");
        //webView.loadUrl("https://www.google.com");
        //webView.loadUrl("https://m.naver.com/");
        //webView.loadUrl("https://www.daum.net/");
        /*
        Intent intent = getIntent();
        Bundle bundle = intent.getExtras(); //bundle을 통해 Extra들을 모두 가져온다.
        String inputurl = bundle.getString("inputurl");
        webView.loadUrl(inputurl);
        */
        webView.loadUrl("https://www.bing.com/search?q=");

        webView = (WebView) findViewById(R.id.webview2);

        webView.setWebViewClient(new WebViewClient());  // 새 창 띄우기 않기
        webView.setWebChromeClient(new WebChromeClient());

        webView.getSettings().setLoadWithOverviewMode(true);  // WebView 화면크기에 맞추도록 설정 - setUseWideViewPort 와 같이 써야함
        webView.getSettings().setUseWideViewPort(true);  // wide viewport 설정 - setLoadWithOverviewMode 와 같이 써야함

        webView.getSettings().setSupportZoom(false);  // 줌 설정 여부
        webView.getSettings().setBuiltInZoomControls(false);  // 줌 확대/축소 버튼 여부

        webView.getSettings().setJavaScriptEnabled(true); // 자바스크립트 사용여부
//        webview.addJavascriptInterface(new AndroidBridge(), "android");
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true); // javascript가 window.open()을 사용할 수 있도록 설정
        webView.getSettings().setSupportMultipleWindows(true); // 멀티 윈도우 사용 여부

        webView.getSettings().setDomStorageEnabled(true);  // 로컬 스토리지 (localStorage) 사용여부

        webView.loadUrl("https://www.google.co.kr/search?q=");

        webView = (WebView) findViewById(R.id.webview3);

        webView.setWebViewClient(new WebViewClient());  // 새 창 띄우기 않기
        webView.setWebChromeClient(new WebChromeClient());

        webView.getSettings().setLoadWithOverviewMode(true);  // WebView 화면크기에 맞추도록 설정 - setUseWideViewPort 와 같이 써야함
        webView.getSettings().setUseWideViewPort(true);  // wide viewport 설정 - setLoadWithOverviewMode 와 같이 써야함

        webView.getSettings().setSupportZoom(false);  // 줌 설정 여부
        webView.getSettings().setBuiltInZoomControls(false);  // 줌 확대/축소 버튼 여부

        webView.getSettings().setJavaScriptEnabled(true); // 자바스크립트 사용여부
//        webview.addJavascriptInterface(new AndroidBridge(), "android");
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true); // javascript가 window.open()을 사용할 수 있도록 설정
        webView.getSettings().setSupportMultipleWindows(true); // 멀티 윈도우 사용 여부

        webView.getSettings().setDomStorageEnabled(true);  // 로컬 스토리지 (localStorage) 사용여부

        webView.loadUrl("https://m.search.naver.com/search.naver?sm=mtp_hty.top&where=m&query=");

        webView = (WebView) findViewById(R.id.webview4);

        webView.setWebViewClient(new WebViewClient());  // 새 창 띄우기 않기
        webView.setWebChromeClient(new WebChromeClient());

        webView.getSettings().setLoadWithOverviewMode(true);  // WebView 화면크기에 맞추도록 설정 - setUseWideViewPort 와 같이 써야함
        webView.getSettings().setUseWideViewPort(true);  // wide viewport 설정 - setLoadWithOverviewMode 와 같이 써야함

        webView.getSettings().setSupportZoom(false);  // 줌 설정 여부
        webView.getSettings().setBuiltInZoomControls(false);  // 줌 확대/축소 버튼 여부

        webView.getSettings().setJavaScriptEnabled(true); // 자바스크립트 사용여부
//        webview.addJavascriptInterface(new AndroidBridge(), "android");
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true); // javascript가 window.open()을 사용할 수 있도록 설정
        webView.getSettings().setSupportMultipleWindows(true); // 멀티 윈도우 사용 여부

        webView.getSettings().setDomStorageEnabled(true);  // 로컬 스토리지 (localStorage) 사용여부

        webView.loadUrl("https://m.search.daum.net/search?w=tot&nil_mtopsearch=btn&DA=YZR&q=");


        btn = (Button)findViewById(R.id.search_btn);


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                texturl = findViewById(R.id.search_text);
                String sendurl = texturl.getText().toString();
                Log.d("yoon", "btn1 setOnClickListener Test Code");
                Log.d("yoon", sendurl);
                webView = (WebView) findViewById(R.id.webview1);
                webView.setInitialScale(1);
                webView.getSettings().setUseWideViewPort(true);
                webView.getSettings().setLoadWithOverviewMode(true);
                webView.getSettings().setSupportZoom(true);
                webView.getSettings().setBuiltInZoomControls(true);
                webView.loadUrl("https://www.bing.com/search?q="+sendurl);
                webView = (WebView) findViewById(R.id.webview2);
                webView.setInitialScale(1);
                webView.loadUrl("https://www.google.co.kr/search?q="+sendurl);
                webView = (WebView) findViewById(R.id.webview3);
                webView.setInitialScale(1);
                webView.loadUrl("https://m.search.naver.com/search.naver?sm=mtp_hty.top&where=m&query="+sendurl);
                webView = (WebView) findViewById(R.id.webview4);
                webView.setInitialScale(1);
                webView.loadUrl("https://m.search.daum.net/search?w=tot&nil_mtopsearch=btn&DA=YZR&q="+sendurl);
            }
        });


        webView = (WebView) findViewById(R.id.webview1);
        btn = (Button)findViewById(R.id.web1_btn);



        /*
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView = (WebView) findViewById(R.id.webview1);
                ConstraintLayout.LayoutParams params = (ConstraintLayout.LayoutParams) webView.getLayoutParams();
                params.width= ConstraintLayout.LayoutParams.MATCH_PARENT;
                params.height = ConstraintLayout.LayoutParams.MATCH_PARENT;


                int marginInPixels = (int) (getResources().getDisplayMetrics().density * 200);
                params.topMargin = marginInPixels;

                webView.setLayoutParams(params);
            }
        });
        */
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView = (WebView) findViewById(R.id.webview1);
                ConstraintLayout.LayoutParams params = (ConstraintLayout.LayoutParams) webView.getLayoutParams();

                if (!isWebViewExpanded) { // WebView 확장
                    params.width = ConstraintLayout.LayoutParams.MATCH_PARENT;
                    params.height = ConstraintLayout.LayoutParams.MATCH_PARENT;
                    int marginInPixels = (int) (getResources().getDisplayMetrics().density * 200);
                    params.topMargin = marginInPixels;
                    isWebViewExpanded = true;
                    webView.setLayoutParams(params);
                } else { // WebView 축소 (원래 크기로 복원)

                    isWebViewExpanded = false;

                    Log.d("WebViewDebug", "Initial Width: " + initialParams.width);
                    Log.d("WebViewDebug", "Initial Height: " + initialParams.height);
                    Log.d("WebViewDebug", "Initial Top Margin: " + initialParams.topMargin);

                    webView.setLayoutParams(initialParams);
                }


            }
        });

        btn = (Button)findViewById(R.id.web1_internet);


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView = (WebView) findViewById(R.id.webview1);
                String currentUrl = webView.getUrl(); // WebView의 현재 URL 가져오기

                if (currentUrl != null) {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(currentUrl));
                    startActivity(intent); // 외부 브라우저 실행
                }
            }
        });
    }



}