let count = 0;
let colors = ["violet", "indigo", "blue", "green", "yellow", "orange", "red"];

const btn1 = document.getElementById("count");
btn1.addEventListener("click", () => {
    count++;
    console.log("Count Incremented to " + count);
    btn1.innerHTML = count;
});

const btn2 = document.getElementById("color");
btn2.addEventListener("click", () => {
    let color = colors[Math.floor(Math.random() * colors.length)];
    console.log("Color changed to " + color);
    btn2.innerHTML = color;
    document.querySelector("main").style.backgroundColor = color;
});