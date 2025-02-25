import React, { useEffect, useState } from "react";

export const Dashboard = () => {
  const [readings, setReadings] = useState([]);
  const [glucoseValue, setGlucoseValue] = useState("");
  const [fastingDetail, setFastingDetail] = useState("BF");
  const username = sessionStorage.getItem('username');
  const [hba1c, setHba1c] = useState(null);

  useEffect(() => {
    fetchReadings();
    fetchHba1c();
  }, [username]);

  const fetchReadings = () => {
    fetch(`http://localhost:8080/readings/users/${username}/readings`)
      .then(response => {
        if (!response.ok) {
          throw new Error("Failed to fetch readings");
        }

        return response.json();
      })
      .then(data => setReadings(data))
      .catch(error => console.error(error));
  }

  const fetchHba1c = () => {
    fetch(`http://localhost:8080/readings/users/${username}/hba1c`)
      .then((response) => response.json())
      .then((data) => setHba1c(data))
      .catch((error) => console.error("Error fetching HbA1c:", error));
  }

  const handleSubmit = (e) => {
    e.preventDefault();

    const url = `http://localhost:8080/readings/add?username=${username}&curReading=${glucoseValue}&fastingDetail=${fastingDetail}`;

    fetch(url, { method: "POST" })
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to submit reading");
        }
        return response.json();
      })
      .then(() => {
        setGlucoseValue("");
        setFastingDetail("BF");
        return fetch(`http://localhost:8080/readings/users/${username}/readings`);
      })
      .then((response) => response.json())
      .then((data) => setReadings(data))
      .catch((error) => console.error(error));
  };

  const getHba1cColor = (value) => {
    if (value <= 6) return "green";
    if (value > 6 && value <= 7) return "yellow";
    return "red";
  }

  return (
    <div>
      <h2>Glucose Readings</h2>

      <form onSubmit={handleSubmit}>
        <label>
          Glucose Value:
          <input
            type="number"
            value={glucoseValue}
            onChange={(e) => setGlucoseValue(e.target.value)}
            required
          />
        </label>
        <br />
        <label>
          <input
            type="radio"
            name="fastingDetail"
            value="BF"
            checked={fastingDetail === "BF"}
            onChange={() => setFastingDetail("BF")}
          />
          BF
        </label>
        <label>
          <input
            type="radio"
            name="fastingDetail"
            value="AF"
            checked={fastingDetail === "AF"}
            onChange={() => setFastingDetail("AF")}
          />
          AF
        </label>
        <br />
        <button type="submit">Submit</button>
      </form>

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

      <h3>
        Hba1c: {" "}
        <span style={{ color: getHba1cColor(hba1c) }}>
          {hba1c !== null ? hba1c.toFixed(2) : "Loading..."}
        </span>
      </h3>
    </div>
  );
};

export default Dashboard;