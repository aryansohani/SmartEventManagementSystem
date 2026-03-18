<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>

<html>
<head>
    <title>Add Event</title>

```
<style>
    body {
        font-family: 'Segoe UI', sans-serif;
        background: #f4f4f4;
        padding: 40px;
    }

    .form-container {
        max-width: 500px;
        margin: auto;
        background: white;
        padding: 30px;
        border-radius: 12px;
        box-shadow: 0 5px 15px rgba(0,0,0,0.1);
    }

    h2 {
        text-align: center;
        margin-bottom: 20px;
    }

    input {
        width: 100%;
        padding: 10px;
        margin: 10px 0;
        border-radius: 5px;
        border: 1px solid #ccc;
    }

    button {
        width: 100%;
        padding: 10px;
        background: #8E2DE2;
        color: white;
        border: none;
        border-radius: 5px;
        font-size: 16px;
        cursor: pointer;
    }

    button:hover {
        background: #4A00E0;
    }
</style>
```

</head>

<body>

<div class="form-container">

<h2>Add New Event 🎉</h2>

<form action="AddEventServlet" method="post">

```
<input type="text" name="title" placeholder="Event Title" required>

<input type="text" name="description" placeholder="Description" required>

<input type="date" name="date" required>

<input type="text" name="location" placeholder="Location" required>

<input type="text" name="image" placeholder="Image Path (e.g. images/event5.jpg)" required>

<input type="number" name="seats" placeholder="Total Seats" required>

<button type="submit">Add Event</button>
```

</form>

</div>

</body>
</html>
