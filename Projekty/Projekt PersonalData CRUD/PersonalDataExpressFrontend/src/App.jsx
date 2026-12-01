// Przygotowane z użyciem Microsoft Copilot i GitHub Copilot.

import { useState, useContext, createContext, useEffect } from 'react'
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

const UsersContext = createContext();

function User({user}) {

  const {users, setUsers} = useContext(UsersContext);

  return(
    <li key={user.uuid}>
      {
        [user.name, user.lastName].filter(Boolean).join(' ') || user.uuid
      }
      <button onClick={() => {
        deleteUser(user)
        .then(loadUsers)
        .then(response => response.json())
        .then(data => {
          setUsers(data);
          console.log(data);
        })}}
    >usuń</button>
    </li>
  );

}

function Users(props) {

  return (
    <>
    <ul>
      {props.users.map(user => <User user={user} />)}
    </ul>
    </>
  )
}

function App() {
  
  const [users, setUsers] = useState([]);
  useEffect(() => {
    loadUsers()
    .then((response) => response.json())
    .then((data) => {
      setUsers(data);
      console.log("Ładowanie użytkowników z effect.");
    })}, []);
  return (
    <>
    <UsersContext.Provider value={{users, setUsers}}>
      <button type="button" onClick={() => {
        loadUsers()
        .then((response) => response.json())
        .then((data) => {
          setUsers(data);
          console.log("Ładowanie użytkowników z przycisku.");
        })}}>
        Załaduj użytkowników
      </button>
      <Users users={users} />
    </UsersContext.Provider>
    </>
  )
}

export default App
