import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import { Greet } from "./Greet";
import { AboutMe } from "./AboutMe";

createRoot(document.getElementById("root")).render(
  <StrictMode>
    <Greet />
    <AboutMe/>
  </StrictMode>
);
