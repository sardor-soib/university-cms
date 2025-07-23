# University_Cms - User Stories

## Teacher User Stories

### Viewing Own Schedule

**Given** user is logged on as Teacher  
- User can see and navigate to the `My Schedule` menu  
- User can set a day using the date/range filter  
- After setting a date, user can select the schedule duration: Day or Month  
- User should see own Teacher schedule according to the selected date/range filter  
- User can view detailed information for each `TimeSlot` (e.g., room, activity type)

## Student User Stories

### Viewing Own Schedule

**Given** user is logged on as Student  
- User can see and navigate to the `My Schedule` menu  
- User can set a day using the date/range filter  
- After setting a date, user can select the schedule duration: Day or Month  
- User should see own Student schedule according to the selected date/range filter  
- User can view detailed information for each `TimeSlot` (e.g., room, activity type)

## Admin User Stories

### Managing Schedules and Assignments

**Given** user is logged on as Admin  
- User can access the `Manage Schedule` menu  
- User can create a new Schedule and assign it to a Teacher or Student  
- User can add, edit, or delete `TimeSlots` for any Schedule  
- User can view all created schedules, including filters by role or course  

## Scheduler System Stories

- The system allows users (Teacher, Student) to retrieve their schedules via the `Get` interface  
- The system allows Admin to create or modify schedules via the `Manage` interface  
- Each `TimeSlot` has an associated activity type (Lecture, Seminar, Lab, Exam, Free-slot) that is visible to users  

---

*End of user stories.*