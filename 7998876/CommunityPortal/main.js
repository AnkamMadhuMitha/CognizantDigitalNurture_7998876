console.log("Welcome to the Community Portal");

window.onload = () => {
alert("Page Fully Loaded");
};

const events = [
{
name:"Music Festival",
category:"Music",
seats:20
},
{
name:"Cooking Workshop",
category:"Workshop",
seats:15
},
{
name:"Football Match",
category:"Sports",
seats:10
}
];

const container = document.getElementById("eventContainer");

/* Display Events */
events.forEach(event => {

const card = document.createElement("div");

card.className = "col-md-4";

card.innerHTML = `
<div class="eventCard">
<h3>${event.name}</h3>
<p>Category: ${event.category}</p>
<p>Seats: <span>${event.seats}</span></p>

<button class="btn btn-primary registerBtn">
Register
</button>
</div>
`;

container.appendChild(card);
});

/* Register Button */
document.addEventListener("click",(e)=>{

if(e.target.classList.contains("registerBtn")){

alert("Successfully Registered!");
}
});

/* Character Count */
const feedback = document.getElementById("feedback");

feedback.addEventListener("keyup",()=>{

document.getElementById("charCount").innerText =
feedback.value.length;
});

/* Form Submit */
document.getElementById("registrationForm")
.addEventListener("submit",(e)=>{

e.preventDefault();

document.getElementById("outputMsg").innerHTML =
"Registration Successful!";
});

/* Phone Validation */
document.getElementById("phone")
.addEventListener("blur",()=>{

const phone =
document.getElementById("phone").value;

if(phone.length < 10){

alert("Invalid Phone Number");
}
});

/* Save Preferences */
const eventType = document.getElementById("eventType");

eventType.addEventListener("change",()=>{

localStorage.setItem(
"preferredEvent",
eventType.value
);
});

/* Load Preferences */
window.addEventListener("load",()=>{

const saved =
localStorage.getItem("preferredEvent");

if(saved){

eventType.value = saved;
}
});

/* Clear Storage */
document.getElementById("clearBtn")
.addEventListener("click",()=>{

localStorage.clear();
sessionStorage.clear();

alert("Preferences Cleared");
});

/* Video Event */
document.getElementById("promoVideo")
.oncanplay = ()=>{

document.getElementById("videoMsg")
.innerText = "Video ready to play";
};

/* Geolocation */
document.getElementById("locationBtn")
.addEventListener("click",()=>{

if(navigator.geolocation){

navigator.geolocation.getCurrentPosition(

(position)=>{

document.getElementById("locationResult")
.innerHTML =
`Latitude: ${position.coords.latitude}
<br>
Longitude: ${position.coords.longitude}`;
},

(error)=>{

alert("Location access denied");
},

{
enableHighAccuracy:true,
timeout:5000
}
);
}
});

/* Before Unload */
window.onbeforeunload = function(){

return "Are you sure you want to leave?";
};