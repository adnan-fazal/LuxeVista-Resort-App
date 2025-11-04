# 🏨 LuxeVista Resort App

**A comprehensive Android application for luxury resort management and guest services**

## 📱 Overview

LuxeVista is a modern Android application designed to streamline resort operations and enhance guest experiences at luxury resorts. Built with Java and Android SDK, it provides a complete digital solution for resort booking, service management, and guest interactions.

## ✨ Key Features

### 🔐 **Authentication System**
- **User Registration**: Secure account creation with personal details validation
- **Login Management**: Streamlined authentication with session handling
- **User Profiles**: Personalized guest information management

### 🛏️ **Room Management**
- **Room Booking**: Browse and book available resort rooms
- **Room Listings**: View detailed room information and amenities
- **Booking History**: Track all booked rooms and reservations
- **Real-time Availability**: Check room status and availability

### 🌟 **Premium Services**
- **Spa Services**: Book luxury spa treatments and wellness services
- **Concierge Services**: Access to premium resort amenities and services
- **Service Booking**: Schedule various resort activities and experiences

### 📊 **Guest Dashboard**
- **Centralized Hub**: Overview of all bookings and services
- **Quick Access**: Easy navigation to all app features
- **Personalized Experience**: Customized dashboard based on user preferences

## 🏗️ Technical Architecture

### **Development Stack**
- **Platform**: Android (API Level 24-35)
- **Language**: Java
- **Build Tool**: Gradle with Kotlin DSL
- **Database**: SQLite with custom DatabaseHelper
- **UI Framework**: Android Views with Material Design

### **Project Structure**
app/
├── src/main/java/com/example/luxevista/
│ ├── MainActivity.java # App entry point
│ ├── LoginActivity.java # Authentication
│ ├── RegisterActivity.java # User registration
│ ├── DashboardActivity.java # Main user dashboard
│ ├── HomeActivity.java # Home screen
│ ├── RoomListActivity.java # Room browsing
│ ├── BookedRoomsActivity.java # Booking management
│ ├── ServiceBookingActivity.java # Service reservations
│ ├── SpaBookingActivity.java # Spa appointments
│ ├── DatabaseHelper.java # SQLite operations
│ ├── Room.java # Room data model
│ └── RoomAdapter.java # RecyclerView adapter
└── res/ # Resources and layouts

text

## 🚀 Getting Started

### **Prerequisites**
- Android Studio Arctic Fox or later
- Android SDK (API 24+)
- Java Development Kit (JDK 11+)

### **Installation**
1. **Clone the repository**
git clone https://github.com/adnan-fazal/LuxeVista-Resort-App.git

text

2. **Open in Android Studio**
- Launch Android Studio
- Select "Open an existing project"
- Navigate to the cloned directory

3. **Build the project**
./gradlew build

text

4. **Run the application**
- Connect an Android device or start an emulator
- Click "Run" in Android Studio

## 📋 App Configuration

### **Build Details**
- **Target SDK**: 35 (Android 15)
- **Minimum SDK**: 24 (Android 7.0)
- **Version**: 1.0
- **Package**: com.example.luxevista

### **Dependencies**
- AndroidX AppCompat
- Material Design Components
- ConstraintLayout
- JUnit (Testing)
- Espresso (UI Testing)

## 💾 Database Schema

The app uses SQLite database with the following key entities:
- **Users**: Guest account information and authentication
- **Rooms**: Room details, pricing, and availability
- **Bookings**: Reservation records and guest assignments
- **Services**: Available resort services and amenities

## 🎨 User Interface

- **Material Design**: Modern, intuitive interface following Google's design guidelines
- **Responsive Layout**: Optimized for various Android screen sizes
- **Smooth Navigation**: Seamless transitions between app sections
- **Custom Launcher Icon**: Professional branding with resort-themed icon

## 🔧 Key Components

### **Activities**
- **LoginActivity**: Entry point with authentication
- **DashboardActivity**: Central navigation hub
- **RoomListActivity**: Room browsing and selection
- **BookedRoomsActivity**: Reservation management
- **ServiceBookingActivity**: Service scheduling
- **SpaBookingActivity**: Spa appointment booking

### **Data Management**
- **DatabaseHelper**: SQLite database operations
- **Room Model**: Room data structure
- **RoomAdapter**: Efficient list display with RecyclerView

## 📱 Supported Platforms

- **Android 7.0 (API 24)** and above
- **Phone and Tablet** compatibility
- **Portrait and Landscape** orientations

## 🤝 Contributing

We welcome contributions to enhance LuxeVista Resort App! Please feel free to submit issues, feature requests, or pull requests.

## 📄 License

This project is available for educational and development purposes.

---

**Built with ❤️ for luxury resort management**
