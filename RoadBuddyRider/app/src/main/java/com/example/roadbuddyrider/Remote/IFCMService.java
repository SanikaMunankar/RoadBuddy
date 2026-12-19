package com.example.roadbuddyrider.Remote;

import com.example.roadbuddyrider.Model.FCMResponse;
import com.example.roadbuddyrider.Model.FCMSendData;

import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface IFCMService {
    @Headers({
            "Content-Type:application/json",
            "Authorization:key=YOUR_FCM_SERVER_KEY"
    })
    @POST("fcm/send")
    Observable<FCMResponse> sendNotification(@Body FCMSendData body);
}
