import React from 'react'

const App = () => {
  const Seats = [
    {id: 1, status: "booked"},
    {id: 2, status: "blocked"},
    {id: 3, status: "available"}
  ];

  return (
    <div>
      {
        Seats.map((seat) => {
          <Seat data = {seat} />
        })
      }
    </div>
  )
}

export default App
