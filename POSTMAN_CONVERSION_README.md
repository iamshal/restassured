# REST Assured to Postman Conversion

This directory contains Postman collections converted from the REST Assured test scripts for the Restful Booker API.

## Files Created

1. **RestfulBooker_Postman_Collection.json** - Main Postman collection with all API requests
2. **RestfulBooker_Environment.json** - Postman environment file with variables
3. **POSTMAN_CONVERSION_README.md** - This documentation file

## How to Import into Postman

### Step 1: Import the Collection
1. Open Postman
2. Click "Import" button
3. Select "RestfulBooker_Postman_Collection.json" file
4. Click "Import"

### Step 2: Import the Environment
1. In Postman, click the gear icon (⚙️) in the top right
2. Click "Import"
3. Select "RestfulBooker_Environment.json" file
4. Click "Import"
5. Select the "RestfulBooker Environment" from the environment dropdown

## Collection Structure

The collection is organized into two main folders:

### 1. Health Check
- **Health Check - Ping**: Basic connectivity test
- **Headers and Cookies Test**: Test with custom headers and cookies

### 2. Booking Management
- **Create Booking**: Create a new booking (stores bookingId automatically)
- **Create Booking with POJO**: Alternative create booking with different data
- **Get Booking**: Retrieve a specific booking by ID
- **Get Booking (XML)**: Get booking in XML format
- **Get All Booking IDs**: Get all booking IDs without filters
- **Get Booking IDs with Filter**: Get booking IDs with firstname/lastname filters
- **Update Booking**: Full update of an existing booking
- **Partial Update Booking**: Partial update of specific fields only
- **Delete Booking**: Delete an existing booking

## Test Scripts and Assertions

Each request includes comprehensive test scripts that replicate the REST Assured assertions:

### Status Code Validations
- All requests verify the expected HTTP status codes
- Health check expects 201
- CRUD operations expect 200
- Delete operation expects 201

### Response Field Validations
- **Create Booking**: Validates all returned booking fields
- **Get Booking**: Verifies booking data matches expected values
- **Update Operations**: Confirms updated fields and unchanged fields
- **Delete Operation**: Verifies booking is actually deleted

### Automatic Variable Management
- Booking IDs are automatically stored in environment variables
- Authentication token is automatically generated
- Variables are used across related requests

## Environment Variables

| Variable | Description | Auto-Generated |
|----------|-------------|----------------|
| `baseUrl` | API base URL | No |
| `bookingId` | ID of created booking | Yes |
| `bookingIdOlga` | ID of Olga's booking | Yes |
| `authToken` | Base64 encoded auth token | Yes |

## Running the Tests

### Individual Request Testing
1. Select any request from the collection
2. Click "Send"
3. Check the "Test Results" tab for assertion results

### Collection Runner
1. Click on the collection name
2. Click "Run" button
3. Select the "RestfulBooker Environment"
4. Click "Run RestfulBooker API Tests"

### Newman (Command Line)
```bash
# Install Newman globally
npm install -g newman

# Run the collection
newman run RestfulBooker_Postman_Collection.json -e RestfulBooker_Environment.json
```

## Key Differences from REST Assured

### 1. Test Organization
- **REST Assured**: Tests organized in Java classes by functionality
- **Postman**: Tests organized in folders by API operation type

### 2. Assertion Syntax
- **REST Assured**: Java assertions with TestNG/SoftAssert
- **Postman**: JavaScript assertions using pm.test() and pm.expect()

### 3. Data Management
- **REST Assured**: POJOs and JSON objects in code
- **Postman**: JSON in request body with environment variables

### 4. Authentication
- **REST Assured**: Basic auth in code
- **Postman**: Pre-request script generates auth token automatically

## Test Data

The collection uses the same test data as the original REST Assured scripts:

### Default Booking Data
```json
{
    "firstname": "Dmitry",
    "lastname": "Shyshkin", 
    "totalprice": 150,
    "depositpaid": false,
    "bookingdates": {
        "checkin": "2020-03-25",
        "checkout": "2020-03-27"
    },
    "additionalneeds": "Baby crib"
}
```

### Alternative Booking Data (POJO equivalent)
```json
{
    "firstname": "Olga",
    "lastname": "Shyshkin",
    "totalprice": 200,
    "depositpaid": false,
    "bookingdates": {
        "checkin": "2020-03-25", 
        "checkout": "2020-03-27"
    },
    "additionalneeds": "Baby crib"
}
```

## Troubleshooting

### Common Issues

1. **Environment not selected**: Make sure "RestfulBooker Environment" is selected in the environment dropdown
2. **Booking ID not found**: Run "Create Booking" first to generate a booking ID
3. **Authentication errors**: The auth token is auto-generated, but ensure the environment is loaded
4. **404 errors**: Some booking IDs may not exist - create a new booking first

### Debug Tips

1. Check the "Console" tab in Postman for detailed logs
2. Use the "Pre-request Script" tab to debug variable generation
3. Verify environment variables in the environment settings
4. Check the "Test Results" tab for specific assertion failures

## Original REST Assured Test Classes Converted

- ✅ `CreateBookingTests.java` → Create Booking requests
- ✅ `GetBookingTests.java` → Get Booking requests  
- ✅ `GetBookingIdsTests.java` → Get All Booking IDs requests
- ✅ `UpdateBookingTests.java` → Update Booking request
- ✅ `PartialUpdateBookingTests.java` → Partial Update request
- ✅ `DeleteBookingTests.java` → Delete Booking request
- ✅ `HealthCheckTest.java` → Health Check requests
- ✅ `BaseTest.java` → Environment setup and common functionality

All test cases have been successfully converted with equivalent assertions and functionality.
