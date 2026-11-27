# Hanvika Mobile Services — Android starter app

This is a first Android Studio project for a customer repair-booking app.

## Included
- Android and iPhone selection
- Repair service selection
- Customer name, phone, area/PIN and issue fields
- Pickup/delivery or shop-visit selection
- Distance bands with estimated delivery windows:
  - 0–5 km: 2–3 days
  - 5–15 km: 3–4 days
  - Above 15 km: 4–5 days or confirmation
- Advance or full-payment selection
- Estimated total, advance and remaining balance display
- Booking summary preview

## Important limitations
This is a starter app, not a live production service:
- It does not yet save bookings to an online database or send them to the shop.
- It does not calculate distance automatically; the distance band is selected manually.
- UPI / Google Pay / PhonePe payment collection is not connected.
- No customer login, admin dashboard, WhatsApp notifications, map, or delivery tracking is connected.
- Delivery estimates are provisional and should be confirmed after checking repair complexity and spare-parts availability.

## Build an APK
1. Install Android Studio on a computer.
2. Open this project folder in Android Studio.
3. Allow Gradle sync and install any prompted Android SDK components.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. For a public release, configure app signing and connect a backend and payment provider first.

Package name: `com.hanvika.mobileservices`
App version: `1.0`
