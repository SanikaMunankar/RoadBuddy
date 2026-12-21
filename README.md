# RoadBuddy

RoadBuddy is an Android ride-sharing application developed with two separate apps, one for drivers and one for riders. It brings both sides together to make finding, booking, and managing rides easier.

## Applications

### Driver App
- Register and log in using a phone number or Google account.
- Create and update driver profiles.
- Share and update real-time location.
- View incoming ride requests.
- Accept or decline ride requests.
- Start, manage, complete, and cancel rides.
- Upload a profile picture.

### Rider App
- Register and log in using a phone number or Google account.
- Create and update rider profiles.
- Search for pickup and drop-off locations.
- View nearby available drivers.
- Select and book rides.
- Track driver location during a ride.
- Choose cash as the payment method.
- Receive ride receipts.

## Screenshots

### Rider App

| Login | Registration |
|:---:|:---:|
| ![Rider Login](screenshots/rider/rider-login1.png) | ![Rider Login](screenshots/rider/rider-login2.png) | ![Rider Login](screenshots/rider/rider-login3.png) | ![Rider Registration](screenshots/rider/rider-registration.png) |

| Home Screen | Location Search |
|:---:|:---:|
| ![Rider Home](screenshots/rider/rider-home.png) | ![Location Search](screenshots/rider/rider-location-search.png) |

| Nearby Drivers | Driver Details |
|:---:|:---:|
| ![Nearby Drivers](screenshots/rider/rider-available-drivers.png) | ![Driver Details](screenshots/rider/rider-driver-info1.png) | ![Driver Details](screenshots/rider/rider-driver-info2.png) | ![Driver Details](screenshots/rider/rider-driver-info3.png) |

| Ride Booking | Ride Tracking |
|:---:|:---:|
| ![Ride Booking](screenshots/rider/rider-book-ride1.png) | ![Ride Booking](screenshots/rider/rider-book-ride2.png) | ![Ride Booking](screenshots/rider/rider-book-ride3.png) | ![Ride Tracking](screenshots/rider/rider-ride-tracking1.png) | ![Ride Tracking](screenshots/rider/rider-ride-tracking2.png) |

| Ride Receipt |
|:---:|
| ![Ride Receipt](screenshots/rider/rider-ride-complete1.png) | ![Ride Receipt](screenshots/rider/rider-ride-complete2.png) |

### Driver App

| Login | Registration |
|:---:|:---:|
| ![Driver Login](IMAGE_URL_10) | ![Driver Registration](IMAGE_URL_11) |

| Home Screen | Incoming Ride Request |
|:---:|:---:|
| ![Driver Home](IMAGE_URL_12) | ![Ride Request](IMAGE_URL_13) |

| Accepting Ride | Starting Ride |
|:---:|:---:|
| ![Accepting Ride](IMAGE_URL_14) | ![Starting Ride](IMAGE_URL_15) |

| Completing Ride |
|:---:|
| ![Completing Ride](IMAGE_URL_16) |

## Technologies Used

- **Language:** Java
- **UI:** XML
- **Database:** Firebase Realtime Database
- **Authentication:** Firebase Authentication
- **Maps and Location:** Google Maps API
- **Notifications:** Firebase Cloud Messaging
- **Additional Libraries:** GeoFire, Retrofit, RxJava

## Development Environment

- Android Studio
- Java Development Kit (JDK 17)
- Android SDK
- Firebase

## Project Structure

```text
RoadBuddy/
├── RoadBuddy/          # Driver App
└── RoadBuddyRider/     # Rider App
```

Each application is maintained as a separate Android project within this repository.

## Configuration

Firebase configuration files, API keys, and other credentials are not included in this repository.

To configure the applications for local use, add your own Firebase project configuration and a restricted Google Maps API key.
