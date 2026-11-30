<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>    
</head>

<body>
    <h1>Thanks for joining our email list</h1>

    <p>Here is the information that you entered:</p>
    <label>Email:</label>
    <span>${user.email}</span><br>
    <label>First Name:</label>
    <span>${user.firstName}</span><br>
    <label>Last Name:</label>
    <span>${user.lastName}</span><br>

    <p>Added to our list on ${currentDate}.</p>
    <h2> On our list:</h2>
    <table>
        <tr>
            <th></th>
            <th>Email address</th>
            <th>First name</th>
            <th>Last name</th>
        </tr>
        <tr>
            <td>First on our list</td>
            <td>${users[0].email}</td>
            <td>${users[0].firstName}</td>
            <td>${users[0].lastName}</td>
        </tr>
        <tr>
            <td>Second on our list</td>
            <td>${users[1].email}</td>
            <td>${users[1].firstName}</td>
            <td>${users[1].lastName}</td>
        </tr>
    </table>
    <p>For customer service, contact ${initParam.custServEmail}.</p>
    <p>To enter another email address, click on the Back button in your browser or the Return button shown below.</p>

    <form action="" method="get">
        <input type="hidden" name="action" value="join">
        <input type="submit" value="Return">
    </form>
        
</body>
</html>