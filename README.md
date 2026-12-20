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

The proprietary Uber Move font files are also excluded.

**Note:** The applications are not ready to run immediately after cloning because the required configuration files and fonts are not included.
