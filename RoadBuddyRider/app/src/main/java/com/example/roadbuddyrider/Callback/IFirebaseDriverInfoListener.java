package com.example.roadbuddyrider.Callback;

import com.example.roadbuddyrider.Model.DriverGeoModel;

public interface IFirebaseDriverInfoListener {
    void onDriverInfoLoadSuccess(DriverGeoModel driverGeoModel);
}
