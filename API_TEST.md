# API Testing Guide

## Test Backend APIs Directly

Open your browser console (F12) and run these commands to test if the backend APIs are working:

### 1. Test GET All Patients
```javascript
fetch('http://localhost:8080/api/patients')
  .then(r => r.json())
  .then(d => console.log('Patients:', d))
  .catch(e => console.error('Error:', e));
```

### 2. Test POST Create Patient
```javascript
fetch('http://localhost:8080/api/patients', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    name: 'Test Patient',
    gender: 'Male',
    age: 30,
    phone: '1234567890'
  })
})
  .then(r => r.json())
  .then(d => console.log('Created:', d))
  .catch(e => console.error('Error:', e));
```

### 3. Test GET All Doctors
```javascript
fetch('http://localhost:8080/api/doctors')
  .then(r => r.json())
  .then(d => console.log('Doctors:', d))
  .catch(e => console.error('Error:', e));
```

### 4. Test GET All Appointments
```javascript
fetch('http://localhost:8080/api/appointments')
  .then(r => r.json())
  .then(d => console.log('Appointments:', d))
  .catch(e => console.error('Error:', e));
```

## Check Network Tab

1. Open browser DevTools (F12)
2. Go to "Network" tab
3. Try to load patients page
4. Look for failed requests (red color)
5. Click on failed request to see:
   - Request URL
   - Status Code
   - Response

## Common Issues

### Issue 1: 404 Not Found
- Backend endpoint doesn't exist
- Check URL spelling

### Issue 2: 500 Internal Server Error
- Backend error
- Check backend console logs

### Issue 3: CORS Error
- Add CORS configuration (already done)
- Restart backend

### Issue 4: Network Error / Failed to fetch
- Backend not running
- Wrong port
- Firewall blocking

## What to Check

1. **Backend Console** - Any errors when API is called?
2. **Browser Console** - What's the exact error message?
3. **Network Tab** - What's the status code?
4. **Request URL** - Is it correct? Should be `http://localhost:8080/api/...`

## Share This Information

If still not working, share:
1. Browser console error message
2. Network tab status code
3. Backend console logs when you try to create/read data