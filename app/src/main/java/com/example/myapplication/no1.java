package com.example.myapplication;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link no1#newInstance} factory method to
 * create an instance of this fragment.
 */
public class no1 extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    private WebView webView;
    public no1() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment no1.
     */
    // TODO: Rename and change types and number of parameters
    public static no1 newInstance(String param1, String param2) {
        no1 fragment = new no1();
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

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_no1, container, false);
        webView = view.findViewById(R.id.webView);

        // mixed content 허용
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            webView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        }
        // WebViewClient 설정
        //webView.setWebViewClient(new WebViewClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                // 웹페이지 로딩 완료 시 토스트 메시지 표시
                Toast.makeText(getActivity(), "web1 로딩 완료", Toast.LENGTH_SHORT).show();

                // MainActivity의 loadedWebViewCount 증가
                MainActivity activity = (MainActivity) getActivity();
                if (activity.loadedWebViewCount == 6) { // 모든 웹뷰 로딩 완료
                    ViewPager2 viewPager = activity.findViewById(R.id.viewPager); // ViewPager2 타입으로 캐스팅
                    viewPager.setUserInputEnabled(false);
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


        //String htmlData = "<html><body><h1>Hello World no1!</h1></body></html>";

        //String htmlData = "<html><head><style>body { background-color: gray; }</style></head><body></body></html>";
        //webView.loadData(htmlData, "text/html", "UTF-8");
        webView.loadUrl("https://m.stock.naver.com/domestic/home/theme");
        return view;
    }

    public void loadUrl(String url) {
        if (webView != null) {
            //String no1_default_url = "https://m.search.naver.com/search.naver?ssc=tab.m_cafe.all&sm=mtb_jum&query=";
            String encodedUrl = Uri.encode(url, "UTF-8"); // URL 인코딩 적용
            String default_url = "https://search.naver.com/search.naver?query=";

            String newUrl = default_url + encodedUrl.replace(" ", "+"); // 띄어쓰기를 +로 변경
            webView.loadUrl(newUrl);
        }
    }
    public WebView getWebView() {
        return webView;
    }
}