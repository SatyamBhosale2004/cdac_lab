// // const fs = require("fs");

// // console.log("before read");

// // fs.writeFile("test.txt","helo from node",(error)=>{
// //     if(error){
// //         console.error(error);
// //         return;
// //     }
// //     console.log("write completed");
// // });

// // console.log("after write");

// //read file

// // const fs = require("fs");

// // const data = fs.readFileSync("test.txt");

// // console.log(data.toString());

// // async read

// // console.log("before read");

// // fs.readFile("test.txt",(error,data)=>{
// //     if(error){
// //         console.error(error);
// //         return;
// //     }

// //     console.log(data.toString());
// // });

// // console.log("after read");

// //htp server

// // const http = require("http");

// // const server = http.createServer((request,response)=>{
// //     response.write("from server");
// //     response.end();
// // });

// // server.listen(6500);

// // const mymodule = require("./mymodule.js");
// // import product, {sum} from "./mymodule.js";
// // console.log(sum(2,3));
// // console.log(product(2,3));

// // express

// import express from "express";

// const app = express();

// // app.get("/",(req,res)=>{
// //     res.status(200).send({message: "hello from express"});
// // });

// // app.get("/login",(req,res)=>{
// //     res.send("login page");
// // });

// // app.get("/sum",(req,res)=>{
// //     const result = 1+9;
// //     res.send(`sum page and result is ${result}`);
// // });

// app.listen(6500, () => {
//     console.log("server running");
// });

// //url param

// // app.get("/sum/:a/:b",(req,res)=>{
// //     const a = Number.parseInt(req.params.a,10);
// //     const b = Number.parseInt(req.params.b,10);
// //     res.send({sum:a+b});
// // });

// //middleware
// // const myMiddleWare = (req,res,next) => {
// //     console.log("in middleware");
// //     next();
// // };

// // app.get("/",myMiddleWare,(req,res)=>{
// //     res.send("hello with middleware");
// // });

// // app.use(myMiddleWare);

// // app.get("/",(req,res)=>{
// //     res.send("nigga");
// // });

// // app.get("/login",(req,res)=>{
// //     res.send("login");
// // })

// app.use(express.json());

// app.get("/factorial/:num",(req,res)=>{
//     const num = Number.parseInt(req.params.num,10);

//     if(Number.isNaN(num) || num < 0){
//         res.status(400).send("negative no.");
//     }

//     let result = 1;
//     for(let iTmp=1;iTmp<=num;iTmp++){
//         result*=iTmp;
//     }
//     res.send({factorial:result});
// });

// app.post("/sum",(req,res)=>{
//     const {a,b} = req.body;

//     res.send({sum:a+b});
// });

// import fs from "fs";
//write file
// console.log("before write");
// fs.writeFile("test.txt","hello for 2nd time",(error)=>{
//     if(error) { console.log(error); return}
//     console.log("write done");
// });
// console.log("after write");
//sync read
// console.log("beforeread");
// const data = fs.readFileSync("test.txt");
// console.log(data.toString());
// console.log("after read");
// //async read
// console.log("befoer async read");

// fs.readFile("test.txt",(error,data)=>{
//     if(error) { console.log(error.message); return;}
//     console.log(data.toString());
// });

// console.log("after async read");

// import http from "http";

// const server = http.createServer((request,response)=>{
//         response.write("hello from server");
//         response.end();
// });

// server.listen(8000);

// server with get
// let users = [
//   { id: 1, name: "Satyam", age: 22, course: "Node.js" },
//   { id: 2, name: "Rahul", age: 24, course: "React" },
//   { id: 3, name: "Ishika", age: 21, course: "JavaScript" },
//   { id: 4, name: "Priya", age: 23, course: "TypeScript" },
//   { id: 5, name: "Amit", age: 25, course: "Python" },
// ];
// const server = http.createServer((req, res) => {
//   if (req.method === "GET" && req.url === "/") {
//     res.writeHead(200, {
//       "Content-type": "application/json",
//     });
//     res.end(
//       JSON.stringify({
//         message: "Welcome to Node HTTP Server",
//       })
//     );
//     return;
//   }

//   if (req.method === "POST" && req.url === "/submit") {
//     let body = "";
//     req.on("data", (chunk) => {
//       body += chunk;
//     });

//     req.on("end", () => {
//       try {
//         const data = JSON.parse(body);
//         res.writeHead(200, {
//           "Content-type": "application/json",
//         });
//         res.end(
//           JSON.stringify({
//             message: "Recieved Data successfully",
//             received: data
//           })
//         );
//       } catch {
//         res.writeHead(400, {
//           "Content-type": "application/json",
//         });
//         res.end(
//           JSON.stringify({
//             message: "invalid json data",
//           })
//         );
//       }
//     });
//     return;
//   }

//   if (req.method === "PUT" && req.url.startsWith("/users/")) {
//     const urlParts = req.url.split("/");
//     const id = Number(urlParts[2]);
//     let body = "";
//     req.on("data", (chunks) => {
//       body += chunks;
//     });

//     req.on("end", () => {
//       try {
//         const data = JSON.parse(body);
//         let userId = users.findIndex((u) => u.id === id);
//         if (userId !==-1) {
//             users[userId] = data;
//             res.writeHead(200,{
//                 "Content-type":"application/json"
//             });
//             res.end(JSON.stringify({
//                 message:"Data changed successfully",
//                 userData:users[userId]
//             }));
//         }
//         else {
//           res.writeHead(404, {
//             "Content-type": "application/json",
//           });
//           res.end(
//             JSON.stringify({
//               message: "User not found",
//             })
//           );
//           return;
//         }
//       } catch {
//         res.writeHead(400, {
//           "Content-type": "application/json",
//         });
//         res.end(
//           JSON.stringify({
//             message: "Invalid user id",
//           })
//         );
//       }
//     });
//     return;
//   }
//   if (req.method === "PATCH" && req.url.startsWith("/users/")) {
//     const urlParts = req.url.split("/");
//     const id = Number(urlParts[2]);
//     let body = "";
//     req.on("data", (chunks) => {
//       body += chunks;
//     });

//     req.on("end", () => {
//       try {
//         const data = JSON.parse(body);
//         let userId = users.findIndex((u) => u.id === id);
//         if (userId !==-1) {
//             Object.assign(users[userId],data);
//             res.writeHead(200,{
//                 "Content-type":"application/json"
//             });
//             res.end(JSON.stringify({
//                 message:"Data changed successfully",
//                 userData:users[userId]
//             }));
//         }
//         else {
//           res.writeHead(404, {
//             "Content-type": "application/json",
//           });
//           res.end(
//             JSON.stringify({
//               message: "User not found",
//             })
//           );
//           return;
//         }
//       } catch {
//         res.writeHead(400, {
//           "Content-type": "application/json",
//         });
//         res.end(
//           JSON.stringify({
//             message: "Invalid user id",
//           })
//         );
//       }
//     });
//     return;
//   }

//   res.writeHead(404, {
//     "Content-type": "application/json",
//   });

//   res.end(
//     JSON.stringify({
//       message: "Route not found",
//     })
//   );
// });

// server.listen(8000);

//express js

import express from "express";

const app = express();
app.use(express.json());

// app.get("/", (req, res) => {
//   res.status(200).send({ message: "Hello from express" });
// });

// app.get("/login", (req, res) => {
//   res.status(200).send({ message: "Login page" });
// });

// app.get("/sum", (req, res) => {
//   const sum = 2 + 4;
//   res.status(200).send(`Result is ${sum}`);
// });

// app.post("/users", (req, res) => {
//   const data = req.body;
//   res
//     .status(200)
//     .send({ message: "Data received successfully", recieved: data });
// });

// let users = [
//   {
//     id: 1,
//     name: "satyam",
//     course: "pgcp-ac"
//   },
//   { id: 2, name: "ajit", course: "pgcp-ai" },
//   { id: 3, name: "krish", course: "pgcp-bda" },
// ];

// app.put("/users/:id", (req, res) => {
//   const id = Number.parseInt(req.params.id, 10);
//   const data = req.body;
//   const userId = users.findIndex((u) => u.id === id);
//   if(userId===-1){
//     res.status(404).json({message:"User not found"});
//     return;
//   }
//   users[userId] = data;

//   res.status(200).send({ message: "Data Changed", userData: users[userId] });
// });
app.listen(8000);


import mysql from "mysql2/promise";

const pool = mysql.createPool({
  host:"localhost",
  user:"labPrac",
  password:"satyam09",
  database:"dbt_lab",
  waitForConnections: true,
  connectionLimit: 10,
  queueLimit: 0
});

app.get("/users",async(req,res)=>{
  const [rows] = await pool.query("select * from users");
  res.status(200).json(rows);
});