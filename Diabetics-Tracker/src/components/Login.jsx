import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

export const Login = ({onLoginSuccess}) => {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const navigate = useNavigate();

    const handleLogin = async (e) => {
        e.preventDefault();

        try{
            const response = await fetch("http://localhost:8080/users/login", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify({username, password}),
            });

            console.log(response);
            
            if(!response.ok){
                alert("Login failed!!");
                return;
            }

            const data = await response.json();
            console.log("data", data);
            onLoginSuccess();
            sessionStorage.setItem('username', username);
            navigate("/dashboard");
        }
        catch(err){
            alert("Something went wrong!!");
            
        }

    }

    return (
        <div>
            <form onSubmit={handleLogin}>
                <input type = "text" placeholder="Username" value = {username} onChange={(e) => setUsername(e.target.value)} />
                <input type = "password" placeholder = "Password" value = {password} onChange={(e) => setPassword(e.target.value)} />
                <button>Login</button>
            </form>
        </div>
    );
}

export default Login;