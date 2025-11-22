<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cyber Threat Monitoring System</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            background-color: #0b0c10;
            color: #66fcf1;
            margin-top: 100px;
        }
        h1 {
            color: #45a29e;
        }
        button {
            background-color: #45a29e;
            color: #0b0c10;
            border: none;
            padding: 15px 30px;
            font-size: 16px;
            cursor: pointer;
            border-radius: 10px;
        }
        button:hover {
            background-color: #66fcf1;
        }
    </style>
</head>
<body>
    <h1>Welcome to Cyber Threat Monitoring System</h1>
    <p>Status: Active</p>
    <form action="startMonitoring" method="post">
        <button type="submit">Start Monitoring</button>
    </form>
</body>
</html>

