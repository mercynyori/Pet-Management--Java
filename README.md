# Pet Management System (Java Swing GUI)

This is a program that the user uses to mange the pets
profile, food, vaccination, medication and appointments and the 
users own profile. The user can have multiple pets.

## How to Run on IntelliJ IDEA 
1. Create a new Java project (Java 14 and above).
2. Copy ALL the `.java` files from `src/` into your project's `src` folder.
3. Open `Main.java` and click the green arrow next to `main`.
4. The "Pet Management System" window opens.

## The GUI Look
- **Top left:** User Profiles
- **Top middle:** Pet Profiles (dropdown to switch pets, Add Pet / Remove Pet)
- **Top right:** Upcoming Reminders next 7 days  together with "Send SMS + Email" button
- **Bottom tabs:** Vaccinations, Medications, Appointments, Food all about the pet.

## Classes that i used for the management system

### Model
| Class | What it is |
|---|---|
| `User` | The use's : name, email address, phone_number, owned pets |
| `Pet` | a pet : profile(breed, type, age) and the food, vaccination, medications and appointments |
| `Services` | Abstract class and parent class to vaccination, medications and appointments |
| `Vaccination` |  adds the vet and vaccinations |
| `Medication` |  adds frequency and medications |
| `Appointments` |  adds time and venue of appointments |
| `Food` | food and allergies of the pet |
| `Notifications` | Interface for sending sms/emails |
| `SMS` |prints the text message to the console |
| `Email` | prints the email to the console |

### The GUI 
| Class | What it does |
|---|---|
| `Main` | creates sample data owner and 2 pets and opens GUI |
| `MainFrame` | window arranges the panels and refills when the smth changes |
| `UserPanel` | user box |
| `PetPanel` | add / remove pet profile  |
| `ServicesPanel` | Upcoming reminders and SMS and Email |
| `VaccinationPanel` | Vaccinations box |
| `MedicationPanel` | Medications box |
| `AppointmentsPanel` | Appointments box |
| `FoodPanel` | Food box |
| `FormDialog` | Pop-up forms error messages |

## The concepts that I used
- Inheritance and abstract classes - services and vaccination, medications, appointments
- Interface and implementation - Notification, SMS, Email
- Polymorphism -  Pet.getAllServices() returns every kind of Services in a list
- Encapsulation  - private fields, getters / setters)
- Exception handling - try, catch
- Java Swing - JPanel and JFrame

## Nice to know
- Dates are typed as YYYY-MM-DD
- SMS and email are simulated only prints on the console.
