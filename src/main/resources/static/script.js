function showRules(){

let box=document.getElementById("rulesBox");

if(box.innerHTML!==""){
box.innerHTML="";
return;
}

fetch("/game/rules")
.then(res=>res.text())
.then(data=>{
box.innerText=data;
})

}

function startGame(){

let name=document.getElementById("name").value;

fetch("/game/start",{
method:"POST",
headers:{
"Content-Type":"application/json"
},
body:JSON.stringify({
userName:name
})
})
.then(res=>res.text())
.then(data=>{

document.getElementById("home").style.display="none";
document.getElementById("gamePage").style.display="block";
document.getElementById("resultText").innerText=data;

})

}

function guessNumber(){

let num=document.getElementById("guessInput").value;

// check empty input
if(num === "" || num === null){
document.getElementById("resultText").innerText = "⚠ Please enter a number first";
return;
}

// check valid number
if(num < 1 || num > 100){
document.getElementById("resultText").innerText = "⚠ Enter number between 1 and 100";
return;
}

fetch("/game/guess",{
method:"POST",
headers:{
"Content-Type":"application/json"
},
body:num
})
.then(res=>res.text())
.then(data=>{
document.getElementById("resultText").innerText=data;
})

}

function loadLeaderboard(){

let list=document.getElementById("leaderboard");

if(list.style.display==="block"){
list.style.display="none";
return;
}

fetch("/game/leaderboard")
.then(res=>res.json())
.then(data=>{

list.innerHTML="";
list.style.display="block";

let rank=1;

data.forEach(player=>{

let li=document.createElement("li");

li.innerText = rank + ". " + player.userName + " | Score: " + player.score;

list.appendChild(li);

rank++;

})

})

}

function goHome(){

document.getElementById("gamePage").style.display="none";
document.getElementById("home").style.display="block";

}
