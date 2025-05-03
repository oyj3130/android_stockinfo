package com.example.myapplication;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import android.os.Handler;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication.no1; // Import no1 class

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public int loadedWebViewCount = 0; // 로딩 완료된 웹뷰 개수
    private String sendurl;
    private ViewPager2 viewPager; // ViewPager2 변수를 클래스 멤버 변수로 선언
    private SpeechRecognizer speechRecognizer;
    private Intent speechRecognizerIntent;
    private final int MY_PERMISSIONS_REQUEST_RECORD_AUDIO = 1;

    private EditText popupSearchText; // 멤버 변수로 선언

    public String getSendurl() {
        return sendurl;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ViewPager2 설정
        ScreenSlidePagerAdapter adapter = new ScreenSlidePagerAdapter(this);
        viewPager = findViewById(R.id.viewPager); // ViewPager2 변수 초기화
        viewPager.setAdapter(adapter);
        viewPager.setOffscreenPageLimit(5);

        // TabLayoutMediator 설정
        new TabLayoutMediator(
                findViewById(R.id.tabLayout),
                viewPager,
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

        // 검색 버튼 설정
        Button searchBtn = findViewById(R.id.search_btn);
        searchBtn.setOnClickListener(v -> performSearch());

        // 검색창 설정 (팝업 창 표시)
        EditText searchText = findViewById(R.id.search_text);
        searchText.setOnClickListener(v -> showAlertDialog()); // 메서드 변경

        // 음성 검색 초기화
        initializeSpeechRecognizer();
    }

    // 검색 수행 메서드
    private void performSearch() {
        EditText texturl = findViewById(R.id.search_text);
        sendurl = texturl.getText().toString();

        // 각 프래그먼트에 URL 로드
        loadUrlToFragments(sendurl);

        // 스와이프 비활성화
        new Handler().postDelayed(() -> {
            ViewPager2 viewPager = findViewById(R.id.viewPager);
            viewPager.setUserInputEnabled(false);
        }, 500);

        // 키보드 숨기기
        hideKeyboard();
    }

    // AlertDialog 표시 메서드
    private void showAlertDialog() {
        // AlertDialog.Builder 생성
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        // 팝업 창 레이아웃 인플레이트
        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View popupView = inflater.inflate(R.layout.popup_search, null);

        // AlertDialog.Builder에 레이아웃 설정
        builder.setView(popupView);

        // AlertDialog 생성
        AlertDialog alertDialog = builder.create();

        // 팝업 창 내 검색창 및 검색 버튼 설정
        this.popupSearchText = popupView.findViewById(R.id.popup_search_text); // 멤버 변수에 할당
        Button popupSearchBtn = popupView.findViewById(R.id.popup_search_btn);
        Button popupVoiceSearchBtn = popupView.findViewById(R.id.popup_voice_search_btn);
        popupSearchBtn.setOnClickListener(v -> {
            sendurl = popupSearchText.getText().toString();
            loadUrlToFragments(sendurl);
            alertDialog.dismiss(); // AlertDialog 닫기
        });

        // 음성 검색 버튼 클릭 리스너 설정
        popupVoiceSearchBtn.setOnClickListener(v -> {
            startVoiceSearch(popupSearchText);
        });

        // AlertDialog 표시
        alertDialog.show();
    }

    // 각 프래그먼트에 URL 로드 메서드
    private void loadUrlToFragments(String url) {
        no1 fragment1 = (no1) getSupportFragmentManager().findFragmentByTag("f0");
        if (fragment1 != null) {
            fragment1.loadUrl(url);
        }

        no2 fragment2 = (no2) getSupportFragmentManager().findFragmentByTag("f1");
        if (fragment2 != null) {
            fragment2.loadUrl(url);
        }

        no3 fragment3 = (no3) getSupportFragmentManager().findFragmentByTag("f2");
        if (fragment3 != null) {
            fragment3.loadUrl(url);
        }

        no4 fragment4 = (no4) getSupportFragmentManager().findFragmentByTag("f3");
        if (fragment4 != null) {
            fragment4.loadUrl(url);
        }

        no5 fragment5 = (no5) getSupportFragmentManager().findFragmentByTag("f4");
        if (fragment5 != null) {
            fragment5.loadUrl(url);
        }

        no6 fragment6 = (no6) getSupportFragmentManager().findFragmentByTag("f5");
        if (fragment6 != null) {
            fragment6.loadUrl(url);
        }
    }

    // 키보드 숨기기 메서드
    private void hideKeyboard() {
        if (getCurrentFocus() != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }

    // ViewPager2 스와이프 제어 메서드
    public void setViewPagerSwipeEnabled(boolean enabled) {
        viewPager.setUserInputEnabled(enabled);
    }

    // 음성 검색 초기화 메서드
    private void initializeSpeechRecognizer() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECORD_AUDIO}, MY_PERMISSIONS_REQUEST_RECORD_AUDIO);
        } else {
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
            speechRecognizerIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, getPackageName());
            speechRecognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ko-KR");

            speechRecognizer.setRecognitionListener(new RecognitionListener() {
                @Override
                public void onReadyForSpeech(Bundle params) {
                    Toast.makeText(MainActivity.this, "음성 검색을 시작합니다.", Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onBeginningOfSpeech() {
                }

                @Override
                public void onRmsChanged(float rmsdB) {
                }

                @Override
                public void onBufferReceived(byte[] buffer) {
                }

                @Override
                public void onEndOfSpeech() {
                }

                @Override
                public void onError(int error) {
                    String message;
                    switch (error) {
                        case SpeechRecognizer.ERROR_AUDIO:
                            message = "오디오 에러";
                            break;
                        case SpeechRecognizer.ERROR_CLIENT:
                            message = "클라이언트 에러";
                            break;
                        case SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS:
                            message = "권한 없음";
                            break;
                        case SpeechRecognizer.ERROR_NETWORK:
                            message = "네트워크 에러";
                            break;
                        case SpeechRecognizer.ERROR_NETWORK_TIMEOUT:
                            message = "네트워크 타임아웃";
                            break;
                        case SpeechRecognizer.ERROR_NO_MATCH:
                            message = "찾을 수 없음";
                            break;
                        case SpeechRecognizer.ERROR_RECOGNIZER_BUSY:
                            message = "RECOGNIZER가 바쁨";
                            break;
                        case SpeechRecognizer.ERROR_SERVER:
                            message = "서버 에러";
                            break;
                        case SpeechRecognizer.ERROR_SPEECH_TIMEOUT:
                            message = "말하는 시간 초과";
                            break;
                        default:
                            message = "알 수 없는 오류";
                            break;
                    }
                    Toast.makeText(MainActivity.this, "에러가 발생하였습니다: " + message, Toast.LENGTH_SHORT).show();
                }

                public void onResults(Bundle results) {
                    ArrayList<String> matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                    if (matches != null && !matches.isEmpty()) {
                        String recognizedText = matches.get(0);
                        // 음성 인식 결과를 처리하는 로직
                        // 예: 검색창에 텍스트 입력
                        if(popupSearchText != null){
                            popupSearchText.setText(recognizedText);
                        }
                        // 검색 수행
                        sendurl = recognizedText;
                        loadUrlToFragments(sendurl);
                    }
                }

                @Override
                public void onPartialResults(Bundle partialResults) {
                }

                @Override
                public void onEvent(int eventType, Bundle params) {
                }
            });
        }
    }

    // 음성 검색 시작 메서드
    private void startVoiceSearch(EditText popupSearchText) {
        if (speechRecognizer != null && speechRecognizerIntent != null) {
            Toast.makeText(this, "음성 입력 중...", Toast.LENGTH_SHORT).show(); // 토스트 메시지 표시
            speechRecognizer.startListening(speechRecognizerIntent);
        }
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