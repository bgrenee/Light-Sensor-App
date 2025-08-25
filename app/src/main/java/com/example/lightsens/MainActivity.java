package com.example.lightsens;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;


import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

//Main implements sensor activity
public class MainActivity extends AppCompatActivity implements SensorEventListener {
    //Sensor manager is private and name is sensorManager
    private SensorManager sensorManager;
    //private sensor member light
    private Sensor mLight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_activity);

        //get system sensorMan service-accesses the device sensors
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        //use the SensMan to get the default light on device
        mLight = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
    }

    public final void onAccuracyChanged(Sensor sensor, int accuracy) {
    //monitors if the sens accuracy changes

    }
    public final void onSensorChanged(SensorEvent event){
        //lux refers to the luminosity for light and computes it into a number with a decimal
        float lux = event.values[0];

        //prints t
        TextView textView = findViewById(R.id.EditLightLevek);
        textView.setText(getString(R.string.Light_Level, lux));
    }
    public final void onResume() {
        super.onResume();
        //listens to the sensors and sends updates of the sensor to me
        sensorManager.registerListener(this, mLight, SensorManager.SENSOR_DELAY_NORMAL);
    }

    protected  void onPause(){
        super.onPause();
        sensorManager.unregisterListener(this);
    }
}




