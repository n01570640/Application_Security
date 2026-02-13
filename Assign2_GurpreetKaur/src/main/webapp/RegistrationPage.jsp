<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registration Page</title>
    <style>
        /* Background color for the page */
        body {
            background-color: #f5f0ff;
            font-family: Arial, sans-serif;
            padding: 20px;
        }
        /* Container styling */
        div {
            max-width: 600px;
            margin: 0 auto;
        }
        /* Heading styling */
        h1 {
            color: #6a0dad;
            text-align: center;
        }
        /* Success message styling */
        h2.success {
            color: green;
            text-align: center;
        }
        /* Table styling*/
        table {
            width: 100%;
            background-color: white;
            border: 2px solid #9370db;
        }
        /* Table cells */
        td {
            padding: 12px;
            border: none;
        }
        /* First column (labels) styling */
        td:first-child {
            background-color: #e6d9f5;
            font-weight: bold;
            width: 150px;
        }
        /* Default input styling - purple border */
        input[type="text"],
        input[type="password"],
        input[type="email"] {
            width: 100%;
            padding: 8px;
            font-size: 14px;
            font-family: Arial, sans-serif;
            border: 2px solid #9370db;
            box-sizing: border-box;
        }
        /* Only show red for invalid AFTER user has touched the field */
        input:invalid:not(:focus):not(:placeholder-shown) {
            border-color: #d32f2f;
            background-color: #ffebee;
        }
        /* Only show green for valid AFTER user has typed */
        input:valid:not(:placeholder-shown) {
            border-color: #388e3c;
        }
        /* When focused, show purple border */
        input:focus {
            border-color: #6a0dad;
            outline: none;
        }
        input[type="submit"] {
            background-color: #6a0dad;
            color: white;
            padding: 10px 30px;
            font-size: 16px;
            font-family: Arial, sans-serif;
            border: none;
            cursor: pointer;
            margin-top: 15px;
        }
        input[type="submit"]:hover {
            background-color: #8a2be2;
        }
        .hint {
            color: #666;
            font-size: 12px;
            font-style: italic;
            text-align: center;
            margin-bottom: 20px;
        }
        /* Error message styling */
        td.error {
            color: red;
            font-size: 13px;
        }
    </style>
</head>
<body>

<div>
    <h1>Registration Page</h1>

    <!-- Success Message -->
    <% if (request.getAttribute("successMessage") != null) { %>
    <h2 class="success"><%= request.getAttribute("successMessage") %></h2>
    <% } %>

    <!-- Simple hint -->
    <p class="hint">&#128161; Hover over input fields for detailed requirements</p>

    <!-- Registration Form -->
    <form action="<%=request.getContextPath()%>/register" method="post">
        <table>
            <!-- Username Field -->
            <tr>
                <td>Username</td>
                <td>
                    <input type="text" name="username"
                           required
                           maxlength="10"
                           placeholder="Max 10 characters"
                           title="Username: Cannot be blank and have maximum 10 characters"
                           value="<%= request.getAttribute("username") != null ? request.getAttribute("username") : ""%>"/>
                </td>
            </tr>

            <!-- Password Field -->
            <tr>
                <td>Password</td>
                <td>
                    <input type="password" name="password"
                           required
                           maxlength="10"
                           pattern="[a-zA-Z0-9$_]+"
                           placeholder="Only: a-z, 0-9, $, _"
                           title="Password: Max 10 chars, only letters, digits, $ and _"
                           value="<%= request.getAttribute("password") != null ? request.getAttribute("password") : ""%>"/>
                </td>
            </tr>

            <!-- Retype Password Field   -->
            <tr>
                <td>Retype Password</td>
                <td>
                    <input type="password" name="retypePassword"
                           required
                           maxlength="10"
                           placeholder="Retype password"
                           title="Retype Password: Must match password field"
                           value="<%= request.getAttribute("retypePassword") != null ? request.getAttribute("retypePassword") : ""%>"/>
                </td>
                <td class="error">
                    <%= request.getAttribute("retypePasswordError") != null ? request.getAttribute("retypePasswordError") : ""%>
                </td>
            </tr>

            <!--   Mobile Number Field   -->
            <tr>
                <td>Mobile Number</td>
                <td>
                    <input type="text" name="mobileNumber"
                           required
                           pattern="\d{10}"
                           placeholder="1234567890"
                           title="Mobile Number: Cannot be blank and contain exactly 10 digits"
                           value="<%= request.getAttribute("mobileNumber") != null ? request.getAttribute("mobileNumber") : ""%>"/>
                </td>
            </tr>

            <!--   Email ID Field -->
            <tr>
                <td>Email ID</td>
                <td>
                    <input type="email" name="emailId"
                           required
                           pattern="[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}"
                           placeholder="example@email.com"
                           title="Email: Cannot be blank and must be a valid email format"
                           value="<%= request.getAttribute("emailId") != null ? request.getAttribute("emailId") : ""%>"/>
                </td>
            </tr>
        </table>
        <input type="submit" value="Submit"/>
    </form>
</div>

</body>
</html>