Overview
This project is developed as a final assignment for the NIT3213 Android Application Development, focusing on the API handle, dependency injection, and MVVM architecture.

The app includes 3 screens:
Logging screen: User puts their username and password
Dashboard screen: User reads the result from the API
Detail: Move information into the new fragment

API detail:
API using this project is:https://nit3213api.onrender.com/
Request login for API
POST /footscray/auth
The body has a raw section:
{
"username: "Enter your first name"
"password": "Enter your password"
}
Response will be:
{
"keypass": "keypass"
}

Dashboard endpoint:
GET /dashboard/{keypass}
Response
{
	Entities :[
		{
			...
		}
	],
	"entityTotal": Int
}

Tech stack:
Language: Kotlin
Architecture: MVVM
Dependence injection: Hilt
Networking: Retrofit2 + OkHttp
Asynchronous Tasks: Kotlin Coroutines
UI Components: RecyclerView, ViewBinding
Testing: JUnit4, MockK, kotlinx-coroutines-test

Test part:
RepositoryTest.kt
LoginViewModelTest.kt
DashBoardViewModelTest.kt

Author
Name: thanh hoang nguyen
Student ID: s8100514
Unit: NIT3213 Android Application Development
