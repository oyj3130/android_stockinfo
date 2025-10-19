package com.example.myapplication;

import android.Manifest;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    public int loadedWebViewCount = 0; // 로딩 완료된 웹뷰 개수
    private String sendurl;
    private ViewPager2 viewPager; // ViewPager2 변수를 클래스 멤버 변수로 선언
    private SpeechRecognizer speechRecognizer;
    private Intent speechRecognizerIntent;
    private final int MY_PERMISSIONS_REQUEST_RECORD_AUDIO = 1;
    private static final int PERMISSION_REQUEST_CODE = 100;

    private EditText popupSearchText; // 멤버 변수로 선언

    public String getSendurl() {
        return sendurl;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 권한 요청
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, PERMISSION_REQUEST_CODE);
            }
        }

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

        // 캡처 버튼 설정
        Button captureBtn = findViewById(R.id.capture_btn);
        captureBtn.setOnClickListener(v -> captureAndSaveWebView());

        // 검색창 설정 (팝업 창 표시)
        EditText searchText = findViewById(R.id.search_text);
        searchText.setOnClickListener(v -> showAlertDialog()); // 메서드 변경

        // 음성 검색 초기화
        initializeSpeechRecognizer();
    }

    private void captureAndSaveWebView() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "파일 저장 권한이 없습니다.", Toast.LENGTH_SHORT).show();
            return;
        }

        int currentItem = viewPager.getCurrentItem();
        Fragment currentFragment = getSupportFragmentManager().findFragmentByTag("f" + currentItem);

        WebView webView = null;
        if (currentFragment instanceof no1) {
            webView = ((no1) currentFragment).getWebView();
        } else if (currentFragment instanceof no2) {
            webView = ((no2) currentFragment).getWebView();
        } else if (currentFragment instanceof no3) {
            webView = ((no3) currentFragment).getWebView();
        } else if (currentFragment instanceof no4) {
            webView = ((no4) currentFragment).getWebView();
        } else if (currentFragment instanceof no5) {
            webView = ((no5) currentFragment).getWebView();
        } else if (currentFragment instanceof no6) {
            webView = ((no6) currentFragment).getWebView();
        }

        if (webView == null) {
            Toast.makeText(this, "캡처할 웹뷰를 찾을 수 없습니다.", Toast.LENGTH_SHORT).show();
            return;
        }

        // 웹뷰의 실제 컨텐츠 높이를 측정
        webView.measure(View.MeasureSpec.makeMeasureSpec(
                View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED),
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
        webView.layout(0, 0, webView.getMeasuredWidth(), webView.getContentHeight());

        Bitmap bitmap = Bitmap.createBitmap(webView.getMeasuredWidth(), webView.getContentHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        webView.draw(canvas);

        try {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = "Capture_" + timeStamp + ".png";

            OutputStream fos;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentValues values = new ContentValues();
                values.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
                values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
                values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES);

                Uri imageUri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                fos = getContentResolver().openOutputStream(imageUri);
            } else {
                String imagesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString();
                File image = new File(imagesDir, fileName);
                fos = new FileOutputStream(image);
            }

            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.flush();
            fos.close();
            Toast.makeText(this, "캡처 성공: Pictures 폴더에 저장되었습니다.", Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "캡처 실패: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }


    // 검색 수행 메서드
    private void performSearch() {
        EditText texturl = findViewById(R.id.search_text);
        sendurl = texturl.getText().toString();

        // 각 프래그먼트에 URL 로드
        loadUrlToFragments(sendurl);

        // 키보드 숨기기
        hideKeyboard();
    }

    // AlertDialog 표시 메서드
    private void showAlertDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View popupView = inflater.inflate(R.layout.popup_search, null);
        builder.setView(popupView);
        AlertDialog alertDialog = builder.create();

        this.popupSearchText = popupView.findViewById(R.id.popup_search_text);
        Button popupSearchBtn = popupView.findViewById(R.id.popup_search_btn);
        Button popupVoiceSearchBtn = popupView.findViewById(R.id.popup_voice_search_btn);
        popupSearchBtn.setOnClickListener(v -> {
            sendurl = popupSearchText.getText().toString();
            loadUrlToFragments(sendurl);
            alertDialog.dismiss();
        });

        popupVoiceSearchBtn.setOnClickListener(v -> {
            startVoiceSearch(popupSearchText);
        });

        alertDialog.show();
    }

    // 각 프래그먼트에 URL 로드 메서드
    private void loadUrlToFragments(String url) {
        for (int i = 0; i < 6; i++) {
            Fragment fragment = getSupportFragmentManager().findFragmentByTag("f" + i);
            if (fragment instanceof no1) { // A common interface would be better here
                ((no1) fragment).loadUrl(url);
            } else if (fragment instanceof no2) {
                ((no2) fragment).loadUrl(url);
            } else if (fragment instanceof no3) {
                ((no3) fragment).loadUrl(url);
            } else if (fragment instanceof no4) {
                ((no4) fragment).loadUrl(url);
            } else if (fragment instanceof no5) {
                ((no5) fragment).loadUrl(url);
            } else if (fragment instanceof no6) {
                ((no6) fragment).loadUrl(url);
            }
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
                public void onBeginningOfSpeech() {}

                @Override
                public void onRmsChanged(float rmsdB) {}

                @Override
                public void onBufferReceived(byte[] buffer) {}

                @Override
                public void onEndOfSpeech() {}

                @Override
                public void onError(int error) {
                    String message;
                    switch (error) {
                        case SpeechRecognizer.ERROR_AUDIO: message = "오디오 에러"; break;
                        case SpeechRecognizer.ERROR_CLIENT: message = "클라이언트 에러"; break;
                        case SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS: message = "권한 없음"; break;
                        case SpeechRecognizer.ERROR_NETWORK: message = "네트워크 에러"; break;
                        case SpeechRecognizer.ERROR_NETWORK_TIMEOUT: message = "네트워크 타임아웃"; break;
                        case SpeechRecognizer.ERROR_NO_MATCH: message = "찾을 수 없음"; break;
                        case SpeechRecognizer.ERROR_RECOGNIZER_BUSY: message = "RECOGNIZER가 바쁨"; break;
                        case SpeechRecognizer.ERROR_SERVER: message = "서버 에러"; break;
                        case SpeechRecognizer.ERROR_SPEECH_TIMEOUT: message = "말하는 시간 초과"; break;
                        default: message = "알 수 없는 오류"; break;
                    }
                    Toast.makeText(MainActivity.this, "에러가 발생하였습니다: " + message, Toast.LENGTH_SHORT).show();
                }

                public void onResults(Bundle results) {
                    ArrayList<String> matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                    if (matches != null && !matches.isEmpty()) {
                        String recognizedText = matches.get(0);
                        if(popupSearchText != null){
                            popupSearchText.setText(recognizedText);
                        }
                        sendurl = recognizedText;
                        loadUrlToFragments(sendurl);
                    }
                }

                @Override
                public void onPartialResults(Bundle partialResults) {}

                @Override
                public void onEvent(int eventType, Bundle params) {}
            });
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "파일 저장 권한이 승인되었습니다.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "파일 저장 권한이 거부되었습니다.", Toast.LENGTH_SHORT).show();
            }
        }
        if (requestCode == MY_PERMISSIONS_REQUEST_RECORD_AUDIO) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                initializeSpeechRecognizer();
            } else {
                Toast.makeText(this, "오디오 녹음 권한이 거부되었습니다.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // 음성 검색 시작 메서드
    private void startVoiceSearch(EditText popupSearchText) {
        if (speechRecognizer != null && speechRecognizerIntent != null) {
            Toast.makeText(this, "음성 입력 중...", Toast.LENGTH_SHORT).show();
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
            switch (position) {
                case 0: fragment = new no1(); break;
                case 1: fragment = new no2(); break;
                case 2: fragment = new no3(); break;
                case 3: fragment = new no4(); break;
                case 4: fragment = new no5(); break;
                case 5: fragment = new no6(); break;
                default: fragment = new no1(); break;
            }
            Bundle args = new Bundle();
            args.putString("fragmentTag", "f" + position);
            fragment.setArguments(args);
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
            ViewPager2 viewPager = findViewById(R.id.viewPager);
            viewPager.setUserInputEnabled(false);
        }
    }
    @Override
    public void onBackPressed() {
        int currentItem = viewPager.getCurrentItem();
        Fragment currentFragment = getSupportFragmentManager().findFragmentByTag("f" + currentItem);

        WebView webView = null;
        if (currentFragment instanceof no1) {
            webView = ((no1) currentFragment).getWebView();
        } else if (currentFragment instanceof no2) {
            webView = ((no2) currentFragment).getWebView();
        } else if (currentFragment instanceof no3) {
            webView = ((no3) currentFragment).getWebView();
        } else if (currentFragment instanceof no4) {
            webView = ((no4) currentFragment).getWebView();
        } else if (currentFragment instanceof no5) {
            webView = ((no5) currentFragment).getWebView();
        } else if (currentFragment instanceof no6) {
            webView = ((no6) currentFragment).getWebView();
        }

        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

}