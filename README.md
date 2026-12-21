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

| Login 1 | Login 2 | Login 3 |
|:---:|:---:|:---:|
| ![Rider Login 1](screenshots/rider/rider-login1.png) | ![Rider Login 2](screenshots/rider/rider-login2.png) | ![Rider Login 3](screenshots/rider/rider-login3.png) |

| Registration | Home Screen | Location Search |
|:---:|:---:|:---:|
| ![Rider Registration](screenshots/rider/rider-registration.png) | ![Rider Home](screenshots/rider/rider-home.png) | ![Location Search](screenshots/rider/rider-location-search.png) |

| Nearby Drivers | Driver Details 1 | Driver Details 2 |
|:---:|:---:|:---:|
| ![Nearby Drivers](screenshots/rider/rider-available-drivers.png) | ![Driver Details 1](screenshots/rider/rider-driver-info1.png) | ![Driver Details 2](screenshots/rider/rider-driver-info2.png) |

| Driver Details 3 | Ride Booking 1 | Ride Booking 2 |
|:---:|:---:|:---:|
| ![Driver Details 3](screenshots/rider/rider-driver-info3.png) | ![Ride Booking 1](screenshots/rider/rider-book-ride1.png) | ![Ride Booking 2](screenshots/rider/rider-book-ride2.png) |

| Ride Booking 3 | Ride Tracking 1 | Ride Tracking 2 |
|:---:|:---:|:---:|
| ![Ride Booking 3](screenshots/rider/rider-book-ride3.png) | ![Ride Tracking 1](screenshots/rider/rider-ride-tracking1.png) | ![Ride Tracking 2](screenshots/rider/rider-ride-tracking2.png) |

| Ride Receipt 1 | Ride Receipt 2 | |
|:---:|:---:|:---:|
| ![Ride Receipt 1](screenshots/rider/rider-ride-complete1.png) | ![Ride Receipt 2](screenshots/rider/rider-ride-complete2.png) | |

### Driver App

| Login 1 | Login 2 | Login 3 |
|:---:|:---:|:---:|
| ![Driver Login 1](screenshots/driver/driver-login1.png) | ![Driver Login 2](screenshots/driver/driver-login2.png) | ![Driver Login 3](screenshots/driver/driver-login3.png) |

| Registration | Home Screen | Incoming Ride Request |
|:---:|:---:|:---:|
| ![Driver Registration](screenshots/driver/driver-registration.png) | ![Driver Home](screenshots/driver/driver-home.png) | ![Ride Request](screenshots/driver/driver-request-ride.png) |

| Accepting Ride | Starting Ride 1 | Starting Ride 2 |
|:---:|:---:|:---:|
| ![Accepting Ride](screenshots/driver/driver-accept-ride.png) | ![Starting Ride 1](screenshots/driver/driver-start-ride1.png) | ![Starting Ride 2](screenshots/driver/driver-start-ride2.png) |

| Starting Ride 3 | Completing Ride 1 | Completing Ride 2 |
|:---:|:---:|:---:|
| ![Starting Ride 3](screenshots/driver/driver-start-ride3.png) | ![Completing Ride 1](screenshots/driver/driver-ride-complete1.png) | ![Completing Ride 2](screenshots/driver/driver-ride-complete2.png) |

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
├── RoadBuddy/              # Driver App
├── RoadBuddyRider/         # Rider App
├── screenshots/
│   ├── driver/             # Driver App screenshots
│   └── rider/              # Rider App screenshots
└── README.md
```

Each application is maintained as a separate Android project within this repository.

## Configuration

Firebase configuration files, API keys, and other credentials are not included in this repository.

To configure the applications for local use, add your own Firebase project configuration and a restricted Google Maps API key.
