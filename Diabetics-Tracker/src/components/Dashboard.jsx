import React, { useEffect, useState } from "react";

export const Dashboard = () => {
  const [readings, setReadings] = useState([]);
  const username = "test1";

  useEffect(() => {
    fetch(`http://localhost:8080/readings/users/${username}/readings`)
    .then(response => {
      if(!response.ok){
        throw new Error("Failed to fetch readings");
      }

      return response.json();
    })
    .then(data => setReadings(data))
    .catch(error => console.error(error));
  }, [username]);

  return (
    <div>
            <h2>Glucose Readings</h2>
            <table border="1">
                <thead>
                    <tr>
                        <th>Date</th>
                        <th>Value</th>
                        <th>Fasting Detail</th>
                    </tr>
                </thead>
                <tbody>
                    {readings.map(reading => (
                        <tr key={reading.id}>
                            <td>{new Date(reading.date).toLocaleString()}</td>
                            <td>{reading.value}</td>
                            <td>{reading.fastingDetail}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
  );
};

export default Dashboard;