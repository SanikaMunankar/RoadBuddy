package com.example.roadbuddyrider;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.roadbuddyrider.Callback.IFirebaseFailedListener;
import com.example.roadbuddyrider.Callback.IFirebaseTripDetailListener;
import com.example.roadbuddyrider.Common.Common;
import com.example.roadbuddyrider.Model.EventBus.DeclineRequestAndRemoveTripFromDriver;
import com.example.roadbuddyrider.Model.EventBus.DeclineRequestFromDriver;
import com.example.roadbuddyrider.Model.EventBus.DriverAcceptTripEvent;
import com.example.roadbuddyrider.Model.EventBus.DriverCompleteTripEvent;
import com.example.roadbuddyrider.Model.EventBus.LoadTripDetailEvent;
import com.example.roadbuddyrider.Model.EventBus.SelectedPlaceEvent;
import com.example.roadbuddyrider.Model.TripPlanModel;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.Random;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class TripDetailActivity extends AppCompatActivity implements IFirebaseFailedListener, IFirebaseTripDetailListener {

    @BindView(R.id.txt_date)
    TextView txt_date;
    @BindView(R.id.txt_price)
    TextView txt_price;
    @BindView(R.id.txt_origin)
    TextView txt_origin;
    @BindView(R.id.txt_destination)
    TextView txt_destination;
    @BindView(R.id.txt_base_fare)
    TextView txt_base_fare;
    @BindView(R.id.txt_time)
    TextView txt_time;
    @BindView(R.id.txt_distance)
    TextView txt_distance;
    @BindView(R.id.layout_detail)
    LinearLayout layout_detail;
    @BindView(R.id.main_layout)
    LinearLayout main_layout;
    @BindView(R.id.progress_ring)
    ProgressBar progress_ring;

    IFirebaseTripDetailListener tripDetailListener;
    IFirebaseFailedListener firebaseFailedListener;

    @OnClick(R.id.btn_back)
    void onBtnBackClick(){
        finish();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_detail);
        
        init();
    }

    private void init() {
        ButterKnife.bind(this);

        tripDetailListener = this;
        firebaseFailedListener = this;
    }

    @Override
    public void onFirebaseLoadFailed(String message) {
        Snackbar.make(main_layout,message,Snackbar.LENGTH_SHORT).show();
    }

    @Override
    public void onTripDetailLoadSuccess(TripPlanModel tripPlanModel) {
        //Set Data
        txt_date.setText(tripPlanModel.getTimeText());
        txt_price.setText(new StringBuilder("₹").append(tripPlanModel.getTotalFee()));
        txt_origin.setText(tripPlanModel.getOriginString());
        txt_destination.setText(tripPlanModel.getDestinationString());
        txt_base_fare.setText(String.valueOf(Common.BASE_FARE));
        txt_distance.setText(String.valueOf(tripPlanModel.getDistanceText()));
        txt_time.setText(String.valueOf(tripPlanModel.getDurationText()));

        //Show layout
        layout_detail.setVisibility(View.VISIBLE);
        progress_ring.setVisibility(View.GONE);
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (!EventBus.getDefault().isRegistered(this))
            EventBus.getDefault().register(this);
    }

    @Override
    protected void onStop() {
        if (EventBus.getDefault().hasSubscriberForEvent(LoadTripDetailEvent.class))
            EventBus.getDefault().removeStickyEvent(LoadTripDetailEvent.class);
        EventBus.getDefault().unregister(this);

        super.onStop();
    }

    @Subscribe(sticky = true,threadMode = ThreadMode.MAIN)
    public void onLoadTripDetailEvent(LoadTripDetailEvent event){
        FirebaseDatabase.getInstance()
                .getReference(Common.TRIP)
                .child(event.getTripKey())
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()){
                            TripPlanModel model = snapshot.getValue(TripPlanModel.class);
                            tripDetailListener.onTripDetailLoadSuccess(model);
                        }
                        else
                            firebaseFailedListener.onFirebaseLoadFailed("Trip Key not found!");
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        firebaseFailedListener.onFirebaseLoadFailed(error.getMessage());
                    }
                });
    }
}