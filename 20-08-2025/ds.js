// Q1. Using new Date() — Current date and time

// 1. Program to display the current date and time
const currentDateTime = new Date();
console.log("Current Date and Time: " + currentDateTime);

// 2. Program to display the current date in DD/MM/YYYY format
const currentDate = new Date();
const formattedDate = `${currentDate.getDate().toString().padStart(2, '0')}/${(currentDate.getMonth() + 1).toString().padStart(2, '0')}/${currentDate.getFullYear()}`;
console.log("Current Date (DD/MM/YYYY): " + formattedDate);

// 3. Program to display the current time in HH:MM:SS format
const currentTime = new Date();
const formattedTime = `${currentTime.getHours().toString().padStart(2, '0')}:${currentTime.getMinutes().toString().padStart(2, '0')}:${currentTime.getSeconds().toString().padStart(2, '0')}`;
console.log("Current Time (HH:MM:SS): " + formattedTime);

// Q2. Using new Date(milliseconds)

// 1. Program to create a date 24 hours after the epoch (1 Jan 1970)
const dateAfter24Hours = new Date(24 * 60 * 60 * 1000); // 24 hours in milliseconds
console.log("Date 24 hours after epoch: " + dateAfter24Hours);

// 2. Program to create a date 1 billion milliseconds after epoch
const dateAfter1BillionMilliseconds = new Date(1000000000);
console.log("Date 1 billion milliseconds after epoch: " + dateAfter1BillionMilliseconds);

// 3. Program to convert a specific number of milliseconds into a readable date
const specificDate = new Date(1654684800000); // Some example milliseconds
console.log("Specific Date (from milliseconds): " + specificDate);

// Q3. Using new Date(dateString)

// 1. Program to create a date object from "2025-08-12" and display it
const specificDateStr = new Date("2025-08-12");
console.log("Date from string '2025-08-12': " + specificDateStr);

// 2. Program to parse a date string "August 15, 2025 10:00:00" and display it
const parsedDateStr = new Date("August 15, 2025 10:00:00");
console.log("Parsed Date (August 15, 2025 10:00:00): " + parsedDateStr);

// 3. Program to accept a date string from the user and check the day of the week
const userDateStr = prompt("Enter a date (e.g., '2025-08-12'):");
const userDate = new Date(userDateStr);
const daysOfWeek = ["Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"];
console.log("Day of the week: " + daysOfWeek[userDate.getDay()]);

// Q4. Using new Date(year, month, day, hours, minutes, seconds, ms)

// 1. Program to create a date object for 15 August 2025, 9:30 AM and display it
const customDate = new Date(2025, 7, 15, 9, 30); // Month is 0-indexed
console.log("Custom Date (15 August 2025, 9:30 AM): " + customDate);

// 2. Program to display the day of the week for 1 January 2050
const newYear2050 = new Date(2050, 0, 1); // January 1, 2050
console.log("Day of the week for 1 January 2050: " + daysOfWeek[newYear2050.getDay()]);

// 3. Program to compare a custom date with the current date and say which is earlier
const customComparisonDate = new Date(2025, 7, 15);
if (customComparisonDate < currentDate) {
  console.log("The custom date is earlier than the current date.");
} else {
  console.log("The custom date is later than the current date.");
}

// Q1. Arrow functions in JavaScript

// 1. Add two numbers
const add = (a, b) => a + b;
console.log("Add 3 + 5: " + add(3, 5));

// 2. Find the square of a number
const square = num => num * num;
console.log("Square of 4: " + square(4));

// 3. Check if a number is even
const isEven = num => num % 2 === 0;
console.log("Is 4 even? " + isEven(4));

// 4. Find the maximum of two numbers
const max = (a, b) => a > b ? a : b;
console.log("Max of 5 and 8: " + max(5, 8));

// 5. Reverse a string
const reverseString = str => str.split('').reverse().join('');
console.log("Reverse of 'hello': " + reverseString("hello"));

// 6. Calculate factorial of a number
const factorial = num => num === 0 ? 1 : num * factorial(num - 1);
console.log("Factorial of 5: " + factorial(5));

// 7. Find sum of all elements in an array
const sumArray = arr => arr.reduce((acc, curr) => acc + curr, 0);
console.log("Sum of [1, 2, 3, 4]: " + sumArray([1, 2, 3, 4]));

// 8. Convert Celsius to Fahrenheit
const celsiusToFahrenheit = celsius => (celsius * 9/5) + 32;
console.log("Convert 25°C to Fahrenheit: " + celsiusToFahrenheit(25));

// 9. Check if a string is a palindrome
const isPalindrome = str => str === str.split('').reverse().join('');
console.log("Is 'racecar' a palindrome? " + isPalindrome("racecar"));

// Q2. Array Destructuring Programs

// 1. Destructure an array into variables
const arr = [1, 2, 3];
const [a, b, c] = arr;
console.log("Array destructuring: " + a + ", " + b + ", " + c);

// 2. Swap two variables using array destructuring
let x = 10, y = 20;
[x, y] = [y, x];
console.log("Swapped values: x = " + x + ", y = " + y);

// 3. Extract elements after a certain index using rest operator
const [first, ...rest] = arr;
console.log("First element: " + first + ", Rest elements: " + rest);

// Q3. Object Destructuring Programs

// 1. Destructure an object into variables
const person = { name: "John", age: 30, city: "New York" };
const { name, age, city } = person;
console.log("Object destructuring: " + name + ", " + age + ", " + city);

// 2. Destructure with variable renaming
const { name: personName, age: personAge, city: personCity } = person;
console.log("Renamed variables: " + personName + ", " + personAge + ", " + personCity);

// 3. Destructure with default values
const { name: userName = "Default", country = "USA" } = { name: "Alice" };
console.log("Destructuring with default values: " + userName + ", " + country);
