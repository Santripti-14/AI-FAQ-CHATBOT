function sendMessage(){
    const msg = document.getElementById("msg").value;
    if(!msg)return;
    const chatBox = document.getElementById("chat-box");
    chatBox.innerHTML += `<div><b>You:</b> ${msg}</div>`;
    fetch(`http://localhost:8080/chat?message=${msg}`)
    .then(response =>response.text())
    .then(data => {
        chatBox.innerHTML += `<div><b>Bot:</b> ${data}</div>`;
        chatBox.scrollTop = chatBox.scrollHeight;

    });
    document.getElementById("msg").value = "";


}