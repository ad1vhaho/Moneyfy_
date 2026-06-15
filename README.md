# Moneyfy Budget Tracker - Final POE

Moneyfy is an Android budget tracking app created for the final POE. The app helps users record expenses, organise spending by category, set monthly budget goals, view reports, and track progress visually.

## Main Features

- User sign up and login.
- Dashboard showing total spending.
- Add expenses with amount, date, start time, end time, description, category and optional image attachment.
- Create and view spending categories.
- View all recorded expenses.
- Set minimum and maximum monthly budget goals.
- View a report for a selected date period.
- Graph showing amount spent per category.
- Graph includes minimum and maximum budget goal lines.
- Visual progress bar showing how close the user is to the maximum budget.
- Gamification badges for consistent logging and staying within budget.

## Two Custom Features

### 1. Smart Spending Tips
The app shows spending tips on the dashboard and report screen. The tip changes depending on how close the user is to the maximum budget.

### 2. Achievement Badges
The app rewards users with badges such as Budget Starter, Consistent Logger and Budget Master. This adds gamification and motivates users to log expenses regularly.

## Final POE Requirements Covered

| Requirement | Included |
|---|---|
| Event handling | Yes - buttons, date pickers, time pickers and image picker |
| Activities | Yes - welcome, login, signup, dashboard, categories, expenses, budget goals and reports |
| Gamification | Yes - badges and rewards |
| Graph per category | Yes - custom bar chart by selected period |
| Minimum and maximum goals on graph | Yes - goal lines are shown on the graph |
| Visual budget tracking | Yes - progress bars and budget status messages |
| Own features | Yes - spending tips and achievement badges |
| Image assets and app icon | Yes - Moneyfy logo vector is used as the app icon |
| GitHub Actions | Yes - workflow file included |
| Automated testing | Yes - unit tests for budget calculation logic |

## How to Run the App

1. Open the project in Android Studio.
2. Let Gradle sync fully.
3. Connect a real Android phone using USB debugging.
4. Select the physical phone as the run device.
5. Click Run.
6. Use the app by creating an account, setting budget goals, adding expenses and opening the report screen.

## Additional Features

### 1. Smart Spending Tips
The application analyses the user's spending behaviour and provides helpful financial advice based on budget usage and spending patterns.

### 2. Achievement Badge System
The application includes gamification through achievement badges:
- Budget Starter
- Consistent Logger
- Budget Master

Users earn badges by consistently recording expenses and staying within their budget goals.

## GitHub Actions

The project includes `.github/workflows/android-build.yml`. This workflow runs unit tests and builds the debug APK when code is pushed to GitHub.

## Notes

This app uses Room for local data storage and Kotlin for Android development. It is designed to be simple, user-friendly and aligned with the final POE rubric.


## Latest fixes implemented

### User-specific data privacy
Each logged-in user now has a saved `userId`. Categories, expenses, budget goals, dashboard totals, expense lists, and reports are filtered using that logged-in user's `userId`. This prevents a new user from seeing another user's saved information.

### Graph minimum and maximum goal lines
The report graph now displays visible minimum and maximum budget goal lines with actual Rand values, for example `Min: R500` and `Max: R2000`.
