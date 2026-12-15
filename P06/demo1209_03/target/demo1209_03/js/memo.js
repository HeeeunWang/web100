const list = document.getElementById("list");
const msg = document.getElementById("msg");

async function load() {
    const res = await fetch("api/memos");
    const memos = await res.json();
    list.replaceChildren();
    for(const m of memos){
        const li = document.createElement("li");
        li.textContent = m.id + ". " + m.text + " ";
        const del = document.createElement("button");
        del.textContent = "삭제";
        del.addEventListener("click", () => remove(m.id));
        li.appendChild(del);
        list.appendChild(li);
    }
}

async function remove(id) {
    const res = await fetch("api/memos/"+ id, {method: "DELETE"});
    msg.textContent = res.status === 204? "삭제했습니다.":"삭제하지 못했습니다.";
    load()
}

document.getElementById("memoForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const text = document.getElementById("text").value;
    const res = await fetch("api/memos", { method: "POST", body: new URLSearchParams({ text }) });
    const data = await res.json();
    if (res.status === 201) {
        msg.textContent = data.id + "번 메모를 추가했습니다.";
        document.getElementById("text").value = "";
    load();
    } else {
        msg.textContent = data.error;
    }
});

load();