// Przygotowane z użyciem Microsoft Copilot i GitHub Copilot.

import { useState } from 'react'
import heroImg from './assets/hero.png'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import './App.css'

function loadUsers() {
  return fetch("http://localhost:3000/personaldata");
}

function deleteUser(user) {
  return fetch(`http://localhost:3000/personaldata/${user.uuid}`, {
    method: "DELETE"
  });
}

function Users(props) {

  return (
    <>
    <ul>
      {
      props.users.map(user => 
      (  
        <li key={user.uuid}>
          {
            [user.name, user.lastName].filter(Boolean).join(' ') || user.uuid
          }
          <button onClick={() => {
            deleteUser(user)  
        }}>usuń</button>
        </li>
      ))
      }
    </ul>
    </>
  )
}

function App() {
  
  const [users, setUsers] = useState([]);
  const [count, setCount] = useState(0)
  
  return (
    <>
      <button type="button" onClick={() => {
        loadUsers()
        .then((response) => response.json())
        .then((data) => {
          setUsers(data);
          console.log(data);
        })}}>
        Załaduj użytkowników
      </button>
      <Users users={users} />

    </>
  )
}

export default App
