package com.example.roadbuddyrider.Utils;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.example.roadbuddyrider.Common.Common;
import com.example.roadbuddyrider.Model.DriverGeoModel;
import com.example.roadbuddyrider.Model.EventBus.SelectedPlaceEvent;
import com.example.roadbuddyrider.Model.FCMSendData;
import com.example.roadbuddyrider.Model.TokenModel;
import com.example.roadbuddyrider.R;
import com.example.roadbuddyrider.Remote.IFCMService;
import com.example.roadbuddyrider.Remote.RetrofitFCMClient;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;
import java.util.Map;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

public class UserUtils {
    public static void updateUser(View view, Map<String, Object> updateData) {
        FirebaseDatabase.getInstance()
                .getReference(Common.RIDER_INFO_REFERENCE)
                .child(FirebaseAuth.getInstance().getCurrentUser().getUid())
                .updateChildren(updateData)
                .addOnFailureListener(e -> Snackbar.make(view,e.getMessage(),Snackbar.LENGTH_SHORT).show())
                .addOnSuccessListener(aVoid -> Snackbar.make(view,"Updated Information Successfully!",Snackbar.LENGTH_SHORT).show());
    }

    public static void updateToken(Context context, String token) {
        TokenModel tokenModel = new TokenModel(token);

        FirebaseDatabase.getInstance()
                .getReference(Common.TOKEN_REFERENCE)
                .child(FirebaseAuth.getInstance().getCurrentUser().getUid())
                .setValue(tokenModel)
                .addOnFailureListener(e -> Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show())
                .addOnSuccessListener(aVoid -> {

                });
    }

    public static void sendRequestToDriver(Context context, RelativeLayout main_layout, DriverGeoModel foundDriver, SelectedPlaceEvent selectePlaceEvent) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        IFCMService ifcmService = RetrofitFCMClient.getInstance().create(IFCMService.class);

        //Get token
        FirebaseDatabase
                .getInstance()
                .getReference(Common.TOKEN_REFERENCE)
                .child(foundDriver.getKey())
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                        if (dataSnapshot.exists()){
                            TokenModel tokenModel = dataSnapshot.getValue(TokenModel.class);

                            Map<String,String> notificationData = new HashMap<>();
                            notificationData.put(Common.NOTI_TITLE,Common.REQUEST_DRIVER_TITLE);
                            notificationData.put(Common.NOTI_CONTENT,"This message represent for request driver action");
                            notificationData.put(Common.RIDER_KEY,FirebaseAuth.getInstance().getCurrentUser().getUid());

                            notificationData.put(Common.RIDER_PICKUP_LOCATION_STRING, selectePlaceEvent.getOriginAddress());
                            notificationData.put(Common.RIDER_PICKUP_LOCATION, new StringBuilder("")
                            .append(selectePlaceEvent.getOrigin().latitude)
                            .append(",")
                            .append(selectePlaceEvent.getOrigin().longitude)
                            .toString());

                            notificationData.put(Common.RIDER_DESTINATION_STRING, selectePlaceEvent.getDestinationAddress());
                            notificationData.put(Common.RIDER_DESTINATION, new StringBuilder("")
                                    .append(selectePlaceEvent.getDestination().latitude)
                                    .append(",")
                                    .append(selectePlaceEvent.getDestination().longitude)
                                    .toString());

                            //New Information
                            notificationData.put(Common.RIDER_DISTANCE_TEXT,String.valueOf(selectePlaceEvent.getDistanceText()));
                            notificationData.put(Common.RIDER_DISTANCE_VALUE,String.valueOf(selectePlaceEvent.getDistanceValue()));
                            notificationData.put(Common.RIDER_TIME_TEXT,String.valueOf(selectePlaceEvent.getDurationText()));
                            notificationData.put(Common.RIDER_TIME_VALUE,String.valueOf(selectePlaceEvent.getDurationValue()));
                            notificationData.put(Common.RIDER_TOTAL_FEE,String.valueOf(selectePlaceEvent.getTotalFee()));

                            FCMSendData fcmSendData = new FCMSendData(tokenModel.getToken(),notificationData);

                            compositeDisposable.add(ifcmService.sendNotification(fcmSendData)
                            .subscribeOn(Schedulers.newThread())
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribe(fcmResponse -> {
                                if (fcmResponse.getSuccess() == 0){
                                    compositeDisposable.clear();
                                    Snackbar.make(main_layout,context.getString(R.string.request_driver_failed),Snackbar.LENGTH_LONG).show();
                                }
                            }, throwable -> {
                                compositeDisposable.clear();
                                Snackbar.make(main_layout,throwable.getMessage(),Snackbar.LENGTH_LONG).show();
                            }));
                        }
                        else {
                            Snackbar.make(main_layout,context.getString(R.string.token_not_found),Snackbar.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError databaseError) {
                        Snackbar.make(main_layout,databaseError.getMessage(),Snackbar.LENGTH_LONG).show();
                    }
                });
    }
}
