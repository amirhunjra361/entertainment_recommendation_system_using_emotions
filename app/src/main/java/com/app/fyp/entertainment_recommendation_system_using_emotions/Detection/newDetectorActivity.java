package com.app.fyp.entertainment_recommendation_system_using_emotions.Detection;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import com.app.fyp.entertainment_recommendation_system_using_emotions.History.DetectionHistoryDatabase;
import com.app.fyp.entertainment_recommendation_system_using_emotions.R;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.AngryActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.DisgustActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.FearActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.Happy_vedio;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.NeutralActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.SadActivity;
import com.app.fyp.entertainment_recommendation_system_using_emotions.Vedios.SurpriseActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class newDetectorActivity extends Activity {

    ImageView imageView;
    Button btnCamera, btnplay;
    TextView tv;
    Bitmap croppedbmp;
    String result = "No mood detected";
    private int mInputSize = 224;
    private String mModelPath = "converted_model2.tflite";
    private String mLabelPath = "labels.txt";
    private Classifier classifier;
    private DetectionHistoryDatabase historyDatabase;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_detector);

        initViews();

        try {
            initClassifier();
        } catch (IOException e) {
            e.printStackTrace();
        }

        historyDatabase = new DetectionHistoryDatabase(this);
    }

    private void initClassifier() throws IOException {
        classifier = new Classifier(getAssets(), mModelPath, mLabelPath, mInputSize);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void initViews() {
        btnCamera = findViewById(R.id.btnCamera);
        btnplay = findViewById(R.id.btnplay);
        imageView = findViewById(R.id.imageView);
        tv = findViewById(R.id.textview1);

        btnCamera.setOnClickListener(v -> {
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.defaultpic));
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(intent, 0);
        });

        btnplay.setOnClickListener(v -> {
            if (!result.equals("No mood detected")) {
                Intent intent = null;
                switch (result) {
                    case "Happy":
                        intent = new Intent(newDetectorActivity.this, Happy_vedio.class);
                        break;
                    case "Sad":
                        intent = new Intent(newDetectorActivity.this, SadActivity.class);
                        break;
                    case "Angry":
                        intent = new Intent(newDetectorActivity.this, AngryActivity.class);
                        break;
                    case "Disgust":
                        intent = new Intent(newDetectorActivity.this, DisgustActivity.class);
                        break;
                    case "Fear":
                        intent = new Intent(newDetectorActivity.this, FearActivity.class);
                        break;
                    case "Surprise":
                        intent = new Intent(newDetectorActivity.this, SurpriseActivity.class);
                        break;
                    case "Neutral":
                        intent = new Intent(newDetectorActivity.this, NeutralActivity.class);
                        break;
                }

                if (intent != null) {
                    startActivity(intent);
                } else {
                    Toast.makeText(newDetectorActivity.this, "Unrecognized mood", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(newDetectorActivity.this, "Take Snap first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data != null && data.getExtras() != null) {
            Bitmap bitmap = (Bitmap) data.getExtras().get("data");
            imageView.setImageBitmap(bitmap);
            detectFacesWithMLKit(bitmap);
        } else {
            Toast.makeText(this, "Failed to capture image", Toast.LENGTH_SHORT).show();
        }
    }

    private void detectFacesWithMLKit(Bitmap bitmap) {
        InputImage image = InputImage.fromBitmap(bitmap, 0);

        FaceDetectorOptions options = new FaceDetectorOptions.Builder()
                .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_ACCURATE)
                .setLandmarkMode(FaceDetectorOptions.LANDMARK_MODE_NONE)
                .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_NONE)
                .build();

        FaceDetector detector = FaceDetection.getClient(options);

        detector.process(image)
                .addOnSuccessListener(faces -> {
                    if (faces.size() == 1) {
                        Rect bounds = faces.get(0).getBoundingBox();

                        int x = Math.max(bounds.left, 0);
                        int y = Math.max(bounds.top, 0);
                        int width = Math.min(bounds.width(), bitmap.getWidth() - x);
                        int height = Math.min(bounds.height(), bitmap.getHeight() - y);

                        croppedbmp = Bitmap.createBitmap(bitmap, x, y, width, height);
                        imageView.setImageBitmap(croppedbmp);

                        detect(); // Call mood detection
                    } else if (faces.size() > 1) {
                        Toast.makeText(this, "MULTIPLE FACES DETECTED - RETAKE SNAP WITH SINGLE FACE", Toast.LENGTH_SHORT).show();
                        tv.setText("No mood detected");
                    } else {
                        Toast.makeText(this, "NO FACE DETECTED - RETAKE SNAP", Toast.LENGTH_SHORT).show();
                        tv.setText("No mood detected");
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Face detection failed", Toast.LENGTH_SHORT).show();
                    Log.e("MLKit", "Face detection error", e);
                });
    }

    private void detect() {
        Bitmap bitmap = ((BitmapDrawable) imageView.getDrawable()).getBitmap();
        result = classifier.recognizemood(bitmap);
        tv.setText(result);

        if (!result.equals("No mood detected")) {
            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
            if (currentUser != null) {
                // User is logged in, proceed to save history
                String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
                historyDatabase.insertDetection(result, timestamp);
            } else {
                // User is not logged in, do not save
                Toast.makeText(this, "Please log in to save mood history", Toast.LENGTH_SHORT).show();
            }
        }
    }

}
