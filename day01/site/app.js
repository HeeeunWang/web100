let count = 0;
document.getElementById("btn").addEventListener("click", () => {
  count++;
  document.getElementById("count").textContent = count;
});
console.log("app.js 로드 완료");
