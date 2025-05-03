package com.example.myapplication;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link no6#newInstance} factory method to
 * create an instance of this fragment.
 */
public class no6 extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public no6() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment no6.
     */
    // TODO: Rename and change types and number of parameters
    public static no6 newInstance(String param1, String param2) {
        no6 fragment = new no6();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    private WebView webView;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_no4, container, false);
        webView = view.findViewById(R.id.webView);
        // WebViewClient 설정
        //webView.setWebViewClient(new WebViewClient());

        // mixed content 허용
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            webView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        }
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                // 웹페이지 로딩 완료 시 토스트 메시지 표시
                Toast.makeText(getActivity(), "web6 로딩 완료", Toast.LENGTH_SHORT).show();

                // MainActivity의 loadedWebViewCount 증가
                MainActivity activity = (MainActivity) getActivity();
                if (activity.loadedWebViewCount == 6) { // 모든 웹뷰 로딩 완료
                    ViewPager2 viewPager = activity.findViewById(R.id.viewPager); // ViewPager2 타입으로 캐스팅
                    viewPager.setUserInputEnabled(false);
                }

                if (url.equals("https://chatgpt.com/")){
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            MainActivity activity = (MainActivity) getActivity();
                            if (activity != null) {
                                String searchQuery = activity.getSendurl(); // MainActivity의 sendurl 변수 사용
                                String javascriptCode = "javascript:(function() { " +
                                        "document.querySelector('#prompt-textarea').textContent = '" + searchQuery + "'; " +
                                        "document.querySelector('[data-testid=\"send-button\"]').click(); " +
                                        "})()";
                                view.evaluateJavascript(javascriptCode, null);
                            }
                            /*
                            view.evaluateJavascript("javascript:(function() { " +
                                    "document.querySelector('#prompt-textarea').textContent = '서울 맛집'; " +
                                    "document.querySelector('[data-testid=\"send-button\"]').click(); " +
                                    "})()", null);
                             */
                        }
                    }, 5000); // 5초 (5000 밀리초) 지연
                }
            }
        });

        // JavaScript 활성화
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);

        // 웹뷰 스크롤 리스너 설정
        webView.setOnScrollChangeListener(new View.OnScrollChangeListener() {
            @Override
            public void onScrollChange(View v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                if (getActivity() instanceof MainActivity) {
                    MainActivity mainActivity = (MainActivity) getActivity();
                    if (mainActivity != null) {
                        if (scrollY != oldScrollY) {
                            mainActivity.setViewPagerSwipeEnabled(false); // 스크롤 중일 때 스와이프 비활성화
                        } else {
                            mainActivity.setViewPagerSwipeEnabled(true); // 스크롤이 끝났을 때 스와이프 활성화
                        }
                    }
                }
            }
        });

        //bing copilot 사용을 위한 추가 설정 테스트
        webSettings.setDomStorageEnabled(true); // DOM Storage 활성화
        webSettings.setDatabaseEnabled(true); // Web Database 활성화
        webSettings.setAllowFileAccess(true); // 파일 접근 허용
        webSettings.setAllowContentAccess(true); //콘텐츠 접근 허용
        webSettings.setSupportMultipleWindows(true); // 멀티 윈도우 지원
        webSettings.setSupportZoom(true); // 확대/축소 지원
        webSettings.setBuiltInZoomControls(true); // 내장 확대/축소 컨트롤 활성화
        webSettings.setDisplayZoomControls(false); // 확대/축소 컨트롤 표시 여부
        webSettings.setLoadWithOverviewMode(true); // 개요 모드로 로드
        webSettings.setUseWideViewPort(true); // Wide Viewport 사용
        webSettings.setAllowFileAccessFromFileURLs(true); // 파일 URL에서 파일 접근 허용
        webSettings.setAllowUniversalAccessFromFileURLs(true); // 파일 URL에서 모든 접근 허용
        webSettings.setMediaPlaybackRequiresUserGesture(false); // 미디어 재생 시 사용자 제스처 필요 여부

        //android webview disallowed_useragent 이슈
        webView.getSettings().setUserAgentString("Mozilla/5.0 AppleWebKit/535.19 Chrome/56.0.0 Mobile Safari/535.19");

        String htmlData = "<html><head><style>body { background-color: gray; }</style></head><body></body></html>";
        webView.loadData(htmlData, "text/html", "UTF-8");
        return view;
    }

    public void loadUrl(String url) {
        if (webView != null) {
            if (webView != null) {
                //String no4_default_url = "https://www.google.co.kr/search?q=";
                //String default_url = "https://www.bing.com/search?q=";
                String default_url = "https://chatgpt.com";
                webView.loadUrl(default_url);

                //String newUrl = default_url + url.replace(" ", "+"); // 띄어쓰기를 +로 변경
                //webView.loadUrl(newUrl);
            }
        }
    }

    public WebView getWebView() {
        return webView;
    }
}