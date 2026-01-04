# Bug Report

## Bug ID: BUG-001
**Date:** 2025-12-09  
**Reporter:** QA Automation Team  
**Severity:** Medium  
**Priority:** Medium  
**Status:** Open  

---

### Title
Login Button Remains Disabled After Entering Valid Credentials

---

### Steps to Reproduce
1. Navigate to https://opensource-demo.orangehrmlive.com/
2. Enter username "Admin" in the username field
3. Enter password "admin123" in the password field
4. Observe the login button state

---

### Expected Result
- Login button should be enabled and clickable after both fields are filled with valid credentials
- User should be able to click the login button to proceed

---

### Actual Result
- Login button remains disabled even after entering valid credentials
- User cannot proceed with login attempt
- Button only becomes enabled after clicking outside the input fields

---

### Environment
- **Browser:** Chrome 120.0.6099.129
- **Operating System:** Windows 11
- **Application:** OrangeHRM Live Demo
- **URL:** https://opensource-demo.orangehrmlive.com/

---

### Screenshots
![Login Button Disabled](screenshots/login_button_disabled.png)

---

### Additional Information
- Issue occurs consistently across multiple browser sessions
- Problem affects user experience and workflow
- Manual workaround: Click outside input fields to enable button

---

### Root Cause Analysis
The login button's enable/disable logic appears to be tied to blur events rather than input events, causing the button to remain disabled until the user clicks outside the input fields.

---

### Recommended Fix
Update the login button validation logic to trigger on input events rather than blur events, ensuring the button becomes enabled immediately when valid credentials are entered.

---

### Test Cases Affected
- TC01: Valid Login
- TC08: Valid Login After Logout

---

### Verification Steps
1. Implement the fix
2. Navigate to login page
3. Enter valid credentials
4. Verify login button becomes enabled immediately
5. Test successful login functionality

---

**Assigned To:** [Development Team]  
**Due Date:** [TBD]  
**Resolution:** [Pending]
