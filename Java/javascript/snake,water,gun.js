let c = prompt("Enter your choice: s (snake), w (water), r (gun)");
let d = ["s", "w", "r"];
let g = d[Math.floor(Math.random() * 3)];

document.write("Computer chose: " + g + "<br>");

if (
  (c === "s" && g === "w") ||
  (c === "w" && g === "r") ||
  (c === "r" && g === "s")
) {
  document.write("You win!");
} else if (c === g) {
  document.write("It's a tie. Try again!");
} else {
  document.write("You lost!");
}