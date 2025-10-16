# Supabase Integration Setup Guide

## Overview
This guide explains how to use the Supabase integration that has been set up in your GoldemTime Android app.

## What's Been Added

### 1. Dependencies
- Added Supabase BOM (3.0.0) to manage versions
- Added PostgREST client for database operations
- Added Auth client for user authentication
- Added Realtime client for real-time updates
- Added Storage client for file storage
- Added Ktor Android client for HTTP requests

### 2. Supabase Client Configuration
- **File**: `app/src/main/java/com/goldemtime/app/data/supabase/SupabaseClient.kt`
- **Purpose**: Centralized Supabase client with your credentials
- **Features**: Configured with PostgREST, Auth, Realtime, and Storage

### 3. Data Models
Created Supabase-compatible data models in `app/src/main/java/com/goldemtime/app/data/supabase/models/`:
- `User.kt` - User data model
- `Habit.kt` - Habit tracking model
- `AppUsage.kt` - App usage statistics model
- `BlockSchedule.kt` - App blocking schedule model

### 4. Repository Classes
Created repository classes in `app/src/main/java/com/goldemtime/app/data/supabase/repository/`:
- `SupabaseUserRepository.kt` - User operations
- `SupabaseHabitRepository.kt` - Habit operations
- `SupabaseAppUsageRepository.kt` - App usage operations
- `SupabaseBlockScheduleRepository.kt` - Block schedule operations

### 5. Dependency Injection
- **File**: `app/src/main/java/com/goldemtime/app/di/SupabaseModule.kt`
- **Purpose**: Provides Supabase dependencies to your app using Hilt

### 6. Data Conversion Utilities
- **File**: `app/src/main/java/com/goldemtime/app/data/supabase/utils/DataConverter.kt`
- **Purpose**: Converts between Room entities and Supabase models

### 7. Example Usage
- **Screen**: `app/src/main/java/com/goldemtime/app/ui/screens/SupabaseTestScreen.kt`
- **ViewModel**: `app/src/main/java/com/goldemtime/app/ui/viewmodel/SupabaseTestViewModel.kt`
- **Service**: `app/src/main/java/com/goldemtime/app/data/supabase/SupabaseService.kt`

## Database Schema Requirements

To use this integration, you need to create the following tables in your Supabase database:

### Users Table
```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    name TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    age INTEGER,
    goals TEXT,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    is_active BOOLEAN DEFAULT true
);
```

### Habits Table
```sql
CREATE TABLE habits (
    id BIGSERIAL PRIMARY KEY,
    title TEXT NOT NULL,
    description TEXT,
    category TEXT NOT NULL,
    day_of_week INTEGER NOT NULL CHECK (day_of_week >= 1 AND day_of_week <= 7),
    is_completed BOOLEAN DEFAULT false,
    completed_date DATE,
    user_id BIGINT REFERENCES users(id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ DEFAULT NOW()
);
```

### App Usage Table
```sql
CREATE TABLE app_usage (
    id BIGSERIAL PRIMARY KEY,
    package_name TEXT NOT NULL,
    app_name TEXT NOT NULL,
    timestamp BIGINT NOT NULL,
    date DATE NOT NULL,
    access_count INTEGER DEFAULT 1,
    user_id BIGINT REFERENCES users(id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ DEFAULT NOW()
);
```

### Block Schedule Table
```sql
CREATE TABLE block_schedule (
    id BIGSERIAL PRIMARY KEY,
    package_name TEXT NOT NULL,
    is_enabled BOOLEAN DEFAULT true,
    monday_start TIME,
    monday_end TIME,
    tuesday_start TIME,
    tuesday_end TIME,
    wednesday_start TIME,
    wednesday_end TIME,
    thursday_start TIME,
    thursday_end TIME,
    friday_start TIME,
    friday_end TIME,
    saturday_start TIME,
    saturday_end TIME,
    sunday_start TIME,
    sunday_end TIME,
    user_id BIGINT REFERENCES users(id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ DEFAULT NOW()
);
```

## How to Use

### 1. Basic Usage Example
```kotlin
@Inject
lateinit var supabaseService: SupabaseService

// Create a user
val result = supabaseService.createUser("John Doe", "john@example.com")
if (result.isSuccess) {
    val user = result.getOrNull()
    // Handle success
} else {
    val error = result.exceptionOrNull()
    // Handle error
}
```

### 2. Using Repositories Directly
```kotlin
@Inject
lateinit var userRepository: SupabaseUserRepository

// Get user by email
val result = userRepository.getUserByEmail("user@example.com")
```

### 3. Using the Test Screen
Add the `SupabaseTestScreen` to your navigation to test the connection and basic operations.

## Security Notes

1. **API Key**: The current setup uses the anon key, which is safe for client-side use
2. **Row Level Security**: Consider enabling RLS in Supabase for additional security
3. **Authentication**: The Auth client is configured but not implemented yet

## Next Steps

1. **Create Database Tables**: Run the SQL scripts above in your Supabase dashboard
2. **Test Connection**: Use the `SupabaseTestScreen` to verify everything works
3. **Implement Authentication**: Add user login/signup functionality
4. **Enable RLS**: Set up Row Level Security policies in Supabase
5. **Add Offline Support**: Implement local-first architecture with sync capabilities

## Troubleshooting

### Common Issues:
1. **Network Permission**: Ensure your app has internet permission
2. **API Key**: Verify your Supabase URL and API key are correct
3. **Database Schema**: Make sure all required tables exist
4. **CORS**: Supabase handles CORS automatically, but check if you have any custom configurations

### Testing:
- Use the `SupabaseTestScreen` to test basic operations
- Check the Supabase dashboard for real-time logs
- Use Android Studio's network inspector to debug API calls

## Support

If you encounter any issues:
1. Check the Supabase dashboard for error logs
2. Verify your database schema matches the requirements
3. Test with the provided example screen
4. Check Android Studio's logcat for detailed error messages
