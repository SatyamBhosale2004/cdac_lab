// closures

// basically provides encapsulation

function createCounter() {
  let count = 0;
  return function () {
    count++;
    return count;
  };
}

const counterA = createCounter();
console.log(counterA());
console.log(counterA());

const counterB = createCounter();
console.log(counterB());
console.log(counterB());

// so call stack and heap

// first line call stack gets exe context of createC and lexical env(add of func) at heap as it has a inner func then engine reaches inner func which belongs to parent so keeps it in haep and its obj is liked with parents obj a hidden link then outer exe finished removed from call stack but the count var still lives in inner func so when we exe inner func and coint from 0 to 1 it also changes parent obj val as both linked and thus count survives this is usedful for encapsultaion and data sec
//callback

function runTask(taskname, onComplete) {
  console.log(`Working on ${taskname}`);
  onComplete();
}

runTask("html form", () => console.log("Task done"));

//objects

const project = {
  title: "Portfolio",
  status: "done",
  describe() {
    return `${this.title} : ${this.status}`;
  },
};

console.log(project.title);
console.log(project.describe());

const propertyName = "title";
console.log(project[propertyName]);

//this binding
const describeProject = project.describe();
console.log(describeProject);

//prototype

const basicUser = {
  introduce() {
    return `I an ${this.name}`;
  },
};

const learner = Object.create(basicUser);
learner.name = "Satyam";

console.log(learner.introduce());
console.log(Object.hasOwn(learner, "name"));
console.log(Object.hasOwn(learner, "introduce"));

//synnols

const internalIda = Symbol("id");
const internalIdb = Symbol("id");
const recorda = {
  [internalIda]: 123,
  name: "Project A",
};
const recordb = {
  [internalIdb]: 123,
  name: "Project B",
};
const internalIdc = "id";
const internalIdd = "id";
const recordc = {
  [internalIdc]: 123,
  name: "Project A",
};
const recordd = {
  [internalIdd]: 1234,
  name: "Project B",
};

console.log(recorda[internalIda]);
console.log(recordb[internalIdb]);
console.log(recorda[internalIda] === recordb[internalIdb]);
console.log(recordd[internalIdc]);
console.log(recordd[internalIdd]);

// oops

class studyTask {
  constructor(title, minutes) {
    this.title = title;
    this.minutes = minutes;
    this.completed = false;
  }

  markCompleted() {
    this.completed = true;
  }

  describe() {
    const state = this.completed ? "done" : "not done";
    return `${this.title} - ${this.minutes} min - ${state}`;
  }
}

//inheritance

class codingTask extends studyTask {
  constructor(title, minutes, language) {
    super(title, minutes);
    this.language = language;
  }

  describe() {
    return `${super.describe()} - lang:${this.language}`;
  }
}

const htmlTask = new studyTask("HTML prac", 20);
const jsTask = new codingTask("jS prac", 50, "JS");

htmlTask.markCompleted();
console.log(htmlTask.describe());
console.log(jsTask.describe());
//overriden automatically

// private field uses #

//iterator generators functional programming

for (const topic of ["HTML", "CSS", "JS"]) {
  console.log(topic);
}

function* topicSequence() {
  yield "CSS";
  yield "JS";
  yield "HTML";
}

for (const topic of topicSequence()) {
  console.log(topic);
}

function addTax(price, rate) {
  return price + price * rate;
} //pure func

const original = [10, 20, 30];
const doubled = original.map((value) => value * 2);

console.log(addTax(100, 0.18)); //pure func
console.log(addTax(100, 0.18)); //pure func
console.log(original);
console.log(doubled);

// async programming
console.log("start");
setTimeout(() => console.log("mid"), 1000);
console.log("end");

//callback hell

function findUser(id, callback) {
  setTimeout(() => {
    if (!id) {
      callback(new Error("User ID is required"), null);
      return;
    }

    callback(null, { id, name: "Mina" });
  }, 1000);
}

findUser(7, (error, user) => {
  if (error) {
    console.error(error.message);
    return;
  }
  console.log(user.name);
});

// if chain of callbacks deeply nested forming a growing pyramid basically creating a dependent async steps to solve this promise

//promises
function getId(id) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (!id) {
        reject(new error("User id is required"));
        return;
      }

      resolve({ id, name: "Satyam" });
    }, 1000);
  });
}

getId(8)
  .then((user) => {
    console.log(user.name);
    return user.id;
  })
  .then((id) => {
    console.log("User id is " + id);
  })
  .catch((error) => console.error(error.message))
  .finally(() => console.log("Done"));


function sum(a,b) {
    return new Promise ((resolve,reject) => {
        setTimeout(()=>{
            if(a>100 || b>100){
                reject(new error("vals not larger than 100"));
                return;
            }
            resolve(a+b);
        },1000);
    });
}

function factorial(a){
    return new Promise((resolve,reject)=>{
        setTimeout(()=>{
            if(a<0){
                reject(console.error("no should be atleast 0"));
                return;
            }
            let result = 1;
            for(let iTmp = 1;iTmp<=a;iTmp++){
                result*=iTmp;
            }
            resolve(result);
        },1000);
    });
}

function square(num){
    return new Promise((resolve)=>{
        setTimeout(()=>{
            resolve(num*num);
        },1000);
    });
}

sum(2,3)
.then(sumRes=>{
    console.log("Sum is "+sumRes);
    return factorial(sumRes);
}).then(fact=>{
    console.log("Fact is " +fact);
    return square(fact);
}).then(squareRes=>{
    console.log("Square is "+squareRes);
}).catch((error)=>{console.log(error)});


// .then hell so async await
async function showUser(){
    try{
        const id = await getId(2);
        console.log(id.id);
        console.log(id.name);
    } catch (error){
        console.error(error.message);
    } finally {
        console.log("finally done");
    }
}

showUser();

//sequential and concurrent work

async function getProjects(){
    try{
        const response = await fetch(
          "https://api.github.com/users/SatyamBhosale2004/repos"
        );
        if(!response.ok){
            throw new Error(`HTTPS error status ${response.status}`);
        }
        const projects = await response.json();
        console.log(projects);
    } catch(error){
        console.log(error.message);
    }
}

getProjects();

// promise.resolve()

console.log("start");

setTimeout(()=> console.log("Timer"),0);

Promise.resolve().then(()=> {
  console.log("promise-1");
  Promise.resolve().then(()=>console.log("Promise-2"));
});

Promise.resolve().then(()=>console.log("Promise-3"));

console.log("end");

//doms forms regex debugging

const title = document.querySelector("#page-title");
const status = document.querySelector("#status");


title.textContent = "My loading  dashboard";
status.textContent = "Session started";

//create adn remove elem

const list = document.querySelector("#topic-list");

if(list){
  const item = document.createElement("li");
  item.textContent = "JS";
  list.append(item);
}

const para = document.querySelector("#status");
if(para){
  const newPara = document.createElement("p");
  newPara.textContent = "hello im new para tag";
  para.append(newPara);
  const newPara2 = document.createElement("p");
  newPara2.textContent = "2nd one";
  para.append(newPara2);
}

const paragraph = document.getElementById("status");

console.log(paragraph.innerHTML);

paragraph.textContent = "Updated content";

paragraph.style.color="red";
paragraph.style.backgroundColor = "black";

const container = document.getElementById("container");

const heading = document.createElement("h2");
heading.textContent = "Dynamic heding";

container.appendChild(heading);

// heading.remove();


const passwordField = document.getElementById("password-field");

console.log(passwordField.getAttribute("type"));

passwordField.setAttribute("type","text");


const input = document.getElementById("number-field");

const rawValue = input.value;

const numberValue = Number(rawValue);



const button = document.getElementById("greet");
const greeting = document.querySelector("#greeting");

if(button && greeting){
  button.addEventListener("click",()=>{
    greeting.textContent = "Hello! after btn";
  });
}

button.addEventListener("click",event=>{
  console.log("event type",event.type);
  console.log("element clicked",event.currentTarget);
});

const form = document.querySelector("#resume-form");
const firstNameInput = document.querySelector("#first-name");
const lastNameInput = document.querySelector("#last-name");
const feedback = document.querySelector("#form-feedback");

if(form && firstNameInput && lastNameInput && feedback){
  form.addEventListener("submit",event=>{
    event.preventDefault();

    const firstName = firstNameInput.value.trim();
    const lastName = lastNameInput.value.trim();

    if(firstName.length<2 || lastName.length < 2){
      feedback.textContent = "Both names must contain atleast two char";
      return;
    }
    feedback.textContent = `Resume contact for ${firstName} ${lastName} is ready`;
  });

  form.addEventListener("reset",()=>{
    feedback.textContent = "Form reset.";
  });
} 

const profile = {contact:{id:1,name:"name1"}};
console.log(profile.contact);
console.log(profile.contact?.name);
console.log(profile.address?.name);

//logical op

let variable = 0;
variable??=10;
variable||="name";
console.log(variable);


const str = "Satyam Bhosale";
console.log(str.trim().toUpperCase());
const date = new Date();
console.log(date.getFullYear());
console.log(date.getMonth());


const scores = [10,22,55,78,68,88];

console.log(scores.filter(score => score>50));
console.log(scores.map(score=>score+5));
console.log(scores.reduce((sum,score)=>sum+score,0));

const stre =
{firstName : undefined, lastName : "sharma"};
console.log(stre.firstName + stre.lastName);
const {firstName = "ajit", lastName} = stre;

console.log(`${firstName??"satyam"}${lastName}`);

const  btn = document.getElementById("greet");
console.log(btn.innerHTML);

console.log(btn.textContent);


//fetch get

async function getTodo(){
  try{
  const response = await fetch("https://jsonplaceholder.typicode.com/todos",
    {
      method: "GET",
      headers: {
        Accept:"application/json"
      }
    }
  );
  if(!response.ok){
    throw new Error(`HTTP Error ${response.status}`);
  }
  const data = await response.json();
  console.log(data);
}catch(error){
  console.log(error.message);
}
}

getTodo();


async function createTodo(){
  try{
    const response = await fetch("https://jsonplaceholder.typicode.com/todos",
      {
        method:"POST",
        headers:{
          "Content-type":"application/json",
          Accept:"application/json"
        },
        body:JSON.stringify({
          title: "tiral",
          completed: false,
          userId: 1
        })
      }
    );
    if(!response.ok){
      throw new Error(`HTTP Error${response.status}`);
    }
    const result = await response.json();

    console.log(result);
  }catch(error){
    console.log(error.message);
  }
}

createTodo();
async function putTodo(){
  try{
    const response = await fetch("https://jsonplaceholder.typicode.com/todos/1",
      {
        method:"PUT",
        headers:{
          "Content-type":"application/json",
          Accept:"application/json"
        },
        body:JSON.stringify({
          title: "idk",
          completed: true,
          userId: 1,
          id:1
        })
      }
    );
    if(!response.ok){
      throw new Error(`HTTP Error${response.status}`);
    }
    const result = await response.json();

    console.log(result);
  }catch(error){
    console.log(error.message);
  }
}

putTodo();
async function patchTodo(){
  try{
    const response = await fetch("https://jsonplaceholder.typicode.com/todos/1",
      {
        method:"PATCH",
        headers:{
          "Content-type":"application/json",
          Accept:"application/json"
        },
        body:JSON.stringify({
          title: "gg bhai",
          completed: true,
          userId: 1
        })
      }
    );
    if(!response.ok){
      throw new Error(`HTTP Error${response.status}`);
    }
    const result = await response.json();

    console.log(result);
  }catch(error){
    console.log(error.message);
  }
}

patchTodo();

async function ayythamba(){
  const controller = new AbortController();

  const timeoutId = setTimeout(()=>{
    controller.abort();
  },10);
  try{
  const response = await fetch("https://jsonplaceholder.typicode.com/todos",
    {
      signal: controller.signal
    }
  );

  if(!response.ok){
    throw new Error(`HTTP Error : ${response.status}`);
  }

  const data = await response.json();

  console.log(data);
  }catch(error){
    if(error.name === "AbortError"){
      console.log("Request cancelled");
    } else
      console.log(error.message);
  } finally{
    clearTimeout(timeoutId);
  }
}

ayythamba();

