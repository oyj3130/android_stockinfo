package com.example.myapplication;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link no3#newInstance} factory method to
 * create an instance of this fragment.
 */
public class no3 extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private WebView webView;
    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public no3() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment no3.
     */
    // TODO: Rename and change types and number of parameters
    public static no3 newInstance(String param1, String param2) {
        no3 fragment = new no3();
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
        View view = inflater.inflate(R.layout.fragment_no3, container, false);
        webView = view.findViewById(R.id.webView);
        // WebViewClient 설정
        webView.setWebViewClient(new WebViewClient());
        String htmlData = "<html><body><h1>Hello World no3!</h1></body></html>";
        webView.loadData(htmlData, "text/html", "UTF-8");
        return view;
    }

    public void loadUrl(String url) {
        if (webView != null) {
            if (webView != null) {
                String no3_default_url = "https://m.search.daum.net/search?w=tot&q=";
                String newUrl = no3_default_url + url.replace(" ", "+"); // 띄어쓰기를 +로 변경
                //String newUrl = "daum.net";
                webView.loadUrl(newUrl);
            }
        }
    }
}