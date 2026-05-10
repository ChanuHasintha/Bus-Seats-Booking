package com.s22010004.project;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TemparatureActivity extends AppCompatActivity implements SensorEventListener {

    private TextView textViewTe; // display temperature
    private SensorManager sensorManager;
    private Sensor tempSensor;
    private Boolean isTemperatureSensorAvailable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temparature);

        // find id textView
        textViewTe = findViewById(R.id.textViewTe);

        //get sensorManager from the system service
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        //check if the device has an temperature sensor
        if (sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE) != null) {
            tempSensor = sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);
            isTemperatureSensorAvailable = true;

        } else {

            // not available to sensor show this toast message
            textViewTe.setText("Tempareture sensor is not available");
            isTemperatureSensorAvailable = false;
        }

    }

    // update the textView current temperature
    @Override
    public void onSensorChanged(SensorEvent event) {
        textViewTe.setText(event.values[0]+ " °C");
    }


    //method to handle sensor accuracy changes
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

    //unregister the sensor listener when the activity is paused to save battery
    @Override
    protected void onPause() {
        super.onPause();
        if (isTemperatureSensorAvailable) {
            sensorManager.unregisterListener(this);
        }
    }

    //register the sensor listener when the activity is resumed
    @Override
    protected void onResume() {
        super.onResume();
        if (isTemperatureSensorAvailable) {
            sensorManager.registerListener(this,tempSensor, SensorManager.SENSOR_DELAY_NORMAL);

        }
    }
}

