import React from "react";
import profile from "../assets/profile.jpg";

const Page2 = () => {
  return (
    <div className="container">
      <div className="card">
        <img src={profile} alt="profile" /> <br />
        <h2>John Smith  2</h2>
        <p>Frontend Developer</p>

        <div className="hr"></div>

        <p> Passionate about building clean UI and learning react</p>

        <div className='hr'></div>

        <div className="skills">
          <p>React</p>
          <p>CSS</p>
          <p>JavaScript</p>
          <p>Figma</p>
        </div>

        <div className="hr"></div>
        
        <div className="info">
          <div>
            <img
              className="icon"
              src="https://www.svgrepo.com/show/502648/email.svg"
            />{" "}
            <span>john@email.com</span>
          </div>
          <div>
            <img
              className="icon"
              src="https://www.svgrepo.com/show/532540/location-pin-alt-1.svg"
            />{" "}
            <span>New York</span>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Page2;
